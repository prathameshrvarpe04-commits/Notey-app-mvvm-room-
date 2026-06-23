package com.example.notey.roomDB

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NoteDao {
    @Insert
    suspend fun insert(note : Note)

    @Query("Select * From notes_table")
    fun getAllNotes(): LiveData<List<Note>>
}
