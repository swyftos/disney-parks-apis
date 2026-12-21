package com.go.disney.disneycruise.fcm;

import android.content.SharedPreferences;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FcmTokenData {
    private final SharedPreferences sharedPreferences;

    @Inject
    public FcmTokenData(@Named("tokenManager") SharedPreferences sharedPreferences) {
        this.sharedPreferences = sharedPreferences;
    }

    public void setToken(String str) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString("firebase_token", str);
        editorEdit.apply();
    }

    public String getToken() {
        return this.sharedPreferences.getString("firebase_token", "");
    }

    public boolean isFailSwitchActive() {
        return this.sharedPreferences.getBoolean("failSwitchMode", false);
    }

    public void setId(String str) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString("firebase_id", str);
        editorEdit.apply();
    }

    public String getId() {
        return this.sharedPreferences.getString("firebase_id", "");
    }
}
