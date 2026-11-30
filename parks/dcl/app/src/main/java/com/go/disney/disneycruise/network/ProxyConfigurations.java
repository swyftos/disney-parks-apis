package com.go.disney.disneycruise.network;

import android.content.SharedPreferences;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes5.dex */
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
