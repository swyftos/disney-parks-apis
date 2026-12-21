package com.allegion.accesssdk.actions;

import com.allegion.accesssdk.R;
import com.allegion.accesssdk.configuration.SDKConfiguration;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.IModelPersistenceManager;
import com.allegion.accesssdk.interfaces.IStorageProvidable;
import com.allegion.accesssdk.models.BLEConnectedAccountRight;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.logging.AlLog;
import com.amplitude.android.migration.DatabaseConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00122\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00040\u0001:\u0001\u0012B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\u001c\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004H\u0016J \u0010\u0010\u001a\u00020\r2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/allegion/accesssdk/actions/BLEConnectedAccountRightPersistenceManager;", "Lcom/allegion/accesssdk/interfaces/IModelPersistenceManager;", "Ljava/util/ArrayList;", "Lcom/allegion/accesssdk/models/BLEConnectedAccountRight;", "Lkotlin/collections/ArrayList;", "persistence", "Lcom/allegion/accesssdk/interfaces/IStorageProvidable;", "sdkConfiguration", "Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "(Lcom/allegion/accesssdk/interfaces/IStorageProvidable;Lcom/allegion/accesssdk/configuration/SDKConfiguration;)V", "contains", "", "remove", "", "removeLegacyData", "retrieve", DatabaseConstants.STORE_TABLE_NAME, "src", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBLEConnectedAccountRightPersistenceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BLEConnectedAccountRightPersistenceManager.kt\ncom/allegion/accesssdk/actions/BLEConnectedAccountRightPersistenceManager\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n37#2,2:109\n478#3,7:111\n1855#4,2:118\n*S KotlinDebug\n*F\n+ 1 BLEConnectedAccountRightPersistenceManager.kt\ncom/allegion/accesssdk/actions/BLEConnectedAccountRightPersistenceManager\n*L\n29#1:109,2\n97#1:111,7\n100#1:118,2\n*E\n"})
public final class BLEConnectedAccountRightPersistenceManager implements IModelPersistenceManager<ArrayList<BLEConnectedAccountRight>> {

    @NotNull
    private static final String key = "52af1188-4ef2-11ed-bdc3-0242ac120002";

    @NotNull
    private static final String legacy_shared_preferences_key = "com.allegion.storage.secure";

    @NotNull
    private static final String legacy_uri_rights = "access.rights.";

    @NotNull
    private final IStorageProvidable persistence;

    @NotNull
    private final SDKConfiguration sdkConfiguration;

    public BLEConnectedAccountRightPersistenceManager(@NotNull IStorageProvidable iStorageProvidable, @NotNull SDKConfiguration sDKConfiguration) {
        Intrinsics.checkNotNullParameter(iStorageProvidable, "persistence");
        Intrinsics.checkNotNullParameter(sDKConfiguration, "sdkConfiguration");
        this.persistence = iStorageProvidable;
        this.sdkConfiguration = sDKConfiguration;
    }

    @Override // com.allegion.accesssdk.interfaces.IModelPersistenceManager
    public synchronized void store(@NotNull ArrayList<BLEConnectedAccountRight> src) {
        Intrinsics.checkNotNullParameter(src, "src");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        companion.logMethodEntry(DatabaseConstants.STORE_TABLE_NAME, MapsKt.mapOf(TuplesKt.to("src", src.toString())));
        try {
            this.persistence.store(key, src.toArray(new BLEConnectedAccountRight[0]));
            LoggingUtility.Companion.logMethodExit$default(companion, DatabaseConstants.STORE_TABLE_NAME, "Store Successful", null, 4, null);
        } catch (Exception e) {
            AlLog.e(e, "Encountered an unexpected error while attempting to store BLE connected account rights", new Object[0]);
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_STORE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType, companion2.getString(R.string.store_ble_connected_rights_failed_error_description), companion2.getString(R.string.store_ble_connected_rights_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    @Override // com.allegion.accesssdk.interfaces.IModelPersistenceManager
    @Nullable
    public synchronized ArrayList<BLEConnectedAccountRight> retrieve() {
        ArrayList<BLEConnectedAccountRight> arrayList;
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        arrayList = null;
        LoggingUtility.Companion.logMethodEntry$default(companion, "retrieve", null, 2, null);
        try {
            if (this.persistence.contains(key)) {
                ArrayList<BLEConnectedAccountRight> arrayList2 = new ArrayList<>();
                BLEConnectedAccountRight[] bLEConnectedAccountRightArr = (BLEConnectedAccountRight[]) this.persistence.retrieve(key, BLEConnectedAccountRight[].class);
                CollectionsKt.addAll(arrayList2, bLEConnectedAccountRightArr);
                LoggingUtility.Companion.logMethodExit$default(companion, DatabaseConstants.STORE_TABLE_NAME, bLEConnectedAccountRightArr.toString(), null, 4, null);
                arrayList = arrayList2;
            }
        } catch (Exception e) {
            AlLog.e(e, "Encountered an unexpected error while attempting to retrieve connected account rights", new Object[0]);
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType, companion2.getString(R.string.retrieve_ble_connected_rights_failed_error_description), companion2.getString(R.string.retrieve_ble_connected_rights_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
        return arrayList;
    }

    @Override // com.allegion.accesssdk.interfaces.IModelPersistenceManager
    public synchronized boolean contains() {
        boolean zContains;
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "contains", null, 2, null);
        zContains = this.persistence.contains(key);
        LoggingUtility.Companion.logMethodExit$default(companion, "contains", String.valueOf(zContains), null, 4, null);
        return zContains;
    }

    @Override // com.allegion.accesssdk.interfaces.IModelPersistenceManager
    public synchronized void remove() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "remove", null, 2, null);
        this.persistence.remove(key);
        LoggingUtility.Companion.logMethodExit$default(companion, "remove", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.IModelPersistenceManager
    public synchronized void removeLegacyData() {
        try {
            LoggingUtility.Companion.logMethodEntry$default(LoggingUtility.INSTANCE, "removeLegacyData", null, 2, null);
            try {
                Map<String, ?> all = this.sdkConfiguration.getApplication().getApplicationContext().getSharedPreferences(legacy_shared_preferences_key, 0).getAll();
                Intrinsics.checkNotNull(all);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key2 = entry.getKey();
                    Intrinsics.checkNotNull(key2);
                    if (StringsKt.contains$default(key2, legacy_uri_rights, false, 2, (Object) null)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                for (String str : linkedHashMap.keySet()) {
                    IStorageProvidable iStorageProvidable = this.persistence;
                    Intrinsics.checkNotNull(str);
                    iStorageProvidable.remove(str);
                }
            } catch (Exception e) {
                AlLog.e("Failed to remove legacy data with exception: " + e.getLocalizedMessage(), new Object[0]);
            }
            LoggingUtility.Companion.logMethodExit$default(LoggingUtility.INSTANCE, "removeLegacyData", null, null, 6, null);
        } catch (Throwable th) {
            throw th;
        }
    }
}
