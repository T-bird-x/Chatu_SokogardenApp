package com.example.chatu_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        Retrieving product name and cost from intent
        val name = intent.getStringExtra("product_name")
        val description = intent.getStringExtra("product_description")
        val cost = intent.getIntExtra("product_cost", 0)

//        Fetching the product name and cost text views
        val  txtname = findViewById<TextView>(R.id.txtproductname)
        val txtdescription = findViewById<TextView>(R.id.txtproductdescription)
        val txtcost = findViewById<TextView>(R.id.txtproductcost)

//        Updating the textviews with the retrieved data
        txtname.text = name
        txtdescription.text = description
        txtcost.text = "Ksh $cost"

//        Fetching the button and the edittext
        val btnpay = findViewById<Button>(R.id.pay)
        val edtphone = findViewById<EditText>(R.id.phone)

//        Setting the onclick listener to the button
        btnpay.setOnClickListener {
            val api = "http://chatutreever.alwaysdata.net/api/mpesa_payment"

//            Adding user inputs to the variable params
            val params = RequestParams()
            params.put("amount",cost)
            params.put("phone",edtphone.text.toString())

//            posting data to the database
            val helper = ApiHelper(applicationContext)
            helper.post(api,params)
        }
    }
}