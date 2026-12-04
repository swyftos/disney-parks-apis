package com.braze.requests;

import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f15060k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f15061l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f15062m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final n f15063n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(b3 b3Var, String str, String str2, ArrayList arrayList, long j5, List list) {
        super(new com.braze.requests.util.d(str + "push/redeliver"), str2, b3Var, 8);
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(str, "urlBase");
        kotlin.jvm.internal.t.f(arrayList, "campaignIds");
        kotlin.jvm.internal.t.f(list, "dedupeIds");
        this.f15060k = arrayList;
        this.f15061l = j5;
        this.f15062m = list;
        this.f15063n = n.PUSH_REDELIVER;
    }

    public static final String l() {
        return "Experienced JSONException while creating PushMaxSendRequest. Returning null.";
    }

    public static final String m() {
        return "PushMaxSendRequest executed successfully.";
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
            String str = this.f14945b;
            if (str != null && !Ua.s.i0(str)) {
                jSONObjectB.put("user_id", this.f14945b);
            }
            jSONObjectB.put("campaign_ids", new JSONArray((Collection) this.f15060k));
            jSONObjectB.put("last_sync_at", this.f15061l);
            if (!this.f15062m.isEmpty()) {
                jSONObjectB.put("dedupe_ids", new JSONArray((Collection) this.f15062m));
            }
            return jSONObjectB;
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: X2.O
                public final Object invoke() {
                    return com.braze.requests.s.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.o
    public final n c() {
        return this.f15063n;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.p
    public final void a(com.braze.events.e eVar, com.braze.events.e eVar2, com.braze.models.response.g gVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(eVar, "internalPublisher");
        kotlin.jvm.internal.t.f(eVar2, "externalPublisher");
        kotlin.jvm.internal.t.f(gVar, "apiResponse");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: X2.P
            public final Object invoke() {
                return com.braze.requests.s.m();
            }
        }, 7, (Object) null);
        long j5 = gVar.f14864o;
        if (j5 != -1) {
            ((com.braze.events.d) eVar).b(new com.braze.events.internal.p(j5), com.braze.events.internal.p.class);
        }
    }
}
