package p068wa;

import Ka.a;
import Ka.l;
import Ka.p;
import M8.d;
import U7.l1;
import Ua.s;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: OlcPortalWebViewClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 j2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u001bJ)\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J/\u0010#\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010)R(\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R0\u00109\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u000e028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R(\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000e0*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010,\u001a\u0004\b;\u0010.\"\u0004\b<\u00100R.\u0010B\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u000e028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00104\u001a\u0004\b@\u00106\"\u0004\bA\u00108R.\u0010F\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u000e028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u00104\u001a\u0004\bD\u00106\"\u0004\bE\u00108R.\u0010J\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u0006028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00104\u001a\u0004\bH\u00106\"\u0004\bI\u00108R.\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u00104\u001a\u0004\bL\u00106\"\u0004\bM\u00108R6\u0010X\u001a\u0016\u0012\u0004\u0012\u00020P\u0012\u0006\u0012\u0004\u0018\u00010Q\u0012\u0004\u0012\u00020\u000e0O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR.\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u00104\u001a\u0004\bZ\u00106\"\u0004\b[\u00108R\"\u0010b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010]\u001a\u0004\bd\u0010_\"\u0004\be\u0010aR\u0016\u0010i\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006k"}, d2 = {"Lwa/D;", "Landroid/webkit/WebViewClient;", "<init>", "()V", "", "host", "", "j", "(Ljava/lang/String;)Z", "Landroid/webkit/WebView;", "view", "Landroid/webkit/HttpAuthHandler;", "handler", "realm", "Lza/G;", "onReceivedHttpAuthRequest", "(Landroid/webkit/WebView;Landroid/webkit/HttpAuthHandler;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "error", "onReceivedSslError", "(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V", "Landroid/webkit/WebResourceRequest;", "request", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "url", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "Landroid/graphics/Bitmap;", "favicon", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/webkit/WebResourceError;", "onReceivedError", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V", "", "errorCode", "description", "failingUrl", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "Lkotlin/Function0;", "a", "LKa/a;", "getOnStartLoading", "()LKa/a;", "A", "(LKa/a;)V", "onStartLoading", "Lkotlin/Function1;", "b", "LKa/l;", "getOnFinishLoading", "()LKa/l;", "v", "(LKa/l;)V", "onFinishLoading", "c", "getOnError", "u", "onError", "Landroid/net/Uri;", "d", "getOnDeleteDisneyAccount", "t", "onDeleteDisneyAccount", "e", "getOnPdfUrlLoading", "x", "onPdfUrlLoading", "f", "getOnShouldOverrideUrlLoading", "y", "onShouldOverrideUrlLoading", "g", "getOnGaTracker", "w", "onGaTracker", "Lkotlin/Function2;", "LM8/d;", "LO7/l;", "h", "LKa/p;", "getOnStartSpotLightAction", "()LKa/p;", "B", "(LKa/p;)V", "onStartSpotLightAction", "i", "getOnShowFacilityDetail", "z", "onShowFacilityDetail", "Ljava/lang/String;", "getUser", "()Ljava/lang/String;", "D", "(Ljava/lang/String;)V", "user", "k", "getPass", "C", "pass", "l", "Z", "isGaTracked", "m", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class D extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private a<G> onStartLoading = new a() { // from class: wa.u
        @Override // Ka.a
        public final Object invoke() {
            return D.r();
        }
    };

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private l<? super String, G> onFinishLoading = new l() { // from class: wa.v
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return D.m((String) obj);
        }
    };

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private a<G> onError = new a() { // from class: wa.w
        @Override // Ka.a
        public final Object invoke() {
            return D.l();
        }
    };

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private l<? super Uri, G> onDeleteDisneyAccount = new l() { // from class: wa.x
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return D.k((Uri) obj);
        }
    };

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private l<? super Uri, G> onPdfUrlLoading = new l() { // from class: wa.y
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return D.o((Uri) obj);
        }
    };

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private l<? super Uri, Boolean> onShouldOverrideUrlLoading = new l() { // from class: wa.z
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return Boolean.valueOf(D.p((Uri) obj));
        }
    };

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private l<? super String, G> onGaTracker = new l() { // from class: wa.A
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return D.n((String) obj);
        }
    };

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private p<? super d, ? super O7.l, G> onStartSpotLightAction = new p() { // from class: wa.B
        @Override // Ka.p
        public final Object invoke(Object obj, Object obj2) {
            return D.s((d) obj, (O7.l) obj2);
        }
    };

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private l<? super String, G> onShowFacilityDetail = new l() { // from class: wa.C
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return D.q((String) obj);
        }
    };

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private String user = "";

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private String pass = "";

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean isGaTracked;

    /* JADX INFO: compiled from: OlcPortalWebViewClient.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[O7.l.values().length];
            try {
                iArr[O7.l.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O7.l.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O7.l.f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[O7.l.c.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    private final boolean j(String host) {
        return C1346t.a(host, "secured.disney.co.jp");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k(Uri it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m(String str) {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n(String it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o(Uri it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(Uri it) {
        C1346t.f(it, "it");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q(String it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s(d dVar, O7.l lVar) {
        C1346t.f(dVar, "<unused var>");
        return G.a;
    }

    public final void A(a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onStartLoading = aVar;
    }

    public final void B(p<? super d, ? super O7.l, G> pVar) {
        C1346t.f(pVar, "<set-?>");
        this.onStartSpotLightAction = pVar;
    }

    public final void C(String str) {
        C1346t.f(str, "<set-?>");
        this.pass = str;
    }

    public final void D(String str) {
        C1346t.f(str, "<set-?>");
        this.user = str;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        C1346t.f(view, "view");
        C1346t.f(url, "url");
        if (!this.isGaTracked) {
            this.onGaTracker.invoke(url);
            this.isGaTracked = true;
        }
        this.onFinishLoading.invoke(url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        C1346t.f(view, "view");
        C1346t.f(url, "url");
        this.isGaTracked = false;
        this.onStartLoading.invoke();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        C1346t.f(view, "view");
        C1346t.f(request, "request");
        C1346t.f(error, "error");
        if (request.isForMainFrame()) {
            this.onError.invoke();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView view, HttpAuthHandler handler, String host, String realm) {
        C1346t.f(handler, "handler");
        if (s.i0(this.user) || s.i0(this.pass)) {
            return;
        }
        handler.proceed(this.user, this.pass);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        C1346t.f(view, "view");
        C1346t.f(handler, "handler");
        C1346t.f(error, "error");
        this.onError.invoke();
        this.onFinishLoading.invoke(null);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        String queryParameter;
        int i;
        C1346t.f(request, "request");
        Uri url = request.getUrl();
        if (url != null && l1.r(url)) {
            Uri url2 = request.getUrl();
            C1346t.e(url2, "getUrl(...)");
            O7.l lVarC = l1.c(url2);
            i = lVarC != null ? b.a[lVarC.ordinal()] : -1;
            if (i == 1 || i == 2 || i == 3) {
                this.onStartSpotLightAction.invoke(d.STANDBY_PASS, lVarC);
            } else {
                this.onStartSpotLightAction.invoke(d.STANDBY_PASS, null);
            }
            return true;
        }
        Uri url3 = request.getUrl();
        if (url3 != null && l1.p(url3)) {
            Uri url4 = request.getUrl();
            C1346t.e(url4, "getUrl(...)");
            O7.l lVarC2 = l1.c(url4);
            i = lVarC2 != null ? b.a[lVarC2.ordinal()] : -1;
            if (i == 1 || i == 4) {
                this.onStartSpotLightAction.invoke(d.PREMIER_ACCESS, lVarC2);
            } else {
                this.onStartSpotLightAction.invoke(d.PREMIER_ACCESS, null);
            }
            return true;
        }
        Uri url5 = request.getUrl();
        if (url5 != null && l1.q(url5)) {
            this.onStartSpotLightAction.invoke(d.MOBILE_ORDER, null);
            return true;
        }
        Uri url6 = request.getUrl();
        if (url6 != null && l1.v(url6)) {
            Uri url7 = request.getUrl();
            if (url7 != null && (queryParameter = url7.getQueryParameter("facilityCode")) != null) {
                String str = s.i0(queryParameter) ? null : queryParameter;
                if (str != null) {
                    this.onShowFacilityDetail.invoke(str);
                }
            }
            return true;
        }
        Uri url8 = request.getUrl();
        if (url8 != null && l1.t(url8)) {
            l<? super Uri, G> lVar = this.onPdfUrlLoading;
            Uri url9 = request.getUrl();
            C1346t.e(url9, "getUrl(...)");
            lVar.invoke(url9);
            return true;
        }
        Uri url10 = request.getUrl();
        if (!j(url10 != null ? url10.getHost() : null)) {
            l<? super Uri, Boolean> lVar2 = this.onShouldOverrideUrlLoading;
            Uri url11 = request.getUrl();
            C1346t.e(url11, "getUrl(...)");
            return lVar2.invoke(url11).booleanValue();
        }
        l<? super Uri, G> lVar3 = this.onDeleteDisneyAccount;
        Uri url12 = request.getUrl();
        C1346t.e(url12, "getUrl(...)");
        lVar3.invoke(url12);
        return true;
    }

    public final void t(l<? super Uri, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onDeleteDisneyAccount = lVar;
    }

    public final void u(a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onError = aVar;
    }

    public final void v(l<? super String, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onFinishLoading = lVar;
    }

    public final void w(l<? super String, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onGaTracker = lVar;
    }

    public final void x(l<? super Uri, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onPdfUrlLoading = lVar;
    }

    public final void y(l<? super Uri, Boolean> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onShouldOverrideUrlLoading = lVar;
    }

    public final void z(l<? super String, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onShowFacilityDetail = lVar;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        C1346t.f(view, "view");
        C1346t.f(description, "description");
        C1346t.f(failingUrl, "failingUrl");
        this.onError.invoke();
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        int i;
        C1346t.f(view, "view");
        C1346t.f(url, "url");
        Uri uri = Uri.parse(url);
        String host = uri.getHost();
        C1346t.c(uri);
        if (l1.r(uri)) {
            O7.l lVarC = l1.c(uri);
            i = lVarC != null ? b.a[lVarC.ordinal()] : -1;
            if (i != 1 && i != 2 && i != 3) {
                this.onStartSpotLightAction.invoke(d.STANDBY_PASS, null);
            } else {
                this.onStartSpotLightAction.invoke(d.STANDBY_PASS, lVarC);
            }
            return true;
        }
        if (l1.p(uri)) {
            O7.l lVarC2 = l1.c(uri);
            i = lVarC2 != null ? b.a[lVarC2.ordinal()] : -1;
            if (i != 1 && i != 4) {
                this.onStartSpotLightAction.invoke(d.PREMIER_ACCESS, null);
            } else {
                this.onStartSpotLightAction.invoke(d.PREMIER_ACCESS, lVarC2);
            }
            return true;
        }
        if (l1.q(uri)) {
            this.onStartSpotLightAction.invoke(d.MOBILE_ORDER, null);
            return true;
        }
        if (l1.v(uri)) {
            String queryParameter = uri.getQueryParameter("facilityCode");
            if (queryParameter != null) {
                String str = s.i0(queryParameter) ? null : queryParameter;
                if (str != null) {
                    this.onShowFacilityDetail.invoke(str);
                }
            }
            return true;
        }
        if (l1.t(uri)) {
            this.onPdfUrlLoading.invoke(uri);
            return true;
        }
        if (j(host)) {
            this.onDeleteDisneyAccount.invoke(uri);
            return true;
        }
        return this.onShouldOverrideUrlLoading.invoke(uri).booleanValue();
    }
}
