package com.disney.wdpro.queueit;

import android.content.Intent;
import android.net.Uri;
import android.webkit.WebView;
import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Instrumented
public class u implements b {
    private Uri queue;
    private Uri target;
    private String userId;

    private boolean e(WebView webView, Uri uri, t tVar) {
        if (g(uri)) {
            tVar.a();
            return true;
        }
        if (i(uri)) {
            tVar.d();
            return true;
        }
        webView.getContext().startActivity(new Intent("android.intent.action.VIEW", uri));
        return true;
    }

    private boolean f(Uri uri) {
        return uri.getPath().startsWith("/what-is-this.html");
    }

    private boolean g(Uri uri) {
        if (h(uri)) {
            return uri.getHost().equals(WalletWebAnalytics.STATUS_CLOSE);
        }
        return false;
    }

    private boolean h(Uri uri) {
        return uri.getScheme().equals("queueit");
    }

    private boolean i(Uri uri) {
        if (h(uri)) {
            return uri.getHost().equals("restartSession");
        }
        return false;
    }

    private boolean j(Uri uri) {
        return uri.getHost().equalsIgnoreCase(this.target.getHost()) && uri.getPath().equals(this.target.getPath());
    }

    @Override // com.disney.wdpro.queueit.b
    public void a(String str) {
        this.userId = str;
    }

    @Override // com.disney.wdpro.queueit.b
    public void b(Uri uri) {
        this.target = uri;
    }

    @Override // com.disney.wdpro.queueit.b
    public boolean c(String str, WebView webView, t tVar) {
        LogInstrumentation.v("QueueITEngine", "URI loading: " + str);
        Uri uriA = Uri.parse(str);
        if (uriA.getScheme() == null || !(uriA.getScheme().equals("http") || uriA.getScheme().equals("https"))) {
            return e(webView, uriA, tVar);
        }
        if (f(uriA)) {
            return true;
        }
        String host = uriA.getHost();
        String host2 = this.queue.getHost();
        boolean z = (host == null || host2 == null || !host2.equals(host)) ? false : true;
        if (z) {
            boolean zC = p.c(uriA, this.userId);
            if (zC) {
                uriA = p.a(uriA, this.userId);
                LogInstrumentation.v("QueueITEngine", "URL intercepting: " + uriA);
            }
            tVar.c(uriA.toString());
            if (zC) {
                String string = uriA.toString();
                WebViewInstrumentationCallbacks.loadUrlCalled(webView);
                webView.loadUrl(string);
                return true;
            }
        }
        if (j(uriA)) {
            tVar.b(uriA.getQueryParameter("queueittoken"));
            return true;
        }
        if (z) {
            return false;
        }
        webView.getContext().startActivity(new Intent("android.intent.action.VIEW", uriA));
        return true;
    }

    @Override // com.disney.wdpro.queueit.b
    public void d(Uri uri) {
        this.queue = uri;
    }

    @Override // com.disney.wdpro.queueit.b
    public String getUserId() {
        return this.userId;
    }
}
