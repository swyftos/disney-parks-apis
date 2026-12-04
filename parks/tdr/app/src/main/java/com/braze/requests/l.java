package com.braze.requests;

import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.braze.models.outgoing.event.b f15039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n f15040l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(b3 b3Var, String str, com.braze.models.outgoing.event.b bVar) {
        super(new com.braze.requests.util.d(str + "geofence/report"), (String) null, b3Var, 10);
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(str, "urlBase");
        kotlin.jvm.internal.t.f(bVar, "geofenceEvent");
        this.f15039k = bVar;
        this.f15040l = n.GEOFENCE_REPORT;
    }

    public static final String l() {
        return "Experienced JSONException while creating geofence report request.Returning null.";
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
            jSONObjectB.put("geofence_event", this.f15039k.getKey());
            return jSONObjectB;
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: X2.L
                public final Object invoke() {
                    return com.braze.requests.l.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.o
    public final n c() {
        return this.f15040l;
    }
}
