package com.coroutines;

import android.content.Context;
import gq0.r0;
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
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import rrdmyaixwdidvtq.k0;
import rrdmyaixwdidvtq.n0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJC\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/inmobile/MMEWrapper;", MMEConstants.EMPTY, "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/inmobile/MMEWrapperSuspendable;", "getInstanceSuspendable", "(Landroid/content/Context;)Lcom/inmobile/MMEWrapperSuspendable;", "Lcom/inmobile/MMEWrapperCallback;", "callback", MMEConstants.EMPTY, "start", "(Landroid/content/Context;Lcom/inmobile/MMEWrapperCallback;)V", "sendDeviceData", MMEConstants.EMPTY, "transactionId", MMEConstants.EMPTY, "Lcom/inmobile/MMEConstants$DISCLOSURES;", MMEConstants.EMPTY, "disclosureMap", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEWrapperCallback;)V", "Lcom/inmobile/sse/MMEWrapperCommon;", "getImpl", "(Landroid/content/Context;)Lcom/inmobile/sse/MMEWrapperCommon;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MMEWrapper {
    public static final MMEWrapper INSTANCE = new MMEWrapper();
    private static final p0 scope = q0.a(g1.a().plus(b3.b((f2) null, 1, (Object) null)));

    /* JADX INFO: renamed from: Ё04010401ЁЁЁЁ, reason: contains not printable characters */
    public static int f25904010401 = 1;

    /* JADX INFO: renamed from: Ё0401ЁЁЁЁЁ, reason: contains not printable characters */
    public static int f2600401 = 43;

    /* JADX INFO: renamed from: ЁЁ04010401ЁЁЁ, reason: contains not printable characters */
    public static int f26104010401 = 2;

    /* JADX INFO: renamed from: ЁЁ0401ЁЁЁЁ, reason: contains not printable characters */
    public static int f2620401;

    /* JADX INFO: renamed from: com.inmobile.MMEWrapper$θθπθπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY, MMEConstants.EMPTY, MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEWrapper$sendDeviceData$2", f = "MMEWrapper.kt", i = {InMobileRootLogCallback.f2004420442, 1}, l = {103, 104, 105}, m = "invokeSuspend", n = {"impl", "impl"}, s = {"L$0", "L$0"})
    public static final class C0048 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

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
        public C0048(Context context, String str, Map<MMEConstants.DISCLOSURES, Boolean> map, Continuation<? super C0048> continuation) {
            super(1, continuation);
            this.f265047404740474 = context;
            this.f2630474047404740474 = str;
            this.f26704740474 = map;
        }

        /* JADX INFO: renamed from: Ё0401040104010401ЁЁ, reason: contains not printable characters */
        public static int m3460401040104010401() {
            return 0;
        }

        /* JADX INFO: renamed from: Ё0401Ё04010401ЁЁ, reason: contains not printable characters */
        public static int m347040104010401() {
            return 1;
        }

        /* JADX INFO: renamed from: ЁЁ040104010401ЁЁ, reason: contains not printable characters */
        public static int m348040104010401() {
            return 2;
        }

        /* JADX INFO: renamed from: ЁЁЁ04010401ЁЁ, reason: contains not printable characters */
        public static int m34904010401() {
            return 29;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0048 c0048 = new C0048(this.f265047404740474, this.f2630474047404740474, this.f26704740474, continuation);
            int iM34904010401 = ((m34904010401() + m347040104010401()) * m34904010401()) % m348040104010401();
            m3460401040104010401();
            return c0048;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM34904010401 = ((m34904010401() + m347040104010401()) * m34904010401()) % m348040104010401();
            m3460401040104010401();
            int iM34904010402 = ((m34904010401() + m347040104010401()) * m34904010401()) % m348040104010401();
            m3460401040104010401();
            return m35004080408((Continuation) obj);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0084 A[RETURN] */
        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            r0 r0Var;
            Object objG;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f264047404740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0VarAccess$getImpl = MMEWrapper.access$getImpl(MMEWrapper.INSTANCE, this.f265047404740474);
                int iM34904010401 = m34904010401();
                int iM347040104010401 = (iM34904010401 * (m347040104010401() + iM34904010401)) % m348040104010401();
                this.f26604740474 = r0VarAccess$getImpl;
                this.f264047404740474 = 1;
                if (r0VarAccess$getImpl.f(this) != coroutine_suspended) {
                    r0Var = r0VarAccess$getImpl;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                r0Var = (r0) this.f26604740474;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                r0Var = (r0) this.f26604740474;
                ResultKt.throwOnFailure(obj);
            }
            String str = this.f2630474047404740474;
            Map<MMEConstants.DISCLOSURES, Boolean> map = this.f26704740474;
            int iM34904010402 = ((m34904010401() + m347040104010401()) * m34904010401()) % m348040104010401();
            m3460401040104010401();
            this.f26604740474 = null;
            this.f264047404740474 = 3;
            objG = r0Var.g(str, map, this);
            if (objG != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objG;
            this.f26604740474 = r0Var;
            this.f264047404740474 = 2;
            if (r0Var.e(this) != coroutine_suspended) {
                String str2 = this.f2630474047404740474;
                Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.f26704740474;
                int iM34904010403 = ((m34904010401() + m347040104010401()) * m34904010401()) % m348040104010401();
                m3460401040104010401();
                this.f26604740474 = null;
                this.f264047404740474 = 3;
                objG = r0Var.g(str2, map2, this);
                if (objG != coroutine_suspended) {
                    return objG;
                }
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: Ј0408Ј0408ЈЈЈ, reason: contains not printable characters */
        public final Object m35004080408(Continuation<? super Map<String, ?>> continuation) {
            C0048 c0048Create = create(continuation);
            if (((m34904010401() + m347040104010401()) * m34904010401()) % m348040104010401() != m3460401040104010401()) {
                int iM34904010401 = ((m34904010401() + m347040104010401()) * m34904010401()) % m348040104010401();
                m3460401040104010401();
            }
            return c0048Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEWrapper$θπθθπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY, MMEConstants.EMPTY, MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEWrapper$sendDeviceData$1", f = "MMEWrapper.kt", i = {InMobileRootLogCallback.f2004420442, 1}, l = {78, 79, 80}, m = "invokeSuspend", n = {"impl", "impl"}, s = {"L$0", "L$0"})
    public static final class C0049 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474ѴѴѴ0474, reason: contains not printable characters */
        public final /* synthetic */ Context f268047404740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴѴѴ0474, reason: contains not printable characters */
        public Object f26904740474;

        /* JADX INFO: renamed from: ѴѴ0474ѴѴѴ0474, reason: contains not printable characters */
        public int f27004740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0049(Context context, Continuation<? super C0049> continuation) {
            super(1, continuation);
            this.f268047404740474 = context;
        }

        /* JADX INFO: renamed from: Ё04010401Ё0401ЁЁ, reason: contains not printable characters */
        public static int m351040104010401() {
            return 2;
        }

        /* JADX INFO: renamed from: Ё0401ЁЁ0401ЁЁ, reason: contains not printable characters */
        public static int m35204010401() {
            return 0;
        }

        /* JADX INFO: renamed from: ЁЁ0401Ё0401ЁЁ, reason: contains not printable characters */
        public static int m35304010401() {
            return 1;
        }

        /* JADX INFO: renamed from: ЁЁЁЁ0401ЁЁ, reason: contains not printable characters */
        public static int m3540401() {
            return 30;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C0049(this.f268047404740474, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3540401 = m3540401();
            if ((iM3540401 * (m35304010401() + iM3540401)) % m351040104010401() != 0) {
                int iM3540402 = m3540401();
                int iM35304010401 = (iM3540402 * (m35304010401() + iM3540402)) % m351040104010401();
            }
            return m3550408((Continuation) obj);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0087 A[RETURN] */
        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            r0 r0Var;
            Object objG;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f27004740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iM3540401 = ((m3540401() + m35304010401()) * m3540401()) % m351040104010401();
                m35204010401();
                r0 r0VarAccess$getImpl = MMEWrapper.access$getImpl(MMEWrapper.INSTANCE, this.f268047404740474);
                this.f26904740474 = r0VarAccess$getImpl;
                this.f27004740474 = 1;
                if (r0VarAccess$getImpl.f(this) != coroutine_suspended) {
                    r0Var = r0VarAccess$getImpl;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                r0Var = (r0) this.f26904740474;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    int iM3540402 = ((m3540401() + m35304010401()) * m3540401()) % m351040104010401();
                    m35204010401();
                    throw illegalStateException;
                }
                r0Var = (r0) this.f26904740474;
                ResultKt.throwOnFailure(obj);
            }
            this.f26904740474 = null;
            this.f27004740474 = 3;
            objG = r0Var.g((String) null, (Map) null, this);
            if (objG != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objG;
            this.f26904740474 = r0Var;
            this.f27004740474 = 2;
            if (r0Var.e(this) != coroutine_suspended) {
                this.f26904740474 = null;
                this.f27004740474 = 3;
                objG = r0Var.g((String) null, (Map) null, this);
                if (objG != coroutine_suspended) {
                    return objG;
                }
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: ЈЈЈ0408ЈЈЈ, reason: contains not printable characters */
        public final Object m3550408(Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException {
            C0049 c0049Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM3540401 = ((m3540401() + m35304010401()) * m3540401()) % m351040104010401();
            m35204010401();
            Object objInvokeSuspend = c0049Create.invokeSuspend(unit);
            int iM3540402 = m3540401();
            int iM35304010401 = (iM3540402 * (m35304010401() + iM3540402)) % m351040104010401();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEWrapper$θππθπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY, MMEConstants.EMPTY, MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEWrapper$start$1", f = "MMEWrapper.kt", i = {InMobileRootLogCallback.f2004420442}, l = {61, 62}, m = "invokeSuspend", n = {"impl"}, s = {"L$0"})
    public static final class C0050 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474Ѵ0474Ѵ0474, reason: contains not printable characters */
        public final /* synthetic */ Context f2710474047404740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴ0474Ѵ0474, reason: contains not printable characters */
        public Object f272047404740474;

        /* JADX INFO: renamed from: ѴѴ0474Ѵ0474Ѵ0474, reason: contains not printable characters */
        public int f273047404740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0050(Context context, Continuation<? super C0050> continuation) {
            super(1, continuation);
            this.f2710474047404740474 = context;
        }

        /* JADX INFO: renamed from: Ё04010401ЁЁ0401Ё, reason: contains not printable characters */
        public static int m356040104010401() {
            return 2;
        }

        /* JADX INFO: renamed from: Ё0401ЁЁЁ0401Ё, reason: contains not printable characters */
        public static int m35704010401() {
            return 0;
        }

        /* JADX INFO: renamed from: ЁЁ0401ЁЁ0401Ё, reason: contains not printable characters */
        public static int m35804010401() {
            return 1;
        }

        /* JADX INFO: renamed from: ЁЁЁЁЁ0401Ё, reason: contains not printable characters */
        public static int m3590401() {
            return 80;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0050 c0050 = new C0050(this.f2710474047404740474, continuation);
            if (((m3590401() + m35804010401()) * m3590401()) % m356040104010401() != m35704010401()) {
                int iM3590401 = ((m3590401() + m35804010401()) * m3590401()) % m356040104010401();
                m35704010401();
            }
            return c0050;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM36004080408 = m36004080408((Continuation) obj);
            int iM3590401 = ((m3590401() + m35804010401()) * m3590401()) % m356040104010401();
            m35704010401();
            return objM36004080408;
        }

        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            r0 r0VarAccess$getImpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f273047404740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0VarAccess$getImpl = MMEWrapper.access$getImpl(MMEWrapper.INSTANCE, this.f2710474047404740474);
                this.f272047404740474 = r0VarAccess$getImpl;
                this.f273047404740474 = 1;
                if (r0VarAccess$getImpl.f(this) != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            r0VarAccess$getImpl = (r0) this.f272047404740474;
            ResultKt.throwOnFailure(obj);
            int iM3590401 = m3590401();
            int iM35804010401 = (iM3590401 * (m35804010401() + iM3590401)) % m356040104010401();
            int iM3590402 = ((m3590401() + m35804010401()) * m3590401()) % m356040104010401();
            m35704010401();
            this.f272047404740474 = null;
            this.f273047404740474 = 2;
            Object objE = r0VarAccess$getImpl.e(this);
            return objE == coroutine_suspended ? coroutine_suspended : objE;
        }

        /* JADX INFO: renamed from: ЈЈ04080408ЈЈЈ, reason: contains not printable characters */
        public final Object m36004080408(Continuation<? super Map<String, ?>> continuation) {
            int iM3590401 = m3590401();
            int iM35804010401 = (iM3590401 * (m35804010401() + iM3590401)) % m356040104010401();
            C0050 c0050Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM3590402 = ((m3590401() + m35804010401()) * m3590401()) % m356040104010401();
            m35704010401();
            return c0050Create.invokeSuspend(unit);
        }
    }

    private MMEWrapper() {
    }

    public static final /* synthetic */ r0 access$getImpl(MMEWrapper mMEWrapper, Context context) throws InvalidParameterException {
        r0 impl = mMEWrapper.getImpl(context);
        int i = f2600401;
        if ((i * (f25904010401 + i)) % f26104010401 != 0) {
            f2600401 = 22;
            f2620401 = m34404010401();
        }
        return impl;
    }

    private final r0 getImpl(Context context) throws InvalidParameterException {
        int i = f2600401;
        if (((f25904010401 + i) * i) % m3450401() != f2620401) {
            f2600401 = m34404010401();
            f2620401 = 45;
        }
        if (context == null) {
            throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_APP, "Context is null during initialize");
        }
        n0 n0VarA = k0.a.a(context);
        int iM34404010401 = m34404010401();
        if ((iM34404010401 * (f25904010401 + iM34404010401)) % m3450401() != 0) {
            f2600401 = m34404010401();
            f2620401 = m34404010401();
        }
        return n0VarA.l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendDeviceData$default(MMEWrapper mMEWrapper, Context context, String str, Map map, MMEWrapperCallback mMEWrapperCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            int i2 = f2600401;
            if (((f25904010401 + i2) * i2) % f26104010401 != f2620401) {
                f2600401 = m34404010401();
                f2620401 = 98;
            }
            str = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        int i3 = f2600401;
        if ((i3 * (f25904010401 + i3)) % f26104010401 != 0) {
            f2600401 = m34404010401();
            f2620401 = 99;
        }
        mMEWrapper.sendDeviceData(context, str, map, mMEWrapperCallback);
    }

    /* JADX INFO: renamed from: Ё040104010401ЁЁЁ, reason: contains not printable characters */
    public static int m343040104010401() {
        return 1;
    }

    /* JADX INFO: renamed from: Ё0401Ё0401ЁЁЁ, reason: contains not printable characters */
    public static int m34404010401() {
        return 5;
    }

    /* JADX INFO: renamed from: ЁЁЁ0401ЁЁЁ, reason: contains not printable characters */
    public static int m3450401() {
        return 2;
    }

    public final MMEWrapperSuspendable getInstanceSuspendable(Context context) {
        int i = f2600401;
        if (((f25904010401 + i) * i) % f26104010401 != f2620401) {
            f2600401 = 78;
            f2620401 = 75;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        return k0.a.a(context).n();
    }

    public final void sendDeviceData(Context context, MMEWrapperCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = scope;
        C0049 c0049 = new C0049(context, null);
        int i = f2600401;
        int iM343040104010401 = i * (m343040104010401() + i);
        int i2 = f26104010401;
        if (iM343040104010401 % i2 != 0) {
            f2600401 = 97;
            f2620401 = 19;
            if ((97 * (f25904010401 + 97)) % i2 != 0) {
                f2600401 = 12;
                f2620401 = 27;
            }
        }
        rrdmyaixwdidvtq.p0.e(p0Var, "9002", "MMEWrapper:sendDeviceData:", callback, c0049);
    }

    public final void start(Context context, MMEWrapperCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = scope;
        if (((f2600401 + m343040104010401()) * f2600401) % f26104010401 != f2620401) {
            f2600401 = m34404010401();
            f2620401 = 74;
        }
        int i = f2600401;
        if ((i * (m343040104010401() + i)) % f26104010401 != 0) {
            f2600401 = 16;
            f2620401 = m34404010401();
        }
        rrdmyaixwdidvtq.p0.e(p0Var, "9001", "MMEWrapper:start:", callback, new C0050(context, null));
    }

    public final void sendDeviceData(Context context, String transactionId, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEWrapperCallback callback) {
        int i = f2600401;
        if (((f25904010401 + i) * i) % f26104010401 != f2620401) {
            f2600401 = 79;
            f2620401 = m34404010401();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = scope;
        if (((m34404010401() + f25904010401) * m34404010401()) % f26104010401 != f2620401) {
            f2600401 = 37;
            f2620401 = 42;
        }
        rrdmyaixwdidvtq.p0.e(p0Var, "9000", "MMEWrapper:sendDeviceData:", callback, new C0048(context, transactionId, disclosureMap, null));
    }
}
