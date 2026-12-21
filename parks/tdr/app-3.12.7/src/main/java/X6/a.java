package X6;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f13166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f13167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f13168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Date f13169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Date f13170e;

    public a() {
        this.f13170e = new Date();
        this.f13169d = new Date(this.f13170e.getTime() + 86400000);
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
        return this.f13170e;
    }

    public byte[] d() {
        return this.f13168c;
    }

    public String e() {
        return this.f13167b;
    }

    public void f(SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("mac", this.f13167b);
        contentValues.put("key", this.f13168c);
        contentValues.put("co", Long.valueOf(this.f13169d.getTime()));
        contentValues.put("created", Long.valueOf(this.f13170e.getTime()));
        sQLiteDatabase.insert("aes_key", null, contentValues);
    }

    public void g(Date date) {
        this.f13169d = date;
    }

    public void h(byte[] bArr) {
        this.f13168c = bArr;
    }

    public void i(String str) {
        this.f13167b = str;
    }

    public void j(SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("mac", this.f13167b);
        contentValues.put("key", this.f13168c);
        contentValues.put("co", Long.valueOf(this.f13169d.getTime()));
        contentValues.put("created", Long.valueOf(this.f13170e.getTime()));
        sQLiteDatabase.update("aes_key", contentValues, "mac=?", new String[]{this.f13167b});
    }

    public a(Cursor cursor) {
        this.f13166a = cursor.getLong(cursor.getColumnIndex("_id"));
        this.f13167b = cursor.getString(cursor.getColumnIndex("mac"));
        this.f13168c = cursor.getBlob(cursor.getColumnIndex("key"));
        this.f13169d = new Date(cursor.getLong(cursor.getColumnIndex("co")));
        this.f13170e = new Date(cursor.getLong(cursor.getColumnIndex("created")));
    }
}
