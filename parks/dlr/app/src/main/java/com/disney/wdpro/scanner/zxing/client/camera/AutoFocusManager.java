package com.disney.wdpro.scanner.zxing.client.camera;

import android.hardware.Camera;
import android.os.Bundle;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.scanner.zxing.client.utils.Constants;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0006\u0010\u0013\u001a\u00020\u000eJ\u0006\u0010\u0014\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0018\u00010\nR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/scanner/zxing/client/camera/AutoFocusManager;", "Landroid/hardware/Camera$AutoFocusCallback;", "camera", "Landroid/hardware/Camera;", "prefs", "Landroid/os/Bundle;", "(Landroid/hardware/Camera;Landroid/os/Bundle;)V", "focusing", "", "outstandingTask", "Lcom/disney/wdpro/scanner/zxing/client/camera/AutoFocusManager$AutoFocusTask;", "stopped", "useAutoFocus", "autoFocusAgainLater", "", "cancelOutstandingTask", "onAutoFocus", "success", "theCamera", "start", "stop", "AutoFocusTask", "Companion", "scanner-zxing_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, 6, 0}, xi = 48)
@Instrumented
public final class AutoFocusManager implements Camera.AutoFocusCallback {
    private static final long AUTO_FOCUS_INTERVAL_MS = 600;

    @NotNull
    private static Collection<String> FOCUS_MODES_CALLING_AF;

    @NotNull
    private final Camera camera;
    private boolean focusing;

    @Nullable
    private AutoFocusTask outstandingTask;
    private boolean stopped;
    private final boolean useAutoFocus;
    private static final String TAG = AutoFocusManager.class.getSimpleName();

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/scanner/zxing/client/camera/AutoFocusManager$AutoFocusTask;", "", "Lkotlinx/coroutines/l0;", "dispatcher", "<init>", "(Lcom/disney/wdpro/scanner/zxing/client/camera/AutoFocusManager;Lkotlinx/coroutines/l0;)V", "", "doInBackground", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "()V", "cancel", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/f2;", "job", "Lkotlinx/coroutines/f2;", "scanner-zxing_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, 6, 0}, xi = 48)
    final class AutoFocusTask {

        @NotNull
        private final l0 dispatcher;
        private f2 job;

        public AutoFocusTask(@NotNull AutoFocusManager autoFocusManager, l0 l0Var) {
            Intrinsics.checkNotNullParameter(autoFocusManager, "this$0");
            Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
            AutoFocusManager.this = autoFocusManager;
            this.dispatcher = l0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object doInBackground(Continuation<? super Unit> continuation) {
            AutoFocusManager$AutoFocusTask$doInBackground$1 autoFocusManager$AutoFocusTask$doInBackground$1;
            if (continuation instanceof AutoFocusManager$AutoFocusTask$doInBackground$1) {
                autoFocusManager$AutoFocusTask$doInBackground$1 = (AutoFocusManager$AutoFocusTask$doInBackground$1) continuation;
                int i = autoFocusManager$AutoFocusTask$doInBackground$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    autoFocusManager$AutoFocusTask$doInBackground$1.label = i - Integer.MIN_VALUE;
                } else {
                    autoFocusManager$AutoFocusTask$doInBackground$1 = new AutoFocusManager$AutoFocusTask$doInBackground$1(this, continuation);
                }
            } else {
                autoFocusManager$AutoFocusTask$doInBackground$1 = new AutoFocusManager$AutoFocusTask$doInBackground$1(this, continuation);
            }
            Object obj = autoFocusManager$AutoFocusTask$doInBackground$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = autoFocusManager$AutoFocusTask$doInBackground$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                autoFocusManager$AutoFocusTask$doInBackground$1.L$0 = this;
                autoFocusManager$AutoFocusTask$doInBackground$1.label = 1;
                if (z0.b(AutoFocusManager.AUTO_FOCUS_INTERVAL_MS, autoFocusManager$AutoFocusTask$doInBackground$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (AutoFocusTask) autoFocusManager$AutoFocusTask$doInBackground$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            AutoFocusManager.this.start();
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
            f2 f2VarD = i.d(q0.a(this.dispatcher), (CoroutineContext) null, (r0) null, new AutoFocusManager$AutoFocusTask$execute$1(this, null), 3, (Object) null);
            this.job = f2VarD;
            if (f2VarD == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
            } else {
                f2Var = f2VarD;
            }
            f2Var.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.scanner.zxing.client.camera.AutoFocusManager$AutoFocusTask$execute$2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Throwable th) {
                    if (th != null) {
                        LogInstrumentation.e(AutoFocusManager.TAG, Intrinsics.stringPlus("Error completing AutoFocusTask: ", th));
                    }
                }
            });
        }

        public /* synthetic */ AutoFocusTask(l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(AutoFocusManager.this, (i & 1) != 0 ? g1.a() : l0Var);
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        FOCUS_MODES_CALLING_AF = arrayList;
        arrayList.add("auto");
        FOCUS_MODES_CALLING_AF.add("macro");
    }

    public AutoFocusManager(@NotNull Camera camera, @NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(bundle, "prefs");
        this.camera = camera;
        String focusMode = camera.getParameters().getFocusMode();
        boolean z = bundle.getBoolean(Constants.KEY_AUTO_FOCUS, true) && FOCUS_MODES_CALLING_AF.contains(focusMode);
        this.useAutoFocus = z;
        LogInstrumentation.i(TAG, "Current focus mode '" + ((Object) focusMode) + "'; use auto focus? " + z);
        start();
    }

    private final synchronized void autoFocusAgainLater() {
        if (!this.stopped && this.outstandingTask == null) {
            l0 l0Var = null;
            AutoFocusTask autoFocusTask = new AutoFocusTask(l0Var, 1, l0Var);
            try {
                autoFocusTask.execute();
                this.outstandingTask = autoFocusTask;
            } catch (RejectedExecutionException e) {
                LogInstrumentation.w(TAG, "Could not request auto focus", e);
            }
        }
    }

    private final synchronized void cancelOutstandingTask() {
        AutoFocusTask autoFocusTask = this.outstandingTask;
        if (autoFocusTask != null) {
            Intrinsics.checkNotNull(autoFocusTask);
            autoFocusTask.cancel();
            this.outstandingTask = null;
        }
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public synchronized void onAutoFocus(boolean success, @NotNull Camera theCamera) {
        Intrinsics.checkNotNullParameter(theCamera, "theCamera");
        this.focusing = false;
        autoFocusAgainLater();
    }

    public final synchronized void start() {
        try {
            if (this.useAutoFocus) {
                this.outstandingTask = null;
                if (!this.stopped && !this.focusing) {
                    try {
                        this.camera.autoFocus(this);
                        this.focusing = true;
                    } catch (RuntimeException e) {
                        LogInstrumentation.w(TAG, "Unexpected exception while focusing", e);
                        autoFocusAgainLater();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void stop() {
        this.stopped = true;
        if (this.useAutoFocus) {
            cancelOutstandingTask();
            try {
                this.camera.cancelAutoFocus();
            } catch (RuntimeException e) {
                LogInstrumentation.w(TAG, "Unexpected exception while cancelling focusing", e);
            }
        }
    }
}
