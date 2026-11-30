package z60;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0002\u0015\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\nJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001c\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lz60/e;", "", "Lc70/b;", "errorHandler", "", "inactivityTimeOut", "<init>", "(Lc70/b;I)V", "", "d", "()V", "e", "f", "g", "h", "Lc70/b;", "I", "Lz60/e$b;", "inactivityTask", "Lz60/e$b;", "Companion", "a", "b", "scanner-zxing_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class e {
    private static final String TAG = e.class.getSimpleName();
    private final c70.b errorHandler;
    private b inactivityTask;
    private final int inactivityTimeOut;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lz60/e$b;", "", "Lkotlinx/coroutines/l0;", "dispatcher", "<init>", "(Lz60/e;Lkotlinx/coroutines/l0;)V", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "()V", "b", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/f2;", "job", "Lkotlinx/coroutines/f2;", "scanner-zxing_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    @Instrumented
    private final class b {
        private final l0 dispatcher;
        private f2 job;

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.scanner.zxing.client.InactivityTimer$InactivityCoroutineTask", f = "InactivityTimer.kt", i = {0}, l = {57}, m = "doInBackground", n = {"this"}, s = {"L$0"})
        static final class a extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return b.this.c(this);
            }
        }

        /* JADX INFO: renamed from: z60.e$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 6, 0})
        @DebugMetadata(c = "com.disney.wdpro.scanner.zxing.client.InactivityTimer$InactivityCoroutineTask$execute$1", f = "InactivityTimer.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
        static final class C0082b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;

            C0082b(Continuation<? super C0082b> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new C0082b(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = b.this;
                    this.label = 1;
                    if (bVar.c(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @Instrumented
        static final class c extends Lambda implements Function1<Throwable, Unit> {
            public static final c INSTANCE = new c();

            c() {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                if (th != null) {
                    LogInstrumentation.e(e.TAG, Intrinsics.stringPlus("Error completing AutoFocusTask: ", th));
                }
            }
        }

        public b(e eVar, l0 l0Var) {
            Intrinsics.checkNotNullParameter(eVar, "this$0");
            Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
            e.this = eVar;
            this.dispatcher = l0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object c(Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i = aVar.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.label = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object obj = aVar.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = aVar.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = ((long) e.this.inactivityTimeOut) * 1000;
                    aVar.L$0 = this;
                    aVar.label = 1;
                    if (z0.b(j, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (b) aVar.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                LogInstrumentation.w(e.TAG, "calling onScanFailed() due to inactivity");
                e.this.errorHandler.c();
            } catch (InterruptedException unused) {
                this.b();
            }
            return Unit.INSTANCE;
        }

        public final void b() {
            f2 f2Var = this.job;
            if (f2Var != null) {
                if (f2Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("job");
                    f2Var = null;
                }
                if (f2Var.isActive()) {
                    f2 f2Var2 = this.job;
                    if (f2Var2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("job");
                        f2Var2 = null;
                    }
                    f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
                }
            }
        }

        public final void d() {
            f2 f2Var = null;
            f2 f2VarD = i.d(q0.a(this.dispatcher), (CoroutineContext) null, (r0) null, new C0082b(null), 3, (Object) null);
            this.job = f2VarD;
            if (f2VarD == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
            } else {
                f2Var = f2VarD;
            }
            f2Var.invokeOnCompletion(c.INSTANCE);
        }

        public /* synthetic */ b(l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(e.this, (i & 1) != 0 ? g1.a() : l0Var);
        }
    }

    public e(c70.b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "errorHandler");
        this.errorHandler = bVar;
        this.inactivityTimeOut = i;
    }

    private final synchronized void d() {
        b bVar = this.inactivityTask;
        if (bVar != null) {
            bVar.b();
            this.inactivityTask = null;
        }
    }

    public final synchronized void e() {
        d();
        l0 l0Var = null;
        b bVar = new b(l0Var, 1, l0Var);
        this.inactivityTask = bVar;
        bVar.d();
    }

    public final synchronized void f() {
        d();
    }

    public final synchronized void g() {
        e();
    }

    public final void h() {
        d();
    }
}
