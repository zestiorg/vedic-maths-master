package com.vedicmathsmaster.app.engine

import com.vedicmathsmaster.app.model.LabMethod
import com.vedicmathsmaster.app.model.VedicStep
import com.vedicmathsmaster.app.model.WorkedSolution
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.roundToLong

object VedicMathEngine {

    fun solveLab(method: LabMethod, rawA: String, rawB: String?): Result<WorkedSolution> {
        if (method == LabMethod.BUTTERFLY_FRACTION) {
            return butterflyFractionAdd(rawA, rawB ?: "")
        }
        val a = rawA.trim().toLongOrNull()
            ?: return Result.failure(IllegalArgumentException("Enter a valid whole number."))
        val b = rawB?.trim()?.toLongOrNull()

        return when (method) {
            LabMethod.SQUARE_ENDING_5 -> squareEndingIn5(a)
            LabMethod.NIKHILAM_BASE -> {
                if (b == null) Result.failure(IllegalArgumentException("Enter the second number."))
                else nikhilamMultiply(a, b)
            }
            LabMethod.SUB_BASE_MULTIPLY -> {
                if (b == null) Result.failure(IllegalArgumentException("Enter the second number."))
                else subBaseMultiply(a, b)
            }
            LabMethod.CROSSWISE_2X2 -> {
                if (b == null) Result.failure(IllegalArgumentException("Enter the second 2-digit number."))
                else crosswise2x2(a, b)
            }
            LabMethod.CROSSWISE_3X3 -> {
                if (b == null) Result.failure(IllegalArgumentException("Enter the second 3-digit number."))
                else crosswise3x3(a, b)
            }
            LabMethod.DUPLEX_SQUARE -> duplexSquare2Digit(a)
            LabMethod.MULTIPLY_BY_11 -> multiplyBy11(a)
            LabMethod.MULTIPLY_BY_NINES -> {
                val ninesCount = b?.toInt()
                    ?: return Result.failure(IllegalArgumentException("Enter how many 9s (1–5)."))
                multiplyByNines(a, ninesCount)
            }
            LabMethod.MULTIPLY_BY_5_25_125 -> {
                if (b == null) Result.failure(IllegalArgumentException("Enter 5, 25, or 125."))
                else multiplyByPowerOfFive(a, b)
            }
            LabMethod.LAST_DIGITS_SUM_10 -> {
                if (b == null) Result.failure(IllegalArgumentException("Enter the second number."))
                else lastDigitsSumTo10(a, b)
            }
            LabMethod.YAVADUNAM_SQUARE -> yavadunamSquare100(a)
            LabMethod.SUBTRACT_FROM_POWER_10 -> subtractFromNextPowerOf10(a)
            LabMethod.SQUARE_ROOT -> exactSquareRoot(a)
            LabMethod.CUBE_ROOT -> exactCubeRoot(a)
            LabMethod.DIVIDE_BY_9 -> divideBy9(a)
            LabMethod.PERCENT_SHORTCUT -> {
                if (b == null) Result.failure(IllegalArgumentException("Enter the target number."))
                else percentShortcut(a, b)
            }
            LabMethod.BUTTERFLY_FRACTION -> butterflyFractionAdd(rawA, rawB ?: "")
        }
    }

    fun squareEndingIn5(n: Long): Result<WorkedSolution> {
        if (n < 5 || n > 9995 || n % 10 != 5L) {
            return Result.failure(IllegalArgumentException("Enter a positive number ending in 5 (e.g. 35, 75, 125)."))
        }
        val prefix = n / 10
        val next = prefix + 1
        val left = prefix * next
        val answer = n * n
        return Result.success(
            WorkedSolution(
                expression = "$n²",
                answer = answer.toString(),
                methodName = "Square Numbers Ending in 5",
                steps = listOf(
                    VedicStep("Split the number", "$n → $prefix | 5", "Separate the leading digits ($prefix) from the ending 5."),
                    VedicStep("Multiply prefix by next integer", "$prefix × ($prefix + 1) = $prefix × $next = $left", "This gives the left part of the square."),
                    VedicStep("Attach 25 to the right", "$left | 25 = $answer", "5² is always 25, so snap 25 right after $left.")
                )
            )
        )
    }

