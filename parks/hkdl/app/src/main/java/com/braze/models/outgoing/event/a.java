package com.braze.models.outgoing.event;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapsdkplatform.comapi.d;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.braze.enums.c;
import com.braze.enums.f;
import com.braze.models.IBrazeLocation;
import com.braze.models.k;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.models.q;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a {
    public static final k b(String str, BrazeProperties brazeProperties) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("n", str);
        if (brazeProperties != null && brazeProperties.getSize() > 0) {
            jSONObjectPut.put("p", brazeProperties.getKey());
        }
        c cVar = c.CUSTOM_EVENT;
        Intrinsics.checkNotNull(jSONObjectPut);
        return new b(cVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k d(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONObject.put("ids", jSONArray);
        return new b(c.CONTENT_CARDS_CLICK, jSONObject, 0.0d, 12);
    }

    public static final k f(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONObject.put("ids", jSONArray);
        return new b(c.CONTENT_CARDS_CONTROL_IMPRESSION, jSONObject, 0.0d, 12);
    }

    public static final k h(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONObject.put("ids", jSONArray);
        return new b(c.CONTENT_CARDS_DISMISS, jSONObject, 0.0d, 12);
    }

    public static final k j(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONObject.put("ids", jSONArray);
        return new b(c.CONTENT_CARDS_IMPRESSION, jSONObject, 0.0d, 12);
    }

    public static final k l(String str, String str2) {
        return new b(c.INAPP_MESSAGE_CONTROL_IMPRESSION, b.g.a(str, (String) null, str2), 0.0d, 12);
    }

    public static final k n(String str, String str2) {
        return new b(c.INAPP_MESSAGE_IMPRESSION, b.g.a(str, (String) null, str2), 0.0d, 12);
    }

    public static final k p(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("cid", str).put("a", str2);
        c cVar = c.PUSH_STORY_PAGE_CLICK;
        Intrinsics.checkNotNull(jSONObjectPut);
        return new b(cVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k r(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("value", str2);
        c cVar = c.REMOVE_FROM_CUSTOM_ATTRIBUTE_ARRAY;
        Intrinsics.checkNotNull(jSONObjectPut);
        return new b(cVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k t(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("a", str).put("l", str2);
        c cVar = c.USER_ALIAS;
        Intrinsics.checkNotNull(jSONObjectPut);
        return new b(cVar, jSONObjectPut, 0.0d, 12);
    }

    public final k a(final String str, final BrazeProperties brazeProperties) {
        Intrinsics.checkNotNullParameter(str, "eventName");
        return a(new Function0() { // from class: mf.c
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, brazeProperties);
            }
        });
    }

    public final k c(final String str) {
        Intrinsics.checkNotNullParameter(str, "cardId");
        return a(new Function0() { // from class: mf.l
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.d(str);
            }
        });
    }

    public final k e(final String str) {
        Intrinsics.checkNotNullParameter(str, "cardId");
        return a(new Function0() { // from class: mf.x
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.f(str);
            }
        });
    }

    public final k g(final String str) {
        Intrinsics.checkNotNullParameter(str, "cardId");
        return a(new Function0() { // from class: mf.t
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.h(str);
            }
        });
    }

    public final k i(final String str) {
        Intrinsics.checkNotNullParameter(str, "cardId");
        return a(new Function0() { // from class: mf.v
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.j(str);
            }
        });
    }

    public final k k(final String str, final String str2) {
        Intrinsics.checkNotNullParameter(str, "triggerId");
        return a(new Function0() { // from class: mf.s
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.l(str, str2);
            }
        });
    }

    public final k m(final String str, final String str2) {
        Intrinsics.checkNotNullParameter(str, "triggerId");
        return a(new Function0() { // from class: mf.w
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.n(str, str2);
            }
        });
    }

    public final k o(final String str, final String str2) {
        Intrinsics.checkNotNullParameter(str, "campaignId");
        Intrinsics.checkNotNullParameter(str2, "pageId");
        return a(new Function0() { // from class: mf.f
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.p(str, str2);
            }
        });
    }

    public final k q(final String str, final String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        return a(new Function0() { // from class: mf.e
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.r(str, str2);
            }
        });
    }

    public final k s(final String str, final String str2) {
        Intrinsics.checkNotNullParameter(str, "alias");
        Intrinsics.checkNotNullParameter(str2, "label");
        return a(new Function0() { // from class: mf.g
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.t(str, str2);
            }
        });
    }

    public static final k l(String str) {
        return new b(c.INAPP_MESSAGE_CLICK, b.g.a(str, (String) null, (String) null), 0.0d, 12);
    }

    public final k a(final String str, final String str2, final BigDecimal bigDecimal, final int i, final BrazeProperties brazeProperties) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "currencyCode");
        Intrinsics.checkNotNullParameter(bigDecimal, "price");
        return a(new Function0() { // from class: mf.o
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.a(brazeProperties, str, str2, bigDecimal, i);
            }
        });
    }

    public final k e(final String str, final String str2) {
        Intrinsics.checkNotNullParameter(str, "serializedEvent");
        Intrinsics.checkNotNullParameter(str2, "uniqueIdentifier");
        return a(new Function0() { // from class: mf.p
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.f(str, str2);
            }
        });
    }

    public final k i(final String str, final String str2) {
        Intrinsics.checkNotNullParameter(str, "triggerId");
        Intrinsics.checkNotNullParameter(str2, "buttonId");
        return a(new Function0() { // from class: mf.y
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.j(str, str2);
            }
        });
    }

    public final k k(final String str) {
        Intrinsics.checkNotNullParameter(str, "triggerId");
        return a(new Function0() { // from class: mf.d
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.l(str);
            }
        });
    }

    public static final k a(BrazeProperties brazeProperties, String str, String str2, BigDecimal bigDecimal, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, str);
        jSONObject.put("c", str2);
        Intrinsics.checkNotNullParameter(bigDecimal, "<this>");
        BigDecimal scale = bigDecimal.setScale(2, RoundingMode.HALF_UP);
        Intrinsics.checkNotNullExpressionValue(scale, "setScale(...)");
        jSONObject.put("p", scale.doubleValue());
        jSONObject.put("q", i);
        if (brazeProperties != null && brazeProperties.getSize() > 0) {
            jSONObject.put("pr", brazeProperties.getKey());
        }
        return new b(c.PURCHASE, jSONObject, 0.0d, 12);
    }

    public static final k b(IBrazeLocation iBrazeLocation) {
        return new b(c.LOCATION_RECORDED, iBrazeLocation.getKey(), 0.0d, 12);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final k f(String str, String str2) throws JSONException, NoWhenBranchMatchedException {
        q qVar;
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString(MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
        com.braze.enums.b bVar = c.b;
        Intrinsics.checkNotNull(string);
        bVar.getClass();
        Intrinsics.checkNotNullParameter(string, "value");
        Object obj = c.c.get(string);
        if (obj == null) {
            obj = c.UNKNOWN;
        }
        c cVar = (c) obj;
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        double d = jSONObject.getDouble("time");
        String optionalString = JsonUtils.getOptionalString(jSONObject, "user_id");
        String optionalString2 = JsonUtils.getOptionalString(jSONObject, "session_id");
        Intrinsics.checkNotNull(jSONObject2);
        Intrinsics.checkNotNullParameter(cVar, "eventType");
        Intrinsics.checkNotNullParameter(jSONObject2, "eventData");
        Intrinsics.checkNotNullParameter(str2, "uniqueIdentifier");
        b bVar2 = new b(cVar, jSONObject2, d, str2);
        bVar2.e.setValue(bVar2, b.h[0], optionalString);
        if (optionalString2 != null) {
            Intrinsics.checkNotNullParameter(optionalString2, "sessionId");
            UUID uuidFromString = UUID.fromString(optionalString2);
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
            qVar = new q(uuidFromString);
        } else {
            qVar = null;
        }
        bVar2.a(qVar);
        return bVar2;
    }

    public static final k j(String str, String str2) {
        return new b(c.INAPP_MESSAGE_BUTTON_CLICK, b.g.a(str, str2, (String) null), 0.0d, 12);
    }

    public static final k b(Throwable th2, q qVar, boolean z) throws JSONException {
        String str;
        String name = th2.getClass().getName();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (qVar != null) {
            str = "session_id: " + qVar;
        } else {
            str = null;
        }
        b.g.getClass();
        Intrinsics.checkNotNullParameter(th2, "throwable");
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        JSONObject jSONObjectPut = new JSONObject().put("e", StringsKt.trimIndent("\n                original_sdk_version: 40.0.2\n                exception_class: " + name + "\n                available_cpus: " + iAvailableProcessors + "\n                " + str + "\n                " + StringsKt.take(string, 5000) + "\n            "));
        if (!z) {
            jSONObjectPut.put("nop", true);
        }
        c cVar = c.INTERNAL_ERROR;
        Intrinsics.checkNotNull(jSONObjectPut);
        return new b(cVar, jSONObjectPut, 0.0d, 12);
    }

    public final k a(final IBrazeLocation iBrazeLocation) {
        Intrinsics.checkNotNullParameter(iBrazeLocation, MapController.LOCATION_LAYER_TAG);
        return a(new Function0() { // from class: mf.b
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(iBrazeLocation);
            }
        });
    }

    public final k a(final Throwable th2, final q qVar, final boolean z) {
        Intrinsics.checkNotNullParameter(th2, "throwable");
        return a(new Function0() { // from class: mf.r
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(th2, qVar, z);
            }
        });
    }

    public final k a(final String str) {
        Intrinsics.checkNotNullParameter(str, "trackingId");
        return a(new Function0() { // from class: mf.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str);
            }
        });
    }

    public final k a(final String str, final int i) {
        Intrinsics.checkNotNullParameter(str, "customUserAttributeKey");
        return a(new Function0() { // from class: mf.k
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, i);
            }
        });
    }

    public final k a(final String str, final String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        return a(new Function0() { // from class: mf.m
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, str2);
            }
        });
    }

    public final k a(final String str, final String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        return a(new Function0() { // from class: mf.j
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, strArr);
            }
        });
    }

    public final k a(final q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "sessionId");
        return a(new Function0() { // from class: mf.q
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(qVar);
            }
        });
    }

    public final k a(final long j) {
        return a(new Function0() { // from class: mf.h
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(j);
            }
        });
    }

    public final k a(final String str, final double d, final double d2) {
        Intrinsics.checkNotNullParameter(str, "key");
        return a(new Function0() { // from class: mf.n
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, d, d2);
            }
        });
    }

    public static final k b(String str) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("ids", JsonUtils.constructJsonArray(new String[]{str}));
        c cVar = c.BANNER_IMPRESSION_EVENT;
        Intrinsics.checkNotNull(jSONObjectPut);
        return new b(cVar, jSONObjectPut, 0.0d, 12);
    }

    public final k a(final String str, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(jSONObject, BodyData.TYPE_JSON);
        return a(new Function0() { // from class: mf.z
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, jSONObject);
            }
        });
    }

    public final k a(final String str, final f fVar) {
        Intrinsics.checkNotNullParameter(str, "subscriptionGroupId");
        Intrinsics.checkNotNullParameter(fVar, "subscriptionGroupStatus");
        return a(new Function0() { // from class: mf.i
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, fVar);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final JSONObject a(String str, String str2, String str3) throws JSONException, NoWhenBranchMatchedException {
        JSONObject jSONObject = new JSONObject();
        if (str != null && str.length() != 0) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(str);
            jSONObject.put("trigger_ids", jSONArray);
        }
        if (str2 != null && str2.length() != 0) {
            jSONObject.put(MapBundleKey.MapObjKey.OBJ_BID, str2);
        }
        if (str3 != null) {
            jSONObject.put("message_extras", str3);
            return jSONObject;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: mf.a0
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.a();
            }
        }, 6, (Object) null);
        return jSONObject;
    }

    public static final k b(String str, int i) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("value", i);
        c cVar = c.INCREMENT;
        Intrinsics.checkNotNull(jSONObjectPut);
        return new b(cVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k b(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("value", str2);
        c cVar = c.ADD_TO_CUSTOM_ATTRIBUTE_ARRAY;
        Intrinsics.checkNotNull(jSONObjectPut);
        return new b(cVar, jSONObjectPut, 0.0d, 12);
    }

    public static final String a() {
        return "Message extras are null, not adding to event";
    }

    public static final k b(String str, String[] strArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", str);
        if (strArr == null) {
            jSONObject.put("value", JSONObject.NULL);
        } else {
            jSONObject.put("value", JsonUtils.constructJsonArray(strArr));
        }
        return new b(c.SET_CUSTOM_ATTRIBUTE_ARRAY, jSONObject, 0.0d, 12);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final k a(Function0 function0) throws NoWhenBranchMatchedException {
        try {
            return (k) function0.invoke();
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: mf.u
                public final Object invoke() {
                    return com.braze.models.outgoing.event.a.b();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final k b(q qVar) throws NoWhenBranchMatchedException {
        b bVar = new b(c.SESSION_START, (JSONObject) null, 0.0d, 14);
        bVar.a(qVar);
        return bVar;
    }

    public static final k b(long j) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put(d.a, j);
        c cVar = c.SESSION_END;
        Intrinsics.checkNotNull(jSONObjectPut);
        return new b(cVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k b(String str, double d, double d2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("latitude", d).put("longitude", d2);
        c cVar = c.LOCATION_CUSTOM_ATTRIBUTE_ADD;
        Intrinsics.checkNotNull(jSONObjectPut);
        return new b(cVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k b(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("value", jSONObject);
        c cVar = c.NESTED_CUSTOM_ATTRIBUTE_MERGE;
        Intrinsics.checkNotNull(jSONObjectPut);
        return new b(cVar, jSONObjectPut, 0.0d, 12);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final k b(String str, f fVar) throws JSONException, NoWhenBranchMatchedException {
        String str2;
        JSONObject jSONObjectPut = new JSONObject().put("group_id", str);
        int iOrdinal = fVar.ordinal();
        if (iOrdinal == 0) {
            str2 = "subscribed";
        } else if (iOrdinal == 1) {
            str2 = "unsubscribed";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("status", str2);
        c cVar = c.SUBSCRIPTION_GROUP_UPDATE;
        Intrinsics.checkNotNull(jSONObjectPut2);
        return new b(cVar, jSONObjectPut2, 0.0d, 12);
    }

    public static final String b() {
        return "Failed to create event";
    }
}
