package com.deepshikharam.noteyapp.roomdb

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query


@Dao
interface NoteDAO {
    //Define methods for various DB operations

    //Supend: used in coroutine to perform asynchronous operation
    //without blocking main thread
    @Insert
    suspend fun insert(note: Note)

    @Query("SELECT * From notes_table")
    fun getAllNotes(): LiveData<List<Note>>
}