package com.braze.dispatch;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import com.braze.Braze;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IEventSubscriber;
import com.braze.events.internal.a0;
import com.braze.events.internal.b0;
import com.braze.events.internal.o;
import com.braze.support.BrazeLogger;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f {
    public static final String m = BrazeLogger.getBrazeLogTag((Class<?>) f.class);
    public final Context a;
    public final com.braze.events.d b;
    public final a c;
    public final d d;
    public final b e;
    public com.braze.enums.e f;
    public long g;
    public volatile boolean h;
    public final ConnectivityManager i;
    public com.braze.enums.d j;
    public f2 k;
    public boolean l;

    public f(Context context, com.braze.events.d dVar, a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dVar, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(aVar, "dataSyncConfigurationProvider");
        this.a = context;
        this.b = dVar;
        this.c = aVar;
        this.f = com.braze.enums.e.NO_SESSION;
        this.g = -1L;
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.i = (ConnectivityManager) systemService;
        this.j = com.braze.enums.d.GOOD;
        if (Build.VERSION.SDK_INT >= 30) {
            this.e = new b(this);
        } else {
            this.d = new d(this);
        }
        a(dVar);
    }

    public static final String d() {
        return "The data sync policy is already running. Ignoring request.";
    }

    public static final String e() {
        return "Data sync started";
    }

    public static final String g() {
        return "The data sync policy is not running. Ignoring request.";
    }

    public static final String h() {
        return "Data sync stopped";
    }

    public static final String j() {
        return "Failed to unregister Connectivity callback";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final f2 a(final long j) throws NoWhenBranchMatchedException {
        if (this.g >= 1000) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: af.h
                public final Object invoke() {
                    return com.braze.dispatch.f.a(j, this);
                }
            }, 6, (Object) null);
            return i.d(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (r0) null, new e(this, j, null), 3, (Object) null);
        }
        Braze.INSTANCE.getInstance(this.a).requestImmediateDataFlush();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: af.i
            public final Object invoke() {
                return com.braze.dispatch.f.a(this.a);
            }
        }, 7, (Object) null);
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(final long j) throws NoWhenBranchMatchedException {
        f2 f2Var = this.k;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.k = null;
        if (this.g >= 1000) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: af.g
                public final Object invoke() {
                    return com.braze.dispatch.f.c(j);
                }
            }, 7, (Object) null);
            this.k = a(j);
        }
    }

    public final synchronized void c() {
        if (this.h) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: af.q
                public final Object invoke() {
                    return com.braze.dispatch.f.d();
                }
            }, 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: af.r
            public final Object invoke() {
                return com.braze.dispatch.f.e();
            }
        }, 7, (Object) null);
        if (Build.VERSION.SDK_INT >= 30) {
            ConnectivityManager connectivityManager = this.i;
            b bVar = this.e;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connectivityNetworkCallback");
                bVar = null;
            }
            connectivityManager.registerDefaultNetworkCallback(bVar);
            a(this.i.getNetworkCapabilities(this.i.getActiveNetwork()));
        } else {
            this.a.registerReceiver(this.d, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        b(this.g);
        this.h = true;
    }

    public final synchronized void f() {
        if (!this.h) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: af.m
                public final Object invoke() {
                    return com.braze.dispatch.f.g();
                }
            }, 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: af.n
            public final Object invoke() {
                return com.braze.dispatch.f.h();
            }
        }, 7, (Object) null);
        f2 f2Var = this.k;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.k = null;
        i();
        this.h = false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void i() throws NoWhenBranchMatchedException {
        try {
            if (Build.VERSION.SDK_INT < 30) {
                this.a.unregisterReceiver(this.d);
                return;
            }
            ConnectivityManager connectivityManager = this.i;
            b bVar = this.e;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connectivityNetworkCallback");
                bVar = null;
            }
            connectivityManager.unregisterNetworkCallback(bVar);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: af.f
                public final Object invoke() {
                    return com.braze.dispatch.f.j();
                }
            }, 4, (Object) null);
        }
    }

    public static final String d(f fVar) {
        return "Flush interval was too low (" + fVar.g + "), moving to minimum of 1000 ms";
    }

    public static final String a(long j, f fVar) {
        return "Kicking off the Sync Job. initialDelaysMs: " + j + ": currentIntervalMs " + fVar.g + " ms";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b() throws NoWhenBranchMatchedException {
        long j;
        int intValue;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: af.d
            public final Object invoke() {
                return com.braze.dispatch.f.c(this.a);
            }
        }, 6, (Object) null);
        final long j2 = this.g;
        if (this.f != com.braze.enums.e.NO_SESSION && !this.l) {
            int iOrdinal = this.j.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    a aVar = this.c;
                    aVar.getClass();
                    com.braze.configuration.b bVar = com.braze.configuration.b.DEVICE_OBJECT_ALLOWLIST_VALUE;
                    intValue = aVar.getIntValue("com_braze_data_flush_interval_bad_network", 60);
                } else if (iOrdinal == 2) {
                    a aVar2 = this.c;
                    aVar2.getClass();
                    com.braze.configuration.b bVar2 = com.braze.configuration.b.DEVICE_OBJECT_ALLOWLIST_VALUE;
                    intValue = aVar2.getIntValue("com_braze_data_flush_interval_good_network", 30);
                } else if (iOrdinal == 3) {
                    a aVar3 = this.c;
                    aVar3.getClass();
                    com.braze.configuration.b bVar3 = com.braze.configuration.b.DEVICE_OBJECT_ALLOWLIST_VALUE;
                    intValue = aVar3.getIntValue("com_braze_data_flush_interval_great_network", 10);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                j = ((long) intValue) * 1000;
            } else {
                j = -1;
            }
            this.g = j;
            if (j != -1 && j < 1000) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: af.j
                    public final Object invoke() {
                        return com.braze.dispatch.f.d(this.a);
                    }
                }, 6, (Object) null);
                this.g = 1000L;
            }
        } else {
            this.g = -1L;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: af.k
            public final Object invoke() {
                return com.braze.dispatch.f.b(this.a);
            }
        }, 6, (Object) null);
        if (j2 != this.g) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: af.l
                public final Object invoke() {
                    return com.braze.dispatch.f.b(j2, this);
                }
            }, 7, (Object) null);
            b(this.g);
        }
    }

    public static final String a(f fVar) {
        return "Data flush interval is " + fVar.g + " ms. Not scheduling a proceeding data flush.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.events.d dVar, Exception exc) throws NoWhenBranchMatchedException {
        try {
            dVar.b(exc, Throwable.class);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: af.e
                public final Object invoke() {
                    return com.braze.dispatch.f.a();
                }
            }, 4, (Object) null);
        }
    }

    public static final String a() {
        return "Failed to log throwable.";
    }

    public final void a(NetworkCapabilities networkCapabilities) {
        com.braze.enums.d dVar = this.j;
        com.braze.enums.d dVarA = com.braze.support.c.a(networkCapabilities);
        this.j = dVarA;
        if (dVar != dVarA) {
            this.b.b(new o(dVar, dVarA), o.class);
        }
        b();
    }

    public static final String c(long j) {
        return "Posting new sync runnable with delay " + j + " ms";
    }

    public static final String c(f fVar) {
        return "recalculateDispatchState called with session state: " + fVar.f + " lastNetworkLevel: " + fVar.j;
    }

    public final void a(com.braze.events.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "eventManager");
        dVar.c(a0.class, new IEventSubscriber() { // from class: af.o
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.dispatch.f.a(this.a, (a0) obj);
            }
        });
        dVar.c(b0.class, new IEventSubscriber() { // from class: af.p
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.dispatch.f.a(this.a, (b0) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(f fVar, a0 a0Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(a0Var, "it");
        fVar.f = com.braze.enums.e.OPEN_SESSION;
        fVar.b();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(f fVar, b0 b0Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(b0Var, "it");
        fVar.f = com.braze.enums.e.NO_SESSION;
        fVar.b();
    }

    public static final String b(f fVar) {
        return "currentIntervalMs: " + fVar.g;
    }

    public static final String b(long j, f fVar) {
        return "Data flush interval has changed from " + j + " ms to " + fVar.g + " ms after connectivity state change to: " + fVar.j + " and session state: " + fVar.f;
    }
}
