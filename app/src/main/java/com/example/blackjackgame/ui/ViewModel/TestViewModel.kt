package com.example.blackjackgame.ui.ViewModel

import android.util.Log
import androidx.lifecycle.*
import com.example.blackjackgame.data.model.repository.DeckRepository
import kotlinx.coroutines.launch
import kotlin.collections.get

class TestViewModel : ViewModel() {

    private val repository = DeckRepository()
    private var deckId: String? = null

    private val _cardImage = MutableLiveData<String>()
    val cardImage: LiveData<String> = _cardImage

    fun createDeck() {
        viewModelScope.launch {
            try {
                val deck = repository.createNewDeck()
                Log.d("BLACKJACK", "Deck ID: ${deck.deckId}")
                deckId = deck.deckId
            } catch (e: Exception) {
                // handle error
            }
        }
    }

    fun drawTestCard() {
        viewModelScope.launch {
            val id = deckId ?: return@launch  // <- stops if deckId is null
            val draw = repository.drawCards(id, 1)
            Log.d("BLACKJACK", "Card URL: ${draw.cards.first().image}")

            _cardImage.value = draw.cards.first().image
        }
    }
}