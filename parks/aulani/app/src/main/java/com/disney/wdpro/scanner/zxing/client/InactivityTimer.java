package com.disney.wdpro.scanner.zxing.client;

import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.scanner.zxing.client.interfaces.ErrorHandler;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: InactivityTimer.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0010B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0002J\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0018\u00010\bR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/scanner/zxing/client/InactivityTimer;", "", "errorHandler", "Lcom/disney/wdpro/scanner/zxing/client/interfaces/ErrorHandler;", "inactivityTimeOut", "", "(Lcom/disney/wdpro/scanner/zxing/client/interfaces/ErrorHandler;I)V", "inactivityTask", "Lcom/disney/wdpro/scanner/zxing/client/InactivityTimer$InactivityCoroutineTask;", "cancel", "", "onActivity", "onPause", "onResume", "shutdown", "Companion", "InactivityCoroutineTask", "scanner-zxing_release"}, k = 1, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class InactivityTimer {
    private static final String TAG = "InactivityTimer";
    private final ErrorHandler errorHandler;
    private InactivityCoroutineTask inactivityTask;
    private final int inactivityTimeOut;

    public InactivityTimer(ErrorHandler errorHandler, int i) {
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        this.errorHandler = errorHandler;
        this.inactivityTimeOut = i;
    }

    public final synchronized void onActivity() {
        cancel();
        CoroutineDispatcher coroutineDispatcher = null;
        InactivityCoroutineTask inactivityCoroutineTask = new InactivityCoroutineTask(coroutineDispatcher, 1, coroutineDispatcher);
        this.inactivityTask = inactivityCoroutineTask;
        inactivityCoroutineTask.execute();
    }

    public final synchronized void onPause() {
        cancel();
    }

    public final synchronized void onResume() {
        onActivity();
    }

    private final synchronized void cancel() {
        InactivityCoroutineTask inactivityCoroutineTask = this.inactivityTask;
        if (inactivityCoroutineTask != null) {
            inactivityCoroutineTask.cancel();
            this.inactivityTask = null;
        }
    }

    public final void shutdown() {
        cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: InactivityTimer.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0011\u0010\t\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/scanner/zxing/client/InactivityTimer$InactivityCoroutineTask;", "", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lcom/disney/wdpro/scanner/zxing/client/InactivityTimer;Lkotlinx/coroutines/CoroutineDispatcher;)V", "job", "Lkotlinx/coroutines/Job;", "cancel", "", "doInBackground", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "scanner-zxing_release"}, k = 1, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    final class InactivityCoroutineTask {
        private final CoroutineDispatcher dispatcher;
        private Job job;

        public InactivityCoroutineTask(InactivityTimer inactivityTimer, CoroutineDispatcher coroutineDispatcher) {
            Intrinsics.checkNotNullParameter(inactivityTimer, "this$0");
            Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
            InactivityTimer.this = inactivityTimer;
            this.dispatcher = coroutineDispatcher;
        }

        public /* synthetic */ InactivityCoroutineTask(CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(InactivityTimer.this, (i & 1) != 0 ? Dispatchers.getDefault() : coroutineDispatcher);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object doInBackground(Continuation<? super Unit> continuation) {
            InactivityTimer$InactivityCoroutineTask$doInBackground$1 inactivityTimer$InactivityCoroutineTask$doInBackground$1;
            if (continuation instanceof InactivityTimer$InactivityCoroutineTask$doInBackground$1) {
                inactivityTimer$InactivityCoroutineTask$doInBackground$1 = (InactivityTimer$InactivityCoroutineTask$doInBackground$1) continuation;
                if ((inactivityTimer$InactivityCoroutineTask$doInBackground$1.label & Integer.MIN_VALUE) != 0) {
                    inactivityTimer$InactivityCoroutineTask$doInBackground$1.label -= Integer.MIN_VALUE;
                } else {
                    inactivityTimer$InactivityCoroutineTask$doInBackground$1 = new InactivityTimer$InactivityCoroutineTask$doInBackground$1(this, continuation);
                }
            } else {
                inactivityTimer$InactivityCoroutineTask$doInBackground$1 = new InactivityTimer$InactivityCoroutineTask$doInBackground$1(this, continuation);
            }
            Object obj = inactivityTimer$InactivityCoroutineTask$doInBackground$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = inactivityTimer$InactivityCoroutineTask$doInBackground$1.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = ((long) InactivityTimer.this.inactivityTimeOut) * 1000;
                    inactivityTimer$InactivityCoroutineTask$doInBackground$1.L$0 = this;
                    inactivityTimer$InactivityCoroutineTask$doInBackground$1.label = 1;
                    if (DelayKt.delay(j, inactivityTimer$InactivityCoroutineTask$doInBackground$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (InactivityCoroutineTask) inactivityTimer$InactivityCoroutineTask$doInBackground$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                Log.w(InactivityTimer.TAG, "calling onScanFailed() due to inactivity");
                InactivityTimer.this.errorHandler.reportTimeOut();
            } catch (InterruptedException unused) {
                this.cancel();
            }
            return Unit.INSTANCE;
        }

        public final void execute() {
            Job job = null;
            Job jobLaunch$default = BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(this.dispatcher), (CoroutineContext) null, (CoroutineStart) null, new InactivityTimer$InactivityCoroutineTask$execute$1(this, null), 3, (Object) null);
            this.job = jobLaunch$default;
            if (jobLaunch$default == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
            } else {
                job = jobLaunch$default;
            }
            job.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.scanner.zxing.client.InactivityTimer$InactivityCoroutineTask$execute$2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Throwable th) {
                    if (th != null) {
                        Log.e(InactivityTimer.TAG, Intrinsics.stringPlus("Error completing AutoFocusTask: ", th));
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
}
