package com.go.disney.disneycruise.onboard.eservices.cache;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RoomServiceSettings {
    static final String PREFS_KEY_INFO_ACKNOWLEDGED = "takeoverIsAcknowledged";
    public static final String PREFS_NAME = "roomServicesSettings";
    private final SharedPreferences sharedPreferences;

    public RoomServiceSettings(SharedPreferences sharedPreferences) {
        this.sharedPreferences = sharedPreferences;
    }

    public void clear() {
        this.sharedPreferences.edit().clear().apply();
    }

    public boolean isInfoAcknowledged() {
        return this.sharedPreferences.getBoolean(PREFS_KEY_INFO_ACKNOWLEDGED, false);
    }

    public void setInfoAcknowledged() {
        this.sharedPreferences.edit().putBoolean(PREFS_KEY_INFO_ACKNOWLEDGED, true).apply();
    }
}
