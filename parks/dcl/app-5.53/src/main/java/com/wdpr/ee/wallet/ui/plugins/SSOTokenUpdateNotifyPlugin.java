package com.wdpr.ee.wallet.ui.plugins;

import com.wdpr.ee.ra.rahybrid.WebMessageSender;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SSOTokenUpdateNotifyPlugin extends Plugin implements WebMessageSendable {
    private WebMessageSender messageSender;

    public SSOTokenUpdateNotifyPlugin(PluginConfig config) {
        super(config);
    }

    public void tokenUpdateNotify(String text) {
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            webMessageSender.send("RenewAuthToken", new String[]{text});
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "SSOTokenUpdateNotifyPlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable
    public void setMessageSender(WebMessageSender messageSender) {
        this.messageSender = messageSender;
    }
}
