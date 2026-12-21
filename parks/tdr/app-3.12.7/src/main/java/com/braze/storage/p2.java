package com.braze.storage;

import com.braze.storage.p2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p157lb.C4465f;
import p157lb.W0;
import p170mb.AbstractC4557b;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class p2 {
    public static final String b(String str) {
        return "Migrated Int key: " + str;
    }

    public static final String c(String str) {
        return "Migrated Boolean key: " + str;
    }

    public final p327z0.f a(p301x0.c sharedPrefs, p327z0.f currentData) {
        String strB;
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.F2
            @Override // Ka.a
            public final Object invoke() {
                return p2.a();
            }
        }, 7, (Object) null);
        try {
            p327z0.c cVarD = currentData.d();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key = entry.getKey();
                final Object value = entry.getValue();
                if (value instanceof String) {
                    cVarD.k(p327z0.i.g(key), value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.G2
                        @Override // Ka.a
                        public final Object invoke() {
                            return p2.a(key);
                        }
                    }, 7, (Object) null);
                } else if (value instanceof Integer) {
                    cVarD.k(p327z0.i.e(key), value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.H2
                        @Override // Ka.a
                        public final Object invoke() {
                            return p2.b(key);
                        }
                    }, 7, (Object) null);
                } else if (value instanceof Boolean) {
                    cVarD.k(p327z0.i.a(key), value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.I2
                        @Override // Ka.a
                        public final Object invoke() {
                            return p2.c(key);
                        }
                    }, 7, (Object) null);
                } else if (value instanceof Set) {
                    final Set set = value != null ? (Set) value : null;
                    if (set != null) {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        List listC1 = C4423q.c1(set);
                        try {
                            AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                            companion.getSerializersModule();
                            strB = companion.b(new C4465f(W0.f47548a), listC1);
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                            strB = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
                        }
                        cVarD.k(p327z0.i.g(key), strB);
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.J2
                            @Override // Ka.a
                            public final Object invoke() {
                                return p2.a(key, set);
                            }
                        }, 7, (Object) null);
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: a3.K2
                            @Override // Ka.a
                            public final Object invoke() {
                                return p2.a(value);
                            }
                        }, 6, (Object) null);
                    }
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: a3.L2
                        @Override // Ka.a
                        public final Object invoke() {
                            return p2.a(key, value);
                        }
                    }, 6, (Object) null);
                }
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.M2
                @Override // Ka.a
                public final Object invoke() {
                    return p2.c();
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e11, false, new Ka.a() { // from class: a3.N2
                @Override // Ka.a
                public final Object invoke() {
                    return p2.b();
                }
            }, 4, (Object) null);
            return currentData;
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
