package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.l1;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l1 {
    public static final String b() {
        return "Failed to migrate event storage to DataStore.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final A0.f a(p118y0.c cVar, A0.f fVar) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(cVar, "sharedPrefs");
        kotlin.jvm.internal.t.f(fVar, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.I1
            public final Object invoke() {
                return l1.a();
            }
        }, 7, (Object) null);
        if (fVar.b(A0.i.g(DataStoreKey.EVENT_STORAGE_MAP.getKey()))) {
            return fVar;
        }
        try {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : cVar.b().entrySet()) {
                final String key = entry.getKey();
                final Object value = entry.getValue();
                if (value instanceof String) {
                    linkedHashMap.put(key, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) n1.f15232b, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.J1
                        public final Object invoke() {
                            return l1.a(key);
                        }
                    }, 7, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) n1.f15232b, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.K1
                        public final Object invoke() {
                            return l1.a(value);
                        }
                    }, 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                W0 w4 = W0.a;
                strB = aVar.b(new lb.b0(w4, w4), linkedHashMap);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = "{}";
            }
            A0.c cVarD = fVar.d();
            cVarD.k(A0.i.g(DataStoreKey.EVENT_STORAGE_MAP.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.L1
                public final Object invoke() {
                    return l1.a(linkedHashMap);
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: b3.M1
                public final Object invoke() {
                    return l1.b();
                }
            }, 4, (Object) null);
            return fVar;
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
