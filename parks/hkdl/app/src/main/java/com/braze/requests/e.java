package com.braze.requests;

import com.braze.storage.p1;
import com.braze.support.BrazeLogger;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e extends b {
    public long j;
    public long k;
    public int l;
    public final m m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(p1 p1Var, String str, long j, long j2, String str2, int i) {
        super(new com.braze.requests.util.c(str + "content_cards/sync"), str2, p1Var);
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(str, "urlBase");
        this.j = j;
        this.k = j2;
        this.l = i;
        this.m = m.CONTENT_CARD_SYNC;
    }

    public static final String l() {
        return "Experienced JSONException while creating Content Cards request. Returning null.";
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
            jSONObjectB.put("last_full_sync_at", this.k);
            jSONObjectB.put("last_card_updated_at", this.j);
            String str = this.b;
            if (str != null && !StringsKt.isBlank(str)) {
                jSONObjectB.put("user_id", this.b);
                return jSONObjectB;
            }
            return jSONObjectB;
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: rf.b0
                public final Object invoke() {
                    return com.braze.requests.e.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.n
    public final m c() {
        return this.m;
    }

    @Override // com.braze.requests.b, com.braze.requests.n
    public final void a(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "existingHeaders");
        super.a(map);
        map.put("X-Braze-DataRequest", "true");
        map.put("X-Braze-ContentCardsRequest", "true");
        map.put("BRAZE-SYNC-RETRY-COUNT", String.valueOf(this.l));
    }
}
