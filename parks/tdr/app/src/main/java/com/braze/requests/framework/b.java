package com.braze.requests.framework;

import Ka.l;
import Ua.s;
import com.braze.models.response.j;
import com.braze.models.response.m;
import com.braze.requests.n;
import com.braze.requests.o;
import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.q;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f14975j = BrazeLogger.getBrazeLogTag((Class<?>) b.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f14976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.dispatch.h f14977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f14978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f14979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f14980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f14981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f14982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.braze.requests.util.b f14983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.braze.requests.util.f f14984i;

    public b(n nVar, com.braze.dispatch.h hVar) {
        t.f(nVar, "destination");
        t.f(hVar, "dispatchDataProvider");
        this.f14976a = nVar;
        this.f14977b = hVar;
        this.f14980e = new ArrayList();
        int iOrdinal = nVar.ordinal();
        this.f14982g = iOrdinal != 0 ? iOrdinal != 2 ? 0L : 75L : 25L;
        this.f14983h = new com.braze.requests.util.b(hVar.f14352a.f14656o.j(), com.braze.requests.util.b.f15069g, hVar.f14352a.f14656o.k(), hVar.f14352a.f14656o.l());
    }

    public static final String d(b bVar, long j5) {
        return "New state after request success\n" + bVar.d(j5);
    }

    public abstract void a(long j5);

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final long j5, o oVar) throws NoWhenBranchMatchedException {
        t.f(oVar, "request");
        oVar.a(this.f14977b.f14352a.f14655n);
        this.f14980e.add(new h(oVar, j5 + this.f14982g, j5));
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: Y2.c
            public final Object invoke() {
                return com.braze.requests.framework.b.a(this.f5345a, j5);
            }
        }, 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.braze.requests.util.f b() throws NoWhenBranchMatchedException {
        Map mapW;
        b3 b3Var = this.f14977b.f14352a.f14656o;
        ReentrantLock reentrantLock = b3Var.f15131c;
        reentrantLock.lock();
        try {
            m mVar = b3Var.f15133e;
            if (mVar == null || (mapW = mVar.f14883F) == null) {
                mapW = b3Var.w();
            }
            reentrantLock.unlock();
            j jVar = (j) mapW.get(this.f14976a);
            if (jVar == null) {
                this.f14984i = null;
                return null;
            }
            com.braze.requests.util.f fVar = this.f14984i;
            int i5 = jVar.f14875b;
            int i6 = jVar.f14874a;
            if (fVar == null) {
                fVar = new com.braze.requests.util.f(i6, i5, com.braze.requests.util.e.a(this.f14977b, "com.braze.endpointqueue.tokenbucket", String.valueOf(this.f14976a.f15056a.hashCode())));
            } else {
                fVar.a(i6, i5);
            }
            this.f14984i = fVar;
            return fVar;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public boolean c() {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c(long j5) throws NoWhenBranchMatchedException {
        ArrayList arrayList = this.f14980e;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((h) obj).f15010d.a()) {
                arrayList2.add(obj);
            }
        }
        List listT0 = q.T0(arrayList2, new a());
        if (listT0.size() >= 2) {
            int size = listT0.size();
            for (int i5 = 1; i5 < size; i5++) {
                final h hVar = (h) listT0.get(i5);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f14975j, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: Y2.g
                    public final Object invoke() {
                        return com.braze.requests.framework.b.a(hVar);
                    }
                }, 6, (Object) null);
                hVar.a(j5, i.BATCHED);
            }
        }
    }

    public final String d(final long j5) {
        String string;
        String strV0 = q.v0(this.f14980e, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new l() { // from class: Y2.f
            public final Object invoke(Object obj) {
                return com.braze.requests.framework.b.b(j5, (com.braze.requests.framework.h) obj);
            }
        }, 30, (Object) null);
        n nVar = this.f14976a;
        long j6 = this.f14978c - j5;
        long j7 = this.f14979d - j5;
        long j8 = this.f14981f - j5;
        long j9 = this.f14982g;
        com.braze.requests.util.f fVar = this.f14984i;
        if (fVar == null || (string = fVar.toString()) == null) {
            string = "unset";
        }
        return s.l("\n            |EndpointQueue: " + nVar + "\n            |   lastFailureAt = " + j6 + "\n            |   lastSuccessAt = " + j7 + "\n            |   failureBackoffUntil = " + j8 + "\n            |   pendingWaitDuration = " + j9 + "\n            |   endpointRateLimiter = " + string + "\n            |   requestInfoQueue: \n            |" + strV0 + "\n        ", (String) null, 1, (Object) null);
    }

    public com.braze.requests.util.b a() {
        return this.f14983h;
    }

    public static final String a(b bVar, long j5) {
        return "Added request now to queue " + bVar.d(j5);
    }

    public static final String a(h hVar, long j5, int i5) {
        return "Set retry count for " + hVar.a(j5) + " to " + i5;
    }

    public static final String a(h hVar, long j5) {
        return "Marking request as framework complete \n" + hVar.a(j5);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final long j5, final h hVar) throws NoWhenBranchMatchedException {
        t.f(hVar, "requestInfo");
        final com.braze.requests.util.f fVarB = b();
        if (fVarB == null) {
            return;
        }
        fVarB.a();
        com.braze.requests.util.f fVarB2 = b();
        if (fVarB2 != null && fVarB2.a(j5) < 1.0d) {
            final long jB = fVarB.b();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: Y2.h
                public final Object invoke() {
                    return com.braze.requests.framework.b.a(hVar, j5, jB, fVarB);
                }
            }, 3, (Object) null);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Y2.i
            public final Object invoke() {
                return com.braze.requests.framework.b.b(this.f5358a, j5);
            }
        }, 7, (Object) null);
    }

    public static final String c(b bVar, long j5) {
        return "New state after request error " + bVar.d(j5);
    }

    public static final String a(h hVar, long j5, long j6, com.braze.requests.util.f fVar) {
        return "Delaying next request after '" + hVar.a(j5) + "' until next token is available in " + j6 + "ms - '" + DateTimeUtils.formatDateFromMillis$default(j5 + j6, null, null, 3, null) + "'\n" + fVar;
    }

    public static final String a(h hVar) {
        return "About to batch request " + hVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void a(final long j5, h hVar, com.braze.models.response.a aVar) throws NoWhenBranchMatchedException {
        t.f(hVar, "requestInfo");
        t.f(aVar, "apiResponse");
        com.braze.models.response.g gVar = aVar instanceof com.braze.models.response.g ? (com.braze.models.response.g) aVar : null;
        com.braze.models.response.d dVar = gVar != null ? gVar.f14853d : null;
        Long l5 = aVar.f14841b;
        long jLongValue = l5 != null ? l5.longValue() : 0L;
        this.f14978c = j5;
        if (!(dVar instanceof com.braze.models.response.h)) {
            com.braze.requests.util.b bVarA = a();
            this.f14981f = jLongValue + j5 + ((long) bVarA.a(bVarA.f15071b));
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f14975j, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: Y2.b
            public final Object invoke() {
                return com.braze.requests.framework.b.c(this.f5343a, j5);
            }
        }, 6, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(final long j5) throws NoWhenBranchMatchedException {
        a(j5);
        ArrayList arrayList = this.f14980e;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((h) obj).f15010d == i.BATCHED) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                final int i5 = ((h) it.next()).f15014h;
                while (it.hasNext()) {
                    int i6 = ((h) it.next()).f15014h;
                    if (i5 < i6) {
                        i5 = i6;
                    }
                }
                ArrayList arrayList3 = this.f14980e;
                ArrayList<h> arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (((h) obj2).f15010d.a()) {
                        arrayList4.add(obj2);
                    }
                }
                for (final h hVar : arrayList4) {
                    hVar.f15014h = i5;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: Y2.d
                        public final Object invoke() {
                            return com.braze.requests.framework.b.a(hVar, j5, i5);
                        }
                    }, 3, (Object) null);
                }
            } else {
                throw new NoSuchElementException();
            }
        }
        ArrayList<h> arrayList5 = new ArrayList();
        ArrayList arrayList6 = this.f14980e;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : arrayList6) {
            i iVar = ((h) obj3).f15010d;
            if (iVar == i.BATCHED || iVar == i.COMPLETE) {
                arrayList7.add(obj3);
            }
        }
        arrayList5.addAll(arrayList7);
        ArrayList arrayList8 = this.f14980e;
        ArrayList arrayList9 = new ArrayList();
        for (Object obj4 : arrayList8) {
            h hVar2 = (h) obj4;
            if (hVar2.f15014h >= 15 && hVar2.f15010d.a()) {
                arrayList9.add(obj4);
            }
        }
        arrayList5.addAll(arrayList9);
        for (final h hVar3 : arrayList5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f14975j, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: Y2.e
                public final Object invoke() {
                    return com.braze.requests.framework.b.a(hVar3, j5);
                }
            }, 6, (Object) null);
            hVar3.f15007a.a((com.braze.events.e) this.f14977b.f14352a.f14655n);
        }
        this.f14980e.removeAll(arrayList5);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void a(final long j5, h hVar, com.braze.models.response.g gVar) throws NoWhenBranchMatchedException {
        t.f(hVar, "requestInfo");
        t.f(gVar, "apiResponse");
        a().f15075f = 0;
        this.f14979d = j5;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f14975j, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: Y2.a
            public final Object invoke() {
                return com.braze.requests.framework.b.d(this.f5341a, j5);
            }
        }, 6, (Object) null);
    }

    public static final String b(b bVar, long j5) {
        return bVar.d(j5);
    }

    public static final CharSequence b(long j5, h hVar) {
        t.f(hVar, "it");
        return hVar.a(j5);
    }
}
