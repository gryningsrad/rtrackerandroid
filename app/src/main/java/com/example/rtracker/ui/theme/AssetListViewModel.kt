package com.example.rtracker.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.rtracker.data.AssetSnapshotRepository
import com.example.rtracker.data.toUiModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AssetListViewModel(
    private val repository: AssetSnapshotRepository
) : ViewModel() {

    val assets: StateFlow<List<AssetUiModel>> =
        repository.observeAll()
            .map { rows -> rows.map { it.toUiModel() } }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

    fun initialSync() {
        viewModelScope.launch {
            repository.runInitialSync(deviceId = "device-001")
        }
    }
}

class AssetListViewModelFactory(
    private val repository: AssetSnapshotRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return AssetListViewModel(repository) as T
    }
}