package com.braze.requests.framework;

import Ka.l;
import Ua.s;
import Xa.L;
import Xa.Q;
import Xa.w0;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IEventSubscriber;
import com.braze.events.internal.o;
import com.braze.managers.j1;
import com.braze.models.outgoing.k;
import com.braze.requests.n;
import com.braze.requests.v;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f14991n = BrazeLogger.getBrazeLogTag((Class<?>) g.class);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final long f14992o = TimeUnit.HOURS.toMillis(1);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final long f14993p = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.dispatch.h f14994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f14995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f14997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f14998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Q f14999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ReentrantLock f15000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f15001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f15002i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f15003j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f15004k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.braze.requests.util.f f15005l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.braze.enums.e f15006m;

    public g(com.braze.dispatch.h hVar, v vVar, boolean z4, boolean z5) {
        t.f(hVar, "dispatchDataProvider");
        t.f(vVar, "requestExecutor");
        this.f14994a = hVar;
        this.f14995b = vVar;
        this.f14996c = z4;
        this.f14997d = z5;
        this.f14998e = new LinkedHashMap();
        this.f15000g = new ReentrantLock();
        this.f15002i = -1L;
        this.f15003j = -1L;
        this.f15004k = new AtomicInteger(0);
        this.f15005l = new com.braze.requests.util.f(hVar.f14352a.f14656o.n(), hVar.f14352a.f14656o.o(), com.braze.requests.util.e.a(hVar, "com.braze.requestframework.tokenbucket", ""));
        this.f15006m = com.braze.enums.e.GOOD;
        hVar.f14352a.f14655n.c(com.braze.events.internal.dispatchmanager.c.class, new IEventSubscriber() { // from class: Y2.s
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.requests.framework.g.a(this.f5371a, (com.braze.events.internal.dispatchmanager.c) obj);
            }
        });
        hVar.f14352a.f14655n.c(o.class, new IEventSubscriber() { // from class: Y2.x
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.requests.framework.g.a(this.f5378a, (com.braze.events.internal.o) obj);
            }
        });
    }

    public static final void a(g gVar, com.braze.events.internal.dispatchmanager.c cVar) {
        t.f(cVar, "<destruct>");
        com.braze.events.internal.dispatchmanager.b bVar = cVar.f14458a;
        com.braze.requests.o oVar = cVar.f14461d;
        ReentrantLock reentrantLock = gVar.f15000g;
        reentrantLock.lock();
        try {
            if (bVar == com.braze.events.internal.dispatchmanager.b.ADD_REQUEST && oVar != null) {
                gVar.a(oVar);
            }
            G g5 = G.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String b() {
        return "Starting request sweeper job.";
    }

    public static final String e() {
        return "Skipping request sending due to lacking a global request rate limiting token.";
    }

    public static final String f() {
        return "Skipping request sending due to lacking an endpoint request rate limiting token.";
    }

    public static final String h() {
        return "Got call to shutdown request framework";
    }

    public static final String j() {
        return "Kicking off request framework.";
    }

    public final AtomicInteger c() {
        return this.f15004k;
    }

    public final String d() {
        return this.f15001h;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void g() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f14991n, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Y2.D
            public final Object invoke() {
                return com.braze.requests.framework.g.h();
            }
        }, 14, (Object) null);
        Q q5 = this.f14999f;
        if (q5 != null) {
            w0.a.a(q5, (CancellationException) null, 1, (Object) null);
        }
        j1 j1Var = this.f14994a.f14352a;
        com.braze.requests.g gVar = new com.braze.requests.g(j1Var.f14656o, j1Var.f14643b.getBaseUrlForRequests(), new k(null, null, null));
        this.f14994a.a((com.braze.requests.o) gVar);
        long jNowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
        a(jNowInMillisecondsSystemClock, gVar, new h(gVar, jNowInMillisecondsSystemClock, jNowInMillisecondsSystemClock), new f(), false);
    }

    public final void i() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Y2.y
            public final Object invoke() {
                return com.braze.requests.framework.g.j();
            }
        }, 7, (Object) null);
        a();
    }

    public static final String b(long j5, h hVar) {
        return "Running at " + j5 + " for request " + hVar.a(j5);
    }

    public static final String b(g gVar, long j5) {
        return gVar.b(j5);
    }

    public final String b(final long j5) {
        LinkedHashMap linkedHashMap = this.f14998e;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((b) ((Map.Entry) it.next()).getValue());
        }
        String strV0 = q.v0(arrayList, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new l() { // from class: Y2.C
            public final Object invoke(Object obj) {
                return com.braze.requests.framework.g.b(j5, (com.braze.requests.framework.b) obj);
            }
        }, 30, (Object) null);
        return s.l("RequestFramework->\n            |mockAllNetworkRequests=" + this.f14996c + "\n            |lastSdkAuthFailedToken=" + this.f15001h + "\n            |lastSdkAuthFailureAt=" + (this.f15002i - j5) + "\n            |sdkAuthFailureBackoffUntil=" + (this.f15003j - j5) + "\n            |invalidApiKeyErrorCounter=" + this.f15004k.get() + "\n            |globalRequestRateLimiter=" + this.f15005l + "\n            |lastNetworkLevel=" + this.f15006m + "\n            |currentSdkAuthToken=" + this.f14994a.f14352a.f14663v.a() + "\n            |endpointQueues=\n            | \n            |" + strV0 + "\n            |  \n            |\n        ", (String) null, 1, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(long j5, b bVar) throws NoWhenBranchMatchedException {
        t.f(bVar, "queue");
        if (j5 <= bVar.f14981f) {
            return;
        }
        bVar.b(j5);
        ArrayList arrayList = bVar.f14980e;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            h hVar = (h) obj;
            if (hVar.f15010d.a() && j5 >= hVar.f15008b) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            a(j5, bVar, (h) it.next());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(g gVar, final o oVar) throws NoWhenBranchMatchedException {
        t.f(oVar, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f14991n, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Y2.B
            public final Object invoke() {
                return com.braze.requests.framework.g.a(oVar);
            }
        }, 14, (Object) null);
        gVar.f15006m = oVar.f14482b;
    }

    public static final String a(o oVar) {
        return "Got network change event: " + oVar;
    }

    public static final CharSequence b(long j5, b bVar) {
        t.f(bVar, "it");
        return bVar.d(j5);
    }

    public static void a(g gVar) {
        long jNowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
        ReentrantLock reentrantLock = gVar.f15000g;
        reentrantLock.lock();
        try {
            if ((!gVar.f14997d || gVar.f15006m != com.braze.enums.e.NONE) && ((gVar.f15001h == null || jNowInMillisecondsSystemClock >= gVar.f15003j || !t.a(gVar.f14994a.f14352a.f14663v.a(), gVar.f15001h)) && gVar.a(jNowInMillisecondsSystemClock))) {
                Iterator it = gVar.f14998e.entrySet().iterator();
                while (it.hasNext()) {
                    gVar.a(jNowInMillisecondsSystemClock, (b) ((Map.Entry) it.next()).getValue());
                }
            }
            G g5 = G.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a() throws NoWhenBranchMatchedException {
        Q q5 = this.f14999f;
        if (q5 == null || !q5.a()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: Y2.A
                public final Object invoke() {
                    return com.braze.requests.framework.g.b();
                }
            }, 6, (Object) null);
            Q qB = Xa.g.b(BrazeCoroutineScope.INSTANCE, (Ca.i) null, L.b, new d(this, null), 1, (Object) null);
            this.f14999f = qB;
            if (qB != null) {
                qB.start();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final long j5, b bVar, final h hVar) throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, this, (BrazeLogger.Priority) null, (Throwable) null, bVar.c(), new Ka.a() { // from class: Y2.F
            public final Object invoke() {
                return com.braze.requests.framework.g.b(j5, hVar);
            }
        }, 3, (Object) null);
        if (!a(j5)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Y2.t
                public final Object invoke() {
                    return com.braze.requests.framework.g.e();
                }
            }, 7, (Object) null);
            return;
        }
        com.braze.requests.util.f fVarB = bVar.b();
        if (fVarB == null || fVarB.a(j5) >= 1.0d) {
            com.braze.requests.o oVarA = this.f14994a.a(hVar.f15007a);
            t.f(bVar, "queue");
            t.f(hVar, "requestInfo");
            e eVar = new e(this, hVar, bVar);
            hVar.a(j5, i.IN_FLIGHT);
            com.braze.requests.util.f fVarB2 = bVar.b();
            Integer numValueOf = fVarB2 == null ? null : Integer.valueOf((int) fVarB2.a(j5));
            hVar.f15012f = numValueOf != null ? Integer.valueOf(Pa.f.c(numValueOf.intValue() - 1, 0)) : null;
            hVar.f15011e = Pa.f.c(((int) this.f15005l.a(j5)) - 1, 0);
            if (a(j5, oVarA, hVar, eVar, false)) {
                return;
            }
            a(j5, hVar);
            bVar.a(j5, hVar);
            return;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Y2.u
            public final Object invoke() {
                return com.braze.requests.framework.g.f();
            }
        }, 7, (Object) null);
        com.braze.requests.util.f fVarB3 = bVar.b();
        hVar.f15008b = (fVarB3 != null ? fVarB3.b() : 0L) + j5;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final long j5, com.braze.requests.o oVar, final h hVar, c cVar, boolean z4) throws NoWhenBranchMatchedException {
        com.braze.requests.q qVar;
        final boolean z5 = oVar.a() || this.f14996c;
        if (z5) {
            qVar = this.f14994a.f14352a.f14639E;
        } else {
            qVar = this.f14995b;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, true, new Ka.a() { // from class: Y2.E
            public final Object invoke() {
                return com.braze.requests.framework.g.a(z5, hVar, j5);
            }
        }, 3, (Object) null);
        qVar.a(hVar, cVar, z4);
        return z5;
    }

    public static final String a(boolean z4, h hVar, long j5) {
        return "Running on " + (z4 ? "no-op" : "network") + " executor for " + hVar.a(j5);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.requests.o oVar) throws NoWhenBranchMatchedException {
        b aVar;
        t.f(oVar, "request");
        n nVarC = oVar.c();
        if (!this.f14998e.containsKey(nVarC)) {
            int iOrdinal = nVarC.ordinal();
            if (iOrdinal == 0) {
                aVar = new com.braze.requests.framework.queue.a(this.f14994a);
            } else if (iOrdinal == 1) {
                aVar = new com.braze.requests.framework.queue.f(this.f14994a);
            } else if (iOrdinal == 2) {
                aVar = new com.braze.requests.framework.queue.c(this.f14994a);
            } else if (iOrdinal != 3) {
                switch (iOrdinal) {
                    case 9:
                        aVar = new com.braze.requests.framework.queue.g(this.f14994a);
                        break;
                    case 10:
                        aVar = new com.braze.requests.framework.queue.h(this.f14994a);
                        break;
                    case 11:
                        aVar = new com.braze.requests.framework.queue.e(this.f14994a);
                        break;
                    default:
                        aVar = new com.braze.requests.framework.queue.d(nVarC, this.f14994a);
                        break;
                }
            } else {
                aVar = new com.braze.requests.framework.queue.i(this.f14994a);
            }
            this.f14998e.put(nVarC, aVar);
        } else {
            aVar = (b) this.f14998e.get(nVarC);
        }
        if (aVar == null) {
            return;
        }
        final long jNowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
        aVar.a(jNowInMillisecondsSystemClock, oVar);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, true, new Ka.a() { // from class: Y2.z
            public final Object invoke() {
                return com.braze.requests.framework.g.a(this.f5379a, jNowInMillisecondsSystemClock);
            }
        }, 3, (Object) null);
        a();
    }

    public static final String a(g gVar, long j5) {
        return gVar.b(j5);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final long j5, final h hVar) throws NoWhenBranchMatchedException {
        t.f(hVar, "requestInfo");
        this.f15005l.a();
        if (!a(j5)) {
            final long jB = this.f15005l.b();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Y2.v
                public final Object invoke() {
                    return com.braze.requests.framework.g.a(hVar, j5, jB, this);
                }
            }, 7, (Object) null);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, true, new Ka.a() { // from class: Y2.w
            public final Object invoke() {
                return com.braze.requests.framework.g.b(this.f5376a, j5);
            }
        }, 3, (Object) null);
    }

    public static final String a(h hVar, long j5, long j6, g gVar) {
        return "Delaying next request after " + hVar.a(j5) + " until next token is available in " + j6 + "ms - '" + DateTimeUtils.formatDateFromMillis$default(j5 + j6, null, null, 3, null) + "'\n" + gVar.f15005l;
    }

    public final boolean a(long j5) {
        return !this.f14994a.f14352a.f14656o.K() || this.f15005l.a(j5) >= 1.0d;
    }
}
