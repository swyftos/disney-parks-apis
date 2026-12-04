package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.PushDeliveryDataStoreProvider$Companion;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"com/braze/storage/PushDeliveryDataStoreProvider$Companion", "", "<init>", "()V", "Ly0/c;", "sharedPrefs", "LA0/f;", "currentData", "migratePushDeliveryEventsToJson", "(Ly0/c;LA0/f;)LA0/f;", "", "PUSH_DELIVERY_DATA_STORE_STORAGE", "Ljava/lang/String;", "PUSH_DELIVERY_STORAGE_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushDeliveryDataStoreProvider$Companion {
    public /* synthetic */ PushDeliveryDataStoreProvider$Companion(kotlin.jvm.internal.k kVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migratePushDeliveryEventsToJson$lambda$0() {
        return "Starting migration for key: " + DataStoreKey.PUSH_DELIVERY_EVENTS.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migratePushDeliveryEventsToJson$lambda$2$lambda$1(String str, Object obj) {
        return "Added PDE with campaign ID: " + str + " and timestamp: " + obj + " from SharedPreferences";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migratePushDeliveryEventsToJson$lambda$4$lambda$3(Map map) {
        return "Migration for " + DataStoreKey.PUSH_DELIVERY_EVENTS.getKey() + " completed successfully with " + map.size() + " entries";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migratePushDeliveryEventsToJson$lambda$5() {
        return "Failed to migrate push delivery events to DataStore.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final A0.f migratePushDeliveryEventsToJson(p118y0.c sharedPrefs, A0.f currentData) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(sharedPrefs, "sharedPrefs");
        kotlin.jvm.internal.t.f(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.Q
            public final Object invoke() {
                return PushDeliveryDataStoreProvider$Companion.migratePushDeliveryEventsToJson$lambda$0();
            }
        }, 7, (Object) null);
        if (currentData.b(A0.i.g(DataStoreKey.PUSH_DELIVERY_EVENTS.getKey()))) {
            return currentData;
        }
        try {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key = entry.getKey();
                final Object value = entry.getValue();
                if (value instanceof Long) {
                    linkedHashMap.put(key, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) h2.f15180c, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.S
                        public final Object invoke() {
                            return PushDeliveryDataStoreProvider$Companion.migratePushDeliveryEventsToJson$lambda$2$lambda$1(key, value);
                        }
                    }, 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.b0(W0.a, lb.h0.a), linkedHashMap);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = "{}";
            }
            A0.c cVarD = currentData.d();
            cVarD.k(A0.i.g(DataStoreKey.PUSH_DELIVERY_EVENTS.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.T
                public final Object invoke() {
                    return PushDeliveryDataStoreProvider$Companion.migratePushDeliveryEventsToJson$lambda$4$lambda$3(linkedHashMap);
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: b3.U
                public final Object invoke() {
                    return PushDeliveryDataStoreProvider$Companion.migratePushDeliveryEventsToJson$lambda$5();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    private PushDeliveryDataStoreProvider$Companion() {
    }
}
