package com.adobe.marketing.mobile.assurance.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.services.Log;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class AssuranceConnectionDataStore {
    private static final String LOG_TAG = "AssuranceConnectionDataStore";
    private final SharedPreferences sharedPreferences;

    AssuranceConnectionDataStore(Context context) {
        this.sharedPreferences = context == null ? null : context.getSharedPreferences(AssuranceConstants.DataStoreKeys.DATASTORE_NAME, 0);
    }

    String getStoredConnectionURL() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            Log.error("Assurance", LOG_TAG, "Unable to get connection URL from persistence, SharedPreference instance is null", new Object[0]);
            return null;
        }
        return sharedPreferences.getString(AssuranceConstants.DataStoreKeys.SESSION_URL, null);
    }

    void saveConnectionURL(String str) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            Log.error("Assurance", LOG_TAG, "Unable to get connection URL from persistence, SharedPreference instance is null", new Object[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (editorEdit == null) {
            Log.error("Assurance", LOG_TAG, "Unable to get connection URL from persistence, SharedPreference Editor instance is null", new Object[0]);
            return;
        }
        Log.trace("Assurance", LOG_TAG, "Session URL stored is:" + str, new Object[0]);
        editorEdit.putString(AssuranceConstants.DataStoreKeys.SESSION_URL, str);
        editorEdit.apply();
    }
}
