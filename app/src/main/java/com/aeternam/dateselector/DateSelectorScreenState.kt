package com.aeternam.dateselector

data class DateSelectorScreenState(
    val showDialog: Boolean = false,
    val dates: List<String> = emptyList(),
    val selected : Int = -1
)