package com.allegion.accesssdk.actions;

import com.allegion.accesssdk.R;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.IModelPersistenceManager;
import com.allegion.accesssdk.interfaces.IStorageProvidable;
import com.allegion.accesssdk.models.Account;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.logging.AlLog;
import com.amplitude.android.migration.DatabaseConstants;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/allegion/accesssdk/actions/AccountPersistenceManager;", "Lcom/allegion/accesssdk/interfaces/IModelPersistenceManager;", "Lcom/allegion/accesssdk/models/Account;", "persistence", "Lcom/allegion/accesssdk/interfaces/IStorageProvidable;", "(Lcom/allegion/accesssdk/interfaces/IStorageProvidable;)V", "contains", "", "remove", "", "removeLegacyData", "retrieve", DatabaseConstants.STORE_TABLE_NAME, "src", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AccountPersistenceManager implements IModelPersistenceManager<Account> {

    @NotNull
    public static final String URI_ACCOUNT_ID = "access.enroll.account_id";

    @NotNull
    public static final String URI_DEVICE_ID = "access.enroll.device_id";

    @NotNull
    public static final String URI_ENROLL = "access.enroll";

    @NotNull
    private static final String key = "52aab158-4ef2-11ed-bdc3-0242ac120002";

    @NotNull
    private final IStorageProvidable persistence;

    public AccountPersistenceManager(@NotNull IStorageProvidable iStorageProvidable) {
        Intrinsics.checkNotNullParameter(iStorageProvidable, "persistence");
        this.persistence = iStorageProvidable;
    }

    @Override // com.allegion.accesssdk.interfaces.IModelPersistenceManager
    public synchronized void store(@NotNull Account src) {
        Intrinsics.checkNotNullParameter(src, "src");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        companion.logMethodEntry(DatabaseConstants.STORE_TABLE_NAME, MapsKt.mapOf(TuplesKt.to("src", src.toString())));
        try {
            this.persistence.store(key, src);
            LoggingUtility.Companion.logMethodExit$default(companion, DatabaseConstants.STORE_TABLE_NAME, null, null, 6, null);
        } catch (Exception e) {
            AlLog.e("Failed to store Account. Account details- account ID: " + src.getAccountID() + ", device ID: " + src.getDeviceID(), e);
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_STORE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType, companion2.getString(R.string.store_account_failed_error_description), companion2.getString(R.string.store_account_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.allegion.accesssdk.interfaces.IModelPersistenceManager
    @Nullable
    public synchronized Account retrieve() {
        Account account;
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        account = null;
        LoggingUtility.Companion.logMethodEntry$default(companion, "retrieve", null, 2, null);
        try {
            if (this.persistence.contains(key)) {
                account = (Account) this.persistence.retrieve(key, Account.class);
                companion.logMethodExit("retrieve", account.toString(), "Retrieve Successful");
            }
        } catch (Exception e) {
            AlLog.e("Retrieve method failed", e);
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType, companion2.getString(R.string.retrieve_account_failed_error_description), companion2.getString(R.string.retrieve_account_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
        return account;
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
        this.persistence.remove(URI_ENROLL);
        this.persistence.remove(URI_ACCOUNT_ID);
        this.persistence.remove(URI_DEVICE_ID);
        LoggingUtility.Companion.logMethodExit$default(companion, "removeLegacyData", null, null, 6, null);
    }
}
