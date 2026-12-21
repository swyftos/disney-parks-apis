package com.adobe.marketing.mobile.assurance.internal;

import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.services.Log;
import com.newrelic.agent.android.instrumentation.WebViewInstrumentation;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class AssuranceWebViewSocket {
    private static final String LOG_TAG = "AssuranceWebViewSocket";
    static final int MAX_DATA_LENGTH = 32768;
    private static final String WEBSOCKET_HTML_PATH = "file:///android_asset/WebviewSocket.html";
    private String connectionURL;
    private final AssuranceWebViewSocketHandler handler;
    private final Semaphore initSemaphore;
    private final Handler mainThreadHandler;
    private final Semaphore mainThreadJoinSemaphore;
    private SocketReadyState state;
    private WebView webView;
    private final ExecutorService webViewExecutor;

    public enum SocketReadyState {
        CONNECTING,
        OPEN,
        CLOSING,
        CLOSED,
        UNKNOWN
    }

    AssuranceWebViewSocket(AssuranceWebViewSocketHandler assuranceWebViewSocketHandler) {
        this(assuranceWebViewSocketHandler, null);
    }

    AssuranceWebViewSocket(AssuranceWebViewSocketHandler assuranceWebViewSocketHandler, WebView webView) {
        this.mainThreadHandler = new Handler(Looper.getMainLooper());
        this.handler = assuranceWebViewSocketHandler;
        setState(SocketReadyState.UNKNOWN);
        this.webViewExecutor = Executors.newSingleThreadExecutor();
        this.initSemaphore = new Semaphore(0);
        this.mainThreadJoinSemaphore = new Semaphore(1);
    }

    void connect(String str) {
        if (!AssuranceUtil.isSafe(str)) {
            Log.warning("Assurance", LOG_TAG, "URL is malformed, will not attempt to connect.", new Object[0]);
            return;
        }
        setState(SocketReadyState.CONNECTING);
        runJavascript("connect('" + str + "')");
        this.connectionURL = str;
    }

    void disconnect() {
        setState(SocketReadyState.CLOSING);
        runJavascript("disconnect()");
        this.connectionURL = null;
    }

    void sendData(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 3);
        if (strEncodeToString.length() > MAX_DATA_LENGTH) {
            Log.warning("Assurance", LOG_TAG, "Unable to send data packet, payload was " + strEncodeToString.length() + " bytes, maximum is " + MAX_DATA_LENGTH + ".", new Object[0]);
            return;
        }
        runJavascript("sendData('" + strEncodeToString + "')");
    }

    String getConnectionURL() {
        return this.connectionURL;
    }

    SocketReadyState getState() {
        return this.state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(SocketReadyState socketReadyState) {
        this.state = socketReadyState;
        AssuranceWebViewSocketHandler assuranceWebViewSocketHandler = this.handler;
        if (assuranceWebViewSocketHandler != null) {
            assuranceWebViewSocketHandler.onSocketStateChange(this, socketReadyState);
        }
    }

    private void runJavascript(final String str) {
        runOnSocketThread(new Runnable() { // from class: com.adobe.marketing.mobile.assurance.internal.AssuranceWebViewSocket.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (AssuranceWebViewSocket.this.webView == null) {
                        AssuranceWebViewSocket.this.initializeWebView();
                        AssuranceWebViewSocket.this.initSemaphore.acquire();
                    }
                    AssuranceWebViewSocket.this.mainThreadJoinSemaphore.acquire();
                } catch (InterruptedException e) {
                    Log.error("Assurance", AssuranceWebViewSocket.LOG_TAG, String.format("Socket unable to wait for JS semaphore: %s", e.getLocalizedMessage()), new Object[0]);
                }
                AssuranceWebViewSocket.this.runOnMainThread(new Runnable() { // from class: com.adobe.marketing.mobile.assurance.internal.AssuranceWebViewSocket.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AssuranceWebViewSocket.this.webView != null) {
                            WebView webView = AssuranceWebViewSocket.this.webView;
                            String str2 = "javascript: " + str;
                            if (webView == null) {
                                webView.loadUrl(str2);
                            } else {
                                WebViewInstrumentation.loadUrl(webView, str2);
                            }
                        } else {
                            Log.error("Assurance", AssuranceWebViewSocket.LOG_TAG, "WebView is null, unable to execute JS for socket communication.", new Object[0]);
                        }
                        AssuranceWebViewSocket.this.mainThreadJoinSemaphore.release();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initializeWebView() {
        final WeakReference weakReference = new WeakReference(this);
        runOnMainThread(new Runnable() { // from class: com.adobe.marketing.mobile.assurance.internal.AssuranceWebViewSocket.2
            @Override // java.lang.Runnable
            public void run() {
                WebView webView;
                try {
                    AssuranceWebViewSocket assuranceWebViewSocket = (AssuranceWebViewSocket) weakReference.get();
                    if (assuranceWebViewSocket == null) {
                        Log.error("Assurance", AssuranceWebViewSocket.LOG_TAG, "Current Socket is null", new Object[0]);
                        return;
                    }
                    if (AssuranceWebViewSocket.class.getClassLoader() != null) {
                        if (AssuranceWebViewSocket.this.webView != null) {
                            webView = AssuranceWebViewSocket.this.webView;
                        } else {
                            webView = new WebView(MobileCore.getApplication());
                        }
                        assuranceWebViewSocket.webView = webView;
                        WebSettings settings = assuranceWebViewSocket.webView.getSettings();
                        settings.setJavaScriptEnabled(true);
                        settings.setAllowContentAccess(false);
                        settings.setAllowFileAccess(false);
                        assuranceWebViewSocket.webView.setWebViewClient(new WebViewSocketClient());
                        assuranceWebViewSocket.webView.setWebChromeClient(new WebChromeClient() { // from class: com.adobe.marketing.mobile.assurance.internal.AssuranceWebViewSocket.2.1
                            @Override // android.webkit.WebChromeClient
                            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                                if (consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
                                    Log.error("Assurance", AssuranceWebViewSocket.LOG_TAG, consoleMessage.message(), new Object[0]);
                                }
                                return super.onConsoleMessage(consoleMessage);
                            }
                        });
                        assuranceWebViewSocket.webView.addJavascriptInterface(AssuranceWebViewSocket.this.new WebViewJavascriptInterface(assuranceWebViewSocket), "nativeCode");
                        WebView webView2 = assuranceWebViewSocket.webView;
                        if (webView2 == null) {
                            webView2.loadUrl(AssuranceWebViewSocket.WEBSOCKET_HTML_PATH);
                            return;
                        } else {
                            WebViewInstrumentation.loadUrl(webView2, AssuranceWebViewSocket.WEBSOCKET_HTML_PATH);
                            return;
                        }
                    }
                    Log.error("Assurance", AssuranceWebViewSocket.LOG_TAG, "Socket unable to get class loader.", new Object[0]);
                } catch (Exception e) {
                    Log.error("Assurance", AssuranceWebViewSocket.LOG_TAG, "Unexpected exception while initializing webview: " + e.getLocalizedMessage(), new Object[0]);
                }
            }
        });
    }

    private void runOnSocketThread(Runnable runnable) {
        this.webViewExecutor.submit(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runOnMainThread(Runnable runnable) {
        this.mainThreadHandler.post(runnable);
    }

    private final class WebViewJavascriptInterface {
        private WeakReference<AssuranceWebViewSocket> parentSocket;

        WebViewJavascriptInterface(AssuranceWebViewSocket assuranceWebViewSocket) {
            this.parentSocket = new WeakReference<>(assuranceWebViewSocket);
        }

        @JavascriptInterface
        public void onMessageReceived(String str) {
            if (AssuranceWebViewSocket.this.handler != null) {
                AssuranceWebViewSocket.this.handler.onSocketDataReceived(this.parentSocket.get(), str);
            }
        }

        @JavascriptInterface
        public void onSocketOpened() {
            AssuranceWebViewSocket.this.setState(SocketReadyState.OPEN);
            if (AssuranceWebViewSocket.this.handler != null) {
                AssuranceWebViewSocket.this.handler.onSocketConnected(this.parentSocket.get());
            }
        }

        @JavascriptInterface
        public void onSocketClosed(String str, short s, boolean z) {
            AssuranceWebViewSocket.this.setState(SocketReadyState.CLOSED);
            if (AssuranceWebViewSocket.this.handler != null) {
                AssuranceWebViewSocket.this.handler.onSocketDisconnected(this.parentSocket.get(), str, s, z);
            }
        }

        @JavascriptInterface
        public void onSocketError() {
            AssuranceWebViewSocket.this.setState(SocketReadyState.CLOSED);
            if (AssuranceWebViewSocket.this.handler != null) {
                AssuranceWebViewSocket.this.handler.onSocketError(this.parentSocket.get());
            }
        }

        @JavascriptInterface
        public void log(String str) {
            Log.trace("Assurance", AssuranceWebViewSocket.LOG_TAG, "JSLog: " + str, new Object[0]);
        }
    }

    private final class WebViewSocketClient extends WebViewClient {
        private WebViewSocketClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Log.trace("Assurance", AssuranceWebViewSocket.LOG_TAG, "Socket web content finished loading.", new Object[0]);
            AssuranceWebViewSocket.this.initSemaphore.release();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            Log.debug("Assurance", AssuranceWebViewSocket.LOG_TAG, "Socket encountered page error: %s", webResourceError);
        }
    }
}
