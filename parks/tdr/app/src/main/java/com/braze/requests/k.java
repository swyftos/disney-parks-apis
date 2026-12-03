package com.braze.requests;

import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.braze.models.k f15037k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n f15038l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(b3 b3Var, String str, com.braze.models.k kVar, String str2) {
        super(new com.braze.requests.util.d(str + "geofence/request"), str2, b3Var, 8);
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(str, "urlBase");
        kotlin.jvm.internal.t.f(kVar, "locationEvent");
        this.f15037k = kVar;
        this.f15038l = n.GEOFENCE_REFRESH;
    }

    public static final String l() {
        return "Experienced JSONException while creating geofence refresh request. Returning null.";
    }

    @Override // com.braze.requests.o
    public final boolean a() {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.o
    public final JSONObject b() throws NoWhenBranchMatchedException {
        JSONObject jSONObjectB = super.b();
        if (jSONObjectB == null) {
            return null;
        }
        try {
            jSONObjectB.put("location_event", ((com.braze.models.outgoing.event.b) this.f15037k).getKey());
            return jSONObjectB;
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: X2.K
                public final Object invoke() {
                    return com.braze.requests.k.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.o
    public final n c() {
        return this.f15038l;
    }
}
