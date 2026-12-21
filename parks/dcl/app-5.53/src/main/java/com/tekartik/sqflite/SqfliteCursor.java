package com.tekartik.sqflite;

import android.database.Cursor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SqfliteCursor {
    final Cursor cursor;
    final int cursorId;
    final int pageSize;

    public SqfliteCursor(int i, int i2, Cursor cursor) {
        this.cursorId = i;
        this.pageSize = i2;
        this.cursor = cursor;
    }
}
