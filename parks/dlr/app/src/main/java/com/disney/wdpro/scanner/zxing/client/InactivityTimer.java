package com.disney.wdpro.scanner.zxing.client;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.scanner.zxing.client.interfaces.ErrorHandler;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0010B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0002J\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0018\u00010\bR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/scanner/zxing/client/InactivityTimer;", "", "errorHandler", "Lcom/disney/wdpro/scanner/zxing/client/interfaces/ErrorHandler;", "inactivityTimeOut", "", "(Lcom/disney/wdpro/scanner/zxing/client/interfaces/ErrorHandler;I)V", "inactivityTask", "Lcom/disney/wdpro/scanner/zxing/client/InactivityTimer$InactivityCoroutineTask;", "cancel", "", "onActivity", "onPause", "onResume", "shutdown", "Companion", "InactivityCoroutineTask", "scanner-zxing_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, 6, 0}, xi = 48)
public final class InactivityTimer {
    private static final String TAG = InactivityTimer.class.getSimpleName();

    @NotNull
    private final ErrorHandler errorHandler;

    @Nullable
    private InactivityCoroutineTask inactivityTask;
    private final int inactivityTimeOut;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/scanner/zxing/client/InactivityTimer$InactivityCoroutineTask;", "", "Lkotlinx/coroutines/l0;", "dispatcher", "<init>", "(Lcom/disney/wdpro/scanner/zxing/client/InactivityTimer;Lkotlinx/coroutines/l0;)V", "", "doInBackground", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "()V", "cancel", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/f2;", "job", "Lkotlinx/coroutines/f2;", "scanner-zxing_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, 6, 0}, xi = 48)
    @Instrumented
    final class InactivityCoroutineTask {

        @NotNull
        private final l0 dispatcher;
        private f2 job;

        public InactivityCoroutineTask(@NotNull InactivityTimer inactivityTimer, l0 l0Var) {
            Intrinsics.checkNotNullParameter(inactivityTimer, "this$0");
            Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
            InactivityTimer.this = inactivityTimer;
            this.dispatcher = l0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object doInBackground(Continuation<? super Unit> continuation) {
            InactivityTimer$InactivityCoroutineTask$doInBackground$1 inactivityTimer$InactivityCoroutineTask$doInBackground$1;
            if (continuation instanceof InactivityTimer$InactivityCoroutineTask$doInBackground$1) {
                inactivityTimer$InactivityCoroutineTask$doInBackground$1 = (InactivityTimer$InactivityCoroutineTask$doInBackground$1) continuation;
                int i = inactivityTimer$InactivityCoroutineTask$doInBackground$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    inactivityTimer$InactivityCoroutineTask$doInBackground$1.label = i - Integer.MIN_VALUE;
                } else {
                    inactivityTimer$InactivityCoroutineTask$doInBackground$1 = new InactivityTimer$InactivityCoroutineTask$doInBackground$1(this, continuation);
                }
            } else {
                inactivityTimer$InactivityCoroutineTask$doInBackground$1 = new InactivityTimer$InactivityCoroutineTask$doInBackground$1(this, continuation);
            }
            Object obj = inactivityTimer$InactivityCoroutineTask$doInBackground$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = inactivityTimer$InactivityCoroutineTask$doInBackground$1.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = ((long) InactivityTimer.this.inactivityTimeOut) * 1000;
                    inactivityTimer$InactivityCoroutineTask$doInBackground$1.L$0 = this;
                    inactivityTimer$InactivityCoroutineTask$doInBackground$1.label = 1;
                    if (z0.b(j, inactivityTimer$InactivityCoroutineTask$doInBackground$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (InactivityCoroutineTask) inactivityTimer$InactivityCoroutineTask$doInBackground$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                LogInstrumentation.w(InactivityTimer.TAG, "calling onScanFailed() due to inactivity");
                InactivityTimer.this.errorHandler.reportTimeOut();
            } catch (InterruptedException unused) {
                this.cancel();
            }
            return Unit.INSTANCE;
        }

        public final void cancel() {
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

        public final void execute() {
            f2 f2Var = null;
            f2 f2VarD = i.d(q0.a(this.dispatcher), (CoroutineContext) null, (r0) null, new InactivityTimer$InactivityCoroutineTask$execute$1(this, null), 3, (Object) null);
            this.job = f2VarD;
            if (f2VarD == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
            } else {
                f2Var = f2VarD;
            }
            f2Var.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.scanner.zxing.client.InactivityTimer$InactivityCoroutineTask$execute$2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Throwable th) {
                    if (th != null) {
                        LogInstrumentation.e(InactivityTimer.TAG, Intrinsics.stringPlus("Error completing AutoFocusTask: ", th));
                    }
                }
            });
        }

        public /* synthetic */ InactivityCoroutineTask(l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(InactivityTimer.this, (i & 1) != 0 ? g1.a() : l0Var);
        }
    }

    public InactivityTimer(@NotNull ErrorHandler errorHandler, int i) {
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        this.errorHandler = errorHandler;
        this.inactivityTimeOut = i;
    }

    private final synchronized void cancel() {
        InactivityCoroutineTask inactivityCoroutineTask = this.inactivityTask;
        if (inactivityCoroutineTask != null) {
            inactivityCoroutineTask.cancel();
            this.inactivityTask = null;
        }
    }

    public final synchronized void onActivity() {
        cancel();
        l0 l0Var = null;
        InactivityCoroutineTask inactivityCoroutineTask = new InactivityCoroutineTask(l0Var, 1, l0Var);
        this.inactivityTask = inactivityCoroutineTask;
        inactivityCoroutineTask.execute();
    }

    public final synchronized void onPause() {
        cancel();
    }

    public final synchronized void onResume() {
        onActivity();
    }

    public final void shutdown() {
        cancel();
    }
}
