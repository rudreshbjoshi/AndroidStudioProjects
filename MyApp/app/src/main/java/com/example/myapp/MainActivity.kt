package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapp.ui.theme.MyAppTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   // Greeting(
                   //     name = "Android",
                   //     modifier = Modifier.padding(innerPadding)
                   // )
                    ClockScreen()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "+++ Hello Rudresh : Your $name! app is here",
        modifier = modifier
    )
}
@Composable
fun ClockScreen() {

    var currentTime by remember {
        mutableStateOf("")
    }

    LaunchedEffect(Unit) {
        while (true) {
            currentTime = java.text.SimpleDateFormat(
                //"HH:mm:ss", It is 24 hour format : 22:49:48
                "hh:mm:ss ", // It is 12 hour format : 22:49:48
                java.util.Locale.getDefault()
            ).format(java.util.Date())

            kotlinx.coroutines.delay(1000)
        }
    }

    androidx.compose.foundation.layout.Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = currentTime,
            //fontSize = 64.sp
            // Increase font size
            fontSize = 170.sp,
           // fontWeight = FontWeight.Bold
            fontWeight = FontWeight.ExtraBold
        )
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyAppTheme {
        //Greeting("Android")
        ClockScreen()
    }
}