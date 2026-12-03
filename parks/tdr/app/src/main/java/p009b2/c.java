package p009b2;

import android.net.Uri;
import android.os.Looper;
import android.webkit.WebView;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import p014c2.f;
import p014c2.g;
import p014c2.h;
import p014c2.i;

/* JADX INFO: compiled from: WebViewCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Uri f13212a = Uri.parse("*");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Uri f13213b = Uri.parse("");

    /* JADX INFO: compiled from: WebViewCompat.java */
    class a extends WebView.VisualStateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f13214a;

        a(b bVar) {
            this.f13214a = bVar;
        }

        @Override // android.webkit.WebView.VisualStateCallback
        public void onComplete(long j5) {
            this.f13214a.onComplete(j5);
        }
    }

    /* JADX INFO: compiled from: WebViewCompat.java */
    public interface b {
        void onComplete(long j5);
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

    public static void e(WebView webView, long j5, b bVar) {
        f fVar = f.VISUAL_STATE_CALLBACK;
        if (fVar.k()) {
            webView.postVisualStateCallback(j5, new a(bVar));
        } else {
            if (!fVar.l()) {
                throw f.g();
            }
            a(webView);
            d(webView).a(j5, bVar);
        }
    }
}
