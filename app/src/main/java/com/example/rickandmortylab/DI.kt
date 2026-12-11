package com.example.rickandmortylab

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

object AppContainer {
    val repository: CharacterRepository by lazy {
        CharacterRepository(RetrofitClient.api)
    }
}

object AppViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(CharacterListViewModel::class.java) -> {
                CharacterListViewModel(AppContainer.repository) as T
            }
            modelClass.isAssignableFrom(CharacterDetailViewModel::class.java) -> {
                CharacterDetailViewModel(AppContainer.repository) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}