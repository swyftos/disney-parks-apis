package a70;

import android.hardware.Camera;
import android.os.Bundle;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.CancellationException;
import java.util.concurrent.RejectedExecutionException;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\nJ\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0019\u001a\b\u0018\u00010\u0018R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"La70/a;", "Landroid/hardware/Camera$AutoFocusCallback;", "Landroid/hardware/Camera;", "camera", "Landroid/os/Bundle;", "prefs", "<init>", "(Landroid/hardware/Camera;Landroid/os/Bundle;)V", "", "b", "()V", "c", "", "success", "theCamera", "onAutoFocus", "(ZLandroid/hardware/Camera;)V", "d", "e", "Landroid/hardware/Camera;", "stopped", "Z", "focusing", "useAutoFocus", "La70/a$a;", "outstandingTask", "La70/a$a;", "Companion", "a", "scanner-zxing_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Instrumented
public final class a implements Camera.AutoFocusCallback {
    private static Collection<String> FOCUS_MODES_CALLING_AF;
    private final Camera camera;
    private boolean focusing;
    private C0001a outstandingTask;
    private boolean stopped;
    private final boolean useAutoFocus;
    private static final String TAG = a.class.getSimpleName();

    /* JADX INFO: renamed from: a70.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"La70/a$a;", "", "Lkotlinx/coroutines/l0;", "dispatcher", "<init>", "(La70/a;Lkotlinx/coroutines/l0;)V", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "()V", "b", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/f2;", "job", "Lkotlinx/coroutines/f2;", "scanner-zxing_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private final class C0001a {
        private final l0 dispatcher;
        private f2 job;

        /* JADX INFO: renamed from: a70.a$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.scanner.zxing.client.camera.AutoFocusManager$AutoFocusTask", f = "AutoFocusManager.kt", i = {0}, l = {97}, m = "doInBackground", n = {"this"}, s = {"L$0"})
        static final class C0002a extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;

            C0002a(Continuation<? super C0002a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return C0001a.this.c(this);
            }
        }

        /* JADX INFO: renamed from: a70.a$a$b */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 6, 0})
        @DebugMetadata(c = "com.disney.wdpro.scanner.zxing.client.camera.AutoFocusManager$AutoFocusTask$execute$1", f = "AutoFocusManager.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;

            b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return C0001a.this.new b(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    C0001a c0001a = C0001a.this;
                    this.label = 1;
                    if (c0001a.c(this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: a70.a$a$c */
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
                    LogInstrumentation.e(a.TAG, Intrinsics.stringPlus("Error completing AutoFocusTask: ", th));
                }
            }
        }

        public C0001a(a aVar, l0 l0Var) {
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
            a.this = aVar;
            this.dispatcher = l0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object c(Continuation<? super Unit> continuation) {
            C0002a c0002a;
            if (continuation instanceof C0002a) {
                c0002a = (C0002a) continuation;
                int i = c0002a.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0002a.label = i - Integer.MIN_VALUE;
                } else {
                    c0002a = new C0002a(continuation);
                }
            } else {
                c0002a = new C0002a(continuation);
            }
            Object obj = c0002a.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0002a.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                c0002a.L$0 = this;
                c0002a.label = 1;
                if (z0.b(600L, c0002a) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (C0001a) c0002a.L$0;
                ResultKt.throwOnFailure(obj);
            }
            a.this.d();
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
            f2 f2VarD = i.d(q0.a(this.dispatcher), (CoroutineContext) null, (r0) null, new b(null), 3, (Object) null);
            this.job = f2VarD;
            if (f2VarD == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
            } else {
                f2Var = f2VarD;
            }
            f2Var.invokeOnCompletion(c.INSTANCE);
        }

        public /* synthetic */ C0001a(l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(a.this, (i & 1) != 0 ? g1.a() : l0Var);
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        FOCUS_MODES_CALLING_AF = arrayList;
        arrayList.add("auto");
        FOCUS_MODES_CALLING_AF.add("macro");
    }

    public a(Camera camera, Bundle bundle) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(bundle, "prefs");
        this.camera = camera;
        String focusMode = camera.getParameters().getFocusMode();
        boolean z = bundle.getBoolean("preferences_auto_focus", true) && FOCUS_MODES_CALLING_AF.contains(focusMode);
        this.useAutoFocus = z;
        LogInstrumentation.i(TAG, "Current focus mode '" + ((Object) focusMode) + "'; use auto focus? " + z);
        d();
    }

    private final synchronized void b() {
        try {
            if (!this.stopped && this.outstandingTask == null) {
                l0 l0Var = null;
                C0001a c0001a = new C0001a(l0Var, 1, l0Var);
                try {
                    c0001a.d();
                    this.outstandingTask = c0001a;
                } catch (RejectedExecutionException e) {
                    LogInstrumentation.w(TAG, "Could not request auto focus", e);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void c() {
        C0001a c0001a = this.outstandingTask;
        if (c0001a != null) {
            Intrinsics.checkNotNull(c0001a);
            c0001a.b();
            this.outstandingTask = null;
        }
    }

    public final synchronized void d() {
        try {
            if (this.useAutoFocus) {
                this.outstandingTask = null;
                if (!this.stopped && !this.focusing) {
                    try {
                        this.camera.autoFocus(this);
                        this.focusing = true;
                    } catch (RuntimeException e) {
                        LogInstrumentation.w(TAG, "Unexpected exception while focusing", e);
                        b();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e() {
        try {
            this.stopped = true;
            if (this.useAutoFocus) {
                c();
                try {
                    this.camera.cancelAutoFocus();
                } catch (RuntimeException e) {
                    LogInstrumentation.w(TAG, "Unexpected exception while cancelling focusing", e);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public synchronized void onAutoFocus(boolean success, Camera theCamera) {
        Intrinsics.checkNotNullParameter(theCamera, "theCamera");
        this.focusing = false;
        b();
    }
}
