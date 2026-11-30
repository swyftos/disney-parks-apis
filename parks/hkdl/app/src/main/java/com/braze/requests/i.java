package com.braze.requests;

import com.braze.events.internal.k;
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
public final class i extends b {
    public final m j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p1 p1Var, String str, String str2) {
        super(new com.braze.requests.util.c(str + "feature_flags/sync"), str2, p1Var);
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(str, "urlBase");
        this.j = m.FEATURE_FLAG_SYNC;
    }

    public static final String l() {
        return "Experienced JSONException while creating Feature Flags request. Returning null.";
    }

    public static final String m() {
        return "FeatureFlagsSyncRequest failed.";
    }

    public static final String n() {
        return "FeatureFlagsSyncRequest executed successfully.";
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
                return jSONObjectB;
            }
            return jSONObjectB;
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: rf.i0
                public final Object invoke() {
                    return com.braze.requests.i.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.n
    public final m c() {
        return this.j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.e eVar, com.braze.events.e eVar2, com.braze.models.response.g gVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(eVar, "internalPublisher");
        Intrinsics.checkNotNullParameter(eVar2, "externalPublisher");
        Intrinsics.checkNotNullParameter(gVar, "apiResponse");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: rf.h0
            public final Object invoke() {
                return com.braze.requests.i.n();
            }
        }, 7, (Object) null);
        ((com.braze.events.d) eVar).b(new k(this), k.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.e eVar, com.braze.events.e eVar2, com.braze.models.response.d dVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(eVar, "internalPublisher");
        Intrinsics.checkNotNullParameter(eVar2, "externalPublisher");
        Intrinsics.checkNotNullParameter(dVar, "responseError");
        super.a(eVar, eVar2, dVar);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: rf.j0
            public final Object invoke() {
                return com.braze.requests.i.m();
            }
        }, 6, (Object) null);
        ((com.braze.events.d) eVar).b(new com.braze.events.internal.j(), com.braze.events.internal.j.class);
    }

    @Override // com.braze.requests.b, com.braze.requests.n
    public final void a(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "existingHeaders");
        super.a(map);
        map.put("X-Braze-DataRequest", "true");
        map.put("X-Braze-FeatureFlagsRequest", "true");
    }
}
