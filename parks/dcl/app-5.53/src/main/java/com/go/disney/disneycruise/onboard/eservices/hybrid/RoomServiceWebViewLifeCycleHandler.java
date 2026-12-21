package com.go.disney.disneycruise.onboard.eservices.hybrid;

import android.webkit.WebView;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RoomServiceWebViewLifeCycleHandler implements WebViewLifecyclePluginListener {
    public RoomServiceEventHandler handler;

    public void onCancel(WebView webView, int i, String str) {
    }

    public void onDisabled() {
    }

    public void onFinish(WebView webView, String str) {
    }

    public void onLoading(WebView webView, int i, String str) {
    }

    public void onReady(WebView webView, String str, String str2) {
    }

    public void onStart(WebView webView, String str) {
    }

    public void onTimeout(WebView webView, int i, String str, String str2) {
    }

    public RoomServiceWebViewLifeCycleHandler(RoomServiceEventHandler roomServiceEventHandler) {
        this.handler = roomServiceEventHandler;
    }

    public void onError(WebView webView, int i, int i2, String str, String str2) {
        this.handler.showErrorBanner();
    }
}
