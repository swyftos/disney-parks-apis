package com.disney.wdpro.httpclient.authentication;

import android.accounts.AuthenticatorException;
import android.accounts.NetworkErrorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.disney.id.android.Token;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.AuthenticationAnalyticsHelper;
import com.disney.wdpro.httpclient.Constants;
import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplication;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplications;
import com.disney.wdpro.httpclient.authentication.model.DisneyToken;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.httpclient.authentication.model.UserBaseProfile;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.Queues;
import java.io.IOException;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.Semaphore;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AuthenticationManager {
    private static final String PEPCOM_JWT = "default";
    private final String appId;
    private AuthenticationAnalyticsHelper authenticationAnalyticsHelper;
    private final AuthenticationApiClient authenticationApiClient;
    private final AuthenticationDataProvider authenticationDataProvider;
    private final AuthenticatorListener authenticatorListener;
    private final String clientId;
    private final DisneyAccountManager disneyAccountManager;
    private boolean previousCallRequiredSecureScope;
    private final UserDataProvider<?> userDataProvider;
    private static final Object SIGNIN_LOCK = new Object();
    private static final Semaphore MUTEX_GUEST_TOKEN = new Semaphore(1, true);
    private static final Queue<Thread> GUEST_TOKEN_THREADS = Queues.newConcurrentLinkedQueue();

    public boolean hasSecurityExceptions() {
        return false;
    }

    public AuthenticationManager(Context context, DisneyAccountManager disneyAccountManager, AuthEnvironment authEnvironment, AuthenticationApiClient authenticationApiClient, AuthenticatorListener authenticatorListener, AuthenticationDataProvider authenticationDataProvider, UserDataProvider<?> userDataProvider, AuthenticationAnalyticsHelper authenticationAnalyticsHelper) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(authEnvironment);
        this.disneyAccountManager = (DisneyAccountManager) Preconditions.checkNotNull(disneyAccountManager);
        this.clientId = authEnvironment.getAuthzClientId();
        String packageName = context.getPackageName();
        this.appId = packageName;
        this.authenticatorListener = (AuthenticatorListener) Preconditions.checkNotNull(authenticatorListener);
        this.authenticationApiClient = (AuthenticationApiClient) Preconditions.checkNotNull(authenticationApiClient);
        this.authenticationDataProvider = (AuthenticationDataProvider) Preconditions.checkNotNull(authenticationDataProvider);
        this.userDataProvider = userDataProvider;
        this.authenticationAnalyticsHelper = authenticationAnalyticsHelper;
        if (disneyAccountManager.isInformationRequired(packageName)) {
            logoutCurrentApp();
        }
    }

    public boolean isSSOEnabled() {
        return this.authenticationDataProvider.isSSOEnabled();
    }

    public boolean isSSOAuthenticationRequired() {
        if (hasSecurityExceptions() || !isSSOEnabled() || getUserSwid() == null || this.disneyAccountManager.verifyApplicationData(this.appId)) {
            return false;
        }
        return !TextUtils.isEmpty(this.authenticationDataProvider.provideRefreshToken());
    }

    public String getAuthToken(String str, String str2, boolean z) throws AuthenticatorException {
        if (hasSecurityExceptions()) {
            return null;
        }
        try {
            Optional<String> optionalPeekAuthToken = peekAuthToken(this.clientId, str);
            if (!z && optionalPeekAuthToken.isPresent()) {
                return (String) optionalPeekAuthToken.get();
            }
            int iHashCode = str.hashCode();
            if (iHashCode != -2019520052) {
                if (iHashCode != 1378905531) {
                    if (iHashCode == 2076953845 && str.equals(Constants.PUBLIC_AUTH_TOKEN_TYPE)) {
                        String authToken = this.disneyAccountManager.getAuthToken(this.clientId, str);
                        return authToken == null ? getPublicToken(this.clientId) : authToken;
                    }
                } else if (str.equals(Constants.JWT_TOKEN_TYPE)) {
                    getGuestAuthToken(str2, z);
                    return getJwtToken(Constants.JWT_ASYNC_MESSAGING);
                }
            } else if (str.equals(Constants.GUEST_AUTH_TOKEN_TYPE)) {
                return getGuestAuthToken(str2, z);
            }
            return this.authenticationDataProvider.provideAccessToken();
        } catch (OperationCanceledException e) {
            throw new AuthenticatorException("Auth Failure", e);
        } catch (IOException e2) {
            throw new AuthenticatorException("Auth Failure", e2);
        } catch (InterruptedException e3) {
            DLog.d("Interrupted trying to get the authToken type %s", str);
            throw new InterruptedThreadException("Interrupted while getting the auth token. User must've canceled the SignIn", e3);
        } catch (JSONException e4) {
            throw new AuthenticatorException("Auth Failure", e4);
        }
    }

    private String getGuestAuthToken(String str, boolean z) throws InterruptedException, OperationCanceledException, IOException, AuthenticatorException {
        String strProvideAccessToken;
        Queue<Thread> queue = GUEST_TOKEN_THREADS;
        queue.offer(Thread.currentThread());
        boolean z2 = z && !this.previousCallRequiredSecureScope;
        Semaphore semaphore = MUTEX_GUEST_TOKEN;
        semaphore.acquire();
        this.previousCallRequiredSecureScope = z2;
        if (z2) {
            strProvideAccessToken = null;
        } else {
            try {
                strProvideAccessToken = this.authenticationDataProvider.provideAccessToken();
            } catch (Throwable th) {
                this.previousCallRequiredSecureScope = false;
                GUEST_TOKEN_THREADS.remove(Thread.currentThread());
                MUTEX_GUEST_TOKEN.release();
                throw th;
            }
        }
        if (TextUtils.isEmpty(strProvideAccessToken)) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.httpclient.authentication.AuthenticationManager.1
                @Override // java.lang.Runnable
                public void run() {
                    AuthenticationManager.this.authenticatorListener.showSignIn();
                }
            });
            Object obj = SIGNIN_LOCK;
            synchronized (obj) {
                obj.wait();
            }
            checkSwid(str, getUserSwid());
            strProvideAccessToken = this.authenticationDataProvider.provideAccessToken();
        }
        this.previousCallRequiredSecureScope = false;
        queue.remove(Thread.currentThread());
        semaphore.release();
        return strProvideAccessToken;
    }

    @Deprecated
    public String getJwtToken() {
        DLog.w("Deprecated function: use getJwtToken(String name) instead.", new Object[0]);
        return getJwtToken(Constants.JWT_ASYNC_MESSAGING);
    }

    @Deprecated
    public String getJwtToken(String str) {
        return this.disneyAccountManager.getJwtToken(str);
    }

    @Deprecated
    public HashMap<String, String> getJwtTokens() {
        if (hasSecurityExceptions()) {
            return new HashMap<>();
        }
        HashMap<String, String> jwtTokens = this.disneyAccountManager.getJwtTokens();
        return jwtTokens == null ? new HashMap<>() : jwtTokens;
    }

    public void setJwtToken(String str, String str2) {
        this.disneyAccountManager.setJwtToken(str, str2);
    }

    @Deprecated
    public String refreshJwtToken() throws NetworkErrorException, AuthenticatorException {
        return refreshJwtToken(Constants.JWT_ASYNC_MESSAGING);
    }

    @Deprecated
    public String refreshJwtToken(String str) throws NetworkErrorException, AuthenticatorException {
        Preconditions.checkNotNull(str);
        String userSwid = getUserSwid();
        String strProvideAccessToken = this.authenticationDataProvider.provideAccessToken();
        if (userSwid == null || strProvideAccessToken == null) {
            DLog.e("Error while refreshing JWT token: %s", str);
            throw new AuthenticatorException("refreshJwtToken() requires a logged in user");
        }
        try {
            String strRefreshJwtToken = this.userDataProvider.refreshJwtToken(userSwid, strProvideAccessToken, str);
            this.disneyAccountManager.setJwtToken(str, strRefreshJwtToken);
            return strRefreshJwtToken;
        } catch (IOException e) {
            DLog.e(e, "Error while refreshing JWT token: %s", str);
            throw new NetworkErrorException(e);
        }
    }

    Optional<String> peekAuthToken(String str, String str2) {
        str2.hashCode();
        switch (str2) {
            case "com.disney.android.guest":
                return Optional.fromNullable(this.authenticationDataProvider.provideAccessToken());
            case "com.disney.android.guest.refresh":
                return Optional.fromNullable(this.authenticationDataProvider.provideRefreshToken());
            case "com.disney.android.public":
                return this.disneyAccountManager.peekAuthToken(str, str2);
            default:
                return this.disneyAccountManager.peekAuthToken(str, str2);
        }
    }

    public void invalidateAuthToken(String str) {
        this.disneyAccountManager.invalidateAuthTokenType(this.clientId, str);
    }

    void invalidateTokens(String str) {
        throw new UnsupportedOperationException("invalidateTokens not implemented");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public <T> T refreshUserData(UserBaseProfile userBaseProfile) throws IOException, AuthenticatorException {
        String userSwid = getUserSwid();
        if (userSwid != null) {
            checkSwid(userSwid, userBaseProfile.getSwid());
            try {
                return (T) updateUserData(getServerUserData(userBaseProfile, this.authenticationDataProvider.provideAccessToken()));
            } catch (InterruptedThreadException unused) {
                throw new AuthenticatorException();
            }
        }
        throw new AuthenticatorException();
    }

    private void checkSwid(String str, String str2) throws AuthenticatorException {
        if (!TextUtils.equals(str, str2)) {
            throw new AuthenticatorException("SWID mismatch");
        }
    }

    public <T> void saveUserData(String str, String str2, T t) {
        this.disneyAccountManager.saveUserData(str, str2, t);
    }

    public <T> T updateUserData(T t) {
        return (T) this.disneyAccountManager.saveUserData(t);
    }

    private <T> T getServerUserData(UserBaseProfile userBaseProfile, String str) throws IOException {
        UserDataProvider<?> userDataProvider = this.userDataProvider;
        if (userDataProvider != null) {
            return (T) userDataProvider.provideUserData(userBaseProfile, str);
        }
        return null;
    }

    public void finishIncrementalRegistration() {
        this.disneyAccountManager.invalidateInformationRequired(this.appId, this.clientId);
    }

    public void continuePendingRequest() {
        Object obj = SIGNIN_LOCK;
        synchronized (obj) {
            obj.notify();
        }
    }

    public void removePendingRequests() {
        while (true) {
            Queue<Thread> queue = GUEST_TOKEN_THREADS;
            if (queue.isEmpty()) {
                return;
            } else {
                queue.poll().interrupt();
            }
        }
    }

    public void logout() {
        this.disneyAccountManager.deleteAccount();
        removePendingRequests();
        this.authenticationAnalyticsHelper.recordAuthManagerEvent(AuthenticationAnalyticsHelper.EVENT_USER_SIGN_OUT, null, false);
    }

    public void logoutCurrentApp() {
        this.disneyAccountManager.deleteCurrentApp(this.appId, this.clientId);
        removePendingRequests();
    }

    private DisneyUser getDisneyUser() {
        DisneyUser userData = this.disneyAccountManager.getUserData();
        if (userData == null || userData.isCurrentVersion()) {
            return userData;
        }
        logout();
        return this.disneyAccountManager.getUserData();
    }

    public String getUserSwid() {
        return this.authenticationDataProvider.provideUserSwid();
    }

    @Deprecated
    public String getUserEmail() {
        DisneyUser userData = this.disneyAccountManager.getUserData();
        if (userData == null) {
            return null;
        }
        return userData.getEmail();
    }

    @Deprecated
    public <T> T getUserData() {
        DisneyUser disneyUser = getDisneyUser();
        if (disneyUser == null) {
            return null;
        }
        return (T) disneyUser.getData();
    }

    public boolean isUserAuthenticated() {
        DisneyUser userData = this.disneyAccountManager.getUserData();
        return (!this.authenticationDataProvider.isUserLoggedIn() || userData == null || userData.getData() == null) ? false : true;
    }

    public boolean isInformationRequired() {
        return this.disneyAccountManager.isInformationRequired(this.appId);
    }

    String refreshGuestToken(String str, String str2) throws IOException {
        new DisneyToken(Constants.JWT_TOKEN_TYPE, null, null);
        return null;
    }

    public LoginResponse loginWithRefreshTokenPepcomJwt() throws JSONException, IOException, AuthenticatorException {
        return loginWithRefreshToken(this.clientId, "default");
    }

    LoginResponse loginWithRefreshToken(String str, String str2) throws JSONException, IOException, AuthenticatorException {
        LoginResponse loginResponseLoginWithRefreshToken;
        DLog.d("Login with Refresh Token", new Object[0]);
        Optional<String> optionalPeekAuthToken = peekAuthToken(str, Constants.GUEST_AUTH_REFRESH_TOKEN_TYPE);
        if (!optionalPeekAuthToken.isPresent()) {
            return null;
        }
        try {
            loginResponseLoginWithRefreshToken = this.authenticationApiClient.loginWithRefreshToken(this, str, (String) optionalPeekAuthToken.get(), str2);
        } catch (UnSuccessStatusException e) {
            loginResponseLoginWithRefreshToken = (LoginResponse) e.getServiceError();
        }
        this.authenticationAnalyticsHelper.recordAuthManagerEvent(AuthenticationAnalyticsHelper.EVENT_SERVICE_REQUEST, loginResponseLoginWithRefreshToken, true);
        return loginResponseLoginWithRefreshToken;
    }

    String getPublicToken(String str) throws JSONException, IOException {
        JSONObject jSONObjectPublicAuthentication = this.authenticationApiClient.publicAuthentication(str);
        String string = jSONObjectPublicAuthentication.getString(Token.ACCESS_TOKEN);
        this.disneyAccountManager.saveAuthTokens(str, new DisneyToken(Constants.PUBLIC_AUTH_TOKEN_TYPE, string, jSONObjectPublicAuthentication.getString("expires_in")));
        return string;
    }

    public AccessTokenStatus getGuestAuthTokenStatus() throws IOException {
        String strProvideAccessToken = this.authenticationDataProvider.provideAccessToken();
        if (!TextUtils.isEmpty(strProvideAccessToken)) {
            return getAccessTokenStatus(strProvideAccessToken);
        }
        return new AccessTokenStatus(null, AccessTokenStatus.MISSING_TOKEN_ERROR);
    }

    public String getAuthZJwtToken() {
        return this.authenticationDataProvider.provideAuthZJwtToken();
    }

    public AccessTokenStatus getAccessTokenStatus(String str) throws IOException {
        return this.authenticationDataProvider.provideAccessTokenStatus(str);
    }

    public DisneyApplications getDisneyApplications() {
        return this.disneyAccountManager.getApplications();
    }

    public void removeApplicationFromAccount(String str) {
        DisneyApplications disneyApplications = getDisneyApplications();
        if (disneyApplications != null) {
            Optional<DisneyApplication> application = disneyApplications.getApplication(str);
            if (application.isPresent()) {
                DisneyApplication disneyApplication = (DisneyApplication) application.get();
                this.disneyAccountManager.deleteCurrentApp(disneyApplication.getId(), disneyApplication.getClientId());
            }
        }
    }
}
