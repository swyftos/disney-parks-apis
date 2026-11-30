package com.disney.wdpro.httpclient.authentication;

import android.accounts.AuthenticatorException;
import android.accounts.NetworkErrorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import com.disney.wdpro.httpclient.a;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplication;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplications;
import com.disney.wdpro.httpclient.authentication.model.DisneyToken;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.httpclient.authentication.model.UserBaseProfile;
import com.disney.wdpro.httpclient.i0;
import com.google.common.collect.i2;
import java.io.IOException;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Semaphore;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0001\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u0084\u00012\u00020\u0001:\u0002\u0084\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010#\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0016H\u0016¢\u0006\u0004\b%\u0010&J+\u0010(\u001a\u0004\u0018\u00010\u00142\u0006\u0010'\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u0004\u0018\u00010\u00142\u0006\u0010*\u001a\u00020\u0014H\u0016¢\u0006\u0004\b+\u0010,J#\u0010.\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010\u00142\b\u0010-\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b.\u0010\u001eJ\u0011\u0010/\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b/\u00100J\u0019\u0010/\u001a\u0004\u0018\u00010\u00142\u0006\u0010*\u001a\u00020\u0014H\u0016¢\u0006\u0004\b/\u0010,J!\u00102\u001a\u0004\u0018\u00010\u00142\u0006\u00101\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0014H\u0016¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u001c2\b\u0010'\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u0002062\b\u00101\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b7\u00108J!\u00109\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001f2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b9\u0010:J3\u0010=\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u001f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010;\u001a\u0004\u0018\u00010\u00142\b\u0010<\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b=\u0010>J!\u0010?\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001f2\b\u0010<\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u001cH\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u001cH\u0016¢\u0006\u0004\bC\u0010BJ\u000f\u0010D\u001a\u00020\u001cH\u0016¢\u0006\u0004\bD\u0010BJ\u000f\u0010E\u001a\u00020\u001cH\u0016¢\u0006\u0004\bE\u0010BJ\u000f\u0010F\u001a\u00020\u001cH\u0016¢\u0006\u0004\bF\u0010BJ\u0017\u0010G\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001fH\u0016¢\u0006\u0004\bG\u0010HJ!\u0010J\u001a\u0004\u0018\u00010\u00142\u0006\u00101\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u0014H\u0016¢\u0006\u0004\bJ\u00103J\u0011\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bL\u0010MJ\u0019\u0010N\u001a\u0004\u0018\u00010\u00142\u0006\u00101\u001a\u00020\u0014H\u0016¢\u0006\u0004\bN\u0010,J\u001b\u0010Q\u001a\u0004\u0018\u00010P2\b\u0010O\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\u001c2\u0006\u0010S\u001a\u00020\u0014H\u0016¢\u0006\u0004\bT\u00105J!\u0010V\u001a\u0004\u0018\u00010K2\u0006\u00101\u001a\u00020\u00142\b\u0010U\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\bV\u0010WR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010XR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010YR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010ZR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010[R\u0018\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\\R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010]R\u0014\u00101\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010^R\u001c\u0010`\u001a\n _*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010^R\u0016\u0010a\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u001c\u0010-\u001a\u0004\u0018\u00010\u00148VX\u0097\u0004¢\u0006\f\u0012\u0004\bc\u0010B\u001a\u0004\b+\u00100R\u0016\u0010g\u001a\u0004\u0018\u00010d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0014\u0010h\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bh\u0010&R\u0014\u0010i\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bi\u0010&R\"\u0010m\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00140j8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0016\u0010o\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u00100R\u0016\u0010q\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u00100R\u0014\u0010r\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\br\u0010&R\u0014\u0010v\u001a\u00020s8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\u0014\u0010w\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bw\u0010&R\u0014\u0010z\u001a\u00020P8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR\u0016\u0010|\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b{\u00100R\u0016\u0010O\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b}\u00100R\u0016\u0010\u007f\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b~\u00100R\u001a\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/OAuthAuthenticationManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;", "disneyAccountManager", "Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "authEnvironment", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationApiClient;", "authenticationApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticatorListener;", "authenticatorListener", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "authenticationDataProvider", "Lcom/disney/wdpro/httpclient/authentication/UserDataProvider;", "userDataProvider", "Lcom/disney/wdpro/httpclient/a;", "authenticationAnalyticsHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;Lcom/disney/wdpro/httpclient/authentication/AuthenticationApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticatorListener;Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;Lcom/disney/wdpro/httpclient/authentication/UserDataProvider;Lcom/disney/wdpro/httpclient/a;)V", "", "requesterSwid", "", "requiresSecureScope", "getGuestAuthToken", "(Ljava/lang/String;Z)Ljava/lang/String;", "storedSwid", "swid", "", "checkSwid", "(Ljava/lang/String;Ljava/lang/String;)V", "T", "Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;", "baseProfile", CreditCardViewModel.AUTH_TOKEN, "getServerUserData", "(Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;Ljava/lang/String;)Ljava/lang/Object;", "hasSecurityExceptions", "()Z", "authTokenType", "getAuthToken", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "jwtTokenName", "getJwtToken", "(Ljava/lang/String;)Ljava/lang/String;", "jwtToken", "setJwtToken", "refreshJwtToken", "()Ljava/lang/String;", CreditCardViewModel.CLIENT_ID, "peekAuthToken", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "invalidateAuthToken", "(Ljava/lang/String;)V", "", "invalidateTokens", "(Ljava/lang/String;)Ljava/lang/Void;", "refreshUserData", "(Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;)Ljava/lang/Object;", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "data", "saveUserData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "updateUserData", "(Ljava/lang/Object;)Ljava/lang/Object;", "finishIncrementalRegistration", "()V", "continuePendingRequest", "removePendingRequests", "logout", "logoutCurrentApp", "getUserData", "()Ljava/lang/Object;", "refreshToken", "refreshGuestToken", "Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse;", "loginWithRefreshTokenPepcomJwt", "()Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse;", "getPublicToken", "accessToken", "Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "getAccessTokenStatus", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "applicationId", "removeApplicationFromAccount", "jwtValue", "loginWithRefreshToken", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse;", "Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationApiClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticatorListener;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "Lcom/disney/wdpro/httpclient/authentication/UserDataProvider;", "Lcom/disney/wdpro/httpclient/a;", "Ljava/lang/String;", "kotlin.jvm.PlatformType", "appId", "previousCallRequiredSecureScope", "Z", "getJwtToken$annotations", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "getDisneyUser", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "disneyUser", "isSSOEnabled", "isSSOAuthenticationRequired", "", "getJwtTokens", "()Ljava/util/Map;", "jwtTokens", "getUserSwid", "userSwid", "getUserEmail", "userEmail", "isUserAuthenticated", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "getTrustLevel", "()Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "trustLevel", "isInformationRequired", "getGuestAuthTokenStatus", "()Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "guestAuthTokenStatus", "getAuthZJwtToken", "authZJwtToken", "getAccessToken", "getGuestData", "guestData", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;", "getDisneyApplications", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;", "disneyApplications", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOAuthAuthenticationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OAuthAuthenticationManager.kt\ncom/disney/wdpro/httpclient/authentication/OAuthAuthenticationManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1#2:384\n*E\n"})
public class OAuthAuthenticationManager implements AuthenticationManager {

