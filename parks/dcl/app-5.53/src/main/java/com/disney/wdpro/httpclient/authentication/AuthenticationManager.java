package com.disney.wdpro.httpclient.authentication;

import android.accounts.AuthenticatorException;
import android.accounts.NetworkErrorException;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplications;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.httpclient.authentication.model.UserBaseProfile;
import com.google.common.base.Optional;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public interface AuthenticationManager {
    void continuePendingRequest();

    void finishIncrementalRegistration();

    AccessTokenStatus getAccessTokenStatus(String str) throws IOException;

    String getAuthToken(String str, String str2, boolean z) throws AuthenticatorException;

    String getAuthZJwtToken();

    DisneyApplications getDisneyApplications();

    AccessTokenStatus getGuestAuthTokenStatus() throws IOException;

    @Deprecated
    String getJwtToken();

    @Deprecated
    String getJwtToken(String str);

    @Deprecated
    HashMap<String, String> getJwtTokens();

    String getPublicToken(String str) throws JSONException, IOException;

    @Deprecated
    <T> T getUserData();

    @Deprecated
    String getUserEmail();

    String getUserSwid();

    boolean hasSecurityExceptions();

    void invalidateAuthToken(String str);

    void invalidateTokens(String str);

    boolean isInformationRequired();

    boolean isSSOAuthenticationRequired();

    boolean isSSOEnabled();

    boolean isUserAuthenticated();

    LoginResponse loginWithRefreshTokenPepcomJwt() throws JSONException, IOException, AuthenticatorException;

    void logout();

    void logoutCurrentApp();

    Optional<String> peekAuthToken(String str, String str2);

    String refreshGuestToken(String str, String str2) throws JSONException, IOException;

    @Deprecated
    String refreshJwtToken() throws NetworkErrorException, AuthenticatorException;

    @Deprecated
    String refreshJwtToken(String str) throws NetworkErrorException, AuthenticatorException;

    @Deprecated
    <T> T refreshUserData(UserBaseProfile userBaseProfile) throws IOException, AuthenticatorException;

    void removeApplicationFromAccount(String str);

    void removePendingRequests();

    <T> void saveUserData(String str, String str2, T t);

    void setJwtToken(String str, String str2);

    <T> T updateUserData(T t);
}
