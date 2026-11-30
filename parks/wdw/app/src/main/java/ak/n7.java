package ak;

import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nWebViewEventBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewEventBuilder.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/webview/WebViewEventBuilder\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n32#2:181\n33#2:183\n1#3:182\n*S KotlinDebug\n*F\n+ 1 WebViewEventBuilder.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/webview/WebViewEventBuilder\n*L\n85#1:181\n85#1:183\n*E\n"})
public final class n7 {
    @NotNull
    public static hb.a a(@NotNull q7 q7Var, @NotNull JSONObject jSONObject, @NotNull qi.a aVar) {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(jSONObject, "dataJsonObject");
        Intrinsics.checkNotNullParameter(aVar, "screenViewTracker");
        hb.a aVar2 = (hb.a) q7.b(q7Var, 25);
        Long lF = gj.g.f(jSONObject, "date");
        aVar2.r(lF != null ? lF.longValue() : System.currentTimeMillis());
        aVar2.m = Long.valueOf(aVar2.getTimestamp() - aVar.b());
        aVar2.k = gj.g.g(jSONObject, "message");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attributes");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(next, "key");
                String strG = gj.g.g(jSONObjectOptJSONObject, next);
                if (strG != null) {
                    linkedHashMap.put(next, strG);
                }
            }
        }
        Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
        aVar2.n = linkedHashMap;
        aVar2.l = "webview";
        return aVar2;
    }

    @Nullable
    public static wi.b b(@NotNull JSONObject jSONObject) throws JSONException {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        wi.c cVarA = wi.c.INSTANCE.a();
        if (jSONObject.has("url")) {
            String strOptString = jSONObject.optString("queryParameters");
            String string = jSONObject.getString("url");
            Intrinsics.checkNotNullExpressionValue(strOptString, "queryParams");
            if (strOptString.length() > 0) {
                string = string + '?' + strOptString;
            }
            cVarA.m(string);
        }
        cVarA.d(gj.g.g(jSONObject, "method"));
        cVarA.g(jSONObject.optLong("requestTime", 0L));
        cVarA.l(jSONObject.optLong("responseTime", 0L));
        cVarA.e(jSONObject.optInt("statusCode", 0));
        String strG = gj.g.g(jSONObject, "requestBody");
        if (strG != null) {
            byte[] bytes = strG.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            cVarA.f(bytes);
        }
        String strG2 = gj.g.g(jSONObject, "responseBody");
        if (strG2 != null) {
            byte[] bytes2 = strG2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            cVarA.h(bytes2);
        }
        JSONObject jSONObjectE = gj.g.e(jSONObject, "standardResponseHeaders");
        LinkedHashMap linkedHashMap2 = null;
        if (jSONObjectE != null) {
            linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObjectE.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(next, "key");
                String strG3 = gj.g.g(jSONObjectE, next);
                if (strG3 != null) {
                    linkedHashMap.put(next, strG3);
                }
            }
        } else {
            linkedHashMap = null;
        }
        cVarA.k(linkedHashMap);
        JSONObject jSONObjectE2 = gj.g.e(jSONObject, "standardRequestHeaders");
        if (jSONObjectE2 != null) {
            linkedHashMap2 = new LinkedHashMap();
            Iterator<String> itKeys2 = jSONObjectE2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys()");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "key");
                String strG4 = gj.g.g(jSONObjectE2, next2);
                if (strG4 != null) {
                    linkedHashMap2.put(next2, strG4);
                }
            }
        }
        cVarA.j(linkedHashMap2);
        cVarA.b(gj.g.g(jSONObject, "customRequestHeaders"));
        cVarA.c(gj.g.g(jSONObject, "customResponseHeaders"));
        cVarA.i("webview");
        return cVarA.a();
    }

    @NotNull
    public static h6.a c(@NotNull q7 q7Var, @NotNull JSONObject jSONObject, @NotNull qi.a aVar) {
        Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(jSONObject, "dataJsonObject");
        Intrinsics.checkNotNullParameter(aVar, "screenViewTracker");
        h6.a aVar2 = (h6.a) q7.b(q7Var, 26);
        Long lF = gj.g.f(jSONObject, "date");
        aVar2.r(lF != null ? lF.longValue() : System.currentTimeMillis());
        aVar2.q = Long.valueOf(aVar2.getTimestamp() - aVar.b());
        aVar2.k = gj.g.g(jSONObject, "message");
        aVar2.l = gj.g.g(jSONObject, "filename");
        aVar2.m = gj.g.g(jSONObject, "pageUrl");
        aVar2.n = gj.g.d(jSONObject, "lineno");
        aVar2.o = gj.g.d(jSONObject, "colno");
        aVar2.p = "webview";
        return aVar2;
    }
}
