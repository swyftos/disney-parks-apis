package com.wdpr.ee.wallet.ui.plugins;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.text.Html;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import com.wdpr.ee.wallet.ui.activities.WalletHybridActivity;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
public class WalletModalTriggerPlugin extends Plugin implements WebMessageReceivable {
    private static final String TAG = WalletHybridActivity.class.getSimpleName();
    public Activity activity;
    public HybridCoordinator mHybridCoordinator;
    public WalletModalSendMessagePlugin mWalletModalSendMessagePlugin;
    private Map<String, CallbackHandler> webMessageHandlers;

    public WalletModalTriggerPlugin(PluginConfig config) {
        super(config);
        HashMap map = new HashMap();
        this.webMessageHandlers = map;
        map.put("modalSupported", new CallbackHandler<String>() { // from class: com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin.1
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
            public void onMessage(String commandName, String data) {
                WalletModalTriggerPlugin walletModalTriggerPlugin = WalletModalTriggerPlugin.this;
                walletModalTriggerPlugin.mWalletModalSendMessagePlugin = (WalletModalSendMessagePlugin) walletModalTriggerPlugin.mHybridCoordinator.getPlugin("WalletModalSendMessagePlugin");
                WalletModalTriggerPlugin.this.mWalletModalSendMessagePlugin.sendModalResponse("MODAL_SUPPORTED");
            }
        });
        this.webMessageHandlers.put("triggerWalletModal", new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin$2, reason: invalid class name */
    @Instrumented
    class AnonymousClass2 extends CallbackHandler<String> {
        AnonymousClass2() {
        }

        @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
        public void onMessage(String commandName, String data) {
            if (WalletModalTriggerPlugin.this.activity != null) {
                final Map map = (Map) GsonInstrumentation.fromJson(new Gson(), data, new TypeToken<Map<String, Object>>() { // from class: com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin.2.1
                }.getType());
                WalletModalTriggerPlugin.this.activity.runOnUiThread(new Runnable() { // from class: com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        WalletModalTriggerPlugin.AnonymousClass2.$r8$lambda$jZWUtQu25u2rWFTrLjGvisUgaUo(this.f$0, map);
                    }
                });
            }
        }

        public static /* synthetic */ void $r8$lambda$jZWUtQu25u2rWFTrLjGvisUgaUo(AnonymousClass2 anonymousClass2, Map map) {
            anonymousClass2.getClass();
            AlertDialog.Builder builder = new AlertDialog.Builder(WalletModalTriggerPlugin.this.activity);
            Object obj = map.get(OTUXParamsKeys.OT_UX_TITLE);
            Object obj2 = map.get("yesLabel");
            Object obj3 = map.get("noLabel");
            builder.setTitle(obj.toString());
            builder.setMessage(Html.fromHtml(map.get("body").toString()));
            builder.setPositiveButton(obj2.toString(), new DialogInterface.OnClickListener() { // from class: com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin.2.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    WalletModalTriggerPlugin walletModalTriggerPlugin = WalletModalTriggerPlugin.this;
                    walletModalTriggerPlugin.mWalletModalSendMessagePlugin = (WalletModalSendMessagePlugin) walletModalTriggerPlugin.mHybridCoordinator.getPlugin("WalletModalSendMessagePlugin");
                    WalletModalTriggerPlugin.this.mWalletModalSendMessagePlugin.sendModalResponse("POSITIVE_RESP");
                    dialog.cancel();
                }
            });
            builder.setNegativeButton(obj3.toString(), new DialogInterface.OnClickListener() { // from class: com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin.2.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });
            builder.show();
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "WalletModalTriggerPlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable
    public Map<String, CallbackHandler> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }
}
