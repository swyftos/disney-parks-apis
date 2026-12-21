package com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle;

import android.webkit.WebView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface WebViewLifecyclePluginListener {
    void onCancel(WebView webView, int i, String str);

    void onDisabled();

    void onError(WebView webView, int i, int i2, String str, String str2);

    void onFinish(WebView webView, String str);

    void onLoading(WebView webView, int i, String str);

    void onReady(WebView webView, String str, String str2);

    void onStart(WebView webView, String str);

    void onTimeout(WebView webView, int i, String str, String str2);
}
