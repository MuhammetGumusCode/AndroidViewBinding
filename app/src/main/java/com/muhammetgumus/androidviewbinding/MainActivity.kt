package com.muhammetgumus.androidviewbinding

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.muhammetgumus.androidviewbinding.databinding.ActivityMainBinding



class MainActivity : AppCompatActivity() {

       var a :Double? = null
       var b :Double? = null




    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)




      binding.plusButton.setOnClickListener {

        a =binding.firsteditText.text.toString().toDoubleOrNull()
        b =binding.SecondeditText.text.toString().toDoubleOrNull()

          binding.textview.text =
           if (a!=null && b!=null) "Result : ${(a!! +b!!).toString()}"
           else "Please enter valid numbers"
      }




        binding.subtractionButton.setOnClickListener {


            a =binding.firsteditText.text.toString().toDoubleOrNull()
            b =binding.SecondeditText.text.toString().toDoubleOrNull()

            binding.textview.text =
                if (a!=null && b!=null) "Result : ${(a!!-b!!).toString()}"
                else "Please enter valid numbers"
        }




        binding.multiplicationbutton2.setOnClickListener {


            a =binding.firsteditText.text.toString().toDoubleOrNull()
            b =binding.SecondeditText.text.toString().toDoubleOrNull()

            binding.textview.text =
                if (a!=null && b!=null) " Result : ${(a!!*b!!).toString()}"
                else "Please enter valid numbers"
        }





        binding.DivisionButton.setOnClickListener {

            a =binding.firsteditText.text.toString().toDoubleOrNull()
            b =binding.SecondeditText.text.toString().toDoubleOrNull()

            binding.textview.text =
                if (a!=null && b!=null)"Result : ${(a!!/b!!).toString()}"
                else "Please enter valid numbers"
        }

        /*
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/





    }
}