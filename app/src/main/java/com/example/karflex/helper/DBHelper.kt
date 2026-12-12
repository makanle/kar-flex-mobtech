package com.example.karflex.helper

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.karflex.model.Rental
import com.example.karflex.model.User
import com.example.karflex.model.Vehicle
import com.google.gson.Gson
import java.io.BufferedReader
import java.io.File
import java.sql.Date

class DBHelper(context: Context?) :
    SQLiteOpenHelper(context, "karflexdb.db", null, 1) {
    override fun onCreate(db: SQLiteDatabase?) {
        val vehicleTable = "CREATE TABLE IF NOT EXISTS vehicle(" +
                "VehicleID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "ModelName VARCHAR(255)," +
                "Type VARCHAR(255)," +
                "Brand VARCHAR(255)," +
                "pricePerDay INTEGER," +
                "Transmission VARCHAR(255)," +
                "Image VARCHAR(255)," +
                "Description VARCHAR(255)" +
                ")"
        val userTable = "CREATE TABLE IF NOT EXISTS user(" +
                "UserID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "Username VARCHAR(255)," +
                "Password VARCHAR(255)," +
                "PhoneNumber VARCHAR(255)" +
                ")"
        val rentalTable = "CREATE TABLE IF NOT EXISTS rental(" +
                "RentalID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "VehicleID INTEGER," +
                "UserID INTEGER," +
                "Duration INTEGER," +
                "StartDate VARCHAR(255)," +
                "Status VARCHAR(255)," +
                "CONSTRAINT vehicle_fk FOREIGN KEY (VehicleID) REFERENCES vehicle(VehicleID)," +
                "CONSTRAINT user_fk FOREIGN KEY (userID) REFERENCES user(UserID)" +
                ")"
        db?.execSQL(vehicleTable)
        db?.execSQL(userTable)
        db?.execSQL(rentalTable)

        val vehicles = readFromJson()

        val checkinit = "IF NOT EXISTS(" +
                "SELECT 1" +
                "FROM user " +
                "WHERE UserID = 1" +
                ") BEGIN " +
                "INSERT INTO user values($vehicles[0].username, $vehicles[0].password, $vehicles[0].phoneNumber)," +
                "INSERT INTO user values($vehicles[1].username, $vehicles[1].password, $vehicles[1].phoneNumber)," +
                "INSERT INTO user values($vehicles[2].username, $vehicles[2].password, $vehicles[2].phoneNumber)," +
                "INSERT INTO user values($vehicles[3].username, $vehicles[3].password, $vehicles[3].phoneNumber)" +
                "END;"
        db?.execSQL(checkinit)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        db?.execSQL("DROP TABLE IF EXISTS userTable")
        db?.execSQL("DROP TABLE IF EXISTS rentalTable")
        db?.execSQL("DROP TABLE IF EXISTS vehicleTable")
    }

    fun readFromJson(): ArrayList<Vehicle>{
        val reader: BufferedReader = File("karflex.json").bufferedReader()
        val gson = Gson()
        var temp = gson.fromJson(reader.use { it.readText() }, Array<Vehicle>::class.java).asList() as ArrayList<Vehicle>

        return temp
    }

    fun getAllVehicle(): ArrayList<Vehicle>{
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM vehicle", null)
        val vehicles = ArrayList<Vehicle>()

        if(cursor.moveToNext()){
            var v = Vehicle()
            v.id = cursor.getInt(cursor.getColumnIndexOrThrow("VehicleID"))
            v.model = cursor.getString(cursor.getColumnIndexOrThrow("ModelName"))
            v.type = cursor.getString(cursor.getColumnIndexOrThrow("Type"))
            v.brand = cursor.getString(cursor.getColumnIndexOrThrow("Brand"))
            v.price = cursor.getInt(cursor.getColumnIndexOrThrow("pricePerDay"))
            v.transmission = cursor.getString(cursor.getColumnIndexOrThrow("Transmission"))
            v.image = cursor.getString(cursor.getColumnIndexOrThrow("Image"))
            v.desc = cursor.getString(cursor.getColumnIndexOrThrow("Description"))
            vehicles.add(v)
        }
        cursor.close()

        return vehicles
    }

    fun getVehicleById(position: Int) : Vehicle{
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM vehicle WHERE id = $position", null)
        val v = Vehicle()

        if(cursor.moveToNext()){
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

        return v
    }

    fun insertUser(user: User){
        val db = writableDatabase
        val values = ContentValues().apply{
            put("Username", user.username)
            put("Password", user.password)
            put("PhoneNumber", user.phoneNumber)
        }
        db.insert("user", null, values)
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

    fun insertRental(vehicle: Vehicle, user: User, duration: Int, startDate: Date){

    }

    fun getAllRentalOfUser(userId: Int): ArrayList<Rental>{
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM rental", null)
        val rentals = ArrayList<Rental>()
        if(cursor.moveToNext()){
            val rental = Rental()
            rental.rentalId = cursor.getInt(cursor.getColumnIndexOrThrow("RentalID"))
            rental.userId = cursor.getInt(cursor.getColumnIndexOrThrow("UserID"))
            rental.vehicleId = cursor.getInt(cursor.getColumnIndexOrThrow("VehicleID"))
            rental.duration = cursor.getInt(cursor.getColumnIndexOrThrow("Duration"))
            rental.status = cursor.getString(cursor.getColumnIndexOrThrow("Status"))
            rental.startDate = cursor.getString(cursor.getColumnIndexOrThrow("StartDate"))
            rentals.add(rental)
        }
        cursor.close()
        return rentals
    }
}
