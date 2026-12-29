package com.vedicmathsmaster.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.GridOn
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.vedicmathsmaster.app.data.SutraCatalog
import com.vedicmathsmaster.app.model.LearningStage
import com.vedicmathsmaster.app.model.PracticeMode
import com.vedicmathsmaster.app.model.SessionType
import com.vedicmathsmaster.app.model.UserProgress
import com.vedicmathsmaster.app.ui.components.PillBadge
import com.vedicmathsmaster.app.ui.theme.SuccessGreen

@Composable
fun HomeScreen(
    progress: UserProgress,
    bestBlitzScore: Int,
    bestAvgSpeed: Double,
    onOpenTables: () -> Unit,
    onOpenPractice: () -> Unit,
    onOpenStats: () -> Unit,
    onStartQuickQuiz: (PracticeMode, SessionType) -> Unit,
    onOpenSutraDetail: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val totalLessons = SutraCatalog.allSutras.size
    val speedText = if (bestAvgSpeed <= 0.0) "—" else "${"%.1f".format(bestAvgSpeed)}s"

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Speed Training Path",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Vedic Maths Master",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                IconButton(
                    onClick = onOpenStats,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.BarChart,
                        contentDescription = "Stats and Settings",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        // Speed Profile Hero Card
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFF17204A),
                                    Color(0xFF2B1E4A),
                                    Color(0xFF843B0B)
                                )
                            )
                        )
                        .padding(18.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Level ${progress.level} • ${progress.totalXp} XP",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color(0xFFFBBF24)
                                )
                                Text(
                                    text = "${progress.masteredSutraIds.size} of $totalLessons Skills Mastered",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                            Surface(
                                color = Color.White.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(999.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        Icons.Rounded.LocalFireDepartment,
                                        contentDescription = null,
                                        tint = Color(0xFFFBBF24),
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "${progress.currentStreakDays}d",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = Color.White
                                    )
                                }
                            }
                        }

                        LinearProgressIndicator(
                            progress = { progress.masteredSutraIds.size.toFloat() / totalLessons.coerceAtLeast(1).toFloat() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(999.dp)),
                            color = Color(0xFFFBBF24),
                            trackColor = Color.White.copy(alpha = 0.2f)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            HeroMetric("Best 60s", if (bestBlitzScore == 0) "—" else "$bestBlitzScore Q", Modifier.weight(1f))
                            HeroMetric("Best Pace", speedText, Modifier.weight(1f))
                            HeroMetric("Accuracy", "${progress.accuracyPercent}%", Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        // Quick Speed Launchers
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickSpeedCard(
                    icon = Icons.Rounded.Bolt,
                    title = "60s Blitz",
                    subtitle = "Max speed",
                    accent = MaterialTheme.colorScheme.primary,
                    onClick = { onStartQuickQuiz(PracticeMode.MIXED, SessionType.BLITZ_60) },
                    modifier = Modifier.weight(1f)
                )
                QuickSpeedCard(
                    icon = Icons.Rounded.GridOn,
                    title = "Tables",
                    subtitle = "1–30, x², x³",
                    accent = MaterialTheme.colorScheme.tertiary,
                    onClick = onOpenTables,
                    modifier = Modifier.weight(1f)
                )
                QuickSpeedCard(
                    icon = Icons.Rounded.Speed,
                    title = "Drills",
                    subtitle = "16 skills",
                    accent = MaterialTheme.colorScheme.secondary,
                    onClick = onOpenPractice,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Guided 4-Stage Learning Path
        item {
            Text(
                text = "Guided Learning Path",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Master Stage 1 first — every skill below builds raw mental calculation speed.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        items(SutraCatalog.learningStages, key = { it.id }) { stage ->
            LearningStageCard(
                stage = stage,
                masteredIds = progress.masteredSutraIds,
                onOpenLesson = onOpenSutraDetail
            )
        }

        item { Spacer(modifier = Modifier.height(6.dp)) }
    }
}

@Composable
private fun HeroMetric(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = Color.White.copy(alpha = 0.11f),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
            Text(label, style = MaterialTheme.typography.labelMedium, color = Color.White.copy(alpha = 0.78f))
        }
    }
}

@Composable
private fun QuickSpeedCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            Text(subtitle, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun LearningStageCard(
    stage: LearningStage,
    masteredIds: Set<Int>,
    onOpenLesson: (Int) -> Unit
) {
    val lessons = stage.lessonIds.mapNotNull { SutraCatalog.byId(it) }
    val doneCount = lessons.count { masteredIds.contains(it.id) }
    val nextLesson = lessons.firstOrNull { !masteredIds.contains(it.id) } ?: lessons.firstOrNull()

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                PillBadge(
                    text = stage.badge,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = "$doneCount / ${lessons.size} done",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (doneCount == lessons.size && lessons.isNotEmpty()) SuccessGreen
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Column {
                Text(stage.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(stage.subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            LinearProgressIndicator(
                progress = { if (lessons.isEmpty()) 0f else doneCount.toFloat() / lessons.size.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(999.dp))
            )

            // Preview first 5 lessons cleanly (and continue button for larger Stage 4)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                lessons.take(5).forEach { lesson ->
                    val done = masteredIds.contains(lesson.id)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenLesson(lesson.id) },
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (done) Icons.Rounded.CheckCircle else Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                tint = if (done) SuccessGreen else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = lesson.title,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                Icons.Rounded.ChevronRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
                if (lessons.size > 5 && nextLesson != null) {
                    Text(
                        text = "+ ${lessons.size - 5} more lessons inside Library tab →",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .padding(start = 4.dp, top = 2.dp)
                            .clickable { onOpenLesson(nextLesson.id) }
                    )
                }
            }
        }
    }
}
