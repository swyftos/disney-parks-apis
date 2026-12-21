package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.SessionStorageDataStoreProvider$Companion;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p157lb.C4458b0;
import p157lb.W0;
import p170mb.AbstractC4557b;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"com/braze/storage/SessionStorageDataStoreProvider$Companion", "", "<init>", "()V", "Lx0/c;", "sharedPrefs", "Lz0/f;", "currentData", "migrateSealedSessionsMapToJson", "(Lx0/c;Lz0/f;)Lz0/f;", "", "SESSION_STORAGE", "Ljava/lang/String;", "SESSION_STORAGE_SHAREDPREFS_NAME", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SessionStorageDataStoreProvider$Companion {
    public /* synthetic */ SessionStorageDataStoreProvider$Companion(C4440k c4440k) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateSealedSessionsMapToJson$lambda$0() {
        return "Starting migration for key: " + DataStoreKey.SESSION_STORAGE_MAP.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateSealedSessionsMapToJson$lambda$2$lambda$1(String str) {
        return "Migrated sealed session with key: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateSealedSessionsMapToJson$lambda$4$lambda$3(Map map) {
        return "Migration for sealed sessions completed. Migrated " + map.size() + " sessions.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateSealedSessionsMapToJson$lambda$5() {
        return "Failed to migrate sealed sessions map to DataStore.";
    }

    public final p327z0.f migrateSealedSessionsMapToJson(p301x0.c sharedPrefs, p327z0.f currentData) {
        String strB;
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.m0
            @Override // Ka.a
            public final Object invoke() {
                return SessionStorageDataStoreProvider$Companion.migrateSealedSessionsMapToJson$lambda$0();
            }
        }, 7, (Object) null);
        if (currentData.b(p327z0.i.g(DataStoreKey.SESSION_STORAGE_MAP.getKey()))) {
            return currentData;
        }
        try {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key = entry.getKey();
                Object value = entry.getValue();
                if (!C4448t.a(key, DataStoreKey.CURRENT_OPEN_SESSION_ID.getKey()) && (value instanceof String)) {
                    linkedHashMap.put(key, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) d3.f24619d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.n0
                        @Override // Ka.a
                        public final Object invoke() {
                            return SessionStorageDataStoreProvider$Companion.migrateSealedSessionsMapToJson$lambda$2$lambda$1(key);
                        }
                    }, 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                companion.getSerializersModule();
                W0 w10 = W0.f47548a;
                strB = companion.b(new C4458b0(w10, w10), linkedHashMap);
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                strB = "{}";
            }
            p327z0.c cVarD = currentData.d();
            cVarD.k(p327z0.i.g(DataStoreKey.SESSION_STORAGE_MAP.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.o0
                @Override // Ka.a
                public final Object invoke() {
                    return SessionStorageDataStoreProvider$Companion.migrateSealedSessionsMapToJson$lambda$4$lambda$3(linkedHashMap);
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e11, false, new Ka.a() { // from class: a3.p0
                @Override // Ka.a
                public final Object invoke() {
                    return SessionStorageDataStoreProvider$Companion.migrateSealedSessionsMapToJson$lambda$5();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    private SessionStorageDataStoreProvider$Companion() {
    }
}
