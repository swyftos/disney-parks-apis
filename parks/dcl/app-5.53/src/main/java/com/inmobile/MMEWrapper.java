package com.inmobile;

import android.content.Context;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import rrdmyaixwdidvtq.ψξψξξψψ;
import rrdmyaixwdidvtq.ψψψξψψψ;
import rrdmyaixwdidvtq.ψψψψξξψ;
import rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\u000b\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000eJ<\u0010\u000b\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u0015\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/inmobile/MMEWrapper;", "", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getImpl", "Lcom/inmobile/sse/MMEWrapperCommon;", "context", "Landroid/content/Context;", "getInstanceSuspendable", "Lcom/inmobile/MMEWrapperSuspendable;", "sendDeviceData", "", "callback", "Lcom/inmobile/MMEWrapperCallback;", "transactionId", "", "disclosureMap", "", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "start", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MMEWrapper {
    public static final MMEWrapper INSTANCE = new MMEWrapper();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));

    /* JADX INFO: renamed from: Ё04010401ЁЁЁЁ, reason: contains not printable characters */
    public static int f25904010401 = 1;

    /* JADX INFO: renamed from: Ё0401ЁЁЁЁЁ, reason: contains not printable characters */
    public static int f2600401 = 43;

    /* JADX INFO: renamed from: ЁЁ04010401ЁЁЁ, reason: contains not printable characters */
    public static int f26104010401 = 2;

    /* JADX INFO: renamed from: ЁЁ0401ЁЁЁЁ, reason: contains not printable characters */
    public static int f2620401;

    /* JADX INFO: renamed from: com.inmobile.MMEWrapper$θθπθπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEWrapper$sendDeviceData$2", f = "MMEWrapper.kt", i = {0, 1}, l = {103, 104, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED}, m = "invokeSuspend", n = {"impl", "impl"}, s = {"L$0", "L$0"})
    public static final class C0051 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ047404740474ѴѴ0474, reason: contains not printable characters */
        public final /* synthetic */ String f2630474047404740474;

        /* JADX INFO: renamed from: Ѵ0474Ѵ0474ѴѴ0474, reason: contains not printable characters */
        public int f264047404740474;

        /* JADX INFO: renamed from: ѴѴ04740474ѴѴ0474, reason: contains not printable characters */
        public final /* synthetic */ Context f265047404740474;

        /* JADX INFO: renamed from: ѴѴѴ0474ѴѴ0474, reason: contains not printable characters */
        public Object f26604740474;

        /* JADX INFO: renamed from: ѴѴѴѴ0474Ѵ0474, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f26704740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0051(Context context, String str, Map<MMEConstants.DISCLOSURES, Boolean> map, Continuation<? super C0051> continuation) {
            super(1, continuation);
            this.f265047404740474 = context;
            this.f2630474047404740474 = str;
            this.f26704740474 = map;
        }

        /* JADX INFO: renamed from: Ё0401040104010401ЁЁ, reason: contains not printable characters */
        public static int m3730401040104010401() {
            return 0;
        }

        /* JADX INFO: renamed from: Ё0401Ё04010401ЁЁ, reason: contains not printable characters */
        public static int m374040104010401() {
            return 1;
        }

        /* JADX INFO: renamed from: ЁЁ040104010401ЁЁ, reason: contains not printable characters */
        public static int m375040104010401() {
            return 2;
        }

        /* JADX INFO: renamed from: ЁЁЁ04010401ЁЁ, reason: contains not printable characters */
        public static int m37604010401() {
            return 29;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0051 c0051 = new C0051(this.f265047404740474, this.f2630474047404740474, this.f26704740474, continuation);
            int iM37604010401 = ((m37604010401() + m374040104010401()) * m37604010401()) % m375040104010401();
            m3730401040104010401();
            return c0051;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM37604010401 = ((m37604010401() + m374040104010401()) * m37604010401()) % m375040104010401();
            m3730401040104010401();
            int iM37604010402 = ((m37604010401() + m374040104010401()) * m37604010401()) % m375040104010401();
            m3730401040104010401();
            return m37704080408((Continuation) obj);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0084 A[RETURN] */
        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            ψψψξψψψ r1;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f264047404740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψξψψψ r7 = MMEWrapper.access$getImpl(MMEWrapper.INSTANCE, this.f265047404740474);
                int iM37604010401 = m37604010401();
                int iM374040104010401 = (iM37604010401 * (m374040104010401() + iM37604010401)) % m375040104010401();
                this.f26604740474 = r7;
                this.f264047404740474 = 1;
                if (r7.ЇЇ0407Ї0407ЇЇ(this) != coroutine_suspended) {
                    r1 = r7;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                r1 = (ψψψξψψψ) this.f26604740474;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                r1 = (ψψψξψψψ) this.f26604740474;
                ResultKt.throwOnFailure(obj);
            }
            String str = this.f2630474047404740474;
            Map<MMEConstants.DISCLOSURES, Boolean> map = this.f26704740474;
            int iM37604010402 = ((m37604010401() + m374040104010401()) * m37604010401()) % m375040104010401();
            m3730401040104010401();
            this.f26604740474 = null;
            this.f264047404740474 = 3;
            obj2 = r1.ЇЇЇ04070407ЇЇ(str, map, this);
            if (obj2 != coroutine_suspended) {
                return coroutine_suspended;
            }
            return obj2;
            this.f26604740474 = r1;
            this.f264047404740474 = 2;
            if (r1.ЇЇ040704070407ЇЇ(this) != coroutine_suspended) {
                String str2 = this.f2630474047404740474;
                Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.f26704740474;
                int iM37604010403 = ((m37604010401() + m374040104010401()) * m37604010401()) % m375040104010401();
                m3730401040104010401();
                this.f26604740474 = null;
                this.f264047404740474 = 3;
                obj2 = r1.ЇЇЇ04070407ЇЇ(str2, map2, this);
                if (obj2 != coroutine_suspended) {
                    return obj2;
                }
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: Ј0408Ј0408ЈЈЈ, reason: contains not printable characters */
        public final Object m37704080408(Continuation<? super Map<String, ?>> continuation) {
            C0051 c0051Create = create(continuation);
            if (((m37604010401() + m374040104010401()) * m37604010401()) % m375040104010401() != m3730401040104010401()) {
                int iM37604010401 = ((m37604010401() + m374040104010401()) * m37604010401()) % m375040104010401();
                m3730401040104010401();
            }
            return c0051Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEWrapper$θπθθπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEWrapper$sendDeviceData$1", f = "MMEWrapper.kt", i = {0, 1}, l = {78, 79, 80}, m = "invokeSuspend", n = {"impl", "impl"}, s = {"L$0", "L$0"})
    public static final class C0052 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474ѴѴѴ0474, reason: contains not printable characters */
        public final /* synthetic */ Context f268047404740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴѴѴ0474, reason: contains not printable characters */
        public Object f26904740474;

        /* JADX INFO: renamed from: ѴѴ0474ѴѴѴ0474, reason: contains not printable characters */
        public int f27004740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0052(Context context, Continuation<? super C0052> continuation) {
            super(1, continuation);
            this.f268047404740474 = context;
        }

        /* JADX INFO: renamed from: Ё04010401Ё0401ЁЁ, reason: contains not printable characters */
        public static int m378040104010401() {
            return 2;
        }

        /* JADX INFO: renamed from: Ё0401ЁЁ0401ЁЁ, reason: contains not printable characters */
        public static int m37904010401() {
            return 0;
        }

        /* JADX INFO: renamed from: ЁЁ0401Ё0401ЁЁ, reason: contains not printable characters */
        public static int m38004010401() {
            return 1;
        }

        /* JADX INFO: renamed from: ЁЁЁЁ0401ЁЁ, reason: contains not printable characters */
        public static int m3810401() {
            return 30;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C0052(this.f268047404740474, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3810401 = m3810401();
            if ((iM3810401 * (m38004010401() + iM3810401)) % m378040104010401() != 0) {
                int iM3810402 = m3810401();
                int iM38004010401 = (iM3810402 * (m38004010401() + iM3810402)) % m378040104010401();
            }
            return m3820408((Continuation) obj);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0087 A[RETURN] */
        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            ψψψξψψψ r1;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f27004740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iM3810401 = ((m3810401() + m38004010401()) * m3810401()) % m378040104010401();
                m37904010401();
                ψψψξψψψ r6 = MMEWrapper.access$getImpl(MMEWrapper.INSTANCE, this.f268047404740474);
                this.f26904740474 = r6;
                this.f27004740474 = 1;
                if (r6.ЇЇ0407Ї0407ЇЇ(this) != coroutine_suspended) {
                    r1 = r6;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                r1 = (ψψψξψψψ) this.f26904740474;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    int iM3810402 = ((m3810401() + m38004010401()) * m3810401()) % m378040104010401();
                    m37904010401();
                    throw illegalStateException;
                }
                r1 = (ψψψξψψψ) this.f26904740474;
                ResultKt.throwOnFailure(obj);
            }
            this.f26904740474 = null;
            this.f27004740474 = 3;
            obj2 = r1.ЇЇЇ04070407ЇЇ((String) null, (Map) null, this);
            if (obj2 != coroutine_suspended) {
                return coroutine_suspended;
            }
            return obj2;
            this.f26904740474 = r1;
            this.f27004740474 = 2;
            if (r1.ЇЇ040704070407ЇЇ(this) != coroutine_suspended) {
                this.f26904740474 = null;
                this.f27004740474 = 3;
                obj2 = r1.ЇЇЇ04070407ЇЇ((String) null, (Map) null, this);
                if (obj2 != coroutine_suspended) {
                    return obj2;
                }
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: ЈЈЈ0408ЈЈЈ, reason: contains not printable characters */
        public final Object m3820408(Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException {
            C0052 c0052Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM3810401 = ((m3810401() + m38004010401()) * m3810401()) % m378040104010401();
            m37904010401();
            Object objInvokeSuspend = c0052Create.invokeSuspend(unit);
            int iM3810402 = m3810401();
            int iM38004010401 = (iM3810402 * (m38004010401() + iM3810402)) % m378040104010401();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEWrapper$θππθπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEWrapper$start$1", f = "MMEWrapper.kt", i = {0}, l = {61, 62}, m = "invokeSuspend", n = {"impl"}, s = {"L$0"})
    public static final class C0053 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474Ѵ0474Ѵ0474, reason: contains not printable characters */
        public final /* synthetic */ Context f2710474047404740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴ0474Ѵ0474, reason: contains not printable characters */
        public Object f272047404740474;

        /* JADX INFO: renamed from: ѴѴ0474Ѵ0474Ѵ0474, reason: contains not printable characters */
        public int f273047404740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0053(Context context, Continuation<? super C0053> continuation) {
            super(1, continuation);
            this.f2710474047404740474 = context;
        }

        /* JADX INFO: renamed from: Ё04010401ЁЁ0401Ё, reason: contains not printable characters */
        public static int m383040104010401() {
            return 2;
        }

        /* JADX INFO: renamed from: Ё0401ЁЁЁ0401Ё, reason: contains not printable characters */
        public static int m38404010401() {
            return 0;
        }

        /* JADX INFO: renamed from: ЁЁ0401ЁЁ0401Ё, reason: contains not printable characters */
        public static int m38504010401() {
            return 1;
        }

        /* JADX INFO: renamed from: ЁЁЁЁЁ0401Ё, reason: contains not printable characters */
        public static int m3860401() {
            return 80;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0053 c0053 = new C0053(this.f2710474047404740474, continuation);
            if (((m3860401() + m38504010401()) * m3860401()) % m383040104010401() != m38404010401()) {
                int iM3860401 = ((m3860401() + m38504010401()) * m3860401()) % m383040104010401();
                m38404010401();
            }
            return c0053;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM38704080408 = m38704080408((Continuation) obj);
            int iM3860401 = ((m3860401() + m38504010401()) * m3860401()) % m383040104010401();
            m38404010401();
            return objM38704080408;
        }

        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            ψψψξψψψ r1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f273047404740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r1 = MMEWrapper.access$getImpl(MMEWrapper.INSTANCE, this.f2710474047404740474);
                this.f272047404740474 = r1;
                this.f273047404740474 = 1;
                if (r1.ЇЇ0407Ї0407ЇЇ(this) != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            r1 = (ψψψξψψψ) this.f272047404740474;
            ResultKt.throwOnFailure(obj);
            int iM3860401 = m3860401();
            int iM38504010401 = (iM3860401 * (m38504010401() + iM3860401)) % m383040104010401();
            int iM3860402 = ((m3860401() + m38504010401()) * m3860401()) % m383040104010401();
            m38404010401();
            this.f272047404740474 = null;
            this.f273047404740474 = 2;
            Object obj2 = r1.ЇЇ040704070407ЇЇ(this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: ЈЈ04080408ЈЈЈ, reason: contains not printable characters */
        public final Object m38704080408(Continuation<? super Map<String, ?>> continuation) {
            int iM3860401 = m3860401();
            int iM38504010401 = (iM3860401 * (m38504010401() + iM3860401)) % m383040104010401();
            C0053 c0053Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM3860402 = ((m3860401() + m38504010401()) * m3860401()) % m383040104010401();
            m38404010401();
            return c0053Create.invokeSuspend(unit);
        }
    }

    private MMEWrapper() {
    }

    public static final /* synthetic */ ψψψξψψψ access$getImpl(MMEWrapper mMEWrapper, Context context) throws InvalidParameterException {
        ψψψξψψψ impl = mMEWrapper.getImpl(context);
        int i = f2600401;
        if ((i * (f25904010401 + i)) % f26104010401 != 0) {
            f2600401 = 22;
            f2620401 = m37104010401();
        }
        return impl;
    }

    private final ψψψξψψψ getImpl(Context context) throws InvalidParameterException {
        int i = f2600401;
        if (((f25904010401 + i) * i) % m3720401() != f2620401) {
            f2600401 = m37104010401();
            f2620401 = 45;
        }
        if (context == null) {
            throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_APP, "Context is null during initialize");
        }
        ψψψψξξψ r1 = ψξψξξψψ.ъъъ044Aъ044Aъ.ЇЇ0407ЇЇ0407Ї(context);
        int iM37104010401 = m37104010401();
        if ((iM37104010401 * (f25904010401 + iM37104010401)) % m3720401() != 0) {
            f2600401 = m37104010401();
            f2620401 = m37104010401();
        }
        return r1.Щ0429Щ0429ЩЩЩ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendDeviceData$default(MMEWrapper mMEWrapper, Context context, String str, Map map, MMEWrapperCallback mMEWrapperCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            int i2 = f2600401;
            if (((f25904010401 + i2) * i2) % f26104010401 != f2620401) {
                f2600401 = m37104010401();
                f2620401 = 98;
            }
            str = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        int i3 = f2600401;
        if ((i3 * (f25904010401 + i3)) % f26104010401 != 0) {
            f2600401 = m37104010401();
            f2620401 = 99;
        }
        mMEWrapper.sendDeviceData(context, str, map, mMEWrapperCallback);
    }

    /* JADX INFO: renamed from: Ё040104010401ЁЁЁ, reason: contains not printable characters */
    public static int m370040104010401() {
        return 1;
    }

    /* JADX INFO: renamed from: Ё0401Ё0401ЁЁЁ, reason: contains not printable characters */
    public static int m37104010401() {
        return 5;
    }

    /* JADX INFO: renamed from: ЁЁЁ0401ЁЁЁ, reason: contains not printable characters */
    public static int m3720401() {
        return 2;
    }

    public final MMEWrapperSuspendable getInstanceSuspendable(Context context) {
        int i = f2600401;
        if (((f25904010401 + i) * i) % f26104010401 != f2620401) {
            f2600401 = 78;
            f2620401 = 75;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        return ψξψξξψψ.ъъъ044Aъ044Aъ.ЇЇ0407ЇЇ0407Ї(context).ЩЩ04290429ЩЩЩ();
    }

    public final void sendDeviceData(Context context, MMEWrapperCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = scope;
        C0052 c0052 = new C0052(context, null);
        int i = f2600401;
        int iM370040104010401 = i * (m370040104010401() + i);
        int i2 = f26104010401;
        if (iM370040104010401 % i2 != 0) {
            f2600401 = 97;
            f2620401 = 19;
            if ((97 * (f25904010401 + 97)) % i2 != 0) {
                f2600401 = 12;
                f2620401 = 27;
            }
        }
        ϕΰΰΰϕϕΰ.Ф04240424Ф042404240424(coroutineScope, "9002", "MMEWrapper:sendDeviceData:", callback, c0052);
    }

    public final void sendDeviceData(Context context, String transactionId, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEWrapperCallback callback) {
        int i = f2600401;
        if (((f25904010401 + i) * i) % f26104010401 != f2620401) {
            f2600401 = 79;
            f2620401 = m37104010401();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = scope;
        if (((m37104010401() + f25904010401) * m37104010401()) % f26104010401 != f2620401) {
            f2600401 = 37;
            f2620401 = 42;
        }
        ϕΰΰΰϕϕΰ.Ф04240424Ф042404240424(coroutineScope, "9000", "MMEWrapper:sendDeviceData:", callback, new C0051(context, transactionId, disclosureMap, null));
    }

    public final void start(Context context, MMEWrapperCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = scope;
        if (((f2600401 + m370040104010401()) * f2600401) % f26104010401 != f2620401) {
            f2600401 = m37104010401();
            f2620401 = 74;
        }
        int i = f2600401;
        if ((i * (m370040104010401() + i)) % f26104010401 != 0) {
            f2600401 = 16;
            f2620401 = m37104010401();
        }
        ϕΰΰΰϕϕΰ.Ф04240424Ф042404240424(coroutineScope, "9001", "MMEWrapper:start:", callback, new C0053(context, null));
    }
}
