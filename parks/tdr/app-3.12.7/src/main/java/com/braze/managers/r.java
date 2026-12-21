package com.braze.managers;

import Xa.B0;
import Xa.C2057k;
import Xa.InterfaceC2085y0;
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
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class r implements m0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String[] f24174u = {"android.os.deadsystemexception"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f24177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.braze.events.e f24178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BrazeConfigurationProvider f24179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b3 f24180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h0 f24181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f24182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v2 f24183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y0 f24184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v0 f24185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m2 f24186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.braze.storage.t0 f24187m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AtomicInteger f24188n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AtomicInteger f24189o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ReentrantLock f24190p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public InterfaceC2085y0 f24191q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final s1 f24192r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile String f24193s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicBoolean f24194t;

    public r(Context context, String str, String apiKey, w sessionManager, com.braze.events.e internalEventPublisher, BrazeConfigurationProvider configurationProvider, b3 serverConfigStorageProvider, h0 eventStorageManager, s messagingSessionManager, v2 sdkEnablementProvider, y0 pushMaxManager, v0 pushDeliveryManager, m2 pushIdentifierStorageProvider, com.braze.storage.t0 delayedInitializationProvider) {
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        C4448t.f(sessionManager, "sessionManager");
        C4448t.f(internalEventPublisher, "internalEventPublisher");
        C4448t.f(configurationProvider, "configurationProvider");
        C4448t.f(serverConfigStorageProvider, "serverConfigStorageProvider");
        C4448t.f(eventStorageManager, "eventStorageManager");
        C4448t.f(messagingSessionManager, "messagingSessionManager");
        C4448t.f(sdkEnablementProvider, "sdkEnablementProvider");
        C4448t.f(pushMaxManager, "pushMaxManager");
        C4448t.f(pushDeliveryManager, "pushDeliveryManager");
        C4448t.f(pushIdentifierStorageProvider, "pushIdentifierStorageProvider");
        C4448t.f(delayedInitializationProvider, "delayedInitializationProvider");
        this.f24175a = context;
        this.f24176b = str;
        this.f24177c = sessionManager;
        this.f24178d = internalEventPublisher;
        this.f24179e = configurationProvider;
        this.f24180f = serverConfigStorageProvider;
        this.f24181g = eventStorageManager;
        this.f24182h = messagingSessionManager;
        this.f24183i = sdkEnablementProvider;
        this.f24184j = pushMaxManager;
        this.f24185k = pushDeliveryManager;
        this.f24186l = pushIdentifierStorageProvider;
        this.f24187m = delayedInitializationProvider;
        this.f24188n = new AtomicInteger(0);
        this.f24189o = new AtomicInteger(0);
        this.f24190p = new ReentrantLock();
        this.f24191q = B0.b(null, 1, null);
        this.f24192r = new s1(context, str, apiKey);
        this.f24193s = "";
        this.f24194t = new AtomicBoolean(false);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.c3
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.a();
            }
        }, 6, (Object) null);
        com.braze.events.d dVar = (com.braze.events.d) internalEventPublisher;
        dVar.c(com.braze.events.internal.s.class, new IEventSubscriber() { // from class: L2.d3
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.r.a(this.f5254a, (com.braze.events.internal.s) obj);
            }
        });
        dVar.c(com.braze.events.internal.u.class, new IEventSubscriber() { // from class: L2.e3
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.r.a(this.f5260a, (com.braze.events.internal.u) obj);
            }
        });
        dVar.c(com.braze.events.internal.v.class, new IEventSubscriber() { // from class: L2.v2
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.r.a(this.f5325a, (com.braze.events.internal.v) obj);
            }
        });
    }

    public static final String a() {
        return "BrazeManager init called";
    }

    public static final String c(r rVar) {
        return "SDK delayed initialization mode: " + rVar.f24187m.c() + " and GDPR disabled mode: " + rVar.f24183i.a() + ". Not closing session.";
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

    public final void b(a activity) {
        C4448t.f(activity, "activity");
        if (this.f24183i.a() || this.f24187m.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.Z2
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.r.f(this.f5234a);
                }
            }, 6, (Object) null);
        } else {
            this.f24177c.c(activity.f24047a.toString());
            this.f24182h.b();
        }
    }

    public final void d() {
        if (this.f24183i.a() || this.f24187m.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.J2
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.r.d(this.f5190a);
                }
            }, 6, (Object) null);
        } else {
            this.f24177c.l();
        }
    }

    public final void g(com.braze.models.k geofenceEvent) {
        C4448t.f(geofenceEvent, "geofenceEvent");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.U2
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.o();
            }
        }, 7, (Object) null);
        com.braze.models.outgoing.event.b bVar = (com.braze.models.outgoing.event.b) geofenceEvent;
        bVar.f24282e.setValue(bVar, com.braze.models.outgoing.event.b.f24277h[0], this.f24176b);
        a(new com.braze.requests.l(this.f24180f, this.f24179e.getBaseUrlForRequests(), bVar));
    }

    public final void l() {
        if (this.f24183i.a() || this.f24187m.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.K2
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.r.e(this.f5191a);
                }
            }, 6, (Object) null);
        } else {
            this.f24177c.c((String) null);
        }
    }

    public final void q() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.P2
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.r();
            }
        }, 7, (Object) null);
        a(new com.braze.requests.j(this.f24180f, this.f24179e.getBaseUrlForRequests(), this.f24176b));
    }

    public final void t() {
        if (this.f24180f.F()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.V2
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.r.u();
                }
            }, 6, (Object) null);
            a(new com.braze.requests.h(this.f24180f, this.f24179e.getBaseUrlForRequests(), this.f24176b));
        }
    }

    public final void w() {
        List listC1;
        if (this.f24180f.L()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.R2
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.r.x();
                }
            }, 7, (Object) null);
            b3 b3Var = this.f24180f;
            String baseUrlForRequests = this.f24179e.getBaseUrlForRequests();
            String str = this.f24176b;
            y0 y0Var = this.f24184j;
            Object data = y0Var.f24237b.readData(DataStoreKey.PUSH_MAX_LAST_UPDATE, -1L);
            C4448t.d(data, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) data).longValue() - y0Var.f24236a.u();
            List listA = y0Var.a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA) {
                if (((w0) obj).f24228b > jLongValue) {
                    arrayList.add(obj);
                }
            }
            List listC2 = C4423q.c1(arrayList);
            ArrayList arrayList2 = new ArrayList(C4423q.v(listC2, 10));
            Iterator it = listC2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((w0) it.next()).f24227a);
            }
            Object data2 = this.f24184j.f24237b.readData(DataStoreKey.PUSH_MAX_LAST_UPDATE, -1L);
            C4448t.d(data2, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue2 = ((Long) data2).longValue();
            m2 m2Var = this.f24186l;
            long jV = this.f24180f.v();
            if (jV <= 0) {
                listC1 = C4423q.k();
            } else {
                long jNowInSeconds = DateTimeUtils.nowInSeconds() - jV;
                Map mapA = m2Var.a();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : mapA.entrySet()) {
                    if (((Number) entry.getValue()).longValue() >= jNowInSeconds) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                listC1 = C4423q.c1(linkedHashMap.keySet());
            }
            a(new com.braze.requests.s(b3Var, baseUrlForRequests, str, arrayList2, jLongValue2, listC1));
        }
    }

    public static final void a(r rVar, com.braze.events.internal.s it) {
        C4448t.f(it, "it");
        throw null;
    }

    public static final String e(r rVar) {
        return "SDK delayed initialization mode: " + rVar.f24187m.c() + " and GDPR disabled mode: " + rVar.f24183i.a() + ". Not opening session.";
    }

    public static final String f(r rVar) {
        return "SDK delayed initialization mode: " + rVar.f24187m.c() + " and GDPR disabled mode: " + rVar.f24183i.a() + ". Not opening session.";
    }

    public static final void a(r rVar, com.braze.events.internal.u it) {
        C4448t.f(it, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) rVar, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.H2
            @Override // Ka.a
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
        return "SDK delayed initialization mode: " + rVar.f24187m.c() + " and GDPR disabled mode: " + rVar.f24183i.a() + ". Not force closing session.";
    }

    public static final String e(com.braze.models.k kVar) {
        return "Not adding user id to event: " + JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getKey());
    }

    public static final String f(com.braze.models.k kVar) {
        return "Attempting to log event: " + JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getKey());
    }

    public final void c(String campaignId) {
        C4448t.f(campaignId, "campaignId");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.G2
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.k();
            }
        }, 7, (Object) null);
        this.f24184j.a(campaignId);
    }

    public static final void a(r rVar, com.braze.events.internal.v it) {
        C4448t.f(it, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) rVar, BrazeLogger.Priority.D, (Throwable) null, true, new Ka.a() { // from class: L2.L2
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.f();
            }
        }, 2, (Object) null);
        rVar.b(it.f23965a);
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
        return "SDK delayed initialization mode: " + rVar.f24187m.c() + " and GDPR disabled mode: " + rVar.f24183i.a() + ". Not adding request to dispatch.";
    }

    public final void a(boolean z10) {
        this.f24194t.set(z10);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.O2
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.a(this.f5195a);
            }
        }, 6, (Object) null);
    }

    public final void b(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.D, (Throwable) null, true, new Ka.a() { // from class: L2.M2
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.y();
            }
        }, 2, (Object) null);
        a(new com.braze.requests.x(this.f24180f, this.f24179e.getBaseUrlForRequests(), this.f24176b, arrayList));
    }

    public static final String a(r rVar) {
        return "Updated shouldRequestTriggersInNextRequest to: " + rVar.f24194t;
    }

    public static final String g() {
        return "Failed to log error.";
    }

    public final void a(a activity) {
        C4448t.f(activity, "activity");
        if (!this.f24183i.a() && !this.f24187m.c()) {
            this.f24182h.e();
            w wVar = this.f24177c;
            String string = activity.f24047a.toString();
            C4448t.e(string, "toString(...)");
            wVar.a(string);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.u2
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.c(this.f5321a);
            }
        }, 6, (Object) null);
    }

    public static final String b(Throwable th) {
        return "Not logging duplicate error: " + th;
    }

    public final boolean a(final com.braze.models.k event) {
        boolean z10;
        C4448t.f(event, "event");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: L2.w2
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.b(event);
            }
        }, 6, (Object) null);
        boolean z11 = false;
        if (!this.f24183i.a() && !this.f24187m.c()) {
            if (!this.f24192r.a(event)) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.x2
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.r.c(event);
                    }
                }, 6, (Object) null);
                return false;
            }
            w wVar = this.f24177c;
            ReentrantLock reentrantLock = wVar.f24221h;
            reentrantLock.lock();
            try {
                com.braze.models.n nVar = wVar.f24225l;
                boolean z12 = nVar != null && nVar.f24315d;
                reentrantLock.unlock();
                if (!z12 && this.f24177c.h() != null) {
                    ((com.braze.models.outgoing.event.b) event).a(this.f24177c.h());
                    z10 = false;
                } else {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.y2
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.r.d(event);
                        }
                    }, 7, (Object) null);
                    z10 = true;
                }
                String str = this.f24176b;
                if (str != null && str.length() != 0) {
                    com.braze.models.outgoing.event.b bVar = (com.braze.models.outgoing.event.b) event;
                    bVar.f24282e.setValue(bVar, com.braze.models.outgoing.event.b.f24277h[0], this.f24176b);
                } else {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.z2
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.r.e(event);
                        }
                    }, 7, (Object) null);
                }
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: L2.A2
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.r.f(event);
                    }
                }, 6, (Object) null);
                com.braze.models.outgoing.event.b thisRef = (com.braze.models.outgoing.event.b) event;
                com.braze.enums.d dVar = thisRef.f24278a;
                com.braze.enums.d dVar2 = com.braze.enums.d.PUSH_CLICKED;
                if (dVar == dVar2) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.B2
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.r.h();
                        }
                    }, 7, (Object) null);
                    com.braze.models.outgoing.event.push.c notificationTrackingBrazeEvent = (com.braze.models.outgoing.event.push.c) event;
                    C4448t.f(notificationTrackingBrazeEvent, "notificationTrackingBrazeEvent");
                    String strOptString = notificationTrackingBrazeEvent.f24279b.optString("cid", "");
                    com.braze.events.e eVar = this.f24178d;
                    C4448t.c(strOptString);
                    ((com.braze.events.d) eVar).b(new com.braze.events.internal.e0(strOptString, notificationTrackingBrazeEvent), com.braze.events.internal.e0.class);
                }
                if (thisRef.f24278a != com.braze.enums.d.INTERNAL_ERROR || !thisRef.f24279b.optBoolean("nop", false)) {
                    this.f24181g.a(event);
                }
                if (z10) {
                    com.braze.enums.d dVar3 = thisRef.f24278a;
                    if (dVar3 == com.braze.enums.d.PUSH_ACTION_BUTTON_CLICKED) {
                        C4448t.d(event, "null cannot be cast to non-null type com.braze.models.outgoing.event.push.PushActionButtonClickedEvent");
                        z11 = !((com.braze.models.outgoing.event.push.a) event).f24285i;
                    } else if (dVar3 == dVar2 || dVar3 == com.braze.enums.d.PUSH_STORY_PAGE_CLICK) {
                        z11 = true;
                    }
                }
                if (z11) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.C2
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.r.i();
                        }
                    }, 7, (Object) null);
                    com.braze.events.e eVar2 = this.f24178d;
                    List events = C4423q.e(event);
                    C4448t.f(events, "events");
                    ((com.braze.events.d) eVar2).b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_PENDING_BRAZE_EVENT, events, null, null, 12), com.braze.events.internal.dispatchmanager.c.class);
                } else {
                    com.braze.events.e eVar3 = this.f24178d;
                    List events2 = C4423q.e(event);
                    C4448t.f(events2, "events");
                    ((com.braze.events.d) eVar3).b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_BRAZE_EVENTS, events2, null, null, 12), com.braze.events.internal.dispatchmanager.c.class);
                }
                if (thisRef.f24278a == com.braze.enums.d.SESSION_START) {
                    com.braze.events.e eVar4 = this.f24178d;
                    com.braze.events.internal.dispatchmanager.a aVar = com.braze.events.internal.dispatchmanager.c.f23935e;
                    com.braze.support.delegates.a aVar2 = thisRef.f24283f;
                    Qa.m property = com.braze.models.outgoing.event.b.f24277h[1];
                    aVar2.getClass();
                    C4448t.f(thisRef, "thisRef");
                    C4448t.f(property, "property");
                    ((com.braze.events.d) eVar4).b(aVar.a((com.braze.models.q) aVar2.f24842a), com.braze.events.internal.dispatchmanager.c.class);
                }
                if (z10) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: L2.D2
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.r.j();
                        }
                    }, 6, (Object) null);
                    InterfaceC2085y0.a.a(this.f24191q, null, 1, null);
                    this.f24191q = C2057k.d(BrazeCoroutineScope.INSTANCE, null, null, new q(this, null), 3, null);
                }
                return true;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.E2
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.a(this.f5179a, event);
            }
        }, 6, (Object) null);
        return false;
    }

    public static final String b(long j10) {
        return "Scheduling Push Delivery Events Flush in " + j10 + " ms";
    }

    public static final String b(String str) {
        return "Logging push delivery event for campaign id: " + str;
    }

    public final void b() {
        if (this.f24180f.M()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.N2
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.r.c();
                }
            }, 6, (Object) null);
            a(new com.braze.requests.w(this.f24180f, this.f24179e.getBaseUrlForRequests(), this.f24176b));
        }
    }

    public static final String a(r rVar, com.braze.models.k kVar) {
        return "SDK delayed initialization mode: " + rVar.f24187m.c() + " and GDPR disabled mode: " + rVar.f24183i.a() + ". Not logging event: " + kVar;
    }

    public final void a(com.braze.models.outgoing.j respondWithBuilder) {
        C4448t.f(respondWithBuilder, "respondWithBuilder");
        p337za.q qVarA = this.f24180f.a();
        if (qVarA != null) {
            com.braze.models.outgoing.i outboundConfigParams = new com.braze.models.outgoing.i(((Number) qVarA.c()).longValue(), ((Boolean) qVarA.d()).booleanValue());
            C4448t.f(outboundConfigParams, "outboundConfigParams");
            respondWithBuilder.f24306c = outboundConfigParams;
        }
        if (this.f24194t.get()) {
            respondWithBuilder.f24305b = Boolean.TRUE;
        }
        respondWithBuilder.f24304a = this.f24176b;
        a(new com.braze.requests.g(this.f24180f, this.f24179e.getBaseUrlForRequests(), respondWithBuilder.a()));
        this.f24194t.set(false);
    }

    public final void a(IBrazeLocation location) {
        C4448t.f(location, "location");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.X2
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.v();
            }
        }, 7, (Object) null);
        com.braze.models.k kVarA = com.braze.models.outgoing.event.b.f24276g.a(location);
        if (kVarA != null) {
            com.braze.models.outgoing.event.b bVar = (com.braze.models.outgoing.event.b) kVarA;
            bVar.f24282e.setValue(bVar, com.braze.models.outgoing.event.b.f24277h[0], this.f24176b);
            a(new com.braze.requests.k(this.f24180f, this.f24179e.getBaseUrlForRequests(), kVarA, this.f24176b));
        }
    }

    public final void a(ArrayList ids) {
        C4448t.f(ids, "ids");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.W2
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.p();
            }
        }, 7, (Object) null);
        a(new com.braze.requests.a(ids, this.f24180f, this.f24179e.getBaseUrlForRequests(), this.f24176b));
    }

    public final void a(com.braze.requests.b request) {
        C4448t.f(request, "request");
        if (!this.f24183i.a() && !this.f24187m.c()) {
            request.f24423b = this.f24176b;
            com.braze.events.e eVar = this.f24178d;
            C4448t.f(request, "request");
            ((com.braze.events.d) eVar).b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_REQUEST, null, null, request, 6), com.braze.events.internal.dispatchmanager.c.class);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.a3
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.b(this.f5239a);
            }
        }, 6, (Object) null);
    }

    public final void a(long j10, long j11, int i10, com.braze.requests.c requestInitiatedBy) {
        C4448t.f(requestInitiatedBy, "requestInitiatedBy");
        if (!this.f24180f.E()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.b3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.r.s();
                }
            }, 6, (Object) null);
        } else {
            a(new com.braze.requests.f(this.f24180f, this.f24179e.getBaseUrlForRequests(), j10, j11, this.f24176b, i10, requestInitiatedBy));
        }
    }

    public final boolean a(Throwable th) {
        ReentrantLock reentrantLock = this.f24190p;
        reentrantLock.lock();
        try {
            this.f24188n.getAndIncrement();
            if (C4448t.a(this.f24193s, th.getMessage()) && this.f24189o.get() > 3 && this.f24188n.get() < 25) {
                return true;
            }
            if (C4448t.a(this.f24193s, th.getMessage())) {
                this.f24189o.getAndIncrement();
            } else {
                this.f24189o.set(0);
            }
            if (this.f24188n.get() >= 25) {
                this.f24188n.set(0);
            }
            this.f24193s = th.getMessage();
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void a(final Throwable throwable, boolean z10) {
        com.braze.models.k kVarA;
        C4448t.f(throwable, "throwable");
        try {
            if (a(throwable)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.S2
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.r.b(throwable);
                    }
                }, 6, (Object) null);
                return;
            }
            String string = throwable.toString();
            String str = f24174u[0];
            Locale US = Locale.US;
            C4448t.e(US, "US");
            String lowerCase = string.toLowerCase(US);
            C4448t.e(lowerCase, "toLowerCase(...)");
            if (Ua.s.T(lowerCase, str, false, 2, null) || (kVarA = com.braze.models.outgoing.event.b.f24276g.a(throwable, this.f24177c.h(), z10)) == null) {
                return;
            }
            a(kVarA);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: L2.T2
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.r.g();
                }
            }, 4, (Object) null);
        }
    }

    public final void a(final long j10) {
        Object systemService = this.f24175a.getSystemService("alarm");
        C4448t.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        Intent intent = new Intent(this.f24175a, (Class<?>) BrazeFlushPushDeliveryReceiver.class);
        intent.setAction("com.braze.FLUSH_PUSH_DELIVERY");
        PendingIntent broadcast = PendingIntent.getBroadcast(this.f24175a, 0, intent, IntentUtils.getImmutablePendingIntentFlags() | 134217728);
        if (j10 <= 0) {
            alarmManager.cancel(broadcast);
            v0 v0Var = this.f24185k;
            v0Var.getClass();
            ArrayList arrayList = new ArrayList();
            ReentrantLock reentrantLock = v0Var.f24208a;
            reentrantLock.lock();
            try {
                for (com.braze.models.push.a aVar : v0Var.f24209b) {
                    if (arrayList.size() >= 32) {
                        break;
                    } else {
                        arrayList.add(aVar);
                    }
                }
                v0Var.f24209b.removeAll(arrayList);
                reentrantLock.unlock();
                if (!arrayList.isEmpty()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.F2
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.r.m();
                        }
                    }, 7, (Object) null);
                    a(new com.braze.requests.r(this.f24180f, this.f24179e.getBaseUrlForRequests(), this.f24176b, arrayList));
                    return;
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.Q2
                        @Override // Ka.a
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
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.Y2
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.b(j10);
            }
        }, 7, (Object) null);
        alarmManager.set(2, SystemClock.elapsedRealtime() + j10, broadcast);
    }

    public final void a(final String campaignId) {
        C4448t.f(campaignId, "campaignId");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.I2
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.r.b(campaignId);
            }
        }, 7, (Object) null);
        this.f24185k.a(campaignId);
    }
}
