package com.disney.wdpro.httpclient.authentication;

import android.content.Context;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import com.disney.wdpro.httpclient.a;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplication;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplications;
import com.disney.wdpro.httpclient.authentication.model.DisneyToken;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010$\n\u0002\b\u0005\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001RB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001c¢\u0006\u0004\b#\u0010$J1\u0010\u0014\u001a\u00020\u000e\"\u0004\b\u0000\u0010%2\b\u0010&\u001a\u0004\u0018\u00010 2\b\u0010'\u001a\u0004\u0018\u00010 2\b\u0010(\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0014\u0010)J\u001f\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010%2\b\u0010(\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0014\u0010*J\u0015\u0010+\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020 2\b\u0010-\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020 2\b\u0010-\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b0\u0010/J\u0015\u00103\u001a\u0002022\u0006\u00101\u001a\u00020 ¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u000e¢\u0006\u0004\b5\u0010\u0010J!\u00106\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b8\u00109J\u001d\u0010:\u001a\u00020\u000e2\u0006\u00101\u001a\u00020 2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b:\u00107J\u0015\u0010;\u001a\u0002022\u0006\u00101\u001a\u00020 ¢\u0006\u0004\b;\u00104J\u0017\u0010=\u001a\u0004\u0018\u00010 2\u0006\u0010<\u001a\u00020 ¢\u0006\u0004\b=\u0010>J!\u0010@\u001a\u00020\u000e2\b\u0010<\u001a\u0004\u0018\u00010 2\b\u0010?\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b@\u00107J\u0017\u0010A\u001a\u0004\u0018\u00010\u000e2\u0006\u0010<\u001a\u00020 ¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u000e¢\u0006\u0004\bC\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010DR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010ER\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010FR\u0013\u0010I\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0011\u0010L\u001a\u0002028F¢\u0006\u0006\u001a\u0004\bL\u0010MR!\u0010Q\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020 \u0018\u00010N8F¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "authConfig", "Lcom/disney/wdpro/httpclient/authentication/AuthenticatorListener;", "authenticatorListener", "Lcom/disney/wdpro/httpclient/a;", "authenticationAnalyticsHelper", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "userDataStorage", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/AuthConfig;Lcom/disney/wdpro/httpclient/authentication/AuthenticatorListener;Lcom/disney/wdpro/httpclient/a;Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;)V", "", "createEmptyAccount", "()V", "createUserDataIfAbsent", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "user", "saveUserData", "(Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;)V", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;", "applications", "saveApplications", "(Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;)V", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplication;", "disneyApplication", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyToken;", "jwtToken", "saveAccount", "(Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplication;Lcom/disney/wdpro/httpclient/authentication/model/DisneyToken;)V", "", CreditCardViewModel.CLIENT_ID, "disneyToken", "saveAuthToken", "(Ljava/lang/String;Lcom/disney/wdpro/httpclient/authentication/model/DisneyToken;)V", "T", "swid", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "data", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "(Ljava/lang/Object;)Ljava/lang/Object;", "saveApplicationData", "(Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplication;)V", "authTokenType", "getAuthToken", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "peekAuthToken", "appId", "", "verifyApplicationData", "(Ljava/lang/String;)Z", "deleteAccount", "deleteCurrentApp", "(Ljava/lang/String;Ljava/lang/String;)V", "invalidatePublicAuthToken", "(Ljava/lang/String;)V", "invalidateInformationRequired", "isInformationRequired", "name", "getJwtToken", "(Ljava/lang/String;)Ljava/lang/String;", "value", "setJwtToken", "clearJwt", "(Ljava/lang/String;)Lkotlin/Unit;", "clearAllJwt", "Lcom/disney/wdpro/httpclient/authentication/AuthenticatorListener;", "Lcom/disney/wdpro/httpclient/a;", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "getUserData", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "userData", "getApplications", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;", "isSSOEnabled", "()Z", "", "getJwtTokens", "()Ljava/util/Map;", "jwtTokens", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class DisneyAccountManager {

    @NotNull
    public static final String KEY_CLIENT_ID = "KEY_CLIENT_ID";

    @NotNull
    private final a authenticationAnalyticsHelper;

    @NotNull
    private final AuthenticatorListener authenticatorListener;

    @NotNull
    private final UserDataStorage userDataStorage;

    @Inject
    public DisneyAccountManager(@NotNull Context context, @NotNull AuthConfig authConfig, @NotNull AuthenticatorListener authenticatorListener, @NotNull a aVar, @NotNull UserDataStorage userDataStorage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authConfig, "authConfig");
        Intrinsics.checkNotNullParameter(authenticatorListener, "authenticatorListener");
        Intrinsics.checkNotNullParameter(aVar, "authenticationAnalyticsHelper");
        Intrinsics.checkNotNullParameter(userDataStorage, "userDataStorage");
        this.authenticatorListener = authenticatorListener;
        this.userDataStorage = userDataStorage;
        this.authenticationAnalyticsHelper = aVar;
    }

    private final void createEmptyAccount() {
        this.userDataStorage.storeUserData(new DisneyUser.Builder().build());
        this.authenticatorListener.onNewUserData();
    }

    private final void createUserDataIfAbsent() {
        if (this.userDataStorage.getUserData() == null) {
            createEmptyAccount();
        }
    }

    private final void saveApplications(DisneyApplications applications) {
        this.userDataStorage.storeApplicationData("com.disney.account.applications_data", applications);
        this.authenticationAnalyticsHelper.c(GsonInstrumentation.toJson(new Gson(), applications), null, false);
    }

    private final synchronized void saveUserData(DisneyUser user) {
        this.userDataStorage.storeUserData(user);
        this.authenticationAnalyticsHelper.c(null, "com.disney.account.user", false);
    }

    public final void clearAllJwt() {
        DisneyUser userData = getUserData();
        if (userData != null) {
            userData.clearAllJwt();
            saveUserData(userData);
        }
    }

    @Nullable
    public final Unit clearJwt(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        DisneyUser userData = getUserData();
        if (userData == null) {
            return null;
        }
        userData.clearJwt(name);
        return Unit.INSTANCE;
    }

    public final synchronized void deleteAccount() {
        this.userDataStorage.deleteApplicationData("com.disney.account.applications_data");
        this.userDataStorage.deleteUserData();
    }

    public final synchronized void deleteCurrentApp(@Nullable String appId, @Nullable String clientId) {
        deleteAccount();
    }

    @Nullable
    public final DisneyApplications getApplications() {
        return this.userDataStorage.getApplicationData("com.disney.account.applications_data");
    }

    @Nullable
    public final String getAuthToken(@NotNull String clientId, @Nullable String authTokenType) {
        Intrinsics.checkNotNullParameter(clientId, CreditCardViewModel.CLIENT_ID);
        PublicToken publicToken = this.userDataStorage.getPublicToken(clientId);
        this.authenticationAnalyticsHelper.d(a.EVENT_RETRIEVE_TOKENS, clientId, authTokenType, publicToken != null ? String.valueOf(publicToken.getExpired()) : null, publicToken != null, false);
        if (publicToken != null && publicToken.getExpired() < System.currentTimeMillis()) {
            this.userDataStorage.deletePublicToken(clientId);
            return null;
        }
        if (publicToken != null) {
            return publicToken.getValue();
        }
        return null;
    }

    @Nullable
    public final String getJwtToken(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        DisneyUser userData = getUserData();
        if (userData != null) {
            return userData.getJwt(name);
        }
        return null;
    }

    @Nullable
    public final Map<String, String> getJwtTokens() {
        DisneyUser userData = getUserData();
        if (userData != null) {
            return userData.getJwts();
        }
        return null;
    }

    @Nullable
    public final DisneyUser getUserData() {
        return this.userDataStorage.getUserData();
    }

    public final void invalidateInformationRequired(@NotNull String appId, @NotNull String clientId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(clientId, CreditCardViewModel.CLIENT_ID);
        saveApplicationData(new DisneyApplication(appId, clientId, false));
    }

    public final void invalidatePublicAuthToken(@NotNull String clientId) {
        Intrinsics.checkNotNullParameter(clientId, CreditCardViewModel.CLIENT_ID);
        this.userDataStorage.deletePublicToken(clientId);
    }

    public final boolean isInformationRequired(@NotNull String appId) {
        DisneyApplication application;
        Intrinsics.checkNotNullParameter(appId, "appId");
        DisneyApplications applications = getApplications();
        if (applications == null || (application = applications.getApplication(appId)) == null) {
            return false;
        }
        return application.getIsInformationRequired();
    }

    public final boolean isSSOEnabled() {
        return false;
    }

    @Nullable
    public final String peekAuthToken(@NotNull String clientId, @Nullable String authTokenType) {
        Intrinsics.checkNotNullParameter(clientId, CreditCardViewModel.CLIENT_ID);
        return getAuthToken(clientId, authTokenType);
    }

    public final void saveAccount(@NotNull DisneyUser user, @NotNull DisneyApplication disneyApplication, @Nullable DisneyToken jwtToken) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(disneyApplication, "disneyApplication");
        saveUserData(user);
        saveApplicationData(disneyApplication);
    }

    public final synchronized void saveApplicationData(@NotNull DisneyApplication disneyApplication) {
        try {
            Intrinsics.checkNotNullParameter(disneyApplication, "disneyApplication");
            DisneyApplications applications = getApplications();
            if (applications == null) {
                applications = new DisneyApplications();
            }
            applications.updateApplication(disneyApplication);
            saveApplications(applications);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void saveAuthToken(@NotNull String clientId, @NotNull DisneyToken disneyToken) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(clientId, CreditCardViewModel.CLIENT_ID);
        Intrinsics.checkNotNullParameter(disneyToken, "disneyToken");
        String ttl = disneyToken.getTtl();
        if (ttl != null) {
            if (ttl.length() > 0) {
                try {
                    jCurrentTimeMillis = System.currentTimeMillis() + (Long.parseLong(ttl) * ((long) 1000));
                } catch (NumberFormatException unused) {
                    jCurrentTimeMillis = -1;
                }
                UserDataStorage userDataStorage = this.userDataStorage;
                String value = disneyToken.getValue();
                Intrinsics.checkNotNull(value);
                userDataStorage.storePublicToken(clientId, new PublicToken(value, jCurrentTimeMillis));
            }
            this.authenticationAnalyticsHelper.d(a.EVENT_TOKEN_UPDATE, clientId, disneyToken.getType(), ttl, disneyToken.getValue() != null, false);
        }
    }

    public final void setJwtToken(@Nullable String name, @Nullable String value) {
        DisneyUser userData = getUserData();
        if (userData != null) {
            Intrinsics.checkNotNull(value);
            userData.setJwt(name, value);
            saveUserData(userData);
        }
    }

    public final boolean verifyApplicationData(@NotNull String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        DisneyApplications applications = getApplications();
        if (applications != null) {
            return applications.containsApplication(appId);
        }
        return false;
    }

    public final <T> void saveUserData(@Nullable String swid, @Nullable String email, @Nullable T data) {
        saveUserData(new DisneyUser.Builder().swid(swid).email(email).data(data).build());
        this.authenticatorListener.onNewUserData();
    }

    @Nullable
    public final <T> T saveUserData(@Nullable T data) {
        if (data == null) {
            return null;
        }
        DisneyUser userData = getUserData();
        if (userData != null) {
            userData.setData(data);
            saveUserData(userData);
        }
        return data;
    }
}
