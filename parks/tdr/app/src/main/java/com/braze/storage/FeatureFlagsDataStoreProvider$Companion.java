package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.models.FeatureFlag;
import com.braze.storage.FeatureFlagsDataStoreProvider$Companion;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import lb.W0;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"com/braze/storage/FeatureFlagsDataStoreProvider$Companion", "", "<init>", "()V", "Ly0/c;", "sharedPrefs", "LA0/f;", "currentData", "migrateFeatureFlagStorageToJson", "(Ly0/c;LA0/f;)LA0/f;", "migrateFeatureFlagImpressionMapToJson", "", "FEATURE_FLAGS_DATA_STORE_STORAGE", "Ljava/lang/String;", "FEATURE_FLAGS_ELIGIBILITY_SHARED_PREFS", "FEATURE_FLAGS_STORAGE_SHARED_PREFS", "FEATURE_FLAGS_IMPRESSION_LOGGED_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeatureFlagsDataStoreProvider$Companion {
    public /* synthetic */ FeatureFlagsDataStoreProvider$Companion(kotlin.jvm.internal.k kVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagImpressionMapToJson$lambda$10() {
        return "Starting migration for key: " + DataStoreKey.FEATURE_FLAGS_IMPRESSIONS_MAP.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagImpressionMapToJson$lambda$12$lambda$11(Object obj, String str) {
        return "Added impression:" + obj + " for feature flag:" + str + " from SharedPreferences";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagImpressionMapToJson$lambda$14$lambda$13() {
        return "Migration for Feature Flags impression map completed successfully";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagImpressionMapToJson$lambda$15() {
        return "Failed to migrate Feature Flags impression map to DataStore.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagStorageToJson$lambda$0() {
        return "Starting migration for key: " + DataStoreKey.FEATURE_FLAGS.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagStorageToJson$lambda$2$lambda$1(String str) {
        return "Added feature flag from SharedPreferences key: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagStorageToJson$lambda$6$lambda$4(FeatureFlag featureFlag) {
        String str;
        if (featureFlag != null) {
            str = "Successfully decoded feature flag: " + featureFlag.getId();
        } else {
            str = null;
        }
        return String.valueOf(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagStorageToJson$lambda$6$lambda$5(String str) {
        return "Failed to parse FeatureFlag from JSON: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagStorageToJson$lambda$8$lambda$7() {
        return "Migration for feature flags completed successfully";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagStorageToJson$lambda$9() {
        return "Failed to migrate feature flags storage to DataStore.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final A0.f migrateFeatureFlagImpressionMapToJson(p118y0.c sharedPrefs, A0.f currentData) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(sharedPrefs, "sharedPrefs");
        kotlin.jvm.internal.t.f(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.M
            public final Object invoke() {
                return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagImpressionMapToJson$lambda$10();
            }
        }, 7, (Object) null);
        if (currentData.b(A0.i.g(DataStoreKey.FEATURE_FLAGS_IMPRESSIONS_MAP.getKey()))) {
            return currentData;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key = entry.getKey();
                final Object value = entry.getValue();
                if (value instanceof Boolean) {
                    linkedHashMap.put(key, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) z1.f15348d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.N
                        public final Object invoke() {
                            return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagImpressionMapToJson$lambda$12$lambda$11(value, key);
                        }
                    }, 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.b0(W0.a, lb.i.a), linkedHashMap);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = "{}";
            }
            A0.c cVarD = currentData.d();
            cVarD.k(A0.i.g(DataStoreKey.FEATURE_FLAGS_IMPRESSIONS_MAP.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.O
                public final Object invoke() {
                    return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagImpressionMapToJson$lambda$14$lambda$13();
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: b3.P
                public final Object invoke() {
                    return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagImpressionMapToJson$lambda$15();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final A0.f migrateFeatureFlagStorageToJson(p118y0.c sharedPrefs, A0.f currentData) throws NoWhenBranchMatchedException {
        String strB;
        final FeatureFlag featureFlagA;
        kotlin.jvm.internal.t.f(sharedPrefs, "sharedPrefs");
        kotlin.jvm.internal.t.f(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.G
            public final Object invoke() {
                return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$0();
            }
        }, 7, (Object) null);
        if (currentData.b(A0.i.g(DataStoreKey.FEATURE_FLAGS.getKey()))) {
            return currentData;
        }
        try {
            ArrayList<String> arrayList = new ArrayList();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    arrayList.add(value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) z1.f15348d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.H
                        public final Object invoke() {
                            return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$2$lambda$1(key);
                        }
                    }, 7, (Object) null);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (final String str : arrayList) {
                try {
                    featureFlagA = com.braze.support.n.f15372a.a(new JSONObject(str));
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) z1.f15348d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.I
                        public final Object invoke() {
                            return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$6$lambda$4(featureFlagA);
                        }
                    }, 7, (Object) null);
                } catch (Exception e5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) z1.f15348d, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.J
                        public final Object invoke() {
                            return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$6$lambda$5(str);
                        }
                    }, 4, (Object) null);
                    featureFlagA = null;
                }
                if (featureFlagA != null) {
                    arrayList2.add(featureFlagA);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.f(FeatureFlag.Companion.serializer()), arrayList2);
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = arrayList2 instanceof Map ? "{}" : "[]";
            }
            A0.c cVarD = currentData.d();
            cVarD.k(A0.i.g(DataStoreKey.FEATURE_FLAGS.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.K
                public final Object invoke() {
                    return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$8$lambda$7();
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e7) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e7, false, new Ka.a() { // from class: b3.L
                public final Object invoke() {
                    return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$9();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    private FeatureFlagsDataStoreProvider$Companion() {
    }
}
