package com.go.disney.disneycruise.athome.hybrid.plugin;

import android.view.ViewGroup;
import android.webkit.WebView;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;

/* JADX INFO: loaded from: classes5.dex */
public class WebViewLifecycleHandler implements WebViewLifecyclePluginListener {
    public DCLEventHandler handler;

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onDisabled() {
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onLoading(WebView webView, int i, String url) {
    }

    public WebViewLifecycleHandler(DCLEventHandler handler) {
        this.handler = handler;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onStart(WebView webView, String url) {
        DCLEventHandler dCLEventHandler = this.handler;
        if (dCLEventHandler != null) {
            dCLEventHandler.showProgressDialog(true);
            this.handler.setUrl(url);
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onFinish(WebView webView, String url) {
        DCLEventHandler dCLEventHandler = this.handler;
        if (dCLEventHandler == null || dCLEventHandler.isOnBoardModule()) {
            return;
        }
        this.handler.showProgressDialog(false);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onReady(WebView webView, String jsonResponse, String url) {
        DCLEventHandler dCLEventHandler = this.handler;
        if (dCLEventHandler != null) {
            dCLEventHandler.showProgressDialog(false);
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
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

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onError(WebView webView, int errorType, int errorCode, String description, String url) {
        DCLEventHandler dCLEventHandler = this.handler;
        if (dCLEventHandler != null) {
            dCLEventHandler.handleErrorFlow("", description, Integer.valueOf(errorCode), url);
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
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
