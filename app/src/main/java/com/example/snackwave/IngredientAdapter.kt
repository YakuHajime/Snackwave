package com.example.snackwave

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AlertDialog
import com.google.firebase.firestore.FirebaseFirestore

class IngredientAdapter(
    private val context: Context,
    private val ingredients: ArrayList<IngredientData>,
    private val reload: () -> Unit
) : BaseAdapter() {

    private val inflater: LayoutInflater = LayoutInflater.from(context)
    private val db = FirebaseFirestore.getInstance()

    override fun getCount(): Int = ingredients.size
    override fun getItem(i: Int): Any = ingredients[i]
    override fun getItemId(i: Int): Long = i.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: inflater.inflate(R.layout.ingredient_item, parent, false)

        val nameTxt = view.findViewById<TextView>(R.id.txtName)
        val qtyTxt = view.findViewById<TextView>(R.id.txtQuantity)
        val btnEdit = view.findViewById<Button>(R.id.btnEdit)
        val btnDelete = view.findViewById<Button>(R.id.btnDelete)

        val item = ingredients[position]

        nameTxt.text = item.name
        qtyTxt.text = "Quantity: ${item.quantity} ${item.unit}"

        // EDIT
        btnEdit.setOnClickListener {
            showEditDialog(item)
        }

        // DELETE
        btnDelete.setOnClickListener {
            showDeleteConfirm(item)
        }

        return view
    }

    private fun showEditDialog(item: IngredientData) {
        // inflate dialog view (this file must exist: res/layout/dialog_edit_ingredient.xml)
        val dialogView = inflater.inflate(R.layout.dialog_edit_ingredient, null)

        val inputQty = dialogView.findViewById<EditText>(R.id.editQuantity)
        val inputUnit = dialogView.findViewById<EditText>(R.id.editUnit)

        // prefill
        inputQty.setText(item.quantity.toString())
        inputUnit.setText(item.unit)

        AlertDialog.Builder(context)
            .setTitle("Edit ${item.name}")
            .setView(dialogView)
            .setPositiveButton("Save") { _, _ ->
                val qtyText = inputQty.text.toString().trim()
                val newQty = qtyText.toDoubleOrNull() ?: item.quantity
                val newUnit = inputUnit.text.toString().trim()

                // update Firestore document by id
                db.collection("ingredients")
                    .document(item.id)
                    .update(mapOf("quantity" to newQty, "unit" to newUnit))
                    .addOnSuccessListener {
                        Toast.makeText(context, "Updated!", Toast.LENGTH_SHORT).show()
                        reload()
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(context, "Update failed: ${e.message}", Toast.LENGTH_LONG).show()
                    }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showDeleteConfirm(item: IngredientData) {
        AlertDialog.Builder(context)
            .setTitle("Delete ${item.name}?")
            .setMessage("This will permanently remove the ingredient.")
            .setPositiveButton("Delete") { _, _ ->
                deleteIngredient(item)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun deleteIngredient(item: IngredientData) {
        db.collection("ingredients")
            .document(item.id)
            .delete()
            .addOnSuccessListener {
                Toast.makeText(context, "Deleted!", Toast.LENGTH_SHORT).show()
                reload()
            }
            .addOnFailureListener { e ->
                Toast.makeText(context, "Delete failed: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }
}
