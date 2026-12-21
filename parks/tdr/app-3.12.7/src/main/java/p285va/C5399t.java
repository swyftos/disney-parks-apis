package p285va;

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
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: renamed from: va.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OlcPortalWebChromeClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 )2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R4\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00130\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR.\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lva/t;", "Landroid/webkit/WebChromeClient;", "<init>", "()V", "", "url", "f", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/webkit/WebView;", "view", "", "isDialog", "isUserGesture", "Landroid/os/Message;", "resultMsg", "onCreateWindow", "(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z", "", "newProgress", "Lza/G;", "onProgressChanged", "(Landroid/webkit/WebView;I)V", "title", "onReceivedTitle", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Lkotlin/Function2;", "a", "LKa/p;", "getOnProgressChangeListener", "()LKa/p;", "l", "(LKa/p;)V", "onProgressChangeListener", "Lkotlin/Function1;", "b", "LKa/l;", "getOnTitleChangeListener", "()LKa/l;", "m", "(LKa/l;)V", "onTitleChangeListener", "c", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5399t extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private p<? super Integer, ? super Integer, G> onProgressChangeListener = new p() { // from class: va.o
        @Override // Ka.p
        public final Object invoke(Object obj, Object obj2) {
            return C5399t.j(((Integer) obj).intValue(), ((Integer) obj2).intValue());
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private l<? super String, G> onTitleChangeListener = new l() { // from class: va.p
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return C5399t.k((String) obj);
        }
    };

    private final String f(String url) {
        Ua.l lVarD;
        List<String> listB;
        if (url == null || (lVarD = Ua.p.d(new Ua.p("^https://(www.)?(.*)"), url, 0, 2, null)) == null || (listB = lVarD.b()) == null) {
            return null;
        }
        return (String) C4423q.o0(listB, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g(String str, WebView webView) {
        webView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(final WebView webView, final Uri it) {
        C4448t.f(it, "it");
        try {
            P0 p10 = P0.f57553a;
            Context context = webView.getContext();
            C4448t.e(context, "getContext(...)");
            p10.n(context, new a() { // from class: va.s
                @Override // Ka.a
                public final Object invoke() {
                    return C5399t.i(it, webView);
                }
            });
            return true;
        } catch (ActivityNotFoundException e10) {
            e10.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i(Uri uri, WebView webView) {
        Intent data = new Intent("android.intent.action.VIEW").setData(uri);
        C4448t.e(data, "setData(...)");
        webView.getContext().startActivity(data);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j(int i10, int i11) {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k(String it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    public final void l(p<? super Integer, ? super Integer, G> pVar) {
        C4448t.f(pVar, "<set-?>");
        this.onProgressChangeListener = pVar;
    }

    public final void m(l<? super String, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onTitleChangeListener = lVar;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(final WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
        final String extra;
        C4448t.f(view, "view");
        if (view.getHitTestResult().getType() == 8) {
            Message messageObtainMessage = new Handler(Looper.getMainLooper()).obtainMessage();
            C4448t.e(messageObtainMessage, "obtainMessage(...)");
            view.requestFocusNodeHref(messageObtainMessage);
            extra = messageObtainMessage.getData().getString("url");
        } else {
            extra = view.getHitTestResult().getExtra();
        }
        if (extra != null) {
            P0 p10 = P0.f57553a;
            Context context = view.getContext();
            C4448t.e(context, "getContext(...)");
            p10.n(context, new a() { // from class: va.q
                @Override // Ka.a
                public final Object invoke() {
                    return C5399t.g(extra, view);
                }
            });
            return false;
        }
        WebView webView = new WebView(view.getContext());
        D d10 = new D();
        d10.y(new l() { // from class: va.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C5399t.h(view, (Uri) obj));
            }
        });
        webView.setWebViewClient(d10);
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
        C4448t.f(view, "view");
        C4448t.f(title, "title");
        if (URLUtil.isHttpsUrl(title) || C4448t.a(title, f(view.getUrl()))) {
            title = "";
        }
        this.onTitleChangeListener.invoke(title);
    }
}
