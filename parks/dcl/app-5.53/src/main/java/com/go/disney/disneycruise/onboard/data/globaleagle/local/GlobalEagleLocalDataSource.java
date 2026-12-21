package com.go.disney.disneycruise.onboard.data.globaleagle.local;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GlobalEagleLocalDataSource {
    public static final String PREFS_FILE_NAME = "globalEaglePreferences";
    static final String PREFS_KEY_GE_STATE = "globalEagleState";
    static final String PREFS_KEY_MAC_REGISTERED = "macRegistered";
    private final SharedPreferences preferences;

    public GlobalEagleLocalDataSource(SharedPreferences preferences) {
        this.preferences = preferences;
    }

    public void setMacRegistered(boolean registered) {
        this.preferences.edit().putBoolean(PREFS_KEY_MAC_REGISTERED, registered).apply();
    }

    public boolean isMacRegistered() {
        return this.preferences.getBoolean(PREFS_KEY_MAC_REGISTERED, false);
    }

    public void clear() {
        this.preferences.edit().clear().commit();
    }

    public synchronized void setGlobalEagleState(final int globalEagleState) {
        this.preferences.edit().putInt(PREFS_KEY_GE_STATE, globalEagleState).apply();
    }

    public synchronized int getGlobalEagleState() {
        return this.preferences.getInt(PREFS_KEY_GE_STATE, 0);
    }
}
