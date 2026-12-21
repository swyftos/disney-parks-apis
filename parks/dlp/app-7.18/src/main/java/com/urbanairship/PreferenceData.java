package com.urbanairship;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Entity(tableName = "preferences")
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class PreferenceData {

    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "_id")
    protected String _id;

    @ColumnInfo(name = "value")
    protected String value;

    public PreferenceData(@NonNull String str, String str2) {
        this._id = str;
        this.value = str2;
    }

    @Ignore
    public String getKey() {
        return this._id;
    }

    @Ignore
    public String getValue() {
        return this.value;
    }
}
