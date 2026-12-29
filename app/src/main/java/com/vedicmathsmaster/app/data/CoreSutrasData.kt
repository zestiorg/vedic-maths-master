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

object CoreSutrasData {
    val items: List<Sutra> = listOf(
        Sutra(
            id = 1, number = 1, type = TechniqueType.SUTRA,
            title = "Square Numbers Ending in 5",
            traditionalName = "Ekadhikena Purvena (By one more than the previous)",
            shortSummary = "Solve 25², 75², or 115² in under 2 seconds by multiplying the prefix by the next integer and attaching 25.",
            category = SutraCategory.SQUARES, difficulty = Difficulty.BEGINNER,
            howItWorks = "Drop the trailing 5 to get the prefix. Multiply the prefix by (prefix + 1) to form the left part. Because 5² = 25, simply write 25 on the right.",
            whenToUse = "Any integer ending in 5 — and also for estimating square roots near multiples of 5 (e.g., is 5400 above or below 75²?).",
            whenNotToUse = "When the number doesn't end in 5 (use the Duplex Square or Near-100 Square instead).",
            mentalTip = "Say in your head: '7 × 8 is 56… stick 25 on it → 5625.' Target time: 1 second.",
            commonMistakes = listOf(
                "Adding 25 instead of appending it (75² is 5625, NOT 56 + 25).",
                "For 3-digit numbers like 115², treat the ENTIRE prefix as 11 (11 × 12 = 132 → 13225), not just 1."
            ),
            diagramType = DiagramType.SQUARE_END_5,
            examples = listOf(
                WorkedExample("Easy", "35²", "1225", listOf(
                    VedicStep("Split prefix | 5", "3 | 5", "Prefix is 3."),
                    VedicStep("Multiply by next", "3 × 4 = 12", "One more than 3 is 4."),
                    VedicStep("Attach 25", "12 | 25 = 1225", "Done in 1 second!")
                )),
                WorkedExample("Medium", "85²", "7225", listOf(
                    VedicStep("Split prefix | 5", "8 | 5", "Prefix is 8."),
                    VedicStep("Multiply by next", "8 × 9 = 72", "One more than 8 is 9."),
                    VedicStep("Attach 25", "72 | 25 = 7225", "Zero carry ever needed.")
                )),
                WorkedExample("3-Digit", "115²", "13225", listOf(
                    VedicStep("Split prefix | 5", "11 | 5", "Full prefix is 11."),
                    VedicStep("Multiply by next", "11 × 12 = 132", "Use the ×11 trick!"),
                    VedicStep("Attach 25", "132 | 25 = 13225", "Works for 4-digit numbers too.")
                ))
            ),
            linkedLabMethod = LabMethod.SQUARE_ENDING_5,
            linkedPracticeMode = PracticeMode.SQUARES_END_5
        ),
        Sutra(
            id = 2, number = 2, type = TechniqueType.SUTRA,
            title = "All from 9, Last from 10 (Base Method)",
            traditionalName = "Nikhilam Navatashcaramam Dashatah",
            shortSummary = "Multiply numbers close to 10, 100, or 1000 instantly, and subtract from powers of 10 with zero borrowing.",
            category = SutraCategory.MULTIPLICATION, difficulty = Difficulty.BEGINNER,
            howItWorks = "For multiplication near a base (like 100), record each number's gap from 100. Cross-add for the left side, multiply the two gaps for the right side. For subtraction from 1000, subtract every digit from 9 and the last non-zero digit from 10.",
            whenToUse = "When both numbers are within ~15 of 10, 100, or 1000 — or when making change from ₹100 / ₹1000.",
            whenNotToUse = "When numbers are far from any power of 10 (like 43 × 27 — use 2×2 Crosswise instead).",
            mentalTip = "Right side MUST match the number of zeros in the base (2 digits for base 100, 3 digits for base 1000).",
            commonMistakes = listOf(
                "Forgetting to pad single-digit right products: 98 × 97 → 95 | 06 = 9506 (NOT 956).",
                "Forgetting to carry when the gap product exceeds the base: 88 × 89 → gaps −12, −11 → 77 | 132 = 7832."
            ),
            diagramType = DiagramType.NIKHILAM_BASE,
            examples = listOf(
                WorkedExample("Below 100", "97 × 94", "9118", listOf(
                    VedicStep("Gaps from 100", "97 (−3),  94 (−6)", "Both are slightly under 100."),
                    VedicStep("Cross-subtract", "97 − 6 = 91", "Check: 94 − 3 = 91 too."),
                    VedicStep("Multiply gaps", "(−3)×(−6) = 18", "Combine: 91 | 18 = 9118.")
                )),
                WorkedExample("Above 100", "104 × 107", "11128", listOf(
                    VedicStep("Gaps from 100", "104 (+4),  107 (+7)", "Both are above 100."),
                    VedicStep("Cross-add", "104 + 7 = 111", "Left part is 111."),
                    VedicStep("Multiply gaps", "4 × 7 = 28", "Combine: 111 | 28 = 11128.")
                )),
                WorkedExample("Zero-Borrow Subtract", "1000 − 472", "528", listOf(
                    VedicStep("9 − first digits", "9−4 = 5,  9−7 = 2", "No borrowing!"),
                    VedicStep("10 − last digit", "10−2 = 8", "Read left to right: 528.")
                ))
            ),
            linkedLabMethod = LabMethod.NIKHILAM_BASE,
            linkedPracticeMode = PracticeMode.NIKHILAM_100
        ),
        Sutra(
            id = 3, number = 3, type = TechniqueType.SUTRA,
            title = "2-Digit & 3-Digit Crosswise Multiply",
            traditionalName = "Urdhva-Tiryagbhyam (Vertically and crosswise)",
            shortSummary = "The universal one-line multiplication method that works on ANY pair of numbers without writing partial rows.",
            category = SutraCategory.MULTIPLICATION, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "For 2-digit × 2-digit, compute 3 quick steps right-to-left: (1) Right vertical, (2) Crosswise X sum, (3) Left vertical — carrying tens left at each step.",
            whenToUse = "Your default workhorse when numbers don't match a faster special trick (near 100, ×11, ×99, or last digits sum to 10).",
            whenNotToUse = "Don't waste 3 steps on 97 × 94 or 45² — special shortcuts are 3× faster there!",
            mentalTip = "Practice saying only the running totals aloud: '21 (1, c2)… 28+6+2=36 (6, c3)… 8+3=11 → 1161.'",
            commonMistakes = listOf(
                "Forgetting the carry from the previous column before writing the next digit.",
                "Multiplying top-by-top instead of vertically (top×bottom) and crosswise (diagonals)."
            ),
            diagramType = DiagramType.CROSSWISE_2X2,
            examples = listOf(
                WorkedExample("Easy (No Carry)", "21 × 32", "672", listOf(
                    VedicStep("Right vertical", "1 × 2 = 2", "Ones digit: 2."),
                    VedicStep("Crosswise X", "(2×2)+(1×3) = 7", "Tens digit: 7."),
                    VedicStep("Left vertical", "2 × 3 = 6", "Result: 672.")
                )),
                WorkedExample("With Carries", "43 × 27", "1161", listOf(
                    VedicStep("Right vertical", "3 × 7 = 21", "Write 1, carry 2."),
                    VedicStep("Crosswise X", "(4×7)+(3×2)+2 = 36", "Write 6, carry 3."),
                    VedicStep("Left vertical", "(4×2)+3 = 11", "Result: 1161.")
                )),
                WorkedExample("High Digits", "78 × 64", "4992", listOf(
                    VedicStep("Right vertical", "8 × 4 = 32", "Write 2, carry 3."),
                    VedicStep("Crosswise X", "28 + 48 + 3 = 79", "Write 9, carry 7."),
                    VedicStep("Left vertical", "42 + 7 = 49", "Result: 4992.")
                ))
            ),
            linkedLabMethod = LabMethod.CROSSWISE_2X2,
            linkedPracticeMode = PracticeMode.CROSSWISE
        ),
        Sutra(
            id = 4, number = 4, type = TechniqueType.SUTRA,
            title = "Transpose & Solve (Fast Division & Linear Eq.)",
            traditionalName = "Paravartya Yojayet (Transpose and apply)",
            shortSummary = "Flip signs mentally to divide by numbers just above 10/100 (like 12, 103) and solve linear equations in one step.",
            category = SutraCategory.DIVISION, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "For division by 112 (12 above 100), flip the sign of the excess to −1, −2 and stream digits down. For ax + b = cx + d, transpose directly to x = (d − b) / (a − c).",
            whenToUse = "Dividing quickly by 11, 12, 13, 102, 103 or solving single-variable equations in competitive exams.",
            whenNotToUse = "For dividing by 9 specifically, the cumulative digit-sum rule is faster.",
            mentalTip = "Remember: 'Cross the equals sign, flip the sign.'",
            commonMistakes = listOf(
                "Forgetting to flip the sign when transposing across the equals sign.",
                "Not adjusting negative remainders by borrowing 1 from the quotient."
            ),
            examples = listOf(
                WorkedExample("Linear Equation", "7x + 4 = 3x + 28", "x = 6", listOf(
                    VedicStep("Subtract constants", "28 − 4 = 24", "Move +4 right as −4."),
                    VedicStep("Subtract x coeffs", "7 − 3 = 4", "Move 3x left as −3x."),
                    VedicStep("Divide", "24 ÷ 4 = 6", "1-second mental solve.")
                )),
                WorkedExample("Division by 12", "134 ÷ 12", "11 R 2", listOf(
                    VedicStep("Transpose excess", "12 → +2 → use −2", "1-digit remainder column."),
                    VedicStep("Bring down 1", "Q=1, add 1×(−2)=−2", "Next col: 3 − 2 = 1 → Q=11."),
                    VedicStep("Remainder", "4 + 1×(−2) = 2", "11 remainder 2!")
                ))
            ),
            linkedLabMethod = LabMethod.DIVIDE_BY_9
        ),
        Sutra(
            id = 5, number = 5, type = TechniqueType.SUTRA,
            title = "Equal Sum Means Zero",
            traditionalName = "Shunyam Samyasamuccaye",
            shortSummary = "When identical sums appear across factors or terms in an equation, set that common sum to 0 immediately.",
            category = SutraCategory.ALGEBRA, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "Scan for repeated (x + k) sums across numerators, denominators, or binomial pairs before expanding any brackets.",
            whenToUse = "Multiple-choice algebra questions where expanding takes 2 minutes but pattern-spotting takes 3 seconds.",
            whenNotToUse = "Only valid when the matched sum/factor truly balances both sides — always plug x back in to verify if unsure.",
            mentalTip = "Check: 'Does sum of left constants equal sum of right constants?'",
            commonMistakes = listOf("Applying it to quadratic equations where a second root also exists (you'll catch one root fast, don't forget the other!)."),
            examples = listOf(
                WorkedExample("Common Binomial", "3(x+4) + 5(x+4) = 0", "x = −4", listOf(
                    VedicStep("Spot shared factor", "(x + 4) repeats", "Set x + 4 = 0."),
                    VedicStep("Solve instantly", "x = −4", "No expansion needed.")
                )),
                WorkedExample("Equal Sums", "1/(x+2) + 1/(x+6) = 1/(x+1) + 1/(x+7)", "x = −4", listOf(
                    VedicStep("Check numerator sums", "(x+2)+(x+6) = 2x+8", "(x+1)+(x+7) = 2x+8 (MATCH!)."),
                    VedicStep("Set sum to zero", "2x + 8 = 0 → x = −4", "3-second solution!")
                ))
            )
        ),
        Sutra(
            id = 6, number = 6, type = TechniqueType.SUTRA,
            title = "Ratio Shortcut for Simultaneous Equations",
            traditionalName = "Anurupye Shunyamanyat",
            shortSummary = "If one variable's coefficients share the exact same ratio as the constants, the other variable is instantly 0.",
            category = SutraCategory.ALGEBRA, difficulty = Difficulty.ADVANCED,
            howItWorks = "Compare a1/a2, b1/b2, and c1/c2. If b1/b2 = c1/c2, set x = 0 and solve for y in one division.",
            whenToUse = "Quick scan before doing substitution or elimination on 2-variable linear systems.",
            whenNotToUse = "When neither variable's column ratio matches the constant ratio.",
            mentalTip = "Look for doubled/tripled numbers across the two equations.",
            commonMistakes = listOf("Checking a1/b1 instead of vertical column ratios a1/a2 and c1/c2."),
            examples = listOf(
                WorkedExample("Doubled Ratio", "3x + 4y = 12,  7x + 8y = 24", "x=0, y=3", listOf(
                    VedicStep("Compare columns", "y: 4/8 = 1/2,  const: 12/24 = 1/2", "Exact match!"),
                    VedicStep("Drop x", "x = 0", "Solve 4y = 12 → y = 3.")
                ))
            )
        ),
        Sutra(
            id = 7, number = 7, type = TechniqueType.SUTRA,
            title = "Add & Subtract Swapped Equations",
            traditionalName = "Sankalana-Vyavakalanabhyam",
            shortSummary = "When x and y coefficients are swapped between two equations, add them and subtract them instead of multiplying.",
            category = SutraCategory.ALGEBRA, difficulty = Difficulty.BEGINNER,
            howItWorks = "Adding collapses into k(x + y); subtracting collapses into m(x − y). Then average to get x and y.",
            whenToUse = "Systems with huge swapped numbers like 41x + 53y = 135 and 53x + 41y = 147.",
            whenNotToUse = "When coefficients aren't swapped or equal in magnitude.",
            mentalTip = "Add → divide → (x+y). Subtract → divide → (x−y). Done in 10 seconds!",
            commonMistakes = listOf("Mixing up the sign of (x − y) when subtracting the second equation from the first."),
            examples = listOf(
                WorkedExample("Swapped Coefficients", "15x+17y=49,  17x+15y=47", "x=1, y=2", listOf(
                    VedicStep("Add both", "32x + 32y = 96", "x + y = 3."),
                    VedicStep("Subtract", "2x − 2y = −2", "x − y = −1."),
                    VedicStep("Average", "x = 1, y = 2", "Verified in both!")
                ))
            )
        ),
        Sutra(
            id = 8, number = 8, type = TechniqueType.SUTRA,
            title = "Complete the Square (or Round Fast)",
            traditionalName = "Puranapuranabhyam",
            shortSummary = "Complete expressions to clean squares or round numbers mentally for effortless addition and quadratics.",
            category = SutraCategory.SQUARES, difficulty = Difficulty.INTERMEDIATE,
            howItWorks = "In addition, turn 49 + 36 into 50 + 35 = 85. In quadratics like x² + 6x = 7, add (6/2)² = 9 to both sides so it snaps into (x + 3)² = 16.",
            whenToUse = "Mental addition/subtraction near multiples of 10 or 100, and solving monic quadratics.",
            whenNotToUse = "If a quadratic factors trivially by eye (e.g., x² − 5x + 6 = 0).",
            mentalTip = "Always move 1 or 2 across to hit a clean 10, 50, or 100 before adding.",
            commonMistakes = listOf("Forgetting to add the completing constant to the RIGHT side of the equation too."),
            examples = listOf(
                WorkedExample("Mental Add", "198 + 476", "674", listOf(
                    VedicStep("Complete 198 → 200", "Add 2 to 198, take 2 from 476", "Becomes 200 + 474."),
                    VedicStep("Add instantly", "674", "Zero carry!")
                )),
                WorkedExample("Quadratic", "x² + 8x = 20", "x = 2 or −10", listOf(
                    VedicStep("Add (8/2)² = 16", "(x + 4)² = 36", "Clean square root!"),
                    VedicStep("Solve", "x + 4 = ±6", "x = 2 or x = −10.")
                ))
            )
        ),
        Sutra(
            id = 9, number = 9, type = TechniqueType.SUTRA,
            title = "Quick Derivative & Factor Check",
            traditionalName = "Chalana-Kalanabhyam",
            shortSummary = "Spot double roots and check quadratic behavior instantly using first differences (2ax + b).",
            category = SutraCategory.ALGEBRA, difficulty = Difficulty.ADVANCED,
            howItWorks = "For a quadratic ax² + bx + c = 0, setting 2ax + b = 0 locates the vertex (and any repeated root) immediately.",
            whenToUse = "Competitive math optimization problems (find min/max of a quadratic in 2 seconds!).",
            whenNotToUse = "Skip for basic arithmetic drills.",
            mentalTip = "Vertex of ax² + bx + c is always at x = −b / (2a).",
            commonMistakes = listOf("Forgetting the minus sign in −b/(2a)."),
            examples = listOf(
                WorkedExample("Find Vertex", "y = x² − 6x + 11", "Min at x=3, y=2", listOf(
                    VedicStep("First difference", "2x − 6 = 0 → x = 3", "Vertex found instantly."),
                    VedicStep("Plug back", "9 − 18 + 11 = 2", "Minimum value is 2.")
                ))
            )
        ),
        Sutra(
            id = 10, number = 10, type = TechniqueType.SUTRA,
            title = "Square Numbers Near 100",
            traditionalName = "Yavadunam (Whatever the deficiency)",
            shortSummary = "Square any number between 85 and 115 in under 2 seconds: add the gap from 100, then attach gap².",
            category = SutraCategory.SQUARES, difficulty = Difficulty.BEGINNER,
            howItWorks = "Find d = n − 100. Left side = n + d. Right side = d² (always 2 digits; carry hundreds left if d² ≥ 100).",
            whenToUse = "Squares from 80² to 125² (and also near 1000: 997² = 994009!).",
            whenNotToUse = "For 30²–70², use the Duplex 2-Digit Square or Sub-Base 50.",
            mentalTip = "Memorize 1²–20² and EVERY square near 100 becomes completely effortless.",
            commonMistakes = listOf(
                "98² is 9604 (NOT 964!) — keep 2 digits on the right.",
                "For 88² (gap −12), 12² = 144 → carry 1 left: 76 + 1 = 77 → 7744."
            ),
            diagramType = DiagramType.NIKHILAM_BASE,
            examples = listOf(
                WorkedExample("Under 100", "96²", "9216", listOf(
                    VedicStep("Gap from 100", "−4", "4 below 100."),
                    VedicStep("Adjust & square gap", "(96−4) | 4² = 92 | 16", "Result: 9216.")
                )),
                WorkedExample("Over 100", "107²", "11449", listOf(
                    VedicStep("Gap from 100", "+7", "7 above 100."),
                    VedicStep("Adjust & square gap", "(107+7) | 7² = 114 | 49", "Result: 11449.")
                )),
                WorkedExample("With Carry", "88²", "7744", listOf(
                    VedicStep("Gap from 100", "−12", "12² = 144 (carry 1)."),
                    VedicStep("Adjust & carry", "76 | 144 → 77 | 44", "Result: 7744.")
                ))
            ),
            linkedLabMethod = LabMethod.YAVADUNAM_SQUARE,
            linkedPracticeMode = PracticeMode.YAVADUNAM
        ),
        Sutra(
            id = 11, number = 11, type = TechniqueType.SUTRA,
            title = "Fast Mental Averages (Anchor Method)",
            traditionalName = "Vyashtisamashtih (Part and whole)",
            shortSummary = "Never add five 2-digit numbers to find an average — pick a middle anchor and average only the tiny offsets!",
            category = SutraCategory.OBSERVATION, difficulty = Difficulty.BEGINNER,
            howItWorks = "Pick a round number near the middle (like 80). Write each item as +/− from 80. Average those tiny signed integers and add back to 80.",
            whenToUse = "Data interpretation exams, calculating average marks, bills, or lap times.",
            whenNotToUse = "When numbers are widely spread across orders of magnitude (e.g., 4 and 980).",
            mentalTip = "Canceling +2 with −2 mentally shrinks the list to almost nothing!",
            commonMistakes = listOf("Forgetting the sign (− vs +) on items below the anchor."),
            examples = listOf(
                WorkedExample("Test Scores", "Avg(78, 82, 85, 79)", "81", listOf(
                    VedicStep("Anchor = 80", "Offsets: −2, +2, +5, −1", "−2 and +2 cancel out!"),
                    VedicStep("Average leftovers", "(+5 − 1) ÷ 4 = +1", "80 + 1 = 81.")
                )),
                WorkedExample("Data Table", "Avg(142, 148, 155, 139, 146)", "146", listOf(
                    VedicStep("Anchor = 145", "−3, +3, +10, −6, +1", "Sum = +5."),
                    VedicStep("Adjust", "145 + (5 ÷ 5) = 146", "Solved in 4 seconds!")
                ))
            )
        ),
        Sutra(
            id = 12, number = 12, type = TechniqueType.SUTRA,
            title = "Repeating Decimals by Remainders",
            traditionalName = "Sheshanyankena Charamena",
            shortSummary = "Stream exact decimal expansions of 1/7, 1/13, and 1/19 from right-to-left remainders.",
            category = SutraCategory.DIVISION, difficulty = Difficulty.ADVANCED,
            howItWorks = "Keep multiplying each remainder by 10 and dividing by the divisor until a remainder repeats — for 1/7, the digits 142857 rotate forever!",
            whenToUse = "Memorizing unit fraction cycles for instant percent & decimal conversions.",
            whenNotToUse = "For everyday exams, memorizing the Fraction–Decimal–% Table in the Tables tab is faster.",
            mentalTip = "Memorize 142857 for sevenths: 1/7 starts at 1, 2/7 at 2, 3/7 at 4, 4/7 at 5, 5/7 at 7, 6/7 at 8!",
            commonMistakes = listOf("Stopping before the cycle wraps back to the original numerator."),
            examples = listOf(
                WorkedExample("Unit Seventh", "1 ÷ 7", "0.142857…", listOf(
                    VedicStep("Track remainders", "10→1(R3), 30→4(R2), 20→2(R6)", "Next: 60→8(R4), 40→5(R5), 50→7(R1)."),
                    VedicStep("Cycle repeats", "0.142857…", "Same loop for all /7 fractions!")
                ))
            )
        ),
        Sutra(
            id = 13, number = 13, type = TechniqueType.SUTRA,
            title = "AP Denominator Equation Shortcut",
            traditionalName = "Sopantyadvayamantyam",
            shortSummary = "Solve rational equations with denominators in arithmetic progression in one line using Ultimate + 2×Penultimate = 0.",
            category = SutraCategory.ALGEBRA, difficulty = Difficulty.ADVANCED,
            howItWorks = "When factors step equally (like x+2, x+3, x+4, x+5), combine the last term plus twice the second-last term to skip huge polynomial expansions.",
            whenToUse = "Specialized Olympiad / algebra problems with equal-gap factors.",
            whenNotToUse = "Only applies when the denominators truly form an arithmetic progression.",
            mentalTip = "Check the gap between consecutive factors before applying.",
            commonMistakes = listOf("Forgetting the '2×' multiplier on the penultimate term."),
            examples = listOf(
                WorkedExample("Equal-Step Pattern", "Factors x+1, x+2, x+3, x+4", "Quick linear solve", listOf(
                    VedicStep("Spot AP step", "Gap = +1 every factor", "Pattern confirmed."),
                    VedicStep("Apply U + 2P = 0", "Direct linear root", "Saves 2 minutes of algebra.")
                ))
            )
        ),
        Sutra(
            id = 14, number = 14, type = TechniqueType.SUTRA,
            title = "Multiply by 9, 99, 999… Instantly",
            traditionalName = "Ekanyunena Purvena (By one less than the previous)",
            shortSummary = "Multiply any number by 99, 999, or 9999 in under 2 seconds using subtraction and 9's complements.",
            category = SutraCategory.MULTIPLICATION, difficulty = Difficulty.BEGINNER,
            howItWorks = "Left side = number − 1. Right side = subtract every digit of that left side from 9 (pad with leading zeros to match the count of 9s).",
            whenToUse = "Pricing discounts, GST/bill checks, and any ×99 / ×999 exam question.",
            whenNotToUse = "If the number has MORE digits than the 9s (e.g. 125 × 99), use 12500 − 125 = 12375 instead.",
            mentalTip = "Read it left-to-right: '74 × 99 → one less is 73… complement of 73 is 26 → 7326.'",
            commonMistakes = listOf(
                "Forgetting to pad the left number with 0 when finding the complement: 4 × 99 → 03 | 96 = 396 (NOT 36!).",
                "Subtracting the original number from 99 instead of subtracting (number − 1)."
            ),
            diagramType = DiagramType.SUBTRACT_9_10,
            examples = listOf(
                WorkedExample("2-Digit × 99", "74 × 99", "7326", listOf(
                    VedicStep("One less than 74", "74 − 1 = 73", "Left part."),
                    VedicStep("9's complement", "9−7 = 2,  9−3 = 6", "Right part: 26 → 7326.")
                )),
                WorkedExample("3-Digit × 999", "368 × 999", "367632", listOf(
                    VedicStep("One less than 368", "367", "Left part."),
                    VedicStep("9's complement", "9−3=6, 9−6=3, 9−7=2", "Right part: 632 → 367632.")
                )),
                WorkedExample("More Digits Than 9s", "125 × 99", "12375", listOf(
                    VedicStep("Shift & subtract", "12500 − 125", "Append 2 zeros, subtract original."),
                    VedicStep("Answer", "12375", "Fast fallback rule!")
                ))
            ),
            linkedLabMethod = LabMethod.MULTIPLY_BY_NINES,
            linkedPracticeMode = PracticeMode.MULTIPLY_99
        ),
        Sutra(
            id = 15, number = 15, type = TechniqueType.SUTRA,
            title = "Digital Root Speed Check (Cast Out 9s)",
            traditionalName = "Gunitasamuccayah",
            shortSummary = "Verify ANY multiplication, addition, or square answer in 2 seconds by checking its digit sum mod 9!",
            category = SutraCategory.OBSERVATION, difficulty = Difficulty.BEGINNER,
            howItWorks = "Keep adding digits of a number until 1 digit remains (ignoring 9s). The digital root of A × B must equal the digital root of (root(A) × root(B)).",
            whenToUse = "Eliminating wrong MCQ options in competitive exams — catches 8 out of 9 errors instantly!",
            whenNotToUse = "Won't detect a swapped-digit mistake like 142 vs 124 (same digital root).",
            mentalTip = "Drop any digits that add up to 9 as you scan — you never even need to sum them.",
            commonMistakes = listOf("Thinking a matching digital root guarantees 100% correctness (it proves consistency, not uniqueness)."),
            examples = listOf(
                WorkedExample("Verify Product", "47 × 32 = 1504?", "✓ Match", listOf(
                    VedicStep("Input roots", "4+7=11→2,  3+2=5", "2 × 5 = 10 → 1."),
                    VedicStep("Answer root", "1+5+0+4 = 10 → 1", "1 == 1 → likely right!")
                )),
                WorkedExample("Catch Error", "63 × 18 = 1124?", "✗ Wrong!", listOf(
                    VedicStep("Input roots", "6+3=9→0,  1+8=9→0", "Product root must be 9 (or 0)."),
                    VedicStep("Answer root", "1+1+2+4 = 8", "8 ≠ 9 → immediately wrong (true answer 1134)!")
                ))
            )
        ),
        Sutra(
            id = 16, number = 16, type = TechniqueType.SUTRA,
            title = "Exact Cube Root in 2 Seconds",
            traditionalName = "Gunakasamuccayah & Vilokanam (Observation)",
            shortSummary = "Find the exact cube root of any perfect cube up to 970,299 mentally using the last-digit swap map.",
            category = SutraCategory.OBSERVATION, difficulty = Difficulty.BEGINNER,
            howItWorks = "Split off the last 3 digits. Look at the very last digit: ONLY 2↔8 and 3↔7 swap; every other digit stays itself! Then pick the largest cube ≤ the left group for the tens digit.",
            whenToUse = "Exam questions asking ∛19683, ∛110592, ∛54872 — beats prime factorization by 20×!",
            whenNotToUse = "Only works for exact perfect cubes.",
            mentalTip = "Remember just two swaps: 2↔8 and 3↔7. Memorize 1³–10³ (in Tables tab) and you're unstoppable.",
            commonMistakes = listOf("Forgetting to split off 3 digits (cube root uses groups of 3, square root uses groups of 2)."),
            diagramType = DiagramType.CUBE_ROOT_SPLIT,
            examples = listOf(
                WorkedExample("5-Digit Cube", "∛19683", "27", listOf(
                    VedicStep("Split last 3 digits", "19 | 683", "Left group is 19."),
                    VedicStep("Ones digit swap", "Ends in 3 → 7", "3 swaps with 7."),
                    VedicStep("Tens digit", "2³=8 ≤ 19 < 27=3³", "Tens digit is 2 → 27!")
                )),
                WorkedExample("6-Digit Cube", "∛110592", "48", listOf(
                    VedicStep("Split last 3 digits", "110 | 592", "Left group is 110."),
                    VedicStep("Ones digit swap", "Ends in 2 → 8", "2 swaps with 8."),
                    VedicStep("Tens digit", "4³=64 ≤ 110 < 125=5³", "Tens digit is 4 → 48!")
                ))
            ),
            linkedLabMethod = LabMethod.CUBE_ROOT,
            linkedPracticeMode = PracticeMode.CUBE_ROOT
        )
    )
}
