package com.example.geminisimilarity.ui

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.geminisimilarity.databinding.ActivityMainBinding
import com.example.geminisimilarity.viewmodel.EmbeddingViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: EmbeddingViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // UI State observe karo
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->

                    binding.progressBar.visibility =
                        if (state.isLoading) View.VISIBLE else View.GONE

                    binding.resultCard.visibility =
                        if (state.score != null || state.error != null) View.VISIBLE else View.GONE

                    state.score?.let { score ->
                        binding.tvScore.text = "%.4f".format(score)
                        binding.tvLabel.text = state.label

                        // Score ke hisaab se color
                        val color = when {
                            score > 0.85 -> getColor(android.R.color.holo_green_dark)
                            score > 0.50 -> getColor(android.R.color.holo_orange_dark)
                            else         -> getColor(android.R.color.holo_red_dark)
                        }
                        binding.tvScore.setTextColor(color)
                        binding.tvLabel.setTextColor(color)
                    }

                    state.error?.let { err ->
                        binding.tvScore.text = "Error"
                        binding.tvLabel.text = err
                        binding.tvScore.setTextColor(getColor(android.R.color.holo_red_dark))
                    }
                }
            }
        }

        // Compare button
        binding.btnCompare.setOnClickListener {
            val t1 = binding.etText1.text.toString().trim()
            val t2 = binding.etText2.text.toString().trim()

            if (t1.isEmpty()) {
                binding.etText1.error = "Pehla text likhein"
                return@setOnClickListener
            }
            if (t2.isEmpty()) {
                binding.etText2.error = "Doosra text likhein"
                return@setOnClickListener
            }

            viewModel.compare(t1, t2)
        }
    }
}
