package oi0;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Loi0/b;", "Lni0/b;", "Loi0/c;", "authorizationService", "<init>", "(Loi0/c;)V", "Lokhttp3/Request;", "originalRequest", "Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "auth", "e", "(Lokhttp3/Request;Lcom/salesforce/android/smi/network/data/domain/auth/Auth;)Lokhttp3/Request;", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "b", "Loi0/c;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "c", "Ljava/util/logging/Logger;", "logger", "d", "a", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAuthorizationInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthorizationInterceptor.kt\ncom/salesforce/android/smi/remote/internal/api/authorization/AuthorizationInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
public final class b extends ni0.b {
    private static final String e = b.class.getName();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final oi0.c authorizationService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: oi0.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationInterceptor$intercept$1$1", f = "AuthorizationInterceptor.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0063b extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        int o;

        C0063b(Continuation<? super C0063b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0063b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            oi0.c cVar = b.this.authorizationService;
            this.o = 1;
            Object objX = cVar.x(this);
            return objX == coroutine_suspended ? coroutine_suspended : objX;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationInterceptor$intercept$authResult$1$1", f = "AuthorizationInterceptor.kt", i = {}, l = {26}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Auth>>, Object> {
        int o;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            oi0.c cVar = b.this.authorizationService;
            this.o = 1;
            Object objN = oi0.c.n(cVar, false, this, 1, null);
            return objN == coroutine_suspended ? coroutine_suspended : objN;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<Auth>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationInterceptor$intercept$reAuthResult$1$1", f = "AuthorizationInterceptor.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Auth>>, Object> {
        int o;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            oi0.c cVar = b.this.authorizationService;
            this.o = 1;
            Object objM = cVar.m(true, this);
            return objM == coroutine_suspended ? coroutine_suspended : objM;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<Auth>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public b(@NotNull oi0.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "authorizationService");
        this.authorizationService = cVar;
        this.logger = Logger.getLogger(e);
    }

    private final Request e(Request originalRequest, Auth auth) {
        Request.Builder builderHeader = originalRequest.newBuilder().header("Authorization", "Bearer " + auth.getRawJwt());
        return builderHeader == null ? builderHeader.build() : OkHttp3Instrumentation.build(builderHeader);
    }

    @Override // ni0.b
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Result<?> result;
        Result result2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        synchronized (this) {
            result = (Result) i.f((CoroutineContext) null, new c(null), 1, (Object) null);
        }
        if (!(result instanceof Result.Success)) {
            return a(result, request);
        }
        Response responseProceed = chain.proceed(e(request, (Auth) ((Result.Success) result).getData()));
        if (responseProceed.code() == 401 || responseProceed.code() == 423) {
            responseProceed.close();
            this.logger.log(Level.INFO, "Re-authorization: statusCode " + responseProceed.code());
            synchronized (this) {
                result2 = (Result) i.f((CoroutineContext) null, new d(null), 1, (Object) null);
            }
            if (!(result2 instanceof Result.Success)) {
                return a(result, request);
            }
            responseProceed = chain.proceed(e(request, (Auth) ((Result.Success) result2).getData()));
        }
        if (!responseProceed.isSuccessful()) {
            return responseProceed;
        }
        synchronized (this) {
        }
        return responseProceed;
    }
}
