package com.mylife.app.data

import java.time.LocalDate

data class UserData(
    val birthDate: LocalDate? = null,
    val lifeExpectancy: Int = 90,
    val displayMode: DisplayMode = DisplayMode.WEEKS,
    val calendarType: CalendarType = CalendarType.GREGORIAN
)

enum class DisplayMode(val title: String, val multiplier: Int) {
    YEARS("سال‌ها", 1),
    MONTHS("ماه‌ها", 12),
    WEEKS("هفته‌ها", 52),
    DAYS("روزها", 365)
}

enum class CalendarType(val title: String) {
    GREGORIAN("میلادی"),
    PERSIAN("شمسی")
} 