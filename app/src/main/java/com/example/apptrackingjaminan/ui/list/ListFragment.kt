package com.example.apptrackingjaminan.ui.list

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.ArrayAdapter
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apptrackingjaminan.data.jaminan.Jaminan
import com.example.apptrackingjaminan.data.jaminan.JaminanRepo
import com.example.apptrackingjaminan.data.adapter.jaminanAdapter
import com.example.apptrackingjaminan.databinding.FragmentListBinding
import com.example.apptrackingjaminan.ui.detail.DetailActivity

class ListFragment : Fragment() {

    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    private var allData = JaminanRepo.getAll().toMutableList()
    private var filteredData = allData.toList()

    private lateinit var adapter: jaminanAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupDropdown()
        setupSearchBar()
        setupSearch()
    }

    private fun setupRecyclerView() {
        adapter = jaminanAdapter(filteredData) { selectedJaminan ->
            val intent = Intent(requireContext(), DetailActivity::class.java)
            intent.putExtra("jaminan", selectedJaminan)
            startActivity(intent)
        }
        binding.rvDataNasabah.layoutManager = LinearLayoutManager(requireContext())
        binding.rvDataNasabah.adapter = adapter
    }

    private fun setupDropdown() {
        val statusList = listOf("Semua", "Aktif", "Akan Jatuh Tempo", "Jatuh Tempo", "Selesai")
        val dropdownAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            statusList
        )
        binding.autoCompleteTextView.setAdapter(dropdownAdapter)

        binding.autoCompleteTextView.setOnItemClickListener { _, _, _, _ ->
            applyFilter()
        }
    }

    private fun setupSearchBar() {
        binding.searchView.setupWithSearchBar(binding.searchBar)
        binding.searchBar.setOnClickListener {
            binding.searchView.show()
            binding.searchView.visibility = View.VISIBLE
        }
    }

    private fun setupSearch() {
        binding.searchView.editText.addTextChangedListener {
            applyFilter()
        }

        binding.searchView.editText.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                applyFilter()
                binding.searchView.clearFocus()
                val imm = requireContext().getSystemService(InputMethodManager::class.java)
                imm?.hideSoftInputFromWindow(binding.searchView.windowToken, 0)
                true
            } else {
                false
            }
        }
    }

    private fun applyFilter() {
        val query = binding.searchView.text.toString().trim()
        val selectedStatus = binding.autoCompleteTextView.text.toString()

        filteredData = JaminanRepo.getAll().filter {
            val matchName = it.userNasabah.contains(query, ignoreCase = true)
            val matchStatus = selectedStatus == "Semua" || selectedStatus.isBlank() ||
                    it.status.equals(selectedStatus, ignoreCase = true)
            matchName && matchStatus
        }

        adapter.updateData(filteredData)
    }

    override fun onResume() {
        super.onResume()
        allData = JaminanRepo.getAll().toMutableList()
        applyFilter()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
