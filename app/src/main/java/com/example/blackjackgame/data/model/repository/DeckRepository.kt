package com.example.blackjackgame.data.model.repository

import com.example.blackjackgame.data.model.api.RetrofitClient

class DeckRepository {
    suspend fun createNewDeck() =
        RetrofitClient.api.newDeck()

    suspend fun getNewDeck() =
        RetrofitClient.api.newDeck()

    suspend fun drawCards(deckId: String, count: Int) =
        RetrofitClient.api.drawCards(deckId, count)
}