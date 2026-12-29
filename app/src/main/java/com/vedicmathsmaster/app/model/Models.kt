package com.vedicmathsmaster.app.model

enum class SutraCategory(val displayName: String) {
    MULTIPLICATION("Multiplication"),
    SQUARES("Squares & Cubes"),
    SUBTRACTION("Subtraction"),
    DIVISION("Division"),
    ALGEBRA("Equations & Algebra"),
    OBSERVATION("Roots & Mental Checks")
}

enum class Difficulty(val displayName: String) {
    BEGINNER("Beginner"),
    INTERMEDIATE("Intermediate"),
    ADVANCED("Advanced")
}

data class VedicStep(
    val title: String,
    val formula: String,
    val explanation: String
)

data class WorkedSolution(
    val expression: String,
    val answer: String,
    val sutraName: String,
    val steps: List<VedicStep>
)

enum class LabMethod(
    val title: String,
    val shortTitle: String,
    val subtitle: String,
    val inputALabel: String,
    val inputBLabel: String?,
    val defaultA: String,
    val defaultB: String?,
    val hint: String
) {
    SQUARE_ENDING_5(
        title = "Square Ending in 5",
        shortTitle = "End in 5²",
        subtitle = "Ekadhikena Purvena",
        inputALabel = "Number ending in 5",
        inputBLabel = null,
        defaultA = "75",
        defaultB = null,
        hint = "Try 25, 65, 95, 115, or 195"
    ),
    NIKHILAM_BASE(
        title = "Multiply Near 10 / 100 / 1000",
        shortTitle = "Nikhilam",
        subtitle = "Nikhilam Navatashcaramam Dashatah",
        inputALabel = "First number",
        inputBLabel = "Second number",
        defaultA = "97",
        defaultB = "94",
        hint = "Try 97 × 94, 104 × 107, or 996 × 992"
    ),
    MULTIPLY_BY_11(
        title = "Multiply by 11",
        shortTitle = "× 11",
        subtitle = "Shift & Add Mental Rule",
        inputALabel = "Any whole number",
        inputBLabel = null,
        defaultA = "352",
        defaultB = null,
        hint = "Try 43, 78, 352, or 4685"
    ),
    MULTIPLY_BY_NINES(
        title = "Multiply by 9, 99, 999…",
        shortTitle = "× 99…",
        subtitle = "Ekanyunena Purvena",
        inputALabel = "Multiplicand",
        inputBLabel = "Number of 9s (1–5)",
        defaultA = "74",
        defaultB = "2",
        hint = "Try 74 with 2 nines (74 × 99)"
    ),
    CROSSWISE_2X2(
        title = "2-Digit × 2-Digit Crosswise",
        shortTitle = "Crosswise",
        subtitle = "Urdhva-Tiryagbhyam",
        inputALabel = "First 2-digit number",
        inputBLabel = "Second 2-digit number",
        defaultA = "43",
        defaultB = "27",
        hint = "Try any pair from 10 to 99"
    ),
    LAST_DIGITS_SUM_10(
        title = "Same Prefix, Last Digits = 10",
        shortTitle = "Sum to 10",
        subtitle = "Antyayordashake'pi",
        inputALabel = "First number",
        inputBLabel = "Second number",
        defaultA = "63",
        defaultB = "67",
        hint = "Try 42 × 48, 74 × 76, or 113 × 117"
    ),
    YAVADUNAM_SQUARE(
        title = "Square Near 100",
        shortTitle = "Near 100²",
        subtitle = "Yavadunam",
        inputALabel = "Number near 100 (50–150)",
        inputBLabel = null,
        defaultA = "96",
        defaultB = null,
        hint = "Try 88, 94, 98, 103, or 109"
    ),
    SUBTRACT_FROM_POWER_10(
        title = "Subtract from 10ⁿ",
        shortTitle = "10ⁿ − x",
        subtitle = "All from 9, Last from 10",
        inputALabel = "Number to subtract",
        inputBLabel = null,
        defaultA = "472",
        defaultB = null,
        hint = "Try 36, 472, 3489, or 5200"
    ),
    CUBE_ROOT(
        title = "Exact Cube Root",
        shortTitle = "∛n",
        subtitle = "Vilokanam (Observation)",
        inputALabel = "Perfect cube (up to 99³)",
        inputBLabel = null,
        defaultA = "19683",
        defaultB = null,
        hint = "Try 1728, 12167, 19683, or 110592"
    ),
    DIVIDE_BY_9(
        title = "Divide by 9",
        shortTitle = "÷ 9",
        subtitle = "Cumulative Sum Method",
        inputALabel = "Dividend (positive integer)",
        inputBLabel = null,
        defaultA = "213",
        defaultB = null,
        hint = "Try 123, 213, 412, or 1321"
    )
}

