
package com.example.notesappcompose.viewModals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.notesappcompose.repository.NotesRepository


//In the simplest terms, your NotesViewModalFactory is a "how-to-build-it" guide for your ViewModel.You need it because your NotesViewModal has a special constructor requirement (it needs a NotesRepository), and the factory's only job is to provide that requirement so Android can create your ViewModel correctly.

class NotesViewModalFactory(private val repository: NotesRepository) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NotesViewModal::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NotesViewModal(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
