package com.mylife.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.format.DateTimeFormatter

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_data")

class UserDataStore(private val context: Context) {
    
    private val birthDateKey = stringPreferencesKey("birth_date")
    private val lifeExpectancyKey = intPreferencesKey("life_expectancy")
    private val displayModeKey = stringPreferencesKey("display_mode")
    private val calendarTypeKey = stringPreferencesKey("calendar_type")
    
    val userData: Flow<UserData> = context.dataStore.data.map { preferences ->
        UserData(
            birthDate = preferences[birthDateKey]?.let { 
                LocalDate.parse(it, DateTimeFormatter.ISO_LOCAL_DATE)
            },
            lifeExpectancy = preferences[lifeExpectancyKey] ?: 90,
            displayMode = preferences[displayModeKey]?.let { 
                DisplayMode.valueOf(it) 
            } ?: DisplayMode.WEEKS,
            calendarType = preferences[calendarTypeKey]?.let { 
                CalendarType.valueOf(it) 
            } ?: CalendarType.GREGORIAN
        )
    }
    
    suspend fun saveUserData(userData: UserData) {
        context.dataStore.edit { preferences ->
            userData.birthDate?.let { 
                preferences[birthDateKey] = it.format(DateTimeFormatter.ISO_LOCAL_DATE)
            }
            preferences[lifeExpectancyKey] = userData.lifeExpectancy
            preferences[displayModeKey] = userData.displayMode.name
            preferences[calendarTypeKey] = userData.calendarType.name
        }
    }
} 