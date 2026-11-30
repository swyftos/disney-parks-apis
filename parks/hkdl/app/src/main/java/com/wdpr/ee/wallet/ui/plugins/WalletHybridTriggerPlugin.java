package com.wdpr.ee.wallet.ui.plugins;

import android.app.Activity;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import com.wdpr.ee.wallet.ui.activities.WalletHybridActivity;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class WalletHybridTriggerPlugin extends Plugin implements WebMessageReceivable {
    private static final String e = WalletHybridActivity.class.getSimpleName();
    public WalletHybridSendMessagePlugin a;
    public HybridCoordinator b;
    public Activity c;
    private Map<String, CallbackHandler> d;

    class a extends CallbackHandler<String> {
        a() {
        }

        @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler, com.wdpr.ee.ra.rahybrid.ICallbackHandler
        public void onMessage(String str, String str2) {
            WalletHybridTriggerPlugin walletHybridTriggerPlugin = WalletHybridTriggerPlugin.this;
            if (walletHybridTriggerPlugin.c != null) {
                walletHybridTriggerPlugin.a = (WalletHybridSendMessagePlugin) walletHybridTriggerPlugin.b.getPlugin("WalletHybridSendMessagePlugin");
                WalletHybridTriggerPlugin.this.a.a("VersionResponse", WalletHybridTriggerPlugin.this.b());
            }
        }
    }

    public WalletHybridTriggerPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        HashMap map = new HashMap();
        this.d = map;
        map.put("getHybridVersion", new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public String b() {
        try {
            jp0.c cVar = (jp0.c) new kp0.b().e(new BufferedReader(new InputStreamReader(this.c.getResources().openRawResource(xk0.c.a))));
            if (!cVar.containsKey("WALLET_HYBRID_VERSION")) {
                return null;
            }
            String str = (String) cVar.get("WALLET_HYBRID_VERSION");
            return str.substring(0, str.length() - 2);
        } catch (IOException | kp0.c e2) {
            LogInstrumentation.e(e, "An exception occurred while reading WalletHybrid version from raw input file" + e2.getStackTrace());
            return null;
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "WalletHybridTriggerPlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable
    public Map<String, CallbackHandler> getWebMessageHandlers() {
        return this.d;
    }
}
