package com.vedicmathsmaster.app.engine

import com.vedicmathsmaster.app.model.PracticeMode
import com.vedicmathsmaster.app.model.PracticeQuestion
import com.vedicmathsmaster.app.model.VedicStep
import com.vedicmathsmaster.app.model.WorkedSolution
import kotlin.random.Random

object ProblemGenerator {

    private val mixedPool = listOf(
        PracticeMode.TABLES_12_20,
        PracticeMode.SQUARES_11_30,
        PracticeMode.SQUARES_END_5,
        PracticeMode.MULTIPLY_11,
        PracticeMode.MULTIPLY_5_25,
        PracticeMode.NIKHILAM_100,
        PracticeMode.SUB_BASE_50,
        PracticeMode.MULTIPLY_99,
        PracticeMode.LAST_SUM_10,
        PracticeMode.YAVADUNAM,
        PracticeMode.CROSSWISE,
        PracticeMode.SUBTRACT_1000,
        PracticeMode.SQUARE_ROOT,
        PracticeMode.CUBE_ROOT,
        PracticeMode.PERCENT_QUICK
    )

    fun nextQuestion(mode: PracticeMode, random: Random = Random.Default): PracticeQuestion {
        val chosen = if (mode == PracticeMode.MIXED) mixedPool.random(random) else mode
        return when (chosen) {
            PracticeMode.TABLES_12_20 -> genTables(random)
            PracticeMode.SQUARES_11_30 -> genSquares11To30(random)
            PracticeMode.SQUARES_END_5 -> genSquareEnd5(random)
            PracticeMode.MULTIPLY_11 -> genMultiply11(random)
            PracticeMode.MULTIPLY_5_25 -> genMultiply5Or25(random)
            PracticeMode.NIKHILAM_100 -> genNikhilam100(random)
            PracticeMode.SUB_BASE_50 -> genSubBase50(random)
            PracticeMode.MULTIPLY_99 -> genMultiply99(random)
            PracticeMode.LAST_SUM_10 -> genLastSum10(random)
            PracticeMode.YAVADUNAM -> genYavadunam(random)
            PracticeMode.CROSSWISE -> genCrosswise(random)
            PracticeMode.SUBTRACT_1000 -> genSubtract1000(random)
            PracticeMode.SQUARE_ROOT -> genSquareRoot(random)
            PracticeMode.CUBE_ROOT -> genCubeRoot(random)
            PracticeMode.PERCENT_QUICK -> genPercent(random)
            PracticeMode.MIXED -> genSquareEnd5(random)
        }
    }

    private fun genTables(random: Random): PracticeQuestion {
        val a = random.nextInt(12, 21).toLong()
        val b = random.nextInt(2, 10).toLong()
        val split10 = 10 * b
        val rem = (a - 10) * b
        val sol = WorkedSolution(
            "$a × $b", "${a * b}", "Table Split Trick",
            listOf(
                VedicStep("Split $a into 10 + ${a - 10}", "(10 × $b) + (${a - 10} × $b)", "Break teen tables into tens + ones."),
                VedicStep("Add the parts", "$split10 + $rem = ${a * b}", "Instant recall without counting!")
            )
        )
        return PracticeQuestion("$a × $b", a * b, sol, PracticeMode.TABLES_12_20)
    }

    private fun genSquares11To30(random: Random): PracticeQuestion {
        val n = random.nextInt(11, 31).toLong()
        val sol = VedicMathEngine.duplexSquare2Digit(n).getOrThrow()
        return PracticeQuestion("$n²", n * n, sol, PracticeMode.SQUARES_11_30)
    }

    private fun genSquareEnd5(random: Random): PracticeQuestion {
        val prefix = random.nextInt(1, 13)
        val n = prefix * 10L + 5L
        val sol = VedicMathEngine.squareEndingIn5(n).getOrThrow()
        return PracticeQuestion("$n²", n * n, sol, PracticeMode.SQUARES_END_5)
    }

    private fun genMultiply11(random: Random): PracticeQuestion {
        val n = if (random.nextBoolean()) random.nextInt(12, 99).toLong() else random.nextInt(111, 589).toLong()
        val sol = VedicMathEngine.multiplyBy11(n).getOrThrow()
        return PracticeQuestion("$n × 11", n * 11, sol, PracticeMode.MULTIPLY_11)
    }

    private fun genMultiply5Or25(random: Random): PracticeQuestion {
        val is25 = random.nextBoolean()
        val mult = if (is25) 25L else 5L
        val n = if (is25) (random.nextInt(4, 30) * 4L) else (random.nextInt(6, 50) * 2L)
        val sol = VedicMathEngine.multiplyByPowerOfFive(n, mult).getOrThrow()
        return PracticeQuestion("$n × $mult", n * mult, sol, PracticeMode.MULTIPLY_5_25)
    }

