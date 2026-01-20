package com.example.sendingdatabetweenfragments2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels

class SecondFragment : Fragment() {

    private val viewModel: SecondViewModel by viewModels()
    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_second, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val textView = view.findViewById<TextView>(R.id.textview_received_data)

        sharedViewModel.data.observe(viewLifecycleOwner) { data ->
            viewModel.updateData(data)
        }

        viewModel.receivedData.observe(viewLifecycleOwner) { data ->
            textView.text = data
        }
    }
}