package com.example.laba2_b

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import java.io.File

class InsecureStorageFragment : Fragment() {

    private lateinit var etToken: EditText
    private lateinit var btnSave: Button
    private lateinit var btnRead: Button
    private lateinit var tvSavedValue: TextView
    private lateinit var tvReadValue: TextView

    private lateinit var sharedPrefs: SharedPreferences

    companion object {
        private const val PREFS_NAME = "insecure_prefs"
        private const val TOKEN_KEY = "auth_token"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_insecure, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etToken = view.findViewById(R.id.etToken)
        btnSave = view.findViewById(R.id.btnSave)
        btnRead = view.findViewById(R.id.btnRead)
        tvSavedValue = view.findViewById(R.id.tvSavedValue)
        tvReadValue = view.findViewById(R.id.tvReadValue)

        sharedPrefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        setupButtons()
        loadSavedToken()
    }

    private fun setupButtons() {
        btnSave.setOnClickListener {
            val token = etToken.text.toString()
            if (token.isNotBlank()) {
                saveToken(token)
                Toast.makeText(requireContext(), "Токен сохранён (plaintext)", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Введите токен", Toast.LENGTH_SHORT).show()
            }
        }

        btnRead.setOnClickListener {
            readToken()
        }
    }

    private fun saveToken(token: String) {
        sharedPrefs.edit().putString(TOKEN_KEY, token).apply()
        tvSavedValue.text = "Сохранённый токен: $token"
        etToken.text.clear()
    }

    private fun readToken() {
        val token = sharedPrefs.getString(TOKEN_KEY, null)
        if (!token.isNullOrEmpty()) {
            tvReadValue.text = "Прочитанный токен: $token"
        } else {
            tvReadValue.text = "Токен не найден"
        }
    }

    private fun loadSavedToken() {
        val token = sharedPrefs.getString(TOKEN_KEY, null)
        if (!token.isNullOrEmpty()) {
            tvSavedValue.text = "Сохранённый токен: $token"
        }
    }
}