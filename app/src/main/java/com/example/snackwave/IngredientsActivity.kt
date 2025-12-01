package com.example.snackwave

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class IngredientsActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    private lateinit var listView: ListView
    private lateinit var adapter: IngredientAdapter

    private val ingredientsList = ArrayList<IngredientData>()   // NEW list for cards

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ingredients)

        listView = findViewById(R.id.listIngredients)

        // NEW ADAPTER for card UI
        adapter = IngredientAdapter(this, ingredientsList) {
            loadIngredients()
        }

        listView.adapter = adapter

        // Add ingredient button
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        btnAdd.setOnClickListener {
            startActivity(Intent(this, AddIngredientActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadIngredients()
    }

    // ⭐ NEW LOAD INGREDIENTS USING IngredientData CLASS
    private fun loadIngredients() {
        val userId = auth.currentUser?.uid ?: return

        db.collection("ingredients")
            .whereEqualTo("userId", userId)
            .get()
            .addOnSuccessListener { snapshot ->
                ingredientsList.clear()

                for (doc in snapshot.documents) {
                    ingredientsList.add(
                        IngredientData(
                            id = doc.id,
                            name = doc.getString("name") ?: "Unnamed",
                            quantity = doc.getDouble("quantity") ?: 0.0,
                            unit = doc.getString("unit") ?: ""
                        )
                    )
                }

                adapter.notifyDataSetChanged()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Failed to load: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}
