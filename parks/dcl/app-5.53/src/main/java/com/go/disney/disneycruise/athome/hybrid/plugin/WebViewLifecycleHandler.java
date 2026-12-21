package com.go.disney.disneycruise.athome.hybrid.plugin;

import android.view.ViewGroup;
import android.webkit.WebView;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class WebViewLifecycleHandler implements WebViewLifecyclePluginListener {
    public DCLEventHandler handler;

    public void onDisabled() {
    }

    public void onLoading(WebView webView, int i, String url) {
    }

    public WebViewLifecycleHandler(DCLEventHandler handler) {
        this.handler = handler;
    }

    public void onStart(WebView webView, String url) {
        DCLEventHandler dCLEventHandler = this.handler;
        if (dCLEventHandler != null) {
            dCLEventHandler.showProgressDialog(true);
            this.handler.setUrl(url);
        }
    }

    public void onFinish(WebView webView, String url) {
        DCLEventHandler dCLEventHandler = this.handler;
        if (dCLEventHandler == null || dCLEventHandler.isOnBoardModule()) {
            return;
        }
        this.handler.showProgressDialog(false);
    }

    public void onReady(WebView webView, String jsonResponse, String url) {
        DCLEventHandler dCLEventHandler = this.handler;
        if (dCLEventHandler != null) {
            dCLEventHandler.onHybridReady();
            this.handler.showProgressDialog(false);
        }
    }

    public void onCancel(WebView webView, int cancelType, String url) {
        DCLEventHandler dCLEventHandler = this.handler;
        if (dCLEventHandler != null) {
            dCLEventHandler.showProgressDialog(false);
            if (webView.getParent() != null) {
                ((ViewGroup) webView.getParent()).removeView(webView);
            }
            webView.destroy();
            this.handler.safeFinish();
        }
    }

    public void onError(WebView webView, int errorType, int errorCode, String description, String url) {
        DCLEventHandler dCLEventHandler = this.handler;
        if (dCLEventHandler != null) {
            dCLEventHandler.handleErrorFlow("", description, Integer.valueOf(errorCode), url);
        }
    }

    public void onTimeout(WebView webView, int timeoutType, String description, String url) {
        if (this.handler != null) {
            if (webView.getParent() != null) {
                ((ViewGroup) webView.getParent()).removeView(webView);
            }
            webView.destroy();
            this.handler.handleTimeout(description, url);
        }
    }
}
