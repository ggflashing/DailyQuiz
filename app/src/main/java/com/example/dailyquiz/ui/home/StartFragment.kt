
package com.example.dailyquiz.ui.home
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.dailyquiz.R
import com.example.dailyquiz.databinding.FragmentStartBinding
import com.example.dailyquiz.local_data.QuizDatabase
import com.example.dailyquiz.local_data.QuizHistoryEntity

import com.example.dailyquiz.models.QuizQuestionEntity
import com.example.dailyquiz.models.connect_quiz_model
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


class StartFragment : Fragment() {

    private var _binding: FragmentStartBinding? = null
    private val binding get() = _binding!!

    private var questionNumber = 0
    private lateinit var questionsList: List<connect_quiz_model>

    private val userSelectedAnswers = mutableListOf<String>()
    private val displayedOptions = mutableListOf<List<String>>()


    private val userAnswers = mutableListOf<Boolean>()



    private var optionSelected = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStartBinding.inflate(inflater, container, false)


        binding.historyButton.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_start_to_navigation_history)

        }



        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val startViewModel = ViewModelProvider(this).get(StartViewModel::class.java)



        binding.buttonStart.setOnClickListener {
            binding.logosStart.visibility = View.GONE
            binding.historyButton.visibility = View.GONE
            binding.progressLoader.visibility = View.VISIBLE
            binding.startVictorin.visibility = View.GONE


            startViewModel.getResponsLiveData().observe(viewLifecycleOwner, Observer { modelList ->

                binding.progressLoader.visibility = View.GONE
                binding.testQuiz.visibility = View.VISIBLE
                binding.logoDailyQuiz.visibility = View.VISIBLE
                binding.warning.visibility = View.VISIBLE

                if (modelList.isNullOrEmpty()) {
                    Log.d("StartFragment", "Вопросы не получены: $modelList")
                    return@Observer
                }

                val shuffledQuestions = modelList.filterNotNull().shuffled()
                questionsList = shuffledQuestions.take(5)
                questionNumber = 0

                Log.d("StartFragment", "Полученные вопросы: ${questionsList.size}")

                var currentQuestion = questionsList[questionNumber]

                Log.d("StartFragment", "Текущий вопрос (0): ${currentQuestion.question}")

                var currentOptions = mutableListOf<String>().apply {

                    add(currentQuestion.correctAnswer)
                    addAll(currentQuestion.incorrectAnswers)

                }.shuffled()

                displayedOptions.add(currentOptions)

                binding.qust.text = currentQuestion.question

                binding.option1.text = currentOptions[0]
                binding.option2.text = currentOptions[1]
                binding.option3.text = currentOptions[2]
                binding.option4.text = currentOptions[3]



                binding.questionRate.text = "${questionNumber + 1}"

                Log.d("StartFragment", "Опции для вопроса ${questionNumber + 1}: ${currentOptions.joinToString()}")
                val optionButtons = listOf(
                    binding.optionColor1,
                    binding.optionColor2,
                    binding.optionColor3,
                    binding.optionColor4
                )


                optionButtons.forEachIndexed { index,option ->
                    option.setOnClickListener {
                        optionButtons.forEach {
                            it.isSelected = false
                        }
                        it.isSelected = true

                        optionSelected = true


                        binding.buttonIncorrect.isEnabled = true
                        binding.buttonIncorrect.setBackgroundResource(R.drawable.bg_contuniu)
                    }
                }


                listOf(
                    binding.optionIcon1,
                    binding.optionIcon2,
                    binding.optionIcon3,
                    binding.optionIcon4
                ).forEachIndexed { index, icon ->
                    icon.setOnClickListener {
                        optionButtons[index].performClick()


                    }
                }



                binding.buttonIncorrect.setOnClickListener {
                    if (optionSelected) {

                        val selectedIndex_qust = optionButtons.indexOfFirst {
                            it.isSelected
                        }
                        Log.d("QuizDebug", "Выбранный вариант${selectedIndex_qust + 1}")




                        val selectedIndex = optionButtons.indexOfFirst {
                            it.isSelected
                        }
                        val selectedText =
                            if (selectedIndex != -1)
                                currentOptions[selectedIndex] else ""
                        userSelectedAnswers.add(selectedText)

                        var currentQuestion = questionsList[questionNumber]

                        val isCorrect = selectedText == currentQuestion.correctAnswer
                        userAnswers.add(isCorrect)

                        Log.d(
                            "QuizDebug",
                            "Вопрос ${questionNumber + 1}: выбранный ответ = $selectedText, правильный = ${currentQuestion.correctAnswer}, результат = $isCorrect"
                        )
                        Log.d("QuizDebug", "Список ответов пользователя: $userAnswers")

                        questionNumber++

                        if (questionNumber < questionsList.size) {
                            currentQuestion = questionsList[questionNumber]

                            Log.d("StartFragment", "Текущий вопрос ($questionNumber): ${currentQuestion.question}")

                            currentOptions = mutableListOf<String>().apply {
                                add(currentQuestion.correctAnswer)
                                addAll(currentQuestion.incorrectAnswers)
                            }.shuffled()

                            displayedOptions.add(currentOptions)

                            binding.qust.text = currentQuestion.question

                            binding.option1.text = currentOptions[0]
                            binding.option2.text = currentOptions[1]
                            binding.option3.text = currentOptions[2]
                            binding.option4.text = currentOptions[3]

                            binding.questionRate.text = "${questionNumber +1}"

                            Log.d("StartFragment", "Опции для вопроса ${questionNumber}: ${currentOptions.joinToString()}")

                            optionButtons.forEach {
                                it.isSelected = false
                            }



                            binding.buttonIncorrect.isEnabled = false
                            binding.buttonIncorrect.setBackgroundResource(R.drawable.bg_incorrect_continue)
                            optionSelected = false


                        } else {
                            if (questionNumber >= questionsList.size) {

                                val correctCount = userAnswers.count { it }

                                Log.d("QuizDebug", "Количество правильных ответов: $correctCount из ${questionsList.size}")
                                Log.d("QuizDebug", "Финальные ответы пользователя: $userAnswers")



                            }


                            binding.buttonTextEnding.visibility = View.VISIBLE
                            binding.buttonTextContinue.visibility = View.GONE

                            Log.d("QuizDebug", "Финальные ответы пользователя: $userAnswers")


                            binding.warning.visibility = View.GONE
                            binding.testQuiz.visibility = View.GONE
                            binding.logoDailyQuiz.visibility = View.GONE
                            binding.resultText.visibility = View.VISIBLE
                            binding.result.visibility = View.VISIBLE
                            binding.warning.visibility = View.GONE

                            val correctCount = userAnswers.count {
                                it
                            }


                            val database = QuizDatabase.getDatabase(requireContext())
                            val dao = database.quizHistoryDao()



                            val calendar = Calendar.getInstance()

                            val day = calendar.get(Calendar.DAY_OF_MONTH)
                            val month = SimpleDateFormat("LLLL", Locale("ru")).format(calendar.time)
                            val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(calendar.time)





                            val selectedIndex = optionButtons.indexOfFirst {
                                it.isSelected
                            }
                            val selectedText = if (selectedIndex != -1) currentOptions[selectedIndex] else ""
                            val isCorrect = selectedText == currentQuestion.correctAnswer



                            Log.d("QuizDebug", "Вопрос: ${currentQuestion.question +1}, ответ: $selectedText, правильный: $isCorrect")




                            val answeredQuestions = questionsList.take(5).mapIndexed { index, model ->
                                val options = displayedOptions.getOrNull(index) ?: listOf(model.correctAnswer) + model.incorrectAnswers

                                QuizQuestionEntity(
                                    index = index,
                                    question = model.question,
                                    options = options,
                                    selectedAnswer = userSelectedAnswers.getOrNull(index),
                                    correctAnswer = model.correctAnswer,
                                            totalQuestions = correctCount
                                )
                            }


                            val historyEntity = QuizHistoryEntity(
                                totalQuestions = correctCount,
                                day = day,
                                monthName = month.replaceFirstChar {
                                    it.uppercase() },
                                time = time,
                                questions = answeredQuestions
                            )
                            Thread {
                                dao.insertHistory(historyEntity)
                            }.start()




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

                        }
                    }
                }
            })
        }

        binding.buttonNavigationJustStart.setOnClickListener {
            binding.apply {

                userSelectedAnswers.clear()
                displayedOptions.clear()
                userAnswers.clear()

                result.visibility = View.GONE
                resultText.visibility = View.GONE

                historyButton.visibility = View.VISIBLE
                logosStart.visibility = View.VISIBLE
                startVictorin.visibility = View.VISIBLE

                optionColor1.isSelected = false
                optionColor2.isSelected = false
                optionColor3.isSelected = false
                optionColor4.isSelected = false


                optionIconSelected1.visibility = View.GONE
                optionIconSelected2.visibility = View.GONE
                optionIconSelected3.visibility = View.GONE
                optionIconSelected4.visibility = View.GONE

                buttonTextEnding.visibility = View.GONE
                buttonTextContinue.visibility = View.VISIBLE
                buttonIncorrect.isSelected = false

                buttonIncorrect.setBackgroundResource(R.drawable.bg_incorrect_continue)
                buttonIncorrect.isEnabled = false

            }


        }


        setUpOnBackPressed()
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