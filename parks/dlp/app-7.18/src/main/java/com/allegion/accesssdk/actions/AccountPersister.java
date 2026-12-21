package com.allegion.accesssdk.actions;

import com.allegion.accesssdk.R;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.IAccountPersistence;
import com.allegion.accesssdk.interfaces.IModelPersistenceManager;
import com.allegion.accesssdk.interfaces.Publisher;
import com.allegion.accesssdk.models.Account;
import com.allegion.accesssdk.models.ConnectedAccount;
import com.allegion.accesssdk.utilities.AnalyticsConstants;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.logging.AlLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%B5\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010\nJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\u0006\u0010\u001a\u001a\u00020\u0015J\b\u0010\u001b\u001a\u00020\u0007H\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050 H\u0016¢\u0006\u0002\u0010!J\u0010\u0010\"\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u0005H\u0016R\u001e\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013¨\u0006&"}, d2 = {"Lcom/allegion/accesssdk/actions/AccountPersister;", "Lcom/allegion/accesssdk/interfaces/IAccountPersistence;", "connectedAccountPersistenceManager", "Lcom/allegion/accesssdk/interfaces/IModelPersistenceManager;", "Ljava/util/ArrayList;", "Lcom/allegion/accesssdk/models/ConnectedAccount;", "accountPersistenceManager", "Lcom/allegion/accesssdk/models/Account;", "accountPublisher", "Lcom/allegion/accesssdk/interfaces/Publisher;", "(Lcom/allegion/accesssdk/interfaces/IModelPersistenceManager;Lcom/allegion/accesssdk/interfaces/IModelPersistenceManager;Lcom/allegion/accesssdk/interfaces/Publisher;)V", "value", AnalyticsConstants.ACCOUNT_CATEGORY, "setAccount", "(Lcom/allegion/accesssdk/models/Account;)V", "connectedAccounts", "", "isAccountPersisterInitialized", "", "()Z", "clear", "", "readAccountFromPersistentStorage", "readConnectedAccountsFromPersistentStorage", "removeAccount", "removeConnectedAccount", "removeLegacyData", "retrieveAccount", "retrieveConnectedAccount", "connectedAccountIdentifier", "Ljava/util/UUID;", "retrieveConnectedAccounts", "", "()[Lcom/allegion/accesssdk/models/ConnectedAccount;", "storeAccount", "storeConnectedAccount", "connectedAccount", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccountPersister.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountPersister.kt\ncom/allegion/accesssdk/actions/AccountPersister\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,271:1\n37#2,2:272\n37#2,2:281\n350#3,7:274\n350#3,7:283\n*S KotlinDebug\n*F\n+ 1 AccountPersister.kt\ncom/allegion/accesssdk/actions/AccountPersister\n*L\n142#1:272,2\n184#1:281,2\n144#1:274,7\n205#1:283,7\n*E\n"})
public final class AccountPersister implements IAccountPersistence {
    private static final int connectAccountNotFoundSignifier = -1;

    @NotNull
    private Account account;

    @NotNull
    private final IModelPersistenceManager<Account> accountPersistenceManager;

    @NotNull
    private final Publisher<Account> accountPublisher;

    @NotNull
    private final IModelPersistenceManager<ArrayList<ConnectedAccount>> connectedAccountPersistenceManager;

    @NotNull
    private final List<ConnectedAccount> connectedAccounts;

    public AccountPersister(@NotNull IModelPersistenceManager<ArrayList<ConnectedAccount>> iModelPersistenceManager, @NotNull IModelPersistenceManager<Account> iModelPersistenceManager2, @NotNull Publisher<Account> publisher) {
        Intrinsics.checkNotNullParameter(iModelPersistenceManager, "connectedAccountPersistenceManager");
        Intrinsics.checkNotNullParameter(iModelPersistenceManager2, "accountPersistenceManager");
        Intrinsics.checkNotNullParameter(publisher, "accountPublisher");
        this.connectedAccountPersistenceManager = iModelPersistenceManager;
        this.accountPersistenceManager = iModelPersistenceManager2;
        this.accountPublisher = publisher;
        this.connectedAccounts = new ArrayList();
        this.account = Account.INSTANCE.getEmpty();
    }

    public final boolean isAccountPersisterInitialized() {
        return !this.connectedAccounts.isEmpty();
    }

    private final void setAccount(Account account) {
        this.account = account;
        this.accountPublisher.publishUpdate(account);
    }

    @Override // com.allegion.accesssdk.interfaces.IAccountPersistence
    public synchronized void readAccountFromPersistentStorage() {
        try {
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            LoggingUtility.Companion.logMethodEntry$default(companion, "readAccountFromPersistentStorage", null, 2, null);
            try {
                Account accountRetrieve = this.accountPersistenceManager.retrieve();
                if (accountRetrieve == null) {
                    accountRetrieve = Account.INSTANCE.getEmpty();
                }
                setAccount(accountRetrieve);
                LoggingUtility.Companion.logMethodExit$default(companion, "readAccountFromPersistentStorage", null, null, 6, null);
            } catch (Exception e) {
                AlLog.e(e, "Encountered an unexpected error while retrieving an account from persistent storage", new Object[0]);
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL;
                StringHelper.Companion companion2 = StringHelper.INSTANCE;
                throw new MobileAccessException(e, mobileAccessExceptionType, companion2.getString(R.string.account_persister_initialize_failed_error_description), companion2.getString(R.string.retrieve_account_failed_error_description), companion2.getString(R.string.reinitialize_recovery_suggestion), null, 32, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.allegion.accesssdk.interfaces.IAccountPersistence
    public synchronized void readConnectedAccountsFromPersistentStorage() {
        LoggingUtility.Companion.logMethodEntry$default(LoggingUtility.INSTANCE, "readConnectedAccountsFromPersistentStorage", null, 2, null);
        try {
            ArrayList<ConnectedAccount> arrayListRetrieve = this.connectedAccountPersistenceManager.retrieve();
            if (arrayListRetrieve != null) {
                this.connectedAccounts.clear();
                this.connectedAccounts.addAll(arrayListRetrieve);
            }
        } catch (Exception e) {
            AlLog.e(e, "Encountered an unexpected error while retrieving connectedAccounts from persistent storage", new Object[0]);
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType, companion.getString(R.string.account_persister_initialize_failed_error_description), companion.getString(R.string.retrieve_connected_accounts_failed_error_description), companion.getString(R.string.reinitialize_recovery_suggestion), null, 32, null);
        }
    }

    @Override // com.allegion.accesssdk.interfaces.IAccountPersistence
    public synchronized void clear() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "clear", null, 2, null);
        this.connectedAccounts.clear();
        setAccount(Account.INSTANCE.getEmpty());
        LoggingUtility.Companion.logMethodExit$default(companion, "clear", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.IAccountPersistence
    public synchronized void removeAccount() {
        this.accountPersistenceManager.remove();
    }

    @Override // com.allegion.accesssdk.interfaces.IAccountPersistence
    public synchronized void removeConnectedAccount() {
        this.connectedAccountPersistenceManager.remove();
    }

    @Override // com.allegion.accesssdk.interfaces.IAccountPersistence
    public synchronized boolean storeConnectedAccount(@NotNull ConnectedAccount connectedAccount) {
        try {
            Intrinsics.checkNotNullParameter(connectedAccount, "connectedAccount");
            LoggingUtility.INSTANCE.logMethodEntry("storeConnectedAccount", MapsKt.mapOf(TuplesKt.to("connectedAccount", connectedAccount.toString())));
            UUID id = connectedAccount.getID();
            ArrayList<ConnectedAccount> arrayList = new ArrayList<>();
            CollectionsKt.addAll(arrayList, this.connectedAccounts.toArray(new ConnectedAccount[0]));
            Iterator<ConnectedAccount> it = this.connectedAccounts.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (Intrinsics.areEqual(it.next().getID(), id)) {
                    break;
                }
                i++;
            }
            if (i != -1) {
                arrayList.get(i).updateAccessToken(connectedAccount.getAccessToken());
            } else {
                arrayList.add(connectedAccount);
            }
            try {
                this.connectedAccountPersistenceManager.store(arrayList);
                this.connectedAccounts.clear();
                this.connectedAccounts.addAll(arrayList);
                LoggingUtility.Companion.logMethodExit$default(LoggingUtility.INSTANCE, "storeConnectedAccount", String.valueOf(true), null, 4, null);
            } catch (Exception e) {
                AlLog.e(e, "Encountered an unexpected error while persisting connectedAccounts storeConnectedAccount", new Object[0]);
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_STORE_MODEL;
                StringHelper.Companion companion = StringHelper.INSTANCE;
                throw new MobileAccessException(e, mobileAccessExceptionType, companion.getString(R.string.store_connected_account_failed_error_description), companion.getString(R.string.store_connected_account_failed_error_description), companion.getString(R.string.account_persister_recovery_suggestion), null, 32, null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    @Override // com.allegion.accesssdk.interfaces.IAccountPersistence
    @NotNull
    public synchronized ConnectedAccount[] retrieveConnectedAccounts() {
        ConnectedAccount[] connectedAccountArr;
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "retrieveConnectedAccounts", null, 2, null);
        connectedAccountArr = (ConnectedAccount[]) this.connectedAccounts.toArray(new ConnectedAccount[0]);
        LoggingUtility.Companion.logMethodExit$default(companion, "retrieveConnectedAccounts", connectedAccountArr.toString(), null, 4, null);
        return connectedAccountArr;
    }

    @Override // com.allegion.accesssdk.interfaces.IAccountPersistence
    @Nullable
    public synchronized ConnectedAccount retrieveConnectedAccount(@NotNull UUID connectedAccountIdentifier) {
        ConnectedAccount connectedAccount;
        try {
            Intrinsics.checkNotNullParameter(connectedAccountIdentifier, "connectedAccountIdentifier");
            LoggingUtility.INSTANCE.logMethodEntry("retrieveConnectedAccount", MapsKt.mapOf(TuplesKt.to("connectedAccountIdentified", connectedAccountIdentifier.toString())));
            List<ConnectedAccount> list = this.connectedAccounts;
            Iterator<ConnectedAccount> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (Intrinsics.areEqual(it.next().getID(), connectedAccountIdentifier)) {
                    break;
                }
                i++;
            }
            connectedAccount = (ConnectedAccount) CollectionsKt.getOrNull(list, i);
            LoggingUtility.Companion.logMethodExit$default(LoggingUtility.INSTANCE, "retrieveConnectedAccount", String.valueOf(connectedAccount), null, 4, null);
        } catch (Throwable th) {
            throw th;
        }
        return connectedAccount;
    }

    @Override // com.allegion.accesssdk.interfaces.IAccountPersistence
    public synchronized boolean storeAccount(@NotNull Account account) {
        Intrinsics.checkNotNullParameter(account, AnalyticsConstants.ACCOUNT_CATEGORY);
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        companion.logMethodEntry("storeAccount", MapsKt.mapOf(TuplesKt.to(AnalyticsConstants.ACCOUNT_CATEGORY, account.toString())));
        try {
            this.accountPersistenceManager.store(account);
            setAccount(account);
            AlLog.i("Exiting storeAccount", new Object[0]);
            AlLog.d("Returning Boolean: [true]", new Object[0]);
            LoggingUtility.Companion.logMethodExit$default(companion, "storeAccount", String.valueOf(true), null, 4, null);
        } catch (Exception e) {
            AlLog.e(e, "Encountered an unexpected error while storing account in storeConnectedAccount", new Object[0]);
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_STORE_MODEL;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType, companion2.getString(R.string.store_account_failed_error_description), companion2.getString(R.string.store_account_failed_error_description), companion2.getString(R.string.account_persister_recovery_suggestion), null, 32, null);
        }
        return true;
    }

    @Override // com.allegion.accesssdk.interfaces.IAccountPersistence
    @NotNull
    public synchronized Account retrieveAccount() {
        Account account;
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "retrieveAccount", null, 2, null);
        account = this.account;
        LoggingUtility.Companion.logMethodExit$default(companion, "retrieveAccount", account.toString(), null, 4, null);
        return account;
    }

    public final synchronized void removeLegacyData() {
        this.accountPersistenceManager.removeLegacyData();
        this.connectedAccountPersistenceManager.removeLegacyData();
    }
}
