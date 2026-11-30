package com.threatmetrix.TrustDefenderMobile;

import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class WebChromeWrapper extends WebChromeClient {
    private final String TAG = WebChromeWrapper.class.getName();
    private final JavaScriptInterface m_jsInterface;

    public WebChromeWrapper(JavaScriptInterface javaScriptInterface) {
        this.m_jsInterface = javaScriptInterface;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        this.m_jsInterface.getString(str2);
        jsResult.confirm();
        return true;
    }
}
