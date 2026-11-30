package com.disney.wdpro.facialpass.ui.views;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.facialpass.Utils.FacialDeeplinkUtils;
import com.disney.wdpro.facialpass.Utils.RealNameFacialAnalyticsUtils;
import com.disney.wdpro.facialpass.di.FacialNavigationEntriesProvider;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.Loader;
import com.google.common.net.HttpHeaders;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FacialWebView extends LinearLayout {
    public static int BOTTOM_DEVIATION = 5;
    private static final String LANGUAGE_EN = "en";
    private static final String LANGUAGE_ZH = "zh";

    @Inject
    protected AnalyticsHelper analyticsHelper;
    private WebviewContentHightInterface contentHightInterface;
    private Context context;

    @Inject
    protected FacialPassEnvironment facialPassEnvironment;
    private FacialWebViewStateInterface facialWebViewStateInterface;

    @Inject
    protected FacialNavigationEntriesProvider navigationEntriesProvider;
    private boolean optIn;
    private boolean optOut;
    private ScrollPositionInterface scrollInterface;
    private String url;
    private LinearLayout webContainerLinearLayout;
    public ScrollListenWebview webView;
    private Loader webviewLoader;

    public interface FacialWebViewStateInterface {
        void onWebviewLoadError();

        void onWebviewLoadSuccess();

        void onWebviewLoading();
    }

    @NBSInstrumented
    private class FacialWebviewClient extends NBSWebViewClient {
        private boolean isNetworkError;

        private FacialWebviewClient() {
            this.isNetworkError = false;
        }

        private void webviewLoadError() {
            this.isNetworkError = true;
            FacialWebView.this.webviewLoader.setVisibility(8);
            FacialWebView.this.webContainerLinearLayout.setVisibility(8);
            if (FacialWebView.this.facialWebViewStateInterface != null) {
                FacialWebView.this.facialWebViewStateInterface.onWebviewLoadError();
            }
        }

        private void webviewLoadSuccess() {
            if (this.isNetworkError) {
                return;
            }
            FacialWebView.this.webviewLoader.setVisibility(8);
            FacialWebView.this.webContainerLinearLayout.setVisibility(0);
            if (FacialWebView.this.facialWebViewStateInterface != null) {
                FacialWebView.this.facialWebViewStateInterface.onWebviewLoadSuccess();
            }
        }

        private void webviewLoading() {
            this.isNetworkError = false;
            FacialWebView.this.webContainerLinearLayout.setVisibility(8);
            FacialWebView.this.webviewLoader.setVisibility(0);
            if (FacialWebView.this.facialWebViewStateInterface != null) {
                FacialWebView.this.facialWebViewStateInterface.onWebviewLoading();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            webviewLoadSuccess();
            if (FacialWebView.this.webView.getProgress() == 100) {
                FacialWebView.this.webView.postDelayed(new Runnable() { // from class: com.disney.wdpro.facialpass.ui.views.FacialWebView.FacialWebviewClient.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        if (!((Activity) FacialWebView.this.context).isFinishing()) {
                            float contentHeight = FacialWebView.this.webView.getContentHeight() * FacialWebView.this.webView.getScale();
                            if (FacialWebView.this.contentHightInterface != null) {
                                FacialWebView.this.contentHightInterface.onContentHeight((int) contentHeight);
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, 500L);
            }
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            webviewLoading();
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            webviewLoadError();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (webResourceRequest.getUrl() != null) {
                return FacialWebView.this.shouldOpenUrlByBrowser(webView, webResourceRequest.getUrl().toString());
            }
            return false;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return FacialWebView.this.shouldOpenUrlByBrowser(webView, str);
        }
    }

    public interface ScrollPositionInterface {
        void onScrollChanged(boolean z);
    }

    public interface WebviewContentHightInterface {
        void onContentHeight(int i);
    }

    public FacialWebView(Context context) {
        super(context);
        this.optIn = false;
        this.optOut = false;
        this.context = context;
    }

    public FacialWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.optIn = false;
        this.optOut = false;
        this.context = context;
    }

    public FacialWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.optIn = false;
        this.optOut = false;
        this.context = context;
    }

    public FacialWebView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.optIn = false;
        this.optOut = false;
        this.context = context;
    }

    private void changeLayoutForAnnualPassRedeem() {
        LinearLayoutCompat.LayoutParams layoutParams = new LinearLayoutCompat.LayoutParams(-1, -2);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.margin_2);
        ((LinearLayout.LayoutParams) layoutParams).topMargin = getResources().getDimensionPixelSize(R.dimen.margin_tiny);
        ((LinearLayout.LayoutParams) layoutParams).leftMargin = dimensionPixelSize;
        ((LinearLayout.LayoutParams) layoutParams).rightMargin = dimensionPixelSize;
        this.webContainerLinearLayout.setBackgroundColor(getResources().getColor(R.color.transparent));
        this.webContainerLinearLayout.setLayoutParams(layoutParams);
    }

    public static Map getAcceptLanguageUrl() {
        HashMap map = new HashMap();
        map.put(HttpHeaders.ACCEPT_LANGUAGE, Locale.getDefault().getLanguage().equals("zh") ? "zh" : "en");
        return map;
    }

    private void init(boolean z) {
        View.inflate(this.context, com.disney.wdpro.facialpass.R.layout.facial_webview, this);
        this.webContainerLinearLayout = (LinearLayout) findViewById(com.disney.wdpro.facialpass.R.id.web_container_linearlayout);
        this.webviewLoader = (Loader) findViewById(com.disney.wdpro.facialpass.R.id.loader);
        ScrollListenWebview scrollListenWebview = new ScrollListenWebview(this.context);
        this.webView = scrollListenWebview;
        scrollListenWebview.setHorizontalScrollBarEnabled(false);
        this.webContainerLinearLayout.addView(this.webView);
        if (z) {
            changeLayoutForAnnualPassRedeem();
        }
        ((FacialPassComponentProvider) ((Activity) this.context).getApplication()).getFacialPassComponent().inject(this);
    }

    private void loadUrl() {
        setWebSetting();
        ScrollListenWebview scrollListenWebview = this.webView;
        String str = this.url;
        Map<String, String> acceptLanguageUrl = getAcceptLanguageUrl();
        JSHookAop.loadUrl(scrollListenWebview, str, acceptLanguageUrl);
        if (scrollListenWebview == null) {
            scrollListenWebview.loadUrl(str, acceptLanguageUrl);
        } else {
            NBSWebLoadInstrument.loadUrl((View) scrollListenWebview, str, acceptLanguageUrl);
        }
    }

    private void setWebSetting() {
        WebSettings settings = this.webView.getSettings();
        settings.setCacheMode(-1);
        settings.setJavaScriptEnabled(!this.url.startsWith("file://"));
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setSavePassword(false);
        settings.setAllowFileAccess(false);
        this.webView.setWebViewClient(new FacialWebviewClient());
        webViewScroolChangeListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldOpenUrlByBrowser(WebView webView, String str) {
        if (str != null && str.startsWith("http")) {
            RealNameFacialAnalyticsUtils.INSTANCE.handleWebViewUrlTracking(this.analyticsHelper, str, this.optIn, this.optOut);
            ((BaseActivity) webView.getContext()).navigate("", this.navigationEntriesProvider.getHybridNavigationEntry(str, false));
            return true;
        }
        if (!str.startsWith("wdpr-shdr://")) {
            return false;
        }
        String[] strArrSplit = str.split("wdpr-shdr://");
        if (strArrSplit.length > 0) {
            FacialDeeplinkUtils.INSTANCE.jumpToHybridView(this.analyticsHelper, this.facialPassEnvironment, strArrSplit[1], this.context);
        }
        return true;
    }

    private void webViewScroolChangeListener() {
        this.webView.setOnCustomScroolChangeListener(new ScrollListenWebview.ScrollInterface() { // from class: com.disney.wdpro.facialpass.ui.views.FacialWebView.1
            @Override // com.disney.wdpro.facialpass.ui.views.ScrollListenWebview.ScrollInterface
            public void onScrollChanged(int i, int i2, int i3, int i4) {
                if ((FacialWebView.this.webView.getContentHeight() * FacialWebView.this.webView.getScale()) - (FacialWebView.this.webView.getHeight() + FacialWebView.this.webView.getScrollY()) >= FacialWebView.BOTTOM_DEVIATION || FacialWebView.this.scrollInterface == null) {
                    return;
                }
                FacialWebView.this.scrollInterface.onScrollChanged(true);
            }
        });
    }

    public void clearWebView() {
        ScrollListenWebview scrollListenWebview = this.webView;
        if (scrollListenWebview != null) {
            scrollListenWebview.removeAllViewsInLayout();
            this.webView.destroy();
            this.webView.removeAllViews();
            this.webView = null;
        }
    }

    public void load(String str) {
        load(str, false);
    }

    public void load(String str, boolean z) {
        this.url = str;
        init(z);
        loadUrl();
    }

    public boolean onBackKeyDown() {
        ScrollListenWebview scrollListenWebview = this.webView;
        if (scrollListenWebview == null || !scrollListenWebview.canGoBack()) {
            return false;
        }
        this.webView.goBack();
        return true;
    }

    public void onDestroy() {
        LinearLayout linearLayout = this.webContainerLinearLayout;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        clearWebView();
    }

    public void onPause() {
        ScrollListenWebview scrollListenWebview = this.webView;
        if (scrollListenWebview != null) {
            scrollListenWebview.onPause();
        }
    }

    public void onResume() {
        ScrollListenWebview scrollListenWebview = this.webView;
        if (scrollListenWebview != null) {
            scrollListenWebview.onResume();
        }
    }

    public void setContentHightInterface(WebviewContentHightInterface webviewContentHightInterface) {
        this.contentHightInterface = webviewContentHightInterface;
    }

    public void setFacialWebViewStateInterface(FacialWebViewStateInterface facialWebViewStateInterface) {
        this.facialWebViewStateInterface = facialWebViewStateInterface;
    }

    public void setOnCustomScroolChangeListener(ScrollPositionInterface scrollPositionInterface) {
        this.scrollInterface = scrollPositionInterface;
    }

    public void setOptInAndOptOutType(boolean z, boolean z2) {
        this.optIn = z;
        this.optOut = z2;
    }
}
