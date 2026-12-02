package com.wdpr.ee.ra.rahybrid.plugin.cookie;

import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.CookieInjectable;
import java.net.HttpCookie;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
public class CookiePlugin extends Plugin implements CookieInjectable {
    private List<HttpCookie> cookies;

    public CookiePlugin(PluginConfig pluginConfig, List<HttpCookie> list) {
        super(pluginConfig);
        this.cookies = list;
    }

    public CookiePlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        this.cookies = null;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "CookiePlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.CookieInjectable
    public List<HttpCookie> getCookies() {
        return this.cookies;
    }

    public void setCookies(List<HttpCookie> list) {
        this.cookies = list;
    }
}
