package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.loginButton.setOnClickListener {
            val name = binding.nameEditText.text.toString().ifBlank { "User" }
            
            // Save name to SharedPreferences
            val sharedPrefs = requireContext().getSharedPreferences("HabitAppPrefs", android.content.Context.MODE_PRIVATE)
            sharedPrefs.edit().putString("user_name", name).apply()

            findNavController().navigate(R.id.action_LoginFragment_to_FirstFragment)
        }

        binding.forgotPassword.setOnClickListener {
            findNavController().navigate(R.id.action_LoginFragment_to_ResetPasswordFragment)
        }

        binding.toSignupButton.setOnClickListener {
            findNavController().navigate(R.id.action_LoginFragment_to_SignupFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
