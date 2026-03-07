package com.example.blackjackgame.ui.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.blackjackgame.data.model.Card
import com.example.blackjackgame.data.model.repository.DeckRepository
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {
    private val repository = DeckRepository()

    private val _playerCards = MutableLiveData<List<Card>>()
    val playerCards: LiveData<List<Card>> = _playerCards

    fun drawCard(deckId: String) {
        viewModelScope.launch {
            val response = repository.drawCards(deckId, 6)
            _playerCards.value = response.cards
        }
    }
}