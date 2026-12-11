package com.example.rickandmortylab

class CharacterRepository(private val api: CharacterApi) {
    suspend fun getCharacters(page: Int): CharacterResponse {
        return api.getCharacters(page)
    }
}