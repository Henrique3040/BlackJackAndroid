package com.example.blackjackgame

import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import com.example.blackjackgame.databinding.ActivityMainBinding
import com.example.blackjackgame.ui.ViewModel.TestViewModel
import com.bumptech.glide.Glide


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: TestViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonCreateDeck.setOnClickListener{
            viewModel.createDeck()
        }

        binding.buttonTestApi.setOnClickListener {

            viewModel.drawTestCard()
        }



        viewModel.cardImage.observe(this) { url ->

            Glide.with(this)
                .load(url)
                .into(binding.cardImage)
        }
    }
}