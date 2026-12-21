package com.miwa.alv2core.ble;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class d extends X6.b {
    public d(Cursor cursor) {
        super(cursor);
    }

    public static d y(SQLiteDatabase sQLiteDatabase, long j10) {
        d dVar;
        Cursor cursorQuery = sQLiteDatabase.query("alv2_key", null, "_id=?", new String[]{String.valueOf(j10)}, null, null, null);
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
        return this.f13173c;
    }

    public byte[] B() {
        return this.f13174d;
    }

    public byte[] C() {
        return this.f13175e;
    }

    @Override // X6.b
    public byte[] j() {
        return this.f13176f;
    }

    public byte[] z() {
        return this.f13172b;
    }
}
