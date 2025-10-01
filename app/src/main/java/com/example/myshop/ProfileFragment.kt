package com.example.myshop

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResultListener
import androidx.navigation.fragment.findNavController
import com.example.myshop.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Tampilkan data identitas awal (hardcoded untuk contoh ini)
        // Di aplikasi nyata, data ini bisa datang dari database atau API
        displayInitialData()

        // 2. Setup listener untuk tombol edit
        binding.btnEdit.setOnClickListener {
            // Ambil provinsi yang sedang ditampilkan di TextView
            val currentProvince = binding.tvProvince.text.toString()

            // Kirim data provinsi saat ini ke EditProfileFragment menggunakan action
            val action = ProfileFragmentDirections.actionProfileFragmentToAddressFragment(currentProvince)
            findNavController().navigate(action)
        }

        // 3. Siapkan listener untuk menerima hasil dari EditProfileFragment
        findNavController().currentBackStackEntry
            ?.savedStateHandle
            ?.getLiveData<String>("address") // Kunci "address" harus sama
            ?.observe(viewLifecycleOwner) { newProvince ->
                // Perbarui tampilan dengan provinsi baru
                binding.tvProvince.text = newProvince
            }
    }

    private fun displayInitialData() {
        binding.tvName.text = "Javian Oktaviansyah"
        binding.tvNim.text = "24/541440/SV/24906"
        binding.tvProvince.text = "Madrid" // Data awal
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}