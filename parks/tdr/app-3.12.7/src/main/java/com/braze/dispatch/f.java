package com.braze.dispatch;

import Xa.C2057k;
import Xa.InterfaceC2085y0;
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
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f23817m = BrazeLogger.getBrazeLogTag((Class<?>) f.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f23819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f23820c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f23821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.braze.enums.f f23822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f23823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f23824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConnectivityManager f23825i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.braze.enums.e f23826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public InterfaceC2085y0 f23827k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f23828l;

    public f(Context context, d internalEventPublisher, a dataSyncConfigurationProvider) {
        C4448t.f(context, "context");
        C4448t.f(internalEventPublisher, "internalEventPublisher");
        C4448t.f(dataSyncConfigurationProvider, "dataSyncConfigurationProvider");
        this.f23818a = context;
        this.f23819b = internalEventPublisher;
        this.f23820c = dataSyncConfigurationProvider;
        this.f23822f = com.braze.enums.f.NO_SESSION;
        this.f23823g = -1L;
        Object systemService = context.getSystemService("connectivity");
        C4448t.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f23825i = (ConnectivityManager) systemService;
        this.f23826j = com.braze.enums.e.GOOD;
        this.f23821e = new b(this);
        a(internalEventPublisher);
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

    public final InterfaceC2085y0 a(final long j10) {
        if (this.f23823g >= 1000) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: F2.e
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.dispatch.f.a(j10, this);
                }
            }, 6, (Object) null);
            return C2057k.d(BrazeCoroutineScope.INSTANCE, null, null, new e(this, j10, null), 3, null);
        }
        Braze.INSTANCE.getInstance(this.f23818a).requestImmediateDataFlush();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: F2.f
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.dispatch.f.a(this.f1985a);
            }
        }, 7, (Object) null);
        return null;
    }

    public final void b(final long j10) {
        InterfaceC2085y0 interfaceC2085y0 = this.f23827k;
        if (interfaceC2085y0 != null) {
            InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
        }
        this.f23827k = null;
        if (this.f23823g >= 1000) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: F2.d
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.dispatch.f.c(j10);
                }
            }, 7, (Object) null);
            this.f23827k = a(j10);
        }
    }

    public final synchronized void c() {
        if (this.f23824h) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: F2.n
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.dispatch.f.d();
                }
            }, 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: F2.o
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.dispatch.f.e();
            }
        }, 7, (Object) null);
        ConnectivityManager connectivityManager = this.f23825i;
        b bVar = this.f23821e;
        if (bVar == null) {
            C4448t.w("connectivityNetworkCallback");
            bVar = null;
        }
        connectivityManager.registerDefaultNetworkCallback(bVar);
        a(this.f23825i.getNetworkCapabilities(this.f23825i.getActiveNetwork()));
        b(this.f23823g);
        this.f23824h = true;
    }

    public final synchronized void f() {
        if (!this.f23824h) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: F2.j
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.dispatch.f.g();
                }
            }, 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: F2.k
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.dispatch.f.h();
            }
        }, 7, (Object) null);
        InterfaceC2085y0 interfaceC2085y0 = this.f23827k;
        if (interfaceC2085y0 != null) {
            InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
        }
        this.f23827k = null;
        i();
        this.f23824h = false;
    }

    public final void i() {
        try {
            ConnectivityManager connectivityManager = this.f23825i;
            b bVar = this.f23821e;
            if (bVar == null) {
                C4448t.w("connectivityNetworkCallback");
                bVar = null;
            }
            connectivityManager.unregisterNetworkCallback(bVar);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: F2.c
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.dispatch.f.j();
                }
            }, 4, (Object) null);
        }
    }

    public static final String d(f fVar) {
        return "Flush interval was too low (" + fVar.f23823g + "), moving to minimum of 1000 ms";
    }

    public static final String a(long j10, f fVar) {
        return "Kicking off the Sync Job. initialDelaysMs: " + j10 + ": currentIntervalMs " + fVar.f23823g + " ms";
    }

    public final void b() {
        long j10;
        int intValue;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: F2.b
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.dispatch.f.c(this.f1981a);
            }
        }, 6, (Object) null);
        final long j11 = this.f23823g;
        if (this.f23822f != com.braze.enums.f.NO_SESSION && !this.f23828l) {
            int iOrdinal = this.f23826j.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    a aVar = this.f23820c;
                    aVar.getClass();
                    com.braze.configuration.b bVar = com.braze.configuration.b.DEVICE_OBJECT_ALLOWLIST_VALUE;
                    intValue = aVar.getIntValue("com_braze_data_flush_interval_bad_network", 60);
                } else if (iOrdinal == 2) {
                    a aVar2 = this.f23820c;
                    aVar2.getClass();
                    com.braze.configuration.b bVar2 = com.braze.configuration.b.DEVICE_OBJECT_ALLOWLIST_VALUE;
                    intValue = aVar2.getIntValue("com_braze_data_flush_interval_good_network", 30);
                } else if (iOrdinal == 3) {
                    a aVar3 = this.f23820c;
                    aVar3.getClass();
                    com.braze.configuration.b bVar3 = com.braze.configuration.b.DEVICE_OBJECT_ALLOWLIST_VALUE;
                    intValue = aVar3.getIntValue("com_braze_data_flush_interval_great_network", 10);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = ((long) intValue) * 1000;
            } else {
                j10 = -1;
            }
            this.f23823g = j10;
            if (j10 != -1 && j10 < 1000) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: F2.g
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.dispatch.f.d(this.f1986a);
                    }
                }, 6, (Object) null);
                this.f23823g = 1000L;
            }
        } else {
            this.f23823g = -1L;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: F2.h
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.dispatch.f.b(this.f1987a);
            }
        }, 6, (Object) null);
        if (j11 != this.f23823g) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: F2.i
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.dispatch.f.b(j11, this);
                }
            }, 7, (Object) null);
            b(this.f23823g);
        }
    }

    public static final String a(f fVar) {
        return "Data flush interval is " + fVar.f23823g + " ms. Not scheduling a proceeding data flush.";
    }

    public final void a(NetworkCapabilities networkCapabilities) {
        com.braze.enums.e eVar = this.f23826j;
        com.braze.enums.e eVarA = c.a(networkCapabilities);
        this.f23826j = eVarA;
        if (eVar != eVarA) {
            this.f23819b.b(new o(eVar, eVarA), o.class);
        }
        b();
    }

    public static final String c(long j10) {
        return "Posting new sync runnable with delay " + j10 + " ms";
    }

    public static final String c(f fVar) {
        return "recalculateDispatchState called with session state: " + fVar.f23822f + " lastNetworkLevel: " + fVar.f23826j;
    }

    public final void a(d eventManager) {
        C4448t.f(eventManager, "eventManager");
        eventManager.c(a0.class, new IEventSubscriber() { // from class: F2.l
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.dispatch.f.a(this.f1990a, (a0) obj);
            }
        });
        eventManager.c(b0.class, new IEventSubscriber() { // from class: F2.m
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.dispatch.f.a(this.f1991a, (b0) obj);
            }
        });
    }

    public static final void a(f fVar, a0 it) {
        C4448t.f(it, "it");
        fVar.f23822f = com.braze.enums.f.OPEN_SESSION;
        fVar.b();
    }

    public static final void a(f fVar, b0 it) {
        C4448t.f(it, "it");
        fVar.f23822f = com.braze.enums.f.NO_SESSION;
        fVar.b();
    }

    public static final String b(f fVar) {
        return "currentIntervalMs: " + fVar.f23823g;
    }

    public static final String b(long j10, f fVar) {
        return "Data flush interval has changed from " + j10 + " ms to " + fVar.f23823g + " ms after connectivity state change to: " + fVar.f23826j + " and session state: " + fVar.f23822f;
    }
}