    private fun genNikhilam100(random: Random): PracticeQuestion {
        val above = random.nextBoolean()
        val a = if (above) random.nextInt(101, 112).toLong() else random.nextInt(89, 100).toLong()
        val b = if (above) random.nextInt(101, 112).toLong() else random.nextInt(89, 100).toLong()
        val sol = VedicMathEngine.nikhilamMultiply(a, b).getOrThrow()
        return PracticeQuestion("$a × $b", a * b, sol, PracticeMode.NIKHILAM_100)
    }

    private fun genSubBase50(random: Random): PracticeQuestion {
        val above = random.nextBoolean()
        val a = if (above) random.nextInt(51, 59).toLong() else random.nextInt(42, 50).toLong()
        val b = if (above) random.nextInt(51, 59).toLong() else random.nextInt(42, 50).toLong()
        val sol = VedicMathEngine.subBaseMultiply(a, b).getOrThrow()
        return PracticeQuestion("$a × $b", a * b, sol, PracticeMode.SUB_BASE_50)
    }

    private fun genMultiply99(random: Random): PracticeQuestion {
        val n = random.nextInt(12, 99).toLong()
        val sol = VedicMathEngine.multiplyByNines(n, 2).getOrThrow()
        return PracticeQuestion("$n × 99", n * 99, sol, PracticeMode.MULTIPLY_99)
    }

    private fun genLastSum10(random: Random): PracticeQuestion {
        val prefix = random.nextInt(2, 10)
        val lastA = random.nextInt(1, 10)
        val a = prefix * 10L + lastA
        val b = prefix * 10L + (10 - lastA)
        val sol = VedicMathEngine.lastDigitsSumTo10(a, b).getOrThrow()
        return PracticeQuestion("$a × $b", a * b, sol, PracticeMode.LAST_SUM_10)
    }

    private fun genYavadunam(random: Random): PracticeQuestion {
        val n = ((86..99).toList() + (101..114).toList()).random(random).toLong()
        val sol = VedicMathEngine.yavadunamSquare100(n).getOrThrow()
        return PracticeQuestion("$n²", n * n, sol, PracticeMode.YAVADUNAM)
    }

    private fun genCrosswise(random: Random): PracticeQuestion {
        val a = random.nextInt(12, 55).toLong()
        val b = random.nextInt(12, 55).toLong()
        val sol = VedicMathEngine.crosswise2x2(a, b).getOrThrow()
        return PracticeQuestion("$a × $b", a * b, sol, PracticeMode.CROSSWISE)
    }

    private fun genSubtract1000(random: Random): PracticeQuestion {
        val n = random.nextInt(111, 989).toLong()
        val sol = VedicMathEngine.subtractFromNextPowerOf10(n).getOrThrow()
        return PracticeQuestion("1000 − $n", 1000 - n, sol, PracticeMode.SUBTRACT_1000)
    }

    private fun genSquareRoot(random: Random): PracticeQuestion {
        val r = random.nextInt(11, 60).toLong()
        val sq = r * r
        val sol = VedicMathEngine.exactSquareRoot(sq).getOrThrow()
        return PracticeQuestion("√$sq", r, sol, PracticeMode.SQUARE_ROOT)
    }

    private fun genCubeRoot(random: Random): PracticeQuestion {
        val r = random.nextInt(11, 40).toLong()
        val cb = r * r * r
        val sol = VedicMathEngine.exactCubeRoot(cb).getOrThrow()
        return PracticeQuestion("∛$cb", r, sol, PracticeMode.CUBE_ROOT)
    }

    private fun genPercent(random: Random): PracticeQuestion {
        val pairs = listOf(
            10L to listOf(140L, 260L, 380L, 450L, 620L),
            15L to listOf(120L, 200L, 240L, 300L, 400L, 600L),
            20L to listOf(150L, 250L, 350L, 450L, 800L),
            25L to listOf(48L, 64L, 84L, 120L, 160L, 240L, 320L),
            50L to listOf(64L, 86L, 148L, 234L, 390L),
            75L to listOf(40L, 80L, 120L, 160L, 200L, 240L)
        )
        val (p, vals) = pairs.random(random)
        val v = vals.random(random)
        val ans = (p * v) / 100L
        val sol = VedicMathEngine.percentShortcut(p, v).getOrThrow()
        return PracticeQuestion("$p% of $v", ans, sol, PracticeMode.PERCENT_QUICK)
    }
}
