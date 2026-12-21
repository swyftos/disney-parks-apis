package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.TriggerDataStoreProvider$Companion;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p157lb.C4458b0;
import p157lb.C4465f;
import p157lb.C4470h0;
import p157lb.W0;
import p170mb.AbstractC4557b;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"com/braze/storage/TriggerDataStoreProvider$Companion", "", "<init>", "()V", "Lx0/c;", "sharedPrefs", "Lz0/f;", "currentData", "migrateTriggersStorageToJson", "(Lx0/c;Lz0/f;)Lz0/f;", "migrateTriggersReeligibilityToJson", "", "TRIGGERS_DATA_STORE_STORAGE", "Ljava/lang/String;", "TRIGGERS_STORAGE_SHARED_PREFS", "TRIGGERS_REELIGIBILITY_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TriggerDataStoreProvider$Companion {
    public /* synthetic */ TriggerDataStoreProvider$Companion(C4440k c4440k) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateTriggersReeligibilityToJson$lambda$11$lambda$10(String str) {
        return "Added timestamp for trigger:" + str + " from SharedPreferences";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateTriggersReeligibilityToJson$lambda$13$lambda$12() {
        return "Migration for " + DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP.getKey() + " completed successfully";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateTriggersReeligibilityToJson$lambda$14() {
        return "Failed to migrate triggers reeligibility map to DataStore.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateTriggersReeligibilityToJson$lambda$8() {
        return "Starting migration for key: " + DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateTriggersReeligibilityToJson$lambda$9() {
        return "Migration already completed for triggered actions impression maps. Skipping.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateTriggersStorageToJson$lambda$0() {
        return "Starting migration for key: " + DataStoreKey.TRIGGERED_ACTIONS.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateTriggersStorageToJson$lambda$1() {
        return "Migration already completed for triggered actions. Skipping.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateTriggersStorageToJson$lambda$4$lambda$2(String str) {
        return "Added triggered action from SharedPreferences key: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateTriggersStorageToJson$lambda$4$lambda$3(String str, Object obj) {
        return "Triggered action with key:" + str + " and value:" + obj + " from SharedPreferences has an invalid value and will not be migrated to DataStore.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateTriggersStorageToJson$lambda$6$lambda$5(List list) {
        return "Migration for triggered actions completed successfully. Migrated " + list.size() + " actions.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateTriggersStorageToJson$lambda$7() {
        return "Failed to migrate triggered actions to DataStore.";
    }

    public final p327z0.f migrateTriggersReeligibilityToJson(p301x0.c sharedPrefs, p327z0.f currentData) {
        String strB;
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.q0
            @Override // Ka.a
            public final Object invoke() {
                return TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$8();
            }
        }, 7, (Object) null);
        if (currentData.b(p327z0.i.g(DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP.getKey()))) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.s0
                @Override // Ka.a
                public final Object invoke() {
                    return TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$9();
                }
            }, 7, (Object) null);
            return currentData;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Long) {
                    linkedHashMap.put(key, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) m3.f24700d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.t0
                        @Override // Ka.a
                        public final Object invoke() {
                            return TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$11$lambda$10(key);
                        }
                    }, 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                companion.getSerializersModule();
                strB = companion.b(new C4458b0(W0.f47548a, C4470h0.f47585a), linkedHashMap);
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                strB = "{}";
            }
            p327z0.c cVarD = currentData.d();
            cVarD.k(p327z0.i.g(DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.u0
                @Override // Ka.a
                public final Object invoke() {
                    return TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$13$lambda$12();
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e11, false, new Ka.a() { // from class: a3.v0
                @Override // Ka.a
                public final Object invoke() {
                    return TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$14();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    public final p327z0.f migrateTriggersStorageToJson(p301x0.c sharedPrefs, p327z0.f currentData) {
        String strB;
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.w0
            @Override // Ka.a
            public final Object invoke() {
                return TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$0();
            }
        }, 7, (Object) null);
        if (currentData.b(p327z0.i.g(DataStoreKey.TRIGGERED_ACTIONS.getKey()))) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.x0
                @Override // Ka.a
                public final Object invoke() {
                    return TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$1();
                }
            }, 7, (Object) null);
            return currentData;
        }
        try {
            final ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key = entry.getKey();
                final Object value = entry.getValue();
                if (!(value instanceof String) || Ua.s.i0((CharSequence) value)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) m3.f24700d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.z0
                        @Override // Ka.a
                        public final Object invoke() {
                            return TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$4$lambda$3(key, value);
                        }
                    }, 7, (Object) null);
                } else {
                    arrayList.add(value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) m3.f24700d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.y0
                        @Override // Ka.a
                        public final Object invoke() {
                            return TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$4$lambda$2(key);
                        }
                    }, 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                companion.getSerializersModule();
                strB = companion.b(new C4465f(W0.f47548a), arrayList);
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                strB = arrayList instanceof Map ? "{}" : "[]";
            }
            p327z0.c cVarD = currentData.d();
            cVarD.k(p327z0.i.g(DataStoreKey.TRIGGERED_ACTIONS.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.A0
                @Override // Ka.a
                public final Object invoke() {
                    return TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$6$lambda$5(arrayList);
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e11, false, new Ka.a() { // from class: a3.r0
                @Override // Ka.a
                public final Object invoke() {
                    return TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$7();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    private TriggerDataStoreProvider$Companion() {
    }
}
