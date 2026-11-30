package kq0;

import Ebt.TUO.NUr.EMZ;
import EqE.PZm.FwT.FMD;
import Ksd.PIM.MSQ.NPZ;
import Kzp.Llp.JlY.MKc;
import Ldg.Tcs.JbN;
import Nhx.OGC.KrG;
import POu.JQH.FsJ.NJF;
import TGC.LZW.OuF;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.webkit.ConsoleMessage;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Instrumented
public class o {
    static String A = null;
    static OuF A0 = null;
    static String B = null;
    static String B0 = null;

    /* JADX INFO: Incorrect field signature: Llong; */
    static String C = null;
    static String C0 = null;
    static NPZ D = null;

    /* JADX INFO: Incorrect field signature: Llong; */
    static String D0 = null;
    static String E = null;
    static KrG E0 = null;
    static String F = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String G = null;
    static String H = null;
    static String I = null;
    static String J = null;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    static String K = null;
    static String L = null;
    static String M = null;
    static String N = null;
    static String O = null;
    static String P = null;
    static String Q = null;
    static String R = null;
    static String S = null;
    static String T = null;
    static String U = null;
    static String V = null;
    static String W = null;
    static String X = null;
    static String Y = null;
    static String Z = null;
    static String a0 = null;
    static String b0 = null;
    static String c0 = null;
    static String d0 = null;
    static String e0 = null;
    static String f0 = null;
    static String g0 = null;
    static String h0 = null;
    static String i0 = null;
    static EMZ j0 = null;
    static String k0 = null;
    static String l0 = null;
    static String m0 = null;
    static String n0 = null;
    static String o0 = null;
    static String p0 = null;
    static String q0 = null;
    static FMD r0 = null;
    static String s0 = null;
    static String t0 = null;
    static String u0 = null;
    public static int v = 5229;
    static String v0 = null;
    public static int w = 3711;
    static String w0;
    static String x;
    static String x0;
    static String y;
    static String y0;
    static String z;
    static String z0;
    private final Context c;
    private final String d;
    private final String e;
    private final TIv f;
    private final String g;
    private final String h;
    private final a i;
    private WebView k;
    private final u0 l;
    private final x0 m;
    private Runnable u;
    private final Object a = new Object();
    private i b = i.INIT;
    private final Handler j = new Handler(Looper.getMainLooper());
    private final AtomicBoolean n = new AtomicBoolean(false);
    private final AtomicBoolean o = new AtomicBoolean(false);
    private final AtomicBoolean p = new AtomicBoolean(false);
    private final Jsj q = new AtomicBoolean(false);
    private final AtomicBoolean r = new AtomicBoolean(false);

    /* JADX INFO: Incorrect field signature: Llong; */
    private final AtomicBoolean s = new AtomicBoolean(false);
    private final AtomicBoolean t = new AtomicBoolean(false);

