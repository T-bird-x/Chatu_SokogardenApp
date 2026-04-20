package com.example.chatu_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        val Email = findViewById<EditText>(R.id.email)
        val passWord = findViewById<EditText>(R.id.password)
        val signIn = findViewById<Button>(R.id.signin)

//        Setting up the on click listener to the signin button
        signIn.setOnClickListener{
//             setting up the Api endpoint from alwaysdata
            val api = "http://chatutreever.alwaysdata.net/api/signin"

//            Adding the user inputs to params variable
            val params = RequestParams()
            params.put("email",Email.text.toString())
            params.put("password",passWord.text.toString())

//            using the api helper to post data to the database
            val helper = ApiHelper(applicationContext)
            helper.post_login(api,params)
        }
    }
}