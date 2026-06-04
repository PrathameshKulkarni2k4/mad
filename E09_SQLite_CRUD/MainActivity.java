package com.example.sqlitedemo;
 
import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
 
public class MainActivity extends AppCompatActivity {
 
    DatabaseHelper db;
    EditText etName, etAge, etId;
    Button btnInsert, btnViewAll, btnUpdate, btnDelete;
    TextView tvOutput;
 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
 
        // Create DatabaseHelper instance — creates the DB if it doesn't exist
        db = new DatabaseHelper(this);
 
        etName    = findViewById(R.id.etName);
        etAge     = findViewById(R.id.etAge);
        etId      = findViewById(R.id.etId);
        btnInsert  = findViewById(R.id.btnInsert);
        btnViewAll = findViewById(R.id.btnViewAll);
        btnUpdate  = findViewById(R.id.btnUpdate);
        btnDelete  = findViewById(R.id.btnDelete);
        tvOutput   = findViewById(R.id.tvOutput);
 
        // ── INSERT ────────────────────────────────────────
        btnInsert.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String ageStr = etAge.getText().toString().trim();
            if (name.isEmpty() || ageStr.isEmpty()) {
                Toast.makeText(this, "Enter Name and Age",
                    Toast.LENGTH_SHORT).show();
                return;
            }
            long result = db.insertRecord(name, Integer.parseInt(ageStr));
            if (result != -1) {
                tvOutput.setText("✅ Inserted: " + name + ", Age: " + ageStr +
                    "\n(Row ID: " + result + ")");
                etName.setText(""); etAge.setText("");
            } else {
                tvOutput.setText("❌ Insert failed");
            }
        });
 
        // ── VIEW ALL ──────────────────────────────────────
        btnViewAll.setOnClickListener(v -> {
            Cursor cursor = db.getAllRecords();
            if (cursor.getCount() == 0) {
                tvOutput.setText("📭 No records found");
                cursor.close();
                return;
            }
            StringBuilder sb = new StringBuilder("📋 All Records:\n");
            sb.append("ID  |  Name            |  Age\n");
            sb.append("----+------------------+------\n");
            while (cursor.moveToNext()) {
                int id     = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_ID));
                String nm  = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_NAME));
                int age    = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_AGE));
                sb.append(id).append("   |  ").append(nm)
                  .append("   |  ").append(age).append("\n");
            }
            cursor.close();
            tvOutput.setText(sb.toString());
        });
 
        // ── UPDATE ────────────────────────────────────────
        btnUpdate.setOnClickListener(v -> {
            String idStr  = etId.getText().toString().trim();
            String name   = etName.getText().toString().trim();
            String ageStr = etAge.getText().toString().trim();
            if (idStr.isEmpty() || name.isEmpty() || ageStr.isEmpty()) {
                Toast.makeText(this, "Enter ID, new Name and Age",
                    Toast.LENGTH_SHORT).show();
                return;
            }
            int rows = db.updateRecord(Integer.parseInt(idStr),
                         name, Integer.parseInt(ageStr));
            tvOutput.setText(rows > 0
                ? "✅ Updated " + rows + " record(s)"
                : "❌ No record found with ID " + idStr);
        });
 
        // ── DELETE ────────────────────────────────────────
        btnDelete.setOnClickListener(v -> {
            String idStr = etId.getText().toString().trim();
            if (idStr.isEmpty()) {
                Toast.makeText(this, "Enter ID to delete",
                    Toast.LENGTH_SHORT).show();
                return;
            }
            int rows = db.deleteRecord(Integer.parseInt(idStr));
            tvOutput.setText(rows > 0
                ? "✅ Deleted record with ID " + idStr
                : "❌ No record found with ID " + idStr);
            etId.setText("");
        });
    }
}
