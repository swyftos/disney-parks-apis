package com.go.disney.disneycruise.settings;

import android.content.SharedPreferences;
import com.google.android.gms.tagmanager.Container;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
public class DclSettings {
    private final SharedPreferences prefs;
    private final RemoteGtmKeysRepeatingStore remoteGtmKeysRepeatingStore;

    @Inject
    public DclSettings(@Named("dclSettings") SharedPreferences sharedPreferences, RemoteGtmKeysRepeatingStore remoteGtmKeysRepeatingStore) {
        this.prefs = sharedPreferences;
        this.remoteGtmKeysRepeatingStore = remoteGtmKeysRepeatingStore;
    }

    @Deprecated
    public void putGtmValues(Container container) {
        if (getValuesAlreadyWrittenByConfig()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        for (GtmSetting gtmSetting : GtmSetting.values()) {
            if (gtmSetting != GtmSetting.STATIC_ENV_TOGGLE) {
                String string = container.getString(gtmSetting.code);
                if (!string.isEmpty()) {
                    this.remoteGtmKeysRepeatingStore.putSetting(gtmSetting.code, string);
                    editorEdit.putString(gtmSetting.code, string);
                }
            }
        }
        editorEdit.apply();
    }

    public String getSetting(String str, String str2) {
        return this.prefs.getString(str, str2);
    }

    public void putSetting(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public void putBoolean(String str, Boolean bool) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putBoolean(str, bool.booleanValue());
        editorEdit.apply();
    }

    public Boolean getBoolean(String str, Boolean bool) {
        return Boolean.valueOf(this.prefs.getBoolean(str, bool.booleanValue()));
    }

    public void putSettings(Map<String, String> map) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            editorEdit.putString(entry.getKey(), entry.getValue());
        }
        editorEdit.apply();
        setValuesAlreadyWrittenByConfig();
    }

    private boolean getValuesAlreadyWrittenByConfig() {
        return this.prefs.getBoolean("prefs_already_written_by_Config", false);
    }

    private void setValuesAlreadyWrittenByConfig() {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putBoolean("prefs_already_written_by_Config", true);
        editorEdit.apply();
    }
}
