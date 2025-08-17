package edu.unikom.suweorajamuapps.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import dagger.hilt.android.AndroidEntryPoint
import edu.unikom.suweorajamuapps.R
import android.widget.TextView

@AndroidEntryPoint
class InfoFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return TextView(requireContext()).apply {
            text = "Aplikasi Warung Suwe Ora Jamu \n" +
                    "Created By: Tetta Trisky  \n" +
                    "Email: tettatrisky2@gmail.com"

            setPadding(32, 32, 32, 32)
            textSize = 18f
        }
    }
}