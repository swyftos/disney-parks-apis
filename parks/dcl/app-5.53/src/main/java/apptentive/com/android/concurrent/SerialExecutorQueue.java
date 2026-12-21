package apptentive.com.android.concurrent;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import apptentive.com.android.core.TypeAliasesKt;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SerialExecutorQueue.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\bJ\u001d\u0010\f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\u00020\n2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lapptentive/com/android/concurrent/SerialExecutorQueue;", "Lapptentive/com/android/concurrent/ExecutorQueue;", "", "name", "<init>", "(Ljava/lang/String;)V", "Landroid/os/Looper;", "looper", "(Landroid/os/Looper;Ljava/lang/String;)V", "Lkotlin/Function0;", "", "task", "dispatchSync", "(Lkotlin/jvm/functions/Function0;)V", "", "Lapptentive/com/android/core/TimeInterval;", "delay", "execute", "(DLkotlin/jvm/functions/Function0;)V", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/HandlerThread;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SerialExecutorQueue extends ExecutorQueue {
    private final Handler handler;
    private final HandlerThread handlerThread;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SerialExecutorQueue(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper());
        this.handlerThread = handlerThread;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SerialExecutorQueue(Looper looper, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(str, "name");
        this.handler = new Handler(looper);
        this.handlerThread = null;
    }

    @Override // apptentive.com.android.concurrent.ExecutorQueue
    public void execute(double delay, final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (delay > 0.0d) {
            this.handler.postDelayed(new Runnable() { // from class: apptentive.com.android.concurrent.SerialExecutorQueue$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SerialExecutorQueue.execute$lambda$0(this.f$0, task);
                }
            }, TypeAliasesKt.toMilliseconds(delay));
        } else {
            this.handler.post(new Runnable() { // from class: apptentive.com.android.concurrent.SerialExecutorQueue$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    SerialExecutorQueue.execute$lambda$1(this.f$0, task);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execute$lambda$0(SerialExecutorQueue serialExecutorQueue, Function0 function0) {
        Intrinsics.checkNotNullParameter(serialExecutorQueue, "this$0");
        Intrinsics.checkNotNullParameter(function0, "$task");
        serialExecutorQueue.dispatchSync(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execute$lambda$1(SerialExecutorQueue serialExecutorQueue, Function0 function0) {
        Intrinsics.checkNotNullParameter(serialExecutorQueue, "this$0");
        Intrinsics.checkNotNullParameter(function0, "$task");
        serialExecutorQueue.dispatchSync(function0);
    }

    private final void dispatchSync(Function0<Unit> task) {
        try {
            task.invoke();
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getCORE(), "Exception while dispatching task", e);
        }
    }
}
