package com.disney.wdpro.httpclient.authentication;

import android.accounts.AuthenticatorException;
import android.accounts.NetworkErrorException;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplications;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.httpclient.authentication.model.UserBaseProfile;
import java.io.IOException;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J$\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u0003H&J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\bH&J\u001c\u0010\u0016\u001a\u00020\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\bH&J\n\u0010\u0018\u001a\u0004\u0018\u00010\bH'J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\bH&J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&J\u0012\u0010\u001b\u001a\u00020\u00172\b\u0010\t\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\u001c\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\bH&J\u001f\u0010\u001d\u001a\u0004\u0018\u0001H\u001e\"\u0004\b\u0000\u0010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H&¢\u0006\u0002\u0010!J1\u0010\"\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u001e2\b\u0010#\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010\b2\b\u0010%\u001a\u0004\u0018\u0001H\u001eH&¢\u0006\u0002\u0010&J\u001f\u0010'\u001a\u0004\u0018\u0001H\u001e\"\u0004\b\u0000\u0010\u001e2\b\u0010%\u001a\u0004\u0018\u0001H\u001eH&¢\u0006\u0002\u0010(J\b\u0010)\u001a\u00020\u0017H&J\b\u0010*\u001a\u00020\u0017H&J\b\u0010+\u001a\u00020\u0017H&J\b\u0010,\u001a\u00020\u0017H&J\b\u0010-\u001a\u00020\u0017H&J\u0015\u00102\u001a\u0004\u0018\u0001H\u001e\"\u0004\b\u0000\u0010\u001eH&¢\u0006\u0002\u00103J\u001a\u0010:\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010;\u001a\u00020\bH&J\n\u0010<\u001a\u0004\u0018\u00010=H&J\u0012\u0010>\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\bH&J\u0014\u0010I\u001a\u0004\u0018\u00010@2\b\u0010E\u001a\u0004\u0018\u00010\bH&J\u0010\u0010N\u001a\u00020\u00172\u0006\u0010O\u001a\u00020\bH&R\u0012\u0010\u0004\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8&X§\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\b0\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010.\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0010R\u0014\u00100\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0010R\u0012\u00104\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0005R\u0012\u00105\u001a\u000206X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0012\u00109\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0005R\u0012\u0010?\u001a\u00020@X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010C\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u0010R\u0014\u0010E\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0010R\u0014\u0010G\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0010R\u0014\u0010J\u001a\u0004\u0018\u00010KX¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010Mø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006PÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "", "hasSecurityExceptions", "", "isSSOEnabled", "()Z", "isSSOAuthenticationRequired", "getAuthToken", "", "authTokenType", "requesterSwid", "requiresSecureScope", "jwtToken", "getJwtToken$annotations", "()V", "getJwtToken", "()Ljava/lang/String;", "jwtTokenName", "jwtTokens", "", "getJwtTokens", "()Ljava/util/Map;", "setJwtToken", "", "refreshJwtToken", "peekAuthToken", CreditCardViewModel.CLIENT_ID, "invalidateAuthToken", "invalidateTokens", "refreshUserData", "T", "baseProfile", "Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;", "(Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;)Ljava/lang/Object;", "saveUserData", "swid", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "data", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "updateUserData", "(Ljava/lang/Object;)Ljava/lang/Object;", "finishIncrementalRegistration", "continuePendingRequest", "removePendingRequests", "logout", "logoutCurrentApp", "userSwid", "getUserSwid", "userEmail", "getUserEmail", "getUserData", "()Ljava/lang/Object;", "isUserAuthenticated", "trustLevel", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "getTrustLevel", "()Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "isInformationRequired", "refreshGuestToken", "refreshToken", "loginWithRefreshTokenPepcomJwt", "Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse;", "getPublicToken", "guestAuthTokenStatus", "Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "getGuestAuthTokenStatus", "()Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "authZJwtToken", "getAuthZJwtToken", "accessToken", "getAccessToken", "guestData", "getGuestData", "getAccessTokenStatus", "disneyApplications", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;", "getDisneyApplications", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;", "removeApplicationFromAccount", "applicationId", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AuthenticationManager {
    @Deprecated(message = "Deprecated property.", replaceWith = @ReplaceWith(expression = "getJwtToken(Constants.JWT_ASYNC_MESSAGING)", imports = {}))
    static /* synthetic */ void getJwtToken$annotations() {
    }

    void continuePendingRequest();

    void finishIncrementalRegistration();

    @Nullable
    String getAccessToken();

    @Nullable
    AccessTokenStatus getAccessTokenStatus(@Nullable String accessToken) throws IOException;

    @Nullable
    String getAuthToken(@NotNull String authTokenType, @Nullable String requesterSwid, boolean requiresSecureScope) throws AuthenticatorException;

    @Nullable
    String getAuthZJwtToken();

    @Nullable
    DisneyApplications getDisneyApplications();

    @NotNull
    AccessTokenStatus getGuestAuthTokenStatus() throws IOException;

    @Nullable
    String getGuestData();

    @Nullable
    String getJwtToken();

    @Nullable
    String getJwtToken(@NotNull String jwtTokenName);

    @NotNull
    Map<String, String> getJwtTokens();

    @Nullable
    String getPublicToken(@NotNull String clientId) throws JSONException, IOException;

    @NotNull
    TrustLevel getTrustLevel();

    @Nullable
    <T> T getUserData();

    @Nullable
    String getUserEmail();

    @Nullable
    String getUserSwid();

    boolean hasSecurityExceptions();

    void invalidateAuthToken(@Nullable String authTokenType);

    /* JADX INFO: renamed from: invalidateTokens */
    void mo460invalidateTokens(@Nullable String clientId);

    boolean isInformationRequired();

    boolean isSSOAuthenticationRequired();

    boolean isSSOEnabled();

    boolean isUserAuthenticated();

    @Nullable
    LoginResponse loginWithRefreshTokenPepcomJwt() throws JSONException, IOException, AuthenticatorException;

    void logout();

    void logoutCurrentApp();

    @Nullable
    String peekAuthToken(@NotNull String clientId, @NotNull String authTokenType);

    @Nullable
    String refreshGuestToken(@NotNull String clientId, @NotNull String refreshToken) throws JSONException, IOException;

    @Deprecated(message = "Deprecated function.", replaceWith = @ReplaceWith(expression = "refreshJwtToken(Constants.JWT_ASYNC_MESSAGING))", imports = {}))
    @Nullable
    String refreshJwtToken() throws NetworkErrorException, AuthenticatorException;

    @Nullable
    String refreshJwtToken(@NotNull String jwtTokenName) throws NetworkErrorException, AuthenticatorException;

    @Nullable
    <T> T refreshUserData(@Nullable UserBaseProfile baseProfile) throws IOException, AuthenticatorException;

    void removeApplicationFromAccount(@NotNull String applicationId);

    void removePendingRequests();

    <T> void saveUserData(@Nullable String swid, @Nullable String email, @Nullable T data);

    void setJwtToken(@Nullable String jwtTokenName, @Nullable String jwtToken);

    @Nullable
    <T> T updateUserData(@Nullable T data);
}
