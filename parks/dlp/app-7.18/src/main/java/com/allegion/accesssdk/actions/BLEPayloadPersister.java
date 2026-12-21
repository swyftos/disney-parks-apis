package com.allegion.accesssdk.actions;

import com.allegion.accesssdk.R;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.BLEPayloadPersistence;
import com.allegion.accesssdk.interfaces.IModelPersistenceManager;
import com.allegion.accesssdk.models.AccessPayload;
import com.allegion.accesssdk.models.NoTourPayload;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.logging.AlLog;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001BA\u0012\u001c\u0010\u0002\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00060\u0003\u0012\u001c\u0010\u0007\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u00060\u0003¢\u0006\u0002\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\u0018\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0016J\u0018\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u0006H\u0016J \u0010\u0015\u001a\u00020\r2\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0016J \u0010\u0016\u001a\u00020\r2\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u0006H\u0016R$\u0010\u0002\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/allegion/accesssdk/actions/BLEPayloadPersister;", "Lcom/allegion/accesssdk/interfaces/BLEPayloadPersistence;", "accessPayloadPersistenceManager", "Lcom/allegion/accesssdk/interfaces/IModelPersistenceManager;", "Ljava/util/ArrayList;", "Lcom/allegion/accesssdk/models/AccessPayload;", "Lkotlin/collections/ArrayList;", "noTourPayloadPersistenceManager", "Lcom/allegion/accesssdk/models/NoTourPayload;", "(Lcom/allegion/accesssdk/interfaces/IModelPersistenceManager;Lcom/allegion/accesssdk/interfaces/IModelPersistenceManager;)V", "accessPayloads", "noTourPayloads", "clear", "", "readAccessPayloadsFromPersistentStorage", "readNoTourPayloadsFromPersistentStorage", "removeAccessPayloads", "removeLegacyData", "removeNoTourPayloads", "retrieveAccessPayloads", "retrieveNoTourPayloads", "storeAccessPayloads", "storeNoTourPayloads", "newNoTourPayloads", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BLEPayloadPersister implements BLEPayloadPersistence {

    @NotNull
    private final IModelPersistenceManager<ArrayList<AccessPayload>> accessPayloadPersistenceManager;

    @NotNull
    private final ArrayList<AccessPayload> accessPayloads;

    @NotNull
    private final IModelPersistenceManager<ArrayList<NoTourPayload>> noTourPayloadPersistenceManager;

    @NotNull
    private final ArrayList<NoTourPayload> noTourPayloads;

    public BLEPayloadPersister(@NotNull IModelPersistenceManager<ArrayList<AccessPayload>> iModelPersistenceManager, @NotNull IModelPersistenceManager<ArrayList<NoTourPayload>> iModelPersistenceManager2) {
        Intrinsics.checkNotNullParameter(iModelPersistenceManager, "accessPayloadPersistenceManager");
        Intrinsics.checkNotNullParameter(iModelPersistenceManager2, "noTourPayloadPersistenceManager");
        this.accessPayloadPersistenceManager = iModelPersistenceManager;
        this.noTourPayloadPersistenceManager = iModelPersistenceManager2;
        this.accessPayloads = new ArrayList<>();
        this.noTourPayloads = new ArrayList<>();
    }

    @Override // com.allegion.accesssdk.interfaces.BLEPayloadPersistence
    public synchronized void readAccessPayloadsFromPersistentStorage() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "readAccessPayloadsFromPersistentStorage", null, 2, null);
        try {
            this.accessPayloads.clear();
            ArrayList<AccessPayload> arrayList = this.accessPayloads;
            ArrayList<AccessPayload> arrayListRetrieve = this.accessPayloadPersistenceManager.retrieve();
            if (arrayListRetrieve == null) {
                arrayListRetrieve = new ArrayList<>();
            }
            arrayList.addAll(arrayListRetrieve);
            LoggingUtility.Companion.logMethodExit$default(companion, "readAccessPayloadsFromPersistentStorage", null, null, 6, null);
        } catch (Exception e) {
            AlLog.e(e, "Encountered an unexpected error while retrieving access payloads from persistent storage", new Object[0]);
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion2.getString(R.string.retrieve_access_payloads_failed_error_description), companion2.getString(R.string.retrieve_access_payloads_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    @Override // com.allegion.accesssdk.interfaces.BLEPayloadPersistence
    public synchronized void readNoTourPayloadsFromPersistentStorage() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "readNoTourPayloadsFromPersistentStorage", null, 2, null);
        try {
            this.noTourPayloads.clear();
            ArrayList<NoTourPayload> arrayList = this.noTourPayloads;
            ArrayList<NoTourPayload> arrayListRetrieve = this.noTourPayloadPersistenceManager.retrieve();
            if (arrayListRetrieve == null) {
                arrayListRetrieve = new ArrayList<>();
            }
            arrayList.addAll(arrayListRetrieve);
            LoggingUtility.Companion.logMethodExit$default(companion, "readNoTourPayloadsFromPersistentStorage", null, null, 6, null);
        } catch (Exception e) {
            AlLog.e(e, "Encountered an unexpected error while retrieving no tour payloads from persistent storage", new Object[0]);
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion2.getString(R.string.retrieve_no_tour_payloads_failed_error_description), companion2.getString(R.string.retrieve_no_tour_payloads_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    @Override // com.allegion.accesssdk.interfaces.BLEPayloadPersistence
    public synchronized void clear() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "clear", null, 2, null);
        this.accessPayloads.clear();
        this.noTourPayloads.clear();
        LoggingUtility.Companion.logMethodExit$default(companion, "clear", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.BLEPayloadPersistence
    @NotNull
    public synchronized ArrayList<AccessPayload> retrieveAccessPayloads() {
        ArrayList<AccessPayload> arrayList;
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "retrieveAccessPayloads", null, 2, null);
        arrayList = new ArrayList<>(this.accessPayloads);
        LoggingUtility.Companion.logMethodExit$default(companion, "retrieveAccessPayloads", null, null, 6, null);
        return arrayList;
    }

    @Override // com.allegion.accesssdk.interfaces.BLEPayloadPersistence
    @NotNull
    public synchronized ArrayList<NoTourPayload> retrieveNoTourPayloads() {
        ArrayList<NoTourPayload> arrayList;
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "retrieveNoTourPayloads", null, 2, null);
        arrayList = new ArrayList<>(this.noTourPayloads);
        LoggingUtility.Companion.logMethodExit$default(companion, "retrieveNoTourPayloads", String.valueOf(arrayList.size()), null, 4, null);
        return arrayList;
    }

    @Override // com.allegion.accesssdk.interfaces.BLEPayloadPersistence
    public synchronized void storeAccessPayloads(@NotNull ArrayList<AccessPayload> accessPayloads) {
        Intrinsics.checkNotNullParameter(accessPayloads, "accessPayloads");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        companion.logMethodEntry("storeAccessPayload", MapsKt.mapOf(TuplesKt.to("storeAccessPayloads", String.valueOf(accessPayloads.size()))));
        this.accessPayloadPersistenceManager.store(accessPayloads);
        this.accessPayloads.clear();
        this.accessPayloads.addAll(accessPayloads);
        LoggingUtility.Companion.logMethodExit$default(companion, "storeAccessPayload", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.BLEPayloadPersistence
    public synchronized void storeNoTourPayloads(@NotNull ArrayList<NoTourPayload> newNoTourPayloads) {
        Intrinsics.checkNotNullParameter(newNoTourPayloads, "newNoTourPayloads");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        companion.logMethodEntry("storeNoTourPayloads", MapsKt.mapOf(TuplesKt.to("noTourPayloadCount", String.valueOf(newNoTourPayloads.size()))));
        this.noTourPayloadPersistenceManager.store(newNoTourPayloads);
        this.noTourPayloads.clear();
        this.noTourPayloads.addAll(newNoTourPayloads);
        LoggingUtility.Companion.logMethodExit$default(companion, "storeNoTourPayloads", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.BLEPayloadPersistence
    public synchronized void removeAccessPayloads() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "removeAccessPayloads", null, 2, null);
        this.accessPayloadPersistenceManager.remove();
        LoggingUtility.Companion.logMethodExit$default(companion, "removeAccessPayloads", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.BLEPayloadPersistence
    public synchronized void removeNoTourPayloads() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "removeNoTourPayloads", null, 2, null);
        this.noTourPayloadPersistenceManager.remove();
        LoggingUtility.Companion.logMethodExit$default(companion, "removeNoTourPayloads", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.BLEPayloadPersistence
    public synchronized void removeLegacyData() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "removeLegacyData", null, 2, null);
        this.accessPayloadPersistenceManager.removeLegacyData();
        LoggingUtility.Companion.logMethodExit$default(companion, "removeLegacyData", null, null, 6, null);
    }
}
