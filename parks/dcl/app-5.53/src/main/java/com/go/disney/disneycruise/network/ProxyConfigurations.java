package com.go.disney.disneycruise.network;

import android.content.SharedPreferences;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ProxyConfigurations {
    private final SharedPreferences prefs;

    @Inject
    public ProxyConfigurations(@Named("proxySecretSettings") SharedPreferences sharedPreferences) {
        this.prefs = sharedPreferences;
    }

    public boolean isProxyEnable() {
        return this.prefs.getBoolean("enableProxy", false);
    }

    public String getProxyIP() {
        return this.prefs.getString("proxyIP", "0");
    }

    public int getProxyPort() {
        String string = this.prefs.getString("proxyPort", "0");
        return Integer.parseInt(string.isEmpty() ? "0" : string);
    }
}
