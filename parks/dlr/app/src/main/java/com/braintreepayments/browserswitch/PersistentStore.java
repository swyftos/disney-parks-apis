package com.braintreepayments.browserswitch;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class PersistentStore {
    static final String PREFERENCES_KEY = "com.braintreepayament.browserswitch.persistentstore";

    PersistentStore() {
    }

    static String get(String str, Context context) {
        return context.getApplicationContext().getSharedPreferences(PREFERENCES_KEY, 0).getString(str, null);
    }

    static void put(String str, String str2, Context context) {
        context.getApplicationContext().getSharedPreferences(PREFERENCES_KEY, 0).edit().putString(str, str2).apply();
    }

    static void remove(String str, Context context) {
        context.getApplicationContext().getSharedPreferences(PREFERENCES_KEY, 0).edit().remove(str).apply();
    }
}
