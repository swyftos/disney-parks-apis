package p004b7;

import a7.a;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class h {
    private static final String d = a.class.getSimpleName();
    private long a;
    private byte[] b;
    private byte[] c;

    public h() {
    }

    public static h a(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery = sQLiteDatabase.query("key_encryption_key", null, "_id=?", new String[]{"1"}, null, null, null);
        h hVar = cursorQuery.moveToNext() ? new h(cursorQuery) : null;
        cursorQuery.close();
        return hVar;
    }

    static h d(SQLiteDatabase sQLiteDatabase) {
        h hVar = new h();
        h hVarA = a(sQLiteDatabase);
        if (hVarA != null && hVarA.f() != null && hVarA.f().length != 0) {
            return hVarA;
        }
        if (hVarA == null) {
            hVarA = new h();
        }
        hVarA.b = a.i(16);
        hVarA.c = a.i(16);
        hVar.e(hVarA.b);
        hVar.b(hVarA.c);
        hVar.g(sQLiteDatabase);
        return hVarA;
    }

    public void b(byte[] bArr) {
        this.c = bArr;
    }

    public byte[] c() {
        return this.c;
    }

    public void e(byte[] bArr) {
        this.b = bArr;
    }

    public byte[] f() {
        return this.b;
    }

    public void g(SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("key", this.b);
        contentValues.put("initialVector", this.c);
        sQLiteDatabase.insert("key_encryption_key", null, contentValues);
    }

    public h(Cursor cursor) {
        this.a = cursor.getLong(cursor.getColumnIndex("_id"));
        this.b = cursor.getBlob(cursor.getColumnIndex("key"));
        this.c = cursor.getBlob(cursor.getColumnIndex("initialVector"));
    }
}
