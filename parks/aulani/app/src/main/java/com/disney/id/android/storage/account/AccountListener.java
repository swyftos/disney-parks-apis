package com.disney.id.android.storage.account;

import android.accounts.Account;
import android.accounts.AccountManagerFuture;
import android.accounts.OnAccountsUpdateListener;
import android.os.Bundle;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccountListener.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u001d\u001a\u00020\u001e2\u0010\u0010\u001f\u001a\f\u0012\u0006\b\u0001\u0012\u00020!\u0018\u00010 H\u0016¢\u0006\u0002\u0010\"R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\n\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006$"}, d2 = {"Lcom/disney/id/android/storage/account/AccountListener;", "Landroid/accounts/OnAccountsUpdateListener;", "<init>", "()V", "accountAccess", "Lcom/disney/id/android/storage/account/AccountAccess;", "getAccountAccess$IdentitySDK_release", "()Lcom/disney/id/android/storage/account/AccountAccess;", "setAccountAccess$IdentitySDK_release", "(Lcom/disney/id/android/storage/account/AccountAccess;)V", "secureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getSecureStorage$IdentitySDK_release$annotations", "getSecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setSecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "onAccountsUpdated", "", "accounts", "", "Landroid/accounts/Account;", "([Landroid/accounts/Account;)V", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AccountListener implements OnAccountsUpdateListener {
    private static final String TAG = "AccountListener";

    @Inject
    public AccountAccess accountAccess;

    @Inject
    public LocalStorage secureStorage;

    @Inject
    public Stumper stumper;

    @Inject
    public Telemetry telemetry;
    public static final int $stable = 8;

    @Named(DIModule.SECURE_STORAGE)
    public static /* synthetic */ void getSecureStorage$IdentitySDK_release$annotations() {
    }

    public AccountListener() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    public final AccountAccess getAccountAccess$IdentitySDK_release() {
        AccountAccess accountAccess = this.accountAccess;
        if (accountAccess != null) {
            return accountAccess;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accountAccess");
        return null;
    }

    public final void setAccountAccess$IdentitySDK_release(AccountAccess accountAccess) {
        Intrinsics.checkNotNullParameter(accountAccess, "<set-?>");
        this.accountAccess = accountAccess;
    }

    public final LocalStorage getSecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.secureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secureStorage");
        return null;
    }

    public final void setSecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.secureStorage = localStorage;
    }

    public final Telemetry getTelemetry() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
        return null;
    }

    public final void setTelemetry(Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    @Override // android.accounts.OnAccountsUpdateListener
    public void onAccountsUpdated(Account[] accounts) {
        Account account;
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Accounts updated", LogCategory.TOKEN, null, 8, null);
        if (accounts != null) {
            int length = accounts.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    account = null;
                    break;
                }
                account = accounts[i];
                if (Intrinsics.areEqual(account.name, AccountAuthenticator.ACCOUNT_LABEL) && Intrinsics.areEqual(account.type, AccountAuthenticator.ACCOUNT_TYPE)) {
                    break;
                } else {
                    i++;
                }
            }
            if (account != null) {
                return;
            }
            final String str = (String) getSecureStorage$IdentitySDK_release().getOptional("sso_tokens", null, String.class, null);
            getAccountAccess$IdentitySDK_release().addAccount(new Function1() { // from class: com.disney.id.android.storage.account.AccountListener$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return AccountListener.onAccountsUpdated$lambda$1(this.f$0, str, (AccountManagerFuture) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAccountsUpdated$lambda$1(AccountListener accountListener, String str, AccountManagerFuture accountManagerFuture) {
        Intrinsics.checkNotNullParameter(accountManagerFuture, "future");
        Stumper.i$default(accountListener.getStumper$IdentitySDK_release(), TAG, "re-added account result " + ((Bundle) accountManagerFuture.getResult()), null, null, 12, null);
        accountListener.getAccountAccess$IdentitySDK_release().setUserData("sso_tokens", str);
        return Unit.INSTANCE;
    }
}
