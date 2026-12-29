package com.vedicmathsmaster.app.engine

import com.vedicmathsmaster.app.model.LabMethod
import com.vedicmathsmaster.app.model.VedicStep
import com.vedicmathsmaster.app.model.WorkedSolution
import kotlin.math.abs
import kotlin.math.pow

object VedicMathEngine {

    fun solveLab(method: LabMethod, rawA: String, rawB: String?): Result<WorkedSolution> {
        val a = rawA.trim().toLongOrNull()
            ?: return Result.failure(IllegalArgumentException("Enter a valid whole number."))
        val b = rawB?.trim()?.toLongOrNull()

        return when (method) {
            LabMethod.SQUARE_ENDING_5 -> squareEndingIn5(a)
            LabMethod.NIKHILAM_BASE -> {
                if (b == null) Result.failure(IllegalArgumentException("Enter the second number."))
                else nikhilamMultiply(a, b)
            }
            LabMethod.MULTIPLY_BY_11 -> multiplyBy11(a)
            LabMethod.MULTIPLY_BY_NINES -> {
                val ninesCount = b?.toInt()
                    ?: return Result.failure(IllegalArgumentException("Enter how many 9s (1–5)."))
                multiplyByNines(a, ninesCount)
            }
            LabMethod.CROSSWISE_2X2 -> {
                if (b == null) Result.failure(IllegalArgumentException("Enter the second 2-digit number."))
                else crosswise2x2(a, b)
            }
            LabMethod.LAST_DIGITS_SUM_10 -> {
                if (b == null) Result.failure(IllegalArgumentException("Enter the second number."))
                else lastDigitsSumTo10(a, b)
            }
            LabMethod.YAVADUNAM_SQUARE -> yavadunamSquare100(a)
            LabMethod.SUBTRACT_FROM_POWER_10 -> subtractFromNextPowerOf10(a)
            LabMethod.CUBE_ROOT -> exactCubeRoot(a)
            LabMethod.DIVIDE_BY_9 -> divideBy9(a)
        }
    }

