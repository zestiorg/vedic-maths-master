package com.vedicmathsmaster.app.data

import com.vedicmathsmaster.app.model.DiagramType
import com.vedicmathsmaster.app.model.Difficulty
import com.vedicmathsmaster.app.model.LabMethod
import com.vedicmathsmaster.app.model.PracticeMode
import com.vedicmathsmaster.app.model.Sutra
import com.vedicmathsmaster.app.model.SutraCategory
import com.vedicmathsmaster.app.model.TechniqueType
import com.vedicmathsmaster.app.model.VedicStep
import com.vedicmathsmaster.app.model.WorkedExample

object SubRulesData {
    val items: List<Sutra> = listOf(
        // === 13 UPASUTRAS (Sub-Rules) ===
        Sutra(
            id = 17, number = 1, type = TechniqueType.UPASUTRA,
            title = "Sub-Base Multiply (Near 20, 30, 50, 200)",
            traditionalName = "Anurupyena (Proportionately)",
            shortSummary = "Extend the base method to ANY working base like 50, 20, 30, or 200 by simply scaling the left side!",
            category = SutraCategory.MULTIPLICATION, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "Near 50 (half of 100): cross-add gaps from 50, halve the left part, then attach the 2-digit gap product. Near 200: double the left part.",
            whenToUse = "48 × 46, 52 × 54, 198 × 194, 29 × 27 — covers HUGE gaps where 100 is too far.",
            whenNotToUse = "If numbers are already within 10 of 100 or 1000, use direct base 100/1000 (no scaling step).",
            mentalTip = "For base 50, just halve the cross-sum (or double for 200) and pad 2 digits on the right.",
            commonMistakes = listOf("Forgetting to multiply/divide the LEFT part by the ratio (e.g., forgetting to halve for base 50)."),
            diagramType = DiagramType.NIKHILAM_BASE,
            examples = listOf(
                WorkedExample("Near 50", "48 × 46", "2208", listOf(
                    VedicStep("Gaps from 50", "−2 and −4", "Working base 50 = 100 ÷ 2."),
                    VedicStep("Cross-add & halve", "(48−4) ÷ 2 = 44 ÷ 2 = 22", "Scale left part by 1/2."),
                    VedicStep("Gap product", "(−2)×(−4) = 08", "Combine: 22 | 08 = 2208.")
                )),
                WorkedExample("Near 200", "204 × 206", "42024", listOf(
                    VedicStep("Gaps from 200", "+4 and +6", "Working base 200 = 2 × 100."),
                    VedicStep("Cross-add & double", "(204+6) × 2 = 420", "Scale left part by 2."),
                    VedicStep("Gap product", "4 × 6 = 24", "Combine: 420 | 24 = 42024.")
                ))
            ),
            linkedLabMethod = LabMethod.SUB_BASE_MULTIPLY,
            linkedPracticeMode = PracticeMode.SUB_BASE_50
        ),
        Sutra(
            id = 18, number = 2, type = TechniqueType.UPASUTRA,
            title = "Remainder Stays (Special Factor Split)",
            traditionalName = "Shishyate Sheshasamjnah",
            shortSummary = "Solve problems by tracking only the remainder after dividing out convenient multiples.",
            category = SutraCategory.DIVISION, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "Reduce each term by its remainder mod the divisor before multiplying or adding — keeps numbers tiny.",
            whenToUse = "Fast remainder / modular arithmetic questions like 'What is (47 × 53) mod 9?'",
            whenNotToUse = "When the full exact quotient is required.",
            mentalTip = "Multiply remainders instead of giant numbers: 47 mod 9 = 2, 53 mod 9 = 8 → 16 mod 9 = 7!",
            commonMistakes = listOf("Leaving a negative remainder without adding the divisor back."),
            examples = listOf(
                WorkedExample("Fast Remainder", "(47 × 53) mod 9", "7", listOf(
                    VedicStep("Replace with remainders", "47→2,  53→8", "Digit sums!"),
                    VedicStep("Multiply & reduce", "2 × 8 = 16 → 7", "Answer in 2 seconds.")
                ))
            )
        ),
        Sutra(
            id = 19, number = 3, type = TechniqueType.UPASUTRA,
            title = "First by First, Last by Last (Quick Factoring)",
            traditionalName = "Adyamadyenantyamantyena",
            shortSummary = "Factor quadratics mentally by matching the leading term pair and the constant pair.",
            category = SutraCategory.ALGEBRA, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "Split ax² into first-term factors and c into last-term factors so the cross sum equals bx.",
            whenToUse = "Fast mental factorization of ax² + bx + c.",
            whenNotToUse = "When discriminant b² − 4ac isn't a perfect square.",
            mentalTip = "Check the outer + inner product sum mentally until it matches the middle term.",
            commonMistakes = listOf("Missing minus signs when c is positive and b is negative (both factors negative)."),
            examples = listOf(
                WorkedExample("Factor Trinomial", "2x² + 7x + 3", "(2x+1)(x+3)", listOf(
                    VedicStep("First & last pairs", "2x·x and 1·3", "Cross check: 2x·3 + 1·x = 7x!"),
                    VedicStep("Write factors", "(2x + 1)(x + 3)", "Verified.")
                ))
            )
        ),
        Sutra(
            id = 20, number = 4, type = TechniqueType.UPASUTRA,
            title = "Fractions ending in 19, 29, 39 (Multiply Shortcut)",
            traditionalName = "Kevalaih Saptakam Gunyat",
            shortSummary = "Generate repeating decimals of 1/19, 1/29, 1/39 from RIGHT to LEFT using a single multiplier!",
            category = SutraCategory.DIVISION, difficulty = Difficulty.ADVANCED,
            howItWorks = "For 1/19 (multiplier = 2), start with 1 at the far right and keep doubling leftwards (carrying tens).",
            whenToUse = "Cool number-sense mastery for denominators ending in 9.",
            whenNotToUse = "Skip for quick everyday calculations where 1/19 ≈ 5.26% suffices.",
            mentalTip = "1/19 ≈ 0.0526 — memorize the approximation for exam speed!",
            commonMistakes = listOf("Working left to right instead of right to left when using the doubling trick."),
            examples = listOf(
                WorkedExample("1/19 Right-to-Left", "1 ÷ 19", "0.052631…", listOf(
                    VedicStep("Start at 1, ×2 left", "…6 → 3(c1) → 1 → 0.0526…", "Every step doubles the previous digit.")
                ))
            )
        ),
        Sutra(
            id = 21, number = 5, type = TechniqueType.UPASUTRA,
            title = "Osculation Divisibility Check (7, 13, 19)",
            traditionalName = "Veshtanam",
            shortSummary = "Test divisibility by tough primes like 7, 13, 17, and 19 without doing long division!",
            category = SutraCategory.DIVISION, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "To check ÷19, repeatedly drop the last digit and add 2× it to the rest. To check ÷7, subtract 2× the last digit.",
            whenToUse = "Simplifying fractions and eliminating options in speed tests.",
            whenNotToUse = "If the number is already small enough to divide directly in your head.",
            mentalTip = "Keep the cheat sheet handy in the Tables → Rules tab!",
            commonMistakes = listOf("Mixing up add vs subtract (÷7 subtracts 2×last; ÷19 adds 2×last)."),
            examples = listOf(
                WorkedExample("Test ÷ 7", "Is 343 ÷ 7?", "Yes ✓", listOf(
                    VedicStep("Drop 3, subtract 2×3", "34 − 6 = 28", "28 = 4 × 7 → divisible!")
                )),
                WorkedExample("Test ÷ 19", "Is 266 ÷ 19?", "Yes ✓", listOf(
                    VedicStep("Drop 6, add 2×6", "26 + 12 = 38", "38 = 2 × 19 → divisible!")
                ))
            )
        ),
        Sutra(
            id = 22, number = 6, type = TechniqueType.UPASUTRA,
            title = "Lessen by Deficiency (Cube & Square Adjust)",
            traditionalName = "Yavadunam Tavadunam",
            shortSummary = "Companion rule to Near-100 Squares: shift the number by its exact gap before squaring or cubing.",
            category = SutraCategory.SQUARES, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "Whatever you're short of (or over) the base, adjust the number by that exact amount again, then pair with its power.",
            whenToUse = "Near-1000 squares like 994² = 988036 in 2 seconds!",
            whenNotToUse = "When gap is large (over 20 from base).",
            mentalTip = "994²: 6 below 1000 → 988 | 036 = 988036.",
            commonMistakes = listOf("Padding only 2 zeros instead of 3 for base 1000."),
            examples = listOf(
                WorkedExample("Base 1000 Square", "994²", "988036", listOf(
                    VedicStep("Gap = −6", "994 − 6 = 988", "Left part."),
                    VedicStep("Pad 3 digits", "6² = 036", "Result: 988036.")
                ))
            ),
            linkedLabMethod = LabMethod.YAVADUNAM_SQUARE
        ),
        Sutra(
            id = 23, number = 7, type = TechniqueType.UPASUTRA,
            title = "Square Near 1000 & Higher Bases",
            traditionalName = "Yavadunam Tavadunikritya Varga cha Yojayet",
            shortSummary = "Full formula: (Base + d)² = (Base + 2d) | d² — works cleanly for 10, 100, 1000, and beyond.",
            category = SutraCategory.SQUARES, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "Always maintain exact digit width equal to the base's trailing zeros.",
            whenToUse = "Impressive 3-digit & 4-digit squares like 1012² = 1024144.",
            whenNotToUse = "For arbitrary 2-digit numbers like 37², use Duplex Square.",
            mentalTip = "1012² → 1024 | 144 = 1,024,144!",
            commonMistakes = listOf("Wrong zero padding on the right block."),
            examples = listOf(
                WorkedExample("4-Digit Square", "1012²", "1024144", listOf(
                    VedicStep("Gap = +12", "1012 + 12 = 1024", "Base 1000 → 3 digits right."),
                    VedicStep("Attach 12²", "1024 | 144", "Result: 1,024,144.")
                ))
            ),
            linkedLabMethod = LabMethod.YAVADUNAM_SQUARE
        ),
        Sutra(
            id = 24, number = 8, type = TechniqueType.UPASUTRA,
            title = "Same Prefix, Last Digits Sum to 10",
            traditionalName = "Antyayordashake'pi",
            shortSummary = "Generalizes the 'ends in 5' trick: multiply ANY pair like 43×47, 82×88, or 111×119 in under 2 seconds!",
            category = SutraCategory.MULTIPLICATION, difficulty = Difficulty.BEGINNER,
            howItWorks = "When leading digits match and ones digits sum to 10: Left = prefix × (prefix + 1). Right = product of the two ones digits (always 2 digits!).",
            whenToUse = "Any pair ending in 1&9, 2&8, 3&7, 4&6, or 5&5 with the same tens/hundreds prefix.",
            whenNotToUse = "Don't force it if the ones digits don't sum to 10.",
            mentalTip = "Instant trigger: see 72 × 78 → think '7×8=56, 2×8=16 → 5616!'",
            commonMistakes = listOf("Forgetting the leading zero on 1 × 9 = 09 (41 × 49 = 2009, NOT 209)."),
            diagramType = DiagramType.SQUARE_END_5,
            examples = listOf(
                WorkedExample("Easy", "43 × 47", "2021", listOf(
                    VedicStep("Check sum = 10", "3 + 7 = 10, prefix 4", "Pattern fits!"),
                    VedicStep("Prefix × next", "4 × 5 = 20", "Left part."),
                    VedicStep("Ones product", "3 × 7 = 21", "Combine: 2021.")
                )),
                WorkedExample("Zero-Pad Trap", "61 × 69", "4209", listOf(
                    VedicStep("Prefix × next", "6 × 7 = 42", "Left part."),
                    VedicStep("Ones product (2 digits)", "1 × 9 = 09", "Combine: 4209!")
                )),
                WorkedExample("3-Digit Pair", "112 × 118", "13216", listOf(
                    VedicStep("Prefix 11 × 12", "132", "Left part."),
                    VedicStep("Ones product", "2 × 8 = 16", "Combine: 13216.")
                ))
            ),
            linkedLabMethod = LabMethod.LAST_DIGITS_SUM_10,
            linkedPracticeMode = PracticeMode.LAST_SUM_10
        ),
        Sutra(
            id = 25, number = 9, type = TechniqueType.UPASUTRA,
            title = "Cross-Check Ratio of Products",
            traditionalName = "Antyayoreva",
            shortSummary = "Solve proportional equations by checking only the last terms when outer terms cancel.",
            category = SutraCategory.ALGEBRA, difficulty = Difficulty.ADVANCED,
            howItWorks = "Spot matching ratios of last constants to collapse rational equations into one-step proportions.",
            whenToUse = "Quick ratio elimination in algebra MCQs.",
            whenNotToUse = "Skip for standard arithmetic drills.",
            mentalTip = "Compare ratios before cross-multiplying large expressions.",
            commonMistakes = listOf("Forgetting domain restrictions (denominator ≠ 0)."),
            examples = listOf(
                WorkedExample("Proportion Check", "(x+3)/(x+6) = 3/6", "x = 0", listOf(
                    VedicStep("Last-term ratio", "3/6 = 1/2", "Matches RHS directly → x = 0.")
                ))
            )
        ),
        Sutra(
            id = 26, number = 10, type = TechniqueType.UPASUTRA,
            title = "Sum of Factors Shortcut",
            traditionalName = "Samuccayagunitah",
            shortSummary = "The sum of the coefficients in a product equals the product of the coefficient sums — instant check for algebra!",
            category = SutraCategory.ALGEBRA, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "Plug x = 1 into both sides of any polynomial multiplication or factorization to verify it in 2 seconds.",
            whenToUse = "Double-checking algebra expansions without re-multiplying every term.",
            whenNotToUse = "Cannot distinguish x² vs x³ terms alone.",
            mentalTip = "Just add the coefficients (setting x = 1) on both sides!",
            commonMistakes = listOf("Skipping the sign on negative coefficients when summing."),
            examples = listOf(
                WorkedExample("Check Expansion", "(2x+3)(x+4) = 2x²+11x+12?", "✓ Valid", listOf(
                    VedicStep("Set x = 1 (LHS)", "(2+3)(1+4) = 5 × 5 = 25", "Product of sums."),
                    VedicStep("Set x = 1 (RHS)", "2 + 11 + 12 = 25", "Exact match ✓!")
                ))
            )
        ),
        Sutra(
            id = 27, number = 11, type = TechniqueType.UPASUTRA,
            title = "Fast Elimination & Grouping",
            traditionalName = "Lopanasthapanabhyam",
            shortSummary = "Eliminate messy factors or terms early by grouping pairs that cancel or simplify cleanly.",
            category = SutraCategory.ALGEBRA, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "Rearrange sums/products to pair complements (e.g., 2 × 5 = 10, 4 × 25 = 100, 37 + 63 = 100) BEFORE computing.",
            whenToUse = "Every single multi-number addition or multiplication problem!",
            whenNotToUse = "Never skip scanning for pairs that make 10, 100, or 1000.",
            mentalTip = "Hunt for 10s & 100s first: 25 × 17 × 4 → (25×4) × 17 = 1700!",
            commonMistakes = listOf("Calculating strictly left-to-right when regrouping is 5× faster."),
            examples = listOf(
                WorkedExample("Pair to 100", "37 + 84 + 63 + 16", "200", listOf(
                    VedicStep("Group complements", "(37+63) + (84+16)", "100 + 100 = 200!")
                )),
                WorkedExample("Pair to 100", "25 × 38 × 4", "3800", listOf(
                    VedicStep("Group 25 × 4", "100 × 38 = 3800", "Instant!")
                ))
            )
        ),
        Sutra(
            id = 28, number = 12, type = TechniqueType.UPASUTRA,
            title = "Exact Square Root by Observation",
            traditionalName = "Vilokanam (By mere observation)",
            shortSummary = "Find exact square roots of perfect squares up to 9801 mentally by pairing the last 2 digits.",
            category = SutraCategory.OBSERVATION, difficulty = Difficulty.BEGINNER,
            howItWorks = "Split off the last 2 digits. Pick tens digit `t` from the largest square ≤ left group. Match the last digit to two candidates (e.g., 6 → 4 or 6). Compare left group against `t × (t+1)`: smaller picks smaller, larger/equal picks larger!",
            whenToUse = "Any perfect square from 121 to 9801 (e.g., √2025, √1296, √7569).",
            whenNotToUse = "For non-perfect squares, use it to get the closest integer range first.",
            mentalTip = "Square endings never end in 2, 3, 7, or 8 — instant elimination trick!",
            commonMistakes = listOf("Picking the wrong candidate out of the two ones-digit options (always compare left group vs t × (t+1)!)."),
            diagramType = DiagramType.CUBE_ROOT_SPLIT,
            examples = listOf(
                WorkedExample("Easy", "√2025", "45", listOf(
                    VedicStep("Split 20 | 25", "Ends in 5 → ones is 5", "Only one choice!"),
                    VedicStep("Tens digit", "4²=16 ≤ 20 < 25=5²", "Answer: 45.")
                )),
                WorkedExample("Compare Rule", "√7569", "87", listOf(
                    VedicStep("Split 75 | 69", "Ends in 9 → 3 or 7", "Tens: 8 (8²=64 ≤ 75 < 81)."),
                    VedicStep("Compare 75 vs 8×9=72", "75 ≥ 72 → pick LARGER (7)", "Answer: 87!")
                ))
            ),
            linkedLabMethod = LabMethod.SQUARE_ROOT,
            linkedPracticeMode = PracticeMode.SQUARE_ROOT
        ),
        Sutra(
            id = 29, number = 13, type = TechniqueType.UPASUTRA,
            title = "Digital Root & Digit Check (All Operations)",
            traditionalName = "Gunitasamuccayah Samuccayagunitah",
            shortSummary = "Combine addition, subtraction, and multiplication checks with single-digit casting-out-9s.",
            category = SutraCategory.OBSERVATION, difficulty = Difficulty.BEGINNER,
            howItWorks = "Reduce every operand to a 1–9 digital root (drop 9s). Perform the same operation on the roots and confirm it matches the answer's root.",
            whenToUse = "Lightning sanity check on multi-step calculations under exam pressure.",
            whenNotToUse = "Remember: it checks modulo 9, not exact digit order.",
            mentalTip = "Treat 9 as 0 when summing — faster and cleaner.",
            commonMistakes = listOf("Forgetting that a negative subtraction root wraps by adding 9."),
            examples = listOf(
                WorkedExample("Check Square", "67² = 4489?", "✓ Match", listOf(
                    VedicStep("67 → 6+7=13→4", "4² = 16 → 7", "Expected root is 7."),
                    VedicStep("4489 → drop 9", "4+4+8 = 16 → 7", "Matches 7 ✓!")
                ))
            )
        ),

        // === 4 HIGH-SPEED PRACTICAL SHORTCUTS ===
        Sutra(
            id = 30, number = 1, type = TechniqueType.PRACTICAL,
            title = "Multiply Any Number by 11",
            traditionalName = "Shift & Add Mental Rule",
            shortSummary = "Multiply any 2-, 3-, or 4-digit number by 11 in one glance by adding neighboring digits.",
            category = SutraCategory.MULTIPLICATION, difficulty = Difficulty.BEGINNER,
            howItWorks = "Keep the last digit, add each adjacent pair moving right to left (carry tens left), then write the first digit plus any carry.",
            whenToUse = "Every single ×11 calculation — saves massive time on circle/mensuration problems (π = 22/7 = 2×11/7!).",
            whenNotToUse = "There's no faster method for ×11 — always use this!",
            mentalTip = "For 2 digits with sum < 10, just drop the sum in the middle: 43 × 11 → 4(4+3)3 = 473!",
            commonMistakes = listOf("Forgetting to carry 1 into the leading digit when the middle sum is ≥ 10 (e.g., 78 × 11 = 858, NOT 7158)."),
            diagramType = DiagramType.MULTIPLY_BY_11,
            examples = listOf(
                WorkedExample("No Carry", "43 × 11", "473", listOf(
                    VedicStep("Sum in middle", "4 | (4+3) | 3", "Result: 473.")
                )),
                WorkedExample("With Carry", "78 × 11", "858", listOf(
                    VedicStep("Add 7 + 8 = 15", "Write 5, carry 1 to 7", "7+1 = 8 → 858!")
                )),
                WorkedExample("3-Digit", "352 × 11", "3872", listOf(
                    VedicStep("Pairs R → L", "2 | (5+2)=7 | (3+5)=8 | 3", "Result: 3872.")
                ))
            ),
            linkedLabMethod = LabMethod.MULTIPLY_BY_11,
            linkedPracticeMode = PracticeMode.MULTIPLY_11
        ),
        Sutra(
            id = 31, number = 2, type = TechniqueType.PRACTICAL,
            title = "Fast Multiply by 5, 25, or 125",
            traditionalName = "Halve & Shift Speed Rule",
            shortSummary = "Replace ×5 with ÷2×10, ×25 with ÷4×100, and ×125 with ÷8×1000 for instant mental speed!",
            category = SutraCategory.MULTIPLICATION, difficulty = Difficulty.BEGINNER,
            howItWorks = "Since 5 = 10/2, 25 = 100/4, and 125 = 1000/8, dividing by 2, 4, or 8 is way faster than multiplying.",
            whenToUse = "Any multiplication by 5, 25, 50, or 125 — especially on even numbers or multiples of 4/8.",
            whenNotToUse = "For ×5 on a tiny single digit like 7×5, direct table recall is already instant.",
            mentalTip = "Quick remainder map for ×25: R0→00, R1→25, R2→50, R3→75!",
            commonMistakes = listOf("Attaching only 1 zero instead of 2 zeros for ×25."),
            examples = listOf(
                WorkedExample("× 5 (Even)", "48 × 5", "240", listOf(
                    VedicStep("Halve & add 0", "48 ÷ 2 = 24 → 240", "1 second!")
                )),
                WorkedExample("× 25 (With Rem)", "69 × 25", "1725", listOf(
                    VedicStep("Divide by 4", "69 ÷ 4 = 17 R 1", "R1 adds 25 → 1725!")
                )),
                WorkedExample("× 125", "32 × 125", "4000", listOf(
                    VedicStep("Divide by 8", "32 ÷ 8 = 4 → 4000", "3 zeros attached.")
                ))
            ),
            linkedLabMethod = LabMethod.MULTIPLY_BY_5_25_125,
            linkedPracticeMode = PracticeMode.MULTIPLY_5_25
        ),
        Sutra(
            id = 32, number = 3, type = TechniqueType.PRACTICAL,
            title = "Mental Percentage Split & Swap",
            traditionalName = "Speed % Engine",
            shortSummary = "Solve discounts, tips, and exam percentages instantly by chunking 10%, 5%, 1% — or swapping P% of N = N% of P!",
            category = SutraCategory.FRACTIONS_PERCENT, difficulty = Difficulty.BEGINNER,
            howItWorks = "Anchor 10% (shift decimal 1 left), 5% (half of 10%), 1% (shift 2 left). Even better, remember P% of N ALWAYS equals N% of P!",
            whenToUse = "Shopping discounts, interest calculations, and data-interpretation speed tests.",
            whenNotToUse = "For exact fractions like 12.5% (1/8) or 33.33% (1/3), jump straight to the Fraction–% Table!",
            mentalTip = "16% of 25 looks ugly… swap it to 25% of 16 (= 16 ÷ 4) = 4!",
            commonMistakes = listOf("Shifting the decimal left by 1 instead of 2 when finding 1%."),
            diagramType = DiagramType.PERCENT_SWAP,
            examples = listOf(
                WorkedExample("Split Method", "15% of 240", "36", listOf(
                    VedicStep("10% + 5%", "10% = 24,  5% = 12", "Add: 24 + 12 = 36!")
                )),
                WorkedExample("Swap Trick", "16% of 25", "4", listOf(
                    VedicStep("Swap P and N", "25% of 16", "25% = divide by 4 → 4!")
                )),
                WorkedExample("Compound Split", "12% of 300", "36", listOf(
                    VedicStep("10% + 2×1%", "30 + 6 = 36", "Zero calculator needed.")
                ))
            ),
            linkedLabMethod = LabMethod.PERCENT_SHORTCUT,
            linkedPracticeMode = PracticeMode.PERCENT_QUICK
        ),
        Sutra(
            id = 33, number = 4, type = TechniqueType.PRACTICAL,
            title = "Butterfly Fraction Addition & 3×3 Crosswise",
            traditionalName = "Cross-Multiply Fractions",
            shortSummary = "Add or subtract ANY two fractions without finding the LCM first — multiply the wings, add, over bottom product!",
            category = SutraCategory.FRACTIONS_PERCENT, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "a/b + c/d = (a×d + b×c) / (b×d). Then simplify if both top and bottom share a factor.",
            whenToUse = "Fast fraction sums like 2/3 + 3/5 or 5/6 − 1/4 mentally.",
            whenNotToUse = "If denominators already match (just add tops) or one divides the other cleanly (1/4 + 1/8 = 3/8).",
            mentalTip = "Visualize butterfly wings: cross up-left, cross up-right, multiply the tails!",
            commonMistakes = listOf("Swapping the order during subtraction (always do a×d − b×c, NOT b×c − a×d)."),
            diagramType = DiagramType.BUTTERFLY_FRACTION,
            examples = listOf(
                WorkedExample("Add Fractions", "2/3 + 3/5", "19/15", listOf(
                    VedicStep("Wings", "(2×5) + (3×3) = 10 + 9 = 19", "Numerator is 19."),
                    VedicStep("Bottoms", "3 × 5 = 15", "Result: 19/15.")
                )),
                WorkedExample("Subtract", "5/6 − 1/4", "7/12", listOf(
                    VedicStep("Wings (subtract)", "(5×4) − (6×1) = 14", "Bottom: 6×4 = 24 → 14/24."),
                    VedicStep("Simplify ÷ 2", "7/12", "Fast & clean!")
                ))
            ),
            linkedLabMethod = LabMethod.BUTTERFLY_FRACTION
        ),
        // Bonus Duplex Square & 3×3 Crosswise entries for Lab linkage on the Learning Path
        Sutra(
            id = 34, number = 5, type = TechniqueType.PRACTICAL,
            title = "Square Any 2-Digit Number (Duplex Method)",
            traditionalName = "a² | 2ab | b² Duplex Pattern",
            shortSummary = "Square ANY number from 11 to 99 mentally without memorizing 90 separate facts.",
            category = SutraCategory.SQUARES, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "Treat a 2-digit number as `ab`. Right-to-left: write b², then 2×a×b (+carry), then a² (+carry).",
            whenToUse = "Middle numbers like 37², 64², 73², or 43² that aren't near 100 and don't end in 5.",
            whenNotToUse = "For 45² or 96², use the faster Ends-in-5 or Near-100 rule.",
            mentalTip = "Say it in rhythm: 'b² … 2ab … a²'. E.g. 34² → 16 (6,c1) … 24+1=25 (5,c2) … 9+2=11 → 1156.",
            commonMistakes = listOf("Forgetting the '2×' in the middle step (ab instead of 2ab)."),
            diagramType = DiagramType.DUPLEX_SQUARE,
            examples = listOf(
                WorkedExample("Easy", "23²", "529", listOf(
                    VedicStep("b² = 3²", "9", "Write 9."),
                    VedicStep("2ab = 2×2×3", "12", "Write 2, carry 1."),
                    VedicStep("a² = 2² + 1", "5", "Result: 529.")
                )),
                WorkedExample("With Carries", "67²", "4489", listOf(
                    VedicStep("7² = 49", "Write 9, carry 4", "Ones digit 9."),
                    VedicStep("2×6×7 + 4 = 88", "Write 8, carry 8", "Tens digit 8."),
                    VedicStep("6² + 8 = 44", "4489", "Solved in 3 seconds!")
                ))
            ),
            linkedLabMethod = LabMethod.DUPLEX_SQUARE,
            linkedPracticeMode = PracticeMode.SQUARES_11_30
        ),
        Sutra(
            id = 35, number = 6, type = TechniqueType.PRACTICAL,
            title = "3-Digit × 3-Digit Crosswise (5-Step)",
            traditionalName = "Urdhva-Tiryagbhyam (3×3)",
            shortSummary = "Multiply ANY two 3-digit numbers in a single line using the symmetric 1-2-3-2-1 crosswise pattern.",
            category = SutraCategory.MULTIPLICATION, difficulty = Difficulty.ADVANCED,
            howItWorks = "5 quick columns right-to-left: (1) Right vertical, (2) Right X, (3) Full 3-pair Star X, (4) Left X, (5) Left vertical.",
            whenToUse = "When multiplying arbitrary 3-digit numbers like 123 × 231 or 314 × 242 without paper.",
            whenNotToUse = "If both numbers are near 1000 (like 996 × 992), the Base Method is 5× faster.",
            mentalTip = "Memorize the beat: '1 pair, 2 pairs, 3 pairs, 2 pairs, 1 pair!'",
            commonMistakes = listOf("Skipping the center vertical pair (tens × tens) during the 3-pair Star X step."),
            diagramType = DiagramType.CROSSWISE_3X3,
            examples = listOf(
                WorkedExample("Clean 3×3", "123 × 231", "28413", listOf(
                    VedicStep("1. Right vertical", "3×1 = 3", "Write 3."),
                    VedicStep("2. Right cross", "2×1 + 3×3 = 11", "Write 1, carry 1."),
                    VedicStep("3. Star cross (3 pairs)", "1×1 + 2×3 + 3×2 + 1 = 14", "Write 4, carry 1."),
                    VedicStep("4. Left cross", "1×3 + 2×2 + 1 = 8", "Write 8."),
                    VedicStep("5. Left vertical", "1×2 = 2", "Result: 28413!")
                ))
            ),
            linkedLabMethod = LabMethod.CROSSWISE_3X3
        )
    )
}
