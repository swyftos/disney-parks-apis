package com.wdpr.ee.wallet.ui.plugins;

import android.app.Activity;
import android.app.AlertDialog;
import android.text.Html;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import com.wdpr.ee.wallet.ui.activities.WalletHybridActivity;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class WalletModalTriggerPlugin extends Plugin implements WebMessageReceivable {
    private static final String e = WalletHybridActivity.class.getSimpleName();
    public WalletModalSendMessagePlugin a;
    public HybridCoordinator b;
    public Activity c;
    private Map<String, CallbackHandler> d;

    /* JADX INFO: renamed from: com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin$2, reason: invalid class name */
    @Instrumented
    class AnonymousClass2 extends CallbackHandler<String> {
        AnonymousClass2() {
        }

        public static /* synthetic */ void a(AnonymousClass2 anonymousClass2, Map map) {
            anonymousClass2.getClass();
            AlertDialog.Builder builder = new AlertDialog.Builder(WalletModalTriggerPlugin.this.c);
            Object obj = map.get("title");
            Object obj2 = map.get("yesLabel");
            Object obj3 = map.get("noLabel");
            builder.setTitle(obj.toString());
            builder.setMessage(Html.fromHtml(map.get("body").toString()));
            builder.setPositiveButton(obj2.toString(), new b(anonymousClass2));
            builder.setNegativeButton(obj3.toString(), new c(anonymousClass2));
            builder.show();
        }

        @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler, com.wdpr.ee.ra.rahybrid.ICallbackHandler
        public void onMessage(String str, String str2) {
            if (WalletModalTriggerPlugin.this.c != null) {
                final Map map = (Map) GsonInstrumentation.fromJson(new Gson(), str2, new TypeToken<Map<String, Object>>() { // from class: com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin.2.1
                }.getType());
                WalletModalTriggerPlugin.this.c.runOnUiThread(new Runnable() { // from class: com.wdpr.ee.wallet.ui.plugins.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        WalletModalTriggerPlugin.AnonymousClass2.a(this.a, map);
                    }
                });
            }
        }
    }

    class a extends CallbackHandler<String> {
        a() {
        }

        @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler, com.wdpr.ee.ra.rahybrid.ICallbackHandler
        public void onMessage(String str, String str2) {
            WalletModalTriggerPlugin walletModalTriggerPlugin = WalletModalTriggerPlugin.this;
            walletModalTriggerPlugin.a = (WalletModalSendMessagePlugin) walletModalTriggerPlugin.b.getPlugin("WalletModalSendMessagePlugin");
            WalletModalTriggerPlugin.this.a.a("MODAL_SUPPORTED");
        }
    }

    public WalletModalTriggerPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        HashMap map = new HashMap();
        this.d = map;
        map.put("modalSupported", new a());
        this.d.put("triggerWalletModal", new AnonymousClass2());
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "WalletModalTriggerPlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable
    public Map<String, CallbackHandler> getWebMessageHandlers() {
        return this.d;
    }
}
