package com.braze.requests;

import com.braze.events.BrazeNetworkFailureEvent;
import com.braze.events.ContentCardsUpdatedEvent;
import com.braze.events.NoMatchingTriggerEvent;
import com.braze.events.internal.h0;
import com.braze.managers.y0;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.storage.p1;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d {
    public final com.braze.requests.framework.h a;
    public final com.braze.communication.e b;
    public final com.braze.events.e c;
    public final com.braze.events.e d;
    public final com.braze.managers.q e;
    public final p1 f;
    public final com.braze.storage.l g;
    public final com.braze.requests.util.a h;
    public final com.braze.requests.framework.c i;
    public final HashMap j;
    public final n k;

    public d(com.braze.requests.framework.h hVar, com.braze.communication.e eVar, com.braze.events.e eVar2, com.braze.events.e eVar3, com.braze.managers.q qVar, p1 p1Var, com.braze.storage.l lVar, com.braze.requests.util.a aVar, com.braze.requests.framework.c cVar) {
        Intrinsics.checkNotNullParameter(hVar, "requestInfo");
        Intrinsics.checkNotNullParameter(eVar, "httpConnector");
        Intrinsics.checkNotNullParameter(eVar2, "internalPublisher");
        Intrinsics.checkNotNullParameter(eVar3, "externalPublisher");
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorage");
        Intrinsics.checkNotNullParameter(lVar, "contentCardsStorage");
        Intrinsics.checkNotNullParameter(aVar, "endpointMetadataProvider");
        Intrinsics.checkNotNullParameter(cVar, "requestDispatchCallback");
        this.a = hVar;
        this.b = eVar;
        this.c = eVar2;
        this.d = eVar3;
        this.e = qVar;
        this.f = p1Var;
        this.g = lVar;
        this.h = aVar;
        this.i = cVar;
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip, deflate");
        map.put("Content-Type", "application/json");
        this.j = map;
        n nVar = hVar.a;
        this.k = nVar;
        nVar.a(map);
    }

    public static final String b() {
        return "Experienced network communication exception processing API response. Sending network error event.";
    }

    public static final String d() {
        return "Api response was null, failing task.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.braze.models.response.a a() throws NoWhenBranchMatchedException {
        ((b) this.k).d = Long.valueOf(DateTimeUtils.nowInSeconds());
        final com.braze.requests.util.c cVarE = ((b) this.k).e();
        JSONObject jSONObjectB = this.k.b();
        if (jSONObjectB == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: rf.u
                public final Object invoke() {
                    return com.braze.requests.d.a(cVarE);
                }
            }, 6, (Object) null);
            return new com.braze.models.response.n(this.k, new com.braze.communication.d(-1, (Map) null, 6));
        }
        this.j.put("X-Braze-Last-Req-Ms-Ago", String.valueOf(this.h.a(cVarE)));
        this.j.put("X-Braze-Req-Attempt", String.valueOf(this.h.b(cVarE)));
        this.j.put("X-Braze-Req-Tokens-Remaining", String.valueOf(this.a.e));
        Integer num = this.a.f;
        if (num != null) {
            this.j.put("X-Braze-Ept-Req-Tokens-Remaining", String.valueOf(num.intValue()));
        }
        int i = com.braze.communication.c.a;
        com.braze.communication.d dVarA = this.b.a(cVarE, this.j, jSONObjectB);
        if (dVarA.c != null) {
            return new com.braze.models.response.g(this.k, dVarA, this.e);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) null, false, new Function0() { // from class: rf.v
            public final Object invoke() {
                return com.braze.requests.d.b();
            }
        }, 6, (Object) null);
        ((com.braze.events.d) this.d).b(new BrazeNetworkFailureEvent(this.k, dVarA), BrazeNetworkFailureEvent.class);
        return new com.braze.models.response.n(this.k, dVarA);
    }

    public final void c() {
        com.braze.models.response.a aVarA = a();
        if (!(aVarA instanceof com.braze.models.response.g)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: rf.p
                public final Object invoke() {
                    return com.braze.requests.d.d();
                }
            }, 6, (Object) null);
            com.braze.models.response.f fVar = new com.braze.models.response.f(this.k, aVarA.a);
            this.k.a(this.c, this.d, fVar);
            ((com.braze.events.d) this.c).b(new com.braze.events.internal.f(this.k), com.braze.events.internal.f.class);
            a(fVar);
            this.i.a(aVarA);
            return;
        }
        com.braze.models.response.g gVar = (com.braze.models.response.g) aVarA;
        Intrinsics.checkNotNullParameter(gVar, "apiResponse");
        com.braze.models.response.d dVar = gVar.d;
        if (dVar == null) {
            this.h.c(((b) this.k).e());
            this.k.a(this.c, this.d, gVar);
            this.i.a(gVar);
        } else {
            a(dVar);
            this.k.a(this.c, this.d, gVar.d);
            this.i.a((com.braze.models.response.a) gVar);
        }
        a(gVar);
        if (gVar.d instanceof com.braze.models.response.h) {
            ((com.braze.events.d) this.c).b(new com.braze.events.internal.f(this.k), com.braze.events.internal.f.class);
        } else {
            ((com.braze.events.d) this.c).b(new com.braze.events.internal.g(this.k), com.braze.events.internal.g.class);
        }
    }

    public static final String b(com.braze.models.response.d dVar) {
        return "Received server error from request: " + dVar.a();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(final ArrayList arrayList) throws NoWhenBranchMatchedException {
        if (arrayList != null) {
            c.a(arrayList, new Function0() { // from class: rf.x
                public final Object invoke() {
                    return com.braze.requests.d.b(this.a, arrayList);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit b(d dVar, List list) throws NoWhenBranchMatchedException {
        ((com.braze.events.d) dVar.c).b(new h0(list), h0.class);
        return Unit.INSTANCE;
    }

    public static final String a(com.braze.requests.util.c cVar) {
        return "Could not parse request parameters for POST request to " + cVar + ", cancelling request.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.models.response.g gVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(gVar, "apiResponse");
        final String str = this.e.b;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: rf.t
            public final Object invoke() {
                return com.braze.requests.d.a(str);
            }
        }, 6, (Object) null);
        a(gVar.f, str);
        a(gVar.i);
        b(gVar.h);
        a(gVar.j);
        a(gVar.k);
        a(gVar.g, str);
        String str2 = gVar.l;
        if (str2 != null) {
            ((com.braze.events.d) this.c).b(new com.braze.events.internal.h(str2), com.braze.events.internal.h.class);
        }
        a(gVar.n);
        y0 y0Var = gVar.o;
        if (y0Var != null) {
            ((com.braze.events.d) this.c).b(new com.braze.events.internal.t(y0Var), com.braze.events.internal.t.class);
        }
    }

    public static final String a(String str) {
        return "Processing server response payload for user with id: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.models.response.d dVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(dVar, "responseError");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: rf.s
            public final Object invoke() {
                return com.braze.requests.d.b(dVar);
            }
        }, 6, (Object) null);
        ((com.braze.events.d) this.c).b(new com.braze.events.internal.x(dVar), com.braze.events.internal.x.class);
        n nVar = this.k;
        if (nVar instanceof x) {
            com.braze.events.e eVar = this.d;
            String strA = ((x) nVar).k.a();
            Intrinsics.checkNotNullExpressionValue(strA, "getTriggerEventType(...)");
            ((com.braze.events.d) eVar).b(new NoMatchingTriggerEvent(strA), NoMatchingTriggerEvent.class);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.models.response.c cVar, final String str) throws NoWhenBranchMatchedException {
        if (cVar != null) {
            c.a(cVar, new Function0() { // from class: rf.a0
                public final Object invoke() {
                    return com.braze.requests.d.a(this.a, cVar, str);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit a(d dVar, com.braze.models.response.c cVar, String str) throws NoWhenBranchMatchedException {
        ContentCardsUpdatedEvent contentCardsUpdatedEventA = dVar.g.a(cVar, str);
        if (contentCardsUpdatedEventA != null) {
            ((com.braze.events.d) dVar.d).b(contentCardsUpdatedEventA, ContentCardsUpdatedEvent.class);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.models.response.m mVar) throws NoWhenBranchMatchedException {
        if (mVar != null) {
            c.a(mVar, new Function0() { // from class: rf.z
                public final Object invoke() {
                    return com.braze.requests.d.a(this.a, mVar);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit a(d dVar, com.braze.models.response.m mVar) throws NoWhenBranchMatchedException {
        dVar.f.a(mVar);
        ((com.braze.events.d) dVar.c).b(new com.braze.events.internal.w(mVar), com.braze.events.internal.w.class);
        Intrinsics.checkNotNullParameter(mVar, "serverConfig");
        y0 y0Var = new y0(mVar.y, mVar.A, mVar.z, mVar.B, mVar.C, mVar.D);
        ((com.braze.events.d) dVar.c).b(new com.braze.events.internal.t(y0Var), com.braze.events.internal.t.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final ArrayList arrayList) throws NoWhenBranchMatchedException {
        if (arrayList != null) {
            c.a(arrayList, new Function0() { // from class: rf.r
                public final Object invoke() {
                    return com.braze.requests.d.a(this.a, arrayList);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit a(d dVar, List list) throws NoWhenBranchMatchedException {
        ((com.braze.events.d) dVar.c).b(new com.braze.events.internal.l(list), com.braze.events.internal.l.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final JSONArray jSONArray) throws NoWhenBranchMatchedException {
        if (jSONArray != null) {
            c.a(jSONArray, new Function0() { // from class: rf.y
                public final Object invoke() {
                    return com.braze.requests.d.a(this.a, jSONArray);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit a(d dVar, JSONArray jSONArray) throws NoWhenBranchMatchedException {
        ((com.braze.events.d) dVar.c).b(new com.braze.events.internal.i(jSONArray), com.braze.events.internal.i.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final JSONObject jSONObject) throws NoWhenBranchMatchedException {
        if (jSONObject != null) {
            c.a(jSONObject, new Function0() { // from class: rf.w
                public final Object invoke() {
                    return com.braze.requests.d.a(this.a, jSONObject);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit a(d dVar, JSONObject jSONObject) throws NoWhenBranchMatchedException {
        ((com.braze.events.d) dVar.c).b(new com.braze.events.internal.a(jSONObject), com.braze.events.internal.a.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final InAppMessageBase inAppMessageBase, final String str) throws NoWhenBranchMatchedException {
        if (inAppMessageBase != null) {
            c.a(inAppMessageBase, new Function0() { // from class: rf.q
                public final Object invoke() {
                    return com.braze.requests.d.a(this.a, inAppMessageBase, str);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit a(d dVar, IInAppMessage iInAppMessage, String str) throws NoWhenBranchMatchedException {
        n nVar = dVar.k;
        if (nVar instanceof x) {
            iInAppMessage.setExpirationTimestamp(((x) nVar).o);
            com.braze.events.e eVar = dVar.c;
            x xVar = (x) dVar.k;
            ((com.braze.events.d) eVar).b(new com.braze.events.internal.m(xVar.k, xVar.p, iInAppMessage, str), com.braze.events.internal.m.class);
        }
        return Unit.INSTANCE;
    }
}
