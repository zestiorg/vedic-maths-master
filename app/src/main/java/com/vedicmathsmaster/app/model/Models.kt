package com.vedicmathsmaster.app.model

enum class TechniqueType(val displayName: String) {
    SUTRA("Core Rule (16 Sutras)"),
    UPASUTRA("Sub-Rule (13 Upasutras)"),
    PRACTICAL("Speed Math Shortcut")
}

enum class SutraCategory(val displayName: String) {
    MULTIPLICATION("Multiplication"),
    SQUARES("Squares & Cubes"),
    SUBTRACTION("Subtraction"),
    DIVISION("Division"),
    FRACTIONS_PERCENT("Fractions & %"),
    ALGEBRA("Equations & Algebra"),
    OBSERVATION("Roots & Checks")
}

enum class Difficulty(val displayName: String) {
    BEGINNER("Beginner"),
    INTERMEDIATE("Intermediate"),
    ADVANCED("Advanced")
}

enum class DiagramType {
    NONE,
    CROSSWISE_2X2,
    CROSSWISE_3X3,
    NIKHILAM_BASE,
    SQUARE_END_5,
    MULTIPLY_BY_11,
    BUTTERFLY_FRACTION,
    CUBE_ROOT_SPLIT,
    DUPLEX_SQUARE,
    SUBTRACT_9_10,
    PERCENT_SWAP
}

data class VedicStep(
    val title: String,
    val formula: String,
    val explanation: String
)

data class WorkedExample(
    val label: String,
    val expression: String,
    val answer: String,
    val steps: List<VedicStep>
)

data class WorkedSolution(
    val expression: String,
    val answer: String,
    val methodName: String,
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
        title = "Square Numbers Ending in 5",
        shortTitle = "End in 5²",
        subtitle = "Prefix × (Prefix + 1) | 25",
        inputALabel = "Number ending in 5",
        inputBLabel = null,
        defaultA = "75",
        defaultB = null,
        hint = "Try 25, 65, 95, 115, or 195"
    ),
    NIKHILAM_BASE(
        title = "Multiply Near 10 / 100 / 1000",
        shortTitle = "Near Base",
        subtitle = "Deviation cross-add & product",
        inputALabel = "First number",
        inputBLabel = "Second number",
        defaultA = "97",
        defaultB = "94",
        hint = "Try 97 × 94, 104 × 107, or 996 × 992"
    ),
    SUB_BASE_MULTIPLY(
        title = "Multiply Near 20 / 30 / 50 / 200",
        shortTitle = "Sub-Base",
        subtitle = "Proportionately scaled base multiply",
        inputALabel = "First number",
        inputBLabel = "Second number",
        defaultA = "48",
        defaultB = "46",
        hint = "Try 48 × 46, 52 × 54, 29 × 27, or 198 × 194"
    ),
    CROSSWISE_2X2(
        title = "2-Digit × 2-Digit Crosswise",
        shortTitle = "2×2 Cross",
        subtitle = "3-step one-line multiplication",
        inputALabel = "First 2-digit number",
        inputBLabel = "Second 2-digit number",
        defaultA = "43",
        defaultB = "27",
        hint = "Try any pair from 10 to 99"
    ),
    CROSSWISE_3X3(
        title = "3-Digit × 3-Digit Crosswise",
        shortTitle = "3×3 Cross",
        subtitle = "5-step vertical & crosswise pattern",
        inputALabel = "First 3-digit number",
        inputBLabel = "Second 3-digit number",
        defaultA = "123",
        defaultB = "231",
        hint = "Try any pair from 100 to 999"
    ),
    DUPLEX_SQUARE(
        title = "Square Any 2-Digit Number",
        shortTitle = "Any 2D²",
        subtitle = "a² | 2ab | b² duplex method",
        inputALabel = "2-digit number (10–99)",
        inputBLabel = null,
        defaultA = "37",
        defaultB = null,
        hint = "Try 24, 37, 68, or 83"
    ),
    MULTIPLY_BY_11(
        title = "Multiply Any Number by 11",
        shortTitle = "× 11",
        subtitle = "Add adjacent digits right to left",
        inputALabel = "Any whole number",
        inputBLabel = null,
        defaultA = "352",
        defaultB = null,
        hint = "Try 43, 78, 352, or 4685"
    ),
    MULTIPLY_BY_NINES(
        title = "Multiply by 9, 99, 999…",
        shortTitle = "× 99…",
        subtitle = "One less & 9's complement",
        inputALabel = "Number",
        inputBLabel = "Count of 9s (1–5)",
        defaultA = "74",
        defaultB = "2",
        hint = "Try 74 with 2 nines (74 × 99)"
    ),
    MULTIPLY_BY_5_25_125(
        title = "Fast Multiply by 5, 25, or 125",
        shortTitle = "× 5/25/125",
        subtitle = "Divide by 2, 4, or 8 & shift zeros",
        inputALabel = "Number",
        inputBLabel = "Multiplier (5, 25, or 125)",
        defaultA = "68",
        defaultB = "25",
        hint = "Try 68 × 25, 48 × 5, or 32 × 125"
    ),
    LAST_DIGITS_SUM_10(
        title = "Same Prefix, Last Digits = 10",
        shortTitle = "Sum = 10",
        subtitle = "Fast special-case multiplication",
        inputALabel = "First number",
        inputBLabel = "Second number",
        defaultA = "63",
        defaultB = "67",
        hint = "Try 42 × 48, 74 × 76, or 113 × 117"
    ),
    YAVADUNAM_SQUARE(
        title = "Square Near 100",
        shortTitle = "Near 100²",
        subtitle = "Add deviation, attach deviation²",
        inputALabel = "Number near 100 (50–150)",
        inputBLabel = null,
        defaultA = "96",
        defaultB = null,
        hint = "Try 88, 94, 98, 103, or 109"
    ),
    SUBTRACT_FROM_POWER_10(
        title = "Subtract from 10ⁿ (No Borrow)",
        shortTitle = "10ⁿ − x",
        subtitle = "All from 9, last non-zero from 10",
        inputALabel = "Number to subtract",
        inputBLabel = null,
        defaultA = "472",
        defaultB = null,
        hint = "Try 36, 472, 3489, or 5200"
    ),
    SQUARE_ROOT(
        title = "Exact Square Root",
        shortTitle = "√n",
        subtitle = "Pairing & last-digit observation",
        inputALabel = "Perfect square (up to 99²)",
        inputBLabel = null,
        defaultA = "2025",
        defaultB = null,
        hint = "Try 529, 1296, 2025, 4096, or 7569"
    ),
    CUBE_ROOT(
        title = "Exact Cube Root",
        shortTitle = "∛n",
        subtitle = "Split last 3 digits & swap map",
        inputALabel = "Perfect cube (up to 99³)",
        inputBLabel = null,
        defaultA = "19683",
        defaultB = null,
        hint = "Try 1728, 12167, 19683, or 110592"
    ),
    DIVIDE_BY_9(
        title = "Fast Division by 9",
        shortTitle = "÷ 9",
        subtitle = "Running cumulative digit sums",
        inputALabel = "Dividend",
        inputBLabel = null,
        defaultA = "213",
        defaultB = null,
        hint = "Try 123, 213, 412, or 1321"
    ),
    PERCENT_SHORTCUT(
        title = "Mental Percentage Shortcut",
        shortTitle = "P% of N",
        subtitle = "Split into 10%, 5%, 1% (or swap!)",
        inputALabel = "Percent (P)",
        inputBLabel = "Number (N)",
        defaultA = "15",
        defaultB = "240",
        hint = "Try 15% of 240, 16% of 25, or 35% of 80"
    ),
    BUTTERFLY_FRACTION(
        title = "Butterfly Fraction Addition",
        shortTitle = "Fractions",
        subtitle = "Cross-multiply & simplify in 1 line",
        inputALabel = "First fraction (e.g. 2/3)",
        inputBLabel = "Second fraction (e.g. 3/5)",
        defaultA = "2/3",
        defaultB = "3/5",
        hint = "Format: numerator/denominator (e.g. 2/3 + 3/5)"
    )
}

