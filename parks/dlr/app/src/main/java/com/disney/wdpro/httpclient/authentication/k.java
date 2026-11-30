package com.disney.wdpro.httpclient.authentication;

import android.accounts.AuthenticatorException;
import android.accounts.NetworkErrorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.httpclient.authentication.model.DisneyToken;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.disney.wdpro.httpclient.j0;
import com.google.common.collect.f2;
import java.io.IOException;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Semaphore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 v2\u00020\u0001:\u0001GBK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010#\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0016H\u0016¢\u0006\u0004\b%\u0010&J+\u0010(\u001a\u0004\u0018\u00010\u00142\u0006\u0010'\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u0004\u0018\u00010\u00142\u0006\u0010*\u001a\u00020\u0014H\u0016¢\u0006\u0004\b+\u0010,J#\u0010.\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010\u00142\b\u0010-\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b.\u0010\u001eJ\u0019\u0010/\u001a\u0004\u0018\u00010\u00142\u0006\u0010*\u001a\u00020\u0014H\u0016¢\u0006\u0004\b/\u0010,J!\u00101\u001a\u0004\u0018\u00010\u00142\u0006\u00100\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0014H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020\u001c2\b\u0010'\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b3\u00104J!\u00105\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001f2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b5\u00106J3\u00109\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u001f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u00107\u001a\u0004\u0018\u00010\u00142\b\u00108\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b9\u0010:J!\u0010;\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001f2\b\u00108\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u001cH\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u001cH\u0016¢\u0006\u0004\b?\u0010>J\u000f\u0010@\u001a\u00020\u001cH\u0016¢\u0006\u0004\b@\u0010>J\u000f\u0010A\u001a\u00020\u001cH\u0016¢\u0006\u0004\bA\u0010>J\u0017\u0010B\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001fH\u0016¢\u0006\u0004\bB\u0010CJ\u0011\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u0004\u0018\u00010\u00142\u0006\u00100\u001a\u00020\u0014H\u0016¢\u0006\u0004\bG\u0010,J\u001b\u0010J\u001a\u0004\u0018\u00010I2\b\u0010H\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\u001c2\u0006\u0010L\u001a\u00020\u0014H\u0016¢\u0006\u0004\bM\u00104J!\u0010O\u001a\u0004\u0018\u00010D2\u0006\u00100\u001a\u00020\u00142\b\u0010N\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010QR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010RR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010SR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010TR\u0018\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010UR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010VR\u0014\u00100\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010WR\u001c\u0010Y\u001a\n X*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010WR\u0016\u0010Z\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010_\u001a\u0004\u0018\u00010\\8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0016\u0010b\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0016\u0010d\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bc\u0010aR\u0014\u0010e\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u0010&R\u0014\u0010i\u001a\u00020f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0014\u0010l\u001a\u00020I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bj\u0010kR\u0016\u0010n\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010aR\u0016\u0010H\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bo\u0010aR\u0016\u0010q\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u0010aR\u0016\u0010u\u001a\u0004\u0018\u00010r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bs\u0010t¨\u0006w"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/k;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/httpclient/authentication/h;", "disneyAccountManager", "Lcom/disney/wdpro/httpclient/authentication/b;", "authEnvironment", "Lcom/disney/wdpro/httpclient/authentication/c;", "authenticationApiClient", "Lcom/disney/wdpro/httpclient/authentication/g;", "authenticatorListener", "Lcom/disney/wdpro/httpclient/authentication/e;", "authenticationDataProvider", "Lcom/disney/wdpro/httpclient/authentication/n;", "userDataProvider", "Lcom/disney/wdpro/httpclient/a;", "authenticationAnalyticsHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/h;Lcom/disney/wdpro/httpclient/authentication/b;Lcom/disney/wdpro/httpclient/authentication/c;Lcom/disney/wdpro/httpclient/authentication/g;Lcom/disney/wdpro/httpclient/authentication/e;Lcom/disney/wdpro/httpclient/authentication/n;Lcom/disney/wdpro/httpclient/a;)V", "", "requesterSwid", "", "requiresSecureScope", "z", "(Ljava/lang/String;Z)Ljava/lang/String;", "storedSwid", "swid", "", "w", "(Ljava/lang/String;Ljava/lang/String;)V", "T", "Lcom/disney/wdpro/httpclient/authentication/model/h;", "baseProfile", "authToken", "A", "(Lcom/disney/wdpro/httpclient/authentication/model/h;Ljava/lang/String;)Ljava/lang/Object;", "t", "()Z", "authTokenType", "i", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "jwtTokenName", "j", "(Ljava/lang/String;)Ljava/lang/String;", "jwtToken", "g", "f", DineCrashHelper.DINE_APP_CLIENT_ID, "l", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "d", "(Ljava/lang/String;)V", "o", "(Lcom/disney/wdpro/httpclient/authentication/model/h;)Ljava/lang/Object;", "email", "data", "r", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "k", "(Ljava/lang/Object;)Ljava/lang/Object;", "u", "()V", "q", "logout", "C", "b", "()Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/authentication/model/e;", "c", "()Lcom/disney/wdpro/httpclient/authentication/model/e;", "a", "accessToken", "Lcom/disney/wdpro/httpclient/authentication/model/a;", "p", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/a;", "applicationId", "s", "jwtValue", "B", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/e;", "Lcom/disney/wdpro/httpclient/authentication/h;", "Lcom/disney/wdpro/httpclient/authentication/c;", "Lcom/disney/wdpro/httpclient/authentication/g;", "Lcom/disney/wdpro/httpclient/authentication/e;", "Lcom/disney/wdpro/httpclient/authentication/n;", "Lcom/disney/wdpro/httpclient/a;", "Ljava/lang/String;", "kotlin.jvm.PlatformType", "appId", "previousCallRequiredSecureScope", "Z", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "y", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "disneyUser", "getUserSwid", "()Ljava/lang/String;", "userSwid", "m", "userEmail", "isUserAuthenticated", "Lcom/disney/wdpro/httpclient/authentication/model/g;", "getTrustLevel", "()Lcom/disney/wdpro/httpclient/authentication/model/g;", "trustLevel", "h", "()Lcom/disney/wdpro/httpclient/authentication/model/a;", "guestAuthTokenStatus", "n", "authZJwtToken", "getAccessToken", "e", "guestData", "Lcom/disney/wdpro/httpclient/authentication/model/c;", "x", "()Lcom/disney/wdpro/httpclient/authentication/model/c;", "disneyApplications", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOAuthAuthenticationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OAuthAuthenticationManager.kt\ncom/disney/wdpro/httpclient/authentication/OAuthAuthenticationManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1#2:384\n*E\n"})
public class k implements f {

