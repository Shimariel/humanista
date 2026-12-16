package com.humanista.app.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.humanista.app.data.DemoRepository
import com.humanista.app.data.Task
import com.humanista.app.data.TaskCategory

@Composable
fun TaskListScreen(onTaskClick: (String) -> Unit, repository: DemoRepository = DemoRepository.instance) {
    val tasks by repository.tasks.collectAsStateWithLifecycle()
    var filter by remember { mutableStateOf<TaskCategory?>(null) }

    val visible = tasks.filter { filter == null || it.category == filter }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Aufgabenbrett", style = MaterialTheme.typography.headlineMedium)
        Text(
            "Hilf in deiner Nachbarschaft — Punkte gibt es nach Bestätigung.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(8.dp))
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            items(listOf<TaskCategory?>(null) + TaskCategory.entries.toList()) { category ->
                val label = category?.label ?: "Alle"
                CategoryChip(label, filter == category) {
                    filter = if (filter == category) null else category
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(visible, key = { it.id }) { task ->
                TaskCard(task = task, onClick = { onTaskClick(task.id) })
            }
        }
    }
}

@Composable
private fun CategoryChip(label: String, selected: Boolean, onClick: () -> Unit) {
    AssistChip(
        onClick = onClick,
        label = { Text(if (selected) "✓ $label" else label) },
    )
}

@Composable
private fun TaskCard(task: Task, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(task.category.label, style = MaterialTheme.typography.labelMedium)
                Text(
                    "+${task.points} P",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            Text(task.title, style = MaterialTheme.typography.titleMedium)
            task.organization?.let {
                Text(
                    "von $it",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
