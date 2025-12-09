package com.example.composeflowstatefloweksample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.composeflowstatefloweksample.model.CounterViewModel
import com.example.composeflowstatefloweksample.ui.theme.ComposeFlowStateFlowEksampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeFlowStateFlowEksampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   CounterScreenState(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun CounterScreenState(
    modifier: Modifier = Modifier,
    counterViewModel: CounterViewModel = viewModel(),
) {
    Column(
        modifier = modifier

            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Text(text = "Counter: ${counterViewModel.counterState}")

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ){
            Button(
                onClick = { counterViewModel.incrementCounter() }) {
                Text("Increment")
            }
            Button(
                onClick = { counterViewModel.decrementCounter() }) {
                Text("Decrement")
            }
            Button(
                onClick = { counterViewModel.resetCounter() }) {
                Text("Reset")
            }
        }
    }
}