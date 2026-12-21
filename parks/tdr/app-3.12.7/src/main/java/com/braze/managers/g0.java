package com.braze.managers;

import Xa.InterfaceC2085y0;
import android.content.Context;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.DataStoreKey;
import com.braze.events.IEventSubscriber;
import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import java.util.concurrent.TimeUnit;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f24071i = TimeUnit.SECONDS.toMillis(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b3 f24072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.events.d f24073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.braze.communication.dust.j f24074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.braze.requests.util.c f24075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.braze.storage.a1 f24076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC2085y0 f24077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC2085y0 f24078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f24079h;

    public g0(Context context, String str, String apiKey, b3 serverConfigStorageProvider, com.braze.events.d internalPublisher, com.braze.communication.dust.j connector, com.braze.requests.util.c backoffStateProvider) {
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        C4448t.f(serverConfigStorageProvider, "serverConfigStorageProvider");
        C4448t.f(internalPublisher, "internalPublisher");
        C4448t.f(connector, "connector");
        C4448t.f(backoffStateProvider, "backoffStateProvider");
        this.f24072a = serverConfigStorageProvider;
        this.f24073b = internalPublisher;
        this.f24074c = connector;
        this.f24075d = backoffStateProvider;
        this.f24076e = new com.braze.storage.a1(context, str, apiKey);
        internalPublisher.c(com.braze.events.internal.a0.class, new IEventSubscriber() { // from class: L2.a0
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.g0.a(this.f5237a, (com.braze.events.internal.a0) obj);
            }
        });
        internalPublisher.c(com.braze.events.internal.b0.class, new IEventSubscriber() { // from class: L2.l0
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.g0.a(this.f5284a, (com.braze.events.internal.b0) obj);
            }
        });
        internalPublisher.c(com.braze.events.internal.o.class, new IEventSubscriber() { // from class: L2.o0
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.g0.a(this.f5299a, (com.braze.events.internal.o) obj);
            }
        });
        internalPublisher.c(com.braze.events.internal.h.class, new IEventSubscriber() { // from class: L2.p0
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.g0.a(this.f5303a, (com.braze.events.internal.h) obj);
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

    public final void a(com.braze.models.dust.b bVar) {
        g0 g0Var;
        if (bVar == null) {
            return;
        }
        final String str = bVar.f24246b;
        if (str != null) {
            g0Var = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.m0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.g0.a(str);
                }
            }, 6, (Object) null);
        } else {
            g0Var = this;
        }
        ((com.braze.communication.dust.i) g0Var.f24074c).b();
        InterfaceC2085y0 interfaceC2085y0 = g0Var.f24078g;
        if (interfaceC2085y0 != null) {
            InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
        }
        BrazeCoroutineScope brazeCoroutineScope = BrazeCoroutineScope.INSTANCE;
        long j10 = bVar.f24245a;
        com.braze.requests.util.b bVar2 = (com.braze.requests.util.b) g0Var.f24075d;
        g0Var.f24078g = BrazeCoroutineScope.launchDelayed$default(brazeCoroutineScope, Long.valueOf(j10 + ((long) bVar2.a(bVar2.f24549b))), null, new b0(g0Var, null), 2, null);
    }

    public final void g() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.g0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.g0.h();
            }
        }, 7, (Object) null);
        this.f24079h = 0;
        ((com.braze.requests.util.b) this.f24075d).f24553f = 0;
    }

    public static final String b(com.braze.models.dust.g gVar) {
        return "Ingesting DUST message of type " + gVar.a() + "\n" + gVar;
    }

    public static final String c(long j10) {
        return "Scheduling stream reconnection in " + j10 + " ms";
    }

    public final void b(final long j10) {
        InterfaceC2085y0 interfaceC2085y0 = this.f24078g;
        if (interfaceC2085y0 != null) {
            InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.n0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.g0.c(j10);
            }
        }, 6, (Object) null);
        this.f24078g = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(j10), null, new c0(this, j10, null), 2, null);
    }

    public static final String b(Integer num) {
        return "Not scheduling dust reconnect for non-retriable response code: " + num;
    }

    public final void a(com.braze.models.dust.c cVar) {
        if (cVar == null) {
            return;
        }
        String str = cVar.f24249b;
        if (str != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.j0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.g0.c();
                }
            }, 7, (Object) null);
            this.f24076e.writeData(DataStoreKey.DUST_RCS, str);
        }
        Long l10 = cVar.f24248a;
        if (l10 != null) {
            final long jLongValue = l10.longValue();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.k0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.g0.a(jLongValue);
                }
            }, 7, (Object) null);
            b(jLongValue);
        }
    }

    public static final void a(g0 g0Var, com.braze.events.internal.a0 it) {
        C4448t.f(it, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.t0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.g0.d();
            }
        }, 7, (Object) null);
        InterfaceC2085y0 interfaceC2085y0 = g0Var.f24077f;
        if (interfaceC2085y0 != null) {
            InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
        }
        g0Var.a(true);
    }

    public static final void a(g0 g0Var, com.braze.events.internal.b0 it) {
        C4448t.f(it, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.v0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.g0.e();
            }
        }, 7, (Object) null);
        g0Var.f24077f = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(f24071i), null, new z(g0Var, null), 2, null);
    }

    public static final void a(g0 g0Var, final com.braze.events.internal.o it) {
        C4448t.f(it, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.u0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.g0.a(it);
            }
        }, 7, (Object) null);
        com.braze.enums.e eVar = it.f23960b;
        com.braze.enums.e eVar2 = com.braze.enums.e.NONE;
        if (eVar == eVar2) {
            g0Var.a();
        } else if (it.f23959a == eVar2) {
            g0Var.a(true);
        }
    }

    public static final String a(com.braze.events.internal.o oVar) {
        return "Got network change event: " + oVar;
    }

    public static final void a(g0 g0Var, final com.braze.events.internal.h it) {
        C4448t.f(it, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.r0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.g0.f();
            }
        }, 7, (Object) null);
        com.braze.storage.a1 a1Var = g0Var.f24076e;
        DataStoreKey dataStoreKey = DataStoreKey.MITE_KEY;
        String string = a1Var.readString(dataStoreKey, "");
        if (string == null || string.length() == 0) {
            string = null;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.s0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.g0.a(it);
            }
        }, 7, (Object) null);
        String str = it.f23947a;
        if (str != null) {
            g0Var.f24076e.writeData(dataStoreKey, str);
        }
        String str2 = it.f23948b;
        if (str2 != null) {
            g0Var.f24076e.writeData(DataStoreKey.DUST_HOST, str2);
        }
        String str3 = it.f23949c;
        if (str3 != null) {
            g0Var.f24076e.writeData(DataStoreKey.DUST_AUTH, str3);
        }
        g0Var.a(C4448t.a(string, it.f23947a));
    }

    public static final String a(com.braze.events.internal.h hVar) {
        return "Setting dust config: mite=" + hVar.b() + ", host=" + hVar.a();
    }

    public final void a(final boolean z10) {
        InterfaceC2085y0 interfaceC2085y0 = this.f24078g;
        String str = null;
        if (interfaceC2085y0 != null) {
            InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
        }
        if (this.f24079h > 10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.b0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.g0.i();
                }
            }, 7, (Object) null);
            return;
        }
        final String string = this.f24076e.readString(DataStoreKey.MITE_KEY, "");
        if (string == null || string.length() == 0) {
            string = null;
        }
        final String string2 = this.f24076e.readString(DataStoreKey.DUST_HOST, "");
        if (string2 == null || string2.length() == 0) {
            string2 = null;
        }
        final String string3 = this.f24076e.readString(DataStoreKey.DUST_AUTH, "");
        if (string3 == null || string3.length() == 0) {
            string3 = null;
        }
        String string4 = this.f24076e.readString(DataStoreKey.DUST_RCS, "");
        if (string4 != null && string4.length() != 0) {
            str = string4;
        }
        if (string != null && string2 != null && string3 != null && this.f24072a.F()) {
            final String strA = a0.a(string2, string, string3, str, this.f24079h);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.c0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.g0.a(z10, string, strA);
                }
            }, 7, (Object) null);
            ((com.braze.communication.dust.i) this.f24074c).a(strA, new d0(this), new e0(this), new f0(this), z10);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.d0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.g0.a(string, string2, string3, this);
            }
        }, 7, (Object) null);
    }

    public static final String a(String str, String str2, String str3, g0 g0Var) {
        return "Cannot start dust subscription: mite=" + str + ", host=" + str2 + ", auth=" + (str3 != null) + ", enabled=" + g0Var.f24072a.F();
    }

    public static final String a(boolean z10, String str, String str2) {
        return "Starting (resume = " + z10 + ") DUST subscription for mite: " + str + " to url: " + str2;
    }

    public final void a() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.q0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.g0.b();
            }
        }, 7, (Object) null);
        InterfaceC2085y0 interfaceC2085y0 = this.f24078g;
        if (interfaceC2085y0 != null) {
            InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
        }
        this.f24078g = null;
        ((com.braze.communication.dust.i) this.f24074c).b();
    }

    public final void a(final com.braze.models.dust.g dm) {
        C4448t.f(dm, "dm");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.h0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.g0.b(dm);
            }
        }, 7, (Object) null);
        final com.braze.models.dust.f fVarA = dm.a();
        int iOrdinal = fVarA.ordinal();
        if (iOrdinal == 1) {
            com.braze.events.d dVar = this.f24073b;
            com.braze.requests.c cVar = com.braze.requests.c.SESSION_START;
            dVar.b(new com.braze.events.internal.e(), com.braze.events.internal.e.class);
            return;
        }
        if (iOrdinal == 2) {
            a(dm instanceof com.braze.models.dust.c ? (com.braze.models.dust.c) dm : null);
        } else if (iOrdinal != 3) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.i0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.g0.a(fVarA);
                }
            }, 6, (Object) null);
        } else {
            a(dm instanceof com.braze.models.dust.b ? (com.braze.models.dust.b) dm : null);
        }
    }

    public static final String a(com.braze.models.dust.f fVar) {
        return "Lacked logic to ingest message! Type: " + fVar;
    }

    public static final String a(long j10) {
        return "Scheduling reconnection in " + j10 + "ms";
    }

    public static final String a(String str) {
        return "Received disconnect and retry request. Reason: " + str;
    }

    public final void a(final Integer num) {
        this.f24079h++;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.e0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.g0.a(this.f5255a, num);
            }
        }, 7, (Object) null);
        InterfaceC2085y0 interfaceC2085y0 = this.f24078g;
        if (interfaceC2085y0 != null) {
            InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
        }
        Pa.e eVar = com.braze.communication.dust.i.f23779g;
        if (num != null && eVar.s(num.intValue())) {
            com.braze.requests.util.b bVar = (com.braze.requests.util.b) this.f24075d;
            b(bVar.a(bVar.f24549b));
        } else {
            Pa.e eVar2 = com.braze.communication.dust.i.f23778f;
            if (num != null) {
                eVar2.s(num.intValue());
            }
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.f0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.g0.b(num);
                }
            }, 7, (Object) null);
        }
    }

    public static final String a(g0 g0Var, Integer num) {
        return "Connection attempt failed. Attempts now at: " + g0Var.f24079h + ". Response code: " + num;
    }
}
