package com.humanista.app.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.humanista.app.data.DemoRepository

@Composable
fun AccountScreen(repository: DemoRepository = DemoRepository.instance) {
    val profile by repository.profile.collectAsStateWithLifecycle(initialValue = null)
    val ledger by repository.ledger.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Mein Konto", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(profile?.name ?: "…", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(4.dp))
                Text(
                    "${profile?.points ?: 0} Punkte",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    "${profile?.tasksHelped ?: 0} Aufgaben geholfen",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            "Punkte haben keinen Geldwert. Sie zeigen, wie viel Hilfe du geleistet hast — " +
                "später kannst du sie gegen Anerkennung und Sachprämien von Sponsoren eintauschen.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(12.dp))

        if (ledger.isEmpty()) {
            Text("Noch keine Punkte. Nimm eine Aufgabe an!")
        } else {
            Text("Punktekonto", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            LazyColumn(verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(6.dp)) {
                items(ledger.asReversed(), key = { it.id }) { entry ->
                    Card {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(entry.description, style = MaterialTheme.typography.bodyMedium)
                            Text(
                                "+${entry.points} Punkte",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                }
            }
        }
    }
}
