package com.disney.wdpro.database;

import android.database.sqlite.SQLiteDatabase;
import com.google.common.base.Preconditions;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DisneyAndroidDatabase implements DisneyDatabase {
    private SQLiteDatabase database;

    public DisneyAndroidDatabase(SQLiteDatabase sQLiteDatabase) {
        this.database = (SQLiteDatabase) Preconditions.checkNotNull(sQLiteDatabase);
    }

    @Override // com.disney.wdpro.database.DisneyDatabase
    public void beginTransaction() {
        this.database.beginTransaction();
    }

    @Override // com.disney.wdpro.database.DisneyDatabase
    public DisneySqlStatement compileStatement(String str) {
        return new DisneyAndroidSqlStatement(this.database.compileStatement(str));
    }

    @Override // com.disney.wdpro.database.DisneyDatabase
    public int delete(String str, String str2, String... strArr) {
        SQLiteDatabase sQLiteDatabase = this.database;
        return sQLiteDatabase == null ? sQLiteDatabase.delete(str, str2, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, str, str2, strArr);
    }

    @Override // com.disney.wdpro.database.DisneyDatabase
    public void endTransaction() {
        this.database.endTransaction();
    }

    @Override // com.disney.wdpro.database.DisneyDatabase
    public void execSQL(String str, String[] strArr) {
        SQLiteDatabase sQLiteDatabase = this.database;
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL(str, strArr);
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str, strArr);
        }
    }

    @Override // com.disney.wdpro.database.DisneyDatabase
    public boolean inTransaction() {
        return this.database.inTransaction();
    }

    @Override // com.disney.wdpro.database.DisneyDatabase
    public DisneyCursor rawQuery(String str, String... strArr) {
        SQLiteDatabase sQLiteDatabase = this.database;
        return new DisneyAndroidCursor(sQLiteDatabase == null ? sQLiteDatabase.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str, strArr));
    }

    @Override // com.disney.wdpro.database.DisneyDatabase
    public void setTransactionSuccessful() {
        this.database.setTransactionSuccessful();
    }
}
