package com.wdpr.ee.ra.rahybrid.ui.hybrid;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.WebViewInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.wdpr.ee.ra.rahybrid.CustomWebViewClient;
import com.wdpr.ee.ra.rahybrid.R$id;
import com.wdpr.ee.ra.rahybrid.R$layout;
import com.wdpr.ee.ra.rahybrid.WebServer;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import com.wdpr.ee.ra.rahybrid.util.CookiesAndHeadersUtil;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import com.wdpr.ee.ra.rahybrid.util.UserAgentUtil;
import java.net.HttpCookie;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class HybridFragment extends Fragment implements TraceFieldInterface {
    public static final String TAG = "HybridFragment";
    public Trace _nr_trace;
    private HybridInteractorLogic interactor;
    private WebServer webServer;
    public WebView webView;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "HybridFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "HybridFragment#onCreateView", null);
        }
        if (isWebViewSystemEnable()) {
            viewInflate = layoutInflater.inflate(R$layout.fragment_hybrid_fragment, viewGroup, false);
            this.webView = (WebView) viewInflate.findViewById(R$id.hybrid_fragment_webview);
            setupWebView();
        } else {
            this.webView = null;
        }
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        HybridInteractorLogic hybridInteractorLogic = this.interactor;
        if (hybridInteractorLogic != null) {
            hybridInteractorLogic.onViewCreated();
        }
    }

    @SuppressLint({"WebViewApiAvailability"})
    private boolean isWebViewSystemEnable() {
        return WebView.getCurrentWebViewPackage() != null;
    }

    public void loadUrl(EntryPointsConfig entryPointsConfig, List<HttpCookie> list, Map<String, String> map) {
        if (this.webView != null) {
            HybridInteractorLogic hybridInteractorLogic = this.interactor;
            WebViewClient webViewClient = (hybridInteractorLogic == null || hybridInteractorLogic.getNavigationInteractor() == null || this.interactor.getNavigationInteractor().getWebViewBridge() == null) ? null : this.interactor.getNavigationInteractor().getWebViewBridge().getWebViewClient();
            Uri uri = Uri.parse(entryPointsConfig.getStartUrl());
            String str = TAG;
            RAHybridLog.d(str, "loadUrl: Loading " + uri.toString());
            if (list != null && !list.isEmpty()) {
                loadCookies(entryPointsConfig, list);
            }
            if (webViewClient instanceof CustomWebViewClient) {
                CustomWebViewClient customWebViewClient = (CustomWebViewClient) webViewClient;
                customWebViewClient.initializeWebViewLoadTimeOutHandlers(entryPointsConfig);
                customWebViewClient.setWebServer(this.webServer);
            }
            if (map != null && !map.isEmpty()) {
                RAHybridLog.d(str, "loadHTTPHeaders: Loading " + map.toString());
                WebView webView = this.webView;
                String string = uri.toString();
                if (webView == null) {
                    webView.loadUrl(string, map);
                    return;
                } else {
                    WebViewInstrumentation.loadUrl(webView, string, map);
                    return;
                }
            }
            WebView webView2 = this.webView;
            String string2 = uri.toString();
            if (webView2 == null) {
                webView2.loadUrl(string2);
                return;
            } else {
                WebViewInstrumentation.loadUrl(webView2, string2);
                return;
            }
        }
        if (isWebViewSystemEnable()) {
            return;
        }
        HybridInteractorLogic hybridInteractorLogic2 = this.interactor;
        if (hybridInteractorLogic2 instanceof HybridInteractor) {
            ((WebViewLifecyclePlugin) ((HybridInteractor) hybridInteractorLogic2).getPluginStore().getPlugin("WebViewLifecyclePlugin")).updateWebViewDisabled();
        }
    }

    public void loadCookies(EntryPointsConfig entryPointsConfig, List<HttpCookie> list) {
        RAHybridLog.d(TAG, "loadCookies: Loading " + list.toString());
        Uri uri = Uri.parse(entryPointsConfig.getStartUrl());
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        for (HttpCookie httpCookie : list) {
            if ("https".equals(uri.getScheme())) {
                httpCookie.setSecure(true);
            }
            if (httpCookie.getPath() == null) {
                httpCookie.setPath("/");
            }
            if (httpCookie.getDomain() == null) {
                httpCookie.setDomain(uri.getHost());
            } else if (uri.getHost() != null) {
                uri = Uri.parse(entryPointsConfig.getStartUrl().replace(uri.getHost(), httpCookie.getDomain()));
            }
            cookieManager.setCookie(uri.toString(), CookiesAndHeadersUtil.buildCookieString(httpCookie));
            cookieManager.flush();
        }
    }

    public void setupWebView() {
        this.webView.getSettings().setUserAgentString(UserAgentUtil.buildUserAgentString(this.webView));
        this.webView.requestFocusFromTouch();
        HybridInteractorLogic hybridInteractorLogic = this.interactor;
        if (hybridInteractorLogic != null) {
            hybridInteractorLogic.webViewCreated(this.webView);
        }
    }

    public WebView getWebView() {
        return this.webView;
    }

    public HybridInteractorLogic getInteractor() {
        return this.interactor;
    }

    public void setInteractor(HybridInteractorLogic hybridInteractorLogic) {
        this.interactor = hybridInteractorLogic;
    }

    public void setWebServer(WebServer webServer) {
        this.webServer = webServer;
    }
}
