package p068wa;

import Ka.a;
import Ka.l;
import Ka.p;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: renamed from: wa.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OlcPortalWebChromeClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 )2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R4\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00130\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR.\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lwa/t;", "Landroid/webkit/WebChromeClient;", "<init>", "()V", "", "url", "f", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/webkit/WebView;", "view", "", "isDialog", "isUserGesture", "Landroid/os/Message;", "resultMsg", "onCreateWindow", "(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z", "", "newProgress", "Lza/G;", "onProgressChanged", "(Landroid/webkit/WebView;I)V", "title", "onReceivedTitle", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Lkotlin/Function2;", "a", "LKa/p;", "getOnProgressChangeListener", "()LKa/p;", "l", "(LKa/p;)V", "onProgressChangeListener", "Lkotlin/Function1;", "b", "LKa/l;", "getOnTitleChangeListener", "()LKa/l;", "m", "(LKa/l;)V", "onTitleChangeListener", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1682t extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private p<? super Integer, ? super Integer, G> onProgressChangeListener = new p() { // from class: wa.o
        @Override // Ka.p
        public final Object invoke(Object obj, Object obj2) {
            return C1682t.j(((Integer) obj).intValue(), ((Integer) obj2).intValue());
        }
    };

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private l<? super String, G> onTitleChangeListener = new l() { // from class: wa.p
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return C1682t.k((String) obj);
        }
    };

    private final String f(String url) {
        Ua.l lVarD;
        List<String> listB;
        if (url == null || (lVarD = Ua.p.d(new Ua.p("^https://(www.)?(.*)"), url, 0, 2, null)) == null || (listB = lVarD.b()) == null) {
            return null;
        }
        return (String) C1321q.o0(listB, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g(String str, WebView webView) {
        webView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(final WebView webView, final Uri it) {
        C1346t.f(it, "it");
        try {
            P0 p0 = P0.a;
            Context context = webView.getContext();
            C1346t.e(context, "getContext(...)");
            p0.n(context, new a() { // from class: wa.s
                @Override // Ka.a
                public final Object invoke() {
                    return C1682t.i(it, webView);
                }
            });
            return true;
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i(Uri uri, WebView webView) {
        Intent data = new Intent("android.intent.action.VIEW").setData(uri);
        C1346t.e(data, "setData(...)");
        webView.getContext().startActivity(data);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j(int i, int i2) {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k(String it) {
        C1346t.f(it, "it");
        return G.a;
    }

    public final void l(p<? super Integer, ? super Integer, G> pVar) {
        C1346t.f(pVar, "<set-?>");
        this.onProgressChangeListener = pVar;
    }

    public final void m(l<? super String, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onTitleChangeListener = lVar;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(final WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
        final String extra;
        C1346t.f(view, "view");
        if (view.getHitTestResult().getType() == 8) {
            Message messageObtainMessage = new Handler(Looper.getMainLooper()).obtainMessage();
            C1346t.e(messageObtainMessage, "obtainMessage(...)");
            view.requestFocusNodeHref(messageObtainMessage);
            extra = messageObtainMessage.getData().getString("url");
        } else {
            extra = view.getHitTestResult().getExtra();
        }
        if (extra != null) {
            P0 p0 = P0.a;
            Context context = view.getContext();
            C1346t.e(context, "getContext(...)");
            p0.n(context, new a() { // from class: wa.q
                @Override // Ka.a
                public final Object invoke() {
                    return C1682t.g(extra, view);
                }
            });
            return false;
        }
        WebView webView = new WebView(view.getContext());
        D d = new D();
        d.y(new l() { // from class: wa.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C1682t.h(view, (Uri) obj));
            }
        });
        webView.setWebViewClient(d);
        Object obj = resultMsg != null ? resultMsg.obj : null;
        WebView.WebViewTransport webViewTransport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
        if (webViewTransport != null) {
            webViewTransport.setWebView(webView);
        }
        if (resultMsg == null) {
            return true;
        }
        resultMsg.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView view, int newProgress) {
        this.onProgressChangeListener.invoke(Integer.valueOf(newProgress), 100);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView view, String title) {
        C1346t.f(view, "view");
        C1346t.f(title, "title");
        if (URLUtil.isHttpsUrl(title) || C1346t.a(title, f(view.getUrl()))) {
            title = "";
        }
        this.onTitleChangeListener.invoke(title);
    }
}
