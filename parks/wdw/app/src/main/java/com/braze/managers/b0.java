package com.braze.managers;

import android.content.Context;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.DataStoreKey;
import com.braze.events.IEventSubscriber;
import com.braze.storage.DustDataStoreProvider;
import com.braze.storage.p1;
import com.braze.support.BrazeLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;

/* JADX INFO: loaded from: classes13.dex */
public final class b0 {
    public static final long f = TimeUnit.SECONDS.toMillis(5);
    public final p1 a;
    public final com.braze.events.d b;
    public final DustDataStoreProvider c;
    public final com.braze.communication.dust.i d;
    public f2 e;

    public b0(p1 p1Var, com.braze.events.d dVar, Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(dVar, "internalPublisher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "apiKey");
        this.a = p1Var;
        this.b = dVar;
        this.c = new DustDataStoreProvider(context, str, str2);
        this.d = new com.braze.communication.dust.i();
        dVar.c(com.braze.events.internal.a0.class, new IEventSubscriber() { // from class: lf.n0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.b0.a(this.a, (com.braze.events.internal.a0) obj);
            }
        });
        dVar.c(com.braze.events.internal.b0.class, new IEventSubscriber() { // from class: lf.s0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.b0.a(this.a, (com.braze.events.internal.b0) obj);
            }
        });
        dVar.c(com.braze.events.internal.o.class, new IEventSubscriber() { // from class: lf.t0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.b0.a(this.a, (com.braze.events.internal.o) obj);
            }
        });
        dVar.c(com.braze.events.internal.h.class, new IEventSubscriber() { // from class: lf.u0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.b0.a(this.a, (com.braze.events.internal.h) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(b0 b0Var, com.braze.events.internal.a0 a0Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(a0Var, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) b0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.x0
            public final Object invoke() {
                return com.braze.managers.b0.c();
            }
        }, 7, (Object) null);
        f2 f2Var = b0Var.e;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        b0Var.a(true);
    }

    public static final String b(String str) {
        return "setting mite value to " + str;
    }

    public static final String c() {
        return "Cancelling ending of DUST subscription on delay and resuming stream";
    }

    public static final String d() {
        return "Ending DUST subscription on delay";
    }

    public static final String e() {
        return "Received MITE value. Starting/resuming a new subscription";
    }

    public static final String b() {
        return "Ending DUST subscription";
    }

    public static final String b(com.braze.models.dust.e eVar) {
        return "Ingesting DUST message\n" + eVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(b0 b0Var, com.braze.events.internal.b0 b0Var2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(b0Var2, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) b0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.w0
            public final Object invoke() {
                return com.braze.managers.b0.d();
            }
        }, 7, (Object) null);
        b0Var.e = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(f), null, new y(b0Var, null), 2, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(b0 b0Var, final com.braze.events.internal.o oVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(oVar, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) b0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.y0
            public final Object invoke() {
                return com.braze.managers.b0.a(oVar);
            }
        }, 7, (Object) null);
        com.braze.enums.d dVar = oVar.b;
        com.braze.enums.d dVar2 = com.braze.enums.d.NONE;
        if (dVar == dVar2) {
            b0Var.a();
        } else if (oVar.a == dVar2) {
            b0Var.a(true);
        }
    }

    public static final String a(com.braze.events.internal.o oVar) {
        return "Got network change event: " + oVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(b0 b0Var, com.braze.events.internal.h hVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) b0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.z0
            public final Object invoke() {
                return com.braze.managers.b0.e();
            }
        }, 7, (Object) null);
        Object data = b0Var.c.readData(DataStoreKey.MITE_KEY, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.String");
        String str = (String) data;
        if (Intrinsics.areEqual(str, ResidentOffersDataFactory.EMPTY_STRING)) {
            str = null;
        }
        b0Var.a(hVar.a);
        b0Var.a(Intrinsics.areEqual(str, hVar.a));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str) throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.a1
            public final Object invoke() {
                return com.braze.managers.b0.b(str);
            }
        }, 7, (Object) null);
        this.c.writeData(DataStoreKey.MITE_KEY, str);
    }

    public static final String a(String str, b0 b0Var) {
        return "Cannot start a dust subscription with mite " + str + " and enabled " + b0Var.a.E();
    }

    public static final String a(boolean z, String str, String str2) {
        return "Starting (resume = " + z + ") DUST subscription for mite: " + str + " to url: " + str2;
    }

    public final void a() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.v0
            public final Object invoke() {
                return com.braze.managers.b0.b();
            }
        }, 7, (Object) null);
        this.d.b();
    }

    public final void a(final com.braze.models.dust.e eVar) {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.q0
            public final Object invoke() {
                return com.braze.managers.b0.b(eVar);
            }
        }, 7, (Object) null);
        final com.braze.models.dust.d dVarA = eVar.a();
        if (z.a[dVarA.ordinal()] == 1) {
            this.b.b(new com.braze.events.internal.e(), com.braze.events.internal.e.class);
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.r0
                public final Object invoke() {
                    return com.braze.managers.b0.a(dVarA);
                }
            }, 6, (Object) null);
        }
    }

    public static final String a(com.braze.models.dust.d dVar) {
        return "Lacked logic to ingest message! Type: " + dVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final boolean z) throws NoWhenBranchMatchedException {
        Object data = this.c.readData(DataStoreKey.MITE_KEY, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.String");
        final String str = (String) data;
        if (Intrinsics.areEqual(str, ResidentOffersDataFactory.EMPTY_STRING)) {
            str = null;
        }
        if (str != null && this.a.E()) {
            final String str2 = "https://dust.k8s.test-001.d-usw-2.braze.com/sse?mite=" + str;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.o0
                public final Object invoke() {
                    return com.braze.managers.b0.a(z, str, str2);
                }
            }, 7, (Object) null);
            this.d.a(str2, new a0(this), z);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.p0
            public final Object invoke() {
                return com.braze.managers.b0.a(str, this);
            }
        }, 7, (Object) null);
    }
}
