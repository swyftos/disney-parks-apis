package com.disney.wdpro.httpclient.authentication;

import android.accounts.AbstractAccountAuthenticator;
import android.accounts.Account;
import android.accounts.AccountAuthenticatorResponse;
import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.Bundle;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
class Authenticator extends AbstractAccountAuthenticator {
    private AuthenticationManager authManager;

    public Authenticator(Context context, AuthenticationManager authenticationManager) {
        super((Context) Preconditions.checkNotNull(context));
        this.authManager = (AuthenticationManager) Preconditions.checkNotNull(authenticationManager);
    }

    private Bundle returnAuthTokenBundle(String str, Account account, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("authAccount", account.name);
        bundle.putString("accountType", str2);
        bundle.putString("authtoken", str);
        return bundle;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle addAccount(AccountAuthenticatorResponse accountAuthenticatorResponse, String str, String str2, String[] strArr, Bundle bundle) {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle confirmCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, Bundle bundle) {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle editProperties(AccountAuthenticatorResponse accountAuthenticatorResponse, String str) {
        throw new UnsupportedOperationException();
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle getAuthToken(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String str, Bundle bundle) throws NetworkErrorException {
        if (!"com.disney.wdpro.android.mdx.guest".equals(str)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("errorMessage", "invalid authTokenType");
            return bundle2;
        }
        Optional<String> optionalPeekAuthToken = this.authManager.peekAuthToken(str);
        if (optionalPeekAuthToken.isPresent()) {
            return returnAuthTokenBundle(optionalPeekAuthToken.get(), account, str);
        }
        if (str.equals("com.disney.wdpro.android.mdx.guest")) {
            Optional<String> optionalPeekAuthToken2 = this.authManager.peekAuthToken("com.disney.wdpro.android.mdx.guest.refresh");
            if (optionalPeekAuthToken2.isPresent()) {
                try {
                    return returnAuthTokenBundle(this.authManager.refreshGuestToken(optionalPeekAuthToken2.get()), account, str);
                } catch (IOException | JSONException unused) {
                }
            }
            this.authManager.logout();
            this.authManager.showSignIn();
        }
        Bundle bundle3 = new Bundle();
        bundle3.putParcelable("intent", null);
        return bundle3;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public String getAuthTokenLabel(String str) {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle hasFeatures(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String[] strArr) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("booleanResult", false);
        return bundle;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle updateCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String str, Bundle bundle) {
        return null;
    }
}
