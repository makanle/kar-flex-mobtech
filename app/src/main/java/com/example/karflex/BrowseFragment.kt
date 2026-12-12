package com.example.karflex

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.karflex.adapter.VehicleAdapter
import com.example.karflex.model.Vehicle

class BrowseFragment: Fragment() {

    lateinit var rvList: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.browse_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvList = view.findViewById(R.id.rvList)
        rvList.layoutManager = LinearLayoutManager(requireContext())
        val adapter = VehicleAdapter(requireContext())
        rvList.adapter = adapter

        adapter.setOnCliokListener(object : VehicleAdapter.onClickListener {
            override fun onClick(position: Int, item: Vehicle) {
                val i = Intent()
                i.putExtra("ID",item.id)
            }
        })



    }
}