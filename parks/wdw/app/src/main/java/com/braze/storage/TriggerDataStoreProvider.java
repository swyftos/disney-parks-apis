package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.TriggerDataStoreProvider;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.StringUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0011\u0010\nR\u001b\u0010\u0015\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR&\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/braze/storage/TriggerDataStoreProvider;", "Lcom/braze/storage/DataStoreProvider;", "Landroid/content/Context;", "context", ResidentOffersDataFactory.EMPTY_STRING, "userId", "apiKey", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "getDataStoreFileName", "()Ljava/lang/String;", "Lg5/i;", "Lk5/f;", "getDataStore", "()Lg5/i;", "Ljava/lang/String;", "getUserId", "getApiKey", "cacheFileSuffix$delegate", "Lkotlin/Lazy;", "getCacheFileSuffix", "cacheFileSuffix", "Ljava/util/concurrent/ConcurrentHashMap;", "getDataStoreCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "dataStoreCache", "Companion", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TriggerDataStoreProvider extends DataStoreProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap<String, g5.i<k5.f>> triggersDataStores = new ConcurrentHashMap<>();
    private final String apiKey;

    /* JADX INFO: renamed from: cacheFileSuffix$delegate, reason: from kotlin metadata */
    private final Lazy cacheFileSuffix;
    private final String userId;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/braze/storage/TriggerDataStoreProvider$Companion;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Li5/c;", "sharedPrefs", "Lk5/f;", "currentData", "migrateTriggersStorageToJson", "(Li5/c;Lk5/f;)Lk5/f;", "migrateTriggersReeligibilityToJson", ResidentOffersDataFactory.EMPTY_STRING, "TRIGGERS_DATA_STORE_STORAGE", "Ljava/lang/String;", "TRIGGERS_STORAGE_SHARED_PREFS", "TRIGGERS_REELIGIBILITY_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateTriggersReeligibilityToJson$lambda$11$lambda$10(String str) {
            return "Added timestamp for trigger:" + str + " from SharedPreferences";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateTriggersReeligibilityToJson$lambda$13$lambda$12() {
            return "Migration for " + DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP.getKey() + " completed successfully";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateTriggersReeligibilityToJson$lambda$14() {
            return "Failed to migrate triggers reeligibility map to DataStore.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateTriggersReeligibilityToJson$lambda$8() {
            return "Starting migration for key: " + DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP.getKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateTriggersReeligibilityToJson$lambda$9() {
            return "Migration already completed for triggered actions impression maps. Skipping.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateTriggersStorageToJson$lambda$0() {
            return "Starting migration for key: " + DataStoreKey.TRIGGERED_ACTIONS.getKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateTriggersStorageToJson$lambda$1() {
            return "Migration already completed for triggered actions. Skipping.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateTriggersStorageToJson$lambda$4$lambda$2(String str) {
            return "Added triggered action from SharedPreferences key: " + str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateTriggersStorageToJson$lambda$4$lambda$3(String str, Object obj) {
            return "Triggered action with key:" + str + " and value:" + obj + " from SharedPreferences has an invalid value and will not be migrated to DataStore.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateTriggersStorageToJson$lambda$6$lambda$5(List list) {
            return "Migration for triggered actions completed successfully. Migrated " + list.size() + " actions.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String migrateTriggersStorageToJson$lambda$7() {
            return "Failed to migrate triggered actions to DataStore.";
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final k5.f migrateTriggersReeligibilityToJson(i5.c sharedPrefs, k5.f currentData) throws NoWhenBranchMatchedException {
            String strEncodeToString;
            Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
            Intrinsics.checkNotNullParameter(currentData, "currentData");
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.f1
                public final Object invoke() {
                    return TriggerDataStoreProvider.Companion.migrateTriggersReeligibilityToJson$lambda$8();
                }
            }, 7, (Object) null);
            if (currentData.b(k5.i.g(DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP.getKey()))) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.h1
                    public final Object invoke() {
                        return TriggerDataStoreProvider.Companion.migrateTriggersReeligibilityToJson$lambda$9();
                    }
                }, 7, (Object) null);
                return currentData;
            }
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                    final String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof Long) {
                        linkedHashMap.put(str, value);
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) TriggerDataStoreProvider.INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.i1
                            public final Object invoke() {
                                return TriggerDataStoreProvider.Companion.migrateTriggersReeligibilityToJson$lambda$11$lambda$10(str);
                            }
                        }, 7, (Object) null);
                    }
                }
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    Json.Default r2 = Json.Default;
                    r2.getSerializersModule();
                    strEncodeToString = r2.encodeToString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, LongSerializer.INSTANCE), linkedHashMap);
                } catch (Exception e) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                    strEncodeToString = "{}";
                }
                k5.c cVarD = currentData.d();
                cVarD.k(k5.i.g(DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP.getKey()), strEncodeToString);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.j1
                    public final Object invoke() {
                        return TriggerDataStoreProvider.Companion.migrateTriggersReeligibilityToJson$lambda$13$lambda$12();
                    }
                }, 7, (Object) null);
                return cVarD;
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e2, false, new Function0() { // from class: ag.k1
                    public final Object invoke() {
                        return TriggerDataStoreProvider.Companion.migrateTriggersReeligibilityToJson$lambda$14();
                    }
                }, 4, (Object) null);
                return currentData;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final k5.f migrateTriggersStorageToJson(i5.c sharedPrefs, k5.f currentData) throws NoWhenBranchMatchedException {
            String strEncodeToString;
            Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
            Intrinsics.checkNotNullParameter(currentData, "currentData");
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.l1
                public final Object invoke() {
                    return TriggerDataStoreProvider.Companion.migrateTriggersStorageToJson$lambda$0();
                }
            }, 7, (Object) null);
            if (currentData.b(k5.i.g(DataStoreKey.TRIGGERED_ACTIONS.getKey()))) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.m1
                    public final Object invoke() {
                        return TriggerDataStoreProvider.Companion.migrateTriggersStorageToJson$lambda$1();
                    }
                }, 7, (Object) null);
                return currentData;
            }
            try {
                final ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                    final String str = (String) entry.getKey();
                    final Object value = entry.getValue();
                    if (!(value instanceof String) || StringsKt.isBlank((CharSequence) value)) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) TriggerDataStoreProvider.INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.o1
                            public final Object invoke() {
                                return TriggerDataStoreProvider.Companion.migrateTriggersStorageToJson$lambda$4$lambda$3(str, value);
                            }
                        }, 7, (Object) null);
                    } else {
                        arrayList.add(value);
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) TriggerDataStoreProvider.INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.n1
                            public final Object invoke() {
                                return TriggerDataStoreProvider.Companion.migrateTriggersStorageToJson$lambda$4$lambda$2(str);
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
                cVarD.k(k5.i.g(DataStoreKey.TRIGGERED_ACTIONS.getKey()), strEncodeToString);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.p1
                    public final Object invoke() {
                        return TriggerDataStoreProvider.Companion.migrateTriggersStorageToJson$lambda$6$lambda$5(arrayList);
                    }
                }, 7, (Object) null);
                return cVarD;
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e2, false, new Function0() { // from class: ag.g1
                    public final Object invoke() {
                        return TriggerDataStoreProvider.Companion.migrateTriggersStorageToJson$lambda$7();
                    }
                }, 4, (Object) null);
                return currentData;
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerDataStoreProvider(final Context context, String str, String str2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "apiKey");
        this.userId = str;
        this.apiKey = str2;
        this.cacheFileSuffix = LazyKt.lazy(new Function0() { // from class: ag.e1
            public final Object invoke() {
                return TriggerDataStoreProvider.cacheFileSuffix_delegate$lambda$0(context, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cacheFileSuffix_delegate$lambda$0(Context context, TriggerDataStoreProvider triggerDataStoreProvider) {
        return StringUtils.getCacheFileSuffix(context, triggerDataStoreProvider.userId, triggerDataStoreProvider.apiKey);
    }

    private final String getCacheFileSuffix() {
        return (String) this.cacheFileSuffix.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object getDataStore$migrateTriggersReeligibilityToJson(Companion companion, i5.c cVar, k5.f fVar, Continuation continuation) {
        return companion.migrateTriggersReeligibilityToJson(cVar, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object getDataStore$migrateTriggersStorageToJson(Companion companion, i5.c cVar, k5.f fVar, Continuation continuation) {
        return companion.migrateTriggersStorageToJson(cVar, fVar);
    }

    @Override // com.braze.storage.DataStoreProvider
    public g5.i<k5.f> getDataStore() {
        Context context = getContext();
        String str = "com.appboy.storage.triggers.actions" + getCacheFileSuffix();
        Companion companion = INSTANCE;
        return createOrGetDataStore(CollectionsKt.listOf(new i5.a[]{new i5.a(context, str, (Set) null, (Function2) null, new s1(companion), 12, (DefaultConstructorMarker) null), new i5.a(getContext(), "com.appboy.storage.triggers.re_eligibility" + getCacheFileSuffix(), (Set) null, (Function2) null, new t1(companion), 12, (DefaultConstructorMarker) null)}));
    }

    @Override // com.braze.storage.DataStoreProvider
    public ConcurrentHashMap<String, g5.i<k5.f>> getDataStoreCache() {
        return triggersDataStores;
    }

    @Override // com.braze.storage.DataStoreProvider
    public String getDataStoreFileName() {
        return "com.braze.triggers." + getCacheFileSuffix();
    }
}
