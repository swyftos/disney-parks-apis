package com.disney.id.android.network.interceptors;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.SessionProvider;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.session.SessionProviderHolder;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.extensions.RegisteredDeviceHolderExtensionsKt;
import com.disney.id.android.extensions.SiteConfigExtensionsKt;
import com.disney.id.android.model.DeviceRegistrationStrategy;
import com.disney.id.android.model.Grant;
import com.disney.id.android.model.SIResult;
import com.disney.id.android.session.Session;
import com.disney.id.android.streaminginterface.GrantExtensionsKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 /2\u00020\u0001:\u0001/B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0002J\u0016\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020,H\u0082@¢\u0006\u0002\u0010.R\u001e\u0010\u0007\u001a\u00020\b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/disney/id/android/network/interceptors/AuthorizationInterceptor;", "Lokhttp3/Interceptor;", "sessionProvider", "Ljavax/inject/Provider;", "Lcom/disney/id/android/session/Session;", "<init>", "(Ljavax/inject/Provider;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "deviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "sessionProviderHolder", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "getSessionProviderHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/session/SessionProviderHolder;", "setSessionProviderHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/session/SessionProviderHolder;)V", "serverTimeHolder", "Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "getServerTimeHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "setServerTimeHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/utilities/ServerTimeHolder;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "isRefreshTokenRequest", C4Constants.LogDomain.DEFAULT, "request", "Lokhttp3/Request;", "addAuthorizationHeader", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class AuthorizationInterceptor implements Interceptor {

    @NotNull
    public static final String BEARER_PREFIX = "BEARER";

    @NotNull
    public static final String DEVICE_ID_HEADER = "Device-ID";

    @NotNull
    public static final String DEVICE_TOKEN_HEADER = "X-Disney-Identity-Device-Token";

    @NotNull
    private static final String GRANT_TYPE_REFRESH_TOKEN = "refresh_token";

    @NotNull
    public static final String HEADER_NAME_AUTHORIZATION = "Authorization";

    @NotNull
    private static final String PATH_FINISH_AUTHORIZE = "/finish-authorize";

    @NotNull
    private static final String PATH_REGISTER_DEVICE = "/device";

    @NotNull
    private static final String PATH_TOKEN = "/token";

    @NotNull
    private static final String SOURCE_REACTIVE_REFRESH = "source(interceptor_idp)";

    @NotNull
    private static final String TAG = "AuthorizationInterceptor";

    @NotNull
    public static final String X_DISNEY_DEVICE_ID_HEADER = "x-disney-identity-device-id";

    @Inject
    public RegisteredDeviceHolder deviceHolder;

    @Inject
    public ServerTimeHolder serverTimeHolder;

    @NotNull
    private Provider<Session> sessionProvider;

    @Inject
    public SessionProviderHolder sessionProviderHolder;

    @Inject
    public SiteConfigHolder siteConfigHolder;

    @Inject
    public Stumper stumper;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.network.interceptors.AuthorizationInterceptor$addAuthorizationHeader$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.network.interceptors.AuthorizationInterceptor", f = "AuthorizationInterceptor.kt", i = {0, 0, 0, 0}, l = {136}, m = "addAuthorizationHeader", n = {"request", "token", "it", "$i$a$-let-AuthorizationInterceptor$addAuthorizationHeader$authorizationValue$1"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthorizationInterceptor.this.addAuthorizationHeader(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.network.interceptors.AuthorizationInterceptor$intercept$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lokhttp3/Response;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lokhttp3/Response;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.network.interceptors.AuthorizationInterceptor$intercept$1", f = "AuthorizationInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 1}, l = {C4Constants.HttpError.STATUS_MIN, 113}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u243", "url", "strategy", "grant", "$i$a$-with-AuthorizationInterceptor$intercept$1$request$1", "skipDeviceHeaders", "request"}, s = {"L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0"})
    @Instrumented
    @SourceDebugExtension({"SMAP\nAuthorizationInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthorizationInterceptor.kt\ncom/disney/id/android/network/interceptors/AuthorizationInterceptor$intercept$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,160:1\n216#2,2:161\n*S KotlinDebug\n*F\n+ 1 AuthorizationInterceptor.kt\ncom/disney/id/android/network/interceptors/AuthorizationInterceptor$intercept$1\n*L\n102#1:161,2\n*E\n"})
    static final class C01241 extends SuspendLambda implements Function2<p0, Continuation<? super Response>, Object> {
        final /* synthetic */ Interceptor.Chain $chain;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ AuthorizationInterceptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01241(Interceptor.Chain chain, AuthorizationInterceptor authorizationInterceptor, Continuation<? super C01241> continuation) {
            super(2, continuation);
            this.$chain = chain;
            this.this$0 = authorizationInterceptor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01241(this.$chain, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0106  */
        /* JADX WARN: Code duplicated, block: B:36:0x011c A[LOOP:0: B:34:0x0116->B:36:0x011c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:38:0x015a  */
        /* JADX WARN: Code duplicated, block: B:39:0x015f  */
        /* JADX WARN: Code duplicated, block: B:43:0x016c  */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0183, code lost:
        
            if (r2 == r1) goto L45;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:36:0x011c, please report this as an issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws IOException {
            Request.Builder builderNewBuilder;
            AuthorizationInterceptor authorizationInterceptor;
            String string;
            SIResult sIResult;
            Object additionalHeaders;
            Request.Builder builder;
            String str;
            AuthorizationInterceptor authorizationInterceptor2;
            Request requestBuild;
            Object objAddAuthorizationHeader;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    str = (String) this.L$2;
                    Request.Builder builder2 = (Request.Builder) this.L$1;
                    authorizationInterceptor2 = (AuthorizationInterceptor) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    builder = builder2;
                    additionalHeaders = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objAddAuthorizationHeader = obj;
                }
                requestBuild = (Request) objAddAuthorizationHeader;
                return this.$chain.proceed(requestBuild);
            }
            ResultKt.throwOnFailure(obj);
            builderNewBuilder = this.$chain.request().newBuilder();
            Interceptor.Chain chain = this.$chain;
            authorizationInterceptor = this.this$0;
            string = chain.request().url().toString();
            int i2 = (StringsKt.contains$default(string, AuthorizationInterceptor.PATH_FINISH_AUTHORIZE, false, 2, (Object) null) || StringsKt.contains$default(string, AuthorizationInterceptor.PATH_TOKEN, false, 2, (Object) null)) ? 1 : 0;
            DeviceRegistrationStrategy deviceRegistrationStrategy = SiteConfigExtensionsKt.getDeviceRegistrationStrategy(authorizationInterceptor.getSiteConfigHolder$IdentitySDK_release().getSiteConfig());
            Grant grantForStrategy = RegisteredDeviceHolderExtensionsKt.getGrantForStrategy(authorizationInterceptor.getDeviceHolder$IdentitySDK_release(), deviceRegistrationStrategy);
            if (i2 == 0 && grantForStrategy != null) {
                builderNewBuilder.addHeader(AuthorizationInterceptor.DEVICE_TOKEN_HEADER, grantForStrategy.getAssertion());
                String deviceID = GrantExtensionsKt.getDeviceID(grantForStrategy);
                if (deviceID != null) {
                    builderNewBuilder.addHeader(AuthorizationInterceptor.DEVICE_ID_HEADER, deviceID);
                    builderNewBuilder.addHeader(AuthorizationInterceptor.X_DISNEY_DEVICE_ID_HEADER, deviceID);
                    Stumper.d$default(authorizationInterceptor.getStumper$IdentitySDK_release(), AuthorizationInterceptor.TAG, "Adding Device-ID headers: " + deviceID + " to URL: " + string, null, null, 12, null);
                }
            }
            SessionProvider sessionProvider = authorizationInterceptor.getSessionProviderHolder$IdentitySDK_release().get();
            if (sessionProvider == null) {
                sIResult = null;
                if (sIResult instanceof SIResult.Success) {
                    for (Map.Entry entry : ((Map) ((SIResult.Success) sIResult).getValue()).entrySet()) {
                        String str2 = (String) entry.getKey();
                        builderNewBuilder.addHeader(str2, (String) entry.getValue());
                        Stumper.d$default(authorizationInterceptor.getStumper$IdentitySDK_release(), AuthorizationInterceptor.TAG, "Adding SessionProvider header: " + str2 + " to URL: " + string, null, null, 12, null);
                    }
                }
                if (builderNewBuilder == null) {
                    requestBuild = builderNewBuilder.build();
                } else {
                    requestBuild = OkHttp3Instrumentation.build(builderNewBuilder);
                }
                if (!this.this$0.isRefreshTokenRequest(requestBuild)) {
                    AuthorizationInterceptor authorizationInterceptor3 = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(requestBuild);
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 2;
                    objAddAuthorizationHeader = authorizationInterceptor3.addAuthorizationHeader(requestBuild, this);
                }
                return this.$chain.proceed(requestBuild);
            }
            this.L$0 = authorizationInterceptor;
            this.L$1 = builderNewBuilder;
            this.L$2 = string;
            this.L$3 = SpillingKt.nullOutSpilledVariable(deviceRegistrationStrategy);
            this.L$4 = SpillingKt.nullOutSpilledVariable(grantForStrategy);
            this.I$0 = 0;
            this.I$1 = i2;
            this.label = 1;
            additionalHeaders = sessionProvider.getAdditionalHeaders(this);
            if (additionalHeaders != coroutine_suspended) {
                builder = builderNewBuilder;
                str = string;
                authorizationInterceptor2 = authorizationInterceptor;
            }
            return coroutine_suspended;
            sIResult = (SIResult) additionalHeaders;
            authorizationInterceptor = authorizationInterceptor2;
            string = str;
            builderNewBuilder = builder;
            if (sIResult instanceof SIResult.Success) {
                while (r4.hasNext()) {
                    String str3 = (String) entry.getKey();
                    builderNewBuilder.addHeader(str3, (String) entry.getValue());
                    Stumper.d$default(authorizationInterceptor.getStumper$IdentitySDK_release(), AuthorizationInterceptor.TAG, "Adding SessionProvider header: " + str3 + " to URL: " + string, null, null, 12, null);
                }
            }
            if (builderNewBuilder == null) {
                requestBuild = builderNewBuilder.build();
            } else {
                requestBuild = OkHttp3Instrumentation.build(builderNewBuilder);
            }
            if (!this.this$0.isRefreshTokenRequest(requestBuild)) {
                AuthorizationInterceptor authorizationInterceptor4 = this.this$0;
                this.L$0 = SpillingKt.nullOutSpilledVariable(requestBuild);
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 2;
                objAddAuthorizationHeader = authorizationInterceptor4.addAuthorizationHeader(requestBuild, this);
            }
            return this.$chain.proceed(requestBuild);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Response> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AuthorizationInterceptor(@NotNull Provider<Session> provider) {
        Intrinsics.checkNotNullParameter(provider, "sessionProvider");
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        this.sessionProvider = provider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:41:0x0101  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object addAuthorizationHeader(Request request, Continuation<? super Request> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        Request.Builder builderNewBuilder;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        String str = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Guest guest = ((Session) this.sessionProvider.get()).guest();
            Token token = guest != null ? guest.getToken() : null;
            if (token != null) {
                if (token.needsRefresh$IdentitySDK_release(getServerTimeHolder$IdentitySDK_release().correctedNowMillis())) {
                    Session session = (Session) this.sessionProvider.get();
                    anonymousClass2.L$0 = request;
                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(token);
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(token);
                    anonymousClass2.I$0 = 0;
                    anonymousClass2.label = 1;
                    if (Session.refreshTokenInStorage$default(session, null, SOURCE_REACTIVE_REFRESH, null, false, anonymousClass2, 13, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    str = "BEARER " + token.getAccessToken();
                }
            }
            builderNewBuilder = request.newBuilder();
            if (str != null) {
                builderNewBuilder.removeHeader("Authorization");
                builderNewBuilder.header("Authorization", str);
            }
            return builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        request = (Request) anonymousClass2.L$0;
        ResultKt.throwOnFailure(obj);
        Guest guest2 = ((Session) this.sessionProvider.get()).guest();
        Token token2 = guest2 != null ? guest2.getToken() : null;
        if (token2 != null) {
            String str2 = "BEARER " + token2.getAccessToken();
            if (str2 != null) {
                str = str2;
                builderNewBuilder = request.newBuilder();
                if (str != null) {
                    builderNewBuilder.removeHeader("Authorization");
                    builderNewBuilder.header("Authorization", str);
                }
                if (builderNewBuilder == null) {
                }
            }
        }
        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Failed to retrieve token during the interceptor process.", null, null, 12, null);
        throw new IOException("Failed to retrieve token during the interceptor process.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isRefreshTokenRequest(Request request) {
        return StringsKt.endsWith$default(request.url().toString(), PATH_TOKEN, false, 2, (Object) null) && StringsKt.contains$default(request.toString(), GRANT_TYPE_REFRESH_TOKEN, false, 2, (Object) null);
    }

    @NotNull
    public final RegisteredDeviceHolder getDeviceHolder$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.deviceHolder;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceHolder");
        return null;
    }

    @NotNull
    public final ServerTimeHolder getServerTimeHolder$IdentitySDK_release() {
        ServerTimeHolder serverTimeHolder = this.serverTimeHolder;
        if (serverTimeHolder != null) {
            return serverTimeHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("serverTimeHolder");
        return null;
    }

    @NotNull
    public final SessionProviderHolder getSessionProviderHolder$IdentitySDK_release() {
        SessionProviderHolder sessionProviderHolder = this.sessionProviderHolder;
        if (sessionProviderHolder != null) {
            return sessionProviderHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionProviderHolder");
        return null;
    }

    @NotNull
    public final SiteConfigHolder getSiteConfigHolder$IdentitySDK_release() {
        SiteConfigHolder siteConfigHolder = this.siteConfigHolder;
        if (siteConfigHolder != null) {
            return siteConfigHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigHolder");
        return null;
    }

    @NotNull
    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return (Response) i.f((CoroutineContext) null, new C01241(chain, this, null), 1, (Object) null);
    }

    public final void setDeviceHolder$IdentitySDK_release(@NotNull RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.deviceHolder = registeredDeviceHolder;
    }

    public final void setServerTimeHolder$IdentitySDK_release(@NotNull ServerTimeHolder serverTimeHolder) {
        Intrinsics.checkNotNullParameter(serverTimeHolder, "<set-?>");
        this.serverTimeHolder = serverTimeHolder;
    }

    public final void setSessionProviderHolder$IdentitySDK_release(@NotNull SessionProviderHolder sessionProviderHolder) {
        Intrinsics.checkNotNullParameter(sessionProviderHolder, "<set-?>");
        this.sessionProviderHolder = sessionProviderHolder;
    }

    public final void setSiteConfigHolder$IdentitySDK_release(@NotNull SiteConfigHolder siteConfigHolder) {
        Intrinsics.checkNotNullParameter(siteConfigHolder, "<set-?>");
        this.siteConfigHolder = siteConfigHolder;
    }

    public final void setStumper$IdentitySDK_release(@NotNull Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }
}
