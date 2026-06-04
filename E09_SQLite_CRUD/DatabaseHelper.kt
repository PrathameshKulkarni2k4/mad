fun insertRecord(name: String, age: Int): Long {
    val db = writableDatabase
    val values = ContentValues().apply {
        put(COL_NAME, name)
        put(COL_AGE, age)
    }
    return db.insert(TABLE_NAME, null, values)
}
 
fun getAllRecords(): Cursor =
    readableDatabase.rawQuery("SELECT * FROM $TABLE_NAME", null)
 
fun deleteRecord(id: Int): Int =
    writableDatabase.delete(TABLE_NAME, "$COL_ID = ?",
        arrayOf(id.toString()))
