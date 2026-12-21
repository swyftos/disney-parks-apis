package com.allegion.accesssdk.managers;

import com.allegion.accesssdk.R;
import com.allegion.accesssdk.actions.AccountPersister;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.InitializableAccountManagement;
import com.allegion.accesssdk.models.Account;
import com.allegion.accesssdk.models.ConnectedAccount;
import com.allegion.accesssdk.models.EnrollmentResult;
import com.allegion.accesssdk.models.PlenaryCredentials;
import com.allegion.accesssdk.utilities.AnalyticsConstants;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.logging.AlLog;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0013H\u0016J\b\u0010\u001b\u001a\u00020\u0013H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\b\u0010\u001d\u001a\u00020\u0013H\u0002J\b\u0010\u001e\u001a\u00020\u0013H\u0002J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0017H\u0016J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020 H\u0002J\u0010\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\rH\u0016J\u0010\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u0013H\u0016J\u0010\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0019H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006/"}, d2 = {"Lcom/allegion/accesssdk/managers/AccountManager;", "Lcom/allegion/accesssdk/interfaces/InitializableAccountManagement;", "accountPersister", "Lcom/allegion/accesssdk/actions/AccountPersister;", "(Lcom/allegion/accesssdk/actions/AccountPersister;)V", "getAccountPersister", "()Lcom/allegion/accesssdk/actions/AccountPersister;", "setAccountPersister", "isConnectedAccountSelected", "", "()Z", "isEnrolled", "<set-?>", "Lcom/allegion/accesssdk/models/ConnectedAccount;", "mutableSelectedConnectedAccount", "selectedConnectedAccount", "getSelectedConnectedAccount", "()Lcom/allegion/accesssdk/models/ConnectedAccount;", "clearSelectedAccount", "", "confirmEnrollment", "findConnectedAccount", "integrationId", "Ljava/util/UUID;", "assignmentIdentity", "", "initialize", "removeAllPersistedAccountData", "removeLegacyData", "removePersistedAccountData", "removePersistedConnectedAccountData", "retrieveAccount", "Lcom/allegion/accesssdk/models/Account;", "retrievePlenaryCredentials", "Lcom/allegion/accesssdk/models/PlenaryCredentials;", "selectConnectedAccount", "connectedAccountIdentifier", "storeAccount", AnalyticsConstants.ACCOUNT_CATEGORY, "storeConnectedAccount", "connectedAccount", "storeEnrollmentResult", "enrollmentResult", "Lcom/allegion/accesssdk/models/EnrollmentResult;", "uninitialize", "updateAccessToken", "accessToken", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccountManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountManager.kt\ncom/allegion/accesssdk/managers/AccountManager\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,437:1\n3792#2:438\n4307#2,2:439\n*S KotlinDebug\n*F\n+ 1 AccountManager.kt\ncom/allegion/accesssdk/managers/AccountManager\n*L\n401#1:438\n401#1:439,2\n*E\n"})
public final class AccountManager implements InitializableAccountManagement {

    @NotNull
    private AccountPersister accountPersister;

    @Nullable
    private ConnectedAccount mutableSelectedConnectedAccount;

    public AccountManager(@NotNull AccountPersister accountPersister) {
        Intrinsics.checkNotNullParameter(accountPersister, "accountPersister");
        this.accountPersister = accountPersister;
    }

    @NotNull
    public final AccountPersister getAccountPersister() {
        return this.accountPersister;
    }

    public final void setAccountPersister(@NotNull AccountPersister accountPersister) {
        Intrinsics.checkNotNullParameter(accountPersister, "<set-?>");
        this.accountPersister = accountPersister;
    }

    @Override // com.allegion.accesssdk.interfaces.AccountManagement
    public synchronized boolean isEnrolled() {
        return !this.accountPersister.retrieveAccount().isEmpty();
    }

    @Override // com.allegion.accesssdk.interfaces.AccountManagement
    public synchronized boolean isConnectedAccountSelected() {
        return getSelectedConnectedAccount() != null;
    }

