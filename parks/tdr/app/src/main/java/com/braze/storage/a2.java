package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.models.BrazeGeofence;
import com.braze.storage.a2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a2 {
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
    public final A0.f a(p118y0.c cVar, A0.f fVar) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(cVar, "sharedPrefs");
        kotlin.jvm.internal.t.f(fVar, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.E0
            public final Object invoke() {
                return a2.a();
            }
        }, 7, (Object) null);
        if (fVar.b(A0.i.g(DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP.getKey()))) {
            return fVar;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : cVar.b().entrySet()) {
                final String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Long) {
                    linkedHashMap.put(key, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.F0
                        public final Object invoke() {
                            return a2.f(key);
                        }
                    }, 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.b0(W0.a, lb.h0.a), linkedHashMap);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = "{}";
            }
            A0.c cVarD = fVar.d();
            cVarD.k(A0.i.g(DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.G0
                public final Object invoke() {
                    return a2.b();
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: b3.H0
                public final Object invoke() {
                    return a2.c();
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
    public final A0.f a(p118y0.c cVar, A0.f fVar, final String str) throws NoWhenBranchMatchedException {
        String strB;
        final BrazeGeofence brazeGeofence;
        kotlin.jvm.internal.t.f(cVar, "sharedPrefs");
        kotlin.jvm.internal.t.f(fVar, "currentData");
        kotlin.jvm.internal.t.f(str, "key");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.I0
            public final Object invoke() {
                return a2.d(str);
            }
        }, 7, (Object) null);
        if (fVar.b(A0.i.g(str))) {
            return fVar;
        }
        try {
            ArrayList<String> arrayList = new ArrayList();
            for (Map.Entry<String, Object> entry : cVar.b().entrySet()) {
                final String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    arrayList.add(value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.J0
                        public final Object invoke() {
                            return a2.e(key);
                        }
                    }, 7, (Object) null);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (final String str2 : arrayList) {
                try {
                    mb.b.a aVar = mb.b.d;
                    aVar.d();
                    brazeGeofence = (BrazeGeofence) aVar.a(BrazeGeofence.Companion.serializer(), str2);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.K0
                        public final Object invoke() {
                            return a2.a(brazeGeofence);
                        }
                    }, 7, (Object) null);
                } catch (Exception e5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.L0
                        public final Object invoke() {
                            return a2.a(str2);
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
                mb.b.a aVar2 = mb.b.d;
                aVar2.d();
                strB = aVar2.b(new lb.f(BrazeGeofence.Companion.serializer()), arrayList2);
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = arrayList2 instanceof Map ? "{}" : "[]";
            }
            A0.c cVarD = fVar.d();
            cVarD.k(A0.i.g(str), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.M0
                public final Object invoke() {
                    return a2.b(str);
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e7) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e7, false, new Ka.a() { // from class: b3.N0
                public final Object invoke() {
                    return a2.c(str);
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
