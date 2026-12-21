package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.ewcs.ConsentTokenErrorClassifier;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J!\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/inmobile/sse/MMENetworkingSuspendableImpl;", "Lcom/inmobile/MMENetworkingSuspendable;", ConsentTokenErrorClassifier.CATEGORY_NETWORK, "Lcom/inmobile/sse/networking/NetworkRequestService;", "(Lcom/inmobile/sse/networking/NetworkRequestService;)V", "sendPayloadMultipart", "", "data", "serverUrl", "", "([BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0408 implements MMENetworkingSuspendable {

    /* JADX INFO: renamed from: Г041304130413ГГГ, reason: contains not printable characters */
    public static int f1656041304130413 = 1;

    /* JADX INFO: renamed from: Г0413Г0413ГГГ, reason: contains not printable characters */
    public static int f165704130413 = 50;

    /* JADX INFO: renamed from: ГГ04130413ГГГ, reason: contains not printable characters */
    public static int f165804130413 = 0;

    /* JADX INFO: renamed from: ГГГГ0413ГГ, reason: contains not printable characters */
    public static int f16590413 = 2;

    /* JADX INFO: renamed from: ЬЬ042CЬ042CЬ042C, reason: contains not printable characters */
    private final C0483 f1660042C042C042C;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυϒυϒϒυ$ϒϒυυϒϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMENetworkingSuspendableImpl$sendPayloadMultipart$2", f = "MMENetworkingSuspendableImpl.kt", i = {}, l = {16}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0409 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ь042C042CЬ042CЬ042C, reason: contains not printable characters */
        public int f1661042C042C042C042C;

        /* JADX INFO: renamed from: Ь042CЬ042C042CЬ042C, reason: contains not printable characters */
        public final /* synthetic */ String f1662042C042C042C042C;

        /* JADX INFO: renamed from: ЬЬ042C042C042CЬ042C, reason: contains not printable characters */
        public final /* synthetic */ byte[] f1663042C042C042C042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0409(String str, byte[] bArr, Continuation<? super C0409> continuation) {
            super(1, continuation);
            this.f1662042C042C042C042C = str;
            this.f1663042C042C042C042C = bArr;
        }

        /* JADX INFO: renamed from: Г04130413Г0413ГГ, reason: contains not printable characters */
        public static int m3580041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: Г0413Г04130413ГГ, reason: contains not printable characters */
        public static int m3581041304130413() {
            return 2;
        }

        /* JADX INFO: renamed from: ГГ0413Г0413ГГ, reason: contains not printable characters */
        public static int m358204130413() {
            return 28;
        }

        /* JADX INFO: renamed from: ГГГ04130413ГГ, reason: contains not printable characters */
        public static int m358304130413() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            if (((m358204130413() + m358304130413()) * m358204130413()) % m3581041304130413() != m3580041304130413()) {
                int iM358204130413 = m358204130413();
                int iM358304130413 = (iM358204130413 * (m358304130413() + iM358204130413)) % m3581041304130413();
            }
            return C0408.this.new C0409(this.f1662042C042C042C042C, this.f1663042C042C042C042C, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM358204130413 = ((m358204130413() + m358304130413()) * m358204130413()) % m3581041304130413();
            m3580041304130413();
            int iM358204130414 = m358204130413();
            int iM358304130413 = (iM358204130414 * (m358304130413() + iM358204130414)) % m3581041304130413();
            return m3584045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1661042C042C042C042C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (((m358204130413() + m358304130413()) * m358204130413()) % m3581041304130413() != m3580041304130413()) {
                    int iM358204130413 = m358204130413();
                    int iM358304130413 = (iM358204130413 * (m358304130413() + iM358204130413)) % m3581041304130413();
                }
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0483 c0483M3579045C045C = C0408.m3579045C045C(C0408.this);
            String str = this.f1662042C042C042C042C;
            byte[] bArr = this.f1663042C042C042C042C;
            this.f1661042C042C042C042C = 1;
            Object objM398904240424 = c0483M3579045C045C.m398904240424(str, bArr, this);
            return objM398904240424 == coroutine_suspended ? coroutine_suspended : objM398904240424;
        }

        /* JADX INFO: renamed from: ќ045C045Cќќќ045C, reason: contains not printable characters */
        public final Object m3584045C045C045C(Continuation<? super byte[]> continuation) {
            int iM358204130413 = ((m358204130413() + m358304130413()) * m358204130413()) % m3581041304130413();
            m3580041304130413();
            C0409 c0409Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM358204130414 = ((m358204130413() + m358304130413()) * m358204130413()) % m3581041304130413();
            m3580041304130413();
            return c0409Create.invokeSuspend(unit);
        }
    }

    public C0408(C0483 c0483) {
        Intrinsics.checkNotNullParameter(c0483, ConsentTokenErrorClassifier.CATEGORY_NETWORK);
        this.f1660042C042C042C = c0483;
    }

    /* JADX INFO: renamed from: Г0413ГГ0413ГГ, reason: contains not printable characters */
    public static int m357804130413() {
        return 69;
    }

    /* JADX INFO: renamed from: ќќќ045Cќќ045C, reason: contains not printable characters */
    public static final /* synthetic */ C0483 m3579045C045C(C0408 c0408) {
        int i = f165704130413;
        int i2 = f1656041304130413;
        int i3 = f16590413;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f165804130413;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f165704130413 = 65;
                f165804130413 = 69;
            }
            f165704130413 = 48;
            f165804130413 = m357804130413();
        }
        return c0408.f1660042C042C042C;
    }

    public Object sendPayloadMultipart(byte[] bArr, String str, Continuation<? super byte[]> continuation) {
        C0409 c0409 = new C0409(str, bArr, null);
        int i = f165704130413;
        if (((f1656041304130413 + i) * i) % f16590413 != f165804130413) {
            f165704130413 = 75;
            f165804130413 = 2;
        }
        return C0433.m3715042404240424("5003", "MMENetworkingSuspendable:sendPayloadMultipart:", c0409, continuation);
    }
}
