package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.SdkMetadataDataStoreProvider$Companion;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.U;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"com/braze/storage/SdkMetadataDataStoreProvider$Companion", "", "<init>", "()V", "Ly0/c;", "sharedPrefs", "LA0/f;", "currentData", "migrateMetadataToJson", "(Ly0/c;LA0/f;)LA0/f;", "", "METADATA_DATA_STORE_STORAGE", "Ljava/lang/String;", "METADATA_STORAGE_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SdkMetadataDataStoreProvider$Companion {
    public /* synthetic */ SdkMetadataDataStoreProvider$Companion(kotlin.jvm.internal.k kVar) {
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
    public final A0.f migrateMetadataToJson(p118y0.c sharedPrefs, A0.f currentData) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(sharedPrefs, "sharedPrefs");
        kotlin.jvm.internal.t.f(currentData, "currentData");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.a0
            public final Object invoke() {
                return SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$0();
            }
        }, 7, (Object) null);
        if (currentData.b(A0.i.g(DataStoreKey.SDK_METADATA.getKey()))) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.b0
                public final Object invoke() {
                    return SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$1();
                }
            }, 7, (Object) null);
            return currentData;
        }
        try {
            final Set<String> setE = sharedPrefs.e("tags", U.d());
            if (setE == null) {
                setE = U.d();
            }
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.c0
                public final Object invoke() {
                    return SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$2(setE);
                }
            }, 7, (Object) null);
            final List listC1 = kotlin.collections.q.c1(setE);
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.f(W0.a), listC1);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
            }
            A0.c cVarD = currentData.d();
            cVarD.k(A0.i.g(DataStoreKey.SDK_METADATA.getKey()), strB);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.d0
                public final Object invoke() {
                    return SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$4$lambda$3(listC1);
                }
            }, 7, (Object) null);
            return cVarD;
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: b3.e0
                public final Object invoke() {
                    return SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$5();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    private SdkMetadataDataStoreProvider$Companion() {
    }
}
