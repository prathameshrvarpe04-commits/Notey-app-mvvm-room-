package com.example.notesappcompose.viewModals

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesappcompose.repository.NotesRepository
import com.example.notey.roomDB.Note
import com.example.notey.roomDB.NoteDao

import kotlinx.coroutines.launch

class NotesViewModal(private val repository: NotesRepository) : ViewModel(){

    val allNotes : LiveData<List<Note>> = repository.allnotes

    fun insert(note: Note){
        viewModelScope.launch { repository.insertNote(note) }
    }

}

//In the simplest terms, your NotesViewModel is the middleman between your UI and your data.•It holds the data that the UI needs to display.•It handles user actions (like adding a note) and tells the rest of the app what to do.•It protects your data from being lost when the screen rotates.
