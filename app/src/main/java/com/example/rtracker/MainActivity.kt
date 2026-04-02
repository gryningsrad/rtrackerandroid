package com.example.rtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.rtracker.features.assets.presentation.AssetViewModel
import com.example.rtracker.ui.theme.RTrackerTheme
import com.example.rtracker.domain.model.Asset

class MainActivity : ComponentActivity() {
    private val viewModel: AssetViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RTrackerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val errorMessage = viewModel.errorMessage

                    when {
                        viewModel.isLoading -> {
                            LoadingScreen(modifier = Modifier.padding(innerPadding))
                        }

                        errorMessage != null -> {
                            ErrorScreen(
                                message = errorMessage,
                                modifier = Modifier.padding(innerPadding)
                            )
                        }

                        else -> {
                            AssetList(
                                assets = viewModel.assets,
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorScreen(message: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Error: $message",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun AssetList(assets: List<Asset>, modifier: Modifier = Modifier) {
    if (assets.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("No assets found")
        }
        return
    }

    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(
            items = assets,
            key = { asset -> asset.id }
        ) { asset ->
            AssetItem(asset = asset)
        }
    }
}

@Composable
fun AssetItem(asset: Asset) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = asset.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "ID: ${asset.identifier}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}