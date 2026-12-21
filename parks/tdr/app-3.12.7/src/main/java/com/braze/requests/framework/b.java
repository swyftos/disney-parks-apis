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
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f24453j = BrazeLogger.getBrazeLogTag((Class<?>) b.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f24454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.dispatch.h f24455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f24456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f24458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f24459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f24460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.braze.requests.util.b f24461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.braze.requests.util.f f24462i;

    public b(n destination, com.braze.dispatch.h dispatchDataProvider) {
        C4448t.f(destination, "destination");
        C4448t.f(dispatchDataProvider, "dispatchDataProvider");
        this.f24454a = destination;
        this.f24455b = dispatchDataProvider;
        this.f24458e = new ArrayList();
        int iOrdinal = destination.ordinal();
        this.f24460g = iOrdinal != 0 ? iOrdinal != 2 ? 0L : 75L : 25L;
        this.f24461h = new com.braze.requests.util.b(dispatchDataProvider.f23830a.f24134o.j(), com.braze.requests.util.b.f24547g, dispatchDataProvider.f23830a.f24134o.k(), dispatchDataProvider.f23830a.f24134o.l());
    }

    public static final String d(b bVar, long j10) {
        return "New state after request success\n" + bVar.d(j10);
    }

    public abstract void a(long j10);

    public final void a(final long j10, o request) {
        C4448t.f(request, "request");
        request.a(this.f24455b.f23830a.f24133n);
        this.f24458e.add(new h(request, j10 + this.f24460g, j10));
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: X2.c
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.requests.framework.b.a(this.f13102a, j10);
            }
        }, 3, (Object) null);
    }

    public final com.braze.requests.util.f b() {
        Map mapW;
        b3 b3Var = this.f24455b.f23830a.f24134o;
        ReentrantLock reentrantLock = b3Var.f24609c;
        reentrantLock.lock();
        try {
            m mVar = b3Var.f24611e;
            if (mVar == null || (mapW = mVar.f24361F) == null) {
                mapW = b3Var.w();
            }
            reentrantLock.unlock();
            j jVar = (j) mapW.get(this.f24454a);
            if (jVar == null) {
                this.f24462i = null;
                return null;
            }
            com.braze.requests.util.f fVar = this.f24462i;
            int i10 = jVar.f24353b;
            int i11 = jVar.f24352a;
            if (fVar == null) {
                fVar = new com.braze.requests.util.f(i11, i10, com.braze.requests.util.e.a(this.f24455b, "com.braze.endpointqueue.tokenbucket", String.valueOf(this.f24454a.f24534a.hashCode())));
            } else {
                fVar.a(i11, i10);
            }
            this.f24462i = fVar;
            return fVar;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public boolean c() {
        return false;
    }

    public final void c(long j10) {
        ArrayList arrayList = this.f24458e;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((h) obj).f24488d.a()) {
                arrayList2.add(obj);
            }
        }
        List listT0 = C4423q.T0(arrayList2, new a());
        if (listT0.size() >= 2) {
            int size = listT0.size();
            for (int i10 = 1; i10 < size; i10++) {
                final h hVar = (h) listT0.get(i10);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f24453j, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: X2.g
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.requests.framework.b.a(hVar);
                    }
                }, 6, (Object) null);
                hVar.a(j10, i.BATCHED);
            }
        }
    }

    public final String d(final long j10) {
        String string;
        String strV0 = C4423q.v0(this.f24458e, "\n\n", null, null, 0, null, new l() { // from class: X2.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return com.braze.requests.framework.b.b(j10, (com.braze.requests.framework.h) obj);
            }
        }, 30, null);
        n nVar = this.f24454a;
        long j11 = this.f24456c - j10;
        long j12 = this.f24457d - j10;
        long j13 = this.f24459f - j10;
        long j14 = this.f24460g;
        com.braze.requests.util.f fVar = this.f24462i;
        if (fVar == null || (string = fVar.toString()) == null) {
            string = "unset";
        }
        return s.l("\n            |EndpointQueue: " + nVar + "\n            |   lastFailureAt = " + j11 + "\n            |   lastSuccessAt = " + j12 + "\n            |   failureBackoffUntil = " + j13 + "\n            |   pendingWaitDuration = " + j14 + "\n            |   endpointRateLimiter = " + string + "\n            |   requestInfoQueue: \n            |" + strV0 + "\n        ", null, 1, null);
    }

    public com.braze.requests.util.b a() {
        return this.f24461h;
    }

    public static final String a(b bVar, long j10) {
        return "Added request now to queue " + bVar.d(j10);
    }

    public static final String a(h hVar, long j10, int i10) {
        return "Set retry count for " + hVar.a(j10) + " to " + i10;
    }

    public static final String a(h hVar, long j10) {
        return "Marking request as framework complete \n" + hVar.a(j10);
    }

    public final void a(final long j10, final h requestInfo) {
        C4448t.f(requestInfo, "requestInfo");
        final com.braze.requests.util.f fVarB = b();
        if (fVarB == null) {
            return;
        }
        fVarB.a();
        com.braze.requests.util.f fVarB2 = b();
        if (fVarB2 != null && fVarB2.a(j10) < 1.0d) {
            final long jB = fVarB.b();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: X2.h
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.framework.b.a(requestInfo, j10, jB, fVarB);
                }
            }, 3, (Object) null);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: X2.i
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.requests.framework.b.b(this.f13115a, j10);
            }
        }, 7, (Object) null);
    }

    public static final String c(b bVar, long j10) {
        return "New state after request error " + bVar.d(j10);
    }

    public static final String a(h hVar, long j10, long j11, com.braze.requests.util.f fVar) {
        return "Delaying next request after '" + hVar.a(j10) + "' until next token is available in " + j11 + "ms - '" + DateTimeUtils.formatDateFromMillis$default(j10 + j11, null, null, 3, null) + "'\n" + fVar;
    }

    public static final String a(h hVar) {
        return "About to batch request " + hVar;
    }

    public void a(final long j10, h requestInfo, com.braze.models.response.a apiResponse) {
        C4448t.f(requestInfo, "requestInfo");
        C4448t.f(apiResponse, "apiResponse");
        com.braze.models.response.g gVar = apiResponse instanceof com.braze.models.response.g ? (com.braze.models.response.g) apiResponse : null;
        com.braze.models.response.d dVar = gVar != null ? gVar.f24331d : null;
        Long l10 = apiResponse.f24319b;
        long jLongValue = l10 != null ? l10.longValue() : 0L;
        this.f24456c = j10;
        if (!(dVar instanceof com.braze.models.response.h)) {
            com.braze.requests.util.b bVarA = a();
            this.f24459f = jLongValue + j10 + ((long) bVarA.a(bVarA.f24549b));
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f24453j, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: X2.b
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.requests.framework.b.c(this.f13100a, j10);
            }
        }, 6, (Object) null);
    }

    public final void b(final long j10) {
        a(j10);
        ArrayList arrayList = this.f24458e;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((h) obj).f24488d == i.BATCHED) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                final int i10 = ((h) it.next()).f24492h;
                while (it.hasNext()) {
                    int i11 = ((h) it.next()).f24492h;
                    if (i10 < i11) {
                        i10 = i11;
                    }
                }
                ArrayList arrayList3 = this.f24458e;
                ArrayList<h> arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (((h) obj2).f24488d.a()) {
                        arrayList4.add(obj2);
                    }
                }
                for (final h hVar : arrayList4) {
                    hVar.f24492h = i10;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: X2.d
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.requests.framework.b.a(hVar, j10, i10);
                        }
                    }, 3, (Object) null);
                }
            } else {
                throw new NoSuchElementException();
            }
        }
        ArrayList<h> arrayList5 = new ArrayList();
        ArrayList arrayList6 = this.f24458e;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : arrayList6) {
            i iVar = ((h) obj3).f24488d;
            if (iVar == i.BATCHED || iVar == i.COMPLETE) {
                arrayList7.add(obj3);
            }
        }
        arrayList5.addAll(arrayList7);
        ArrayList arrayList8 = this.f24458e;
        ArrayList arrayList9 = new ArrayList();
        for (Object obj4 : arrayList8) {
            h hVar2 = (h) obj4;
            if (hVar2.f24492h >= 15 && hVar2.f24488d.a()) {
                arrayList9.add(obj4);
            }
        }
        arrayList5.addAll(arrayList9);
        for (final h hVar3 : arrayList5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f24453j, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: X2.e
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.framework.b.a(hVar3, j10);
                }
            }, 6, (Object) null);
            hVar3.f24485a.a((com.braze.events.e) this.f24455b.f23830a.f24133n);
        }
        this.f24458e.removeAll(arrayList5);
    }

    public void a(final long j10, h requestInfo, com.braze.models.response.g apiResponse) {
        C4448t.f(requestInfo, "requestInfo");
        C4448t.f(apiResponse, "apiResponse");
        a().f24553f = 0;
        this.f24457d = j10;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f24453j, (BrazeLogger.Priority) null, (Throwable) null, c(), new Ka.a() { // from class: X2.a
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.requests.framework.b.d(this.f13098a, j10);
            }
        }, 6, (Object) null);
    }

    public static final String b(b bVar, long j10) {
        return bVar.d(j10);
    }

    public static final CharSequence b(long j10, h it) {
        C4448t.f(it, "it");
        return it.a(j10);
    }
}
