package com.braze.requests;

import com.braze.models.k;
import com.braze.storage.p1;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class j extends b {
    public final k j;
    public final m k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p1 p1Var, String str, k kVar, String str2) {
        super(new com.braze.requests.util.c(str + "geofence/request"), str2, p1Var);
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(str, "urlBase");
        Intrinsics.checkNotNullParameter(kVar, "locationEvent");
        this.j = kVar;
        this.k = m.GEOFENCE_REFRESH;
    }

    public static final String l() {
        return "Experienced JSONException while creating geofence refresh request. Returning null.";
    }

    @Override // com.braze.requests.n
    public final boolean a() {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.n
    public final JSONObject b() throws NoWhenBranchMatchedException {
        JSONObject jSONObjectB = super.b();
        if (jSONObjectB == null) {
            return null;
        }
        try {
            jSONObjectB.put("location_event", ((com.braze.models.outgoing.event.b) this.j).getKey());
            return jSONObjectB;
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: rf.k0
                public final Object invoke() {
                    return com.braze.requests.j.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.n
    public final m c() {
        return this.k;
    }
}
