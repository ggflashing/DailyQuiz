package com.example.dailyquiz.ui.notifications

import android.os.Bundle
import android.provider.Settings.Global
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.dailyquiz.R
import com.example.dailyquiz.databinding.FragmentQuizAnalysisBinding
import com.example.dailyquiz.local_data.QuizDatabase
import com.example.dailyquiz.local_data.QuizHistoryEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class Quiz_analysis_Fragment : Fragment() {

    private var _binding: FragmentQuizAnalysisBinding? = null
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        val quizanalysisViewModel =
            ViewModelProvider(this).get(Quiz_analysis_ViewModel::class.java)

        _binding = FragmentQuizAnalysisBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val historyId = arguments?.getInt("history_id") ?: 0
        val dao = QuizDatabase.getDatabase(requireContext()).quizHistoryDao()

        lifecycleScope.launch(Dispatchers.IO) {
            val history = dao.getHistoryById(historyId)
            history?.let { h ->
                withContext(Dispatchers.Main) {
                    binding.recyclerAnalysis.adapter = QuizAdapter(requireContext(), h.questions)


                    val correctCount = h.totalQuestions


                    val stars = listOf(
                        binding.starResult1,
                        binding.starResult2,
                        binding.starResult3,
                        binding.starResult4,
                        binding.starResult5
                    )

                    stars.forEachIndexed { index, star ->
                        if (index < correctCount) {
                            star.setBackgroundResource(R.drawable.star_yellow)
                        } else {
                            star.setBackgroundResource(R.drawable.star_grey)
                        }
                    }

                    val headingResId = when (correctCount) {
                        5 -> R.string.Heading_5
                        4 -> R.string.Heading_4
                        3 -> R.string.Heading_3
                        2 -> R.string.Heading_2
                        1 -> R.string.Heading_1
                        else -> R.string.Heading_0
                    }
                    binding.HeadingResult.text = getString(headingResId)


                    val subtitleResId = when (correctCount) {
                        5 -> R.string.Subtitle_5
                        4 -> R.string.Subtitle_4
                        3 -> R.string.Subtitle_3
                        2 -> R.string.Subtitle_2
                        1 -> R.string.Subtitle_1
                        else -> R.string.Subtitle_0
                    }
                    binding.SubTitleResult.text = getString(subtitleResId)

                    binding.resultRateVictory.text = "$correctCount"

                    binding.buttonBackAnalysis.setOnClickListener{
                        findNavController().navigate(R.id.action_navigation_Quiz_Analysis_to_navigation_history)

                    }

                    setUpOnBackPressed()

                }
            }
        }


        binding.buttonDetailes.setOnClickListener{
            binding.recyclerAnalysis.visibility = View.VISIBLE
        }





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

