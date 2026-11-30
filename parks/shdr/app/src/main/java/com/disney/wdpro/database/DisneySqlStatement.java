package com.disney.wdpro.database;

import com.disney.wdpro.database.schema.Column;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface DisneySqlStatement {
    void bindDouble(Column column, double d);

    void bindLong(int i, long j);

    void bindLong(Column column, long j);

    void bindString(int i, String str);

    void bindString(Column column, String str);

    void bindStringOrNull(Column column, String str);

    void clearBindings();

    void execute();
}
