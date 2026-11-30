package com.coroutines;

import android.content.Context;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rrdmyaixwdidvtq.k0;
import rrdmyaixwdidvtq.n0;
import wr0.r0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJC\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/inmobile/MMEWrapper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/inmobile/MMEWrapperSuspendable;", "getInstanceSuspendable", "(Landroid/content/Context;)Lcom/inmobile/MMEWrapperSuspendable;", "Lcom/inmobile/MMEWrapperCallback;", "callback", "", "start", "(Landroid/content/Context;Lcom/inmobile/MMEWrapperCallback;)V", "sendDeviceData", "", "transactionId", "", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "disclosureMap", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEWrapperCallback;)V", "Lcom/inmobile/sse/MMEWrapperCommon;", "getImpl", "(Landroid/content/Context;)Lcom/inmobile/sse/MMEWrapperCommon;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MMEWrapper {

    @NotNull
    public static final MMEWrapper INSTANCE = new MMEWrapper();

    @NotNull
    private static final p0 scope = q0.a(g1.a().plus(b3.b((f2) null, 1, (Object) null)));

    /* JADX INFO: renamed from: Ё04010401ЁЁЁЁ, reason: contains not printable characters */
    public static int f30004010401 = 1;

    /* JADX INFO: renamed from: Ё0401ЁЁЁЁЁ, reason: contains not printable characters */
    public static int f3010401 = 43;

    /* JADX INFO: renamed from: ЁЁ04010401ЁЁЁ, reason: contains not printable characters */
    public static int f30204010401 = 2;

    /* JADX INFO: renamed from: ЁЁ0401ЁЁЁЁ, reason: contains not printable characters */
    public static int f3030401;

    /* JADX INFO: renamed from: com.inmobile.MMEWrapper$θθπθπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEWrapper$sendDeviceData$2", f = "MMEWrapper.kt", i = {0, 1}, l = {103, 104, 105}, m = "invokeSuspend", n = {"impl", "impl"}, s = {"L$0", "L$0"})
    public static final class C0154 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ047404740474ѴѴ0474, reason: contains not printable characters */
        public final /* synthetic */ String f3040474047404740474;

        /* JADX INFO: renamed from: Ѵ0474Ѵ0474ѴѴ0474, reason: contains not printable characters */
        public int f305047404740474;

        /* JADX INFO: renamed from: ѴѴ04740474ѴѴ0474, reason: contains not printable characters */
        public final /* synthetic */ Context f306047404740474;

        /* JADX INFO: renamed from: ѴѴѴ0474ѴѴ0474, reason: contains not printable characters */
        public Object f30704740474;

        /* JADX INFO: renamed from: ѴѴѴѴ0474Ѵ0474, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f30804740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0154(Context context, String str, Map<MMEConstants.DISCLOSURES, Boolean> map, Continuation<? super C0154> continuation) {
            super(1, continuation);
            this.f306047404740474 = context;
            this.f3040474047404740474 = str;
            this.f30804740474 = map;
        }

        /* JADX INFO: renamed from: Ё0401040104010401ЁЁ, reason: contains not printable characters */
        public static int m7840401040104010401() {
            return 0;
        }

        /* JADX INFO: renamed from: Ё0401Ё04010401ЁЁ, reason: contains not printable characters */
        public static int m785040104010401() {
            return 1;
        }

        /* JADX INFO: renamed from: ЁЁ040104010401ЁЁ, reason: contains not printable characters */
        public static int m786040104010401() {
            return 2;
        }

        /* JADX INFO: renamed from: ЁЁЁ04010401ЁЁ, reason: contains not printable characters */
        public static int m78704010401() {
            return 29;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0154 c0154 = new C0154(this.f306047404740474, this.f3040474047404740474, this.f30804740474, continuation);
            int iM78704010401 = ((m78704010401() + m785040104010401()) * m78704010401()) % m786040104010401();
            m7840401040104010401();
            return c0154;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM78704010401 = ((m78704010401() + m785040104010401()) * m78704010401()) % m786040104010401();
            m7840401040104010401();
            int iM78704010402 = ((m78704010401() + m785040104010401()) * m78704010401()) % m786040104010401();
            m7840401040104010401();
            return m78804080408((Continuation) obj);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0084 A[RETURN] */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
            r0 r0Var;
            Object objG;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f305047404740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0VarAccess$getImpl = MMEWrapper.access$getImpl(MMEWrapper.INSTANCE, this.f306047404740474);
                int iM78704010401 = m78704010401();
                int iM785040104010401 = (iM78704010401 * (m785040104010401() + iM78704010401)) % m786040104010401();
                this.f30704740474 = r0VarAccess$getImpl;
                this.f305047404740474 = 1;
                if (r0VarAccess$getImpl.f(this) != coroutine_suspended) {
                    r0Var = r0VarAccess$getImpl;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                r0Var = (r0) this.f30704740474;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                r0Var = (r0) this.f30704740474;
                ResultKt.throwOnFailure(obj);
            }
            String str = this.f3040474047404740474;
            Map<MMEConstants.DISCLOSURES, Boolean> map = this.f30804740474;
            int iM78704010402 = ((m78704010401() + m785040104010401()) * m78704010401()) % m786040104010401();
            m7840401040104010401();
            this.f30704740474 = null;
            this.f305047404740474 = 3;
            objG = r0Var.g(str, map, this);
            if (objG != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objG;
            this.f30704740474 = r0Var;
            this.f305047404740474 = 2;
            if (r0Var.e(this) != coroutine_suspended) {
                String str2 = this.f3040474047404740474;
                Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.f30804740474;
                int iM78704010403 = ((m78704010401() + m785040104010401()) * m78704010401()) % m786040104010401();
                m7840401040104010401();
                this.f30704740474 = null;
                this.f305047404740474 = 3;
                objG = r0Var.g(str2, map2, this);
                if (objG != coroutine_suspended) {
                    return objG;
                }
            }
            return coroutine_suspended;
        }

        @Nullable
        /* JADX INFO: renamed from: Ј0408Ј0408ЈЈЈ, reason: contains not printable characters */
        public final Object m78804080408(@Nullable Continuation<? super Map<String, ?>> continuation) {
            C0154 c0154Create = create(continuation);
            if (((m78704010401() + m785040104010401()) * m78704010401()) % m786040104010401() != m7840401040104010401()) {
                int iM78704010401 = ((m78704010401() + m785040104010401()) * m78704010401()) % m786040104010401();
                m7840401040104010401();
            }
            return c0154Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEWrapper$θπθθπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEWrapper$sendDeviceData$1", f = "MMEWrapper.kt", i = {0, 1}, l = {78, 79, 80}, m = "invokeSuspend", n = {"impl", "impl"}, s = {"L$0", "L$0"})
    public static final class C0155 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474ѴѴѴ0474, reason: contains not printable characters */
        public final /* synthetic */ Context f309047404740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴѴѴ0474, reason: contains not printable characters */
        public Object f31004740474;

        /* JADX INFO: renamed from: ѴѴ0474ѴѴѴ0474, reason: contains not printable characters */
        public int f31104740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0155(Context context, Continuation<? super C0155> continuation) {
            super(1, continuation);
            this.f309047404740474 = context;
        }

        /* JADX INFO: renamed from: Ё04010401Ё0401ЁЁ, reason: contains not printable characters */
        public static int m789040104010401() {
            return 2;
        }

        /* JADX INFO: renamed from: Ё0401ЁЁ0401ЁЁ, reason: contains not printable characters */
        public static int m79004010401() {
            return 0;
        }

        /* JADX INFO: renamed from: ЁЁ0401Ё0401ЁЁ, reason: contains not printable characters */
        public static int m79104010401() {
            return 1;
        }

        /* JADX INFO: renamed from: ЁЁЁЁ0401ЁЁ, reason: contains not printable characters */
        public static int m7920401() {
            return 30;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new C0155(this.f309047404740474, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM7920401 = m7920401();
            if ((iM7920401 * (m79104010401() + iM7920401)) % m789040104010401() != 0) {
                int iM7920402 = m7920401();
                int iM79104010401 = (iM7920402 * (m79104010401() + iM7920402)) % m789040104010401();
            }
            return m7930408((Continuation) obj);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0087 A[RETURN] */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
            r0 r0Var;
            Object objG;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f31104740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iM7920401 = ((m7920401() + m79104010401()) * m7920401()) % m789040104010401();
                m79004010401();
                r0 r0VarAccess$getImpl = MMEWrapper.access$getImpl(MMEWrapper.INSTANCE, this.f309047404740474);
                this.f31004740474 = r0VarAccess$getImpl;
                this.f31104740474 = 1;
                if (r0VarAccess$getImpl.f(this) != coroutine_suspended) {
                    r0Var = r0VarAccess$getImpl;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                r0Var = (r0) this.f31004740474;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    int iM7920402 = ((m7920401() + m79104010401()) * m7920401()) % m789040104010401();
                    m79004010401();
                    throw illegalStateException;
                }
                r0Var = (r0) this.f31004740474;
                ResultKt.throwOnFailure(obj);
            }
            this.f31004740474 = null;
            this.f31104740474 = 3;
            objG = r0Var.g((String) null, (Map) null, this);
            if (objG != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objG;
            this.f31004740474 = r0Var;
            this.f31104740474 = 2;
            if (r0Var.e(this) != coroutine_suspended) {
                this.f31004740474 = null;
                this.f31104740474 = 3;
                objG = r0Var.g((String) null, (Map) null, this);
                if (objG != coroutine_suspended) {
                    return objG;
                }
            }
            return coroutine_suspended;
        }

        @Nullable
        /* JADX INFO: renamed from: ЈЈЈ0408ЈЈЈ, reason: contains not printable characters */
        public final Object m7930408(@Nullable Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException {
            C0155 c0155Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM7920401 = ((m7920401() + m79104010401()) * m7920401()) % m789040104010401();
            m79004010401();
            Object objInvokeSuspend = c0155Create.invokeSuspend(unit);
            int iM7920402 = m7920401();
            int iM79104010401 = (iM7920402 * (m79104010401() + iM7920402)) % m789040104010401();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEWrapper$θππθπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEWrapper$start$1", f = "MMEWrapper.kt", i = {0}, l = {61, 62}, m = "invokeSuspend", n = {"impl"}, s = {"L$0"})
    public static final class C0156 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474Ѵ0474Ѵ0474, reason: contains not printable characters */
        public final /* synthetic */ Context f3120474047404740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴ0474Ѵ0474, reason: contains not printable characters */
        public Object f313047404740474;

        /* JADX INFO: renamed from: ѴѴ0474Ѵ0474Ѵ0474, reason: contains not printable characters */
        public int f314047404740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0156(Context context, Continuation<? super C0156> continuation) {
            super(1, continuation);
            this.f3120474047404740474 = context;
        }

        /* JADX INFO: renamed from: Ё04010401ЁЁ0401Ё, reason: contains not printable characters */
        public static int m794040104010401() {
            return 2;
        }

        /* JADX INFO: renamed from: Ё0401ЁЁЁ0401Ё, reason: contains not printable characters */
        public static int m79504010401() {
            return 0;
        }

        /* JADX INFO: renamed from: ЁЁ0401ЁЁ0401Ё, reason: contains not printable characters */
        public static int m79604010401() {
            return 1;
        }

        /* JADX INFO: renamed from: ЁЁЁЁЁ0401Ё, reason: contains not printable characters */
        public static int m7970401() {
            return 80;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0156 c0156 = new C0156(this.f3120474047404740474, continuation);
            if (((m7970401() + m79604010401()) * m7970401()) % m794040104010401() != m79504010401()) {
                int iM7970401 = ((m7970401() + m79604010401()) * m7970401()) % m794040104010401();
                m79504010401();
            }
            return c0156;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM79804080408 = m79804080408((Continuation) obj);
            int iM7970401 = ((m7970401() + m79604010401()) * m7970401()) % m794040104010401();
            m79504010401();
            return objM79804080408;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
            r0 r0VarAccess$getImpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f314047404740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0VarAccess$getImpl = MMEWrapper.access$getImpl(MMEWrapper.INSTANCE, this.f3120474047404740474);
                this.f313047404740474 = r0VarAccess$getImpl;
                this.f314047404740474 = 1;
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
            r0VarAccess$getImpl = (r0) this.f313047404740474;
            ResultKt.throwOnFailure(obj);
            int iM7970401 = m7970401();
            int iM79604010401 = (iM7970401 * (m79604010401() + iM7970401)) % m794040104010401();
            int iM7970402 = ((m7970401() + m79604010401()) * m7970401()) % m794040104010401();
            m79504010401();
            this.f313047404740474 = null;
            this.f314047404740474 = 2;
            Object objE = r0VarAccess$getImpl.e(this);
            return objE == coroutine_suspended ? coroutine_suspended : objE;
        }

        @Nullable
        /* JADX INFO: renamed from: ЈЈ04080408ЈЈЈ, reason: contains not printable characters */
        public final Object m79804080408(@Nullable Continuation<? super Map<String, ?>> continuation) {
            int iM7970401 = m7970401();
            int iM79604010401 = (iM7970401 * (m79604010401() + iM7970401)) % m794040104010401();
            C0156 c0156Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM7970402 = ((m7970401() + m79604010401()) * m7970401()) % m794040104010401();
            m79504010401();
            return c0156Create.invokeSuspend(unit);
        }
    }

    private MMEWrapper() {
    }

    public static final /* synthetic */ r0 access$getImpl(MMEWrapper mMEWrapper, Context context) throws InvalidParameterException {
        r0 impl = mMEWrapper.getImpl(context);
        int i = f3010401;
        if ((i * (f30004010401 + i)) % f30204010401 != 0) {
            f3010401 = 22;
            f3030401 = m78204010401();
        }
        return impl;
    }

    private final r0 getImpl(Context context) throws InvalidParameterException {
        int i = f3010401;
        if (((f30004010401 + i) * i) % m7830401() != f3030401) {
            f3010401 = m78204010401();
            f3030401 = 45;
        }
        if (context == null) {
            throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_APP, "Context is null during initialize");
        }
        n0 n0VarA = k0.a.a(context);
        int iM78204010401 = m78204010401();
        if ((iM78204010401 * (f30004010401 + iM78204010401)) % m7830401() != 0) {
            f3010401 = m78204010401();
            f3030401 = m78204010401();
        }
        return n0VarA.l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendDeviceData$default(MMEWrapper mMEWrapper, Context context, String str, Map map, MMEWrapperCallback mMEWrapperCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            int i2 = f3010401;
            if (((f30004010401 + i2) * i2) % f30204010401 != f3030401) {
                f3010401 = m78204010401();
                f3030401 = 98;
            }
            str = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        int i3 = f3010401;
        if ((i3 * (f30004010401 + i3)) % f30204010401 != 0) {
            f3010401 = m78204010401();
            f3030401 = 99;
        }
        mMEWrapper.sendDeviceData(context, str, map, mMEWrapperCallback);
    }

    /* JADX INFO: renamed from: Ё040104010401ЁЁЁ, reason: contains not printable characters */
    public static int m781040104010401() {
        return 1;
    }

    /* JADX INFO: renamed from: Ё0401Ё0401ЁЁЁ, reason: contains not printable characters */
    public static int m78204010401() {
        return 5;
    }

    /* JADX INFO: renamed from: ЁЁЁ0401ЁЁЁ, reason: contains not printable characters */
    public static int m7830401() {
        return 2;
    }

    @NotNull
    public final MMEWrapperSuspendable getInstanceSuspendable(@NotNull Context context) {
        int i = f3010401;
        if (((f30004010401 + i) * i) % f30204010401 != f3030401) {
            f3010401 = 78;
            f3030401 = 75;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        return k0.a.a(context).n();
    }

    public final void sendDeviceData(@Nullable Context context, @NotNull MMEWrapperCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = scope;
        C0155 c0155 = new C0155(context, null);
        int i = f3010401;
        int iM781040104010401 = i * (m781040104010401() + i);
        int i2 = f30204010401;
        if (iM781040104010401 % i2 != 0) {
            f3010401 = 97;
            f3030401 = 19;
            if ((97 * (f30004010401 + 97)) % i2 != 0) {
                f3010401 = 12;
                f3030401 = 27;
            }
        }
        rrdmyaixwdidvtq.p0.e(p0Var, "9002", "MMEWrapper:sendDeviceData:", callback, c0155);
    }

    public final void start(@Nullable Context context, @NotNull MMEWrapperCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = scope;
        if (((f3010401 + m781040104010401()) * f3010401) % f30204010401 != f3030401) {
            f3010401 = m78204010401();
            f3030401 = 74;
        }
        int i = f3010401;
        if ((i * (m781040104010401() + i)) % f30204010401 != 0) {
            f3010401 = 16;
            f3030401 = m78204010401();
        }
        rrdmyaixwdidvtq.p0.e(p0Var, "9001", "MMEWrapper:start:", callback, new C0156(context, null));
    }

    public final void sendDeviceData(@Nullable Context context, @Nullable String transactionId, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @NotNull MMEWrapperCallback callback) {
        int i = f3010401;
        if (((f30004010401 + i) * i) % f30204010401 != f3030401) {
            f3010401 = 79;
            f3030401 = m78204010401();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = scope;
        if (((m78204010401() + f30004010401) * m78204010401()) % f30204010401 != f3030401) {
            f3010401 = 37;
            f3030401 = 42;
        }
        rrdmyaixwdidvtq.p0.e(p0Var, "9000", "MMEWrapper:sendDeviceData:", callback, new C0154(context, transactionId, disclosureMap, null));
    }
}
