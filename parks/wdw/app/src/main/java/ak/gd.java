package ak;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nWebViewTrackingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewTrackingManager.kt\ncom/contentsquare/android/internal/features/webviewbridge/WebViewTrackingManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,213:1\n1#2:214\n1#2:216\n1#2:218\n1#2:220\n1#2:222\n563#3:215\n563#3:217\n563#3:219\n215#3,2:223\n2634#4:221\n*S KotlinDebug\n*F\n+ 1 WebViewTrackingManager.kt\ncom/contentsquare/android/internal/features/webviewbridge/WebViewTrackingManager\n*L\n139#1:216\n146#1:218\n155#1:220\n172#1:222\n139#1:215\n146#1:217\n155#1:219\n200#1:223,2\n172#1:221\n*E\n"})
public final class gd {

    @Nullable
    public static m0 e;
    public static boolean f;

    @NotNull
    public static final Handler i;

    @NotNull
    public static final gd a = new gd();

    @NotNull
    public static final Lazy b = LazyKt.lazy(e.l);

    @NotNull
    public static final z7 c = new z7(new l1(xc.f));

    @NotNull
    public static final Lazy d = LazyKt.lazy(f.l);

    @NotNull
    public static final WeakHashMap<WebView, c8> g = new WeakHashMap<>();

    @NotNull
    public static final Handler h = new Handler(Looper.getMainLooper());

    @NotNull
    public static final Lazy j = LazyKt.lazy(d.l);

    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<com.contentsquare.android.internal.features.webviewbridge.assets.a> {
        public a(gd gdVar) {
            super(0, gdVar, gd.class, "buildWebViewAssetProcessor", "buildWebViewAssetProcessor()Lcom/contentsquare/android/internal/features/webviewbridge/assets/WebViewAssetsProcessor;", 0);
        }

        public final Object invoke() {
            m0 m0VarN;
            m0 m0VarN2;
            ((gd) ((CallableReference) this).receiver).getClass();
            m0 m0Var = gd.e;
            if (m0Var == null) {
                wj.b bVarI = wj.b.i();
                if (bVarI != null && (m0VarN2 = bVarI.n()) != null) {
                    gd.e = m0VarN2;
                }
                m0Var = gd.e;
            }
            if (m0Var != null) {
                wj.b bVarI2 = wj.b.i();
                if ((bVarI2 != null ? bVarI2.r() : null) != null) {
                    wj.b bVarI3 = wj.b.i();
                    v2 v2VarR = bVarI3 != null ? bVarI3.r() : null;
                    Intrinsics.checkNotNull(v2VarR);
                    m0 m0Var2 = gd.e;
                    if (m0Var2 == null) {
                        wj.b bVarI4 = wj.b.i();
                        if (bVarI4 != null && (m0VarN = bVarI4.n()) != null) {
                            gd.e = m0VarN;
                        }
                        m0Var2 = gd.e;
                    }
                    Intrinsics.checkNotNull(m0Var2);
                    return new com.contentsquare.android.internal.features.webviewbridge.assets.a(v2VarR, m0Var2, (m9) gd.j.getValue());
                }
            }
            return null;
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<d6> {
        public b(gd gdVar) {
            super(0, gdVar, gd.class, "getCurrentTransformerMode", "getCurrentTransformerMode()Lcom/contentsquare/android/internal/features/webviewbridge/WebViewAssetTransformerMode;", 0);
        }

        public final Object invoke() {
            ((gd) ((CallableReference) this).receiver).getClass();
            return gd.f ? d6.ONLY_LOCAL_ASSETS : d6.NONE;
        }
    }

    public static final class c extends Lambda implements Function0<dj.d> {
        public static final c l = new c();

        public c() {
            super(0);
        }

        public final Object invoke() {
            pi.a aVarA = pi.a.INSTANCE.a();
            if (aVarA != null) {
                return aVarA.getPreferencesStore();
            }
            return null;
        }
    }

    public static final class d extends Lambda implements Function0<m9> {
        public static final d l = new d();

        public d() {
            super(0);
        }

        public final Object invoke() {
            return new m9(new x9(), new z8());
        }
    }

    public static final class e extends Lambda implements Function0<cj.c> {
        public static final e l = new e();

        public e() {
            super(0);
        }

        public final Object invoke() {
            return new cj.c("WebViewInjectionManager");
        }
    }

    public static final class f extends Lambda implements Function0<v9> {
        public static final f l = new f();

        public f() {
            super(0);
        }

        public final Object invoke() {
            return new v9();
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("WebViewTrackingManager");
        handlerThread.start();
        i = new Handler(handlerThread.getLooper());
    }

    public static void a() {
        WeakHashMap<WebView, c8> weakHashMap = g;
        if (weakHashMap.isEmpty()) {
            return;
        }
        final d6 d6Var = f ? d6.ONLY_LOCAL_ASSETS : d6.NONE;
        if (!Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            h.post(new Runnable() { // from class: ak.fd
                @Override // java.lang.Runnable
                public final void run() {
                    gd.b(d6Var);
                }
            });
            return;
        }
        Iterator<Map.Entry<WebView, c8>> it = weakHashMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().g.b(d6Var);
        }
    }

    public static final void b(d6 d6Var) {
        Intrinsics.checkNotNullParameter(d6Var, "$transformerMode");
        a.getClass();
        Iterator<Map.Entry<WebView, c8>> it = g.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().g.b(d6Var);
        }
    }

    @JvmStatic
    public static final void c(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (webView.getSettings().getJavaScriptEnabled()) {
            webView.removeJavascriptInterface("CSJavascriptBridge");
            g.remove(webView);
        }
    }

    @JvmStatic
    @JvmOverloads
    @SuppressLint({"WebViewApiAvailability"})
    public static final void d(@NotNull WebView webView, @NotNull x8 x8Var) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(x8Var, "webViewIdProvider");
        if (!webView.getSettings().getJavaScriptEnabled()) {
            a.getClass();
            ((cj.c) b.getValue()).j("Can't attach webview, JavaScript is not enabled on this webView.");
            return;
        }
        long jA = x8Var.a(webView);
        z7 z7Var = c;
        gd gdVar = a;
        a aVar = new a(gdVar);
        b bVar = new b(gdVar);
        gdVar.getClass();
        v9 v9Var = (v9) d.getValue();
        boolean z = f;
        v9Var.getClass();
        Intrinsics.checkNotNullParameter(webView, "webView");
        k9 k9Var = new k9(webView, z);
        gj.t tVar = new gj.t();
        c8 c8Var = new c8(webView, jA, z7Var, aVar, bVar, c.l, k9Var, h, tVar);
        webView.addJavascriptInterface(c8Var, "CSJavascriptBridge");
        Intrinsics.checkNotNullExpressionValue(webView.getWebViewClient(), "webView.webViewClient");
        WebViewClient webViewClient = webView.getWebViewClient();
        Intrinsics.checkNotNullExpressionValue(webViewClient, "webView.webViewClient");
        ci.g gVar = null;
        webView.setWebViewClient(new ci.c(webViewClient, gVar, 2, gVar));
        ci.b.a.d(webView, c8Var, "CSJavascriptBridge", i);
        g.put(webView, c8Var);
        ((cj.c) b.getValue()).j("Js interface added to the webView");
    }
}
