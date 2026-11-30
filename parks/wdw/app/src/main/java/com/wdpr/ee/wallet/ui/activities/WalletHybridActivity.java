package com.wdpr.ee.wallet.ui.activities;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.webkit.WebView;
import androidx.appcompat.app.d;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import com.wdpr.ee.wallet.ui.plugins.SSOTokenUpdateNotifyPlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletHybridSendMessagePlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletHybridTriggerPlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletModalSendMessagePlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletTokenUpdateNotifyPlugin;
import em0.b;
import em0.c;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes31.dex */
@Instrumented
public class WalletHybridActivity extends d implements PageEventsPlugin.PageEventsPluginListener, SSOPlugin.RequestTokenForSSOListener, WebAnalyticsPluginListener, WebViewLifecyclePluginListener, TraceFieldInterface {
    private static final String TAG = "WalletHybridActivity";
    public Trace _nr_trace;
    public HybridCoordinator mHybridCoordinator;
    public SSOPlugin.RequestTokenReadyForSSOListener mRequestTokenReadyForSSOListener;
    public SSOPlugin.SSOTokenUpdateListener mSSOTokenUpdateListener = new a();
    public SSOTokenUpdateNotifyPlugin mSSOTokenUpdateNotifyPlugin;
    public WalletHybridSendMessagePlugin mWalletHybridSendMessagePlugin;
    public WalletHybridTriggerPlugin mWalletHybridTriggerPlugin;
    public WalletModalSendMessagePlugin mWalletModalSendMessagePlugin;
    public WalletModalTriggerPlugin mWalletModalTriggerPlugin;
    public WalletTokenUpdateNotifyPlugin mWalletTokenUpdateNotifyPlugin;

    @Instrumented
    class a implements SSOPlugin.SSOTokenUpdateListener {
        a() {
        }

        @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
        public void onTokenUpdateFailure(SSOPlugin sSOPlugin, String str) {
            LogInstrumentation.e(WalletHybridActivity.TAG, "SSOPlugin.RequestTokenForSSOListener.onTokenUpdateFailure(): " + str);
        }

        @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
        public void onTokenUpdateReady(SSOPlugin sSOPlugin, EntryPointsConfig entryPointsConfig) {
            LogInstrumentation.d(WalletHybridActivity.TAG, "SSOPlugin.RequestTokenForSSOListener.onTokenUpdateReady(): Start url is " + entryPointsConfig.getStartUrl());
        }

        @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
        public void onTokenUpdateSuccess(SSOPlugin sSOPlugin, EntryPointsConfig entryPointsConfig) {
            LogInstrumentation.d(WalletHybridActivity.TAG, "SSOPlugin.RequestTokenForSSOListener.onTokenUpdateSuccess(): Successfully updated access token and request to load : " + entryPointsConfig.getStartUrl());
        }
    }

