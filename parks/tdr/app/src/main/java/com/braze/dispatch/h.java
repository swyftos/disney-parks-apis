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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f14351d = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f14352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f14353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f14354c;

    public h(j1 j1Var) {
        t.f(j1Var, "udm");
        this.f14352a = j1Var;
        this.f14353b = new ConcurrentHashMap();
        this.f14354c = new ConcurrentHashMap();
        j1Var.f14655n.c(c.class, new IEventSubscriber() { // from class: G2.r
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.dispatch.h.a(this.f1113a, (com.braze.events.internal.dispatchmanager.c) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(h hVar, c cVar) throws NoWhenBranchMatchedException {
        t.f(cVar, "<destruct>");
        com.braze.events.internal.dispatchmanager.b bVar = cVar.f14458a;
        List<k> list = cVar.f14459b;
        q qVar = cVar.f14460c;
        int iOrdinal = bVar.ordinal();
        if (iOrdinal == 0) {
            hVar.getClass();
            t.f(list, "events");
            for (k kVar : list) {
                hVar.f14354c.putIfAbsent(((com.braze.models.outgoing.event.b) kVar).f14803d, kVar);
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
            t.f(list, "events");
            for (k kVar2 : list) {
                hVar.f14353b.putIfAbsent(((com.braze.models.outgoing.event.b) kVar2).f14803d, kVar2);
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
                Collection collectionValues = this.f14353b.values();
                t.e(collectionValues, "<get-values>(...)");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = collectionValues.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        hVar = this;
                        break;
                    }
                    Object next = it.next();
                    t.e(next, "next(...)");
                    final k kVar = (k) next;
                    linkedHashSet.add(kVar);
                    collectionValues.remove(kVar);
                    BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                    hVar = this;
                    BrazeLogger.brazelog$default(brazeLogger, (Object) hVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: G2.v
                        public final Object invoke() {
                            return com.braze.dispatch.h.a(kVar);
                        }
                    }, 7, (Object) null);
                    if (linkedHashSet.size() >= 32) {
                        BrazeLogger.brazelog$default(brazeLogger, (Object) hVar, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: G2.w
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
        return this.f14352a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.requests.g gVar) throws Throwable {
        Iterable arrayList;
        List listK;
        String key;
        t.f(gVar, "dataSyncRequest");
        j1 j1Var = this.f14352a;
        gVar.f15030p = ((x) j1Var.f14646e).f14753c;
        gVar.f15026l = j1Var.f14643b.getSdkFlavor();
        gVar.f15031q = ((x) this.f14352a.f14646e).c();
        j1 j1Var2 = this.f14352a;
        n0 n0Var = j1Var2.f14646e;
        v0 v0Var = j1Var2.f14654m;
        if (v0Var == null) {
            t.w("deviceCache");
            v0Var = null;
        }
        x xVar = (x) n0Var;
        xVar.getClass();
        t.f(v0Var, "deviceCache");
        v0Var.f15320e = xVar.b();
        com.braze.models.outgoing.h hVar = (com.braze.models.outgoing.h) v0Var.a();
        gVar.f14952i = hVar;
        if (hVar != null && hVar.f14822l) {
            if (this.f14352a.f14643b.getShouldOptInWhenPushAuthorized()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: G2.t
                    public final Object invoke() {
                        return com.braze.dispatch.h.c();
                    }
                }, 6, (Object) null);
                n3 n3VarD = this.f14352a.d();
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
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: G2.u
                    public final Object invoke() {
                        return com.braze.dispatch.h.b();
                    }
                }, 6, (Object) null);
            }
        }
        if (hVar != null && hVar.getKey().has(DeviceKey.NOTIFICATIONS_ENABLED.getKey())) {
            this.f14352a.d().j();
        }
        gVar.f15027m = (l) this.f14352a.d().a();
        com.braze.models.b bVarE = e();
        gVar.f15028n = bVarE;
        LinkedHashSet linkedHashSet = bVarE.f14763a;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (((com.braze.models.outgoing.event.b) ((k) it.next())).f14800a == d.SESSION_START) {
                j1 j1Var3 = this.f14352a;
                w2 w2Var = j1Var3.f14665x;
                EnumSet<BrazeSdkMetadata> sdkMetadata = j1Var3.f14643b.getSdkMetadata();
                w2Var.getClass();
                t.f(sdkMetadata, "newSdkMetadata");
                y2 y2Var = w2Var.f15332a;
                DataStoreKey dataStoreKey = DataStoreKey.SDK_METADATA;
                if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new h0(dataStoreKey), 12, (Object) null);
                    arrayList = new ArrayList();
                } else {
                    try {
                        Object data = y2Var.readData(dataStoreKey, "");
                        t.d(data, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) data;
                        if (s.i0(str)) {
                            arrayList = new ArrayList();
                        } else {
                            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                            if (s.i0(str) || t.a(s.d1(str).toString(), "null")) {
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
                gVar.f15029o = t.a(com.braze.support.k.a(sdkMetadata), kotlin.collections.q.g1(arrayList)) ? null : sdkMetadata;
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(q qVar) throws NoWhenBranchMatchedException {
        if (qVar == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f14354c;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: G2.s
            public final Object invoke() {
                return com.braze.dispatch.h.d();
            }
        }, 7, (Object) null);
        Collection collectionValues = concurrentHashMap.values();
        t.e(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((com.braze.models.outgoing.event.b) ((k) it.next())).a(qVar);
        }
        this.f14353b.putAll(concurrentHashMap);
        Set setKeySet = concurrentHashMap.keySet();
        t.e(setKeySet, "<get-keys>(...)");
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            this.f14354c.remove((String) it2.next());
        }
    }

    public final o a(o oVar) {
        t.f(oVar, "brazeRequest");
        g gVar = f14351d;
        j1 j1Var = this.f14352a;
        gVar.a(j1Var.f14643b, j1Var.f14663v, oVar, ((y) j1Var.f14644c).a());
        if (oVar instanceof com.braze.requests.g) {
            a((com.braze.requests.g) oVar);
            return oVar;
        }
        if (oVar instanceof r) {
            ((r) oVar).f14952i = ((x) this.f14352a.f14646e).b();
            return oVar;
        }
        if (oVar instanceof com.braze.requests.f) {
            p pVar = this.f14352a.f14638D;
            com.braze.requests.f fVar = (com.braze.requests.f) oVar;
            fVar.f14971k = pVar.f15255d;
            fVar.f14972l = pVar.f15256e;
        }
        return oVar;
    }
}
