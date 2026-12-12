package com.example.karflex

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.karflex.helper.DBHelper

class VehicleDetailActivity : AppCompatActivity() {

    lateinit var imgVehicle : ImageView
    lateinit var tvTitle : TextView
    lateinit var tvBrand : TextView
    lateinit var tvTransmission: TextView
    lateinit var tvPrice: TextView
    lateinit var etDuration: EditText
    lateinit var btRent: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        setContentView(R.layout.activity_vehicledetail)
        super.onCreate(savedInstanceState)

        val db = DBHelper(this)

        imgVehicle = findViewById(R.id.imgvehicle)
        tvTitle = findViewById(R.id.tvBrand)
        tvBrand = findViewById(R.id.tvBrand)
        tvTransmission = findViewById(R.id.tvTransmission)
        tvPrice = findViewById(R.id.tvPrice)
        etDuration = findViewById(R.id.etDuration)
        btRent = findViewById(R.id.btRent)

        var i = Intent()
        var id = i.getIntExtra("ID", 1)

        var vehicle = db.getVehicleById(id)

        imgVehicle.setImageURI(Uri.parse(vehicle.image))
        tvTitle.text = vehicle.model
        tvBrand.text = vehicle.brand
        tvTransmission.text = vehicle.transmission
        tvPrice.text = vehicle.price.toString()

        btRent.setOnClickListener {
            if(etDuration.text == null){
                Toast.makeText(this, "Duration cannot be empty💢", Toast.LENGTH_SHORT).show()
            }
            var duration = etDuration.text.toString().toInt()
            if(duration < 1){
                Toast.makeText(this, "value must be greater than 0", Toast.LENGTH_SHORT).show()
            }
        }




    }


}