package com.braze.triggers.managers;

import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.TriggerDataStoreProvider;
import com.braze.storage.i0;
import com.braze.storage.j0;
import com.braze.storage.o0;
import com.braze.storage.p0;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes13.dex */
public final class h {
    public final TriggerDataStoreProvider a;
    public final Map b;
    public final LinkedHashMap c;

    public h(TriggerDataStoreProvider triggerDataStoreProvider) {
        Intrinsics.checkNotNullParameter(triggerDataStoreProvider, "triggerDataStoreProvider");
        this.a = triggerDataStoreProvider;
        this.b = a();
        this.c = new LinkedHashMap();
    }

    public static final String b(String str) {
        return "Deleting outdated triggered action id " + str + " from stored re-eligibility list.";
    }

    public static final String c(com.braze.triggers.actions.a aVar) {
        return "Triggered action id " + ((com.braze.triggers.actions.g) aVar).b() + " no longer eligible due to having been triggered in the past and is only eligible once.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final com.braze.triggers.actions.g gVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(gVar, "triggeredAction");
        final com.braze.triggers.config.b bVar = gVar.b.f;
        if (bVar.a == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.s1
                public final Object invoke() {
                    return com.braze.triggers.managers.h.a(gVar);
                }
            }, 7, (Object) null);
            return true;
        }
        if (!this.b.containsKey(gVar.a)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.t1
                public final Object invoke() {
                    return com.braze.triggers.managers.h.b(gVar);
                }
            }, 7, (Object) null);
            return true;
        }
        if (bVar.d()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.i1
                public final Object invoke() {
                    return com.braze.triggers.managers.h.c(gVar);
                }
            }, 7, (Object) null);
            return false;
        }
        Long l = (Long) this.b.get(gVar.a);
        final long jLongValue = l != null ? l.longValue() : 0L;
        long jNowInSeconds = DateTimeUtils.nowInSeconds() + ((long) gVar.b.d);
        Integer numC = bVar.c();
        if (jNowInSeconds >= ((long) (numC != null ? numC.intValue() : 0)) + jLongValue) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.j1
                public final Object invoke() {
                    return com.braze.triggers.managers.h.b(jLongValue, bVar);
                }
            }, 7, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.k1
            public final Object invoke() {
                return com.braze.triggers.managers.h.a(jLongValue, bVar);
            }
        }, 7, (Object) null);
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void d(com.braze.triggers.actions.a aVar) throws NoWhenBranchMatchedException {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(aVar, "triggeredAction");
        final com.braze.triggers.actions.g gVar = (com.braze.triggers.actions.g) aVar;
        if (gVar.c().d().d()) {
            this.b.remove(gVar.b());
        } else {
            Long l = (Long) this.c.get(gVar.b());
            final long jLongValue = l != null ? l.longValue() : 0L;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.n1
                public final Object invoke() {
                    return com.braze.triggers.managers.h.b(gVar, jLongValue);
                }
            }, 7, (Object) null);
            this.b.put(gVar.b(), Long.valueOf(jLongValue));
        }
        TriggerDataStoreProvider triggerDataStoreProvider = this.a;
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP;
        Map map = this.b;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new o0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                Json.Default r0 = Json.Default;
                r0.getSerializersModule();
                strEncodeToString = r0.encodeToString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, LongSerializer.INSTANCE), map);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                strEncodeToString = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
            }
            triggerDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
        } catch (Exception e2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new p0(dataStoreKey), 8, (Object) null);
        }
    }

    public static final String b(com.braze.triggers.actions.a aVar) {
        return "Triggered action id " + ((com.braze.triggers.actions.g) aVar).b() + " always eligible via never having been triggered. Returning true for eligibility status";
    }

    public static final String c(String str) {
        return "Retrieving triggered action id " + str + " eligibility information from DataStore.";
    }

    public static final String b(long j, com.braze.triggers.config.a aVar) {
        return "Trigger action is re-eligible for display since " + (DateTimeUtils.nowInSeconds() - j) + " seconds have passed since the last time it was triggered (minimum interval: " + ((com.braze.triggers.config.b) aVar).c() + ").";
    }

    public static final String b(com.braze.triggers.actions.a aVar, long j) {
        return "Resetting re-eligibility for action Id " + ((com.braze.triggers.actions.g) aVar).b() + " to " + j;
    }

    public static final String b(Map map) {
        return "Retrieved " + map.size() + " trigger re-eligibility entries from DataStore";
    }

    public static final String b() {
        return "No trigger re-eligibility information found in DataStore";
    }

    public static final String a(String str) {
        return "Retaining triggered action " + str + " in re-eligibility list.";
    }

    public static final String a(Map map) {
        return "Successfully updated re-eligibility map in DataStore with " + map.size() + " entries";
    }

    public static final String a(com.braze.triggers.actions.a aVar) {
        return "Triggered action id " + ((com.braze.triggers.actions.g) aVar).b() + " always eligible via configuration. Returning true for eligibility status";
    }

    public static final String a(long j, com.braze.triggers.config.a aVar) {
        return "Trigger action is not re-eligible for display since only " + (DateTimeUtils.nowInSeconds() - j) + " seconds have passed since the last time it was triggered (minimum interval: " + ((com.braze.triggers.config.b) aVar).c() + ").";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.triggers.actions.h hVar, final long j) throws NoWhenBranchMatchedException {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(hVar, "triggeredAction");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.o1
            public final Object invoke() {
                return com.braze.triggers.managers.h.a(hVar, j);
            }
        }, 7, (Object) null);
        LinkedHashMap linkedHashMap = this.c;
        String strB = hVar.b();
        Long l = (Long) this.b.get(hVar.b());
        linkedHashMap.put(strB, Long.valueOf(l != null ? l.longValue() : 0L));
        this.b.put(hVar.b(), Long.valueOf(j));
        TriggerDataStoreProvider triggerDataStoreProvider = this.a;
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP;
        Map map = this.b;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new o0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                Json.Default r0 = Json.Default;
                r0.getSerializersModule();
                strEncodeToString = r0.encodeToString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, LongSerializer.INSTANCE), map);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                strEncodeToString = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
            }
            triggerDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
        } catch (Exception e2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new p0(dataStoreKey), 8, (Object) null);
        }
    }

    public static final String a(com.braze.triggers.actions.a aVar, long j) {
        return "Updating re-eligibility for action Id " + ((com.braze.triggers.actions.g) aVar).b() + " to time " + j + ".";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Map a() throws NoWhenBranchMatchedException {
        Map linkedHashMap;
        DataStoreUtils dataStoreUtils;
        Exception exc;
        Map mapEmptyMap;
        KSerializer kSerializerMapSerializer;
        TriggerDataStoreProvider triggerDataStoreProvider = this.a;
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new i0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = triggerDataStoreProvider.readData(dataStoreKey, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.String");
                String str = (String) data;
                if (StringsKt.isBlank(str)) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    if (StringsKt.isBlank(str) || Intrinsics.areEqual(StringsKt.trim(str).toString(), "null")) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        try {
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Long.class);
                            try {
                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                    kSerializerMapSerializer = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(stringCompanionObject), BuiltinSerializersKt.serializer(stringCompanionObject));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                    kSerializerMapSerializer = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(LongCompanionObject.INSTANCE));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                    kSerializerMapSerializer = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(BooleanCompanionObject.INSTANCE));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                    kSerializerMapSerializer = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(IntCompanionObject.INSTANCE));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                    kSerializerMapSerializer = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(DoubleCompanionObject.INSTANCE));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                    kSerializerMapSerializer = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(FloatCompanionObject.INSTANCE));
                                } else {
                                    dataStoreUtils = dataStoreUtils2;
                                    try {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Function0) g.a, 6, (Object) null);
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } catch (Exception e) {
                                        e = e;
                                        exc = e;
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) exc, false, (Function0) new com.braze.support.g(str), 4, (Object) null);
                                        mapEmptyMap = MapsKt.emptyMap();
                                    }
                                }
                                Object objDecodeFromString = Json.Default.decodeFromString(kSerializerMapSerializer, str);
                                Intrinsics.checkNotNull(objDecodeFromString, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.toStringMap>");
                                mapEmptyMap = (Map) objDecodeFromString;
                            } catch (Exception e2) {
                                exc = e2;
                                dataStoreUtils = dataStoreUtils2;
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) exc, false, (Function0) new com.braze.support.g(str), 4, (Object) null);
                                mapEmptyMap = MapsKt.emptyMap();
                            }
                        } catch (Exception e3) {
                            e = e3;
                            dataStoreUtils = dataStoreUtils2;
                        }
                    }
                    Map mutableMap = MapsKt.toMutableMap(mapEmptyMap);
                    Intrinsics.checkNotNull(mutableMap, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                    linkedHashMap = TypeIntrinsics.asMutableMap(mutableMap);
                }
            } catch (Exception e4) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e4, false, (Function0) new j0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        final Map map = linkedHashMap;
        if (!map.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.h1
                public final Object invoke() {
                    return com.braze.triggers.managers.h.b(map);
                }
            }, 7, (Object) null);
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                final String str2 = (String) ((Map.Entry) it.next()).getKey();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.l1
                    public final Object invoke() {
                        return com.braze.triggers.managers.h.c(str2);
                    }
                }, 7, (Object) null);
            }
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.m1
                public final Object invoke() {
                    return com.braze.triggers.managers.h.b();
                }
            }, 7, (Object) null);
        }
        return map;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(List list) throws NoWhenBranchMatchedException {
        String strEncodeToString;
        h hVar = this;
        Intrinsics.checkNotNullParameter(list, "triggeredActions");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) it.next())).b());
        }
        Map map = hVar.b;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            final String str = (String) entry.getKey();
            boolean zContains = arrayList.contains(str);
            if (zContains) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) hVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.p1
                    public final Object invoke() {
                        return com.braze.triggers.managers.h.a(str);
                    }
                }, 7, (Object) null);
                hVar = this;
            } else {
                hVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) hVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.q1
                    public final Object invoke() {
                        return com.braze.triggers.managers.h.b(str);
                    }
                }, 7, (Object) null);
            }
            if (zContains) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        TriggerDataStoreProvider triggerDataStoreProvider = hVar.a;
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new o0(dataStoreKey), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    Json.Default r0 = Json.Default;
                    r0.getSerializersModule();
                    strEncodeToString = r0.encodeToString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, LongSerializer.INSTANCE), linkedHashMap);
                } catch (Exception e) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                    strEncodeToString = "{}";
                }
                triggerDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new p0(dataStoreKey), 8, (Object) null);
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) hVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.r1
            public final Object invoke() {
                return com.braze.triggers.managers.h.a(linkedHashMap);
            }
        }, 7, (Object) null);
    }
}
