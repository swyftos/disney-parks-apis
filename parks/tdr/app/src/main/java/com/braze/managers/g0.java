package com.braze.managers;

import android.content.Context;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.DataStoreKey;
import com.braze.events.IEventSubscriber;
import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f14593i = TimeUnit.SECONDS.toMillis(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b3 f14594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.events.d f14595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.braze.communication.dust.j f14596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.braze.requests.util.c f14597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.braze.storage.a1 f14598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Xa.w0 f14599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Xa.w0 f14600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14601h;

    public g0(Context context, String str, String str2, b3 b3Var, com.braze.events.d dVar, com.braze.communication.dust.j jVar, com.braze.requests.util.c cVar) {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(dVar, "internalPublisher");
        kotlin.jvm.internal.t.f(jVar, "connector");
        kotlin.jvm.internal.t.f(cVar, "backoffStateProvider");
        this.f14594a = b3Var;
        this.f14595b = dVar;
        this.f14596c = jVar;
        this.f14597d = cVar;
        this.f14598e = new com.braze.storage.a1(context, str, str2);
        dVar.c(com.braze.events.internal.a0.class, new IEventSubscriber() { // from class: M2.a0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.g0.a(this.f2914a, (com.braze.events.internal.a0) obj);
            }
        });
        dVar.c(com.braze.events.internal.b0.class, new IEventSubscriber() { // from class: M2.l0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.g0.a(this.f2961a, (com.braze.events.internal.b0) obj);
            }
        });
        dVar.c(com.braze.events.internal.o.class, new IEventSubscriber() { // from class: M2.o0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.g0.a(this.f2976a, (com.braze.events.internal.o) obj);
            }
        });
        dVar.c(com.braze.events.internal.h.class, new IEventSubscriber() { // from class: M2.p0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.g0.a(this.f2980a, (com.braze.events.internal.h) obj);
            }
        });
    }

    public static final String b() {
        return "Ending DUST subscription";
    }

    public static final String c() {
        return "Saving rcs value from TTL message";
    }

    public static final String d() {
        return "Cancelling ending of DUST subscription on delay and resuming stream";
    }

    public static final String e() {
        return "Ending DUST subscription on a delay";
    }

    public static final String f() {
        return "Received dust config. Starting/resuming a new subscription";
    }

    public static final String h() {
        return "Connection attempt succeeded. Resetting attempts to 0";
    }

    public static final String i() {
        return "Max reconnect attempts reached. Not starting DUST subscription.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.models.dust.b bVar) throws NoWhenBranchMatchedException {
        g0 g0Var;
        if (bVar == null) {
            return;
        }
        final String str = bVar.f14768b;
        if (str != null) {
            g0Var = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.m0
                public final Object invoke() {
                    return com.braze.managers.g0.a(str);
                }
            }, 6, (Object) null);
        } else {
            g0Var = this;
        }
        ((com.braze.communication.dust.i) g0Var.f14596c).b();
        Xa.w0 w0Var = g0Var.f14600g;
        if (w0Var != null) {
            Xa.w0.a.a(w0Var, (CancellationException) null, 1, (Object) null);
        }
        BrazeCoroutineScope brazeCoroutineScope = BrazeCoroutineScope.INSTANCE;
        long j5 = bVar.f14767a;
        com.braze.requests.util.b bVar2 = (com.braze.requests.util.b) g0Var.f14597d;
        g0Var.f14600g = BrazeCoroutineScope.launchDelayed$default(brazeCoroutineScope, Long.valueOf(j5 + ((long) bVar2.a(bVar2.f15071b))), null, new b0(g0Var, null), 2, null);
    }

    public final void g() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.g0
            public final Object invoke() {
                return com.braze.managers.g0.h();
            }
        }, 7, (Object) null);
        this.f14601h = 0;
        ((com.braze.requests.util.b) this.f14597d).f15075f = 0;
    }

    public static final String b(com.braze.models.dust.g gVar) {
        return "Ingesting DUST message of type " + gVar.a() + "\n" + gVar;
    }

    public static final String c(long j5) {
        return "Scheduling stream reconnection in " + j5 + " ms";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(final long j5) throws NoWhenBranchMatchedException {
        Xa.w0 w0Var = this.f14600g;
        if (w0Var != null) {
            Xa.w0.a.a(w0Var, (CancellationException) null, 1, (Object) null);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.n0
            public final Object invoke() {
                return com.braze.managers.g0.c(j5);
            }
        }, 6, (Object) null);
        this.f14600g = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(j5), null, new c0(this, j5, null), 2, null);
    }

    public static final String b(Integer num) {
        return "Not scheduling dust reconnect for non-retriable response code: " + num;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.models.dust.c cVar) throws NoWhenBranchMatchedException {
        if (cVar == null) {
            return;
        }
        String str = cVar.f14771b;
        if (str != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.j0
                public final Object invoke() {
                    return com.braze.managers.g0.c();
                }
            }, 7, (Object) null);
            this.f14598e.writeData(DataStoreKey.DUST_RCS, str);
        }
        Long l5 = cVar.f14770a;
        if (l5 != null) {
            final long jLongValue = l5.longValue();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.k0
                public final Object invoke() {
                    return com.braze.managers.g0.a(jLongValue);
                }
            }, 7, (Object) null);
            b(jLongValue);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(g0 g0Var, com.braze.events.internal.a0 a0Var) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(a0Var, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.t0
            public final Object invoke() {
                return com.braze.managers.g0.d();
            }
        }, 7, (Object) null);
        Xa.w0 w0Var = g0Var.f14599f;
        if (w0Var != null) {
            Xa.w0.a.a(w0Var, (CancellationException) null, 1, (Object) null);
        }
        g0Var.a(true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(g0 g0Var, com.braze.events.internal.b0 b0Var) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(b0Var, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.v0
            public final Object invoke() {
                return com.braze.managers.g0.e();
            }
        }, 7, (Object) null);
        g0Var.f14599f = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(f14593i), null, new z(g0Var, null), 2, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(g0 g0Var, final com.braze.events.internal.o oVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(oVar, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.u0
            public final Object invoke() {
                return com.braze.managers.g0.a(oVar);
            }
        }, 7, (Object) null);
        com.braze.enums.e eVar = oVar.f14482b;
        com.braze.enums.e eVar2 = com.braze.enums.e.NONE;
        if (eVar == eVar2) {
            g0Var.a();
        } else if (oVar.f14481a == eVar2) {
            g0Var.a(true);
        }
    }

    public static final String a(com.braze.events.internal.o oVar) {
        return "Got network change event: " + oVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(g0 g0Var, final com.braze.events.internal.h hVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(hVar, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.r0
            public final Object invoke() {
                return com.braze.managers.g0.f();
            }
        }, 7, (Object) null);
        com.braze.storage.a1 a1Var = g0Var.f14598e;
        DataStoreKey dataStoreKey = DataStoreKey.MITE_KEY;
        String string = a1Var.readString(dataStoreKey, "");
        if (string == null || string.length() == 0) {
            string = null;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.s0
            public final Object invoke() {
                return com.braze.managers.g0.a(hVar);
            }
        }, 7, (Object) null);
        String str = hVar.f14469a;
        if (str != null) {
            g0Var.f14598e.writeData(dataStoreKey, str);
        }
        String str2 = hVar.f14470b;
        if (str2 != null) {
            g0Var.f14598e.writeData(DataStoreKey.DUST_HOST, str2);
        }
        String str3 = hVar.f14471c;
        if (str3 != null) {
            g0Var.f14598e.writeData(DataStoreKey.DUST_AUTH, str3);
        }
        g0Var.a(kotlin.jvm.internal.t.a(string, hVar.f14469a));
    }

    public static final String a(com.braze.events.internal.h hVar) {
        return "Setting dust config: mite=" + hVar.b() + ", host=" + hVar.a();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final boolean z4) throws NoWhenBranchMatchedException {
        Xa.w0 w0Var = this.f14600g;
        String str = null;
        if (w0Var != null) {
            Xa.w0.a.a(w0Var, (CancellationException) null, 1, (Object) null);
        }
        if (this.f14601h > 10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.b0
                public final Object invoke() {
                    return com.braze.managers.g0.i();
                }
            }, 7, (Object) null);
            return;
        }
        final String string = this.f14598e.readString(DataStoreKey.MITE_KEY, "");
        if (string == null || string.length() == 0) {
            string = null;
        }
        final String string2 = this.f14598e.readString(DataStoreKey.DUST_HOST, "");
        if (string2 == null || string2.length() == 0) {
            string2 = null;
        }
        final String string3 = this.f14598e.readString(DataStoreKey.DUST_AUTH, "");
        if (string3 == null || string3.length() == 0) {
            string3 = null;
        }
        String string4 = this.f14598e.readString(DataStoreKey.DUST_RCS, "");
        if (string4 != null && string4.length() != 0) {
            str = string4;
        }
        if (string != null && string2 != null && string3 != null && this.f14594a.F()) {
            final String strA = a0.a(string2, string, string3, str, this.f14601h);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.c0
                public final Object invoke() {
                    return com.braze.managers.g0.a(z4, string, strA);
                }
            }, 7, (Object) null);
            ((com.braze.communication.dust.i) this.f14596c).a(strA, new d0(this), new e0(this), new f0(this), z4);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.d0
            public final Object invoke() {
                return com.braze.managers.g0.a(string, string2, string3, this);
            }
        }, 7, (Object) null);
    }

    public static final String a(String str, String str2, String str3, g0 g0Var) {
        return "Cannot start dust subscription: mite=" + str + ", host=" + str2 + ", auth=" + (str3 != null) + ", enabled=" + g0Var.f14594a.F();
    }

    public static final String a(boolean z4, String str, String str2) {
        return "Starting (resume = " + z4 + ") DUST subscription for mite: " + str + " to url: " + str2;
    }

    public final void a() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.q0
            public final Object invoke() {
                return com.braze.managers.g0.b();
            }
        }, 7, (Object) null);
        Xa.w0 w0Var = this.f14600g;
        if (w0Var != null) {
            Xa.w0.a.a(w0Var, (CancellationException) null, 1, (Object) null);
        }
        this.f14600g = null;
        ((com.braze.communication.dust.i) this.f14596c).b();
    }

    public final void a(final com.braze.models.dust.g gVar) {
        kotlin.jvm.internal.t.f(gVar, "dm");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.h0
            public final Object invoke() {
                return com.braze.managers.g0.b(gVar);
            }
        }, 7, (Object) null);
        final com.braze.models.dust.f fVarA = gVar.a();
        int iOrdinal = fVarA.ordinal();
        if (iOrdinal == 1) {
            com.braze.events.d dVar = this.f14595b;
            com.braze.requests.c cVar = com.braze.requests.c.SESSION_START;
            dVar.b(new com.braze.events.internal.e(), com.braze.events.internal.e.class);
            return;
        }
        if (iOrdinal == 2) {
            a(gVar instanceof com.braze.models.dust.c ? (com.braze.models.dust.c) gVar : null);
        } else if (iOrdinal != 3) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.i0
                public final Object invoke() {
                    return com.braze.managers.g0.a(fVarA);
                }
            }, 6, (Object) null);
        } else {
            a(gVar instanceof com.braze.models.dust.b ? (com.braze.models.dust.b) gVar : null);
        }
    }

    public static final String a(com.braze.models.dust.f fVar) {
        return "Lacked logic to ingest message! Type: " + fVar;
    }

    public static final String a(long j5) {
        return "Scheduling reconnection in " + j5 + "ms";
    }

    public static final String a(String str) {
        return "Received disconnect and retry request. Reason: " + str;
    }

    public final void a(final Integer num) {
        this.f14601h++;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.e0
            public final Object invoke() {
                return com.braze.managers.g0.a(this.f2932a, num);
            }
        }, 7, (Object) null);
        Xa.w0 w0Var = this.f14600g;
        if (w0Var != null) {
            Xa.w0.a.a(w0Var, (CancellationException) null, 1, (Object) null);
        }
        Pa.e eVar = com.braze.communication.dust.i.f14301g;
        if (num != null && eVar.s(num.intValue())) {
            com.braze.requests.util.b bVar = (com.braze.requests.util.b) this.f14597d;
            b(bVar.a(bVar.f15071b));
        } else {
            Pa.e eVar2 = com.braze.communication.dust.i.f14300f;
            if (num != null) {
                eVar2.s(num.intValue());
            }
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.f0
                public final Object invoke() {
                    return com.braze.managers.g0.b(num);
                }
            }, 7, (Object) null);
        }
    }

    public static final String a(g0 g0Var, Integer num) {
        return "Connection attempt failed. Attempts now at: " + g0Var.f14601h + ". Response code: " + num;
    }
}
