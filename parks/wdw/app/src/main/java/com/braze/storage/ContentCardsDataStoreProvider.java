package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.ContentCardsDataStoreProvider;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.StringUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0011\u0010\nR\u001b\u0010\u0015\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR&\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/braze/storage/ContentCardsDataStoreProvider;", "Lcom/braze/storage/DataStoreProvider;", "Landroid/content/Context;", "context", ResidentOffersDataFactory.EMPTY_STRING, "userId", "apiKey", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "getDataStoreFileName", "()Ljava/lang/String;", "Lg5/i;", "Lk5/f;", "getDataStore", "()Lg5/i;", "Ljava/lang/String;", "getUserId", "getApiKey", "cacheFileSuffix$delegate", "Lkotlin/Lazy;", "getCacheFileSuffix", "cacheFileSuffix", "Ljava/util/concurrent/ConcurrentHashMap;", "getDataStoreCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "dataStoreCache", "Companion", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ContentCardsDataStoreProvider extends DataStoreProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap<String, g5.i<k5.f>> contentCardsDataStores = new ConcurrentHashMap<>();
    private final String apiKey;

    /* JADX INFO: renamed from: cacheFileSuffix$delegate, reason: from kotlin metadata */
    private final Lazy cacheFileSuffix;
    private final String userId;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/braze/storage/ContentCardsDataStoreProvider$Companion;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Li5/c;", "sharedPrefs", "Lk5/f;", "currentData", "migrateContentCardsStorageToJson", "(Li5/c;Lk5/f;)Lk5/f;", "migrateContentCardsMetadataToJson", ResidentOffersDataFactory.EMPTY_STRING, "CONTENT_CARDS_DATA_STORE_STORAGE", "Ljava/lang/String;", "CARD_CACHE_SHARED_PREFS", "METADATA_CACHE_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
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
        public final k5.f migrateContentCardsMetadataToJson(i5.c sharedPrefs, k5.f currentData) throws NoWhenBranchMatchedException {
            String strEncodeToString;
            String strEncodeToString2;
            String str = "40.0.2";
            String strEncodeToString3 = "[]";
            Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
            Intrinsics.checkNotNullParameter(currentData, "currentData");
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.q
                public final Object invoke() {
                    return ContentCardsDataStoreProvider.Companion.migrateContentCardsMetadataToJson$lambda$7();
                }
            }, 7, (Object) null);
            DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
            if (currentData.b(k5.i.g(dataStoreKey.getKey()))) {
                return currentData;
            }
            try {
                k5.c cVarD = currentData.d();
                Set setE = sharedPrefs.e(dataStoreKey.getKey(), SetsKt.emptySet());
                if (setE == null) {
                    setE = SetsKt.emptySet();
                }
                List list = CollectionsKt.toList(setE);
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    Json.Default r0 = Json.Default;
                    r0.getSerializersModule();
                    strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list);
                } catch (Exception e) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                    strEncodeToString = (!(list instanceof Map) && (list instanceof List)) ? "[]" : "{}";
                }
                cVarD.k(k5.i.g(DataStoreKey.DISMISSED_CARDS.getKey()), strEncodeToString);
                Set setE2 = sharedPrefs.e(DataStoreKey.EXPIRED_CARDS.getKey(), SetsKt.emptySet());
                if (setE2 == null) {
                    setE2 = SetsKt.emptySet();
                }
                List list2 = CollectionsKt.toList(setE2);
                DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                try {
                    Json.Default r1 = Json.Default;
                    r1.getSerializersModule();
                    strEncodeToString2 = r1.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list2);
                } catch (Exception e2) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                    strEncodeToString2 = (!(list2 instanceof Map) && (list2 instanceof List)) ? "[]" : "{}";
                }
                cVarD.k(k5.i.g(DataStoreKey.EXPIRED_CARDS.getKey()), strEncodeToString2);
                Set setE3 = sharedPrefs.e(DataStoreKey.TEST_CARDS.getKey(), SetsKt.emptySet());
                if (setE3 == null) {
                    setE3 = SetsKt.emptySet();
                }
                List list3 = CollectionsKt.toList(setE3);
                DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
                try {
                    Json.Default r2 = Json.Default;
                    r2.getSerializersModule();
                    strEncodeToString3 = r2.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list3);
                } catch (Exception e3) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.E, (Throwable) e3, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                    if ((list3 instanceof Map) || !(list3 instanceof List)) {
                        strEncodeToString3 = "{}";
                    }
                }
                cVarD.k(k5.i.g(DataStoreKey.TEST_CARDS.getKey()), strEncodeToString3);
                DataStoreKey dataStoreKey2 = DataStoreKey.LAST_CARD_UPDATED_AT;
                cVarD.k(k5.i.f(dataStoreKey2.getKey()), Long.valueOf(sharedPrefs.c(dataStoreKey2.getKey(), 0L)));
                DataStoreKey dataStoreKey3 = DataStoreKey.LAST_FULL_CARD_SYNC_AT;
                cVarD.k(k5.i.f(dataStoreKey3.getKey()), Long.valueOf(sharedPrefs.c(dataStoreKey3.getKey(), 0L)));
                DataStoreKey dataStoreKey4 = DataStoreKey.LAST_CARD_STORAGE_UPDATE_TIMESTAMP;
                cVarD.k(k5.i.f(dataStoreKey4.getKey()), Long.valueOf(sharedPrefs.c(dataStoreKey4.getKey(), 0L)));
                DataStoreKey dataStoreKey5 = DataStoreKey.LAST_ACCESSED_SDK_VERSION;
                String strD = sharedPrefs.d(dataStoreKey5.getKey(), "40.0.2");
                if (strD != null) {
                    str = strD;
                }
                cVarD.k(k5.i.g(dataStoreKey5.getKey()), str);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.r
                    public final Object invoke() {
                        return ContentCardsDataStoreProvider.Companion.migrateContentCardsMetadataToJson$lambda$8();
                    }
                }, 7, (Object) null);
                return cVarD;
            } catch (Exception e4) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e4, false, new Function0() { // from class: ag.s
                    public final Object invoke() {
                        return ContentCardsDataStoreProvider.Companion.migrateContentCardsMetadataToJson$lambda$9();
                    }
                }, 4, (Object) null);
                return currentData;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final k5.f migrateContentCardsStorageToJson(i5.c sharedPrefs, k5.f currentData) throws NoWhenBranchMatchedException {
            String strEncodeToString;
            Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
            Intrinsics.checkNotNullParameter(currentData, "currentData");
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.l
                public final Object invoke() {
                    return ContentCardsDataStoreProvider.Companion.migrateContentCardsStorageToJson$lambda$0();
                }
            }, 7, (Object) null);
            if (currentData.b(k5.i.g(DataStoreKey.CONTENT_CARDS.getKey()))) {
                return currentData;
            }
            try {
                final ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                    final String str = (String) entry.getKey();
                    final Object value = entry.getValue();
                    if (value instanceof String) {
                        arrayList.add(value);
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) ContentCardsDataStoreProvider.INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.m
                            public final Object invoke() {
                                return ContentCardsDataStoreProvider.Companion.migrateContentCardsStorageToJson$lambda$3$lambda$1(str);
                            }
                        }, 7, (Object) null);
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) ContentCardsDataStoreProvider.INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.n
                            public final Object invoke() {
                                return ContentCardsDataStoreProvider.Companion.migrateContentCardsStorageToJson$lambda$3$lambda$2(value);
                            }
                        }, 7, (Object) null);
                    }
                }
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    Json.Default r0 = Json.Default;
                    r0.getSerializersModule();
                    strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), arrayList);
                } catch (Exception e) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                    strEncodeToString = arrayList instanceof Map ? "{}" : "[]";
                }
                k5.c cVarD = currentData.d();
                cVarD.k(k5.i.g(DataStoreKey.CONTENT_CARDS.getKey()), strEncodeToString);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.o
                    public final Object invoke() {
                        return ContentCardsDataStoreProvider.Companion.migrateContentCardsStorageToJson$lambda$5$lambda$4(arrayList);
                    }
                }, 7, (Object) null);
                return cVarD;
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e2, false, new Function0() { // from class: ag.p
                    public final Object invoke() {
                        return ContentCardsDataStoreProvider.Companion.migrateContentCardsStorageToJson$lambda$6();
                    }
                }, 4, (Object) null);
                return currentData;
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentCardsDataStoreProvider(final Context context, String str, String str2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "apiKey");
        this.userId = str;
        this.apiKey = str2;
        this.cacheFileSuffix = LazyKt.lazy(new Function0() { // from class: ag.k
            public final Object invoke() {
                return ContentCardsDataStoreProvider.cacheFileSuffix_delegate$lambda$0(context, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cacheFileSuffix_delegate$lambda$0(Context context, ContentCardsDataStoreProvider contentCardsDataStoreProvider) {
        return StringUtils.getCacheFileSuffix(context, contentCardsDataStoreProvider.userId, contentCardsDataStoreProvider.apiKey);
    }

    private final String getCacheFileSuffix() {
        return (String) this.cacheFileSuffix.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object getDataStore$migrateContentCardsMetadataToJson(Companion companion, i5.c cVar, k5.f fVar, Continuation continuation) {
        return companion.migrateContentCardsMetadataToJson(cVar, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object getDataStore$migrateContentCardsStorageToJson(Companion companion, i5.c cVar, k5.f fVar, Continuation continuation) {
        return companion.migrateContentCardsStorageToJson(cVar, fVar);
    }

    @Override // com.braze.storage.DataStoreProvider
    public g5.i<k5.f> getDataStore() {
        Context context = getContext();
        String str = "com.appboy.storage.content_cards_storage_provider.cards" + getCacheFileSuffix();
        Companion companion = INSTANCE;
        return createOrGetDataStore(CollectionsKt.listOf(new i5.a[]{new i5.a(context, str, (Set) null, (Function2) null, new h(companion), 12, (DefaultConstructorMarker) null), new i5.a(getContext(), "com.braze.storage.content_cards_storage_provider.metadata" + getCacheFileSuffix(), (Set) null, (Function2) null, new i(companion), 12, (DefaultConstructorMarker) null)}));
    }

    @Override // com.braze.storage.DataStoreProvider
    public ConcurrentHashMap<String, g5.i<k5.f>> getDataStoreCache() {
        return contentCardsDataStores;
    }

    @Override // com.braze.storage.DataStoreProvider
    public String getDataStoreFileName() {
        return "com.braze.contentcards." + getCacheFileSuffix();
    }
}
