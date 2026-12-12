package com.deepshikharam.noteyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.DisplayMode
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.graphics.toColorInt
import androidx.lifecycle.ViewModelProvider
import com.deepshikharam.noteyapp.repository.NotesRepository
import com.deepshikharam.noteyapp.roomdb.Note
import com.deepshikharam.noteyapp.roomdb.NotesDB
import com.deepshikharam.noteyapp.screens.DisplayDialog
import com.deepshikharam.noteyapp.screens.DisplayNotesList
import com.deepshikharam.noteyapp.ui.theme.NoteyAppTheme
import com.deepshikharam.noteyapp.viewmodel.NoteViewModel
import com.deepshikharam.noteyapp.viewmodel.NoteViewModelFactory
import kotlin.collections.emptyList

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //ROOM DB
        val database = NotesDB.getInstance(applicationContext)

        //Repository
        val repository = NotesRepository(database.notesDao)

        //ViewModel Factory
        val viewModelFactory = NoteViewModelFactory(repository)

        //View Model
        val noteViewModel = ViewModelProvider(this, viewModelFactory)[NoteViewModel::class.java]

        val note1 = Note(0, "This is a Demo Note",
            "Welcome My Friends, Please rate us 5 star " +
                    "to continue updating this course ...",
            "#F59597".toColorInt()
        )

        //Inserting note into Room DB
        noteViewModel.insert(note1)

        setContent {
            NoteyAppTheme {

                // Scaffold
                Scaffold (
                    floatingActionButton ={ MyFAB(viewModel = noteViewModel)}
                ){innerPadding ->

                    //Display All Records in ROOM DB
                    // Observing LiveData From a ViewModel
                    // & getting its state in a composable fun
                    val notes by noteViewModel
                        .allNotes.observeAsState(emptyList())


                    // .observeAsState: Converts a LiveData
                    // into a State Object that can be observed
                    // within a composable fun

                    DisplayNotesList(notes = notes, modifier = Modifier.padding(innerPadding))

                }
            }
        }
    }
}

@Composable
fun MyFAB(viewModel: NoteViewModel){
    //Controlling the Dialog appearance
    var showDialog by remember { mutableStateOf(false) }

    DisplayDialog(
        viewModel = viewModel,
        showDialog = showDialog
    ) {
        showDialog = false
    }

    FloatingActionButton(
        onClick = {
            showDialog = true
        },
        containerColor = Color.Blue,
        contentColor = Color.White
    ) {
        Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Add Note"
        )
    }
}