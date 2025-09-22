package com.example.dailyquiz.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.dailyquiz.R
import com.example.dailyquiz.databinding.FragmentHistoryBinding
import com.example.dailyquiz.local_data.QuizDatabase
import com.example.dailyquiz.local_data.QuizHistoryEntity


class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    private lateinit var hystory_adapter : Hystory_adapter





    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val historyViewModel =
            ViewModelProvider(this).get(HistoryViewModel::class.java)

        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        val root: View = binding.root



        val dao = QuizDatabase.getDatabase(requireContext()).quizHistoryDao()
        val historyList: List<QuizHistoryEntity> = dao.getAllHistory()



        hystory_adapter = Hystory_adapter(requireContext(), historyList) { history, position ->

            val bundle = Bundle().apply {
                putInt("history_id", history.id)
            }
            findNavController().navigate(R.id.action_navigation_history_to_navigation_Quiz_Analysis, bundle)
        }
        binding.recyclerHystory.adapter = hystory_adapter


        binding.buttonNavigationHistoryStart.setOnClickListener{
            findNavController().navigate(R.id.action_navigation_history_to_navigation_start)
        }




        if (historyList.isNotEmpty()) {
            binding.recyclerHystory.visibility = View.VISIBLE
            binding.historyVision.visibility = View.GONE
        } else {
            binding.recyclerHystory.visibility = View.GONE
            binding.historyVision.visibility = View.VISIBLE
        }


        hystory_adapter.updateList(historyList)



        binding.buttonBackHystory.setOnClickListener{
            findNavController().navigate(R.id.action_navigation_history_to_navigation_start)


        }




        setUpOnBackPressed()


        return root
    }


    private fun setUpOnBackPressed() {
        requireActivity().onBackPressedDispatcher
            .addCallback(object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    if (isEnabled) {
                        requireActivity()
                            .finish()
                    }
                }
            })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}