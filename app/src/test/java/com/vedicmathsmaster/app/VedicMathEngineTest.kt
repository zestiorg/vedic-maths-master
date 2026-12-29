package com.vedicmathsmaster.app

import com.vedicmathsmaster.app.data.SutraCatalog
import com.vedicmathsmaster.app.engine.ProblemGenerator
import com.vedicmathsmaster.app.engine.VedicMathEngine
import com.vedicmathsmaster.app.model.PracticeMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class VedicMathEngineTest {

    @Test
    fun squareEndingIn5_computesExactResults() {
        assertEquals("625", VedicMathEngine.squareEndingIn5(25).getOrThrow().answer)
        assertEquals("5625", VedicMathEngine.squareEndingIn5(75).getOrThrow().answer)
        assertEquals("13225", VedicMathEngine.squareEndingIn5(115).getOrThrow().answer)
        assertTrue(VedicMathEngine.squareEndingIn5(74).isFailure)
    }

    @Test
    fun nikhilamMultiply_handlesBelowAboveAndMixed() {
        assertEquals((97L * 94L).toString(), VedicMathEngine.nikhilamMultiply(97, 94).getOrThrow().answer)
        assertEquals((104L * 107L).toString(), VedicMathEngine.nikhilamMultiply(104, 107).getOrThrow().answer)
        assertEquals((98L * 103L).toString(), VedicMathEngine.nikhilamMultiply(98, 103).getOrThrow().answer)
        assertEquals((996L * 992L).toString(), VedicMathEngine.nikhilamMultiply(996, 992).getOrThrow().answer)
    }

    @Test
    fun multiplyBy11_handlesCarriesAndLargeNumbers() {
        assertEquals("55", VedicMathEngine.multiplyBy11(5).getOrThrow().answer)
        assertEquals("473", VedicMathEngine.multiplyBy11(43).getOrThrow().answer)
        assertEquals("968", VedicMathEngine.multiplyBy11(88).getOrThrow().answer)
        assertEquals((352L * 11L).toString(), VedicMathEngine.multiplyBy11(352).getOrThrow().answer)
        assertEquals((4685L * 11L).toString(), VedicMathEngine.multiplyBy11(4685).getOrThrow().answer)
    }

    @Test
    fun multiplyByNines_handlesStandardAndOverflow() {
        assertEquals((74L * 99L).toString(), VedicMathEngine.multiplyByNines(74, 2).getOrThrow().answer)
        assertEquals((4L * 99L).toString(), VedicMathEngine.multiplyByNines(4, 2).getOrThrow().answer)
        assertEquals((368L * 999L).toString(), VedicMathEngine.multiplyByNines(368, 3).getOrThrow().answer)
        assertEquals((125L * 99L).toString(), VedicMathEngine.multiplyByNines(125, 2).getOrThrow().answer)
    }

    @Test
    fun crosswise2x2_matchesStandardMultiplication() {
        val pairs = listOf(12L to 34L, 43L to 27L, 89L to 76L, 99L to 99L)
        for ((a, b) in pairs) {
            assertEquals((a * b).toString(), VedicMathEngine.crosswise2x2(a, b).getOrThrow().answer)
        }
    }

    @Test
    fun lastDigitsSumTo10_validatesPatternAndComputes() {
        assertEquals((63L * 67L).toString(), VedicMathEngine.lastDigitsSumTo10(63, 67).getOrThrow().answer)
        assertEquals((41L * 49L).toString(), VedicMathEngine.lastDigitsSumTo10(41, 49).getOrThrow().answer)
        assertEquals((112L * 118L).toString(), VedicMathEngine.lastDigitsSumTo10(112, 118).getOrThrow().answer)
        assertTrue(VedicMathEngine.lastDigitsSumTo10(63, 68).isFailure)
    }

    @Test
    fun yavadunamSquare100_handlesCarryAndSurplus() {
        assertEquals((96L * 96L).toString(), VedicMathEngine.yavadunamSquare100(96).getOrThrow().answer)
        assertEquals((88L * 88L).toString(), VedicMathEngine.yavadunamSquare100(88).getOrThrow().answer)
        assertEquals((103L * 103L).toString(), VedicMathEngine.yavadunamSquare100(103).getOrThrow().answer)
        assertEquals((112L * 112L).toString(), VedicMathEngine.yavadunamSquare100(112).getOrThrow().answer)
    }

    @Test
    fun subtractFromPowerOf10_handlesTrailingZeros() {
        assertEquals("528", VedicMathEngine.subtractFromNextPowerOf10(472).getOrThrow().answer)
        assertEquals("4800", VedicMathEngine.subtractFromNextPowerOf10(5200).getOrThrow().answer)
    }

    @Test
    fun exactCubeRoot_solvesPerfectCubes() {
        assertEquals("12", VedicMathEngine.exactCubeRoot(1728).getOrThrow().answer)
        assertEquals("27", VedicMathEngine.exactCubeRoot(19683).getOrThrow().answer)
        assertEquals("48", VedicMathEngine.exactCubeRoot(110592).getOrThrow().answer)
        assertTrue(VedicMathEngine.exactCubeRoot(19684).isFailure)
    }

    @Test
    fun divideBy9_matchesIntegerDivision() {
        assertEquals("23 R 6", VedicMathEngine.divideBy9(213).getOrThrow().answer)
        assertEquals("14", VedicMathEngine.divideBy9(126).getOrThrow().answer)
    }

    @Test
    fun catalogHasAll16UniqueSutras() {
        assertEquals(16, SutraCatalog.allSutras.size)
        assertEquals(16, SutraCatalog.allSutras.map { it.number }.toSet().size)
    }

    @Test
    fun problemGenerator_producesConsistentAnswers() {
        val rng = Random(42)
        for (mode in PracticeMode.entries) {
            repeat(15) {
                val q = ProblemGenerator.nextQuestion(mode, rng)
                assertTrue("Expected positive or non-negative answer for ${q.prompt}", q.correctAnswer >= 0)
                assertTrue("Steps missing for ${q.prompt}", q.solution.steps.isNotEmpty())
                assertEquals(q.correctAnswer.toString(), q.solution.answer)
            }
        }
    }
}
