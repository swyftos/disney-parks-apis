package com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import com.wdpr.ee.ra.rahybrid.WebViewLifecycleInfoProvider;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class WebViewLifecyclePlugin extends Plugin implements WebViewLifecycleObservable, WebViewErrorObservable {
    public static final String ID = "WebViewLifecyclePlugin";
    private List<Integer> loadingStateTrackerList;
    private WebViewLifecyclePluginListener webViewLifecyclePluginListener;

    public WebViewLifecyclePlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        this.loadingStateTrackerList = new ArrayList();
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return ID;
    }

    public void setWebViewLifecyclePluginListener(WebViewLifecyclePluginListener webViewLifecyclePluginListener) {
        this.webViewLifecyclePluginListener = webViewLifecyclePluginListener;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewErrorObservable
    public void updateWebViewDisabled() {
        WebViewLifecyclePluginListener webViewLifecyclePluginListener = this.webViewLifecyclePluginListener;
        if (webViewLifecyclePluginListener != null) {
            webViewLifecyclePluginListener.onDisabled();
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecycleObservable
    @SuppressLint({"SwitchIntDef"})
    public void updateWebViewStateChange(WebViewLifecycleInfoProvider webViewLifecycleInfoProvider) {
        RAHybridLog.d(ID, "updateWebViewStateChange() URL : " + webViewLifecycleInfoProvider.getUrl());
        if (this.webViewLifecyclePluginListener != null) {
            WebView webView = webViewLifecycleInfoProvider.getWebView();
            String url = webViewLifecycleInfoProvider.getUrl();
            switch (webViewLifecycleInfoProvider.getLifeCycleState()) {
                case WebViewLifecycleInfoProvider.LifecycleState.START /* 2001 */:
                    this.loadingStateTrackerList.clear();
                    this.webViewLifecyclePluginListener.onStart(webView, url);
                    break;
                case 2002:
                    int progressValue = webViewLifecycleInfoProvider.getProgressValue();
                    if (!this.loadingStateTrackerList.contains(Integer.valueOf(progressValue))) {
                        this.loadingStateTrackerList.add(Integer.valueOf(progressValue));
                        this.webViewLifecyclePluginListener.onLoading(webView, progressValue, url);
                    }
                    break;
                case WebViewLifecycleInfoProvider.LifecycleState.FINISH /* 2003 */:
                    this.webViewLifecyclePluginListener.onFinish(webView, url);
                    break;
                case WebViewLifecycleInfoProvider.LifecycleState.READY /* 2004 */:
                    this.webViewLifecyclePluginListener.onReady(webView, webViewLifecycleInfoProvider.getReadyJSONResponse(), url);
                    break;
                case WebViewLifecycleInfoProvider.LifecycleState.CANCEL /* 2005 */:
                    this.webViewLifecyclePluginListener.onCancel(webView, webViewLifecycleInfoProvider.getCancelType(), url);
                    break;
                case WebViewLifecycleInfoProvider.LifecycleState.ERROR /* 2006 */:
                    this.webViewLifecyclePluginListener.onError(webView, webViewLifecycleInfoProvider.getErrorType(), webViewLifecycleInfoProvider.getErrorCode(), webViewLifecycleInfoProvider.getDescription(), url);
                    break;
                case WebViewLifecycleInfoProvider.LifecycleState.TIMEOUT /* 2007 */:
                    this.webViewLifecyclePluginListener.onTimeout(webView, webViewLifecycleInfoProvider.getTimeoutType(), webViewLifecycleInfoProvider.getDescription(), url);
                    break;
            }
        }
    }
}
