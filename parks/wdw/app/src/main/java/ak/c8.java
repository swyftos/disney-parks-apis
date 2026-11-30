package ak;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.contentsquare.android.internal.features.webviewbridge.assets.WebViewAsset;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
@SourceDebugExtension({"SMAP\nCsJavaScriptInterface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CsJavaScriptInterface.kt\ncom/contentsquare/android/internal/features/webviewbridge/CsJavaScriptInterface\n+ 2 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,344:1\n96#2:345\n*S KotlinDebug\n*F\n+ 1 CsJavaScriptInterface.kt\ncom/contentsquare/android/internal/features/webviewbridge/CsJavaScriptInterface\n*L\n219#1:345\n*E\n"})
public final class c8 {

    @NotNull
    public final WebView a;
    public final long b;

    @NotNull
    public final z7 c;

    @NotNull
    public final gd.a d;

    @NotNull
    public final gd.b e;

    @NotNull
    public final gd.c f;

    @NotNull
    public final k9 g;

    @NotNull
    public final Handler h;

    @NotNull
    public final gj.t i;

    @NotNull
    public final cj.c j;

    @Nullable
    public i5 k;

    @Nullable
    public ra l;

    public static final class a extends Lambda implements Function0<Unit> {
        public a() {
            super(0);
        }

        public final Object invoke() {
            c8.this.j.f("onWebViewTrackingReady => startSR");
            c8.this.g.f();
            return Unit.INSTANCE;
        }
    }

    public c8() {
        throw null;
    }

    public static final void a(c8 c8Var) {
        boolean z;
        Intrinsics.checkNotNullParameter(c8Var, "this$0");
        c8Var.g.b((d6) c8Var.e.invoke());
        c8Var.g.a();
        pg.a aVar = pg.k;
        a aVar2 = c8Var.new a();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(aVar2, "callback");
        if (pg.l != null) {
            pg.n.f("SessionReplay already available and ready");
            aVar2.invoke();
            return;
        }
        ah ahVar = pg.r;
        if (ahVar == null) {
            pg.n.l("SessionReplay configuration not available");
            z = false;
        } else {
            z = !ahVar.b.d("session_recording");
        }
        if (z) {
            pg.n.f("SessionReplay feature is disabled");
        } else {
            pg.n.f("SessionReplay not yet available but feature is enabled, adding callback to queue");
            pg.q.add(aVar2);
        }
    }

