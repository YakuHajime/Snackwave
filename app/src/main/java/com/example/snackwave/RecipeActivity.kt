package com.example.snackwave

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

data class Recipe(
    val name: String,
    val ingredients: List<String>,
    val steps: List<String>
)

class RecipeActivity : AppCompatActivity() {

    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    private lateinit var listView: ListView
    private val displayList = ArrayList<String>()

    // 🔥 Local offline recipes
    private val allRecipes = listOf(
        Recipe(
            name = "Omelette",
            ingredients = listOf("eggs", "salt", "pepper", "milk"),
            steps = listOf("Beat eggs", "Add salt + milk", "Cook in pan")
        ),
        Recipe(
            name = "Peanut Butter Sandwich",
            ingredients = listOf("bread", "peanut butter"),
            steps = listOf("Spread peanut butter", "Assemble sandwich")
        ),
        Recipe(
            name = "Fried Rice",
            ingredients = listOf("rice", "egg", "oil", "salt", "soy sauce"),
            steps = listOf("Fry egg", "Add rice", "Add soy sauce")
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipes)

        listView = findViewById(R.id.listRecipes)
        loadUserIngredients()
    }

    private fun loadUserIngredients() {
        val uid = auth.currentUser?.uid ?: return

        firestore.collection("ingredients")
            .whereEqualTo("userId", uid)
            .get()
            .addOnSuccessListener { snapshot ->

                // 🔥 Make all user ingredients lowercase and plural-safe
                val userIngredients = snapshot.documents.mapNotNull { doc ->
                    doc.getString("name")?.lowercase()?.trim()
                }

                displayList.clear()

                for (recipe in allRecipes) {
                    val hasAllIngredients = recipe.ingredients.all { needed ->

                        val neededLower = needed.lowercase()

                        // Matches: egg == eggs, tomato == tomatoes, etc.
                        userIngredients.any { userIng ->
                            userIng == neededLower ||
                                    userIng.removeSuffix("s") == neededLower ||
                                    userIng == neededLower.removeSuffix("s")
                        }
                    }

                    if (hasAllIngredients) {
                        displayList.add("${recipe.name}\nYou have all ingredients!")
                    }
                }

                listView.adapter = ArrayAdapter(
                    this,
                    android.R.layout.simple_list_item_1,
                    displayList
                )
            }
    }
}
