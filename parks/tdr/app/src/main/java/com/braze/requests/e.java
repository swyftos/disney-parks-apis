package com.braze.requests;

import com.braze.events.BrazeNetworkFailureEvent;
import com.braze.events.ContentCardsUpdatedEvent;
import com.braze.events.NoMatchingTriggerEvent;
import com.braze.events.internal.h0;
import com.braze.managers.d1;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.storage.b3;
import com.braze.storage.g1;
import com.braze.storage.i1;
import com.braze.storage.j1;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONObject;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.requests.framework.h f14960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.communication.e f14961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.braze.events.e f14962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.braze.events.e f14963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.braze.managers.r f14964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b3 f14965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.braze.storage.p f14966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.braze.requests.util.a f14967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.braze.requests.framework.c f14968i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f14969j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o f14970k;

    public e(com.braze.requests.framework.h hVar, com.braze.communication.e eVar, com.braze.events.e eVar2, com.braze.events.e eVar3, com.braze.managers.r rVar, b3 b3Var, com.braze.storage.p pVar, com.braze.requests.util.a aVar, com.braze.requests.framework.c cVar) {
        kotlin.jvm.internal.t.f(hVar, "requestInfo");
        kotlin.jvm.internal.t.f(eVar, "httpConnector");
        kotlin.jvm.internal.t.f(eVar2, "internalPublisher");
        kotlin.jvm.internal.t.f(eVar3, "externalPublisher");
        kotlin.jvm.internal.t.f(rVar, "brazeManager");
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorage");
        kotlin.jvm.internal.t.f(pVar, "contentCardsStorage");
        kotlin.jvm.internal.t.f(aVar, "endpointMetadataProvider");
        kotlin.jvm.internal.t.f(cVar, "requestDispatchCallback");
        this.f14960a = hVar;
        this.f14961b = eVar;
        this.f14962c = eVar2;
        this.f14963d = eVar3;
        this.f14964e = rVar;
        this.f14965f = b3Var;
        this.f14966g = pVar;
        this.f14967h = aVar;
        this.f14968i = cVar;
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip, deflate");
        map.put("Content-Type", "application/json");
        this.f14969j = map;
        o oVar = hVar.f15007a;
        this.f14970k = oVar;
        oVar.a(map);
    }

    public static final String b() {
        return "Experienced network communication exception processing API response. Sending network error event.";
    }

    public static final String d() {
        return "Api response was null, failing task.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.braze.models.response.a a() throws NoWhenBranchMatchedException {
        ((b) this.f14970k).f14948e = Long.valueOf(DateTimeUtils.nowInSeconds());
        final com.braze.requests.util.d dVarE = ((b) this.f14970k).e();
        JSONObject jSONObjectB = this.f14970k.b();
        if (jSONObjectB == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: X2.q
                public final Object invoke() {
                    return com.braze.requests.e.a(dVarE);
                }
            }, 6, (Object) null);
            return new com.braze.models.response.n(this.f14970k, new com.braze.communication.d(-1, (Map) null, 6));
        }
        com.braze.requests.util.a aVar = this.f14967h;
        aVar.getClass();
        kotlin.jvm.internal.t.f(dVarE, "target");
        String strB = com.braze.requests.util.a.b(dVarE.f15076a);
        long jA = aVar.f15068a.a(strB);
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        j1 j1Var = aVar.f15068a;
        j1Var.getClass();
        kotlin.jvm.internal.t.f(strB, "key");
        Xa.g.f((Ca.i) null, new i1(j1Var, strB, jNowInMilliseconds, null), 1, (Object) null);
        this.f14969j.put("X-Braze-Last-Req-Ms-Ago", String.valueOf(Math.min(jNowInMilliseconds - jA, 7200000L)));
        HashMap map = this.f14969j;
        com.braze.requests.util.a aVar2 = this.f14967h;
        aVar2.getClass();
        kotlin.jvm.internal.t.f(dVarE, "target");
        String strA = com.braze.requests.util.a.a(dVarE.f15076a);
        long jA2 = aVar2.f15068a.a(strA, 1L);
        j1 j1Var2 = aVar2.f15068a;
        j1Var2.getClass();
        kotlin.jvm.internal.t.f(strA, "key");
        Xa.g.f((Ca.i) null, new g1(j1Var2, strA, jA2 + 1, null), 1, (Object) null);
        map.put("X-Braze-Req-Attempt", String.valueOf(jA2));
        this.f14969j.put("X-Braze-Req-Tokens-Remaining", String.valueOf(this.f14960a.f15011e));
        Integer num = this.f14960a.f15012f;
        if (num != null) {
            this.f14969j.put("X-Braze-Ept-Req-Tokens-Remaining", String.valueOf(num.intValue()));
        }
        int i5 = com.braze.communication.c.f14262a;
        com.braze.communication.d dVarA = this.f14961b.a(dVarE, this.f14969j, jSONObjectB);
        if (dVarA.f14265c != null) {
            return new com.braze.models.response.g(this.f14970k, dVarA, this.f14964e);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) null, false, new Ka.a() { // from class: X2.r
            public final Object invoke() {
                return com.braze.requests.e.b();
            }
        }, 6, (Object) null);
        ((com.braze.events.d) this.f14963d).b(new BrazeNetworkFailureEvent(this.f14970k, dVarA), BrazeNetworkFailureEvent.class);
        return new com.braze.models.response.n(this.f14970k, dVarA);
    }

    public final void c() {
        com.braze.models.response.a aVarA = a();
        if (!(aVarA instanceof com.braze.models.response.g)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: X2.y
                public final Object invoke() {
                    return com.braze.requests.e.d();
                }
            }, 6, (Object) null);
            com.braze.models.response.f fVar = new com.braze.models.response.f(this.f14970k, aVarA.f14840a);
            this.f14970k.a(this.f14962c, this.f14963d, fVar);
            ((com.braze.events.d) this.f14962c).b(new com.braze.events.internal.f(this.f14970k), com.braze.events.internal.f.class);
            a(fVar);
            this.f14968i.a(aVarA);
            return;
        }
        com.braze.models.response.g gVar = (com.braze.models.response.g) aVarA;
        kotlin.jvm.internal.t.f(gVar, "apiResponse");
        com.braze.models.response.d dVar = gVar.f14853d;
        if (dVar == null) {
            com.braze.requests.util.a aVar = this.f14967h;
            com.braze.requests.util.d dVarE = ((b) this.f14970k).e();
            aVar.getClass();
            kotlin.jvm.internal.t.f(dVarE, "target");
            String strA = com.braze.requests.util.a.a(dVarE.f15076a);
            j1 j1Var = aVar.f15068a;
            j1Var.getClass();
            kotlin.jvm.internal.t.f(strA, "key");
            Xa.g.f((Ca.i) null, new g1(j1Var, strA, 1L, null), 1, (Object) null);
            this.f14970k.a(this.f14962c, this.f14963d, gVar);
            this.f14968i.a(gVar);
        } else {
            a(dVar);
            this.f14970k.a(this.f14962c, this.f14963d, gVar.f14853d);
            this.f14968i.a((com.braze.models.response.a) gVar);
        }
        a(gVar);
        if (gVar.f14853d instanceof com.braze.models.response.h) {
            ((com.braze.events.d) this.f14962c).b(new com.braze.events.internal.f(this.f14970k), com.braze.events.internal.f.class);
        } else {
            ((com.braze.events.d) this.f14962c).b(new com.braze.events.internal.g(this.f14970k), com.braze.events.internal.g.class);
        }
    }

    public static final String b(com.braze.models.response.d dVar) {
        return "Received server error from request: " + dVar.a();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(final ArrayList arrayList) throws NoWhenBranchMatchedException {
        if (arrayList != null) {
            d.a(arrayList, new Ka.a() { // from class: X2.x
                public final Object invoke() {
                    return com.braze.requests.e.b(this.f5145a, arrayList);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G b(e eVar, List list) throws NoWhenBranchMatchedException {
        ((com.braze.events.d) eVar.f14962c).b(new h0(list), h0.class);
        return G.a;
    }

    public static final String a(com.braze.requests.util.d dVar) {
        return "Could not parse request parameters for POST request to " + dVar + ", cancelling request.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.models.response.g gVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(gVar, "apiResponse");
        final String str = this.f14964e.f14698b;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: X2.A
            public final Object invoke() {
                return com.braze.requests.e.a(str);
            }
        }, 6, (Object) null);
        a(gVar.f14855f, str);
        a(gVar.f14858i);
        b(gVar.f14857h);
        a(gVar.f14859j);
        a(gVar.f14860k);
        a(gVar.f14856g, str);
        String str2 = gVar.f14861l;
        String str3 = gVar.f14862m;
        String str4 = gVar.f14863n;
        if (str2 != null && str3 != null && str4 != null) {
            ((com.braze.events.d) this.f14962c).b(new com.braze.events.internal.h(str2, str3, str4), com.braze.events.internal.h.class);
        }
        a(gVar.f14865p);
        d1 d1Var = gVar.f14866q;
        if (d1Var != null) {
            ((com.braze.events.d) this.f14962c).b(new com.braze.events.internal.t(d1Var), com.braze.events.internal.t.class);
        }
    }

    public static final String a(String str) {
        return "Processing server response payload for user with id: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.models.response.d dVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(dVar, "responseError");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: X2.z
            public final Object invoke() {
                return com.braze.requests.e.b(dVar);
            }
        }, 6, (Object) null);
        ((com.braze.events.d) this.f14962c).b(new com.braze.events.internal.x(dVar), com.braze.events.internal.x.class);
        o oVar = this.f14970k;
        if (oVar instanceof y) {
            com.braze.events.e eVar = this.f14963d;
            String strA = ((y) oVar).f15096l.a();
            kotlin.jvm.internal.t.e(strA, "getTriggerEventType(...)");
            ((com.braze.events.d) eVar).b(new NoMatchingTriggerEvent(strA), NoMatchingTriggerEvent.class);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.models.response.c cVar, final String str) throws NoWhenBranchMatchedException {
        if (cVar != null) {
            d.a(cVar, new Ka.a() { // from class: X2.s
                public final Object invoke() {
                    return com.braze.requests.e.a(this.f5134a, cVar, str);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G a(e eVar, com.braze.models.response.c cVar, String str) throws NoWhenBranchMatchedException {
        ContentCardsUpdatedEvent contentCardsUpdatedEventA = eVar.f14966g.a(cVar, str);
        if (contentCardsUpdatedEventA != null) {
            ((com.braze.events.d) eVar.f14963d).b(contentCardsUpdatedEventA, ContentCardsUpdatedEvent.class);
        }
        return G.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.models.response.m mVar) throws NoWhenBranchMatchedException {
        if (mVar != null) {
            d.a(mVar, new Ka.a() { // from class: X2.t
                public final Object invoke() {
                    return com.braze.requests.e.a(this.f5137a, mVar);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G a(e eVar, com.braze.models.response.m mVar) throws NoWhenBranchMatchedException {
        eVar.f14965f.a(mVar);
        ((com.braze.events.d) eVar.f14962c).b(new com.braze.events.internal.w(mVar), com.braze.events.internal.w.class);
        kotlin.jvm.internal.t.f(mVar, "serverConfig");
        d1 d1Var = new d1(mVar.f14911z, mVar.f14879B, mVar.f14878A, mVar.f14880C, mVar.f14881D, mVar.f14882E);
        ((com.braze.events.d) eVar.f14962c).b(new com.braze.events.internal.t(d1Var), com.braze.events.internal.t.class);
        return G.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final ArrayList arrayList) throws NoWhenBranchMatchedException {
        if (arrayList != null) {
            d.a(arrayList, new Ka.a() { // from class: X2.v
                public final Object invoke() {
                    return com.braze.requests.e.a(this.f5141a, arrayList);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G a(e eVar, List list) throws NoWhenBranchMatchedException {
        ((com.braze.events.d) eVar.f14962c).b(new com.braze.events.internal.l(list), com.braze.events.internal.l.class);
        return G.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final JSONArray jSONArray) throws NoWhenBranchMatchedException {
        if (jSONArray != null) {
            d.a(jSONArray, new Ka.a() { // from class: X2.w
                public final Object invoke() {
                    return com.braze.requests.e.a(this.f5143a, jSONArray);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G a(e eVar, JSONArray jSONArray) throws NoWhenBranchMatchedException {
        ((com.braze.events.d) eVar.f14962c).b(new com.braze.events.internal.i(jSONArray), com.braze.events.internal.i.class);
        return G.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final JSONObject jSONObject) throws NoWhenBranchMatchedException {
        if (jSONObject != null) {
            d.a(jSONObject, new Ka.a() { // from class: X2.u
                public final Object invoke() {
                    return com.braze.requests.e.a(this.f5139a, jSONObject);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G a(e eVar, JSONObject jSONObject) throws NoWhenBranchMatchedException {
        ((com.braze.events.d) eVar.f14962c).b(new com.braze.events.internal.a(jSONObject), com.braze.events.internal.a.class);
        return G.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final InAppMessageBase inAppMessageBase, final String str) throws NoWhenBranchMatchedException {
        if (inAppMessageBase != null) {
            d.a(inAppMessageBase, new Ka.a() { // from class: X2.p
                public final Object invoke() {
                    return com.braze.requests.e.a(this.f5130a, inAppMessageBase, str);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G a(e eVar, IInAppMessage iInAppMessage, String str) throws NoWhenBranchMatchedException {
        o oVar = eVar.f14970k;
        if (oVar instanceof y) {
            iInAppMessage.setExpirationTimestamp(((y) oVar).f15100p);
            com.braze.events.e eVar2 = eVar.f14962c;
            y yVar = (y) eVar.f14970k;
            ((com.braze.events.d) eVar2).b(new com.braze.events.internal.m(yVar.f15096l, yVar.f15101q, iInAppMessage, str), com.braze.events.internal.m.class);
        }
        return G.a;
    }
}
