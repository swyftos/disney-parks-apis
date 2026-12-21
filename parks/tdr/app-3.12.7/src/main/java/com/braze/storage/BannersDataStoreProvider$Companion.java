package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.BannersDataStoreProvider$Companion;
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
import p157lb.C4471i;
import p157lb.W0;
import p170mb.AbstractC4557b;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"com/braze/storage/BannersDataStoreProvider$Companion", "", "<init>", "()V", "Lx0/c;", "sharedPrefs", "Lz0/f;", "currentData", "migrateBannerStorageToJson", "(Lx0/c;Lz0/f;)Lz0/f;", "migrateBannerImpressionMapToJson", "", "BANNERS_DATA_STORE_STORAGE", "Ljava/lang/String;", "BANNERS_STORAGE_SHARED_PREFS", "BANNERS_ELIGIBILITY_SHARED_PREFS", "BANNERS_IMPRESSION_LOGGED_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannersDataStoreProvider$Companion {
    public /* synthetic */ BannersDataStoreProvider$Companion(C4440k c4440k) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerImpressionMapToJson$lambda$11$lambda$10() {
        return "Migration for Banners impression map completed successfully.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerImpressionMapToJson$lambda$12() {
        return "Failed to migrate banner impression map to DataStore.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerImpressionMapToJson$lambda$7() {
        return "Starting migration for key: " + DataStoreKey.BANNERS_IMPRESSION_MAP.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerImpressionMapToJson$lambda$9$lambda$8(Object obj, String str) {
        return "Added impression:" + obj + " for banner:" + str + " from SharedPreferences";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerStorageToJson$lambda$0() {
        return "Starting migration for key: " + DataStoreKey.BANNERS.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerStorageToJson$lambda$3$lambda$1(String str) {
        return "Added banner from SharedPreferences key: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerStorageToJson$lambda$3$lambda$2(Object obj) {
        return "Banner value from SharedPreferences: " + obj + " is not a String and will not be migrated to DataStore.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerStorageToJson$lambda$5$lambda$4(List list) {
        return "Migration for banners completed successfully. Migrated " + list.size() + " banners.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerStorageToJson$lambda$6() {
        return "Failed to migrate banner storage to DataStore.";
    }

    public final p327z0.f migrateBannerImpressionMapToJson(p301x0.c sharedPrefs, p327z0.f currentData) {
        String strB;
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.f
            @Override // Ka.a
            public final Object invoke() {
                return BannersDataStoreProvider$Companion.migrateBannerImpressionMapToJson$lambda$7();
            }
        }, 7, (Object) null);
        if (currentData.b(p327z0.i.g(DataStoreKey.BANNERS_IMPRESSION_MAP.getKey()))) {
            return currentData;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key = entry.getKey();
                final Object value = entry.getValue();
                if (value instanceof Boolean) {
                    linkedHashMap.put(key, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) e.f24624d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.g
                        @Override // Ka.a
                        public final Object invoke() {
                            return BannersDataStoreProvider$Companion.migrateBannerImpressionMapToJson$lambda$9$lambda$8(value, key);
                        }
                    }, 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                companion.getSerializersModule();
                strB = companion.b(new C4458b0(W0.f47548a, C4471i.f47588a), linkedHashMap);
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                strB = "{}";
            }
            p327z0.c cVarD = currentData.d();
            cVarD.k(p327z0.i.g(DataStoreKey.BANNERS_IMPRESSION_MAP.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.h
                @Override // Ka.a
                public final Object invoke() {
                    return BannersDataStoreProvider$Companion.migrateBannerImpressionMapToJson$lambda$11$lambda$10();
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e11, false, new Ka.a() { // from class: a3.i
                @Override // Ka.a
                public final Object invoke() {
                    return BannersDataStoreProvider$Companion.migrateBannerImpressionMapToJson$lambda$12();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    public final p327z0.f migrateBannerStorageToJson(p301x0.c sharedPrefs, p327z0.f currentData) {
        String strB;
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.a
            @Override // Ka.a
            public final Object invoke() {
                return BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$0();
            }
        }, 7, (Object) null);
        if (currentData.b(p327z0.i.g(DataStoreKey.BANNERS.getKey()))) {
            return currentData;
        }
        try {
            final ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key = entry.getKey();
                final Object value = entry.getValue();
                if (value instanceof String) {
                    arrayList.add(value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) e.f24624d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.b
                        @Override // Ka.a
                        public final Object invoke() {
                            return BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$3$lambda$1(key);
                        }
                    }, 7, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) e.f24624d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.c
                        @Override // Ka.a
                        public final Object invoke() {
                            return BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$3$lambda$2(value);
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
            cVarD.k(p327z0.i.g(DataStoreKey.BANNERS.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.d
                @Override // Ka.a
                public final Object invoke() {
                    return BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$5$lambda$4(arrayList);
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e11, false, new Ka.a() { // from class: a3.e
                @Override // Ka.a
                public final Object invoke() {
                    return BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$6();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    private BannersDataStoreProvider$Companion() {
    }
}
