package com.braze.managers;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.FeatureFlagsUpdatedEvent;
import com.braze.events.IEventSubscriber;
import com.braze.models.FeatureFlag;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.b3;
import com.braze.storage.i0;
import com.braze.storage.z1;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.events.e f14669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.events.e f14670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b3 f14671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f14672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z1 f14673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f14674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f14675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f14676h;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public k0(Context context, String str, String str2, com.braze.events.e eVar, com.braze.events.e eVar2, b3 b3Var, r rVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str, "apiKey");
        kotlin.jvm.internal.t.f(eVar, "internalEventPublisher");
        kotlin.jvm.internal.t.f(eVar2, "externalEventPublisher");
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(rVar, "brazeManager");
        this.f14669a = eVar;
        this.f14670b = eVar2;
        this.f14671c = b3Var;
        this.f14672d = rVar;
        this.f14673e = new z1(context, str2, str);
        this.f14674f = kotlin.collections.q.k();
        this.f14675g = new AtomicBoolean(false);
        this.f14676h = new AtomicInteger(0);
        c();
        f();
    }

    public static final String b(k0 k0Var) {
        return "Added new Feature Flags:" + k0Var.f14674f + " to DataStore.";
    }

    public static final String d() {
        return "Did not find stored Feature Flags in DataStore.";
    }

    public static final String g() {
        return "Features flags have moved to disabled. Clearing feature flag data.";
    }

    public final FeatureFlagsUpdatedEvent a(JSONArray jSONArray) {
        String strB;
        kotlin.jvm.internal.t.f(jSONArray, "featureFlagsData");
        kotlin.jvm.internal.t.f(jSONArray, "featureFlagsJson");
        ArrayList arrayList = new ArrayList();
        Iterator it = Ta.m.I(Ta.m.y(kotlin.collections.q.Y(Pa.f.k(0, jSONArray.length())), new com.braze.support.l(jSONArray)), new com.braze.support.m(jSONArray)).iterator();
        while (it.hasNext()) {
            FeatureFlag featureFlagA = com.braze.support.n.f15372a.a((JSONObject) it.next());
            if (featureFlagA != null) {
                arrayList.add(featureFlagA);
            }
        }
        this.f14674f = arrayList;
        z1 z1Var = this.f14673e;
        DataStoreKey dataStoreKey = DataStoreKey.FEATURE_FLAGS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.o0(dataStoreKey), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    mb.b.a aVar = mb.b.d;
                    aVar.d();
                    strB = aVar.b(new lb.f(FeatureFlag.Companion.serializer()), arrayList);
                } catch (Exception e5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                    strB = arrayList instanceof Map ? "{}" : "[]";
                }
                z1Var.writeData(dataStoreKey, strB);
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new com.braze.storage.p0(dataStoreKey), 8, (Object) null);
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.t1
            public final Object invoke() {
                return com.braze.managers.k0.b(this.f2995a);
            }
        }, 7, (Object) null);
        List list = this.f14674f;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.q.v(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((FeatureFlag) it2.next()).deepcopy$android_sdk_base_release());
        }
        return new FeatureFlagsUpdatedEvent(arrayList2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c() throws NoWhenBranchMatchedException {
        final List arrayList;
        List listK;
        z1 z1Var = this.f14673e;
        DataStoreKey dataStoreKey = DataStoreKey.FEATURE_FLAGS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.h0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object data = z1Var.readData(dataStoreKey, "");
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
                            listK = (List) aVar.a(new lb.f(FeatureFlag.Companion.serializer()), str);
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
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.A1
                public final Object invoke() {
                    return com.braze.managers.k0.d();
                }
            }, 6, (Object) null);
            this.f14674f = kotlin.collections.q.k();
        } else {
            this.f14674f = arrayList;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.B1
                public final Object invoke() {
                    return com.braze.managers.k0.a(arrayList);
                }
            }, 7, (Object) null);
        }
    }

    public final void e() {
        if (this.f14676h.get() > 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.u1
                public final Object invoke() {
                    return com.braze.managers.k0.a(this.f2997a);
                }
            }, 7, (Object) null);
            return;
        }
        final long jNowInSeconds = DateTimeUtils.nowInSeconds();
        Object data = this.f14673e.readData(DataStoreKey.LAST_REFRESH_IN_SECONDS, 0L);
        kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.Long");
        if (jNowInSeconds - ((Long) data).longValue() >= this.f14671c.m()) {
            this.f14672d.q();
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.v1
            public final Object invoke() {
                return com.braze.managers.k0.a(this.f3000a, jNowInSeconds);
            }
        }, 6, (Object) null);
        ((com.braze.events.d) this.f14669a).b(new com.braze.events.internal.j(), com.braze.events.internal.j.class);
    }

    public final void f() {
        ((com.braze.events.d) this.f14669a).c(com.braze.events.internal.r.class, new IEventSubscriber() { // from class: M2.s1
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.k0.a(this.f2991a, (com.braze.events.internal.r) obj);
            }
        });
        ((com.braze.events.d) this.f14669a).c(com.braze.events.internal.q.class, new IEventSubscriber() { // from class: M2.w1
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.k0.a(this.f3004a, (com.braze.events.internal.q) obj);
            }
        });
        ((com.braze.events.d) this.f14669a).c(com.braze.events.internal.k.class, new IEventSubscriber() { // from class: M2.x1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.k0.a(this.f3007a, (com.braze.events.internal.k) obj);
            }
        });
        ((com.braze.events.d) this.f14669a).c(com.braze.events.internal.j.class, new IEventSubscriber() { // from class: M2.y1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.k0.a(this.f3012a, (com.braze.events.internal.j) obj);
            }
        });
        ((com.braze.events.d) this.f14669a).c(com.braze.events.internal.d.class, new IEventSubscriber() { // from class: M2.z1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.k0.a(this.f3015a, (com.braze.events.internal.d) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h() throws NoWhenBranchMatchedException {
        final long jNowInSeconds = DateTimeUtils.nowInSeconds();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.D1
            public final Object invoke() {
                return com.braze.managers.k0.a(jNowInSeconds);
            }
        }, 6, (Object) null);
        this.f14673e.writeData(DataStoreKey.LAST_REFRESH_IN_SECONDS, Long.valueOf(jNowInSeconds));
    }

    public static final String b() {
        return "Clearing Feature Flags.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(k0 k0Var, com.braze.events.internal.d dVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(dVar, "it");
        if (!dVar.f14449a.f14898m || dVar.f14450b.f14898m) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) k0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.C1
            public final Object invoke() {
                return com.braze.managers.k0.g();
            }
        }, 7, (Object) null);
        k0Var.a();
    }

    public static final void a(k0 k0Var, com.braze.events.internal.r rVar) {
        kotlin.jvm.internal.t.f(rVar, "it");
        if (rVar.f14485a instanceof com.braze.requests.j) {
            k0Var.f14676h.incrementAndGet();
        }
    }

    public static final void a(k0 k0Var, com.braze.events.internal.q qVar) {
        kotlin.jvm.internal.t.f(qVar, "it");
        if (qVar.f14484a instanceof com.braze.requests.j) {
            k0Var.f14676h.decrementAndGet();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String a(k0 k0Var, long j5) throws NoWhenBranchMatchedException {
        Object data = k0Var.f14673e.readData(DataStoreKey.LAST_REFRESH_IN_SECONDS, 0L);
        kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.Long");
        return "Not enough time has passed since last Feature Flags refresh. Not refreshing Feature Flags. " + ((((Long) data).longValue() - j5) + ((long) k0Var.f14671c.m())) + " seconds remaining until next available flush.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(k0 k0Var, com.braze.events.internal.k kVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(kVar, "it");
        k0Var.f14675g.set(true);
        k0Var.h();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(k0 k0Var, com.braze.events.internal.j jVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(jVar, "it");
        k0Var.f14675g.set(true);
        if (k0Var.f14675g.get()) {
            List list = k0Var.f14674f;
            ArrayList arrayList = new ArrayList(kotlin.collections.q.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FeatureFlag) it.next()).deepcopy$android_sdk_base_release());
            }
            ((com.braze.events.d) k0Var.f14670b).b(new FeatureFlagsUpdatedEvent(arrayList), FeatureFlagsUpdatedEvent.class);
        }
    }

    public static final String a(k0 k0Var) {
        return "Not refreshing Feature Flags since another " + k0Var.f14676h.get() + " request is currently in-flight.";
    }

    public static final String a(long j5) {
        return "Updating last Feature Flags refresh time: " + j5;
    }

    public static final String a(List list) {
        return "Loaded " + list.size() + " Feature Flags from DataStore.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.E1
            public final Object invoke() {
                return com.braze.managers.k0.b();
            }
        }, 7, (Object) null);
        this.f14673e.clearData(DataStoreKey.FEATURE_FLAGS);
        this.f14674f = kotlin.collections.q.k();
        if (this.f14675g.get()) {
            List list = this.f14674f;
            ArrayList arrayList = new ArrayList(kotlin.collections.q.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FeatureFlag) it.next()).deepcopy$android_sdk_base_release());
            }
            ((com.braze.events.d) this.f14670b).b(new FeatureFlagsUpdatedEvent(arrayList), FeatureFlagsUpdatedEvent.class);
        }
    }
}
