package com.braintreepayments.popupbridge;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.appcompat.app.d;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import com.braintreepayments.browserswitch.BrowserSwitchFragment;
import com.braintreepayments.browserswitch.BrowserSwitchResult;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public class PopupBridge extends BrowserSwitchFragment {
    public static final String POPUP_BRIDGE_NAME = "popupBridge";
    public static final String POPUP_BRIDGE_URL_HOST = "popupbridgev1";
    private static final String TAG = "com.braintreepayments.popupbridge";
    private PopupBridgeMessageListener mMessageListener;
    private PopupBridgeNavigationListener mNavigationListener;
    private String mReturnUrlScheme;
    private WebView mWebView;

    @SuppressLint({"SetJavaScriptEnabled"})
    public static PopupBridge newInstance(d dVar, WebView webView) throws IllegalArgumentException {
        return newInstance((r) dVar, webView);
    }

    private void runJavaScriptInWebView(final String str) {
        this.mWebView.post(new Runnable() { // from class: com.braintreepayments.popupbridge.PopupBridge.1
            @Override // java.lang.Runnable
            public void run() {
                PopupBridge.this.mWebView.evaluateJavascript(str, null);
            }
        });
    }

    @JavascriptInterface
    public String getReturnUrlPrefix() {
        return String.format("%s://%s/", getReturnUrlScheme(), POPUP_BRIDGE_URL_HOST);
    }

    @Override // com.braintreepayments.browserswitch.BrowserSwitchFragment
    public String getReturnUrlScheme() {
        return this.mReturnUrlScheme;
    }

    @Override // com.braintreepayments.browserswitch.BrowserSwitchFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mReturnUrlScheme = context.getPackageName().toLowerCase().replace("_", ResidentOffersDataFactory.EMPTY_STRING) + ".popupbridge";
    }

    @Override // com.braintreepayments.browserswitch.BrowserSwitchFragment, com.braintreepayments.browserswitch.BrowserSwitchListener
    public void onBrowserSwitchResult(int i, BrowserSwitchResult browserSwitchResult, Uri uri) {
        String string;
        if (browserSwitchResult.getStatus() == 2) {
            runJavaScriptInWebView("if (typeof window.popupBridge.onCancel === 'function') {  window.popupBridge.onCancel();} else {  window.popupBridge.onComplete(null, null);}");
            return;
        }
        String str = null;
        if (browserSwitchResult.getStatus() == 1) {
            if (uri == null || !uri.getScheme().equals(getReturnUrlScheme()) || !uri.getHost().equals(POPUP_BRIDGE_URL_HOST)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                for (String str2 : queryParameterNames) {
                    try {
                        jSONObject2.put(str2, uri.getQueryParameter(str2));
                    } catch (JSONException e) {
                        str = "new Error('Failed to parse query items from return URL. " + e.getLocalizedMessage() + "')";
                    }
                }
            }
            try {
                jSONObject.put("path", uri.getPath());
                jSONObject.put("queryItems", jSONObject2);
                jSONObject.put("hash", uri.getFragment());
            } catch (JSONException unused) {
            }
            string = JSONObjectInstrumentation.toString(jSONObject);
        } else if (browserSwitchResult.getStatus() == 3) {
            str = "new Error('" + browserSwitchResult.getErrorMessage() + "')";
            string = null;
        } else {
            string = null;
        }
        runJavaScriptInWebView(String.format("window.popupBridge.onComplete(%s, %s);", str, string));
    }

    @Override // com.braintreepayments.browserswitch.BrowserSwitchFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @JavascriptInterface
    public void open(String str) {
        browserSwitch(1, str);
        PopupBridgeNavigationListener popupBridgeNavigationListener = this.mNavigationListener;
        if (popupBridgeNavigationListener != null) {
            popupBridgeNavigationListener.onUrlOpened(str);
        }
    }

    @JavascriptInterface
    public void sendMessage(String str) {
        PopupBridgeMessageListener popupBridgeMessageListener = this.mMessageListener;
        if (popupBridgeMessageListener != null) {
            popupBridgeMessageListener.onMessageReceived(str, null);
        }
    }

    public void setMessageListener(PopupBridgeMessageListener popupBridgeMessageListener) {
        this.mMessageListener = popupBridgeMessageListener;
    }

    public void setNavigationListener(PopupBridgeNavigationListener popupBridgeNavigationListener) {
        this.mNavigationListener = popupBridgeNavigationListener;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public static PopupBridge newInstance(r rVar, WebView webView) throws IllegalArgumentException {
        if (rVar == null) {
            throw new IllegalArgumentException("Activity is null");
        }
        if (webView == null) {
            throw new IllegalArgumentException("WebView is null");
        }
        FragmentManager supportFragmentManager = rVar.getSupportFragmentManager();
        PopupBridge popupBridge = (PopupBridge) supportFragmentManager.p0("com.braintreepayments.popupbridge");
        if (popupBridge == null) {
            popupBridge = new PopupBridge();
            popupBridge.setArguments(new Bundle());
            try {
                try {
                    supportFragmentManager.r().f(popupBridge, "com.braintreepayments.popupbridge").m();
                } catch (IllegalStateException | NullPointerException unused) {
                    supportFragmentManager.r().f(popupBridge, "com.braintreepayments.popupbridge").k();
                    try {
                        supportFragmentManager.k0();
                    } catch (IllegalStateException unused2) {
                    }
                }
            } catch (IllegalStateException e) {
                throw new IllegalArgumentException(e.getMessage());
            }
        }
        webView.getSettings().setJavaScriptEnabled(true);
        popupBridge.mWebView = webView;
        webView.addJavascriptInterface(popupBridge, POPUP_BRIDGE_NAME);
        return popupBridge;
    }

    @JavascriptInterface
    public void sendMessage(String str, String str2) {
        PopupBridgeMessageListener popupBridgeMessageListener = this.mMessageListener;
        if (popupBridgeMessageListener != null) {
            popupBridgeMessageListener.onMessageReceived(str, str2);
        }
    }
}
