package com.braze.requests;

import com.braze.events.internal.g0;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.models.outgoing.k;
import com.braze.storage.p1;
import com.braze.support.BrazeLogger;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class x extends b {
    public final com.braze.triggers.actions.f j;
    public final com.braze.triggers.events.b k;
    public final m l;
    public final String m;
    public final long n;
    public final long o;
    public final com.braze.triggers.actions.f p;
    public final k q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(p1 p1Var, String str, com.braze.triggers.actions.f fVar, com.braze.triggers.events.b bVar, String str2) {
        super(new com.braze.requests.util.c(str + "template"), str2, p1Var);
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(str, "urlBase");
        Intrinsics.checkNotNullParameter(fVar, "templatedTriggeredAction");
        Intrinsics.checkNotNullParameter(bVar, "triggerEvent");
        this.j = fVar;
        this.k = bVar;
        this.l = m.TEMPLATE_REQUEST;
        this.m = fVar.e();
        com.braze.triggers.config.c cVarC = fVar.c();
        int i = cVarC.e;
        this.n = i == -1 ? TimeUnit.SECONDS.toMillis(cVarC.d + 30) : i;
        this.o = fVar.f();
        this.p = fVar;
        this.q = new com.braze.models.outgoing.j().a(str2).a();
    }

    public static final String l() {
        return "Experienced JSONException while retrieving parameters. Returning null.";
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
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trigger_id", this.m);
            jSONObject.put("trigger_event_type", this.k.a());
            com.braze.models.k kVar = ((com.braze.triggers.events.i) this.k).c;
            jSONObject.put("data", kVar != null ? ((com.braze.models.outgoing.event.b) kVar).getKey() : null);
            jSONObjectB.put("template", jSONObject);
            String str = this.q.a;
            if (str != null && str.length() != 0) {
                jSONObjectB.put("respond_with", this.q.getKey());
            }
            return jSONObjectB;
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: rf.t0
                public final Object invoke() {
                    return com.braze.requests.x.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.n
    public final m c() {
        return this.l;
    }

    @Override // com.braze.requests.b
    public final String toString() {
        com.braze.triggers.actions.f fVar = this.j;
        com.braze.triggers.events.b bVar = this.k;
        return "TemplateRequest(templatedTriggeredAction=" + fVar + ", triggerEvent=" + bVar + ", triggerAnalyticsId='" + this.m + "', templatePayloadExpirationTimestamp=" + this.o + ", getTemplatedDataExpiration=" + (((com.braze.triggers.events.i) bVar).b + this.n) + "triggeredAction=" + this.p + ")";
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.e eVar, com.braze.events.e eVar2, com.braze.models.response.g gVar) {
        Intrinsics.checkNotNullParameter(eVar, "internalPublisher");
        Intrinsics.checkNotNullParameter(eVar2, "externalPublisher");
        Intrinsics.checkNotNullParameter(gVar, "apiResponse");
        InAppMessageBase inAppMessageBase = gVar.g;
        if (inAppMessageBase != null) {
            inAppMessageBase.setLocalPrefetchedAssetPaths(MapsKt.toMap(this.j.f));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.e eVar, com.braze.events.e eVar2, com.braze.models.response.d dVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(eVar, "internalPublisher");
        Intrinsics.checkNotNullParameter(eVar2, "externalPublisher");
        Intrinsics.checkNotNullParameter(dVar, "responseError");
        super.a(eVar, eVar2, dVar);
        if (dVar instanceof com.braze.models.response.b) {
            ((com.braze.events.d) eVar).b(new g0(this.k, this.j), g0.class);
        }
    }
}
