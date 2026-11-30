package com.disney.wdpro.database;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface DisneyDatabase {
    void beginTransaction();

    DisneySqlStatement compileStatement(String str);

    int delete(String str, String str2, String... strArr);

    void endTransaction();

    void execSQL(String str, String[] strArr);

    boolean inTransaction();

    DisneyCursor rawQuery(String str, String... strArr);

    void setTransactionSuccessful();
}
