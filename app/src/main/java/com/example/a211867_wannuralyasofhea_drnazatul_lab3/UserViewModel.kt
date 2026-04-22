package com.example.a211867_wannuralyasofhea_drnazatul_lab3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.a211867_wannuralyasofhea_drnazatul_lab3.model.UserProfile

class UserViewModel : ViewModel() {
    var userProfile by mutableStateOf(UserProfile())
        private set

    fun updateProfile(profile: UserProfile) {
        userProfile = profile
    }

    fun updateMood(mood: String) {
        userProfile = userProfile.copy(moodToday = mood)
    }

    fun updateGratitude(note: String) {
        userProfile = userProfile.copy(gratitudeNote = note)
    }
}