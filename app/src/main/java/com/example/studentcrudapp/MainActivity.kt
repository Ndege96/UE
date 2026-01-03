// Defines the location of this file within your project structure
package com.example.studentcrudapp

// Import statements bring in necessary Android and Jetpack Compose libraries
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studentcrudapp.data.database.AppDatabase
import com.example.studentcrudapp.data.repository.StudentRepository
import com.example.studentcrudapp.ui.screens.StudentListScreen
import com.example.studentcrudapp.viewmodel.StudentViewModel
import com.example.studentcrudapp.viewmodel.StudentViewModelFactory

// Declares the main class for the app, inheriting from ComponentActivity for Compose support
class MainActivity : ComponentActivity() {

    // The entry point of the Activity, called when the app starts
    override fun onCreate(savedInstanceState: Bundle?) {
        // Calls the parent class constructor to initialize basic Activity logic
        super.onCreate(savedInstanceState)

        // Initializes the Room database and gets the DAO (Data Access Object) to run queries
        val dao = AppDatabase.getDatabase(this).studentDao()

        // Creates the Repository, which acts as a clean API for the UI to access data
        val repository = StudentRepository(dao)

        // Creates a Factory because StudentViewModel has a constructor parameter (the repository)
        val factory = StudentViewModelFactory(repository)

        // Defines the UI layout using Jetpack Compose instead of traditional XML files
        setContent {
            // Initalizes the ViewModel using the factory so it can survive configuration changes
            val studentViewModel: StudentViewModel = viewModel(factory = factory)

            // Calls your custom UI screen and passes the ViewModel to display student data
            StudentListScreen(studentViewModel)
        }
    }
}