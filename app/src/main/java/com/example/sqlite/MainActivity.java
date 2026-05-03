package com.example.sqlite;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    DatabaseHelper databaseHelper;

    Button btnCreateDatabase, btnDeleteDatabase, btnCreateTable;
    Button btnDeleteTable, btnInsertLop, btnDeleteLop, btnUpdateLop;
    Button btnQueryLop, btnInsertStudent, btnQueryStudent;

    EditText edtTableName;
    EditText edtInsertMaLop, edtInsertTenLop;
    EditText edtDeleteMaLop;
    EditText edtUpdateMaLop, edtUpdateTenLop;
    EditText edtTenSinhVien, edtMaLopSinhVien;
    EditText edtQueryMaLop;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        databaseHelper = new DatabaseHelper(this);

        btnCreateDatabase = findViewById(R.id.btnCreateDatabase);
        btnDeleteDatabase = findViewById(R.id.btnDeleteDatabase);
        btnCreateTable = findViewById(R.id.btnCreateTable);

        btnDeleteTable = findViewById(R.id.btnDeleteTable);
        btnInsertLop = findViewById(R.id.btnInsertLop);
        btnDeleteLop = findViewById(R.id.btnDeleteLop);
        btnUpdateLop = findViewById(R.id.btnUpdateLop);
        btnQueryLop = findViewById(R.id.btnQueryLop);
        btnInsertStudent = findViewById(R.id.btnInsertStudent);
        btnQueryStudent = findViewById(R.id.btnQueryStudent);

        edtTableName = findViewById(R.id.edtTableName);

        edtInsertMaLop = findViewById(R.id.edtInsertMaLop);
        edtInsertTenLop = findViewById(R.id.edtInsertTenLop);

        edtDeleteMaLop = findViewById(R.id.edtDeleteMaLop);

        edtUpdateMaLop = findViewById(R.id.edtUpdateMaLop);
        edtUpdateTenLop = findViewById(R.id.edtUpdateTenLop);

        edtTenSinhVien = findViewById(R.id.edtTenSinhVien);
        edtMaLopSinhVien = findViewById(R.id.edtMaLopSinhVien);

        edtQueryMaLop = findViewById(R.id.edtQueryMaLop);

        btnCreateDatabase.setOnClickListener(v -> {
            databaseHelper.createDatabase();
            showToast("Đã tạo database");
        });

        btnDeleteDatabase.setOnClickListener(v -> {
            databaseHelper.close();
            databaseHelper.deleteDatabase();
            databaseHelper = new DatabaseHelper(this);
            showToast("Đã xóa database");
        });
        btnCreateTable.setOnClickListener(v -> {
            databaseHelper.createTable();
            showToast("Đã tạo bảng");
        });

        btnDeleteTable.setOnClickListener(v -> {
            String tableName = edtTableName.getText().toString();

            databaseHelper.deleteTable(tableName);

            showToast("Đã xóa bảng: " + tableName);
            edtTableName.setText("");
        });

        btnInsertLop.setOnClickListener(v -> {
            String malop = edtInsertMaLop.getText().toString();
            String tenlop = edtInsertTenLop.getText().toString();

            databaseHelper.insertLop(malop, tenlop);

            showToast("Đã thêm lớp");

            edtInsertMaLop.setText("");
            edtInsertTenLop.setText("");
        });

        btnDeleteLop.setOnClickListener(v -> {
            String malop = edtDeleteMaLop.getText().toString();

            databaseHelper.deleteLop(malop);

            showToast("Đã xóa lớp: " + malop);
            edtDeleteMaLop.setText("");
        });

        btnUpdateLop.setOnClickListener(v -> {
            String malop = edtUpdateMaLop.getText().toString();
            String tenlop = edtUpdateTenLop.getText().toString();

            databaseHelper.updateLop(malop, tenlop);

            showToast("Đã cập nhật lớp");

            edtUpdateMaLop.setText("");
            edtUpdateTenLop.setText("");
        });

        btnQueryLop.setOnClickListener(v -> {
            String result = databaseHelper.getAllLop();
            showDialog("Danh sách lớp", result);
        });

        btnInsertStudent.setOnClickListener(v -> {
            String tensv = edtTenSinhVien.getText().toString();
            String malop = edtMaLopSinhVien.getText().toString();

            databaseHelper.insertStudent(tensv, malop);

            showToast("Đã thêm sinh viên");

            edtTenSinhVien.setText("");
            edtMaLopSinhVien.setText("");
        });

        btnQueryStudent.setOnClickListener(v -> {
            String malop = edtQueryMaLop.getText().toString();

            String result = databaseHelper.getSinhVienByMaLop(malop);

            showDialog("Danh sách sinh viên", result);

            edtQueryMaLop.setText("");
        });
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
    private void showDialog(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}