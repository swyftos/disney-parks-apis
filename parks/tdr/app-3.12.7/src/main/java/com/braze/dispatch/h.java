package com.braze.dispatch;

import Ua.s;
import com.braze.enums.BrazeSdkMetadata;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.enums.DeviceKey;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.enums.d;
import com.braze.events.IEventSubscriber;
import com.braze.events.internal.dispatchmanager.c;
import com.braze.managers.j1;
import com.braze.managers.n0;
import com.braze.managers.r0;
import com.braze.managers.x;
import com.braze.managers.y;
import com.braze.models.k;
import com.braze.models.outgoing.l;
import com.braze.models.q;
import com.braze.requests.o;
import com.braze.requests.r;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.h0;
import com.braze.storage.i0;
import com.braze.storage.n3;
import com.braze.storage.p;
import com.braze.storage.v0;
import com.braze.storage.w2;
import com.braze.storage.y2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p157lb.C4465f;
import p157lb.W0;
import p170mb.AbstractC4557b;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f23829d = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f23830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f23831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f23832c;

    public h(j1 udm) {
        C4448t.f(udm, "udm");
        this.f23830a = udm;
        this.f23831b = new ConcurrentHashMap();
        this.f23832c = new ConcurrentHashMap();
        udm.f24133n.c(c.class, new IEventSubscriber() { // from class: F2.r
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.dispatch.h.a(this.f1993a, (com.braze.events.internal.dispatchmanager.c) obj);
            }
        });
    }

    public static final void a(h hVar, c cVar) {
        C4448t.f(cVar, "<destruct>");
        com.braze.events.internal.dispatchmanager.b bVar = cVar.f23936a;
        List<k> events = cVar.f23937b;
        q qVar = cVar.f23938c;
        int iOrdinal = bVar.ordinal();
        if (iOrdinal == 0) {
            hVar.getClass();
            C4448t.f(events, "events");
            for (k kVar : events) {
                hVar.f23832c.putIfAbsent(((com.braze.models.outgoing.event.b) kVar).f24281d, kVar);
            }
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                return;
            }
            hVar.a(qVar);
        } else {
            hVar.getClass();
            C4448t.f(events, "events");
            for (k kVar2 : events) {
                hVar.f23831b.putIfAbsent(((com.braze.models.outgoing.event.b) kVar2).f24281d, kVar2);
            }
        }
    }

    public static final String b() {
        return "Push permissions were granted, but blocking automatic opt-in";
    }

    public static final String c() {
        return "Push permissions were granted, setting user push notifications to opt-in";
    }

    public static final String d() {
        return "Flushing pending events to dispatcher map";
    }

    public final synchronized com.braze.models.b e() throws Throwable {
        h hVar;
        try {
            try {
                Collection collectionValues = this.f23831b.values();
                C4448t.e(collectionValues, "<get-values>(...)");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = collectionValues.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        hVar = this;
                        break;
                    }
                    Object next = it.next();
                    C4448t.e(next, "next(...)");
                    final k kVar = (k) next;
                    linkedHashSet.add(kVar);
                    collectionValues.remove(kVar);
                    BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                    hVar = this;
                    BrazeLogger.brazelog$default(brazeLogger, (Object) hVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: F2.v
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.dispatch.h.a(kVar);
                        }
                    }, 7, (Object) null);
                    if (linkedHashSet.size() >= 32) {
                        BrazeLogger.brazelog$default(brazeLogger, (Object) hVar, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: F2.w
                            @Override // Ka.a
                            public final Object invoke() {
                                return com.braze.dispatch.h.a();
                            }
                        }, 6, (Object) null);
                        break;
                    }
                    this = hVar;
                }
                com.braze.models.b bVar = new com.braze.models.b(linkedHashSet);
                return bVar;
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            h hVar2 = this;
            Throwable th4 = th;
            throw th4;
        }
    }

    public final r0 f() {
        return this.f23830a;
    }

    public final void a(com.braze.requests.g dataSyncRequest) throws Throwable {
        Iterable arrayList;
        List listK;
        String key;
        C4448t.f(dataSyncRequest, "dataSyncRequest");
        j1 j1Var = this.f23830a;
        dataSyncRequest.f24508p = ((x) j1Var.f24124e).f24231c;
        dataSyncRequest.f24504l = j1Var.f24121b.getSdkFlavor();
        dataSyncRequest.f24509q = ((x) this.f23830a.f24124e).c();
        j1 j1Var2 = this.f23830a;
        n0 n0Var = j1Var2.f24124e;
        v0 deviceCache = j1Var2.f24132m;
        if (deviceCache == null) {
            C4448t.w("deviceCache");
            deviceCache = null;
        }
        x xVar = (x) n0Var;
        xVar.getClass();
        C4448t.f(deviceCache, "deviceCache");
        deviceCache.f24798e = xVar.b();
        com.braze.models.outgoing.h hVar = (com.braze.models.outgoing.h) deviceCache.a();
        dataSyncRequest.f24430i = hVar;
        if (hVar != null && hVar.f24300l) {
            if (this.f23830a.f24121b.getShouldOptInWhenPushAuthorized()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: F2.t
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.dispatch.h.c();
                    }
                }, 6, (Object) null);
                n3 n3VarD = this.f23830a.d();
                NotificationSubscriptionType notificationSubscriptionType = NotificationSubscriptionType.OPTED_IN;
                synchronized (n3VarD) {
                    if (notificationSubscriptionType != null) {
                        try {
                            key = notificationSubscriptionType.getKey();
                        } catch (Throwable th) {
                            throw th;
                        }
                    } else {
                        key = null;
                    }
                    n3VarD.c("push_subscribe", key);
                }
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: F2.u
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.dispatch.h.b();
                    }
                }, 6, (Object) null);
            }
        }
        if (hVar != null && hVar.getKey().has(DeviceKey.NOTIFICATIONS_ENABLED.getKey())) {
            this.f23830a.d().j();
        }
        dataSyncRequest.f24505m = (l) this.f23830a.d().a();
        com.braze.models.b bVarE = e();
        dataSyncRequest.f24506n = bVarE;
        LinkedHashSet linkedHashSet = bVarE.f24241a;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (((com.braze.models.outgoing.event.b) ((k) it.next())).f24278a == d.SESSION_START) {
                j1 j1Var3 = this.f23830a;
                w2 w2Var = j1Var3.f24143x;
                EnumSet<BrazeSdkMetadata> newSdkMetadata = j1Var3.f24121b.getSdkMetadata();
                w2Var.getClass();
                C4448t.f(newSdkMetadata, "newSdkMetadata");
                y2 y2Var = w2Var.f24810a;
                DataStoreKey dataStoreKey = DataStoreKey.SDK_METADATA;
                if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new h0(dataStoreKey), 12, (Object) null);
                    arrayList = new ArrayList();
                } else {
                    try {
                        Object data = y2Var.readData(dataStoreKey, "");
                        C4448t.d(data, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) data;
                        if (s.i0(str)) {
                            arrayList = new ArrayList();
                        } else {
                            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                            if (s.i0(str) || C4448t.a(s.d1(str).toString(), "null")) {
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
                dataSyncRequest.f24507o = C4448t.a(com.braze.support.k.a(newSdkMetadata), C4423q.g1(arrayList)) ? null : newSdkMetadata;
                return;
            }
        }
    }

    public static final String a(k kVar) {
        com.braze.models.outgoing.event.b bVar = (com.braze.models.outgoing.event.b) kVar;
        return "Event dispatched: " + bVar.getKey() + " with uid: " + bVar.e();
    }

    public static final String a() {
        return "Max number of events per dispatch reached: 32 . No more events will be included in this dispatch";
    }

    public final void a(q qVar) {
        if (qVar == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f23832c;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: F2.s
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.dispatch.h.d();
            }
        }, 7, (Object) null);
        Collection collectionValues = concurrentHashMap.values();
        C4448t.e(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((com.braze.models.outgoing.event.b) ((k) it.next())).a(qVar);
        }
        this.f23831b.putAll(concurrentHashMap);
        Set setKeySet = concurrentHashMap.keySet();
        C4448t.e(setKeySet, "<get-keys>(...)");
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            this.f23832c.remove((String) it2.next());
        }
    }

    public final o a(o brazeRequest) throws Throwable {
        C4448t.f(brazeRequest, "brazeRequest");
        g gVar = f23829d;
        j1 j1Var = this.f23830a;
        gVar.a(j1Var.f24121b, j1Var.f24141v, brazeRequest, ((y) j1Var.f24122c).a());
        if (brazeRequest instanceof com.braze.requests.g) {
            a((com.braze.requests.g) brazeRequest);
            return brazeRequest;
        }
        if (brazeRequest instanceof r) {
            ((r) brazeRequest).f24430i = ((x) this.f23830a.f24124e).b();
            return brazeRequest;
        }
        if (brazeRequest instanceof com.braze.requests.f) {
            p pVar = this.f23830a.f24116D;
            com.braze.requests.f fVar = (com.braze.requests.f) brazeRequest;
            fVar.f24449k = pVar.f24733d;
            fVar.f24450l = pVar.f24734e;
        }
        return brazeRequest;
    }
}
