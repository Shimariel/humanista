package com.humanista.app.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.humanista.app.data.DemoRepository
import com.humanista.app.data.TaskStatus

@Composable
fun TaskDetailScreen(
    taskId: String,
    onBack: () -> Unit,
    repository: DemoRepository = DemoRepository.instance,
) {
    val tasks by repository.tasks.collectAsStateWithLifecycle()
    val name by repository.name.collectAsStateWithLifecycle()
    val task = tasks.firstOrNull { it.id == taskId }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth()) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Zurück")
            }
            Text(
                task?.category?.label ?: "",
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(top = 12.dp),
            )
        }
        if (task == null) {
            Text("Aufgabe nicht gefunden.")
            return@Column
        }

        Text(task.title, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))
        Text(task.description, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(12.dp))
        Card {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("Anfrage von: ${task.requesterName}", style = MaterialTheme.typography.bodyMedium)
                task.organization?.let {
                    Text("Organisation: $it", style = MaterialTheme.typography.bodyMedium)
                }
                Text("Status: ${task.status.label}", style = MaterialTheme.typography.bodyMedium)
                Text(
                    "Punkte nach Bestätigung: +${task.points}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
                task.helperName?.let {
                    Text("Hilfe von: $it", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        Spacer(Modifier.height(16.dp))

        when (task.status) {
            TaskStatus.OFFEN -> {
                Button(
                    onClick = { repository.accept(task.id) },
                    modifier = Modifier.fillMaxWidth(),
                ) { Text("Hilfe zusagen") }
            }
            TaskStatus.ANGENOMMEN -> {
                if (task.helperName == name) {
                    Button(
                        onClick = { repository.markDone(task.id) },
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Erledigt — auf Bestätigung warten") }
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { repository.cancel(task.id) },
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Zusage zurückziehen") }
                } else {
                    Text("Von ${task.helperName} übernommen.")
                }
            }
            TaskStatus.WARTET_AUF_BESTAETIGUNG -> {
                Button(
                    onClick = { repository.confirm(task.id) },
                    modifier = Modifier.fillMaxWidth(),
                ) { Text("Hilfe bestätigen und Punkte gutschreiben") }
                Text(
                    "Die Punkte gehen an ${task.helperName}. Bestätige nur, wenn die Hilfe wirklich erledigt wurde.",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 8.dp),
                )
            }
            TaskStatus.ABGESCHLOSSEN -> Text("Diese Aufgabe ist abgeschlossen. Danke an alle Beteiligten!")
            TaskStatus.STORNIERT -> Text("Diese Aufgabe wurde storniert.")
        }
    }
}
