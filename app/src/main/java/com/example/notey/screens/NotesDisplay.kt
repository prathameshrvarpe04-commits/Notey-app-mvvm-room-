package com.example.notey.screens

import android.app.Dialog
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable

import androidx.compose.runtime.getValue

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color // <-- Import Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notesappcompose.viewModals.NotesViewModal
import com.example.notey.roomDB.Note

@Composable
fun NotesDisplay(viewModal: NotesViewModal,
                 showDialog: Boolean,
                 onDismiss: () -> Unit){

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") } // Changed 'discription' to 'description' for conventional spelling
    var selectedColor by remember { mutableStateOf(Color.White) }


    if (showDialog){
        AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = "Add Note") },
        text = {
            Column {
                TextField(
                    value = title,
                    onValueChange = { title = it },
                    // The parameter is 'label', not 'lable'
                    label = { Text(text = "Title") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                TextField(
                    value = description,
                    onValueChange = { description = it },
                    // The parameter is 'label', not 'lable'
                    label = { Text(text = "Note Description") }

                )
                Spacer(modifier = Modifier.height(8.dp))

                ColorPicker( selectedColor = selectedColor , onColorSelected = {selectedColor = it })
            }
        },
        confirmButton = {
            Button( onClick = {
                val note = Note(
                    title = title,
                    description = description,
                    color = selectedColor.toArgb()
                )

                //insert note
                viewModal.insert(note)
            }
            ) {
                Text("Save")
            }



        },
        dismissButton = {
            Button(
                onClick = onDismiss
            ) {
                Text("Cancel")
            }
        }

    )}

}
