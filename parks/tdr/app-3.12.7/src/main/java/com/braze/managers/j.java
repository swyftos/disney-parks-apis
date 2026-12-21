package com.braze.managers;

import Xa.InterfaceC2085y0;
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
import org.json.JSONObject;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.M;
import p144kotlin.jvm.internal.C4433d;
import p144kotlin.jvm.internal.C4441l;
import p144kotlin.jvm.internal.C4442m;
import p144kotlin.jvm.internal.C4447s;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.C4451w;
import p144kotlin.jvm.internal.O;
import p144kotlin.jvm.internal.U;
import p144kotlin.jvm.internal.V;
import p157lb.C4458b0;
import p157lb.C4465f;
import p157lb.C4471i;
import p157lb.W0;
import p170mb.AbstractC4557b;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static InterfaceC2085y0 f24101j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.events.e f24107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b3 f24108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f24109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.braze.storage.e f24110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f24111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicInteger f24112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g f24099h = new g();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final LinkedHashMap f24100i = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ReentrantLock f24102k = new ReentrantLock();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ArrayList f24103l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ReentrantLock f24104m = new ReentrantLock();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ArrayList f24105n = new ArrayList();

    public j(Context context, String apiKey, String str, com.braze.events.e internalEventPublisher, com.braze.events.e externalEventPublisher, b3 serverConfigStorageProvider, r brazeManager) {
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        C4448t.f(internalEventPublisher, "internalEventPublisher");
        C4448t.f(externalEventPublisher, "externalEventPublisher");
        C4448t.f(serverConfigStorageProvider, "serverConfigStorageProvider");
        C4448t.f(brazeManager, "brazeManager");
        this.f24106a = str;
        this.f24107b = externalEventPublisher;
        this.f24108c = serverConfigStorageProvider;
        this.f24109d = brazeManager;
        this.f24110e = new com.braze.storage.e(context, str, apiKey);
        this.f24111f = C4423q.k();
        this.f24112g = new AtomicInteger(0);
        e();
        com.braze.events.d dVar = (com.braze.events.d) internalEventPublisher;
        dVar.c(com.braze.events.internal.q.class, new IEventSubscriber() { // from class: L2.l1
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.j.a(this.f5285a, (com.braze.events.internal.q) obj);
            }
        });
        dVar.c(com.braze.events.internal.c.class, new IEventSubscriber() { // from class: L2.m1
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.j.a(this.f5291a, (com.braze.events.internal.c) obj);
            }
        });
        dVar.c(com.braze.events.internal.b.class, new IEventSubscriber() { // from class: L2.n1
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.j.a(this.f5296a, (com.braze.events.internal.b) obj);
            }
        });
        dVar.d(BrazeUserChangeEvent.class, new IEventSubscriber() { // from class: L2.o1
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.j.a(this.f5300a, (BrazeUserChangeEvent) obj);
            }
        });
        dVar.c(com.braze.events.internal.d.class, new IEventSubscriber() { // from class: L2.p1
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws InterruptedException {
                com.braze.managers.j.a(this.f5304a, (com.braze.events.internal.d) obj);
            }
        });
    }

    public static final void a(j jVar, com.braze.events.internal.d it) throws InterruptedException {
        C4448t.f(it, "it");
        if (!it.f23927a.f24362G || it.f23928b.f24362G) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) jVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.X0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.j.d();
            }
        }, 7, (Object) null);
        jVar.getClass();
        jVar.f24111f = C4423q.k();
        jVar.f24110e.clearData(DataStoreKey.BANNERS);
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

    public final void e() {
        List<String> arrayList;
        List listK;
        com.braze.storage.e eVar = this.f24110e;
        DataStoreKey dataStoreKey = DataStoreKey.BANNERS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.h0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object data = eVar.readData(dataStoreKey, "");
                C4448t.d(data, "null cannot be cast to non-null type kotlin.String");
                String str = (String) data;
                if (Ua.s.i0(str)) {
                    arrayList = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str) || C4448t.a(Ua.s.d1(str).toString(), "null")) {
                        listK = C4423q.k();
                    } else {
                        try {
                            AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                            companion.getSerializersModule();
                            listK = (List) companion.a(new C4465f(W0.f47548a), str);
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) new com.braze.support.e(str), 4, (Object) null);
                            listK = C4423q.k();
                        }
                    }
                    arrayList = C4423q.e1(listK);
                }
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) new i0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        if (arrayList.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.T0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.j.f();
                }
            }, 7, (Object) null);
            this.f24111f = C4423q.k();
            return;
        }
        final ArrayList arrayList2 = new ArrayList();
        for (final String str2 : arrayList) {
            try {
                if (Ua.s.i0(str2)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.U0
                        @Override // Ka.a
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
            } catch (Exception e12) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e12, false, new Ka.a() { // from class: L2.V0
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.j.d(str2);
                    }
                }, 4, (Object) null);
            }
        }
        this.f24111f = arrayList2;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.W0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.j.a(arrayList2);
            }
        }, 7, (Object) null);
    }

    public final boolean f(final String id) {
        Map linkedHashMap;
        Map mapH;
        p104hb.b bVarK;
        Map linkedHashMap2;
        Map mapH2;
        p104hb.b bVarK2;
        String strB;
        Object next;
        C4448t.f(id, "id");
        Banner banner = (Banner) f24100i.get(id);
        if (banner == null) {
            Iterator it = this.f24111f.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C4448t.a(id, ((Banner) next).getPlacementId()));
            banner = (Banner) next;
        }
        final Banner banner2 = banner;
        if (banner2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.S0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.j.g(id);
                }
            }, 6, (Object) null);
            return false;
        }
        String id2 = banner2.getTrackingId();
        C4448t.f(id2, "id");
        com.braze.storage.e eVar = this.f24110e;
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
                C4448t.d(data, "null cannot be cast to non-null type kotlin.String");
                String str = (String) data;
                if (Ua.s.i0(str)) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str) || C4448t.a(Ua.s.d1(str).toString(), "null")) {
                        mapH = M.h();
                    } else {
                        try {
                            Qa.d dVarB = O.b(Boolean.class);
                            if (C4448t.a(dVarB, O.b(String.class))) {
                                U u10 = U.f47262a;
                                bVarK = p117ib.a.k(p117ib.a.E(u10), p117ib.a.E(u10));
                            } else if (C4448t.a(dVarB, O.b(cls5))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.C(C4451w.f47294a));
                            } else if (C4448t.a(dVarB, O.b(cls4))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.w(C4433d.f47279a));
                            } else if (C4448t.a(dVarB, O.b(cls3))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.B(C4447s.f47293a));
                            } else if (C4448t.a(dVarB, O.b(cls2))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.z(C4441l.f47291a));
                            } else if (C4448t.a(dVarB, O.b(cls))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.A(C4442m.f47292a));
                            } else {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) i.f24096a, 6, (Object) null);
                                mapH = M.h();
                            }
                            Object objA = AbstractC4557b.INSTANCE.a(bVarK, str);
                            C4448t.d(objA, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                            mapH = (Map) objA;
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) new com.braze.support.f(str), 4, (Object) null);
                            mapH = M.h();
                        }
                    }
                    Map mapU = M.u(mapH);
                    C4448t.d(mapU, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                    linkedHashMap = V.d(mapU);
                }
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) new com.braze.storage.l0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        if (C4448t.a(linkedHashMap.get(id2), Boolean.TRUE)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.k1
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.j.b(banner2);
                }
            }, 6, (Object) null);
            return true;
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.d1
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.j.h(id);
            }
        }, 7, (Object) null);
        com.braze.models.k kVarA = com.braze.models.outgoing.event.b.f24276g.a(banner2.getTrackingId());
        if (kVarA != null) {
            this.f24109d.a(kVarA);
        }
        C4448t.f(id2, "id");
        com.braze.storage.e eVar2 = this.f24110e;
        DataStoreKey dataStoreKey2 = DataStoreKey.BANNERS_IMPRESSION_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.k0(dataStoreKey2), 12, (Object) null);
            linkedHashMap2 = new LinkedHashMap();
        } else {
            try {
                Object data2 = eVar2.readData(dataStoreKey2, "");
                C4448t.d(data2, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) data2;
                if (Ua.s.i0(str2)) {
                    linkedHashMap2 = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str2) || C4448t.a(Ua.s.d1(str2).toString(), "null")) {
                        mapH2 = M.h();
                    } else {
                        try {
                            Qa.d dVarB2 = O.b(Boolean.class);
                            if (C4448t.a(dVarB2, O.b(String.class))) {
                                U u11 = U.f47262a;
                                bVarK2 = p117ib.a.k(p117ib.a.E(u11), p117ib.a.E(u11));
                            } else if (C4448t.a(dVarB2, O.b(cls5))) {
                                bVarK2 = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.C(C4451w.f47294a));
                            } else if (C4448t.a(dVarB2, O.b(cls4))) {
                                bVarK2 = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.w(C4433d.f47279a));
                            } else if (C4448t.a(dVarB2, O.b(cls3))) {
                                bVarK2 = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.B(C4447s.f47293a));
                            } else if (C4448t.a(dVarB2, O.b(cls2))) {
                                bVarK2 = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.z(C4441l.f47291a));
                            } else if (C4448t.a(dVarB2, O.b(cls))) {
                                bVarK2 = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.A(C4442m.f47292a));
                            } else {
                                BrazeLogger.brazelog$default(brazeLogger, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) h.f24082a, 6, (Object) null);
                                mapH2 = M.h();
                            }
                            Object objA2 = AbstractC4557b.INSTANCE.a(bVarK2, str2);
                            C4448t.d(objA2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                            mapH2 = (Map) objA2;
                        } catch (Exception e12) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e12, false, (Ka.a) new com.braze.support.f(str2), 4, (Object) null);
                            mapH2 = M.h();
                        }
                    }
                    Map mapU2 = M.u(mapH2);
                    C4448t.d(mapU2, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                    linkedHashMap2 = V.d(mapU2);
                }
            } catch (Exception e13) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e13, false, (Ka.a) new com.braze.storage.l0(dataStoreKey2), 8, (Object) null);
                linkedHashMap2 = new LinkedHashMap();
            }
        }
        linkedHashMap2.put(id2, Boolean.TRUE);
        com.braze.storage.e eVar3 = this.f24110e;
        DataStoreKey dataStoreKey3 = DataStoreKey.BANNERS_IMPRESSION_MAP;
        if (dataStoreKey3.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.q0(dataStoreKey3), 12, (Object) null);
            return true;
        }
        try {
            DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
            try {
                AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                companion.getSerializersModule();
                strB = companion.b(new C4458b0(W0.f47548a, C4471i.f47588a), linkedHashMap2);
            } catch (Exception e14) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.E, (Throwable) e14, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                strB = "{}";
            }
            eVar3.writeData(dataStoreKey3, strB);
            return true;
        } catch (Exception e15) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e15, false, (Ka.a) new com.braze.storage.r0(dataStoreKey3), 8, (Object) null);
            return true;
        }
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ReentrantLock reentrantLock = f24102k;
        reentrantLock.lock();
        try {
            List<d> listC1 = C4423q.c1(f24103l);
            G g10 = G.f62060a;
            reentrantLock.unlock();
            for (final d dVar : listC1) {
                try {
                    KeyEvent.Callback callback = (View) dVar.f24058b.get();
                    if (callback == null) {
                        arrayList.add(dVar);
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.e1
                            @Override // Ka.a
                            public final Object invoke() {
                                return com.braze.managers.j.a(dVar);
                            }
                        }, 7, (Object) null);
                    } else if (callback instanceof IBannerView) {
                        ((IBannerView) callback).initBanner(dVar.f24057a);
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.f1
                            @Override // Ka.a
                            public final Object invoke() {
                                return com.braze.managers.j.k();
                            }
                        }, 6, (Object) null);
                        arrayList.add(dVar);
                    }
                } catch (Exception e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: L2.g1
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.j.b(dVar);
                        }
                    }, 4, (Object) null);
                    arrayList.add(dVar);
                }
            }
            ReentrantLock reentrantLock2 = f24102k;
            reentrantLock2.lock();
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    f24103l.remove((d) it.next());
                }
                G g11 = G.f62060a;
            } finally {
                reentrantLock2.unlock();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void l() {
        final long jNowInSeconds = DateTimeUtils.nowInSeconds();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: L2.Y0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.j.a(jNowInSeconds);
            }
        }, 6, (Object) null);
        this.f24110e.writeData(DataStoreKey.LAST_REFRESH_IN_SECONDS, Long.valueOf(jNowInSeconds));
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

    public final void h() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.j1
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.j.i();
            }
        }, 6, (Object) null);
        this.f24110e.clearData(DataStoreKey.BANNERS_IMPRESSION_MAP);
        g.b();
    }

    public static final String c(List list) {
        return "Added " + list.size() + " new Banners to DataStore.";
    }

    public final boolean b(final List ids) {
        String trackingId;
        Object next;
        C4448t.f(ids, "ids");
        if (this.f24112g.get() > 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.h1
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.j.a(this.f5269a);
                }
            }, 7, (Object) null);
            return false;
        }
        if (ids.size() > this.f24108c.p()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.i1
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.j.a(this.f5273a, ids);
                }
            }, 7, (Object) null);
        }
        this.f24112g.incrementAndGet();
        List<String> ids2 = C4423q.W0(ids, this.f24108c.p());
        C4448t.f(ids2, "ids");
        ArrayList arrayList = new ArrayList();
        for (String str : ids2) {
            Iterator it = this.f24111f.iterator();
            do {
                trackingId = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C4448t.a(((Banner) next).getPlacementId(), str));
            Banner banner = (Banner) next;
            if (banner != null) {
                trackingId = banner.getTrackingId();
            }
            arrayList.add(new p337za.q(str, trackingId));
        }
        this.f24109d.a(arrayList);
        return true;
    }

    public static final void a(j jVar, com.braze.events.internal.q it) {
        C4448t.f(it, "it");
        if (it.f23962a instanceof com.braze.requests.a) {
            jVar.f24112g.decrementAndGet();
        }
    }

    public static final void a(j jVar, com.braze.events.internal.c it) {
        C4448t.f(it, "it");
        jVar.l();
    }

    public static final void a(j jVar, com.braze.events.internal.b it) {
        C4448t.f(it, "it");
        ((com.braze.events.d) jVar.f24107b).b(it, com.braze.events.internal.b.class);
    }

    public static final void a(j jVar, final BrazeUserChangeEvent it) {
        C4448t.f(it, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) jVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.q1
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.j.a(it);
            }
        }, 7, (Object) null);
        jVar.j();
        BrazeLogger.brazelog$default(brazeLogger, (Object) jVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.r1
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.j.b(it);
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
        ReentrantLock reentrantLock = f24104m;
        reentrantLock.lock();
        try {
            List listE1 = C4423q.e1(f24105n);
            reentrantLock.unlock();
            if (listE1.isEmpty()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.Z0
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.j.b();
                    }
                }, 7, (Object) null);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.a1
                    @Override // Ka.a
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
        return "Not refreshing Banners since another " + jVar.f24112g.get() + " request is currently in-flight.";
    }

    public static final String a(j jVar, List list) {
        return "The number of Banner placements requested exceeds the maximum allowed by the server. The server allows a maximum of " + jVar.f24108c.p() + " placements, but " + list.size() + " were requested. Truncating request to fit.\nPlacements that will be requested: " + C4423q.W0(list, jVar.f24108c.p()) + "\nTruncated placements not requested: " + list.subList(jVar.f24108c.p(), list.size());
    }

    public final BannersUpdatedEvent a(JSONObject bannersJson) {
        String strB;
        String string;
        C4448t.f(bannersJson, "bannerData");
        Banner.Companion.getClass();
        C4448t.f(bannersJson, "bannersJson");
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = bannersJson.keys();
        C4448t.e(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            Banner bannerA = Banner.Companion.a(bannersJson.optJSONObject(itKeys.next()));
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
        p337za.q qVar = new p337za.q(arrayList2, arrayList3);
        List<Banner> list = (List) qVar.a();
        List list2 = (List) qVar.b();
        for (Banner banner : list) {
            f24100i.put(banner.getPlacementId(), banner);
        }
        this.f24111f = list2;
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
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: L2.b1
                    @Override // Ka.a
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
        com.braze.storage.e eVar = this.f24110e;
        DataStoreKey dataStoreKey = DataStoreKey.BANNERS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.o0(dataStoreKey), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                    companion.getSerializersModule();
                    strB = companion.b(new C4465f(W0.f47548a), arrayList5);
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                    strB = arrayList5 instanceof Map ? "{}" : "[]";
                }
                eVar.writeData(dataStoreKey, strB);
            } catch (Exception e12) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e12, false, (Ka.a) new com.braze.storage.p0(dataStoreKey), 8, (Object) null);
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.c1
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.j.c(arrayList5);
            }
        }, 7, (Object) null);
        j();
        List list3 = this.f24111f;
        ArrayList arrayList6 = new ArrayList(C4423q.v(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList6.add(((Banner) it.next()).deepcopy$android_sdk_base_release());
        }
        return new BannersUpdatedEvent(arrayList6);
    }

    public static final String f() {
        return "Did not find stored Banners in DataStore.";
    }

    public static final String a(long j10) {
        return "Updating last Banners refresh time: " + j10;
    }

    public static final String a(List list) {
        return "Loaded " + list.size() + " banners from DataStore.";
    }

    public static final String a(d dVar) {
        return "Banner " + dVar.a() + " removed because view is null";
    }
}
