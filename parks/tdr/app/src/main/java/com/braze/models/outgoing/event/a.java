package com.braze.models.outgoing.event;

import Ua.s;
import com.braze.enums.c;
import com.braze.enums.d;
import com.braze.enums.g;
import com.braze.models.IBrazeLocation;
import com.braze.models.k;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.models.q;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.disney.id.android.Guest;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {
    public static final k b(String str, BrazeProperties brazeProperties) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("n", str);
        if (brazeProperties != null && brazeProperties.getSize() > 0) {
            jSONObjectPut.put("p", brazeProperties.getKey());
        }
        d dVar = d.CUSTOM_EVENT;
        t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k d(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONObject.put("ids", jSONArray);
        return new b(d.CONTENT_CARDS_CLICK, jSONObject, 0.0d, 12);
    }

    public static final k f(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONObject.put("ids", jSONArray);
        return new b(d.CONTENT_CARDS_CONTROL_IMPRESSION, jSONObject, 0.0d, 12);
    }

    public static final k h(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONObject.put("ids", jSONArray);
        return new b(d.CONTENT_CARDS_DISMISS, jSONObject, 0.0d, 12);
    }

    public static final k j(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONObject.put("ids", jSONArray);
        return new b(d.CONTENT_CARDS_IMPRESSION, jSONObject, 0.0d, 12);
    }

    public static final k l(String str, String str2) {
        return new b(d.INAPP_MESSAGE_CONTROL_IMPRESSION, b.f14798g.a(str, (String) null, str2), 0.0d, 12);
    }

    public static final k n(String str, String str2) {
        return new b(d.INAPP_MESSAGE_IMPRESSION, b.f14798g.a(str, (String) null, str2), 0.0d, 12);
    }

    public static final k p(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("cid", str).put("a", str2);
        d dVar = d.PUSH_STORY_PAGE_CLICK;
        t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k r(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("value", str2);
        d dVar = d.REMOVE_FROM_CUSTOM_ATTRIBUTE_ARRAY;
        t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k t(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("a", str).put("l", str2);
        d dVar = d.USER_ALIAS;
        t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public final k a(final String str, final BrazeProperties brazeProperties) {
        t.f(str, "eventName");
        return a(new Ka.a() { // from class: S2.u
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, brazeProperties);
            }
        });
    }

    public final k c(final String str) {
        t.f(str, "cardId");
        return a(new Ka.a() { // from class: S2.A
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.d(str);
            }
        });
    }

    public final k e(final String str) {
        t.f(str, "cardId");
        return a(new Ka.a() { // from class: S2.B
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.f(str);
            }
        });
    }

    public final k g(final String str) {
        t.f(str, "cardId");
        return a(new Ka.a() { // from class: S2.v
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.h(str);
            }
        });
    }

    public final k i(final String str) {
        t.f(str, "cardId");
        return a(new Ka.a() { // from class: S2.y
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.j(str);
            }
        });
    }

    public final k k(final String str, final String str2) {
        t.f(str, "triggerId");
        return a(new Ka.a() { // from class: S2.t
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.l(str, str2);
            }
        });
    }

    public final k m(final String str, final String str2) {
        t.f(str, "triggerId");
        return a(new Ka.a() { // from class: S2.l
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.n(str, str2);
            }
        });
    }

    public final k o(final String str, final String str2) {
        t.f(str, "campaignId");
        t.f(str2, "pageId");
        return a(new Ka.a() { // from class: S2.d
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.p(str, str2);
            }
        });
    }

    public final k q(final String str, final String str2) {
        t.f(str, "key");
        t.f(str2, "value");
        return a(new Ka.a() { // from class: S2.c
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.r(str, str2);
            }
        });
    }

    public final k s(final String str, final String str2) {
        t.f(str, "alias");
        t.f(str2, "label");
        return a(new Ka.a() { // from class: S2.f
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.t(str, str2);
            }
        });
    }

    public static final k l(String str) {
        return new b(d.INAPP_MESSAGE_CLICK, b.f14798g.a(str, (String) null, (String) null), 0.0d, 12);
    }

    public final k a(final String str, final String str2, final BigDecimal bigDecimal, final int i5, final BrazeProperties brazeProperties) {
        t.f(str, "productId");
        t.f(str2, "currencyCode");
        t.f(bigDecimal, "price");
        return a(new Ka.a() { // from class: S2.p
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.a(brazeProperties, str, str2, bigDecimal, i5);
            }
        });
    }

    public final k e(final String str, final String str2) {
        t.f(str, "serializedEvent");
        t.f(str2, "uniqueIdentifier");
        return a(new Ka.a() { // from class: S2.q
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.f(str, str2);
            }
        });
    }

    public final k g(final String str, final String str2) {
        t.f(str, "id");
        t.f(str2, "eventType");
        return a(new Ka.a() { // from class: S2.o
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.h(str, str2);
            }
        });
    }

    public final k i(final String str, final String str2) {
        t.f(str, "triggerId");
        t.f(str2, "buttonId");
        return a(new Ka.a() { // from class: S2.b
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.j(str, str2);
            }
        });
    }

    public final k k(final String str) {
        t.f(str, "triggerId");
        return a(new Ka.a() { // from class: S2.m
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.l(str);
            }
        });
    }

    public static final k a(BrazeProperties brazeProperties, String str, String str2, BigDecimal bigDecimal, int i5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pid", str);
        jSONObject.put("c", str2);
        t.f(bigDecimal, "<this>");
        BigDecimal scale = bigDecimal.setScale(2, RoundingMode.HALF_UP);
        t.e(scale, "setScale(...)");
        jSONObject.put("p", scale.doubleValue());
        jSONObject.put("q", i5);
        if (brazeProperties != null && brazeProperties.getSize() > 0) {
            jSONObject.put("pr", brazeProperties.getKey());
        }
        return new b(d.PURCHASE, jSONObject, 0.0d, 12);
    }

    public static final k b(IBrazeLocation iBrazeLocation) {
        return new b(d.LOCATION_RECORDED, iBrazeLocation.getKey(), 0.0d, 12);
    }

    public static final k f(String str, String str2) throws JSONException {
        q qVar;
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("name");
        c cVar = d.f14367b;
        t.c(string);
        cVar.getClass();
        t.f(string, "value");
        Object obj = d.f14368c.get(string);
        if (obj == null) {
            obj = d.UNKNOWN;
        }
        d dVar = (d) obj;
        JSONObject jSONObject2 = jSONObject.getJSONObject(Guest.DATA);
        double d5 = jSONObject.getDouble("time");
        String optionalString = JsonUtils.getOptionalString(jSONObject, "user_id");
        String optionalString2 = JsonUtils.getOptionalString(jSONObject, "session_id");
        t.c(jSONObject2);
        t.f(dVar, "eventType");
        t.f(jSONObject2, "eventData");
        t.f(str2, "uniqueIdentifier");
        b bVar = new b(dVar, jSONObject2, d5, str2);
        bVar.f14804e.setValue(bVar, b.f14799h[0], optionalString);
        if (optionalString2 != null) {
            t.f(optionalString2, "sessionId");
            UUID uuidFromString = UUID.fromString(optionalString2);
            t.e(uuidFromString, "fromString(...)");
            qVar = new q(uuidFromString);
        } else {
            qVar = null;
        }
        bVar.a(qVar);
        return bVar;
    }

    public static final k h(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("geo_id", str).put("event_type", str2);
        d dVar = d.GEOFENCE;
        t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k j(String str, String str2) {
        return new b(d.INAPP_MESSAGE_BUTTON_CLICK, b.f14798g.a(str, str2, (String) null), 0.0d, 12);
    }

    public static final k b(Throwable th, q qVar, boolean z4) throws JSONException {
        String str;
        String name = th.getClass().getName();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (qVar != null) {
            str = "session_id: " + qVar;
        } else {
            str = null;
        }
        b.f14798g.getClass();
        t.f(th, "throwable");
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        t.e(string, "toString(...)");
        JSONObject jSONObjectPut = new JSONObject().put("e", s.j("\n                original_sdk_version: 41.0.0\n                exception_class: " + name + "\n                available_cpus: " + iAvailableProcessors + "\n                " + str + "\n                " + s.h1(string, 5000) + "\n            "));
        if (!z4) {
            jSONObjectPut.put("nop", true);
        }
        d dVar = d.INTERNAL_ERROR;
        t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public final k a(final IBrazeLocation iBrazeLocation) {
        t.f(iBrazeLocation, "location");
        return a(new Ka.a() { // from class: S2.h
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(iBrazeLocation);
            }
        });
    }

    public final k a(final Throwable th, final q qVar, final boolean z4) {
        t.f(th, "throwable");
        return a(new Ka.a() { // from class: S2.s
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(th, qVar, z4);
            }
        });
    }

    public final k a(final String str) {
        t.f(str, "trackingId");
        return a(new Ka.a() { // from class: S2.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str);
            }
        });
    }

    public final k a(final String str, final int i5) {
        t.f(str, "customUserAttributeKey");
        return a(new Ka.a() { // from class: S2.j
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, i5);
            }
        });
    }

    public final k a(final String str, final String str2) {
        t.f(str, "key");
        t.f(str2, "value");
        return a(new Ka.a() { // from class: S2.k
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, str2);
            }
        });
    }

    public final k a(final String str, final String[] strArr) {
        t.f(str, "key");
        return a(new Ka.a() { // from class: S2.i
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, strArr);
            }
        });
    }

    public final k a(final q qVar) {
        t.f(qVar, "sessionId");
        return a(new Ka.a() { // from class: S2.r
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(qVar);
            }
        });
    }

    public final k a(final long j5) {
        return a(new Ka.a() { // from class: S2.g
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(j5);
            }
        });
    }

    public final k a(final String str, final double d5, final double d6) {
        t.f(str, "key");
        return a(new Ka.a() { // from class: S2.n
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, d5, d6);
            }
        });
    }

    public static final k b(String str) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("ids", JsonUtils.constructJsonArray(new String[]{str}));
        d dVar = d.BANNER_IMPRESSION_EVENT;
        t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public final k a(final String str, final JSONObject jSONObject) {
        t.f(str, "key");
        t.f(jSONObject, "json");
        return a(new Ka.a() { // from class: S2.x
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, jSONObject);
            }
        });
    }

    public final k a(final String str, final g gVar) {
        t.f(str, "subscriptionGroupId");
        t.f(gVar, "subscriptionGroupStatus");
        return a(new Ka.a() { // from class: S2.e
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(str, gVar);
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
            jSONObject.put("bid", str2);
        }
        if (str3 != null) {
            jSONObject.put("message_extras", str3);
            return jSONObject;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: S2.z
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.a();
            }
        }, 6, (Object) null);
        return jSONObject;
    }

    public static final k b(String str, int i5) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("value", i5);
        d dVar = d.INCREMENT;
        t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k b(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("value", str2);
        d dVar = d.ADD_TO_CUSTOM_ATTRIBUTE_ARRAY;
        t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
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
        return new b(d.SET_CUSTOM_ATTRIBUTE_ARRAY, jSONObject, 0.0d, 12);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final k a(Ka.a aVar) throws NoWhenBranchMatchedException {
        try {
            return (k) aVar.invoke();
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: S2.w
                public final Object invoke() {
                    return com.braze.models.outgoing.event.a.b();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    public static final k b(q qVar) {
        b bVar = new b(d.SESSION_START, (JSONObject) null, 0.0d, 14);
        bVar.a(qVar);
        return bVar;
    }

    public static final k b(long j5) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("d", j5);
        d dVar = d.SESSION_END;
        t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k b(String str, double d5, double d6) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("latitude", d5).put("longitude", d6);
        d dVar = d.LOCATION_CUSTOM_ATTRIBUTE_ADD;
        t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k b(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("value", jSONObject);
        d dVar = d.NESTED_CUSTOM_ATTRIBUTE_MERGE;
        t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final k b(String str, g gVar) throws JSONException, NoWhenBranchMatchedException {
        String str2;
        JSONObject jSONObjectPut = new JSONObject().put("group_id", str);
        int iOrdinal = gVar.ordinal();
        if (iOrdinal == 0) {
            str2 = "subscribed";
        } else if (iOrdinal == 1) {
            str2 = "unsubscribed";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("status", str2);
        d dVar = d.SUBSCRIPTION_GROUP_UPDATE;
        t.c(jSONObjectPut2);
        return new b(dVar, jSONObjectPut2, 0.0d, 12);
    }

    public static final String b() {
        return "Failed to create event";
    }
}
