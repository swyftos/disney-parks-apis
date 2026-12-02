package com.wdpr.ee.wallet.ui.plugins;

import com.wdpr.ee.ra.rahybrid.WebMessageSender;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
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
