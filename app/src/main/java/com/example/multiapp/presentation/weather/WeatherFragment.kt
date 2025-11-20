package com.example.multiapp.presentation.weather

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.example.multiapp.databinding.FragmentWeatherBinding
import org.koin.androidx.viewmodel.ext.android.viewModel

class WeatherFragment : Fragment() {

    private var _binding: FragmentWeatherBinding? = null
    private val binding get() = _binding!!

    private val viewModel: WeatherViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWeatherBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            binding.progressBar.isVisible = state is WeatherUiState.Loading
            binding.temperatureTextView.isVisible = state is WeatherUiState.Success
            binding.descriptionTextView.isVisible = state is WeatherUiState.Success
            binding.windspeedTextView.isVisible = state is WeatherUiState.Success

            when (state) {
                is WeatherUiState.Loading -> { /* Handled by isVisible */ }
                is WeatherUiState.Success -> {
                    binding.temperatureTextView.text = "${state.weatherData.temperature}°C"
                    binding.descriptionTextView.text = state.weatherData.description
                    binding.windspeedTextView.text = "Wind: ${state.weatherData.windspeed} km/h"
                }
                is WeatherUiState.Error -> {
                    binding.progressBar.isVisible = false
                    binding.temperatureTextView.isVisible = true
                    binding.descriptionTextView.isVisible = true
                    binding.windspeedTextView.isVisible = true
                    binding.descriptionTextView.text = "Failed to load weather"
                    Toast.makeText(requireContext(), "Error: ${state.message}", Toast.LENGTH_LONG).show()
                }
            }
        }

        binding.refreshButton.setOnClickListener {
            viewModel.loadWeather()
        }

        if (savedInstanceState == null) {
            viewModel.loadWeather()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}