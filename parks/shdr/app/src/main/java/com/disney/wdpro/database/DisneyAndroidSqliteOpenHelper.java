package com.disney.wdpro.database;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DisneyAndroidSqliteOpenHelper implements DisneySqliteOpenHelperWrapper {
    private DisneySqliteOpenHelper sqliteOpenHelper;

    public DisneyAndroidSqliteOpenHelper(DisneySqliteOpenHelper disneySqliteOpenHelper) {
        this.sqliteOpenHelper = (DisneySqliteOpenHelper) Preconditions.checkNotNull(disneySqliteOpenHelper);
    }

    @Override // com.disney.wdpro.database.DisneySqliteOpenHelperWrapper
    public DisneyDatabase getReadableDatabase() {
        return new DisneyAndroidDatabase(this.sqliteOpenHelper.getReadableDatabase());
    }

    @Override // com.disney.wdpro.database.DisneySqliteOpenHelperWrapper
    public DisneyDatabase getWritableDatabase() {
        return new DisneyAndroidDatabase(this.sqliteOpenHelper.getWritableDatabase());
    }
}
