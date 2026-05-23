package com.example.feedstream

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.feedstream.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                RssApp()
            }
        }
    }
}

@Composable
fun RssApp(viewModel: MainViewModel = viewModel()) {
    val apiKey by viewModel.apiKey

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        if (apiKey == null) {
            LoginScreen(viewModel)
        } else {
            DashboardScreen(viewModel)
        }
    }
}

@Composable
fun LoginScreen(viewModel: MainViewModel) {
    var name by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Create User", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Enter your name") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { viewModel.registerUser(name) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Register")
        }

        val error by viewModel.error
        error?.let { Text("Error: $it", color = MaterialTheme.colorScheme.error) }
    }
}

@Composable
fun DashboardScreen(viewModel: MainViewModel) {
    val posts by viewModel.posts
    val feeds by viewModel.feeds

    Column {
        Text("Available Feeds (Click to follow)", modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge)
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(feeds) { feed ->
                Card(modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .clickable { viewModel.followFeed(feed.id) }) {
                    Text(feed.name, modifier = Modifier.padding(16.dp))
                }
            }
        }

        Text("Your Feed Posts", modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge)
        LazyColumn(modifier = Modifier.weight(2f)) {
            items(posts) { post ->
                Card(modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(post.title, style = MaterialTheme.typography.titleMedium)
                        post.description?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
                    }
                }
            }
        }
    }
}