package com.vedicmathsmaster.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.vedicmathsmaster.app.data.SutraCatalog
import com.vedicmathsmaster.app.model.Sutra
import com.vedicmathsmaster.app.model.SutraCategory
import com.vedicmathsmaster.app.model.TechniqueType
import com.vedicmathsmaster.app.model.UserProgress
import com.vedicmathsmaster.app.ui.components.PillBadge
import com.vedicmathsmaster.app.ui.theme.SuccessGreen

@Composable
fun SutrasScreen(
    progress: UserProgress,
    onOpenSutra: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf<TechniqueType?>(null) }
    var selectedCategory by remember { mutableStateOf<SutraCategory?>(null) }
    var savedOnly by remember { mutableStateOf(false) }

    val filtered = remember(searchQuery, selectedType, selectedCategory, savedOnly, progress.bookmarkedSutraIds) {
        SutraCatalog.allSutras.filter { item ->
            val okSaved = !savedOnly || progress.bookmarkedSutraIds.contains(item.id)
            val okType = selectedType == null || item.type == selectedType
            val okCat = selectedCategory == null || item.category == selectedCategory
            val q = searchQuery.trim().lowercase()
            val okSearch = q.isEmpty() ||
                item.title.lowercase().contains(q) ||
                item.shortSummary.lowercase().contains(q) ||
                item.traditionalName.lowercase().contains(q) ||
                item.category.displayName.lowercase().contains(q)
            okSaved && okType && okCat && okSearch
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Techniques Library",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                PillBadge(
                    text = "${progress.masteredSutraIds.size}/${SutraCatalog.allSutras.size} done",
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search tricks, squares, %, fractions…") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedType == null && selectedCategory == null && !savedOnly,
                    onClick = {
                        selectedType = null
                        selectedCategory = null
                        savedOnly = false
                    },
                    label = { Text("All (${SutraCatalog.allSutras.size})") }
                )
                FilterChip(
                    selected = selectedType == TechniqueType.SUTRA,
                    onClick = { selectedType = if (selectedType == TechniqueType.SUTRA) null else TechniqueType.SUTRA },
                    label = { Text("Core (16)") }
                )
                FilterChip(
                    selected = selectedType == TechniqueType.UPASUTRA,
                    onClick = { selectedType = if (selectedType == TechniqueType.UPASUTRA) null else TechniqueType.UPASUTRA },
                    label = { Text("Sub-Rules (13)") }
                )
                FilterChip(
                    selected = selectedType == TechniqueType.PRACTICAL,
                    onClick = { selectedType = if (selectedType == TechniqueType.PRACTICAL) null else TechniqueType.PRACTICAL },
                    label = { Text("Speed Hacks (6)") }
                )
                FilterChip(
                    selected = savedOnly,
                    onClick = { savedOnly = !savedOnly },
                    label = { Text("Saved") },
                    leadingIcon = {
                        Icon(Icons.Rounded.Bookmark, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                )
            }
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SutraCategory.entries.forEach { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                        label = { Text(cat.displayName) }
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (filtered.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 48.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No techniques match your filter.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                items(filtered, key = { it.id }) { item ->
                    TechniqueCard(
                        item = item,
                        isMastered = progress.masteredSutraIds.contains(item.id),
                        isBookmarked = progress.bookmarkedSutraIds.contains(item.id),
                        onClick = { onOpenSutra(item.id) }
                    )
                }
            }
            item { Spacer(modifier = Modifier.height(8.dp)) }
        }
    }
}

@Composable
private fun TechniqueCard(
    item: Sutra,
    isMastered: Boolean,
    isBookmarked: Boolean,
    onClick: () -> Unit
) {
    val shortBadge = when (item.type) {
        TechniqueType.SUTRA -> "R${item.number}"
        TechniqueType.UPASUTRA -> "S${item.number}"
        TechniqueType.PRACTICAL -> "⚡${item.number}"
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            if (isMastered) SuccessGreen.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = shortBadge,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${item.examples.size} examples • ${item.category.displayName}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                if (isBookmarked) {
                    Icon(
                        Icons.Rounded.Bookmark,
                        contentDescription = "Saved",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
                if (isMastered) {
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        Icons.Rounded.CheckCircle,
                        contentDescription = "Mastered",
                        tint = SuccessGreen,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = item.shortSummary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PillBadge(text = item.difficulty.displayName)
                item.examples.firstOrNull()?.let { ex ->
                    PillBadge(
                        text = "${ex.expression} = ${ex.answer}",
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    )
                }
                if (item.linkedLabMethod != null) {
                    PillBadge(
                        text = "Interactive",
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }
        }
    }
}
