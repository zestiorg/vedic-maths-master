package com.vedicmathsmaster.app.data

import com.vedicmathsmaster.app.model.LearningStage
import com.vedicmathsmaster.app.model.Sutra

object SutraCatalog {

    val allSutras: List<Sutra> = CoreSutrasData.items + SubRulesData.items

    val learningStages: List<LearningStage> = listOf(
        LearningStage(
            id = 1,
            title = "Stage 1 · Instant Speed Wins",
            subtitle = "Zero-stress tricks that take under 2 seconds",
            badge = "Foundation",
            lessonIds = listOf(1, 30, 31, 14, 24)
        ),
        LearningStage(
            id = 2,
            title = "Stage 2 · Core Multiplication Engine",
            subtitle = "Handle any 2×2, 3×3, near-base & sub-base product",
            badge = "Speed Engine",
            lessonIds = listOf(2, 17, 3, 35, 27)
        ),
        LearningStage(
            id = 3,
            title = "Stage 3 · Squares, Roots, % & Fractions",
            subtitle = "High-frequency exam shortcuts & mental checks",
            badge = "Exam Boost",
            lessonIds = listOf(10, 34, 28, 16, 32, 33, 15, 11)
        ),
        LearningStage(
            id = 4,
            title = "Stage 4 · Division, Sub-Rules & Algebra",
            subtitle = "Remaining rules for complete mastery",
            badge = "Mastery",
            lessonIds = listOf(4, 21, 18, 7, 5, 8, 6, 19, 26, 9, 12, 13, 20, 22, 23, 25, 29)
        )
    )

    fun byId(id: Int): Sutra? = allSutras.firstOrNull { it.id == id }
}
