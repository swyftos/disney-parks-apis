package com.braze.requests;

import com.braze.storage.p1;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class r extends b {
    public final ArrayList j;
    public final long k;
    public final List l;
    public final m m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(p1 p1Var, String str, String str2, ArrayList arrayList, long j, List list) {
        super(new com.braze.requests.util.c(str + "push/redeliver"), str2, p1Var);
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(str, "urlBase");
        Intrinsics.checkNotNullParameter(arrayList, "campaignIds");
        Intrinsics.checkNotNullParameter(list, "dedupeIds");
        this.j = arrayList;
        this.k = j;
        this.l = list;
        this.m = m.PUSH_REDELIVER;
    }

    public static final String l() {
        return "Experienced JSONException while creating PushMaxSendRequest. Returning null.";
    }

    public static final String m() {
        return "PushMaxSendRequest executed successfully.";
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
            String str = this.b;
            if (str != null && !StringsKt.isBlank(str)) {
                jSONObjectB.put("user_id", this.b);
            }
            jSONObjectB.put("campaign_ids", new JSONArray((Collection) this.j));
            jSONObjectB.put("last_sync_at", this.k);
            if (!this.l.isEmpty()) {
                jSONObjectB.put("dedupe_ids", new JSONArray((Collection) this.l));
            }
            return jSONObjectB;
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: rf.n0
                public final Object invoke() {
                    return com.braze.requests.r.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.n
    public final m c() {
        return this.m;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.e eVar, com.braze.events.e eVar2, com.braze.models.response.g gVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(eVar, "internalPublisher");
        Intrinsics.checkNotNullParameter(eVar2, "externalPublisher");
        Intrinsics.checkNotNullParameter(gVar, "apiResponse");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: rf.o0
            public final Object invoke() {
                return com.braze.requests.r.m();
            }
        }, 7, (Object) null);
        long j = gVar.m;
        if (j != -1) {
            ((com.braze.events.d) eVar).b(new com.braze.events.internal.p(j), com.braze.events.internal.p.class);
        }
    }
}
