package com.disney.wdpro.httpclient.authentication;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OnAccountsUpdateListener;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.httpclient.authentication.model.LogoutReminderResponse;
import com.disney.wdpro.httpclient.authentication.model.RefreshTokenResponse;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.Queues;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.Queue;
import java.util.concurrent.Semaphore;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
public class AuthenticationManager {
    private static final String NOT_SHOW_REMINDER_CODE = "0304BO000";
    private AccountManager accountManager;
    private String accountType;
    private AuthenticationApiClient authenticationApiClient;
    private AuthenticatorListener listener;
    private boolean previousCallRequiredSecureScope;
    private boolean tokenFromH5 = false;
    private Object userData;
    private UserDataProvider<?> userDataProvider;
    private static final Object SIGNIN_LOCK = new Object();
    private static final Semaphore MUTEX_GUEST_TOKEN = new Semaphore(1, true);
    private static final Queue<Thread> GUEST_TOKEN_THREADS = Queues.newConcurrentLinkedQueue();

    @Inject
    public AuthenticationManager(Context context, AuthenticationApiClient authenticationApiClient, AuthenticatorListener authenticatorListener, UserDataProvider<?> userDataProvider) {
        Preconditions.checkNotNull(context);
        this.listener = (AuthenticatorListener) Preconditions.checkNotNull(authenticatorListener);
        this.authenticationApiClient = (AuthenticationApiClient) Preconditions.checkNotNull(authenticationApiClient);
        this.accountManager = AccountManager.get(context.getApplicationContext());
        this.accountType = context.getPackageName();
        this.userDataProvider = userDataProvider;
    }

    private String getGuestAuthToken(Account account, String str, boolean z) throws InterruptedException, OperationCanceledException, IOException, AuthenticatorException {
        String strBlockingGetAuthToken;
        Queue<Thread> queue = GUEST_TOKEN_THREADS;
        queue.offer(Thread.currentThread());
        boolean z2 = z && !this.previousCallRequiredSecureScope;
        Semaphore semaphore = MUTEX_GUEST_TOKEN;
        semaphore.acquire();
        this.previousCallRequiredSecureScope = z2;
        if (z2) {
            strBlockingGetAuthToken = null;
        } else {
            try {
                strBlockingGetAuthToken = this.accountManager.blockingGetAuthToken(account, "com.disney.wdpro.android.mdx.guest", true);
            } catch (Throwable th) {
                this.previousCallRequiredSecureScope = false;
                GUEST_TOKEN_THREADS.remove(Thread.currentThread());
                MUTEX_GUEST_TOKEN.release();
                throw th;
            }
        }
        if (TextUtils.isEmpty(strBlockingGetAuthToken)) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.httpclient.authentication.AuthenticationManager.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    AuthenticationManager.this.listener.showSignIn(AuthenticationManager.this.isUserVerifyNeed());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            Object obj = SIGNIN_LOCK;
            synchronized (obj) {
                obj.wait();
            }
            if (!TextUtils.equals(str, this.accountManager.getUserData(account, "com.disney.wdpro.android.mdx.guest.swid"))) {
                throw new AuthenticatorException("SWID mismatch");
            }
            strBlockingGetAuthToken = this.accountManager.peekAuthToken(account, "com.disney.wdpro.android.mdx.guest");
        }
        this.previousCallRequiredSecureScope = false;
        queue.remove(Thread.currentThread());
        semaphore.release();
        return strBlockingGetAuthToken;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T getServerUserData(String str, String str2) throws IOException {
        UserDataProvider<?> userDataProvider = this.userDataProvider;
        return (T) updateUserData(userDataProvider != null ? userDataProvider.provideUserData(str, str2) : null);
    }

    private void invalidateUserData() {
        this.userData = null;
        Account account = getAccount();
        this.accountManager.setUserData(account, "com.disney.wdpro.android.mdx.guest.swid", null);
        this.accountManager.setUserData(account, "com.disney.wdpro.android.mdx.guest.userdata", null);
        this.accountManager.setUserData(account, "com.disney.wdpro.android.mdx.guest.userdataclass", null);
        this.accountManager.setUserData(account, "com.disney.wdpro.android.mdx.guest.inforequired", null);
        this.accountManager.setUserData(account, "com.disney.wdpro.android.mdx.guest.verifyed", null);
    }

    private void setAuthToken(String str, String str2) throws JSONException {
        this.accountManager.setAuthToken(getAccount(), str, str2);
    }

    public void finishIncrementalRegistration() {
        this.accountManager.setUserData(getAccount(), "com.disney.wdpro.android.mdx.guest.inforequired", null);
    }

    public void finishVerifyNumber() {
        this.accountManager.setUserData(getAccount(), "com.disney.wdpro.android.mdx.guest.verifyed", Boolean.toString(false));
    }

