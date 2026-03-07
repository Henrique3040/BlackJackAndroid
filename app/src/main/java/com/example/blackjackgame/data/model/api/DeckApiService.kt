package com.example.blackjackgame.data.model.api

import com.example.blackjackgame.data.model.Deck
import com.example.blackjackgame.data.model.DrawResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface DeckApiService {

    @GET("/api/deck/new/shuffle/")
    suspend fun newDeck(): Deck

    @GET("api/deck/{deck_id}/draw/")
    suspend fun drawCards(
        @Path("deck_id") deckId: String,
        @Query("count") count: Int
    ): DrawResponse
}