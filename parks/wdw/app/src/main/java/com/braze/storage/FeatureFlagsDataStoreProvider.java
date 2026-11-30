package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.models.FeatureFlag;
import com.braze.storage.FeatureFlagsDataStoreProvider;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.StringUtils;
import com.braze.support.m;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.LinkedHashMap;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0011\u0010\nR\u001b\u0010\u0015\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR&\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/braze/storage/FeatureFlagsDataStoreProvider;", "Lcom/braze/storage/DataStoreProvider;", "Landroid/content/Context;", "context", ResidentOffersDataFactory.EMPTY_STRING, "userId", "apiKey", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "getDataStoreFileName", "()Ljava/lang/String;", "Lg5/i;", "Lk5/f;", "getDataStore", "()Lg5/i;", "Ljava/lang/String;", "getUserId", "getApiKey", "cacheFileSuffix$delegate", "Lkotlin/Lazy;", "getCacheFileSuffix", "cacheFileSuffix", "Ljava/util/concurrent/ConcurrentHashMap;", "getDataStoreCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "dataStoreCache", "Companion", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeatureFlagsDataStoreProvider extends DataStoreProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap<String, g5.i<k5.f>> featureFlagsDataStores = new ConcurrentHashMap<>();
    private final String apiKey;

    /* JADX INFO: renamed from: cacheFileSuffix$delegate, reason: from kotlin metadata */
    private final Lazy cacheFileSuffix;
    private final String userId;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/braze/storage/FeatureFlagsDataStoreProvider$Companion;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Li5/c;", "sharedPrefs", "Lk5/f;", "currentData", "migrateFeatureFlagStorageToJson", "(Li5/c;Lk5/f;)Lk5/f;", "migrateFeatureFlagImpressionMapToJson", ResidentOffersDataFactory.EMPTY_STRING, "FEATURE_FLAGS_DATA_STORE_STORAGE", "Ljava/lang/String;", "FEATURE_FLAGS_ELIGIBILITY_SHARED_PREFS", "FEATURE_FLAGS_STORAGE_SHARED_PREFS", "FEATURE_FLAGS_IMPRESSION_LOGGED_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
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
        public final k5.f migrateFeatureFlagImpressionMapToJson(i5.c sharedPrefs, k5.f currentData) throws NoWhenBranchMatchedException {
            String strEncodeToString;
            Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
            Intrinsics.checkNotNullParameter(currentData, "currentData");
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.i0
                public final Object invoke() {
                    return FeatureFlagsDataStoreProvider.Companion.migrateFeatureFlagImpressionMapToJson$lambda$10();
                }
            }, 7, (Object) null);
            if (currentData.b(k5.i.g(DataStoreKey.FEATURE_FLAGS_IMPRESSIONS_MAP.getKey()))) {
                return currentData;
            }
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                    final String str = (String) entry.getKey();
                    final Object value = entry.getValue();
                    if (value instanceof Boolean) {
                        linkedHashMap.put(str, value);
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) FeatureFlagsDataStoreProvider.INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.j0
                            public final Object invoke() {
                                return FeatureFlagsDataStoreProvider.Companion.migrateFeatureFlagImpressionMapToJson$lambda$12$lambda$11(value, str);
                            }
                        }, 7, (Object) null);
                    }
                }
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    Json.Default r2 = Json.Default;
                    r2.getSerializersModule();
                    strEncodeToString = r2.encodeToString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, BooleanSerializer.INSTANCE), linkedHashMap);
                } catch (Exception e) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                    strEncodeToString = "{}";
                }
                k5.c cVarD = currentData.d();
                cVarD.k(k5.i.g(DataStoreKey.FEATURE_FLAGS_IMPRESSIONS_MAP.getKey()), strEncodeToString);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.k0
                    public final Object invoke() {
                        return FeatureFlagsDataStoreProvider.Companion.migrateFeatureFlagImpressionMapToJson$lambda$14$lambda$13();
                    }
                }, 7, (Object) null);
                return cVarD;
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e2, false, new Function0() { // from class: ag.l0
                    public final Object invoke() {
                        return FeatureFlagsDataStoreProvider.Companion.migrateFeatureFlagImpressionMapToJson$lambda$15();
                    }
                }, 4, (Object) null);
                return currentData;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final k5.f migrateFeatureFlagStorageToJson(i5.c sharedPrefs, k5.f currentData) throws NoWhenBranchMatchedException {
            String strEncodeToString;
            final FeatureFlag featureFlagA;
            Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
            Intrinsics.checkNotNullParameter(currentData, "currentData");
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.c0
                public final Object invoke() {
                    return FeatureFlagsDataStoreProvider.Companion.migrateFeatureFlagStorageToJson$lambda$0();
                }
            }, 7, (Object) null);
            if (currentData.b(k5.i.g(DataStoreKey.FEATURE_FLAGS.getKey()))) {
                return currentData;
            }
            try {
                ArrayList<String> arrayList = new ArrayList();
                for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                    final String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        arrayList.add(value);
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) FeatureFlagsDataStoreProvider.INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.d0
                            public final Object invoke() {
                                return FeatureFlagsDataStoreProvider.Companion.migrateFeatureFlagStorageToJson$lambda$2$lambda$1(str);
                            }
                        }, 7, (Object) null);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (final String str2 : arrayList) {
                    try {
                        featureFlagA = m.a.a(new JSONObject(str2));
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) FeatureFlagsDataStoreProvider.INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.e0
                            public final Object invoke() {
                                return FeatureFlagsDataStoreProvider.Companion.migrateFeatureFlagStorageToJson$lambda$6$lambda$4(featureFlagA);
                            }
                        }, 7, (Object) null);
                    } catch (Exception e) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) FeatureFlagsDataStoreProvider.INSTANCE, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.f0
                            public final Object invoke() {
                                return FeatureFlagsDataStoreProvider.Companion.migrateFeatureFlagStorageToJson$lambda$6$lambda$5(str2);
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
                    Json.Default r0 = Json.Default;
                    r0.getSerializersModule();
                    strEncodeToString = r0.encodeToString(new ArrayListSerializer(FeatureFlag.Companion.serializer()), arrayList2);
                } catch (Exception e2) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                    strEncodeToString = arrayList2 instanceof Map ? "{}" : "[]";
                }
                k5.c cVarD = currentData.d();
                cVarD.k(k5.i.g(DataStoreKey.FEATURE_FLAGS.getKey()), strEncodeToString);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.g0
                    public final Object invoke() {
                        return FeatureFlagsDataStoreProvider.Companion.migrateFeatureFlagStorageToJson$lambda$8$lambda$7();
                    }
                }, 7, (Object) null);
                return cVarD;
            } catch (Exception e3) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e3, false, new Function0() { // from class: ag.h0
                    public final Object invoke() {
                        return FeatureFlagsDataStoreProvider.Companion.migrateFeatureFlagStorageToJson$lambda$9();
                    }
                }, 4, (Object) null);
                return currentData;
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureFlagsDataStoreProvider(final Context context, String str, String str2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "apiKey");
        this.userId = str;
        this.apiKey = str2;
        this.cacheFileSuffix = LazyKt.lazy(new Function0() { // from class: ag.b0
            public final Object invoke() {
                return FeatureFlagsDataStoreProvider.cacheFileSuffix_delegate$lambda$0(context, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cacheFileSuffix_delegate$lambda$0(Context context, FeatureFlagsDataStoreProvider featureFlagsDataStoreProvider) {
        return StringUtils.getCacheFileSuffix(context, featureFlagsDataStoreProvider.userId, featureFlagsDataStoreProvider.apiKey);
    }

    private final String getCacheFileSuffix() {
        return (String) this.cacheFileSuffix.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object getDataStore$migrateFeatureFlagImpressionMapToJson(Companion companion, i5.c cVar, k5.f fVar, Continuation continuation) {
        return companion.migrateFeatureFlagImpressionMapToJson(cVar, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object getDataStore$migrateFeatureFlagStorageToJson(Companion companion, i5.c cVar, k5.f fVar, Continuation continuation) {
        return companion.migrateFeatureFlagStorageToJson(cVar, fVar);
    }

    @Override // com.braze.storage.DataStoreProvider
    public g5.i<k5.f> getDataStore() {
        i5.a aVarA = j5.i.a(getContext(), "com.braze.managers.featureflags.eligibility" + getCacheFileSuffix(), SetsKt.setOf(DataStoreKey.LAST_REFRESH_IN_SECONDS.getKey()));
        Context context = getContext();
        String str = "com.braze.managers.featureflags.storage" + getCacheFileSuffix();
        Companion companion = INSTANCE;
        return createOrGetDataStore(CollectionsKt.listOf(new i5.a[]{aVarA, new i5.a(context, str, (Set) null, (Function2) null, new y0(companion), 12, (DefaultConstructorMarker) null), new i5.a(getContext(), "com.braze.managers.featureflags.impressions" + getCacheFileSuffix(), (Set) null, (Function2) null, new z0(companion), 12, (DefaultConstructorMarker) null)}));
    }

    @Override // com.braze.storage.DataStoreProvider
    public ConcurrentHashMap<String, g5.i<k5.f>> getDataStoreCache() {
        return featureFlagsDataStores;
    }

    @Override // com.braze.storage.DataStoreProvider
    public String getDataStoreFileName() {
        return "com.braze.featureflags." + getCacheFileSuffix();
    }
}
