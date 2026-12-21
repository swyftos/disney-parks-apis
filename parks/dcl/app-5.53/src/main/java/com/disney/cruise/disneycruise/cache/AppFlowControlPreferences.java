package com.disney.cruise.disneycruise.cache;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AppFlowControlPreferences {
    private static AppFlowControlPreferences instance;
    private SharedPreferences preferences;

    private AppFlowControlPreferences(Context context) {
        this.preferences = context.getSharedPreferences("appFlowControl", 0);
    }

    public static void init(Context context) {
        instance = new AppFlowControlPreferences(context.getApplicationContext());
    }

    public static AppFlowControlPreferences getInstance() {
        AppFlowControlPreferences appFlowControlPreferences = instance;
        if (appFlowControlPreferences != null) {
            return appFlowControlPreferences;
        }
        throw new RuntimeException("Did you forget to call init?");
    }

    public void clear() {
        this.preferences.edit().clear().commit();
    }

    public boolean shouldShowRemovePlanDialog() {
        return this.preferences.getBoolean("unfavoriteAlertShown", true);
    }

    public void setShowRemovePlanDialog(boolean showRemovePlanDialog) {
        this.preferences.edit().putBoolean("unfavoriteAlertShown", showRemovePlanDialog).apply();
    }

    public void setPrefsKeyAssemblyModelName(String name) {
        this.preferences.edit().putString("assemblyModelVersion", name).apply();
    }

    public void setPrefsKeyAssemblyModelChecksum(String checksum) {
        this.preferences.edit().putString("assemblyModelChecksum", checksum).apply();
    }

    public String getPrefsKeyAssemblyModelChecksum() {
        return this.preferences.getString("assemblyModelChecksum", "");
    }

    public void setPrefsKeyAssemblyModelEtag(String etag) {
        this.preferences.edit().putString("assemblyModelEtag", etag).apply();
    }

    public String getPrefsKeyAssemblyModelEtag() {
        return this.preferences.getString("assemblyModelEtag", null);
    }

    public void shouldDownloadModelByStatus(boolean status) {
        this.preferences.edit().putBoolean("shouldDownloadModelByStatus", status).apply();
    }

    public boolean shouldDownloadModelByStatus() {
        return this.preferences.getBoolean("shouldDownloadModelByStatus", true);
    }
}
