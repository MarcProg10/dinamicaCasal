package com.app.dinamicacasal.data

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("score_preferences")

class DataStoreManager(private val context : Context) {

    companion object {
        val TEAM1_SCORE = intPreferencesKey("team1_score")
        val TEAM2_SCORE = intPreferencesKey("team2_score")
    }

    //read functions
    val team1Score : Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[TEAM1_SCORE] ?: 0
    }

    val team2Score : Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[TEAM2_SCORE] ?: 0
    }

    //wright functions

    suspend fun saveTeam1Score(score : Int){
        context.dataStore.edit { preferences ->
            preferences[TEAM1_SCORE] = score
        }
    }

    suspend fun saveTeam2Score(score : Int){
        context.dataStore.edit { preferences ->
            preferences[TEAM2_SCORE] = score
        }
    }
}