    @Override // com.allegion.accesssdk.interfaces.AccountManagement
    @Nullable
    public synchronized ConnectedAccount getSelectedConnectedAccount() {
        return this.mutableSelectedConnectedAccount;
    }

    @Override // com.allegion.accesssdk.interfaces.Initializable
    public void initialize() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "initialize", null, 2, null);
        try {
            this.accountPersister.readAccountFromPersistentStorage();
            try {
                this.accountPersister.readConnectedAccountsFromPersistentStorage();
                LoggingUtility.Companion.logMethodExit$default(companion, "initialize", null, null, 6, null);
            } catch (Exception e) {
                if ((e instanceof MobileAccessException) && ((MobileAccessException) e).getMobileAccessExceptionType() == MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL) {
                    AlLog.w("Encountered an error while reading connected account(s) (possible recoverable error)", new Object[0]);
                    try {
                        removePersistedConnectedAccountData();
                        LoggingUtility.Companion.logMethodExit$default(LoggingUtility.INSTANCE, "initialize", null, null, 6, null);
                        return;
                    } catch (Exception e2) {
                        AlLog.e(e2, "Encountered an error while removing all account and connected account data", new Object[0]);
                        MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
                        StringHelper.Companion companion2 = StringHelper.INSTANCE;
                        throw new MobileAccessException(e2, mobileAccessExceptionType, companion2.getString(R.string.account_manager_initialize_failed_error_description), companion2.getString(R.string.account_manager_initialize_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
                    }
                }
                AlLog.e(e, "Encountered an error while reading connected account(s) from persistent storage", new Object[0]);
                MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
                StringHelper.Companion companion3 = StringHelper.INSTANCE;
                throw new MobileAccessException(e, mobileAccessExceptionType2, companion3.getString(R.string.account_manager_initialize_failed_error_description), companion3.getString(R.string.account_manager_initialize_failed_failure_reason), companion3.getString(R.string.default_recovery_suggestion), null, 32, null);
            }
        } catch (Exception e3) {
            if ((e3 instanceof MobileAccessException) && ((MobileAccessException) e3).getMobileAccessExceptionType() == MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL) {
                AlLog.w("Encountered an error while reading account. Attempting recovery.", new Object[0]);
                try {
                    removeAllPersistedAccountData();
                    LoggingUtility.Companion.logMethodExit$default(LoggingUtility.INSTANCE, "initialize", null, null, 6, null);
                    return;
                } catch (Exception e4) {
                    AlLog.e(e4, "Encountered an error while removing all account and connected account data", new Object[0]);
                    MobileAccessExceptionType mobileAccessExceptionType3 = MobileAccessExceptionType.OPERATION_FAILED;
                    StringHelper.Companion companion4 = StringHelper.INSTANCE;
                    throw new MobileAccessException(e4, mobileAccessExceptionType3, companion4.getString(R.string.account_manager_initialize_failed_error_description), companion4.getString(R.string.account_manager_initialize_failed_failure_reason), companion4.getString(R.string.default_recovery_suggestion), null, 32, null);
                }
            }
            AlLog.e(e3, "Encountered an error while reading account from persistent storage", new Object[0]);
            MobileAccessExceptionType mobileAccessExceptionType4 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion5 = StringHelper.INSTANCE;
            throw new MobileAccessException(e3, mobileAccessExceptionType4, companion5.getString(R.string.account_manager_initialize_failed_error_description), companion5.getString(R.string.account_manager_initialize_failed_failure_reason), companion5.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    @Override // com.allegion.accesssdk.interfaces.Initializable
    public void uninitialize() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "uninitialize", null, 2, null);
        this.accountPersister.clear();
        clearSelectedAccount();
        LoggingUtility.Companion.logMethodExit$default(companion, "uninitialize", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.AccountManagement
    public boolean confirmEnrollment() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "confirmEnrollment", null, 2, null);
        try {
            this.accountPersister.readAccountFromPersistentStorage();
            if (isEnrolled()) {
                try {
                    this.accountPersister.readConnectedAccountsFromPersistentStorage();
                } catch (Exception e) {
                    if ((e instanceof MobileAccessException) && ((MobileAccessException) e).getMobileAccessExceptionType() == MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL) {
                        AlLog.w("Encountered an error while reading connected account(s). Attempting recovery.", new Object[0]);
                        try {
                            removeAllPersistedAccountData();
                            LoggingUtility.Companion.logMethodExit$default(LoggingUtility.INSTANCE, "confirmEnrollment", null, null, 6, null);
                            return isEnrolled();
                        } catch (Exception e2) {
                            AlLog.e(e2, "Encountered an error while removing all account and connected account data", new Object[0]);
                            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
                            StringHelper.Companion companion2 = StringHelper.INSTANCE;
                            throw new MobileAccessException(e2, mobileAccessExceptionType, companion2.getString(R.string.account_manager_confirm_enrollment_failed_error_description), companion2.getString(R.string.account_manager_confirm_enrollment_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
                        }
                    }
                    AlLog.e(e, "Encountered an error while reading connected account(s) from persistent storage", new Object[0]);
                    MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
                    StringHelper.Companion companion3 = StringHelper.INSTANCE;
                    throw new MobileAccessException(e, mobileAccessExceptionType2, companion3.getString(R.string.account_manager_confirm_enrollment_failed_error_description), companion3.getString(R.string.account_manager_confirm_enrollment_failure_reason), companion3.getString(R.string.default_recovery_suggestion), null, 32, null);
                }
            }
            LoggingUtility.Companion.logMethodExit$default(companion, "confirmEnrollment", null, null, 6, null);
            return isEnrolled();
        } catch (Exception e3) {
            if ((e3 instanceof MobileAccessException) && ((MobileAccessException) e3).getMobileAccessExceptionType() == MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL) {
                AlLog.w("Encountered an error while reading account. Attempting recovery.", new Object[0]);
                try {
                    removeAllPersistedAccountData();
                    LoggingUtility.Companion.logMethodExit$default(LoggingUtility.INSTANCE, "confirmEnrollment", null, null, 6, null);
                    return isEnrolled();
                } catch (Exception e4) {
                    AlLog.e(e4, "Encountered an error while removing all account and connected account data", new Object[0]);
                    MobileAccessExceptionType mobileAccessExceptionType3 = MobileAccessExceptionType.OPERATION_FAILED;
                    StringHelper.Companion companion4 = StringHelper.INSTANCE;
                    throw new MobileAccessException(e4, mobileAccessExceptionType3, companion4.getString(R.string.account_manager_confirm_enrollment_failed_error_description), companion4.getString(R.string.account_manager_confirm_enrollment_failure_reason), companion4.getString(R.string.default_recovery_suggestion), null, 32, null);
                }
            }
            AlLog.e(e3, "Encountered an error while reading account from persistent storage", new Object[0]);
            MobileAccessExceptionType mobileAccessExceptionType4 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion5 = StringHelper.INSTANCE;
            throw new MobileAccessException(e3, mobileAccessExceptionType4, companion5.getString(R.string.account_manager_confirm_enrollment_failed_error_description), companion5.getString(R.string.account_manager_confirm_enrollment_failure_reason), companion5.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    @Override // com.allegion.accesssdk.interfaces.AccountManagement
    public synchronized void updateAccessToken(@NotNull String accessToken) {
        Unit unit;
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        companion.logMethodEntry("updateAccessToken", MapsKt.mapOf(TuplesKt.to("accesstoken", accessToken)));
        ConnectedAccount selectedConnectedAccount = getSelectedConnectedAccount();
        if (selectedConnectedAccount != null) {
            selectedConnectedAccount.updateAccessToken(accessToken);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.NO_CONNECTED_ACCOUNT_SELECTED;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException = new MobileAccessException(exc, mobileAccessExceptionType, companion2.getString(R.string.update_access_token_without_selected_connected_account_error_description), companion2.getString(R.string.update_access_token_without_selected_connected_account_failure_reason), companion2.getString(R.string.update_access_token_without_selected_connected_account_recovery_suggestion), null, 32, null);
            AlLog.e(mobileAccessException, "Encountered an error while updating access token", new Object[0]);
            throw mobileAccessException;
        }
        try {
            storeConnectedAccount(selectedConnectedAccount);
            LoggingUtility.Companion.logMethodExit$default(companion, "updateAccessToken", null, "Updated the stored connected account with a new access token", 2, null);
        } catch (Exception e) {
            AlLog.e(e, "Encountered an error while storing the updated accessToken", new Object[0]);
            MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.FAILED_TO_STORE_MODEL;
            StringHelper.Companion companion3 = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType2, companion3.getString(R.string.store_updated_access_token_failed_error_description), companion3.getString(R.string.store_updated_access_token_failed_failure_reason), companion3.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    private final void storeAccount(Account account) {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        companion.logMethodEntry("storeAccount", MapsKt.mapOf(TuplesKt.to(AnalyticsConstants.ACCOUNT_CATEGORY, account.toString())));
        try {
            this.accountPersister.storeAccount(account);
            LoggingUtility.Companion.logMethodExit$default(companion, "storeAccount", null, null, 6, null);
        } catch (MobileAccessException e) {
            AlLog.e(e, "Encountered a 'MobileAccessException' from accountPersister while saving the provided account", new Object[0]);
            throw new MobileAccessException(e, MobileAccessExceptionType.FAILED_TO_STORE_MODEL, StringHelper.INSTANCE.getString(R.string.store_account_failed_error_description), e.getFailureReason(), e.getRecoverySuggestion(), null, 32, null);
        } catch (Exception e2) {
            AlLog.e(e2, "Encountered a generic exception from accountPersister while saving the provided account", new Object[0]);
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_STORE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(e2, mobileAccessExceptionType, companion2.getString(R.string.store_account_failed_error_description), companion2.getString(R.string.store_account_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    @Override // com.allegion.accesssdk.interfaces.AccountManagement
    public synchronized void storeConnectedAccount(@NotNull ConnectedAccount connectedAccount) {
        Intrinsics.checkNotNullParameter(connectedAccount, "connectedAccount");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        companion.logMethodEntry("storeConnectedAccount", MapsKt.mapOf(TuplesKt.to("connectedAccount", connectedAccount.toString())));
        try {
            this.accountPersister.storeConnectedAccount(connectedAccount);
            LoggingUtility.Companion.logMethodExit$default(companion, "storeConnectedAccount", null, null, 6, null);
        } catch (Exception e) {
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_STORE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException = new MobileAccessException(e, mobileAccessExceptionType, companion2.getString(R.string.store_connected_account_failed_error_description), companion2.getString(R.string.store_connected_account_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
            AlLog.e(e, "Encountered a failure while trying to persist the connectedAccount", new Object[0]);
            throw mobileAccessException;
        }
    }

    @Override // com.allegion.accesssdk.interfaces.AccountManagement
    public synchronized void storeEnrollmentResult(@NotNull EnrollmentResult enrollmentResult) {
        Intrinsics.checkNotNullParameter(enrollmentResult, "enrollmentResult");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        companion.logMethodEntry("storeEnrollmentResult", MapsKt.mapOf(TuplesKt.to("enrollmentResult", enrollmentResult.toString())));
        try {
            storeAccount(enrollmentResult.getAccount());
            storeConnectedAccount(enrollmentResult.getConnectedAccount());
            this.mutableSelectedConnectedAccount = enrollmentResult.getConnectedAccount();
            LoggingUtility.Companion.logMethodExit$default(companion, "storeEnrollmentResult", null, null, 6, null);
        } catch (Exception e) {
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_STORE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException = new MobileAccessException(e, mobileAccessExceptionType, companion2.getString(R.string.store_enrollment_result_failed_error_description), companion2.getString(R.string.store_enrollment_result_failed_failure_reason), companion2.getString(R.string.store_enrollment_result_failed_recovery_suggestion), null, 32, null);
            AlLog.e(mobileAccessException, "Encountered an error while attempting to store enrollment result", new Object[0]);
            throw mobileAccessException;
        }
    }

    @Override // com.allegion.accesssdk.interfaces.AccountManagement
    @NotNull
    public synchronized Account retrieveAccount() {
        Account accountRetrieveAccount;
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "retrieveAccount", null, 2, null);
        try {
            accountRetrieveAccount = this.accountPersister.retrieveAccount();
            LoggingUtility.Companion.logMethodExit$default(companion, "retrieveAccount", accountRetrieveAccount.toString(), null, 4, null);
        } catch (Exception e) {
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException = new MobileAccessException(e, mobileAccessExceptionType, companion2.getString(R.string.retrieve_account_failed_error_description), companion2.getString(R.string.retrieve_account_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
            AlLog.e(mobileAccessException, "Encountered an unexpected error while retrieving account", new Object[0]);
            throw mobileAccessException;
        }
        return accountRetrieveAccount;
    }

    @Override // com.allegion.accesssdk.interfaces.AccountManagement
    @NotNull
    public PlenaryCredentials retrievePlenaryCredentials() {
        PlenaryCredentials plenaryCredentials;
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        Unit unit = null;
        LoggingUtility.Companion.logMethodEntry$default(companion, "retrievePlenaryCredentials", null, 2, null);
        PlenaryCredentials plenaryCredentialsEmpty = PlenaryCredentials.INSTANCE.empty();
        Account accountRetrieveAccount = this.accountPersister.retrieveAccount();
        synchronized (this) {
            try {
                if (accountRetrieveAccount.isEmpty()) {
                    Exception exc = new Exception();
                    MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.ACCOUNT_NOT_FOUND;
                    StringHelper.Companion companion2 = StringHelper.INSTANCE;
                    MobileAccessException mobileAccessException = new MobileAccessException(exc, mobileAccessExceptionType, companion2.getString(R.string.retrieve_plenary_credentials_account_failed_error_description), companion2.getString(R.string.retrieve_plenary_credentials_account_failed_failure_reason), companion2.getString(R.string.retrieve_plenary_credentials_failed_recovery_suggestion), null, 32, null);
                    AlLog.e(mobileAccessException, "Encountered an error while retrieving plenary account, account was not found", new Object[0]);
                    throw mobileAccessException;
                }
                ConnectedAccount selectedConnectedAccount = getSelectedConnectedAccount();
                if (selectedConnectedAccount != null) {
                    plenaryCredentialsEmpty = new PlenaryCredentials(accountRetrieveAccount, selectedConnectedAccount);
                    unit = Unit.INSTANCE;
                }
                plenaryCredentials = plenaryCredentialsEmpty;
                if (unit == null) {
                    Exception exc2 = new Exception();
                    MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.NO_CONNECTED_ACCOUNT_SELECTED;
                    StringHelper.Companion companion3 = StringHelper.INSTANCE;
                    MobileAccessException mobileAccessException2 = new MobileAccessException(exc2, mobileAccessExceptionType2, companion3.getString(R.string.retrieve_plenary_credentials_connected_account_failed_error_description), companion3.getString(R.string.retrieve_plenary_credentials_connected_account_failed_failure_reason), companion3.getString(R.string.retrieve_plenary_credentials_failed_recovery_suggestion), null, 32, null);
                    AlLog.e(mobileAccessException2, "Encountered an error while retrieving plenary account, no connected account selected", new Object[0]);
                    throw mobileAccessException2;
                }
                LoggingUtility.Companion.logMethodExit$default(companion, "retrievePlenaryCredentials", plenaryCredentials.toString(), null, 4, null);
            } catch (Throwable th) {
                throw th;
            }
        }
        return plenaryCredentials;
    }

    @Override // com.allegion.accesssdk.interfaces.AccountManagement
    public synchronized void selectConnectedAccount(@NotNull UUID connectedAccountIdentifier) {
        Intrinsics.checkNotNullParameter(connectedAccountIdentifier, "connectedAccountIdentifier");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        companion.logMethodEntry("selectConnectedAccount", MapsKt.mapOf(TuplesKt.to("connectedAccountIdentifier", connectedAccountIdentifier.toString())));
        ConnectedAccount connectedAccountRetrieveConnectedAccount = this.accountPersister.retrieveConnectedAccount(connectedAccountIdentifier);
        if (connectedAccountRetrieveConnectedAccount == null) {
            AlLog.w("Unable to find a connected account with identifier: [" + connectedAccountIdentifier + "]", new Object[0]);
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.CONNECTED_ACCOUNT_NOT_FOUND;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion2.getString(R.string.find_connected_account_failed_error_description), companion2.getString(R.string.find_connected_account_failed_failure_reason, connectedAccountIdentifier), companion2.getString(R.string.select_connected_account_failed_recovery_suggestion), null, 32, null);
        }
        LoggingUtility.Companion.logMethodExit$default(companion, "selectConnectedAccount", null, null, 6, null);
        this.mutableSelectedConnectedAccount = connectedAccountRetrieveConnectedAccount;
    }

    @Override // com.allegion.accesssdk.interfaces.AccountManagement
    public void clearSelectedAccount() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "clearSelectedAccount", null, 2, null);
        this.mutableSelectedConnectedAccount = null;
        LoggingUtility.Companion.logMethodExit$default(companion, "clearSelectedAccount", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.AccountManagement
    @NotNull
    public ConnectedAccount findConnectedAccount(@NotNull UUID integrationId, @NotNull String assignmentIdentity) {
        Intrinsics.checkNotNullParameter(integrationId, "integrationId");
        Intrinsics.checkNotNullParameter(assignmentIdentity, "assignmentIdentity");
        ConnectedAccount[] connectedAccountArrRetrieveConnectedAccounts = this.accountPersister.retrieveConnectedAccounts();
        ArrayList arrayList = new ArrayList();
        for (ConnectedAccount connectedAccount : connectedAccountArrRetrieveConnectedAccounts) {
            if (Intrinsics.areEqual(connectedAccount.getIntegrationId(), integrationId) && Intrinsics.areEqual(connectedAccount.getAssignmentIdentity(), assignmentIdentity)) {
                arrayList.add(connectedAccount);
            }
        }
        return arrayList.isEmpty() ? ConnectedAccount.INSTANCE.getEmpty() : (ConnectedAccount) arrayList.get(0);
    }

    @Override // com.allegion.accesssdk.interfaces.Initializable
    public void removeLegacyData() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "removeLegacyData", null, 2, null);
        this.accountPersister.removeLegacyData();
        LoggingUtility.Companion.logMethodEntry$default(companion, "removeLegacyData", null, 2, null);
    }

    private final void removeAllPersistedAccountData() throws Exception {
        removePersistedAccountData();
        removePersistedConnectedAccountData();
        this.accountPersister.clear();
    }

    private final void removePersistedAccountData() throws Exception {
        try {
            this.accountPersister.removeAccount();
        } catch (Exception e) {
            AlLog.e(e, "Encountered an error while removing account from persistent storage", new Object[0]);
            throw e;
        }
    }

    private final void removePersistedConnectedAccountData() throws Exception {
        try {
            this.accountPersister.removeConnectedAccount();
        } catch (Exception e) {
            AlLog.e(e, "Encountered an error while removing connected accounts from persistent storage", new Object[0]);
            throw e;
        }
    }
}
