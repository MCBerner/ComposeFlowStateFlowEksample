package com.example.composeflowstatefloweksample

import android.R.attr.value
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
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.composeflowstatefloweksample.model.CounterFlowViewModel
import com.example.composeflowstatefloweksample.model.CounterStateViewModel
import com.example.composeflowstatefloweksample.ui.theme.ComposeFlowStateFlowEksampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeFlowStateFlowEksampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize(),
                    ) {
                        CounterScreenState(modifier = Modifier.weight(1f))
                        CounterScreenFlow(modifier = Modifier.weight(1f))
                    }

                }
            }
        }
    }
}

@Composable
fun CounterScreenState(
    modifier: Modifier = Modifier,
    stateCounterViewModel: CounterStateViewModel = viewModel(),
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Text(text = "CounterState: ${stateCounterViewModel.counterState}")

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ){
            Button(
                onClick = { stateCounterViewModel.incrementCounter() }) {
                Text("Increment")
            }
            Button(
                onClick = { stateCounterViewModel.decrementCounter() }) {
                Text("Decrement")
            }
            Button(
                onClick = { stateCounterViewModel.resetCounter() }) {
                Text("Reset")
            }
        }
    }
}

@Composable
fun CounterScreenFlow(
    modifier: Modifier = Modifier,
    flowViewModel: CounterFlowViewModel = viewModel()
){
    var counter by remember { mutableStateOf(0) }
    var status by remember {mutableStateOf("venter...")}
    var flowKey by remember {mutableStateOf(0)}

    LaunchedEffect(flowKey) {
        flowViewModel.startCounter(1).collect { value ->
            counter = value
        }
    }
    LaunchedEffect(Unit) {
        flowViewModel.triggerCustomFlow().collect { newStatus ->
            status = newStatus
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Flow counter: $counter",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Status: $status",
            fontSize = 16.sp
        )
        Button(onClick = {
            flowKey++
            counter = 0
        }) {
            Text("Restart Flow")
        }
    }
}