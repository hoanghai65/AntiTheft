package com.example.antitheftdemo.screen.stop

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import com.example.antitheftdemo.R

@Composable
fun StopScreen(
    modifier: Modifier = Modifier
) {
    StopContent(modifier = modifier)
}

@Composable
fun StopContent(modifier: Modifier) {
    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(R.drawable.stop),
                contentDescription = "Stop Screen",
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = "Tap to stop",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

    }
}

