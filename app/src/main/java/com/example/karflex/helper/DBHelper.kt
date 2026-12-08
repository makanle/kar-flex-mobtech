package com.example.karflex.helper

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context?) :
    SQLiteOpenHelper(context, "karflexdb.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase?) {
        val vehicleTable = "CREATE TABLE IF NOT EXISTS vehicle(" +
                "VehicleID INT PRIMARY KEY AUTOINCREMENT," +
                "ModelName VARCHAR(255)," +
                "Type VARCHAR(255)," +
                "Brand VARCHAR(255)," +
                "pricePerDay INT," +
                "Transmission VARCHAR(255)," +
                "Image VARCHAR(255)," +
                "Description VARCHAR(255)" +
                ")"
        val userTable = "CREATE TABLE IF NOT EXISTS user(" +
                "UserID INT PRIMARY KEY AUTOINCREMENT," +
                "Username VARCHAR(255)," +
                "Password VARCHAR(255)," +
                "PhoneNumber VARCHAR(255)" +
                ")"
        val rentalTable = "CREATE TABLE IF NOT EXISTS rental(" +
                "RentalID INT PRIMARY KEY AUTOINCREMENT," +
                "VehicleID INT," +
                "userID INT," +
                "Duration INT," +
                "StartDate VARCHAR(255)," +
                "Status VARCHAR(255)," +
                "CONSTRAINT vehicle_fk FOREIGN KEY (VehicleID) REFERENCES vehicle(VehicleID)," +
                "CONSTRAINT user_fk FOREIGN KEY (userID) REFERENCES user(UserID)" +
                ")"
        db?.execSQL(vehicleTable)
        db?.execSQL(userTable)
        db?.execSQL(rentalTable)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
//        db?.execSQL("DROP TABLE IF EXISTS userTable")
//        db?.execSQL("DROP TABLE IF EXISTS rentalTable")
//        db?.execSQL("DROP TABLE IF EXISTS vehicleTable")
    }

}
