package com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import com.wdpr.ee.ra.rahybrid.WebViewLifecycleInfoProvider;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class WebViewLifecyclePlugin extends Plugin implements WebViewLifecycleObservable {
    private List<Integer> loadingStateTrackerList;
    private WebViewLifecyclePluginListener webViewLifecyclePluginListener;

    public WebViewLifecyclePlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        this.loadingStateTrackerList = new ArrayList();
    }

    public void setWebViewLifecyclePluginListener(WebViewLifecyclePluginListener webViewLifecyclePluginListener) {
        this.webViewLifecyclePluginListener = webViewLifecyclePluginListener;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "WebViewLifecyclePlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecycleObservable
    @SuppressLint({"SwitchIntDef"})
    public void updateWebViewStateChange(WebViewLifecycleInfoProvider webViewLifecycleInfoProvider) {
        RAHybridLog.d("WebViewLifecyclePlugin", "updateWebViewStateChange() URL : " + webViewLifecycleInfoProvider.getUrl());
        if (this.webViewLifecyclePluginListener != null) {
            WebView webView = webViewLifecycleInfoProvider.getWebView();
            String url = webViewLifecycleInfoProvider.getUrl();
            switch (webViewLifecycleInfoProvider.getLifeCycleState()) {
                case 2001:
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
                case 2003:
                    this.webViewLifecyclePluginListener.onFinish(webView, url);
                    break;
                case 2004:
                    this.webViewLifecyclePluginListener.onReady(webView, webViewLifecycleInfoProvider.getReadyJSONResponse(), url);
                    break;
                case 2005:
                    this.webViewLifecyclePluginListener.onCancel(webView, webViewLifecycleInfoProvider.getCancelType(), url);
                    break;
                case 2006:
                    this.webViewLifecyclePluginListener.onError(webView, webViewLifecycleInfoProvider.getErrorType(), webViewLifecycleInfoProvider.getErrorCode(), webViewLifecycleInfoProvider.getDescription(), url);
                    break;
                case 2007:
                    this.webViewLifecyclePluginListener.onTimeout(webView, webViewLifecycleInfoProvider.getTimeoutType(), webViewLifecycleInfoProvider.getDescription(), url);
                    break;
            }
        }
    }

    public void updateWebViewDisabled() {
        WebViewLifecyclePluginListener webViewLifecyclePluginListener = this.webViewLifecyclePluginListener;
        if (webViewLifecyclePluginListener != null) {
            webViewLifecyclePluginListener.onDisabled();
        }
    }
}
