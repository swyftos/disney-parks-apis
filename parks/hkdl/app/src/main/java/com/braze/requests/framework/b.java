package com.braze.requests.framework;

import com.braze.models.response.j;
import com.braze.requests.m;
import com.braze.requests.n;
import com.braze.storage.p1;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class b {
    public static final String j = BrazeLogger.getBrazeLogTag((Class<?>) b.class);
    public final m a;
    public final com.braze.dispatch.h b;
    public long c;
    public long d;
    public final ArrayList e;
    public long f;
    public final long g;
    public final com.braze.requests.util.b h;
    public com.braze.requests.util.e i;

    public b(m mVar, com.braze.dispatch.h hVar) {
        Intrinsics.checkNotNullParameter(mVar, "destination");
        Intrinsics.checkNotNullParameter(hVar, "dispatchDataProvider");
        this.a = mVar;
        this.b = hVar;
        this.e = new ArrayList();
        int iOrdinal = mVar.ordinal();
        this.g = iOrdinal != 0 ? iOrdinal != 2 ? 0L : 75L : 25L;
        this.h = new com.braze.requests.util.b(hVar.a.n.j(), hVar.a.n.k(), hVar.a.n.l());
    }

    public static final String d(b bVar, long j2) {
        return "New state after request success\n" + bVar.d(j2);
    }

    public abstract void a(long j2);

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final long j2, n nVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(nVar, "request");
        nVar.a(this.b.a.m);
        this.e.add(new h(nVar, j2 + this.g, j2));
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c(), new Function0() { // from class: sf.a
            public final Object invoke() {
                return com.braze.requests.framework.b.a(this.a, j2);
            }
        }, 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.braze.requests.util.e b() throws NoWhenBranchMatchedException {
        Map mapW;
        p1 p1Var = this.b.a.n;
        ReentrantLock reentrantLock = p1Var.c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = p1Var.e;
            if (mVar == null || (mapW = mVar.E) == null) {
                mapW = p1Var.w();
            }
            reentrantLock.unlock();
            j jVar = (j) mapW.get(this.a);
            if (jVar == null) {
                this.i = null;
                return null;
            }
            com.braze.requests.util.e eVar = this.i;
            int i = jVar.b;
            int i2 = jVar.a;
            if (eVar == null) {
                eVar = new com.braze.requests.util.e(i2, i, com.braze.requests.util.d.a(this.b, "com.braze.endpointqueue.tokenbucket", String.valueOf(this.a.a.hashCode())));
            } else {
                eVar.a(i2, i);
            }
            this.i = eVar;
            return eVar;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public boolean c() {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c(long j2) throws NoWhenBranchMatchedException {
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((h) obj).d.a()) {
                arrayList2.add(obj);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList2, new a());
        if (listSortedWith.size() >= 2) {
            int size = listSortedWith.size();
            for (int i = 1; i < size; i++) {
                final h hVar = (h) listSortedWith.get(i);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, j, (BrazeLogger.Priority) null, (Throwable) null, c(), new Function0() { // from class: sf.e
                    public final Object invoke() {
                        return com.braze.requests.framework.b.a(hVar);
                    }
                }, 6, (Object) null);
                hVar.a(j2, i.BATCHED);
            }
        }
    }

    public final String d(final long j2) {
        String string;
        String strJoinToString$default = CollectionsKt.joinToString$default(this.e, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: sf.d
            public final Object invoke(Object obj) {
                return com.braze.requests.framework.b.b(j2, (com.braze.requests.framework.h) obj);
            }
        }, 30, (Object) null);
        m mVar = this.a;
        long j3 = this.c - j2;
        long j4 = this.d - j2;
        long j5 = this.f - j2;
        long j10 = this.g;
        com.braze.requests.util.e eVar = this.i;
        if (eVar == null || (string = eVar.toString()) == null) {
            string = "unset";
        }
        return StringsKt.trimMargin$default("\n            |EndpointQueue: " + mVar + "\n            |   lastFailureAt = " + j3 + "\n            |   lastSuccessAt = " + j4 + "\n            |   failureBackoffUntil = " + j5 + "\n            |   pendingWaitDuration = " + j10 + "\n            |   endpointRateLimiter = " + string + "\n            |   requestInfoQueue: \n            |" + strJoinToString$default + "\n        ", (String) null, 1, (Object) null);
    }

    public com.braze.requests.util.b a() {
        return this.h;
    }

    public static final String a(b bVar, long j2) {
        return "Added request now to queue " + bVar.d(j2);
    }

    public static final String a(h hVar, long j2, int i) {
        return "Set retry count for " + hVar.a(j2) + " to " + i;
    }

    public static final String a(h hVar, long j2) {
        return "Marking request as framework complete \n" + hVar.a(j2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final long j2, final h hVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "requestInfo");
        final com.braze.requests.util.e eVarB = b();
        if (eVarB == null) {
            return;
        }
        eVarB.a();
        com.braze.requests.util.e eVarB2 = b();
        if (eVarB2 != null && eVarB2.a(j2) < 1.0d) {
            final long jB = eVarB.b();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c(), new Function0() { // from class: sf.f
                public final Object invoke() {
                    return com.braze.requests.framework.b.a(hVar, j2, jB, eVarB);
                }
            }, 3, (Object) null);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: sf.g
            public final Object invoke() {
                return com.braze.requests.framework.b.b(this.a, j2);
            }
        }, 7, (Object) null);
    }

    public static final String c(b bVar, long j2) {
        return "New state after request error " + bVar.d(j2);
    }

    public static final String a(h hVar, long j2, long j3, com.braze.requests.util.e eVar) {
        return "Delaying next request after '" + hVar.a(j2) + "' until next token is available in " + j3 + "ms - '" + DateTimeUtils.formatDateFromMillis$default(j2 + j3, null, null, 3, null) + "'\n" + eVar;
    }

    public static final String a(h hVar) {
        return "About to batch request " + hVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void a(final long j2, h hVar, com.braze.models.response.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "requestInfo");
        Intrinsics.checkNotNullParameter(aVar, "apiResponse");
        com.braze.models.response.g gVar = aVar instanceof com.braze.models.response.g ? (com.braze.models.response.g) aVar : null;
        com.braze.models.response.d dVar = gVar != null ? gVar.d : null;
        Long l = aVar.b;
        long jLongValue = l != null ? l.longValue() : 0L;
        this.c = j2;
        if (!(dVar instanceof com.braze.models.response.h)) {
            com.braze.requests.util.b bVarA = a();
            this.f = jLongValue + j2 + ((long) bVarA.a(bVarA.b));
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, j, (BrazeLogger.Priority) null, (Throwable) null, c(), new Function0() { // from class: sf.i
            public final Object invoke() {
                return com.braze.requests.framework.b.c(this.a, j2);
            }
        }, 6, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(final long j2) throws NoWhenBranchMatchedException {
        a(j2);
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((h) obj).d == i.BATCHED) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                final int i = ((h) it.next()).h;
                while (it.hasNext()) {
                    int i2 = ((h) it.next()).h;
                    if (i < i2) {
                        i = i2;
                    }
                }
                ArrayList arrayList3 = this.e;
                ArrayList<h> arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (((h) obj2).d.a()) {
                        arrayList4.add(obj2);
                    }
                }
                for (final h hVar : arrayList4) {
                    hVar.h = i;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c(), new Function0() { // from class: sf.b
                        public final Object invoke() {
                            return com.braze.requests.framework.b.a(hVar, j2, i);
                        }
                    }, 3, (Object) null);
                }
            } else {
                throw new NoSuchElementException();
            }
        }
        ArrayList<h> arrayList5 = new ArrayList();
        ArrayList arrayList6 = this.e;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : arrayList6) {
            i iVar = ((h) obj3).d;
            if (iVar == i.BATCHED || iVar == i.COMPLETE) {
                arrayList7.add(obj3);
            }
        }
        arrayList5.addAll(arrayList7);
        ArrayList arrayList8 = this.e;
        ArrayList arrayList9 = new ArrayList();
        for (Object obj4 : arrayList8) {
            h hVar2 = (h) obj4;
            if (hVar2.h >= 15 && hVar2.d.a()) {
                arrayList9.add(obj4);
            }
        }
        arrayList5.addAll(arrayList9);
        for (final h hVar3 : arrayList5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, j, (BrazeLogger.Priority) null, (Throwable) null, c(), new Function0() { // from class: sf.c
                public final Object invoke() {
                    return com.braze.requests.framework.b.a(hVar3, j2);
                }
            }, 6, (Object) null);
            hVar3.a.a((com.braze.events.e) this.b.a.m);
        }
        this.e.removeAll(arrayList5);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void a(final long j2, h hVar, com.braze.models.response.g gVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "requestInfo");
        Intrinsics.checkNotNullParameter(gVar, "apiResponse");
        a().f = 0;
        this.d = j2;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, j, (BrazeLogger.Priority) null, (Throwable) null, c(), new Function0() { // from class: sf.h
            public final Object invoke() {
                return com.braze.requests.framework.b.d(this.a, j2);
            }
        }, 6, (Object) null);
    }

    public static final String b(b bVar, long j2) {
        return bVar.d(j2);
    }

    public static final CharSequence b(long j2, h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "it");
        return hVar.a(j2);
    }
}
