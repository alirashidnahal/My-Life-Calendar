package com.mylife.app.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mylife.app.data.*
import com.mylife.app.util.LifeCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate

class MainViewModel(private val context: Context) : ViewModel() {
    
    private val dataStore = UserDataStore(context)
    
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()
    
    init {
        loadUserData()
    }
    
    private fun loadUserData() {
        viewModelScope.launch {
            dataStore.userData.collect { userData ->
                _uiState.value = _uiState.value.copy(
                    userData = userData,
                    isLoading = false
                )
                updateLifeGrid()
            }
        }
    }
    
    fun updateBirthDate(birthDate: LocalDate) {
        val currentData = _uiState.value.userData
        val newData = currentData.copy(birthDate = birthDate)
        _uiState.value = _uiState.value.copy(userData = newData)
        updateLifeGrid()
        saveUserData()
    }
    
    fun updateLifeExpectancy(lifeExpectancy: Int) {
        val currentData = _uiState.value.userData
        val newData = currentData.copy(lifeExpectancy = lifeExpectancy)
        _uiState.value = _uiState.value.copy(userData = newData)
        updateLifeGrid()
        saveUserData()
    }
    
    fun updateDisplayMode(displayMode: DisplayMode) {
        val currentData = _uiState.value.userData
        val newData = currentData.copy(displayMode = displayMode)
        _uiState.value = _uiState.value.copy(userData = newData)
        updateLifeGrid()
        saveUserData()
    }
    
    fun updateCalendarType(calendarType: CalendarType) {
        val currentData = _uiState.value.userData
        val newData = currentData.copy(calendarType = calendarType)
        _uiState.value = _uiState.value.copy(userData = newData)
        saveUserData()
    }
    
    private fun updateLifeGrid() {
        val userData = _uiState.value.userData
        val birthDate = userData.birthDate
        
        if (birthDate != null) {
            val totalUnits = LifeCalculator.calculateTotalUnits(
                birthDate, 
                userData.lifeExpectancy, 
                userData.displayMode
            )
            val livedUnits = LifeCalculator.calculateLivedUnits(birthDate, userData.displayMode)
            val remainingUnits = LifeCalculator.calculateRemainingUnits(
                birthDate, 
                userData.lifeExpectancy, 
                userData.displayMode
            )
            val livedPercentage = LifeCalculator.getLivedPercentage(
                birthDate, 
                userData.lifeExpectancy, 
                userData.displayMode
            )
            
            _uiState.value = _uiState.value.copy(
                totalUnits = totalUnits,
                livedUnits = livedUnits,
                remainingUnits = remainingUnits,
                livedPercentage = livedPercentage,
                age = LifeCalculator.formatAge(birthDate)
            )
        }
    }
    
    private fun saveUserData() {
        viewModelScope.launch {
            try {
                dataStore.saveUserData(_uiState.value.userData)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}

data class MainUiState(
    val userData: UserData = UserData(),
    val totalUnits: Int = 0,
    val livedUnits: Int = 0,
    val remainingUnits: Int = 0,
    val livedPercentage: Float = 0f,
    val age: String = "",
    val isLoading: Boolean = true
) 