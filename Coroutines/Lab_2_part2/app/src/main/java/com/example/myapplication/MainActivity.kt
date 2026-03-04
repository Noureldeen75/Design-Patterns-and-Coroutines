package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel = ViewModelProvider(this)[MainViewModel::class.java]
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(viewModel: MainViewModel, modifier: Modifier = Modifier) {
    val stateValue by viewModel.stateFlowDemo.collectAsState()
    var sharedFlowMessage by remember { mutableStateOf("") }
    var searchQuery by remember { mutableStateOf("") }
    val searchResults by viewModel.searchResults.collectAsState(initial = emptyList())

    LaunchedEffect(Unit) {
        viewModel.sharedFlowDemo.collect { message ->
            sharedFlowMessage = message
        }
    }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "StateFlow Value: $stateValue")
        Button(onClick = { viewModel.incrementState() }, modifier = Modifier.padding(top = 8.dp)) {
            Text("Increment StateFlow")
        }

        Text(text = "SharedFlow Message: $sharedFlowMessage", modifier = Modifier.padding(top = 16.dp))
        Button(onClick = { viewModel.triggerSharedFlow() }, modifier = Modifier.padding(top = 8.dp)) {
            Text("Trigger SharedFlow")
        }

        TextField(
            value = searchQuery,
            onValueChange = { 
                searchQuery = it
                viewModel.searchNames(it)
            },
            label = { Text("Search by letter") },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        )

        LazyColumn(modifier = Modifier.padding(top = 8.dp)) {
            items(searchResults) { name ->
                Text(text = name, modifier = Modifier.padding(vertical = 4.dp))
            }
        }
    }
}