package com.example.snackwave

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView
import com.google.firebase.auth.FirebaseAuth


class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        auth = FirebaseAuth.getInstance()

        drawerLayout = findViewById(R.id.drawerLayout)
        navigationView = findViewById(R.id.navigationView)

        // Hamburger button
        val menuBtn = findViewById<ImageView>(R.id.btnMenu)
        menuBtn.setOnClickListener {
            drawerLayout.openDrawer(navigationView)
        }

        // Existing UI
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val btnIngredients = findViewById<Button>(R.id.btnIngredients)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        val user = auth.currentUser
        tvWelcome.text = "Welcome, ${user?.email ?: "user"}"

        btnIngredients.setOnClickListener {
            startActivity(Intent(this, IngredientsActivity::class.java))
        }

        btnLogout.setOnClickListener {
            auth.signOut()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        // Navigation menu logic
        navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {

                R.id.nav_home -> drawerLayout.close()

                R.id.nav_ingredients -> {
                    startActivity(Intent(this, IngredientsActivity::class.java))
                }

                R.id.nav_recipes -> {
                    startActivity(Intent(this, RecipeActivity::class.java))
                }

                R.id.nav_logout -> {
                    auth.signOut()
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                }
            }

            drawerLayout.close()
            true
        }
    }
}