    @NotNull
    private static final Queue<Thread> GUEST_TOKEN_THREADS;

    @NotNull
    private static final String PEPCOM_JWT = "default";
    private final String appId;

    @NotNull
    private final a authenticationAnalyticsHelper;

    @NotNull
    private final AuthenticationApiClient authenticationApiClient;

    @NotNull
    private final AuthenticationDataProvider authenticationDataProvider;

    @NotNull
    private final AuthenticatorListener authenticatorListener;

    @NotNull
    private final String clientId;

    @NotNull
    private final DisneyAccountManager disneyAccountManager;
    private boolean previousCallRequiredSecureScope;

    @NotNull
    private final UserDataProvider<?> userDataProvider;

    @NotNull
    private static final Object SIGNIN_LOCK = new Object();

    @NotNull
    private static final Semaphore MUTEX_GUEST_TOKEN = new Semaphore(1, true);

    static {
        ConcurrentLinkedQueue concurrentLinkedQueueA = i2.a();
        Intrinsics.checkNotNullExpressionValue(concurrentLinkedQueueA, "newConcurrentLinkedQueue(...)");
        GUEST_TOKEN_THREADS = concurrentLinkedQueueA;
    }

    public OAuthAuthenticationManager(@NotNull Context context, @NotNull DisneyAccountManager disneyAccountManager, @NotNull AuthEnvironment authEnvironment, @NotNull AuthenticationApiClient authenticationApiClient, @NotNull AuthenticatorListener authenticatorListener, @NotNull AuthenticationDataProvider authenticationDataProvider, @NotNull UserDataProvider<?> userDataProvider, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(disneyAccountManager, "disneyAccountManager");
        Intrinsics.checkNotNullParameter(authEnvironment, "authEnvironment");
        Intrinsics.checkNotNullParameter(authenticationApiClient, "authenticationApiClient");
        Intrinsics.checkNotNullParameter(authenticatorListener, "authenticatorListener");
        Intrinsics.checkNotNullParameter(authenticationDataProvider, "authenticationDataProvider");
        Intrinsics.checkNotNullParameter(userDataProvider, "userDataProvider");
        Intrinsics.checkNotNullParameter(aVar, "authenticationAnalyticsHelper");
        this.disneyAccountManager = disneyAccountManager;
        this.authenticationApiClient = authenticationApiClient;
        this.authenticatorListener = authenticatorListener;
        this.authenticationDataProvider = authenticationDataProvider;
        this.userDataProvider = userDataProvider;
        this.authenticationAnalyticsHelper = aVar;
        String authzClientId = authEnvironment.getAuthzClientId();
        Intrinsics.checkNotNull(authzClientId);
        this.clientId = authzClientId;
        String packageName = context.getPackageName();
        this.appId = packageName;
        Intrinsics.checkNotNullExpressionValue(packageName, "appId");
        if (disneyAccountManager.isInformationRequired(packageName)) {
            logoutCurrentApp();
        }
    }

