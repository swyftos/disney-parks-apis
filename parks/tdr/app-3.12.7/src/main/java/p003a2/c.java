package p003a2;

import android.net.Uri;
import android.os.Looper;
import android.webkit.WebView;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import p017b2.f;
import p017b2.g;
import p017b2.h;
import p017b2.i;

/* JADX INFO: compiled from: WebViewCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Uri f14433a = Uri.parse("*");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Uri f14434b = Uri.parse("");

    /* JADX INFO: compiled from: WebViewCompat.java */
    class a extends WebView.VisualStateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f14435a;

        a(b bVar) {
            this.f14435a = bVar;
        }

        @Override // android.webkit.WebView.VisualStateCallback
        public void onComplete(long j10) {
            this.f14435a.onComplete(j10);
        }
    }

    /* JADX INFO: compiled from: WebViewCompat.java */
    public interface b {
        void onComplete(long j10);
    }

    private static void a(WebView webView) {
        if (webView.getWebViewLooper() == Looper.myLooper()) {
            return;
        }
        throw new RuntimeException("A WebView method was called on thread '" + Thread.currentThread().getName() + "'. All WebView methods must be called on the same thread. (Expected Looper " + webView.getWebViewLooper() + " called on " + Looper.myLooper() + ", FYI main Looper is " + Looper.getMainLooper() + ")");
    }

    private static WebViewProviderBoundaryInterface b(WebView webView) {
        return c().createWebView(webView);
    }

    private static i c() {
        return g.d();
    }

    private static h d(WebView webView) {
        return new h(b(webView));
    }

    public static void e(WebView webView, long j10, b bVar) {
        f fVar = f.VISUAL_STATE_CALLBACK;
        if (fVar.k()) {
            webView.postVisualStateCallback(j10, new a(bVar));
        } else {
            if (!fVar.l()) {
                throw f.g();
            }
            a(webView);
            d(webView).a(j10, bVar);
        }
    }
}