    public interface a {
        void a(d dVar);
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.f();
        }
    }

    class c implements Runnable {

        /* JADX INFO: Incorrect field signature: Lint; */
        static String b;
        static JbN c;
        static String d;
        final /* synthetic */ NJF a;

        static {
            a(false);
        }

        c(o oVar) {
            this.a = oVar;
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            b = s0.b("vxzY\\gV\u0003^@EBJ\rC^w");
            c = s0.b("bD^XP`wJO^zR@CIY");
            d = s0.b("utujZwU\u0003X\\FIOO@N#U\\zoB\b\u0013");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (((o) this.a).n.get()) {
                    return;
                }
                a.a.h(c, b, new Throwable[0]);
                this.a.g();
            } catch (Exception e) {
                a.a.d(c, d + e.getMessage(), new Throwable[0]);
            }
        }
    }

    public static final class d {
        public static int i = 7758;
        public static int j = 5610;
        public final a a;
        public final b b;
        public final String c;
        public final String d;
        public final Throwable e;
        public final String[] f;
        public final Integer g;
        public final Boolean h;

        public enum a {
            COMPLETE,
            ERROR,
            TIMEOUT;

            public static int ILN = 3984;
            public static int tBn = 3574;
        }

        public enum b {
            BMP,
            CPR;

            public static int EIa = 8151;
        }

        private d(a aVar, b bVar, String str, String str2, Throwable th, String[] strArr, Integer num, Boolean bool) {
            int i2;
            int i3;
            this.a = aVar;
            if ((i ^ 7758) != 0) {
                do {
                    i2 = i;
                    i3 = i2 + 26;
                    if (i3 == 29) {
                        while (true) {
                            i = ((i * 120) ^ 1365) % 121;
                        }
                    } else if (i3 == 62) {
                        i = (i2 + i2) * 954;
                        break;
                    }
                } while (i3 != 222);
                i = ((i * 23) + i2) * OppErrorCodes.GENERIC_ERROR;
            }
            this.b = bVar;
            this.c = str;
            if (i > 7757) {
                this.d = str2;
                this.e = th;
                this.f = strArr;
                this.g = num;
                this.h = bool;
                return;
            }
            while (true) {
                int i4 = i;
                if (i4 + 13 == 18) {
                    i = ((i4 + i4) % 37) * 40;
                }
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        /* synthetic */ d(a aVar, b bVar, String str, String str2, Throwable th, String[] strArr, Integer num, Boolean bool, f fVar) {
            int i2;
            this(aVar, bVar, str, str2, th, strArr, num, bool);
            if (j > 5609) {
                return;
            }
            do {
                i2 = j;
            } while (i2 + 13 != 32);
            do {
                j = (j * 119) + i2;
            } while (i > 7757);
            while (i + 39 != 84) {
            }
            while (true) {
                i = (i ^ 3379) % 50;
            }
        }
    }

    private class e extends WebChromeClient {
        private e() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }

        /* synthetic */ e(o oVar, f fVar) {
            this();
        }
    }

    class f implements u0.a {
        static String c;

        /* JADX INFO: Incorrect field signature: Lshort; */
        static String d;
        final /* synthetic */ a a;

        static {
            b(false);
        }

        f(a aVar) {
            this.a = aVar;
        }

        public static /* synthetic */ void b(boolean z) {
            if (z) {
                b(false);
            }
            c = s0.b("cPH/VcMOHHKL\u000eH^YlB\u0014(");
            d = s0.b("bD^XP`wJO^zR@CIY");
        }

        @Override // kq0.u0.a
        public void a() {
            try {
                if (!o.this.n.get() && this.a != null && o.this.o.compareAndSet(false, true)) {
                    o.this.C(d.a.COMPLETE, d.b.BMP, null);
                    o.this.e();
                }
            } catch (Exception e) {
                a.a.d(d, c + e.getMessage(), new Throwable[0]);
                f0.b(e);
                o.this.c(d.b.BMP, e);
            }
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.v();
        }
    }

    class h implements x0.a {
        static String c;
        static String d;
        final /* synthetic */ a a;

        static {
            b(false);
        }

        h(a aVar) {
            this.a = aVar;
        }

        public static /* synthetic */ void b(boolean z) {
            if (z) {
                b(false);
            }
            c = s0.b("bD^XP`wJO^zR@CIY");
            d = s0.b("bMJ/VcMOHHKL\u000eH^YlB\u0014(");
        }

        @Override // kq0.x0.a
        public void a() {
            try {
                if (!o.this.n.get() && this.a != null && o.this.p.compareAndSet(false, true)) {
                    o.this.C(d.a.COMPLETE, d.b.CPR, null);
                    o.this.e();
                }
            } catch (Exception e) {
                a.a.d(c, d + e.getMessage(), new Throwable[0]);
                f0.b(e);
                o.this.c(d.b.CPR, e);
            }
        }
    }

    private enum i {
        INIT,
        RUNNING,
        FINISHED,
        DESTROYED;

        public static int IBq = 5475;
    }

    private class j extends WebViewClient {
        static String b;
        static String c;
        static MKc d;
        static String e;
        static String f;
        static String g;
        static String h;
        static String i;
        static String j;
        static String k;
        static String l;

        static {
            a(false);
        }

        private j() {
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            b = s0.b("iIL_\u0015");
            c = s0.b("rNT/PpSLX\u0013\b");
            d = s0.b("NsHnRggJD@[OKI\fNqBAz:\u0010");
            e = s0.b("\u0001hjc\b");
            f = s0.b("NsJjVgHUOM`SZ]iYq_\\2 ");
            g = s0.b("TssaZuO");
            h = s0.b("\u0001pyf[DSBGL\u0015");
            i = s0.b("rNT/YmF\u0003LHAK[_I\u0011#");
            j = s0.b("NsJjVgHUOMmU\\B^\u0011#");
            k = s0.b("sxk`@pBF\nLZUA_\u0016\u000b");
            l = s0.b("bD^XP`wJO^zR@CIY");
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (o.this.n.get() || o.this.k == null || webView != o.this.k) {
                return;
            }
            try {
                super.onPageFinished(webView, str);
                o.this.A(webView);
            } catch (Exception e2) {
                a.a.d(l, ((String) d) + e2.getMessage(), new Throwable[0]);
                f0.b(e2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (o.this.n.get() || o.this.k == null || webResourceError == null || webResourceRequest == null) {
                return;
            }
            try {
                a.a.h(l, k + ((Object) webResourceError.getDescription()) + e + webResourceRequest.getUrl() + h + webResourceRequest.isForMainFrame(), new Throwable[0]);
            } catch (Exception e2) {
                a.a.d(l, j + e2.getMessage(), new Throwable[0]);
                f0.b(e2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            if (o.this.n.get() || o.this.k == null || webResourceResponse == null || webResourceRequest == null) {
                return;
            }
            try {
                a.a.h(l, b + webResourceResponse.getStatusCode() + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + webResourceResponse.getReasonPhrase() + e + webResourceRequest.getUrl() + h + webResourceRequest.isForMainFrame(), new Throwable[0]);
            } catch (Exception e2) {
                a.a.d(l, f + e2.getMessage(), new Throwable[0]);
                f0.b(e2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (sslErrorHandler != null) {
                sslErrorHandler.cancel();
            }
            if (o.this.n.get() || o.this.k == null || webView != o.this.k) {
                return;
            }
            try {
                String str = l;
                StringBuilder sb = new StringBuilder();
                sb.append(c);
                sb.append(sslError != null ? Integer.valueOf(sslError.getPrimaryError()) : g);
                a.a.d(str, sb.toString(), new Throwable[0]);
            } catch (Exception e2) {
                a.a.d(l, i + e2.getMessage(), new Throwable[0]);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return true;
        }

        /* synthetic */ j(o oVar, f fVar) {
            this();
        }
    }

    static {
        I(false);
    }

    public o(Context context, String str, String str2, String str3, String str4, String str5, a aVar) {
        u0 u0Var;
        this.c = context;
        x0 x0Var = null;
        this.d = (str == null || str.trim().isEmpty()) ? null : str;
        this.g = str2;
        this.e = (str3 == null || str3.trim().isEmpty()) ? null : str3;
        this.f = (str4 == null || str4.trim().isEmpty()) ? null : str4;
        this.h = str5;
        this.i = aVar;
        try {
            Application applicationG = G(context);
            u0Var = applicationG != null ? new u0(applicationG, new f(aVar)) : null;
        } catch (Exception e2) {
            a.a.d(q0, I + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
            c(d.b.BMP, e2);
        }
        this.l = u0Var;
        try {
            Application applicationG2 = G(context);
            if (applicationG2 != null) {
                x0Var = new x0(applicationG2, new h(aVar));
            }
        } catch (Exception e3) {
            a.a.d(q0, U + e3.getMessage(), new Throwable[0]);
            f0.b(e3);
            c(d.b.CPR, e3);
        }
        this.m = x0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(WebView webView) {
        try {
            if (!this.n.get() && this.k != null && this.s.compareAndSet(false, true)) {
                if (this.d == null) {
                    a.a.d(q0, k0, new Throwable[0]);
                    return;
                }
                if (this.l == null && this.m == null) {
                    a.a.d(q0, a0, new Throwable[0]);
                    return;
                }
                String strB = B();
                String strX = x();
                if (strB == null && strX == null) {
                    a.a.d(q0, C, new Throwable[0]);
                    return;
                }
                StringBuilder sb = new StringBuilder("(function(){\n");
                sb.append("function addScript(src, name) {\n");
                sb.append("  var script = document.createElement('script');\n");
                sb.append("  script.src = src;\n");
                sb.append("  script.onload = function() { console.log(name + ' script loaded successfully.'); };\n");
                sb.append("  script.onerror = function() { console.error(name + ' script failed to load.'); };\n");
                sb.append("  document.head.appendChild(script);\n");
                sb.append("}\n");
                if (strB != null && !strB.isEmpty()) {
                    sb.append(C0);
                    sb.append(strB);
                    sb.append("', 'BMP');\n");
                }
                if (strX != null && !strX.isEmpty()) {
                    sb.append(C0);
                    sb.append(strX);
                    sb.append("', 'CPR');\n");
                }
                sb.append(T);
                webView.evaluateJavascript(sb.toString(), null);
            }
        } catch (Exception e2) {
            a.a.d(q0, L + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
        }
    }

    private String B() {
        try {
            Uri.Builder builderBuildUpon = Uri.parse(this.d).buildUpon();
            builderBuildUpon.appendPath(J);
            builderBuildUpon.appendPath(y);
            builderBuildUpon.appendQueryParameter(Z, R);
            String str = this.h;
            if (str != null) {
                builderBuildUpon.appendQueryParameter(O, str);
            }
            if (this.l != null) {
                b(builderBuildUpon);
            }
            String str2 = this.g;
            if (str2 != null) {
                builderBuildUpon.appendQueryParameter(d0, str2);
            }
            return builderBuildUpon.toString();
        } catch (Exception e2) {
            a.a.d(q0, m0 + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v4 */
    public void C(d.a aVar, d.b bVar, Throwable th) {
        d.a aVar2;
        ?? r4;
        ?? D2;
        ?? E2;
        d.b bVar2;
        ?? r9;
        ?? r13;
        ?? r8;
        Boolean boolF;
        ?? r7;
        ?? r5;
        TIv tIv;
        x0 x0Var;
        try {
            if (this.i == null || this.n.get()) {
                return;
            }
            ?? r3 = 0;
             = 0;
            r3 = 0;
            r3 = 0;
             = 0;
            ?? r6 = 0;
            try {
                int i2 = p.a[bVar.ordinal()];
                r4 = 1;
                try {
                    if (i2 == 1) {
                        u0 u0Var = this.l;
                        if (u0Var != null) {
                            String strC = u0Var.c();
                            r4 = (strC == null || strC.isEmpty()) ? 0 : strC;
                            aVar2 = aVar;
                            if (aVar2 == d.a.COMPLETE) {
                                try {
                                    D2 = this.l.d();
                                    try {
                                        E2 = this.l.e();
                                        try {
                                            boolF = this.l.f();
                                            r5 = D2;
                                            r7 = E2;
                                        } catch (Exception e2) {
                                            e = e2;
                                            String str = q0;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(w0);
                                            bVar2 = bVar;
                                            sb.append(bVar2);
                                            sb.append(y0);
                                            sb.append(e.getMessage());
                                            a.a.d(str, sb.toString(), new Throwable[0]);
                                            f0.b(e);
                                            r9 = r3;
                                            r13 = r9;
                                            r8 = r4;
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        E2 = 0;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    D2 = r6;
                                    r3 = r6;
                                    r4 = r4;
                                    E2 = D2;
                                    String str2 = q0;
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(w0);
                                    bVar2 = bVar;
                                    sb2.append(bVar2);
                                    sb2.append(y0);
                                    sb2.append(e.getMessage());
                                    a.a.d(str2, sb2.toString(), new Throwable[0]);
                                    f0.b(e);
                                    r9 = r3;
                                    r13 = r9;
                                    r8 = r4;
                                    this.i.a(new d(aVar2, bVar2, r8, r9, th, D2, E2, r13, null));
                                }
                            } else {
                                boolF = null;
                                r5 = 0;
                                r7 = 0;
                            }
                            ?? r15 = r4;
                            r4 = boolF;
                            tIv = null;
                            r6 = r15;
                            D2 = r5;
                            E2 = r7;
                        } else {
                            aVar2 = aVar;
                            tIv = null;
                            r4 = 0;
                            D2 = 0;
                            E2 = 0;
                        }
                    } else if (i2 == 2 && (x0Var = this.m) != null) {
                        String strC2 = x0Var.c();
                        String str3 = (strC2 == null || strC2.isEmpty()) ? null : strC2;
                        tIv = this.f;
                        aVar2 = aVar;
                        D2 = 0;
                        E2 = 0;
                        r6 = str3;
                        r4 = 0;
                    } else {
                        aVar2 = aVar;
                        tIv = null;
                        r4 = 0;
                        D2 = 0;
                        E2 = 0;
                    }
                    bVar2 = bVar;
                    r9 = tIv;
                    r8 = r6;
                    r13 = r4;
                } catch (Exception e5) {
                    e = e5;
                    aVar2 = aVar;
                }
            } catch (Exception e6) {
                e = e6;
                aVar2 = aVar;
                r4 = 0;
                D2 = 0;
            }
            this.i.a(new d(aVar2, bVar2, r8, r9, th, D2, E2, r13, null));
        } catch (Exception e7) {
            a.a.d(q0, x + e7.getMessage(), new Throwable[0]);
            f0.b(e7);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void E() throws Exception {
        WebView webView = this.k;
        if (webView == null) {
            return;
        }
        WebSettings settings = webView.getSettings();
        try {
            this.k.setAccessibilityDelegate(null);
            this.k.setLayerType(1, null);
            settings.setJavaScriptEnabled(true);
            settings.setCacheMode(2);
            settings.setAllowFileAccess(false);
            settings.setDomStorageEnabled(true);
            settings.setAllowContentAccess(false);
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
            settings.setMixedContentMode(1);
            settings.setLoadsImagesAutomatically(false);
            settings.setBlockNetworkImage(true);
            settings.setJavaScriptCanOpenWindowsAutomatically(false);
            settings.setSupportMultipleWindows(false);
            settings.setSaveFormData(false);
            try {
                settings.setMediaPlaybackRequiresUserGesture(true);
            } catch (Throwable unused) {
            }
            try {
                settings.setDatabaseEnabled(false);
            } catch (Throwable unused2) {
            }
            try {
                settings.setGeolocationEnabled(false);
            } catch (Throwable unused3) {
            }
            try {
                this.k.removeJavascriptInterface(G);
            } catch (Exception unused4) {
            }
            try {
                this.k.removeJavascriptInterface(c0);
            } catch (Exception unused5) {
            }
            u0 u0Var = this.l;
            if (u0Var != null) {
                this.k.addJavascriptInterface(u0Var, G);
            }
            x0 x0Var = this.m;
            if (x0Var != null) {
                this.k.addJavascriptInterface(x0Var, c0);
            }
        } catch (Exception e2) {
            a.a.d(q0, B0 + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
            throw e2;
        }
    }

    private WebView F() {
        try {
            Context applicationContext = this.c;
            if (!(applicationContext instanceof Application)) {
                applicationContext = applicationContext.getApplicationContext();
            }
            if (applicationContext == null) {
                applicationContext = this.c;
            }
            return new WebView(applicationContext);
        } catch (Exception e2) {
            a.a.d(q0, F + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
            return null;
        }
    }

    private Application G(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (!(context instanceof Application)) {
                context = context.getApplicationContext();
            }
            return (Application) context;
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean H() {
        Throwable illegalArgumentException;
        if (this.c == null) {
            illegalArgumentException = new IllegalStateException(X);
        } else {
            String str = this.d;
            if (str == null || str.trim().isEmpty()) {
                illegalArgumentException = new IllegalArgumentException(h0);
            } else {
                if (this.l != null || this.m != null) {
                    return true;
                }
                illegalArgumentException = new IllegalStateException(u0);
            }
        }
        i(illegalArgumentException);
        return false;
    }

    public static /* synthetic */ void I(boolean z2) {
        if (z2) {
            I(false);
        }
        x = s0.b("Dpq{ggRVF]\bB\\_CY9\u0010");
        y = s0.b("RysPVj@OFLF@K\u0003FX");
        z = s0.b("Bu}l^COGiEMF@X\\\u000bfB\\gr\n\u0012");
        A = s0.b("@\u007fwzA8COKGC");
        B = s0.b("vxzY\\gV\u0003I[MFZDCE#VOalUV");
        C = s0.b("crlg\u0015aNMY]ZRMYIO#e|Ds\u0010[]LXT^Z\u001dSI\u0012SeTQBpfn2(flb~\u007fK\u007fw/Uvfzjm8~pwyxgkqv");
        D = s0.b("Lr|jY");
        E = s0.b("QxjiZpLtOK~NKZoGfQ@}p\u0010WAHVJ\r\u001e");
        F = s0.b("Bo}nAgvFH\u007fABY~MMf\\W(eB@\\H\u0003\u0018");
        G = s0.b("kNZ}\\fFF");
        H = s0.b("Shv'\u001c\"DQXFZ\u001d\u000e");
        I = s0.b("cPH/\\lUFXOIDK\rOYfQZao^\u0012U[PTRZ\u0007\u001c");
        J = s0.b("~n}l");
        K = s0.b("RxlzEVHNOF]S\u000eH^YlB\u0014(");
        L = s0.b("kN8f[hD@^@GI\u000eH^YlB\u0014(");
        M = s0.b("Ti~\"\r");
        N = s0.b("I|vkYghMC]AFBDVJwYAfFQ[_OK]\u0017[ONT@\u001b ");
        O = s0.b("Riy}AvHNO");
        P = s0.b("B|vlPn\u0001FX[GU\u0014\r");
        Q = s0.b("\u001d<|`VvXSO\t@SCA\u0012\u0017kDCd>\fZV[]\u0006\u000bSXHZ\u0012Bh_FRaw7.}sh 4,\u001c-?gCtp-&{wsg# 4qmza/>\rLYCC\u000e");
        R = s0.b("@s|}ZkE");
        S = s0.b("RxlXP`wJO^kKGHB_p\u0010Kzr_@\t\u001a");
        T = s0.b("\\40&\u000e");
        U = s0.b("bMJ/\\lUFXOIDK\rOYfQZao^\u0012U[PTRZ\u0007\u001c");
        V = s0.b("FxlLEptQF\tMU\\B^\u0011#");
        W = s0.b("I|vkYguJGLGRZ\rIYq_\\2 ");
        X = s0.b("brv{PzU\u0003D\\DK");
        Y = s0.b("TssaZuO");
        Z = s0.b("Nn");
        a0 = s0.b("b|vaZv\u0001OEHL\u0007dLZJPS\\apD\u0012\u001e\u001a[WCV\u001dUUFDrXUBap*hzb.cygN");
        b0 = s0.b("Ursj[");
        c0 = s0.b("bMJEf@SJNNM");
        d0 = s0.b("RxjyPprJNL{NICMG");
        e0 = s0.b("\u00153*!\u0004");
        f0 = s0.b("@mhFQgOWCOAB\\");
        g0 = s0.b("RysYPpRJEG");
        h0 = s0.b("c|kj\u0015Wso\nLEWZT");
        i0 = s0.b("vxzY\\gV\u0003G\\[S\u000eOI\u000b`BKitUV\u0013UW\u0018Z_TR\u001bFIr[UE");
        j0 = s0.b("Ux`{\u001ajUNF");
        k0 = s0.b("C|kj`pM\u0003D\\DK\u000eDB\u000bo_OlJQDRiZJ^NI");
        l0 = s0.b("Rdk{PowFXZAH@");
        m0 = s0.b("FxlMXrtQF\tMU\\B^\u0011#");
        n0 = s0.b("I|vkYgqOK]NH\\@iYq_\\(fQ[_OK]\r\u001e");
        o0 = s0.b("ExnfVghG");
        p0 = s0.b("\u001b=");
        q0 = s0.b("bD^XP`wJO^zR@CIY");
        r0 = s0.b("Bo}nAg`MNjGIHDK^qUymbf[VM\u0019UBMI\u001cYW\u0001c_XMag*ff'clee\u0002ex}Ctp");
        s0 = s0.b("B|vlPnuJGLGRZ\rIYq_\\2 ");
        t0 = s0.b("hsq{\\cMJPH\\NAC\fMbYB}rU\b\u0013");
        u0 = s0.b("crlg\u0015Hr\u0003CG\\B\\KMHfC\u000efu\\^");
        v0 = s0.b("qqy{SmSN\nLZUA_\f");
        w0 = s0.b("e|ln\u0015gYWXHKSGBB\u000bfB\\gr\u0010\u001a");
        x0 = s0.b("@y|EFR@QKD[\u0007K_^Dq\n\u000e");
        y0 = s0.b("\b'8");
        z0 = s0.b("Bo}nAg`MNjGIHDK^qUymbf[VM\u0019]ELRN\u0001\u0012");
        A0 = s0.b("Shv'\u001c\"HM\n@FQOAEO#CZitU\b\u0013");
        B0 = s0.b("Brvi\\eTQO~MExDI\\#U\\zoB\b\u0013");
        C0 = s0.b("@y|\\VpHS^\u0001\u000f");
        D0 = s0.b("Bq}n[WQ\u0003O[ZH\\\u0017\f");
        E0 = s0.b("ExnfVgiBXM_F\\HxRsU");
    }

    private boolean a() {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.e == null || this.f == null) {
            return false;
        }
        if (w > 3710) {
            return true;
        }
        if ((v ^ 5229) != 0) {
            while (true) {
                i6 = v;
                int i7 = i6 + 39;
                if (i7 == 13) {
                    v = i6 * 595;
                } else if (i7 != 94) {
                    if (i7 == 273) {
                        break;
                    }
                }
                v = (v % 48) ^ 4011;
            }
            while (true) {
                v = (v * 74) + i6 + i6;
            }
        } else {
            while (true) {
                i2 = w;
                int i8 = i2 + 26;
                if (i8 == 11) {
                    w = ((i2 ^ 1399) + i2) >> 34;
                    if ((v ^ 5229) == 0) {
                        break;
                    }
                    do {
                        i3 = v;
                        i4 = i3 + 65;
                        if (i4 == 88) {
                            v = (i3 ^ 2786) % 21;
                            break;
                        }
                    } while (i4 != 238);
                    while (true) {
                        v = (v + i3) ^ 4324;
                    }
                } else if (i8 != 135) {
                    if (i8 == 180) {
                        w = i2 + i2 + i2;
                        break;
                    }
                } else {
                    break;
                }
            }
            int i9 = w ^ 3453;
            int i11 = v;
            if (i11 <= 5228) {
                do {
                    i5 = v + 91;
                    if (i5 == 86) {
                        while (true) {
                            v = ((v * 74) % 51) * OppErrorCodes.INVALID_PARAMETERS;
                        }
                    }
                } while (i5 != 233);
                while (true) {
                    v = ((v * 71) ^ 2453) >> 114;
                }
            } else {
                w = (i9 % OppErrorCodes.GENERIC_ERROR) + i2;
                if (i11 > 5228) {
                    return true;
                }
                while (true) {
                    int i12 = v;
                    int i13 = i12 + 26;
                    if (i13 == 22) {
                        while (true) {
                            v = (v ^ 1780) + i12;
                        }
                    } else if (i13 == 142) {
                        while (true) {
                            v = (v % 64) + i12;
                        }
                    } else if (i13 == 144) {
                        v = (i12 % 101) + i12;
                    }
                }
            }
        }
    }

    private void b(Uri.Builder builder) {
        try {
            String strSystemVersion = this.l.systemVersion();
            if (strSystemVersion != null) {
                builder.appendQueryParameter(l0, strSystemVersion);
            }
            String strModel = this.l.model();
            if (strModel != null) {
                builder.appendQueryParameter(D, strModel);
            }
            String strHardWareType = this.l.hardWareType();
            if (strHardWareType != null) {
                builder.appendQueryParameter(E0, strHardWareType);
            }
            String strAppIdentifier = this.l.appIdentifier();
            if (strAppIdentifier != null) {
                builder.appendQueryParameter(f0, strAppIdentifier);
            }
            String strAndroidId = this.l.androidId();
            if (strAndroidId != null) {
                builder.appendQueryParameter(o0, strAndroidId);
            }
        } catch (Exception e2) {
            a.a.d(q0, x0 + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(d.b bVar, Throwable th) {
        try {
            String message = th != null ? th.getMessage() : Y;
            a.a.d(q0, v0 + bVar + p0 + message, new Throwable[0]);
            if ((bVar == d.b.BMP ? this.q : this.r).compareAndSet(false, true)) {
                C(d.a.ERROR, bVar, th);
                e();
            }
        } catch (Exception e2) {
            a.a.d(q0, n0 + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
        }
    }

    private boolean d() {
        int i2;
        if (this.d == null) {
            return false;
        }
        String str = this.g;
        int i3 = v;
        if (i3 <= 5228) {
            while (true) {
                i2 = v;
                int i4 = i2 + 26;
                if (i4 == 34) {
                    break;
                }
                if (i4 == 46) {
                    while (true) {
                        v = (v >> 86) % 99;
                    }
                } else if (i4 == 153) {
                    v = i2 ^ 1724;
                    break;
                }
            }
            while (true) {
                v = (v + i2 + i2) * 63;
            }
        } else {
            if (str == null || this.l == null) {
                return false;
            }
            if ((i3 ^ 5229) == 0) {
                return true;
            }
            while (true) {
                int i5 = v;
                int i6 = i5 + 39;
                if (i6 != 3) {
                    if (i6 == 62) {
                        v = (i5 >> 46) % 14;
                        break;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                v = ((v * 4) ^ 4756) % 34;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            boolean z2 = true;
            boolean z3 = !d() || this.o.get() || this.q.get();
            if (a() && !this.p.get() && !this.r.get()) {
                z2 = false;
            }
            if (z3 && z2) {
                h();
                w();
            }
        } catch (Exception e2) {
            a.a.d(q0, z + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to build post-dominance tree
    java.lang.ArrayIndexOutOfBoundsException: Index 105 out of bounds for length 103
    	at jadx.core.dex.visitors.blocks.DominatorTree.build(DominatorTree.java:68)
    	at jadx.core.dex.visitors.blocks.PostDominatorTree.compute(PostDominatorTree.java:32)
    	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:93)
    	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
     */
    public void f() {
        int i2;
        int i3;
        int i4;
        try {
            try {
                WebView webView = this.k;
                if (webView != null) {
                    webView.stopLoading();
                    try {
                        this.k.setWebChromeClient(null);
                    } catch (Exception unused) {
                    }
                    try {
                        this.k.setWebViewClient(new WebViewClient());
                    } catch (Exception unused2) {
                    }
                    try {
                        this.k.removeJavascriptInterface(G);
                    } catch (Exception unused3) {
                    }
                    try {
                        this.k.removeJavascriptInterface(c0);
                    } catch (Exception unused4) {
                    }
                    try {
                        WebView webView2 = this.k;
                        String str = A;
                        WebViewInstrumentationCallbacks.loadUrlCalled(webView2);
                        webView2.loadUrl(str);
                    } catch (Exception unused5) {
                    }
                    try {
                        this.k.clearHistory();
                    } catch (Exception unused6) {
                    }
                    try {
                        this.k.clearCache(true);
                    } catch (Exception unused7) {
                    }
                    try {
                        this.k.clearFormData();
                    } catch (Exception unused8) {
                    }
                    try {
                        this.k.clearSslPreferences();
                    } catch (Exception unused9) {
                    }
                    try {
                        this.k.removeAllViews();
                    } catch (Exception unused10) {
                    }
                    try {
                        this.k.destroy();
                    } catch (Exception unused11) {
                    } catch (Throwable th) {
                        this.k = null;
                        throw th;
                    }
                    this.k = null;
                }
                synchronized (this.a) {
                    try {
                        this.b = i.DESTROYED;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.n.set(true);
            } catch (Exception e2) {
                a.a.d(q0, E + e2.getMessage(), new Throwable[0]);
                f0.b(e2);
                this.k = null;
                synchronized (this.a) {
                    try {
                        this.b = i.DESTROYED;
                        this.n.set(true);
                        if (w > 3710) {
                            return;
                        }
                        do {
                            i2 = w;
                            i3 = i2 + 169;
                            if (i3 == 69) {
                                w = ((i2 * 55) % 48) ^ 4274;
                                return;
                            } else if (i3 == 262) {
                                w = (i2 ^ 5378) % 122;
                                break;
                            }
                        } while (i3 != 337);
                        while (true) {
                            w = (w + i2) % 56;
                            if ((v ^ 5229) != 0) {
                                while (true) {
                                    int i5 = v;
                                    int i6 = i5 + 247;
                                    if (i6 != 61) {
                                        if (i6 == 218) {
                                            i4 = ((i5 ^ 2831) >> 95) % 85;
                                            break;
                                        } else if (i6 == 275) {
                                            v = i5 * 1833;
                                        }
                                    }
                                    i4 = (v ^ 4614) * 115;
                                    break;
                                }
                                v = i4;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        } catch (Throwable th4) {
            synchronized (this.a) {
                try {
                    this.b = i.DESTROYED;
                    this.n.set(true);
                    throw th4;
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            if (this.t.compareAndSet(false, true)) {
                boolean z2 = !d() || this.o.get() || this.q.get();
                boolean z3 = !a() || this.p.get() || this.r.get();
                if (!z2 || !z3) {
                    if (!this.o.get() && d()) {
                        this.q.compareAndSet(false, true);
                        C(d.a.TIMEOUT, d.b.BMP, null);
                    }
                    if (!this.p.get() && a()) {
                        this.r.compareAndSet(false, true);
                        C(d.a.TIMEOUT, d.b.CPR, null);
                    }
                }
                h();
                w();
            }
        } catch (Exception e2) {
            a.a.d(q0, W + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
        }
    }

    private void h() {
        try {
            Runnable runnable = this.u;
            if (runnable != null) {
                this.j.removeCallbacks(runnable);
                this.u = null;
            }
        } catch (Exception e2) {
            a.a.d(q0, s0 + e2.getMessage(), new Throwable[0]);
        }
    }

    private void i(Throwable th) {
        try {
            String str = q0;
            StringBuilder sb = new StringBuilder();
            sb.append(t0);
            sb.append(th != null ? th.getMessage() : Y);
            a.a.d(str, sb.toString(), new Throwable[0]);
            if (d() && this.q.compareAndSet(false, true) && !this.o.get()) {
                C(d.a.ERROR, d.b.BMP, th);
            }
            if (a() && this.r.compareAndSet(false, true) && !this.p.get()) {
                C(d.a.ERROR, d.b.CPR, th);
            }
            h();
            w();
        } catch (Exception e2) {
            a.a.d(q0, N + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
            h();
            w();
        }
    }

    private void j() throws Exception {
        try {
            f fVar = null;
            this.k.setWebChromeClient(new e(this, fVar));
            this.k.setWebViewClient(new j(this, fVar));
        } catch (Exception e2) {
            a.a.d(q0, S + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        Throwable runtimeException;
        try {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                a.a.d(q0, r0, new Throwable[0]);
                runtimeException = new IllegalStateException(i0);
            } else {
                if (z()) {
                    return;
                }
                WebView webViewF = F();
                this.k = webViewF;
                if (webViewF != null) {
                    try {
                        webViewF.setWillNotDraw(true);
                    } catch (Throwable unused) {
                    }
                    E();
                    j();
                    this.k.loadDataWithBaseURL(this.d, Q, j0, M, null);
                    return;
                }
                runtimeException = new RuntimeException(B);
            }
            i(runtimeException);
        } catch (Exception e2) {
            a.a.d(q0, z0 + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
            i(e2);
        }
    }

    private String x() {
        try {
            if (this.e == null || this.f == null) {
                return null;
            }
            Uri.Builder builderBuildUpon = Uri.parse(this.d + this.e).buildUpon();
            builderBuildUpon.appendQueryParameter(Z, R);
            builderBuildUpon.appendQueryParameter(b0, this.f);
            x0 x0Var = this.m;
            if (x0Var != null) {
                try {
                    builderBuildUpon.appendQueryParameter(o0, x0Var.androidId());
                } catch (Throwable unused) {
                }
            }
            builderBuildUpon.appendQueryParameter(g0, e0);
            return builderBuildUpon.toString();
        } catch (Exception e2) {
            a.a.d(q0, V + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
            return null;
        }
    }

    private void y() {
        try {
            c cVar = new c(this);
            this.u = cVar;
            this.j.postDelayed(cVar, 20000L);
        } catch (Exception e2) {
            a.a.d(q0, K + e2.getMessage(), new Throwable[0]);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void D() {
        synchronized (this.a) {
            try {
                if (this.b != i.INIT) {
                    a.a.h(q0, ((String) A0) + this.b, new Throwable[0]);
                    return;
                }
                this.b = i.RUNNING;
                try {
                    if (!this.n.get() && H()) {
                        y();
                        g gVar = new g();
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            gVar.run();
                        } else {
                            this.j.post(gVar);
                        }
                    }
                } catch (Exception e2) {
                    a.a.d(q0, H + e2.getMessage(), new Throwable[0]);
                    f0.b(e2);
                    i(e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void w() {
        try {
            if (this.n.compareAndSet(false, true)) {
                h();
                synchronized (this.a) {
                    try {
                        if (this.b == i.RUNNING) {
                            this.b = i.FINISHED;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                b bVar = new b();
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    bVar.run();
                } else {
                    this.j.post(bVar);
                }
            }
        } catch (Exception e2) {
            a.a.d(q0, D0 + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
        }
    }

    public boolean z() {
        return this.n.get();
    }
}
