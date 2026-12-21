package com.braze.requests;

import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n f24511k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(b3 serverConfigStorageProvider, String urlBase, String str) {
        super(new com.braze.requests.util.d(urlBase + "dust/config"), str, serverConfigStorageProvider, 8);
        C4448t.f(serverConfigStorageProvider, "serverConfigStorageProvider");
        C4448t.f(urlBase, "urlBase");
        this.f24511k = n.DUST_CONFIG;
    }

    public static final String l() {
        return "Experienced JSONException while creating DUST config request. Returning null.";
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
            String str = this.f24423b;
            if (str != null && !Ua.s.i0(str)) {
                jSONObjectB.put("user_id", this.f24423b);
                return jSONObjectB;
            }
            return jSONObjectB;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e10, false, new Ka.a() { // from class: W2.F
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.h.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.o
    public final n c() {
        return this.f24511k;
    }
}
