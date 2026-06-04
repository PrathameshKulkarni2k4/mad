package com.example.sqlitedemo;
 
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
 
public class DatabaseHelper extends SQLiteOpenHelper {
 
    // ── Database constants ────────────────────────────────
    private static final String DB_NAME    = "StudentDB";
    private static final int    DB_VERSION = 1;
 
    // ── Table and column constants ────────────────────────
    public static final String TABLE_NAME  = "students";
    public static final String COL_ID      = "id";
    public static final String COL_NAME    = "name";
    public static final String COL_AGE     = "age";
 
    // ── Constructor ───────────────────────────────────────
    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }
 
    // ── onCreate: called when DB is FIRST created ─────────
    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable =
            "CREATE TABLE " + TABLE_NAME + " (" +
            COL_ID   + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_NAME + " TEXT NOT NULL, " +
            COL_AGE  + " INTEGER NOT NULL" +
            ")";
        db.execSQL(createTable);
    }
 
    // ── onUpgrade: called when DB_VERSION increases ───────
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop old table and recreate
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }
 
    // ══════════════════════════════════════════════════════
    // CREATE — Insert a new student record
    // ══════════════════════════════════════════════════════
    public long insertRecord(String name, int age) {
        SQLiteDatabase db = this.getWritableDatabase();
 
        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_AGE,  age);
 
        // Returns the row ID of the newly inserted row, or -1 on failure
        long result = db.insert(TABLE_NAME, null, values);
        db.close();
        return result;
    }
 
    // ══════════════════════════════════════════════════════
    // READ — Get all records as a Cursor
    // ══════════════════════════════════════════════════════
    public Cursor getAllRecords() {
        SQLiteDatabase db = this.getReadableDatabase();
        // SELECT * FROM students ORDER BY id ASC
        return db.rawQuery(
            "SELECT * FROM " + TABLE_NAME + " ORDER BY " + COL_ID + " ASC",
            null
        );
    }
 
    // ══════════════════════════════════════════════════════
    // UPDATE — Modify a student's name by ID
    // ══════════════════════════════════════════════════════
    public int updateRecord(int id, String newName, int newAge) {
        SQLiteDatabase db = this.getWritableDatabase();
 
        ContentValues values = new ContentValues();
        values.put(COL_NAME, newName);
        values.put(COL_AGE,  newAge);
 
        // WHERE id = ?   (the ? is replaced by String.valueOf(id))
        int rowsAffected = db.update(
            TABLE_NAME,
            values,
            COL_ID + " = ?",
            new String[]{String.valueOf(id)}
        );
        db.close();
        return rowsAffected; // 0 = not found, 1 = updated
    }
 
    // ══════════════════════════════════════════════════════
    // DELETE — Remove a student by ID
    // ══════════════════════════════════════════════════════
    public int deleteRecord(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
 
        int rowsDeleted = db.delete(
            TABLE_NAME,
            COL_ID + " = ?",
            new String[]{String.valueOf(id)}
        );
        db.close();
        return rowsDeleted; // 0 = not found, 1 = deleted
    }
}
