package rrdmyaixwdidvtq;

import com.inmobile.MMEConstants;
import com.inmobile.MMEWrapperSuspendable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξψψξψψ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J=\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/MMEWrapperSuspendableImpl;", "Lcom/inmobile/MMEWrapperSuspendable;", "impl", "Lcom/inmobile/sse/MMEWrapperCommon;", "(Lcom/inmobile/sse/MMEWrapperCommon;)V", "sendDeviceData", "", "", "", "transactionId", "disclosureMap", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0573 implements MMEWrapperSuspendable {

    /* JADX INFO: renamed from: Ћ040B040B040B040B040BЋ, reason: contains not printable characters */
    public static int f4034040B040B040B040B040B = 3;

    /* JADX INFO: renamed from: Ћ040BЋЋЋЋ040B, reason: contains not printable characters */
    public static int f4035040B040B = 2;

    /* JADX INFO: renamed from: ЋЋЋ040BЋЋ040B, reason: contains not printable characters */
    public static int f4036040B040B = 0;

    /* JADX INFO: renamed from: ЋЋЋЋЋЋ040B, reason: contains not printable characters */
    public static int f4037040B = 1;

    /* JADX INFO: renamed from: цццц0446ц0446, reason: contains not printable characters */
    private final C0579 f403804460446;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξψψξψψ$ψξξψξψψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEWrapperSuspendableImpl$start$2", f = "MMEWrapperSuspendableImpl.kt", i = {}, l = {18, 19}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0574 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: ц0446ц04460446ц0446, reason: contains not printable characters */
        public int f40390446044604460446;

        public C0574(Continuation<? super C0574> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: Ћ040B040BЋ040BЋ040B, reason: contains not printable characters */
        public static int m10560040B040B040B040B() {
            return 1;
        }

        /* JADX INFO: renamed from: Ћ040BЋЋ040BЋ040B, reason: contains not printable characters */
        public static int m10561040B040B040B() {
            return 17;
        }

        /* JADX INFO: renamed from: ЋЋ040BЋ040BЋ040B, reason: contains not printable characters */
        public static int m10562040B040B040B() {
            return 0;
        }

        /* JADX INFO: renamed from: ЋЋЋ040B040BЋ040B, reason: contains not printable characters */
        public static int m10563040B040B040B() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            if (((m10561040B040B040B() + m10560040B040B040B040B()) * m10561040B040B040B()) % m10563040B040B040B() != m10562040B040B040B()) {
                int iM10561040B040B040B = ((m10561040B040B040B() + m10560040B040B040B040B()) * m10561040B040B040B()) % m10563040B040B040B();
                m10562040B040B040B();
            }
            return C0573.this.new C0574(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Map<String, ?>> continuation) {
            int iM10561040B040B040B = ((m10561040B040B040B() + m10560040B040B040B040B()) * m10561040B040B040B()) % m10563040B040B040B();
            m10562040B040B040B();
            int iM10561040B040B040B2 = ((m10561040B040B040B() + m10560040B040B040B040B()) * m10561040B040B040B()) % m10563040B040B040B();
            m10562040B040B040B();
            return m105640407(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f40390446044604460446;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0579 c0579M1055704070407 = C0573.m1055704070407(C0573.this);
                this.f40390446044604460446 = 1;
                if (c0579M1055704070407.m1058404070407(this) != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iM10561040B040B040B = ((m10561040B040B040B() + m10560040B040B040B040B()) * m10561040B040B040B()) % m10563040B040B040B();
                m10562040B040B040B();
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            int iM10561040B040B040B2 = m10561040B040B040B();
            int iM10560040B040B040B040B = (iM10561040B040B040B2 * (m10560040B040B040B040B() + iM10561040B040B040B2)) % m10563040B040B040B();
            C0579 c0579M1055704070408 = C0573.m1055704070407(C0573.this);
            this.f40390446044604460446 = 2;
            Object objM10583040704070407 = c0579M1055704070408.m10583040704070407(this);
            return objM10583040704070407 == coroutine_suspended ? coroutine_suspended : objM10583040704070407;
        }

        /* JADX INFO: renamed from: ЇЇЇЇЇ0407Ї, reason: contains not printable characters */
        public final Object m105640407(Continuation<? super Map<String, ?>> continuation) {
            return ((C0574) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξψψξψψ$ψψξψξψψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEWrapperSuspendableImpl$sendDeviceData$2", f = "MMEWrapperSuspendableImpl.kt", i = {}, l = {31, 32, 33}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0575 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: ц04460446ц0446ц0446, reason: contains not printable characters */
        public final /* synthetic */ String f40410446044604460446;

        /* JADX INFO: renamed from: ц0446цц0446ц0446, reason: contains not printable characters */
        public int f4042044604460446;

        /* JADX INFO: renamed from: ццц04460446ц0446, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f4044044604460446;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0575(String str, Map<MMEConstants.DISCLOSURES, Boolean> map, Continuation<? super C0575> continuation) {
            super(1, continuation);
            this.f40410446044604460446 = str;
            this.f4044044604460446 = map;
        }

        /* JADX INFO: renamed from: Ћ040B040B040BЋЋ040B, reason: contains not printable characters */
        public static int m10565040B040B040B040B() {
            return 1;
        }

        /* JADX INFO: renamed from: Ћ040BЋ040BЋЋ040B, reason: contains not printable characters */
        public static int m10566040B040B040B() {
            return 21;
        }

        /* JADX INFO: renamed from: ЋЋ040B040BЋЋ040B, reason: contains not printable characters */
        public static int m10567040B040B040B() {
            return 0;
        }

        /* JADX INFO: renamed from: ЋЋЋЋ040BЋ040B, reason: contains not printable characters */
        public static int m10568040B040B() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0575 c0575 = C0573.this.new C0575(this.f40410446044604460446, this.f4044044604460446, continuation);
            int iM10566040B040B040B = ((m10566040B040B040B() + m10565040B040B040B040B()) * m10566040B040B040B()) % m10568040B040B();
            m10567040B040B040B();
            int iM10566040B040B040B2 = ((m10566040B040B040B() + m10565040B040B040B040B()) * m10566040B040B040B()) % m10568040B040B();
            m10567040B040B040B();
            return c0575;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Map<String, ?>> continuation) {
            if (((m10566040B040B040B() + m10565040B040B040B040B()) * m10566040B040B040B()) % m10568040B040B() != m10567040B040B040B()) {
                int iM10566040B040B040B = m10566040B040B040B();
                int iM10565040B040B040B040B = (iM10566040B040B040B * (m10565040B040B040B040B() + iM10566040B040B040B)) % m10568040B040B();
            }
            return m105690407040704070407(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0085 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM1058504070407;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f4042044604460446;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0579 c0579M1055704070407 = C0573.m1055704070407(C0573.this);
                int iM10566040B040B040B = ((m10566040B040B040B() + m10565040B040B040B040B()) * m10566040B040B040B()) % m10568040B040B();
                m10567040B040B040B();
                this.f4042044604460446 = 1;
                if (c0579M1055704070407.m1058404070407(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
            }
            int iM10566040B040B040B2 = ((m10566040B040B040B() + m10565040B040B040B040B()) * m10566040B040B040B()) % m10568040B040B();
            m10567040B040B040B();
            C0579 c0579M1055704070408 = C0573.m1055704070407(C0573.this);
            String str = this.f40410446044604460446;
            Map<MMEConstants.DISCLOSURES, Boolean> map = this.f4044044604460446;
            this.f4042044604460446 = 3;
            objM1058504070407 = c0579M1055704070408.m1058504070407(str, map, this);
            if (objM1058504070407 != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objM1058504070407;
            C0579 c0579M1055704070409 = C0573.m1055704070407(C0573.this);
            this.f4042044604460446 = 2;
            if (c0579M1055704070409.m10583040704070407(this) != coroutine_suspended) {
                int iM10566040B040B040B3 = ((m10566040B040B040B() + m10565040B040B040B040B()) * m10566040B040B040B()) % m10568040B040B();
                m10567040B040B040B();
                C0579 c0579M10557040704010 = C0573.m1055704070407(C0573.this);
                String str2 = this.f40410446044604460446;
                Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.f4044044604460446;
                this.f4042044604460446 = 3;
                objM1058504070407 = c0579M10557040704010.m1058504070407(str2, map2, this);
                if (objM1058504070407 != coroutine_suspended) {
                    return objM1058504070407;
                }
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: Ї0407040704070407ЇЇ, reason: contains not printable characters */
        public final Object m105690407040704070407(Continuation<? super Map<String, ?>> continuation) {
            int iM10566040B040B040B = m10566040B040B040B();
            int iM10565040B040B040B040B = m10565040B040B040B040B();
            int iM10566040B040B040B2 = ((m10566040B040B040B() + m10565040B040B040B040B()) * m10566040B040B040B()) % m10568040B040B();
            m10567040B040B040B();
            int iM10566040B040B040B3 = ((iM10566040B040B040B + iM10565040B040B040B040B) * m10566040B040B040B()) % m10568040B040B();
            m10567040B040B040B();
            return ((C0575) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public C0573(C0579 impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f403804460446 = impl;
    }

    /* JADX INFO: renamed from: Ї0407ЇЇЇ0407Ї, reason: contains not printable characters */
    public static final /* synthetic */ C0579 m1055704070407(C0573 c0573) {
        C0579 c0579 = c0573.f403804460446;
        int i = f4034040B040B040B040B040B;
        if ((i * (m10558040B040B040B() + i)) % f4035040B040B != 0) {
            f4034040B040B040B040B040B = 17;
            f4036040B040B = 26;
        }
        return c0579;
    }

    /* JADX INFO: renamed from: Ћ040B040BЋЋЋ040B, reason: contains not printable characters */
    public static int m10558040B040B040B() {
        return 1;
    }

    /* JADX INFO: renamed from: ЋЋ040BЋЋЋ040B, reason: contains not printable characters */
    public static int m10559040B040B() {
        return 99;
    }

    @Override // com.inmobile.MMEWrapperSuspendable
    public Object sendDeviceData(String str, Map<MMEConstants.DISCLOSURES, Boolean> map, Continuation<? super Map<String, ?>> continuation) {
        int i = f4034040B040B040B040B040B;
        if (((f4037040B + i) * i) % f4035040B040B != f4036040B040B) {
            f4034040B040B040B040B040B = 16;
            f4036040B040B = 74;
        }
        C0575 c0575 = new C0575(str, map, null);
        int i2 = f4034040B040B040B040B040B;
        if ((i2 * (f4037040B + i2)) % f4035040B040B != 0) {
            f4034040B040B040B040B040B = 47;
            f4036040B040B = m10559040B040B();
        }
        return C0666.m11045042404240424("9002", "MMEWrapperSuspendable:sendDeviceData:", c0575, continuation);
    }

    @Override // com.inmobile.MMEWrapperSuspendable
    public Object start(Continuation<? super Map<String, ?>> continuation) {
        C0574 c0574 = new C0574(null);
        int i = f4034040B040B040B040B040B;
        if ((i * (f4037040B + i)) % f4035040B040B != 0) {
            f4034040B040B040B040B040B = 90;
            f4037040B = m10559040B040B();
        }
        return C0666.m11045042404240424("9001", "MMEWrapperSuspendable:start:", c0574, continuation);
    }
}
