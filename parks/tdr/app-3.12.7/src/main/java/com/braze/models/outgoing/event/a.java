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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {
    public static final k b(String str, BrazeProperties brazeProperties) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("n", str);
        if (brazeProperties != null && brazeProperties.getSize() > 0) {
            jSONObjectPut.put("p", brazeProperties.getKey());
        }
        d dVar = d.CUSTOM_EVENT;
        C4448t.c(jSONObjectPut);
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
        return new b(d.INAPP_MESSAGE_CONTROL_IMPRESSION, b.f24276g.a(str, (String) null, str2), 0.0d, 12);
    }

    public static final k n(String str, String str2) {
        return new b(d.INAPP_MESSAGE_IMPRESSION, b.f24276g.a(str, (String) null, str2), 0.0d, 12);
    }

    public static final k p(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("cid", str).put("a", str2);
        d dVar = d.PUSH_STORY_PAGE_CLICK;
        C4448t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k r(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("value", str2);
        d dVar = d.REMOVE_FROM_CUSTOM_ATTRIBUTE_ARRAY;
        C4448t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k t(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("a", str).put("l", str2);
        d dVar = d.USER_ALIAS;
        C4448t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public final k a(final String eventName, final BrazeProperties brazeProperties) {
        C4448t.f(eventName, "eventName");
        return a(new Ka.a() { // from class: R2.u
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(eventName, brazeProperties);
            }
        });
    }

    public final k c(final String cardId) {
        C4448t.f(cardId, "cardId");
        return a(new Ka.a() { // from class: R2.A
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.d(cardId);
            }
        });
    }

    public final k e(final String cardId) {
        C4448t.f(cardId, "cardId");
        return a(new Ka.a() { // from class: R2.B
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.f(cardId);
            }
        });
    }

    public final k g(final String cardId) {
        C4448t.f(cardId, "cardId");
        return a(new Ka.a() { // from class: R2.v
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.h(cardId);
            }
        });
    }

    public final k i(final String cardId) {
        C4448t.f(cardId, "cardId");
        return a(new Ka.a() { // from class: R2.y
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.j(cardId);
            }
        });
    }

    public final k k(final String triggerId, final String str) {
        C4448t.f(triggerId, "triggerId");
        return a(new Ka.a() { // from class: R2.t
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.l(triggerId, str);
            }
        });
    }

    public final k m(final String triggerId, final String str) {
        C4448t.f(triggerId, "triggerId");
        return a(new Ka.a() { // from class: R2.l
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.n(triggerId, str);
            }
        });
    }

    public final k o(final String campaignId, final String pageId) {
        C4448t.f(campaignId, "campaignId");
        C4448t.f(pageId, "pageId");
        return a(new Ka.a() { // from class: R2.d
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.p(campaignId, pageId);
            }
        });
    }

    public final k q(final String key, final String value) {
        C4448t.f(key, "key");
        C4448t.f(value, "value");
        return a(new Ka.a() { // from class: R2.c
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.r(key, value);
            }
        });
    }

    public final k s(final String alias, final String label) {
        C4448t.f(alias, "alias");
        C4448t.f(label, "label");
        return a(new Ka.a() { // from class: R2.f
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.t(alias, label);
            }
        });
    }

    public static final k l(String str) {
        return new b(d.INAPP_MESSAGE_CLICK, b.f24276g.a(str, (String) null, (String) null), 0.0d, 12);
    }

    public final k a(final String productId, final String currencyCode, final BigDecimal price, final int i10, final BrazeProperties brazeProperties) {
        C4448t.f(productId, "productId");
        C4448t.f(currencyCode, "currencyCode");
        C4448t.f(price, "price");
        return a(new Ka.a() { // from class: R2.p
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.a(brazeProperties, productId, currencyCode, price, i10);
            }
        });
    }

    public final k e(final String serializedEvent, final String uniqueIdentifier) {
        C4448t.f(serializedEvent, "serializedEvent");
        C4448t.f(uniqueIdentifier, "uniqueIdentifier");
        return a(new Ka.a() { // from class: R2.q
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.f(serializedEvent, uniqueIdentifier);
            }
        });
    }

    public final k g(final String id, final String eventType) {
        C4448t.f(id, "id");
        C4448t.f(eventType, "eventType");
        return a(new Ka.a() { // from class: R2.o
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.h(id, eventType);
            }
        });
    }

    public final k i(final String triggerId, final String buttonId) {
        C4448t.f(triggerId, "triggerId");
        C4448t.f(buttonId, "buttonId");
        return a(new Ka.a() { // from class: R2.b
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.j(triggerId, buttonId);
            }
        });
    }

    public final k k(final String triggerId) {
        C4448t.f(triggerId, "triggerId");
        return a(new Ka.a() { // from class: R2.m
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.l(triggerId);
            }
        });
    }

    public static final k a(BrazeProperties brazeProperties, String str, String str2, BigDecimal bigDecimal, int i10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pid", str);
        jSONObject.put("c", str2);
        C4448t.f(bigDecimal, "<this>");
        BigDecimal scale = bigDecimal.setScale(2, RoundingMode.HALF_UP);
        C4448t.e(scale, "setScale(...)");
        jSONObject.put("p", scale.doubleValue());
        jSONObject.put("q", i10);
        if (brazeProperties != null && brazeProperties.getSize() > 0) {
            jSONObject.put("pr", brazeProperties.getKey());
        }
        return new b(d.PURCHASE, jSONObject, 0.0d, 12);
    }

    public static final k b(IBrazeLocation iBrazeLocation) {
        return new b(d.LOCATION_RECORDED, iBrazeLocation.getKey(), 0.0d, 12);
    }

    public static final k f(String str, String uniqueIdentifier) throws JSONException {
        q qVar;
        JSONObject jSONObject = new JSONObject(str);
        String value = jSONObject.getString("name");
        c cVar = d.f23845b;
        C4448t.c(value);
        cVar.getClass();
        C4448t.f(value, "value");
        Object obj = d.f23846c.get(value);
        if (obj == null) {
            obj = d.UNKNOWN;
        }
        d eventType = (d) obj;
        JSONObject eventData = jSONObject.getJSONObject(Guest.DATA);
        double d10 = jSONObject.getDouble("time");
        String optionalString = JsonUtils.getOptionalString(jSONObject, "user_id");
        String sessionId = JsonUtils.getOptionalString(jSONObject, "session_id");
        C4448t.c(eventData);
        C4448t.f(eventType, "eventType");
        C4448t.f(eventData, "eventData");
        C4448t.f(uniqueIdentifier, "uniqueIdentifier");
        b bVar = new b(eventType, eventData, d10, uniqueIdentifier);
        bVar.f24282e.setValue(bVar, b.f24277h[0], optionalString);
        if (sessionId != null) {
            C4448t.f(sessionId, "sessionId");
            UUID uuidFromString = UUID.fromString(sessionId);
            C4448t.e(uuidFromString, "fromString(...)");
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
        C4448t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k j(String str, String str2) {
        return new b(d.INAPP_MESSAGE_BUTTON_CLICK, b.f24276g.a(str, str2, (String) null), 0.0d, 12);
    }

    public static final k b(Throwable throwable, q qVar, boolean z10) throws JSONException {
        String str;
        String name = throwable.getClass().getName();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (qVar != null) {
            str = "session_id: " + qVar;
        } else {
            str = null;
        }
        b.f24276g.getClass();
        C4448t.f(throwable, "throwable");
        StringWriter stringWriter = new StringWriter();
        throwable.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        C4448t.e(string, "toString(...)");
        JSONObject jSONObjectPut = new JSONObject().put("e", s.j("\n                original_sdk_version: 41.0.0\n                exception_class: " + name + "\n                available_cpus: " + iAvailableProcessors + "\n                " + str + "\n                " + s.h1(string, 5000) + "\n            "));
        if (!z10) {
            jSONObjectPut.put("nop", true);
        }
        d dVar = d.INTERNAL_ERROR;
        C4448t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public final k a(final IBrazeLocation location) {
        C4448t.f(location, "location");
        return a(new Ka.a() { // from class: R2.h
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(location);
            }
        });
    }

    public final k a(final Throwable throwable, final q qVar, final boolean z10) {
        C4448t.f(throwable, "throwable");
        return a(new Ka.a() { // from class: R2.s
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(throwable, qVar, z10);
            }
        });
    }

    public final k a(final String trackingId) {
        C4448t.f(trackingId, "trackingId");
        return a(new Ka.a() { // from class: R2.a
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(trackingId);
            }
        });
    }

    public final k a(final String customUserAttributeKey, final int i10) {
        C4448t.f(customUserAttributeKey, "customUserAttributeKey");
        return a(new Ka.a() { // from class: R2.j
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(customUserAttributeKey, i10);
            }
        });
    }

    public final k a(final String key, final String value) {
        C4448t.f(key, "key");
        C4448t.f(value, "value");
        return a(new Ka.a() { // from class: R2.k
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(key, value);
            }
        });
    }

    public final k a(final String key, final String[] strArr) {
        C4448t.f(key, "key");
        return a(new Ka.a() { // from class: R2.i
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(key, strArr);
            }
        });
    }

    public final k a(final q sessionId) {
        C4448t.f(sessionId, "sessionId");
        return a(new Ka.a() { // from class: R2.r
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(sessionId);
            }
        });
    }

    public final k a(final long j10) {
        return a(new Ka.a() { // from class: R2.g
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(j10);
            }
        });
    }

    public final k a(final String key, final double d10, final double d11) {
        C4448t.f(key, "key");
        return a(new Ka.a() { // from class: R2.n
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(key, d10, d11);
            }
        });
    }

    public static final k b(String str) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("ids", JsonUtils.constructJsonArray(new String[]{str}));
        d dVar = d.BANNER_IMPRESSION_EVENT;
        C4448t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public final k a(final String key, final JSONObject json) {
        C4448t.f(key, "key");
        C4448t.f(json, "json");
        return a(new Ka.a() { // from class: R2.x
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(key, json);
            }
        });
    }

    public final k a(final String subscriptionGroupId, final g subscriptionGroupStatus) {
        C4448t.f(subscriptionGroupId, "subscriptionGroupId");
        C4448t.f(subscriptionGroupStatus, "subscriptionGroupStatus");
        return a(new Ka.a() { // from class: R2.e
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.b(subscriptionGroupId, subscriptionGroupStatus);
            }
        });
    }

    public final JSONObject a(String str, String str2, String str3) throws JSONException {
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
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: R2.z
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.a();
            }
        }, 6, (Object) null);
        return jSONObject;
    }

    public static final k b(String str, int i10) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("value", i10);
        d dVar = d.INCREMENT;
        C4448t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k b(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("value", str2);
        d dVar = d.ADD_TO_CUSTOM_ATTRIBUTE_ARRAY;
        C4448t.c(jSONObjectPut);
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

    public final k a(Ka.a aVar) {
        try {
            return (k) aVar.invoke();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: R2.w
                @Override // Ka.a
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

    public static final k b(long j10) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("d", j10);
        d dVar = d.SESSION_END;
        C4448t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k b(String str, double d10, double d11) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("latitude", d10).put("longitude", d11);
        d dVar = d.LOCATION_CUSTOM_ATTRIBUTE_ADD;
        C4448t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k b(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("key", str).put("value", jSONObject);
        d dVar = d.NESTED_CUSTOM_ATTRIBUTE_MERGE;
        C4448t.c(jSONObjectPut);
        return new b(dVar, jSONObjectPut, 0.0d, 12);
    }

    public static final k b(String str, g gVar) throws JSONException {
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
        C4448t.c(jSONObjectPut2);
        return new b(dVar, jSONObjectPut2, 0.0d, 12);
    }

    public static final String b() {
        return "Failed to create event";
    }
}
