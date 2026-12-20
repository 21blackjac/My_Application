package com.example.myapplication

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class PersonDbHelper(context: Context) : SQLiteOpenHelper(
    context.applicationContext,
    DB_NAME,
    null,
    DB_VERSION
) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE $TABLE (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_FIRST TEXT NOT NULL,
                $COL_LAST TEXT NOT NULL,
                $COL_PHONE TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE")
        onCreate(db)
    }

    fun getAll(): List<Person> {
        val people = ArrayList<Person>()
        readableDatabase.query(
            TABLE,
            arrayOf(COL_ID, COL_FIRST, COL_LAST, COL_PHONE),
            null,
            null,
            null,
            null,
            "$COL_LAST COLLATE NOCASE ASC, $COL_FIRST COLLATE NOCASE ASC, $COL_ID ASC"
        ).use { cursor ->
            val idIndex = cursor.getColumnIndexOrThrow(COL_ID)
            val firstIndex = cursor.getColumnIndexOrThrow(COL_FIRST)
            val lastIndex = cursor.getColumnIndexOrThrow(COL_LAST)
            val phoneIndex = cursor.getColumnIndexOrThrow(COL_PHONE)
            while (cursor.moveToNext()) {
                people.add(
                    Person(
                        id = cursor.getLong(idIndex),
                        firstName = cursor.getString(firstIndex).orEmpty(),
                        lastName = cursor.getString(lastIndex).orEmpty(),
                        phoneNumber = cursor.getString(phoneIndex).orEmpty()
                    )
                )
            }
        }
        return people
    }

    fun insert(fields: PersonFields): Long {
        return writableDatabase.insert(TABLE, null, valuesOf(fields))
    }

    fun update(id: Long, fields: PersonFields): Int {
        return writableDatabase.update(
            TABLE,
            valuesOf(fields),
            "$COL_ID = ?",
            arrayOf(id.toString())
        )
    }

    fun delete(id: Long): Int {
        return writableDatabase.delete(TABLE, "$COL_ID = ?", arrayOf(id.toString()))
    }

    private fun valuesOf(fields: PersonFields): ContentValues {
        return ContentValues().apply {
            put(COL_FIRST, fields.firstName)
            put(COL_LAST, fields.lastName)
            put(COL_PHONE, fields.phoneNumber)
        }
    }

    companion object {
        private const val DB_NAME = "persons.db"
        private const val DB_VERSION = 1
        private const val TABLE = "person"
        private const val COL_ID = "id"
        private const val COL_FIRST = "first_name"
        private const val COL_LAST = "last_name"
        private const val COL_PHONE = "phone_number"
    }
}
