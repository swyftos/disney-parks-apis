package com.braze.managers;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.BannersUpdatedEvent;
import com.braze.events.BrazeUserChangeEvent;
import com.braze.events.IEventSubscriber;
import com.braze.models.Banner;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.b3;
import com.braze.storage.i0;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.U;
import kotlin.jvm.internal.V;
import lb.W0;
import org.json.JSONObject;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Xa.w0 f14623j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.events.e f14629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b3 f14630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f14631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.braze.storage.e f14632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f14633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicInteger f14634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g f14621h = new g();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final LinkedHashMap f14622i = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ReentrantLock f14624k = new ReentrantLock();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ArrayList f14625l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ReentrantLock f14626m = new ReentrantLock();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ArrayList f14627n = new ArrayList();

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public j(Context context, String str, String str2, com.braze.events.e eVar, com.braze.events.e eVar2, b3 b3Var, r rVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str, "apiKey");
        kotlin.jvm.internal.t.f(eVar, "internalEventPublisher");
        kotlin.jvm.internal.t.f(eVar2, "externalEventPublisher");
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(rVar, "brazeManager");
        this.f14628a = str2;
        this.f14629b = eVar2;
        this.f14630c = b3Var;
        this.f14631d = rVar;
        this.f14632e = new com.braze.storage.e(context, str2, str);
        this.f14633f = kotlin.collections.q.k();
        this.f14634g = new AtomicInteger(0);
        e();
        com.braze.events.d dVar = (com.braze.events.d) eVar;
        dVar.c(com.braze.events.internal.q.class, new IEventSubscriber() { // from class: M2.l1
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.j.a(this.f2962a, (com.braze.events.internal.q) obj);
            }
        });
        dVar.c(com.braze.events.internal.c.class, new IEventSubscriber() { // from class: M2.m1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.j.a(this.f2968a, (com.braze.events.internal.c) obj);
            }
        });
        dVar.c(com.braze.events.internal.b.class, new IEventSubscriber() { // from class: M2.n1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.j.a(this.f2973a, (com.braze.events.internal.b) obj);
            }
        });
        dVar.d(BrazeUserChangeEvent.class, new IEventSubscriber() { // from class: M2.o1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.j.a(this.f2977a, (BrazeUserChangeEvent) obj);
            }
        });
        dVar.c(com.braze.events.internal.d.class, new IEventSubscriber() { // from class: M2.p1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.j.a(this.f2981a, (com.braze.events.internal.d) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(j jVar, com.braze.events.internal.d dVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(dVar, "it");
        if (!dVar.f14449a.f14884G || dVar.f14450b.f14884G) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) jVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.X0
            public final Object invoke() {
                return com.braze.managers.j.d();
            }
        }, 7, (Object) null);
        jVar.getClass();
        jVar.f14633f = kotlin.collections.q.k();
        jVar.f14632e.clearData(DataStoreKey.BANNERS);
        jVar.j();
    }

    public static final String b(BrazeUserChangeEvent brazeUserChangeEvent) {
        return "Done updating banners because of user change to " + brazeUserChangeEvent.getCurrentUserId() + ".";
    }

    public static final String c() {
        return "Refreshing Banners on forced internal refresh.";
    }

    public static final String d() {
        return "Banners have moved to disabled. Clearing banners data.";
    }

    public static final String g(String str) {
        return "Not logging a Banner impression for Banner with placement id " + str + ". The Banner was not present in cache.";
    }

    public static final String h(String str) {
        return "Logging impression for Banner with placement id " + str + ".";
    }

    public static final String i() {
        return "Resetting BannersManager for new session.";
    }

    public static final String k() {
        return "View is not an IBannerView. Cannot update banner data.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e() throws NoWhenBranchMatchedException {
        List<String> arrayList;
        List listK;
        com.braze.storage.e eVar = this.f14632e;
        DataStoreKey dataStoreKey = DataStoreKey.BANNERS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.h0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object data = eVar.readData(dataStoreKey, "");
                kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.String");
                String str = (String) data;
                if (Ua.s.i0(str)) {
                    arrayList = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str) || kotlin.jvm.internal.t.a(Ua.s.d1(str).toString(), "null")) {
                        listK = kotlin.collections.q.k();
                    } else {
                        try {
                            mb.b.a aVar = mb.b.d;
                            aVar.d();
                            listK = (List) aVar.a(new lb.f(W0.a), str);
                        } catch (Exception e5) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) new com.braze.support.e(str), 4, (Object) null);
                            listK = kotlin.collections.q.k();
                        }
                    }
                    arrayList = kotlin.collections.q.e1(listK);
                }
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new i0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        if (arrayList.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.T0
                public final Object invoke() {
                    return com.braze.managers.j.f();
                }
            }, 7, (Object) null);
            this.f14633f = kotlin.collections.q.k();
            return;
        }
        final ArrayList arrayList2 = new ArrayList();
        for (final String str2 : arrayList) {
            try {
                if (Ua.s.i0(str2)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.U0
                        public final Object invoke() {
                            return com.braze.managers.j.g();
                        }
                    }, 6, (Object) null);
                } else {
                    Banner bannerA = Banner.Companion.a(new JSONObject(str2));
                    if (bannerA != null) {
                        arrayList2.add(bannerA);
                    }
                }
            } catch (Exception e7) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e7, false, new Ka.a() { // from class: M2.V0
                    public final Object invoke() {
                        return com.braze.managers.j.d(str2);
                    }
                }, 4, (Object) null);
            }
        }
        this.f14633f = arrayList2;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.W0
            public final Object invoke() {
                return com.braze.managers.j.a(arrayList2);
            }
        }, 7, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean f(final String str) throws NoWhenBranchMatchedException {
        Map linkedHashMap;
        Map mapH;
        hb.b bVarK;
        Map linkedHashMap2;
        Map mapH2;
        hb.b bVarK2;
        String strB;
        Object next;
        kotlin.jvm.internal.t.f(str, "id");
        Banner banner = (Banner) f14622i.get(str);
        if (banner == null) {
            Iterator it = this.f14633f.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.t.a(str, ((Banner) next).getPlacementId()));
            banner = (Banner) next;
        }
        final Banner banner2 = banner;
        if (banner2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.S0
                public final Object invoke() {
                    return com.braze.managers.j.g(str);
                }
            }, 6, (Object) null);
            return false;
        }
        String trackingId = banner2.getTrackingId();
        kotlin.jvm.internal.t.f(trackingId, "id");
        com.braze.storage.e eVar = this.f14632e;
        DataStoreKey dataStoreKey = DataStoreKey.BANNERS_IMPRESSION_MAP;
        DataStoreValueType type = dataStoreKey.getType();
        DataStoreValueType dataStoreValueType = DataStoreValueType.MAP;
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        Class cls4 = Boolean.TYPE;
        Class cls5 = Long.TYPE;
        if (type != dataStoreValueType) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = eVar.readData(dataStoreKey, "");
                kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) data;
                if (Ua.s.i0(str2)) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str2) || kotlin.jvm.internal.t.a(Ua.s.d1(str2).toString(), "null")) {
                        mapH = M.h();
                    } else {
                        try {
                            Qa.d dVarB = O.b(Boolean.class);
                            if (kotlin.jvm.internal.t.a(dVarB, O.b(String.class))) {
                                U u4 = U.a;
                                bVarK = ib.a.k(ib.a.E(u4), ib.a.E(u4));
                            } else if (kotlin.jvm.internal.t.a(dVarB, O.b(cls5))) {
                                bVarK = ib.a.k(ib.a.E(U.a), ib.a.C(kotlin.jvm.internal.w.a));
                            } else if (kotlin.jvm.internal.t.a(dVarB, O.b(cls4))) {
                                bVarK = ib.a.k(ib.a.E(U.a), ib.a.w(kotlin.jvm.internal.d.a));
                            } else if (kotlin.jvm.internal.t.a(dVarB, O.b(cls3))) {
                                bVarK = ib.a.k(ib.a.E(U.a), ib.a.B(kotlin.jvm.internal.s.a));
                            } else if (kotlin.jvm.internal.t.a(dVarB, O.b(cls2))) {
                                bVarK = ib.a.k(ib.a.E(U.a), ib.a.z(kotlin.jvm.internal.l.a));
                            } else if (kotlin.jvm.internal.t.a(dVarB, O.b(cls))) {
                                bVarK = ib.a.k(ib.a.E(U.a), ib.a.A(kotlin.jvm.internal.m.a));
                            } else {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) i.f14618a, 6, (Object) null);
                                mapH = M.h();
                            }
                            Object objA = mb.b.d.a(bVarK, str2);
                            kotlin.jvm.internal.t.d(objA, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                            mapH = (Map) objA;
                        } catch (Exception e5) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) new com.braze.support.f(str2), 4, (Object) null);
                            mapH = M.h();
                        }
                    }
                    Map mapU = M.u(mapH);
                    kotlin.jvm.internal.t.d(mapU, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                    linkedHashMap = V.d(mapU);
                }
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new com.braze.storage.l0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        if (kotlin.jvm.internal.t.a(linkedHashMap.get(trackingId), Boolean.TRUE)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.k1
                public final Object invoke() {
                    return com.braze.managers.j.b(banner2);
                }
            }, 6, (Object) null);
            return true;
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.d1
            public final Object invoke() {
                return com.braze.managers.j.h(str);
            }
        }, 7, (Object) null);
        com.braze.models.k kVarA = com.braze.models.outgoing.event.b.f14798g.a(banner2.getTrackingId());
        if (kVarA != null) {
            this.f14631d.a(kVarA);
        }
        kotlin.jvm.internal.t.f(trackingId, "id");
        com.braze.storage.e eVar2 = this.f14632e;
        DataStoreKey dataStoreKey2 = DataStoreKey.BANNERS_IMPRESSION_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.k0(dataStoreKey2), 12, (Object) null);
            linkedHashMap2 = new LinkedHashMap();
        } else {
            try {
                Object data2 = eVar2.readData(dataStoreKey2, "");
                kotlin.jvm.internal.t.d(data2, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) data2;
                if (Ua.s.i0(str3)) {
                    linkedHashMap2 = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str3) || kotlin.jvm.internal.t.a(Ua.s.d1(str3).toString(), "null")) {
                        mapH2 = M.h();
                    } else {
                        try {
                            Qa.d dVarB2 = O.b(Boolean.class);
                            if (kotlin.jvm.internal.t.a(dVarB2, O.b(String.class))) {
                                U u5 = U.a;
                                bVarK2 = ib.a.k(ib.a.E(u5), ib.a.E(u5));
                            } else if (kotlin.jvm.internal.t.a(dVarB2, O.b(cls5))) {
                                bVarK2 = ib.a.k(ib.a.E(U.a), ib.a.C(kotlin.jvm.internal.w.a));
                            } else if (kotlin.jvm.internal.t.a(dVarB2, O.b(cls4))) {
                                bVarK2 = ib.a.k(ib.a.E(U.a), ib.a.w(kotlin.jvm.internal.d.a));
                            } else if (kotlin.jvm.internal.t.a(dVarB2, O.b(cls3))) {
                                bVarK2 = ib.a.k(ib.a.E(U.a), ib.a.B(kotlin.jvm.internal.s.a));
                            } else if (kotlin.jvm.internal.t.a(dVarB2, O.b(cls2))) {
                                bVarK2 = ib.a.k(ib.a.E(U.a), ib.a.z(kotlin.jvm.internal.l.a));
                            } else if (kotlin.jvm.internal.t.a(dVarB2, O.b(cls))) {
                                bVarK2 = ib.a.k(ib.a.E(U.a), ib.a.A(kotlin.jvm.internal.m.a));
                            } else {
                                BrazeLogger.brazelog$default(brazeLogger, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) h.f14604a, 6, (Object) null);
                                mapH2 = M.h();
                            }
                            Object objA2 = mb.b.d.a(bVarK2, str3);
                            kotlin.jvm.internal.t.d(objA2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                            mapH2 = (Map) objA2;
                        } catch (Exception e7) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e7, false, (Ka.a) new com.braze.support.f(str3), 4, (Object) null);
                            mapH2 = M.h();
                        }
                    }
                    Map mapU2 = M.u(mapH2);
                    kotlin.jvm.internal.t.d(mapU2, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                    linkedHashMap2 = V.d(mapU2);
                }
            } catch (Exception e8) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) new com.braze.storage.l0(dataStoreKey2), 8, (Object) null);
                linkedHashMap2 = new LinkedHashMap();
            }
        }
        linkedHashMap2.put(trackingId, Boolean.TRUE);
        com.braze.storage.e eVar3 = this.f14632e;
        DataStoreKey dataStoreKey3 = DataStoreKey.BANNERS_IMPRESSION_MAP;
        if (dataStoreKey3.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.q0(dataStoreKey3), 12, (Object) null);
            return true;
        }
        try {
            DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.b0(W0.a, lb.i.a), linkedHashMap2);
            } catch (Exception e9) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.E, (Throwable) e9, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = "{}";
            }
            eVar3.writeData(dataStoreKey3, strB);
            return true;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) new com.braze.storage.r0(dataStoreKey3), 8, (Object) null);
            return true;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void j() throws NoWhenBranchMatchedException {
        ArrayList arrayList = new ArrayList();
        ReentrantLock reentrantLock = f14624k;
        reentrantLock.lock();
        try {
            List<d> listC1 = kotlin.collections.q.c1(f14625l);
            G g5 = G.a;
            reentrantLock.unlock();
            for (final d dVar : listC1) {
                try {
                    KeyEvent.Callback callback = (View) dVar.f14580b.get();
                    if (callback == null) {
                        arrayList.add(dVar);
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.e1
                            public final Object invoke() {
                                return com.braze.managers.j.a(dVar);
                            }
                        }, 7, (Object) null);
                    } else if (callback instanceof IBannerView) {
                        ((IBannerView) callback).initBanner(dVar.f14579a);
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.f1
                            public final Object invoke() {
                                return com.braze.managers.j.k();
                            }
                        }, 6, (Object) null);
                        arrayList.add(dVar);
                    }
                } catch (Exception e5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.g1
                        public final Object invoke() {
                            return com.braze.managers.j.b(dVar);
                        }
                    }, 4, (Object) null);
                    arrayList.add(dVar);
                }
            }
            ReentrantLock reentrantLock2 = f14624k;
            reentrantLock2.lock();
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    f14625l.remove((d) it.next());
                }
                G g6 = G.a;
            } finally {
                reentrantLock2.unlock();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void l() throws NoWhenBranchMatchedException {
        final long jNowInSeconds = DateTimeUtils.nowInSeconds();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.Y0
            public final Object invoke() {
                return com.braze.managers.j.a(jNowInSeconds);
            }
        }, 6, (Object) null);
        this.f14632e.writeData(DataStoreKey.LAST_REFRESH_IN_SECONDS, Long.valueOf(jNowInSeconds));
    }

    public static final String b() {
        return "Cached Banners placement IDs are empty. Not refreshing Banners on forced internal call.";
    }

    public static final String c(Banner banner) {
        return "Error converting Banner to JSON: " + banner;
    }

    public static final String d(String str) {
        return "Encountered unexpected exception while parsing stored banner: " + str;
    }

    public static final String g() {
        return "Received blank serialized Banner string from DataStore. Not parsing.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.j1
            public final Object invoke() {
                return com.braze.managers.j.i();
            }
        }, 6, (Object) null);
        this.f14632e.clearData(DataStoreKey.BANNERS_IMPRESSION_MAP);
        g.b();
    }

    public static final String c(List list) {
        return "Added " + list.size() + " new Banners to DataStore.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean b(final List list) throws NoWhenBranchMatchedException {
        String trackingId;
        Object next;
        kotlin.jvm.internal.t.f(list, "ids");
        if (this.f14634g.get() > 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.h1
                public final Object invoke() {
                    return com.braze.managers.j.a(this.f2946a);
                }
            }, 7, (Object) null);
            return false;
        }
        if (list.size() > this.f14630c.p()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.i1
                public final Object invoke() {
                    return com.braze.managers.j.a(this.f2950a, list);
                }
            }, 7, (Object) null);
        }
        this.f14634g.incrementAndGet();
        List<String> listW0 = kotlin.collections.q.W0(list, this.f14630c.p());
        kotlin.jvm.internal.t.f(listW0, "ids");
        ArrayList arrayList = new ArrayList();
        for (String str : listW0) {
            Iterator it = this.f14633f.iterator();
            do {
                trackingId = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.t.a(((Banner) next).getPlacementId(), str));
            Banner banner = (Banner) next;
            if (banner != null) {
                trackingId = banner.getTrackingId();
            }
            arrayList.add(new za.q(str, trackingId));
        }
        this.f14631d.a(arrayList);
        return true;
    }

    public static final void a(j jVar, com.braze.events.internal.q qVar) {
        kotlin.jvm.internal.t.f(qVar, "it");
        if (qVar.f14484a instanceof com.braze.requests.a) {
            jVar.f14634g.decrementAndGet();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(j jVar, com.braze.events.internal.c cVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(cVar, "it");
        jVar.l();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(j jVar, com.braze.events.internal.b bVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(bVar, "it");
        ((com.braze.events.d) jVar.f14629b).b(bVar, com.braze.events.internal.b.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(j jVar, final BrazeUserChangeEvent brazeUserChangeEvent) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(brazeUserChangeEvent, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) jVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.q1
            public final Object invoke() {
                return com.braze.managers.j.a(brazeUserChangeEvent);
            }
        }, 7, (Object) null);
        jVar.j();
        BrazeLogger.brazelog$default(brazeLogger, (Object) jVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.r1
            public final Object invoke() {
                return com.braze.managers.j.b(brazeUserChangeEvent);
            }
        }, 7, (Object) null);
    }

    public static final String b(Banner banner) {
        return "Not logging a Banner impression for Banner " + banner + ". The Banner already had an impression logged in the current session";
    }

    public static final String a(BrazeUserChangeEvent brazeUserChangeEvent) {
        return "Updating banners because of user change to " + brazeUserChangeEvent.getCurrentUserId() + ".";
    }

    public static final String b(d dVar) {
        return "Error checking banner visibility for " + dVar.a() + ".Removing banner from visibility monitoring.";
    }

    public final void a() {
        ReentrantLock reentrantLock = f14626m;
        reentrantLock.lock();
        try {
            List listE1 = kotlin.collections.q.e1(f14627n);
            reentrantLock.unlock();
            if (listE1.isEmpty()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.Z0
                    public final Object invoke() {
                        return com.braze.managers.j.b();
                    }
                }, 7, (Object) null);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.a1
                    public final Object invoke() {
                        return com.braze.managers.j.c();
                    }
                }, 7, (Object) null);
                b(listE1);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String a(j jVar) {
        return "Not refreshing Banners since another " + jVar.f14634g.get() + " request is currently in-flight.";
    }

    public static final String a(j jVar, List list) {
        return "The number of Banner placements requested exceeds the maximum allowed by the server. The server allows a maximum of " + jVar.f14630c.p() + " placements, but " + list.size() + " were requested. Truncating request to fit.\nPlacements that will be requested: " + kotlin.collections.q.W0(list, jVar.f14630c.p()) + "\nTruncated placements not requested: " + list.subList(jVar.f14630c.p(), list.size());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final BannersUpdatedEvent a(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        String strB;
        String string;
        kotlin.jvm.internal.t.f(jSONObject, "bannerData");
        Banner.Companion.getClass();
        kotlin.jvm.internal.t.f(jSONObject, "bannersJson");
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        kotlin.jvm.internal.t.e(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            Banner bannerA = Banner.Companion.a(jSONObject.optJSONObject(itKeys.next()));
            if (bannerA != null) {
                arrayList.add(bannerA);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Banner) obj).getIsTestSend()) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        za.q qVar = new za.q(arrayList2, arrayList3);
        List<Banner> list = (List) qVar.a();
        List list2 = (List) qVar.b();
        for (Banner banner : list) {
            f14622i.put(banner.getPlacementId(), banner);
        }
        this.f14633f = list2;
        ArrayList<Banner> arrayList4 = new ArrayList();
        for (Object obj2 : list2) {
            if (!((Banner) obj2).isExpired()) {
                arrayList4.add(obj2);
            }
        }
        final ArrayList arrayList5 = new ArrayList();
        for (final Banner banner2 : arrayList4) {
            try {
                string = banner2.getKey().toString();
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.b1
                    public final Object invoke() {
                        return com.braze.managers.j.c(banner2);
                    }
                }, 4, (Object) null);
                string = null;
            }
            if (string != null) {
                arrayList5.add(string);
            }
        }
        com.braze.storage.e eVar = this.f14632e;
        DataStoreKey dataStoreKey = DataStoreKey.BANNERS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.o0(dataStoreKey), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    mb.b.a aVar = mb.b.d;
                    aVar.d();
                    strB = aVar.b(new lb.f(W0.a), arrayList5);
                } catch (Exception e6) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                    strB = arrayList5 instanceof Map ? "{}" : "[]";
                }
                eVar.writeData(dataStoreKey, strB);
            } catch (Exception e7) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e7, false, (Ka.a) new com.braze.storage.p0(dataStoreKey), 8, (Object) null);
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.c1
            public final Object invoke() {
                return com.braze.managers.j.c(arrayList5);
            }
        }, 7, (Object) null);
        j();
        List list3 = this.f14633f;
        ArrayList arrayList6 = new ArrayList(kotlin.collections.q.v(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList6.add(((Banner) it.next()).deepcopy$android_sdk_base_release());
        }
        return new BannersUpdatedEvent(arrayList6);
    }

    public static final String f() {
        return "Did not find stored Banners in DataStore.";
    }

    public static final String a(long j5) {
        return "Updating last Banners refresh time: " + j5;
    }

    public static final String a(List list) {
        return "Loaded " + list.size() + " banners from DataStore.";
    }

    public static final String a(d dVar) {
        return "Banner " + dVar.a() + " removed because view is null";
    }
}
