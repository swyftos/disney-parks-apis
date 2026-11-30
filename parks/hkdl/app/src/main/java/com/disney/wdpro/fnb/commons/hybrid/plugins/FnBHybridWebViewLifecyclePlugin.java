package com.disney.wdpro.fnb.commons.hybrid.plugins;

import android.webkit.WebView;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001%B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ'\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J7\u0010\u001d\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010 \u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/disney/wdpro/fnb/commons/hybrid/plugins/FnBHybridWebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "config", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "", "getId", "()Ljava/lang/String;", "Landroid/webkit/WebView;", "webView", "url", "", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "errorType", "errorCode", ResortConfigurationModel.MB_DESC_KEY, "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "timeoutType", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "()V", "Companion", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FnBHybridWebViewLifecyclePlugin extends WebViewLifecyclePlugin implements WebViewLifecyclePluginListener {
    public static final int $stable = 8;
    private static final String TAG = FnBHybridWebViewLifecyclePlugin.class.getSimpleName();

    public FnBHybridWebViewLifecyclePlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        setWebViewLifecyclePluginListener(this);
    }

    public String getId() {
        return "FnBHybridWebViewLifecyclePlugin";
    }

    public void onCancel(WebView webView, int cancelType, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        throw null;
    }

    public void onDisabled() {
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        throw null;
    }

    public void onError(WebView webView, int errorType, int errorCode, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.e(TAG, "onError() Error Type: " + errorType + ", Error Code: " + errorCode + ", Description: " + description + ", URL: " + url);
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        throw null;
    }

    public void onFinish(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        throw null;
    }

    public void onLoading(WebView webView, int progressValue, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onLoading() progress: " + progressValue + ", URL: " + url);
    }

    public void onReady(WebView webView, String jsonResponse, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onReady() JSON Response: " + jsonResponse + ", URL: " + url);
    }

    public void onStart(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        throw null;
    }

    public void onTimeout(WebView webView, int timeoutType, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        throw null;
    }
}
