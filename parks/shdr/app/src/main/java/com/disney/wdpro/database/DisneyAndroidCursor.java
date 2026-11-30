package com.disney.wdpro.database;

import android.database.Cursor;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DisneyAndroidCursor implements DisneyCursor {
    private Cursor cursor;

    public DisneyAndroidCursor(Cursor cursor) {
        this.cursor = (Cursor) Preconditions.checkNotNull(cursor);
    }

    @Override // com.disney.wdpro.database.DisneyCursor
    public void close() {
        this.cursor.close();
    }

    @Override // com.disney.wdpro.database.DisneyCursor
    public int getColumnIndex(String str) {
        return this.cursor.getColumnIndex(str);
    }

    @Override // com.disney.wdpro.database.DisneyCursor
    public int getCount() {
        return this.cursor.getCount();
    }

    @Override // com.disney.wdpro.database.DisneyCursor
    public String getString(int i) {
        return this.cursor.getString(i);
    }

    @Override // com.disney.wdpro.database.DisneyCursor
    public boolean moveToNext() {
        return this.cursor.moveToNext();
    }
}
