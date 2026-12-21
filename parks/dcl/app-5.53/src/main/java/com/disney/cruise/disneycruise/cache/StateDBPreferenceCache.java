package com.disney.cruise.disneycruise.cache;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.cruise.disneycruise.DclApplication;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class StateDBPreferenceCache extends SharedPreferencesCache<Boolean> {
    private static StateDBPreferenceCache instance;

    public static StateDBPreferenceCache getInstance() {
        if (instance == null) {
            instance = new StateDBPreferenceCache(DclApplication.getInstance());
        }
        return instance;
    }

    public StateDBPreferenceCache(Context context) {
        super(context, "DataDBStatus");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.cruise.disneycruise.cache.SharedPreferencesCache
    public Boolean onLoadData(SharedPreferences prefs) {
        return Boolean.valueOf(prefs.getBoolean("Switch_db_state", false));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.cruise.disneycruise.cache.SharedPreferencesCache
    public void onSaveData(SharedPreferences prefs, Boolean switchDB) {
        prefs.edit().putBoolean("Switch_db_state", switchDB.booleanValue()).apply();
    }
}
