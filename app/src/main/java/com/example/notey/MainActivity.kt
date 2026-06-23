package com.example.notey

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.graphics.toColorInt
import androidx.lifecycle.ViewModelProvider
import com.example.notesappcompose.repository.NotesRepository
import com.example.notesappcompose.screens.DisplayNote
import com.example.notesappcompose.viewModals.NotesViewModal
import com.example.notesappcompose.viewModals.NotesViewModalFactory
import com.example.notey.roomDB.Note
import com.example.notey.roomDB.NotesDB
import com.example.notey.screens.NotesDisplay
import com.example.notey.ui.theme.NoteyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = NotesDB.getInstance(applicationContext)

        //repository
        val repository = NotesRepository(database.noteDao())

        // viewModalFactory
        val viewModalFactory = NotesViewModalFactory(repository)
        val viewModal = ViewModelProvider(this , viewModalFactory).get(NotesViewModal::class.java)


        setContent {
            NoteyTheme {
                Scaffold(
                    floatingActionButton = {Fab(viewModal = viewModal)}
                ) { val notes by viewModal.allNotes.observeAsState(emptyList())

                    DisplayNote(notes = notes) }

            }
        }
    }
}

@Composable
fun Fab(viewModal: NotesViewModal){

    var  showDialog by remember { mutableStateOf(false) }

    NotesDisplay(viewModal , showDialog ) {
        showDialog = false
    }

    FloatingActionButton(
        onClick = { showDialog = true },

        containerColor = Color.Blue,
        contentColor = Color.White

    ) {
        Icon(imageVector = Icons.Default.Add , contentDescription = "Add Note")
    }
}
