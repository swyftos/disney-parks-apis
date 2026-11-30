package com.disney.id.android.storage.account;

import android.accounts.AbstractAccountAuthenticator;
import android.accounts.Account;
import android.accounts.AccountAuthenticatorResponse;
import android.accounts.AccountManager;
import android.content.Context;
import android.os.Bundle;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccountAuthenticator.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u001c\u0010\f\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016JG\u0010\u000f\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u0014J&\u0010\u0015\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0016J0\u0010\u0016\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016J0\u0010\u0018\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0016J3\u0010\u0019\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/storage/account/AccountAuthenticator;", "Landroid/accounts/AbstractAccountAuthenticator;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "editProperties", "Landroid/os/Bundle;", "response", "Landroid/accounts/AccountAuthenticatorResponse;", "accountType", "", "getAccountRemovalAllowed", "account", "Landroid/accounts/Account;", "addAccount", "authTokenType", "requiredFeatures", "", "options", "(Landroid/accounts/AccountAuthenticatorResponse;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;", "confirmCredentials", "getAuthToken", "getAuthTokenLabel", "updateCredentials", "hasFeatures", "features", "(Landroid/accounts/AccountAuthenticatorResponse;Landroid/accounts/Account;[Ljava/lang/String;)Landroid/os/Bundle;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AccountAuthenticator extends AbstractAccountAuthenticator {
    public static final String ACCOUNT_LABEL = "MyDisney";
    public static final String ACCOUNT_TYPE = "disney_identity";
    public static final String KEY_SSO_TOKEN = "sso_token";
    public static final String KEY_SSO_TOKENS = "sso_tokens";
    private static final String TAG = "AccountAuthenticator";
    private final Context context;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountAuthenticator(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle editProperties(AccountAuthenticatorResponse response, String accountType) {
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "authenticator // editProperties // " + accountType, LogCategory.TOKEN, null, 8, null);
        return new Bundle();
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle getAccountRemovalAllowed(AccountAuthenticatorResponse response, Account account) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("booleanResult", false);
        return bundle;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle addAccount(AccountAuthenticatorResponse response, String accountType, String authTokenType, String[] requiredFeatures, Bundle options) {
        String string;
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "authenticator // addAccount // " + accountType + " // " + authTokenType, null, null, 12, null);
        AccountManager accountManager = AccountManager.get(this.context);
        Bundle bundle = new Bundle();
        if (options != null && (string = options.getString("authAccount")) != null) {
            try {
                Account account = new Account(string, accountType == null ? ACCOUNT_TYPE : accountType);
                if (accountManager.addAccountExplicitly(account, null, null)) {
                    Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Account added: " + account, null, null, 12, null);
                    bundle.putString("authAccount", string);
                    bundle.putString("accountType", accountType);
                } else {
                    bundle.putString(NewRelicUtils.CODE_KEY, "ADD_FAILURE");
                    bundle.putString("errorMessage", "was unable to add this account explicitly");
                    Stumper.Companion.e$default(Stumper.INSTANCE, TAG, "Failed to add account", null, null, 12, null);
                }
            } catch (SecurityException e) {
                bundle.putString(NewRelicUtils.CODE_KEY, "SECURITY_EXCEPTION");
                bundle.putString("errorMessage", "Security exception: " + e.getMessage());
                Stumper.Companion.e$default(Stumper.INSTANCE, TAG, "Security Exception when adding account", null, null, 12, null);
                Unit unit = Unit.INSTANCE;
            }
            return bundle;
        }
        bundle.putString(NewRelicUtils.CODE_KEY, "NO_NAME");
        bundle.putString("errorMessage", "An account name must be specified for this testing path");
        Stumper.Companion.e$default(Stumper.INSTANCE, TAG, "Failed to add account", null, null, 12, null);
        return bundle;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle confirmCredentials(AccountAuthenticatorResponse response, Account account, Bundle options) {
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "authenticator // confirmCredentials // " + account, LogCategory.TOKEN, null, 8, null);
        return new Bundle();
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle getAuthToken(AccountAuthenticatorResponse response, Account account, String authTokenType, Bundle options) {
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "authenticator // getAuthToken // " + account + " // " + authTokenType, LogCategory.TOKEN, null, 8, null);
        return new Bundle();
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public String getAuthTokenLabel(String authTokenType) {
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "authenticator // getAuthTokenLabel // " + authTokenType, LogCategory.TOKEN, null, 8, null);
        return "Auth Token";
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle updateCredentials(AccountAuthenticatorResponse response, Account account, String authTokenType, Bundle options) {
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "authenticator // updateCredentials // " + account + " // " + authTokenType, LogCategory.TOKEN, null, 8, null);
        return new Bundle();
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle hasFeatures(AccountAuthenticatorResponse response, Account account, String[] features) {
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "authenticator // hasFeatures // " + account, LogCategory.TOKEN, null, 8, null);
        return new Bundle();
    }
}
