package com.disney.wdpro.hansel;

import android.content.ContentValues;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
class GretelContract {
    private static final String KEY_APP_NAME = "app_name";
    private static final String KEY_CATEGORY = "category";
    private static final String KEY_LEVEL = "level";
    private static final String KEY_VALUE = "value";

    GretelContract() {
    }

    static ContentValues wrap(String str, String str2, String str3, String str4) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(KEY_APP_NAME, str);
        contentValues.put(KEY_LEVEL, str2);
        contentValues.put(KEY_CATEGORY, str3);
        contentValues.put(KEY_VALUE, str4);
        return contentValues;
    }
}
