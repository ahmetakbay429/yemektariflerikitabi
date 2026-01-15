package com.ahmetakbay.app.roomdb

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ahmetakbay.app.model.Tarif

@Database(entities = [Tarif::class], version = 1)
abstract class TarifDatabase : RoomDatabase() {
    abstract fun tarifDao() : TarifDAO
}