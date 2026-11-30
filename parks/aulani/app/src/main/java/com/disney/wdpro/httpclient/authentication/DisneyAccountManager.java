package com.disney.wdpro.httpclient.authentication;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.httpclient.AuthenticationAnalyticsHelper;
import com.disney.wdpro.httpclient.Constants;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplication;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplications;
import com.disney.wdpro.httpclient.authentication.model.DisneyToken;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.util.HashMap;
import javax.annotation.Nullable;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Singleton
public class DisneyAccountManager {
    public static final String KEY_CLIENT_ID = "KEY_CLIENT_ID";
    private AuthenticatorListener authListener;
    private AuthenticationAnalyticsHelper authenticationAnalyticsHelper;
    private UserDataStorage userDataStorage;

    boolean isSSOEnabled() {
        return false;
    }

    @Inject
    public DisneyAccountManager(Context context, AuthConfig authConfig, AuthenticatorListener authenticatorListener, AuthenticationAnalyticsHelper authenticationAnalyticsHelper, UserDataStorage userDataStorage) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(authConfig);
        this.authListener = (AuthenticatorListener) Preconditions.checkNotNull(authenticatorListener);
        this.userDataStorage = userDataStorage;
        this.authenticationAnalyticsHelper = authenticationAnalyticsHelper;
    }

    private void createEmptyAccount() {
        this.userDataStorage.storeUserData(new DisneyUser.Builder().build());
        this.authListener.onNewUserData();
    }

    private void createUserDataIfAbsent() {
        if (this.userDataStorage.getUserData() == null) {
            createEmptyAccount();
        }
    }

    void saveAccount(DisneyUser disneyUser, DisneyApplication disneyApplication, DisneyToken disneyToken) {
        saveUserData(disneyUser);
        saveApplicationData(disneyApplication);
    }

    private void saveAuthToken(String str, DisneyToken disneyToken) {
        if (!TextUtils.isEmpty(disneyToken.getTTL())) {
            try {
                this.userDataStorage.storePublicToken(str, new PublicToken(disneyToken.getValue(), (Long.parseLong(disneyToken.getTTL()) * 1000) + System.currentTimeMillis()));
            } catch (NumberFormatException unused) {
                this.userDataStorage.storePublicToken(str, new PublicToken(disneyToken.getValue(), -1L));
            }
        }
        this.authenticationAnalyticsHelper.recordTokenEvent(AuthenticationAnalyticsHelper.EVENT_TOKEN_UPDATE, str, disneyToken.getType(), null, disneyToken.getValue() != null, false);
    }

    void saveAuthTokens(String str, DisneyToken... disneyTokenArr) {
        for (DisneyToken disneyToken : disneyTokenArr) {
            saveAuthToken(str, disneyToken);
        }
    }

    private synchronized void saveUserData(DisneyUser disneyUser) {
        this.userDataStorage.storeUserData(disneyUser);
        this.authenticationAnalyticsHelper.recordSaveAccountDataEvent(null, Constants.USER, false);
    }

    <T> void saveUserData(String str, String str2, T t) {
        saveUserData(new DisneyUser.Builder().swid(str).email(str2).data(t).build());
        this.authListener.onNewUserData();
    }

    <T> T saveUserData(T t) {
        DisneyUser userData = getUserData();
        if (t != null && userData != null) {
            userData.setData(t);
            saveUserData(userData);
        }
        return t;
    }

    synchronized void saveApplicationData(DisneyApplication disneyApplication) {
        DisneyApplications applications = getApplications();
        if (applications == null) {
            applications = new DisneyApplications();
        }
        applications.updateApplication(disneyApplication);
        saveApplications(applications);
    }

    private void saveApplications(DisneyApplications disneyApplications) {
        Gson gson = new Gson();
        String json = !(gson instanceof Gson) ? gson.toJson(disneyApplications) : GsonInstrumentation.toJson(gson, disneyApplications);
        this.userDataStorage.storeApplicationData(Constants.APPLICATIONS_DATA, disneyApplications);
        this.authenticationAnalyticsHelper.recordSaveAccountDataEvent(json, null, false);
    }

    String getAuthToken(String str, String str2) {
        PublicToken publicToken = this.userDataStorage.getPublicToken(str);
        this.authenticationAnalyticsHelper.recordTokenEvent(AuthenticationAnalyticsHelper.EVENT_RETRIEVE_TOKENS, str, str2, publicToken == null ? null : Long.toString(publicToken.getExpired()), publicToken != null, false);
        if (publicToken != null && publicToken.getExpired() < System.currentTimeMillis()) {
            this.userDataStorage.deletePublicToken(str);
            return null;
        }
        if (publicToken == null) {
            return null;
        }
        return publicToken.getValue();
    }

    Optional<String> peekAuthToken(String str, String str2) {
        String authToken = getAuthToken(str, str2);
        return TextUtils.isEmpty(authToken) ? Optional.absent() : Optional.of(authToken);
    }

    public DisneyUser getUserData() {
        return this.userDataStorage.getUserData();
    }

    DisneyApplications getApplications() {
        return this.userDataStorage.getApplicationData(Constants.APPLICATIONS_DATA);
    }

    boolean verifyApplicationData(String str) {
        DisneyApplications applications = getApplications();
        return applications != null && applications.containsApplication(str);
    }

    synchronized void deleteAccount() {
        this.userDataStorage.deleteApplicationData(Constants.APPLICATIONS_DATA);
        this.userDataStorage.deleteUserData();
    }

    synchronized void deleteCurrentApp(String str, String str2) {
        deleteAccount();
    }

    void invalidateAuthTokenType(String str, String str2) {
        this.userDataStorage.deletePublicToken(str);
    }

    void invalidateInformationRequired(String str, String str2) {
        saveApplicationData(new DisneyApplication(str, str2, false));
    }

    boolean isInformationRequired(String str) {
        DisneyApplications applications = getApplications();
        if (applications != null) {
            Optional<DisneyApplication> application = applications.getApplication(str);
            if (application.isPresent() && ((DisneyApplication) application.get()).isInformationRequired()) {
                return true;
            }
        }
        return false;
    }

    public String getJwtToken(@Nullable String str) {
        DisneyUser userData = getUserData();
        if (userData != null) {
            return userData.getJwt(str);
        }
        return null;
    }

    public HashMap<String, String> getJwtTokens() {
        DisneyUser userData = getUserData();
        if (userData != null) {
            return userData.getJwt();
        }
        return null;
    }

    public void setJwtToken(@Nullable String str, String str2) {
        DisneyUser userData = getUserData();
        if (userData != null) {
            userData.setJwt(str, str2);
            saveUserData(userData);
        }
    }

    public void clearJwt(@Nullable String str) {
        DisneyUser userData = getUserData();
        if (userData != null) {
            userData.clearJwt(str);
        }
    }

    public void clearAllJwt() {
        DisneyUser userData = getUserData();
        if (userData != null) {
            userData.clearAllJwt();
            saveUserData(userData);
        }
    }
}
