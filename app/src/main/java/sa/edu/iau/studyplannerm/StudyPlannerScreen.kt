package sa.edu.iau.studyplannerm

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun StudyPlannerRoute(
    viewModel: StudyPlannerViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var draft by rememberSaveable { mutableStateOf("") }

    StudyPlannerScreen(
        uiState = uiState,
        draft = draft,
        onDraftChange = { draft = it },
        onAddTask = {
            viewModel.addTask(draft)
            draft = ""
        }
    )
}

@Composable
fun StudyPlannerScreen(
    uiState: StudyPlannerUiState,
    draft: String,
    onDraftChange: (String) -> Unit,
    onAddTask: () -> Unit
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(
                text = "Study Planner",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            TaskCount(count = uiState.tasks.size)
            Spacer(modifier = Modifier.height(12.dp))
            AddTaskRow(
                text = draft,
                onTextChange = onDraftChange,
                onAdd = onAddTask
            )
            Spacer(modifier = Modifier.height(16.dp))
            uiState.tasks.forEach { task ->
                Text(
                    text = "• $task",
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudyPlannerScreenPreview() {
    StudyPlannerScreen(
        uiState = StudyPlannerUiState(tasks = listOf("Read Ch. 2", "Finish Lab 6")),
        draft = "",
        onDraftChange = {},
        onAddTask = {}
    )
}