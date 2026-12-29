package com.vedicmathsmaster.app.engine

import com.vedicmathsmaster.app.model.PracticeMode
import com.vedicmathsmaster.app.model.PracticeQuestion
import kotlin.random.Random

object ProblemGenerator {

    private val specificModes = listOf(
        PracticeMode.SQUARES_END_5,
        PracticeMode.MULTIPLY_11,
        PracticeMode.NIKHILAM_100,
        PracticeMode.MULTIPLY_99,
        PracticeMode.LAST_SUM_10,
        PracticeMode.YAVADUNAM,
        PracticeMode.CROSSWISE,
        PracticeMode.SUBTRACT_1000
    )

    fun nextQuestion(mode: PracticeMode, random: Random = Random.Default): PracticeQuestion {
        val chosen = if (mode == PracticeMode.MIXED) {
            specificModes.random(random)
        } else {
            mode
        }
        return when (chosen) {
            PracticeMode.SQUARES_END_5 -> genSquareEnd5(random)
            PracticeMode.MULTIPLY_11 -> genMultiply11(random)
            PracticeMode.NIKHILAM_100 -> genNikhilam100(random)
            PracticeMode.MULTIPLY_99 -> genMultiply99(random)
            PracticeMode.LAST_SUM_10 -> genLastSum10(random)
            PracticeMode.YAVADUNAM -> genYavadunam(random)
            PracticeMode.CROSSWISE -> genCrosswise(random)
            PracticeMode.SUBTRACT_1000 -> genSubtract1000(random)
            PracticeMode.MIXED -> genSquareEnd5(random)
        }
    }

    private fun genSquareEnd5(random: Random): PracticeQuestion {
        val prefix = random.nextInt(1, 13) // 15² to 125²
        val n = prefix * 10L + 5L
        val solution = VedicMathEngine.squareEndingIn5(n).getOrThrow()
        return PracticeQuestion("$n²", n * n, solution, PracticeMode.SQUARES_END_5)
    }

    private fun genMultiply11(random: Random): PracticeQuestion {
        val n = if (random.nextBoolean()) random.nextInt(12, 99).toLong() else random.nextInt(111, 589).toLong()
        val solution = VedicMathEngine.multiplyBy11(n).getOrThrow()
        return PracticeQuestion("$n × 11", n * 11, solution, PracticeMode.MULTIPLY_11)
    }

    private fun genNikhilam100(random: Random): PracticeQuestion {
        val above = random.nextBoolean()
        val a = if (above) random.nextInt(101, 112).toLong() else random.nextInt(89, 100).toLong()
        val b = if (above) random.nextInt(101, 112).toLong() else random.nextInt(89, 100).toLong()
        val solution = VedicMathEngine.nikhilamMultiply(a, b).getOrThrow()
        return PracticeQuestion("$a × $b", a * b, solution, PracticeMode.NIKHILAM_100)
    }

    private fun genMultiply99(random: Random): PracticeQuestion {
        val n = random.nextInt(12, 99).toLong()
        val solution = VedicMathEngine.multiplyByNines(n, 2).getOrThrow()
        return PracticeQuestion("$n × 99", n * 99, solution, PracticeMode.MULTIPLY_99)
    }

    private fun genLastSum10(random: Random): PracticeQuestion {
        val prefix = random.nextInt(2, 10)
        val lastA = random.nextInt(1, 10)
        val lastB = 10 - lastA
        val a = prefix * 10L + lastA
        val b = prefix * 10L + lastB
        val solution = VedicMathEngine.lastDigitsSumTo10(a, b).getOrThrow()
        return PracticeQuestion("$a × $b", a * b, solution, PracticeMode.LAST_SUM_10)
    }

    private fun genYavadunam(random: Random): PracticeQuestion {
        val candidates = (86..99).toList() + (101..114).toList()
        val n = candidates.random(random).toLong()
        val solution = VedicMathEngine.yavadunamSquare100(n).getOrThrow()
        return PracticeQuestion("$n²", n * n, solution, PracticeMode.YAVADUNAM)
    }

    private fun genCrosswise(random: Random): PracticeQuestion {
        val a = random.nextInt(12, 55).toLong()
        val b = random.nextInt(12, 55).toLong()
        val solution = VedicMathEngine.crosswise2x2(a, b).getOrThrow()
        return PracticeQuestion("$a × $b", a * b, solution, PracticeMode.CROSSWISE)
    }

    private fun genSubtract1000(random: Random): PracticeQuestion {
        val n = random.nextInt(111, 989).toLong()
        val solution = VedicMathEngine.subtractFromNextPowerOf10(n).getOrThrow()
        return PracticeQuestion("1000 − $n", 1000 - n, solution, PracticeMode.SUBTRACT_1000)
    }
}
