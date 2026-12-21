package p285va;

import Ka.p;
import Ua.C1878d;
import Ua.s;
import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import java.util.Map;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: renamed from: va.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuthorizeWebView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\b2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bR4\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"Lva/c;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function2;", "", "Lza/G;", "block", "c", "(LKa/p;)V", "a", "LKa/p;", "getOnInterceptRequest", "()LKa/p;", "setOnInterceptRequest", "onInterceptRequest", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5357c extends WebView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private p<? super String, ? super String, G> onInterceptRequest;

    /* JADX INFO: renamed from: va.c$a */
    /* JADX INFO: compiled from: AuthorizeWebView.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"va/c$a", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceResponse;", "shouldInterceptRequest", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends WebViewClient {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f57581b;

        a(String str) {
            this.f57581b = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G b(String str, String str2) {
            C4448t.f(str, "<unused var>");
            C4448t.f(str2, "<unused var>");
            return G.f62060a;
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
                C5357c.this.getOnInterceptRequest().invoke(this.f57581b, str);
                C5357c.this.setOnInterceptRequest(new p() { // from class: va.b
                    @Override // Ka.p
                    public final Object invoke(Object obj, Object obj2) {
                        return C5357c.a.b((String) obj, (String) obj2);
                    }
                });
            }
            byte[] bytes = "".getBytes(C1878d.UTF_8);
            C4448t.e(bytes, "getBytes(...)");
            return new WebResourceResponse("text/html", "utf-8", new ByteArrayInputStream(bytes));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5357c(Context context) {
        super(context);
        C4448t.f(context, "context");
        this.onInterceptRequest = new p() { // from class: va.a
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return C5357c.b((String) obj, (String) obj2);
            }
        };
        String userAgentString = getSettings().getUserAgentString();
        setWebViewClient(new a(userAgentString == null ? "" : userAgentString));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b(String str, String str2) {
        C4448t.f(str, "<unused var>");
        C4448t.f(str2, "<unused var>");
        return G.f62060a;
    }

    public final void c(p<? super String, ? super String, G> block) {
        C4448t.f(block, "block");
        this.onInterceptRequest = block;
        loadUrl("https://api-portal.tokyodisneyresort.jp/");
    }

    public final p<String, String, G> getOnInterceptRequest() {
        return this.onInterceptRequest;
    }

    public final void setOnInterceptRequest(p<? super String, ? super String, G> pVar) {
        C4448t.f(pVar, "<set-?>");
        this.onInterceptRequest = pVar;
    }
}
