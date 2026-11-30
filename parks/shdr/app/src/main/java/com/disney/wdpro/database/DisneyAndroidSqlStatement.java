package com.disney.wdpro.database;

import android.database.sqlite.SQLiteStatement;
import com.disney.wdpro.database.schema.Column;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DisneyAndroidSqlStatement implements DisneySqlStatement {
    private SQLiteStatement statement;

    public DisneyAndroidSqlStatement(SQLiteStatement sQLiteStatement) {
        this.statement = (SQLiteStatement) Preconditions.checkNotNull(sQLiteStatement);
    }

    @Override // com.disney.wdpro.database.DisneySqlStatement
    public void bindDouble(Column column, double d) {
        this.statement.bindDouble(column.getColumnIndexForBinding(), d);
    }

    @Override // com.disney.wdpro.database.DisneySqlStatement
    public void bindLong(int i, long j) {
        this.statement.bindLong(i, j);
    }

    @Override // com.disney.wdpro.database.DisneySqlStatement
    public void bindLong(Column column, long j) {
        this.statement.bindLong(column.getColumnIndexForBinding(), j);
    }

    @Override // com.disney.wdpro.database.DisneySqlStatement
    public void bindString(int i, String str) {
        this.statement.bindString(i, str);
    }

    @Override // com.disney.wdpro.database.DisneySqlStatement
    public void bindString(Column column, String str) {
        bindString(column.getColumnIndexForBinding(), str);
    }

    @Override // com.disney.wdpro.database.DisneySqlStatement
    public void bindStringOrNull(Column column, String str) {
        if (Strings.isNullOrEmpty(str)) {
            this.statement.bindNull(column.getColumnIndexForBinding());
        } else {
            bindString(column, str);
        }
    }

    @Override // com.disney.wdpro.database.DisneySqlStatement
    public void clearBindings() {
        this.statement.clearBindings();
    }

    @Override // com.disney.wdpro.database.DisneySqlStatement
    public void execute() {
        this.statement.execute();
    }
}
