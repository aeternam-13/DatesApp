package com.aeternam.dateselector

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class DateSelectorViewmodel : ViewModel() {
    private val _state = MutableStateFlow(
        DateSelectorScreenState(
            dates = listOf(
                "2025/12/25 11:00 AM",
                "2025/12/26 12:00 AM"
            )
        )
    )
    val state = _state.asStateFlow()


    fun onEvent() {

    }

    fun toggleDialog() {
        _state.value = _state.value.copy(showDialog = !_state.value.showDialog)
    }

    fun addDate(newDate: String) {
        _state.value = _state.value.copy(dates = state.value.dates + newDate)
        toggleDialog()
    }

    fun selectDate(index: Int) {
        if (index == _state.value.selected) {
            _state.value = _state.value.copy(selected = -1)
            return
        }
        _state.value = _state.value.copy(selected = index)
    }


}