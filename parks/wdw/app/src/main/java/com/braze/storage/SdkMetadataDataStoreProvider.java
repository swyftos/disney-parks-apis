package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.SdkMetadataDataStoreProvider;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.StringUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0011\u0010\nR\u001b\u0010\u0015\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR&\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/braze/storage/SdkMetadataDataStoreProvider;", "Lcom/braze/storage/DataStoreProvider;", "Landroid/content/Context;", "context", ResidentOffersDataFactory.EMPTY_STRING, "userId", "apiKey", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "getDataStoreFileName", "()Ljava/lang/String;", "Lg5/i;", "Lk5/f;", "getDataStore", "()Lg5/i;", "Ljava/lang/String;", "getUserId", "getApiKey", "cacheFileSuffix$delegate", "Lkotlin/Lazy;", "getCacheFileSuffix", "cacheFileSuffix", "Ljava/util/concurrent/ConcurrentHashMap;", "getDataStoreCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "dataStoreCache", "Companion", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SdkMetadataDataStoreProvider extends DataStoreProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap<String, g5.i<k5.f>> metadataDataStores = new ConcurrentHashMap<>();
    private final String apiKey;

    /* JADX INFO: renamed from: cacheFileSuffix$delegate, reason: from kotlin metadata */
    private final Lazy cacheFileSuffix;
    private final String userId;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/braze/storage/SdkMetadataDataStoreProvider$Companion;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Li5/c;", "sharedPrefs", "Lk5/f;", "currentData", "migrateMetadataToJson", "(Li5/c;Lk5/f;)Lk5/f;", ResidentOffersDataFactory.EMPTY_STRING, "METADATA_DATA_STORE_STORAGE", "Ljava/lang/String;", "METADATA_STORAGE_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateMetadataToJson$lambda$0() {
            return "Starting migration for key: " + DataStoreKey.SDK_METADATA.getKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateMetadataToJson$lambda$1() {
            return "Key: " + DataStoreKey.SDK_METADATA.getKey() + " already exists in DataStore. Not performing migration.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateMetadataToJson$lambda$2(Set set) {
            return "Found " + set.size() + " metadata tags to migrate";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateMetadataToJson$lambda$4$lambda$3(List list) {
            return "Migration for SDK metadata completed successfully. Migrated " + list.size() + " tags.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateMetadataToJson$lambda$5() {
            return "Failed to migrate SDK metadata to DataStore.";
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final k5.f migrateMetadataToJson(i5.c sharedPrefs, k5.f currentData) throws NoWhenBranchMatchedException {
            String strEncodeToString;
            Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
            Intrinsics.checkNotNullParameter(currentData, "currentData");
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.z0
                public final Object invoke() {
                    return SdkMetadataDataStoreProvider.Companion.migrateMetadataToJson$lambda$0();
                }
            }, 7, (Object) null);
            if (currentData.b(k5.i.g(DataStoreKey.SDK_METADATA.getKey()))) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.a1
                    public final Object invoke() {
                        return SdkMetadataDataStoreProvider.Companion.migrateMetadataToJson$lambda$1();
                    }
                }, 7, (Object) null);
                return currentData;
            }
            try {
                final Set setE = sharedPrefs.e("tags", SetsKt.emptySet());
                if (setE == null) {
                    setE = SetsKt.emptySet();
                }
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.b1
                    public final Object invoke() {
                        return SdkMetadataDataStoreProvider.Companion.migrateMetadataToJson$lambda$2(setE);
                    }
                }, 7, (Object) null);
                final List list = CollectionsKt.toList(setE);
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    Json.Default r0 = Json.Default;
                    r0.getSerializersModule();
                    strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list);
                } catch (Exception e) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                    strEncodeToString = (!(list instanceof Map) && (list instanceof List)) ? "[]" : "{}";
                }
                k5.c cVarD = currentData.d();
                cVarD.k(k5.i.g(DataStoreKey.SDK_METADATA.getKey()), strEncodeToString);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.c1
                    public final Object invoke() {
                        return SdkMetadataDataStoreProvider.Companion.migrateMetadataToJson$lambda$4$lambda$3(list);
                    }
                }, 7, (Object) null);
                return cVarD;
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e2, false, new Function0() { // from class: ag.d1
                    public final Object invoke() {
                        return SdkMetadataDataStoreProvider.Companion.migrateMetadataToJson$lambda$5();
                    }
                }, 4, (Object) null);
                return currentData;
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SdkMetadataDataStoreProvider(final Context context, String str, String str2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "apiKey");
        this.userId = str;
        this.apiKey = str2;
        this.cacheFileSuffix = LazyKt.lazy(new Function0() { // from class: ag.y0
            public final Object invoke() {
                return SdkMetadataDataStoreProvider.cacheFileSuffix_delegate$lambda$0(context, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cacheFileSuffix_delegate$lambda$0(Context context, SdkMetadataDataStoreProvider sdkMetadataDataStoreProvider) {
        return StringUtils.getCacheFileSuffix(context, sdkMetadataDataStoreProvider.userId, sdkMetadataDataStoreProvider.apiKey);
    }

    private final String getCacheFileSuffix() {
        return (String) this.cacheFileSuffix.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object getDataStore$migrateMetadataToJson(Companion companion, i5.c cVar, k5.f fVar, Continuation continuation) {
        return companion.migrateMetadataToJson(cVar, fVar);
    }

    @Override // com.braze.storage.DataStoreProvider
    public g5.i<k5.f> getDataStore() {
        return createOrGetDataStore(CollectionsKt.listOf(new i5.a(getContext(), "com.braze.storage.sdk_metadata_cache" + getCacheFileSuffix(), (Set) null, (Function2) null, new l1(INSTANCE), 12, (DefaultConstructorMarker) null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public ConcurrentHashMap<String, g5.i<k5.f>> getDataStoreCache() {
        return metadataDataStores;
    }

    @Override // com.braze.storage.DataStoreProvider
    public String getDataStoreFileName() {
        return "com.braze.sdk_metadata" + getCacheFileSuffix();
    }
}
