package com.wdpr.ee.wallet.ui.plugins;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.WebMessageSender;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable;
import com.wdpr.ee.wallet.ui.activities.WalletHybridActivity;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class WalletModalSendMessagePlugin extends Plugin implements WebMessageSendable {
    private static final String TAG = WalletHybridActivity.class.getSimpleName();
    private WebMessageSender messageSender;

    public WalletModalSendMessagePlugin(PluginConfig config) {
        super(config);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "WalletModalSendMessagePlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable
    public void setMessageSender(WebMessageSender messageSender) {
        this.messageSender = messageSender;
    }

    public void sendModalResponse(String text) {
        LogInstrumentation.d(TAG, "Wallet Modal Sending Response to Web");
        this.messageSender.send("NativeResponse", new String[]{text});
    }
}
