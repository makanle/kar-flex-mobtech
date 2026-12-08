package com.example.karflex

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentContainerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if(savedInstanceState == null) {
            supportFragmentManager
                .beginTransaction()
                .replace(R.id.mainfragment, BrowseFragment())
                .commit()

        }


        bottomNav = findViewById(R.id.bottomnav)
        bottomNav.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.browseMenu -> {
                    supportFragmentManager
                        .beginTransaction()
                        .replace(R.id.mainfragment, BrowseFragment())
                        .commit()
                    return@setOnItemSelectedListener true
                }
                R.id.rentalMenu -> {
                    supportFragmentManager
                        .beginTransaction()
                        .replace(R.id.mainfragment, RentalFragment())
                        .commit()
                    return@setOnItemSelectedListener true
                }
                R.id.profileMenu -> {
                    supportFragmentManager
                        .beginTransaction()
                        .replace(R.id.mainfragment, ProfileFragment())
                        .commit()
                    return@setOnItemSelectedListener true
                }
            }
            false
        }

    }
}