    fun nikhilamMultiply(a: Long, b: Long): Result<WorkedSolution> {
        if (a <= 0 || b <= 0 || a > 99999 || b > 99999) {
            return Result.failure(IllegalArgumentException("Use positive numbers up to 99,999."))
        }
        val avg = (a + b) / 2.0
        val base = when {
            avg <= 15 -> 10L
            avg <= 150 -> 100L
            avg <= 1500 -> 1000L
            avg <= 15000 -> 10000L
            else -> 100000L
        }
        val digits = base.toString().length - 1
        val diffA = a - base
        val diffB = b - base
        val leftPart = a + diffB
        val rightRaw = diffA * diffB
        val answer = a * b
        val fmtDiff: (Long) -> String = { d -> if (d >= 0) "+$d" else "$d" }

        val steps = mutableListOf(
            VedicStep("Pick nearest base of 10", "Base = $base ($digits digits on right)", "Measure how far each number sits from $base."),
            VedicStep("Calculate deviations", "$a → ${fmtDiff(diffA)},  $b → ${fmtDiff(diffB)}", "Deviation = number − base."),
            VedicStep("Cross-add for left part", "$a + (${fmtDiff(diffB)}) = $leftPart", "Same answer the other way: $b + (${fmtDiff(diffA)}) = ${b + diffA}.")
        )
        if (rightRaw >= 0) {
            val padded = rightRaw.toString().padStart(digits, '0')
            val carry = rightRaw / base
            val kept = rightRaw % base
            steps += VedicStep(
                "Multiply deviations",
                "(${fmtDiff(diffA)}) × (${fmtDiff(diffB)}) = $rightRaw",
                if (carry > 0) "Carry $carry left → ${leftPart + carry} | ${kept.toString().padStart(digits, '0')}."
                else "Keep as $digits digits → $padded."
            )
        } else {
            steps += VedicStep(
                "Fix negative right part",
                "(${fmtDiff(diffA)}) × (${fmtDiff(diffB)}) = $rightRaw",
                "Borrow 1 from $leftPart (= ${leftPart - 1}) and add $base to $rightRaw (= ${base + rightRaw})."
            )
        }
        steps += VedicStep("Combine result", "$a × $b = $answer", "Read left and right parts together.")

        return Result.success(WorkedSolution("$a × $b", answer.toString(), "Near-Base Multiplication", steps))
    }

    /** Sub-base multiplication (e.g. near 20, 30, 40, 50, 200, 500) using Proportionately rule. */
    fun subBaseMultiply(a: Long, b: Long): Result<WorkedSolution> {
        if (a !in 11..999 || b !in 11..999) {
            return Result.failure(IllegalArgumentException("Use numbers between 11 and 999."))
        }
        val avg = ((a + b) / 2.0).roundToLong()
        val workingBase = when {
            avg < 100 -> ((avg + 5) / 10) * 10L
            else -> ((avg + 50) / 100) * 100L
        }.coerceAtLeast(10L)
        val mainBase = if (workingBase < 100) 10L else 100L
        val digits = if (mainBase == 10L) 1 else 2
        val diffA = a - workingBase
        val diffB = b - workingBase
        val rawLeft = a + diffB
        val scaledLeft = rawLeft * (workingBase / mainBase)
        val rightProd = diffA * diffB
        val answer = a * b
        val fmtDiff: (Long) -> String = { d -> if (d >= 0) "+$d" else "$d" }

        return Result.success(
            WorkedSolution(
                expression = "$a × $b",
                answer = answer.toString(),
                methodName = "Sub-Base Multiply (Working Base $workingBase)",
                steps = listOf(
                    VedicStep(
                        "Choose working base & ratio",
                        "Working Base = $workingBase  (${workingBase / mainBase} × $mainBase)",
                        "Right side holds $digits digit(s); left side gets multiplied by ${workingBase / mainBase}."
                    ),
                    VedicStep(
                        "Find deviations",
                        "$a → ${fmtDiff(diffA)},  $b → ${fmtDiff(diffB)}",
                        "Subtract $workingBase from each number."
                    ),
                    VedicStep(
                        "Cross-add and scale left part",
                        "($a + (${fmtDiff(diffB)})) × ${workingBase / mainBase} = $rawLeft × ${workingBase / mainBase} = $scaledLeft",
                        "Scaling keeps the place value exact."
                    ),
                    VedicStep(
                        "Multiply deviations & combine",
                        "(${fmtDiff(diffA)}) × (${fmtDiff(diffB)}) = $rightProd → $answer",
                        "Combine $scaledLeft × $mainBase + ($rightProd) = $answer."
                    )
                )
            )
        )
    }

