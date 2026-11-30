package apptentive.com.android.feedback.message;

import apptentive.com.android.concurrent.Executor;
import apptentive.com.android.concurrent.SerialExecutorQueue;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.delay.packet.DelayInformation;

/* JADX INFO: compiled from: MessagePollingScheduler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0016J.\u0010\u0010\u001a\u00020\n2\n\u0010\u0011\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0012\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0004\u0012\u00020\n0\tj\u0002`\u000bH\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/feedback/message/MessagePollingScheduler;", "Lapptentive/com/android/feedback/message/PollingScheduler;", "executor", "Lapptentive/com/android/concurrent/Executor;", "(Lapptentive/com/android/concurrent/Executor;)V", "pollingInterval", "", "Lapptentive/com/android/core/TimeInterval;", "pollingTask", "Lkotlin/Function0;", "", "Lapptentive/com/android/feedback/message/PollingTask;", "dispatchTask", "isPolling", "", "onFetchFinish", "startPolling", DelayInformation.ELEMENT, "resetInterval", "task", "stopPolling", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessagePollingScheduler implements PollingScheduler {
    private final Executor executor;
    private double pollingInterval;
    private Function0<Unit> pollingTask;

    public MessagePollingScheduler(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.executor = executor;
        this.pollingInterval = 300.0d;
    }

    @Override // apptentive.com.android.feedback.message.PollingScheduler
    public void startPolling(double delay, boolean resetInterval, Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (resetInterval) {
            stopPolling();
        }
        this.pollingTask = task;
        this.pollingInterval = delay;
        dispatchTask();
        Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Start polling messages");
    }

    @Override // apptentive.com.android.feedback.message.PollingScheduler
    public void onFetchFinish() {
        dispatchTask();
    }

    @Override // apptentive.com.android.feedback.message.PollingScheduler
    public void stopPolling() {
        this.pollingTask = null;
        Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Stop polling messages");
    }

    private final void dispatchTask() {
        Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Dispatching next message center task");
        Executor executor = this.executor;
        if (executor instanceof SerialExecutorQueue) {
            ((SerialExecutorQueue) executor).execute(this.pollingInterval, new Function0<Unit>() { // from class: apptentive.com.android.feedback.message.MessagePollingScheduler.dispatchTask.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Function0 function0 = MessagePollingScheduler.this.pollingTask;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
    }

    @Override // apptentive.com.android.feedback.message.PollingScheduler
    public boolean isPolling() {
        return this.pollingTask != null;
    }
}
