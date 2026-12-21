package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.b1;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p144kotlin.jvm.internal.C4448t;
import p157lb.C4458b0;
import p157lb.C4470h0;
import p157lb.W0;
import p170mb.AbstractC4557b;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b1 {
    public static final String b() {
        return "Starting migration for endpoint metadata";
    }

    public static final String c() {
        return "Failed to migrate endpoint metadata to DataStore.";
    }

    public final p327z0.f a(p301x0.c sharedPrefs, p327z0.f currentData) {
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.S0
            @Override // Ka.a
            public final Object invoke() {
                return b1.b();
            }
        }, 7, (Object) null);
        z0.f.a<String> aVarG = p327z0.i.g(DataStoreKey.ENDPOINT_LAST_REQUEST_MAP.getKey());
        z0.f.a<String> aVarG2 = p327z0.i.g(DataStoreKey.ENDPOINT_ATTEMPT_COUNT_MAP.getKey());
        if (!currentData.b(aVarG) || !currentData.b(aVarG2)) {
            try {
                p337za.q qVarA = a(sharedPrefs);
                return a(currentData, aVarG, aVarG2, (Map) qVarA.a(), (Map) qVarA.b());
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.T0
                    @Override // Ka.a
                    public final Object invoke() {
                        return b1.c();
                    }
                }, 4, (Object) null);
            }
        }
        return currentData;
    }

    public static final String b(String str) {
        return "Migrated last request timestamp key: " + str;
    }

    public static p337za.q a(p301x0.c cVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map<String, Object> mapB = cVar.b();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : mapB.entrySet()) {
            if (entry.getValue() instanceof Long) {
                linkedHashMap3.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
            String str = (String) entry2.getKey();
            Object value = entry2.getValue();
            b1 b1Var = j1.f24675b;
            C4448t.d(value, "null cannot be cast to non-null type kotlin.Long");
            b1Var.a(str, ((Long) value).longValue(), linkedHashMap, linkedHashMap2);
        }
        return p337za.w.a(linkedHashMap, linkedHashMap2);
    }

    public final void a(final String str, long j10, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        if (Ua.s.N(str, "uri-at-", false, 2, null)) {
            linkedHashMap2.put(str, Long.valueOf(j10));
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.U0
                @Override // Ka.a
                public final Object invoke() {
                    return b1.a(str);
                }
            }, 7, (Object) null);
        } else if (Ua.s.N(str, "uri-", false, 2, null)) {
            linkedHashMap.put(str, Long.valueOf(j10));
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.V0
                @Override // Ka.a
                public final Object invoke() {
                    return b1.b(str);
                }
            }, 7, (Object) null);
        }
    }

    public static final String a(String str) {
        return "Migrated attempt count key: " + str;
    }

    public static p327z0.c a(p327z0.f fVar, z0.f.a aVar, z0.f.a aVar2, Map map, Map map2) {
        String strB;
        p327z0.c cVarD = fVar.d();
        String strB2 = "[]";
        if (!fVar.b(aVar)) {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                companion.getSerializersModule();
                strB = companion.b(new C4458b0(W0.f47548a, C4470h0.f47585a), map);
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                strB = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
            }
            cVarD.k(aVar, strB);
        }
        if (!fVar.b(aVar2)) {
            DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
            try {
                AbstractC4557b.Companion companion2 = AbstractC4557b.INSTANCE;
                companion2.getSerializersModule();
                strB2 = companion2.b(new C4458b0(W0.f47548a, C4470h0.f47585a), map2);
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                if ((map2 instanceof Map) || !(map2 instanceof List)) {
                    strB2 = "{}";
                }
            }
            cVarD.k(aVar2, strB2);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.W0
            @Override // Ka.a
            public final Object invoke() {
                return b1.a();
            }
        }, 7, (Object) null);
        return cVarD;
    }

    public static final String a() {
        return "Endpoint metadata migration completed successfully";
    }
}
