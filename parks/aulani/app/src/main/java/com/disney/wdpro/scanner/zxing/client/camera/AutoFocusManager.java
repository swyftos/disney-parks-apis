package com.disney.wdpro.scanner.zxing.client.camera;

import android.hardware.Camera;
import android.os.Bundle;
import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.disney.wdpro.scanner.zxing.client.utils.Constants;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: AutoFocusManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0006\u0010\u0013\u001a\u00020\u000eJ\u0006\u0010\u0014\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0018\u00010\nR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/scanner/zxing/client/camera/AutoFocusManager;", "Landroid/hardware/Camera$AutoFocusCallback;", "camera", "Landroid/hardware/Camera;", "prefs", "Landroid/os/Bundle;", "(Landroid/hardware/Camera;Landroid/os/Bundle;)V", "focusing", "", "outstandingTask", "Lcom/disney/wdpro/scanner/zxing/client/camera/AutoFocusManager$AutoFocusTask;", "stopped", "useAutoFocus", "autoFocusAgainLater", "", "cancelOutstandingTask", "onAutoFocus", "success", "theCamera", "start", "stop", "AutoFocusTask", "Companion", "scanner-zxing_release"}, k = 1, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AutoFocusManager implements Camera.AutoFocusCallback {
    private static final long AUTO_FOCUS_INTERVAL_MS = 600;
    private static Collection<String> FOCUS_MODES_CALLING_AF;
    private final Camera camera;
    private boolean focusing;
    private AutoFocusTask outstandingTask;
    private boolean stopped;
    private final boolean useAutoFocus;
    private static final String TAG = "AutoFocusManager";

    public AutoFocusManager(Camera camera, Bundle bundle) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(bundle, "prefs");
        this.camera = camera;
        String focusMode = camera.getParameters().getFocusMode();
        boolean z = bundle.getBoolean(Constants.KEY_AUTO_FOCUS, true) && FOCUS_MODES_CALLING_AF.contains(focusMode);
        this.useAutoFocus = z;
        Log.i(TAG, "Current focus mode '" + ((Object) focusMode) + "'; use auto focus? " + z);
        start();
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public synchronized void onAutoFocus(boolean success, Camera theCamera) {
        Intrinsics.checkNotNullParameter(theCamera, "theCamera");
        this.focusing = false;
        autoFocusAgainLater();
    }

    private final synchronized void autoFocusAgainLater() {
        if (!this.stopped && this.outstandingTask == null) {
            CoroutineDispatcher coroutineDispatcher = null;
            AutoFocusTask autoFocusTask = new AutoFocusTask(coroutineDispatcher, 1, coroutineDispatcher);
            try {
                autoFocusTask.execute();
                this.outstandingTask = autoFocusTask;
            } catch (RejectedExecutionException e) {
                Log.w(TAG, "Could not request auto focus", e);
            }
        }
    }

    public final synchronized void start() {
        if (this.useAutoFocus) {
            this.outstandingTask = null;
            if (!this.stopped && !this.focusing) {
                try {
                    this.camera.autoFocus(this);
                    this.focusing = true;
                } catch (RuntimeException e) {
                    Log.w(TAG, "Unexpected exception while focusing", e);
                    autoFocusAgainLater();
                }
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

    public final synchronized void stop() {
        this.stopped = true;
        if (this.useAutoFocus) {
            cancelOutstandingTask();
            try {
                this.camera.cancelAutoFocus();
            } catch (RuntimeException e) {
                Log.w(TAG, "Unexpected exception while cancelling focusing", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AutoFocusManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0011\u0010\t\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/scanner/zxing/client/camera/AutoFocusManager$AutoFocusTask;", "", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lcom/disney/wdpro/scanner/zxing/client/camera/AutoFocusManager;Lkotlinx/coroutines/CoroutineDispatcher;)V", "job", "Lkotlinx/coroutines/Job;", "cancel", "", "doInBackground", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "scanner-zxing_release"}, k = 1, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    final class AutoFocusTask {
        private final CoroutineDispatcher dispatcher;
        private Job job;

        public AutoFocusTask(AutoFocusManager autoFocusManager, CoroutineDispatcher coroutineDispatcher) {
            Intrinsics.checkNotNullParameter(autoFocusManager, "this$0");
            Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
            AutoFocusManager.this = autoFocusManager;
            this.dispatcher = coroutineDispatcher;
        }

        public /* synthetic */ AutoFocusTask(CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(AutoFocusManager.this, (i & 1) != 0 ? Dispatchers.getDefault() : coroutineDispatcher);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object doInBackground(Continuation<? super Unit> continuation) {
            AutoFocusManager$AutoFocusTask$doInBackground$1 autoFocusManager$AutoFocusTask$doInBackground$1;
            if (continuation instanceof AutoFocusManager$AutoFocusTask$doInBackground$1) {
                autoFocusManager$AutoFocusTask$doInBackground$1 = (AutoFocusManager$AutoFocusTask$doInBackground$1) continuation;
                if ((autoFocusManager$AutoFocusTask$doInBackground$1.label & Integer.MIN_VALUE) != 0) {
                    autoFocusManager$AutoFocusTask$doInBackground$1.label -= Integer.MIN_VALUE;
                } else {
                    autoFocusManager$AutoFocusTask$doInBackground$1 = new AutoFocusManager$AutoFocusTask$doInBackground$1(this, continuation);
                }
            } else {
                autoFocusManager$AutoFocusTask$doInBackground$1 = new AutoFocusManager$AutoFocusTask$doInBackground$1(this, continuation);
            }
            Object obj = autoFocusManager$AutoFocusTask$doInBackground$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = autoFocusManager$AutoFocusTask$doInBackground$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                autoFocusManager$AutoFocusTask$doInBackground$1.L$0 = this;
                autoFocusManager$AutoFocusTask$doInBackground$1.label = 1;
                if (DelayKt.delay(AutoFocusManager.AUTO_FOCUS_INTERVAL_MS, autoFocusManager$AutoFocusTask$doInBackground$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (AutoFocusTask) autoFocusManager$AutoFocusTask$doInBackground$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            AutoFocusManager.this.start();
            return Unit.INSTANCE;
        }

        public final void execute() {
            Job job = null;
            Job jobLaunch$default = BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(this.dispatcher), (CoroutineContext) null, (CoroutineStart) null, new AutoFocusManager$AutoFocusTask$execute$1(this, null), 3, (Object) null);
            this.job = jobLaunch$default;
            if (jobLaunch$default == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
            } else {
                job = jobLaunch$default;
            }
            job.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.scanner.zxing.client.camera.AutoFocusManager$AutoFocusTask$execute$2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Throwable th) {
                    if (th != null) {
                        Log.e(AutoFocusManager.TAG, Intrinsics.stringPlus("Error completing AutoFocusTask: ", th));
                    }
                }
            });
        }

        public final void cancel() {
            Job job = this.job;
            if (job != null) {
                if (job == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("job");
                    job = null;
                }
                if (job.isActive()) {
                    Job job2 = this.job;
                    if (job2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("job");
                        job2 = null;
                    }
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
            }
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        FOCUS_MODES_CALLING_AF = arrayList;
        arrayList.add(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE);
        FOCUS_MODES_CALLING_AF.add("macro");
    }
}
