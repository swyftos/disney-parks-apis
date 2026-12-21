package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.PushMaxDataStoreProvider$Companion;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p157lb.C4458b0;
import p157lb.C4470h0;
import p157lb.W0;
import p170mb.AbstractC4557b;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"com/braze/storage/PushMaxDataStoreProvider$Companion", "", "<init>", "()V", "Lx0/c;", "sharedPrefs", "Lz0/f;", "currentData", "migratePushMaxStorageToJson", "(Lx0/c;Lz0/f;)Lz0/f;", "", "PUSH_MAX_DATA_STORE_STORAGE", "Ljava/lang/String;", "PUSH_MAX_STORAGE_SHARED_PREFS", "PUSH_MAX_METADATA_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushMaxDataStoreProvider$Companion {
    public /* synthetic */ PushMaxDataStoreProvider$Companion(C4440k c4440k) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migratePushMaxStorageToJson$lambda$0() {
        return "Starting migration for key: " + DataStoreKey.PUSH_MAX_CAMPAIGNS.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migratePushMaxStorageToJson$lambda$3$lambda$1(String str, Object obj) {
        return "Added push max campaign from SharedPreferences key: " + str + " with timestamp: " + obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migratePushMaxStorageToJson$lambda$3$lambda$2(Object obj) {
        return "Push max campaign value from SharedPreferences: " + obj + " is not a Long and will not be migrated to DataStore.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migratePushMaxStorageToJson$lambda$5$lambda$4(Map map) {
        return "Migration for push max campaigns completed successfully. Migrated " + map.size() + " campaigns.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migratePushMaxStorageToJson$lambda$6() {
        return "Failed to migrate push max storage to DataStore.";
    }

    public final p327z0.f migratePushMaxStorageToJson(p301x0.c sharedPrefs, p327z0.f currentData) {
        String strB;
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.V
            @Override // Ka.a
            public final Object invoke() {
                return PushMaxDataStoreProvider$Companion.migratePushMaxStorageToJson$lambda$0();
            }
        }, 7, (Object) null);
        if (currentData.b(p327z0.i.g(DataStoreKey.PUSH_MAX_CAMPAIGNS.getKey()))) {
            return currentData;
        }
        try {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key = entry.getKey();
                final Object value = entry.getValue();
                if (value instanceof Long) {
                    linkedHashMap.put(key, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) o2.f24720d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.W
                        @Override // Ka.a
                        public final Object invoke() {
                            return PushMaxDataStoreProvider$Companion.migratePushMaxStorageToJson$lambda$3$lambda$1(key, value);
                        }
                    }, 7, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) o2.f24720d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.X
                        @Override // Ka.a
                        public final Object invoke() {
                            return PushMaxDataStoreProvider$Companion.migratePushMaxStorageToJson$lambda$3$lambda$2(value);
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
            cVarD.k(p327z0.i.g(DataStoreKey.PUSH_MAX_CAMPAIGNS.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.Y
                @Override // Ka.a
                public final Object invoke() {
                    return PushMaxDataStoreProvider$Companion.migratePushMaxStorageToJson$lambda$5$lambda$4(linkedHashMap);
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e11, false, new Ka.a() { // from class: a3.Z
                @Override // Ka.a
                public final Object invoke() {
                    return PushMaxDataStoreProvider$Companion.migratePushMaxStorageToJson$lambda$6();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    private PushMaxDataStoreProvider$Companion() {
    }
}
