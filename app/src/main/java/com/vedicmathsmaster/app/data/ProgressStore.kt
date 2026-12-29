package com.vedicmathsmaster.app.data

import android.content.Context
import com.vedicmathsmaster.app.model.QuizSummary
import com.vedicmathsmaster.app.model.SessionType
import com.vedicmathsmaster.app.model.ThemePreference
import com.vedicmathsmaster.app.model.UserProgress
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate

class ProgressStore(context: Context) {

    private val prefs = context.getSharedPreferences("vedic_maths_progress", Context.MODE_PRIVATE)

    private val _progress = MutableStateFlow(load())
    val progress: StateFlow<UserProgress> = _progress.asStateFlow()

    private fun load(): UserProgress {
        val mastered = prefs.getStringSet("mastered_sutras", emptySet())
            ?.mapNotNull { it.toIntOrNull() }?.toSet() ?: emptySet()
        val bookmarked = prefs.getStringSet("bookmarked_sutras", emptySet())
            ?.mapNotNull { it.toIntOrNull() }?.toSet() ?: emptySet()
        val modeCorrect = parseIntMap(prefs.getString("mode_correct", ""))
        val modeAttempts = parseIntMap(prefs.getString("mode_attempts", ""))
        val themePref = ThemePreference.entries.firstOrNull {
            it.name == prefs.getString("theme_pref", ThemePreference.SYSTEM.name)
        } ?: ThemePreference.SYSTEM

        return UserProgress(
            totalXp = prefs.getInt("total_xp", 0),
            currentStreakDays = prefs.getInt("streak_days", 0),
            bestAnswerStreak = prefs.getInt("best_answer_streak", 0),
            totalSolved = prefs.getInt("total_solved", 0),
            totalCorrect = prefs.getInt("total_correct", 0),
            lastPracticeEpochDay = prefs.getLong("last_practice_day", -1L),
            masteredSutraIds = mastered,
            bookmarkedSutraIds = bookmarked,
            modeCorrectCounts = modeCorrect,
            modeAttemptCounts = modeAttempts,
            darkModePreference = themePref
        )
    }

    fun getBestBlitzScore(): Int = prefs.getInt("best_blitz_score", 0)
    fun getBestAvgSpeedSeconds(): Double = prefs.getFloat("best_avg_speed", 0f).toDouble()

    fun recordQuizSummary(summary: QuizSummary) {
        val current = _progress.value
        val today = LocalDate.now().toEpochDay()
        val newStreakDays = when {
            current.lastPracticeEpochDay == today -> current.currentStreakDays.coerceAtLeast(1)
            current.lastPracticeEpochDay == today - 1 -> current.currentStreakDays + 1
            else -> 1
        }
        val modeKey = summary.mode.name
        val newModeCorrect = current.modeCorrectCounts.toMutableMap().apply {
            put(modeKey, (get(modeKey) ?: 0) + summary.correctCount)
        }
        val newModeAttempts = current.modeAttemptCounts.toMutableMap().apply {
            put(modeKey, (get(modeKey) ?: 0) + summary.totalAnswered)
        }

        val edit = prefs.edit()
        if (summary.sessionType == SessionType.BLITZ_60 && summary.correctCount > getBestBlitzScore()) {
            edit.putInt("best_blitz_score", summary.correctCount)
        }
        val prevBestSpeed = getBestAvgSpeedSeconds()
        if (summary.correctCount >= 5 && summary.avgSeconds > 0.0 && (prevBestSpeed == 0.0 || summary.avgSeconds < prevBestSpeed)) {
            edit.putFloat("best_avg_speed", summary.avgSeconds.toFloat())
        }
        edit.apply()

        save(
            current.copy(
                totalXp = current.totalXp + summary.xpEarned,
                currentStreakDays = newStreakDays,
                bestAnswerStreak = maxOf(current.bestAnswerStreak, summary.bestStreak),
                totalSolved = current.totalSolved + summary.totalAnswered,
                totalCorrect = current.totalCorrect + summary.correctCount,
                lastPracticeEpochDay = today,
                modeCorrectCounts = newModeCorrect,
                modeAttemptCounts = newModeAttempts
            )
        )
    }

    fun toggleMastered(sutraId: Int) {
        val current = _progress.value
        val next = current.masteredSutraIds.toMutableSet()
        val added = if (next.contains(sutraId)) {
            next.remove(sutraId)
            false
        } else {
            next.add(sutraId)
            true
        }
        val xpBonus = if (added) 20 else 0
        save(current.copy(masteredSutraIds = next, totalXp = current.totalXp + xpBonus))
    }

    fun toggleBookmark(sutraId: Int) {
        val current = _progress.value
        val next = current.bookmarkedSutraIds.toMutableSet()
        if (!next.add(sutraId)) next.remove(sutraId)
        save(current.copy(bookmarkedSutraIds = next))
    }

    fun setThemePreference(pref: ThemePreference) {
        save(_progress.value.copy(darkModePreference = pref))
    }

    fun resetProgress() {
        prefs.edit().clear().apply()
        _progress.value = UserProgress()
    }

    private fun save(p: UserProgress) {
        prefs.edit()
            .putInt("total_xp", p.totalXp)
            .putInt("streak_days", p.currentStreakDays)
            .putInt("best_answer_streak", p.bestAnswerStreak)
            .putInt("total_solved", p.totalSolved)
            .putInt("total_correct", p.totalCorrect)
            .putLong("last_practice_day", p.lastPracticeEpochDay)
            .putStringSet("mastered_sutras", p.masteredSutraIds.map { it.toString() }.toSet())
            .putStringSet("bookmarked_sutras", p.bookmarkedSutraIds.map { it.toString() }.toSet())
            .putString("mode_correct", serializeIntMap(p.modeCorrectCounts))
            .putString("mode_attempts", serializeIntMap(p.modeAttemptCounts))
            .putString("theme_pref", p.darkModePreference.name)
            .apply()
        _progress.value = p
    }

    private fun serializeIntMap(map: Map<String, Int>): String =
        map.entries.joinToString(",") { "${it.key}:${it.value}" }

    private fun parseIntMap(raw: String?): Map<String, Int> {
        if (raw.isNullOrBlank()) return emptyMap()
        return raw.split(",").mapNotNull { entry ->
            val parts = entry.split(":")
            if (parts.size == 2) parts[1].toIntOrNull()?.let { parts[0] to it } else null
        }.toMap()
    }
}
