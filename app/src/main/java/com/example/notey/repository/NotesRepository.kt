package com.example.notesappcompose.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.notey.roomDB.Note
import com.example.notey.roomDB.NoteDao



// Repository : it serves as single source of truth for data in your app  handling all data oprations
// like Fetching data from network
// loading data from local DB

class NotesRepository(private val noteDao: NoteDao) {

    val allnotes : LiveData<List<Note>> = noteDao.getAllNotes()

    suspend fun insertNote(note: Note){
        return noteDao.insert(note)
    }

}
