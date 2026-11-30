package com.wdpr.ee.ra.rahybrid;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JavascriptInterface;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.plugin.camera.CameraPermissionPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.FileChooserDelegable;
import com.wdpr.ee.ra.rahybrid.plugin.geolocation.GeoLocationPermissionPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecycleObservable;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridNavigationInteractor;
import com.wdpr.ee.ra.rahybrid.util.DebuggableUtil;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import com.wdpr.ee.ra.rahybrid.util.UserAgentUtil;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import org.bouncycastle.apache.bzip2.BZip2Constants;

/* JADX INFO: loaded from: classes6.dex */
public class WebViewBridge {
    private final HashMap<String, CallbackHandler<?>> callbackHandlerMapping;
    private EntryPointsConfig entryPointsConfig;
    private List<String> pluginList;
    private final WebChromeClient webChromeClient;
    private final WebView webView;
    private CustomWebViewClient webViewClient;

    private WebViewBridge(WebView webView, EntryPointsConfig entryPointsConfig, WebViewClient webViewClient, WebChromeClient webChromeClient, HashMap<String, CallbackHandler<?>> map, boolean z, List<WebViewLifecycleObservable> list, HybridNavigationInteractor hybridNavigationInteractor, WebServer webServer, FileChooserDelegable fileChooserDelegable, GeoLocationPermissionPluginListener geoLocationPermissionPluginListener, CameraPermissionPluginListener cameraPermissionPluginListener) {
        CustomWebViewClient customWebViewClient = new CustomWebViewClient(webView, webViewClient, this, entryPointsConfig, z, hybridNavigationInteractor);
        customWebViewClient.setWebViewLifecycleObservableList(list);
        if (webServer != null) {
            customWebViewClient.setWebServer(webServer);
        }
        this.entryPointsConfig = entryPointsConfig;
        this.callbackHandlerMapping = map;
        this.webViewClient = customWebViewClient;
        this.webChromeClient = webChromeClient;
        this.webView = webView;
        configureWebView(webView, customWebViewClient, webChromeClient, fileChooserDelegable, geoLocationPermissionPluginListener, cameraPermissionPluginListener);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void configureWebView(WebView webView, CustomWebViewClient customWebViewClient, WebChromeClient webChromeClient, FileChooserDelegable fileChooserDelegable, GeoLocationPermissionPluginListener geoLocationPermissionPluginListener, CameraPermissionPluginListener cameraPermissionPluginListener) {
        WebViewBridge webViewBridge;
        webView.setWebViewClient(customWebViewClient);
        if (webChromeClient != null) {
            webView.setWebChromeClient(webChromeClient);
            webViewBridge = this;
        } else {
            webViewBridge = this;
            webView.setWebChromeClient(new WebChromeClient(fileChooserDelegable, customWebViewClient, geoLocationPermissionPluginListener, cameraPermissionPluginListener) { // from class: com.wdpr.ee.ra.rahybrid.WebViewBridge.1
                final /* synthetic */ FileChooserDelegable val$fileChooserDelegable;
                final /* synthetic */ CustomWebViewClient val$newClient;

                @Override // android.webkit.WebChromeClient
                public boolean onShowFileChooser(WebView webView2, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                    FileChooserDelegable fileChooserDelegable2 = this.val$fileChooserDelegable;
                    if (fileChooserDelegable2 == null) {
                        return super.onShowFileChooser(webView2, valueCallback, fileChooserParams);
                    }
                    return fileChooserDelegable2.onShowFileChooser(valueCallback);
                }

                @Override // android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView2, int i) {
                    super.onProgressChanged(webView2, i);
                    if (this.val$newClient.hasPageStartedState()) {
                        this.val$newClient.postStateChange(new WebViewLifecycleInfoProvider.Builder(webView2, webView2.getUrl()).setLifeCycleState(2002).setProgressValue(i).build());
                    }
                }

                @Override // android.webkit.WebChromeClient
                public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                    ConsoleMessage.MessageLevel messageLevel = consoleMessage.messageLevel();
                    int length = consoleMessage.message().length();
                    int length2 = BZip2Constants.baseBlockSize;
                    if (length <= 100000) {
                        length2 = consoleMessage.message().length();
                    }
                    String str = "onConsoleMessage: " + consoleMessage.message().substring(0, length2) + " , From line: " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId();
                    int i = AnonymousClass2.$SwitchMap$android$webkit$ConsoleMessage$MessageLevel[messageLevel.ordinal()];
                    if (i == 1) {
                        RAHybridLog.v("WebViewBridge", str);
                    } else if (i == 2) {
                        RAHybridLog.d("WebViewBridge", str);
                    } else if (i == 3) {
                        RAHybridLog.i("WebViewBridge", str);
                    } else if (i == 4) {
                        RAHybridLog.w("WebViewBridge", str);
                    } else if (i == 5) {
                        RAHybridLog.e("WebViewBridge", str);
                    }
                    return true;
                }

                @Override // android.webkit.WebChromeClient
                public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
                    super.onGeolocationPermissionsShowPrompt(str, callback);
                }

                @Override // android.webkit.WebChromeClient
                public void onPermissionRequest(PermissionRequest permissionRequest) {
                    Arrays.asList(permissionRequest.getResources()).contains("android.webkit.resource.VIDEO_CAPTURE");
                    super.onPermissionRequest(permissionRequest);
                }
            });
        }
        WebView.setWebContentsDebuggingEnabled(DebuggableUtil.isAppDebuggable(webView.getContext()));
        webView.addJavascriptInterface(webViewBridge, "disneyRAWebViewBridge");
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setUserAgentString(UserAgentUtil.buildUserAgentString(webView));
        webView.getSettings().setAllowFileAccessFromFileURLs(true);
        webView.getSettings().setAllowUniversalAccessFromFileURLs(true);
        webView.getSettings().setUseWideViewPort(true);
        webView.setLayerType(2, null);
    }

    /* JADX INFO: renamed from: com.wdpr.ee.ra.rahybrid.WebViewBridge$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$android$webkit$ConsoleMessage$MessageLevel;

        static {
            int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
            $SwitchMap$android$webkit$ConsoleMessage$MessageLevel = iArr;
            try {
                iArr[ConsoleMessage.MessageLevel.TIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$webkit$ConsoleMessage$MessageLevel[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$webkit$ConsoleMessage$MessageLevel[ConsoleMessage.MessageLevel.LOG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$webkit$ConsoleMessage$MessageLevel[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$android$webkit$ConsoleMessage$MessageLevel[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public void setPluginList(Collection<String> collection) {
        this.pluginList = collection == null ? new LinkedList() : new LinkedList(collection);
    }

    public WebViewClient getWebViewClient() {
        return this.webViewClient;
    }

    public void addWebViewCustomHandler(String str, CallbackHandler callbackHandler) {
        this.callbackHandlerMapping.put(str.toLowerCase(Locale.ROOT), callbackHandler);
    }

    public void evaluateJavascript(final String str, final String str2, final String[] strArr) {
        this.webView.post(new Runnable() { // from class: com.wdpr.ee.ra.rahybrid.WebViewBridge$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WebViewBridge.m7364$r8$lambda$HSrpr5kSbVddvwjLO3mDBPy5x8(this.f$0, str2, str, strArr);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$H-Srpr5kSbVddvwjLO3mDBPy5x8, reason: not valid java name */
    public static /* synthetic */ void m7364$r8$lambda$HSrpr5kSbVddvwjLO3mDBPy5x8(WebViewBridge webViewBridge, String str, String str2, String[] strArr) {
        String strBuildJavaScriptString;
        webViewBridge.getClass();
        if (str == null) {
            throw new IllegalStateException("Missing methodName argument");
        }
        JavaScriptMethod javaScriptMethod = new JavaScriptMethod(str2, str, strArr);
        if (str2 == null) {
            strBuildJavaScriptString = javaScriptMethod.getJavaScriptString();
        } else {
            strBuildJavaScriptString = javaScriptMethod.buildJavaScriptString();
        }
        RAHybridLog.d("WebViewBridge", "evaluateJavascript:" + strBuildJavaScriptString);
        webViewBridge.webView.evaluateJavascript(strBuildJavaScriptString, new ValueCallback() { // from class: com.wdpr.ee.ra.rahybrid.WebViewBridge$$ExternalSyntheticLambda1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                RAHybridLog.d("WebViewBridge", (String) obj);
            }
        });
    }

    @JavascriptInterface
    public void postMessage(String str, String str2, String str3) {
        RAHybridLog.d("WebViewBridge", String.format("Received CommandName: %s, Message: %s, Callback: %s", str, str2, str3));
        CallbackHandler<?> callbackHandler = this.callbackHandlerMapping.get(str.toLowerCase(Locale.ROOT));
        if (callbackHandler != null) {
            callbackHandler.onMessage(str, str2);
        } else {
            RAHybridLog.d("WebViewBridge", "No command mapper found to handle [" + str + "]");
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        evaluateJavascript(null, str3, null);
    }

    public static class Builder {
        private HashMap<String, CallbackHandler<?>> callbackHandlerMapping = new HashMap<>();
        private EntryPointsConfig entryPointsConfig;
        private FileChooserDelegable fileChooserDelegable;
        private HybridNavigationInteractor navigationInteractor;
        private WebChromeClient webChromeClient;
        private WebServer webServer;
        private WebView webView;
        private WebViewClient webViewClient;
        private List<WebViewLifecycleObservable> webViewLifecycleObservableList;
        private boolean whitelisted;

        public Builder setCameraPermissionPluginListener(CameraPermissionPluginListener cameraPermissionPluginListener) {
            return this;
        }

        public Builder setGeoLocationPermissionPluginListener(GeoLocationPermissionPluginListener geoLocationPermissionPluginListener) {
            return this;
        }

        public Builder setWebView(WebView webView) {
            this.webView = webView;
            return this;
        }

        public Builder setNavigationInteractor(HybridNavigationInteractor hybridNavigationInteractor) {
            this.navigationInteractor = hybridNavigationInteractor;
            return this;
        }

        public Builder setWebViewLifecycleObservableList(List<WebViewLifecycleObservable> list) {
            this.webViewLifecycleObservableList = list;
            return this;
        }

        public Builder setFileChooserDelegable(FileChooserDelegable fileChooserDelegable) {
            this.fileChooserDelegable = fileChooserDelegable;
            return this;
        }

        public WebViewBridge build() {
            WebView webView = this.webView;
            if (webView == null) {
                throw new IllegalStateException("WebView Object cannot be null");
            }
            WebViewClient webViewClient = this.webViewClient;
            if (webViewClient != null) {
                webView.setWebViewClient(webViewClient);
            }
            WebChromeClient webChromeClient = this.webChromeClient;
            if (webChromeClient != null) {
                this.webView.setWebChromeClient(webChromeClient);
            }
            return new WebViewBridge(this.webView, this.entryPointsConfig, this.webViewClient, this.webChromeClient, this.callbackHandlerMapping, this.whitelisted, this.webViewLifecycleObservableList, this.navigationInteractor, this.webServer, this.fileChooserDelegable, null, null);
        }
    }
}
