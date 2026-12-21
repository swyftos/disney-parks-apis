package com.disney.wdpro.support.util;

import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParksWebViewLifecyclePluginListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0002\u0010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J0\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0018\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J \u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J \u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0018\u0010\u0019\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J(\u0010\u001a\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/util/ParksWebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "webViewDisabledMessage", "", "webViewLifecyclePluginListener", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;)V", "onCancel", "", "webView", "Landroid/webkit/WebView;", "cancelType", "", Constants.BRAZE_WEBVIEW_URL_EXTRA, "onDisabled", "onError", "errorType", "errorCode", "description", "onFinish", "onLoading", "progressValue", "onReady", "jsonResponse", "onStart", "onTimeout", "timeoutType", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ParksWebViewLifecyclePluginListener implements WebViewLifecyclePluginListener {
    private final AppCompatActivity activity;
    private final String webViewDisabledMessage;
    private final WebViewLifecyclePluginListener webViewLifecyclePluginListener;

    public ParksWebViewLifecyclePluginListener(AppCompatActivity appCompatActivity, String str, WebViewLifecyclePluginListener webViewLifecyclePluginListener) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "activity");
        Intrinsics.checkNotNullParameter(str, "webViewDisabledMessage");
        Intrinsics.checkNotNullParameter(webViewLifecyclePluginListener, "webViewLifecyclePluginListener");
        this.activity = appCompatActivity;
        this.webViewDisabledMessage = str;
        this.webViewLifecyclePluginListener = webViewLifecyclePluginListener;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onStart(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        this.webViewLifecyclePluginListener.onStart(webView, url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onLoading(WebView webView, int progressValue, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        this.webViewLifecyclePluginListener.onLoading(webView, progressValue, url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onFinish(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        this.webViewLifecyclePluginListener.onFinish(webView, url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onReady(WebView webView, String jsonResponse, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        this.webViewLifecyclePluginListener.onReady(webView, jsonResponse, url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onCancel(WebView webView, int cancelType, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        this.webViewLifecyclePluginListener.onCancel(webView, cancelType, url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onError(WebView webView, int errorType, int errorCode, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        this.webViewLifecyclePluginListener.onError(webView, errorType, errorCode, description, url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onTimeout(WebView webView, int timeoutType, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        this.webViewLifecyclePluginListener.onTimeout(webView, timeoutType, description, url);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onDisabled() {
        SystemWebViewDisabledDialogFragment systemWebViewDisabledDialogFragmentNewInstance = SystemWebViewDisabledDialogFragment.INSTANCE.newInstance(this.webViewDisabledMessage);
        systemWebViewDisabledDialogFragmentNewInstance.setOnCloseDialogListener(new SystemWebViewDisabledDialogFragment.CloseDialogListener() { // from class: com.disney.wdpro.support.util.ParksWebViewLifecyclePluginListener.onDisabled.1
            @Override // com.disney.wdpro.support.util.SystemWebViewDisabledDialogFragment.CloseDialogListener
            public void onCloseDialog() {
                ParksWebViewLifecyclePluginListener.this.activity.finish();
            }
        });
        systemWebViewDisabledDialogFragmentNewInstance.show(this.activity.getSupportFragmentManager(), (String) null);
        this.webViewLifecyclePluginListener.onDisabled();
    }
}
