package com.allegion.accesssdk.actions;

import com.allegion.accesssdk.R;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.IModelPersistenceManager;
import com.allegion.accesssdk.interfaces.IStorageProvidable;
import com.allegion.accesssdk.models.ConnectedAccount;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.altranslation.AlJsonKt;
import com.allegion.logging.AlLog;
import com.amplitude.android.migration.DatabaseConstants;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00102\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00040\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\u001c\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004H\u0016J \u0010\u000e\u001a\u00020\u000b2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/allegion/accesssdk/actions/ConnectedAccountPersistenceManager;", "Lcom/allegion/accesssdk/interfaces/IModelPersistenceManager;", "Ljava/util/ArrayList;", "Lcom/allegion/accesssdk/models/ConnectedAccount;", "Lkotlin/collections/ArrayList;", "persistence", "Lcom/allegion/accesssdk/interfaces/IStorageProvidable;", "(Lcom/allegion/accesssdk/interfaces/IStorageProvidable;)V", "contains", "", "remove", "", "removeLegacyData", "retrieve", DatabaseConstants.STORE_TABLE_NAME, "src", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ConnectedAccountPersistenceManager implements IModelPersistenceManager<ArrayList<ConnectedAccount>> {

    @NotNull
    public static final String URI_CONNECTED_ACCOUNT_ID = "access.enroll.connected_account_id";

    @NotNull
    private static final String key = "52aaad48-4ef2-11ed-bdc3-0242ac120002";

    @NotNull
    private final IStorageProvidable persistence;

    public ConnectedAccountPersistenceManager(@NotNull IStorageProvidable iStorageProvidable) {
        Intrinsics.checkNotNullParameter(iStorageProvidable, "persistence");
        this.persistence = iStorageProvidable;
    }

    @Override // com.allegion.accesssdk.interfaces.IModelPersistenceManager
    public synchronized void store(@NotNull ArrayList<ConnectedAccount> src) {
        Intrinsics.checkNotNullParameter(src, "src");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        companion.logMethodEntry(DatabaseConstants.STORE_TABLE_NAME, MapsKt.mapOf(TuplesKt.to("src", src.toString())));
        try {
            this.persistence.store(key, src);
            LoggingUtility.Companion.logMethodExit$default(companion, DatabaseConstants.STORE_TABLE_NAME, "Store Successful", null, 4, null);
        } catch (Exception e) {
            AlLog.e(e, "Encountered an unexpected error while attempting to store Connected Account", new Object[0]);
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_STORE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType, companion2.getString(R.string.store_connected_accounts_failed_error_description), companion2.getString(R.string.store_connected_accounts_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    @Override // com.allegion.accesssdk.interfaces.IModelPersistenceManager
    @Nullable
    public synchronized ArrayList<ConnectedAccount> retrieve() {
        ArrayList<ConnectedAccount> arrayList;
        try {
            arrayList = null;
            LoggingUtility.Companion.logMethodEntry$default(LoggingUtility.INSTANCE, "retrieve", null, 2, null);
            try {
                if (this.persistence.contains(key)) {
                    arrayList = new ArrayList<>();
                    ArrayList arrayList2 = (ArrayList) this.persistence.retrieve(key, ArrayList.class);
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ConnectedAccount connectedAccount = (ConnectedAccount) new Gson().fromJson(AlJsonKt.toJson(it.next()), ConnectedAccount.class);
                        if (connectedAccount != null) {
                            arrayList.add(connectedAccount);
                        }
                    }
                    LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
                    String string = arrayList2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    LoggingUtility.Companion.logMethodExit$default(companion, DatabaseConstants.STORE_TABLE_NAME, string, null, 4, null);
                }
            } catch (Exception e) {
                AlLog.e(e, "Encountered an unexpected error while attempting to retrieve Connected Accounts", new Object[0]);
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL;
                StringHelper.Companion companion2 = StringHelper.INSTANCE;
                throw new MobileAccessException(e, mobileAccessExceptionType, companion2.getString(R.string.retrieve_connected_accounts_failed_error_description), companion2.getString(R.string.retrieve_connected_accounts_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
            }
        } catch (Throwable th) {
            throw th;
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
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "removeLegacyData", null, 2, null);
        this.persistence.remove(URI_CONNECTED_ACCOUNT_ID);
        LoggingUtility.Companion.logMethodExit$default(companion, "removeLegacyData", null, null, 6, null);
    }
}
