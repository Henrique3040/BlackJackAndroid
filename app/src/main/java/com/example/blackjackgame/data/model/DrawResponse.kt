package com.example.blackjackgame.data.model

import kotlinx.serialization.Serializable

@Serializable
data class DrawResponse (
    val success: Boolean,
    val cards: List<Card>,
    val remaining: Int
)