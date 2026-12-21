package com.disney.cruise.disneycruise.cache;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.cruise.disneycruise.DclApplication;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ContentETagCache extends SharedPreferencesCache<String> {
    private static ContentETagCache INSTANCE;

    public static ContentETagCache getInstance() {
        return getInstance(DclApplication.getInstance());
    }

    public static ContentETagCache getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = new ContentETagCache(context.getApplicationContext(), "contentETagCache");
        }
        return INSTANCE;
    }

    private ContentETagCache(Context context, String name) {
        super(context, name);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.cruise.disneycruise.cache.SharedPreferencesCache
    public String onLoadData(SharedPreferences prefs) {
        return prefs.getString("contentETag", null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.cruise.disneycruise.cache.SharedPreferencesCache
    public void onSaveData(SharedPreferences prefs, String s) {
        prefs.edit().putString("contentETag", s).apply();
    }

    @Override // com.disney.cruise.disneycruise.cache.SharedPreferencesCache
    public void clear() {
        super.clear();
        this.prefs.edit().clear().apply();
    }
}
