package p004b7;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a {
    private long a;
    private String b;
    private byte[] c;
    private Date d;
    private Date e;

    public a() {
        this.e = new Date();
        this.d = new Date(this.e.getTime() + 86400000);
    }

    public static void a(SQLiteDatabase sQLiteDatabase, Date date) {
        sQLiteDatabase.delete("aes_key", "co<?", new String[]{String.valueOf(date.getTime())});
    }

    public static a b(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorQuery = sQLiteDatabase.query("aes_key", null, "mac=?", new String[]{str}, null, null, null);
        a aVar = cursorQuery.moveToNext() ? new a(cursorQuery) : null;
        cursorQuery.close();
        return aVar;
    }

    public Date c() {
        return this.e;
    }

    public byte[] d() {
        return this.c;
    }

    public String e() {
        return this.b;
    }

    public void f(SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("mac", this.b);
        contentValues.put("key", this.c);
        contentValues.put("co", Long.valueOf(this.d.getTime()));
        contentValues.put("created", Long.valueOf(this.e.getTime()));
        sQLiteDatabase.insert("aes_key", null, contentValues);
    }

    public void g(Date date) {
        this.d = date;
    }

    public void h(byte[] bArr) {
        this.c = bArr;
    }

    public void i(String str) {
        this.b = str;
    }

    public void j(SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("mac", this.b);
        contentValues.put("key", this.c);
        contentValues.put("co", Long.valueOf(this.d.getTime()));
        contentValues.put("created", Long.valueOf(this.e.getTime()));
        sQLiteDatabase.update("aes_key", contentValues, "mac=?", new String[]{this.b});
    }

    public a(Cursor cursor) {
        this.a = cursor.getLong(cursor.getColumnIndex("_id"));
        this.b = cursor.getString(cursor.getColumnIndex("mac"));
        this.c = cursor.getBlob(cursor.getColumnIndex("key"));
        this.d = new Date(cursor.getLong(cursor.getColumnIndex("co")));
        this.e = new Date(cursor.getLong(cursor.getColumnIndex("created")));
    }
}
