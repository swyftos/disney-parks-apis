package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.ContentCardsDataStoreProvider$Companion;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.U;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"com/braze/storage/ContentCardsDataStoreProvider$Companion", "", "<init>", "()V", "Ly0/c;", "sharedPrefs", "LA0/f;", "currentData", "migrateContentCardsStorageToJson", "(Ly0/c;LA0/f;)LA0/f;", "migrateContentCardsMetadataToJson", "", "CONTENT_CARDS_DATA_STORE_STORAGE", "Ljava/lang/String;", "CARD_CACHE_SHARED_PREFS", "METADATA_CACHE_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ContentCardsDataStoreProvider$Companion {
    public /* synthetic */ ContentCardsDataStoreProvider$Companion(kotlin.jvm.internal.k kVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsMetadataToJson$lambda$7() {
        return "Starting migration for Content Cards metadata keys.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsMetadataToJson$lambda$8() {
        return "Metadata migration completed successfully";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsMetadataToJson$lambda$9() {
        return "Failed to migrate content cards metadata to DataStore.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsStorageToJson$lambda$0() {
        return "Starting migration for key: " + DataStoreKey.CONTENT_CARDS.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsStorageToJson$lambda$3$lambda$1(String str) {
        return "Added content card from SharedPreferences key: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsStorageToJson$lambda$3$lambda$2(Object obj) {
        return "Content card value from SharedPreferences: " + obj + " is not a String and will not be migrated to DataStore.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsStorageToJson$lambda$5$lambda$4(List list) {
        return "Migration for content cards completed successfully. Migrated " + list.size() + " cards.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsStorageToJson$lambda$6() {
        return "Failed to migrate content cards storage to DataStore.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final A0.f migrateContentCardsMetadataToJson(p118y0.c sharedPrefs, A0.f currentData) throws NoWhenBranchMatchedException {
        String strB;
        String strB2;
        String str = "41.0.0";
        String strB3 = "[]";
        kotlin.jvm.internal.t.f(sharedPrefs, "sharedPrefs");
        kotlin.jvm.internal.t.f(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.o
            public final Object invoke() {
                return ContentCardsDataStoreProvider$Companion.migrateContentCardsMetadataToJson$lambda$7();
            }
        }, 7, (Object) null);
        DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
        if (currentData.b(A0.i.g(dataStoreKey.getKey()))) {
            return currentData;
        }
        try {
            A0.c cVarD = currentData.d();
            Set<String> setE = sharedPrefs.e(dataStoreKey.getKey(), U.d());
            if (setE == null) {
                setE = U.d();
            }
            List listC1 = kotlin.collections.q.c1(setE);
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.f(W0.a), listC1);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
            }
            cVarD.k(A0.i.g(DataStoreKey.DISMISSED_CARDS.getKey()), strB);
            Set<String> setE2 = sharedPrefs.e(DataStoreKey.EXPIRED_CARDS.getKey(), U.d());
            if (setE2 == null) {
                setE2 = U.d();
            }
            List listC2 = kotlin.collections.q.c1(setE2);
            DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar2 = mb.b.d;
                aVar2.d();
                strB2 = aVar2.b(new lb.f(W0.a), listC2);
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB2 = ((listC2 instanceof Map) || listC2 == null) ? "{}" : "[]";
            }
            cVarD.k(A0.i.g(DataStoreKey.EXPIRED_CARDS.getKey()), strB2);
            Set<String> setE3 = sharedPrefs.e(DataStoreKey.TEST_CARDS.getKey(), U.d());
            if (setE3 == null) {
                setE3 = U.d();
            }
            List listC3 = kotlin.collections.q.c1(setE3);
            DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar3 = mb.b.d;
                aVar3.d();
                strB3 = aVar3.b(new lb.f(W0.a), listC3);
            } catch (Exception e7) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.E, (Throwable) e7, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                if ((listC3 instanceof Map) || listC3 == null) {
                    strB3 = "{}";
                }
            }
            cVarD.k(A0.i.g(DataStoreKey.TEST_CARDS.getKey()), strB3);
            DataStoreKey dataStoreKey2 = DataStoreKey.LAST_CARD_UPDATED_AT;
            cVarD.k(A0.i.f(dataStoreKey2.getKey()), Long.valueOf(sharedPrefs.c(dataStoreKey2.getKey(), 0L)));
            DataStoreKey dataStoreKey3 = DataStoreKey.LAST_FULL_CARD_SYNC_AT;
            cVarD.k(A0.i.f(dataStoreKey3.getKey()), Long.valueOf(sharedPrefs.c(dataStoreKey3.getKey(), 0L)));
            DataStoreKey dataStoreKey4 = DataStoreKey.LAST_CARD_STORAGE_UPDATE_TIMESTAMP;
            cVarD.k(A0.i.f(dataStoreKey4.getKey()), Long.valueOf(sharedPrefs.c(dataStoreKey4.getKey(), 0L)));
            DataStoreKey dataStoreKey5 = DataStoreKey.LAST_ACCESSED_SDK_VERSION;
            String strD = sharedPrefs.d(dataStoreKey5.getKey(), "41.0.0");
            if (strD != null) {
                str = strD;
            }
            cVarD.k(A0.i.g(dataStoreKey5.getKey()), str);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.p
                public final Object invoke() {
                    return ContentCardsDataStoreProvider$Companion.migrateContentCardsMetadataToJson$lambda$8();
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e8) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e8, false, new Ka.a() { // from class: b3.q
                public final Object invoke() {
                    return ContentCardsDataStoreProvider$Companion.migrateContentCardsMetadataToJson$lambda$9();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final A0.f migrateContentCardsStorageToJson(p118y0.c sharedPrefs, A0.f currentData) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(sharedPrefs, "sharedPrefs");
        kotlin.jvm.internal.t.f(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.j
            public final Object invoke() {
                return ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$0();
            }
        }, 7, (Object) null);
        if (currentData.b(A0.i.g(DataStoreKey.CONTENT_CARDS.getKey()))) {
            return currentData;
        }
        try {
            final ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, Object> entry : sharedPrefs.b().entrySet()) {
                final String key = entry.getKey();
                final Object value = entry.getValue();
                if (value instanceof String) {
                    arrayList.add(value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) m.f15212d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.k
                        public final Object invoke() {
                            return ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$3$lambda$1(key);
                        }
                    }, 7, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) m.f15212d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.l
                        public final Object invoke() {
                            return ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$3$lambda$2(value);
                        }
                    }, 7, (Object) null);
                }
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
            A0.c cVarD = currentData.d();
            cVarD.k(A0.i.g(DataStoreKey.CONTENT_CARDS.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.m
                public final Object invoke() {
                    return ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$5$lambda$4(arrayList);
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: b3.n
                public final Object invoke() {
                    return ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$6();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    private ContentCardsDataStoreProvider$Companion() {
    }
}