    public static boolean b() {
        oe oeVarL;
        wj.b bVarI = wj.b.i();
        return (bVarI == null || (oeVarL = bVarI.l()) == null || !oeVarL.f || oeVarL.g) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0077  */
    /* JADX WARN: Code duplicated, block: B:19:0x007d  */
    @Nullable
    public final i5 c() {
        Activity activity;
        Activity activity2;
        wj.b bVarI;
        wj.c cVarC;
        j4 j4Var;
        qi.a aVarB;
        i5 i5Var = this.k;
        if (i5Var != null) {
            return i5Var;
        }
        z7 z7Var = this.c;
        WebView webView = this.a;
        Object tag = webView.getTag(uh.p.contentsquare_react_native_web_view_activity_tag);
        i5 i5Var2 = null;
        if (!(tag instanceof Activity)) {
            if (this.a.getContext() instanceof Activity) {
                Context context = this.a.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                activity2 = (Activity) context;
            } else {
                activity = null;
            }
            z7Var.getClass();
            Intrinsics.checkNotNullParameter(webView, "webView");
            bVarI = wj.b.i();
            cVarC = wj.c.c();
            if (bVarI != null && cVarC != null) {
                Handler handler = new Handler(Looper.getMainLooper());
                x4 x4Var = cVarC.g().d;
                uj ujVar = (uj) z7Var.b.getValue();
                rc rcVarA = bVarI.a();
                Intrinsics.checkNotNullExpressionValue(rcVarA, "appModule.analyticsPipeline");
                q7 q7VarD = bVarI.d();
                Intrinsics.checkNotNullExpressionValue(q7VarD, "appModule.eventsBuildersFactory");
                j4Var = z7Var.d;
                if (j4Var == null) {
                    aVarB = z7Var.b();
                    if (aVarB != null) {
                        z7Var.d = new j4(aVarB);
                    }
                    j4Var = z7Var.d;
                }
                Intrinsics.checkNotNull(j4Var);
                qi.a aVarB2 = z7Var.b();
                Intrinsics.checkNotNull(aVarB2);
                i5Var2 = new i5(activity, handler, webView, x4Var, ujVar, rcVarA, q7VarD, j4Var, aVarB2);
            }
            this.k = i5Var2;
            return i5Var2;
        }
        activity2 = (Activity) tag;
        activity = activity2;
        z7Var.getClass();
        Intrinsics.checkNotNullParameter(webView, "webView");
        bVarI = wj.b.i();
        cVarC = wj.c.c();
        if (bVarI != null) {
            Handler handler2 = new Handler(Looper.getMainLooper());
            x4 x4Var2 = cVarC.g().d;
            uj ujVar2 = (uj) z7Var.b.getValue();
            rc rcVarA2 = bVarI.a();
            Intrinsics.checkNotNullExpressionValue(rcVarA2, "appModule.analyticsPipeline");
            q7 q7VarD2 = bVarI.d();
            Intrinsics.checkNotNullExpressionValue(q7VarD2, "appModule.eventsBuildersFactory");
            j4Var = z7Var.d;
            if (j4Var == null) {
                aVarB = z7Var.b();
                if (aVarB != null) {
                    z7Var.d = new j4(aVarB);
                }
                j4Var = z7Var.d;
            }
            Intrinsics.checkNotNull(j4Var);
            qi.a aVarB3 = z7Var.b();
            Intrinsics.checkNotNull(aVarB3);
            i5Var2 = new i5(activity, handler2, webView, x4Var2, ujVar2, rcVarA2, q7VarD2, j4Var, aVarB3);
        }
        this.k = i5Var2;
        return i5Var2;
    }

    @JavascriptInterface
    @NotNull
    public final String getAssetTransformerMode() {
        return ((d6) this.e.invoke()).name();
    }

    @JavascriptInterface
    public final int getVersion() {
        return 2;
    }

    @JavascriptInterface
    public final void onWebviewTrackingReady() {
        this.j.f("onWebViewTrackingReady");
        if (b()) {
            this.h.post(new Runnable() { // from class: ak.b8
                @Override // java.lang.Runnable
                public final void run() {
                    c8.a(this.a);
                }
            });
        }
    }

    @JavascriptInterface
    public final void optIn() {
        this.j.f("optIn triggered");
        uh.j.k();
    }

    @JavascriptInterface
    public final void optOut() {
        this.j.f("optOut triggered");
        uh.j.l();
    }

    @JavascriptInterface
    public final void sendAssets(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "jsonAssets");
        dj.d dVar = (dj.d) this.f.invoke();
        boolean zB = dVar != null ? dVar.b(dj.c.IS_OPT_OUT, false) : false;
        dj.d dVar2 = (dj.d) this.f.invoke();
        boolean zB2 = dVar2 != null ? dVar2.b(dj.c.FORGET_ME, false) : false;
        try {
            Json.Default r3 = Json.Default;
            r3.getSerializersModule();
            List<WebViewAsset> list = (List) r3.decodeFromString(new ArrayListSerializer(WebViewAsset.Companion.serializer()), str);
            com.contentsquare.android.internal.features.webviewbridge.assets.a aVar = (com.contentsquare.android.internal.features.webviewbridge.assets.a) this.d.invoke();
            if (aVar != null) {
                aVar.c(list, str2, zB || zB2);
            }
        } catch (SerializationException e) {
            wd.a(this.j, "(sendAssets) Json Error while parsing json assets", e);
        }
    }

