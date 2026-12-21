package com.allegion.accesssdk.actions;

import com.allegion.accesssdk.R;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.BLEConnectedAccountRightPersistence;
import com.allegion.accesssdk.interfaces.IModelPersistenceManager;
import com.allegion.accesssdk.models.BLEConnectedAccountRight;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.logging.AlLog;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u001c\u0010\u0002\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00060\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\u0018\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0016J \u0010\u000f\u001a\u00020\n2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0016R$\u0010\u0002\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/allegion/accesssdk/actions/BLEConnectedAccountRightPersister;", "Lcom/allegion/accesssdk/interfaces/BLEConnectedAccountRightPersistence;", "bleConnectedAccountRightPersistenceManager", "Lcom/allegion/accesssdk/interfaces/IModelPersistenceManager;", "Ljava/util/ArrayList;", "Lcom/allegion/accesssdk/models/BLEConnectedAccountRight;", "Lkotlin/collections/ArrayList;", "(Lcom/allegion/accesssdk/interfaces/IModelPersistenceManager;)V", "bleConnectedAccountRights", "clear", "", "readBLEConnectedAccountRightsFromPersistentStorage", "removeBLEConnectedAccountRights", "removeLegacyData", "retrieveBLEConnectedAccountRights", "storeBLEConnectedAccountRights", "rights", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BLEConnectedAccountRightPersister implements BLEConnectedAccountRightPersistence {

    @NotNull
    private final IModelPersistenceManager<ArrayList<BLEConnectedAccountRight>> bleConnectedAccountRightPersistenceManager;

    @NotNull
    private final ArrayList<BLEConnectedAccountRight> bleConnectedAccountRights;

    public BLEConnectedAccountRightPersister(@NotNull IModelPersistenceManager<ArrayList<BLEConnectedAccountRight>> iModelPersistenceManager) {
        Intrinsics.checkNotNullParameter(iModelPersistenceManager, "bleConnectedAccountRightPersistenceManager");
        this.bleConnectedAccountRightPersistenceManager = iModelPersistenceManager;
        this.bleConnectedAccountRights = new ArrayList<>();
    }

    @Override // com.allegion.accesssdk.interfaces.BLEConnectedAccountRightPersistence
    public synchronized void readBLEConnectedAccountRightsFromPersistentStorage() {
        try {
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            LoggingUtility.Companion.logMethodEntry$default(companion, "readBLEConnectedAccountRightsFromPersistentStorage", null, 2, null);
            try {
                ArrayList<BLEConnectedAccountRight> arrayListRetrieve = this.bleConnectedAccountRightPersistenceManager.retrieve();
                if (arrayListRetrieve != null) {
                    this.bleConnectedAccountRights.clear();
                    this.bleConnectedAccountRights.addAll(arrayListRetrieve);
                }
                LoggingUtility.Companion.logMethodExit$default(companion, "readBLEConnectedAccountRightsFromPersistentStorage", null, null, 6, null);
            } catch (Exception e) {
                AlLog.e(e, "Encountered an unexpected error while retrieving BLE connected rights from persistent storage", new Object[0]);
                Exception exc = new Exception();
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL;
                StringHelper.Companion companion2 = StringHelper.INSTANCE;
                throw new MobileAccessException(exc, mobileAccessExceptionType, companion2.getString(R.string.retrieve_ble_connected_rights_failed_error_description), companion2.getString(R.string.retrieve_ble_connected_rights_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.allegion.accesssdk.interfaces.BLEConnectedAccountRightPersistence
    public void clear() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "clear", null, 2, null);
        this.bleConnectedAccountRights.clear();
        LoggingUtility.Companion.logMethodExit$default(companion, "clear", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.BLEConnectedAccountRightPersistence
    @NotNull
    public synchronized ArrayList<BLEConnectedAccountRight> retrieveBLEConnectedAccountRights() {
        ArrayList<BLEConnectedAccountRight> arrayList;
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "retrieveBLEConnectedAccountRights", null, 2, null);
        arrayList = this.bleConnectedAccountRights;
        LoggingUtility.Companion.logMethodExit$default(companion, "retrieveBLEConnectedAccountRights", null, null, 6, null);
        return arrayList;
    }

    @Override // com.allegion.accesssdk.interfaces.BLEConnectedAccountRightPersistence
    public synchronized void removeBLEConnectedAccountRights() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "removeBLEConnectedAccountRights", null, 2, null);
        this.bleConnectedAccountRightPersistenceManager.remove();
        LoggingUtility.Companion.logMethodExit$default(companion, "removeBLEConnectedAccountRights", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.BLEConnectedAccountRightPersistence
    public synchronized void storeBLEConnectedAccountRights(@NotNull ArrayList<BLEConnectedAccountRight> rights) {
        Intrinsics.checkNotNullParameter(rights, "rights");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "storeBLEConnectedAccountRights", null, 2, null);
        this.bleConnectedAccountRightPersistenceManager.store(rights);
        this.bleConnectedAccountRights.clear();
        this.bleConnectedAccountRights.addAll(rights);
        LoggingUtility.Companion.logMethodExit$default(companion, "storeBLEConnectedAccountRights", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.BLEConnectedAccountRightPersistence
    public synchronized void removeLegacyData() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "removeLegacyData", null, 2, null);
        this.bleConnectedAccountRightPersistenceManager.removeLegacyData();
        LoggingUtility.Companion.logMethodExit$default(companion, "removeLegacyData", null, null, 6, null);
    }
}
