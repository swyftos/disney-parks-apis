package com.braze.dispatch;

import Ca.i;
import Xa.L;
import Xa.w0;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import com.braze.Braze;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IEventSubscriber;
import com.braze.events.d;
import com.braze.events.internal.a0;
import com.braze.events.internal.b0;
import com.braze.events.internal.o;
import com.braze.support.BrazeLogger;
import com.braze.support.c;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f14339m = BrazeLogger.getBrazeLogTag((Class<?>) f.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f14341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f14342c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f14343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.braze.enums.f f14344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f14345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f14346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConnectivityManager f14347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.braze.enums.e f14348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public w0 f14349k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f14350l;

    public f(Context context, d dVar, a aVar) {
        t.f(context, "context");
        t.f(dVar, "internalEventPublisher");
        t.f(aVar, "dataSyncConfigurationProvider");
        this.f14340a = context;
        this.f14341b = dVar;
        this.f14342c = aVar;
        this.f14344f = com.braze.enums.f.NO_SESSION;
        this.f14345g = -1L;
        Object systemService = context.getSystemService("connectivity");
        t.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f14347i = (ConnectivityManager) systemService;
        this.f14348j = com.braze.enums.e.GOOD;
        this.f14343e = new b(this);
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
    public final w0 a(final long j5) throws NoWhenBranchMatchedException {
        if (this.f14345g >= 1000) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: G2.e
                public final Object invoke() {
                    return com.braze.dispatch.f.a(j5, this);
                }
            }, 6, (Object) null);
            return Xa.g.d(BrazeCoroutineScope.INSTANCE, (i) null, (L) null, new e(this, j5, null), 3, (Object) null);
        }
        Braze.INSTANCE.getInstance(this.f14340a).requestImmediateDataFlush();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: G2.f
            public final Object invoke() {
                return com.braze.dispatch.f.a(this.f1105a);
            }
        }, 7, (Object) null);
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(final long j5) throws NoWhenBranchMatchedException {
        w0 w0Var = this.f14349k;
        if (w0Var != null) {
            w0.a.a(w0Var, (CancellationException) null, 1, (Object) null);
        }
        this.f14349k = null;
        if (this.f14345g >= 1000) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: G2.d
                public final Object invoke() {
                    return com.braze.dispatch.f.c(j5);
                }
            }, 7, (Object) null);
            this.f14349k = a(j5);
        }
    }

    public final synchronized void c() {
        if (this.f14346h) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: G2.n
                public final Object invoke() {
                    return com.braze.dispatch.f.d();
                }
            }, 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: G2.o
            public final Object invoke() {
                return com.braze.dispatch.f.e();
            }
        }, 7, (Object) null);
        ConnectivityManager connectivityManager = this.f14347i;
        b bVar = this.f14343e;
        if (bVar == null) {
            t.w("connectivityNetworkCallback");
            bVar = null;
        }
        connectivityManager.registerDefaultNetworkCallback(bVar);
        a(this.f14347i.getNetworkCapabilities(this.f14347i.getActiveNetwork()));
        b(this.f14345g);
        this.f14346h = true;
    }

    public final synchronized void f() {
        if (!this.f14346h) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: G2.j
                public final Object invoke() {
                    return com.braze.dispatch.f.g();
                }
            }, 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: G2.k
            public final Object invoke() {
                return com.braze.dispatch.f.h();
            }
        }, 7, (Object) null);
        w0 w0Var = this.f14349k;
        if (w0Var != null) {
            w0.a.a(w0Var, (CancellationException) null, 1, (Object) null);
        }
        this.f14349k = null;
        i();
        this.f14346h = false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void i() throws NoWhenBranchMatchedException {
        try {
            ConnectivityManager connectivityManager = this.f14347i;
            b bVar = this.f14343e;
            if (bVar == null) {
                t.w("connectivityNetworkCallback");
                bVar = null;
            }
            connectivityManager.unregisterNetworkCallback(bVar);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: G2.c
                public final Object invoke() {
                    return com.braze.dispatch.f.j();
                }
            }, 4, (Object) null);
        }
    }

    public static final String d(f fVar) {
        return "Flush interval was too low (" + fVar.f14345g + "), moving to minimum of 1000 ms";
    }

    public static final String a(long j5, f fVar) {
        return "Kicking off the Sync Job. initialDelaysMs: " + j5 + ": currentIntervalMs " + fVar.f14345g + " ms";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b() throws NoWhenBranchMatchedException {
        long j5;
        int intValue;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: G2.b
            public final Object invoke() {
                return com.braze.dispatch.f.c(this.f1101a);
            }
        }, 6, (Object) null);
        final long j6 = this.f14345g;
        if (this.f14344f != com.braze.enums.f.NO_SESSION && !this.f14350l) {
            int iOrdinal = this.f14348j.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    a aVar = this.f14342c;
                    aVar.getClass();
                    com.braze.configuration.b bVar = com.braze.configuration.b.DEVICE_OBJECT_ALLOWLIST_VALUE;
                    intValue = aVar.getIntValue("com_braze_data_flush_interval_bad_network", 60);
                } else if (iOrdinal == 2) {
                    a aVar2 = this.f14342c;
                    aVar2.getClass();
                    com.braze.configuration.b bVar2 = com.braze.configuration.b.DEVICE_OBJECT_ALLOWLIST_VALUE;
                    intValue = aVar2.getIntValue("com_braze_data_flush_interval_good_network", 30);
                } else if (iOrdinal == 3) {
                    a aVar3 = this.f14342c;
                    aVar3.getClass();
                    com.braze.configuration.b bVar3 = com.braze.configuration.b.DEVICE_OBJECT_ALLOWLIST_VALUE;
                    intValue = aVar3.getIntValue("com_braze_data_flush_interval_great_network", 10);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                j5 = ((long) intValue) * 1000;
            } else {
                j5 = -1;
            }
            this.f14345g = j5;
            if (j5 != -1 && j5 < 1000) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: G2.g
                    public final Object invoke() {
                        return com.braze.dispatch.f.d(this.f1106a);
                    }
                }, 6, (Object) null);
                this.f14345g = 1000L;
            }
        } else {
            this.f14345g = -1L;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: G2.h
            public final Object invoke() {
                return com.braze.dispatch.f.b(this.f1107a);
            }
        }, 6, (Object) null);
        if (j6 != this.f14345g) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: G2.i
                public final Object invoke() {
                    return com.braze.dispatch.f.b(j6, this);
                }
            }, 7, (Object) null);
            b(this.f14345g);
        }
    }

    public static final String a(f fVar) {
        return "Data flush interval is " + fVar.f14345g + " ms. Not scheduling a proceeding data flush.";
    }

    public final void a(NetworkCapabilities networkCapabilities) {
        com.braze.enums.e eVar = this.f14348j;
        com.braze.enums.e eVarA = c.a(networkCapabilities);
        this.f14348j = eVarA;
        if (eVar != eVarA) {
            this.f14341b.b(new o(eVar, eVarA), o.class);
        }
        b();
    }

    public static final String c(long j5) {
        return "Posting new sync runnable with delay " + j5 + " ms";
    }

    public static final String c(f fVar) {
        return "recalculateDispatchState called with session state: " + fVar.f14344f + " lastNetworkLevel: " + fVar.f14348j;
    }

    public final void a(d dVar) {
        t.f(dVar, "eventManager");
        dVar.c(a0.class, new IEventSubscriber() { // from class: G2.l
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.dispatch.f.a(this.f1110a, (a0) obj);
            }
        });
        dVar.c(b0.class, new IEventSubscriber() { // from class: G2.m
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.dispatch.f.a(this.f1111a, (b0) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(f fVar, a0 a0Var) throws NoWhenBranchMatchedException {
        t.f(a0Var, "it");
        fVar.f14344f = com.braze.enums.f.OPEN_SESSION;
        fVar.b();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(f fVar, b0 b0Var) throws NoWhenBranchMatchedException {
        t.f(b0Var, "it");
        fVar.f14344f = com.braze.enums.f.NO_SESSION;
        fVar.b();
    }

    public static final String b(f fVar) {
        return "currentIntervalMs: " + fVar.f14345g;
    }

    public static final String b(long j5, f fVar) {
        return "Data flush interval has changed from " + j5 + " ms to " + fVar.f14345g + " ms after connectivity state change to: " + fVar.f14348j + " and session state: " + fVar.f14344f;
    }
}
