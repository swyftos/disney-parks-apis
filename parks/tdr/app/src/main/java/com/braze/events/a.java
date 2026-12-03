package com.braze.events;

import android.content.Context;
import com.braze.Braze;
import com.braze.BrazeInternal;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.internal.a0;
import com.braze.events.internal.e0;
import com.braze.events.internal.f0;
import com.braze.events.internal.g0;
import com.braze.events.internal.m;
import com.braze.events.internal.n;
import com.braze.events.internal.u;
import com.braze.events.internal.w;
import com.braze.events.internal.y;
import com.braze.events.internal.z;
import com.braze.managers.BrazeGeofenceManager;
import com.braze.managers.h0;
import com.braze.managers.j;
import com.braze.managers.k0;
import com.braze.managers.p;
import com.braze.managers.r;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.models.k;
import com.braze.models.outgoing.l;
import com.braze.requests.g;
import com.braze.requests.o;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.b3;
import com.braze.storage.n3;
import com.braze.storage.o0;
import com.braze.storage.p0;
import com.braze.storage.v0;
import com.braze.storage.w2;
import com.braze.storage.y2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import com.braze.triggers.events.i;
import com.braze.triggers.managers.f;
import com.braze.triggers.managers.h;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import lb.W0;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final AtomicBoolean f14404A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final AtomicBoolean f14405B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f14407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f14408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f14409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n3 f14410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v0 f14411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f14412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f14413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h0 f14414i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final BrazeGeofenceManager f14415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f14416k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final BrazeConfigurationProvider f14417l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.braze.storage.p f14418m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final w2 f14419n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b3 f14420o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final k0 f14421p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.braze.managers.v0 f14422q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final j f14423r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicBoolean f14424s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicBoolean f14425t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public e0 f14426u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AtomicBoolean f14427v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final AtomicBoolean f14428w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final AtomicBoolean f14429x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final AtomicBoolean f14430y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final AtomicBoolean f14431z;

    public a(Context context, p pVar, e eVar, r rVar, n3 n3Var, v0 v0Var, f fVar, h hVar, h0 h0Var, BrazeGeofenceManager brazeGeofenceManager, e eVar2, BrazeConfigurationProvider brazeConfigurationProvider, com.braze.storage.p pVar2, w2 w2Var, b3 b3Var, k0 k0Var, com.braze.managers.v0 v0Var2, j jVar) {
        t.f(context, "applicationContext");
        t.f(pVar, "locationManager");
        t.f(eVar, "internalEventPublisher");
        t.f(rVar, "brazeManager");
        t.f(n3Var, "userCache");
        t.f(v0Var, "deviceCache");
        t.f(fVar, "triggerManager");
        t.f(hVar, "triggerReEligibilityManager");
        t.f(h0Var, "eventStorageManager");
        t.f(brazeGeofenceManager, "geofenceManager");
        t.f(eVar2, "externalEventPublisher");
        t.f(brazeConfigurationProvider, "configurationProvider");
        t.f(pVar2, "contentCardsStorageProvider");
        t.f(w2Var, "sdkMetadataCache");
        t.f(b3Var, "serverConfigStorageProvider");
        t.f(k0Var, "featureFlagsManager");
        t.f(v0Var2, "pushDeliveryManager");
        t.f(jVar, "bannersManager");
        this.f14406a = context;
        this.f14407b = pVar;
        this.f14408c = eVar;
        this.f14409d = rVar;
        this.f14410e = n3Var;
        this.f14411f = v0Var;
        this.f14412g = fVar;
        this.f14413h = hVar;
        this.f14414i = h0Var;
        this.f14415j = brazeGeofenceManager;
        this.f14416k = eVar2;
        this.f14417l = brazeConfigurationProvider;
        this.f14418m = pVar2;
        this.f14419n = w2Var;
        this.f14420o = b3Var;
        this.f14421p = k0Var;
        this.f14422q = v0Var2;
        this.f14423r = jVar;
        this.f14424s = new AtomicBoolean(false);
        this.f14425t = new AtomicBoolean(false);
        this.f14427v = new AtomicBoolean(false);
        this.f14428w = new AtomicBoolean(false);
        this.f14429x = new AtomicBoolean(false);
        this.f14430y = new AtomicBoolean(false);
        this.f14431z = new AtomicBoolean(false);
        this.f14404A = new AtomicBoolean(false);
        this.f14405B = new AtomicBoolean(false);
    }

    public static final String J() {
        return "Requesting Banners refresh on session created event due to configuration.";
    }

    public static final String K() {
        return "Banners already initialized. Not retrieving.";
    }

    public static final String M() {
        return "Requesting Content Card refresh on session created event due to configuration.";
    }

    public static final String N() {
        return "Content Cards already initialized. Not retrieving.";
    }

    public static final String P() {
        return "Starting DUST subscription due to configuration.";
    }

    public static final String Q() {
        return "DUST initial subscription already started. Not starting again.";
    }

    public static final String S() {
        return "Requesting Feature Flags refresh on session created event due to configuration.";
    }

    public static final String T() {
        return "Feature Flags already initialized. Not retrieving.";
    }

    public static final String V() {
        return "Requesting Push Max request on session created event due to configuration.";
    }

    public static final String W() {
        return "Push Max already requested for this session. Not requesting again.";
    }

    public static final String Y() {
        return "Doing Debugger Handshake.";
    }

    public static final String Z() {
        return "Debugger Initialization already attempted. Not doing Debugger initialization again.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.events.internal.a aVar2) throws NoWhenBranchMatchedException {
        t.f(aVar2, "<destruct>");
        ((d) aVar.f14416k).b(aVar.f14423r.a(aVar2.f14444a), BannersUpdatedEvent.class);
    }

    public static final String b() {
        return "Failed to request a content card refresh.";
    }

    public static final String b0() {
        return "Performing push delivery event flush";
    }

    public static final String c() {
        return "Requesting Braze Geofence refresh on session created event due to configuration.";
    }

    public static final String d() {
        return "Not automatically requesting Braze Geofence refresh on session created event due to configuration.";
    }

    public static final String d0() {
        return "Requesting trigger refresh in next sync";
    }

    public static final String e() {
        return "Session created event for new session received.";
    }

    public static final String f() {
        return "Session start event for new session received.";
    }

    public static final String g() {
        return "Not automatically requesting Content Card refresh on session created event due to server configuration.";
    }

    public static final String h() {
        return "Not automatically requesting Feature Flags refresh on session created event due to server configuration.";
    }

    public static final String i() {
        return "Not automatically requesting Push Max on session created event due to server configuration.";
    }

    public static final String j() {
        return "Not automatically starting DUST subscription on session created event due to server configuration.";
    }

    public static final String k() {
        return "Not automatically requesting Banners refresh on session created event due to server configuration.";
    }

    public static final String l() {
        return "Not automatically starting SDK Debugger on session created event due to server configuration.";
    }

    public static final String m() {
        return "Failed to log the storage exception.";
    }

    public static final String n() {
        return "Requesting trigger update due to trigger-eligible push click event";
    }

    public static final String u() {
        return "Failed to log error.";
    }

    public final IEventSubscriber A() {
        return new IEventSubscriber() { // from class: I2.i
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1340a, (com.braze.events.internal.y) obj);
            }
        };
    }

    public final IEventSubscriber B() {
        return new IEventSubscriber() { // from class: I2.V
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1311a, (com.braze.events.internal.z) obj);
            }
        };
    }

    public final IEventSubscriber C() {
        return new IEventSubscriber() { // from class: I2.d
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1326a, (com.braze.events.internal.a0) obj);
            }
        };
    }

    public final IEventSubscriber D() {
        return new IEventSubscriber() { // from class: I2.w
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1345a, (com.braze.exceptions.b) obj);
            }
        };
    }

    public final IEventSubscriber E() {
        return new IEventSubscriber() { // from class: I2.h
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1338a, (com.braze.events.internal.e0) obj);
            }
        };
    }

    public final IEventSubscriber F() {
        return new IEventSubscriber() { // from class: I2.f
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.events.a.a(this.f1332a, (com.braze.events.internal.f0) obj);
            }
        };
    }

    public final IEventSubscriber G() {
        return new IEventSubscriber() { // from class: I2.X
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.events.a.a(this.f1313a, (com.braze.events.internal.g0) obj);
            }
        };
    }

    public final IEventSubscriber H() {
        return new IEventSubscriber() { // from class: I2.W
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1312a, (com.braze.events.internal.h0) obj);
            }
        };
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void I() throws NoWhenBranchMatchedException {
        if (!this.f14404A.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.N
                public final Object invoke() {
                    return com.braze.events.a.K();
                }
            }, 7, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.M
                public final Object invoke() {
                    return com.braze.events.a.J();
                }
            }, 7, (Object) null);
            this.f14423r.a();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void L() throws NoWhenBranchMatchedException {
        if (!this.f14428w.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.y
                public final Object invoke() {
                    return com.braze.events.a.N();
                }
            }, 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.x
            public final Object invoke() {
                return com.braze.events.a.M();
            }
        }, 7, (Object) null);
        r rVar = this.f14409d;
        com.braze.storage.p pVar = this.f14418m;
        rVar.a(pVar.f15255d, pVar.f15256e, 0, com.braze.requests.c.SESSION_START);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void O() throws NoWhenBranchMatchedException {
        if (!this.f14431z.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.P
                public final Object invoke() {
                    return com.braze.events.a.Q();
                }
            }, 7, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.O
                public final Object invoke() {
                    return com.braze.events.a.P();
                }
            }, 7, (Object) null);
            this.f14409d.t();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void R() throws NoWhenBranchMatchedException {
        if (!this.f14429x.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.L
                public final Object invoke() {
                    return com.braze.events.a.T();
                }
            }, 7, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.K
                public final Object invoke() {
                    return com.braze.events.a.S();
                }
            }, 7, (Object) null);
            this.f14421p.f14672d.q();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void U() throws NoWhenBranchMatchedException {
        if (!this.f14430y.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.r
                public final Object invoke() {
                    return com.braze.events.a.W();
                }
            }, 7, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.q
                public final Object invoke() {
                    return com.braze.events.a.V();
                }
            }, 7, (Object) null);
            this.f14409d.w();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void X() throws NoWhenBranchMatchedException {
        if (!this.f14405B.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.S
                public final Object invoke() {
                    return com.braze.events.a.Z();
                }
            }, 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.Q
            public final Object invoke() {
                return com.braze.events.a.Y();
            }
        }, 7, (Object) null);
        ((d) this.f14408c).b(new u(), u.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a0() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.B
            public final Object invoke() {
                return com.braze.events.a.b0();
            }
        }, 7, (Object) null);
        this.f14409d.a(0L);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c0() throws NoWhenBranchMatchedException {
        a aVar;
        com.braze.models.outgoing.j jVar = new com.braze.models.outgoing.j();
        if (this.f14409d.f14716t.get()) {
            this.f14424s.set(true);
            aVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.u
                public final Object invoke() {
                    return com.braze.events.a.d0();
                }
            }, 7, (Object) null);
            jVar.f14827b = Boolean.TRUE;
            aVar.f14409d.a(false);
        } else {
            aVar = this;
        }
        if (t.a(jVar.f14827b, Boolean.TRUE)) {
            aVar.f14409d.a(jVar);
        }
    }

    public final IEventSubscriber o() {
        return new IEventSubscriber() { // from class: I2.l
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1343a, (com.braze.events.internal.a) obj);
            }
        };
    }

    public final IEventSubscriber p() {
        return new IEventSubscriber() { // from class: I2.T
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1309a, (com.braze.events.internal.d) obj);
            }
        };
    }

    public final IEventSubscriber q() {
        return new IEventSubscriber() { // from class: I2.U
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1310a, (com.braze.events.internal.e) obj);
            }
        };
    }

    public final IEventSubscriber r() {
        return new IEventSubscriber() { // from class: I2.H
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1308a, (com.braze.events.internal.f) obj);
            }
        };
    }

    public final IEventSubscriber s() {
        return new IEventSubscriber() { // from class: I2.b
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1319a, (com.braze.events.internal.g) obj);
            }
        };
    }

    public final IEventSubscriber t() {
        final Semaphore semaphore = null;
        return new IEventSubscriber() { // from class: I2.c
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.events.a.a(this.f1322a, semaphore, (Throwable) obj);
            }
        };
    }

    public final IEventSubscriber v() {
        return new IEventSubscriber() { // from class: I2.Y
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1314a, (com.braze.events.internal.i) obj);
            }
        };
    }

    public final IEventSubscriber w() {
        return new IEventSubscriber() { // from class: I2.g
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.events.a.a(this.f1336a, (com.braze.events.internal.l) obj);
            }
        };
    }

    public final IEventSubscriber x() {
        return new IEventSubscriber() { // from class: I2.j
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.events.a.a(this.f1341a, (com.braze.events.internal.m) obj);
            }
        };
    }

    public final IEventSubscriber y() {
        return new IEventSubscriber() { // from class: I2.e
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1329a, (com.braze.events.internal.n) obj);
            }
        };
    }

    public final IEventSubscriber z() {
        return new IEventSubscriber() { // from class: I2.k
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.f1342a, (com.braze.events.internal.w) obj);
            }
        };
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.events.internal.f fVar) throws NoWhenBranchMatchedException {
        e0 e0Var;
        t.f(fVar, "<destruct>");
        o oVar = fVar.f14464a;
        com.braze.models.outgoing.h hVar = ((com.braze.requests.b) oVar).f14952i;
        if (hVar != null) {
            aVar.f14411f.a((Object) hVar, false);
        }
        if (oVar instanceof g) {
            g gVar = (g) oVar;
            if (gVar.f15025k.c()) {
                if (aVar.f14424s.compareAndSet(true, false)) {
                    aVar.f14412g.a((i) new com.braze.triggers.events.e());
                }
                if (aVar.f14425t.compareAndSet(true, false) && (e0Var = aVar.f14426u) != null) {
                    aVar.f14412g.a((i) new com.braze.triggers.events.g(e0Var.f14462a, e0Var.f14463b));
                    aVar.f14426u = null;
                }
                aVar.f14409d.a(true);
            }
            l lVar = gVar.f15027m;
            if (lVar != null) {
                aVar.f14410e.a((Object) lVar, false);
                if (lVar.f14832a.has(DataStoreKey.PUSH_TOKEN.getKey())) {
                    aVar.f14410e.j();
                    aVar.f14411f.e();
                }
            }
            com.braze.models.b bVar = gVar.f15028n;
            if (bVar != null) {
                for (k kVar : bVar.f14763a) {
                    e eVar = aVar.f14408c;
                    List listE = q.e(kVar);
                    t.f(listE, "events");
                    ((d) eVar).b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_BRAZE_EVENTS, listE, null, null, 12), com.braze.events.internal.dispatchmanager.c.class);
                }
            }
            if (gVar.f15025k.f14831c != null) {
                aVar.f14420o.N();
            }
        }
        if (oVar instanceof com.braze.requests.r) {
            aVar.f14422q.b(((com.braze.requests.r) oVar).f15057k);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.events.internal.g gVar) throws NoWhenBranchMatchedException {
        String strB;
        t.f(gVar, "<destruct>");
        o oVar = gVar.f14466a;
        com.braze.models.outgoing.h hVar = ((com.braze.requests.b) oVar).f14952i;
        if (hVar != null) {
            aVar.f14411f.a((Object) hVar, true);
        }
        if (oVar instanceof g) {
            g gVar2 = (g) oVar;
            l lVar = gVar2.f15027m;
            if (lVar != null) {
                aVar.f14410e.a((Object) lVar, true);
            }
            com.braze.models.b bVar = gVar2.f15028n;
            if (bVar != null) {
                aVar.f14414i.a(bVar.f14763a);
            }
            if (gVar2.f15025k.c()) {
                aVar.f14409d.a(false);
            }
            EnumSet enumSet = gVar2.f15029o;
            if (enumSet != null) {
                w2 w2Var = aVar.f14419n;
                w2Var.getClass();
                t.f(enumSet, "sdkMetadata");
                y2 y2Var = w2Var.f15332a;
                DataStoreKey dataStoreKey = DataStoreKey.SDK_METADATA;
                List listC1 = q.c1(com.braze.support.k.a(enumSet));
                if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new o0(dataStoreKey), 12, (Object) null);
                } else {
                    try {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        try {
                            mb.b.a aVar2 = mb.b.d;
                            aVar2.d();
                            strB = aVar2.b(new lb.f(W0.a), listC1);
                        } catch (Exception e5) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                            strB = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
                        }
                        y2Var.writeData(dataStoreKey, strB);
                    } catch (Exception e6) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new p0(dataStoreKey), 8, (Object) null);
                    }
                }
            }
            if (gVar2.f15025k.f14831c != null) {
                aVar.f14420o.N();
            }
        }
        if (oVar instanceof com.braze.requests.r) {
            aVar.f14422q.a(((com.braze.requests.r) oVar).f15057k);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.events.internal.i iVar) throws NoWhenBranchMatchedException {
        t.f(iVar, "<destruct>");
        ((d) aVar.f14416k).b(aVar.f14421p.a(iVar.f14473a), FeatureFlagsUpdatedEvent.class);
    }

    public static final void a(a aVar, com.braze.events.internal.l lVar) {
        t.f(lVar, "<destruct>");
        aVar.f14415j.registerGeofences(lVar.f14475a);
    }

    public static final void a(a aVar, m mVar) {
        t.f(mVar, "<destruct>");
        com.braze.triggers.events.b bVar = mVar.f14476a;
        final com.braze.triggers.actions.h hVar = mVar.f14477b;
        IInAppMessage iInAppMessage = mVar.f14478c;
        String str = mVar.f14479d;
        synchronized (aVar.f14413h) {
            try {
                if (aVar.f14413h.a((com.braze.triggers.actions.g) hVar)) {
                    ((d) aVar.f14416k).b(new InAppMessageEvent(bVar, hVar, iInAppMessage, str), InAppMessageEvent.class);
                    aVar.f14413h.a(hVar, DateTimeUtils.nowInSeconds());
                    aVar.f14412g.b(DateTimeUtils.nowInSeconds());
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.v
                        public final Object invoke() {
                            return com.braze.events.a.a(hVar);
                        }
                    }, 7, (Object) null);
                }
                G g5 = G.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, w wVar) throws NoWhenBranchMatchedException {
        t.f(wVar, "<destruct>");
        com.braze.models.response.m mVar = wVar.f14488a;
        aVar.f14415j.configureFromServerConfig(mVar);
        if (aVar.f14427v.get()) {
            if (mVar.f14895j) {
                aVar.L();
            }
            if (mVar.f14898m) {
                aVar.R();
            }
            if (mVar.f14900o) {
                aVar.U();
            }
            if (mVar.f14905t) {
                aVar.O();
            }
            if (mVar.f14884G) {
                aVar.I();
            }
            if (mVar.f14911z) {
                aVar.X();
            }
        }
    }

    public static final void a(a aVar, f0 f0Var) {
        t.f(f0Var, "<destruct>");
        aVar.f14412g.a((i) f0Var.f14465a);
    }

    public static final void a(a aVar, g0 g0Var) {
        t.f(g0Var, "<destruct>");
        aVar.f14412g.a(g0Var.f14467a, g0Var.f14468b);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.events.internal.h0 h0Var) throws NoWhenBranchMatchedException {
        e0 e0Var;
        t.f(h0Var, "<destruct>");
        aVar.f14412g.a(h0Var.f14472a);
        if (aVar.f14424s.compareAndSet(true, false)) {
            aVar.f14412g.a((i) new com.braze.triggers.events.e());
        }
        if (!aVar.f14425t.compareAndSet(true, false) || (e0Var = aVar.f14426u) == null) {
            return;
        }
        aVar.f14412g.a((i) new com.braze.triggers.events.g(e0Var.f14462a, e0Var.f14463b));
        aVar.f14426u = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.events.internal.d dVar) throws NoWhenBranchMatchedException {
        t.f(dVar, "event");
        if (!dVar.f14449a.f14895j || dVar.f14450b.f14895j) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.t
            public final Object invoke() {
                return com.braze.events.a.a();
            }
        }, 7, (Object) null);
        aVar.f14418m.a();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, y yVar) throws NoWhenBranchMatchedException {
        t.f(yVar, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.n
            public final Object invoke() {
                return com.braze.events.a.e();
            }
        }, 7, (Object) null);
        aVar.f14428w.set(false);
        aVar.f14429x.set(false);
        aVar.f14430y.set(false);
        aVar.f14431z.set(false);
        aVar.f14405B.set(false);
        aVar.f14407b.f();
        k kVarA = com.braze.models.outgoing.event.b.f14798g.a(yVar.f14490a.f14834a);
        if (kVarA != null) {
            ((com.braze.models.outgoing.event.b) kVarA).a(yVar.f14490a.f14834a);
        }
        if (kVarA != null) {
            aVar.f14409d.a(kVarA);
        }
        aVar.f14409d.a(true);
        aVar.f14410e.j();
        aVar.f14411f.e();
        aVar.a0();
        if (aVar.f14417l.isAutomaticGeofenceRequestsEnabled()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.o
                public final Object invoke() {
                    return com.braze.events.a.c();
                }
            }, 7, (Object) null);
            BrazeInternal.requestGeofenceRefresh(aVar.f14406a, false);
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.p
                public final Object invoke() {
                    return com.braze.events.a.d();
                }
            }, 7, (Object) null);
        }
        aVar.f14421p.f14673e.clearData(DataStoreKey.FEATURE_FLAGS_IMPRESSIONS_MAP);
        aVar.f14423r.h();
        aVar.c0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, a0 a0Var) throws NoWhenBranchMatchedException {
        t.f(a0Var, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.C
            public final Object invoke() {
                return com.braze.events.a.f();
            }
        }, 7, (Object) null);
        aVar.f14427v.set(true);
        if (aVar.f14420o.E()) {
            aVar.L();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.D
                public final Object invoke() {
                    return com.braze.events.a.g();
                }
            }, 7, (Object) null);
        }
        if (aVar.f14420o.H()) {
            aVar.R();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.E
                public final Object invoke() {
                    return com.braze.events.a.h();
                }
            }, 7, (Object) null);
        }
        if (aVar.f14420o.L()) {
            aVar.U();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.F
                public final Object invoke() {
                    return com.braze.events.a.i();
                }
            }, 7, (Object) null);
        }
        if (aVar.f14420o.F()) {
            aVar.O();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.G
                public final Object invoke() {
                    return com.braze.events.a.j();
                }
            }, 7, (Object) null);
        }
        if (aVar.f14420o.d()) {
            aVar.I();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.I
                public final Object invoke() {
                    return com.braze.events.a.k();
                }
            }, 7, (Object) null);
        }
        if (aVar.f14420o.M()) {
            aVar.X();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.J
                public final Object invoke() {
                    return com.braze.events.a.l();
                }
            }, 7, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, n nVar) throws NoWhenBranchMatchedException {
        t.f(nVar, "it");
        aVar.f14409d.a(true);
        aVar.c0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, z zVar) throws NoWhenBranchMatchedException {
        t.f(zVar, "message");
        aVar.getClass();
        com.braze.models.p pVar = zVar.f14491a;
        k kVarA = com.braze.models.outgoing.event.b.f14798g.a(pVar.d());
        if (kVarA != null) {
            ((com.braze.models.outgoing.event.b) kVarA).a(pVar.f14834a);
            aVar.f14409d.a(kVarA);
        }
        Braze.INSTANCE.getInstance(aVar.f14406a).requestImmediateDataFlush();
        aVar.a0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, e0 e0Var) throws NoWhenBranchMatchedException {
        t.f(e0Var, "message");
        aVar.f14425t.set(true);
        aVar.f14426u = e0Var;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: I2.s
            public final Object invoke() {
                return com.braze.events.a.n();
            }
        }, 6, (Object) null);
        r rVar = aVar.f14409d;
        com.braze.models.outgoing.j jVar = new com.braze.models.outgoing.j();
        jVar.f14827b = Boolean.TRUE;
        rVar.a(jVar);
    }

    public static final String a(com.braze.triggers.actions.a aVar) {
        return "Could not publish in-app message with trigger action id: " + ((com.braze.triggers.actions.g) aVar).c();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.exceptions.b bVar) throws NoWhenBranchMatchedException {
        t.f(bVar, "storageException");
        try {
            r rVar = aVar.f14409d;
            t.f(bVar, "throwable");
            rVar.a((Throwable) bVar, false);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: I2.A
                public final Object invoke() {
                    return com.braze.events.a.m();
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.events.internal.e eVar) throws NoWhenBranchMatchedException {
        t.f(eVar, "it");
        try {
            r rVar = aVar.f14409d;
            com.braze.storage.p pVar = aVar.f14418m;
            long j5 = pVar.f15255d;
            long j6 = pVar.f15256e;
            eVar.getClass();
            rVar.a(j5, j6, 0, com.braze.requests.c.DUST_INITIATED);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: I2.m
                public final Object invoke() {
                    return com.braze.events.a.b();
                }
            }, 4, (Object) null);
        }
    }

    public static final String a() {
        return "Content cards have moved to disabled. Clearing content card data.";
    }

    public final void a(final d dVar) {
        t.f(dVar, "eventMessenger");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.a
            public final Object invoke() {
                return com.braze.events.a.a(dVar);
            }
        }, 7, (Object) null);
        dVar.c(com.braze.events.internal.f.class, r());
        dVar.c(com.braze.events.internal.g.class, s());
        dVar.c(y.class, A());
        dVar.c(a0.class, C());
        dVar.c(z.class, B());
        dVar.c(e0.class, E());
        dVar.c(w.class, z());
        dVar.c(Throwable.class, t());
        dVar.c(com.braze.exceptions.b.class, D());
        dVar.c(com.braze.events.internal.h0.class, H());
        dVar.c(n.class, y());
        dVar.c(com.braze.events.internal.l.class, w());
        dVar.c(com.braze.events.internal.i.class, v());
        dVar.c(com.braze.events.internal.a.class, o());
        dVar.c(f0.class, F());
        dVar.c(m.class, x());
        dVar.c(g0.class, G());
        dVar.c(com.braze.events.internal.e.class, q());
        dVar.c(com.braze.events.internal.d.class, p());
    }

    public static final String a(e eVar) {
        return "Subscribing to events with " + eVar;
    }

    public static final void a(a aVar, Semaphore semaphore, Throwable th) {
        try {
            if (th != null) {
                r rVar = aVar.f14409d;
                t.f(th, "throwable");
                rVar.a(th, true);
            }
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: I2.z
                public final Object invoke() {
                    return com.braze.events.a.u();
                }
            }, 4, (Object) null);
        } finally {
            if (semaphore != null) {
                semaphore.release();
            }
        }
    }
}
