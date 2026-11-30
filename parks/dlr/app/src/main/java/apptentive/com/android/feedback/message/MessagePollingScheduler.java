package apptentive.com.android.feedback.message;

import ab.e;
import ab.j;
import fb.d;
import fb.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u0011\u001a\u00020\u00062\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\f2\u0010\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\u00060\u000ej\u0002`\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R$\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000ej\u0004\u0018\u0001`\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00060\tj\u0002`\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lapptentive/com/android/feedback/message/MessagePollingScheduler;", "Lapptentive/com/android/feedback/message/PollingScheduler;", "Lab/e;", "executor", "<init>", "(Lab/e;)V", "", "dispatchTask", "()V", "", "Lapptentive/com/android/core/TimeInterval;", "delay", "", "resetInterval", "Lkotlin/Function0;", "Lapptentive/com/android/feedback/message/PollingTask;", "task", "startPolling", "(DZLkotlin/jvm/functions/Function0;)V", "onFetchFinish", "stopPolling", "isPolling", "()Z", "Lab/e;", "pollingTask", "Lkotlin/jvm/functions/Function0;", "pollingInterval", "D", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessagePollingScheduler implements PollingScheduler {

    @NotNull
    private final e executor;
    private double pollingInterval;

    @Nullable
    private Function0<Unit> pollingTask;

    public MessagePollingScheduler(@NotNull e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "executor");
        this.executor = eVar;
        this.pollingInterval = 300.0d;
    }

    private final void dispatchTask() {
        d.b(g.a.p(), "Dispatching next message center task");
        j jVar = this.executor;
        if (jVar instanceof j) {
            jVar.c(this.pollingInterval, new Function0<Unit>() { // from class: apptentive.com.android.feedback.message.MessagePollingScheduler.dispatchTask.1
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m105invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m105invoke() {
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

    @Override // apptentive.com.android.feedback.message.PollingScheduler
    public void onFetchFinish() {
        dispatchTask();
    }

    @Override // apptentive.com.android.feedback.message.PollingScheduler
    public void startPolling(double delay, boolean resetInterval, @NotNull Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (resetInterval) {
            stopPolling();
        }
        this.pollingTask = task;
        this.pollingInterval = delay;
        dispatchTask();
        d.b(g.a.p(), "Start polling messages");
    }

    @Override // apptentive.com.android.feedback.message.PollingScheduler
    public void stopPolling() {
        this.pollingTask = null;
        d.b(g.a.p(), "Stop polling messages");
    }
}