data class Sutra(
    val id: Int,
    val number: Int,
    val type: TechniqueType,
    val title: String,
    val traditionalName: String,
    val shortSummary: String,
    val category: SutraCategory,
    val difficulty: Difficulty,
    val howItWorks: String,
    val whenToUse: String,
    val whenNotToUse: String,
    val mentalTip: String,
    val commonMistakes: List<String>,
    val diagramType: DiagramType = DiagramType.NONE,
    val examples: List<WorkedExample>,
    val linkedLabMethod: LabMethod? = null,
    val linkedPracticeMode: PracticeMode? = null
)

data class LearningStage(
    val id: Int,
    val title: String,
    val subtitle: String,
    val badge: String,
    val lessonIds: List<Int>
)

enum class PracticeMode(
    val title: String,
    val shortTitle: String,
    val subtitle: String,
    val skillTag: String
) {
    MIXED("Mixed Mastery", "Mixed", "Random mix of speed math tricks", "All Skills"),
    TABLES_12_20("Tables 12 to 20", "Tables", "Build rock-solid recall (12–20 × 2–9)", "Tables"),
    SQUARES_11_30("Squares 11 to 30", "11–30²", "Essential exam squares memorized fast", "Squares"),
    SQUARES_END_5("Squares Ending in 5", "End in 5²", "e.g. 65², 85², 115²", "Prefix × Next"),
    MULTIPLY_11("Multiply by 11", "× 11", "e.g. 47 × 11, 253 × 11", "Shift & Add"),
    MULTIPLY_5_25("Multiply by 5 & 25", "× 5 / 25", "e.g. 68 × 25, 46 × 5", "Halve & Shift"),
    NIKHILAM_100("Near 100 Products", "Near 100", "e.g. 97 × 94, 103 × 106", "Base Method"),
    SUB_BASE_50("Near 50 Products", "Near 50", "e.g. 48 × 46, 52 × 54", "Half Base 100"),
    MULTIPLY_99("Multiply by 99", "× 99", "e.g. 42 × 99, 76 × 99", "9's Complement"),
    LAST_SUM_10("Last Digits Sum to 10", "Sum = 10", "e.g. 43 × 47, 82 × 88", "Same Prefix"),
    YAVADUNAM("Squares Near 100", "Near 100²", "e.g. 96², 104², 89²", "Deficiency²"),
    CROSSWISE("2-Digit Crosswise", "2×2 Cross", "e.g. 34 × 26, 42 × 31", "Crosswise"),
    SUBTRACT_1000("Subtract from 1000", "1000 − x", "e.g. 1000 − 472", "All 9, Last 10"),
    SQUARE_ROOT("Exact Square Roots", "√n", "e.g. √2025, √1296", "Observation"),
    CUBE_ROOT("Exact Cube Roots", "∛n", "e.g. ∛19683, ∛12167", "Last-Digit Swap"),
    PERCENT_QUICK("Quick Percentages", "P% of N", "e.g. 15% of 240, 25% of 68", "Split & Swap")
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
