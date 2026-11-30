package com.wdpr.ee.wallet.ui.activities;

import android.os.Build;
import android.os.Bundle;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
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
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import com.wdpr.ee.wallet.ui.R$id;
import com.wdpr.ee.wallet.ui.R$layout;
import com.wdpr.ee.wallet.ui.R$raw;
import com.wdpr.ee.wallet.ui.plugins.SSOTokenUpdateNotifyPlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletHybridSendMessagePlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletHybridTriggerPlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletModalSendMessagePlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletTokenUpdateNotifyPlugin;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class WalletHybridActivity extends AppCompatActivity implements PageEventsPlugin.PageEventsPluginListener, SSOPlugin.RequestTokenForSSOListener, WebAnalyticsPluginListener, WebViewLifecyclePluginListener, TraceFieldInterface {
    private static final String TAG = "WalletHybridActivity";
    public Trace _nr_trace;
    public HybridCoordinator mHybridCoordinator;
    public SSOPlugin.RequestTokenReadyForSSOListener mRequestTokenReadyForSSOListener;
    public SSOPlugin.SSOTokenUpdateListener mSSOTokenUpdateListener = new SSOPlugin.SSOTokenUpdateListener() { // from class: com.wdpr.ee.wallet.ui.activities.WalletHybridActivity.1
        @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
        public void onTokenUpdateReady(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            LogInstrumentation.d(WalletHybridActivity.TAG, "SSOPlugin.RequestTokenForSSOListener.onTokenUpdateReady(): Start url is " + entryPointsConfig.getStartUrl());
        }

        @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
        public void onTokenUpdateSuccess(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            LogInstrumentation.d(WalletHybridActivity.TAG, "SSOPlugin.RequestTokenForSSOListener.onTokenUpdateSuccess(): Successfully updated access token and request to load : " + entryPointsConfig.getStartUrl());
        }

        @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
        public void onTokenUpdateFailure(SSOPlugin ssoPlugin, String error) {
            LogInstrumentation.e(WalletHybridActivity.TAG, "SSOPlugin.RequestTokenForSSOListener.onTokenUpdateFailure(): " + error);
        }
    };
    public SSOTokenUpdateNotifyPlugin mSSOTokenUpdateNotifyPlugin;
    public WalletHybridSendMessagePlugin mWalletHybridSendMessagePlugin;
    public WalletHybridTriggerPlugin mWalletHybridTriggerPlugin;
    public WalletModalSendMessagePlugin mWalletModalSendMessagePlugin;
    public WalletModalTriggerPlugin mWalletModalTriggerPlugin;
    public WalletTokenUpdateNotifyPlugin mWalletTokenUpdateNotifyPlugin;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("WalletHybridActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "WalletHybridActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "WalletHybridActivity#onCreate", null);
        }
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_wallet_ui);
        setupHybridCoordinator();
        setupSSOPlugin();
        setupWalletHybridMessaging();
        TraceMachine.exitMethod();
    }

    public void setupHybridCoordinator() {
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, (HybridWebConfig) GsonInstrumentation.fromJson(new Gson(), (Reader) new BufferedReader(new InputStreamReader(getResources().openRawResource(R$raw.wallet_hybrid_config))), HybridWebConfig.class), Arrays.asList(SSOTokenUpdateNotifyPlugin.class, WalletTokenUpdateNotifyPlugin.class, WalletModalSendMessagePlugin.class, WalletModalTriggerPlugin.class, WalletHybridSendMessagePlugin.class, WalletHybridTriggerPlugin.class), Collections.EMPTY_LIST);
        this.mHybridCoordinator = hybridCoordinatorMakeCoordinator;
        this.mSSOTokenUpdateNotifyPlugin = (SSOTokenUpdateNotifyPlugin) hybridCoordinatorMakeCoordinator.getPlugin("SSOTokenUpdateNotifyPlugin");
        this.mWalletTokenUpdateNotifyPlugin = (WalletTokenUpdateNotifyPlugin) this.mHybridCoordinator.getPlugin("WalletTokenUpdateNotifyPlugin");
        ((PageEventsPlugin) this.mHybridCoordinator.getPlugin("PageEventsPlugin")).setPageEventsPluginListener(this);
        setupNativeModal(this.mHybridCoordinator);
        getSupportFragmentManager().beginTransaction().replace(R$id.activity_wallet_ui_frame_layout, this.mHybridCoordinator.getHybridFragment()).commit();
    }

    public void setupNativeModal(HybridCoordinator mHybridCoordinator) {
        this.mWalletModalSendMessagePlugin = (WalletModalSendMessagePlugin) mHybridCoordinator.getPlugin("WalletModalSendMessagePlugin");
        WalletModalTriggerPlugin walletModalTriggerPlugin = (WalletModalTriggerPlugin) mHybridCoordinator.getPlugin("WalletModalTriggerPlugin");
        this.mWalletModalTriggerPlugin = walletModalTriggerPlugin;
        walletModalTriggerPlugin.activity = this;
        walletModalTriggerPlugin.mHybridCoordinator = mHybridCoordinator;
    }

    public void setupWalletHybridMessaging() {
        this.mWalletHybridSendMessagePlugin = (WalletHybridSendMessagePlugin) this.mHybridCoordinator.getPlugin("WalletHybridSendMessagePlugin");
        WalletHybridTriggerPlugin walletHybridTriggerPlugin = (WalletHybridTriggerPlugin) this.mHybridCoordinator.getPlugin("WalletHybridTriggerPlugin");
        this.mWalletHybridTriggerPlugin = walletHybridTriggerPlugin;
        walletHybridTriggerPlugin.activity = this;
        walletHybridTriggerPlugin.mHybridCoordinator = this.mHybridCoordinator;
    }

    public void setupSSOPlugin() {
        SSOPlugin sSOPlugin = this.mHybridCoordinator.getSSOPlugin();
        sSOPlugin.setRequestTokenForSSOListener(this);
        sSOPlugin.addSSOTokenUpdateListener(this.mSSOTokenUpdateListener);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveClose(String commandParameters) {
        LogInstrumentation.i(TAG, "WalletHybridActivity: Web sent close message with parameters: " + commandParameters);
        this.mHybridCoordinator.getHybridFragment().getActivity().finish();
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveError(String commandParameters) {
        LogInstrumentation.e(TAG, "ERROR: Web sent error message with parameters: " + commandParameters);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.RequestTokenForSSOListener
    public void requestTokenForSSO(SSOPlugin.RequestTokenReadyForSSOListener tokenRequestorListener) {
        LogInstrumentation.d(TAG, "Called requestTokenForSSO");
        this.mRequestTokenReadyForSSOListener = tokenRequestorListener;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onStart(WebView webView, String url) {
        LogInstrumentation.d(TAG, "WebViewLifecyclePluginListener.onStart(): URL is " + url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onLoading(WebView webView, int progressValue, String url) {
        LogInstrumentation.d(TAG, "WebViewLifecyclePluginListener.onLoading(): Progress is " + progressValue + ", URL : " + url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onFinish(WebView webView, String url) {
        LogInstrumentation.d(TAG, "WebViewLifecyclePluginListener.onFinish(): URL is " + url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onReady(WebView webView, String jsonResponse, String url) {
        LogInstrumentation.d(TAG, "WebViewLifecyclePluginListener.onReady(): JSON Response: is " + jsonResponse + ", URL is " + url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onCancel(WebView webView, int cancelType, String url) {
        String str;
        if (cancelType == 3001) {
            str = "Navigation";
        } else if (cancelType != 3002) {
            str = "";
        } else {
            str = "Blocked";
        }
        LogInstrumentation.d(TAG, "WebViewLifecyclePluginListener.onCancel(): Cancelled because of " + str + ", URL is " + url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onError(WebView webView, int errorType, int errorCode, String description, String url) {
        String str;
        if (errorType == 4001) {
            str = "System";
        } else if (errorType != 4002) {
            str = "";
        } else {
            str = "Status Code";
        }
        LogInstrumentation.e(TAG, "WebViewLifecyclePluginListener.onError() Type: " + str + ", Error Code: " + errorCode + ", Description: " + description + ", URL : " + url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onTimeout(WebView webView, int timeoutType, String description, String url) {
        String str;
        if (timeoutType == 2002) {
            str = "WebView Finish Timed-out";
        } else if (timeoutType != 5001) {
            str = "";
        } else {
            str = "Page Ready Timed-out";
        }
        LogInstrumentation.e(TAG, "WebViewLifecyclePluginListener.onTimeout() Time : " + str + ", Description : " + description + ", URL : " + url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onDisabled() {
        LogInstrumentation.d(TAG, "WebView is disabled on current device " + Build.MODEL);
        setContentView(R$layout.activity_no_webview_ui);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener
    public void onReceivedData(WebAnalyticsPlugin webAnalyticsPlugin, String data) {
        String str = TAG;
        RAHybridLog.d(str, "WebAnalyticsPluginListener.onReceivedData() Received web analytics raw data: " + data);
        Map map = (Map) GsonInstrumentation.fromJson(new Gson(), data, new TypeToken<Map<String, String>>() { // from class: com.wdpr.ee.wallet.ui.activities.WalletHybridActivity.2
        }.getType());
        String str2 = "Received web analytics message: ";
        if (map.containsKey("screen-viewed")) {
            str2 = "Received web analytics message: " + ((String) map.get("screen-viewed"));
        } else if (map.containsKey("button-click")) {
            str2 = "Received web analytics message: " + ((String) map.get("button-click"));
        }
        LogInstrumentation.d(str, str2);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener
    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String stateTitle, Map<String, Object> contextDataMap) {
        showLogMessage("WebAnalyticsPluginListener.onReceivedTrackStateData()", stateTitle, contextDataMap);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener
    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String stateTitle, Map<String, Object> contextDataMap) {
        showLogMessage("WebAnalyticsPluginListener.onReceivedTrackActionData()", stateTitle, contextDataMap);
    }

    private void showLogMessage(String callbackMethodName, String stateTitle, Map<String, Object> contextDataMap) {
        LogInstrumentation.d(TAG, callbackMethodName + ": State Title : " + stateTitle);
        if (contextDataMap != null) {
            for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
                String str = TAG;
                LogInstrumentation.d(str, callbackMethodName + ": Key : " + entry.getKey());
                LogInstrumentation.d(str, callbackMethodName + ": Data Value : " + entry.getValue());
                LogInstrumentation.d(str, "------------------------------------------------------------------------------");
            }
        }
    }
}
