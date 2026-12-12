package com.deepshikharam.noteyapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.deepshikharam.noteyapp.repository.NotesRepository

class NoteViewModelFactory(private val repository: NotesRepository): ViewModelProvider.Factory {

    //If your ViewModel requires additional parameters, such as a
    //'repository' or 'context', you need to create a  'viewModelProvider.Factory'
    //to handle the instantiation
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(NoteViewModel::class.java)){
            @Suppress("UNCHECKED_CAST")
            return NoteViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown View Model Class")
    }
}