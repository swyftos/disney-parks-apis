package yj;

import android.app.Activity;
import android.os.Handler;
import android.webkit.WebView;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class i5 {
    public static final Map<Integer, String> l = MapsKt.mapOf(new Pair[]{TuplesKt.to(25, "Custom error"), TuplesKt.to(26, "Javascript error"), TuplesKt.to(21, "API error")});
    public final Handler a;
    public final db b;
    public final uj c;
    public final rc d;
    public final q7 e;
    public final j4 f;
    public final oi.a g;
    public final aj.c h;
    public final WeakReference<Activity> i;
    public final WeakReference<WebView> j;
    public boolean k;

    public i5(Activity activity, Handler handler, WebView webView, db dbVar, uj ujVar, rc rcVar, q7 q7Var, j4 j4Var, oi.a aVar) {
        aj.c cVar = new aj.c("WebViewAnalyticsEventProcessor");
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

    public static final void e(i5 i5Var, WebView webView) {
        Intrinsics.checkNotNullParameter(i5Var, "this$0");
        i5Var.h.k("WebView Tracking Tag is detected on page: " + webView.getUrl());
    }

    public static final void f(i5 i5Var, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(i5Var, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$dataJsonObject");
        Activity activity = i5Var.i.get();
        i5Var.h.l("WebView PAGE_VIEW triggered");
        try {
            String string = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_URL);
            db dbVar = i5Var.b;
            Intrinsics.checkNotNullExpressionValue(string, MapBundleKey.MapObjKey.OBJ_URL);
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
        this.a.post(new Runnable() { // from class: yj.g5
            @Override // java.lang.Runnable
            public final void run() {
                i5.e(this.a, webView);
            }
        });
    }

    public final void b(int i) {
        String str = l.get(Integer.valueOf(i));
        this.h.j("Limit of 20 " + str + "s per screenview has been reached for the current screenview. " + str + " collection is paused until next screenview");
    }

    public final void c(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str3, MapBundleKey.MapObjKey.OBJ_LEVEL);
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

    /* JADX WARN: Code duplicated, block: B:28:0x00c5 A[Catch: JSONException -> 0x0049, TryCatch #0 {JSONException -> 0x0049, blocks: (B:3:0x0007, B:7:0x003d, B:28:0x00c5, B:30:0x00d6, B:32:0x00ea, B:33:0x00ee, B:12:0x0050, B:14:0x0068, B:17:0x007a, B:19:0x0092, B:22:0x00a4, B:24:0x00b2, B:35:0x00f7), top: B:39:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d6 A[Catch: JSONException -> 0x0049, TryCatch #0 {JSONException -> 0x0049, blocks: (B:3:0x0007, B:7:0x003d, B:28:0x00c5, B:30:0x00d6, B:32:0x00ea, B:33:0x00ee, B:12:0x0050, B:14:0x0068, B:17:0x007a, B:19:0x0092, B:22:0x00a4, B:24:0x00b2, B:35:0x00f7), top: B:39:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ea A[Catch: JSONException -> 0x0049, TryCatch #0 {JSONException -> 0x0049, blocks: (B:3:0x0007, B:7:0x003d, B:28:0x00c5, B:30:0x00d6, B:32:0x00ea, B:33:0x00ee, B:12:0x0050, B:14:0x0068, B:17:0x007a, B:19:0x0092, B:22:0x00a4, B:24:0x00b2, B:35:0x00f7), top: B:39:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    public final void d(JSONObject jSONObject) {
        boolean zH;
        j4 j4Var;
        Intrinsics.checkNotNullParameter(jSONObject, BodyData.TYPE_JSON);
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
                    Intrinsics.checkNotNullParameter(jSONObject2, BodyData.TYPE_JSON);
                    zH = xi.c.a(ni.a.INSTANCE.a(), "webview_javascript_errors");
                    if (zH) {
                        this.d.b(n7.c(this.e, jSONObject2, this.g));
                    }
                } else if (i == 25) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject("data");
                    Intrinsics.checkNotNullExpressionValue(jSONObject3, "dataObject");
                    Intrinsics.checkNotNullParameter(jSONObject3, BodyData.TYPE_JSON);
                    zH = xi.c.a(ni.a.INSTANCE.a(), "webview_custom_errors");
                    if (zH) {
                        this.d.b(n7.b(this.e, jSONObject3, this.g));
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

    public final boolean h(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, BodyData.TYPE_JSON);
        boolean zA = xi.c.a(ni.a.INSTANCE.a(), "webview_api_errors");
        if (zA) {
            q7 q7Var = this.e;
            Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
            Intrinsics.checkNotNullParameter(jSONObject, "dataJsonObject");
            a4.a aVar = (a4.a) q7.b(q7Var, 21);
            aVar.k = ej.g.g(jSONObject, MapBundleKey.MapObjKey.OBJ_URL);
            Integer numD = ej.g.d(jSONObject, "statusCode");
            aVar.o = numD != null ? numD.intValue() : 0;
            Long lF = ej.g.f(jSONObject, "responseTime");
            aVar.n = lF != null ? lF.longValue() : 0L;
            Long lF2 = ej.g.f(jSONObject, "requestTime");
            aVar.m = lF2 != null ? lF2.longValue() : 0L;
            aVar.l = ej.g.g(jSONObject, "method");
            aVar.p = "webview";
            this.d.b(aVar);
        }
        return zA;
    }

    public final void i(final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "dataJsonObject");
        this.a.post(new Runnable() { // from class: yj.h5
            @Override // java.lang.Runnable
            public final void run() {
                i5.f(this.a, jSONObject);
            }
        });
    }
}
