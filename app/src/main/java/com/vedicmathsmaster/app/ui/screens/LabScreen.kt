package com.vedicmathsmaster.app.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.vedicmathsmaster.app.engine.VedicMathEngine
import com.vedicmathsmaster.app.model.LabMethod
import com.vedicmathsmaster.app.model.WorkedSolution
import com.vedicmathsmaster.app.ui.components.WorkedSolutionPanel

@Composable
fun LabScreen(
    initialMethod: LabMethod = LabMethod.SQUARE_ENDING_5,
    modifier: Modifier = Modifier
) {
    var selectedMethod by remember(initialMethod) { mutableStateOf(initialMethod) }
    var inputA by remember(initialMethod) { mutableStateOf(initialMethod.defaultA) }
    var inputB by remember(initialMethod) { mutableStateOf(initialMethod.defaultB ?: "") }
    var solution by remember { mutableStateOf<WorkedSolution?>(null) }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    fun solveNow() {
        val result = VedicMathEngine.solveLab(
            method = selectedMethod,
            rawA = inputA,
            rawB = if (selectedMethod.inputBLabel != null) inputB else null
        )
        result.onSuccess {
            solution = it
            errorMsg = null
        }.onFailure {
            solution = null
            errorMsg = it.message ?: "Invalid input for this method."
        }
    }

    LaunchedEffect(selectedMethod) {
        inputA = selectedMethod.defaultA
        inputB = selectedMethod.defaultB ?: ""
        solveNow()
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Vedic Step Lab",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Enter your own numbers to watch any Vedic trick unfold step by step.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Method picker chips
        item {
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                LabMethod.entries.forEach { method ->
                    FilterChip(
                        selected = selectedMethod == method,
                        onClick = { selectedMethod = method },
                        label = { Text(method.shortTitle) }
                    )
                }
            }
        }

        // Method info + inputs
        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = selectedMethod.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${selectedMethod.subtitle} • ${selectedMethod.hint}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = inputA,
                            onValueChange = {
                                inputA = if (selectedMethod == LabMethod.BUTTERFLY_FRACTION) {
                                    it.filter { ch -> ch.isDigit() || ch == '/' }
                                } else {
                                    it.filter { ch -> ch.isDigit() }
                                }
                            },
                            label = { Text(selectedMethod.inputALabel) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = if (selectedMethod == LabMethod.BUTTERFLY_FRACTION) KeyboardType.Text else KeyboardType.Number
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.weight(1f)
                        )
                        if (selectedMethod.inputBLabel != null) {
                            OutlinedTextField(
                                value = inputB,
                                onValueChange = {
                                    inputB = if (selectedMethod == LabMethod.BUTTERFLY_FRACTION) {
                                        it.filter { ch -> ch.isDigit() || ch == '/' }
                                    } else {
                                        it.filter { ch -> ch.isDigit() }
                                    }
                                },
                                label = { Text(selectedMethod.inputBLabel!!) },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = if (selectedMethod == LabMethod.BUTTERFLY_FRACTION) KeyboardType.Text else KeyboardType.Number
                                ),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    Button(
                        onClick = { solveNow() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Solve Step by Step", fontWeight = FontWeight.Bold)
                    }

                    if (errorMsg != null) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = errorMsg!!,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.error,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }
        }

        val currentSolution = solution
        if (currentSolution != null) {
            item {
                WorkedSolutionPanel(solution = currentSolution)
            }
        }

        item { Spacer(modifier = Modifier.height(10.dp)) }
    }
}
