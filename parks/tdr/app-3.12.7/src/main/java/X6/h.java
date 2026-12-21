package X6;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f13204d = a.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f13205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f13206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f13207c;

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
        hVarA.f13206b = W6.a.i(16);
        hVarA.f13207c = W6.a.i(16);
        hVar.e(hVarA.f13206b);
        hVar.b(hVarA.f13207c);
        hVar.g(sQLiteDatabase);
        return hVarA;
    }

    public void b(byte[] bArr) {
        this.f13207c = bArr;
    }

    public byte[] c() {
        return this.f13207c;
    }

    public void e(byte[] bArr) {
        this.f13206b = bArr;
    }

    public byte[] f() {
        return this.f13206b;
    }

    public void g(SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("key", this.f13206b);
        contentValues.put("initialVector", this.f13207c);
        sQLiteDatabase.insert("key_encryption_key", null, contentValues);
    }

    public h(Cursor cursor) {
        this.f13205a = cursor.getLong(cursor.getColumnIndex("_id"));
        this.f13206b = cursor.getBlob(cursor.getColumnIndex("key"));
        this.f13207c = cursor.getBlob(cursor.getColumnIndex("initialVector"));
    }
}
