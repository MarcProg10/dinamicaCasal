package com.app.dinamicacasal.view


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.app.dinamicacasal.viewmodel.ScoreViewModel

@Composable
fun ScoreScreen(viewModel : ScoreViewModel){
    val state by viewModel.scoreState.collectAsState()

    // Main container

    Column(
        modifier = Modifier
            . fillMaxSize()
    ){
        // Team 1 column
        TeamRow(
            name = "EQUIP 5è-6è",
            score = state.team1Score,
            onIncrement = viewModel::incrementTeam1Score,
            onDecrement = viewModel::decrementTeam1Score,
            gradientColors = listOf(Color(0xFFD0E8F2), Color(0xFF90CAF9)) ,
            modifier = Modifier
                .weight(1f)
        )
        //Spacer(modifier = Modifier.width(24.dp))
        HorizontalDivider(
            thickness = 8.dp,
            color = Color.Black
        )
        // Team 2 column
        TeamRow(
            name = "EQUIP ESO",
            score = state.team2Score,
            onIncrement = viewModel::incrementTeam2Score,
            onDecrement = viewModel::decrementTeam2Score,
            gradientColors = listOf(Color(0xFFFFF3E0), Color(0xFFFF9800)), // Orange background
            modifier = Modifier
                .weight(1f)
        )
    }
}

@Composable
fun TeamRow(
    name : String,
    score : Int,
    onIncrement : () -> Unit,
    onDecrement : () -> Unit,
    gradientColors : List<Color>,
    modifier : Modifier = Modifier
){

    Box(
        modifier = modifier
            .background(
                brush = Brush.verticalGradient(
                    colors = gradientColors)
            )
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 50.sp,
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Puntuació",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 24.sp,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = score.toString(),
                    fontSize = 60.sp,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.displayLarge
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    //increase +1 button
                    Button(
                        onClick = onIncrement,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Green,
                            contentColor = Color.White
                        ),
                        border = BorderStroke(2.dp, Color.Black),
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                    ) {
                        Text(text = "+1", fontSize = 16.sp)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    //decrease -1 button
                    Button(
                        onClick = onDecrement,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Red,
                            contentColor = Color.White
                        ),
                        border = BorderStroke(2.dp, Color.Black),
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                    ) {
                        Text(text = "-1", fontSize = 16.sp)
                    }
                }
            }
        }
    }
}
