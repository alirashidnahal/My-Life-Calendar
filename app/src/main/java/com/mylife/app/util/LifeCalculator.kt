package com.mylife.app.util

import com.mylife.app.data.DisplayMode
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class LifeCalculator {
    
    companion object {
        fun calculateTotalUnits(birthDate: LocalDate, lifeExpectancy: Int, displayMode: DisplayMode): Int {
            val totalDays = ChronoUnit.DAYS.between(birthDate, birthDate.plusYears(lifeExpectancy.toLong()))
            return when (displayMode) {
                DisplayMode.YEARS -> lifeExpectancy
                DisplayMode.MONTHS -> lifeExpectancy * 12
                DisplayMode.WEEKS -> (totalDays / 7).toInt()
                DisplayMode.DAYS -> totalDays.toInt()
            }
        }
        
        fun calculateLivedUnits(birthDate: LocalDate, displayMode: DisplayMode): Int {
            val today = LocalDate.now()
            val livedDays = ChronoUnit.DAYS.between(birthDate, today)
            
            return when (displayMode) {
                DisplayMode.YEARS -> ChronoUnit.YEARS.between(birthDate, today).toInt()
                DisplayMode.MONTHS -> ChronoUnit.MONTHS.between(birthDate, today).toInt()
                DisplayMode.WEEKS -> (livedDays / 7).toInt()
                DisplayMode.DAYS -> livedDays.toInt()
            }
        }
        
        fun calculateRemainingUnits(birthDate: LocalDate, lifeExpectancy: Int, displayMode: DisplayMode): Int {
            val total = calculateTotalUnits(birthDate, lifeExpectancy, displayMode)
            val lived = calculateLivedUnits(birthDate, displayMode)
            return (total - lived).coerceAtLeast(0)
        }
        
        fun getLivedPercentage(birthDate: LocalDate, lifeExpectancy: Int, displayMode: DisplayMode): Float {
            val total = calculateTotalUnits(birthDate, lifeExpectancy, displayMode)
            val lived = calculateLivedUnits(birthDate, displayMode)
            return if (total > 0) (lived.toFloat() / total) else 0f
        }
        
        fun formatAge(birthDate: LocalDate): String {
            val years = ChronoUnit.YEARS.between(birthDate, LocalDate.now())
            val months = ChronoUnit.MONTHS.between(birthDate, LocalDate.now()) % 12
            return "$years سال و $months ماه"
        }
    }
} 