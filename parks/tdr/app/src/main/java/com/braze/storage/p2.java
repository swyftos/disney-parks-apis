package com.braze.storage;

import com.braze.storage.p2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class p2 {
    public static final String b(String str) {
        return "Migrated Int key: " + str;
    }

    public static final String c(String str) {
        return "Migrated Boolean key: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final A0.f a(p118y0.c cVar, A0.f fVar) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(cVar, "sharedPrefs");
        kotlin.jvm.internal.t.f(fVar, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.F2
            public final Object invoke() {
                return p2.a();
            }
        }, 7, (Object) null);
        try {
            A0.c cVarD = fVar.d();
            for (Map.Entry<String, Object> entry : cVar.b().entrySet()) {
                final String key = entry.getKey();
                final Object value = entry.getValue();
                if (value instanceof String) {
                    cVarD.k(A0.i.g(key), value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.G2
                        public final Object invoke() {
                            return p2.a(key);
                        }
                    }, 7, (Object) null);
                } else if (value instanceof Integer) {
                    cVarD.k(A0.i.e(key), value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.H2
                        public final Object invoke() {
                            return p2.b(key);
                        }
                    }, 7, (Object) null);
                } else if (value instanceof Boolean) {
                    cVarD.k(A0.i.a(key), value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.I2
                        public final Object invoke() {
                            return p2.c(key);
                        }
                    }, 7, (Object) null);
                } else if (value instanceof Set) {
                    final Set set = value != null ? (Set) value : null;
                    if (set != null) {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        List listC1 = kotlin.collections.q.c1(set);
                        try {
                            mb.b.a aVar = mb.b.d;
                            aVar.d();
                            strB = aVar.b(new lb.f(W0.a), listC1);
                        } catch (Exception e5) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                            strB = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
                        }
                        cVarD.k(A0.i.g(key), strB);
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.J2
                            public final Object invoke() {
                                return p2.a(key, set);
                            }
                        }, 7, (Object) null);
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.K2
                            public final Object invoke() {
                                return p2.a(value);
                            }
                        }, 6, (Object) null);
                    }
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.L2
                        public final Object invoke() {
                            return p2.a(key, value);
                        }
                    }, 6, (Object) null);
                }
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.M2
                public final Object invoke() {
                    return p2.c();
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: b3.N2
                public final Object invoke() {
                    return p2.b();
                }
            }, 4, (Object) null);
            return fVar;
        }
    }

    public static final String b() {
        return "Failed to migrate runtime configuration to DataStore.";
    }

    public static final String c() {
        return "Migration for RuntimeAppConfiguration completed successfully.";
    }

    public static final String a() {
        return "Starting migration for RuntimeAppConfiguration";
    }

    public static final String a(String str) {
        return "Migrated String key: " + str;
    }

    public static final String a(String str, Set set) {
        return "Migrated StringSet key: " + str + " with " + set.size() + " items";
    }

    public static final String a(Object obj) {
        return "StringSet value from SharedPreferences: " + obj + " could not be cast to Set<String> and will not be migrated.";
    }

    public static final String a(String str, Object obj) {
        return "Unknown type for key: " + str + ", value: " + obj + " (type: " + (obj != null ? obj.getClass().getSimpleName() : null) + ") - skipping migration";
    }
}
