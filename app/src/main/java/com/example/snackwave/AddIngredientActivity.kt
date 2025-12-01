package com.example.snackwave

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AddIngredientActivity : AppCompatActivity() {
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_ingredient)

        val nameField = findViewById<EditText>(R.id.ingredientName)
        val qtyField = findViewById<EditText>(R.id.quantity)
        val unitField = findViewById<EditText>(R.id.unit)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val name = nameField.text.toString().trim()
            val qtyText = qtyField.text.toString().trim()
            val unit = unitField.text.toString().trim()

            if (name.isEmpty() || qtyText.isEmpty()) {
                Toast.makeText(this, "Enter name and quantity", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val qty = try { qtyText.toDouble() } catch (e: Exception) { 0.0 }
            val userId = auth.currentUser?.uid ?: return@setOnClickListener
            val map = hashMapOf(
                "userId" to userId,
                "name" to name,
                "quantity" to qty,
                "unit" to unit,
                "expiryDate" to Timestamp.now()
            )
            db.collection("ingredients").add(map)
                .addOnSuccessListener {
                    Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show()
                    finish()
                }
                .addOnFailureListener { e ->
                    Toast.makeText(this, "Save failed: ${e.message}", Toast.LENGTH_LONG).show()
                }
        }
    }
}
