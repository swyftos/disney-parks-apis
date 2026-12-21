package com.braze.requests;

import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f24449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f24450l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f24451m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final n f24452n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(b3 serverConfigStorageProvider, String urlBase, long j10, long j11, String str, int i10, c requestInitiatedBy) {
        super(new com.braze.requests.util.d(urlBase + "content_cards/sync"), str, serverConfigStorageProvider, requestInitiatedBy);
        C4448t.f(serverConfigStorageProvider, "serverConfigStorageProvider");
        C4448t.f(urlBase, "urlBase");
        C4448t.f(requestInitiatedBy, "requestInitiatedBy");
        this.f24449k = j10;
        this.f24450l = j11;
        this.f24451m = i10;
        this.f24452n = n.CONTENT_CARD_SYNC;
    }

    public static final String l() {
        return "Experienced JSONException while creating Content Cards request. Returning null.";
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
            jSONObjectB.put("last_full_sync_at", this.f24450l);
            jSONObjectB.put("last_card_updated_at", this.f24449k);
            String str = this.f24423b;
            if (str != null && !Ua.s.i0(str)) {
                jSONObjectB.put("user_id", this.f24423b);
                return jSONObjectB;
            }
            return jSONObjectB;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e10, false, new Ka.a() { // from class: W2.B
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.f.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.o
    public final n c() {
        return this.f24452n;
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(HashMap existingHeaders) {
        C4448t.f(existingHeaders, "existingHeaders");
        super.a(existingHeaders);
        existingHeaders.put("X-Braze-DataRequest", "true");
        existingHeaders.put("X-Braze-ContentCardsRequest", "true");
        existingHeaders.put("BRAZE-SYNC-RETRY-COUNT", String.valueOf(this.f24451m));
    }
}
