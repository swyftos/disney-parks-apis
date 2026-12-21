package com.wdpr.ee.ra.rahybrid.plugin.header;

import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.HTTPHeaderInjectable;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class HTTPHeaderPlugin extends Plugin implements HTTPHeaderInjectable {
    private Map<String, String> httpHeaders;

    public HTTPHeaderPlugin(PluginConfig pluginConfig, Map<String, String> map) {
        super(pluginConfig);
        this.httpHeaders = map;
    }

    public HTTPHeaderPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        this.httpHeaders = null;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "HTTPHeaderPlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.HTTPHeaderInjectable
    public Map<String, String> getHTTPHeaders() {
        return this.httpHeaders;
    }

    public void setHTTPHeaders(Map<String, String> map) {
        this.httpHeaders = map;
    }
}
