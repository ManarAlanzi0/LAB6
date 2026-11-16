package sa.edu.iau.studyplannerm

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class StudyPlannerUiState(
    val tasks: List<String> = emptyList()
)

class StudyPlannerViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(StudyPlannerUiState())
    val uiState: StateFlow<StudyPlannerUiState> = _uiState.asStateFlow()

    fun addTask(title: String) {
        if (title.isNotBlank()) {
            _uiState.update { currentState ->
                currentState.copy(tasks = currentState.tasks + title.trim())
            }
        }
    }
}