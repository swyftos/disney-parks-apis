package com.braze.requests;

import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f14971k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f14972l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f14973m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final n f14974n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(b3 b3Var, String str, long j5, long j6, String str2, int i5, c cVar) {
        super(new com.braze.requests.util.d(str + "content_cards/sync"), str2, b3Var, cVar);
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(str, "urlBase");
        kotlin.jvm.internal.t.f(cVar, "requestInitiatedBy");
        this.f14971k = j5;
        this.f14972l = j6;
        this.f14973m = i5;
        this.f14974n = n.CONTENT_CARD_SYNC;
    }

    public static final String l() {
        return "Experienced JSONException while creating Content Cards request. Returning null.";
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
            jSONObjectB.put("last_full_sync_at", this.f14972l);
            jSONObjectB.put("last_card_updated_at", this.f14971k);
            String str = this.f14945b;
            if (str != null && !Ua.s.i0(str)) {
                jSONObjectB.put("user_id", this.f14945b);
                return jSONObjectB;
            }
            return jSONObjectB;
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: X2.B
                public final Object invoke() {
                    return com.braze.requests.f.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.o
    public final n c() {
        return this.f14974n;
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(HashMap map) {
        kotlin.jvm.internal.t.f(map, "existingHeaders");
        super.a(map);
        map.put("X-Braze-DataRequest", "true");
        map.put("X-Braze-ContentCardsRequest", "true");
        map.put("BRAZE-SYNC-RETRY-COUNT", String.valueOf(this.f14973m));
    }
}
