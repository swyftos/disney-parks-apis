package yj;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nWebViewEventBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewEventBuilder.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/webview/WebViewEventBuilder\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n32#2:181\n33#2:183\n1#3:182\n*S KotlinDebug\n*F\n+ 1 WebViewEventBuilder.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/webview/WebViewEventBuilder\n*L\n85#1:181\n85#1:183\n*E\n"})
public final class n7 {
    public static ui.b a(JSONObject jSONObject) throws JSONException {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(jSONObject, BodyData.TYPE_JSON);
        ui.c cVarA = ui.c.INSTANCE.a();
        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_URL)) {
            String strOptString = jSONObject.optString("queryParameters");
            String string = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_URL);
            Intrinsics.checkNotNullExpressionValue(strOptString, "queryParams");
            if (strOptString.length() > 0) {
                string = string + '?' + strOptString;
            }
            cVarA.m(string);
        }
        cVarA.d(ej.g.g(jSONObject, "method"));
        cVarA.g(jSONObject.optLong("requestTime", 0L));
        cVarA.l(jSONObject.optLong("responseTime", 0L));
        cVarA.e(jSONObject.optInt("statusCode", 0));
        String strG = ej.g.g(jSONObject, "requestBody");
        if (strG != null) {
            byte[] bytes = strG.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            cVarA.f(bytes);
        }
        String strG2 = ej.g.g(jSONObject, "responseBody");
        if (strG2 != null) {
            byte[] bytes2 = strG2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            cVarA.h(bytes2);
        }
        JSONObject jSONObjectE = ej.g.e(jSONObject, "standardResponseHeaders");
        LinkedHashMap linkedHashMap2 = null;
        if (jSONObjectE != null) {
            linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObjectE.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(next, "key");
                String strG3 = ej.g.g(jSONObjectE, next);
                if (strG3 != null) {
                    linkedHashMap.put(next, strG3);
                }
            }
        } else {
            linkedHashMap = null;
        }
        cVarA.k(linkedHashMap);
        JSONObject jSONObjectE2 = ej.g.e(jSONObject, "standardRequestHeaders");
        if (jSONObjectE2 != null) {
            linkedHashMap2 = new LinkedHashMap();
            Iterator<String> itKeys2 = jSONObjectE2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys()");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "key");
                String strG4 = ej.g.g(jSONObjectE2, next2);
                if (strG4 != null) {
                    linkedHashMap2.put(next2, strG4);
                }
            }
        }
        cVarA.j(linkedHashMap2);
        cVarA.b(ej.g.g(jSONObject, "customRequestHeaders"));
        cVarA.c(ej.g.g(jSONObject, "customResponseHeaders"));
        cVarA.i("webview");
        return cVarA.a();
    }

    public static hb.a b(q7 q7Var, JSONObject jSONObject, oi.a aVar) {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(jSONObject, "dataJsonObject");
        Intrinsics.checkNotNullParameter(aVar, "screenViewTracker");
        hb.a aVar2 = (hb.a) q7.b(q7Var, 25);
        Long lF = ej.g.f(jSONObject, "date");
        aVar2.r(lF != null ? lF.longValue() : System.currentTimeMillis());
        aVar2.m = Long.valueOf(aVar2.getTimestamp() - aVar.b());
        aVar2.k = ej.g.g(jSONObject, "message");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attributes");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(next, "key");
                String strG = ej.g.g(jSONObjectOptJSONObject, next);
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

    public static h6.a c(q7 q7Var, JSONObject jSONObject, oi.a aVar) {
        Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(jSONObject, "dataJsonObject");
        Intrinsics.checkNotNullParameter(aVar, "screenViewTracker");
        h6.a aVar2 = (h6.a) q7.b(q7Var, 26);
        Long lF = ej.g.f(jSONObject, "date");
        aVar2.r(lF != null ? lF.longValue() : System.currentTimeMillis());
        aVar2.q = Long.valueOf(aVar2.getTimestamp() - aVar.b());
        aVar2.k = ej.g.g(jSONObject, "message");
        aVar2.l = ej.g.g(jSONObject, "filename");
        aVar2.m = ej.g.g(jSONObject, "pageUrl");
        aVar2.n = ej.g.d(jSONObject, "lineno");
        aVar2.o = ej.g.d(jSONObject, "colno");
        aVar2.p = "webview";
        return aVar2;
    }
}
