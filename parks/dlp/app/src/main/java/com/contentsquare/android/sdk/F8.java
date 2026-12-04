package com.contentsquare.android.sdk;

import ch.qos.logback.core.joran.action.Action;
import com.amazonaws.services.s3.internal.Constants;
import com.contentsquare.android.core.communication.ScreenViewTracker;
import com.contentsquare.android.core.communication.error.analysis.NetworkEvent;
import com.contentsquare.android.core.communication.error.analysis.NetworkEventBuilder;
import com.contentsquare.android.core.utils.ExtensionsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@SourceDebugExtension({"SMAP\nWebViewEventBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewEventBuilder.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/webview/WebViewEventBuilder\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n32#2:181\n33#2:183\n1#3:182\n*S KotlinDebug\n*F\n+ 1 WebViewEventBuilder.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/webview/WebViewEventBuilder\n*L\n85#1:181\n85#1:183\n*E\n"})
public final class F8 {
    @NotNull
    public static T0.a a(@NotNull E1 e1, @NotNull JSONObject jSONObject, @NotNull ScreenViewTracker screenViewTracker) {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(e1, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(jSONObject, "dataJsonObject");
        Intrinsics.checkNotNullParameter(screenViewTracker, "screenViewTracker");
        T0.a aVar = (T0.a) E1.a(e1, 25);
        Long longOrNull = ExtensionsKt.getLongOrNull(jSONObject, "date");
        long jLongValue = longOrNull != null ? longOrNull.longValue() : System.currentTimeMillis();
        aVar.i = jLongValue;
        aVar.m = Long.valueOf(jLongValue - screenViewTracker.getCurrentScreenTimestamp());
        aVar.k = ExtensionsKt.getStringOrNull(jSONObject, "message");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attributes");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(next, Action.KEY_ATTRIBUTE);
                String stringOrNull = ExtensionsKt.getStringOrNull(jSONObjectOptJSONObject, next);
                if (stringOrNull != null) {
                    linkedHashMap.put(next, stringOrNull);
                }
            }
        }
        Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
        aVar.n = linkedHashMap;
        aVar.l = "webview";
        return aVar;
    }

    @NotNull
    public static A2.a b(@NotNull E1 e1, @NotNull JSONObject jSONObject, @NotNull ScreenViewTracker screenViewTracker) {
        Intrinsics.checkNotNullParameter(e1, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(jSONObject, "dataJsonObject");
        Intrinsics.checkNotNullParameter(screenViewTracker, "screenViewTracker");
        A2.a aVar = (A2.a) E1.a(e1, 26);
        Long longOrNull = ExtensionsKt.getLongOrNull(jSONObject, "date");
        long jLongValue = longOrNull != null ? longOrNull.longValue() : System.currentTimeMillis();
        aVar.i = jLongValue;
        aVar.q = Long.valueOf(jLongValue - screenViewTracker.getCurrentScreenTimestamp());
        aVar.k = ExtensionsKt.getStringOrNull(jSONObject, "message");
        aVar.l = ExtensionsKt.getStringOrNull(jSONObject, "filename");
        aVar.m = ExtensionsKt.getStringOrNull(jSONObject, "pageUrl");
        aVar.n = ExtensionsKt.getIntOrNull(jSONObject, "lineno");
        aVar.o = ExtensionsKt.getIntOrNull(jSONObject, "colno");
        aVar.p = "webview";
        return aVar;
    }

    @Nullable
    public static NetworkEvent a(@NotNull JSONObject jSONObject) throws JSONException {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        NetworkEventBuilder networkEventBuilderBuilder = NetworkEventBuilder.INSTANCE.builder();
        if (jSONObject.has(Constants.URL_ENCODING)) {
            String strOptString = jSONObject.optString("queryParameters");
            String string = jSONObject.getString(Constants.URL_ENCODING);
            Intrinsics.checkNotNullExpressionValue(strOptString, "queryParams");
            if (strOptString.length() > 0) {
                string = string + '?' + strOptString;
            }
            networkEventBuilderBuilder.setUrl(string);
        }
        networkEventBuilderBuilder.setHttpMethod(ExtensionsKt.getStringOrNull(jSONObject, "method"));
        networkEventBuilderBuilder.setRequestStartTimeMillis(jSONObject.optLong("requestTime", 0L));
        networkEventBuilderBuilder.setTimeToResponseCompletedMillis(jSONObject.optLong("responseTime", 0L));
        networkEventBuilderBuilder.setHttpResponseCode(jSONObject.optInt("statusCode", 0));
        String stringOrNull = ExtensionsKt.getStringOrNull(jSONObject, "requestBody");
        if (stringOrNull != null) {
            byte[] bytes = stringOrNull.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            networkEventBuilderBuilder.setRequestBody(bytes);
        }
        String stringOrNull2 = ExtensionsKt.getStringOrNull(jSONObject, "responseBody");
        if (stringOrNull2 != null) {
            byte[] bytes2 = stringOrNull2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            networkEventBuilderBuilder.setResponseBody(bytes2);
        }
        JSONObject jSONObjectOrNull = ExtensionsKt.getJSONObjectOrNull(jSONObject, "standardResponseHeaders");
        LinkedHashMap linkedHashMap2 = null;
        if (jSONObjectOrNull != null) {
            linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObjectOrNull.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(next, Action.KEY_ATTRIBUTE);
                String stringOrNull3 = ExtensionsKt.getStringOrNull(jSONObjectOrNull, next);
                if (stringOrNull3 != null) {
                    linkedHashMap.put(next, stringOrNull3);
                }
            }
        } else {
            linkedHashMap = null;
        }
        networkEventBuilderBuilder.setStandardResponseHeaders(linkedHashMap);
        JSONObject jSONObjectOrNull2 = ExtensionsKt.getJSONObjectOrNull(jSONObject, "standardRequestHeaders");
        if (jSONObjectOrNull2 != null) {
            linkedHashMap2 = new LinkedHashMap();
            Iterator<String> itKeys2 = jSONObjectOrNull2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys()");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                Intrinsics.checkNotNullExpressionValue(next2, Action.KEY_ATTRIBUTE);
                String stringOrNull4 = ExtensionsKt.getStringOrNull(jSONObjectOrNull2, next2);
                if (stringOrNull4 != null) {
                    linkedHashMap2.put(next2, stringOrNull4);
                }
            }
        }
        networkEventBuilderBuilder.setStandardRequestHeaders(linkedHashMap2);
        networkEventBuilderBuilder.setCustomRequestHeaders(ExtensionsKt.getStringOrNull(jSONObject, "customRequestHeaders"));
        networkEventBuilderBuilder.setCustomResponseHeaders(ExtensionsKt.getStringOrNull(jSONObject, "customResponseHeaders"));
        networkEventBuilderBuilder.setSource("webview");
        return networkEventBuilderBuilder.build();
    }
}