    /** Ekadhikena Purvena: Squaring any positive number ending in 5. */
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
                sutraName = "Ekadhikena Purvena",
                steps = listOf(
                    VedicStep(
                        "Split the number",
                        "$n → $prefix | 5",
                        "Separate the leading digits ($prefix) from the final digit (5)."
                    ),
                    VedicStep(
                        "One more than the previous",
                        "$prefix × ($prefix + 1) = $prefix × $next = $left",
                        "Multiply the leading part by the very next integer."
                    ),
                    VedicStep(
                        "Square the 5 and combine",
                        "$left | 25 → $answer",
                        "The right side is always 5² = 25. Append 25 after $left."
                    )
                )
            )
        )
    }

    /** Nikhilam Navatashcaramam Dashatah: Multiplication near powers of 10. */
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
            VedicStep(
                "Pick nearest base of 10",
                "Base = $base ($digits-digit right part)",
                "Measure each number's deviation from $base."
            ),
            VedicStep(
                "Find deviations",
                "$a → ${fmtDiff(diffA)},  $b → ${fmtDiff(diffB)}",
                "Deviation = number − base."
            ),
            VedicStep(
                "Cross-add for left part",
                "$a + (${fmtDiff(diffB)}) = $leftPart",
                "Equivalently, $b + (${fmtDiff(diffA)}) = ${b + diffA}."
            )
        )

        if (rightRaw >= 0) {
            val padded = rightRaw.toString().padStart(digits, '0')
            val carry = if (rightRaw >= base) rightRaw / base else 0L
            val kept = rightRaw % base
            steps += VedicStep(
                "Multiply deviations for right part",
                "(${fmtDiff(diffA)}) × (${fmtDiff(diffB)}) = $rightRaw",
                if (carry > 0) {
                    "Since $rightRaw has more than $digits digits, carry $carry to $leftPart → ${leftPart + carry} | ${kept.toString().padStart(digits, '0')}."
                } else {
                    "Pad to $digits digits → $padded."
                }
            )
        } else {
            val adjustedLeft = leftPart - 1
            val positiveRight = base + rightRaw
            steps += VedicStep(
                "Handle negative right product",
                "(${fmtDiff(diffA)}) × (${fmtDiff(diffB)}) = $rightRaw",
                "Borrow 1 from left part ($leftPart − 1 = $adjustedLeft) and add base ($base + ($rightRaw) = $positiveRight)."
            )
        }

        steps += VedicStep(
            "Final answer",
            "$a × $b = $answer",
            "Combine left and right parts."
        )

        return Result.success(
            WorkedSolution(
                expression = "$a × $b",
                answer = answer.toString(),
                sutraName = "Nikhilam Navatashcaramam Dashatah",
                steps = steps
            )
        )
    }

    /** Instant multiplication by 11 using adjacent digit sums with carry. */
    fun multiplyBy11(n: Long): Result<WorkedSolution> {
        if (n < 0 || n > 99999999) {
            return Result.failure(IllegalArgumentException("Enter a whole number between 0 and 99,999,999."))
        }
        if (n < 10) {
            return Result.success(
                WorkedSolution(
                    expression = "$n × 11",
                    answer = (n * 11).toString(),
                    sutraName = "Shift & Add (× 11 Rule)",
                    steps = listOf(
                        VedicStep(
                            "Repeat single digit",
                            "$n × 11 = ${n * 11}",
                            "For any single digit, simply write it twice."
                        )
                    )
                )
            )
        }

        val digitChars = n.toString().map { it.digitToInt() }
        val padded = listOf(0) + digitChars + listOf(0)
        val sumLines = mutableListOf<String>()
        var carry = 0
        val outDigits = mutableListOf<Int>()

        for (i in padded.size - 1 downTo 1) {
            val right = padded[i]
            val left = padded[i - 1]
            val raw = left + right + carry
            val digit = raw % 10
            val nextCarry = raw / 10
            val carryNote = if (carry > 0) " + carry $carry" else ""
            val nextNote = if (nextCarry > 0) " (write $digit, carry $nextCarry)" else " (write $digit)"
            sumLines += "$left + $right$carryNote = $raw$nextNote"
            outDigits.add(digit)
            carry = nextCarry
        }
        if (carry > 0) {
            outDigits.add(carry)
            sumLines += "Leading carry = $carry"
        }

        val answer = n * 11
        return Result.success(
            WorkedSolution(
                expression = "$n × 11",
                answer = answer.toString(),
                sutraName = "Shift & Add (× 11 Rule)",
                steps = listOf(
                    VedicStep(
                        "Imagine leading & trailing zeros",
                        "0 ${digitChars.joinToString(" ")} 0",
                        "Every digit pair gives one digit of the answer, moving right to left."
                    ),
                    VedicStep(
                        "Add adjacent pairs (R → L)",
                        sumLines.joinToString("\n"),
                        "Keep the units digit of each sum and carry the tens digit left."
                    ),
                    VedicStep(
                        "Read final answer",
                        "$n × 11 = $answer",
                        "Combining the digits gives $answer."
                    )
                )
            )
        )
    }

    /** Ekanyunena Purvena: Multiplying n by (10^k - 1), i.e., k nines. */
    fun multiplyByNines(n: Long, ninesCount: Int): Result<WorkedSolution> {
        if (n <= 0 || ninesCount !in 1..5) {
            return Result.failure(IllegalArgumentException("Use a positive number and 1–5 nines."))
        }
        val ninesStr = "9".repeat(ninesCount)
        val ninesVal = ninesStr.toLong()
        if (n > ninesVal) {
            // Still valid via shift-and-subtract fallback!
            val pow10 = 10.0.pow(ninesCount).toLong()
            val shifted = n * pow10
            val answer = shifted - n
            return Result.success(
                WorkedSolution(
                    expression = "$n × $ninesVal",
                    answer = answer.toString(),
                    sutraName = "Ekanyunena Purvena (General)",
                    steps = listOf(
                        VedicStep(
                            "Rewrite $ninesVal as ($pow10 − 1)",
                            "$n × $ninesVal = $n × ($pow10 − 1)",
                            "When $n has more digits than $ninesVal, append $ninesCount zeros and subtract $n."
                        ),
                        VedicStep(
                            "Subtract original number",
                            "$shifted − $n = $answer",
                            "Much faster mentally than long multiplication!"
                        )
                    )
                )
            )
        }

        val left = n - 1
        val leftPadded = left.toString().padStart(ninesCount, '0')
        val right = ninesVal - left
        val rightPadded = right.toString().padStart(ninesCount, '0')
        val answer = n * ninesVal

        return Result.success(
            WorkedSolution(
                expression = "$n × $ninesVal",
                answer = answer.toString(),
                sutraName = "Ekanyunena Purvena",
                steps = listOf(
                    VedicStep(
                        "One less than the multiplicand",
                        "$n − 1 = $left",
                        "This forms the left side of the answer."
                    ),
                    VedicStep(
                        "All from 9, complement",
                        "$ninesVal − $leftPadded = $rightPadded",
                        "Subtract each digit of $leftPadded from 9 to get the right side."
                    ),
                    VedicStep(
                        "Join left and right",
                        "$left | $rightPadded → $answer",
                        "Zero long multiplication needed!"
                    )
                )
            )
        )
    }

    /** Urdhva-Tiryagbhyam: General 2-digit × 2-digit vertically & crosswise. */
    fun crosswise2x2(a: Long, b: Long): Result<WorkedSolution> {
        if (a !in 10..99 || b !in 10..99) {
            return Result.failure(IllegalArgumentException("Enter two 2-digit numbers (10 to 99)."))
        }
        val a1 = (a / 10).toInt()
        val a0 = (a % 10).toInt()
        val b1 = (b / 10).toInt()
        val b0 = (b % 10).toInt()

        val unitsRaw = a0 * b0
        val unitsDigit = unitsRaw % 10
        val carry1 = unitsRaw / 10

        val crossRaw = (a1 * b0) + (a0 * b1)
        val midTotal = crossRaw + carry1
        val tensDigit = midTotal % 10
        val carry2 = midTotal / 10

        val hundredsRaw = a1 * b1
        val leftTotal = hundredsRaw + carry2
        val answer = a * b

        return Result.success(
            WorkedSolution(
                expression = "$a × $b",
                answer = answer.toString(),
                sutraName = "Urdhva-Tiryagbhyam",
                steps = listOf(
                    VedicStep(
                        "1. Right vertical (units)",
                        "$a0 × $b0 = $unitsRaw",
                        "Write $unitsDigit" + if (carry1 > 0) ", carry $carry1." else "."
                    ),
                    VedicStep(
                        "2. Crosswise (tens)",
                        "($a1 × $b0) + ($a0 × $b1) = ${a1 * b0} + ${a0 * b1} = $crossRaw",
                        if (carry1 > 0) "Add carry $carry1 → $midTotal. Write $tensDigit, carry $carry2."
                        else "Write $tensDigit" + if (carry2 > 0) ", carry $carry2." else "."
                    ),
                    VedicStep(
                        "3. Left vertical (hundreds+)",
                        "$a1 × $b1 = $hundredsRaw",
                        if (carry2 > 0) "Add carry $carry2 → $leftTotal." else "Keep $leftTotal."
                    ),
                    VedicStep(
                        "Combine digits",
                        "$leftTotal$tensDigit$unitsDigit = $answer",
                        "Vertically and crosswise solves any 2×2 in a single line!"
                    )
                )
            )
        )
    }

    /** Antyayordashake'pi: Same prefix, units digits sum to 10. */
    fun lastDigitsSumTo10(a: Long, b: Long): Result<WorkedSolution> {
        if (a < 10 || b < 10 || a > 999 || b > 999) {
            return Result.failure(IllegalArgumentException("Use numbers between 10 and 999."))
        }
        val prefixA = a / 10
        val prefixB = b / 10
        val lastA = a % 10
        val lastB = b % 10
        if (prefixA != prefixB || lastA + lastB != 10L) {
            return Result.failure(
                IllegalArgumentException("Both numbers must share the same leading digits and their last digits must add up to 10 (e.g. 63 × 67).")
            )
        }
        val left = prefixA * (prefixA + 1)
        val right = lastA * lastB
        val rightStr = right.toString().padStart(2, '0')
        val answer = a * b

        return Result.success(
            WorkedSolution(
                expression = "$a × $b",
                answer = answer.toString(),
                sutraName = "Antyayordashake'pi",
                steps = listOf(
                    VedicStep(
                        "Verify the pattern",
                        "Prefix = $prefixA,  last digits: $lastA + $lastB = 10",
                        "When leading digits match and ones digits sum to 10, this shortcut applies."
                    ),
                    VedicStep(
                        "Left part: prefix × (prefix + 1)",
                        "$prefixA × ${prefixA + 1} = $left",
                        "Multiply the common prefix by one more than itself."
                    ),
                    VedicStep(
                        "Right part: multiply ones digits",
                        "$lastA × $lastB = $rightStr",
                        "Always write as 2 digits (e.g. 1 × 9 = 09)."
                    ),
                    VedicStep(
                        "Combine",
                        "$left | $rightStr → $answer",
                        "Result is $answer."
                    )
                )
            )
        )
    }

    /** Yavadunam: Squaring numbers close to 100. */
    fun yavadunamSquare100(n: Long): Result<WorkedSolution> {
        if (n !in 50..150) {
            return Result.failure(IllegalArgumentException("Enter a number near 100 (between 50 and 150)."))
        }
        val diff = n - 100
        val left = n + diff
        val sq = diff * diff
        val carry = sq / 100
        val right = (sq % 100).toString().padStart(2, '0')
        val finalLeft = left + carry
        val answer = n * n
        val dir = if (diff >= 0) "surplus" else "deficiency"
        val sign = if (diff >= 0) "+$diff" else "$diff"

        return Result.success(
            WorkedSolution(
                expression = "$n²",
                answer = answer.toString(),
                sutraName = "Yavadunam",
                steps = listOf(
                    VedicStep(
                        "Find $dir from base 100",
                        "$n − 100 = $sign",
                        "Compare how far $n is from 100."
                    ),
                    VedicStep(
                        "Add the deviation to $n",
                        "$n + ($sign) = $left",
                        "This is the left part before any carry."
                    ),
                    VedicStep(
                        "Square the deviation",
                        "($sign)² = $sq",
                        if (carry > 0) "Base 100 holds 2 digits on the right. Carry $carry to $left → $finalLeft | $right."
                        else "Write as 2 digits → $right."
                    ),
                    VedicStep(
                        "Final square",
                        "$n² = $answer",
                        "Combine parts to get $answer."
                    )
                )
            )
        )
    }

    /** Nikhilam Subtraction: All from 9 and the last from 10. */
    fun subtractFromNextPowerOf10(n: Long): Result<WorkedSolution> {
        if (n <= 0 || n >= 10_000_000) {
            return Result.failure(IllegalArgumentException("Enter a positive integer below 10,000,000."))
        }
        val str = n.toString()
        val power = 10.0.pow(str.length).toLong()
        val answer = power - n

        // Find last non-zero digit
        val lastNonZero = str.indexOfLast { it != '0' }
        val lines = mutableListOf<String>()
        for (i in str.indices) {
            val d = str[i].digitToInt()
            when {
                i < lastNonZero -> lines += "9 − $d = ${9 - d}"
                i == lastNonZero -> lines += "10 − $d = ${10 - d} (last non-zero)"
                else -> lines += "0 → 0 (keep trailing zero)"
            }
        }

        return Result.success(
            WorkedSolution(
                expression = "$power − $n",
                answer = answer.toString(),
                sutraName = "Nikhilam (All from 9, Last from 10)",
                steps = listOf(
                    VedicStep(
                        "Target power of 10",
                        "$power − $n",
                        "Subtract every digit from 9, and the last non-zero digit from 10."
                    ),
                    VedicStep(
                        "Digit-by-digit subtraction",
                        lines.joinToString("\n"),
                        "No borrowing needed at all!"
                    ),
                    VedicStep(
                        "Final answer",
                        "$power − $n = $answer",
                        "Drop any leading zeros for the final value."
                    )
                )
            )
        )
    }

    /** Vilokanam: Exact cube root of a perfect cube up to 99³. */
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
            listOf(
                VedicStep(
                    "Direct lookup",
                    "∛$n = $root",
                    "Single-digit cubes: 1³=1, 2³=8, 3³=27, 4³=64, 5³=125, 6³=216, 7³=343, 8³=512, 9³=729."
                )
            )
        } else {
            listOf(
                VedicStep(
                    "Split off the last 3 digits",
                    "$leftGroup | ${(n % 1000).toString().padStart(3, '0')}",
                    "Always group the last three digits on the right."
                ),
                VedicStep(
                    "Ones digit by observation",
                    "Ends in $lastDigit → ones digit is $onesRoot",
                    "Pairs swap (2↔8, 3↔7); all other digits (0,1,4,5,6,9) stay the same!"
                ),
                VedicStep(
                    "Tens digit from left group",
                    "${tensRoot}³ = ${tensRoot * tensRoot * tensRoot} ≤ $leftGroup < ${(tensRoot + 1) * (tensRoot + 1) * (tensRoot + 1)} = ${tensRoot + 1}³",
                    "Find the largest cube less than or equal to $leftGroup → tens digit is $tensRoot."
                ),
                VedicStep(
                    "Final cube root",
                    "∛$n = $root",
                    "Combine tens ($tensRoot) and ones ($onesRoot)."
                )
            )
        }

        return Result.success(
            WorkedSolution(
                expression = "∛$n",
                answer = root.toString(),
                sutraName = "Vilokanam (By Mere Observation)",
                steps = steps
            )
        )
    }

    /** Vedic fast division by 9 using running cumulative digit sums. */
    fun divideBy9(n: Long): Result<WorkedSolution> {
        if (n < 0 || n > 999_999) {
            return Result.failure(IllegalArgumentException("Enter a non-negative integer up to 999,999."))
        }
        val q = n / 9
        val r = n % 9
        val digits = n.toString().map { it.digitToInt() }
        val running = mutableListOf<Int>()
        var sum = 0
        for (d in digits) {
            sum += d
            running.add(sum)
        }
        val stepLine = if (digits.size == 1) {
            "Single digit $n → Q = $q, R = $r"
        } else {
            val rawQ = running.dropLast(1)
            val rawR = running.last()
            "Running sums: ${rawQ.joinToString(", ")}  |  Remainder sum = $rawR"
        }
        val carryNote = if (digits.size > 1 && running.last() >= 9) {
            "Since remainder sum ${running.last()} ≥ 9, adjust by dividing ${running.last()} by 9 (adds ${running.last() / 9} to quotient, final R = $r)."
        } else {
            "Keep running sums as quotient digits (adjusting any ≥ 10 carries left)."
        }

        return Result.success(
            WorkedSolution(
                expression = "$n ÷ 9",
                answer = if (r == 0L) "$q" else "$q R $r",
                sutraName = "Nikhilam Division by 9",
                steps = listOf(
                    VedicStep(
                        "Take cumulative digit sums",
                        stepLine,
                        "Bring down the first digit, then keep adding the next digit across."
                    ),
                    VedicStep(
                        "Adjust carries & remainder",
                        "Quotient = $q,  Remainder = $r",
                        carryNote
                    )
                )
            )
        )
    }

    fun formatDeviation(diff: Long): String = if (diff >= 0) "+$diff" else "$diff"
    fun absDiffLabel(diff: Long): String = abs(diff).toString()
}
