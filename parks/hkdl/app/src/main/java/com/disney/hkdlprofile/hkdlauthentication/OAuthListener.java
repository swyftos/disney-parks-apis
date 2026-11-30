package com.disney.hkdlprofile.hkdlauthentication;

import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface OAuthListener extends AuthenticatorListener {
    void onLogin();

    void onLogout();

    void onLogoutFromCurrentApp();

    default void onStartUp(Boolean bool, TrustLevel trustLevel) {
        Objects.toString(trustLevel);
    }
}