    fun crosswise2x2(a: Long, b: Long): Result<WorkedSolution> {
        if (a !in 10..99 || b !in 10..99) {
            return Result.failure(IllegalArgumentException("Enter two 2-digit numbers (10 to 99)."))
        }
        val a1 = (a / 10).toInt(); val a0 = (a % 10).toInt()
        val b1 = (b / 10).toInt(); val b0 = (b % 10).toInt()

        val u = a0 * b0; val uDigit = u % 10; val c1 = u / 10
        val midRaw = a1 * b0 + a0 * b1; val midTot = midRaw + c1; val tDigit = midTot % 10; val c2 = midTot / 10
        val hRaw = a1 * b1; val leftTot = hRaw + c2
        val answer = a * b

        return Result.success(
            WorkedSolution(
                expression = "$a × $b",
                answer = answer.toString(),
                methodName = "2-Digit Crosswise Multiply",
                steps = listOf(
                    VedicStep("1. Right vertical (ones)", "$a0 × $b0 = $u", "Write $uDigit" + if (c1 > 0) ", carry $c1." else "."),
                    VedicStep("2. Crosswise X (tens)", "($a1×$b0) + ($a0×$b1) = ${a1 * b0} + ${a0 * b1} = $midRaw", if (c1 > 0) "Add carry $c1 → $midTot. Write $tDigit, carry $c2." else "Write $tDigit" + if (c2 > 0) ", carry $c2." else "."),
                    VedicStep("3. Left vertical (hundreds+)", "$a1 × $b1 = $hRaw", if (c2 > 0) "Add carry $c2 → $leftTot." else "Keep $leftTot."),
                    VedicStep("Combine", "$leftTot$tDigit$uDigit = $answer", "One-line multiplication complete!")
                )
            )
        )
    }

    /** 3-digit × 3-digit Vertically & Crosswise (5-step symmetric pattern). */
    fun crosswise3x3(a: Long, b: Long): Result<WorkedSolution> {
        if (a !in 100..999 || b !in 100..999) {
            return Result.failure(IllegalArgumentException("Enter two 3-digit numbers (100 to 999)."))
        }
        val a2 = (a / 100).toInt(); val a1 = ((a / 10) % 10).toInt(); val a0 = (a % 10).toInt()
        val b2 = (b / 100).toInt(); val b1 = ((b / 10) % 10).toInt(); val b0 = (b % 10).toInt()

        val s1 = a0 * b0
        val d0 = s1 % 10; val c1 = s1 / 10

        val s2 = a1 * b0 + a0 * b1
        val t2 = s2 + c1; val d1 = t2 % 10; val c2 = t2 / 10

        val s3 = a2 * b0 + a1 * b1 + a0 * b2
        val t3 = s3 + c2; val d2 = t3 % 10; val c3 = t3 / 10

        val s4 = a2 * b1 + a1 * b2
        val t4 = s4 + c3; val d3 = t4 % 10; val c4 = t4 / 10

        val s5 = a2 * b2
        val left = s5 + c4
        val answer = a * b

        return Result.success(
            WorkedSolution(
                expression = "$a × $b",
                answer = answer.toString(),
                methodName = "3-Digit Crosswise (5-Step)",
                steps = listOf(
                    VedicStep("1. Right vertical (1 pair)", "$a0×$b0 = $s1", "Write $d0, carry $c1."),
                    VedicStep("2. Right cross (2 pairs)", "($a1×$b0)+($a0×$b1) = $s2  (+c$c1 = $t2)", "Write $d1, carry $c2."),
                    VedicStep("3. Star cross (3 pairs)", "($a2×$b0)+($a1×$b1)+($a0×$b2) = $s3  (+c$c2 = $t3)", "Write $d2, carry $c3."),
                    VedicStep("4. Left cross (2 pairs)", "($a2×$b1)+($a1×$b2) = $s4  (+c$c3 = $t4)", "Write $d3, carry $c4."),
                    VedicStep("5. Left vertical (1 pair)", "$a2×$b2 = $s5  (+c$c4 = $left)", "Combine: $left$d3$d2$d1$d0 = $answer.")
                )
            )
        )
    }

