package com.app.dinamicacasal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.app.dinamicacasal.data.DataStoreManager
import com.app.dinamicacasal.ui.theme.DinamicaCasalTheme
import com.app.dinamicacasal.view.ScoreScreen
import com.app.dinamicacasal.viewmodel.ScoreViewModel
import com.app.dinamicacasal.viewmodel.ScoreViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //starts datastore and viewmodel

        val dataStoreManager = DataStoreManager(applicationContext)
        val viewModelFactory = ScoreViewModelFactory(dataStoreManager)
        val viewModel : ScoreViewModel by viewModels { viewModelFactory}

        setContent{
            DinamicaCasalTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    ScoreScreen(viewModel = viewModel)
                }
            }
        }
    }
}