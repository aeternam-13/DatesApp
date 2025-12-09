package com.aeternam.dateselector

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun DateSelectorScreen(
    viewmodel: DateSelectorViewmodel = viewModel()
) {
    var fieldValue by remember { mutableStateOf("") }
    val state by viewmodel.state.collectAsStateWithLifecycle()
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    viewmodel.toggleDialog()
                }

            ) {
                Icon(
                    Icons.Filled.Add,
                    contentDescription = "Add button"
                )
            }
        }

    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(8.dp)
        ) {
            Text("Select a date or add a new one")
            LazyColumn {
                itemsIndexed(state.dates) { index, date ->
                    Surface(
                        color = Color.LightGray,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        shape = RoundedCornerShape(12.dp),
                        shadowElevation = 6.dp,
                    ) {
                        ListItem(
                            modifier = Modifier.clickable { viewmodel.selectDate(index) },
                            headlineContent = { Text(date) },
                            shadowElevation = 16.dp,
                            trailingContent = {
                                if (index == state.selected) Icon(
                                    imageVector = Icons.Filled.RadioButtonChecked,
                                    contentDescription = "selected date"
                                ) else Icon(
                                    imageVector = Icons.Filled.RadioButtonUnchecked,
                                    contentDescription = "unselected date"
                                )
                            })
                    }
                }
            }
        }
    }

    if (state.showDialog) {
        AlertDialog(
            onDismissRequest = { viewmodel.toggleDialog() },
            title = { Text("Add a custom date") },
            text = {
                OutlinedTextField(
                    value = fieldValue,
                    onValueChange = { newVal -> fieldValue = newVal }
                )
            },
            confirmButton = {
                Button(onClick = {
                    viewmodel.addDate(fieldValue)
                    fieldValue = ""
                }) {
                    Text("Confirm")
                }
            },
            dismissButton = {
                Button(onClick = {
                    fieldValue = ""
                    viewmodel.toggleDialog()
                }) {
                    Text("Dismiss")
                }
            })
    }
}