    /** General 2-digit square using Duplex (a² | 2ab | b²). */
    fun duplexSquare2Digit(n: Long): Result<WorkedSolution> {
        if (n !in 10..99) {
            return Result.failure(IllegalArgumentException("Enter a 2-digit number (10 to 99)."))
        }
        val a = (n / 10).toInt()
        val b = (n % 10).toInt()
        val right = b * b; val d0 = right % 10; val c1 = right / 10
        val mid = 2 * a * b; val midTot = mid + c1; val d1 = midTot % 10; val c2 = midTot / 10
        val left = a * a + c2
        val answer = n * n

        return Result.success(
            WorkedSolution(
                expression = "$n²",
                answer = answer.toString(),
                methodName = "Duplex 2-Digit Square",
                steps = listOf(
                    VedicStep("1. Square the ones digit (b²)", "$b² = $right", "Write $d0" + if (c1 > 0) ", carry $c1." else "."),
                    VedicStep("2. Double the product (2ab)", "2 × $a × $b = $mid", if (c1 > 0) "Add carry $c1 → $midTot. Write $d1, carry $c2." else "Write $d1, carry $c2."),
                    VedicStep("3. Square the tens digit (a²)", "$a² = ${a * a}", if (c2 > 0) "Add carry $c2 → $left." else "Keep $left."),
                    VedicStep("Combine", "$left$d1$d0 = $answer", "Works for every 2-digit square!")
                )
            )
        )
    }

    fun multiplyBy11(n: Long): Result<WorkedSolution> {
        if (n < 0 || n > 99999999) {
            return Result.failure(IllegalArgumentException("Enter a whole number between 0 and 99,999,999."))
        }
        if (n < 10) {
            return Result.success(
                WorkedSolution("$n × 11", "${n * 11}", "Multiply by 11", listOf(
                    VedicStep("Double the digit", "$n × 11 = ${n * 11}", "For any single digit, simply write it twice.")
                ))
            )
        }
        val digits = n.toString().map { it.digitToInt() }
        val padded = listOf(0) + digits + listOf(0)
        val lines = mutableListOf<String>()
        var carry = 0
        for (i in padded.size - 1 downTo 1) {
            val raw = padded[i - 1] + padded[i] + carry
            val d = raw % 10
            val nc = raw / 10
            val cNote = if (carry > 0) " + c$carry" else ""
            val nNote = if (nc > 0) " → write $d, carry $nc" else " → write $d"
            lines += "${padded[i - 1]} + ${padded[i]}$cNote = $raw$nNote"
            carry = nc
        }
        if (carry > 0) lines += "Leading carry = $carry"
        return Result.success(
            WorkedSolution(
                expression = "$n × 11",
                answer = "${n * 11}",
                methodName = "Shift & Add (× 11 Rule)",
                steps = listOf(
                    VedicStep("Pad with zeros", "0 ${digits.joinToString(" ")} 0", "Move right to left adding each adjacent pair."),
                    VedicStep("Add neighbor pairs", lines.joinToString("\n"), "Write the ones digit and carry the tens digit left."),
                    VedicStep("Final answer", "$n × 11 = ${n * 11}", "Combine digits left to right.")
                )
            )
        )
    }

