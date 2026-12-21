package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.models.BrazeGeofence;
import com.braze.storage.a2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import p144kotlin.jvm.internal.C4448t;
import p157lb.C4458b0;
import p157lb.C4465f;
import p157lb.C4470h0;
import p157lb.W0;
import p170mb.AbstractC4557b;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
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

    public final p327z0.f a(p301x0.c sharedPrefs, p327z0.f currentData) {
        String strB;
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.E0
            @Override // Ka.a
            public final Object invoke() {
                return a2.a();
            }
        }, 7, (Object) null);
        if (currentData.b(p327z0.i.g(DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP.getKey()))) {
            return currentData;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Long) {
                    linkedHashMap.put(key, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.F0
                        @Override // Ka.a
                        public final Object invoke() {
                            return a2.f(key);
                        }
                    }, 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                AbstractC4557b.Companion aVar = AbstractC4557b.INSTANCE;
                aVar.getSerializersModule();
                strB = aVar.b(new C4458b0(W0.f47548a, C4470h0.f47585a), linkedHashMap);
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                strB = "{}";
            }
            p327z0.c cVarD = currentData.d();
            cVarD.k(p327z0.i.g(DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.G0
                @Override // Ka.a
                public final Object invoke() {
                    return a2.b();
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e11, false, new Ka.a() { // from class: a3.H0
                @Override // Ka.a
                public final Object invoke() {
                    return a2.c();
                }
            }, 4, (Object) null);
            return currentData;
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

    public final p327z0.f a(p301x0.c sharedPrefs, p327z0.f currentData, final String key) {
        String strB;
        final BrazeGeofence brazeGeofence;
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        C4448t.f(key, "key");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.I0
            @Override // Ka.a
            public final Object invoke() {
                return a2.d(key);
            }
        }, 7, (Object) null);
        if (currentData.b(p327z0.i.g(key))) {
            return currentData;
        }
        try {
            ArrayList<String> arrayList = new ArrayList();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key2 = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    arrayList.add(value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.J0
                        @Override // Ka.a
                        public final Object invoke() {
                            return a2.e(key2);
                        }
                    }, 7, (Object) null);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (final String str : arrayList) {
                try {
                    AbstractC4557b.Companion aVar = AbstractC4557b.INSTANCE;
                    aVar.getSerializersModule();
                    brazeGeofence = (BrazeGeofence) aVar.a(BrazeGeofence.Companion.serializer(), str);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.K0
                        @Override // Ka.a
                        public final Object invoke() {
                            return a2.a(brazeGeofence);
                        }
                    }, 7, (Object) null);
                } catch (Exception e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.L0
                        @Override // Ka.a
                        public final Object invoke() {
                            return a2.a(str);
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
                AbstractC4557b.Companion aVar2 = AbstractC4557b.INSTANCE;
                aVar2.getSerializersModule();
                strB = aVar2.b(new C4465f(BrazeGeofence.Companion.serializer()), arrayList2);
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                strB = arrayList2 instanceof Map ? "{}" : "[]";
            }
            p327z0.c cVarD = currentData.d();
            cVarD.k(p327z0.i.g(key), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.M0
                @Override // Ka.a
                public final Object invoke() {
                    return a2.b(key);
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e12) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e12, false, new Ka.a() { // from class: a3.N0
                @Override // Ka.a
                public final Object invoke() {
                    return a2.c(key);
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    public static final String a(BrazeGeofence brazeGeofence) {
        return "Successfully decoded geofence: " + brazeGeofence.getId();
    }

    public static final String a(String str) {
        return "Failed to decode BrazeGeofence from JSON: " + str;
    }
}
