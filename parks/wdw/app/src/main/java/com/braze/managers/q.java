package com.braze.managers;

import android.app.Activity;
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
import com.braze.events.internal.e0;
import com.braze.models.IBrazeLocation;
import com.braze.models.k;
import com.braze.storage.f1;
import com.braze.storage.j1;
import com.braze.storage.p1;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.IntentUtils;
import com.braze.support.JsonUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i2;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class q implements h0 {
    public static final String[] v = {"android.os.deadsystemexception"};
    public final Context a;
    public final String b;
    public final v c;
    public final com.braze.events.d d;
    public final BrazeConfigurationProvider e;
    public final p1 f;
    public final c0 g;
    public final r h;
    public final j1 i;
    public final t0 j;
    public final q0 k;
    public final f1 l;
    public final com.braze.storage.q0 m;
    public final AtomicInteger n;
    public final AtomicInteger o;
    public final ReentrantLock p;
    public f2 q;
    public final com.braze.storage.v0 r;
    public volatile String s;
    public final AtomicBoolean t;
    public Class u;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public q(Context context, String str, String str2, v vVar, com.braze.events.d dVar, BrazeConfigurationProvider brazeConfigurationProvider, p1 p1Var, c0 c0Var, r rVar, j1 j1Var, t0 t0Var, q0 q0Var, f1 f1Var, com.braze.storage.q0 q0Var2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "apiKey");
        Intrinsics.checkNotNullParameter(vVar, "sessionManager");
        Intrinsics.checkNotNullParameter(dVar, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(c0Var, "eventStorageManager");
        Intrinsics.checkNotNullParameter(rVar, "messagingSessionManager");
        Intrinsics.checkNotNullParameter(j1Var, "sdkEnablementProvider");
        Intrinsics.checkNotNullParameter(t0Var, "pushMaxManager");
        Intrinsics.checkNotNullParameter(q0Var, "pushDeliveryManager");
        Intrinsics.checkNotNullParameter(f1Var, "pushIdentifierStorageProvider");
        Intrinsics.checkNotNullParameter(q0Var2, "delayedInitializationProvider");
        this.a = context;
        this.b = str;
        this.c = vVar;
        this.d = dVar;
        this.e = brazeConfigurationProvider;
        this.f = p1Var;
        this.g = c0Var;
        this.h = rVar;
        this.i = j1Var;
        this.j = t0Var;
        this.k = q0Var;
        this.l = f1Var;
        this.m = q0Var2;
        this.n = new AtomicInteger(0);
        this.o = new AtomicInteger(0);
        this.p = new ReentrantLock();
        this.q = i2.b((f2) null, 1, (Object) null);
        this.r = new com.braze.storage.v0(context, str, str2);
        this.s = ResidentOffersDataFactory.EMPTY_STRING;
        this.t = new AtomicBoolean(false);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: lf.h5
            public final Object invoke() {
                return com.braze.managers.q.a();
            }
        }, 6, (Object) null);
        dVar.c(com.braze.events.internal.s.class, new IEventSubscriber() { // from class: lf.i5
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.q.a(this.a, (com.braze.events.internal.s) obj);
            }
        });
        dVar.c(com.braze.events.internal.u.class, new IEventSubscriber() { // from class: lf.j5
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.q.a(this.a, (com.braze.events.internal.u) obj);
            }
        });
        dVar.c(com.braze.events.internal.v.class, new IEventSubscriber() { // from class: lf.l5
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.q.a(this.a, (com.braze.events.internal.v) obj);
            }
        });
    }

    public static final String a() {
        return "BrazeManager init called";
    }

    public static final String b(Activity activity) {
        return "Closed session with activity: " + activity.getLocalClassName();
    }

    public static final String d(Activity activity) {
        return "Opened session with activity: " + activity.getLocalClassName();
    }

    public static final String e() {
        return "BrazeManager got SdkDebuggerInitializationRequestedEvent";
    }

    public static final String f() {
        return "Braze SDK Debugger logs being sent";
    }

    public static final String g(q qVar) {
        return "SDK delayed initialization mode: " + qVar.m.c() + " and GDPR disabled mode: " + qVar.i.a() + ". Not opening session.";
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
        return "Failed to get local class name for activity when opening session";
    }

    public static final String n() {
        return "Flushing Push Delivery Events now";
    }

    public static final String o() {
        return "Attempted to flush Push Delivery events, but no events are available";
    }

    public static final String q() {
        return "Posting banners refresh request.";
    }

    public static final String s() {
        return "Posting feature flags refresh request.";
    }

    public static final String t() {
        return "Disallowing Content Cards sync due to Content Cards not being enabled.";
    }

    public static final String v() {
        return "Requesting DUST mite";
    }

    public static final String w() {
        return "Posting geofence request for location.";
    }

    public static final String y() {
        return "Sending Push Max data";
    }

    public static final String z() {
        return "Posting SDK Debugger Logs request.";
    }

    public final void c(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.i.a() || this.m.a.getBoolean("delayed_initialization_enabled", false)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.g5
                public final Object invoke() {
                    return com.braze.managers.q.g(this.a);
                }
            }, 6, (Object) null);
            return;
        }
        l();
        this.u = activity.getClass();
        this.h.b();
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: lf.e5
                public final Object invoke() {
                    return com.braze.managers.q.d(activity);
                }
            }, 6, (Object) null);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: lf.f5
                public final Object invoke() {
                    return com.braze.managers.q.m();
                }
            }, 4, (Object) null);
        }
    }

    public final void l() {
        com.braze.models.n nVar;
        if (this.i.a() || this.m.a.getBoolean("delayed_initialization_enabled", false)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.n5
                public final Object invoke() {
                    return com.braze.managers.q.e(this.a);
                }
            }, 6, (Object) null);
            return;
        }
        v vVar = this.c;
        ReentrantLock reentrantLock = vVar.h;
        reentrantLock.lock();
        try {
            if (vVar.f() && (nVar = vVar.l) != null) {
                vVar.b.a(nVar);
            }
            f2.a.b(vVar.k, (CancellationException) null, 1, (Object) null);
            vVar.a();
            vVar.c.b(com.braze.events.internal.a0.a, com.braze.events.internal.a0.class);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: lf.m5
                public final Object invoke() {
                    return com.braze.managers.q.f(this.a);
                }
            }, 6, (Object) null);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void r() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.a6
            public final Object invoke() {
                return com.braze.managers.q.s();
            }
        }, 7, (Object) null);
        a(new com.braze.requests.i(this.f, this.e.getBaseUrlForRequests(), this.b));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void u() throws NoWhenBranchMatchedException {
        if (this.f.E()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: lf.z5
                public final Object invoke() {
                    return com.braze.managers.q.v();
                }
            }, 6, (Object) null);
            a(new com.braze.requests.g(this.f, this.e.getBaseUrlForRequests(), this.b));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void x() throws NoWhenBranchMatchedException {
        List listEmptyList;
        if (this.f.K()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.b6
                public final Object invoke() {
                    return com.braze.managers.q.y();
                }
            }, 7, (Object) null);
            p1 p1Var = this.f;
            String baseUrlForRequests = this.e.getBaseUrlForRequests();
            String str = this.b;
            t0 t0Var = this.j;
            Object data = t0Var.b.readData(DataStoreKey.PUSH_MAX_LAST_UPDATE, -1L);
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) data).longValue() - t0Var.a.u();
            List listA = t0Var.a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA) {
                if (((r0) obj).b > jLongValue) {
                    arrayList.add(obj);
                }
            }
            List list = CollectionsKt.toList(arrayList);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((r0) it.next()).a);
            }
            Object data2 = this.j.b.readData(DataStoreKey.PUSH_MAX_LAST_UPDATE, -1L);
            Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue2 = ((Long) data2).longValue();
            f1 f1Var = this.l;
            long jV = this.f.v();
            if (jV <= 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                long jNowInSeconds = DateTimeUtils.nowInSeconds() - jV;
                ArrayList arrayList3 = new ArrayList();
                Map<String, ?> all = f1Var.a.getAll();
                Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    Long l = (Long) entry.getValue();
                    if (l != null && l.longValue() >= jNowInSeconds) {
                        String key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                        arrayList3.add(key);
                    }
                }
                listEmptyList = arrayList3;
            }
            a(new com.braze.requests.r(p1Var, baseUrlForRequests, str, arrayList2, jLongValue2, listEmptyList));
        }
    }

    public static final void a(q qVar, com.braze.events.internal.s sVar) {
        Intrinsics.checkNotNullParameter(sVar, "it");
        throw null;
    }

    public static final String b(k kVar) {
        return "BrazeManager logEvent called for: " + JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getKey());
    }

    public static final String e(q qVar) {
        return "SDK delayed initialization mode: " + qVar.m.c() + " and GDPR disabled mode: " + qVar.i.a() + ". Not opening session.";
    }

    public static final String f(q qVar) {
        return "Completed the openSession call. Starting or continuing session " + qVar.c.g();
    }

    public static final String g() {
        return "Failed to log error.";
    }

    public final void d() {
        if (this.i.a() || this.m.a.getBoolean("delayed_initialization_enabled", false)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.d5
                public final Object invoke() {
                    return com.braze.managers.q.d(this.a);
                }
            }, 6, (Object) null);
        } else {
            this.u = null;
            this.c.k();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(q qVar, com.braze.events.internal.u uVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(uVar, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) qVar, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: lf.s5
            public final Object invoke() {
                return com.braze.managers.q.e();
            }
        }, 6, (Object) null);
        qVar.b();
    }

    public static final String b(q qVar) {
        return "SDK delayed initialization mode: " + qVar.m.c() + " and GDPR disabled mode: " + qVar.i.a() + ". Not adding request to dispatch.";
    }

    public static final String e(k kVar) {
        return "Not adding user id to event: " + JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getKey());
    }

    public static final String f(k kVar) {
        return "Attempting to log event: " + JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getKey());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(ArrayList arrayList) throws NoWhenBranchMatchedException {
        if (arrayList.isEmpty()) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.D, (Throwable) null, true, new Function0() { // from class: lf.x5
            public final Object invoke() {
                return com.braze.managers.q.z();
            }
        }, 2, (Object) null);
        a(new com.braze.requests.w(this.f, this.e.getBaseUrlForRequests(), this.b, arrayList));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(q qVar, com.braze.events.internal.v vVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(vVar, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) qVar, BrazeLogger.Priority.D, (Throwable) null, true, new Function0() { // from class: lf.r5
            public final Object invoke() {
                return com.braze.managers.q.f();
            }
        }, 2, (Object) null);
        qVar.b(vVar.a);
    }

    public static final String d(q qVar) {
        return "SDK delayed initialization mode: " + qVar.m.c() + " and GDPR disabled mode: " + qVar.i.a() + ". Not force closing session.";
    }

    public static final String d(k kVar) {
        return "Not adding session id to event: " + JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getKey());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(boolean z) throws NoWhenBranchMatchedException {
        this.t.set(z);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: lf.w5
            public final Object invoke() {
                return com.braze.managers.q.a(this.a);
            }
        }, 6, (Object) null);
    }

    public static final String c(q qVar) {
        return "SDK delayed initialization mode: " + qVar.m.c() + " and GDPR disabled mode: " + qVar.i.a() + ". Not closing session.";
    }

    public static final String a(q qVar) {
        return "Updated shouldRequestTriggersInNextRequest to: " + qVar.t;
    }

    public static final String c(k kVar) {
        return "Not processing event after validation failed: " + kVar;
    }

    public final void a(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!this.i.a() && !this.m.a.getBoolean("delayed_initialization_enabled", false)) {
            if (this.u == null || Intrinsics.areEqual(activity.getClass(), this.u)) {
                this.h.e();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: lf.p5
                    public final Object invoke() {
                        return com.braze.managers.q.b(activity);
                    }
                }, 6, (Object) null);
                this.c.n();
                return;
            }
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.q5
            public final Object invoke() {
                return com.braze.managers.q.c(this.a);
            }
        }, 6, (Object) null);
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "campaignId");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.u5
            public final Object invoke() {
                return com.braze.managers.q.k();
            }
        }, 7, (Object) null);
        this.j.a(str);
    }

    public static final String b(Throwable th2) {
        return "Not logging duplicate error: " + th2;
    }

    public static final String b(long j) {
        return "Scheduling Push Delivery Events Flush in " + j + " ms";
    }

    public static final String c() {
        return "Requesting SDK Debugger Handshake";
    }

    public static final String b(String str) {
        return "Logging push delivery event for campaign id: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b() throws NoWhenBranchMatchedException {
        if (this.f.L()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: lf.y5
                public final Object invoke() {
                    return com.braze.managers.q.c();
                }
            }, 6, (Object) null);
            a(new com.braze.requests.v(this.f, this.e.getBaseUrlForRequests(), this.b));
        }
    }

    public final boolean a(final k kVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(kVar, "event");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: lf.z4
            public final Object invoke() {
                return com.braze.managers.q.b(kVar);
            }
        }, 6, (Object) null);
        boolean z2 = false;
        if (!this.i.a() && !this.m.a.getBoolean("delayed_initialization_enabled", false)) {
            if (!this.r.a(kVar)) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.k5
                    public final Object invoke() {
                        return com.braze.managers.q.c(kVar);
                    }
                }, 6, (Object) null);
                return false;
            }
            v vVar = this.c;
            ReentrantLock reentrantLock = vVar.h;
            reentrantLock.lock();
            try {
                com.braze.models.n nVar = vVar.l;
                boolean z3 = nVar != null && nVar.d;
                reentrantLock.unlock();
                if (!z3 && this.c.g() != null) {
                    ((com.braze.models.outgoing.event.b) kVar).a(this.c.g());
                    z = false;
                } else {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.v5
                        public final Object invoke() {
                            return com.braze.managers.q.d(kVar);
                        }
                    }, 7, (Object) null);
                    z = true;
                }
                if (this.b.length() == 0) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.g6
                        public final Object invoke() {
                            return com.braze.managers.q.e(kVar);
                        }
                    }, 7, (Object) null);
                } else {
                    com.braze.models.outgoing.event.b bVar = (com.braze.models.outgoing.event.b) kVar;
                    bVar.e.setValue(bVar, com.braze.models.outgoing.event.b.h[0], this.b);
                }
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: lf.h6
                    public final Object invoke() {
                        return com.braze.managers.q.f(kVar);
                    }
                }, 6, (Object) null);
                com.braze.models.outgoing.event.b bVar2 = (com.braze.models.outgoing.event.b) kVar;
                com.braze.enums.c cVar = bVar2.a;
                com.braze.enums.c cVar2 = com.braze.enums.c.PUSH_CLICKED;
                if (cVar == cVar2) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.i6
                        public final Object invoke() {
                            return com.braze.managers.q.h();
                        }
                    }, 7, (Object) null);
                    com.braze.models.outgoing.event.push.c cVar3 = (com.braze.models.outgoing.event.push.c) kVar;
                    Intrinsics.checkNotNullParameter(cVar3, "notificationTrackingBrazeEvent");
                    String strOptString = cVar3.b.optString("cid", ResidentOffersDataFactory.EMPTY_STRING);
                    com.braze.events.d dVar = this.d;
                    Intrinsics.checkNotNull(strOptString);
                    dVar.b(new e0(strOptString, cVar3), e0.class);
                }
                if (bVar2.a != com.braze.enums.c.INTERNAL_ERROR || !bVar2.b.optBoolean("nop", false)) {
                    this.g.a(kVar);
                }
                if (z) {
                    com.braze.enums.c cVar4 = bVar2.a;
                    if (cVar4 == com.braze.enums.c.PUSH_ACTION_BUTTON_CLICKED) {
                        Intrinsics.checkNotNull(kVar, "null cannot be cast to non-null type com.braze.models.outgoing.event.push.PushActionButtonClickedEvent");
                        z2 = !((com.braze.models.outgoing.event.push.a) kVar).i;
                    } else if (cVar4 == cVar2 || cVar4 == com.braze.enums.c.PUSH_STORY_PAGE_CLICK) {
                        z2 = true;
                    }
                }
                if (z2) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.j6
                        public final Object invoke() {
                            return com.braze.managers.q.i();
                        }
                    }, 7, (Object) null);
                    com.braze.events.d dVar2 = this.d;
                    List listListOf = CollectionsKt.listOf(kVar);
                    Intrinsics.checkNotNullParameter(listListOf, "events");
                    dVar2.b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_PENDING_BRAZE_EVENT, listListOf, null, null, 12), com.braze.events.internal.dispatchmanager.c.class);
                } else {
                    com.braze.events.d dVar3 = this.d;
                    List listListOf2 = CollectionsKt.listOf(kVar);
                    Intrinsics.checkNotNullParameter(listListOf2, "events");
                    dVar3.b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_BRAZE_EVENTS, listListOf2, null, null, 12), com.braze.events.internal.dispatchmanager.c.class);
                }
                if (bVar2.a == com.braze.enums.c.SESSION_START) {
                    com.braze.events.d dVar4 = this.d;
                    com.braze.events.internal.dispatchmanager.a aVar = com.braze.events.internal.dispatchmanager.c.e;
                    com.braze.support.delegates.a aVar2 = bVar2.f;
                    KProperty kProperty = com.braze.models.outgoing.event.b.h[1];
                    aVar2.getClass();
                    Intrinsics.checkNotNullParameter(bVar2, "thisRef");
                    Intrinsics.checkNotNullParameter(kProperty, "property");
                    dVar4.b(aVar.a((com.braze.models.q) aVar2.a), com.braze.events.internal.dispatchmanager.c.class);
                }
                if (z) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: lf.k6
                        public final Object invoke() {
                            return com.braze.managers.q.j();
                        }
                    }, 6, (Object) null);
                    f2.a.b(this.q, (CancellationException) null, 1, (Object) null);
                    this.q = kotlinx.coroutines.i.d(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new p(this, null), 3, (Object) null);
                }
                return true;
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.l6
            public final Object invoke() {
                return com.braze.managers.q.a(this.a, kVar);
            }
        }, 6, (Object) null);
        return false;
    }

    public static final String a(q qVar, k kVar) {
        return "SDK delayed initialization mode: " + qVar.m.c() + " and GDPR disabled mode: " + qVar.i.a() + ". Not logging event: " + kVar;
    }

    public final void a(com.braze.models.outgoing.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "respondWithBuilder");
        Pair pairA = this.f.a();
        if (pairA != null) {
            com.braze.models.outgoing.i iVar = new com.braze.models.outgoing.i(((Number) pairA.getFirst()).longValue(), ((Boolean) pairA.getSecond()).booleanValue());
            Intrinsics.checkNotNullParameter(iVar, "outboundConfigParams");
            jVar.c = iVar;
        }
        if (this.t.get()) {
            jVar.b = Boolean.TRUE;
        }
        jVar.a = this.b;
        a(new com.braze.requests.f(this.f, this.e.getBaseUrlForRequests(), jVar.a()));
        this.t.set(false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(IBrazeLocation iBrazeLocation) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(iBrazeLocation, "location");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.f6
            public final Object invoke() {
                return com.braze.managers.q.w();
            }
        }, 7, (Object) null);
        k kVarA = com.braze.models.outgoing.event.b.g.a(iBrazeLocation);
        if (kVarA != null) {
            com.braze.models.outgoing.event.b bVar = (com.braze.models.outgoing.event.b) kVarA;
            bVar.e.setValue(bVar, com.braze.models.outgoing.event.b.h[0], this.b);
            a(new com.braze.requests.j(this.f, this.e.getBaseUrlForRequests(), kVarA, this.b));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(ArrayList arrayList) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(arrayList, "ids");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.e6
            public final Object invoke() {
                return com.braze.managers.q.q();
            }
        }, 7, (Object) null);
        a(new com.braze.requests.a(arrayList, this.f, this.e.getBaseUrlForRequests(), this.b));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.requests.b bVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bVar, "request");
        if (!this.i.a() && !this.m.a.getBoolean("delayed_initialization_enabled", false)) {
            bVar.b = this.b;
            com.braze.events.d dVar = this.d;
            Intrinsics.checkNotNullParameter(bVar, "request");
            dVar.b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_REQUEST, null, null, bVar, 6), com.braze.events.internal.dispatchmanager.c.class);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.m6
            public final Object invoke() {
                return com.braze.managers.q.b(this.a);
            }
        }, 6, (Object) null);
    }

    public final void a(long j, long j2, int i) {
        if (!this.f.D()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.o5
                public final Object invoke() {
                    return com.braze.managers.q.t();
                }
            }, 6, (Object) null);
        } else {
            a(new com.braze.requests.e(this.f, this.e.getBaseUrlForRequests(), j, j2, this.b, i));
        }
    }

    public final boolean a(Throwable th2) {
        ReentrantLock reentrantLock = this.p;
        reentrantLock.lock();
        try {
            this.n.getAndIncrement();
            if (Intrinsics.areEqual(this.s, th2.getMessage()) && this.o.get() > 3 && this.n.get() < 25) {
                return true;
            }
            if (Intrinsics.areEqual(this.s, th2.getMessage())) {
                this.o.getAndIncrement();
            } else {
                this.o.set(0);
            }
            if (this.n.get() >= 25) {
                this.n.set(0);
            }
            this.s = th2.getMessage();
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final Throwable th2, boolean z) throws NoWhenBranchMatchedException {
        k kVarA;
        Intrinsics.checkNotNullParameter(th2, "throwable");
        try {
            if (a(th2)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.c6
                    public final Object invoke() {
                        return com.braze.managers.q.b(th2);
                    }
                }, 6, (Object) null);
                return;
            }
            String string = th2.toString();
            String str = v[0];
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
            String lowerCase = string.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.contains$default(lowerCase, str, false, 2, (Object) null) || (kVarA = com.braze.models.outgoing.event.b.g.a(th2, this.c.g(), z)) == null) {
                return;
            }
            a(kVarA);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: lf.d6
                public final Object invoke() {
                    return com.braze.managers.q.g();
                }
            }, 4, (Object) null);
        }
    }

    public final void a(final long j) {
        Object systemService = this.a.getSystemService("alarm");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        Intent intent = new Intent(this.a, (Class<?>) BrazeFlushPushDeliveryReceiver.class);
        intent.setAction("com.braze.FLUSH_PUSH_DELIVERY");
        PendingIntent broadcast = PendingIntent.getBroadcast(this.a, 0, intent, IntentUtils.getImmutablePendingIntentFlags() | 134217728);
        if (j <= 0) {
            alarmManager.cancel(broadcast);
            q0 q0Var = this.k;
            q0Var.getClass();
            ArrayList arrayList = new ArrayList();
            ReentrantLock reentrantLock = q0Var.a;
            reentrantLock.lock();
            try {
                for (com.braze.models.push.a aVar : q0Var.b) {
                    if (arrayList.size() >= 32) {
                        break;
                    } else {
                        arrayList.add(aVar);
                    }
                }
                q0Var.b.removeAll(arrayList);
                reentrantLock.unlock();
                if (!arrayList.isEmpty()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.a5
                        public final Object invoke() {
                            return com.braze.managers.q.n();
                        }
                    }, 7, (Object) null);
                    a(new com.braze.requests.q(this.f, this.e.getBaseUrlForRequests(), this.b, arrayList));
                    return;
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.b5
                        public final Object invoke() {
                            return com.braze.managers.q.o();
                        }
                    }, 7, (Object) null);
                    return;
                }
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.c5
            public final Object invoke() {
                return com.braze.managers.q.b(j);
            }
        }, 7, (Object) null);
        alarmManager.set(2, SystemClock.elapsedRealtime() + j, broadcast);
    }

    public final void a(final String str) {
        Intrinsics.checkNotNullParameter(str, "campaignId");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.t5
            public final Object invoke() {
                return com.braze.managers.q.b(str);
            }
        }, 7, (Object) null);
        this.k.a(str);
    }
}
