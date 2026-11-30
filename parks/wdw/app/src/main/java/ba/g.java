package ba;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import ca.r;
import ca.s;
import ca.t;
import ca.u;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: loaded from: classes13.dex */
public class g {
    private static final Uri a = Uri.parse("*");
    private static final Uri b = Uri.parse(ResidentOffersDataFactory.EMPTY_STRING);
    private static final WeakHashMap<WebView, t> c = new WeakHashMap<>();

    class a extends WebView.VisualStateCallback {
        final /* synthetic */ b a;

        a(b bVar) {
            this.a = bVar;
        }

        @Override // android.webkit.WebView.VisualStateCallback
        public void onComplete(long j) {
            this.a.onComplete(j);
        }
    }

    public interface b {
        void onComplete(long j);
    }

    public interface c {
        void a(WebView webView, ba.b bVar, Uri uri, boolean z, ba.a aVar);
    }

    public static void a(WebView webView, String str, Set<String> set, c cVar) {
        if (!r.V.c()) {
            throw r.a();
        }
        e(webView).a(str, (String[]) set.toArray(new String[0]), cVar);
    }

    private static WebViewProviderBoundaryInterface b(WebView webView) {
        return d().createWebView(webView);
    }

    public static PackageInfo c() {
        return ca.c.a();
    }

    private static u d() {
        return s.d();
    }

    private static t e(WebView webView) {
        if (!r.w0.c()) {
            return new t(b(webView));
        }
        WeakHashMap<WebView, t> weakHashMap = c;
        t tVar = weakHashMap.get(webView);
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(b(webView));
        weakHashMap.put(webView, tVar2);
        return tVar2;
    }

    public static boolean f() {
        if (r.S.c()) {
            return d().getStatics().isMultiProcessEnabled();
        }
        throw r.a();
    }

    public static void g(WebView webView, long j, b bVar) {
        webView.postVisualStateCallback(j, new a(bVar));
    }
}
