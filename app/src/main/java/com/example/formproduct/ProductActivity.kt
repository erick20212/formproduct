package com.example.formproduct

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.formproduct.databinding.ActivityProductBinding

data class Product(
    val name: String,
    val price: Double,
    val category: String,
    val available: Boolean
)

class ProductActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.product_categories,
            android.R.layout.simple_spinner_item
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

        binding.spCategory.adapter = adapter
        binding.btnSave.setOnClickListener { saveProduct() }
    }

    private fun saveProduct() {
        binding.tilName.error = null
        binding.tilPrice.error = null
        binding.tvCategoryError.visibility = View.GONE

        val name = binding.etName.text?.toString()?.trim().orEmpty()
        val priceText = binding.etPrice.text?.toString()?.trim().orEmpty()
        val category = binding.spCategory.selectedItem?.toString().orEmpty()
        val available = binding.cbAvailable.isChecked

        var valid = true

        if (name.isEmpty()) {
            binding.tilName.error = getString(R.string.err_product_name)
            valid = false
        }
        val price = priceText.toDoubleOrNull()
        if (price == null || price <= 0.0) {
            binding.tilPrice.error = getString(R.string.err_product_price)
            valid = false
        }
        if (binding.spCategory.selectedItemPosition == 0) {
            binding.tvCategoryError.visibility = View.VISIBLE
            valid = false
        }

        if (!valid) return

        val product = Product(name, price!!, category, available)
        val availability = if (available) getString(R.string.available_yes) else getString(R.string.available_no)

        Toast.makeText(
            this,
            getString(R.string.product_saved_toast, product.name, product.price, product.category, availability),
            Toast.LENGTH_LONG
        ).show()

        // Limpia
        binding.etName.setText("")
        binding.etPrice.setText("")
        binding.spCategory.setSelection(0)
        binding.cbAvailable.isChecked = false
    }
}
