package com.example.dailyquiz

import android.view.View

fun View.visibility(isVisible: Boolean){
    if(isVisible) { this.visibility = View.VISIBLE}
    else          { this.visibility = View.GONE   }

}