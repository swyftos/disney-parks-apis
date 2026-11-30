package jq0;

import com.inmobile.MMENetworkingSuspendable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/inmobile/sse/MMENetworkingSuspendableImpl;", "Lcom/inmobile/MMENetworkingSuspendable;", "Lcom/inmobile/sse/networking/NetworkRequestService;", "network", "<init>", "(Lcom/inmobile/sse/networking/NetworkRequestService;)V", "", "data", "", "serverUrl", "sendPayloadMultipart", "([BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/networking/NetworkRequestService;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class s0 implements MMENetworkingSuspendable {
    public static int b = 50;
    public static int c = 0;
    public static int d = 1;
    public static int e = 2;

    @NotNull
    private final n1 a;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMENetworkingSuspendableImpl$sendPayloadMultipart$2", f = "MMENetworkingSuspendableImpl.kt", i = {}, l = {16}, m = "invokeSuspend", n = {}, s = {})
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
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 28;
        }

        public static int n() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            if (((m() + n()) * m()) % l() != k()) {
                int iM = m();
                int iN = (iM * (n() + iM)) % l();
            }
            return s0.this.new a(this.q, this.r, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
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
                if (((m() + n()) * m()) % l() != k()) {
                    int iM = m();
                    int iN = (iM * (n() + iM)) % l();
                }
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            n1 n1VarB = s0.b(s0.this);
            String str = this.q;
            byte[] bArr = this.r;
            this.o = 1;
            Object objD = n1VarB.d(str, bArr, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super byte[]> continuation) {
            int iM = ((m() + n()) * m()) % l();
            k();
            a aVarCreate = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return aVarCreate.invokeSuspend(unit);
        }
    }

    public s0(@NotNull n1 n1Var) {
        Intrinsics.checkNotNullParameter(n1Var, "network");
        this.a = n1Var;
    }

    public static int a() {
        return 69;
    }

    public static final /* synthetic */ n1 b(s0 s0Var) {
        int i = b;
        int i2 = d;
        int i3 = e;
        int i4 = ((i + i2) * i) % i3;
        int i5 = c;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                b = 65;
                c = 69;
            }
            b = 48;
            c = a();
        }
        return s0Var.a;
    }

    @Nullable
    public Object sendPayloadMultipart(@NotNull byte[] bArr, @NotNull String str, @NotNull Continuation<? super byte[]> continuation) {
        a aVar = new a(str, bArr, null);
        int i = b;
        if (((d + i) * i) % e != c) {
            b = 75;
            c = 2;
        }
        return rrdmyaixwdidvtq.p0.k("5003", "MMENetworkingSuspendable:sendPayloadMultipart:", aVar, continuation);
    }
}
