package com.braze.requests.framework;

import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IEventSubscriber;
import com.braze.events.internal.o;
import com.braze.managers.e1;
import com.braze.models.outgoing.k;
import com.braze.requests.m;
import com.braze.requests.n;
import com.braze.requests.p;
import com.braze.requests.u;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: classes13.dex */
public final class g {
    public static final String n = BrazeLogger.getBrazeLogTag((Class<?>) g.class);
    public static final long o = TimeUnit.HOURS.toMillis(1);
    public static final long p = TimeUnit.MINUTES.toMillis(1);
    public final com.braze.dispatch.h a;
    public final u b;
    public final boolean c;
    public final boolean d;
    public final LinkedHashMap e;
    public w0 f;
    public final ReentrantLock g;
    public String h;
    public long i;
    public long j;
    public final AtomicInteger k;
    public final com.braze.requests.util.e l;
    public com.braze.enums.d m;

    public g(com.braze.dispatch.h hVar, u uVar, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(hVar, "dispatchDataProvider");
        Intrinsics.checkNotNullParameter(uVar, "requestExecutor");
        this.a = hVar;
        this.b = uVar;
        this.c = z;
        this.d = z2;
        this.e = new LinkedHashMap();
        this.g = new ReentrantLock();
        this.i = -1L;
        this.j = -1L;
        this.k = new AtomicInteger(0);
        this.l = new com.braze.requests.util.e(hVar.a.n.n(), hVar.a.n.o(), com.braze.requests.util.d.a(hVar, "com.braze.requestframework.tokenbucket", ResidentOffersDataFactory.EMPTY_STRING));
        this.m = com.braze.enums.d.GOOD;
        hVar.a.m.c(com.braze.events.internal.dispatchmanager.c.class, new IEventSubscriber() { // from class: xf.x
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.requests.framework.g.a(this.a, (com.braze.events.internal.dispatchmanager.c) obj);
            }
        });
        hVar.a.m.c(o.class, new IEventSubscriber() { // from class: xf.y
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.requests.framework.g.a(this.a, (com.braze.events.internal.o) obj);
            }
        });
    }

    public static final void a(g gVar, com.braze.events.internal.dispatchmanager.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<destruct>");
        com.braze.events.internal.dispatchmanager.b bVar = cVar.a;
        n nVar = cVar.d;
        ReentrantLock reentrantLock = gVar.g;
        reentrantLock.lock();
        try {
            if (bVar == com.braze.events.internal.dispatchmanager.b.ADD_REQUEST && nVar != null) {
                gVar.a(nVar);
            }
            Unit unit = Unit.INSTANCE;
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
        return this.k;
    }

    public final String d() {
        return this.h;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void g() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, n, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: xf.z
            public final Object invoke() {
                return com.braze.requests.framework.g.h();
            }
        }, 14, (Object) null);
        w0 w0Var = this.f;
        if (w0Var != null) {
            f2.a.b(w0Var, (CancellationException) null, 1, (Object) null);
        }
        e1 e1Var = this.a.a;
        com.braze.requests.f fVar = new com.braze.requests.f(e1Var.n, e1Var.b.getBaseUrlForRequests(), new k(null, null, null));
        this.a.a((n) fVar);
        long jNowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
        a(jNowInMillisecondsSystemClock, fVar, new h(fVar, jNowInMillisecondsSystemClock, jNowInMillisecondsSystemClock), new f(), false);
    }

    public final void i() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: xf.s
            public final Object invoke() {
                return com.braze.requests.framework.g.j();
            }
        }, 7, (Object) null);
        a();
    }

    public static final String b(long j, h hVar) {
        return "Running at " + j + " for request " + hVar.a(j);
    }

    public static final String b(g gVar, long j) {
        return gVar.b(j);
    }

    public final String b(final long j) {
        LinkedHashMap linkedHashMap = this.e;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((b) ((Map.Entry) it.next()).getValue());
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: xf.d0
            public final Object invoke(Object obj) {
                return com.braze.requests.framework.g.b(j, (com.braze.requests.framework.b) obj);
            }
        }, 30, (Object) null);
        return StringsKt.trimMargin$default("RequestFramework->\n            |mockAllNetworkRequests=" + this.c + "\n            |lastSdkAuthFailedToken=" + this.h + "\n            |lastSdkAuthFailureAt=" + (this.i - j) + "\n            |sdkAuthFailureBackoffUntil=" + (this.j - j) + "\n            |invalidApiKeyErrorCounter=" + this.k.get() + "\n            |globalRequestRateLimiter=" + this.l + "\n            |lastNetworkLevel=" + this.m + "\n            |currentSdkAuthToken=" + this.a.a.u.a() + "\n            |endpointQueues=\n            | \n            |" + strJoinToString$default + "\n            |  \n            |\n        ", (String) null, 1, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(long j, b bVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bVar, "queue");
        if (j <= bVar.f) {
            return;
        }
        bVar.b(j);
        ArrayList arrayList = bVar.e;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            h hVar = (h) obj;
            if (hVar.d.a() && j >= hVar.b) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            a(j, bVar, (h) it.next());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(g gVar, final o oVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(oVar, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, n, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: xf.c0
            public final Object invoke() {
                return com.braze.requests.framework.g.a(oVar);
            }
        }, 14, (Object) null);
        gVar.m = oVar.b;
    }

    public static final String a(o oVar) {
        return "Got network change event: " + oVar;
    }

    public static final CharSequence b(long j, b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "it");
        return bVar.d(j);
    }

    public static void a(g gVar) {
        long jNowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
        ReentrantLock reentrantLock = gVar.g;
        reentrantLock.lock();
        try {
            if ((!gVar.d || gVar.m != com.braze.enums.d.NONE) && ((gVar.h == null || jNowInMillisecondsSystemClock >= gVar.j || !Intrinsics.areEqual(gVar.a.a.u.a(), gVar.h)) && gVar.a(jNowInMillisecondsSystemClock))) {
                Iterator it = gVar.e.entrySet().iterator();
                while (it.hasNext()) {
                    gVar.a(jNowInMillisecondsSystemClock, (b) ((Map.Entry) it.next()).getValue());
                }
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a() throws NoWhenBranchMatchedException {
        w0 w0Var = this.f;
        if (w0Var == null || !w0Var.isActive()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: xf.b0
                public final Object invoke() {
                    return com.braze.requests.framework.g.b();
                }
            }, 6, (Object) null);
            w0 w0VarB = kotlinx.coroutines.i.b(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, r0.LAZY, new d(this, null), 1, (Object) null);
            this.f = w0VarB;
            if (w0VarB != null) {
                w0VarB.start();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final long j, b bVar, final h hVar) throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, this, (BrazeLogger.Priority) null, (Throwable) null, bVar.c(), new Function0() { // from class: xf.f0
            public final Object invoke() {
                return com.braze.requests.framework.g.b(j, hVar);
            }
        }, 3, (Object) null);
        if (!a(j)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: xf.t
                public final Object invoke() {
                    return com.braze.requests.framework.g.e();
                }
            }, 7, (Object) null);
            return;
        }
        com.braze.requests.util.e eVarB = bVar.b();
        if (eVarB == null || eVarB.a(j) >= 1.0d) {
            n nVarA = this.a.a(hVar.a);
            Intrinsics.checkNotNullParameter(bVar, "queue");
            Intrinsics.checkNotNullParameter(hVar, "requestInfo");
            e eVar = new e(this, hVar, bVar);
            hVar.a(j, i.IN_FLIGHT);
            com.braze.requests.util.e eVarB2 = bVar.b();
            Integer numValueOf = eVarB2 == null ? null : Integer.valueOf((int) eVarB2.a(j));
            hVar.f = numValueOf != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf.intValue() - 1, 0)) : null;
            hVar.e = RangesKt.coerceAtLeast(((int) this.l.a(j)) - 1, 0);
            if (a(j, nVarA, hVar, eVar, false)) {
                return;
            }
            a(j, hVar);
            bVar.a(j, hVar);
            return;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: xf.u
            public final Object invoke() {
                return com.braze.requests.framework.g.f();
            }
        }, 7, (Object) null);
        com.braze.requests.util.e eVarB3 = bVar.b();
        hVar.b = (eVarB3 != null ? eVarB3.b() : 0L) + j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final long j, n nVar, final h hVar, c cVar, boolean z) throws NoWhenBranchMatchedException {
        p pVar;
        final boolean z2 = nVar.a() || this.c;
        if (z2) {
            pVar = this.a.a.D;
        } else {
            pVar = this.b;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, true, new Function0() { // from class: xf.e0
            public final Object invoke() {
                return com.braze.requests.framework.g.a(z2, hVar, j);
            }
        }, 3, (Object) null);
        pVar.a(hVar, cVar, z);
        return z2;
    }

    public static final String a(boolean z, h hVar, long j) {
        return "Running on " + (z ? "no-op" : "network") + " executor for " + hVar.a(j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(n nVar) throws NoWhenBranchMatchedException {
        b aVar;
        Intrinsics.checkNotNullParameter(nVar, "request");
        m mVarC = nVar.c();
        if (!this.e.containsKey(mVarC)) {
            int iOrdinal = mVarC.ordinal();
            if (iOrdinal == 0) {
                aVar = new com.braze.requests.framework.queue.a(this.a);
            } else if (iOrdinal == 1) {
                aVar = new com.braze.requests.framework.queue.f(this.a);
            } else if (iOrdinal == 2) {
                aVar = new com.braze.requests.framework.queue.c(this.a);
            } else if (iOrdinal != 3) {
                switch (iOrdinal) {
                    case 9:
                        aVar = new com.braze.requests.framework.queue.g(this.a);
                        break;
                    case 10:
                        aVar = new com.braze.requests.framework.queue.h(this.a);
                        break;
                    case 11:
                        aVar = new com.braze.requests.framework.queue.e(this.a);
                        break;
                    default:
                        aVar = new com.braze.requests.framework.queue.d(mVarC, this.a);
                        break;
                }
            } else {
                aVar = new com.braze.requests.framework.queue.i(this.a);
            }
            this.e.put(mVarC, aVar);
        } else {
            aVar = (b) this.e.get(mVarC);
        }
        if (aVar == null) {
            return;
        }
        final long jNowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
        aVar.a(jNowInMillisecondsSystemClock, nVar);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, true, new Function0() { // from class: xf.a0
            public final Object invoke() {
                return com.braze.requests.framework.g.a(this.a, jNowInMillisecondsSystemClock);
            }
        }, 3, (Object) null);
        a();
    }

    public static final String a(g gVar, long j) {
        return gVar.b(j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final long j, final h hVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "requestInfo");
        this.l.a();
        if (!a(j)) {
            final long jB = this.l.b();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: xf.v
                public final Object invoke() {
                    return com.braze.requests.framework.g.a(hVar, j, jB, this);
                }
            }, 7, (Object) null);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, true, new Function0() { // from class: xf.w
            public final Object invoke() {
                return com.braze.requests.framework.g.b(this.a, j);
            }
        }, 3, (Object) null);
    }

    public static final String a(h hVar, long j, long j2, g gVar) {
        return "Delaying next request after " + hVar.a(j) + " until next token is available in " + j2 + "ms - '" + DateTimeUtils.formatDateFromMillis$default(j + j2, null, null, 3, null) + "'\n" + gVar.l;
    }

    public final boolean a(long j) {
        return !this.a.a.n.J() || this.l.a(j) >= 1.0d;
    }
}
