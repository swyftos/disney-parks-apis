package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.i2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i2 {
    public static final String b() {
        return "Push ID storage already migrated to DataStore";
    }

    public static final String c() {
        return "Migration for push ID map completed successfully";
    }

    public static final String d() {
        return "Failed to migrate push ID storage to DataStore.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final A0.f a(p118y0.c cVar, A0.f fVar) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(cVar, "sharedPrefs");
        kotlin.jvm.internal.t.f(fVar, "currentData");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.u1
            public final Object invoke() {
                return i2.a();
            }
        }, 7, (Object) null);
        if (fVar.b(A0.i.g(DataStoreKey.PUSH_ID_MAP.getKey()))) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.v1
                public final Object invoke() {
                    return i2.b();
                }
            }, 6, (Object) null);
            return fVar;
        }
        try {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : cVar.b().entrySet()) {
                final String key = entry.getKey();
                final Object value = entry.getValue();
                if (value instanceof Long) {
                    linkedHashMap.put(key, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) k2.f15205d, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.w1
                        public final Object invoke() {
                            return i2.a(key, value);
                        }
                    }, 6, (Object) null);
                }
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.x1
                public final Object invoke() {
                    return i2.a(linkedHashMap);
                }
            }, 7, (Object) null);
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
            cVarD.k(A0.i.g(DataStoreKey.PUSH_ID_MAP.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.y1
                public final Object invoke() {
                    return i2.c();
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: b3.z1
                public final Object invoke() {
                    return i2.d();
                }
            }, 4, (Object) null);
            return fVar;
        }
    }

    public static final String a() {
        return "Starting migration for key: " + DataStoreKey.PUSH_ID_MAP.getKey();
    }

    public static final String a(String str, Object obj) {
        return "Migrating push id: " + str + " with timestamp: " + obj;
    }

    public static final String a(Map map) {
        return "Migrated " + map.size() + " push identifiers to DataStore";
    }
}
