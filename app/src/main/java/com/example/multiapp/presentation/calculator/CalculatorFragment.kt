package com.example.multiapp.presentation.calculator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.multiapp.databinding.FragmentCalculatorBinding
import org.koin.androidx.viewmodel.ext.android.viewModel

class CalculatorFragment : Fragment() {

    private var _binding: FragmentCalculatorBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CalculatorViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.display.observe(viewLifecycleOwner) {
            binding.displayTextView.text = it
        }

        val buttons = mapOf(
            binding.button0 to '0',
            binding.button1 to '1',
            binding.button2 to '2',
            binding.button3 to '3',
            binding.button4 to '4',
            binding.button5 to '5',
            binding.button6 to '6',
            binding.button7 to '7',
            binding.button8 to '8',
            binding.button9 to '9',
            binding.buttonAdd to '+',
            binding.buttonSubtract to '-',
            binding.buttonMultiply to '*',
            binding.buttonDivide to '/'
        )

        buttons.forEach { (button, char) ->
            button.setOnClickListener { viewModel.onButtonClicked(char) }
        }

        binding.buttonClear.setOnClickListener {
            viewModel.onClearClicked()
        }

        binding.buttonEquals.setOnClickListener {
            viewModel.onEqualsClicked()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}