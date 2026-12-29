package com.vedicmathsmaster.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vedicmathsmaster.app.engine.ProblemGenerator
import com.vedicmathsmaster.app.model.PracticeMode
import com.vedicmathsmaster.app.model.QuestionAttempt
import com.vedicmathsmaster.app.model.QuizSummary
import com.vedicmathsmaster.app.model.SessionType
import com.vedicmathsmaster.app.ui.components.PillBadge
import com.vedicmathsmaster.app.ui.components.StepWalkthroughCard
import com.vedicmathsmaster.app.ui.theme.ErrorRed
import com.vedicmathsmaster.app.ui.theme.SuccessGreen
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    mode: PracticeMode,
    sessionType: SessionType,
    onFinishAndSave: (QuizSummary) -> Unit,
    onExit: () -> Unit
) {
    val haptics = LocalHapticFeedback.current
    var currentQuestion by remember { mutableStateOf(ProblemGenerator.nextQuestion(mode)) }
    var inputText by remember { mutableStateOf("") }
    var questionStartMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var lastAttempt by remember { mutableStateOf<QuestionAttempt?>(null) }
    var showHintSteps by remember { mutableStateOf(false) }

    var streak by remember { mutableIntStateOf(0) }
    var bestStreak by remember { mutableIntStateOf(0) }
    var remainingSeconds by remember { mutableIntStateOf(60) }
    var summary by remember { mutableStateOf<QuizSummary?>(null) }
    val attempts = remember { mutableStateListOf<QuestionAttempt>() }

    val totalTarget = if (sessionType == SessionType.PRACTICE_10) 10 else 0

    fun finalizeSession() {
        if (summary != null) return
        val total = attempts.size
        val correct = attempts.count { it.isCorrect }
        val avgSec = if (total == 0) 0.0 else attempts.map { it.elapsedMillis }.average() / 1000.0
        val xp = (correct * 12) + (bestStreak * 3) + (if (total > 0 && correct == total) 25 else 0)
        val result = QuizSummary(
            mode = mode,
            sessionType = sessionType,
            totalAnswered = total,
            correctCount = correct,
            bestStreak = bestStreak,
            avgSeconds = avgSec,
            xpEarned = xp,
            attempts = attempts.toList()
        )
        summary = result
        onFinishAndSave(result)
    }

    // Countdown timer for 60s Blitz mode
    LaunchedEffect(sessionType, summary) {
        if (sessionType == SessionType.BLITZ_60 && summary == null) {
            while (remainingSeconds > 0 && summary == null) {
                delay(1000)
                remainingSeconds -= 1
            }
            if (remainingSeconds <= 0 && summary == null) {
                finalizeSession()
            }
        }
    }

    fun submitAnswer() {
        if (inputText.isBlank() || lastAttempt != null) return
        val elapsed = (System.currentTimeMillis() - questionStartMillis).coerceAtLeast(100L)
        val isCorrect = inputText.toLongOrNull() == currentQuestion.correctAnswer
        haptics.performHapticFeedback(
            if (isCorrect) HapticFeedbackType.LongPress else HapticFeedbackType.TextHandleMove
        )
        val attempt = QuestionAttempt(
            question = currentQuestion,
            userAnswer = inputText,
            isCorrect = isCorrect,
            elapsedMillis = elapsed
        )
        attempts.add(attempt)
        lastAttempt = attempt
        if (isCorrect) {
            streak += 1
            bestStreak = maxOf(bestStreak, streak)
        } else {
            streak = 0
        }
    }

    fun goNextQuestion() {
        if (sessionType == SessionType.PRACTICE_10 && attempts.size >= totalTarget) {
            finalizeSession()
            return
        }
        currentQuestion = ProblemGenerator.nextQuestion(mode)
        inputText = ""
        lastAttempt = null
        showHintSteps = false
        questionStartMillis = System.currentTimeMillis()
    }

    // In Blitz mode, auto-advance quickly on correct answers!
    LaunchedEffect(lastAttempt) {
        val att = lastAttempt ?: return@LaunchedEffect
        if (sessionType == SessionType.BLITZ_60 && att.isCorrect && summary == null) {
            delay(380)
            goNextQuestion()
        }
    }

    fun restart() {
        attempts.clear()
        currentQuestion = ProblemGenerator.nextQuestion(mode)
        inputText = ""
        lastAttempt = null
        showHintSteps = false
        streak = 0
        bestStreak = 0
        remainingSeconds = 60
        summary = null
        questionStartMillis = System.currentTimeMillis()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(mode.shortTitle) },
                navigationIcon = {
                    IconButton(onClick = onExit) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (summary == null) {
                        if (sessionType == SessionType.BLITZ_60) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = if (remainingSeconds <= 10) MaterialTheme.colorScheme.errorContainer
                                else MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.padding(end = 12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        Icons.Rounded.Timer,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                        tint = if (remainingSeconds <= 10) ErrorRed else MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "${remainingSeconds}s",
                                        fontWeight = FontWeight.Bold,
                                        color = if (remainingSeconds <= 10) ErrorRed else MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                            }
                        } else {
                            Text(
                                text = "${minOf(attempts.size + if (lastAttempt == null) 1 else 0, totalTarget)} / $totalTarget",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(end = 16.dp)
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        val doneSummary = summary
        if (doneSummary != null) {
            QuizSummaryView(
                summary = doneSummary,
                onRestart = { restart() },
                onDone = onExit,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top progress & question area (scrollable if steps shown)
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        if (sessionType == SessionType.PRACTICE_10) {
                            LinearProgressIndicator(
                                progress = { attempts.size.toFloat() / totalTarget.toFloat() },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(999.dp))
                            )
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            PillBadge(text = currentQuestion.mode.skillTag)
                            if (streak >= 2) {
                                PillBadge(
                                    text = "$streak streak!",
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }

                    // Question Card
                    item {
                        val att = lastAttempt
                        val borderColor = when {
                            att == null -> MaterialTheme.colorScheme.outlineVariant
                            att.isCorrect -> SuccessGreen
                            else -> ErrorRed
                        }
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(2.dp, borderColor)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 26.dp, horizontal = 20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = currentQuestion.prompt,
                                    style = MaterialTheme.typography.displaySmall.copy(fontSize = 40.sp),
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(14.dp))
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.fillMaxWidth(0.8f)
                                ) {
                                    Text(
                                        text = if (inputText.isEmpty()) "?" else inputText,
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 30.sp,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center,
                                        color = if (inputText.isEmpty()) MaterialTheme.colorScheme.onSurfaceVariant
                                        else MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 16.dp)
                                    )
                                }

                                if (att != null) {
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (att.isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                                            contentDescription = null,
                                            tint = if (att.isCorrect) SuccessGreen else ErrorRed
                                        )
                                        val sec = att.elapsedMillis / 1000.0
                                        val paceTag = when {
                                            sec < 2.5 -> "⚡ Blazing"
                                            sec < 5.0 -> "Fast"
                                            else -> "Steady"
                                        }
                                        Text(
                                            text = if (att.isCorrect) "$paceTag! (${"%.1f".format(sec)}s)"
                                            else "Answer: ${currentQuestion.correctAnswer}",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = if (att.isCorrect) SuccessGreen else ErrorRed
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Hint / steps toggle
                    item {
                        if (lastAttempt == null) {
                            OutlinedButton(
                                onClick = { showHintSteps = !showHintSteps },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (showHintSteps) "Hide Shortcut Hint" else "Show Shortcut Hint")
                            }
                        }
                        AnimatedVisibility(visible = showHintSteps || (lastAttempt != null && !(sessionType == SessionType.BLITZ_60 && lastAttempt?.isCorrect == true))) {
                            StepWalkthroughCard(
                                steps = currentQuestion.solution.steps,
                                title = "Shortcut: ${currentQuestion.solution.methodName}",
                                modifier = Modifier.padding(top = 6.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Bottom Action / Tactile Numeric Keypad
                if (lastAttempt != null) {
                    Button(
                        onClick = { goNextQuestion() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = if (sessionType == SessionType.PRACTICE_10 && attempts.size >= totalTarget) "View Results"
                            else "Next Question",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                } else {
                    NumericKeypad(
                        onDigit = { d ->
                            if (inputText.length < 9) inputText += d
                        },
                        onBackspace = {
                            if (inputText.isNotEmpty()) inputText = inputText.dropLast(1)
                        },
                        onClear = { inputText = "" },
                        onSubmit = { submitAnswer() },
                        submitEnabled = inputText.isNotEmpty()
                    )
                }
            }
        }
    }
}

@Composable
private fun NumericKeypad(
    onDigit: (String) -> Unit,
    onBackspace: () -> Unit,
    onClear: () -> Unit,
    onSubmit: () -> Unit,
    submitEnabled: Boolean
) {
    val rows = listOf(
        listOf("1", "2", "3"),
        listOf("4", "5", "6"),
        listOf("7", "8", "9")
    )
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        rows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                row.forEach { key ->
                    KeypadButton(
                        label = key,
                        onClick = { onDigit(key) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .height(54.dp)
                    .clickable(onClick = onClear),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "C",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            KeypadButton(
                label = "0",
                onClick = { onDigit("0") },
                modifier = Modifier.weight(1f)
            )
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .height(54.dp)
                    .clickable(onClick = onBackspace),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Backspace,
                        contentDescription = "Backspace",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        Button(
            onClick = onSubmit,
            enabled = submitEnabled,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("Check Answer", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun KeypadButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .height(54.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun QuizSummaryView(
    summary: QuizSummary,
    onRestart: () -> Unit,
    onDone: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accuracy = if (summary.totalAnswered == 0) 0
    else ((summary.correctCount * 100.0) / summary.totalAnswered).toInt()

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.EmojiEvents,
                        contentDescription = null,
                        tint = Color(0xFFFBBF24),
                        modifier = Modifier.size(48.dp)
                    )
                    Text(
                        text = if (accuracy >= 80) "Outstanding!" else "Great Practice!",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White
                    )
                    Text(
                        text = "${summary.correctCount} / ${summary.totalAnswered} correct • +${summary.xpEarned} XP",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color(0xFFFDE68A)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        SummaryChip("Accuracy", "$accuracy%")
                        SummaryChip("Best Streak", "${summary.bestStreak}")
                        SummaryChip("Avg Speed", "${"%.1f".format(summary.avgSeconds)}s")
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onDone,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Done")
                }
                Button(
                    onClick = onRestart,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Play Again")
                }
            }
        }

        if (summary.attempts.isNotEmpty()) {
            item {
                Text("Question Review", style = MaterialTheme.typography.titleMedium)
            }
            items(summary.attempts) { attempt ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        1.dp,
                        if (attempt.isCorrect) SuccessGreen.copy(alpha = 0.35f)
                        else ErrorRed.copy(alpha = 0.35f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = "${attempt.question.prompt} = ${attempt.question.correctAnswer}",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = if (attempt.isCorrect) "Solved in ${"%.1f".format(attempt.elapsedMillis / 1000.0)}s"
                                else "You entered ${attempt.userAnswer} • ${attempt.question.solution.methodName}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = if (attempt.isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                            contentDescription = null,
                            tint = if (attempt.isCorrect) SuccessGreen else ErrorRed
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryChip(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.White)
        Text(label, style = MaterialTheme.typography.labelMedium, color = Color.White.copy(alpha = 0.78f))
    }
}
