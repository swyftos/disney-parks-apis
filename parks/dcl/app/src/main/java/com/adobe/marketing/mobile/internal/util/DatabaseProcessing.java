package com.adobe.marketing.mobile.internal.util;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
@FunctionalInterface
public interface DatabaseProcessing {
    boolean execute(SQLiteDatabase sQLiteDatabase);
}
