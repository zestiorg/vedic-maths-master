package com.vedicmathsmaster.app.data

import com.vedicmathsmaster.app.model.Difficulty
import com.vedicmathsmaster.app.model.LabMethod
import com.vedicmathsmaster.app.model.PracticeMode
import com.vedicmathsmaster.app.model.Sutra
import com.vedicmathsmaster.app.model.SutraCategory
import com.vedicmathsmaster.app.model.VedicStep

object SutraCatalog {

    val allSutras: List<Sutra> = listOf(
        Sutra(
            id = 1, number = 1,
            sanskritName = "एकाधिकेन पूर्वेण",
            transliteration = "Ekadhikena Purvena",
            meaning = "By one more than the previous one",
            category = SutraCategory.SQUARES,
            difficulty = Difficulty.BEGINNER,
            summary = "Instantly square any number ending in 5 and convert fractions like 1/19 into repeating decimals.",
            whenToUse = "When squaring 25, 45, 75, 115, or multiplying numbers with matching prefixes whose last digits sum to 10.",
            mentalTip = "Multiply the prefix by the next integer, then snap '25' onto the end.",
            sampleExpression = "75²",
            sampleAnswer = "5625",
            sampleSteps = listOf(
                VedicStep("Split 75", "7 | 5", "Separate leading 7 from trailing 5."),
                VedicStep("One more than 7", "7 × 8 = 56", "Multiply prefix by prefix + 1."),
                VedicStep("Append 25", "56 | 25 = 5625", "5² is always 25.")
            ),
            linkedLabMethod = LabMethod.SQUARE_ENDING_5,
            linkedPracticeMode = PracticeMode.SQUARES_END_5
        ),
        Sutra(
            id = 2, number = 2,
            sanskritName = "निखिलं नवतश्चरमं दशतः",
            transliteration = "Nikhilam Navatashcaramam Dashatah",
            meaning = "All from 9 and the last from 10",
            category = SutraCategory.MULTIPLICATION,
            difficulty = Difficulty.BEGINNER,
            summary = "Lightning-fast multiplication of numbers close to 10, 100, or 1000, and zero-borrow subtraction from powers of 10.",
            whenToUse = "Products like 97 × 94, 104 × 107, or subtractions like 1000 − 472.",
            mentalTip = "Subtract every digit from 9, and only the last non-zero digit from 10.",
            sampleExpression = "97 × 94",
            sampleAnswer = "9118",
            sampleSteps = listOf(
                VedicStep("Deviations from 100", "97 → −3,  94 → −6", "Find how far each number is from 100."),
                VedicStep("Cross-subtract", "97 − 6 = 91", "Or 94 − 3 = 91 (same left part!)."),
                VedicStep("Multiply deviations", "(−3) × (−6) = 18", "Combine: 91 | 18 = 9118.")
            ),
            linkedLabMethod = LabMethod.NIKHILAM_BASE,
            linkedPracticeMode = PracticeMode.NIKHILAM_100
        ),
        Sutra(
            id = 3, number = 3,
            sanskritName = "ऊर्ध्वतिर्यग्भ्याम्",
            transliteration = "Urdhva-Tiryagbhyam",
            meaning = "Vertically and crosswise",
            category = SutraCategory.MULTIPLICATION,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "The universal one-line multiplication formula that works for any pair of numbers of any length.",
            whenToUse = "General 2×2 or 3×3 multiplication when no special base shortcut fits.",
            mentalTip = "Pattern for 2×2: Right vertical → Cross X → Left vertical.",
            sampleExpression = "43 × 27",
            sampleAnswer = "1161",
            sampleSteps = listOf(
                VedicStep("Right vertical", "3 × 7 = 21", "Write 1, carry 2."),
                VedicStep("Crosswise", "(4×7) + (3×2) + 2 = 36", "Write 6, carry 3."),
                VedicStep("Left vertical", "(4×2) + 3 = 11", "Final answer: 1161.")
            ),
            linkedLabMethod = LabMethod.CROSSWISE_2X2,
            linkedPracticeMode = PracticeMode.CROSSWISE
        ),
        Sutra(
            id = 4, number = 4,
            sanskritName = "परावर्त्य योजयेत्",
            transliteration = "Paravartya Yojayet",
            meaning = "Transpose and apply",
            category = SutraCategory.DIVISION,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Simplifies algebraic division and linear equations by flipping signs (transposing) of divisor coefficients.",
            whenToUse = "Dividing by numbers just above 10/100 (like 12 or 103) and solving ax + b = cx + d.",
            mentalTip = "To solve ax + b = cx + d, jump straight to x = (d − b) / (a − c).",
            sampleExpression = "5x + 3 = 2x + 15",
            sampleAnswer = "x = 4",
            sampleSteps = listOf(
                VedicStep("Transpose constants", "15 − 3 = 12", "Move +3 across as −3."),
                VedicStep("Transpose x terms", "5 − 2 = 3", "Move +2x across as −2x."),
                VedicStep("Apply division", "x = 12 ÷ 3 = 4", "One clean mental step!")
            ),
            linkedLabMethod = LabMethod.DIVIDE_BY_9
        ),
        Sutra(
            id = 5, number = 5,
            sanskritName = "शून्यं साम्यसमुच्चये",
            transliteration = "Shunyam Samyasamuccaye",
            meaning = "When the sum is the same, that sum is zero",
            category = SutraCategory.ALGEBRA,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Spotting identical sums across terms lets you solve tricky equations by inspection in seconds.",
            whenToUse = "Equations like (x + 2) + (x + 5) = 0 or matching numerator/denominator sums.",
            mentalTip = "If the same factor or sum appears on both sides, set that common sum to 0.",
            sampleExpression = "(x+3)(x+4) = (x+2)(x+5)",
            sampleAnswer = "x = −3.5",
            sampleSteps = listOf(
                VedicStep("Compare factor sums", "3 + 4 = 7,  2 + 5 = 7", "Wait — here constant products differ: 12 vs 10."),
                VedicStep("In 2(x+3) + 3(x+3) = 0", "Common term: x + 3", "Set x + 3 = 0 directly."),
                VedicStep("Result", "x = −3", "No need to expand parentheses!")
            )
        ),
        Sutra(
            id = 6, number = 6,
            sanskritName = "आनुरूप्ये शून्यमन्यत्",
            transliteration = "Anurupye Shunyamanyat",
            meaning = "If one is in ratio, the other is zero",
            category = SutraCategory.ALGEBRA,
            difficulty = Difficulty.ADVANCED,
            summary = "Solve 2-variable linear systems instantly when coefficients share the exact ratio of the constants.",
            whenToUse = "Systems like 3x + 4y = 12 and 5x + 8y = 24 where 4/8 = 12/24.",
            mentalTip = "Spot the matching ratio column, set the other variable to 0, and divide!",
            sampleExpression = "3x+4y=12, 5x+8y=24",
            sampleAnswer = "x = 0, y = 3",
            sampleSteps = listOf(
                VedicStep("Check ratios", "y coeff: 4/8 = 1/2", "Constant ratio: 12/24 = 1/2 (MATCH!)."),
                VedicStep("Set other variable to 0", "x = 0", "By the sutra, x drops out immediately."),
                VedicStep("Solve for y", "4y = 12 → y = 3", "Verified in both equations!")
            )
        ),
        Sutra(
            id = 7, number = 7,
            sanskritName = "संकलनव्यवकलनाभ्याम्",
            transliteration = "Sankalana-Vyavakalanabhyam",
            meaning = "By addition and by subtraction",
            category = SutraCategory.ALGEBRA,
            difficulty = Difficulty.BEGINNER,
            summary = "When x and y coefficients are swapped between two equations, add them and subtract them instead of eliminating.",
            whenToUse = "Symmetric systems like 15x + 17y = 49 and 17x + 15y = 47.",
            mentalTip = "Add both equations for (x + y), subtract both for (x − y).",
            sampleExpression = "15x+17y=49, 17x+15y=47",
            sampleAnswer = "x = 1, y = 2",
            sampleSteps = listOf(
                VedicStep("Add equations", "32x + 32y = 96", "Divide by 32 → x + y = 3."),
                VedicStep("Subtract equations", "2x − 2y = −2", "Divide by 2 → x − y = −1."),
                VedicStep("Average to finish", "x = 1, y = 2", "Add & halve for x; subtract & halve for y.")
            )
        ),
        Sutra(
            id = 8, number = 8,
            sanskritName = "पूरणापूरणाभ्याम्",
            transliteration = "Puranapuranabhyam",
            meaning = "By the completion or non-completion",
            category = SutraCategory.SQUARES,
            difficulty = Difficulty.INTERMEDIATE,
            summary = "Complete the square (or cube) effortlessly when solving quadratic or cubic equations, and in rapid mental rounding.",
            whenToUse = "Quadratics like x² + 6x = 7, or adding 49 + 27 as 50 + 26.",
            mentalTip = "Add (half the x-coefficient)² to both sides to snap into a clean square.",
            sampleExpression = "x² + 6x = 7",
            sampleAnswer = "x = 1 or −7",
            sampleSteps = listOf(
                VedicStep("Complete the square", "Add (6/2)² = 9 to both sides", "x² + 6x + 9 = 16."),
                VedicStep("Rewrite as square", "(x + 3)² = 16", "Take square root of both sides."),
                VedicStep("Solve", "x + 3 = ±4 → x = 1 or −7", "Clean mental arithmetic.")
            )
        ),
        Sutra(
            id = 9, number = 9,
            sanskritName = "चलनकलनाभ्याम्",
            transliteration = "Chalana-Kalanabhyam",
            meaning = "Differences and similarities",
            category = SutraCategory.ALGEBRA,
            difficulty = Difficulty.ADVANCED,
            summary = "Connects roots of polynomials to their derivatives and explains sequential differences in factoring.",
            whenToUse = "Finding repeated roots of quadratics and factorizing trinomials via coefficient checks.",
            mentalTip = "For ax² + bx + c = 0, discriminant D = √(b² − 4ac) equals 2ax + b.",
            sampleExpression = "x² − 6x + 9 = 0",
            sampleAnswer = "x = 3 (double)",
            sampleSteps = listOf(
                VedicStep("Take first difference", "2x − 6 = 0", "Matches the derivative directly."),
                VedicStep("Solve linear step", "x = 3", "Check 3² − 18 + 9 = 0!"),
                VedicStep("Confirm", "Double root at x = 3", "Zero discriminant verified.")
            )
        ),
        Sutra(
            id = 10, number = 10,
            sanskritName = "यावदूनम्",
            transliteration = "Yavadunam",
            meaning = "Whatever the extent of its deficiency",
            category = SutraCategory.SQUARES,
            difficulty = Difficulty.BEGINNER,
            summary = "Square numbers near 100 or 1000 instantly: adjust by the deviation, then attach the deviation squared.",
            whenToUse = "Squares like 96², 88², 104², 997².",
            mentalTip = "For 96²: deficiency is 4 → (96 − 4) | 4² → 9216.",
            sampleExpression = "96²",
            sampleAnswer = "9216",
            sampleSteps = listOf(
                VedicStep("Deficiency from 100", "96 − 100 = −4", "4 below the base 100."),
                VedicStep("Subtract again", "96 − 4 = 92", "Left part is 92."),
                VedicStep("Square deficiency", "(−4)² = 16", "Combine: 92 | 16 = 9216.")
            ),
            linkedLabMethod = LabMethod.YAVADUNAM_SQUARE,
            linkedPracticeMode = PracticeMode.YAVADUNAM
        ),
        Sutra(
            id = 11, number = 11,
            sanskritName = "व्यष्टिसमष्टिः",
            transliteration = "Vyashtisamashtih",
            meaning = "Part and whole",
            category = SutraCategory.OBSERVATION,
            difficulty = Difficulty.BEGINNER,
            summary = "Find averages by picking a convenient middle guess and averaging only the tiny deviations.",
            whenToUse = "Fast mental averages of clustered marks, prices, or scores.",
            mentalTip = "Pick a round anchor (e.g. 80), average the ± offsets, and add back to 80.",
            sampleExpression = "Avg(78, 82, 85, 79)",
            sampleAnswer = "81",
            sampleSteps = listOf(
                VedicStep("Choose anchor", "Anchor = 80", "Offsets: −2, +2, +5, −1."),
                VedicStep("Sum tiny offsets", "−2 + 2 + 5 − 1 = +4", "Divide by 4 items → +1."),
                VedicStep("Adjust anchor", "80 + 1 = 81", "No large sums needed!")
            )
        ),
        Sutra(
            id = 12, number = 12,
            sanskritName = "शेषाण्यङ्केन चरमेण",
            transliteration = "Sheshanyankena Charamena",
            meaning = "The remainders by the last digit",
            category = SutraCategory.DIVISION,
            difficulty = Difficulty.ADVANCED,
            summary = "Generates repeating decimal expansions of fractions like 1/7, 1/13, and 1/19 using remainders.",
            whenToUse = "Converting unit fractions into long decimal cycles quickly.",
            mentalTip = "For 1/7, multiply remainders by 3 to step through 1 → 4 → 2 → 8 → 5 → 7.",
            sampleExpression = "1 ÷ 7",
            sampleAnswer = "0.142857…",
            sampleSteps = listOf(
                VedicStep("Start with 10 ÷ 7", "1 R 3", "First decimal digit is 1."),
                VedicStep("Carry remainders", "30→4 R2, 20→2 R6, 60→8 R4", "Keep continuing the remainder loop."),
                VedicStep("Cycle repeats", "0.142857…", "Same 6 digits repeat forever.")
            )
        ),
        Sutra(
            id = 13, number = 13,
            sanskritName = "सोपान्त्यद्वयमन्त्यम्",
            transliteration = "Sopantyadvayamantyam",
            meaning = "The ultimate and twice the penultimate",
            category = SutraCategory.ALGEBRA,
            difficulty = Difficulty.ADVANCED,
            summary = "Solves specialized fractional equations like 1/(AB) + 1/(AC) = 1/(AD) + 1/(AE) in one line.",
            whenToUse = "When denominators form an arithmetic progression in rational equations.",
            mentalTip = "Set Ultimate + 2 × Penultimate = 0 for instant linear solutions.",
            sampleExpression = "x-progression fraction",
            sampleAnswer = "Instant linear root",
            sampleSteps = listOf(
                VedicStep("Spot AP denominators", "x+2, x+3, x+4, x+5", "Factors march in equal steps."),
                VedicStep("Apply formula", "U + 2P = 0", "Combine the last and twice the second-last."),
                VedicStep("Finish mentally", "Solve simple ax + b = 0", "Skips multiplying huge polynomials.")
            )
        ),
        Sutra(
            id = 14, number = 14,
            sanskritName = "एकन्यूनेन पूर्वेण",
            transliteration = "Ekanyunena Purvena",
            meaning = "By one less than the previous one",
            category = SutraCategory.MULTIPLICATION,
            difficulty = Difficulty.BEGINNER,
            summary = "Instant multiplication by 9, 99, 999, 9999… by subtracting 1 and taking the 9's complement.",
            whenToUse = "Products like 74 × 99, 368 × 999, or 52 × 99.",
            mentalTip = "Left = n − 1. Right = subtract each digit of Left from 9.",
            sampleExpression = "74 × 99",
            sampleAnswer = "7326",
            sampleSteps = listOf(
                VedicStep("One less than 74", "74 − 1 = 73", "Left part is 73."),
                VedicStep("9's complement", "99 − 73 = 26", "9−7 = 2, 9−3 = 6."),
                VedicStep("Combine", "73 | 26 = 7326", "Solved in under 2 seconds!")
            ),
            linkedLabMethod = LabMethod.MULTIPLY_BY_NINES,
            linkedPracticeMode = PracticeMode.MULTIPLY_99
        ),
        Sutra(
            id = 15, number = 15,
            sanskritName = "गुणितसमुच्चयः",
            transliteration = "Gunitasamuccayah",
            meaning = "The product of the sum equals the sum of the product",
            category = SutraCategory.OBSERVATION,
            difficulty = Difficulty.BEGINNER,
            summary = "Powerful digital-root / coefficient-sum check to verify multiplications and factorizations in seconds.",
            whenToUse = "Double-checking large products mentally before committing to an answer.",
            mentalTip = "Digit sum(A) × Digit sum(B) ≡ Digit sum(A × B) (mod 9).",
            sampleExpression = "Check 47 × 32 = 1504",
            sampleAnswer = "Verified ✓",
            sampleSteps = listOf(
                VedicStep("Digit roots of inputs", "4+7=11→2,  3+2=5", "2 × 5 = 10 → digital root 1."),
                VedicStep("Digit root of answer", "1+5+0+4 = 10 → 1", "Matches!"),
                VedicStep("Quick confidence", "1 == 1 ✓", "Catches arithmetic slips instantly.")
            )
        ),
        Sutra(
            id = 16, number = 16,
            sanskritName = "गुणकसमुच्चयः",
            transliteration = "Gunakasamuccayah",
            meaning = "The factors of the sum equal the sum of the factors",
            category = SutraCategory.OBSERVATION,
            difficulty = Difficulty.BEGINNER,
            summary = "Includes Vilokanam (by mere observation) — extract exact cube roots and square roots at a glance!",
            whenToUse = "Finding ∛19683, ∛12167, or verifying polynomial factorizations.",
            mentalTip = "Cube root endings swap only for 2↔8 and 3↔7; all other digits stay the same!",
            sampleExpression = "∛19683",
            sampleAnswer = "27",
            sampleSteps = listOf(
                VedicStep("Group last 3 digits", "19 | 683", "Split from the right."),
                VedicStep("Ones digit", "Ends in 3 → 7", "Because 7³ = 343 ends in 3."),
                VedicStep("Tens digit", "2³=8 ≤ 19 < 27=3³", "Tens digit is 2 → answer is 27.")
            ),
            linkedLabMethod = LabMethod.CUBE_ROOT
        )
    )

    fun byId(id: Int): Sutra? = allSutras.firstOrNull { it.id == id }
}
