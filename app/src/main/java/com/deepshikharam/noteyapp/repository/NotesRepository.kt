package com.deepshikharam.noteyapp.repository

import androidx.lifecycle.LiveData
import com.deepshikharam.noteyapp.roomdb.Note
import com.deepshikharam.noteyapp.roomdb.NoteDAO


//Repository: serves as a single source of truth for data in your app,
//Handling all data operations
//1: Fetching data from the network
//2: Loading data from a local DB
class NotesRepository (private val noteDao: NoteDAO){
    val allNotes : LiveData<List<Note>> = noteDao.getAllNotes()

    suspend fun insertNote(note: Note){
        return noteDao.insert(note)
    }
}