    fun multiplyByNines(n: Long, ninesCount: Int): Result<WorkedSolution> {
        if (n <= 0 || ninesCount !in 1..5) {
            return Result.failure(IllegalArgumentException("Use a positive number and 1–5 nines."))
        }
        val ninesVal = "9".repeat(ninesCount).toLong()
        if (n > ninesVal) {
            val pow10 = 10.0.pow(ninesCount).toLong()
            val shifted = n * pow10
            val answer = shifted - n
            return Result.success(
                WorkedSolution(
                    expression = "$n × $ninesVal",
                    answer = "$answer",
                    methodName = "Multiply by ${ninesVal}",
                    steps = listOf(
                        VedicStep("Rewrite as power of 10 minus 1", "$n × ($pow10 − 1)", "Append $ninesCount zeros to $n."),
                        VedicStep("Subtract original number", "$shifted − $n = $answer", "No long multiplication needed!")
                    )
                )
            )
        }
        val left = n - 1
        val leftPad = left.toString().padStart(ninesCount, '0')
        val rightPad = (ninesVal - left).toString().padStart(ninesCount, '0')
        return Result.success(
            WorkedSolution(
                expression = "$n × $ninesVal",
                answer = "${n * ninesVal}",
                methodName = "One Less & 9's Complement",
                steps = listOf(
                    VedicStep("Subtract 1 for left part", "$n − 1 = $left", "Left side of the answer."),
                    VedicStep("Subtract each digit from 9", "$ninesVal − $leftPad = $rightPad", "9's complement gives the right side."),
                    VedicStep("Combine", "$left | $rightPad = ${n * ninesVal}", "Solved mentally in 2 seconds!")
                )
            )
        )
    }

    /** Fast multiply by 5, 25, or 125 by dividing by 2, 4, or 8. */
    fun multiplyByPowerOfFive(n: Long, multiplier: Long): Result<WorkedSolution> {
        if (n < 0 || n > 100_000) {
            return Result.failure(IllegalArgumentException("Enter a number between 0 and 100,000."))
        }
        val (divisor, pow10, zeros) = when (multiplier) {
            5L -> Triple(2L, 10L, 1)
            25L -> Triple(4L, 100L, 2)
            125L -> Triple(8L, 1000L, 3)
            else -> return Result.failure(IllegalArgumentException("Multiplier must be 5, 25, or 125."))
        }
        val q = n / divisor
        val r = n % divisor
        val answer = n * multiplier
        return Result.success(
            WorkedSolution(
                expression = "$n × $multiplier",
                answer = "$answer",
                methodName = "Fast × $multiplier Shortcut",
                steps = listOf(
                    VedicStep("Rewrite $multiplier as $pow10 / $divisor", "$n × ($pow10 ÷ $divisor)", "Dividing by $divisor is far faster than multiplying by $multiplier."),
                    VedicStep("Divide $n by $divisor", "$n ÷ $divisor = $q" + if (r > 0) " remainder $r" else " (exact)", "Quotient gives the leading digits."),
                    VedicStep("Shift by $zeros zero(s)", if (r == 0L) "$q × $pow10 = $answer" else "($q × $pow10) + ($r × $multiplier) = $answer", "Each remainder adds $multiplier.")
                )
            )
        )
    }

    fun lastDigitsSumTo10(a: Long, b: Long): Result<WorkedSolution> {
        if (a < 10 || b < 10 || a > 999 || b > 999) {
            return Result.failure(IllegalArgumentException("Use numbers between 10 and 999."))
        }
        val prefixA = a / 10; val prefixB = b / 10
        val lastA = a % 10; val lastB = b % 10
        if (prefixA != prefixB || lastA + lastB != 10L) {
            return Result.failure(IllegalArgumentException("Both numbers must share the same prefix and their last digits must sum to 10 (e.g. 63 × 67)."))
        }
        val left = prefixA * (prefixA + 1)
        val rightStr = (lastA * lastB).toString().padStart(2, '0')
        return Result.success(
            WorkedSolution(
                expression = "$a × $b",
                answer = "${a * b}",
                methodName = "Same Prefix, Last Digits = 10",
                steps = listOf(
                    VedicStep("Check pattern", "Prefix = $prefixA,  $lastA + $lastB = 10", "Shortcut matches!"),
                    VedicStep("Left part", "$prefixA × ${prefixA + 1} = $left", "Multiply prefix by next integer."),
                    VedicStep("Right part (2 digits)", "$lastA × $lastB = $rightStr", "Always pad single-digit results (e.g. 1×9 = 09)."),
                    VedicStep("Combine", "$left | $rightStr = ${a * b}", "Done!")
                )
            )
        )
    }

