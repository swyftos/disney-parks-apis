package com.threatmetrix.TrustDefenderMobile;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class JSExecutor extends WrapperHelper {
    private static final String TAG = "com.threatmetrix.TrustDefenderMobile.JSExecutor";
    private static final String jsInterfaceName = "androidJSInterface";
    private static final Method m_addJavascriptInterface;
    private static final Method m_evaluateJavascript;
    private static final Method m_getDefaultUserAgent;
    private static final Method m_removeJavascriptInterface;
    private static final Method m_setPluginState;
    private static final TreeMap<Integer, String> webkitVersions;
    private boolean javascriptInterfaceBroken;
    private boolean m_inited;
    private JavaScriptInterface m_jsInterface;
    private final boolean m_useWebView;
    private WebSettings m_webSettings;
    private WebView m_webView;

    static {
        String name = JSExecutor.class.getName();
        Method method = WrapperHelper.getMethod(WebView.class, "evaluateJavascript", String.class, ValueCallback.class);
        m_evaluateJavascript = method;
        if (method == null) {
            LogInstrumentation.e(name, "Failed to find expected function: evaluateJavascript");
        }
        Method method2 = WrapperHelper.getMethod(WebSettings.class, "getDefaultUserAgent", Context.class);
        m_getDefaultUserAgent = method2;
        if (method2 == null) {
            LogInstrumentation.e(name, "Failed to find expected function: getDefaultUserAgent");
        }
        Method method3 = WrapperHelper.getMethod(WebSettings.class, "setPluginState", WebSettings.PluginState.class);
        m_setPluginState = method3;
        if (method3 == null) {
            LogInstrumentation.e(name, "Failed to find expected function: setPluginState");
        }
        Method method4 = WrapperHelper.getMethod(WebView.class, "removeJavascriptInterface", String.class);
        m_removeJavascriptInterface = method4;
        if (method4 == null) {
            LogInstrumentation.e(name, "Failed to find expected function: removeJavascriptInterface");
        }
        Method method5 = WrapperHelper.getMethod(WebView.class, "addJavascriptInterface", Object.class, String.class);
        m_addJavascriptInterface = method5;
        if (method5 == null) {
            LogInstrumentation.e(name, "Failed to find expected function: addJavascriptInterface");
        }
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        webkitVersions = treeMap;
        treeMap.put(9, "533.1");
        treeMap.put(10, "533.1");
        treeMap.put(11, "533.1");
        treeMap.put(12, "533.1");
        treeMap.put(13, "534.13");
        treeMap.put(14, "534.30");
        treeMap.put(15, "534.30");
        treeMap.put(16, "534.30");
        treeMap.put(17, "534.30");
        treeMap.put(18, "534.30");
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public JSExecutor(Context context, JavaScriptInterface javaScriptInterface, boolean z) {
        this.m_webView = null;
        this.m_inited = false;
        this.m_jsInterface = null;
        this.javascriptInterfaceBroken = false;
        this.javascriptInterfaceBroken = isBrokenJSInterface();
        String str = Build.VERSION.RELEASE;
        hasAsyncInterface();
        this.m_jsInterface = javaScriptInterface;
        this.m_useWebView = z;
        if (z) {
            boolean zHasWebView = SingletonWebView.hasWebView();
            this.m_inited = false;
            WebView singletonWebView = SingletonWebView.getInstance(context);
            this.m_webView = singletonWebView;
            if (singletonWebView == null) {
                return;
            }
            if (zHasWebView && !this.m_inited) {
                LogInstrumentation.w(TAG, "WebView re-used from previous instance. Using a short-lived TrustDefenderMobile object is not recommended. Better profiling performance will be achieved by re-using a long-lived TrustDefenderMobile instance");
            }
            if (this.m_jsInterface == null) {
                this.m_jsInterface = new JavaScriptInterface(null);
            }
            WebViewClient webViewClient = new WebViewClient();
            WebSettings settings = this.m_webView.getSettings();
            this.m_webSettings = settings;
            settings.setJavaScriptEnabled(true);
            WrapperHelper.invoke(this.m_webSettings, m_setPluginState, WebSettings.PluginState.ON);
            this.m_webView.setVisibility(4);
            if (!this.javascriptInterfaceBroken) {
                WrapperHelper.invoke(this.m_webView, m_removeJavascriptInterface, jsInterfaceName);
            }
            this.m_webView.setWebViewClient(webViewClient);
            if (hasAsyncInterface()) {
                if (this.m_jsInterface.latch == null) {
                    LogInstrumentation.e(TAG, "alternate JS interface but no global latch");
                }
            } else {
                if (!this.javascriptInterfaceBroken) {
                    WrapperHelper.invoke(this.m_webView, m_addJavascriptInterface, this.m_jsInterface, jsInterfaceName);
                    return;
                }
                if (this.m_jsInterface.latch == null) {
                    LogInstrumentation.e(TAG, "broken JS interface but no global latch");
                }
                this.m_webView.setWebChromeClient(new WebChromeWrapper(this.m_jsInterface));
            }
        }
    }

    public static boolean hasAsyncInterface() {
        return m_evaluateJavascript != null;
    }

    public static boolean isBrokenJSInterface() {
        try {
            return Build.VERSION.RELEASE.startsWith("2.3");
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    public final String getJSResult(String str) throws InterruptedException {
        CountDownLatch countDownLatch;
        String str2;
        if (!this.m_inited) {
            return null;
        }
        if (Thread.currentThread().isInterrupted()) {
            return Utils.Str.EMPTY_STRING;
        }
        if (this.javascriptInterfaceBroken || hasAsyncInterface()) {
            countDownLatch = null;
        } else {
            countDownLatch = new CountDownLatch(1);
            this.m_jsInterface.setLatch(countDownLatch);
        }
        if (hasAsyncInterface()) {
            str2 = "javascript:(function(){try{return " + str + " + \"\";}catch(js_eval_err){return '';}})();";
        } else if (this.javascriptInterfaceBroken) {
            str2 = "javascript:alert((function(){try{return " + str + " + \"\";}catch(js_eval_err){return '';}})());";
        } else {
            str2 = "javascript:window.androidJSInterface.getString((function(){try{return " + str + " + \"\";}catch(js_eval_err){return '';}})());";
        }
        this.m_jsInterface.returnedValue = null;
        if (hasAsyncInterface()) {
            try {
                m_evaluateJavascript.invoke(this.m_webView, str2, this.m_jsInterface);
            } catch (IllegalAccessException e) {
                LogInstrumentation.e(TAG, "getJSResult() invoke failed: ", e);
                if (this.m_jsInterface.latch != null) {
                    this.m_jsInterface.latch.hashCode();
                    this.m_jsInterface.latch.getCount();
                    this.m_jsInterface.latch.countDown();
                }
            } catch (IllegalArgumentException e2) {
                LogInstrumentation.e(TAG, "getJSResult() invoke failed: ", e2);
                if (this.m_jsInterface.latch != null) {
                    this.m_jsInterface.latch.hashCode();
                    this.m_jsInterface.latch.getCount();
                    this.m_jsInterface.latch.countDown();
                }
            } catch (InvocationTargetException e3) {
                LogInstrumentation.e(TAG, "getJSResult() invoke failed: ", e3);
                if (this.m_jsInterface.latch != null) {
                    this.m_jsInterface.latch.hashCode();
                    this.m_jsInterface.latch.getCount();
                    this.m_jsInterface.latch.countDown();
                }
            }
        } else {
            WebView webView = this.m_webView;
            WebViewInstrumentationCallbacks.loadUrlCalled(webView);
            webView.loadUrl(str2);
        }
        if (this.javascriptInterfaceBroken || hasAsyncInterface()) {
            return null;
        }
        if (countDownLatch != null) {
            countDownLatch.hashCode();
            countDownLatch.getCount();
            if (!countDownLatch.await(5L, TimeUnit.SECONDS)) {
                countDownLatch.hashCode();
                countDownLatch.getCount();
            }
        } else {
            LogInstrumentation.e(TAG, "latch == null");
        }
        if (this.m_jsInterface.returnedValue != null) {
            String str3 = this.m_jsInterface.returnedValue;
        }
        return this.m_jsInterface.returnedValue;
    }

    public final String getUserAgentString(Context context) {
        WebSettings webSettings;
        String userAgentString = (String) WrapperHelper.invoke(null, m_getDefaultUserAgent, context);
        if (userAgentString != null && !userAgentString.isEmpty()) {
            return userAgentString;
        }
        if (this.m_useWebView && (webSettings = this.m_webSettings) != null) {
            userAgentString = webSettings.getUserAgentString();
        }
        return (userAgentString == null || userAgentString.isEmpty()) ? getUserAgentString() : userAgentString;
    }

    public final boolean hasBadOptions(boolean z) {
        return (z == this.m_useWebView && this.m_inited) ? false : true;
    }

    public final void init() throws InterruptedException {
        String str;
        CountDownLatch countDownLatch;
        if (this.m_inited) {
            return;
        }
        if (this.m_webView == null) {
            this.m_inited = true;
            return;
        }
        if (this.javascriptInterfaceBroken || hasAsyncInterface()) {
            str = "<html><head></head><body></body></html>";
            countDownLatch = null;
        } else {
            countDownLatch = new CountDownLatch(1);
            countDownLatch.hashCode();
            countDownLatch.getCount();
            this.m_jsInterface.setLatch(countDownLatch);
            this.m_jsInterface.returnedValue = null;
            str = "<html><head></head><body onLoad='javascript:window.androidJSInterface.getString(1)'></body></html>";
        }
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        this.m_webView.loadData(str, "text/html", null);
        if (this.javascriptInterfaceBroken || countDownLatch == null || hasAsyncInterface()) {
            this.m_inited = true;
            return;
        }
        countDownLatch.hashCode();
        countDownLatch.getCount();
        if (!countDownLatch.await(5L, TimeUnit.SECONDS)) {
            LogInstrumentation.e(TAG, "timed out waiting for javascript");
            return;
        }
        this.m_inited = true;
        countDownLatch.getCount();
        if (this.m_jsInterface.returnedValue == null) {
            return;
        }
        String str2 = this.m_jsInterface.returnedValue;
    }

    public static String getUserAgentString() {
        String str;
        TreeMap<Integer, String> treeMap = webkitVersions;
        int i = Build.VERSION.SDK_INT;
        if (treeMap.containsKey(Integer.valueOf(i))) {
            str = treeMap.get(Integer.valueOf(i));
        } else {
            str = treeMap.lastEntry().getValue() + "+";
        }
        String language = Locale.getDefault().getLanguage();
        String country = Locale.getDefault().getCountry();
        if (!country.isEmpty()) {
            language = language + "-" + country;
        }
        return "Mozilla/5.0 (Linux; U; Android " + Build.VERSION.RELEASE + "; " + language.toLowerCase(Locale.US) + "; " + Build.MODEL + " Build/" + Build.DISPLAY + ") AppleWebKit/" + str + " (KHTML, like Gecko) Version/4.0 Mobile Safari/" + str + Constants.SINGLE_SPACE + TrustDefenderMobileCore.version;
    }
}
