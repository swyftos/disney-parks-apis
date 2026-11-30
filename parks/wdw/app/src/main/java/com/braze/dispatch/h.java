package com.braze.dispatch;

import com.braze.enums.BrazeSdkMetadata;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.enums.DeviceKey;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.events.IEventSubscriber;
import com.braze.managers.e1;
import com.braze.managers.i0;
import com.braze.managers.m0;
import com.braze.managers.w;
import com.braze.managers.x;
import com.braze.models.k;
import com.braze.models.outgoing.l;
import com.braze.models.q;
import com.braze.requests.n;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.SdkMetadataDataStoreProvider;
import com.braze.storage.f0;
import com.braze.storage.g0;
import com.braze.storage.k1;
import com.braze.storage.s0;
import com.braze.storage.u1;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.j;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes13.dex */
public final class h {
    public static final g d = new g();
    public final e1 a;
    public final ConcurrentHashMap b;
    public final ConcurrentHashMap c;

    public h(e1 e1Var) {
        Intrinsics.checkNotNullParameter(e1Var, "udm");
        this.a = e1Var;
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        e1Var.m.c(com.braze.events.internal.dispatchmanager.c.class, new IEventSubscriber() { // from class: ff.u
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.dispatch.h.a(this.a, (com.braze.events.internal.dispatchmanager.c) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(h hVar, com.braze.events.internal.dispatchmanager.c cVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cVar, "<destruct>");
        com.braze.events.internal.dispatchmanager.b bVar = cVar.a;
        List<k> list = cVar.b;
        q qVar = cVar.c;
        int iOrdinal = bVar.ordinal();
        if (iOrdinal == 0) {
            hVar.getClass();
            Intrinsics.checkNotNullParameter(list, "events");
            for (k kVar : list) {
                hVar.c.putIfAbsent(((com.braze.models.outgoing.event.b) kVar).d, kVar);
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
            Intrinsics.checkNotNullParameter(list, "events");
            for (k kVar2 : list) {
                hVar.b.putIfAbsent(((com.braze.models.outgoing.event.b) kVar2).d, kVar2);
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
                Collection collectionValues = this.b.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = collectionValues.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        hVar = this;
                        break;
                    }
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    final k kVar = (k) next;
                    linkedHashSet.add(kVar);
                    collectionValues.remove(kVar);
                    BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                    hVar = this;
                    BrazeLogger.brazelog$default(brazeLogger, (Object) hVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.y
                        public final Object invoke() {
                            return com.braze.dispatch.h.a(kVar);
                        }
                    }, 7, (Object) null);
                    if (linkedHashSet.size() >= 32) {
                        BrazeLogger.brazelog$default(brazeLogger, (Object) hVar, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.z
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
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            h hVar2 = this;
            Throwable th5 = th;
            throw th5;
        }
    }

    public final m0 f() {
        return this.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.requests.f fVar) throws Throwable {
        Iterable arrayList;
        List listEmptyList;
        String key;
        Intrinsics.checkNotNullParameter(fVar, "dataSyncRequest");
        e1 e1Var = this.a;
        fVar.o = ((w) e1Var.e).c;
        fVar.k = e1Var.b.getSdkFlavor();
        fVar.p = ((w) this.a.e).c();
        e1 e1Var2 = this.a;
        i0 i0Var = e1Var2.e;
        s0 s0Var = e1Var2.l;
        if (s0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceCache");
            s0Var = null;
        }
        w wVar = (w) i0Var;
        wVar.getClass();
        Intrinsics.checkNotNullParameter(s0Var, "deviceCache");
        s0Var.e = wVar.b();
        com.braze.models.outgoing.h hVar = (com.braze.models.outgoing.h) s0Var.a();
        fVar.h = hVar;
        if (hVar != null && hVar.l) {
            if (this.a.b.getShouldOptInWhenPushAuthorized()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ff.w
                    public final Object invoke() {
                        return com.braze.dispatch.h.c();
                    }
                }, 6, (Object) null);
                u1 u1VarD = this.a.d();
                NotificationSubscriptionType notificationSubscriptionType = NotificationSubscriptionType.OPTED_IN;
                synchronized (u1VarD) {
                    if (notificationSubscriptionType != null) {
                        try {
                            key = notificationSubscriptionType.getKey();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } else {
                        key = null;
                    }
                    u1VarD.c("push_subscribe", key);
                }
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ff.x
                    public final Object invoke() {
                        return com.braze.dispatch.h.b();
                    }
                }, 6, (Object) null);
            }
        }
        if (hVar != null && hVar.getKey().has(DeviceKey.NOTIFICATIONS_ENABLED.getKey())) {
            this.a.d().j();
        }
        fVar.l = (l) this.a.d().a();
        com.braze.models.b bVarE = e();
        fVar.m = bVarE;
        LinkedHashSet linkedHashSet = bVarE.a;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (((com.braze.models.outgoing.event.b) ((k) it.next())).a == com.braze.enums.c.SESSION_START) {
                e1 e1Var3 = this.a;
                k1 k1Var = e1Var3.w;
                EnumSet<BrazeSdkMetadata> sdkMetadata = e1Var3.b.getSdkMetadata();
                k1Var.getClass();
                Intrinsics.checkNotNullParameter(sdkMetadata, "newSdkMetadata");
                SdkMetadataDataStoreProvider sdkMetadataDataStoreProvider = k1Var.a;
                DataStoreKey dataStoreKey = DataStoreKey.SDK_METADATA;
                if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new f0(dataStoreKey), 12, (Object) null);
                    arrayList = new ArrayList();
                } else {
                    try {
                        Object data = sdkMetadataDataStoreProvider.readData(dataStoreKey, ResidentOffersDataFactory.EMPTY_STRING);
                        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) data;
                        if (StringsKt.isBlank(str)) {
                            arrayList = new ArrayList();
                        } else {
                            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                            if (StringsKt.isBlank(str) || Intrinsics.areEqual(StringsKt.trim(str).toString(), "null")) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                try {
                                    Json.Default r0 = Json.Default;
                                    r0.getSerializersModule();
                                    listEmptyList = (List) r0.decodeFromString(new ArrayListSerializer(StringSerializer.INSTANCE), str);
                                } catch (Exception e) {
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) new com.braze.support.f(str), 4, (Object) null);
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                            }
                            arrayList = CollectionsKt.toMutableList(listEmptyList);
                        }
                    } catch (Exception e2) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new g0(dataStoreKey), 8, (Object) null);
                        arrayList = new ArrayList();
                    }
                }
                fVar.n = Intrinsics.areEqual(j.a(sdkMetadata), CollectionsKt.toSet(arrayList)) ? null : sdkMetadata;
                return;
            }
        }
    }

    public static final String a(k kVar) {
        com.braze.models.outgoing.event.b bVar = (com.braze.models.outgoing.event.b) kVar;
        return "Event dispatched: " + bVar.getKey() + " with uid: " + bVar.d();
    }

    public static final String a() {
        return "Max number of events per dispatch reached: 32 . No more events will be included in this dispatch";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(q qVar) throws NoWhenBranchMatchedException {
        if (qVar == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.c;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.v
            public final Object invoke() {
                return com.braze.dispatch.h.d();
            }
        }, 7, (Object) null);
        Collection collectionValues = concurrentHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((com.braze.models.outgoing.event.b) ((k) it.next())).a(qVar);
        }
        this.b.putAll(concurrentHashMap);
        Set setKeySet = concurrentHashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            this.c.remove((String) it2.next());
        }
    }

    public final n a(n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "brazeRequest");
        g gVar = d;
        e1 e1Var = this.a;
        gVar.a(e1Var.b, e1Var.u, nVar, ((x) e1Var.c).a());
        if (nVar instanceof com.braze.requests.f) {
            a((com.braze.requests.f) nVar);
            return nVar;
        }
        if (nVar instanceof com.braze.requests.q) {
            ((com.braze.requests.q) nVar).h = ((w) this.a.e).b();
            return nVar;
        }
        if (nVar instanceof com.braze.requests.e) {
            com.braze.storage.l lVar = this.a.C;
            com.braze.requests.e eVar = (com.braze.requests.e) nVar;
            eVar.j = lVar.d;
            eVar.k = lVar.e;
        }
        return nVar;
    }
}
