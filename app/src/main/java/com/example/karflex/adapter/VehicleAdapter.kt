package com.example.karflex.adapter

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.example.karflex.R
import com.example.karflex.helper.DBHelper
import com.example.karflex.model.Vehicle

class VehicleAdapter(ctx: Context) : RecyclerView.Adapter<VehicleAdapter.ViewHolder>(){
    val db = DBHelper(ctx)
    var listener : onClickListener? = null

    interface onClickListener {
        fun onClick(position: Int, item: Vehicle)
    }

    fun setOnCliokListener(listener: onClickListener?){
        this.listener = listener
    }


    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(vehicle: Vehicle){
            var tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
            var tvBrand: TextView = itemView.findViewById(R.id.tvBrand)
            var tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
            var tvTransmission: TextView = itemView.findViewById(R.id.tvTransmission)
            var imgVehicle: ImageView = itemView.findViewById(R.id.imgvehicle)

            tvTitle.text = vehicle.model
            tvBrand.text = vehicle.brand
            tvPrice.text = vehicle.price.toString()
            tvTransmission.text = vehicle.transmission
            imgVehicle.setImageURI(Uri.parse(vehicle.image))

        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        var view = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.browse_list, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        var vehicle = db.getVehicleById(position)
        holder.bind(vehicle)
        holder.itemView.setOnClickListener {
            listener?.onClick(position, vehicle)
        }
    }

    override fun getItemCount(): Int {
        return db.getAllVehicle().size
    }


}