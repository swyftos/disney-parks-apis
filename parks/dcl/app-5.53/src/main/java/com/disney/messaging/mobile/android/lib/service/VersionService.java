package com.disney.messaging.mobile.android.lib.service;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.messaging.mobile.android.lib.config.ContextProvider;
import com.disney.messaging.mobile.android.lib.util.DeviceDataUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class VersionService {
    private Context context;
    private String PROFILE_PREFS = "PROFILE_PREFS";
    private String APP_VERSION_CONCAT = "-appVersion";
    private String OS_VERSION_CONCAT = "-OSVersion";

    public VersionService(ContextProvider contextProvider) {
        this.context = contextProvider.getApplicationContext();
    }

    public void saveVersionForProfile(String str) {
        String appVersion = DeviceDataUtils.getAppVersion(this.context);
        String oSVersion = DeviceDataUtils.getOSVersion();
        SharedPreferences.Editor editorEdit = getSharedPreferencesForProfile().edit();
        editorEdit.putString(str + this.APP_VERSION_CONCAT, appVersion);
        editorEdit.putString(str + this.OS_VERSION_CONCAT, oSVersion);
        editorEdit.apply();
    }

    private SharedPreferences getSharedPreferencesForProfile() {
        return this.context.getSharedPreferences(this.PROFILE_PREFS, 0);
    }
}
