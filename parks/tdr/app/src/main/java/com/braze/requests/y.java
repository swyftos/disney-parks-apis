package com.braze.requests;

import com.braze.events.internal.g0;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import com.disney.id.android.Guest;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class y extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.braze.triggers.actions.f f15095k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.braze.triggers.events.b f15096l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n f15097m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f15098n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f15099o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f15100p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.braze.triggers.actions.f f15101q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.braze.models.outgoing.k f15102r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(b3 b3Var, String str, com.braze.triggers.actions.f fVar, com.braze.triggers.events.b bVar, String str2) {
        super(new com.braze.requests.util.d(str + "template"), str2, b3Var, 8);
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(str, "urlBase");
        kotlin.jvm.internal.t.f(fVar, "templatedTriggeredAction");
        kotlin.jvm.internal.t.f(bVar, "triggerEvent");
        this.f15095k = fVar;
        this.f15096l = bVar;
        this.f15097m = n.TEMPLATE_REQUEST;
        this.f15098n = fVar.f();
        com.braze.triggers.config.c cVarD = fVar.d();
        int i5 = cVarD.f15427e;
        this.f15099o = i5 == -1 ? TimeUnit.SECONDS.toMillis(cVarD.f15426d + 30) : i5;
        this.f15100p = fVar.g();
        this.f15101q = fVar;
        this.f15102r = new com.braze.models.outgoing.j().a(str2).a();
    }

    public static final String l() {
        return "Experienced JSONException while retrieving parameters. Returning null.";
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
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trigger_id", this.f15098n);
            jSONObject.put("trigger_event_type", this.f15096l.a());
            com.braze.models.k kVar = ((com.braze.triggers.events.i) this.f15096l).f15449c;
            jSONObject.put(Guest.DATA, kVar != null ? ((com.braze.models.outgoing.event.b) kVar).getKey() : null);
            jSONObjectB.put("template", jSONObject);
            String str = this.f15102r.f14829a;
            if (str != null && str.length() != 0) {
                jSONObjectB.put("respond_with", this.f15102r.getKey());
            }
            return jSONObjectB;
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: X2.V
                public final Object invoke() {
                    return com.braze.requests.y.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.o
    public final n c() {
        return this.f15097m;
    }

    @Override // com.braze.requests.b
    public final String toString() {
        com.braze.triggers.actions.f fVar = this.f15095k;
        com.braze.triggers.events.b bVar = this.f15096l;
        return "TemplateRequest(templatedTriggeredAction=" + fVar + ", triggerEvent=" + bVar + ", triggerAnalyticsId='" + this.f15098n + "', templatePayloadExpirationTimestamp=" + this.f15100p + ", getTemplatedDataExpiration=" + (((com.braze.triggers.events.i) bVar).f15448b + this.f15099o) + "triggeredAction=" + this.f15101q + ")";
    }

    @Override // com.braze.requests.b, com.braze.requests.p
    public final void a(com.braze.events.e eVar, com.braze.events.e eVar2, com.braze.models.response.g gVar) {
        kotlin.jvm.internal.t.f(eVar, "internalPublisher");
        kotlin.jvm.internal.t.f(eVar2, "externalPublisher");
        kotlin.jvm.internal.t.f(gVar, "apiResponse");
        InAppMessageBase inAppMessageBase = gVar.f14856g;
        if (inAppMessageBase != null) {
            inAppMessageBase.setLocalPrefetchedAssetPaths(M.s(this.f15095k.f15403f));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.p
    public final void a(com.braze.events.e eVar, com.braze.events.e eVar2, com.braze.models.response.d dVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(eVar, "internalPublisher");
        kotlin.jvm.internal.t.f(eVar2, "externalPublisher");
        kotlin.jvm.internal.t.f(dVar, "responseError");
        super.a(eVar, eVar2, dVar);
        if (dVar instanceof com.braze.models.response.b) {
            ((com.braze.events.d) eVar).b(new g0(this.f15096l, this.f15095k), g0.class);
        }
    }
}
