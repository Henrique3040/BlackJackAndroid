package com.example.blackjackgame.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Card(
    @SerialName("png")
    val png: String,
    @SerialName("svg")
    val svg: String,
    @SerialName("image")
    val image: String
)