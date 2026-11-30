package ri0;

import java.io.IOException;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z0;
import ni0.FibonacciBackoff;
import okhttp3.Call;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\nB\u001d\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lri0/d;", "Lokhttp3/Interceptor;", "", "maxRetry", "retryCeiling", "<init>", "(II)V", "Lokhttp3/Response;", "response", "", "a", "(Lokhttp3/Response;)Z", "Lokhttp3/Interceptor$Chain;", "chain", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "I", "b", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "c", "Ljava/util/logging/Logger;", "logger", "d", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d implements Interceptor {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String e = d.class.getName();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int maxRetry;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int retryCeiling;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: ri0.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lri0/d$a;", "", "<init>", "()V", "", "maxRetry", "retryCeiling", "Lri0/d;", "b", "(II)Lri0/d;", "", "backoff", "", "a", "(J)V", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ri0.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.interceptors.RetryInterceptor$Companion$applyBackoff$1", f = "RetryInterceptor.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0071a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ long p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0071a(long j, Continuation<? super C0071a> continuation) {
                super(2, continuation);
                this.p = j;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0071a(this.p, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = this.p;
                    this.o = 1;
                    if (z0.b(j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ d c(Companion companion, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 5;
            }
            if ((i3 & 2) != 0) {
                i2 = 5;
            }
            return companion.b(i, i2);
        }

        public final void a(long backoff) {
            i.f((CoroutineContext) null, new C0071a(backoff, null), 1, (Object) null);
        }

        @NotNull
        public final d b(int maxRetry, int retryCeiling) {
            return new d(maxRetry, retryCeiling);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d() {
        int i = 0;
        this(i, i, 3, null);
    }

    private final boolean a(Response response) {
        if (response == null) {
            return false;
        }
        int iCode = response.code();
        boolean z = iCode >= 500;
        this.logger.log(Level.INFO, "Should retry:" + z + ". code:" + iCode);
        return z;
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws Exception {
        Response responseProceed;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Call call = chain.call();
        Request request = chain.request();
        try {
            responseProceed = chain.proceed(request);
            e = null;
        } catch (IOException e2) {
            e = e2;
            this.logger.log(Level.WARNING, "Request failed: " + e.getMessage());
            responseProceed = null;
        }
        FibonacciBackoff fibonacciBackoff = new FibonacciBackoff(this.maxRetry, this.retryCeiling);
        while (!call.isCanceled() && a(responseProceed) && fibonacciBackoff.e()) {
            int iB = fibonacciBackoff.b();
            long jA = fibonacciBackoff.a();
            this.logger.log(Level.INFO, "Retrying request [" + iB + "] after [" + jA + "]ms: " + request.url());
            INSTANCE.a(jA);
            if (responseProceed != null) {
                try {
                    responseProceed.close();
                } catch (IOException e3) {
                    e = e3;
                    this.logger.log(Level.WARNING, "Request retry failed: " + e.getMessage());
                    responseProceed = null;
                }
            }
            responseProceed = chain.proceed(request);
            e = null;
        }
        if (responseProceed != null) {
            return responseProceed;
        }
        if (e != null) {
            throw e;
        }
        throw new Exception("Unknown exception");
    }

    public d(int i, int i2) {
        this.maxRetry = i;
        this.retryCeiling = i2;
        this.logger = Logger.getLogger(e);
    }

    public /* synthetic */ d(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 5 : i, (i3 & 2) != 0 ? 5 : i2);
    }
}
