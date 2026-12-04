package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.ServerConfigDataStoreProvider$Companion;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import lb.W0;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R&\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"com/braze/storage/ServerConfigDataStoreProvider$Companion", "", "<init>", "()V", "Ly0/c;", "sharedPrefs", "LA0/c;", "mutablePrefs", "Lcom/braze/enums/DataStoreKey;", "key", "Lza/G;", "migrateBlocklistedList", "(Ly0/c;LA0/c;Lcom/braze/enums/DataStoreKey;)V", "LA0/f;", "currentData", "migrateBlocklistedLists", "(Ly0/c;LA0/f;)LA0/f;", "", "SERVER_CONFIG_DATA_STORE_STORAGE", "Ljava/lang/String;", "SERVER_CONFIG_SHARED_PREFS", "Ljava/util/concurrent/ConcurrentHashMap;", "Lw0/h;", "serverConfigDataStores", "Ljava/util/concurrent/ConcurrentHashMap;", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServerConfigDataStoreProvider$Companion {
    public /* synthetic */ ServerConfigDataStoreProvider$Companion(kotlin.jvm.internal.k kVar) {
        this();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void migrateBlocklistedList(p118y0.c sharedPrefs, A0.c mutablePrefs, final DataStoreKey key) throws NoWhenBranchMatchedException {
        String strB;
        try {
            String strD = sharedPrefs.d(key.getKey(), null);
            if (strD != null && !Ua.s.i0(strD)) {
                JSONArray jSONArray = new JSONArray(strD);
                final ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i5 = 0; i5 < length; i5++) {
                    String string = jSONArray.getString(i5);
                    kotlin.jvm.internal.t.e(string, "getString(...)");
                    arrayList.add(string);
                }
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    mb.b.a aVar = mb.b.d;
                    aVar.d();
                    strB = aVar.b(new lb.f(W0.a), arrayList);
                } catch (Exception e5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                    strB = arrayList instanceof Map ? "{}" : "[]";
                }
                mutablePrefs.k(A0.i.g(key.getKey()), strB);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.j0
                    public final Object invoke() {
                        return ServerConfigDataStoreProvider$Companion.migrateBlocklistedList$lambda$4(key, arrayList);
                    }
                }, 7, (Object) null);
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.k0
                public final Object invoke() {
                    return ServerConfigDataStoreProvider$Companion.migrateBlocklistedList$lambda$5(key);
                }
            }, 7, (Object) null);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: b3.l0
                public final Object invoke() {
                    return ServerConfigDataStoreProvider$Companion.migrateBlocklistedList$lambda$6(key);
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedList$lambda$4(DataStoreKey dataStoreKey, List list) {
        return "Migrated " + dataStoreKey.getKey() + " with " + list.size() + " items.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedList$lambda$5(DataStoreKey dataStoreKey) {
        return "No data found for " + dataStoreKey.getKey() + ", skipping";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedList$lambda$6(DataStoreKey dataStoreKey) {
        return "Failed to migrate " + dataStoreKey.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedLists$lambda$0() {
        return "Starting migration for blocklisted lists";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedLists$lambda$1() {
        return "Blocklisted lists already migrated, skipping";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedLists$lambda$2() {
        return "Migration for blocklisted lists completed successfully";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedLists$lambda$3() {
        return "Failed to migrate blocklisted lists to DataStore";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final A0.f migrateBlocklistedLists(p118y0.c sharedPrefs, A0.f currentData) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(sharedPrefs, "sharedPrefs");
        kotlin.jvm.internal.t.f(currentData, "currentData");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.f0
            public final Object invoke() {
                return ServerConfigDataStoreProvider$Companion.migrateBlocklistedLists$lambda$0();
            }
        }, 7, (Object) null);
        DataStoreKey dataStoreKey = DataStoreKey.BLOCKLISTED_EVENTS;
        if (!currentData.b(A0.i.g(dataStoreKey.getKey()))) {
            DataStoreKey dataStoreKey2 = DataStoreKey.BLOCKLISTED_ATTRIBUTES;
            if (!currentData.b(A0.i.g(dataStoreKey2.getKey()))) {
                DataStoreKey dataStoreKey3 = DataStoreKey.BLOCKLISTED_PURCHASES;
                if (!currentData.b(A0.i.g(dataStoreKey3.getKey()))) {
                    try {
                        A0.c cVarD = currentData.d();
                        migrateBlocklistedList(sharedPrefs, cVarD, dataStoreKey);
                        migrateBlocklistedList(sharedPrefs, cVarD, dataStoreKey2);
                        migrateBlocklistedList(sharedPrefs, cVarD, dataStoreKey3);
                        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.g0
                            public final Object invoke() {
                                return ServerConfigDataStoreProvider$Companion.migrateBlocklistedLists$lambda$2();
                            }
                        }, 7, (Object) null);
                        return cVarD;
                    } catch (Exception e5) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.h0
                            public final Object invoke() {
                                return ServerConfigDataStoreProvider$Companion.migrateBlocklistedLists$lambda$3();
                            }
                        }, 4, (Object) null);
                        return currentData;
                    }
                }
            }
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.i0
            public final Object invoke() {
                return ServerConfigDataStoreProvider$Companion.migrateBlocklistedLists$lambda$1();
            }
        }, 7, (Object) null);
        return currentData;
    }

    private ServerConfigDataStoreProvider$Companion() {
    }
}
