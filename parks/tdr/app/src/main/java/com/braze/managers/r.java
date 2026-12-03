package com.braze.managers;

import Xa.L;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.braze.BrazeFlushPushDeliveryReceiver;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.DataStoreKey;
import com.braze.events.IEventSubscriber;
import com.braze.models.IBrazeLocation;
import com.braze.storage.b3;
import com.braze.storage.m2;
import com.braze.storage.s1;
import com.braze.storage.v2;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.IntentUtils;
import com.braze.support.JsonUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r implements m0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String[] f14696u = {"android.os.deadsystemexception"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f14699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.braze.events.e f14700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BrazeConfigurationProvider f14701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b3 f14702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h0 f14703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f14704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v2 f14705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y0 f14706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v0 f14707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m2 f14708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.braze.storage.t0 f14709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AtomicInteger f14710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AtomicInteger f14711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ReentrantLock f14712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Xa.w0 f14713q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final s1 f14714r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile String f14715s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicBoolean f14716t;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public r(Context context, String str, String str2, w wVar, com.braze.events.e eVar, BrazeConfigurationProvider brazeConfigurationProvider, b3 b3Var, h0 h0Var, s sVar, v2 v2Var, y0 y0Var, v0 v0Var, m2 m2Var, com.braze.storage.t0 t0Var) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        kotlin.jvm.internal.t.f(wVar, "sessionManager");
        kotlin.jvm.internal.t.f(eVar, "internalEventPublisher");
        kotlin.jvm.internal.t.f(brazeConfigurationProvider, "configurationProvider");
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(h0Var, "eventStorageManager");
        kotlin.jvm.internal.t.f(sVar, "messagingSessionManager");
        kotlin.jvm.internal.t.f(v2Var, "sdkEnablementProvider");
        kotlin.jvm.internal.t.f(y0Var, "pushMaxManager");
        kotlin.jvm.internal.t.f(v0Var, "pushDeliveryManager");
        kotlin.jvm.internal.t.f(m2Var, "pushIdentifierStorageProvider");
        kotlin.jvm.internal.t.f(t0Var, "delayedInitializationProvider");
        this.f14697a = context;
        this.f14698b = str;
        this.f14699c = wVar;
        this.f14700d = eVar;
        this.f14701e = brazeConfigurationProvider;
        this.f14702f = b3Var;
        this.f14703g = h0Var;
        this.f14704h = sVar;
        this.f14705i = v2Var;
        this.f14706j = y0Var;
        this.f14707k = v0Var;
        this.f14708l = m2Var;
        this.f14709m = t0Var;
        this.f14710n = new AtomicInteger(0);
        this.f14711o = new AtomicInteger(0);
        this.f14712p = new ReentrantLock();
        this.f14713q = Xa.y0.b((Xa.w0) null, 1, (Object) null);
        this.f14714r = new s1(context, str, str2);
        this.f14715s = "";
        this.f14716t = new AtomicBoolean(false);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.c3
            public final Object invoke() {
                return com.braze.managers.r.a();
            }
        }, 6, (Object) null);
        com.braze.events.d dVar = (com.braze.events.d) eVar;
        dVar.c(com.braze.events.internal.s.class, new IEventSubscriber() { // from class: M2.d3
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.r.a(this.f2931a, (com.braze.events.internal.s) obj);
            }
        });
        dVar.c(com.braze.events.internal.u.class, new IEventSubscriber() { // from class: M2.e3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.r.a(this.f2937a, (com.braze.events.internal.u) obj);
            }
        });
        dVar.c(com.braze.events.internal.v.class, new IEventSubscriber() { // from class: M2.v2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.r.a(this.f3002a, (com.braze.events.internal.v) obj);
            }
        });
    }

    public static final String a() {
        return "BrazeManager init called";
    }

    public static final String c(r rVar) {
        return "SDK delayed initialization mode: " + rVar.f14709m.c() + " and GDPR disabled mode: " + rVar.f14705i.a() + ". Not closing session.";
    }

    public static final String e() {
        return "BrazeManager got SdkDebuggerInitializationRequestedEvent";
    }

    public static final String f() {
        return "Braze SDK Debugger logs being sent";
    }

    public static final String h() {
        return "Publishing an internal push body clicked event for any awaiting triggers.";
    }

    public static final String i() {
        return "Adding push click to dispatcher pending list";
    }

    public static final String j() {
        return "Session in background, data syncing event on delay";
    }

    public static final String k() {
        return "Logging push max campaign";
    }

    public static final String m() {
        return "Flushing Push Delivery Events now";
    }

    public static final String n() {
        return "Attempted to flush Push Delivery events, but no events are available";
    }

    public static final String o() {
        return "Posting geofence report for geofence event.";
    }

    public static final String p() {
        return "Posting banners refresh request.";
    }

    public static final String r() {
        return "Posting feature flags refresh request.";
    }

    public static final String s() {
        return "Disallowing Content Cards sync due to Content Cards not being enabled.";
    }

    public static final String u() {
        return "Requesting DUST mite";
    }

    public static final String v() {
        return "Posting geofence request for location.";
    }

    public static final String x() {
        return "Sending Push Max data";
    }

    public static final String y() {
        return "Posting SDK Debugger Logs request.";
    }

    public final void b(a aVar) {
        kotlin.jvm.internal.t.f(aVar, "activity");
        if (this.f14705i.a() || this.f14709m.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.Z2
                public final Object invoke() {
                    return com.braze.managers.r.f(this.f2911a);
                }
            }, 6, (Object) null);
        } else {
            this.f14699c.c(aVar.f14569a.toString());
            this.f14704h.b();
        }
    }

    public final void d() {
        if (this.f14705i.a() || this.f14709m.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.J2
                public final Object invoke() {
                    return com.braze.managers.r.d(this.f2867a);
                }
            }, 6, (Object) null);
        } else {
            this.f14699c.l();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void g(com.braze.models.k kVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(kVar, "geofenceEvent");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.U2
            public final Object invoke() {
                return com.braze.managers.r.o();
            }
        }, 7, (Object) null);
        com.braze.models.outgoing.event.b bVar = (com.braze.models.outgoing.event.b) kVar;
        bVar.f14804e.setValue(bVar, com.braze.models.outgoing.event.b.f14799h[0], this.f14698b);
        a(new com.braze.requests.l(this.f14702f, this.f14701e.getBaseUrlForRequests(), bVar));
    }

    public final void l() {
        if (this.f14705i.a() || this.f14709m.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.K2
                public final Object invoke() {
                    return com.braze.managers.r.e(this.f2868a);
                }
            }, 6, (Object) null);
        } else {
            this.f14699c.c((String) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void q() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.P2
            public final Object invoke() {
                return com.braze.managers.r.r();
            }
        }, 7, (Object) null);
        a(new com.braze.requests.j(this.f14702f, this.f14701e.getBaseUrlForRequests(), this.f14698b));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void t() throws NoWhenBranchMatchedException {
        if (this.f14702f.F()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.V2
                public final Object invoke() {
                    return com.braze.managers.r.u();
                }
            }, 6, (Object) null);
            a(new com.braze.requests.h(this.f14702f, this.f14701e.getBaseUrlForRequests(), this.f14698b));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void w() throws NoWhenBranchMatchedException {
        List listC1;
        if (this.f14702f.L()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.R2
                public final Object invoke() {
                    return com.braze.managers.r.x();
                }
            }, 7, (Object) null);
            b3 b3Var = this.f14702f;
            String baseUrlForRequests = this.f14701e.getBaseUrlForRequests();
            String str = this.f14698b;
            y0 y0Var = this.f14706j;
            Object data = y0Var.f14759b.readData(DataStoreKey.PUSH_MAX_LAST_UPDATE, -1L);
            kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) data).longValue() - y0Var.f14758a.u();
            List listA = y0Var.a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA) {
                if (((w0) obj).f14750b > jLongValue) {
                    arrayList.add(obj);
                }
            }
            List listC2 = kotlin.collections.q.c1(arrayList);
            ArrayList arrayList2 = new ArrayList(kotlin.collections.q.v(listC2, 10));
            Iterator it = listC2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((w0) it.next()).f14749a);
            }
            Object data2 = this.f14706j.f14759b.readData(DataStoreKey.PUSH_MAX_LAST_UPDATE, -1L);
            kotlin.jvm.internal.t.d(data2, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue2 = ((Long) data2).longValue();
            m2 m2Var = this.f14708l;
            long jV = this.f14702f.v();
            if (jV <= 0) {
                listC1 = kotlin.collections.q.k();
            } else {
                long jNowInSeconds = DateTimeUtils.nowInSeconds() - jV;
                Map mapA = m2Var.a();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : mapA.entrySet()) {
                    if (((Number) entry.getValue()).longValue() >= jNowInSeconds) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                listC1 = kotlin.collections.q.c1(linkedHashMap.keySet());
            }
            a(new com.braze.requests.s(b3Var, baseUrlForRequests, str, arrayList2, jLongValue2, listC1));
        }
    }

    public static final void a(r rVar, com.braze.events.internal.s sVar) {
        kotlin.jvm.internal.t.f(sVar, "it");
        throw null;
    }

    public static final String e(r rVar) {
        return "SDK delayed initialization mode: " + rVar.f14709m.c() + " and GDPR disabled mode: " + rVar.f14705i.a() + ". Not opening session.";
    }

    public static final String f(r rVar) {
        return "SDK delayed initialization mode: " + rVar.f14709m.c() + " and GDPR disabled mode: " + rVar.f14705i.a() + ". Not opening session.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(r rVar, com.braze.events.internal.u uVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(uVar, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) rVar, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.H2
            public final Object invoke() {
                return com.braze.managers.r.e();
            }
        }, 6, (Object) null);
        rVar.b();
    }

    public static final String c(com.braze.models.k kVar) {
        return "Not processing event after validation failed: " + kVar;
    }

    public static final String d(r rVar) {
        return "SDK delayed initialization mode: " + rVar.f14709m.c() + " and GDPR disabled mode: " + rVar.f14705i.a() + ". Not force closing session.";
    }

    public static final String e(com.braze.models.k kVar) {
        return "Not adding user id to event: " + JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getKey());
    }

    public static final String f(com.braze.models.k kVar) {
        return "Attempting to log event: " + JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getKey());
    }

    public final void c(String str) {
        kotlin.jvm.internal.t.f(str, "campaignId");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.G2
            public final Object invoke() {
                return com.braze.managers.r.k();
            }
        }, 7, (Object) null);
        this.f14706j.a(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(r rVar, com.braze.events.internal.v vVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(vVar, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) rVar, BrazeLogger.Priority.D, (Throwable) null, true, new Ka.a() { // from class: M2.L2
            public final Object invoke() {
                return com.braze.managers.r.f();
            }
        }, 2, (Object) null);
        rVar.b(vVar.f14487a);
    }

    public static final String c() {
        return "Requesting SDK Debugger Handshake";
    }

    public static final String d(com.braze.models.k kVar) {
        return "Not adding session id to event: " + JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getKey());
    }

    public static final String b(com.braze.models.k kVar) {
        return "BrazeManager logEvent called for: " + JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getKey());
    }

    public static final String b(r rVar) {
        return "SDK delayed initialization mode: " + rVar.f14709m.c() + " and GDPR disabled mode: " + rVar.f14705i.a() + ". Not adding request to dispatch.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(boolean z4) throws NoWhenBranchMatchedException {
        this.f14716t.set(z4);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.O2
            public final Object invoke() {
                return com.braze.managers.r.a(this.f2872a);
            }
        }, 6, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(ArrayList arrayList) throws NoWhenBranchMatchedException {
        if (arrayList.isEmpty()) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.D, (Throwable) null, true, new Ka.a() { // from class: M2.M2
            public final Object invoke() {
                return com.braze.managers.r.y();
            }
        }, 2, (Object) null);
        a(new com.braze.requests.x(this.f14702f, this.f14701e.getBaseUrlForRequests(), this.f14698b, arrayList));
    }

    public static final String a(r rVar) {
        return "Updated shouldRequestTriggersInNextRequest to: " + rVar.f14716t;
    }

    public static final String g() {
        return "Failed to log error.";
    }

    public final void a(a aVar) {
        kotlin.jvm.internal.t.f(aVar, "activity");
        if (!this.f14705i.a() && !this.f14709m.c()) {
            this.f14704h.e();
            w wVar = this.f14699c;
            String string = aVar.f14569a.toString();
            kotlin.jvm.internal.t.e(string, "toString(...)");
            wVar.a(string);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.u2
            public final Object invoke() {
                return com.braze.managers.r.c(this.f2998a);
            }
        }, 6, (Object) null);
    }

    public static final String b(Throwable th) {
        return "Not logging duplicate error: " + th;
    }

    public final boolean a(final com.braze.models.k kVar) {
        boolean z4;
        kotlin.jvm.internal.t.f(kVar, "event");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: M2.w2
            public final Object invoke() {
                return com.braze.managers.r.b(kVar);
            }
        }, 6, (Object) null);
        boolean z5 = false;
        if (!this.f14705i.a() && !this.f14709m.c()) {
            if (!this.f14714r.a(kVar)) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.x2
                    public final Object invoke() {
                        return com.braze.managers.r.c(kVar);
                    }
                }, 6, (Object) null);
                return false;
            }
            w wVar = this.f14699c;
            ReentrantLock reentrantLock = wVar.f14743h;
            reentrantLock.lock();
            try {
                com.braze.models.n nVar = wVar.f14747l;
                boolean z6 = nVar != null && nVar.f14837d;
                reentrantLock.unlock();
                if (!z6 && this.f14699c.h() != null) {
                    ((com.braze.models.outgoing.event.b) kVar).a(this.f14699c.h());
                    z4 = false;
                } else {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.y2
                        public final Object invoke() {
                            return com.braze.managers.r.d(kVar);
                        }
                    }, 7, (Object) null);
                    z4 = true;
                }
                String str = this.f14698b;
                if (str != null && str.length() != 0) {
                    com.braze.models.outgoing.event.b bVar = (com.braze.models.outgoing.event.b) kVar;
                    bVar.f14804e.setValue(bVar, com.braze.models.outgoing.event.b.f14799h[0], this.f14698b);
                } else {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.z2
                        public final Object invoke() {
                            return com.braze.managers.r.e(kVar);
                        }
                    }, 7, (Object) null);
                }
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: M2.A2
                    public final Object invoke() {
                        return com.braze.managers.r.f(kVar);
                    }
                }, 6, (Object) null);
                com.braze.models.outgoing.event.b bVar2 = (com.braze.models.outgoing.event.b) kVar;
                com.braze.enums.d dVar = bVar2.f14800a;
                com.braze.enums.d dVar2 = com.braze.enums.d.PUSH_CLICKED;
                if (dVar == dVar2) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.B2
                        public final Object invoke() {
                            return com.braze.managers.r.h();
                        }
                    }, 7, (Object) null);
                    com.braze.models.outgoing.event.push.c cVar = (com.braze.models.outgoing.event.push.c) kVar;
                    kotlin.jvm.internal.t.f(cVar, "notificationTrackingBrazeEvent");
                    String strOptString = cVar.f14801b.optString("cid", "");
                    com.braze.events.e eVar = this.f14700d;
                    kotlin.jvm.internal.t.c(strOptString);
                    ((com.braze.events.d) eVar).b(new com.braze.events.internal.e0(strOptString, cVar), com.braze.events.internal.e0.class);
                }
                if (bVar2.f14800a != com.braze.enums.d.INTERNAL_ERROR || !bVar2.f14801b.optBoolean("nop", false)) {
                    this.f14703g.a(kVar);
                }
                if (z4) {
                    com.braze.enums.d dVar3 = bVar2.f14800a;
                    if (dVar3 == com.braze.enums.d.PUSH_ACTION_BUTTON_CLICKED) {
                        kotlin.jvm.internal.t.d(kVar, "null cannot be cast to non-null type com.braze.models.outgoing.event.push.PushActionButtonClickedEvent");
                        z5 = !((com.braze.models.outgoing.event.push.a) kVar).f14807i;
                    } else if (dVar3 == dVar2 || dVar3 == com.braze.enums.d.PUSH_STORY_PAGE_CLICK) {
                        z5 = true;
                    }
                }
                if (z5) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.C2
                        public final Object invoke() {
                            return com.braze.managers.r.i();
                        }
                    }, 7, (Object) null);
                    com.braze.events.e eVar2 = this.f14700d;
                    List listE = kotlin.collections.q.e(kVar);
                    kotlin.jvm.internal.t.f(listE, "events");
                    ((com.braze.events.d) eVar2).b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_PENDING_BRAZE_EVENT, listE, null, null, 12), com.braze.events.internal.dispatchmanager.c.class);
                } else {
                    com.braze.events.e eVar3 = this.f14700d;
                    List listE2 = kotlin.collections.q.e(kVar);
                    kotlin.jvm.internal.t.f(listE2, "events");
                    ((com.braze.events.d) eVar3).b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_BRAZE_EVENTS, listE2, null, null, 12), com.braze.events.internal.dispatchmanager.c.class);
                }
                if (bVar2.f14800a == com.braze.enums.d.SESSION_START) {
                    com.braze.events.e eVar4 = this.f14700d;
                    com.braze.events.internal.dispatchmanager.a aVar = com.braze.events.internal.dispatchmanager.c.f14457e;
                    com.braze.support.delegates.a aVar2 = bVar2.f14805f;
                    Qa.m mVar = com.braze.models.outgoing.event.b.f14799h[1];
                    aVar2.getClass();
                    kotlin.jvm.internal.t.f(bVar2, "thisRef");
                    kotlin.jvm.internal.t.f(mVar, "property");
                    ((com.braze.events.d) eVar4).b(aVar.a((com.braze.models.q) aVar2.f15364a), com.braze.events.internal.dispatchmanager.c.class);
                }
                if (z4) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: M2.D2
                        public final Object invoke() {
                            return com.braze.managers.r.j();
                        }
                    }, 6, (Object) null);
                    Xa.w0.a.a(this.f14713q, (CancellationException) null, 1, (Object) null);
                    this.f14713q = Xa.g.d(BrazeCoroutineScope.INSTANCE, (Ca.i) null, (L) null, new q(this, null), 3, (Object) null);
                }
                return true;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.E2
            public final Object invoke() {
                return com.braze.managers.r.a(this.f2856a, kVar);
            }
        }, 6, (Object) null);
        return false;
    }

    public static final String b(long j5) {
        return "Scheduling Push Delivery Events Flush in " + j5 + " ms";
    }

    public static final String b(String str) {
        return "Logging push delivery event for campaign id: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b() throws NoWhenBranchMatchedException {
        if (this.f14702f.M()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.N2
                public final Object invoke() {
                    return com.braze.managers.r.c();
                }
            }, 6, (Object) null);
            a(new com.braze.requests.w(this.f14702f, this.f14701e.getBaseUrlForRequests(), this.f14698b));
        }
    }

    public static final String a(r rVar, com.braze.models.k kVar) {
        return "SDK delayed initialization mode: " + rVar.f14709m.c() + " and GDPR disabled mode: " + rVar.f14705i.a() + ". Not logging event: " + kVar;
    }

    public final void a(com.braze.models.outgoing.j jVar) {
        kotlin.jvm.internal.t.f(jVar, "respondWithBuilder");
        za.q qVarA = this.f14702f.a();
        if (qVarA != null) {
            com.braze.models.outgoing.i iVar = new com.braze.models.outgoing.i(((Number) qVarA.c()).longValue(), ((Boolean) qVarA.d()).booleanValue());
            kotlin.jvm.internal.t.f(iVar, "outboundConfigParams");
            jVar.f14828c = iVar;
        }
        if (this.f14716t.get()) {
            jVar.f14827b = Boolean.TRUE;
        }
        jVar.f14826a = this.f14698b;
        a(new com.braze.requests.g(this.f14702f, this.f14701e.getBaseUrlForRequests(), jVar.a()));
        this.f14716t.set(false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(IBrazeLocation iBrazeLocation) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(iBrazeLocation, "location");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.X2
            public final Object invoke() {
                return com.braze.managers.r.v();
            }
        }, 7, (Object) null);
        com.braze.models.k kVarA = com.braze.models.outgoing.event.b.f14798g.a(iBrazeLocation);
        if (kVarA != null) {
            com.braze.models.outgoing.event.b bVar = (com.braze.models.outgoing.event.b) kVarA;
            bVar.f14804e.setValue(bVar, com.braze.models.outgoing.event.b.f14799h[0], this.f14698b);
            a(new com.braze.requests.k(this.f14702f, this.f14701e.getBaseUrlForRequests(), kVarA, this.f14698b));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(ArrayList arrayList) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(arrayList, "ids");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.W2
            public final Object invoke() {
                return com.braze.managers.r.p();
            }
        }, 7, (Object) null);
        a(new com.braze.requests.a(arrayList, this.f14702f, this.f14701e.getBaseUrlForRequests(), this.f14698b));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.requests.b bVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(bVar, "request");
        if (!this.f14705i.a() && !this.f14709m.c()) {
            bVar.f14945b = this.f14698b;
            com.braze.events.e eVar = this.f14700d;
            kotlin.jvm.internal.t.f(bVar, "request");
            ((com.braze.events.d) eVar).b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_REQUEST, null, null, bVar, 6), com.braze.events.internal.dispatchmanager.c.class);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.a3
            public final Object invoke() {
                return com.braze.managers.r.b(this.f2916a);
            }
        }, 6, (Object) null);
    }

    public final void a(long j5, long j6, int i5, com.braze.requests.c cVar) {
        kotlin.jvm.internal.t.f(cVar, "requestInitiatedBy");
        if (!this.f14702f.E()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.b3
                public final Object invoke() {
                    return com.braze.managers.r.s();
                }
            }, 6, (Object) null);
        } else {
            a(new com.braze.requests.f(this.f14702f, this.f14701e.getBaseUrlForRequests(), j5, j6, this.f14698b, i5, cVar));
        }
    }

    public final boolean a(Throwable th) {
        ReentrantLock reentrantLock = this.f14712p;
        reentrantLock.lock();
        try {
            this.f14710n.getAndIncrement();
            if (kotlin.jvm.internal.t.a(this.f14715s, th.getMessage()) && this.f14711o.get() > 3 && this.f14710n.get() < 25) {
                return true;
            }
            if (kotlin.jvm.internal.t.a(this.f14715s, th.getMessage())) {
                this.f14711o.getAndIncrement();
            } else {
                this.f14711o.set(0);
            }
            if (this.f14710n.get() >= 25) {
                this.f14710n.set(0);
            }
            this.f14715s = th.getMessage();
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final Throwable th, boolean z4) throws NoWhenBranchMatchedException {
        com.braze.models.k kVarA;
        kotlin.jvm.internal.t.f(th, "throwable");
        try {
            if (a(th)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.S2
                    public final Object invoke() {
                        return com.braze.managers.r.b(th);
                    }
                }, 6, (Object) null);
                return;
            }
            String string = th.toString();
            String str = f14696u[0];
            Locale locale = Locale.US;
            kotlin.jvm.internal.t.e(locale, "US");
            String lowerCase = string.toLowerCase(locale);
            kotlin.jvm.internal.t.e(lowerCase, "toLowerCase(...)");
            if (Ua.s.T(lowerCase, str, false, 2, (Object) null) || (kVarA = com.braze.models.outgoing.event.b.f14798g.a(th, this.f14699c.h(), z4)) == null) {
                return;
            }
            a(kVarA);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.T2
                public final Object invoke() {
                    return com.braze.managers.r.g();
                }
            }, 4, (Object) null);
        }
    }

    public final void a(final long j5) {
        Object systemService = this.f14697a.getSystemService("alarm");
        kotlin.jvm.internal.t.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        Intent intent = new Intent(this.f14697a, (Class<?>) BrazeFlushPushDeliveryReceiver.class);
        intent.setAction("com.braze.FLUSH_PUSH_DELIVERY");
        PendingIntent broadcast = PendingIntent.getBroadcast(this.f14697a, 0, intent, IntentUtils.getImmutablePendingIntentFlags() | 134217728);
        if (j5 <= 0) {
            alarmManager.cancel(broadcast);
            v0 v0Var = this.f14707k;
            v0Var.getClass();
            ArrayList arrayList = new ArrayList();
            ReentrantLock reentrantLock = v0Var.f14730a;
            reentrantLock.lock();
            try {
                for (com.braze.models.push.a aVar : v0Var.f14731b) {
                    if (arrayList.size() >= 32) {
                        break;
                    } else {
                        arrayList.add(aVar);
                    }
                }
                v0Var.f14731b.removeAll(arrayList);
                reentrantLock.unlock();
                if (!arrayList.isEmpty()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.F2
                        public final Object invoke() {
                            return com.braze.managers.r.m();
                        }
                    }, 7, (Object) null);
                    a(new com.braze.requests.r(this.f14702f, this.f14701e.getBaseUrlForRequests(), this.f14698b, arrayList));
                    return;
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.Q2
                        public final Object invoke() {
                            return com.braze.managers.r.n();
                        }
                    }, 7, (Object) null);
                    return;
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.Y2
            public final Object invoke() {
                return com.braze.managers.r.b(j5);
            }
        }, 7, (Object) null);
        alarmManager.set(2, SystemClock.elapsedRealtime() + j5, broadcast);
    }

    public final void a(final String str) {
        kotlin.jvm.internal.t.f(str, "campaignId");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.I2
            public final Object invoke() {
                return com.braze.managers.r.b(str);
            }
        }, 7, (Object) null);
        this.f14707k.a(str);
    }
}
