package com.braze.triggers.actions;

import android.content.Context;
import com.braze.enums.inappmessage.MessageType;
import com.braze.events.internal.m;
import com.braze.managers.r;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.s;
import com.braze.triggers.actions.c;
import com.disney.id.android.Guest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.jvm.internal.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InAppMessageBase f15389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final JSONObject f15390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f15391i;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(final JSONObject jSONObject, r rVar) throws JSONException, NoWhenBranchMatchedException {
        super(jSONObject);
        t.f(jSONObject, "json");
        t.f(rVar, "brazeManager");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: e3.a
            public final Object invoke() {
                return c.a(jSONObject);
            }
        }, 6, (Object) null);
        JSONObject jSONObject2 = jSONObject.getJSONObject(Guest.DATA);
        this.f15391i = rVar;
        this.f15390h = jSONObject2;
        t.c(jSONObject2);
        InAppMessageBase inAppMessageBaseA = s.a(jSONObject2, rVar);
        this.f15389g = inAppMessageBaseA;
        if (inAppMessageBaseA != null) {
            return;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: e3.b
            public final Object invoke() {
                return c.f();
            }
        }, 6, (Object) null);
        throw new IllegalArgumentException("Failed to parse in-app message triggered action with JSON: " + JsonUtils.getPrettyPrintedString(jSONObject));
    }

    public static final String a(c cVar) {
        InAppMessageBase inAppMessageBase = cVar.f15389g;
        return "Failed to return remote paths to assets for type: " + (inAppMessageBase != null ? inAppMessageBase.getMessageType() : null);
    }

    public static final String c(com.braze.triggers.events.b bVar) {
        return "Cannot perform triggered action for " + bVar + " due to in-app message json being null";
    }

    public static final String d(com.braze.triggers.events.b bVar) {
        return "Cannot perform triggered action for " + bVar + " due to deserialized in-app message being null";
    }

    public static final String e() {
        return "In-app message has no remote assets for prefetch. Returning empty list.";
    }

    public static final String f() {
        return "Failed to parse in-app message triggered action.";
    }

    public static final String g() {
        return "Caught exception while performing triggered action.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.triggers.actions.a
    public final ArrayList b() throws NoWhenBranchMatchedException {
        ArrayList arrayList = new ArrayList();
        InAppMessageBase inAppMessageBase = this.f15389g;
        List<String> remoteAssetPathsForPrefetch = inAppMessageBase != null ? inAppMessageBase.getRemoteAssetPathsForPrefetch() : null;
        if (remoteAssetPathsForPrefetch == null || remoteAssetPathsForPrefetch.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: e3.h
                public final Object invoke() {
                    return c.e();
                }
            }, 7, (Object) null);
            return arrayList;
        }
        InAppMessageBase inAppMessageBase2 = this.f15389g;
        MessageType messageType = inAppMessageBase2 != null ? inAppMessageBase2.getMessageType() : null;
        int i5 = messageType == null ? -1 : b.f15388a[messageType.ordinal()];
        if (i5 == 1) {
            arrayList.add(new com.braze.triggers.utils.a(com.braze.triggers.enums.b.ZIP, remoteAssetPathsForPrefetch.get(0)));
            return arrayList;
        }
        if (i5 == 2 || i5 == 3 || i5 == 4) {
            arrayList.add(new com.braze.triggers.utils.a(com.braze.triggers.enums.b.IMAGE, remoteAssetPathsForPrefetch.get(0)));
            return arrayList;
        }
        if (i5 != 5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: e3.g
                public final Object invoke() {
                    return c.a(this.f17268a);
                }
            }, 6, (Object) null);
            return arrayList;
        }
        Iterator<String> it = remoteAssetPathsForPrefetch.iterator();
        while (it.hasNext()) {
            arrayList.add(new com.braze.triggers.utils.a(com.braze.triggers.enums.b.FILE, it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.triggers.actions.g, com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getKey() throws NoWhenBranchMatchedException {
        try {
            JSONObject key = super.getKey();
            if (key != null) {
                InAppMessageBase inAppMessageBase = this.f15389g;
                key.put(Guest.DATA, inAppMessageBase != null ? inAppMessageBase.getKey() : null);
                key.put("type", "inapp");
                return key;
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    public static final String a(JSONObject jSONObject) {
        return "Attempting to parse in-app message triggered action with JSON: " + JsonUtils.getPrettyPrintedString(jSONObject);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.triggers.actions.a
    public final void a(Context context, com.braze.events.e eVar, final com.braze.triggers.events.b bVar, long j5) throws NoWhenBranchMatchedException {
        t.f(context, "context");
        t.f(eVar, "internalEventPublisher");
        t.f(bVar, "triggerEvent");
        try {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: e3.c
                public final Object invoke() {
                    return com.braze.triggers.actions.c.b(this.f17265a);
                }
            }, 7, (Object) null);
            JSONObject jSONObject = this.f15390h;
            if (jSONObject == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: e3.d
                    public final Object invoke() {
                        return c.c(bVar);
                    }
                }, 6, (Object) null);
                return;
            }
            InAppMessageBase inAppMessageBaseA = s.a(jSONObject, this.f15391i);
            String strA = bVar.a();
            int i5 = com.braze.triggers.events.h.f15445g;
            if (t.a(strA, "test")) {
                if (inAppMessageBaseA != null) {
                    inAppMessageBaseA.setTestSend(true);
                }
                this.f15390h.put("is_test_send", true);
            }
            if (inAppMessageBaseA == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: e3.e
                    public final Object invoke() {
                        return c.d(bVar);
                    }
                }, 6, (Object) null);
                return;
            }
            inAppMessageBaseA.setLocalPrefetchedAssetPaths(M.s(this.f15403f));
            inAppMessageBaseA.setExpirationTimestamp(j5);
            ((com.braze.events.d) eVar).b(new m(bVar, this, inAppMessageBaseA, this.f15391i.f14698b), m.class);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: e3.f
                public final Object invoke() {
                    return c.g();
                }
            }, 4, (Object) null);
        }
    }

    public static final String b(c cVar) {
        return "Attempting to publish in-app message after delay of " + cVar.d().d() + " seconds.";
    }
}
