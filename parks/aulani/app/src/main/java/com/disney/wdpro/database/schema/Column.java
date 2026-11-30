package com.disney.wdpro.database.schema;

import android.database.Cursor;
import java.util.Locale;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Column {
    private String columnName;
    private int index;
    private String tableName;
    private String type;

    Column(String str, String str2, String str3, int i) {
        this.tableName = str;
        this.columnName = str2;
        this.index = i;
        this.type = str3;
    }

    public String getColumnName() {
        return this.columnName;
    }

    public int getColumnIndexForBinding() {
        return this.index;
    }

    public String getQualifiedColumnName() {
        return String.format(Locale.US, "%s.%s", this.tableName, this.columnName);
    }

    public String getQualifiedAltColumnName() {
        return String.format(Locale.US, "%s_%s", this.tableName, this.columnName);
    }

    public String getColumnType() {
        return this.type;
    }

    public String getString(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex(getColumnName()));
    }

    public Double getDouble(Cursor cursor) {
        return Double.valueOf(cursor.getDouble(cursor.getColumnIndex(getColumnName())));
    }

    public Long getLong(Cursor cursor) {
        return Long.valueOf(cursor.getLong(cursor.getColumnIndex(getColumnName())));
    }
}
