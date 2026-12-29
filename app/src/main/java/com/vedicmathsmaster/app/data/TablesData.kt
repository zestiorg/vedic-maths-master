package com.vedicmathsmaster.app.data

data class FractionRow(val fraction: String, val decimal: String, val percent: String, val speedTip: String)
data class DivisibilityRule(val divisor: String, val rule: String, val example: String)
data class PowerRow(val exp: String, val pow2: String, val pow3: String)
data class DigitMapRow(val rootLast: String, val squareLast: String, val cubeLast: String, val note: String)

object TablesData {

    val multiplicationRange: IntRange = 1..30

    val squaresRange: IntRange = 1..50

    val cubesRange: IntRange = 1..20

    val fractionConversions: List<FractionRow> = listOf(
        FractionRow("1/2", "0.50", "50%", "Divide by 2"),
        FractionRow("1/3", "0.333…", "33.33%", "Repeat 3s"),
        FractionRow("2/3", "0.666…", "66.67%", "Double 1/3"),
        FractionRow("1/4", "0.25", "25%", "Half of half"),
        FractionRow("3/4", "0.75", "75%", "Three quarters"),
        FractionRow("1/5", "0.20", "20%", "Double & ÷ 10"),
        FractionRow("2/5", "0.40", "40%", "2 × 20%"),
        FractionRow("3/5", "0.60", "60%", "3 × 20%"),
        FractionRow("4/5", "0.80", "80%", "100% − 20%"),
        FractionRow("1/6", "0.166…", "16.67%", "Half of 1/3"),
        FractionRow("5/6", "0.833…", "83.33%", "100% − 16.67%"),
        FractionRow("1/7", "0.142857…", "14.28%", "Magic loop 14-28-57"),
        FractionRow("2/7", "0.285714…", "28.57%", "Loop starts at 28"),
        FractionRow("3/7", "0.428571…", "42.86%", "Loop starts at 42"),
        FractionRow("1/8", "0.125", "12.5%", "Half of 25%"),
        FractionRow("3/8", "0.375", "37.5%", "3 × 12.5%"),
        FractionRow("5/8", "0.625", "62.5%", "5 × 12.5%"),
        FractionRow("7/8", "0.875", "87.5%", "100% − 12.5%"),
        FractionRow("1/9", "0.111…", "11.11%", "Repeat 1s"),
        FractionRow("1/10", "0.10", "10%", "Shift decimal 1 left"),
        FractionRow("1/11", "0.0909…", "9.09%", "Multiples of 9 repeat"),
        FractionRow("1/12", "0.0833…", "8.33%", "Half of 1/6"),
        FractionRow("1/13", "0.0769…", "7.69%", "≈ 7.7%"),
        FractionRow("1/14", "0.0714…", "7.14%", "Half of 1/7"),
        FractionRow("1/15", "0.0666…", "6.67%", "1/3 of 20%"),
        FractionRow("1/16", "0.0625", "6.25%", "Half of 12.5%"),
        FractionRow("1/17", "0.0588…", "5.88%", "≈ 5.9%"),
        FractionRow("1/18", "0.0555…", "5.56%", "Half of 1/9"),
        FractionRow("1/19", "0.0526…", "5.26%", "≈ 5.26%"),
        FractionRow("1/20", "0.05", "5%", "Half of 10%")
    )

    val powersTable: List<PowerRow> = (1..12).map { e ->
        val p2 = (1L shl e).toString()
        val p3 = if (e <= 9) Math.pow(3.0, e.toDouble()).toLong().toString() else "—"
        PowerRow("n = $e", "2^$e = $p2", if (p3 == "—") "—" else "3^$e = $p3")
    }

    val divisibilityRules: List<DivisibilityRule> = listOf(
        DivisibilityRule("2", "Last digit is even (0, 2, 4, 6, 8).", "486 → ends in 6 ✓"),
        DivisibilityRule("3", "Sum of digits is divisible by 3.", "471 → 4+7+1=12 ✓"),
        DivisibilityRule("4", "Last 2 digits form a multiple of 4.", "7324 → 24 ÷ 4 = 6 ✓"),
        DivisibilityRule("5", "Last digit is 0 or 5.", "195 → ends in 5 ✓"),
        DivisibilityRule("6", "Divisible by BOTH 2 and 3.", "234 → even & sum 9 ✓"),
        DivisibilityRule("7", "Double last digit, subtract from rest (repeat).", "343 → 34 − 6 = 28 ✓"),
        DivisibilityRule("8", "Last 3 digits form a multiple of 8.", "5160 → 160 ÷ 8 = 20 ✓"),
        DivisibilityRule("9", "Sum of digits is a multiple of 9 (cast out 9s).", "729 → 7+2+9=18 ✓"),
        DivisibilityRule("10", "Last digit is 0.", "840 → ends in 0 ✓"),
        DivisibilityRule("11", "Alternating digit sum is 0 or multiple of 11.", "2728 → (2+2)−(7+8)=−11 ✓"),
        DivisibilityRule("12", "Divisible by BOTH 3 and 4.", "348 → sum 15 & 48 ✓"),
        DivisibilityRule("13", "Add 4 × last digit to the rest (repeat).", "325 → 32 + 20 = 52 (4×13) ✓"),
        DivisibilityRule("17", "Subtract 5 × last digit from the rest.", "221 → 22 − 5 = 17 ✓"),
        DivisibilityRule("19", "Add 2 × last digit to the rest.", "266 → 26 + 12 = 38 (2×19) ✓")
    )

    val digitEndingMap: List<DigitMapRow> = listOf(
        DigitMapRow("0", "0", "0", "Exact match"),
        DigitMapRow("1", "1", "1", "Exact match"),
        DigitMapRow("2", "4", "8", "Cube swaps 2 ↔ 8"),
        DigitMapRow("3", "9", "7", "Cube swaps 3 ↔ 7"),
        DigitMapRow("4", "6", "4", "Cube stays 4"),
        DigitMapRow("5", "5", "5", "Always ends in 5 (sq ends 25)"),
        DigitMapRow("6", "6", "6", "Always ends in 6"),
        DigitMapRow("7", "9", "3", "Cube swaps 7 ↔ 3"),
        DigitMapRow("8", "4", "2", "Cube swaps 8 ↔ 2"),
        DigitMapRow("9", "1", "9", "Cube stays 9")
    )

    val complementPairs10: List<Pair<Int, Int>> = listOf(1 to 9, 2 to 8, 3 to 7, 4 to 6, 5 to 5)

    fun tableTip(n: Int): String = when (n) {
        9 -> "Tens goes up (+1), ones goes down (−1). Digit sum is always 9!"
        11 -> "For 1–9 repeat the digit; for 2-digit numbers put their sum in the middle."
        12 -> "Do 10× then add 2× (double)."
        15 -> "Do 10× then add half of it."
        18 -> "Do 20× minus 2×."
        19 -> "Do 20× minus the number itself!"
        25 -> "Divide by 4 and attach two zeros (00)."
        else -> if (n in 13..19) "Split as (10 × k) + (${n - 10} × k) for instant speed."
        else if (n in 21..29) "Split as (20 × k) + (${n - 20} × k)."
        else "Keep practicing $n× until answers pop out under 1.5 seconds!"
    }
}
