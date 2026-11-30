package com.braze.triggers.actions;

import android.content.Context;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.braze.enums.inappmessage.MessageType;
import com.braze.events.internal.m;
import com.braze.managers.q;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c extends h {
    public final InAppMessageBase g;
    public final JSONObject h;
    public final q i;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(final JSONObject jSONObject, q qVar) throws JSONException, NoWhenBranchMatchedException {
        super(jSONObject);
        Intrinsics.checkNotNullParameter(jSONObject, BodyData.TYPE_JSON);
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: yf.g
            public final Object invoke() {
                return com.braze.triggers.actions.c.a(jSONObject);
            }
        }, 6, (Object) null);
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        this.i = qVar;
        this.h = jSONObject2;
        Intrinsics.checkNotNull(jSONObject2);
        InAppMessageBase inAppMessageBaseA = r.a(jSONObject2, qVar);
        this.g = inAppMessageBaseA;
        if (inAppMessageBaseA != null) {
            return;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: yf.h
            public final Object invoke() {
                return com.braze.triggers.actions.c.e();
            }
        }, 6, (Object) null);
        throw new IllegalArgumentException("Failed to parse in-app message triggered action with JSON: " + JsonUtils.getPrettyPrintedString(jSONObject));
    }

    public static final String b(c cVar) {
        return "Attempting to publish in-app message after delay of " + cVar.c().c() + " seconds.";
    }

    public static final String c(com.braze.triggers.events.b bVar) {
        return "Cannot perform triggered action for " + bVar + " due to in-app message json being null";
    }

    public static final String d() {
        return "In-app message has no remote assets for prefetch. Returning empty list.";
    }

    public static final String e() {
        return "Failed to parse in-app message triggered action.";
    }

    public static final String f() {
        return "Caught exception while performing triggered action.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.triggers.actions.a
    public final ArrayList a() throws NoWhenBranchMatchedException {
        ArrayList arrayList = new ArrayList();
        InAppMessageBase inAppMessageBase = this.g;
        List<String> remoteAssetPathsForPrefetch = inAppMessageBase != null ? inAppMessageBase.getRemoteAssetPathsForPrefetch() : null;
        if (remoteAssetPathsForPrefetch == null || remoteAssetPathsForPrefetch.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: yf.b
                public final Object invoke() {
                    return com.braze.triggers.actions.c.d();
                }
            }, 7, (Object) null);
            return arrayList;
        }
        InAppMessageBase inAppMessageBase2 = this.g;
        MessageType messageType = inAppMessageBase2 != null ? inAppMessageBase2.getMessageType() : null;
        int i = messageType == null ? -1 : b.a[messageType.ordinal()];
        if (i == 1) {
            arrayList.add(new com.braze.triggers.utils.a(com.braze.triggers.enums.b.ZIP, remoteAssetPathsForPrefetch.get(0)));
            return arrayList;
        }
        if (i == 2 || i == 3 || i == 4) {
            arrayList.add(new com.braze.triggers.utils.a(com.braze.triggers.enums.b.IMAGE, remoteAssetPathsForPrefetch.get(0)));
            return arrayList;
        }
        if (i != 5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: yf.a
                public final Object invoke() {
                    return com.braze.triggers.actions.c.a(this.a);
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
                InAppMessageBase inAppMessageBase = this.g;
                key.put("data", inAppMessageBase != null ? inAppMessageBase.getKey() : null);
                key.put("type", "inapp");
                return key;
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    public static final String d(com.braze.triggers.events.b bVar) {
        return "Cannot perform triggered action for " + bVar + " due to deserialized in-app message being null";
    }

    public static final String a(c cVar) {
        InAppMessageBase inAppMessageBase = cVar.g;
        return "Failed to return remote paths to assets for type: " + (inAppMessageBase != null ? inAppMessageBase.getMessageType() : null);
    }

    public static final String a(JSONObject jSONObject) {
        return "Attempting to parse in-app message triggered action with JSON: " + JsonUtils.getPrettyPrintedString(jSONObject);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.triggers.actions.a
    public final void a(Context context, com.braze.events.e eVar, final com.braze.triggers.events.b bVar, long j) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eVar, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(bVar, "triggerEvent");
        try {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: yf.c
                public final Object invoke() {
                    return com.braze.triggers.actions.c.b(this.a);
                }
            }, 7, (Object) null);
            JSONObject jSONObject = this.h;
            if (jSONObject == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: yf.d
                    public final Object invoke() {
                        return com.braze.triggers.actions.c.c(bVar);
                    }
                }, 6, (Object) null);
                return;
            }
            InAppMessageBase inAppMessageBaseA = r.a(jSONObject, this.i);
            String strA = bVar.a();
            int i = com.braze.triggers.events.h.g;
            if (Intrinsics.areEqual(strA, "test")) {
                if (inAppMessageBaseA != null) {
                    inAppMessageBaseA.setTestSend(true);
                }
                this.h.put("is_test_send", true);
            }
            if (inAppMessageBaseA == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: yf.e
                    public final Object invoke() {
                        return com.braze.triggers.actions.c.d(bVar);
                    }
                }, 6, (Object) null);
                return;
            }
            inAppMessageBaseA.setLocalPrefetchedAssetPaths(MapsKt.toMap(this.f));
            inAppMessageBaseA.setExpirationTimestamp(j);
            ((com.braze.events.d) eVar).b(new m(bVar, this, inAppMessageBaseA, this.i.b), m.class);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: yf.f
                public final Object invoke() {
                    return com.braze.triggers.actions.c.f();
                }
            }, 4, (Object) null);
        }
    }
}