    private final void checkSwid(String storedSwid, String swid) throws AuthenticatorException {
        if (!Intrinsics.areEqual(storedSwid, swid)) {
            throw new AuthenticatorException("SWID mismatch");
        }
    }

    private final DisneyUser getDisneyUser() {
        DisneyUser userData = this.disneyAccountManager.getUserData();
        if (userData == null) {
            return null;
        }
        if (userData.isCurrentVersion()) {
            return userData;
        }
        logout();
        return this.disneyAccountManager.getUserData();
    }

    private final String getGuestAuthToken(String requesterSwid, boolean requiresSecureScope) throws InterruptedException, OperationCanceledException, IOException, AuthenticatorException {
        String accessToken;
        Queue<Thread> queue = GUEST_TOKEN_THREADS;
        queue.offer(Thread.currentThread());
        boolean z = requiresSecureScope && !this.previousCallRequiredSecureScope;
        Semaphore semaphore = MUTEX_GUEST_TOKEN;
        semaphore.acquire();
        this.previousCallRequiredSecureScope = z;
        if (z) {
            accessToken = null;
        } else {
            try {
                accessToken = getAccessToken();
            } catch (Throwable th) {
                this.previousCallRequiredSecureScope = false;
                GUEST_TOKEN_THREADS.remove(Thread.currentThread());
                MUTEX_GUEST_TOKEN.release();
                throw th;
            }
        }
        if (TextUtils.isEmpty(accessToken)) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.httpclient.authentication.OAuthAuthenticationManager.getGuestAuthToken.1
                @Override // java.lang.Runnable
                public void run() {
                    OAuthAuthenticationManager.this.authenticatorListener.showSignIn();
                }
            });
            Object obj = SIGNIN_LOCK;
            synchronized (obj) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Object");
                obj.wait();
                Unit unit = Unit.INSTANCE;
            }
            checkSwid(requesterSwid, getUserSwid());
            accessToken = getAccessToken();
        }
        this.previousCallRequiredSecureScope = false;
        queue.remove(Thread.currentThread());
        semaphore.release();
        return accessToken;
    }

    @Deprecated(message = "Deprecated property.", replaceWith = @ReplaceWith(expression = "getJwtToken(Constants.JWT_ASYNC_MESSAGING)", imports = {}))
    public static /* synthetic */ void getJwtToken$annotations() {
    }

    private final <T> T getServerUserData(UserBaseProfile baseProfile, String authToken) throws IOException {
        return (T) this.userDataProvider.provideUserData(baseProfile, authToken);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void continuePendingRequest() {
        Object obj = SIGNIN_LOCK;
        synchronized (obj) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Object");
            obj.notify();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void finishIncrementalRegistration() {
        DisneyAccountManager disneyAccountManager = this.disneyAccountManager;
        String str = this.appId;
        Intrinsics.checkNotNullExpressionValue(str, "appId");
        disneyAccountManager.invalidateInformationRequired(str, this.clientId);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public String getAccessToken() {
        return this.authenticationDataProvider.provideAccessToken();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public AccessTokenStatus getAccessTokenStatus(@Nullable String accessToken) throws IOException {
        if (accessToken != null) {
            return this.authenticationDataProvider.provideAccessTokenStatus(accessToken);
        }
        return null;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public String getAuthToken(@NotNull String authTokenType, @Nullable String requesterSwid, boolean requiresSecureScope) throws AuthenticatorException {
        Intrinsics.checkNotNullParameter(authTokenType, "authTokenType");
        if (hasSecurityExceptions()) {
            return null;
        }
        try {
            String strPeekAuthToken = peekAuthToken(this.clientId, authTokenType);
            if (strPeekAuthToken != null) {
                String str = requiresSecureScope ? null : strPeekAuthToken;
                if (str != null) {
                    return str;
                }
            }
            int iHashCode = authTokenType.hashCode();
            if (iHashCode != -2019520052) {
                if (iHashCode != 1378905531) {
                    if (iHashCode == 2076953845 && authTokenType.equals("com.disney.android.public")) {
                        String authToken = this.disneyAccountManager.getAuthToken(this.clientId, authTokenType);
                        return authToken == null ? getPublicToken(this.clientId) : authToken;
                    }
                } else if (authTokenType.equals("com.disney.android.jwt")) {
                    return getJwtToken("async-messaging");
                }
            } else if (authTokenType.equals("com.disney.android.guest")) {
                return getGuestAuthToken(requesterSwid, requiresSecureScope);
            }
            return getAccessToken();
        } catch (InterruptedException e) {
            throw new InterruptedThreadException("Interrupted while getting the auth token. User must've canceled the SignIn", e);
        } catch (Exception e2) {
            throw new AuthenticatorException("Auth Failure", e2);
        }
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public String getAuthZJwtToken() {
        return this.authenticationDataProvider.provideAuthZJwtToken();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public DisneyApplications getDisneyApplications() {
        return this.disneyAccountManager.getApplications();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @NotNull
    public AccessTokenStatus getGuestAuthTokenStatus() throws IOException {
        AccessTokenStatus accessTokenStatus;
        String accessToken = getAccessToken();
        if (accessToken != null) {
            if (accessToken.length() <= 0) {
                accessToken = null;
            }
            if (accessToken != null && (accessTokenStatus = getAccessTokenStatus(accessToken)) != null) {
                return accessTokenStatus;
            }
        }
        return new AccessTokenStatus(null, AccessTokenStatus.MISSING_TOKEN_ERROR);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public String getGuestData() {
        return this.authenticationDataProvider.provideGuestData();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public String getJwtToken() {
        return getJwtToken("async-messaging");
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @NotNull
    public Map<String, String> getJwtTokens() {
        Map<String, String> jwtTokens;
        return (hasSecurityExceptions() || (jwtTokens = this.disneyAccountManager.getJwtTokens()) == null) ? MapsKt.emptyMap() : jwtTokens;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public String getPublicToken(@NotNull String clientId) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(clientId, CreditCardViewModel.CLIENT_ID);
        JSONObject jSONObjectPublicAuthentication = this.authenticationApiClient.publicAuthentication(clientId);
        if (jSONObjectPublicAuthentication == null) {
            return null;
        }
        DisneyToken disneyToken = new DisneyToken("com.disney.android.public", jSONObjectPublicAuthentication.getString("access_token"), jSONObjectPublicAuthentication.getString("expires_in"));
        this.disneyAccountManager.saveAuthToken(clientId, disneyToken);
        return disneyToken.getValue();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @NotNull
    public TrustLevel getTrustLevel() {
        return this.authenticationDataProvider.provideTrustLevel();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public <T> T getUserData() {
        DisneyUser disneyUser = getDisneyUser();
        T t = disneyUser != null ? (T) disneyUser.getData() : null;
        if (t == null) {
            return null;
        }
        return t;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public String getUserEmail() {
        DisneyUser userData = this.disneyAccountManager.getUserData();
        if (userData != null) {
            return userData.getEmail();
        }
        return null;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public String getUserSwid() {
        return this.authenticationDataProvider.provideUserSwid();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public boolean hasSecurityExceptions() {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void invalidateAuthToken(@Nullable String authTokenType) {
        this.disneyAccountManager.invalidatePublicAuthToken(this.clientId);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public boolean isInformationRequired() {
        DisneyAccountManager disneyAccountManager = this.disneyAccountManager;
        String str = this.appId;
        Intrinsics.checkNotNullExpressionValue(str, "appId");
        return disneyAccountManager.isInformationRequired(str);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public boolean isSSOAuthenticationRequired() {
        String strProvideRefreshToken;
        if (!hasSecurityExceptions() && isSSOEnabled() && getUserSwid() != null) {
            DisneyAccountManager disneyAccountManager = this.disneyAccountManager;
            String str = this.appId;
            Intrinsics.checkNotNullExpressionValue(str, "appId");
            if (!disneyAccountManager.verifyApplicationData(str) && (strProvideRefreshToken = this.authenticationDataProvider.provideRefreshToken()) != null && strProvideRefreshToken.length() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public boolean isSSOEnabled() {
        return this.authenticationDataProvider.isSSOEnabled();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public boolean isUserAuthenticated() {
        if (!this.authenticationDataProvider.isUserLoggedIn()) {
            return false;
        }
        DisneyUser userData = this.disneyAccountManager.getUserData();
        return (userData != null ? userData.getData() : null) != null;
    }

    @Nullable
    public final LoginResponse loginWithRefreshToken(@NotNull String clientId, @Nullable String jwtValue) throws JSONException, IOException, AuthenticatorException {
        LoginResponse loginResponseLoginWithRefreshToken;
        Intrinsics.checkNotNullParameter(clientId, CreditCardViewModel.CLIENT_ID);
        String strPeekAuthToken = peekAuthToken(clientId, "com.disney.android.guest.refresh");
        if (strPeekAuthToken == null) {
            return null;
        }
        try {
            loginResponseLoginWithRefreshToken = this.authenticationApiClient.loginWithRefreshToken(this, clientId, strPeekAuthToken, jwtValue);
        } catch (i0 e) {
            loginResponseLoginWithRefreshToken = (LoginResponse) e.getServiceError();
        }
        this.authenticationAnalyticsHelper.a(a.EVENT_SERVICE_REQUEST, loginResponseLoginWithRefreshToken, true);
        return loginResponseLoginWithRefreshToken;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public LoginResponse loginWithRefreshTokenPepcomJwt() throws JSONException, IOException, AuthenticatorException {
        return loginWithRefreshToken(this.clientId, PEPCOM_JWT);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void logout() {
        this.disneyAccountManager.deleteAccount();
        removePendingRequests();
        this.authenticationAnalyticsHelper.a(a.EVENT_USER_SIGN_OUT, null, false);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void logoutCurrentApp() {
        this.disneyAccountManager.deleteCurrentApp(this.appId, this.clientId);
        removePendingRequests();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public String peekAuthToken(@NotNull String clientId, @NotNull String authTokenType) {
        Intrinsics.checkNotNullParameter(clientId, CreditCardViewModel.CLIENT_ID);
        Intrinsics.checkNotNullParameter(authTokenType, "authTokenType");
        int iHashCode = authTokenType.hashCode();
        if (iHashCode != -2019520052) {
            if (iHashCode != -1137661767) {
                if (iHashCode == 2076953845 && authTokenType.equals("com.disney.android.public")) {
                    return this.disneyAccountManager.peekAuthToken(clientId, authTokenType);
                }
            } else if (authTokenType.equals("com.disney.android.guest.refresh")) {
                return this.authenticationDataProvider.provideRefreshToken();
            }
        } else if (authTokenType.equals("com.disney.android.guest")) {
            return getAccessToken();
        }
        return this.disneyAccountManager.peekAuthToken(clientId, authTokenType);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public String refreshGuestToken(@NotNull String clientId, @NotNull String refreshToken) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(clientId, CreditCardViewModel.CLIENT_ID);
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        new DisneyToken("com.disney.android.jwt", null, null);
        return null;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Deprecated(message = "Deprecated function.", replaceWith = @ReplaceWith(expression = "refreshJwtToken(Constants.JWT_ASYNC_MESSAGING))", imports = {}))
    @Nullable
    public String refreshJwtToken() throws NetworkErrorException, AuthenticatorException {
        return refreshJwtToken("async-messaging");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public <T> T refreshUserData(@Nullable UserBaseProfile baseProfile) throws IOException, AuthenticatorException {
        String userSwid = getUserSwid();
        if (userSwid == null || baseProfile == null) {
            throw new AuthenticatorException();
        }
        checkSwid(userSwid, baseProfile.getSwid());
        try {
            String accessToken = getAccessToken();
            Intrinsics.checkNotNull(accessToken);
            return (T) updateUserData(getServerUserData(baseProfile, accessToken));
        } catch (InterruptedThreadException unused) {
            throw new AuthenticatorException();
        }
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void removeApplicationFromAccount(@NotNull String applicationId) {
        DisneyApplication application;
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        DisneyApplications disneyApplications = getDisneyApplications();
        if (disneyApplications == null || (application = disneyApplications.getApplication(applicationId)) == null) {
            return;
        }
        this.disneyAccountManager.deleteCurrentApp(application.getId(), application.getClientId());
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void removePendingRequests() {
        while (true) {
            Queue<Thread> queue = GUEST_TOKEN_THREADS;
            if (queue.isEmpty()) {
                return;
            }
            Thread threadPoll = queue.poll();
            if (threadPoll != null) {
                threadPoll.interrupt();
            }
        }
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public <T> void saveUserData(@Nullable String swid, @Nullable String email, @Nullable T data) {
        this.disneyAccountManager.saveUserData(swid, email, data);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public void setJwtToken(@Nullable String jwtTokenName, @Nullable String jwtToken) {
        DisneyAccountManager disneyAccountManager = this.disneyAccountManager;
        Intrinsics.checkNotNull(jwtToken);
        disneyAccountManager.setJwtToken(jwtTokenName, jwtToken);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public <T> T updateUserData(@Nullable T data) {
        return (T) this.disneyAccountManager.saveUserData(data);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public String getJwtToken(@NotNull String jwtTokenName) {
        Intrinsics.checkNotNullParameter(jwtTokenName, "jwtTokenName");
        return this.disneyAccountManager.getJwtToken(jwtTokenName);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @NotNull
    /* JADX INFO: renamed from: invalidateTokens, reason: merged with bridge method [inline-methods] */
    public Void mo460invalidateTokens(@Nullable String clientId) {
        throw new UnsupportedOperationException("invalidateTokens not implemented");
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationManager
    @Nullable
    public String refreshJwtToken(@NotNull String jwtTokenName) throws NetworkErrorException, AuthenticatorException {
        Intrinsics.checkNotNullParameter(jwtTokenName, "jwtTokenName");
        String userSwid = getUserSwid();
        if (userSwid == null || getAccessToken() == null) {
            throw new AuthenticatorException("refreshJwtToken() requires a logged in user");
        }
        try {
            UserDataProvider<?> userDataProvider = this.userDataProvider;
            String accessToken = getAccessToken();
            Intrinsics.checkNotNull(accessToken);
            String strRefreshJwtToken = userDataProvider.refreshJwtToken(userSwid, accessToken, jwtTokenName);
            this.disneyAccountManager.setJwtToken(jwtTokenName, strRefreshJwtToken);
            return strRefreshJwtToken;
        } catch (IOException e) {
            throw new NetworkErrorException(e);
        }
    }
}
