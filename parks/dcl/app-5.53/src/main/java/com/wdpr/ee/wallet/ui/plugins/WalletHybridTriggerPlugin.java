package com.wdpr.ee.wallet.ui.plugins;

import android.app.Activity;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import com.wdpr.ee.wallet.ui.R$raw;
import com.wdpr.ee.wallet.ui.activities.WalletHybridActivity;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import org.jose4j.json.internal.json_simple.JSONObject;
import org.jose4j.json.internal.json_simple.parser.JSONParser;
import org.jose4j.json.internal.json_simple.parser.ParseException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class WalletHybridTriggerPlugin extends Plugin implements WebMessageReceivable {
    private static final String TAG = WalletHybridActivity.class.getSimpleName();
    public Activity activity;
    public HybridCoordinator mHybridCoordinator;
    public WalletHybridSendMessagePlugin mWalletHybridSendMessagePlugin;
    private Map<String, CallbackHandler> webMessageHandlers;

    public WalletHybridTriggerPlugin(PluginConfig config) {
        super(config);
        HashMap map = new HashMap();
        this.webMessageHandlers = map;
        map.put("getHybridVersion", new CallbackHandler<String>() { // from class: com.wdpr.ee.wallet.ui.plugins.WalletHybridTriggerPlugin.1
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
            public void onMessage(String commandName, String data) {
                WalletHybridTriggerPlugin walletHybridTriggerPlugin = WalletHybridTriggerPlugin.this;
                if (walletHybridTriggerPlugin.activity != null) {
                    walletHybridTriggerPlugin.mWalletHybridSendMessagePlugin = (WalletHybridSendMessagePlugin) walletHybridTriggerPlugin.mHybridCoordinator.getPlugin("WalletHybridSendMessagePlugin");
                    WalletHybridTriggerPlugin.this.mWalletHybridSendMessagePlugin.send("VersionResponse", WalletHybridTriggerPlugin.this.getHybridMajorVersion());
                }
            }
        });
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "WalletHybridTriggerPlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable
    public Map<String, CallbackHandler> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getHybridMajorVersion() {
        try {
            JSONObject jSONObject = (JSONObject) new JSONParser().parse(new BufferedReader(new InputStreamReader(this.activity.getResources().openRawResource(R$raw.wallet_hybrid_config))));
            if (!jSONObject.containsKey("WALLET_HYBRID_VERSION")) {
                return null;
            }
            String str = (String) jSONObject.get("WALLET_HYBRID_VERSION");
            return str.substring(0, str.length() - 2);
        } catch (ParseException | IOException e) {
            LogInstrumentation.e(TAG, "An exception occurred while reading WalletHybrid version from raw input file" + e.getStackTrace());
            return null;
        }
    }
}
