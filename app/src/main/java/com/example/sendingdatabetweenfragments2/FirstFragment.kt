package com.example.sendingdatabetweenfragments2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import com.google.android.material.textfield.TextInputLayout

class FirstFragment : Fragment() {

    private val viewModel: FirstViewModel by viewModels()
    private val sharedViewModel: SharedViewModel by activityViewModels()
    private lateinit var textInputLayout: TextInputLayout

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_first, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        textInputLayout = view.findViewById(R.id.text_input_layout)
        val openSecondFragmentButton = view.findViewById<Button>(R.id.button_open_second_fragment)

        openSecondFragmentButton.setOnClickListener {
            val inputText = textInputLayout.editText?.text.toString()

            if (viewModel.validateInput(inputText)) {
                sharedViewModel.sendData(inputText)

                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, SecondFragment())
                    .addToBackStack(null)
                    .commit()
            }
        }

        viewModel.validationState.observe(viewLifecycleOwner) { state ->
            when (state) {
                FirstViewModel.ValidationState.EMPTY -> {
                    textInputLayout.error = "Input cannot be empty"
                }

                FirstViewModel.ValidationState.VALID -> {
                    textInputLayout.error = null
                }

                null -> {
                    textInputLayout.error = null
                }
            }
        }
    }
}