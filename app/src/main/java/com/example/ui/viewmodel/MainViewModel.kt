package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.api.GeminiAiTutorRepository
import com.example.data.db.*
import com.example.data.repository.KidRepository
import com.example.util.TextToSpeechHelper
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ChatMessage(
    val sender: String, // "Nutty" or "Child"
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val repository = KidRepository(db.childProfileDao(), db.lessonProgressDao(), db.homeworkDao())
    private val aiRepository = GeminiAiTutorRepository()
    val ttsHelper = TextToSpeechHelper(application)

    val childProfile: StateFlow<ChildProfile?> = repository.childProfile.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    val lessons: StateFlow<List<LessonProgress>> = repository.allLessons.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val homeworkList: StateFlow<List<HomeworkItem>> = repository.allHomework.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage("Nutty", "Squeak! Hi! I'm Nutty the Squirrel 🐿️! What would you like to learn today?")
        )
    )
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _isAiLoading = MutableStateFlow(false)
    val isAiLoading: StateFlow<Boolean> = _isAiLoading.asStateFlow()

    private val _rewardEvent = MutableStateFlow<RewardEvent?>(null)
    val rewardEvent: StateFlow<RewardEvent?> = _rewardEvent.asStateFlow()

    init {
        viewModelScope.launch {
            repository.initializeDefaultData()
        }
    }

    fun speak(text: String) {
        ttsHelper.speak(text)
    }

    fun askAiTutor(question: String) {
        if (question.isBlank()) return
        val currentList = _chatMessages.value.toMutableList()
        currentList.add(ChatMessage("Child", question))
        _chatMessages.value = currentList
        ttsHelper.speak("Asking Nutty!")

        viewModelScope.launch {
            _isAiLoading.value = true
            val reply = aiRepository.askNuttyTutor(question)
            _isAiLoading.value = false

            val updatedList = _chatMessages.value.toMutableList()
            updatedList.add(ChatMessage("Nutty", reply))
            _chatMessages.value = updatedList
            ttsHelper.speak(reply)
        }
    }

    fun completeLessonGame(lessonId: String, stars: Int, coins: Int) {
        viewModelScope.launch {
            repository.completeLesson(lessonId, stars, coins)
            _rewardEvent.value = RewardEvent(
                coinsEarned = coins,
                starsEarned = stars,
                title = "Awesome Job! 🌟",
                message = "You completed the lesson and earned $coins coins and $stars stars!"
            )
        }
    }

    fun dismissRewardEvent() {
        _rewardEvent.value = null
    }

    fun selectAvatar(avatarId: String) {
        viewModelScope.launch {
            repository.updateAvatar(avatarId)
        }
    }

    fun toggleHomework(id: Int, currentStatus: Boolean) {
        viewModelScope.launch {
            repository.setHomeworkStatus(id, !currentStatus)
        }
    }

    override fun onCleared() {
        super.onCleared()
        ttsHelper.shutdown()
    }
}

data class RewardEvent(
    val coinsEarned: Int,
    val starsEarned: Int,
    val title: String,
    val message: String
)