data class Sutra(
    val id: Int,
    val number: Int,
    val sanskritName: String,
    val transliteration: String,
    val meaning: String,
    val category: SutraCategory,
    val difficulty: Difficulty,
    val summary: String,
    val whenToUse: String,
    val mentalTip: String,
    val sampleExpression: String,
    val sampleAnswer: String,
    val sampleSteps: List<VedicStep>,
    val linkedLabMethod: LabMethod? = null,
    val linkedPracticeMode: PracticeMode? = null
)

enum class PracticeMode(
    val title: String,
    val shortTitle: String,
    val subtitle: String,
    val sutraTag: String
) {
    MIXED("Mixed Mastery", "Mixed", "Random mix of all fast tricks", "All Sutras"),
    SQUARES_END_5("Squares Ending in 5", "End in 5²", "e.g. 65², 85², 115²", "Ekadhikena Purvena"),
    MULTIPLY_11("Multiply by 11", "× 11", "e.g. 47 × 11, 253 × 11", "Shift & Add"),
    NIKHILAM_100("Near 100 Products", "Near 100", "e.g. 97 × 94, 103 × 106", "Nikhilam"),
    MULTIPLY_99("Multiply by 99", "× 99", "e.g. 42 × 99, 76 × 99", "Ekanyunena Purvena"),
    LAST_SUM_10("Last Digits Sum to 10", "Sum = 10", "e.g. 43 × 47, 82 × 88", "Antyayordashake'pi"),
    YAVADUNAM("Squares Near 100", "Near 100²", "e.g. 96², 104², 89²", "Yavadunam"),
    CROSSWISE("2-Digit Crosswise", "2×2 Cross", "e.g. 34 × 26, 42 × 31", "Urdhva-Tiryagbhyam"),
    SUBTRACT_1000("Subtract from 1000", "1000 − x", "e.g. 1000 − 472", "All from 9, Last 10")
}

enum class SessionType(val title: String, val subtitle: String) {
    PRACTICE_10("Classic 10", "10 questions • untimed focus"),
    BLITZ_60("Speed Blitz", "60 seconds • max score")
}

data class PracticeQuestion(
    val prompt: String,
    val correctAnswer: Long,
    val solution: WorkedSolution,
    val mode: PracticeMode
)

data class QuestionAttempt(
    val question: PracticeQuestion,
    val userAnswer: String,
    val isCorrect: Boolean,
    val elapsedMillis: Long
)

data class QuizSummary(
    val mode: PracticeMode,
    val sessionType: SessionType,
    val totalAnswered: Int,
    val correctCount: Int,
    val bestStreak: Int,
    val avgSeconds: Double,
    val xpEarned: Int,
    val attempts: List<QuestionAttempt>
)

data class UserProgress(
    val totalXp: Int = 0,
    val currentStreakDays: Int = 0,
    val bestAnswerStreak: Int = 0,
    val totalSolved: Int = 0,
    val totalCorrect: Int = 0,
    val lastPracticeEpochDay: Long = -1L,
    val masteredSutraIds: Set<Int> = emptySet(),
    val bookmarkedSutraIds: Set<Int> = emptySet(),
    val modeCorrectCounts: Map<String, Int> = emptyMap(),
    val modeAttemptCounts: Map<String, Int> = emptyMap(),
    val darkModePreference: ThemePreference = ThemePreference.SYSTEM
) {
    val level: Int get() = (totalXp / 200) + 1
    val xpIntoLevel: Int get() = totalXp % 200
    val xpForNextLevel: Int get() = 200
    val accuracyPercent: Int
        get() = if (totalSolved == 0) 0 else ((totalCorrect * 100.0) / totalSolved).toInt()
}

enum class ThemePreference(val label: String) {
    SYSTEM("System"),
    LIGHT("Light"),
    DARK("Dark")
}
