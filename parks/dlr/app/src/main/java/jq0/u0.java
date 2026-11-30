package jq0;

import com.inmobile.InMobileCallback;
import com.inmobile.MMENetworking;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0012R#\u0010\u0019\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/inmobile/sse/MMENetworkingImpl;", "Lcom/inmobile/MMENetworking;", "Lkotlinx/coroutines/p0;", "scope", "Lcom/inmobile/sse/networking/NetworkRequestService;", "network", "<init>", "(Lkotlinx/coroutines/p0;Lcom/inmobile/sse/networking/NetworkRequestService;)V", "", "data", "", "serverUrl", "Lcom/inmobile/InMobileCallback;", "callback", "", "sendPayloadMultipart", "([BLjava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Ljava/util/concurrent/Future;", "([BLjava/lang/String;)Ljava/util/concurrent/Future;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "executor$delegate", "Lkotlin/Lazy;", "getExecutor", "()Ljava/util/concurrent/ExecutorService;", "executor", "Lcom/inmobile/sse/networking/NetworkRequestService;", "Lkotlinx/coroutines/p0;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class u0 implements MMENetworking {
    public static int d = 59;
    public static int e = 1;
    public static int f = 2;
    public static int g;

    @NotNull
    private final kotlinx.coroutines.p0 a;

    @NotNull
    private final n1 b;

    @NotNull
    private final Lazy c;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMENetworkingImpl$sendPayloadMultipart$1", f = "MMENetworkingImpl.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ byte[] r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, byte[] bArr, Continuation<? super a> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = bArr;
        }

        public static int k() {
            return 39;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            a aVar = u0.this.new a(this.q, this.r, continuation);
            int iK = k();
            int iK2 = k();
            int iL = (iK2 * (l() + iK2)) % m();
            int iL2 = (iK * (l() + iK)) % m();
            return aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((k() + l()) * k()) % m() != n()) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
            }
            return o((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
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
            n1 n1VarH = u0.h(u0.this);
            String str = this.q;
            int iK = ((k() + l()) * k()) % m();
            n();
            byte[] bArr = this.r;
            this.o = 1;
            Object objD = n1VarH.d(str, bArr, this);
            int iK2 = k();
            int iL = (iK2 * (l() + iK2)) % m();
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super byte[]> continuation) {
            a aVarCreate = create(continuation);
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            Object objInvokeSuspend = aVarCreate.invokeSuspend(Unit.INSTANCE);
            int iK2 = k();
            int iL2 = (iK2 * (l() + iK2)) % m();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class b extends Lambda implements Function0<ExecutorService> {
        public static final b l;

        static {
            b bVar = new b();
            int iF = f();
            int i = (iF * (i() + iF)) % g();
            l = bVar;
        }

        public b() {
            super(0);
        }

        public static int f() {
            return 22;
        }

        public static int g() {
            return 2;
        }

        public static int h() {
            return 0;
        }

        public static int i() {
            return 1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            ExecutorService executorServiceJ = j();
            int iF = ((f() + i()) * f()) % g();
            h();
            int iF2 = f();
            int i = (iF2 * (i() + iF2)) % g();
            return executorServiceJ;
        }

        public final ExecutorService j() {
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
            int iF = f();
            if ((iF * (i() + iF)) % g() != 0) {
                int iF2 = f();
                int i = (iF2 * (i() + iF2)) % g();
            }
            return executorServiceNewCachedThreadPool;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMENetworkingImpl$sendPayloadMultipart$2$1", f = "MMENetworkingImpl.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ byte[] r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, byte[] bArr, Continuation<? super c> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = bArr;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 10;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            c cVar = u0.this.new c(this.q, this.r, continuation);
            int iL = ((l() + k()) * l()) % n();
            m();
            return cVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iL = ((l() + k()) * l()) % n();
            m();
            Object objO = o((Continuation) obj);
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            return objO;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iL = ((l() + k()) * l()) % n();
                m();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            n1 n1VarH = u0.h(u0.this);
            String str = this.q;
            byte[] bArr = this.r;
            this.o = 1;
            Object objD = n1VarH.d(str, bArr, this);
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super byte[]> continuation) {
            int iL = ((l() + k()) * l()) % n();
            m();
            c cVarCreate = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            return cVarCreate.invokeSuspend(unit);
        }
    }

    public u0(@NotNull kotlinx.coroutines.p0 p0Var, @NotNull n1 n1Var) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        Intrinsics.checkNotNullParameter(n1Var, "network");
        this.a = p0Var;
        this.b = n1Var;
        this.c = LazyKt.lazy(b.l);
    }

    public static int b() {
        return 2;
    }

    public static int c() {
        return 1;
    }

    public static int d() {
        return 0;
    }

    public static int e() {
        return 50;
    }

    private final ExecutorService f() {
        ExecutorService executorService = (ExecutorService) this.c.getValue();
        int i = d;
        if ((i * (e + i)) % f != 0) {
            int iE = e();
            int i2 = d;
            if ((i2 * (e + i2)) % b() != 0) {
                d = 72;
                e = 88;
            }
            d = iE;
            e = 37;
        }
        return executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] g(u0 u0Var, String str, byte[] bArr) {
        Intrinsics.checkNotNullParameter(u0Var, "this$0");
        Intrinsics.checkNotNullParameter(str, "$serverUrl");
        Intrinsics.checkNotNullParameter(bArr, "$data");
        int i = d;
        if (((e + i) * i) % f != g) {
            int iE = e();
            d = iE;
            g = 95;
            if (((e + iE) * iE) % f != 95) {
                d = e();
                g = 16;
            }
        }
        return (byte[]) rrdmyaixwdidvtq.p0.g("5003", "MMENetworking:sendPayloadMultipart:Future", u0Var.new c(str, bArr, null));
    }

    public static final /* synthetic */ n1 h(u0 u0Var) {
        if (((e() + e) * e()) % f != d()) {
            d = e();
            g = 48;
        }
        n1 n1Var = u0Var.b;
        if (((d + c()) * d) % f != g) {
            d = e();
            g = e();
        }
        return n1Var;
    }

    @NotNull
    public Future<byte[]> sendPayloadMultipart(@NotNull final byte[] data, @NotNull final String serverUrl) {
        int iC = d + c();
        int i = d;
        int i2 = f;
        int i3 = (iC * i) % i2;
        int i4 = g;
        if ((i * (e + i)) % i2 != 0) {
            d = e();
            g = e();
        }
        if (i3 != i4) {
            d = 43;
            g = e();
        }
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        Future<byte[]> futureSubmit = f().submit(new Callable() { // from class: jq0.t0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return u0.g(this.a, serverUrl, data);
            }
        });
        Intrinsics.checkNotNullExpressionValue(futureSubmit, "executor.submit<ByteArra…)\n            }\n        }");
        return futureSubmit;
    }

    public void sendPayloadMultipart(@NotNull byte[] data, @NotNull String serverUrl, @NotNull InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        int i = d;
        if (((e + i) * i) % f != g) {
            d = 11;
            g = 97;
            if (((11 + c()) * d) % f != g) {
                d = e();
                g = e();
            }
        }
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.i(this.a, "5003", "MMENetworking:sendPayloadMultipart:Callback", callback, new a(serverUrl, data, null));
    }
}
