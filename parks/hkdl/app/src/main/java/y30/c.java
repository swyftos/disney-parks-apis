package y30;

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
import com.disney.wdpro.queueit.QueueItEngineOptions;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Instrumented
public class c {

    @SuppressLint({"StaticFieldLeak"})
    private static WebView previousWebView;
    private final Activity _context;
    private final y30.b broadcaster;
    private String queueUrl;
    private String targetUrl;
    private y30.a uriOverrider;
    private String webViewUserAgent;
    private WebView webview;
    WebViewClient webviewClient = new a();
    private QueueItEngineOptions options = QueueItEngineOptions.a();

    @Instrumented
    class a extends WebViewClient {

        /* JADX INFO: renamed from: y30.c$a$a, reason: collision with other inner class name */
        class C0072a extends g {
            C0072a() {
            }

            @Override // y30.g
            protected void a() {
                c.this.broadcaster.c();
                c cVar = c.this;
                cVar.g(cVar.webview);
            }

            @Override // y30.g
            protected void b(String str) {
                c.this.broadcaster.a(str);
                c cVar = c.this;
                cVar.g(cVar.webview);
            }

            @Override // y30.g
            protected void c(String str) {
                c.this.broadcaster.b(str);
            }

            @Override // y30.g
            protected void d() {
                c.this.broadcaster.e();
                c cVar = c.this;
                cVar.g(cVar.webview);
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
            c.this.broadcaster.f("SslError, code: " + sslError.getPrimaryError());
            c cVar = c.this;
            cVar.g(cVar.webview);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return c.this.uriOverrider.c(str, c.this.webview, new C0072a());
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

    public c(Activity activity) {
        this._context = activity;
        this.broadcaster = new j(activity);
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
                this.uriOverrider.b(extras.getString("userId"));
                this.options = (QueueItEngineOptions) extras.getParcelable("options");
            }
        } else {
            this.queueUrl = (String) bundle.getSerializable("queueUrl");
            this.targetUrl = (String) bundle.getSerializable("targetUrl");
            this.webViewUserAgent = (String) bundle.getSerializable("webViewUserAgent");
            this.uriOverrider.b((String) bundle.getSerializable("userId"));
        }
        this.uriOverrider.d(Uri.parse(this.targetUrl));
        this.uriOverrider.e(Uri.parse(this.queueUrl));
    }

    private void l(String str) {
        if (str == null) {
            str = i.a();
        }
        System.setProperty("http.agent", str);
        this.webview.getSettings().setUserAgentString(str);
    }

    public void f() {
        if (this._context.isFinishing()) {
            this.broadcaster.d();
        }
    }

    public QueueItEngineOptions h() {
        return this.options;
    }

    public void i(Bundle bundle) {
        this.uriOverrider = new h();
        this._context.setContentView(f.activity_queue);
        j(bundle);
        e();
        ProgressBar progressBar = (ProgressBar) this._context.findViewById(e.progressBar);
        FrameLayout frameLayout = (FrameLayout) this._context.findViewById(e.relativeLayout);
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
        bundle.putString("userId", this.uriOverrider.a());
    }
}