    synchronized Account getAccount() {
        Account account;
        try {
            Account[] accountsByType = this.accountManager.getAccountsByType(this.accountType);
            int length = accountsByType.length;
            if (length == 0) {
                account = new Account("Disney Experience", this.accountType);
                this.accountManager.addAccountExplicitly(account, null, null);
                this.listener.onCreateAccount(account);
            } else {
                if (length != 1) {
                    throw new IllegalStateException("There cannot be more than one Account. Account must've not been property deleted");
                }
                account = accountsByType[0];
            }
        } catch (Throwable th) {
            throw th;
        }
        return account;
    }

    @Deprecated
    public String getAuthToken(String str, String str2) throws AuthenticatorException {
        return getAuthToken(str, str2, false);
    }

    public String getAuthToken(String str, String str2, boolean z) throws AuthenticatorException {
        this.tokenFromH5 = true;
        return getGuestToken(str, str2, z);
    }

    public String getAuthTokenFromNative(String str, String str2, boolean z) throws AuthenticatorException {
        this.tokenFromH5 = false;
        return getGuestToken(str, str2, z);
    }

    public AuthenticatorListener getAuthenticatorListener() {
        return this.listener;
    }

    public String getExternalValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.accountManager.getUserData(getAccount(), str);
    }

    public String getGuestToken(String str, String str2, boolean z) throws AuthenticatorException {
        try {
            if (!"com.disney.wdpro.android.mdx.guest".equals(str)) {
                return null;
            }
            Account account = getAccount();
            AuthenticatorListener authenticatorListener = this.listener;
            if (authenticatorListener == null) {
                return getGuestAuthToken(account, str2, z);
            }
            String guestToken = authenticatorListener.getGuestToken(false);
            if (TextUtils.isEmpty(guestToken)) {
                invalidateAuthToken("com.disney.wdpro.android.mdx.guest");
                Optional<String> optionalPeekAuthToken = peekAuthToken("com.disney.wdpro.android.mdx.guest.refresh");
                if (optionalPeekAuthToken.isPresent()) {
                    String strRefreshGuestToken = refreshGuestToken(optionalPeekAuthToken.get());
                    this.listener.saveGuestToken(strRefreshGuestToken);
                    return strRefreshGuestToken;
                }
                logout();
                showSignIn();
            }
            return guestToken;
        } catch (OperationCanceledException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        } catch (InterruptedException e3) {
            e3.printStackTrace();
            return null;
        } catch (JSONException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public <T> T getUserData() {
        if (this.userData == null) {
            Account account = getAccount();
            try {
                String userData = this.accountManager.getUserData(account, "com.disney.wdpro.android.mdx.guest.userdata");
                String userData2 = this.accountManager.getUserData(account, "com.disney.wdpro.android.mdx.guest.userdataclass");
                if (!TextUtils.isEmpty(userData) && !TextUtils.isEmpty(userData2)) {
                    this.userData = new Gson().fromJson(userData, (Class) Class.forName(userData2));
                }
            } catch (JsonSyntaxException | ClassNotFoundException unused) {
            }
        }
        return (T) this.userData;
    }

    public String getUserSwid() {
        return this.accountManager.getUserData(getAccount(), "com.disney.wdpro.android.mdx.guest.swid");
    }

    public void handleTokenStatus() throws JSONException, IOException {
        if ("0".equals(this.authenticationApiClient.getTokenStatus(this.listener.getGuestToken(true)).getCode())) {
            return;
        }
        queryLogoutReminderStatus();
    }

    public boolean invalidateAuthToken(String str) {
        Optional<String> optionalPeekAuthToken = peekAuthToken(str);
        if (!optionalPeekAuthToken.isPresent()) {
            return false;
        }
        this.accountManager.invalidateAuthToken(this.accountType, optionalPeekAuthToken.get());
        return true;
    }

    void invalidateTokens() {
        this.accountManager.invalidateAuthToken("Disney Experience", this.accountType);
        invalidateAuthToken("com.disney.wdpro.android.mdx.guest");
        invalidateAuthToken("com.disney.wdpro.android.mdx.guest.refresh");
    }

    public boolean isGuestTokenValidated() {
        return peekAuthToken("com.disney.wdpro.android.mdx.guest").isPresent();
    }

    public boolean isUserAuthenticated() {
        return (!this.listener.isAcceptPrivacyPolicy() || getUserSwid() == null || isUserVerifyNeed()) ? false : true;
    }

    public boolean isUserVerifyNeed() {
        String userData = this.accountManager.getUserData(getAccount(), "com.disney.wdpro.android.mdx.guest.verifyed");
        if (userData == null) {
            return false;
        }
        return Boolean.parseBoolean(userData);
    }

    public void logout() {
        invalidateUserData();
        invalidateTokens();
        removePendingRequests();
        this.listener.onLogout();
    }

    public Optional<String> peekAuthToken(String str) {
        String strPeekAuthToken = this.accountManager.peekAuthToken(getAccount(), str);
        return TextUtils.isEmpty(strPeekAuthToken) ? Optional.absent() : Optional.of(strPeekAuthToken);
    }

    public void postInitAccountManager() {
        this.accountManager.addOnAccountsUpdatedListener(new OnAccountsUpdateListener() { // from class: com.disney.wdpro.httpclient.authentication.AuthenticationManager.1
            @Override // android.accounts.OnAccountsUpdateListener
            public void onAccountsUpdated(Account[] accountArr) {
                boolean zEquals = false;
                for (int i = 0; i < accountArr.length && !zEquals; i++) {
                    zEquals = AuthenticationManager.this.accountType.equals(accountArr[i].type);
                }
                if (zEquals) {
                    return;
                }
                AuthenticationManager.this.userData = null;
            }
        }, null, true);
        if (this.accountManager.getUserData(getAccount(), "com.disney.wdpro.android.mdx.guest.inforequired") != null || isUserVerifyNeed()) {
            logout();
        }
    }

    public boolean queryLogoutReminderStatus() {
        try {
            LogoutReminderResponse logoutReminderStatus = this.authenticationApiClient.getLogoutReminderStatus("SHDR_APP_Android", "API_GW", this.listener.getGuestToken(true));
            if (logoutReminderStatus.getCode().equals(NOT_SHOW_REMINDER_CODE)) {
                return true;
            }
            if (logoutReminderStatus.getData() == null || !logoutReminderStatus.getData().isWaitingToReminder()) {
                return false;
            }
            this.listener.showLogoutReminder(logoutReminderStatus.getData().getPopupMessageContent());
            return true;
        } catch (Exception e) {
            this.listener.showLogoutReminder(null);
            e.printStackTrace();
            return false;
        }
    }

    public String refreshGuestToken(String str) throws JSONException, IOException {
        RefreshTokenResponse refreshTokenResponseRefreshToken = this.authenticationApiClient.refreshToken(this.listener.getClientId(), str);
        if (refreshTokenResponseRefreshToken.getData() != null) {
            String accessToken = refreshTokenResponseRefreshToken.getData().getAccessToken();
            setAuthToken("com.disney.wdpro.android.mdx.guest", accessToken);
            setAuthToken("com.disney.wdpro.android.mdx.guest.refresh", refreshTokenResponseRefreshToken.getData().getRefreshToken());
            return accessToken;
        }
        if (!queryLogoutReminderStatus() && !this.tokenFromH5 && !this.listener.isReminderShow()) {
            this.listener.showSignIn(true);
        }
        logout();
        return null;
    }

    public <T> T refreshUserData() throws IOException, AuthenticatorException {
        String userSwid = getUserSwid();
        if (userSwid == null) {
            throw new AuthenticatorException();
        }
        try {
            return (T) getServerUserData(userSwid, getAuthToken("com.disney.wdpro.android.mdx.guest", userSwid, false));
        } catch (InterruptedThreadException unused) {
            throw new AuthenticatorException();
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

    public void setExternalValue(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.accountManager.setUserData(getAccount(), str, str2);
    }

    public void setVerifyNeeded(boolean z) {
        this.accountManager.setUserData(getAccount(), "com.disney.wdpro.android.mdx.guest.verifyed", Boolean.toString(z));
    }

    public void showSignIn() {
        this.listener.showSignIn(true);
    }

    public void storeCredentials(LoginResponse loginResponse) throws JSONException, IOException {
        if (loginResponse.isAuthenticated()) {
            String accessToken = loginResponse.getAccessToken();
            String refreshToken = loginResponse.getRefreshToken();
            String swid = loginResponse.getSwid();
            Account account = getAccount();
            this.accountManager.setAuthToken(account, "com.disney.wdpro.android.mdx.guest", accessToken);
            if (!loginResponse.isUserInfoSaved()) {
                try {
                    getServerUserData(swid, accessToken);
                } catch (Exception unused) {
                    invalidateTokens();
                }
            }
            this.accountManager.setPassword(account, accessToken);
            this.accountManager.setAuthToken(account, "com.disney.wdpro.android.mdx.guest", accessToken);
            this.accountManager.setAuthToken(account, "com.disney.wdpro.android.mdx.guest.refresh", refreshToken);
            this.accountManager.setUserData(account, "com.disney.wdpro.android.mdx.guest.swid", swid);
            if (loginResponse.areMandatoryFieldsMissing()) {
                this.accountManager.setUserData(account, "com.disney.wdpro.android.mdx.guest.inforequired", Boolean.toString(true));
            }
            setVerifyNeeded(loginResponse.isVerifyNeeded());
            Object obj = SIGNIN_LOCK;
            synchronized (obj) {
                obj.notify();
            }
        }
    }

    public <T> T updateUserData(T t) {
        if (t != null) {
            Account account = getAccount();
            this.accountManager.setUserData(account, "com.disney.wdpro.android.mdx.guest.userdata", new Gson().toJson(t));
            this.accountManager.setUserData(account, "com.disney.wdpro.android.mdx.guest.userdataclass", t.getClass().getName());
            this.userData = t;
        }
        return t;
    }
}