    fun yavadunamSquare100(n: Long): Result<WorkedSolution> {
        if (n !in 50..150) {
            return Result.failure(IllegalArgumentException("Enter a number near 100 (50 to 150)."))
        }
        val diff = n - 100
        val left = n + diff
        val sq = diff * diff
        val carry = sq / 100
        val right = (sq % 100).toString().padStart(2, '0')
        val sign = if (diff >= 0) "+$diff" else "$diff"
        return Result.success(
            WorkedSolution(
                expression = "$n²",
                answer = "${n * n}",
                methodName = "Square Near 100",
                steps = listOf(
                    VedicStep("Find gap from 100", "$n − 100 = $sign", "Compare $n against base 100."),
                    VedicStep("Add the gap", "$n + ($sign) = $left", "Left part before carry."),
                    VedicStep("Square the gap", "($sign)² = $sq", if (carry > 0) "Carry $carry left → ${left + carry} | $right." else "Keep 2 digits → $right."),
                    VedicStep("Final square", "$n² = ${n * n}", "Combine left and right.")
                )
            )
        )
    }

    fun subtractFromNextPowerOf10(n: Long): Result<WorkedSolution> {
        if (n <= 0 || n >= 10_000_000) {
            return Result.failure(IllegalArgumentException("Enter a positive integer below 10,000,000."))
        }
        val str = n.toString()
        val power = 10.0.pow(str.length).toLong()
        val lastNonZero = str.indexOfLast { it != '0' }
        val lines = str.indices.map { i ->
            val d = str[i].digitToInt()
            when {
                i < lastNonZero -> "9 − $d = ${9 - d}"
                i == lastNonZero -> "10 − $d = ${10 - d} (last non-zero)"
                else -> "0 → 0 (keep trailing zero)"
            }
        }
        return Result.success(
            WorkedSolution(
                expression = "$power − $n",
                answer = "${power - n}",
                methodName = "All from 9, Last from 10",
                steps = listOf(
                    VedicStep("Set up power of 10", "$power − $n", "Subtract left-to-right with zero borrowing."),
                    VedicStep("Apply digit rule", lines.joinToString("\n"), "Every digit from 9, last non-zero digit from 10."),
                    VedicStep("Final answer", "${power - n}", "Drop any leading zeros.")
                )
            )
        )
    }

    fun exactSquareRoot(n: Long): Result<WorkedSolution> {
        if (n < 1 || n > 9801) {
            return Result.failure(IllegalArgumentException("Enter a perfect square between 1 and 9,801 (99²)."))
        }
        val root = Math.round(Math.sqrt(n.toDouble()))
        if (root * root != n) {
            return Result.failure(IllegalArgumentException("$n is not a perfect square. Try 529, 1296, 2025, 4096, or 7569."))
        }
        if (n < 100) {
            return Result.success(WorkedSolution("√$n", "$root", "Direct Square Root", listOf(
                VedicStep("Single-digit square", "$root² = $n", "Directly from the 1–9 squares table.")
            )))
        }
        val lastDigit = (n % 10).toInt()
        val leftGroup = n / 100
        val tens = (root / 10).toInt()
        val onesOptions = when (lastDigit) {
            1 -> "1 or 9"
            4 -> "2 or 8"
            5 -> "5"
            6 -> "4 or 6"
            9 -> "3 or 7"
            0 -> "0"
            else -> "$root"
        }
        val product = tens * (tens + 1)
        val pickText = when {
            lastDigit == 5 || lastDigit == 0 -> "Only one option — ones digit is ${root % 10}."
            leftGroup < product -> "Compare $leftGroup < $tens×${tens + 1} ($product) → pick the SMALLER digit (${root % 10})."
            else -> "Compare $leftGroup ≥ $tens×${tens + 1} ($product) → pick the LARGER digit (${root % 10})."
        }
        return Result.success(
            WorkedSolution(
                expression = "√$n",
                answer = "$root",
                methodName = "Exact Square Root (Observation)",
                steps = listOf(
                    VedicStep("Split off last 2 digits", "$leftGroup | ${(n % 100).toString().padStart(2, '0')}", "Group pairs from the right."),
                    VedicStep("Tens digit from left group", "${tens}²=${tens * tens} ≤ $leftGroup < ${(tens + 1) * (tens + 1)}=${tens + 1}²", "Tens digit is $tens."),
                    VedicStep("Possible ones digits", "Ends in $lastDigit → $onesOptions", "Choose between the two candidates using $tens × ${tens + 1}."),
                    VedicStep("Pick exact ones digit", "√$n = $root", pickText)
                )
            )
        )
    }

