package gq0;

import androidx.lifecycle.a2;
import com.inmobile.InMobileException;
import com.inmobile.auth.InMobileFIDO;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p2;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\fJ\u001d\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/inmobile/auth/CallbackHandler;", "", "Landroidx/lifecycle/u;", "lifecycle", "Lcom/inmobile/auth/InMobileFIDO$Callback;", "callbacks", "<init>", "(Landroidx/lifecycle/u;Lcom/inmobile/auth/InMobileFIDO$Callback;)V", "Lcom/inmobile/InMobileException;", "exception", "", "fireAuthenticationFailed", "(Lcom/inmobile/InMobileException;)V", "", "userAccountId", "", "username", "fireAuthenticationSuccessful", "([BLjava/lang/String;)V", "fireRegistrationFailed", "fireRegistrationSuccessful", "Lkotlin/Function0;", "block", "launchCallbackCoroutine", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/inmobile/auth/InMobileFIDO$Callback;", "Landroidx/lifecycle/u;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class q {
    public static int d = 37;
    public static int e = 1;
    public static int f = 2;
    public static int g;
    private final androidx.lifecycle.u a;
    private final InMobileFIDO.Callback b;
    private final kotlinx.coroutines.p0 c;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ byte[] b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(byte[] bArr, String str) {
            super(0);
            this.b = bArr;
            this.c = str;
        }

        public static int b() {
            return 1;
        }

        public static int c() {
            return 97;
        }

        public static int d() {
            return 0;
        }

        public static int e() {
            return 2;
        }

        public final void a() {
            InMobileFIDO.Callback callbackB = q.b(q.this);
            if (((c() + b()) * c()) % e() != d()) {
                int iC = c();
                int iB = (iC * (b() + iC)) % e();
            }
            callbackB.authenticationDidSucceed(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            int iC = ((c() + b()) * c()) % e();
            d();
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class b extends Lambda implements Function0<Unit> {
        public final /* synthetic */ byte[] b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(byte[] bArr, String str) {
            super(0);
            this.b = bArr;
            this.c = str;
        }

        public static int b() {
            return 2;
        }

        public static int c() {
            return 75;
        }

        public static int d() {
            return 1;
        }

        public static int e() {
            return 0;
        }

        public final void a() {
            int iC = ((c() + d()) * c()) % b();
            e();
            q.b(q.this).registrationDidSucceed(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            int iC = ((c() + d()) * c()) % b();
            e();
            a();
            Unit unit = Unit.INSTANCE;
            int iC2 = ((c() + d()) * c()) % b();
            e();
            return unit;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<Unit> {
        public final /* synthetic */ InMobileException b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InMobileException inMobileException) {
            super(0);
            this.b = inMobileException;
        }

        public static int b() {
            return 2;
        }

        public static int c() {
            return 83;
        }

        public static int d() {
            return 1;
        }

        public static int e() {
            return 0;
        }

        public final void a() {
            q.b(q.this).authenticationDidFail(this.b);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            int iC = c();
            int iC2 = c();
            int iD = (iC2 * (d() + iC2)) % b();
            int iD2 = ((iC + d()) * c()) % b();
            e();
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.auth.CallbackHandler$launchCallbackCoroutine$1", f = "CallbackHandler.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCallbackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallbackHandler.kt\ncom/inmobile/auth/CallbackHandler$launchCallbackCoroutine$1\n+ 2 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n1#1,58:1\n84#2,2:59\n154#2,8:61\n87#2:69\n*S KotlinDebug\n*F\n+ 1 CallbackHandler.kt\ncom/inmobile/auth/CallbackHandler$launchCallbackCoroutine$1\n*L\n52#1:59,2\n52#1:61,8\n52#1:69\n*E\n"})
    public static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;
        private /* synthetic */ Object k;
        public final /* synthetic */ Function0<Unit> m;

        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"R", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nWithLifecycleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt$withStateAtLeastUnchecked$2\n+ 2 CallbackHandler.kt\ncom/inmobile/auth/CallbackHandler$launchCallbackCoroutine$1\n*L\n1#1,206:1\n53#2,2:207\n*E\n"})
        public static final class a extends Lambda implements Function0<Unit> {
            public final /* synthetic */ Function0 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0 function0) {
                super(0);
                this.a = function0;
            }

            public static int a() {
                return 1;
            }

            public static int b() {
                return 21;
            }

            public static int c() {
                return 0;
            }

            public static int d() {
                return 2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                this.a.invoke();
                int iB = ((b() + a()) * b()) % d();
                c();
                int iB2 = ((b() + a()) * b()) % d();
                c();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function0<Unit> function0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.m = function0;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 41;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 0;
        }

        public final Object a(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            d dVar = (d) create(p0Var, continuation);
            int iL = l();
            if ((iL * (m() + iL)) % k() != 0) {
                int iL2 = ((l() + m()) * l()) % k();
                n();
            }
            return dVar.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = q.this.new d(this.m, continuation);
            int iL = l();
            if ((iL * (m() + iL)) % k() != 0) {
                int iL2 = ((l() + m()) * l()) % k();
                n();
            }
            dVar.k = obj;
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iL = l();
            int iM = (iL * (m() + iL)) % k();
            int iL2 = ((l() + m()) * l()) % k();
            n();
            return a(p0Var, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080 A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:5:0x000b, B:25:0x008f, B:10:0x0023, B:12:0x003f, B:14:0x0053, B:17:0x006a, B:19:0x0074, B:20:0x007a, B:21:0x007f, B:22:0x0080), top: B:31:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x008e A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            a aVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    q qVar = q.this;
                    Function0<Unit> function0 = this.m;
                    Result.Companion companion = Result.INSTANCE;
                    androidx.lifecycle.u uVarF = q.f(qVar);
                    int iL = ((l() + m()) * l()) % k();
                    n();
                    androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.RESUMED;
                    p2 immediate = kotlinx.coroutines.g1.c().getImmediate();
                    boolean zIsDispatchNeeded = immediate.isDispatchNeeded(getContext());
                    if (zIsDispatchNeeded) {
                        aVar = new a(function0);
                        this.j = 1;
                        if (a2.a(uVarF, bVar, zIsDispatchNeeded, immediate, aVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (uVarF.b() == androidx.lifecycle.u.b.DESTROYED) {
                            throw new androidx.lifecycle.z();
                        }
                        int iL2 = l();
                        int iM = (iL2 * (m() + iL2)) % k();
                        if (uVarF.b().compareTo(bVar) >= 0) {
                            function0.invoke();
                            Unit unit = Unit.INSTANCE;
                        } else {
                            aVar = new a(function0);
                            this.j = 1;
                            if (a2.a(uVarF, bVar, zIsDispatchNeeded, immediate, aVar, this) == coroutine_suspended) {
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
                Result.m21constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m21constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class e extends Lambda implements Function0<Unit> {
        public final /* synthetic */ InMobileException b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InMobileException inMobileException) {
            super(0);
            this.b = inMobileException;
        }

        public static int b() {
            return 2;
        }

        public static int c() {
            return 84;
        }

        public static int d() {
            return 1;
        }

        public static int e() {
            return 0;
        }

        public final void a() {
            InMobileFIDO.Callback callbackB = q.b(q.this);
            int iC = ((c() + d()) * c()) % b();
            e();
            InMobileException inMobileException = this.b;
            int iC2 = c();
            int iD = (iC2 * (d() + iC2)) % b();
            callbackB.registrationDidFail(inMobileException);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            Unit unit = Unit.INSTANCE;
            int iC = ((c() + d()) * c()) % b();
            e();
            int iC2 = ((c() + d()) * c()) % b();
            e();
            return unit;
        }
    }

    public q(androidx.lifecycle.u lifecycle, InMobileFIDO.Callback callbacks) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.a = lifecycle;
        this.b = callbacks;
        this.c = androidx.lifecycle.c0.a(lifecycle);
    }

    public static final /* synthetic */ InMobileFIDO.Callback b(q qVar) {
        int i = d;
        if (((e + i) * i) % k() != h()) {
            d = 41;
            g = j();
        }
        InMobileFIDO.Callback callback = qVar.b;
        int i2 = d;
        if ((i2 * (e + i2)) % f != 0) {
            d = 80;
            g = 3;
        }
        return callback;
    }

    private final void d(Function0<Unit> function0) {
        int i = d;
        if ((i * (e + i)) % f != 0) {
            d = j();
            g = 22;
        }
        int i2 = d;
        if ((i2 * (e + i2)) % f != 0) {
            d = j();
            g = 59;
        }
        kotlinx.coroutines.k.d(this.c, null, null, new d(function0, null), 3, null);
    }

    public static final /* synthetic */ androidx.lifecycle.u f(q qVar) {
        int i = d;
        if (((e + i) * i) % f != h()) {
            d = j();
            g = 26;
        }
        int i2 = d;
        if (((e + i2) * i2) % k() != h()) {
            d = j();
            g = 52;
        }
        return qVar.a;
    }

    public static int h() {
        return 0;
    }

    public static int i() {
        return 1;
    }

    public static int j() {
        return 64;
    }

    public static int k() {
        return 2;
    }

    public final void a(InMobileException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        e eVar = new e(exception);
        int i = d + i();
        int i2 = d;
        int i3 = f;
        if ((i * i2) % i3 != g) {
            if ((i2 * (e + i2)) % i3 != 0) {
                d = 60;
                g = 7;
            }
            d = 46;
            g = 94;
        }
        d(eVar);
    }

    public final void c(InMobileException exception) {
        int i = d;
        int i2 = e + i;
        if (((i() + i) * i) % f != 0) {
            d = 45;
            g = j();
        }
        if ((i2 * i) % f != g) {
            d = j();
            g = 81;
        }
        Intrinsics.checkNotNullParameter(exception, "exception");
        d(new c(exception));
    }

    public final void e(byte[] userAccountId, String username) {
        Intrinsics.checkNotNullParameter(userAccountId, "userAccountId");
        Intrinsics.checkNotNullParameter(username, "username");
        d(new a(userAccountId, username));
    }

    public final void g(byte[] userAccountId, String username) {
        Intrinsics.checkNotNullParameter(userAccountId, "userAccountId");
        Intrinsics.checkNotNullParameter(username, "username");
        b bVar = new b(userAccountId, username);
        int i = d;
        if ((i * (e + i)) % f != 0) {
            d = 82;
            e = 41;
        }
        d(bVar);
        int i2 = d;
        if ((i2 * (e + i2)) % f != 0) {
            d = 76;
            e = 51;
        }
    }
}
