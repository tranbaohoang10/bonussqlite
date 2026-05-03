package com.example.sqlite;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "sqlite.db";
    public static final int DATABASE_VERSION = 1;

    private Context context;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public void createDatabase() {
        SQLiteDatabase db = getWritableDatabase();
    }

    public void deleteDatabase() {
        context.deleteDatabase(DATABASE_NAME);
    }

    public void createTable() {
        SQLiteDatabase db = getWritableDatabase();
        String sqlLop = "CREATE TABLE IF NOT EXISTS tbllop (" +
                "malop TEXT PRIMARY KEY, " +
                "tenlop TEXT)";

        String sqlSinhVien = "CREATE TABLE IF NOT EXISTS tblsinhvien (" +
                "masv INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "tensv TEXT, " +
                "malop TEXT)";

        db.execSQL(sqlLop);
        db.execSQL(sqlSinhVien);
    }

    public void deleteTable(String tableName) {
        SQLiteDatabase db = getWritableDatabase();

        String sql = "DROP TABLE IF EXISTS " + tableName;

        db.execSQL(sql);
    }

    public void insertLop(String malop, String tenlop) {
        SQLiteDatabase db = getWritableDatabase();

        String sql = "INSERT INTO tbllop (malop, tenlop) VALUES (?, ?)";

        SQLiteStatement statement = db.compileStatement(sql);
        statement.bindString(1, malop);
        statement.bindString(2, tenlop);

        statement.executeInsert();
    }

    public void deleteLop(String malop) {
        SQLiteDatabase db = getWritableDatabase();

        String sql = "DELETE FROM tbllop WHERE malop = ?";

        SQLiteStatement statement = db.compileStatement(sql);
        statement.bindString(1, malop);

        statement.executeUpdateDelete();
    }

    public void updateLop(String malop, String tenlop) {
        SQLiteDatabase db = getWritableDatabase();

        String sql = "UPDATE tbllop SET tenlop = ? WHERE malop = ?";

        SQLiteStatement statement = db.compileStatement(sql);
        statement.bindString(1, tenlop);
        statement.bindString(2, malop);

        statement.executeUpdateDelete();
    }

    public String getAllLop() {
        SQLiteDatabase db = getReadableDatabase();

        String sql = "SELECT * FROM tbllop";

        Cursor cursor = db.rawQuery(sql, null);

        String result = "";

        while (cursor.moveToNext()) {
            String malop = cursor.getString(0);
            String tenlop = cursor.getString(1);

            result += "Ma lop: " + malop + "\n";
            result += "Ten lop: " + tenlop + "\n\n";
        }

        cursor.close();

        return result;
    }

    public void insertStudent(String tensv, String malop) {
        SQLiteDatabase db = getWritableDatabase();

        String sql = "INSERT INTO tblsinhvien (tensv, malop) VALUES (?, ?)";

        SQLiteStatement statement = db.compileStatement(sql);
        statement.bindString(1, tensv);
        statement.bindString(2, malop);

        statement.executeInsert();
    }

    public String getSinhVienByMaLop(String malop) {
        SQLiteDatabase db = getReadableDatabase();

        String sql = "SELECT * FROM tblsinhvien WHERE malop = ?";

        Cursor cursor = db.rawQuery(sql, new String[]{malop});

        String result = "";

        while (cursor.moveToNext()) {
            int masv = cursor.getInt(0);
            String tensv = cursor.getString(1);
            String maLop = cursor.getString(2);

            result += "Ma SV: " + masv + "\n";
            result += "Ten SV: " + tensv + "\n";
            result += "Ma lop: " + maLop + "\n\n";
        }

        cursor.close();

        return result;
    }
}
