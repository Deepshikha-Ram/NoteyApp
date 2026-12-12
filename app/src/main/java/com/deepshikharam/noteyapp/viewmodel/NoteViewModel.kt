package com.deepshikharam.noteyapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.deepshikharam.noteyapp.repository.NotesRepository
import com.deepshikharam.noteyapp.roomdb.Note
import kotlinx.coroutines.launch


//ViewModel : Store and manage UI related Data separating the
//UI related logic from UI controller (composable/activity/fragment)

class NoteViewModel(private val repository: NotesRepository): ViewModel() {
    val allNotes : LiveData<List<Note>> = repository.allNotes

    //viewModelScope: is a coroutine scope tied to the Viewmodel's lifecycle.
    //Ensuring that any coroutines launched within it are automatically canceled if
    //view model is cleared.

    //launch: is a coroutine builder that launches a new coroutine
    //without blocking a current thread.

    fun insert(note: Note) = viewModelScope.launch {
        repository.insertNote(note)
    }
}