    @NotNull
    private static final Queue<Thread> GUEST_TOKEN_THREADS;

    @NotNull
    private static final String PEPCOM_JWT = "default";
    private final String appId;

    @NotNull
    private final com.disney.wdpro.httpclient.a authenticationAnalyticsHelper;

    @NotNull
    private final c authenticationApiClient;

    @NotNull
    private final e authenticationDataProvider;

    @NotNull
    private final g authenticatorListener;

    @NotNull
    private final String clientId;

    @NotNull
    private final h disneyAccountManager;
    private boolean previousCallRequiredSecureScope;

    @NotNull
    private final n<?> userDataProvider;

    @NotNull
    private static final Object SIGNIN_LOCK = new Object();

    @NotNull
    private static final Semaphore MUTEX_GUEST_TOKEN = new Semaphore(1, true);

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/httpclient/authentication/k$b", "Ljava/lang/Runnable;", "", "run", "()V", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.authenticatorListener.showSignIn();
        }
    }

    static {
        ConcurrentLinkedQueue concurrentLinkedQueueA = f2.a();
        Intrinsics.checkNotNullExpressionValue(concurrentLinkedQueueA, "newConcurrentLinkedQueue(...)");
        GUEST_TOKEN_THREADS = concurrentLinkedQueueA;
    }

    public k(@NotNull Context context, @NotNull h hVar, @NotNull com.disney.wdpro.httpclient.authentication.b bVar, @NotNull c cVar, @NotNull g gVar, @NotNull e eVar, @NotNull n<?> nVar, @NotNull com.disney.wdpro.httpclient.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hVar, "disneyAccountManager");
        Intrinsics.checkNotNullParameter(bVar, "authEnvironment");
        Intrinsics.checkNotNullParameter(cVar, "authenticationApiClient");
        Intrinsics.checkNotNullParameter(gVar, "authenticatorListener");
        Intrinsics.checkNotNullParameter(eVar, "authenticationDataProvider");
        Intrinsics.checkNotNullParameter(nVar, "userDataProvider");
        Intrinsics.checkNotNullParameter(aVar, "authenticationAnalyticsHelper");
        this.disneyAccountManager = hVar;
        this.authenticationApiClient = cVar;
        this.authenticatorListener = gVar;
        this.authenticationDataProvider = eVar;
        this.userDataProvider = nVar;
        this.authenticationAnalyticsHelper = aVar;
        String authzClientId = bVar.getAuthzClientId();
        Intrinsics.checkNotNull(authzClientId);
        this.clientId = authzClientId;
        String packageName = context.getPackageName();
        this.appId = packageName;
        Intrinsics.checkNotNullExpressionValue(packageName, "appId");
        if (hVar.h(packageName)) {
            C();
        }
    }

    private final <T> T A(com.disney.wdpro.httpclient.authentication.model.h baseProfile, String authToken) throws IOException {
        return (T) this.userDataProvider.provideUserData(baseProfile, authToken);
    }

    private final void w(String storedSwid, String swid) throws AuthenticatorException {
        if (!Intrinsics.areEqual(storedSwid, swid)) {
            throw new AuthenticatorException("SWID mismatch");
        }
    }

    private final DisneyUser y() {
        DisneyUser disneyUserF = this.disneyAccountManager.f();
        if (disneyUserF == null) {
            return null;
        }
        if (disneyUserF.d()) {
            return disneyUserF;
        }
        logout();
        return this.disneyAccountManager.f();
    }

    private final String z(String requesterSwid, boolean requiresSecureScope) throws InterruptedException, OperationCanceledException, IOException, AuthenticatorException {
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
            new Handler(Looper.getMainLooper()).post(new b());
            Object obj = SIGNIN_LOCK;
            synchronized (obj) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Object");
                obj.wait();
                Unit unit = Unit.INSTANCE;
            }
            w(requesterSwid, getUserSwid());
            accessToken = getAccessToken();
        }
        this.previousCallRequiredSecureScope = false;
        queue.remove(Thread.currentThread());
        semaphore.release();
        return accessToken;
    }

    @Nullable
    public final com.disney.wdpro.httpclient.authentication.model.e B(@NotNull String clientId, @Nullable String jwtValue) throws JSONException, IOException, AuthenticatorException {
        com.disney.wdpro.httpclient.authentication.model.e eVarA;
        Intrinsics.checkNotNullParameter(clientId, DineCrashHelper.DINE_APP_CLIENT_ID);
        String strL = l(clientId, "com.disney.android.guest.refresh");
        if (strL == null) {
            return null;
        }
        try {
            eVarA = this.authenticationApiClient.a(this, clientId, strL, jwtValue);
        } catch (j0 e) {
            eVarA = (com.disney.wdpro.httpclient.authentication.model.e) e.getServiceError();
        }
        this.authenticationAnalyticsHelper.a(com.disney.wdpro.httpclient.a.EVENT_SERVICE_REQUEST, eVarA, true);
        return eVarA;
    }

    public void C() {
        this.disneyAccountManager.b(this.appId, this.clientId);
        q();
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public String a(@NotNull String clientId) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(clientId, DineCrashHelper.DINE_APP_CLIENT_ID);
        JSONObject jSONObjectB = this.authenticationApiClient.b(clientId);
        if (jSONObjectB == null) {
            return null;
        }
        DisneyToken disneyToken = new DisneyToken("com.disney.android.public", jSONObjectB.getString("access_token"), jSONObjectB.getString("expires_in"));
        this.disneyAccountManager.j(clientId, disneyToken);
        return disneyToken.getValue();
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public <T> T b() {
        DisneyUser disneyUserY = y();
        T t = disneyUserY != null ? (T) disneyUserY.a() : null;
        if (t == null) {
            return null;
        }
        return t;
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public com.disney.wdpro.httpclient.authentication.model.e c() throws JSONException, IOException, AuthenticatorException {
        return B(this.clientId, PEPCOM_JWT);
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    public void d(@Nullable String authTokenType) {
        this.disneyAccountManager.g(this.clientId);
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public String e() {
        return this.authenticationDataProvider.provideGuestData();
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public String f(@NotNull String jwtTokenName) throws NetworkErrorException, AuthenticatorException {
        Intrinsics.checkNotNullParameter(jwtTokenName, "jwtTokenName");
        String userSwid = getUserSwid();
        if (userSwid == null || getAccessToken() == null) {
            throw new AuthenticatorException("refreshJwtToken() requires a logged in user");
        }
        try {
            n<?> nVar = this.userDataProvider;
            String accessToken = getAccessToken();
            Intrinsics.checkNotNull(accessToken);
            String strRefreshJwtToken = nVar.refreshJwtToken(userSwid, accessToken, jwtTokenName);
            this.disneyAccountManager.n(jwtTokenName, strRefreshJwtToken);
            return strRefreshJwtToken;
        } catch (IOException e) {
            throw new NetworkErrorException(e);
        }
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    public void g(@Nullable String jwtTokenName, @Nullable String jwtToken) {
        h hVar = this.disneyAccountManager;
        Intrinsics.checkNotNull(jwtToken);
        hVar.n(jwtTokenName, jwtToken);
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public String getAccessToken() {
        return this.authenticationDataProvider.provideAccessToken();
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @NotNull
    public com.disney.wdpro.httpclient.authentication.model.g getTrustLevel() {
        return this.authenticationDataProvider.provideTrustLevel();
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public String getUserSwid() {
        return this.authenticationDataProvider.provideUserSwid();
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @NotNull
    public com.disney.wdpro.httpclient.authentication.model.a h() throws IOException {
        com.disney.wdpro.httpclient.authentication.model.a aVarP;
        String accessToken = getAccessToken();
        if (accessToken != null) {
            if (accessToken.length() <= 0) {
                accessToken = null;
            }
            if (accessToken != null && (aVarP = p(accessToken)) != null) {
                return aVarP;
            }
        }
        return new com.disney.wdpro.httpclient.authentication.model.a(null, com.disney.wdpro.httpclient.authentication.model.a.MISSING_TOKEN_ERROR);
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public String i(@NotNull String authTokenType, @Nullable String requesterSwid, boolean requiresSecureScope) throws AuthenticatorException {
        Intrinsics.checkNotNullParameter(authTokenType, "authTokenType");
        if (t()) {
            return null;
        }
        try {
            String strL = l(this.clientId, authTokenType);
            if (strL != null) {
                String str = requiresSecureScope ? null : strL;
                if (str != null) {
                    return str;
                }
            }
            int iHashCode = authTokenType.hashCode();
            if (iHashCode != -2019520052) {
                if (iHashCode != 1378905531) {
                    if (iHashCode == 2076953845 && authTokenType.equals("com.disney.android.public")) {
                        String strD = this.disneyAccountManager.d(this.clientId, authTokenType);
                        return strD == null ? a(this.clientId) : strD;
                    }
                } else if (authTokenType.equals("com.disney.android.jwt")) {
                    return j("async-messaging");
                }
            } else if (authTokenType.equals("com.disney.android.guest")) {
                return z(requesterSwid, requiresSecureScope);
            }
            return getAccessToken();
        } catch (InterruptedException e) {
            throw new j("Interrupted while getting the auth token. User must've canceled the SignIn", e);
        } catch (Exception e2) {
            throw new AuthenticatorException("Auth Failure", e2);
        }
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    public boolean isUserAuthenticated() {
        if (!this.authenticationDataProvider.isUserLoggedIn()) {
            return false;
        }
        DisneyUser disneyUserF = this.disneyAccountManager.f();
        return (disneyUserF != null ? disneyUserF.a() : null) != null;
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public String j(@NotNull String jwtTokenName) {
        Intrinsics.checkNotNullParameter(jwtTokenName, "jwtTokenName");
        return this.disneyAccountManager.e(jwtTokenName);
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public <T> T k(@Nullable T data) {
        return (T) this.disneyAccountManager.k(data);
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public String l(@NotNull String clientId, @NotNull String authTokenType) {
        Intrinsics.checkNotNullParameter(clientId, DineCrashHelper.DINE_APP_CLIENT_ID);
        Intrinsics.checkNotNullParameter(authTokenType, "authTokenType");
        int iHashCode = authTokenType.hashCode();
        if (iHashCode != -2019520052) {
            if (iHashCode != -1137661767) {
                if (iHashCode == 2076953845 && authTokenType.equals("com.disney.android.public")) {
                    return this.disneyAccountManager.i(clientId, authTokenType);
                }
            } else if (authTokenType.equals("com.disney.android.guest.refresh")) {
                return this.authenticationDataProvider.provideRefreshToken();
            }
        } else if (authTokenType.equals("com.disney.android.guest")) {
            return getAccessToken();
        }
        return this.disneyAccountManager.i(clientId, authTokenType);
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    public void logout() {
        this.disneyAccountManager.a();
        q();
        this.authenticationAnalyticsHelper.a(com.disney.wdpro.httpclient.a.EVENT_USER_SIGN_OUT, null, false);
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public String m() {
        DisneyUser disneyUserF = this.disneyAccountManager.f();
        if (disneyUserF != null) {
            return disneyUserF.getEmail();
        }
        return null;
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public String n() {
        return this.authenticationDataProvider.provideAuthZJwtToken();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public <T> T o(@Nullable com.disney.wdpro.httpclient.authentication.model.h baseProfile) throws IOException, AuthenticatorException {
        String userSwid = getUserSwid();
        if (userSwid == null || baseProfile == null) {
            throw new AuthenticatorException();
        }
        w(userSwid, baseProfile.getSwid());
        try {
            String accessToken = getAccessToken();
            Intrinsics.checkNotNull(accessToken);
            return (T) k(A(baseProfile, accessToken));
        } catch (j unused) {
            throw new AuthenticatorException();
        }
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    @Nullable
    public com.disney.wdpro.httpclient.authentication.model.a p(@Nullable String accessToken) throws IOException {
        if (accessToken != null) {
            return this.authenticationDataProvider.provideAccessTokenStatus(accessToken);
        }
        return null;
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    public void q() {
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

    @Override // com.disney.wdpro.httpclient.authentication.f
    public <T> void r(@Nullable String swid, @Nullable String email, @Nullable T data) {
        this.disneyAccountManager.m(swid, email, data);
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    public void s(@NotNull String applicationId) {
        com.disney.wdpro.httpclient.authentication.model.b bVarA;
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        com.disney.wdpro.httpclient.authentication.model.c cVarX = x();
        if (cVarX == null || (bVarA = cVarX.a(applicationId)) == null) {
            return;
        }
        this.disneyAccountManager.b(bVarA.getId(), bVarA.getClientId());
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    public boolean t() {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.authentication.f
    public void u() {
        Object obj = SIGNIN_LOCK;
        synchronized (obj) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Object");
            obj.notify();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Nullable
    public com.disney.wdpro.httpclient.authentication.model.c x() {
        return this.disneyAccountManager.c();
    }
}
