package com.miwa.alv2core.ble;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class d extends p004b7.b {
    public d(Cursor cursor) {
        super(cursor);
    }

    public static d y(SQLiteDatabase sQLiteDatabase, long j) {
        d dVar;
        Cursor cursorQuery = sQLiteDatabase.query("alv2_key", null, "_id=?", new String[]{String.valueOf(j)}, null, null, null);
        if (cursorQuery.moveToNext()) {
            dVar = new d(cursorQuery);
            dVar.a(sQLiteDatabase);
        } else {
            dVar = null;
        }
        cursorQuery.close();
        return dVar;
    }

    public byte[] A() {
        return this.c;
    }

    public byte[] B() {
        return this.d;
    }

    public byte[] C() {
        return this.e;
    }

    @Override // p004b7.b
    public byte[] j() {
        return this.f;
    }

    public byte[] z() {
        return this.b;
    }
}
