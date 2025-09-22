package com.example.dailyquiz.ui.notifications

import android.content.Context
import android.provider.Settings.Global.getString
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.dailyquiz.R
import com.example.dailyquiz.databinding.ItemCardAnalysisBinding
import com.example.dailyquiz.local_data.QuizHistoryEntity
import com.example.dailyquiz.models.QuizQuestionEntity

class QuizAdapter(
    var context: Context,
     var questions: List<QuizQuestionEntity>,
) : RecyclerView.Adapter<QuizAdapter.ViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCardAnalysisBinding.inflate(LayoutInflater.from(context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.onBind(questions[position], position)
    }

    override fun getItemCount(): Int {
        return questions.size
    }

    inner class ViewHolder(private val binding: ItemCardAnalysisBinding) :
        RecyclerView.ViewHolder(binding.root) {


        fun onBind(item: QuizQuestionEntity, position: Int) {
            binding.qustCardAnalysis.text = item.question

            binding.questionRate.text = (position + 1).toString()


            binding.option1.text = item.options[0]
            binding.option2.text = item.options[1]
            binding.option3.text = item.options[2]
            binding.option4.text = item.options[3]



            val optionButtons = listOf(binding.optionColor1, binding.optionColor2, binding.optionColor3, binding.optionColor4)
            val optionIcon = listOf(binding.optionIcon1, binding.optionIcon2, binding.optionIcon3, binding.optionIcon4)

            optionButtons.forEach {
                it.setBackgroundResource(R.drawable.bg_button_option_default)
            }

            optionIcon.forEach{
                it.setBackgroundResource(R.drawable.icon)
            }




            val selectedIndex = item.options.indexOf(item.selectedAnswer?.trim())
            if (selectedIndex != -1) {

                val selectedButton = optionButtons[selectedIndex]
                val selectedIcon = optionIcon[selectedIndex]

                if (item.selectedAnswer == item.correctAnswer) {
                    selectedButton.setBackgroundResource(R.drawable.bg_button_option_correct)
                    selectedIcon.setBackgroundResource(R.drawable.icon_correctt)
                    binding.imageCardAnalysis.setBackgroundResource(R.drawable.icon_correctt)
                } else {
                    selectedButton.setBackgroundResource(R.drawable.bg_button_option_incorrect)
                    selectedIcon.setBackgroundResource(R.drawable.icon_incorrectt)
                    binding.imageCardAnalysis.setBackgroundResource(R.drawable.icon_incorrectt)
                }
            }







            // Делаем кнопки неактивными (только для показа)
            optionButtons.forEach { it.isEnabled = false }
        }
    }
}






