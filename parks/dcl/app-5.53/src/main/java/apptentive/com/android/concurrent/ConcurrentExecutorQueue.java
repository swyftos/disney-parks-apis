package apptentive.com.android.concurrent;

import apptentive.com.android.core.TypeAliasesKt;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConcurrentExecutorQueue.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\u00020\t2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lapptentive/com/android/concurrent/ConcurrentExecutorQueue;", "Lapptentive/com/android/concurrent/ExecutorQueue;", "", "name", "", "maxConcurrentTasks", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "Lkotlin/Function0;", "", "task", "dispatchSync", "(Lkotlin/jvm/functions/Function0;)V", "", "Lapptentive/com/android/core/TimeInterval;", "delay", "execute", "(DLkotlin/jvm/functions/Function0;)V", "Ljava/util/concurrent/ScheduledExecutorService;", "executor", "Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextWorkerThreadId", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/lang/ThreadGroup;", "threadGroup", "Ljava/lang/ThreadGroup;", "Companion", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConcurrentExecutorQueue extends ExecutorQueue {
    private static final int numberOfCores = Runtime.getRuntime().availableProcessors();
    private final ScheduledExecutorService executor;
    private final AtomicInteger nextWorkerThreadId;
    private final ThreadGroup threadGroup;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConcurrentExecutorQueue(final String str, Integer num) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
        this.nextWorkerThreadId = new AtomicInteger(0);
        int iIntValue = num != null ? num.intValue() : numberOfCores;
        if (iIntValue < 1) {
            throw new IllegalArgumentException(("Invalid number of max concurrent tasks: " + iIntValue).toString());
        }
        this.threadGroup = new ThreadGroup(str);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(iIntValue, new ThreadFactory() { // from class: apptentive.com.android.concurrent.ConcurrentExecutorQueue$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ConcurrentExecutorQueue._init_$lambda$1(this.f$0, str, runnable);
            }
        });
        scheduledThreadPoolExecutor.setMaximumPoolSize(iIntValue);
        this.executor = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread _init_$lambda$1(ConcurrentExecutorQueue concurrentExecutorQueue, String str, Runnable runnable) {
        Intrinsics.checkNotNullParameter(concurrentExecutorQueue, "this$0");
        Intrinsics.checkNotNullParameter(str, "$name");
        return new Thread(concurrentExecutorQueue.threadGroup, runnable, str + " (thread-" + concurrentExecutorQueue.nextWorkerThreadId.incrementAndGet() + ')');
    }

    @Override // apptentive.com.android.concurrent.ExecutorQueue
    public void execute(double delay, final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (delay > 0.0d) {
            this.executor.schedule(new Runnable() { // from class: apptentive.com.android.concurrent.ConcurrentExecutorQueue$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ConcurrentExecutorQueue.execute$lambda$3(this.f$0, task);
                }
            }, TypeAliasesKt.toMilliseconds(delay), TimeUnit.MILLISECONDS);
        } else {
            this.executor.execute(new Runnable() { // from class: apptentive.com.android.concurrent.ConcurrentExecutorQueue$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ConcurrentExecutorQueue.execute$lambda$4(this.f$0, task);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execute$lambda$3(ConcurrentExecutorQueue concurrentExecutorQueue, Function0 function0) {
        Intrinsics.checkNotNullParameter(concurrentExecutorQueue, "this$0");
        Intrinsics.checkNotNullParameter(function0, "$task");
        concurrentExecutorQueue.dispatchSync(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execute$lambda$4(ConcurrentExecutorQueue concurrentExecutorQueue, Function0 function0) {
        Intrinsics.checkNotNullParameter(concurrentExecutorQueue, "this$0");
        Intrinsics.checkNotNullParameter(function0, "$task");
        concurrentExecutorQueue.dispatchSync(function0);
    }

    private final void dispatchSync(Function0<Unit> task) {
        try {
            task.invoke();
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getCORE(), "Exception while dispatching task", e);
        }
    }
}
