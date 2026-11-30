package com.disney.id.android.storage.account;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.OnAccountsUpdateListener;
import android.content.Context;
import android.os.Bundle;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccountAccess.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\"\u0010\n\u001a\u00020\u000b2\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u000b0\rH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\tH\u0016J\u001a\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/storage/account/IdentityAccountAccess;", "Lcom/disney/id/android/storage/account/AccountAccess;", "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "accountManager", "Landroid/accounts/AccountManager;", "getAccount", "Landroid/accounts/Account;", "addAccount", "", "accountManagerCallback", "Lkotlin/Function1;", "Landroid/accounts/AccountManagerFuture;", "Landroid/os/Bundle;", "removeAccount", "", "account", "setUserData", "key", "", "value", "getUserData", "addAccountListener", "listener", "Landroid/accounts/OnAccountsUpdateListener;", "removeAccountListener", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentityAccountAccess implements AccountAccess {
    public static final int $stable = 8;
    private final AccountManager accountManager;

    public IdentityAccountAccess(Context context) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.accountManager = AccountManager.get(context);
    }

    @Override // com.disney.id.android.storage.account.AccountAccess
    public Account getAccount() {
        Account[] accountsByType;
        AccountManager accountManager = this.accountManager;
        Object obj = null;
        List list = (accountManager == null || (accountsByType = accountManager.getAccountsByType(AccountAuthenticator.ACCOUNT_TYPE)) == null) ? null : ArraysKt.toList(accountsByType);
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((Account) obj2).name, AccountAuthenticator.ACCOUNT_LABEL)) {
                obj = obj2;
                break;
            }
        }
        return (Account) obj;
    }

    @Override // com.disney.id.android.storage.account.AccountAccess
    public void addAccount(final Function1<? super AccountManagerFuture<Bundle>, Unit> accountManagerCallback) {
        Intrinsics.checkNotNullParameter(accountManagerCallback, "accountManagerCallback");
        Bundle bundle = new Bundle();
        bundle.putString("authAccount", AccountAuthenticator.ACCOUNT_LABEL);
        AccountManager accountManager = this.accountManager;
        if (accountManager != null) {
            accountManager.addAccount(AccountAuthenticator.ACCOUNT_TYPE, null, null, bundle, null, new AccountManagerCallback() { // from class: com.disney.id.android.storage.account.IdentityAccountAccess$$ExternalSyntheticLambda0
                @Override // android.accounts.AccountManagerCallback
                public final void run(AccountManagerFuture accountManagerFuture) {
                    accountManagerCallback.invoke(accountManagerFuture);
                }
            }, null);
        }
    }

    @Override // com.disney.id.android.storage.account.AccountAccess
    public boolean removeAccount(Account account) {
        Intrinsics.checkNotNullParameter(account, "account");
        AccountManager accountManager = this.accountManager;
        return accountManager != null && accountManager.removeAccountExplicitly(account);
    }

    @Override // com.disney.id.android.storage.account.AccountAccess
    public boolean setUserData(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Account account = getAccount();
        if (account == null) {
            return false;
        }
        AccountManager accountManager = this.accountManager;
        if (accountManager == null) {
            return true;
        }
        accountManager.setUserData(account, key, value);
        return true;
    }

    @Override // com.disney.id.android.storage.account.AccountAccess
    public String getUserData(String key) {
        AccountManager accountManager;
        Intrinsics.checkNotNullParameter(key, "key");
        Account account = getAccount();
        if (account == null || (accountManager = this.accountManager) == null) {
            return null;
        }
        return accountManager.getUserData(account, key);
    }

    @Override // com.disney.id.android.storage.account.AccountAccess
    public void addAccountListener(OnAccountsUpdateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AccountManager accountManager = this.accountManager;
        if (accountManager != null) {
            accountManager.addOnAccountsUpdatedListener(listener, null, true, new String[]{AccountAuthenticator.ACCOUNT_TYPE});
        }
    }

    @Override // com.disney.id.android.storage.account.AccountAccess
    public void removeAccountListener(OnAccountsUpdateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AccountManager accountManager = this.accountManager;
        if (accountManager != null) {
            accountManager.removeOnAccountsUpdatedListener(listener);
        }
    }
}