    @JavascriptInterface
    public final void sendDynamicVar(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        try {
            long j = Long.parseLong(str2);
            this.j.f("Receiving Dvar, with key = " + str + ", value(int) = " + j);
            uh.j.o(str, j);
        } catch (NumberFormatException unused) {
            this.j.f("Receiving Dvar, with key = " + str + ", value(String) = " + str2);
            uh.j.p(str, str2);
        }
    }

    @JavascriptInterface
    public final void sendEvent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "obj");
        this.j.f("sendEvent triggered: " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            i5 i5VarC = c();
            if (i5VarC != null) {
                i5VarC.f(jSONObject);
            }
        } catch (JSONException e) {
            wd.a(this.j, "(sendEvent) Error while parsing json object", e);
        }
    }

    @JavascriptInterface
    public final void sendLog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "obj");
        this.j.f("sendLog triggered: " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("message");
            String string2 = jSONObject.getString("errorCode");
            String string3 = jSONObject.getString("level");
            i5 i5VarC = c();
            if (i5VarC != null) {
                Intrinsics.checkNotNullExpressionValue(string3, "level");
                i5VarC.e(string, string2, string3);
            }
        } catch (JSONException e) {
            wd.a(this.j, "(sendLog) Error while parsing json object", e);
        }
    }

    @JavascriptInterface
    public final void sendNativeSREvent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "event");
        try {
            this.j.f("sendNativeSREvent triggered: " + str);
            JSONObject jSONObject = new JSONObject(str);
            ra raVarA = this.l;
            if (raVarA == null) {
                raVarA = this.c.a();
                this.l = raVarA;
            }
            if (raVarA != null) {
                raVarA.a(jSONObject);
            }
        } catch (JSONException e) {
            wd.a(this.j, "(sendNativeSREvent) Json Error while parsing event", e);
        }
    }

    @JavascriptInterface
    public final void sendSREvent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "event");
        this.j.f("sendSrEvent triggered: " + str);
        if (zi.c.a(pi.a.INSTANCE.a(), "xpf_cap_timestamp_override")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("date")) {
                    jSONObject.put("date", this.i.a());
                }
                String string = JSONObjectInstrumentation.toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(string, "{\n            val json =…json.toString()\n        }");
                str = string;
            } catch (JSONException e) {
                this.j.f("Failed to parse event JSON for timestamp override: " + e);
            }
        }
        pg.k.getClass();
        pg pgVar = pg.l;
        if (pgVar != null) {
            eb ebVar = new eb(str, this.b);
            Intrinsics.checkNotNullParameter(ebVar, "event");
            pgVar.d.a(ebVar);
        }
    }

    @JavascriptInterface
    public final void sendTransaction(@Nullable String str, float f, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str2, "currency");
        this.j.f("Receiving transaction, with id = " + str + ", value(float) = " + f + ", currency = " + str2);
        ei.f.b bVarA = ei.f.INSTANCE.a(f, str2);
        if (str != null) {
            bVarA.e(str);
        }
        uh.j.m(bVarA.a());
    }

    public c8(WebView webView, long j, z7 z7Var, gd.a aVar, gd.b bVar, gd.c cVar, k9 k9Var, Handler handler, gj.t tVar) {
        cj.c cVar2 = new cj.c("CsJavaScriptInterface");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(z7Var, "webViewEventProcessorsFactory");
        Intrinsics.checkNotNullParameter(aVar, "webViewAssetsProcessor");
        Intrinsics.checkNotNullParameter(bVar, "transformerModeFactory");
        Intrinsics.checkNotNullParameter(cVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(k9Var, "webViewJsExecutor");
        Intrinsics.checkNotNullParameter(handler, "mainThreadHandler");
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(cVar2, "logger");
        this.a = webView;
        this.b = j;
        this.c = z7Var;
        this.d = aVar;
        this.e = bVar;
        this.f = cVar;
        this.g = k9Var;
        this.h = handler;
        this.i = tVar;
        this.j = cVar2;
    }
}
