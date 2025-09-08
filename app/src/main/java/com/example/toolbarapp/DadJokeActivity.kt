package com.example.toolbarapp

import android.content.Context
import android.content.Intent
import android.os.Bundle

class DadJokeActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dad_joke)
        setupNavigation()
    }

    companion object {
        fun newIntent(context: Context) = Intent(context, DadJokeActivity::class.java)
    }
}
