package com.example.taskmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taskmanager.ui.theme.TaskManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
                Surface(
                    modifier = Modifier,
                    color = MaterialTheme.colorScheme.background
                ) {

                }
        }
    }
}

@Composable
fun GreetingText(firstText: String, secondText: String) {
    Column(
        modifier = Modifier
            .paddingFromBaseline(600.dp)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = firstText,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .paddingFromBaseline(24.dp, 8.dp)
        )
        Text(
            text = secondText,
            fontSize = 24.sp
        )
    }
}

@Composable
fun IconImage(firstText: String, secondText: String) {
    val image = painterResource(R.drawable.ic_task_completed)
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = image,
            contentDescription = null,
            alignment = Alignment.Center,
        )
    }
    GreetingText(
        firstText = firstText,
        secondText = secondText
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TaskManagerTheme {
        IconImage(
            firstText = "All tasks completed",
            secondText = "Nice work!"
        )
    }
}