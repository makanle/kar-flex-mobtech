package com.example.karflex.helper

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.karflex.model.Rental
import com.example.karflex.model.User
import com.example.karflex.model.Vehicle
import java.nio.file.Paths
import com.google.gson.Gson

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
                "UserID INT," +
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

    fun initVehiclefromJson(): ArrayList<Vehicle>{
        var temp = ArrayList<Vehicle>()
        val gson = Gson()

        temp = gson.fromJson("karflex.json", Array<Vehicle>::class.java).asList() as ArrayList<Vehicle>

        return temp
    }

    fun getAllVehicle() : ArrayList<Vehicle>{
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM vehicle", null)
        val vehicles = ArrayList<Vehicle>()

        while(cursor.moveToNext()){
            val v = Vehicle()
            v.id = cursor.getInt(cursor.getColumnIndexOrThrow("VehicleID"))
            v.model = cursor.getString(cursor.getColumnIndexOrThrow("ModelName"))
            v.type = cursor.getString(cursor.getColumnIndexOrThrow("Type"))
            v.brand = cursor.getString(cursor.getColumnIndexOrThrow("Brand"))
            v.price = cursor.getInt(cursor.getColumnIndexOrThrow("pricePerDay"))
            v.transmission = cursor.getString(cursor.getColumnIndexOrThrow("Transmission"))
            v.image = cursor.getString(cursor.getColumnIndexOrThrow("Image"))
            v.desc = cursor.getString(cursor.getColumnIndexOrThrow("Description"))
        }
        cursor.close()

        return vehicles
    }

    fun getUserById(userId: Int): User{
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM user WHERE UserID = $userId", null)
        val user = User()
        if(cursor.moveToNext()){
            user.id = cursor.getInt(cursor.getColumnIndexOrThrow("UserID"))
            user.username = cursor.getString(cursor.getColumnIndexOrThrow("Username"))
            user.password = cursor.getString(cursor.getColumnIndexOrThrow("Password"))
            user.phoneNumber = cursor.getString(cursor.getColumnIndexOrThrow("PhoneNumber"))
        }
        cursor.close()
        return user
    }

    fun getAllRentalOfUser(userId: Int): ArrayList<Rental>{
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM user WHERE UserID = $userId", null)
        val rentals = ArrayList<Rental>()
        if(cursor.moveToNext()){
            val rental = Rental()
            rental.rentalId = cursor.getInt(cursor.getColumnIndexOrThrow("RentalID"))
            rental.userId = cursor.getInt(cursor.getColumnIndexOrThrow("UserID"))
            rental.vehicleId = cursor.getInt(cursor.getColumnIndexOrThrow("VehicleID"))
            rental.duration = cursor.getInt(cursor.getColumnIndexOrThrow("Duration"))
            rental.status = cursor.getString(cursor.getColumnIndexOrThrow("Status"))
            rental.startDate = cursor.getString(cursor.getColumnIndexOrThrow("StartDate"))

        }
        cursor.close()
        return rentals
    }

}
