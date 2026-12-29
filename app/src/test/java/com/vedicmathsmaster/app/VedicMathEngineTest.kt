package com.vedicmathsmaster.app

import com.vedicmathsmaster.app.data.SutraCatalog
import com.vedicmathsmaster.app.data.TablesData
import com.vedicmathsmaster.app.engine.ProblemGenerator
import com.vedicmathsmaster.app.engine.VedicMathEngine
import com.vedicmathsmaster.app.model.PracticeMode
import com.vedicmathsmaster.app.model.TechniqueType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class VedicMathEngineTest {

    @Test
    fun squareEndingIn5_exact() {
        assertEquals("625", VedicMathEngine.squareEndingIn5(25).getOrThrow().answer)
        assertEquals("5625", VedicMathEngine.squareEndingIn5(75).getOrThrow().answer)
        assertEquals("13225", VedicMathEngine.squareEndingIn5(115).getOrThrow().answer)
        assertTrue(VedicMathEngine.squareEndingIn5(74).isFailure)
    }

    @Test
    fun nikhilamAndSubBase_exact() {
        assertEquals((97L * 94L).toString(), VedicMathEngine.nikhilamMultiply(97, 94).getOrThrow().answer)
        assertEquals((104L * 107L).toString(), VedicMathEngine.nikhilamMultiply(104, 107).getOrThrow().answer)
        assertEquals((98L * 103L).toString(), VedicMathEngine.nikhilamMultiply(98, 103).getOrThrow().answer)
        assertEquals((48L * 46L).toString(), VedicMathEngine.subBaseMultiply(48, 46).getOrThrow().answer)
        assertEquals((52L * 54L).toString(), VedicMathEngine.subBaseMultiply(52, 54).getOrThrow().answer)
        assertEquals((204L * 206L).toString(), VedicMathEngine.subBaseMultiply(204, 206).getOrThrow().answer)
    }

    @Test
    fun crosswise2x2And3x3_exact() {
        assertEquals((43L * 27L).toString(), VedicMathEngine.crosswise2x2(43, 27).getOrThrow().answer)
        assertEquals((89L * 76L).toString(), VedicMathEngine.crosswise2x2(89, 76).getOrThrow().answer)
        assertEquals((123L * 231L).toString(), VedicMathEngine.crosswise3x3(123, 231).getOrThrow().answer)
        assertEquals((456L * 789L).toString(), VedicMathEngine.crosswise3x3(456, 789).getOrThrow().answer)
        assertEquals((999L * 999L).toString(), VedicMathEngine.crosswise3x3(999, 999).getOrThrow().answer)
    }

    @Test
    fun duplexAndPowerOfFive_exact() {
        assertEquals((37L * 37L).toString(), VedicMathEngine.duplexSquare2Digit(37).getOrThrow().answer)
        assertEquals((67L * 67L).toString(), VedicMathEngine.duplexSquare2Digit(67).getOrThrow().answer)
        assertEquals("240", VedicMathEngine.multiplyByPowerOfFive(48, 5).getOrThrow().answer)
        assertEquals("1725", VedicMathEngine.multiplyByPowerOfFive(69, 25).getOrThrow().answer)
        assertEquals("4000", VedicMathEngine.multiplyByPowerOfFive(32, 125).getOrThrow().answer)
    }

    @Test
    fun rootsAndPercentAndFractions_exact() {
        assertEquals("45", VedicMathEngine.exactSquareRoot(2025).getOrThrow().answer)
        assertEquals("87", VedicMathEngine.exactSquareRoot(7569).getOrThrow().answer)
        assertTrue(VedicMathEngine.exactSquareRoot(2026).isFailure)
        assertEquals("27", VedicMathEngine.exactCubeRoot(19683).getOrThrow().answer)
        assertEquals("48", VedicMathEngine.exactCubeRoot(110592).getOrThrow().answer)
        assertEquals("36", VedicMathEngine.percentShortcut(15, 240).getOrThrow().answer)
        assertEquals("4", VedicMathEngine.percentShortcut(16, 25).getOrThrow().answer)
        assertEquals("19/15", VedicMathEngine.butterflyFractionAdd("2/3", "3/5").getOrThrow().answer)
        assertEquals("1", VedicMathEngine.butterflyFractionAdd("1/2", "2/4").getOrThrow().answer)
    }

    @Test
    fun multiply11AndNinesAndLastSum10_exact() {
        assertEquals((352L * 11L).toString(), VedicMathEngine.multiplyBy11(352).getOrThrow().answer)
        assertEquals((74L * 99L).toString(), VedicMathEngine.multiplyByNines(74, 2).getOrThrow().answer)
        assertEquals((125L * 99L).toString(), VedicMathEngine.multiplyByNines(125, 2).getOrThrow().answer)
        assertEquals((63L * 67L).toString(), VedicMathEngine.lastDigitsSumTo10(63, 67).getOrThrow().answer)
        assertEquals((96L * 96L).toString(), VedicMathEngine.yavadunamSquare100(96).getOrThrow().answer)
        assertEquals("528", VedicMathEngine.subtractFromNextPowerOf10(472).getOrThrow().answer)
        assertEquals("23 R 6", VedicMathEngine.divideBy9(213).getOrThrow().answer)
    }

    @Test
    fun catalogHas16Core13SubRulesAnd6Shortcuts() {
        assertEquals(35, SutraCatalog.allSutras.size)
        assertEquals(16, SutraCatalog.allSutras.count { it.type == TechniqueType.SUTRA })
        assertEquals(13, SutraCatalog.allSutras.count { it.type == TechniqueType.UPASUTRA })
        assertEquals(6, SutraCatalog.allSutras.count { it.type == TechniqueType.PRACTICAL })
        assertEquals(4, SutraCatalog.learningStages.size)
        assertTrue(SutraCatalog.allSutras.all { it.examples.isNotEmpty() })
    }

    @Test
    fun tablesDataIsComplete() {
        assertEquals(30, TablesData.multiplicationRange.count())
        assertEquals(50, TablesData.squaresRange.count())
        assertEquals(20, TablesData.cubesRange.count())
        assertTrue(TablesData.fractionConversions.size >= 25)
        assertTrue(TablesData.divisibilityRules.size >= 12)
        assertEquals(10, TablesData.digitEndingMap.size)
    }

    @Test
    fun problemGenerator_all16ModesConsistent() {
        val rng = Random(42)
        for (mode in PracticeMode.entries) {
            repeat(12) {
                val q = ProblemGenerator.nextQuestion(mode, rng)
                assertTrue("Negative answer for ${q.prompt}", q.correctAnswer >= 0)
                assertTrue("Empty steps for ${q.prompt}", q.solution.steps.isNotEmpty())
                assertEquals(q.correctAnswer.toString(), q.solution.answer)
            }
        }
    }
}
