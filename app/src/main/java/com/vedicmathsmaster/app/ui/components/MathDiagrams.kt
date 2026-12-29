package com.vedicmathsmaster.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vedicmathsmaster.app.model.DiagramType

@Composable
fun LessonDiagramCard(
    diagramType: DiagramType,
    modifier: Modifier = Modifier
) {
    if (diagramType == DiagramType.NONE) return

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Visual Speed Pattern",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(12.dp))
            when (diagramType) {
                DiagramType.CROSSWISE_2X2 -> Crosswise2x2Diagram()
                DiagramType.CROSSWISE_3X3 -> Crosswise3x3Diagram()
                DiagramType.NIKHILAM_BASE -> SplitFormulaStrip(
                    boxes = listOf("97   −3" to "Gap from 100", "94   −6" to "Gap from 100", "91 | 18" to "Cross | Product")
                )
                DiagramType.SQUARE_END_5 -> SplitFormulaStrip(
                    boxes = listOf("7 | 5" to "Split", "7 × 8" to "Left: 56", "5² = 25" to "Right: 25 → 5625")
                )
                DiagramType.MULTIPLY_BY_11 -> SplitFormulaStrip(
                    boxes = listOf("3" to "First", "3+5 = 8" to "Pair 1", "5+2 = 7" to "Pair 2", "2" to "Last")
                )
                DiagramType.BUTTERFLY_FRACTION -> ButterflyDiagram()
                DiagramType.CUBE_ROOT_SPLIT -> SplitFormulaStrip(
                    boxes = listOf("19" to "2³ ≤ 19 < 3³ → 2", "683" to "Ends in 3 → 7", "27" to "Exact Cube Root")
                )
                DiagramType.DUPLEX_SQUARE -> SplitFormulaStrip(
                    boxes = listOf("a²" to "Hundreds+", "2 × a × b" to "Middle (tens)", "b²" to "Ones")
                )
                DiagramType.SUBTRACT_9_10 -> SplitFormulaStrip(
                    boxes = listOf("9 − 4 = 5" to "From 9", "9 − 7 = 2" to "From 9", "10 − 2 = 8" to "Last from 10")
                )
                DiagramType.PERCENT_SWAP -> SplitFormulaStrip(
                    boxes = listOf("16% of 25" to "Looks hard", "⇄" to "Always equal!", "25% of 16 = 4" to "Instant ÷4")
                )
                DiagramType.NONE -> Unit
            }
        }
    }
}

@Composable
private fun Crosswise2x2Diagram() {
    val dotColor = MaterialTheme.colorScheme.onSurface
    val lineColor = MaterialTheme.colorScheme.primary
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        CrossStepTile("Step 1", "Right |", 2, listOf(Triple(1, 1, lineColor)), dotColor)
        CrossStepTile("Step 2", "Cross X", 2, listOf(Triple(0, 1, lineColor), Triple(1, 0, lineColor)), dotColor)
        CrossStepTile("Step 3", "Left |", 2, listOf(Triple(0, 0, lineColor)), dotColor)
    }
}

@Composable
private fun Crosswise3x3Diagram() {
    val dotColor = MaterialTheme.colorScheme.onSurface
    val lineColor = MaterialTheme.colorScheme.primary
    val accent = MaterialTheme.colorScheme.tertiary
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        CrossStepTile("1", "|", 3, listOf(Triple(2, 2, lineColor)), dotColor, compact = true)
        CrossStepTile("2", "X", 3, listOf(Triple(1, 2, lineColor), Triple(2, 1, lineColor)), dotColor, compact = true)
        CrossStepTile("3", "✳", 3, listOf(Triple(0, 2, lineColor), Triple(1, 1, accent), Triple(2, 0, lineColor)), dotColor, compact = true)
        CrossStepTile("4", "X", 3, listOf(Triple(0, 1, lineColor), Triple(1, 0, lineColor)), dotColor, compact = true)
        CrossStepTile("5", "|", 3, listOf(Triple(0, 0, lineColor)), dotColor, compact = true)
    }
}

@Composable
private fun CrossStepTile(
    stepLabel: String,
    caption: String,
    cols: Int,
    connections: List<Triple<Int, Int, Color>>,
    dotColor: Color,
    compact: Boolean = false
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surfaceVariant
        ) {
            val w = if (compact) 52.dp else 74.dp
            val h = if (compact) 46.dp else 56.dp
            Canvas(
                modifier = Modifier
                    .padding(6.dp)
                    .size(width = w, height = h)
            ) {
                val padX = size.width * 0.16f
                val stepX = if (cols == 1) 0f else (size.width - 2 * padX) / (cols - 1)
                val topY = size.height * 0.22f
                val botY = size.height * 0.78f

                connections.forEach { (topIdx, botIdx, color) ->
                    drawLine(
                        color = color,
                        start = Offset(padX + topIdx * stepX, topY),
                        end = Offset(padX + botIdx * stepX, botY),
                        strokeWidth = if (compact) 4.5f else 6f,
                        cap = StrokeCap.Round
                    )
                }
                for (c in 0 until cols) {
                    val x = padX + c * stepX
                    drawCircle(color = dotColor, radius = if (compact) 5.5f else 7f, center = Offset(x, topY))
                    drawCircle(color = dotColor, radius = if (compact) 5.5f else 7f, center = Offset(x, botY))
                }
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "$stepLabel · $caption",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = if (compact) 11.sp else 12.sp
        )
    }
}

@Composable
private fun ButterflyDiagram() {
    val wingA = MaterialTheme.colorScheme.primary
    val wingB = MaterialTheme.colorScheme.tertiary
    val textColor = MaterialTheme.colorScheme.onSurface
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("2", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = textColor)
            Text("—", color = textColor)
            Text("3", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = textColor)
        }
        Canvas(modifier = Modifier.size(width = 72.dp, height = 64.dp)) {
            drawLine(wingA, Offset(4f, 10f), Offset(size.width - 4f, size.height - 10f), strokeWidth = 6f, cap = StrokeCap.Round)
            drawLine(wingB, Offset(size.width - 4f, 10f), Offset(4f, size.height - 10f), strokeWidth = 6f, cap = StrokeCap.Round)
            drawLine(textColor.copy(alpha = 0.45f), Offset(4f, size.height - 6f), Offset(size.width - 4f, size.height - 6f), strokeWidth = 4f, cap = StrokeCap.Round)
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("3", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = textColor)
            Text("—", color = textColor)
            Text("5", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = textColor)
        }
        Text("=", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("10 + 9", fontSize = 15.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace, color = wingA)
            Text("—————", color = textColor)
            Text("15", fontSize = 15.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace, color = wingB)
        }
    }
}

@Composable
private fun SplitFormulaStrip(boxes: List<Pair<String, String>>) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        boxes.forEach { (formula, label) ->
            Surface(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = formula,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.5.sp,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
