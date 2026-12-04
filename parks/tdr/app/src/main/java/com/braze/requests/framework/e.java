package com.braze.requests.framework;

import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f14988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f14989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f14990c;

    public e(g gVar, h hVar, b bVar) {
        this.f14988a = gVar;
        this.f14989b = hVar;
        this.f14990c = bVar;
    }

    @Override // com.braze.requests.framework.c
    public final void a(com.braze.models.response.g gVar) {
        t.f(gVar, "apiResponse");
        ReentrantLock reentrantLock = this.f14988a.f15000g;
        final h hVar = this.f14989b;
        b bVar = this.f14990c;
        reentrantLock.lock();
        try {
            final long jNowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, g.f14991n, (BrazeLogger.Priority) null, (Throwable) null, true, new Ka.a() { // from class: Y2.m
                public final Object invoke() {
                    return com.braze.requests.framework.e.a(hVar, jNowInMillisecondsSystemClock);
                }
            }, 6, (Object) null);
            hVar.a(jNowInMillisecondsSystemClock, i.COMPLETE);
            bVar.a(jNowInMillisecondsSystemClock, hVar, gVar);
            G g5 = G.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String a(h hVar, long j5) {
        return "Request success received for " + hVar.a(j5);
    }

    @Override // com.braze.requests.framework.c
    public final void a(com.braze.models.response.a aVar) {
        BrazeLogger brazeLogger;
        t.f(aVar, "apiResponse");
        final g gVar = this.f14988a;
        ReentrantLock reentrantLock = gVar.f15000g;
        final h hVar = this.f14989b;
        b bVar = this.f14990c;
        reentrantLock.lock();
        try {
            final long jNowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
            com.braze.models.response.g gVar2 = aVar instanceof com.braze.models.response.g ? (com.braze.models.response.g) aVar : null;
            final com.braze.models.response.d dVar = gVar2 != null ? gVar2.f14853d : null;
            BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger2, g.f14991n, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Y2.n
                public final Object invoke() {
                    return com.braze.requests.framework.e.a(hVar, jNowInMillisecondsSystemClock, dVar);
                }
            }, 14, (Object) null);
            hVar.a(jNowInMillisecondsSystemClock, i.PENDING_RETRY);
            bVar.a(jNowInMillisecondsSystemClock, hVar, aVar);
            if (dVar instanceof com.braze.models.response.h) {
                gVar.f15002i = jNowInMillisecondsSystemClock;
                gVar.f15001h = ((com.braze.requests.b) ((com.braze.models.response.h) dVar).f14867a).f14953j;
                brazeLogger = brazeLogger2;
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Y2.o
                    public final Object invoke() {
                        return com.braze.requests.framework.e.a(gVar, hVar, jNowInMillisecondsSystemClock);
                    }
                }, 7, (Object) null);
                gVar.f15003j = jNowInMillisecondsSystemClock + g.f14992o;
            } else {
                brazeLogger = brazeLogger2;
            }
            if (dVar instanceof com.braze.models.response.e) {
                gVar.f15004k.incrementAndGet();
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Y2.p
                    public final Object invoke() {
                        return com.braze.requests.framework.e.a(gVar);
                    }
                }, 7, (Object) null);
            }
            G g5 = G.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String a(h hVar, long j5, com.braze.models.response.d dVar) {
        return "Request failure received " + hVar.a(j5) + " \n" + dVar;
    }

    public static final String a(g gVar, h hVar, long j5) {
        return "Got failed token " + gVar.d() + " for\n " + hVar.a(j5);
    }

    public static final String a(g gVar) {
        return "Incremented invalidApiKeyErrorCounter to " + gVar.c().get();
    }
}
