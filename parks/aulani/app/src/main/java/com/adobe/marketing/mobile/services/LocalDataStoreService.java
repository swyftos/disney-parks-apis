package com.adobe.marketing.mobile.services;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class LocalDataStoreService implements DataStoring {
    private static final String TAG = "LocalDataStoreService";

    LocalDataStoreService() {
    }

    @Override // com.adobe.marketing.mobile.services.DataStoring
    public NamedCollection getNamedCollection(String str) {
        if (str == null || str.isEmpty()) {
            Log.error(ServiceConstants.LOG_TAG, TAG, String.format("Failed to create an instance of NamedCollection with name - %s: the collection name is null or empty.", str), new Object[0]);
            return null;
        }
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null) {
            Log.error(ServiceConstants.LOG_TAG, TAG, String.format("Failed to create an instance of NamedCollection with name - %s: the ApplicationContext is null", str), new Object[0]);
            return null;
        }
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(str, 0);
        SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
        if (sharedPreferences == null || editorEdit == null) {
            Log.error(ServiceConstants.LOG_TAG, TAG, "Failed to create a valid SharedPreferences object or SharedPreferences.Editor object", new Object[0]);
            return null;
        }
        return new SharedPreferencesNamedCollection(sharedPreferences, editorEdit);
    }
}
