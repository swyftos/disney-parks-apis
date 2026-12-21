package rrdmyaixwdidvtq;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleDestroyedException;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.WithLifecycleStateKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.inmobile.InMobileException;
import com.inmobile.auth.InMobileFIDO;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίαα, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0014\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/inmobile/auth/CallbackHandler;", "", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "callbacks", "Lcom/inmobile/auth/InMobileFIDO$Callback;", "(Landroidx/lifecycle/Lifecycle;Lcom/inmobile/auth/InMobileFIDO$Callback;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "fireAuthenticationFailed", "", "exception", "Lcom/inmobile/InMobileException;", "fireAuthenticationSuccessful", "userAccountId", "", "username", "", "fireRegistrationFailed", "fireRegistrationSuccessful", "launchCallbackCoroutine", "block", "Lkotlin/Function0;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0136 {

    /* JADX INFO: renamed from: щ04490449щ0449щщ, reason: contains not printable characters */
    public static int f490044904490449 = 2;

    /* JADX INFO: renamed from: щ0449щщ0449щщ, reason: contains not printable characters */
    public static int f49104490449 = 37;

    /* JADX INFO: renamed from: щщ0449щ0449щщ, reason: contains not printable characters */
    public static int f49204490449 = 1;

    /* JADX INFO: renamed from: щщщ04490449щщ, reason: contains not printable characters */
    public static int f49304490449;

    /* JADX INFO: renamed from: Ѵ0474Ѵ04740474Ѵ0474, reason: contains not printable characters */
    private final InMobileFIDO.Callback f4940474047404740474;

    /* JADX INFO: renamed from: ѴѴ047404740474Ѵ0474, reason: contains not printable characters */
    private final CoroutineScope f4950474047404740474;

    /* JADX INFO: renamed from: ѴѴѴ04740474Ѵ0474, reason: contains not printable characters */
    private final Lifecycle f496047404740474;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίαα$αίίίίαα, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0137 extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: Ѵ04740474ѴѴ04740474, reason: contains not printable characters */
        public final /* synthetic */ String f4970474047404740474;

        /* JADX INFO: renamed from: ѴѴ0474ѴѴ04740474, reason: contains not printable characters */
        public final /* synthetic */ byte[] f499047404740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0137(byte[] bArr, String str) {
            super(0);
            this.f499047404740474 = bArr;
            this.f4970474047404740474 = str;
        }

        /* JADX INFO: renamed from: щ044904490449щ0449щ, reason: contains not printable characters */
        public static int m23000449044904490449() {
            return 1;
        }

        /* JADX INFO: renamed from: щ0449щ0449щ0449щ, reason: contains not printable characters */
        public static int m2301044904490449() {
            return 97;
        }

        /* JADX INFO: renamed from: щщ04490449щ0449щ, reason: contains not printable characters */
        public static int m2302044904490449() {
            return 0;
        }

        /* JADX INFO: renamed from: щщщщ04490449щ, reason: contains not printable characters */
        public static int m230304490449() {
            return 2;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            int iM2301044904490449 = ((m2301044904490449() + m23000449044904490449()) * m2301044904490449()) % m230304490449();
            m2302044904490449();
            m23040408040804080408();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: Ј040804080408Ј0408Ј, reason: contains not printable characters */
        public final void m23040408040804080408() {
            InMobileFIDO.Callback callbackM22890408040804080408 = C0136.m22890408040804080408(C0136.this);
            if (((m2301044904490449() + m23000449044904490449()) * m2301044904490449()) % m230304490449() != m2302044904490449()) {
                int iM2301044904490449 = m2301044904490449();
                int iM23000449044904490449 = (iM2301044904490449 * (m23000449044904490449() + iM2301044904490449)) % m230304490449();
            }
            callbackM22890408040804080408.authenticationDidSucceed(this.f499047404740474, this.f4970474047404740474);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίαα$αίαααία, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0138 extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: Ѵ047404740474Ѵ04740474, reason: contains not printable characters */
        public final /* synthetic */ byte[] f50004740474047404740474;

        /* JADX INFO: renamed from: ѴѴѴѴ047404740474, reason: contains not printable characters */
        public final /* synthetic */ String f502047404740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0138(byte[] bArr, String str) {
            super(0);
            this.f50004740474047404740474 = bArr;
            this.f502047404740474 = str;
        }

        /* JADX INFO: renamed from: щ04490449044904490449щ, reason: contains not printable characters */
        public static int m230504490449044904490449() {
            return 2;
        }

        /* JADX INFO: renamed from: щ0449щ044904490449щ, reason: contains not printable characters */
        public static int m23060449044904490449() {
            return 75;
        }

        /* JADX INFO: renamed from: щщ0449044904490449щ, reason: contains not printable characters */
        public static int m23070449044904490449() {
            return 1;
        }

        /* JADX INFO: renamed from: щщщщщщ0449, reason: contains not printable characters */
        public static int m23080449() {
            return 0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            int iM23060449044904490449 = ((m23060449044904490449() + m23070449044904490449()) * m23060449044904490449()) % m230504490449044904490449();
            m23080449();
            m2309040804080408();
            Unit unit = Unit.INSTANCE;
            int iM230604490449044904410 = ((m23060449044904490449() + m23070449044904490449()) * m23060449044904490449()) % m230504490449044904490449();
            m23080449();
            return unit;
        }

        /* JADX INFO: renamed from: Ј0408ЈЈ04080408Ј, reason: contains not printable characters */
        public final void m2309040804080408() {
            int iM23060449044904490449 = ((m23060449044904490449() + m23070449044904490449()) * m23060449044904490449()) % m230504490449044904490449();
            m23080449();
            C0136.m22890408040804080408(C0136.this).registrationDidSucceed(this.f50004740474047404740474, this.f502047404740474);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίαα$ααίίίαα, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0139 extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: ѴѴѴѴѴ04740474, reason: contains not printable characters */
        public final /* synthetic */ InMobileException f50404740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0139(InMobileException inMobileException) {
            super(0);
            this.f50404740474 = inMobileException;
        }

        /* JADX INFO: renamed from: щ04490449щщ0449щ, reason: contains not printable characters */
        public static int m2310044904490449() {
            return 2;
        }

        /* JADX INFO: renamed from: щ0449щщщ0449щ, reason: contains not printable characters */
        public static int m231104490449() {
            return 83;
        }

        /* JADX INFO: renamed from: щщ0449щщ0449щ, reason: contains not printable characters */
        public static int m231204490449() {
            return 1;
        }

        /* JADX INFO: renamed from: щщщ0449щ0449щ, reason: contains not printable characters */
        public static int m231304490449() {
            return 0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            int iM231104490449 = m231104490449();
            int iM2311044904410 = m231104490449();
            int iM231204490449 = (iM2311044904410 * (m231204490449() + iM2311044904410)) % m2310044904490449();
            int iM2312044904410 = ((iM231104490449 + m231204490449()) * m231104490449()) % m2310044904490449();
            m231304490449();
            m2314040804080408();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ЈЈ04080408Ј0408Ј, reason: contains not printable characters */
        public final void m2314040804080408() {
            C0136.m22890408040804080408(C0136.this).authenticationDidFail(this.f50404740474);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίαα$ααίααία, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.CallbackHandler$launchCallbackCoroutine$1", f = "CallbackHandler.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCallbackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallbackHandler.kt\ncom/inmobile/auth/CallbackHandler$launchCallbackCoroutine$1\n+ 2 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n1#1,58:1\n84#2,2:59\n154#2,8:61\n87#2:69\n*S KotlinDebug\n*F\n+ 1 CallbackHandler.kt\ncom/inmobile/auth/CallbackHandler$launchCallbackCoroutine$1\n*L\n52#1:59,2\n52#1:61,8\n52#1:69\n*E\n"})
    public static final class C0140 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ѵ0474ѴѴ047404740474, reason: contains not printable characters */
        public int f5060474047404740474;

        /* JADX INFO: renamed from: ѴѴ0474Ѵ047404740474, reason: contains not printable characters */
        private /* synthetic */ Object f5070474047404740474;

        /* JADX INFO: renamed from: ѴѴѴ0474047404740474, reason: contains not printable characters */
        public final /* synthetic */ Function0<Unit> f5080474047404740474;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίαα$ααίααία$αίίααία, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"R", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nWithLifecycleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt$withStateAtLeastUnchecked$2\n+ 2 CallbackHandler.kt\ncom/inmobile/auth/CallbackHandler$launchCallbackCoroutine$1\n*L\n1#1,206:1\n53#2,2:207\n*E\n"})
        public static final class C0141 extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: Ѵ0474Ѵ0474047404740474, reason: contains not printable characters */
            public final /* synthetic */ Function0 f50904740474047404740474;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0141(Function0 function0) {
                super(0);
                this.f50904740474047404740474 = function0;
            }

            /* JADX INFO: renamed from: щ044904490449щщ0449, reason: contains not printable characters */
            public static int m23200449044904490449() {
                return 1;
            }

            /* JADX INFO: renamed from: щ0449щ0449щщ0449, reason: contains not printable characters */
            public static int m2321044904490449() {
                return 21;
            }

            /* JADX INFO: renamed from: щщ04490449щщ0449, reason: contains not printable characters */
            public static int m2322044904490449() {
                return 0;
            }

            /* JADX INFO: renamed from: щщщщ0449щ0449, reason: contains not printable characters */
            public static int m232304490449() {
                return 2;
            }

            public final Unit invoke() {
                this.f50904740474047404740474.invoke();
                int iM2321044904490449 = ((m2321044904490449() + m23200449044904490449()) * m2321044904490449()) % m232304490449();
                m2322044904490449();
                int iM23210449044904410 = ((m2321044904490449() + m23200449044904490449()) * m2321044904490449()) % m232304490449();
                m2322044904490449();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0140(Function0<Unit> function0, Continuation<? super C0140> continuation) {
            super(2, continuation);
            this.f5080474047404740474 = function0;
        }

        /* JADX INFO: renamed from: щ04490449щщщ0449, reason: contains not printable characters */
        public static int m2315044904490449() {
            return 2;
        }

        /* JADX INFO: renamed from: щ0449щщщщ0449, reason: contains not printable characters */
        public static int m231604490449() {
            return 41;
        }

        /* JADX INFO: renamed from: щщ0449щщщ0449, reason: contains not printable characters */
        public static int m231704490449() {
            return 1;
        }

        /* JADX INFO: renamed from: щщщ0449щщ0449, reason: contains not printable characters */
        public static int m231804490449() {
            return 0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0140 c0140 = C0136.this.new C0140(this.f5080474047404740474, continuation);
            int iM231604490449 = m231604490449();
            if ((iM231604490449 * (m231704490449() + iM231604490449)) % m2315044904490449() != 0) {
                int iM2316044904410 = ((m231604490449() + m231704490449()) * m231604490449()) % m2315044904490449();
                m231804490449();
            }
            c0140.f5070474047404740474 = obj;
            return c0140;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM231604490449 = m231604490449();
            int iM231704490449 = (iM231604490449 * (m231704490449() + iM231604490449)) % m2315044904490449();
            int iM2316044904410 = ((m231604490449() + m231704490449()) * m231604490449()) % m2315044904490449();
            m231804490449();
            return m2319040804080408((CoroutineScope) obj, (Continuation) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080 A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:5:0x000b, B:25:0x008f, B:10:0x0023, B:12:0x003f, B:14:0x0053, B:17:0x006a, B:19:0x0074, B:20:0x007a, B:21:0x007f, B:22:0x0080), top: B:31:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x008e A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            C0141 c0141;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f5060474047404740474;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    C0136 c0136 = C0136.this;
                    Function0<Unit> function0 = this.f5080474047404740474;
                    Result.Companion companion = Result.Companion;
                    Lifecycle lifecycleM2291040804080408 = C0136.m2291040804080408(c0136);
                    int iM231604490449 = ((m231604490449() + m231704490449()) * m231604490449()) % m2315044904490449();
                    m231804490449();
                    Lifecycle.State state = Lifecycle.State.RESUMED;
                    MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                    boolean zIsDispatchNeeded = immediate.isDispatchNeeded(getContext());
                    if (zIsDispatchNeeded) {
                        c0141 = new C0141(function0);
                        this.f5060474047404740474 = 1;
                        if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycleM2291040804080408, state, zIsDispatchNeeded, immediate, c0141, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (lifecycleM2291040804080408.getCurrentState() == Lifecycle.State.DESTROYED) {
                            throw new LifecycleDestroyedException();
                        }
                        int iM2316044904410 = m231604490449();
                        int iM231704490449 = (iM2316044904410 * (m231704490449() + iM2316044904410)) % m2315044904490449();
                        if (lifecycleM2291040804080408.getCurrentState().compareTo(state) >= 0) {
                            function0.invoke();
                            Unit unit = Unit.INSTANCE;
                        } else {
                            c0141 = new C0141(function0);
                            this.f5060474047404740474 = 1;
                            if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycleM2291040804080408, state, zIsDispatchNeeded, immediate, c0141, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ЈЈ0408Ј04080408Ј, reason: contains not printable characters */
        public final Object m2319040804080408(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            C0140 c0140Create = create(coroutineScope, continuation);
            int iM231604490449 = m231604490449();
            if ((iM231604490449 * (m231704490449() + iM231604490449)) % m2315044904490449() != 0) {
                int iM2316044904410 = ((m231604490449() + m231704490449()) * m231604490449()) % m2315044904490449();
                m231804490449();
            }
            return c0140Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίαα$αααααία, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0142 extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: Ѵ0474Ѵ0474Ѵ04740474, reason: contains not printable characters */
        public final /* synthetic */ InMobileException f5100474047404740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0142(InMobileException inMobileException) {
            super(0);
            this.f5100474047404740474 = inMobileException;
        }

        /* JADX INFO: renamed from: щ04490449щ04490449щ, reason: contains not printable characters */
        public static int m23240449044904490449() {
            return 2;
        }

        /* JADX INFO: renamed from: щ0449щщ04490449щ, reason: contains not printable characters */
        public static int m2325044904490449() {
            return 84;
        }

        /* JADX INFO: renamed from: щщ0449щ04490449щ, reason: contains not printable characters */
        public static int m2326044904490449() {
            return 1;
        }

        /* JADX INFO: renamed from: щщщ044904490449щ, reason: contains not printable characters */
        public static int m2327044904490449() {
            return 0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m232804080408();
            Unit unit = Unit.INSTANCE;
            int iM2325044904490449 = ((m2325044904490449() + m2326044904490449()) * m2325044904490449()) % m23240449044904490449();
            m2327044904490449();
            int iM23250449044904410 = ((m2325044904490449() + m2326044904490449()) * m2325044904490449()) % m23240449044904490449();
            m2327044904490449();
            return unit;
        }

        /* JADX INFO: renamed from: ЈЈЈЈ04080408Ј, reason: contains not printable characters */
        public final void m232804080408() {
            InMobileFIDO.Callback callbackM22890408040804080408 = C0136.m22890408040804080408(C0136.this);
            int iM2325044904490449 = ((m2325044904490449() + m2326044904490449()) * m2325044904490449()) % m23240449044904490449();
            m2327044904490449();
            InMobileException inMobileException = this.f5100474047404740474;
            int iM23250449044904410 = m2325044904490449();
            int iM2326044904490449 = (iM23250449044904410 * (m2326044904490449() + iM23250449044904410)) % m23240449044904490449();
            callbackM22890408040804080408.registrationDidFail(inMobileException);
        }
    }

    public C0136(Lifecycle lifecycle, InMobileFIDO.Callback callback) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(callback, "callbacks");
        this.f496047404740474 = lifecycle;
        this.f4940474047404740474 = callback;
        this.f4950474047404740474 = LifecycleKt.getCoroutineScope(lifecycle);
    }

    /* JADX INFO: renamed from: Ј04080408Ј04080408Ј, reason: contains not printable characters */
    public static final /* synthetic */ InMobileFIDO.Callback m22890408040804080408(C0136 c0136) {
        int i = f49104490449;
        if (((f49204490449 + i) * i) % m22950449() != m22920449044904490449()) {
            f49104490449 = 41;
            f49304490449 = m2294044904490449();
        }
        InMobileFIDO.Callback callback = c0136.f4940474047404740474;
        int i2 = f49104490449;
        if ((i2 * (f49204490449 + i2)) % f490044904490449 != 0) {
            f49104490449 = 80;
            f49304490449 = 3;
        }
        return callback;
    }

    /* JADX INFO: renamed from: Ј0408ЈЈЈЈ0408, reason: contains not printable characters */
    private final void m229004080408(Function0<Unit> function0) {
        int i = f49104490449;
        if ((i * (f49204490449 + i)) % f490044904490449 != 0) {
            f49104490449 = m2294044904490449();
            f49304490449 = 22;
        }
        int i2 = f49104490449;
        if ((i2 * (f49204490449 + i2)) % f490044904490449 != 0) {
            f49104490449 = m2294044904490449();
            f49304490449 = 59;
        }
        BuildersKt.launch$default(this.f4950474047404740474, (CoroutineContext) null, (CoroutineStart) null, new C0140(function0, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: ЈЈЈ040804080408Ј, reason: contains not printable characters */
    public static final /* synthetic */ Lifecycle m2291040804080408(C0136 c0136) {
        int i = f49104490449;
        if (((f49204490449 + i) * i) % f490044904490449 != m22920449044904490449()) {
            f49104490449 = m2294044904490449();
            f49304490449 = 26;
        }
        int i2 = f49104490449;
        if (((f49204490449 + i2) * i2) % m22950449() != m22920449044904490449()) {
            f49104490449 = m2294044904490449();
            f49304490449 = 52;
        }
        return c0136.f496047404740474;
    }

    /* JADX INFO: renamed from: щ0449044904490449щщ, reason: contains not printable characters */
    public static int m22920449044904490449() {
        return 0;
    }

    /* JADX INFO: renamed from: щ0449щ04490449щщ, reason: contains not printable characters */
    public static int m2293044904490449() {
        return 1;
    }

    /* JADX INFO: renamed from: щщ044904490449щщ, reason: contains not printable characters */
    public static int m2294044904490449() {
        return 64;
    }

    /* JADX INFO: renamed from: щщщщщ0449щ, reason: contains not printable characters */
    public static int m22950449() {
        return 2;
    }

    /* JADX INFO: renamed from: Ј04080408040804080408Ј, reason: contains not printable characters */
    public final void m229604080408040804080408(InMobileException inMobileException) {
        Intrinsics.checkNotNullParameter(inMobileException, "exception");
        C0142 c0142 = new C0142(inMobileException);
        int iM2293044904490449 = f49104490449 + m2293044904490449();
        int i = f49104490449;
        int i2 = f490044904490449;
        if ((iM2293044904490449 * i) % i2 != f49304490449) {
            if ((i * (f49204490449 + i)) % i2 != 0) {
                f49104490449 = 60;
                f49304490449 = 7;
            }
            f49104490449 = 46;
            f49304490449 = 94;
        }
        m229004080408(c0142);
    }

    /* JADX INFO: renamed from: Ј0408Ј040804080408Ј, reason: contains not printable characters */
    public final void m22970408040804080408(InMobileException inMobileException) {
        int i = f49104490449;
        int i2 = f49204490449 + i;
        if (((m2293044904490449() + i) * i) % f490044904490449 != 0) {
            f49104490449 = 45;
            f49304490449 = m2294044904490449();
        }
        if ((i2 * i) % f490044904490449 != f49304490449) {
            f49104490449 = m2294044904490449();
            f49304490449 = 81;
        }
        Intrinsics.checkNotNullParameter(inMobileException, "exception");
        m229004080408(new C0139(inMobileException));
    }

    /* JADX INFO: renamed from: ЈЈ0408040804080408Ј, reason: contains not printable characters */
    public final void m22980408040804080408(byte[] bArr, String str) {
        Intrinsics.checkNotNullParameter(bArr, "userAccountId");
        Intrinsics.checkNotNullParameter(str, "username");
        m229004080408(new C0137(bArr, str));
    }

    /* JADX INFO: renamed from: ЈЈЈЈЈЈ0408, reason: contains not printable characters */
    public final void m22990408(byte[] bArr, String str) {
        Intrinsics.checkNotNullParameter(bArr, "userAccountId");
        Intrinsics.checkNotNullParameter(str, "username");
        C0138 c0138 = new C0138(bArr, str);
        int i = f49104490449;
        if ((i * (f49204490449 + i)) % f490044904490449 != 0) {
            f49104490449 = 82;
            f49204490449 = 41;
        }
        m229004080408(c0138);
        int i2 = f49104490449;
        if ((i2 * (f49204490449 + i2)) % f490044904490449 != 0) {
            f49104490449 = 76;
            f49204490449 = 51;
        }
    }
}
