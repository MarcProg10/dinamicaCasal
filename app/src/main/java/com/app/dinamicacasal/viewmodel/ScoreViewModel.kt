package com.app.dinamicacasal.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.dinamicacasal.data.DataStoreManager
import com.app.dinamicacasal.model.ScoreModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ScoreViewModel(private val dataStore : DataStoreManager) : ViewModel() {

    private val _scoreState = MutableStateFlow(ScoreModel())
    val scoreState : StateFlow<ScoreModel> = _scoreState.asStateFlow()

    init {
        // Carrega inicial de dades des de DataStore
        viewModelScope.launch {
            combine(
                dataStore.team1Score,
                dataStore.team2Score,
            ) { team1Score, team2Score ->
                ScoreModel(
                    team1Score = team1Score,
                    team2Score = team2Score
                )
            }.collect {
                _scoreState.value = it
            }
        }
    }

    fun incrementTeam1Score(){
        _scoreState.update { currentScoreModel ->
            currentScoreModel.copy(team1Score = currentScoreModel.team1Score +1)
        }
        saveScores()
    }

    fun incrementTeam2Score(){
        _scoreState.update{ currentScoreModel ->
            currentScoreModel.copy(team2Score = currentScoreModel.team2Score +1)
        }
        saveScores()
    }

    fun decrementTeam1Score(){
        _scoreState.update{ currentScoreModel ->
            currentScoreModel.copy(team1Score = currentScoreModel.team1Score -1)
        }
        saveScores()
    }

    fun decrementTeam2Score(){
        _scoreState.update{ currentScoreModel ->
            currentScoreModel.copy(team2Score = currentScoreModel.team2Score -1)
        }
        saveScores()
    }

    fun resetScores(){
        _scoreState.update{ currentScoreModel ->
            currentScoreModel.copy(team1Score = 0, team2Score = 0)
        }
    }

    private fun updateScore(
        team1Score : Int = _scoreState.value.team1Score,
        team2Score : Int = _scoreState.value.team2Score
    ){
        _scoreState.value = ScoreModel(team1Score,team2Score)
    }

    private fun saveScores(){
        viewModelScope.launch {
            dataStore.saveTeam1Score(_scoreState.value.team1Score)
            dataStore.saveTeam2Score(_scoreState.value.team2Score)
        }
    }
}