    private void showLogMessage(String str, String str2, Map<String, Object> map) {
        LogInstrumentation.d(TAG, str + ": State Title : " + str2);
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String str3 = TAG;
                LogInstrumentation.d(str3, str + ": Key : " + entry.getKey());
                LogInstrumentation.d(str3, str + ": Data Value : " + entry.getValue());
                LogInstrumentation.d(str3, "------------------------------------------------------------------------------");
            }
        }
    }

    private List<PluginConfig> updatePluginList(List<PluginConfig> list) {
        PluginConfig pluginConfig = new PluginConfig();
        PluginConfig pluginConfig2 = new PluginConfig();
        PluginConfig pluginConfig3 = new PluginConfig();
        PluginConfig pluginConfig4 = new PluginConfig();
        pluginConfig.setId("WalletModalSendMessagePlugin");
        pluginConfig2.setId("WalletModalTriggerPlugin");
        pluginConfig3.setId("WalletHybridSendMessagePlugin");
        pluginConfig4.setId("WalletHybridTriggerPlugin");
        list.add(pluginConfig);
        list.add(pluginConfig2);
        list.add(pluginConfig3);
        list.add(pluginConfig4);
        return list;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveClose(String str) {
        LogInstrumentation.i(TAG, "WalletHybridActivity: Web sent close message with parameters: " + str);
        this.mHybridCoordinator.getHybridFragment().getActivity().finish();
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveError(String str) {
        LogInstrumentation.e(TAG, "ERROR: Web sent error message with parameters: " + str);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onCancel(WebView webView, int i, String str) {
        String str2;
        if (i != 3001) {
            str2 = i != 3002 ? "" : "Blocked";
        } else {
            str2 = "Navigation";
        }
        LogInstrumentation.d(TAG, "WebViewLifecyclePluginListener.onCancel(): Cancelled because of " + str2 + ", URL is " + str);
    }

    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("WalletHybridActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "WalletHybridActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "WalletHybridActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.r*/.onCreate(bundle);
        setContentView(b.activity_wallet_ui);
        setupHybridCoordinator();
        setupSSOPlugin();
        setupWalletHybridMessaging();
        TraceMachine.exitMethod();
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onDisabled() {
        LogInstrumentation.d(TAG, "WebView is disabled on current device " + Build.MODEL);
        setContentView(b.activity_no_webview_ui);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onError(WebView webView, int i, int i2, String str, String str2) {
        String str3;
        if (i != 4001) {
            str3 = i != 4002 ? "" : "Status Code";
        } else {
            str3 = "System";
        }
        LogInstrumentation.e(TAG, "WebViewLifecyclePluginListener.onError() Type: " + str3 + ", Error Code: " + i2 + ", Description: " + str + ", URL : " + str2);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onFinish(WebView webView, String str) {
        LogInstrumentation.d(TAG, "WebViewLifecyclePluginListener.onFinish(): URL is " + str);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onLoading(WebView webView, int i, String str) {
        LogInstrumentation.d(TAG, "WebViewLifecyclePluginListener.onLoading(): Progress is " + i + ", URL : " + str);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onReady(WebView webView, String str, String str2) {
        LogInstrumentation.d(TAG, "WebViewLifecyclePluginListener.onReady(): JSON Response: is " + str + ", URL is " + str2);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener
    public void onReceivedData(WebAnalyticsPlugin webAnalyticsPlugin, String str) {
        String str2 = TAG;
        RAHybridLog.d(str2, "WebAnalyticsPluginListener.onReceivedData() Received web analytics raw data: " + str);
        Map map = (Map) GsonInstrumentation.fromJson(new Gson(), str, new TypeToken<Map<String, String>>() { // from class: com.wdpr.ee.wallet.ui.activities.WalletHybridActivity.2
        }.getType());
        String str3 = "Received web analytics message: ";
        if (map.containsKey("screen-viewed")) {
            str3 = "Received web analytics message: " + ((String) map.get("screen-viewed"));
        } else if (map.containsKey("button-click")) {
            str3 = "Received web analytics message: " + ((String) map.get("button-click"));
        }
        LogInstrumentation.d(str2, str3);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener
    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String str, Map<String, Object> map) {
        showLogMessage("WebAnalyticsPluginListener.onReceivedTrackActionData()", str, map);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener
    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String str, Map<String, Object> map) {
        showLogMessage("WebAnalyticsPluginListener.onReceivedTrackStateData()", str, map);
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onTimeout(WebView webView, int i, String str, String str2) {
        String str3;
        if (i != 2002) {
            str3 = i != 5001 ? "" : "Page Ready Timed-out";
        } else {
            str3 = "WebView Finish Timed-out";
        }
        LogInstrumentation.e(TAG, "WebViewLifecyclePluginListener.onTimeout() Time : " + str3 + ", Description : " + str + ", URL : " + str2);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.RequestTokenForSSOListener
    public void requestTokenForSSO(SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        LogInstrumentation.d(TAG, "Called requestTokenForSSO");
        this.mRequestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setupHybridCoordinator() {
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator((Context) this, (HybridWebConfig) GsonInstrumentation.fromJson(new Gson(), new BufferedReader(new InputStreamReader(getResources().openRawResource(c.wallet_hybrid_config))), HybridWebConfig.class), (List<Class<? extends Plugin>>) Arrays.asList(SSOTokenUpdateNotifyPlugin.class, WalletTokenUpdateNotifyPlugin.class, WalletModalSendMessagePlugin.class, WalletModalTriggerPlugin.class, WalletHybridSendMessagePlugin.class, WalletHybridTriggerPlugin.class), (List<HttpCookie>) Collections.EMPTY_LIST);
        this.mHybridCoordinator = hybridCoordinatorMakeCoordinator;
        this.mSSOTokenUpdateNotifyPlugin = (SSOTokenUpdateNotifyPlugin) hybridCoordinatorMakeCoordinator.getPlugin("SSOTokenUpdateNotifyPlugin");
        this.mWalletTokenUpdateNotifyPlugin = (WalletTokenUpdateNotifyPlugin) this.mHybridCoordinator.getPlugin("WalletTokenUpdateNotifyPlugin");
        ((PageEventsPlugin) this.mHybridCoordinator.getPlugin(PageEventsPlugin.ID)).setPageEventsPluginListener(this);
        setupNativeModal(this.mHybridCoordinator);
        getSupportFragmentManager().r().v(em0.a.activity_wallet_ui_frame_layout, this.mHybridCoordinator.getHybridFragment()).k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setupNativeModal(HybridCoordinator hybridCoordinator) {
        this.mWalletModalSendMessagePlugin = (WalletModalSendMessagePlugin) hybridCoordinator.getPlugin("WalletModalSendMessagePlugin");
        WalletModalTriggerPlugin walletModalTriggerPlugin = (WalletModalTriggerPlugin) hybridCoordinator.getPlugin("WalletModalTriggerPlugin");
        this.mWalletModalTriggerPlugin = walletModalTriggerPlugin;
        walletModalTriggerPlugin.c = this;
        walletModalTriggerPlugin.b = hybridCoordinator;
    }

    public void setupSSOPlugin() {
        SSOPlugin sSOPlugin = this.mHybridCoordinator.getSSOPlugin();
        sSOPlugin.setRequestTokenForSSOListener(this);
        sSOPlugin.addSSOTokenUpdateListener(this.mSSOTokenUpdateListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setupWalletHybridMessaging() {
        this.mWalletHybridSendMessagePlugin = (WalletHybridSendMessagePlugin) this.mHybridCoordinator.getPlugin("WalletHybridSendMessagePlugin");
        WalletHybridTriggerPlugin walletHybridTriggerPlugin = (WalletHybridTriggerPlugin) this.mHybridCoordinator.getPlugin("WalletHybridTriggerPlugin");
        this.mWalletHybridTriggerPlugin = walletHybridTriggerPlugin;
        walletHybridTriggerPlugin.c = this;
        walletHybridTriggerPlugin.b = this.mHybridCoordinator;
    }

    public void updateAuthToken(String str) {
        try {
            this.mRequestTokenReadyForSSOListener.onJWTReadyForSSO(str);
        } catch (Exception e) {
            if (e.getMessage().contains("MissingWebViewPackage")) {
                setContentView(b.activity_no_webview_ui);
            }
            LogInstrumentation.e(TAG, "WalletHybridActivity UpdateAuthToken: exception" + e.getStackTrace());
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onStart(WebView webView, String str) {
        LogInstrumentation.d(TAG, "WebViewLifecyclePluginListener.onStart(): URL is " + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setupHybridCoordinator(fm0.a aVar) {
        aVar.e.setPlugins(updatePluginList(aVar.e.getPlugins()));
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator((Context) this, aVar.e, (List<Class<? extends Plugin>>) Arrays.asList(SSOTokenUpdateNotifyPlugin.class, WalletTokenUpdateNotifyPlugin.class, WalletModalSendMessagePlugin.class, WalletModalTriggerPlugin.class, WalletHybridSendMessagePlugin.class, WalletHybridTriggerPlugin.class), (List<HttpCookie>) Collections.EMPTY_LIST);
        this.mHybridCoordinator = hybridCoordinatorMakeCoordinator;
        this.mSSOTokenUpdateNotifyPlugin = (SSOTokenUpdateNotifyPlugin) hybridCoordinatorMakeCoordinator.getPlugin("SSOTokenUpdateNotifyPlugin");
        this.mWalletTokenUpdateNotifyPlugin = (WalletTokenUpdateNotifyPlugin) this.mHybridCoordinator.getPlugin("WalletTokenUpdateNotifyPlugin");
        setupNativeModal(this.mHybridCoordinator);
        ((PageEventsPlugin) this.mHybridCoordinator.getPlugin(PageEventsPlugin.ID)).setPageEventsPluginListener(this);
        getSupportFragmentManager().r().v(em0.a.activity_wallet_ui_frame_layout, this.mHybridCoordinator.getHybridFragment()).k();
    }
}
