package com.braze.managers;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.FeatureFlagsUpdatedEvent;
import com.braze.events.IEventSubscriber;
import com.braze.models.FeatureFlag;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.FeatureFlagsDataStoreProvider;
import com.braze.storage.p1;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import com.braze.support.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f0 {
    public final com.braze.events.e a;
    public final com.braze.events.e b;
    public final p1 c;
    public final q d;
    public final FeatureFlagsDataStoreProvider e;
    public List f;
    public final AtomicBoolean g;
    public final AtomicInteger h;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public f0(Context context, String str, String str2, com.braze.events.e eVar, com.braze.events.e eVar2, p1 p1Var, q qVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(eVar, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(eVar2, "externalEventPublisher");
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        this.a = eVar;
        this.b = eVar2;
        this.c = p1Var;
        this.d = qVar;
        this.e = new FeatureFlagsDataStoreProvider(context, str2, str);
        this.f = CollectionsKt.emptyList();
        this.g = new AtomicBoolean(false);
        this.h = new AtomicInteger(0);
        c();
        f();
    }

    public static final String b(f0 f0Var) {
        return "Added new Feature Flags:" + f0Var.f + " to DataStore.";
    }

    public static final String d() {
        return "Failed to parse stored Feature Flags from DataStore.";
    }

    public static final String g() {
        return "Features flags have moved to disabled. Clearing feature flag data.";
    }

    public final FeatureFlagsUpdatedEvent a(JSONArray jSONArray) {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(jSONArray, "featureFlagsData");
        Intrinsics.checkNotNullParameter(jSONArray, "featureFlagsJson");
        ArrayList arrayList = new ArrayList();
        Iterator it = SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(RangesKt.until(0, jSONArray.length())), new k(jSONArray)), new com.braze.support.l(jSONArray)).iterator();
        while (it.hasNext()) {
            FeatureFlag featureFlagA = com.braze.support.m.a.a((JSONObject) it.next());
            if (featureFlagA != null) {
                arrayList.add(featureFlagA);
            }
        }
        this.f = arrayList;
        FeatureFlagsDataStoreProvider featureFlagsDataStoreProvider = this.e;
        DataStoreKey dataStoreKey = DataStoreKey.FEATURE_FLAGS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new com.braze.storage.m0(dataStoreKey), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    Json.Default r0 = Json.Default;
                    r0.getSerializersModule();
                    strEncodeToString = r0.encodeToString(new ArrayListSerializer(FeatureFlag.Companion.serializer()), arrayList);
                } catch (Exception e) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                    strEncodeToString = arrayList instanceof Map ? "{}" : "[]";
                }
                featureFlagsDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new com.braze.storage.n0(dataStoreKey), 8, (Object) null);
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.d2
            public final Object invoke() {
                return com.braze.managers.f0.b(this.a);
            }
        }, 7, (Object) null);
        List list = this.f;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((FeatureFlag) it2.next()).deepcopy$android_sdk_base_release());
        }
        return new FeatureFlagsUpdatedEvent(arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    public final ArrayList c(String str) {
        ?? arrayList;
        if (str != null) {
            List list = this.f;
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((FeatureFlag) obj).getId(), str)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = this.f;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable) arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((FeatureFlag) it.next()).deepcopy$android_sdk_base_release());
        }
        return arrayList2;
    }

    public final void e() {
        if (this.h.get() > 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.e2
                public final Object invoke() {
                    return com.braze.managers.f0.a(this.a);
                }
            }, 7, (Object) null);
            return;
        }
        final long jNowInSeconds = DateTimeUtils.nowInSeconds();
        Object data = this.e.readData(DataStoreKey.LAST_REFRESH_IN_SECONDS, 0L);
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Long");
        if (jNowInSeconds - ((Long) data).longValue() >= this.c.m()) {
            this.d.r();
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.f2
            public final Object invoke() {
                return com.braze.managers.f0.a(this.a, jNowInSeconds);
            }
        }, 6, (Object) null);
        ((com.braze.events.d) this.a).b(new com.braze.events.internal.j(), com.braze.events.internal.j.class);
    }

    public final void f() {
        ((com.braze.events.d) this.a).c(com.braze.events.internal.r.class, new IEventSubscriber() { // from class: ff.c2
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.f0.a(this.a, (com.braze.events.internal.r) obj);
            }
        });
        ((com.braze.events.d) this.a).c(com.braze.events.internal.q.class, new IEventSubscriber() { // from class: ff.g2
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.f0.a(this.a, (com.braze.events.internal.q) obj);
            }
        });
        ((com.braze.events.d) this.a).c(com.braze.events.internal.k.class, new IEventSubscriber() { // from class: ff.h2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.f0.a(this.a, (com.braze.events.internal.k) obj);
            }
        });
        ((com.braze.events.d) this.a).c(com.braze.events.internal.j.class, new IEventSubscriber() { // from class: ff.i2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.f0.a(this.a, (com.braze.events.internal.j) obj);
            }
        });
        ((com.braze.events.d) this.a).c(com.braze.events.internal.d.class, new IEventSubscriber() { // from class: ff.j2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.f0.a(this.a, (com.braze.events.internal.d) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h() throws NoWhenBranchMatchedException {
        final long jNowInSeconds = DateTimeUtils.nowInSeconds();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.m2
            public final Object invoke() {
                return com.braze.managers.f0.a(jNowInSeconds);
            }
        }, 6, (Object) null);
        this.e.writeData(DataStoreKey.LAST_REFRESH_IN_SECONDS, Long.valueOf(jNowInSeconds));
    }

    public static final String b() {
        return "Clearing Feature Flags.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c() throws NoWhenBranchMatchedException {
        final List arrayList;
        List listEmptyList;
        FeatureFlagsDataStoreProvider featureFlagsDataStoreProvider = this.e;
        DataStoreKey dataStoreKey = DataStoreKey.FEATURE_FLAGS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new com.braze.storage.f0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object data = featureFlagsDataStoreProvider.readData(dataStoreKey, "");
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
                            listEmptyList = (List) r0.decodeFromString(new ArrayListSerializer(FeatureFlag.Companion.serializer()), str);
                        } catch (Exception e) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) new com.braze.support.f(str), 4, (Object) null);
                            listEmptyList = CollectionsKt.emptyList();
                        }
                    }
                    arrayList = CollectionsKt.toMutableList(listEmptyList);
                }
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new com.braze.storage.g0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        if (arrayList.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: ff.k2
                public final Object invoke() {
                    return com.braze.managers.f0.d();
                }
            }, 6, (Object) null);
            this.f = CollectionsKt.emptyList();
        } else {
            this.f = arrayList;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.l2
                public final Object invoke() {
                    return com.braze.managers.f0.a(arrayList);
                }
            }, 7, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(f0 f0Var, com.braze.events.internal.d dVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(dVar, "it");
        if (!dVar.a.m || dVar.b.m) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.n2
            public final Object invoke() {
                return com.braze.managers.f0.g();
            }
        }, 7, (Object) null);
        f0Var.a();
    }

    public static final void a(f0 f0Var, com.braze.events.internal.r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "it");
        if (rVar.a instanceof com.braze.requests.i) {
            f0Var.h.incrementAndGet();
        }
    }

    public static final void a(f0 f0Var, com.braze.events.internal.q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "it");
        if (qVar.a instanceof com.braze.requests.i) {
            f0Var.h.decrementAndGet();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String a(f0 f0Var, long j) throws NoWhenBranchMatchedException {
        Object data = f0Var.e.readData(DataStoreKey.LAST_REFRESH_IN_SECONDS, 0L);
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Long");
        return "Not enough time has passed since last Feature Flags refresh. Not refreshing Feature Flags. " + ((((Long) data).longValue() - j) + ((long) f0Var.c.m())) + " seconds remaining until next available flush.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(f0 f0Var, com.braze.events.internal.k kVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(kVar, "it");
        f0Var.g.set(true);
        f0Var.h();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(f0 f0Var, com.braze.events.internal.j jVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(jVar, "it");
        f0Var.g.set(true);
        if (f0Var.g.get()) {
            List list = f0Var.f;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FeatureFlag) it.next()).deepcopy$android_sdk_base_release());
            }
            ((com.braze.events.d) f0Var.b).b(new FeatureFlagsUpdatedEvent(arrayList), FeatureFlagsUpdatedEvent.class);
        }
    }

    public static final String a(f0 f0Var) {
        return "Not refreshing Feature Flags since another " + f0Var.h.get() + " request is currently in-flight.";
    }

    public static final String a(long j) {
        return "Updating last Feature Flags refresh time: " + j;
    }

    public static final String a(List list) {
        return "Loaded " + list.size() + " Feature Flags from DataStore.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.o2
            public final Object invoke() {
                return com.braze.managers.f0.b();
            }
        }, 7, (Object) null);
        this.e.clearData(DataStoreKey.FEATURE_FLAGS);
        this.f = CollectionsKt.emptyList();
        if (this.g.get()) {
            List list = this.f;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FeatureFlag) it.next()).deepcopy$android_sdk_base_release());
            }
            ((com.braze.events.d) this.b).b(new FeatureFlagsUpdatedEvent(arrayList), FeatureFlagsUpdatedEvent.class);
        }
    }
}
