package com.luka.punktecounter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.excludeFromSystemGesture
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CheckboxDefaults.colors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luka.punktecounter.ui.theme.PunkteCounterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PunkteCounterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {

    var playerOne by remember { mutableStateOf(0) }
    var playerTwo by remember { mutableStateOf(0) }
    var currentScreen by remember { mutableStateOf(0) }
    var isGreen by remember { mutableStateOf(true) }
    val buttonColor = if (isGreen) Color.Gray else Color.Green
    var multiplierIsOn by remember { mutableStateOf(false) }
    var pointMultiplier by remember { mutableStateOf(1) }

    var leadingPlayer  = if (playerOne > playerTwo){
        "Spieler 1 führrt!"

    }else if (playerOne == playerTwo){
         "Es ist gleichstand"

    }else {
         "Spieler 2 führt!"
    }

    when (currentScreen){

        0 -> {
            Column(
                modifier = modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Punkte Zähler",
                    fontSize = 30.sp,
                    modifier = Modifier
                )

                Spacer(modifier = Modifier.height(100.dp))

                Row() {
                    Text(
                        text = "Spieler 1",
                        fontSize = 30.sp
                    )

                    Spacer(modifier = Modifier.width(50.dp))

                    Text(
                        text = "Spieler 2",
                        fontSize = 30.sp
                    )
                }

                Spacer(modifier = Modifier.height(50.dp))

                Row() {
                    Button(
                        onClick = {
                            playerOne = playerOne + pointMultiplier

                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                        modifier = Modifier
                            .width(155.dp)
                            .height(90.dp)

                    ) {
                        Text(
                            text = "Klick!",
                            fontSize = 25.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(50.dp))

                    Button(
                        onClick = {
                            playerTwo = playerTwo + pointMultiplier

                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Blue),
                        modifier = Modifier
                            .width(155.dp)
                            .height(90.dp)

                    ) {
                        Text(
                            text = "Klick!",
                            fontSize = 25.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))

                Row() {
                    Button(
                        onClick = {
                            if(playerTwo >= 1){
                                playerTwo = playerTwo - pointMultiplier
                            }

                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red ),
                        modifier = Modifier
                            .width(155.dp)
                            .height(90.dp)

                    ) {
                        Text(
                            text = "Manipulieren",
                            fontSize = 17.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(50.dp))

                    Button(
                        onClick = {
                            if (playerOne >= 1){
                                playerOne = playerOne - pointMultiplier
                            }

                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Blue),
                        modifier = Modifier
                            .width(155.dp)
                            .height(90.dp)

                    ) {
                        Text(
                            text = "Manipulieren",
                            fontSize = 17.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(50.dp))

                Row() {
                    Text(
                        text = "Punkte: $playerOne",
                        fontSize = 25.sp
                    )

                    Spacer(modifier = Modifier.width(60.dp))

                    Text(
                        text = "Punkte: $playerTwo",
                        fontSize = 25.sp
                    )
                }
                Spacer(modifier = Modifier.height(50.dp))
                Text(
                    text = "$leadingPlayer",
                    fontSize = 30.sp
                )

                Spacer(modifier = Modifier.height(50.dp))

                Button(
                    onClick = {
                        playerOne = 0
                        playerTwo = 0
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                    modifier = Modifier
                        .width(150.dp)
                        .height(90.dp)
                ) {
                    Text(
                        text = "Reset",
                        fontSize = 30.sp
                    )
                }

                Spacer(modifier = Modifier.height(30.dp))

                Button(
                    onClick = {
                        currentScreen = 1
                    },
                    modifier = Modifier
                        .width(130.dp)
                        .height(60.dp)

                ) {
                    Text(
                        text = "Settings",
                        fontSize = 20.sp
                    )
                }

            }
        }

        1 ->{
            Column(
                modifier = modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Settings",
                    fontSize = 40.sp
                )
                Spacer(modifier = Modifier.height(50.dp))

                Text(
                    text = "Amount of points per Click",
                    fontSize = 20.sp
                )
                Spacer(modifier = Modifier.height(50.dp))

                Button(
                    onClick = {
                        multiplierIsOn = !multiplierIsOn

                        if (multiplierIsOn){
                            pointMultiplier = 2
                            isGreen = false

                        }else{
                            pointMultiplier = 1
                            isGreen = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                    modifier = Modifier
                        .width(130.dp)
                        .height(60.dp)

                ) {
                    Text(
                        text = "2X",
                        fontSize = 30.sp
                    )
                }
                Spacer(modifier = Modifier.height(50.dp))
                Button(
                    onClick = {
                        currentScreen = 0
                    },
                    modifier = Modifier
                        .width(130.dp)
                        .height(60.dp)

                ) {
                    Text(
                        text = "Back",

                    )
                }

            }


        }
    }

}