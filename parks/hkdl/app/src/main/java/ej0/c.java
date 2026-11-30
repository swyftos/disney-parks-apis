package ej0;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.api.auth.UserVerificationProvider;
import com.salesforce.android.smi.network.api.auth.UserVerificationToken;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.remote.internal.dto.request.unauthenticated.UnauthenticatedRenewTokenRequest;
import com.salesforce.android.smi.remote.internal.dto.request.unauthenticated.UnauthenticatedTokenRequest;
import com.salesforce.android.smi.remote.internal.dto.request.userVerification.UserVerificationAuthTokenRequest;
import com.salesforce.android.smi.remote.internal.dto.response.AuthenticatedTokenResponse;
import com.salesforce.android.smi.remote.internal.dto.response.UnauthenticatedTokenResponse;
import io.jsonwebtoken.Claims;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 .2\u00020\u0001:\u0001aBI\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u001a2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0019\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u001aH\u0082@¢\u0006\u0004\b\u001d\u0010\u0013J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u001a2\u0006\u0010\u0015\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00110\u001a2\b\b\u0002\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b\"\u0010#J\u0018\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$H\u0082@¢\u0006\u0004\b&\u0010'J\u0018\u0010)\u001a\u00020\u00112\u0006\u0010%\u001a\u00020(H\u0082@¢\u0006\u0004\b)\u0010*J*\u0010.\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00042\b\b\u0002\u0010-\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u0002002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0007H\u0086@¢\u0006\u0004\b3\u0010\u0013J\u0018\u00105\u001a\u0002042\u0006\u0010,\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b5\u00106J \u00107\u001a\b\u0012\u0004\u0012\u00020\u00110\u001a2\b\b\u0002\u0010\u0019\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b7\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010:R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010:R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010:R\u001c\u0010F\u001a\n C*\u0004\u0018\u00010B0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010HR\u001c\u0010L\u001a\n C*\u0004\u0018\u00010J0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010KR(\u0010R\u001a\u0004\u0018\u00010\u00112\b\u0010M\u001a\u0004\u0018\u00010\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR$\u0010Y\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bT\u0010V\"\u0004\bW\u0010XR\"\u0010\\\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0006\u0012\u0004\u0018\u00010S0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010[R\u0017\u0010`\u001a\u00020]8\u0006¢\u0006\f\n\u0004\b&\u0010^\u001a\u0004\bN\u0010_¨\u0006b"}, d2 = {"Lej0/c;", "Ldj0/a;", "Ljava/net/URL;", "baseUrl", "", "organizationId", "developerName", "", "isUserVerificationRequired", "Laj0/h;", "installInfo", "Lxh0/a;", "authorizationStore", "clientType", "clientName", "<init>", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;ZLaj0/h;Lxh0/a;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "auth", "w", "(Lcom/salesforce/android/smi/network/data/domain/auth/Auth;)Z", "currentAuth", "force", "Lcom/salesforce/android/smi/common/api/Result;", "p", "(Lcom/salesforce/android/smi/network/data/domain/auth/Auth;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "A", "(Lcom/salesforce/android/smi/network/data/domain/auth/Auth;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider$ChallengeReason;", "reason", "l", "(Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider$ChallengeReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/remote/internal/dto/response/UnauthenticatedTokenResponse;", "tokens", "t", "(Lcom/salesforce/android/smi/remote/internal/dto/response/UnauthenticatedTokenResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/remote/internal/dto/response/AuthenticatedTokenResponse;", "s", "(Lcom/salesforce/android/smi/remote/internal/dto/response/AuthenticatedTokenResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "accessToken", "lastEventId", "isTokenPersisted", "u", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "B", "(Lcom/salesforce/android/smi/network/data/domain/auth/Auth;)V", "x", "", "C", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "Ljava/lang/String;", "h", "i", "Z", "j", "Laj0/h;", "k", "Lxh0/a;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "n", "Ljava/util/logging/Logger;", "logger", "Lrn0/a;", "Lrn0/a;", "mutex", "Lej0/a;", "Lej0/a;", "api", "value", "q", "Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "getAuthCache", "()Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "authCache", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;", "r", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;", "()Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;", "setUserVerificationProvider", "(Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;)V", "userVerificationProvider", "Lqh0/j;", "Lqh0/j;", "userVerificationProviderThrottled", "Lej0/b;", "Lej0/b;", "()Lej0/b;", "authorizationInterceptor", "a", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAuthorizationService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthorizationService.kt\ncom/salesforce/android/smi/remote/internal/api/authorization/AuthorizationService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,351:1\n1#2:352\n116#3,11:353\n*S KotlinDebug\n*F\n+ 1 AuthorizationService.kt\ncom/salesforce/android/smi/remote/internal/api/authorization/AuthorizationService\n*L\n90#1:353,11\n*E\n"})
public final class c extends dj0.a {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String v;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String organizationId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final String developerName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final boolean isUserVerificationRequired;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final aj0.h installInfo;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final xh0.a authorizationStore;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final String clientType;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final String clientName;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final rn0.a mutex;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final a api;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private volatile Auth authCache;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private UserVerificationProvider userVerificationProvider;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final kn0.j<Unit, UserVerificationProvider> userVerificationProviderThrottled;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final ej0.b authorizationInterceptor;

    /* JADX INFO: renamed from: ej0.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lej0/c$a;", "", "<init>", "()V", "Ljava/net/URL;", "baseUrl", "", "organizationId", "developerName", "", "isAuthenticated", "Laj0/h;", "installInfo", "Lxh0/a;", "authorizationStore", "clientType", "clientName", "Lej0/c;", "a", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;ZLaj0/h;Lxh0/a;Ljava/lang/String;Ljava/lang/String;)Lej0/c;", "AUTH_HEADER_BEARER_PREFIX", "Ljava/lang/String;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(URL baseUrl, String organizationId, String developerName, boolean isAuthenticated, aj0.h installInfo, xh0.a authorizationStore, String clientType, String clientName) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Intrinsics.checkNotNullParameter(organizationId, "organizationId");
            Intrinsics.checkNotNullParameter(developerName, "developerName");
            Intrinsics.checkNotNullParameter(installInfo, "installInfo");
            Intrinsics.checkNotNullParameter(authorizationStore, "authorizationStore");
            Intrinsics.checkNotNullParameter(clientType, "clientType");
            Intrinsics.checkNotNullParameter(clientName, "clientName");
            return new c(baseUrl, organizationId, developerName, isAuthenticated, installInfo, authorizationStore, clientType, clientName, null);
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[UserVerificationToken.UserVerificationType.values().length];
            try {
                iArr[UserVerificationToken.UserVerificationType.JWT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UserVerificationToken.UserVerificationType.Passthrough.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: ej0.c$c, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationService", f = "AuthorizationService.kt", i = {0, 1, 2, 3, 4}, l = {238, 238, 255, 264, 269, 281}, m = "authenticatedFetchTokens", n = {"reason", "reason", "reason", "reason", "reason"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"}, v = 1)
    static final class C0011c extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        C0011c(Continuation<? super C0011c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return c.this.l(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationService", f = "AuthorizationService.kt", i = {0, 0, 1, 1, 2, 3}, l = {357, 92, 98, 106}, m = "authorization", n = {"$this$withLock_u24default$iv", "force", "$this$withLock_u24default$iv", "force", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "Z$0", "L$0", "Z$0", "L$0", "L$0"}, v = 1)
    static final class d extends ContinuationImpl {
        boolean j;
        Object k;
        /* synthetic */ Object l;
        int n;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return c.this.m(false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationService", f = "AuthorizationService.kt", i = {0}, l = {292}, m = "handleTokensResponse", n = {"auth"}, s = {"L$0"}, v = 1)
    static final class e extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return c.this.t(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationService", f = "AuthorizationService.kt", i = {0}, l = {312}, m = "handleTokensResponse", n = {"auth"}, s = {"L$0"}, v = 1)
    static final class f extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return c.this.u(null, null, false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationService", f = "AuthorizationService.kt", i = {}, l = {65}, m = "persistToken", n = {}, s = {}, v = 1)
    static final class g extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return c.this.x(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationService", f = "AuthorizationService.kt", i = {}, l = {71}, m = "readAuth", n = {}, s = {}, v = 1)
    static final class h extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return c.this.y(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationService", f = "AuthorizationService.kt", i = {}, l = {191, 200}, m = "unauthenticatedFetchTokens", n = {}, s = {}, v = 1)
    static final class i extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return c.this.z(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationService", f = "AuthorizationService.kt", i = {}, l = {218, 227}, m = "unauthenticatedRenewTokens", n = {}, s = {}, v = 1)
    static final class j extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return c.this.A(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationService", f = "AuthorizationService.kt", i = {0}, l = {81}, m = "updateLastEventId", n = {"lastEventId"}, s = {"L$0"}, v = 1)
    static final class k extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        k(Continuation<? super k> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return c.this.C(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationService$userVerificationProviderThrottled$1", f = "AuthorizationService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<Unit, Continuation<? super Result<? extends UserVerificationProvider>>, Object> {
        int j;

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new l(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new Result.Success(c.this.getUserVerificationProvider());
        }

        public final Object invoke(Unit unit, Continuation<? super Result<? extends UserVerificationProvider>> continuation) {
            return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        String simpleName = c.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        v = simpleName;
    }

    public /* synthetic */ c(URL url, String str, String str2, boolean z, aj0.h hVar, xh0.a aVar, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
        this(url, str, str2, z, hVar, aVar, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        if (r1 == r2) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(Auth auth, Continuation<? super Result<Auth>> continuation) {
        j jVar;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i2 = jVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.l = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        j jVar2 = jVar;
        Object objB = jVar2.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar2.l;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    ResultKt.throwOnFailure(objB);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objB);
                }
                return new Result.Success(objB);
            }
            ResultKt.throwOnFailure(objB);
            this.logger.log(Level.INFO, "Renewing unauthenticated tokens");
            UnauthenticatedRenewTokenRequest unauthenticatedRenewTokenRequest = new UnauthenticatedRenewTokenRequest(auth.getRawJwt(), auth.getRefreshToken(), this.installInfo.getDeviceId(), this.installInfo.getCapabilitiesVersion(), this.clientType);
            a aVar = this.api;
            String appName = this.installInfo.getAppName();
            String strA = this.installInfo.a();
            String strD = this.installInfo.d();
            String strE = this.installInfo.e();
            String strC = this.installInfo.c();
            String str = this.clientName;
            jVar2.l = 1;
            objB = aVar.b(unauthenticatedRenewTokenRequest, appName, strA, strD, strE, strC, str, jVar2);
            if (objB == coroutine_suspended) {
            }
            return coroutine_suspended;
            jVar2.l = 2;
            objB = t((UnauthenticatedTokenResponse) objB, jVar2);
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    private final void B(Auth auth) {
        String subject;
        Claims claims;
        synchronized (this) {
            try {
                this.authCache = auth;
                CoreParticipant.Companion companion = CoreParticipant.INSTANCE;
                Auth auth2 = this.authCache;
                if (auth2 == null || (claims = auth2.getClaims()) == null || (subject = claims.getSubject()) == null) {
                    subject = CoreParticipant.SUBJECT_ID_PLACEHOLDER;
                }
                companion.setLocalSubject(subject);
                this.logger.log(Level.INFO, "Cache updated - " + auth);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[PHI: r0 r3
  0x0062: PHI (r0v20 java.lang.Object) = (r0v18 java.lang.Object), (r0v1 java.lang.Object) binds: [B:41:0x0094, B:26:0x005f] A[DONT_GENERATE, DONT_INLINE]
  0x0062: PHI (r3v16 com.salesforce.android.smi.network.api.auth.UserVerificationProvider$ChallengeReason) = 
  (r3v12 com.salesforce.android.smi.network.api.auth.UserVerificationProvider$ChallengeReason)
  (r3v25 com.salesforce.android.smi.network.api.auth.UserVerificationProvider$ChallengeReason)
 binds: [B:41:0x0094, B:26:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x008c A[Catch: HttpException -> 0x0043, Exception -> 0x015a, TRY_LEAVE, TryCatch #1 {HttpException -> 0x0043, blocks: (B:15:0x003d, B:20:0x004b, B:23:0x0055, B:26:0x005f, B:29:0x0068, B:38:0x0082, B:40:0x008c), top: B:95:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:46:0x009e A[Catch: HttpException -> 0x00c9, Exception -> 0x015a, TryCatch #2 {Exception -> 0x015a, blocks: (B:15:0x003d, B:52:0x00c3, B:20:0x004b, B:64:0x013f, B:23:0x0055, B:61:0x0131, B:26:0x005f, B:43:0x0098, B:67:0x0146, B:46:0x009e, B:49:0x00ae, B:56:0x00cc, B:57:0x00d1, B:58:0x00d2, B:29:0x0068, B:38:0x0082, B:40:0x008c, B:32:0x006f, B:34:0x0075), top: B:95:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae A[Catch: HttpException -> 0x00c9, Exception -> 0x015a, TryCatch #2 {Exception -> 0x015a, blocks: (B:15:0x003d, B:52:0x00c3, B:20:0x004b, B:64:0x013f, B:23:0x0055, B:61:0x0131, B:26:0x005f, B:43:0x0098, B:67:0x0146, B:46:0x009e, B:49:0x00ae, B:56:0x00cc, B:57:0x00d1, B:58:0x00d2, B:29:0x0068, B:38:0x0082, B:40:0x008c, B:32:0x006f, B:34:0x0075), top: B:95:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cc A[Catch: HttpException -> 0x00c9, Exception -> 0x015a, TryCatch #2 {Exception -> 0x015a, blocks: (B:15:0x003d, B:52:0x00c3, B:20:0x004b, B:64:0x013f, B:23:0x0055, B:61:0x0131, B:26:0x005f, B:43:0x0098, B:67:0x0146, B:46:0x009e, B:49:0x00ae, B:56:0x00cc, B:57:0x00d1, B:58:0x00d2, B:29:0x0068, B:38:0x0082, B:40:0x008c, B:32:0x006f, B:34:0x0075), top: B:95:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d2 A[Catch: HttpException -> 0x00c9, Exception -> 0x015a, TryCatch #2 {Exception -> 0x015a, blocks: (B:15:0x003d, B:52:0x00c3, B:20:0x004b, B:64:0x013f, B:23:0x0055, B:61:0x0131, B:26:0x005f, B:43:0x0098, B:67:0x0146, B:46:0x009e, B:49:0x00ae, B:56:0x00cc, B:57:0x00d1, B:58:0x00d2, B:29:0x0068, B:38:0x0082, B:40:0x008c, B:32:0x006f, B:34:0x0075), top: B:95:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x012f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0131 A[Catch: HttpException -> 0x00c9, Exception -> 0x015a, PHI: r0 r15
  0x0131: PHI (r0v33 java.lang.Object) = (r0v29 java.lang.Object), (r0v1 java.lang.Object) binds: [B:59:0x012d, B:24:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x0131: PHI (r15v5 com.salesforce.android.smi.network.api.auth.UserVerificationProvider$ChallengeReason) = 
  (r15v7 com.salesforce.android.smi.network.api.auth.UserVerificationProvider$ChallengeReason)
  (r15v6 com.salesforce.android.smi.network.api.auth.UserVerificationProvider$ChallengeReason)
 binds: [B:59:0x012d, B:24:0x0058] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {Exception -> 0x015a, blocks: (B:15:0x003d, B:52:0x00c3, B:20:0x004b, B:64:0x013f, B:23:0x0055, B:61:0x0131, B:26:0x005f, B:43:0x0098, B:67:0x0146, B:46:0x009e, B:49:0x00ae, B:56:0x00cc, B:57:0x00d1, B:58:0x00d2, B:29:0x0068, B:38:0x0082, B:40:0x008c, B:32:0x006f, B:34:0x0075), top: B:95:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x013e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0145  */
    /* JADX WARN: Code duplicated, block: B:77:0x0168  */
    /* JADX WARN: Code duplicated, block: B:78:0x016d  */
    /* JADX WARN: Code duplicated, block: B:84:0x017f  */
    /* JADX WARN: Code duplicated, block: B:87:0x018d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:91:0x019d  */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0196, code lost:
    
        if (r0 == r2) goto L89;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(UserVerificationProvider.ChallengeReason challengeReason, Continuation<? super Result<Auth>> continuation) throws NoWhenBranchMatchedException {
        C0011c c0011c;
        UserVerificationProvider.ChallengeReason challengeReason2;
        Response response;
        ResponseBody responseBodyErrorBody;
        String strA;
        UserVerificationProvider.ChallengeReason challengeReason3;
        UserVerificationProvider.ChallengeReason challengeReason4;
        UserVerificationProvider.ChallengeReason challengeReason5;
        UserVerificationProvider userVerificationProvider;
        UserVerificationProvider.ChallengeReason challengeReason6;
        UserVerificationToken userVerificationToken;
        int i2;
        UserVerificationProvider.ChallengeReason challengeReason7;
        if (continuation instanceof C0011c) {
            c0011c = (C0011c) continuation;
            int i3 = c0011c.m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0011c.m = i3 - Integer.MIN_VALUE;
            } else {
                c0011c = new C0011c(continuation);
            }
        } else {
            c0011c = new C0011c(continuation);
        }
        C0011c c0011c2 = c0011c;
        Object objL = c0011c2.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r3 = c0011c2.m;
        try {
            try {
                switch (r3) {
                    case 0:
                        ResultKt.throwOnFailure(objL);
                        try {
                            kn0.j<Unit, UserVerificationProvider> jVar = this.userVerificationProviderThrottled;
                            Unit unit = Unit.INSTANCE;
                            challengeReason4 = challengeReason;
                            try {
                                c0011c2.j = challengeReason4;
                                c0011c2.m = 1;
                                objL = jVar.c(unit, c0011c2);
                                if (objL != coroutine_suspended) {
                                    challengeReason5 = challengeReason4;
                                    userVerificationProvider = (UserVerificationProvider) com.salesforce.android.smi.common.api.ResultKt.getData((Result) objL);
                                    if (userVerificationProvider != null) {
                                        c0011c2.j = challengeReason5;
                                        c0011c2.m = 2;
                                        objL = userVerificationProvider.userVerificationChallenge(challengeReason5, c0011c2);
                                        if (objL != coroutine_suspended) {
                                            challengeReason6 = challengeReason5;
                                            try {
                                                userVerificationToken = (UserVerificationToken) objL;
                                                if (userVerificationToken == null) {
                                                    i2 = b.a[userVerificationToken.getUserVerificationType().ordinal()];
                                                    if (i2 != 1) {
                                                        if (i2 != 2) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        String customerIdentityToken = userVerificationToken.getCustomerIdentityToken();
                                                        String lastEventId = userVerificationToken.getLastEventId();
                                                        c0011c2.j = challengeReason6;
                                                        c0011c2.m = 5;
                                                        objL = u(customerIdentityToken, lastEventId, false, c0011c2);
                                                        if (objL == coroutine_suspended) {
                                                        }
                                                        return new Result.Success(objL);
                                                    }
                                                    this.logger.log(Level.INFO, "Fetching authenticated tokens");
                                                    UserVerificationAuthTokenRequest userVerificationAuthTokenRequest = new UserVerificationAuthTokenRequest(this.organizationId, this.developerName, this.installInfo.getDeviceId(), this.installInfo.getCapabilitiesVersion(), this.clientType, userVerificationToken.getUserVerificationType(), userVerificationToken.getCustomerIdentityToken());
                                                    a aVar = this.api;
                                                    String appName = this.installInfo.getAppName();
                                                    String strA2 = this.installInfo.a();
                                                    String strD = this.installInfo.d();
                                                    String strE = this.installInfo.e();
                                                    String strC = this.installInfo.c();
                                                    String str = this.clientName;
                                                    c0011c2.j = challengeReason6;
                                                    c0011c2.m = 3;
                                                    objL = aVar.a(userVerificationAuthTokenRequest, appName, strA2, strD, strE, strC, str, c0011c2);
                                                    if (objL != coroutine_suspended) {
                                                        challengeReason7 = challengeReason6;
                                                        c0011c2.j = challengeReason7;
                                                        c0011c2.m = 4;
                                                        objL = s((AuthenticatedTokenResponse) objL, c0011c2);
                                                        if (objL == coroutine_suspended) {
                                                        }
                                                        return new Result.Success(objL);
                                                    }
                                                    challengeReason7 = challengeReason6;
                                                }
                                            } catch (HttpException e2) {
                                                e = e2;
                                                challengeReason2 = challengeReason6;
                                                response = e.response();
                                                if (response != null) {
                                                    responseBodyErrorBody = response.errorBody();
                                                } else {
                                                    responseBodyErrorBody = null;
                                                }
                                                strA = a(responseBodyErrorBody);
                                                if (strA == null) {
                                                    challengeReason3 = UserVerificationProvider.ChallengeReason.MALFORMED;
                                                } else {
                                                    challengeReason3 = UserVerificationProvider.ChallengeReason.MALFORMED;
                                                }
                                                if (challengeReason2.getValue() <= UserVerificationProvider.ChallengeReason.RENEW.getValue()) {
                                                    return new Result.Error(e);
                                                }
                                                c0011c2.j = null;
                                                c0011c2.m = 6;
                                                objL = l(challengeReason3, c0011c2);
                                                break;
                                            }
                                        }
                                    }
                                    return new Result.Error(new Exception("Missing mandatory authorization provider when isUserVerificationRequired: true"));
                                }
                            } catch (HttpException e3) {
                                e = e3;
                                challengeReason2 = challengeReason4;
                                response = e.response();
                                if (response != null) {
                                    responseBodyErrorBody = response.errorBody();
                                } else {
                                    responseBodyErrorBody = null;
                                }
                                strA = a(responseBodyErrorBody);
                                if (strA == null && StringsKt.contains$default(strA, "expired", false, 2, (Object) null)) {
                                    challengeReason3 = UserVerificationProvider.ChallengeReason.EXPIRED;
                                } else {
                                    challengeReason3 = UserVerificationProvider.ChallengeReason.MALFORMED;
                                }
                                if (challengeReason2.getValue() <= UserVerificationProvider.ChallengeReason.RENEW.getValue()) {
                                    return new Result.Error(e);
                                }
                                c0011c2.j = null;
                                c0011c2.m = 6;
                                objL = l(challengeReason3, c0011c2);
                            }
                            break;
                        } catch (HttpException e4) {
                            e = e4;
                            challengeReason4 = challengeReason;
                        }
                        return coroutine_suspended;
                    case 1:
                        challengeReason5 = (UserVerificationProvider.ChallengeReason) c0011c2.j;
                        ResultKt.throwOnFailure(objL);
                        userVerificationProvider = (UserVerificationProvider) com.salesforce.android.smi.common.api.ResultKt.getData((Result) objL);
                        if (userVerificationProvider != null) {
                            c0011c2.j = challengeReason5;
                            c0011c2.m = 2;
                            objL = userVerificationProvider.userVerificationChallenge(challengeReason5, c0011c2);
                            if (objL != coroutine_suspended) {
                                challengeReason6 = challengeReason5;
                                userVerificationToken = (UserVerificationToken) objL;
                                if (userVerificationToken == null) {
                                    i2 = b.a[userVerificationToken.getUserVerificationType().ordinal()];
                                    if (i2 != 1) {
                                        if (i2 != 2) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        String customerIdentityToken2 = userVerificationToken.getCustomerIdentityToken();
                                        String lastEventId2 = userVerificationToken.getLastEventId();
                                        c0011c2.j = challengeReason6;
                                        c0011c2.m = 5;
                                        objL = u(customerIdentityToken2, lastEventId2, false, c0011c2);
                                        if (objL == coroutine_suspended) {
                                        }
                                        return new Result.Success(objL);
                                    }
                                    this.logger.log(Level.INFO, "Fetching authenticated tokens");
                                    UserVerificationAuthTokenRequest userVerificationAuthTokenRequest2 = new UserVerificationAuthTokenRequest(this.organizationId, this.developerName, this.installInfo.getDeviceId(), this.installInfo.getCapabilitiesVersion(), this.clientType, userVerificationToken.getUserVerificationType(), userVerificationToken.getCustomerIdentityToken());
                                    a aVar2 = this.api;
                                    String appName2 = this.installInfo.getAppName();
                                    String strA3 = this.installInfo.a();
                                    String strD2 = this.installInfo.d();
                                    String strE2 = this.installInfo.e();
                                    String strC2 = this.installInfo.c();
                                    String str2 = this.clientName;
                                    c0011c2.j = challengeReason6;
                                    c0011c2.m = 3;
                                    objL = aVar2.a(userVerificationAuthTokenRequest2, appName2, strA3, strD2, strE2, strC2, str2, c0011c2);
                                    if (objL != coroutine_suspended) {
                                        challengeReason7 = challengeReason6;
                                        c0011c2.j = challengeReason7;
                                        c0011c2.m = 4;
                                        objL = s((AuthenticatedTokenResponse) objL, c0011c2);
                                        if (objL == coroutine_suspended) {
                                        }
                                        return new Result.Success(objL);
                                    }
                                    challengeReason7 = challengeReason6;
                                }
                            }
                            return coroutine_suspended;
                        }
                        return new Result.Error(new Exception("Missing mandatory authorization provider when isUserVerificationRequired: true"));
                    case 2:
                        challengeReason5 = (UserVerificationProvider.ChallengeReason) c0011c2.j;
                        ResultKt.throwOnFailure(objL);
                        challengeReason6 = challengeReason5;
                        userVerificationToken = (UserVerificationToken) objL;
                        if (userVerificationToken == null) {
                            return new Result.Error(new Exception("Missing mandatory authorization provider when isUserVerificationRequired: true"));
                        }
                        i2 = b.a[userVerificationToken.getUserVerificationType().ordinal()];
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String customerIdentityToken3 = userVerificationToken.getCustomerIdentityToken();
                            String lastEventId3 = userVerificationToken.getLastEventId();
                            c0011c2.j = challengeReason6;
                            c0011c2.m = 5;
                            objL = u(customerIdentityToken3, lastEventId3, false, c0011c2);
                            if (objL == coroutine_suspended) {
                            }
                            return new Result.Success(objL);
                        }
                        this.logger.log(Level.INFO, "Fetching authenticated tokens");
                        UserVerificationAuthTokenRequest userVerificationAuthTokenRequest3 = new UserVerificationAuthTokenRequest(this.organizationId, this.developerName, this.installInfo.getDeviceId(), this.installInfo.getCapabilitiesVersion(), this.clientType, userVerificationToken.getUserVerificationType(), userVerificationToken.getCustomerIdentityToken());
                        a aVar3 = this.api;
                        String appName3 = this.installInfo.getAppName();
                        String strA4 = this.installInfo.a();
                        String strD3 = this.installInfo.d();
                        String strE3 = this.installInfo.e();
                        String strC3 = this.installInfo.c();
                        String str3 = this.clientName;
                        c0011c2.j = challengeReason6;
                        c0011c2.m = 3;
                        objL = aVar3.a(userVerificationAuthTokenRequest3, appName3, strA4, strD3, strE3, strC3, str3, c0011c2);
                        if (objL != coroutine_suspended) {
                            challengeReason7 = challengeReason6;
                            c0011c2.j = challengeReason7;
                            c0011c2.m = 4;
                            objL = s((AuthenticatedTokenResponse) objL, c0011c2);
                            if (objL == coroutine_suspended) {
                            }
                            return new Result.Success(objL);
                        }
                        challengeReason7 = challengeReason6;
                        return coroutine_suspended;
                    case 3:
                        UserVerificationProvider.ChallengeReason challengeReason8 = (UserVerificationProvider.ChallengeReason) c0011c2.j;
                        ResultKt.throwOnFailure(objL);
                        challengeReason7 = challengeReason8;
                        challengeReason7 = challengeReason6;
                        c0011c2.j = challengeReason7;
                        c0011c2.m = 4;
                        objL = s((AuthenticatedTokenResponse) objL, c0011c2);
                        if (objL == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return new Result.Success(objL);
                    case 4:
                        ResultKt.throwOnFailure(objL);
                        return new Result.Success(objL);
                    case 5:
                        ResultKt.throwOnFailure(objL);
                        return new Result.Success(objL);
                    case 6:
                        ResultKt.throwOnFailure(objL);
                        return (Result) objL;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (HttpException e5) {
                e = e5;
                challengeReason2 = r3;
            }
        } catch (Exception e6) {
            return new Result.Error(e6);
        }
    }

    public static /* synthetic */ Object n(c cVar, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        return cVar.m(z, continuation);
    }

    private final Object o(Continuation<? super Auth> continuation) {
        Auth auth = this.authCache;
        return auth == null ? y(continuation) : auth;
    }

    private final Object p(Auth auth, boolean z, Continuation<? super Result<Auth>> continuation) {
        Logger logger = this.logger;
        Level level = Level.INFO;
        logger.log(level, "fetchOrRenewAuthorization(force=" + z + ", authenticated=" + this.isUserVerificationRequired + ", hasAuth=" + (auth != null) + ")");
        if (!this.isUserVerificationRequired) {
            if (auth == null) {
                this.logger.log(level, "unauthenticatedFetchTokens()");
                return z(continuation);
            }
            this.logger.log(level, "unauthenticatedRenewTokens()");
            return A(auth, continuation);
        }
        UserVerificationProvider.ChallengeReason challengeReason = (z || (auth != null && auth.isExpired())) ? UserVerificationProvider.ChallengeReason.RENEW : UserVerificationProvider.ChallengeReason.INITIAL;
        this.logger.log(level, "authenticatedFetchTokens(reason=" + challengeReason + ")");
        return l(challengeReason, continuation);
    }

    private final Object s(AuthenticatedTokenResponse authenticatedTokenResponse, Continuation<? super Auth> continuation) {
        return v(this, authenticatedTokenResponse.getAccessToken(), authenticatedTokenResponse.getLastEventId(), false, continuation, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(UnauthenticatedTokenResponse unauthenticatedTokenResponse, Continuation<? super Auth> continuation) {
        e eVar;
        Auth jwt$default;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.m = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object obj = eVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            jwt$default = Auth.Companion.parseJwt$default(Auth.INSTANCE, unauthenticatedTokenResponse.getAccessToken(), unauthenticatedTokenResponse.getRefreshToken(), unauthenticatedTokenResponse.getLastEventId(), this.isUserVerificationRequired, false, 16, null);
            xh0.a aVar = this.authorizationStore;
            eVar.j = jwt$default;
            eVar.m = 1;
            if (aVar.b(jwt$default, eVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jwt$default = (Auth) eVar.j;
            ResultKt.throwOnFailure(obj);
        }
        B(jwt$default);
        return jwt$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(String str, String str2, boolean z, Continuation<? super Auth> continuation) throws Exception {
        f fVar;
        Auth jwt;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.m = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj = fVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            jwt = Auth.INSTANCE.parseJwt(str, "", str2, this.isUserVerificationRequired, z);
            if (z) {
                xh0.a aVar = this.authorizationStore;
                fVar.j = jwt;
                fVar.m = 1;
                if (aVar.b(jwt, fVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jwt = (Auth) fVar.j;
            ResultKt.throwOnFailure(obj);
        }
        B(jwt);
        return jwt;
    }

    static /* synthetic */ Object v(c cVar, String str, String str2, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        return cVar.u(str, str2, z, continuation);
    }

    private final boolean w(Auth auth) {
        boolean zIsVersionEqual = auth.isVersionEqual(this.installInfo.getCapabilitiesVersion());
        boolean zIsExpired = auth.isExpired();
        boolean z = zIsVersionEqual && !(this.isUserVerificationRequired && zIsExpired);
        this.logger.log(Level.INFO, "isAuthValid=" + z + " (versionMatch=" + zIsVersionEqual + ", expired=" + zIsExpired + ", userVerificationRequired=" + this.isUserVerificationRequired + ")");
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(Continuation<? super Auth> continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i2 = hVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.l = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objC = hVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.l;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objC);
                xh0.a aVar = this.authorizationStore;
                boolean z = this.isUserVerificationRequired;
                hVar.l = 1;
                objC = aVar.c(z, hVar);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objC);
            }
            B((Auth) objC);
            return (Auth) objC;
        } catch (Exception e2) {
            this.logger.log(Level.WARNING, e2.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0097, code lost:
    
        if (r1 == r2) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(Continuation<? super Result<Auth>> continuation) {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.l = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        i iVar2 = iVar;
        Object objC = iVar2.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar2.l;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    ResultKt.throwOnFailure(objC);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objC);
                }
                return new Result.Success(objC);
            }
            ResultKt.throwOnFailure(objC);
            this.logger.log(Level.INFO, "Fetching unauthenticated tokens");
            UnauthenticatedTokenRequest unauthenticatedTokenRequest = new UnauthenticatedTokenRequest(this.organizationId, this.developerName, this.installInfo.getDeviceId(), this.installInfo.getCapabilitiesVersion(), this.clientType);
            a aVar = this.api;
            String appName = this.installInfo.getAppName();
            String strA = this.installInfo.a();
            String strD = this.installInfo.d();
            String strE = this.installInfo.e();
            String strC = this.installInfo.c();
            String str = this.clientName;
            iVar2.l = 1;
            objC = aVar.c(unauthenticatedTokenRequest, appName, strA, strD, strE, strC, str, iVar2);
            if (objC == coroutine_suspended) {
            }
            return coroutine_suspended;
            iVar2.l = 2;
            objC = t((UnauthenticatedTokenResponse) objC, iVar2);
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(String str, Continuation<? super Integer> continuation) {
        k kVar;
        int iIntValue;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i2 = kVar.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kVar.m = i2 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        } else {
            kVar = new k(continuation);
        }
        Object objA = kVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = kVar.m;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objA);
                xh0.a aVar = this.authorizationStore;
                boolean z = this.isUserVerificationRequired;
                kVar.j = str;
                kVar.m = 1;
                objA = aVar.a(z, str, kVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) kVar.j;
                ResultKt.throwOnFailure(objA);
            }
            ((Number) objA).intValue();
            Auth auth = this.authCache;
            if (auth != null) {
                auth.setLastEventId(str);
            }
            iIntValue = ((Number) objA).intValue();
        } catch (Exception e2) {
            this.logger.log(Level.WARNING, e2.getMessage());
            iIntValue = -1;
        }
        return Boxing.boxInt(iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b9 A[Catch: all -> 0x0059, Exception -> 0x005d, TRY_LEAVE, TryCatch #4 {Exception -> 0x005d, all -> 0x0059, blocks: (B:27:0x0055, B:42:0x0095, B:44:0x00b9, B:51:0x00d2, B:53:0x00d8, B:54:0x00e6), top: B:68:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    public final Object m(boolean z, Continuation<? super Result<Auth>> continuation) throws Throwable {
        d dVar;
        boolean z2;
        rn0.a aVar;
        rn0.a aVar2;
        boolean z3;
        Auth auth;
        Level level;
        rn0.a aVar3;
        Result success;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.n = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objP = dVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.n;
        try {
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(objP);
                    rn0.a aVar4 = this.mutex;
                    dVar.k = aVar4;
                    dVar.j = z;
                    dVar.n = 1;
                    if (aVar4.i((Object) null, dVar) != coroutine_suspended) {
                        z2 = z;
                        aVar = aVar4;
                    }
                    return coroutine_suspended;
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            aVar3 = (rn0.a) dVar.k;
                            ResultKt.throwOnFailure(objP);
                            success = (Result) objP;
                            aVar2 = aVar3;
                            aVar2.k((Object) null);
                            return success;
                        }
                        if (i3 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar3 = (rn0.a) dVar.k;
                        ResultKt.throwOnFailure(objP);
                        success = (Result) objP;
                        aVar2 = aVar3;
                        aVar2.k((Object) null);
                        return success;
                    }
                    boolean z4 = dVar.j;
                    aVar2 = (rn0.a) dVar.k;
                    try {
                        ResultKt.throwOnFailure(objP);
                        z3 = z4;
                        auth = (Auth) objP;
                        Logger logger = this.logger;
                        level = Level.INFO;
                        logger.log(level, "authorization(force=" + z3 + ") - " + auth);
                        if (!z3) {
                            if (auth == null && w(auth)) {
                                this.logger.log(level, "Using cached valid authorization");
                                success = new Result.Success(auth);
                            } else {
                                this.logger.log(level, "Fetching new authorization - currentAuth invalid");
                                dVar.k = aVar2;
                                dVar.n = 4;
                                objP = p(auth, false, dVar);
                                if (objP != coroutine_suspended) {
                                    aVar3 = aVar2;
                                    success = (Result) objP;
                                    aVar2 = aVar3;
                                }
                            }
                            aVar2.k((Object) null);
                            return success;
                        }
                        this.logger.log(level, "Force renewing authorization");
                        dVar.k = aVar2;
                        dVar.n = 3;
                        objP = p(auth, true, dVar);
                        if (objP != coroutine_suspended) {
                            aVar3 = aVar2;
                            success = (Result) objP;
                            aVar2 = aVar3;
                            aVar2.k((Object) null);
                            return success;
                        }
                        return coroutine_suspended;
                    } catch (Exception e2) {
                        e = e2;
                        z = aVar2;
                        this.logger.log(Level.WARNING, e.getMessage());
                        Result.Error error = new Result.Error(e);
                        z.k((Object) null);
                        return error;
                    } catch (Throwable th) {
                        th = th;
                        z = aVar2;
                        z.k((Object) null);
                        throw th;
                    }
                }
                boolean z5 = dVar.j;
                rn0.a aVar5 = (rn0.a) dVar.k;
                ResultKt.throwOnFailure(objP);
                z2 = z5;
                aVar = aVar5;
                dVar.k = aVar;
                dVar.j = z2;
                dVar.n = 2;
                Object objO = o(dVar);
                if (objO != coroutine_suspended) {
                    aVar2 = aVar;
                    z3 = z2;
                    objP = objO;
                    auth = (Auth) objP;
                    Logger logger2 = this.logger;
                    level = Level.INFO;
                    logger2.log(level, "authorization(force=" + z3 + ") - " + auth);
                    if (!z3) {
                        this.logger.log(level, "Force renewing authorization");
                        dVar.k = aVar2;
                        dVar.n = 3;
                        objP = p(auth, true, dVar);
                        if (objP != coroutine_suspended) {
                            aVar3 = aVar2;
                            success = (Result) objP;
                            aVar2 = aVar3;
                            aVar2.k((Object) null);
                            return success;
                        }
                    } else {
                        if (auth == null) {
                        }
                        this.logger.log(level, "Fetching new authorization - currentAuth invalid");
                        dVar.k = aVar2;
                        dVar.n = 4;
                        objP = p(auth, false, dVar);
                        if (objP != coroutine_suspended) {
                            aVar3 = aVar2;
                            success = (Result) objP;
                            aVar2 = aVar3;
                            aVar2.k((Object) null);
                            return success;
                        }
                    }
                }
                return coroutine_suspended;
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final ej0.b getAuthorizationInterceptor() {
        return this.authorizationInterceptor;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final UserVerificationProvider getUserVerificationProvider() {
        return this.userVerificationProvider;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(Continuation<? super Boolean> continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.l = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objB = gVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.l;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objB);
            Auth auth = this.authCache;
            if (auth != null) {
                if (auth.isPersisted()) {
                    auth = null;
                }
                if (auth != null) {
                    xh0.a aVar = this.authorizationStore;
                    gVar.l = 1;
                    objB = aVar.b(auth, gVar);
                    if (objB == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objB);
        return Boxing.boxBoolean(((Boolean) objB).booleanValue());
    }

    private c(URL url, String str, String str2, boolean z, aj0.h hVar, xh0.a aVar, String str3, String str4) {
        this.organizationId = str;
        this.developerName = str2;
        this.isUserVerificationRequired = z;
        this.installInfo = hVar;
        this.authorizationStore = aVar;
        this.clientType = str3;
        this.clientName = str4;
        this.logger = Logger.getLogger(v);
        B(null);
        this.mutex = rn0.g.b(false, 1, (Object) null);
        this.api = (a) getRetrofitBuilder().baseUrl(url).addConverterFactory(MoshiConverterFactory.create(c())).client(getOkHttpClientBuilder().addInterceptor(hj0.d.Companion.c(hj0.d.INSTANCE, 0, 0, 3, null)).build()).build().create(a.class);
        this.userVerificationProviderThrottled = kn0.j.INSTANCE.b(1000L, new l(null));
        this.authorizationInterceptor = new ej0.b(this);
    }
}
