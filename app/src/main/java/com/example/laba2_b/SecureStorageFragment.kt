package com.example.laba2_b

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class SecureStorageFragment : Fragment() {

    private lateinit var etToken: EditText
    private lateinit var btnSave: Button
    private lateinit var btnRead: Button
    private lateinit var tvSavedEncrypted: TextView
    private lateinit var tvDecryptedValue: TextView

    private lateinit var encryptionManager: Encryption

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_secure, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etToken = view.findViewById(R.id.etToken)
        btnSave = view.findViewById(R.id.btnSave)
        btnRead = view.findViewById(R.id.btnRead)
        tvSavedEncrypted = view.findViewById(R.id.tvSavedEncrypted)
        tvDecryptedValue = view.findViewById(R.id.tvDecryptedValue)

        encryptionManager = Encryption(requireContext())

        setupButtons()
        loadEncryptedToken()
    }

    private fun setupButtons() {
        btnSave.setOnClickListener {
            val token = etToken.text.toString()
            if (token.isNotBlank()) {
                saveTokenSecurely(token)
                Toast.makeText(requireContext(), "Токен зашифрован и сохранён", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Введите токен", Toast.LENGTH_SHORT).show()
            }
        }

        btnRead.setOnClickListener {
            readTokenSecurely()
        }
    }

    private fun saveTokenSecurely(token: String) {
        val encryptedToken = encryptionManager.encrypt(token)
        if (encryptedToken != null) {
            encryptionManager.saveEncryptedToken(encryptedToken)
            tvSavedEncrypted.text = "Зашифрованный токен:\n$encryptedToken"
            etToken.text.clear()
        } else {
            Toast.makeText(requireContext(), "Ошибка шифрования", Toast.LENGTH_SHORT).show()
        }
    }

    private fun readTokenSecurely() {
        val encryptedToken = encryptionManager.getEncryptedToken()
        if (encryptedToken != null) {
            val decryptedToken = encryptionManager.decrypt(encryptedToken)
            if (decryptedToken != null) {
                tvDecryptedValue.text = "Расшифрованный токен: $decryptedToken"
            } else {
                tvDecryptedValue.text = "Ошибка расшифровки"
            }
        } else {
            tvDecryptedValue.text = "Зашифрованный токен не найден"
        }
    }

    private fun loadEncryptedToken() {
        val encryptedToken = encryptionManager.getEncryptedToken()
        if (encryptedToken != null) {
            tvSavedEncrypted.text = "Зашифрованный токен (base64):\n$encryptedToken"
        }
    }
}