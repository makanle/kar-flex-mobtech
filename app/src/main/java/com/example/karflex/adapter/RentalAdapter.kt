package com.example.karflex.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.karflex.R
import com.example.karflex.helper.DBHelper
import com.example.karflex.model.Rental
import com.example.karflex.model.Vehicle

class RentalAdapter(curUser: Int, ctx: Context): RecyclerView.Adapter<RentalAdapter.ViewHolder>() {
    val db = DBHelper(ctx)
    var userRents : ArrayList<Rental> = db.getAllRentalOfUser(curUser)
    var listener : onClickListener? = null

    interface onClickListener {
        fun onClick(position: Int, item: Vehicle)
    }

    fun setOnCliokListener(listener: onClickListener?){
        this.listener = listener
    }
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        fun bind(rental: Rental){
            var tvTitle : TextView = itemView.findViewById(R.id.tvTitle)
            var tvBrand: TextView = itemView.findViewById(R.id.tvBrand)
            var tvDuration: TextView = itemView.findViewById(R.id.tvDuration)
            var tvStartDate: TextView = itemView.findViewById(R.id.tvDuration)
            var imgVehicle: ImageView = itemView.findViewById(R.id.imgvehicle)
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RentalAdapter.ViewHolder {
        var view = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.rental_list, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: RentalAdapter.ViewHolder, position: Int) {
        var rental = userRents[position]
    }

    override fun getItemCount(): Int {
        return userRents.size
    }
}