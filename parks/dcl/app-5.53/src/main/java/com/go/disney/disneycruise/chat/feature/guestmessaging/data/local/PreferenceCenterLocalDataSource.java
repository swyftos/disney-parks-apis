package com.go.disney.disneycruise.chat.feature.guestmessaging.data.local;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PreferenceCenterLocalDataSource {
    private SharedPreferences sharedPreferences;

    public PreferenceCenterLocalDataSource(SharedPreferences sharedPreferences) {
        this.sharedPreferences = sharedPreferences;
    }

    public boolean isPreferenceCenterTutorialAcknowledged() {
        return this.sharedPreferences.getBoolean("preferenceCenterTutorialAcknowledged", false);
    }

    public void setPreferenceCenterTutorialAcknowledged() {
        this.sharedPreferences.edit().putBoolean("preferenceCenterTutorialAcknowledged", true).apply();
    }

    public void setPreferenceCenterTutorialBeingPresented(boolean isBeingPresented) {
        this.sharedPreferences.edit().putBoolean("preferenceCenterTutorialBeingPresented", isBeingPresented).apply();
    }

    public boolean isPreferenceCenterTutorialBeingPresented() {
        return this.sharedPreferences.getBoolean("preferenceCenterTutorialBeingPresented", false);
    }
}
