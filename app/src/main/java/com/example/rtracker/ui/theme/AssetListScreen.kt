package com.example.rtracker.ui.theme

class AssetListScreen {
}
package com.example.rtracker.ui
import com.example.rtracker.ui.theme.assetListViewModel

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle


@Composable
fun AssetListScreen(
    viewModel: AssetListViewModel
) {
    val assets by viewModel.assets.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.initialSync()
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Button(
            onClick = { viewModel.initialSync() },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Initial sync")
        }

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(assets) { asset ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = asset.identifier)
                        Text(text = asset.name)
                        asset.locationName?.let { Text(text = "Location: $it") }
                        asset.assetTypeName?.let { Text(text = "Type: $it") }
                        asset.conditionName?.let { Text(text = "Condition: $it") }
                    }
                }
            }
        }
    }
}