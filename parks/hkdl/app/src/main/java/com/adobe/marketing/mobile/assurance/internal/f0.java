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
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class f0 {
    private final ExecutorService a;
    private final Semaphore b;
    private final Semaphore c;
    private final g0 d;
    private WebView e;
    private c f;
    private String g;
    private final Handler h;

    class a implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.f0$a$a, reason: collision with other inner class name */
        @Instrumented
        class RunnableC0031a implements Runnable {
            RunnableC0031a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (f0.this.e != null) {
                    WebView webView = f0.this.e;
                    String str = "javascript: " + a.this.a;
                    WebViewInstrumentationCallbacks.loadUrlCalled(webView);
                    webView.loadUrl(str);
                } else {
                    ed.t.b("Assurance", "AssuranceWebViewSocket", "WebView is null, unable to execute JS for socket communication.", new Object[0]);
                }
                f0.this.c.release();
            }
        }

        a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (f0.this.e == null) {
                    f0.this.m();
                    f0.this.b.acquire();
                }
                f0.this.c.acquire();
            } catch (InterruptedException e) {
                ed.t.b("Assurance", "AssuranceWebViewSocket", String.format("Socket unable to wait for JS semaphore: %s", e.getLocalizedMessage()), new Object[0]);
            }
            f0.this.o(new RunnableC0031a());
        }
    }

    @Instrumented
    class b implements Runnable {
        final /* synthetic */ WeakReference a;

        class a extends WebChromeClient {
            a() {
            }

            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                if (consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
                    ed.t.b("Assurance", "AssuranceWebViewSocket", consoleMessage.message(), new Object[0]);
                }
                return super.onConsoleMessage(consoleMessage);
            }
        }

        b(WeakReference weakReference) {
            this.a = weakReference;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f0 f0Var = (f0) this.a.get();
                if (f0Var == null) {
                    ed.t.b("Assurance", "AssuranceWebViewSocket", "Current Socket is null", new Object[0]);
                    return;
                }
                if (f0.class.getClassLoader() == null) {
                    ed.t.b("Assurance", "AssuranceWebViewSocket", "Socket unable to get class loader.", new Object[0]);
                    return;
                }
                f0Var.e = f0.this.e == null ? new WebView(MobileCore.g()) : f0.this.e;
                WebSettings settings = f0Var.e.getSettings();
                settings.setJavaScriptEnabled(true);
                settings.setAllowContentAccess(false);
                settings.setAllowFileAccess(false);
                f0Var.e.setWebViewClient(new e(f0.this, null));
                f0Var.e.setWebChromeClient(new a());
                f0Var.e.addJavascriptInterface(f0.this.new d(f0Var), "nativeCode");
                WebView webView = f0Var.e;
                WebViewInstrumentationCallbacks.loadUrlCalled(webView);
                webView.loadUrl("file:///android_asset/WebviewSocket.html");
            } catch (Exception e) {
                ed.t.b("Assurance", "AssuranceWebViewSocket", "Unexpected exception while initializing webview: " + e.getLocalizedMessage(), new Object[0]);
            }
        }
    }

    public enum c {
        CONNECTING,
        OPEN,
        CLOSING,
        CLOSED,
        UNKNOWN
    }

    private final class d {
        private WeakReference<f0> a;

        d(f0 f0Var) {
            this.a = new WeakReference<>(f0Var);
        }

        @JavascriptInterface
        public void log(String str) {
            ed.t.e("Assurance", "AssuranceWebViewSocket", "JSLog: " + str, new Object[0]);
        }

        @JavascriptInterface
        public void onMessageReceived(String str) {
            if (f0.this.d != null) {
                f0.this.d.a(this.a.get(), str);
            }
        }

        @JavascriptInterface
        public void onSocketClosed(String str, short s, boolean z) {
            f0.this.r(c.CLOSED);
            if (f0.this.d != null) {
                f0.this.d.d(this.a.get(), str, s, z);
            }
        }

        @JavascriptInterface
        public void onSocketError() {
            f0.this.r(c.CLOSED);
            if (f0.this.d != null) {
                f0.this.d.e(this.a.get());
            }
        }

        @JavascriptInterface
        public void onSocketOpened() {
            f0.this.r(c.OPEN);
            if (f0.this.d != null) {
                f0.this.d.c(this.a.get());
            }
        }
    }

    private final class e extends WebViewClient {
        private e() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            ed.t.e("Assurance", "AssuranceWebViewSocket", "Socket web content finished loading.", new Object[0]);
            f0.this.b.release();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            ed.t.a("Assurance", "AssuranceWebViewSocket", "Socket encountered page error: %s", webResourceError);
        }

        /* synthetic */ e(f0 f0Var, a aVar) {
            this();
        }
    }

    f0(g0 g0Var) {
        this(g0Var, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        o(new b(new WeakReference(this)));
    }

    private void n(String str) {
        p(new a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(Runnable runnable) {
        this.h.post(runnable);
    }

    private void p(Runnable runnable) {
        this.a.submit(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(c cVar) {
        this.f = cVar;
        g0 g0Var = this.d;
        if (g0Var != null) {
            g0Var.b(this, cVar);
        }
    }

    void i(String str) {
        if (!e0.i(str)) {
            ed.t.f("Assurance", "AssuranceWebViewSocket", "URL is malformed, will not attempt to connect.", new Object[0]);
            return;
        }
        r(c.CONNECTING);
        n("connect('" + str + "')");
        this.g = str;
    }

    void j() {
        r(c.CLOSING);
        n("disconnect()");
        this.g = null;
    }

    String k() {
        return this.g;
    }

    c l() {
        return this.f;
    }

    void q(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 3);
        if (strEncodeToString.length() <= 32768) {
            n("sendData('" + strEncodeToString + "')");
            return;
        }
        ed.t.f("Assurance", "AssuranceWebViewSocket", "Unable to send data packet, payload was " + strEncodeToString.length() + " bytes, maximum is 32768.", new Object[0]);
    }

    f0(g0 g0Var, WebView webView) {
        this.h = new Handler(Looper.getMainLooper());
        this.d = g0Var;
        r(c.UNKNOWN);
        this.a = Executors.newSingleThreadExecutor();
        this.b = new Semaphore(0);
        this.c = new Semaphore(1);
    }
}
