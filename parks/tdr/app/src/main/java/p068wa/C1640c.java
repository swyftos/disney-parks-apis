package p068wa;

import Ka.p;
import Ua.C0462d;
import Ua.s;
import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: renamed from: wa.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuthorizeWebView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\b2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bR4\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"Lwa/c;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function2;", "", "Lza/G;", "block", "c", "(LKa/p;)V", "a", "LKa/p;", "getOnInterceptRequest", "()LKa/p;", "setOnInterceptRequest", "onInterceptRequest", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1640c extends WebView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private p<? super String, ? super String, G> onInterceptRequest;

    /* JADX INFO: renamed from: wa.c$a */
    /* JADX INFO: compiled from: AuthorizeWebView.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"wa/c$a", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceResponse;", "shouldInterceptRequest", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends WebViewClient {
        final /* synthetic */ String b;

        a(String str) {
            this.b = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G b(String str, String str2) {
            C1346t.f(str, "<unused var>");
            C1346t.f(str2, "<unused var>");
            return G.a;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            String str;
            Uri url;
            String string;
            Map<String, String> requestHeaders;
            if (request == null || (requestHeaders = request.getRequestHeaders()) == null) {
                str = "";
            } else {
                String str2 = requestHeaders.get("Accept");
                if (str2 == null) {
                    str2 = "";
                }
                str = str2;
            }
            if (request == null || (url = request.getUrl()) == null || (string = url.toString()) == null || !s.T(string, "favicon.ico", false, 2, null)) {
                C1640c.this.getOnInterceptRequest().invoke(this.b, str);
                C1640c.this.setOnInterceptRequest(new p() { // from class: wa.b
                    @Override // Ka.p
                    public final Object invoke(Object obj, Object obj2) {
                        return C1640c.a.b((String) obj, (String) obj2);
                    }
                });
            }
            byte[] bytes = "".getBytes(C0462d.UTF_8);
            C1346t.e(bytes, "getBytes(...)");
            return new WebResourceResponse("text/html", "utf-8", new ByteArrayInputStream(bytes));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1640c(Context context) {
        super(context);
        C1346t.f(context, "context");
        this.onInterceptRequest = new p() { // from class: wa.a
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return C1640c.b((String) obj, (String) obj2);
            }
        };
        String userAgentString = getSettings().getUserAgentString();
        setWebViewClient(new a(userAgentString == null ? "" : userAgentString));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b(String str, String str2) {
        C1346t.f(str, "<unused var>");
        C1346t.f(str2, "<unused var>");
        return G.a;
    }

    public final void c(p<? super String, ? super String, G> block) {
        C1346t.f(block, "block");
        this.onInterceptRequest = block;
        loadUrl("https://api-portal.tokyodisneyresort.jp/");
    }

    public final p<String, String, G> getOnInterceptRequest() {
        return this.onInterceptRequest;
    }

    public final void setOnInterceptRequest(p<? super String, ? super String, G> pVar) {
        C1346t.f(pVar, "<set-?>");
        this.onInterceptRequest = pVar;
    }
}
