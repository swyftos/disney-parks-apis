package rrdmyaixwdidvtq;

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

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυϒυϒϒυ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J!\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/inmobile/sse/MMENetworkingSuspendableImpl;", "Lcom/inmobile/MMENetworkingSuspendable;", "network", "Lcom/inmobile/sse/networking/NetworkRequestService;", "(Lcom/inmobile/sse/networking/NetworkRequestService;)V", "sendPayloadMultipart", "", "data", "serverUrl", "", "([BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0641 implements MMENetworkingSuspendable {

    /* JADX INFO: renamed from: Г041304130413ГГГ, reason: contains not printable characters */
    public static int f4319041304130413 = 1;

    /* JADX INFO: renamed from: Г0413Г0413ГГГ, reason: contains not printable characters */
    public static int f432004130413 = 50;

    /* JADX INFO: renamed from: ГГ04130413ГГГ, reason: contains not printable characters */
    public static int f432104130413 = 0;

    /* JADX INFO: renamed from: ГГГГ0413ГГ, reason: contains not printable characters */
    public static int f43220413 = 2;

    /* JADX INFO: renamed from: ЬЬ042CЬ042CЬ042C, reason: contains not printable characters */
    private final C0716 f4323042C042C042C;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυϒυϒϒυ$ϒϒυυϒϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMENetworkingSuspendableImpl$sendPayloadMultipart$2", f = "MMENetworkingSuspendableImpl.kt", i = {}, l = {16}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0642 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ь042C042CЬ042CЬ042C, reason: contains not printable characters */
        public int f4324042C042C042C042C;

        /* JADX INFO: renamed from: Ь042CЬ042C042CЬ042C, reason: contains not printable characters */
        public final /* synthetic */ String f4325042C042C042C042C;

        /* JADX INFO: renamed from: ЬЬ042C042C042CЬ042C, reason: contains not printable characters */
        public final /* synthetic */ byte[] f4326042C042C042C042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0642(String str, byte[] bArr, Continuation<? super C0642> continuation) {
            super(1, continuation);
            this.f4325042C042C042C042C = str;
            this.f4326042C042C042C042C = bArr;
        }

        /* JADX INFO: renamed from: Г04130413Г0413ГГ, reason: contains not printable characters */
        public static int m10910041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: Г0413Г04130413ГГ, reason: contains not printable characters */
        public static int m10911041304130413() {
            return 2;
        }

        /* JADX INFO: renamed from: ГГ0413Г0413ГГ, reason: contains not printable characters */
        public static int m1091204130413() {
            return 28;
        }

        /* JADX INFO: renamed from: ГГГ04130413ГГ, reason: contains not printable characters */
        public static int m1091304130413() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            if (((m1091204130413() + m1091304130413()) * m1091204130413()) % m10911041304130413() != m10910041304130413()) {
                int iM1091204130413 = m1091204130413();
                int iM1091304130413 = (iM1091204130413 * (m1091304130413() + iM1091204130413)) % m10911041304130413();
            }
            return C0641.this.new C0642(this.f4325042C042C042C042C, this.f4326042C042C042C042C, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) {
            int iM1091204130413 = ((m1091204130413() + m1091304130413()) * m1091204130413()) % m10911041304130413();
            m10910041304130413();
            int iM1091204130414 = m1091204130413();
            int iM1091304130413 = (iM1091204130414 * (m1091304130413() + iM1091204130414)) % m10911041304130413();
            return m10914045C045C045C(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f4324042C042C042C042C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (((m1091204130413() + m1091304130413()) * m1091204130413()) % m10911041304130413() != m10910041304130413()) {
                    int iM1091204130413 = m1091204130413();
                    int iM1091304130413 = (iM1091204130413 * (m1091304130413() + iM1091204130413)) % m10911041304130413();
                }
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0716 c0716M10909045C045C = C0641.m10909045C045C(C0641.this);
            String str = this.f4325042C042C042C042C;
            byte[] bArr = this.f4326042C042C042C042C;
            this.f4324042C042C042C042C = 1;
            Object objM1131904240424 = c0716M10909045C045C.m1131904240424(str, bArr, this);
            return objM1131904240424 == coroutine_suspended ? coroutine_suspended : objM1131904240424;
        }

        /* JADX INFO: renamed from: ќ045C045Cќќќ045C, reason: contains not printable characters */
        public final Object m10914045C045C045C(Continuation<? super byte[]> continuation) {
            int iM1091204130413 = ((m1091204130413() + m1091304130413()) * m1091204130413()) % m10911041304130413();
            m10910041304130413();
            C0642 c0642 = (C0642) create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM1091204130414 = ((m1091204130413() + m1091304130413()) * m1091204130413()) % m10911041304130413();
            m10910041304130413();
            return c0642.invokeSuspend(unit);
        }
    }

    public C0641(C0716 network) {
        Intrinsics.checkNotNullParameter(network, "network");
        this.f4323042C042C042C = network;
    }

    /* JADX INFO: renamed from: Г0413ГГ0413ГГ, reason: contains not printable characters */
    public static int m1090804130413() {
        return 69;
    }

    /* JADX INFO: renamed from: ќќќ045Cќќ045C, reason: contains not printable characters */
    public static final /* synthetic */ C0716 m10909045C045C(C0641 c0641) {
        int i = f432004130413;
        int i2 = f4319041304130413;
        int i3 = f43220413;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f432104130413;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f432004130413 = 65;
                f432104130413 = 69;
            }
            f432004130413 = 48;
            f432104130413 = m1090804130413();
        }
        return c0641.f4323042C042C042C;
    }

    @Override // com.inmobile.MMENetworkingSuspendable
    public Object sendPayloadMultipart(byte[] bArr, String str, Continuation<? super byte[]> continuation) {
        C0642 c0642 = new C0642(str, bArr, null);
        int i = f432004130413;
        if (((f4319041304130413 + i) * i) % f43220413 != f432104130413) {
            f432004130413 = 75;
            f432104130413 = 2;
        }
        return C0666.m11045042404240424("5003", "MMENetworkingSuspendable:sendPayloadMultipart:", c0642, continuation);
    }
}
