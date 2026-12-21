package com.disney.cruise.disneycruise.cache;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.cruise.disneycruise.DclApplication;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SignaturesValidatorCache extends SharedPreferencesCache<Boolean> {
    private static SignaturesValidatorCache INSTANCE;

    public static SignaturesValidatorCache getInstance() {
        return getInstance(DclApplication.getInstance());
    }

    public static SignaturesValidatorCache getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = new SignaturesValidatorCache(context.getApplicationContext(), "signaturesValidator");
        }
        return INSTANCE;
    }

    private SignaturesValidatorCache(Context context, String name) {
        super(context, name);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.cruise.disneycruise.cache.SharedPreferencesCache
    public Boolean onLoadData(SharedPreferences prefs) {
        return Boolean.valueOf(prefs.getBoolean("haveSignaturesFetched", false));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.cruise.disneycruise.cache.SharedPreferencesCache
    public void onSaveData(SharedPreferences prefs, Boolean signaturesFetched) {
        prefs.edit().putBoolean("haveSignaturesFetched", signaturesFetched.booleanValue()).apply();
    }

    @Override // com.disney.cruise.disneycruise.cache.SharedPreferencesCache
    public void clear() {
        super.clear();
        this.prefs.edit().clear().apply();
    }
}
