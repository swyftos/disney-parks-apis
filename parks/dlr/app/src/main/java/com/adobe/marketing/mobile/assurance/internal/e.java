package com.adobe.marketing.mobile.assurance.internal;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class e {
    private final SharedPreferences a;

    e(Context context) {
        this.a = context == null ? null : context.getSharedPreferences("com.adobe.assurance.preferences", 0);
    }

    String a() {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            return sharedPreferences.getString("reconnection.url", null);
        }
        ld.t.b("Assurance", "AssuranceConnectionDataStore", "Unable to get connection URL from persistence, SharedPreference instance is null", new Object[0]);
        return null;
    }

    void b(String str) {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null) {
            ld.t.b("Assurance", "AssuranceConnectionDataStore", "Unable to get connection URL from persistence, SharedPreference instance is null", new Object[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (editorEdit == null) {
            ld.t.b("Assurance", "AssuranceConnectionDataStore", "Unable to get connection URL from persistence, SharedPreference Editor instance is null", new Object[0]);
            return;
        }
        ld.t.e("Assurance", "AssuranceConnectionDataStore", "Session URL stored is:" + str, new Object[0]);
        editorEdit.putString("reconnection.url", str);
        editorEdit.apply();
    }
}
