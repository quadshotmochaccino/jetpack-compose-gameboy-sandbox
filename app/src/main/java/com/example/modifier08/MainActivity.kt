package com.example.modifier08

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.modifier08.ui.theme.Modifier08Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Modifier08Theme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.White)
                {
                    GameManager()
                }
            }
        }
    }
}

//1. GameManager() - holds all of the game data
@Composable
fun GameManager(){
    var xPos by remember {mutableStateOf(0.dp)}
    var yPos by remember {mutableStateOf(0.dp)}
    var boxSize by remember {mutableStateOf(50.dp)}
    val animatedX by animateDpAsState(xPos)
    val animatedY by animateDpAsState(yPos)
    val animatedBox by animateDpAsState(boxSize)

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(all = 32.dp)
        .background(Color.LightGray)
    ) {
        GameBoyScreen(modifier = Modifier.padding(all = 24.dp).weight(0.45f),
            { BoxThatMoves(animatedX, animatedY,animatedBox) })
        Row(modifier = Modifier
            .padding(all = 24.dp)
            .fillMaxWidth()
            .weight(0.55f)
            .background(Color.Gray))
        {
            Column(modifier = Modifier
                .fillMaxSize()
                .weight(1f), Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally) {
                GameBoyButton("U") { yPos -= 30.dp }
                Row(){
                    GameBoyButton("L") { xPos -= 30.dp }
                    Box(modifier = Modifier.size(40.dp))
                    GameBoyButton("R") { xPos += 30.dp }
                }
                GameBoyButton("D") { yPos += 30.dp }

            }
            Row(modifier = Modifier
                .fillMaxSize()
                .weight(1f), verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(40.dp))
                GameBoyButton("A") { boxSize += 10.dp }
                Box(modifier = Modifier.size(16.dp))
                GameBoyButton("B") { boxSize -= 10.dp }
            }

        }
    }
}


//2. GameBoyScreen - holds and shows the moving object
@Composable
fun GameBoyScreen(modifier: Modifier = Modifier, content: @Composable () -> Unit){
    Box(modifier = modifier
        .background(Color(0xff517526))
        .fillMaxSize(), contentAlignment = Alignment.Center)
    {
        content()
    }
}
//3. Box That Moves
@Composable
fun BoxThatMoves(x: Dp, y: Dp, size: Dp){
    Box(modifier = Modifier
        .size(size)
        .offset(x = x, y = y)
        .background(Color.Red))
}


@Composable
fun GameBoyButton(text: String, onClick:() -> Unit ){
    Box(modifier = Modifier
        .size(40.dp)
        .clip(RoundedCornerShape(24.dp))
        .background(Color.DarkGray)
        .clickable { onClick() }, Alignment.Center)
    {
        Text(text, fontWeight = FontWeight.Bold, color = Color.White)
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Modifier08Theme {
        GameManager()
    }
}