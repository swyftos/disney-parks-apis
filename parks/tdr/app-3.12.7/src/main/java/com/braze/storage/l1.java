package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.l1;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import p144kotlin.jvm.internal.C4448t;
import p157lb.C4458b0;
import p157lb.W0;
import p170mb.AbstractC4557b;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l1 {
    public static final String b() {
        return "Failed to migrate event storage to DataStore.";
    }

    public final p327z0.f a(p301x0.c sharedPrefs, p327z0.f currentData) {
        String strB;
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.I1
            @Override // Ka.a
            public final Object invoke() {
                return l1.a();
            }
        }, 7, (Object) null);
        if (currentData.b(p327z0.i.g(DataStoreKey.EVENT_STORAGE_MAP.getKey()))) {
            return currentData;
        }
        try {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key = entry.getKey();
                final Object value = entry.getValue();
                if (value instanceof String) {
                    linkedHashMap.put(key, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) n1.f24710b, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.J1
                        @Override // Ka.a
                        public final Object invoke() {
                            return l1.a(key);
                        }
                    }, 7, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) n1.f24710b, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.K1
                        @Override // Ka.a
                        public final Object invoke() {
                            return l1.a(value);
                        }
                    }, 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                companion.getSerializersModule();
                W0 w10 = W0.f47548a;
                strB = companion.b(new C4458b0(w10, w10), linkedHashMap);
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                strB = "{}";
            }
            p327z0.c cVarD = currentData.d();
            cVarD.k(p327z0.i.g(DataStoreKey.EVENT_STORAGE_MAP.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.L1
                @Override // Ka.a
                public final Object invoke() {
                    return l1.a(linkedHashMap);
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e11, false, new Ka.a() { // from class: a3.M1
                @Override // Ka.a
                public final Object invoke() {
                    return l1.b();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    public static final String a() {
        return "Starting migration for key: " + DataStoreKey.EVENT_STORAGE_MAP.getKey();
    }

    public static final String a(String str) {
        return "Added event from SharedPreferences key: " + str;
    }

    public static final String a(Object obj) {
        return "Event value from SharedPreferences: " + obj + " is not a String and will not be migrated to DataStore.";
    }

    public static final String a(Map map) {
        return "Migration for events completed successfully. Migrated " + map.size() + " events.";
    }
}
