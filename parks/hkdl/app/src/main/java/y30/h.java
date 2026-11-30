package y30;

import android.content.Intent;
import android.net.Uri;
import android.webkit.WebView;
import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Instrumented
public class h implements a {
    private Uri queue;
    private Uri target;
    private String userId;

    private boolean f(WebView webView, Uri uri, g gVar) {
        if (h(uri)) {
            gVar.a();
            return true;
        }
        if (j(uri)) {
            gVar.d();
            return true;
        }
        webView.getContext().startActivity(new Intent("android.intent.action.VIEW", uri));
        return true;
    }

    private boolean g(Uri uri) {
        return uri.getPath().startsWith("/what-is-this.html");
    }

    private boolean h(Uri uri) {
        if (i(uri)) {
            return uri.getHost().equals(WalletWebAnalytics.STATUS_CLOSE);
        }
        return false;
    }

    private boolean i(Uri uri) {
        return uri.getScheme().equals("queueit");
    }

    private boolean j(Uri uri) {
        if (i(uri)) {
            return uri.getHost().equals("restartSession");
        }
        return false;
    }

    private boolean k(Uri uri) {
        return uri.getHost().equalsIgnoreCase(this.target.getHost()) && uri.getPath().equals(this.target.getPath());
    }

    @Override // y30.a
    public String a() {
        return this.userId;
    }

    @Override // y30.a
    public void b(String str) {
        this.userId = str;
    }

    @Override // y30.a
    public boolean c(String str, WebView webView, g gVar) {
        LogInstrumentation.v("QueueITEngine", "URI loading: " + str);
        Uri uriA = Uri.parse(str);
        if (uriA.getScheme() == null || !(uriA.getScheme().equals("http") || uriA.getScheme().equals("https"))) {
            return f(webView, uriA, gVar);
        }
        if (g(uriA)) {
            return true;
        }
        String host = uriA.getHost();
        String host2 = this.queue.getHost();
        boolean z = (host == null || host2 == null || !host2.equals(host)) ? false : true;
        if (z) {
            boolean zB = d.b(uriA, this.userId);
            if (zB) {
                uriA = d.a(uriA, this.userId);
                LogInstrumentation.v("QueueITEngine", "URL intercepting: " + uriA);
            }
            gVar.c(uriA.toString());
            if (zB) {
                String string = uriA.toString();
                WebViewInstrumentationCallbacks.loadUrlCalled(webView);
                webView.loadUrl(string);
                return true;
            }
        }
        if (k(uriA)) {
            gVar.b(uriA.getQueryParameter("queueittoken"));
            return true;
        }
        if (z) {
            return false;
        }
        webView.getContext().startActivity(new Intent("android.intent.action.VIEW", uriA));
        return true;
    }

    @Override // y30.a
    public void d(Uri uri) {
        this.target = uri;
    }

    @Override // y30.a
    public void e(Uri uri) {
        this.queue = uri;
    }
}
