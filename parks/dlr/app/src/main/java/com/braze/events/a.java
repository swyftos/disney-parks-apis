package com.braze.events;

import android.content.Context;
import com.braze.Braze;
import com.braze.BrazeInternal;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.internal.a0;
import com.braze.events.internal.e0;
import com.braze.events.internal.g0;
import com.braze.events.internal.h0;
import com.braze.events.internal.m;
import com.braze.events.internal.u;
import com.braze.events.internal.w;
import com.braze.events.internal.y;
import com.braze.events.internal.z;
import com.braze.managers.BrazeGeofenceManager;
import com.braze.managers.c0;
import com.braze.managers.f0;
import com.braze.managers.i;
import com.braze.managers.o;
import com.braze.managers.q;
import com.braze.managers.q0;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.models.k;
import com.braze.models.outgoing.j;
import com.braze.models.p;
import com.braze.requests.n;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.SdkMetadataDataStoreProvider;
import com.braze.storage.k1;
import com.braze.storage.l;
import com.braze.storage.m0;
import com.braze.storage.n0;
import com.braze.storage.p1;
import com.braze.storage.s0;
import com.braze.storage.u1;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import com.braze.triggers.events.g;
import com.braze.triggers.managers.f;
import com.braze.triggers.managers.h;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a {
    public final AtomicBoolean A;
    public final AtomicBoolean B;
    public final Context a;
    public final o b;
    public final e c;
    public final q d;
    public final u1 e;
    public final s0 f;
    public final f g;
    public final h h;
    public final c0 i;
    public final BrazeGeofenceManager j;
    public final e k;
    public final BrazeConfigurationProvider l;
    public final l m;
    public final k1 n;
    public final p1 o;
    public final f0 p;
    public final q0 q;
    public final i r;
    public final AtomicBoolean s;
    public final AtomicBoolean t;
    public e0 u;
    public final AtomicBoolean v;
    public final AtomicBoolean w;
    public final AtomicBoolean x;
    public final AtomicBoolean y;
    public final AtomicBoolean z;

    public a(Context context, o oVar, e eVar, q qVar, u1 u1Var, s0 s0Var, f fVar, h hVar, c0 c0Var, BrazeGeofenceManager brazeGeofenceManager, e eVar2, BrazeConfigurationProvider brazeConfigurationProvider, l lVar, k1 k1Var, p1 p1Var, f0 f0Var, q0 q0Var, i iVar) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(oVar, "locationManager");
        Intrinsics.checkNotNullParameter(eVar, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        Intrinsics.checkNotNullParameter(u1Var, "userCache");
        Intrinsics.checkNotNullParameter(s0Var, "deviceCache");
        Intrinsics.checkNotNullParameter(fVar, "triggerManager");
        Intrinsics.checkNotNullParameter(hVar, "triggerReEligibilityManager");
        Intrinsics.checkNotNullParameter(c0Var, "eventStorageManager");
        Intrinsics.checkNotNullParameter(brazeGeofenceManager, "geofenceManager");
        Intrinsics.checkNotNullParameter(eVar2, "externalEventPublisher");
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(lVar, "contentCardsStorageProvider");
        Intrinsics.checkNotNullParameter(k1Var, "sdkMetadataCache");
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(f0Var, "featureFlagsManager");
        Intrinsics.checkNotNullParameter(q0Var, "pushDeliveryManager");
        Intrinsics.checkNotNullParameter(iVar, "bannersManager");
        this.a = context;
        this.b = oVar;
        this.c = eVar;
        this.d = qVar;
        this.e = u1Var;
        this.f = s0Var;
        this.g = fVar;
        this.h = hVar;
        this.i = c0Var;
        this.j = brazeGeofenceManager;
        this.k = eVar2;
        this.l = brazeConfigurationProvider;
        this.m = lVar;
        this.n = k1Var;
        this.o = p1Var;
        this.p = f0Var;
        this.q = q0Var;
        this.r = iVar;
        this.s = new AtomicBoolean(false);
        this.t = new AtomicBoolean(false);
        this.v = new AtomicBoolean(false);
        this.w = new AtomicBoolean(false);
        this.x = new AtomicBoolean(false);
        this.y = new AtomicBoolean(false);
        this.z = new AtomicBoolean(false);
        this.A = new AtomicBoolean(false);
        this.B = new AtomicBoolean(false);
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
        Intrinsics.checkNotNullParameter(aVar2, "<destruct>");
        ((d) aVar.k).b(aVar.r.a(aVar2.a), BannersUpdatedEvent.class);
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
        return new IEventSubscriber() { // from class: hf.i
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.events.internal.y) obj);
            }
        };
    }

    public final IEventSubscriber B() {
        return new IEventSubscriber() { // from class: hf.u0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.events.internal.z) obj);
            }
        };
    }

    public final IEventSubscriber C() {
        return new IEventSubscriber() { // from class: hf.d
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.events.internal.a0) obj);
            }
        };
    }

    public final IEventSubscriber D() {
        return new IEventSubscriber() { // from class: hf.w
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.exceptions.b) obj);
            }
        };
    }

    public final IEventSubscriber E() {
        return new IEventSubscriber() { // from class: hf.h
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.events.internal.e0) obj);
            }
        };
    }

    public final IEventSubscriber F() {
        return new IEventSubscriber() { // from class: hf.f
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.events.a.a(this.a, (com.braze.events.internal.f0) obj);
            }
        };
    }

    public final IEventSubscriber G() {
        return new IEventSubscriber() { // from class: hf.w0
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.events.a.a(this.a, (com.braze.events.internal.g0) obj);
            }
        };
    }

    public final IEventSubscriber H() {
        return new IEventSubscriber() { // from class: hf.v0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.events.internal.h0) obj);
            }
        };
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void I() throws NoWhenBranchMatchedException {
        if (!this.A.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.n0
                public final Object invoke() {
                    return com.braze.events.a.K();
                }
            }, 7, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.m0
                public final Object invoke() {
                    return com.braze.events.a.J();
                }
            }, 7, (Object) null);
            this.r.a();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void L() throws NoWhenBranchMatchedException {
        if (!this.w.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.y
                public final Object invoke() {
                    return com.braze.events.a.N();
                }
            }, 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.x
            public final Object invoke() {
                return com.braze.events.a.M();
            }
        }, 7, (Object) null);
        q qVar = this.d;
        l lVar = this.m;
        qVar.a(lVar.d, lVar.e, 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void O() throws NoWhenBranchMatchedException {
        if (!this.z.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.p0
                public final Object invoke() {
                    return com.braze.events.a.Q();
                }
            }, 7, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.o0
                public final Object invoke() {
                    return com.braze.events.a.P();
                }
            }, 7, (Object) null);
            this.d.u();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void R() throws NoWhenBranchMatchedException {
        if (!this.x.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.l0
                public final Object invoke() {
                    return com.braze.events.a.T();
                }
            }, 7, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.k0
                public final Object invoke() {
                    return com.braze.events.a.S();
                }
            }, 7, (Object) null);
            this.p.d.r();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void U() throws NoWhenBranchMatchedException {
        if (!this.y.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.r
                public final Object invoke() {
                    return com.braze.events.a.W();
                }
            }, 7, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.q
                public final Object invoke() {
                    return com.braze.events.a.V();
                }
            }, 7, (Object) null);
            this.d.x();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void X() throws NoWhenBranchMatchedException {
        if (!this.B.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.r0
                public final Object invoke() {
                    return com.braze.events.a.Z();
                }
            }, 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.q0
            public final Object invoke() {
                return com.braze.events.a.Y();
            }
        }, 7, (Object) null);
        ((d) this.c).b(new u(), u.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a0() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.b0
            public final Object invoke() {
                return com.braze.events.a.b0();
            }
        }, 7, (Object) null);
        this.d.a(0L);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c0() throws NoWhenBranchMatchedException {
        a aVar;
        j jVar = new j();
        if (this.d.t.get()) {
            this.s.set(true);
            aVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.u
                public final Object invoke() {
                    return com.braze.events.a.d0();
                }
            }, 7, (Object) null);
            jVar.b = Boolean.TRUE;
            aVar.d.a(false);
        } else {
            aVar = this;
        }
        if (Intrinsics.areEqual(jVar.b, Boolean.TRUE)) {
            aVar.d.a(jVar);
        }
    }

    public final IEventSubscriber o() {
        return new IEventSubscriber() { // from class: hf.l
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.events.internal.a) obj);
            }
        };
    }

    public final IEventSubscriber p() {
        return new IEventSubscriber() { // from class: hf.s0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.events.internal.d) obj);
            }
        };
    }

    public final IEventSubscriber q() {
        return new IEventSubscriber() { // from class: hf.t0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.events.internal.e) obj);
            }
        };
    }

    public final IEventSubscriber r() {
        return new IEventSubscriber() { // from class: hf.h0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.events.internal.f) obj);
            }
        };
    }

    public final IEventSubscriber s() {
        return new IEventSubscriber() { // from class: hf.b
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.events.internal.g) obj);
            }
        };
    }

    public final IEventSubscriber t() {
        final Semaphore semaphore = null;
        return new IEventSubscriber() { // from class: hf.c
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.events.a.a(this.a, semaphore, (Throwable) obj);
            }
        };
    }

    public final IEventSubscriber v() {
        return new IEventSubscriber() { // from class: hf.x0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.events.internal.i) obj);
            }
        };
    }

    public final IEventSubscriber w() {
        return new IEventSubscriber() { // from class: hf.g
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.events.a.a(this.a, (com.braze.events.internal.l) obj);
            }
        };
    }

    public final IEventSubscriber x() {
        return new IEventSubscriber() { // from class: hf.j
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.events.a.a(this.a, (com.braze.events.internal.m) obj);
            }
        };
    }

    public final IEventSubscriber y() {
        return new IEventSubscriber() { // from class: hf.e
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.events.internal.n) obj);
            }
        };
    }

    public final IEventSubscriber z() {
        return new IEventSubscriber() { // from class: hf.k
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.events.a.a(this.a, (com.braze.events.internal.w) obj);
            }
        };
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.events.internal.f fVar) throws NoWhenBranchMatchedException {
        e0 e0Var;
        Intrinsics.checkNotNullParameter(fVar, "<destruct>");
        n nVar = fVar.a;
        com.braze.models.outgoing.h hVar = ((com.braze.requests.b) nVar).h;
        if (hVar != null) {
            aVar.f.a((Object) hVar, false);
        }
        if (nVar instanceof com.braze.requests.f) {
            com.braze.requests.f fVar2 = (com.braze.requests.f) nVar;
            if (fVar2.j.b()) {
                if (aVar.s.compareAndSet(true, false)) {
                    aVar.g.a((com.braze.triggers.events.i) new com.braze.triggers.events.e());
                }
                if (aVar.t.compareAndSet(true, false) && (e0Var = aVar.u) != null) {
                    aVar.g.a((com.braze.triggers.events.i) new g(e0Var.a, e0Var.b));
                    aVar.u = null;
                }
                aVar.d.a(true);
            }
            com.braze.models.outgoing.l lVar = fVar2.l;
            if (lVar != null) {
                aVar.e.a((Object) lVar, false);
                if (lVar.a.has("push_token")) {
                    aVar.e.j();
                    aVar.f.e();
                }
            }
            com.braze.models.b bVar = fVar2.m;
            if (bVar != null) {
                for (k kVar : bVar.a) {
                    e eVar = aVar.c;
                    List listListOf = CollectionsKt.listOf(kVar);
                    Intrinsics.checkNotNullParameter(listListOf, "events");
                    ((d) eVar).b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_BRAZE_EVENTS, listListOf, null, null, 12), com.braze.events.internal.dispatchmanager.c.class);
                }
            }
            if (fVar2.j.c != null) {
                aVar.o.M();
            }
        }
        if (nVar instanceof com.braze.requests.q) {
            aVar.q.b(((com.braze.requests.q) nVar).j);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.events.internal.g gVar) throws NoWhenBranchMatchedException {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(gVar, "<destruct>");
        n nVar = gVar.a;
        com.braze.models.outgoing.h hVar = ((com.braze.requests.b) nVar).h;
        if (hVar != null) {
            aVar.f.a((Object) hVar, true);
        }
        if (nVar instanceof com.braze.requests.f) {
            com.braze.requests.f fVar = (com.braze.requests.f) nVar;
            com.braze.models.outgoing.l lVar = fVar.l;
            if (lVar != null) {
                aVar.e.a((Object) lVar, true);
            }
            com.braze.models.b bVar = fVar.m;
            if (bVar != null) {
                aVar.i.a(bVar.a);
            }
            if (fVar.j.b()) {
                aVar.d.a(false);
            }
            EnumSet enumSet = fVar.n;
            if (enumSet != null) {
                k1 k1Var = aVar.n;
                k1Var.getClass();
                Intrinsics.checkNotNullParameter(enumSet, "sdkMetadata");
                SdkMetadataDataStoreProvider sdkMetadataDataStoreProvider = k1Var.a;
                DataStoreKey dataStoreKey = DataStoreKey.SDK_METADATA;
                List list = CollectionsKt.toList(com.braze.support.j.a(enumSet));
                if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new m0(dataStoreKey), 12, (Object) null);
                } else {
                    try {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        try {
                            Json.Default r0 = Json.Default;
                            r0.getSerializersModule();
                            strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list);
                        } catch (Exception e) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                            strEncodeToString = (!(list instanceof Map) && (list instanceof List)) ? "[]" : "{}";
                        }
                        sdkMetadataDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
                    } catch (Exception e2) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new n0(dataStoreKey), 8, (Object) null);
                    }
                }
            }
            if (fVar.j.c != null) {
                aVar.o.M();
            }
        }
        if (nVar instanceof com.braze.requests.q) {
            aVar.q.a(((com.braze.requests.q) nVar).j);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.events.internal.i iVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(iVar, "<destruct>");
        ((d) aVar.k).b(aVar.p.a(iVar.a), FeatureFlagsUpdatedEvent.class);
    }

    public static final void a(a aVar, com.braze.events.internal.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<destruct>");
        aVar.j.registerGeofences(lVar.a);
    }

    public static final void a(a aVar, m mVar) {
        Intrinsics.checkNotNullParameter(mVar, "<destruct>");
        com.braze.triggers.events.b bVar = mVar.a;
        final com.braze.triggers.actions.h hVar = mVar.b;
        IInAppMessage iInAppMessage = mVar.c;
        String str = mVar.d;
        synchronized (aVar.h) {
            try {
                if (aVar.h.a((com.braze.triggers.actions.g) hVar)) {
                    ((d) aVar.k).b(new InAppMessageEvent(bVar, hVar, iInAppMessage, str), InAppMessageEvent.class);
                    aVar.h.a(hVar, DateTimeUtils.nowInSeconds());
                    aVar.g.b(DateTimeUtils.nowInSeconds());
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.v
                        public final Object invoke() {
                            return com.braze.events.a.a(hVar);
                        }
                    }, 7, (Object) null);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, w wVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(wVar, "<destruct>");
        com.braze.models.response.m mVar = wVar.a;
        aVar.j.configureFromServerConfig(mVar);
        if (aVar.v.get()) {
            if (mVar.j) {
                aVar.L();
            }
            if (mVar.m) {
                aVar.R();
            }
            if (mVar.o) {
                aVar.U();
            }
            if (mVar.t) {
                aVar.O();
            }
            if (mVar.F) {
                aVar.I();
            }
            if (mVar.y) {
                aVar.X();
            }
        }
    }

    public static final void a(a aVar, com.braze.events.internal.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "<destruct>");
        aVar.g.a((com.braze.triggers.events.i) f0Var.a);
    }

    public static final void a(a aVar, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "<destruct>");
        aVar.g.a(g0Var.a, g0Var.b);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, h0 h0Var) throws NoWhenBranchMatchedException {
        e0 e0Var;
        Intrinsics.checkNotNullParameter(h0Var, "<destruct>");
        aVar.g.a(h0Var.a);
        if (aVar.s.compareAndSet(true, false)) {
            aVar.g.a((com.braze.triggers.events.i) new com.braze.triggers.events.e());
        }
        if (!aVar.t.compareAndSet(true, false) || (e0Var = aVar.u) == null) {
            return;
        }
        aVar.g.a((com.braze.triggers.events.i) new g(e0Var.a, e0Var.b));
        aVar.u = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.events.internal.d dVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(dVar, "event");
        if (!dVar.a.j || dVar.b.j) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.t
            public final Object invoke() {
                return com.braze.events.a.a();
            }
        }, 7, (Object) null);
        aVar.m.a();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, y yVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(yVar, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.n
            public final Object invoke() {
                return com.braze.events.a.e();
            }
        }, 7, (Object) null);
        aVar.w.set(false);
        aVar.x.set(false);
        aVar.y.set(false);
        aVar.z.set(false);
        aVar.B.set(false);
        aVar.b.g();
        k kVarA = com.braze.models.outgoing.event.b.g.a(yVar.a.a);
        if (kVarA != null) {
            ((com.braze.models.outgoing.event.b) kVarA).a(yVar.a.a);
        }
        if (kVarA != null) {
            aVar.d.a(kVarA);
        }
        aVar.d.a(true);
        aVar.e.j();
        aVar.f.e();
        aVar.a0();
        if (aVar.l.isAutomaticGeofenceRequestsEnabled()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.o
                public final Object invoke() {
                    return com.braze.events.a.c();
                }
            }, 7, (Object) null);
            BrazeInternal.requestGeofenceRefresh(aVar.a, false);
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.p
                public final Object invoke() {
                    return com.braze.events.a.d();
                }
            }, 7, (Object) null);
        }
        aVar.p.e.clearData(DataStoreKey.FEATURE_FLAGS_IMPRESSIONS_MAP);
        aVar.r.h();
        aVar.c0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, a0 a0Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(a0Var, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.c0
            public final Object invoke() {
                return com.braze.events.a.f();
            }
        }, 7, (Object) null);
        aVar.v.set(true);
        if (aVar.o.D()) {
            aVar.L();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.d0
                public final Object invoke() {
                    return com.braze.events.a.g();
                }
            }, 7, (Object) null);
        }
        if (aVar.o.G()) {
            aVar.R();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.e0
                public final Object invoke() {
                    return com.braze.events.a.h();
                }
            }, 7, (Object) null);
        }
        if (aVar.o.K()) {
            aVar.U();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.f0
                public final Object invoke() {
                    return com.braze.events.a.i();
                }
            }, 7, (Object) null);
        }
        if (aVar.o.E()) {
            aVar.O();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.g0
                public final Object invoke() {
                    return com.braze.events.a.j();
                }
            }, 7, (Object) null);
        }
        if (aVar.o.d()) {
            aVar.I();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.i0
                public final Object invoke() {
                    return com.braze.events.a.k();
                }
            }, 7, (Object) null);
        }
        if (aVar.o.L()) {
            aVar.X();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.j0
                public final Object invoke() {
                    return com.braze.events.a.l();
                }
            }, 7, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.events.internal.n nVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(nVar, "it");
        aVar.d.a(true);
        aVar.c0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, z zVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(zVar, "message");
        aVar.getClass();
        p pVar = zVar.a;
        k kVarA = com.braze.models.outgoing.event.b.g.a(pVar.c());
        if (kVarA != null) {
            ((com.braze.models.outgoing.event.b) kVarA).a(pVar.a);
            aVar.d.a(kVarA);
        }
        Braze.INSTANCE.getInstance(aVar.a).requestImmediateDataFlush();
        aVar.a0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, e0 e0Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(e0Var, "message");
        aVar.t.set(true);
        aVar.u = e0Var;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: hf.s
            public final Object invoke() {
                return com.braze.events.a.n();
            }
        }, 6, (Object) null);
        q qVar = aVar.d;
        j jVar = new j();
        jVar.b = Boolean.TRUE;
        qVar.a(jVar);
    }

    public static final String a(com.braze.triggers.actions.a aVar) {
        return "Could not publish in-app message with trigger action id: " + ((com.braze.triggers.actions.g) aVar).b();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.exceptions.b bVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bVar, "storageException");
        try {
            q qVar = aVar.d;
            Intrinsics.checkNotNullParameter(bVar, "throwable");
            qVar.a((Throwable) bVar, false);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: hf.a0
                public final Object invoke() {
                    return com.braze.events.a.m();
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(a aVar, com.braze.events.internal.e eVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(eVar, "it");
        try {
            q qVar = aVar.d;
            l lVar = aVar.m;
            qVar.a(lVar.d, lVar.e, 0);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: hf.m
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
        Intrinsics.checkNotNullParameter(dVar, "eventMessenger");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: hf.a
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
        dVar.c(h0.class, H());
        dVar.c(com.braze.events.internal.n.class, y());
        dVar.c(com.braze.events.internal.l.class, w());
        dVar.c(com.braze.events.internal.i.class, v());
        dVar.c(com.braze.events.internal.a.class, o());
        dVar.c(com.braze.events.internal.f0.class, F());
        dVar.c(m.class, x());
        dVar.c(g0.class, G());
        dVar.c(com.braze.events.internal.e.class, q());
        dVar.c(com.braze.events.internal.d.class, p());
    }

    public static final String a(e eVar) {
        return "Subscribing to events with " + eVar;
    }

    public static final void a(a aVar, Semaphore semaphore, Throwable th2) {
        if (th2 != null) {
            try {
                q qVar = aVar.d;
                Intrinsics.checkNotNullParameter(th2, "throwable");
                qVar.a(th2, true);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: hf.z
                    public final Object invoke() {
                        return com.braze.events.a.u();
                    }
                }, 4, (Object) null);
                if (semaphore == null) {
                    return;
                }
            } finally {
                if (semaphore != null) {
                    semaphore.release();
                }
            }
        }
    }
}
