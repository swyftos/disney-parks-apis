package com.disney.wdpro.queueit;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.CookieSyncManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Instrumented
public class d {

    @SuppressLint({"StaticFieldLeak"})
    private static WebView previousWebView;
    private final Activity _context;
    private final c broadcaster;
    private String queueUrl;
    private String targetUrl;
    private com.disney.wdpro.queueit.b uriOverrider;
    private String webViewUserAgent;
    private WebView webview;
    WebViewClient webviewClient = new a();
    private QueueItEngineOptions options = QueueItEngineOptions.a();

    @Instrumented
    class a extends WebViewClient {

        /* JADX INFO: renamed from: com.disney.wdpro.queueit.d$a$a, reason: collision with other inner class name */
        class C0039a extends t {
            C0039a() {
            }

            @Override // com.disney.wdpro.queueit.t
            protected void a() {
                d.this.broadcaster.d();
                d dVar = d.this;
                dVar.g(dVar.webview);
            }

            @Override // com.disney.wdpro.queueit.t
            protected void b(String str) {
                d.this.broadcaster.a(str);
                d dVar = d.this;
                dVar.g(dVar.webview);
            }

            @Override // com.disney.wdpro.queueit.t
            protected void c(String str) {
                d.this.broadcaster.c(str);
            }

            @Override // com.disney.wdpro.queueit.t
            protected void d() {
                d.this.broadcaster.f();
                d dVar = d.this;
                dVar.g(dVar.webview);
            }
        }

        a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            CookieSyncManager.getInstance().sync();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            LogInstrumentation.v("QueueActivity", String.format("%s: %s", "onReceivedError", String.format("%s %s: %s %s", webResourceRequest.getMethod(), webResourceRequest.getUrl(), Integer.valueOf(webResourceError.getErrorCode()), webResourceError.getDescription())));
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            LogInstrumentation.v("QueueActivity", String.format("%s: %s", "onReceivedHttpError", String.format("%s %s: %s %s", webResourceRequest.getMethod(), webResourceRequest.getUrl(), Integer.valueOf(webResourceResponse.getStatusCode()), webResourceResponse.getReasonPhrase())));
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.cancel();
            d.this.broadcaster.g("SslError, code: " + sslError.getPrimaryError());
            d dVar = d.this;
            dVar.g(dVar.webview);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return d.this.uriOverrider.c(str, d.this.webview, new C0039a());
        }
    }

    @Instrumented
    class b extends WebChromeClient {
        final /* synthetic */ ProgressBar val$progressBar;

        b(ProgressBar progressBar) {
            this.val$progressBar = progressBar;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            LogInstrumentation.v("Progress", Integer.toString(i));
            if (i < 100) {
                this.val$progressBar.setVisibility(0);
            } else {
                this.val$progressBar.setVisibility(8);
            }
            this.val$progressBar.setProgress(i);
            super.onProgressChanged(webView, i);
        }
    }

    public d(Activity activity) {
        this._context = activity;
        this.broadcaster = new w(activity);
    }

    private static void e() {
        WebView webView = previousWebView;
        if (webView == null) {
            return;
        }
        webView.destroy();
        previousWebView = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(WebView webView) {
        WebViewInstrumentationCallbacks.loadUrlCalled(webView);
        webView.loadUrl("about:blank");
        this._context.finish();
    }

    private void j(Bundle bundle) {
        if (bundle == null) {
            Bundle extras = this._context.getIntent().getExtras();
            if (extras == null) {
                this.queueUrl = null;
                this.targetUrl = null;
                this.webViewUserAgent = null;
            } else {
                this.queueUrl = extras.getString("queueUrl");
                this.targetUrl = extras.getString("targetUrl");
                this.webViewUserAgent = extras.getString("webViewUserAgent");
                this.uriOverrider.a(extras.getString("userId"));
                this.options = (QueueItEngineOptions) extras.getParcelable("options");
            }
        } else {
            this.queueUrl = (String) bundle.getSerializable("queueUrl");
            this.targetUrl = (String) bundle.getSerializable("targetUrl");
            this.webViewUserAgent = (String) bundle.getSerializable("webViewUserAgent");
            this.uriOverrider.a((String) bundle.getSerializable("userId"));
        }
        this.uriOverrider.b(Uri.parse(this.targetUrl));
        this.uriOverrider.d(Uri.parse(this.queueUrl));
    }

    private void l(String str) {
        if (str == null) {
            str = v.a();
        }
        System.setProperty("http.agent", str);
        this.webview.getSettings().setUserAgentString(str);
    }

    public void f() {
        if (this._context.isFinishing()) {
            this.broadcaster.e();
        }
    }

    public QueueItEngineOptions h() {
        return this.options;
    }

    public void i(Bundle bundle) {
        this.uriOverrider = new u();
        this._context.setContentView(r.activity_queue);
        j(bundle);
        e();
        ProgressBar progressBar = (ProgressBar) this._context.findViewById(q.progressBar);
        FrameLayout frameLayout = (FrameLayout) this._context.findViewById(q.relativeLayout);
        WebView webView = new WebView(this._context);
        this.webview = webView;
        frameLayout.addView(webView);
        WebView webView2 = this.webview;
        previousWebView = webView2;
        webView2.getSettings().setJavaScriptEnabled(true);
        this.webview.setWebChromeClient(new b(progressBar));
        this.webview.setWebViewClient(this.webviewClient);
        LogInstrumentation.v("QueueITEngine", "Loading initial URL: " + this.queueUrl);
        l(this.webViewUserAgent);
        WebView webView3 = this.webview;
        String str = this.queueUrl;
        WebViewInstrumentationCallbacks.loadUrlCalled(webView3);
        webView3.loadUrl(str);
    }

    public void k(Bundle bundle) {
        bundle.putString("queueUrl", this.queueUrl);
        bundle.putString("targetUrl", this.targetUrl);
        bundle.putString("webViewUserAgent", this.webViewUserAgent);
        bundle.putString("userId", this.uriOverrider.getUserId());
    }
}