    fun exactCubeRoot(n: Long): Result<WorkedSolution> {
        if (n < 1 || n > 970_299) {
            return Result.failure(IllegalArgumentException("Enter a perfect cube between 1 and 970,299 (99³)."))
        }
        val root = Math.round(Math.cbrt(n.toDouble()))
        if (root * root * root != n) {
            return Result.failure(IllegalArgumentException("$n is not a perfect cube. Try 1728, 12167, 19683, or 110592."))
        }
        val lastDigit = (n % 10).toInt()
        val onesRoot = (root % 10).toInt()
        val leftGroup = n / 1000
        val tensRoot = (root / 10).toInt()
        val steps = if (n < 1000) {
            listOf(VedicStep("Direct lookup", "∛$n = $root", "From the 1–9 cubes table."))
        } else {
            listOf(
                VedicStep("Split off last 3 digits", "$leftGroup | ${(n % 1000).toString().padStart(3, '0')}", "Always separate the rightmost 3 digits."),
                VedicStep("Ones digit swap map", "Ends in $lastDigit → $onesRoot", "Only 2↔8 and 3↔7 swap; 0,1,4,5,6,9 stay the same!"),
                VedicStep("Tens digit from left group", "${tensRoot}³=${tensRoot * tensRoot * tensRoot} ≤ $leftGroup < ${(tensRoot + 1) * (tensRoot + 1) * (tensRoot + 1)}=${tensRoot + 1}³", "Tens digit is $tensRoot."),
                VedicStep("Combine", "∛$n = $root", "Exact cube root found in seconds.")
            )
        }
        return Result.success(WorkedSolution("∛$n", "$root", "Exact Cube Root (Observation)", steps))
    }

    fun divideBy9(n: Long): Result<WorkedSolution> {
        if (n < 0 || n > 999_999) {
            return Result.failure(IllegalArgumentException("Enter a non-negative integer up to 999,999."))
        }
        val q = n / 9; val r = n % 9
        val digits = n.toString().map { it.digitToInt() }
        val running = mutableListOf<Int>()
        var sum = 0
        for (d in digits) { sum += d; running.add(sum) }
        val stepLine = if (digits.size == 1) "Single digit $n → Q = $q, R = $r"
        else "Running sums: ${running.dropLast(1).joinToString(", ")}  |  Raw remainder = ${running.last()}"
        val note = if (digits.size > 1 && running.last() >= 9) {
            "Remainder sum ${running.last()} ≥ 9, so add ${running.last() / 9} to quotient and keep R = $r."
        } else "Keep running sums as quotient digits."
        return Result.success(
            WorkedSolution("$n ÷ 9", if (r == 0L) "$q" else "$q R $r", "Fast Division by 9", listOf(
                VedicStep("Cumulative digit sums", stepLine, "Bring down the first digit and keep adding across."),
                VedicStep("Carry adjustment", "Quotient = $q, Remainder = $r", note)
            ))
        )
    }

