package com.obie.weeksevenandeight0706012410007soal2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.obie.weeksevenandeight0706012410007soal2.ui.route.AppRoute
import com.obie.weeksevenandeight0706012410007soal2.ui.theme.WeekSevenAndEight0706012410007Soal2Theme
import com.obie.weeksevenandeight0706012410007soal2.ui.view.MainMenu

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeekSevenAndEight0706012410007Soal2Theme {
                AppRoute()
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    WeekSevenAndEight0706012410007Soal2Theme {
        Greeting("Android")
    }
}