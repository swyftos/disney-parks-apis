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
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000 82\u00020\u0001:\u00018B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0082@¢\u0006\u0002\u0010,J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J\u0016\u00101\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0082@¢\u0006\u0002\u00102J\u0016\u00103\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0082@¢\u0006\u0002\u0010,J\f\u00104\u001a\u000205*\u00020*H\u0002J\f\u00106\u001a\u000205*\u00020*H\u0002J\u0016\u00107\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0082@¢\u0006\u0002\u0010,R\u001e\u0010\u0007\u001a\u00020\b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/disney/id/android/network/interceptors/GraphAuthorizationInterceptor;", "Lokhttp3/Interceptor;", "sessionProvider", "Ljavax/inject/Provider;", "Lcom/disney/id/android/session/Session;", "<init>", "(Ljavax/inject/Provider;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "deviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "sessionProviderHolder", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "getSessionProviderHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/session/SessionProviderHolder;", "setSessionProviderHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/session/SessionProviderHolder;)V", "serverTimeHolder", "Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "getServerTimeHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "setServerTimeHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/utilities/ServerTimeHolder;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "addDeviceHeaders", "Lokhttp3/Request;", "request", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addDeviceGrantHeaders", C4Constants.LogDomain.DEFAULT, "builder", "Lokhttp3/Request$Builder;", "addSessionProviderHeaders", "(Lokhttp3/Request$Builder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "maybeAddAuthorizationHeader", "isGetConfigRequest", C4Constants.LogDomain.DEFAULT, "isLegacyTokenExchangeRequest", "addAuthorizationHeader", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nGraphAuthorizationInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphAuthorizationInterceptor.kt\ncom/disney/id/android/network/interceptors/GraphAuthorizationInterceptor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n216#2,2:168\n1#3:170\n*S KotlinDebug\n*F\n+ 1 GraphAuthorizationInterceptor.kt\ncom/disney/id/android/network/interceptors/GraphAuthorizationInterceptor\n*L\n113#1:168,2\n*E\n"})
public final class GraphAuthorizationInterceptor implements Interceptor {

    @NotNull
    private static final String GET = "GET";

    @NotNull
    private static final String GET_SITE_CONFIG_QUERY = "query%20getSiteConfig";

    @NotNull
    private static final String POST = "POST";

    @NotNull
    private static final String SOURCE_REACTIVE_REFRESH = "source(interceptor_graph)";

    @NotNull
    private static final String TAG = "GraphAuthorizationInterceptor";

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

    /* JADX INFO: renamed from: com.disney.id.android.network.interceptors.GraphAuthorizationInterceptor$addAuthorizationHeader$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.network.interceptors.GraphAuthorizationInterceptor", f = "GraphAuthorizationInterceptor.kt", i = {0, 0, 0, 0}, l = {150}, m = "addAuthorizationHeader", n = {"request", "token", "it", "$i$a$-let-GraphAuthorizationInterceptor$addAuthorizationHeader$authorizationValue$1"}, s = {"L$0", "L$1", "L$2", "I$0"})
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
            return GraphAuthorizationInterceptor.this.addAuthorizationHeader(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.network.interceptors.GraphAuthorizationInterceptor$addDeviceHeaders$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.network.interceptors.GraphAuthorizationInterceptor", f = "GraphAuthorizationInterceptor.kt", i = {0, 0, 0, 0, 0}, l = {92}, m = "addDeviceHeaders", n = {"request", "tag", "$this$addDeviceHeaders_u24lambda_u240", "shouldSkipDeviceHeaders", "$i$a$-apply-GraphAuthorizationInterceptor$addDeviceHeaders$2"}, s = {"L$0", "L$1", "L$3", "I$0", "I$1"})
    static final class C01251 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C01251(Continuation<? super C01251> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GraphAuthorizationInterceptor.this.addDeviceHeaders(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.network.interceptors.GraphAuthorizationInterceptor$addSessionProviderHeaders$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.network.interceptors.GraphAuthorizationInterceptor", f = "GraphAuthorizationInterceptor.kt", i = {0}, l = {111}, m = "addSessionProviderHeaders", n = {"builder"}, s = {"L$0"})
    static final class C01261 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01261(Continuation<? super C01261> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GraphAuthorizationInterceptor.this.addSessionProviderHeaders(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.network.interceptors.GraphAuthorizationInterceptor$intercept$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lokhttp3/Response;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lokhttp3/Response;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.network.interceptors.GraphAuthorizationInterceptor$intercept$1", f = "GraphAuthorizationInterceptor.kt", i = {0, 1, 1}, l = {72, 73}, m = "invokeSuspend", n = {"originalRequest", "originalRequest", "requestWithDeviceHeaders"}, s = {"L$0", "L$0", "L$1"})
    static final class C01271 extends SuspendLambda implements Function2<p0, Continuation<? super Response>, Object> {
        final /* synthetic */ Interceptor.Chain $chain;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ GraphAuthorizationInterceptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01271(Interceptor.Chain chain, GraphAuthorizationInterceptor graphAuthorizationInterceptor, Continuation<? super C01271> continuation) {
            super(2, continuation);
            this.$chain = chain;
            this.this$0 = graphAuthorizationInterceptor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01271(this.$chain, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
        
            if (r6 == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Request request;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                request = this.$chain.request();
                GraphAuthorizationInterceptor graphAuthorizationInterceptor = this.this$0;
                this.L$0 = SpillingKt.nullOutSpilledVariable(request);
                this.label = 1;
                obj = graphAuthorizationInterceptor.addDeviceHeaders(request, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                request = (Request) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return this.$chain.proceed((Request) obj);
            Request request2 = (Request) obj;
            GraphAuthorizationInterceptor graphAuthorizationInterceptor2 = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(request);
            this.L$1 = SpillingKt.nullOutSpilledVariable(request2);
            this.label = 2;
            obj = graphAuthorizationInterceptor2.maybeAddAuthorizationHeader(request2, this);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Response> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public GraphAuthorizationInterceptor(@NotNull Provider<Session> provider) {
        Intrinsics.checkNotNullParameter(provider, "sessionProvider");
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        this.sessionProvider = provider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x00f7  */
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
            builderNewBuilder.removeHeader("Authorization");
            if (str != null) {
                builderNewBuilder.header("Authorization", str);
            }
            return OkHttp3Instrumentation.build(builderNewBuilder);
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
                builderNewBuilder.removeHeader("Authorization");
                if (str != null) {
                    builderNewBuilder.header("Authorization", str);
                }
                return OkHttp3Instrumentation.build(builderNewBuilder);
            }
        }
        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Failed to retrieve token during the interceptor process.", null, null, 12, null);
        throw new IOException("Failed to retrieve token during the interceptor process.");
    }

    private final void addDeviceGrantHeaders(Request.Builder builder) {
        Grant grantForStrategy = RegisteredDeviceHolderExtensionsKt.getGrantForStrategy(getDeviceHolder$IdentitySDK_release(), SiteConfigExtensionsKt.getDeviceRegistrationStrategy(getSiteConfigHolder$IdentitySDK_release().getSiteConfig()));
        if (grantForStrategy != null) {
            builder.addHeader(AuthorizationInterceptor.DEVICE_TOKEN_HEADER, grantForStrategy.getAssertion());
            String deviceID = GrantExtensionsKt.getDeviceID(grantForStrategy);
            if (deviceID != null) {
                builder.addHeader(AuthorizationInterceptor.DEVICE_ID_HEADER, deviceID);
                builder.addHeader(AuthorizationInterceptor.X_DISNEY_DEVICE_ID_HEADER, deviceID);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object addDeviceHeaders(Request request, Continuation<? super Request> continuation) {
        C01251 c01251;
        Request.Builder builder;
        if (continuation instanceof C01251) {
            c01251 = (C01251) continuation;
            int i = c01251.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01251.label = i - Integer.MIN_VALUE;
            } else {
                c01251 = new C01251(continuation);
            }
        } else {
            c01251 = new C01251(continuation);
        }
        Object obj = c01251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01251.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) request.tag(String.class);
            int i3 = (Intrinsics.areEqual(str, "OIDC_LOGIN") || Intrinsics.areEqual(str, "OIDC_REGISTER") || Intrinsics.areEqual(str, "REGISTER_DEVICE") || Intrinsics.areEqual(str, "SITE_CONFIG")) ? 1 : 0;
            if (i3 != 0) {
                return request;
            }
            Request.Builder builderNewBuilder = request.newBuilder();
            addDeviceGrantHeaders(builderNewBuilder);
            c01251.L$0 = SpillingKt.nullOutSpilledVariable(request);
            c01251.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c01251.L$2 = builderNewBuilder;
            c01251.L$3 = SpillingKt.nullOutSpilledVariable(builderNewBuilder);
            c01251.I$0 = i3;
            c01251.I$1 = 0;
            c01251.label = 1;
            if (addSessionProviderHeaders(builderNewBuilder, c01251) == coroutine_suspended) {
                return coroutine_suspended;
            }
            builder = builderNewBuilder;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            builder = (Request.Builder) c01251.L$2;
            ResultKt.throwOnFailure(obj);
        }
        return builder == null ? builder.build() : OkHttp3Instrumentation.build(builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c A[LOOP:0: B:24:0x0066->B:26:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object addSessionProviderHeaders(Request.Builder builder, Continuation<? super Unit> continuation) {
        C01261 c01261;
        SIResult sIResult;
        if (continuation instanceof C01261) {
            c01261 = (C01261) continuation;
            int i = c01261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01261.label = i - Integer.MIN_VALUE;
            } else {
                c01261 = new C01261(continuation);
            }
        } else {
            c01261 = new C01261(continuation);
        }
        Object additionalHeaders = c01261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01261.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(additionalHeaders);
            SessionProvider sessionProvider = getSessionProviderHolder$IdentitySDK_release().get();
            if (sessionProvider != null) {
                c01261.L$0 = builder;
                c01261.label = 1;
                additionalHeaders = sessionProvider.getAdditionalHeaders(c01261);
                if (additionalHeaders == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                sIResult = null;
            }
            if (sIResult instanceof SIResult.Success) {
                for (Map.Entry entry : ((Map) ((SIResult.Success) sIResult).getValue()).entrySet()) {
                    builder.addHeader((String) entry.getKey(), (String) entry.getValue());
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        builder = (Request.Builder) c01261.L$0;
        ResultKt.throwOnFailure(additionalHeaders);
        sIResult = (SIResult) additionalHeaders;
        if (sIResult instanceof SIResult.Success) {
            while (r4.hasNext()) {
                builder.addHeader((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    private final boolean isGetConfigRequest(Request request) {
        return Intrinsics.areEqual(request.method(), GET) && StringsKt.contains$default(request.url().toString(), GET_SITE_CONFIG_QUERY, false, 2, (Object) null);
    }

    private final boolean isLegacyTokenExchangeRequest(Request request) {
        return Intrinsics.areEqual(request.method(), POST) && (request.header("Authorization") != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object maybeAddAuthorizationHeader(Request request, Continuation<? super Request> continuation) {
        return (isGetConfigRequest(request) || isLegacyTokenExchangeRequest(request)) ? request : addAuthorizationHeader(request, continuation);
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
        return (Response) i.f((CoroutineContext) null, new C01271(chain, this, null), 1, (Object) null);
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
