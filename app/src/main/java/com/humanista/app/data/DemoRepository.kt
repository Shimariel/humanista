package com.humanista.app.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update

enum class TaskCategory(val label: String) {
    EINKAUF("Einkaufen"),
    REPARATUR("Reparatur"),
    BEGLEITUNG("Begleitung"),
    FAHRT("Fahrt"),
    SONSTIGES("Sonstiges"),
}

enum class TaskStatus(val label: String) {
    OFFEN("Offen"),
    ANGENOMMEN("Angenommen"),
    WARTET_AUF_BESTAETIGUNG("Wartet auf Bestätigung"),
    ABGESCHLOSSEN("Abgeschlossen"),
    STORNIERT("Storniert"),
}

data class Task(
    val id: String,
    val title: String,
    val description: String,
    val category: TaskCategory,
    val points: Int,
    val requesterName: String,
    val organization: String? = null,
    val helperName: String? = null,
    val status: TaskStatus = TaskStatus.OFFEN,
)

data class PointEntry(
    val id: String,
    val taskId: String,
    val description: String,
    val points: Int,
)

data class Profile(
    val name: String,
    val points: Int,
    val tasksHelped: Int,
)

class DemoRepository private constructor() {

    private val _tasks = MutableStateFlow(seedTasks())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    private val _ledger = MutableStateFlow<List<PointEntry>>(emptyList())
    val ledger: StateFlow<List<PointEntry>> = _ledger.asStateFlow()

    private val _name = MutableStateFlow("Alex (Demo)")
    val name: StateFlow<String> = _name.asStateFlow()

    private var nextId = 100

    val profile: Flow<Profile> = combine(_tasks, _ledger, _name) { tasks, ledger, name ->
        Profile(
            name = name,
            points = ledger.sumOf { it.points },
            tasksHelped = tasks.count { it.helperName == name && it.status == TaskStatus.ABGESCHLOSSEN },
        )
    }

    private fun balance(): Int = _ledger.value.sumOf { it.points }

    private fun helpedCount(): Int =
        _tasks.value.count { it.helperName == _name.value && it.status == TaskStatus.ABGESCHLOSSEN }

    fun accept(taskId: String) = updateTask(taskId) {
        require(it.status == TaskStatus.OFFEN)
        it.copy(status = TaskStatus.ANGENOMMEN, helperName = _name.value)
    }

    fun markDone(taskId: String) = updateTask(taskId) {
        require(it.status == TaskStatus.ANGENOMMEN && it.helperName == _name.value)
        it.copy(status = TaskStatus.WARTET_AUF_BESTAETIGUNG)
    }

    fun confirm(taskId: String) {
        val task = updateTask(taskId) {
            require(it.status == TaskStatus.WARTET_AUF_BESTAETIGUNG)
            it.copy(status = TaskStatus.ABGESCHLOSSEN)
        }
        if (task != null && task.helperName != null) {
            _ledger.update { list ->
                list + PointEntry(
                    id = "p${nextId++}",
                    taskId = task.id,
                    description = "Hilfe für „${task.title}“",
                    points = task.points,
                )
            }
        }
    }

    fun cancel(taskId: String) = updateTask(taskId) {
        require(it.status == TaskStatus.OFFEN || it.status == TaskStatus.ANGENOMMEN)
        it.copy(status = TaskStatus.STORNIERT)
    }

    fun createTask(title: String, description: String, category: TaskCategory, points: Int): Task {
        require(title.isNotBlank())
        require(points > 0)
        val task = Task(
            id = "t${nextId++}",
            title = title.trim(),
            description = description.trim(),
            category = category,
            points = points,
            requesterName = _name.value,
        )
        _tasks.update { listOf(task) + it }
        return task
    }

    fun task(taskId: String): Task? = _tasks.value.firstOrNull { it.id == taskId }

    private fun updateTask(taskId: String, transform: (Task) -> Task): Task? {
        var updated: Task? = null
        _tasks.update { list ->
            list.map { task ->
                if (task.id == taskId) {
                    updated = transform(task)
                    updated!!
                } else {
                    task
                }
            }
        }
        return updated
    }

    companion object {
        val instance: DemoRepository by lazy { DemoRepository() }

        private fun seedTasks(): List<Task> = listOf(
            Task(
                id = "t1",
                title = "Wocheneinkauf für Frau Huber",
                description = "Billa-Sackerl: Brot, Milch, Äpfel, Kaffee. Bringt bitte den Zettel mit, er hängt an der Tür.",
                category = TaskCategory.EINKAUF,
                points = 15,
                requesterName = "Maria Huber",
            ),
            Task(
                id = "t2",
                title = "Fahrradpumpe leihen und Reifen aufpumpen",
                description = "Vorderreifen vom Stadtrad ist platt. Wer hat eine Pumpe und fünf Minuten?",
                category = TaskCategory.REPARATUR,
                points = 8,
                requesterName = "Tomas W.",
            ),
            Task(
                id = "t3",
                title = "Begleitung zum Facharzt",
                description = "Dienstag 14:00, Ordination Dr. Falk in der Bahnhofstraße. Hin- und Rückweg, ca. 1 Stunde.",
                category = TaskCategory.BEGLEITUNG,
                points = 25,
                requesterName = "Seniorenwohnheim Tulpenweg",
                organization = "Sozialstation Tulpenweg",
            ),
            Task(
                id = "t4",
                title = "Apotheken-Fahrt",
                description = "Rezept abholen und ins Wohnhaus im 3. Stock bringen (Aufzug vorhanden).",
                category = TaskCategory.FAHRT,
                points = 20,
                requesterName = "Seniorenwohnheim Tulpenweg",
                organization = "Sozialstation Tulpenweg",
            ),
            Task(
                id = "t5",
                title = "Kleiner Möbelaufbau",
                description = "Regal aus dem Baumarkt aufbauen, Werkzeug ist da. Zwei Hände reichen.",
                category = TaskCategory.REPARATUR,
                points = 30,
                requesterName = "Familie Kern",
            ),
            Task(
                id = "t6",
                title = "Blätter kehren im Stiegenhaus",
                description = "Herbstblätter vor dem Eingang und im Stiegenhaus zusammenkehren.",
                category = TaskCategory.SONSTIGES,
                points = 12,
                requesterName = "Hausverwaltung Linden",
                organization = "WGV Linden",
            ),
        )
    }
}
