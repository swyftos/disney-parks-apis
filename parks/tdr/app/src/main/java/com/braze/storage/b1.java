package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.b1;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b1 {
    public static final String b() {
        return "Starting migration for endpoint metadata";
    }

    public static final String c() {
        return "Failed to migrate endpoint metadata to DataStore.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final A0.f a(p118y0.c cVar, A0.f fVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(cVar, "sharedPrefs");
        kotlin.jvm.internal.t.f(fVar, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.S0
            public final Object invoke() {
                return b1.b();
            }
        }, 7, (Object) null);
        A0.f.a<String> aVarG = A0.i.g(DataStoreKey.ENDPOINT_LAST_REQUEST_MAP.getKey());
        A0.f.a<String> aVarG2 = A0.i.g(DataStoreKey.ENDPOINT_ATTEMPT_COUNT_MAP.getKey());
        if (!fVar.b(aVarG) || !fVar.b(aVarG2)) {
            try {
                za.q qVarA = a(cVar);
                return a(fVar, aVarG, aVarG2, (Map) qVarA.a(), (Map) qVarA.b());
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.T0
                    public final Object invoke() {
                        return b1.c();
                    }
                }, 4, (Object) null);
            }
        }
        return fVar;
    }

    public static final String b(String str) {
        return "Migrated last request timestamp key: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static za.q a(p118y0.c cVar) throws NoWhenBranchMatchedException {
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
            b1 b1Var = j1.f15197b;
            kotlin.jvm.internal.t.d(value, "null cannot be cast to non-null type kotlin.Long");
            b1Var.a(str, ((Long) value).longValue(), linkedHashMap, linkedHashMap2);
        }
        return za.w.a(linkedHashMap, linkedHashMap2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str, long j5, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) throws NoWhenBranchMatchedException {
        if (Ua.s.N(str, "uri-at-", false, 2, (Object) null)) {
            linkedHashMap2.put(str, Long.valueOf(j5));
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.U0
                public final Object invoke() {
                    return b1.a(str);
                }
            }, 7, (Object) null);
        } else if (Ua.s.N(str, "uri-", false, 2, (Object) null)) {
            linkedHashMap.put(str, Long.valueOf(j5));
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.V0
                public final Object invoke() {
                    return b1.b(str);
                }
            }, 7, (Object) null);
        }
    }

    public static final String a(String str) {
        return "Migrated attempt count key: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static A0.c a(A0.f fVar, A0.f.a aVar, A0.f.a aVar2, Map map, Map map2) throws NoWhenBranchMatchedException {
        String strB;
        A0.c cVarD = fVar.d();
        String strB2 = "[]";
        if (!fVar.b(aVar)) {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar3 = mb.b.d;
                aVar3.d();
                strB = aVar3.b(new lb.b0(W0.a, lb.h0.a), map);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
            }
            cVarD.k(aVar, strB);
        }
        if (!fVar.b(aVar2)) {
            DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar4 = mb.b.d;
                aVar4.d();
                strB2 = aVar4.b(new lb.b0(W0.a, lb.h0.a), map2);
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                if ((map2 instanceof Map) || !(map2 instanceof List)) {
                    strB2 = "{}";
                }
            }
            cVarD.k(aVar2, strB2);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.W0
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