    fun percentShortcut(percent: Long, value: Long): Result<WorkedSolution> {
        if (percent !in 1..200 || value !in 1..1_000_000) {
            return Result.failure(IllegalArgumentException("Use percent 1–200 and a positive number."))
        }
        val exact = (percent * value) / 100.0
        val exactStr = if (exact == exact.toLong().toDouble()) exact.toLong().toString()
        else "%.2f".format(exact).trimEnd('0').trimEnd('.')

        val tens = (percent / 10) * 10
        val rem = percent % 10
        val tenPct = value / 10.0
        val onePct = value / 100.0
        val fmt: (Double) -> String = { v -> if (v == v.toLong().toDouble()) v.toLong().toString() else "%.2f".format(v).trimEnd('0').trimEnd('.') }

        val steps = mutableListOf<VedicStep>()
        if (value % 25 == 0L || value % 50 == 0L) {
            steps += VedicStep("Swap trick! (P% of N = N% of P)", "$percent% of $value = $value% of $percent", "Swapping often turns a messy % into an easy fraction like 25% (÷4) or 50% (÷2).")
        }
        steps += VedicStep("Anchor at 10% & 1%", "10% of $value = ${fmt(tenPct)},  1% = ${fmt(onePct)}", "Just shift the decimal point left by 1 or 2 places.")
        if (rem == 5L) {
            val tensVal = (tens / 10) * tenPct
            val fiveVal = tenPct / 2.0
            steps += VedicStep("Split as $tens% + 5%", "${fmt(tensVal)} + ${fmt(fiveVal)} = $exactStr", "5% is simply half of 10%.")
        } else {
            val partA = tens * onePct
            val partB = rem * onePct
            steps += VedicStep("Split as $tens% + $rem%", "${fmt(partA)} + ${fmt(partB)} = $exactStr", "Add the easy chunks together mentally.")
        }
        return Result.success(WorkedSolution("$percent% of $value", exactStr, "Mental Percentage Split", steps))
    }

    fun butterflyFractionAdd(rawA: String, rawB: String): Result<WorkedSolution> {
        val pA = parseFraction(rawA) ?: return Result.failure(IllegalArgumentException("Enter first fraction like 2/3."))
        val pB = parseFraction(rawB) ?: return Result.failure(IllegalArgumentException("Enter second fraction like 3/5."))
        val (n1, d1) = pA; val (n2, d2) = pB
        val leftWing = n1 * d2
        val rightWing = n2 * d1
        val rawNum = leftWing + rightWing
        val rawDen = d1 * d2
        val g = gcd(abs(rawNum), abs(rawDen)).coerceAtLeast(1L)
        val simpNum = rawNum / g
        val simpDen = rawDen / g
        val dec = "%.3f".format(simpNum.toDouble() / simpDen.toDouble()).trimEnd('0').trimEnd('.')

        return Result.success(
            WorkedSolution(
                expression = "$n1/$d1 + $n2/$d2",
                answer = if (simpDen == 1L) "$simpNum" else "$simpNum/$simpDen",
                methodName = "Butterfly Cross-Multiply Fractions",
                steps = listOf(
                    VedicStep("Cross-multiply the wings", "($n1 × $d2) + ($n2 × $d1) = $leftWing + $rightWing = $rawNum", "This forms the numerator."),
                    VedicStep("Multiply denominators", "$d1 × $d2 = $rawDen", "This forms the denominator → $rawNum/$rawDen."),
                    VedicStep("Simplify & decimal", if (g > 1) "Divide by GCD($g) → $simpNum/$simpDen (≈ $dec)" else "$simpNum/$simpDen (≈ $dec)", "Already in simplest form" + if (g > 1) " after dividing by $g." else ".")
                )
            )
        )
    }

    private fun parseFraction(raw: String): Pair<Long, Long>? {
        val parts = raw.trim().split("/")
        if (parts.size != 2) return null
        val n = parts[0].trim().toLongOrNull() ?: return null
        val d = parts[1].trim().toLongOrNull() ?: return null
        if (d <= 0 || n !in 0..999 || d > 999) return null
        return n to d
    }

    fun gcd(a: Long, b: Long): Long {
        var x = a; var y = b
        while (y != 0L) { val t = x % y; x = y; y = t }
        return x
    }
}
