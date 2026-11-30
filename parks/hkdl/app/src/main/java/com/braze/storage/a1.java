package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.models.BrazeGeofence;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a1 {
    public static final String b() {
        return "Migration for " + DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP.getKey() + " completed successfully";
    }

    public static final String c() {
        return "Failed to migrate individual reeligibility map to DataStore.";
    }

    public static final String d(String str) {
        return "Starting migration for key: " + str;
    }

    public static final String e(String str) {
        return "Added geofence from SharedPreferences key: " + str;
    }

    public static final String f(String str) {
        return "Added timestamp for geofence:" + str + " from SharedPreferences";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final g5.f a(e5.c cVar, g5.f fVar) throws NoWhenBranchMatchedException {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(cVar, "sharedPrefs");
        Intrinsics.checkNotNullParameter(fVar, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.q1
            public final Object invoke() {
                return com.braze.storage.a1.a();
            }
        }, 7, (Object) null);
        if (fVar.b(g5.i.g(DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP.getKey()))) {
            return fVar;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : cVar.b().entrySet()) {
                final String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Long) {
                    linkedHashMap.put(str, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.r1
                        public final Object invoke() {
                            return com.braze.storage.a1.f(str);
                        }
                    }, 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                Json.Default r2 = Json.Default;
                r2.getSerializersModule();
                strEncodeToString = r2.encodeToString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, LongSerializer.INSTANCE), linkedHashMap);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                strEncodeToString = "{}";
            }
            g5.c cVarD = fVar.d();
            cVarD.k(g5.i.g(DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP.getKey()), strEncodeToString);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.s1
                public final Object invoke() {
                    return com.braze.storage.a1.b();
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e2, false, new Function0() { // from class: vf.t1
                public final Object invoke() {
                    return com.braze.storage.a1.c();
                }
            }, 4, (Object) null);
            return fVar;
        }
    }

    public static final String b(String str) {
        return "Migration for " + str + " completed successfully";
    }

    public static final String c(String str) {
        return "Failed to migrate " + str + " list to DataStore.";
    }

    public static final String a() {
        return "Starting migration for key: " + DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP.getKey();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final g5.f a(e5.c cVar, g5.f fVar, final String str) throws NoWhenBranchMatchedException {
        String strEncodeToString;
        final BrazeGeofence brazeGeofence;
        Intrinsics.checkNotNullParameter(cVar, "sharedPrefs");
        Intrinsics.checkNotNullParameter(fVar, "currentData");
        Intrinsics.checkNotNullParameter(str, "key");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.u1
            public final Object invoke() {
                return com.braze.storage.a1.d(str);
            }
        }, 7, (Object) null);
        if (fVar.b(g5.i.g(str))) {
            return fVar;
        }
        try {
            ArrayList<String> arrayList = new ArrayList();
            for (Map.Entry entry : cVar.b().entrySet()) {
                final String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    arrayList.add(value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.v1
                        public final Object invoke() {
                            return com.braze.storage.a1.e(str2);
                        }
                    }, 7, (Object) null);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (final String str3 : arrayList) {
                try {
                    Json.Default r0 = Json.Default;
                    r0.getSerializersModule();
                    brazeGeofence = (BrazeGeofence) r0.decodeFromString(BrazeGeofence.Companion.serializer(), str3);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.w1
                        public final Object invoke() {
                            return com.braze.storage.a1.a(brazeGeofence);
                        }
                    }, 7, (Object) null);
                } catch (Exception e) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.x1
                        public final Object invoke() {
                            return com.braze.storage.a1.a(str3);
                        }
                    }, 4, (Object) null);
                    brazeGeofence = null;
                }
                if (brazeGeofence != null) {
                    arrayList2.add(brazeGeofence);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                Json.Default r1 = Json.Default;
                r1.getSerializersModule();
                strEncodeToString = r1.encodeToString(new ArrayListSerializer(BrazeGeofence.Companion.serializer()), arrayList2);
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                strEncodeToString = arrayList2 instanceof Map ? "{}" : "[]";
            }
            g5.c cVarD = fVar.d();
            cVarD.k(g5.i.g(str), strEncodeToString);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.y1
                public final Object invoke() {
                    return com.braze.storage.a1.b(str);
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e3) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e3, false, new Function0() { // from class: vf.z1
                public final Object invoke() {
                    return com.braze.storage.a1.c(str);
                }
            }, 4, (Object) null);
            return fVar;
        }
    }

    public static final String a(BrazeGeofence brazeGeofence) {
        return "Successfully decoded geofence: " + brazeGeofence.getId();
    }

    public static final String a(String str) {
        return "Failed to decode BrazeGeofence from JSON: " + str;
    }
}
