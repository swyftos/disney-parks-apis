package com.wdpr.ee.wallet.ui.plugins;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.WebMessageSender;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable;
import com.wdpr.ee.wallet.ui.activities.WalletHybridActivity;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class WalletHybridSendMessagePlugin extends Plugin implements WebMessageSendable {
    private static final String b = WalletHybridActivity.class.getSimpleName();
    private WebMessageSender a;

    public WalletHybridSendMessagePlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
    }

    public void a(String str, String str2) {
        LogInstrumentation.d(b, "Wallet Hybrid Sending Response to Web");
        this.a.send(str, new String[]{str2});
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "WalletHybridSendMessagePlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable
    public WebMessageSender getMessageSender() {
        return this.a;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable
    public void setMessageSender(WebMessageSender webMessageSender) {
        this.a = webMessageSender;
    }
}
