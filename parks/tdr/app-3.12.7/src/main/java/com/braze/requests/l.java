package com.braze.requests;

import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.braze.models.outgoing.event.b f24517k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n f24518l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(b3 serverConfigStorageProvider, String urlBase, com.braze.models.outgoing.event.b geofenceEvent) {
        super(new com.braze.requests.util.d(urlBase + "geofence/report"), (String) null, serverConfigStorageProvider, 10);
        C4448t.f(serverConfigStorageProvider, "serverConfigStorageProvider");
        C4448t.f(urlBase, "urlBase");
        C4448t.f(geofenceEvent, "geofenceEvent");
        this.f24517k = geofenceEvent;
        this.f24518l = n.GEOFENCE_REPORT;
    }

    public static final String l() {
        return "Experienced JSONException while creating geofence report request.Returning null.";
    }

    @Override // com.braze.requests.o
    public final boolean a() {
        return false;
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final JSONObject b() {
        JSONObject jSONObjectB = super.b();
        if (jSONObjectB == null) {
            return null;
        }
        try {
            jSONObjectB.put("geofence_event", this.f24517k.getKey());
            return jSONObjectB;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e10, false, new Ka.a() { // from class: W2.L
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.l.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.o
    public final n c() {
        return this.f24518l;
    }
}
