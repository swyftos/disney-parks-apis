package com.wdpr.ee.ra.rahybrid.activity;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.webkit.WebView;
import androidx.appcompat.app.d;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.accesscontrol.AccessControlPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.model.OAuthTokenModel;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public abstract class WebViewBaseActivity extends d implements WebViewLifecyclePluginListener, SSOPlugin.RequestTokenForSSOListener, SSOPlugin.SSOTokenUpdateListener, WebAnalyticsPluginListener, PageEventsPlugin.PageEventsPluginListener, AccessControlPlugin.AccessControlPluginListener, TraceFieldInterface {
    private static final String TAG = "WebViewBaseActivity";
    public Trace _nr_trace;
    public HybridCoordinator hybridCoordinator;

    /* JADX WARN: Multi-variable type inference failed */
    private void setupAllPluginListener() {
        this.hybridCoordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(this);
        this.hybridCoordinator.getPageEventsPlugin().setPageEventsPluginListener(this);
        this.hybridCoordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        AccessControlPlugin accessControlPlugin = this.hybridCoordinator.getAccessControlPlugin();
        if (accessControlPlugin != null) {
            accessControlPlugin.setActivity(this);
            accessControlPlugin.setAccessControlPluginListener(this);
        }
        SSOPlugin sSOPlugin = this.hybridCoordinator.getSSOPlugin();
        if (sSOPlugin != null) {
            sSOPlugin.setRequestTokenForSSOListener(this);
            sSOPlugin.addSSOTokenUpdateListener(this);
        }
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveClose(String str) {
        RAHybridLog.d(TAG, "didReceiveClose(String commandParameters): " + str);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveError(String str) {
        RAHybridLog.e(TAG, "didReceiveError(String commandParameters): " + str);
    }

    protected List<HttpCookie> getCookies() {
        return null;
    }

    protected Map<String, String> getHttpHeaders() {
        return null;
    }

    protected abstract HybridWebConfig getHybridWebConfig();

    protected List<Class<? extends Plugin>> getPluginClasses() {
        return null;
    }

    protected abstract int getWebViewContainerId();

    protected final void jwtReadyForSSO(String str, SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        requestTokenReadyForSSOListener.onJWTReadyForSSO(str);
    }

    protected final void loadWebView(String str, Map<String, String> map) {
        this.hybridCoordinator.load(str, map);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onCancel(WebView webView, int i, String str) {
        String str2;
        if (i != 3001) {
            str2 = i != 3002 ? Utils.Str.EMPTY_STRING : "Blocked";
        } else {
            str2 = "Navigation";
        }
        RAHybridLog.d(TAG, "onCancel() Cancelled because of : " + str2 + ", URL : " + str);
    }

    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("WebViewBaseActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "WebViewBaseActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "WebViewBaseActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.r*/.onCreate(bundle);
        setupPlugins(getHybridWebConfig(), getPluginClasses(), getCookies(), getHttpHeaders());
        getSupportFragmentManager().r().v(getWebViewContainerId(), this.hybridCoordinator.getHybridFragment()).k();
        TraceMachine.exitMethod();
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onDisabled() {
        RAHybridLog.e(TAG, "WebView is disabled on current device " + Build.MODEL);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onError(WebView webView, int i, int i2, String str, String str2) {
        String str3;
        if (i != 4001) {
            str3 = i != 4002 ? Utils.Str.EMPTY_STRING : "Status Code";
        } else {
            str3 = "System";
        }
        RAHybridLog.e(TAG, "onError() Type: " + str3 + ", Error Code: " + i2 + ", Description: " + str + ", URL : " + str2);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.accesscontrol.AccessControlPlugin.AccessControlPluginListener
    public void onFailAccessWhitelistForURL(AccessControlPlugin accessControlPlugin, String str) {
        RAHybridLog.e(TAG, "onFailAccessWhitelistForURL(AccessControlPlugin accessControlPlugin, String url): " + str);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.accesscontrol.AccessControlPlugin.AccessControlPluginListener
    public void onFailIntentWhitelistForURL(AccessControlPlugin accessControlPlugin, String str) {
        RAHybridLog.e(TAG, "onFailIntentWhitelistForURL(AccessControlPlugin accessControlPlugin, String url): " + str);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onFinish(WebView webView, String str) {
        RAHybridLog.d(TAG, "onFinish() URL : " + str);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onLoading(WebView webView, int i, String str) {
        RAHybridLog.d(TAG, "onLoading() progress : " + i + ", URL : " + str);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onReady(WebView webView, String str, String str2) {
        RAHybridLog.d(TAG, "onReady() JSON Response: " + str + ", URL : " + str2);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener
    public void onReceivedData(WebAnalyticsPlugin webAnalyticsPlugin, String str) {
        RAHybridLog.d(TAG, "onReceivedData(WebAnalyticsPlugin webAnalyticsPlugin, String data): " + str);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener
    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String str, Map<String, Object> map) {
        RAHybridLog.d(TAG, "onReceivedTrackActionData(): " + str + ", Data Map : " + map);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener
    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String str, Map<String, Object> map) {
        RAHybridLog.d(TAG, "onReceivedTrackStateData(): " + str + ", Data Map : " + map);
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
            str3 = i != 5001 ? Utils.Str.EMPTY_STRING : "Page Ready Timed-out";
        } else {
            str3 = "WebView Finish Timed-out";
        }
        RAHybridLog.e(TAG, "onTimeout() time : " + str3 + ", Description : " + str + ", URL : " + str2);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
    public void onTokenUpdateFailure(SSOPlugin sSOPlugin, String str) {
        RAHybridLog.e(TAG, "onTokenUpdateFailure(@NonNull SSOPlugin ssoPlugin, @NonNull String error): " + str);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
    public void onTokenUpdateReady(SSOPlugin sSOPlugin, EntryPointsConfig entryPointsConfig) {
        RAHybridLog.d(TAG, "onTokenUpdateReady(@NonNull SSOPlugin ssoPlugin, @NonNull EntryPointsConfig entryPointsConfig): " + entryPointsConfig.getStartUrl());
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
    public void onTokenUpdateSuccess(SSOPlugin sSOPlugin, EntryPointsConfig entryPointsConfig) {
        RAHybridLog.d(TAG, "onTokenUpdateSuccess(@NonNull SSOPlugin ssoPlugin, @NonNull EntryPointsConfig entryPointsConfig): " + entryPointsConfig.getStartUrl());
    }

    protected final void requestToGenerateJWT(String str, String str2, SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        requestTokenReadyForSSOListener.onOAuthTokenReadyForSSO(new OAuthTokenModel(str, str2));
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.RequestTokenForSSOListener
    public void requestTokenForSSO(SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        RAHybridLog.d(TAG, "requestTokenForSSO(SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener)");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setupPlugins(HybridWebConfig hybridWebConfig, List<Class<? extends Plugin>> list, List<HttpCookie> list2, Map<String, String> map) {
        this.hybridCoordinator = HybridFactory.makeCoordinator((Context) this, hybridWebConfig, list, list2, map);
        setupAllPluginListener();
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onStart(WebView webView, String str) {
        RAHybridLog.d(TAG, "onStart() URL : " + str);
    }
}
