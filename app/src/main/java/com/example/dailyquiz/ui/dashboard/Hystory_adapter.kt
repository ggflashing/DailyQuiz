package com.example.dailyquiz.ui.dashboard

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.example.dailyquiz.R
import com.example.dailyquiz.databinding.ItemCardHistoryBinding
import com.example.dailyquiz.local_data.QuizDatabase
import com.example.dailyquiz.local_data.QuizHistoryEntity


class Hystory_adapter(
    var context: Context, var list: List<QuizHistoryEntity>,
    val onItemClick: (history: QuizHistoryEntity, questionIndex: Int) -> Unit
)
    :RecyclerView.Adapter<Hystory_adapter.ViewHolder>(){


        private lateinit var binding: ItemCardHistoryBinding


    fun updateList(newList: List<QuizHistoryEntity>) {
        list = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        binding = ItemCardHistoryBinding.inflate(LayoutInflater.from(context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: Hystory_adapter.ViewHolder, position: Int) {
        holder.onBind(list[position], position)

    }

    override fun getItemCount(): Int {
        return list!!.size
    }



    inner class ViewHolder(binding: ItemCardHistoryBinding)
        :RecyclerView.ViewHolder(binding.root) {
        fun onBind(QuizHistoryEntity: QuizHistoryEntity, position: Int) {
            binding.apply {

                binding.historyPositionCard.text = "${adapterPosition + 1}"
                starContainer.id = QuizHistoryEntity.totalQuestions
                numberCalend.text = QuizHistoryEntity.day.toString()
                calendar.text = QuizHistoryEntity.monthName.toString()
                timeHistoryCard.text = QuizHistoryEntity.time.toString()


                val stars = listOf(starHistory1, starHistory2, starHistory3, starHistory4, starHistory5)
                stars.forEachIndexed { index, star ->
                    if (index < QuizHistoryEntity.totalQuestions) {
                        star.setBackgroundResource(R.drawable.star_yellow)
                    } else {
                        star.setBackgroundResource(R.drawable.star_grey)
                    }
                }




                root.setOnClickListener {
                    onItemClick(QuizHistoryEntity,position)
                }



                root.setOnLongClickListener { view ->
                    val popup = androidx.appcompat.widget.PopupMenu(context, view)
                    popup.inflate(R.menu.history_item_menu)

                    popup.setOnMenuItemClickListener { menuItem ->
                        when (menuItem.itemId) {
                            R.id.menu_delete -> {

                                val dao = QuizDatabase.getDatabase(context).quizHistoryDao()
                                Thread {
                                    dao.deleteHistory(QuizHistoryEntity)
                                }.start()


                                val mutableList = list.toMutableList()
                                mutableList.removeAt(adapterPosition)
                                updateList(mutableList)


                                AlertDialog.Builder(context)
                                    .setTitle("Попытка удалена")
                                    .setMessage("  Вы можете пройти викторину снова,\n  когда будете готовы")
                                    .setPositiveButton("закрыть") { dialog, _ ->
                                        dialog.dismiss()
                                    }
                                    .show()

                                true
                            }
                            else -> false
                        }
                    }
                    popup.show()
                    true
                }




            }

        }


    }

}