package com.disney.wdpro.httpclient.authentication;

import android.accounts.AuthenticatorException;
import android.accounts.NetworkErrorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.AuthenticationAnalyticsHelper;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class OAuthAuthenticationManager implements AuthenticationManager {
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

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public boolean hasSecurityExceptions() {
        return false;
    }

    public OAuthAuthenticationManager(Context context, DisneyAccountManager disneyAccountManager, AuthEnvironment authEnvironment, AuthenticationApiClient authenticationApiClient, AuthenticatorListener authenticatorListener, AuthenticationDataProvider authenticationDataProvider, UserDataProvider<?> userDataProvider, AuthenticationAnalyticsHelper authenticationAnalyticsHelper) {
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

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public boolean isSSOEnabled() {
        return this.authenticationDataProvider.isSSOEnabled();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public boolean isSSOAuthenticationRequired() {
        if (hasSecurityExceptions() || !isSSOEnabled() || getUserSwid() == null || this.disneyAccountManager.verifyApplicationData(this.appId)) {
            return false;
        }
        return !TextUtils.isEmpty(this.authenticationDataProvider.provideRefreshToken());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public String getAuthToken(String str, String str2, boolean z) throws AuthenticatorException {
        byte b;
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
                    if (iHashCode == 2076953845 && str.equals("com.disney.android.public")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                } else if (str.equals("com.disney.android.jwt")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (str.equals("com.disney.android.guest")) {
                b = 0;
            } else {
                b = -1;
            }
            if (b == 0) {
                return getGuestAuthToken(str2, z);
            }
            if (b == 1) {
                getGuestAuthToken(str2, z);
                return getJwtToken("async-messaging");
            }
            if (b == 2) {
                String authToken = this.disneyAccountManager.getAuthToken(this.clientId, str);
                return authToken == null ? getPublicToken(this.clientId) : authToken;
            }
            return this.authenticationDataProvider.provideAccessToken();
        } catch (OperationCanceledException | IOException | JSONException e) {
            throw new AuthenticatorException("Auth Failure", e);
        } catch (InterruptedException e2) {
            DLog.d("Interrupted trying to get the authToken type %s", new Object[]{str});
            throw new InterruptedThreadException("Interrupted while getting the auth token. User must've canceled the SignIn", e2);
        }
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public String getJwtToken() {
        DLog.w("Deprecated function: use getJwtToken(String name) instead.", new Object[0]);
        return getJwtToken("async-messaging");
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public String getJwtToken(String str) {
        return this.disneyAccountManager.getJwtToken(str);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public HashMap<String, String> getJwtTokens() {
        if (hasSecurityExceptions()) {
            return new HashMap<>();
        }
        HashMap<String, String> jwtTokens = this.disneyAccountManager.getJwtTokens();
        return jwtTokens == null ? new HashMap<>() : jwtTokens;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void setJwtToken(String str, String str2) {
        this.disneyAccountManager.setJwtToken(str, str2);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public String refreshJwtToken() throws NetworkErrorException, AuthenticatorException {
        return refreshJwtToken("async-messaging");
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public String refreshJwtToken(String str) throws NetworkErrorException, AuthenticatorException {
        Preconditions.checkNotNull(str);
        String userSwid = getUserSwid();
        String strProvideAccessToken = this.authenticationDataProvider.provideAccessToken();
        if (userSwid == null || strProvideAccessToken == null) {
            DLog.w("Error while refreshing JWT token: %s", new Object[]{str});
            throw new AuthenticatorException("refreshJwtToken() requires a logged in user");
        }
        try {
            String strRefreshJwtToken = this.userDataProvider.refreshJwtToken(userSwid, strProvideAccessToken, str);
            this.disneyAccountManager.setJwtToken(str, strRefreshJwtToken);
            return strRefreshJwtToken;
        } catch (IOException e) {
            DLog.w(e, "Error while refreshing JWT token: %s", new Object[]{str});
            throw new NetworkErrorException(e);
        }
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public Optional<String> peekAuthToken(String str, String str2) {
        str2.getClass();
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

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void invalidateAuthToken(String str) {
        this.disneyAccountManager.invalidateAuthTokenType(this.clientId, str);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void invalidateTokens(String str) {
        throw new UnsupportedOperationException("invalidateTokens not implemented");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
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

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public <T> void saveUserData(String str, String str2, T t) {
        this.disneyAccountManager.saveUserData(str, str2, t);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public <T> T updateUserData(T t) {
        return (T) this.disneyAccountManager.saveUserData(t);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void finishIncrementalRegistration() {
        this.disneyAccountManager.invalidateInformationRequired(this.appId, this.clientId);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void continuePendingRequest() {
        Object obj = SIGNIN_LOCK;
        synchronized (obj) {
            obj.notify();
        }
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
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

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void logout() {
        this.disneyAccountManager.deleteAccount();
        removePendingRequests();
        this.authenticationAnalyticsHelper.recordAuthManagerEvent("User Sign Out", null, false);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void logoutCurrentApp() {
        this.disneyAccountManager.deleteCurrentApp(this.appId, this.clientId);
        removePendingRequests();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public String getUserSwid() {
        return this.authenticationDataProvider.provideUserSwid();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public String getUserEmail() {
        DisneyUser userData = this.disneyAccountManager.getUserData();
        if (userData == null) {
            return null;
        }
        return userData.getEmail();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public <T> T getUserData() {
        DisneyUser disneyUser = getDisneyUser();
        if (disneyUser == null) {
            return null;
        }
        return (T) disneyUser.getData();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public boolean isUserAuthenticated() {
        DisneyUser userData = this.disneyAccountManager.getUserData();
        return (!this.authenticationDataProvider.isUserLoggedIn() || userData == null || userData.getData() == null) ? false : true;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public boolean isInformationRequired() {
        return this.disneyAccountManager.isInformationRequired(this.appId);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public String refreshGuestToken(String str, String str2) throws JSONException, IOException {
        new DisneyToken("com.disney.android.jwt", null, null);
        return null;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public LoginResponse loginWithRefreshTokenPepcomJwt() throws JSONException, IOException, AuthenticatorException {
        return loginWithRefreshToken(this.clientId, PEPCOM_JWT);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public String getPublicToken(String str) throws JSONException, IOException {
        JSONObject jSONObjectPublicAuthentication = this.authenticationApiClient.publicAuthentication(str);
        String string = jSONObjectPublicAuthentication.getString("access_token");
        this.disneyAccountManager.saveAuthTokens(str, new DisneyToken("com.disney.android.public", string, jSONObjectPublicAuthentication.getString("expires_in")));
        return string;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public AccessTokenStatus getGuestAuthTokenStatus() throws IOException {
        String strProvideAccessToken = this.authenticationDataProvider.provideAccessToken();
        if (!TextUtils.isEmpty(strProvideAccessToken)) {
            return getAccessTokenStatus(strProvideAccessToken);
        }
        return new AccessTokenStatus(null, AccessTokenStatus.MISSING_TOKEN_ERROR);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public String getAuthZJwtToken() {
        return this.authenticationDataProvider.provideAuthZJwtToken();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public AccessTokenStatus getAccessTokenStatus(String str) throws IOException {
        return this.authenticationDataProvider.provideAccessTokenStatus(str);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public DisneyApplications getDisneyApplications() {
        return this.disneyAccountManager.getApplications();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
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
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.httpclient.authentication.OAuthAuthenticationManager.1
                @Override // java.lang.Runnable
                public void run() {
                    OAuthAuthenticationManager.this.authenticatorListener.showSignIn();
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

    private void checkSwid(String str, String str2) throws AuthenticatorException {
        if (!TextUtils.equals(str, str2)) {
            throw new AuthenticatorException("SWID mismatch");
        }
    }

    private <T> T getServerUserData(UserBaseProfile userBaseProfile, String str) throws IOException {
        UserDataProvider<?> userDataProvider = this.userDataProvider;
        if (userDataProvider != null) {
            return (T) userDataProvider.provideUserData(userBaseProfile, str);
        }
        return null;
    }

    private DisneyUser getDisneyUser() {
        DisneyUser userData = this.disneyAccountManager.getUserData();
        if (userData == null || userData.isCurrentVersion()) {
            return userData;
        }
        logout();
        return this.disneyAccountManager.getUserData();
    }

    LoginResponse loginWithRefreshToken(String str, String str2) throws JSONException, IOException, AuthenticatorException {
        LoginResponse loginResponseLoginWithRefreshToken;
        DLog.d("Login with Refresh Token", new Object[0]);
        Optional<String> optionalPeekAuthToken = peekAuthToken(str, "com.disney.android.guest.refresh");
        if (!optionalPeekAuthToken.isPresent()) {
            return null;
        }
        try {
            loginResponseLoginWithRefreshToken = this.authenticationApiClient.loginWithRefreshToken(this, str, (String) optionalPeekAuthToken.get(), str2);
        } catch (UnSuccessStatusException e) {
            loginResponseLoginWithRefreshToken = (LoginResponse) e.getServiceError();
        }
        this.authenticationAnalyticsHelper.recordAuthManagerEvent("Service Request", loginResponseLoginWithRefreshToken, true);
        return loginResponseLoginWithRefreshToken;
    }
}
