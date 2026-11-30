package ak;

import android.app.Activity;
import android.os.Handler;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class i5 {

    @NotNull
    public static final Map<Integer, String> l = MapsKt.mapOf(new Pair[]{TuplesKt.to(25, "Custom error"), TuplesKt.to(26, "Javascript error"), TuplesKt.to(21, "API error")});

    @NotNull
    public final Handler a;

    @NotNull
    public final db b;

    @NotNull
    public final uj c;

    @NotNull
    public final rc d;

    @NotNull
    public final q7 e;

    @NotNull
    public final j4 f;

    @NotNull
    public final qi.a g;

    @NotNull
    public final cj.c h;

    @NotNull
    public final WeakReference<Activity> i;

    @NotNull
    public final WeakReference<WebView> j;
    public boolean k;

    public i5(Activity activity, Handler handler, WebView webView, db dbVar, uj ujVar, rc rcVar, q7 q7Var, j4 j4Var, qi.a aVar) {
        cj.c cVar = new cj.c("WebViewAnalyticsEventProcessor");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(dbVar, "screenChangedCallback");
        Intrinsics.checkNotNullParameter(ujVar, "gestureProcessor");
        Intrinsics.checkNotNullParameter(rcVar, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(j4Var, "eventLimiter");
        Intrinsics.checkNotNullParameter(aVar, "screenViewTracker");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.a = handler;
        this.b = dbVar;
        this.c = ujVar;
        this.d = rcVar;
        this.e = q7Var;
        this.f = j4Var;
        this.g = aVar;
        this.h = cVar;
        this.i = new WeakReference<>(activity);
        this.j = new WeakReference<>(webView);
        this.k = true;
    }

    public static final void c(i5 i5Var, WebView webView) {
        Intrinsics.checkNotNullParameter(i5Var, "this$0");
        i5Var.h.k("WebView Tracking Tag is detected on page: " + webView.getUrl());
    }

    public static final void d(i5 i5Var, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(i5Var, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$dataJsonObject");
        Activity activity = i5Var.i.get();
        i5Var.h.l("WebView PAGE_VIEW triggered");
        try {
            String string = jSONObject.getString("url");
            db dbVar = i5Var.b;
            Intrinsics.checkNotNullExpressionValue(string, "url");
            dbVar.b(activity, string);
        } catch (JSONException e) {
            wd.a(i5Var.h, "Error while parsing json object", e);
        }
    }

    public final void a() {
        final WebView webView = this.j.get();
        if (!this.k || webView == null) {
            return;
        }
        this.k = false;
        this.a.post(new Runnable() { // from class: ak.g5
            @Override // java.lang.Runnable
            public final void run() {
                i5.c(this.a, webView);
            }
        });
    }

    public final void b(int i) {
        String str = l.get(Integer.valueOf(i));
        this.h.j("Limit of 20 " + str + "s per screenview has been reached for the current screenview. " + str + " collection is paused until next screenview");
    }

    public final void e(@Nullable String str, @Nullable String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str3, "level");
        try {
            String upperCase = str3.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            int iA = g4.a(upperCase);
            if (iA != 3 && iA != 4) {
                return;
            }
            this.h.j("[WebView JS log] (" + str2 + ") " + str);
        } catch (IllegalArgumentException e) {
            wd.a(this.h, "Error while parsing the log level", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c9 A[Catch: JSONException -> 0x004b, TryCatch #0 {JSONException -> 0x004b, blocks: (B:3:0x0008, B:7:0x003f, B:28:0x00c9, B:30:0x00da, B:32:0x00ee, B:33:0x00f2, B:12:0x0052, B:14:0x006b, B:17:0x007d, B:19:0x0096, B:22:0x00a8, B:24:0x00b6, B:35:0x00fb), top: B:39:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00da A[Catch: JSONException -> 0x004b, TryCatch #0 {JSONException -> 0x004b, blocks: (B:3:0x0008, B:7:0x003f, B:28:0x00c9, B:30:0x00da, B:32:0x00ee, B:33:0x00f2, B:12:0x0052, B:14:0x006b, B:17:0x007d, B:19:0x0096, B:22:0x00a8, B:24:0x00b6, B:35:0x00fb), top: B:39:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ee A[Catch: JSONException -> 0x004b, TryCatch #0 {JSONException -> 0x004b, blocks: (B:3:0x0008, B:7:0x003f, B:28:0x00c9, B:30:0x00da, B:32:0x00ee, B:33:0x00f2, B:12:0x0052, B:14:0x006b, B:17:0x007d, B:19:0x0096, B:22:0x00a8, B:24:0x00b6, B:35:0x00fb), top: B:39:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    public final void f(@NotNull JSONObject jSONObject) {
        boolean zH;
        j4 j4Var;
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        try {
            int i = jSONObject.getInt("type");
            this.h.l("type: " + i);
            a();
            WebView webView = this.j.get();
            g(i);
            if (this.f.a(i)) {
                b(i);
                return;
            }
            if (i != 4) {
                if (i == 26) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "dataObject");
                    Intrinsics.checkNotNullParameter(jSONObject2, "json");
                    zH = zi.c.a(pi.a.INSTANCE.a(), "webview_javascript_errors");
                    if (zH) {
                        this.d.a(n7.c(this.e, jSONObject2, this.g));
                    }
                } else if (i == 25) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject("data");
                    Intrinsics.checkNotNullExpressionValue(jSONObject3, "dataObject");
                    Intrinsics.checkNotNullParameter(jSONObject3, "json");
                    zH = zi.c.a(pi.a.INSTANCE.a(), "webview_custom_errors");
                    if (zH) {
                        this.d.a(n7.a(this.e, jSONObject3, this.g));
                    }
                } else if (i == 21) {
                    JSONObject jSONObject4 = jSONObject.getJSONObject("data");
                    Intrinsics.checkNotNullExpressionValue(jSONObject4, "dataObject");
                    zH = h(jSONObject4);
                } else if (webView != null) {
                    this.c.d(th.a.a(jSONObject, new i0(webView)));
                } else {
                    zH = false;
                }
                if (zH) {
                    j4Var = this.f;
                    j4Var.getClass();
                    if (j4.c.contains(Integer.valueOf(i))) {
                        LinkedHashMap linkedHashMap = j4Var.b;
                        Integer numValueOf = Integer.valueOf(i);
                        Integer num = (Integer) j4Var.b.get(Integer.valueOf(i));
                        linkedHashMap.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    }
                }
            }
            JSONObject jSONObject5 = jSONObject.getJSONObject("data");
            Intrinsics.checkNotNullExpressionValue(jSONObject5, "dataObject");
            i(jSONObject5);
            zH = true;
            if (zH) {
                j4Var = this.f;
                j4Var.getClass();
                if (j4.c.contains(Integer.valueOf(i))) {
                    LinkedHashMap linkedHashMap2 = j4Var.b;
                    Integer numValueOf2 = Integer.valueOf(i);
                    Integer num2 = (Integer) j4Var.b.get(Integer.valueOf(i));
                    linkedHashMap2.put(numValueOf2, Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
                }
            }
        } catch (JSONException e) {
            wd.a(this.h, "Error while parsing json", e);
        }
    }

    public final void g(int i) {
        if (this.g.d()) {
            String str = l.get(Integer.valueOf(i));
            this.h.j("No screenview detected. " + str + " is linked to screenviews. Please implement screenview tracking to enable it.");
        }
    }

    public final boolean h(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        boolean zA = zi.c.a(pi.a.INSTANCE.a(), "webview_api_errors");
        if (zA) {
            q7 q7Var = this.e;
            Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
            Intrinsics.checkNotNullParameter(jSONObject, "dataJsonObject");
            a4.a aVar = (a4.a) q7.b(q7Var, 21);
            aVar.k = gj.g.g(jSONObject, "url");
            Integer numD = gj.g.d(jSONObject, "statusCode");
            aVar.o = numD != null ? numD.intValue() : 0;
            Long lF = gj.g.f(jSONObject, "responseTime");
            aVar.n = lF != null ? lF.longValue() : 0L;
            Long lF2 = gj.g.f(jSONObject, "requestTime");
            aVar.m = lF2 != null ? lF2.longValue() : 0L;
            aVar.l = gj.g.g(jSONObject, "method");
            aVar.p = "webview";
            this.d.a(aVar);
        }
        return zA;
    }

    public final void i(@NotNull final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "dataJsonObject");
        this.a.post(new Runnable() { // from class: ak.h5
            @Override // java.lang.Runnable
            public final void run() {
                i5.d(this.a, jSONObject);
            }
        });
    }
}
