package ab;

import apptentive.com.android.core.w;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\u00020\t2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lab/d;", "Lab/f;", "", "name", "", "maxConcurrentTasks", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "Lkotlin/Function0;", "", "task", "h", "(Lkotlin/jvm/functions/Function0;)V", "", "Lapptentive/com/android/core/TimeInterval;", "delay", "c", "(DLkotlin/jvm/functions/Function0;)V", "Ljava/util/concurrent/ScheduledExecutorService;", "d", "Ljava/util/concurrent/ScheduledExecutorService;", "executor", "Ljava/util/concurrent/atomic/AtomicInteger;", "e", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextWorkerThreadId", "Ljava/lang/ThreadGroup;", "f", "Ljava/lang/ThreadGroup;", "threadGroup", "g", "a", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class d extends f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f637h = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ScheduledExecutorService executor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final AtomicInteger nextWorkerThreadId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ThreadGroup threadGroup;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull final String str, @Nullable Integer num) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
        this.nextWorkerThreadId = new AtomicInteger(0);
        int iIntValue = num != null ? num.intValue() : f637h;
        if (iIntValue < 1) {
            throw new IllegalArgumentException(("Invalid number of max concurrent tasks: " + iIntValue).toString());
        }
        this.threadGroup = new ThreadGroup(str);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(iIntValue, new ThreadFactory() { // from class: ab.c
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return d.g(this.f634a, str, runnable);
            }
        });
        scheduledThreadPoolExecutor.setMaximumPoolSize(iIntValue);
        this.executor = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread g(d dVar, String str, Runnable runnable) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "$name");
        return new Thread(dVar.threadGroup, runnable, str + " (thread-" + dVar.nextWorkerThreadId.incrementAndGet() + ')');
    }

    private final void h(Function0<Unit> task) {
        try {
            task.invoke();
        } catch (Exception e6) {
            fb.d.e(fb.g.a.d(), "Exception while dispatching task", e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(d dVar, Function0 function0) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNullParameter(function0, "$task");
        dVar.h(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(d dVar, Function0 function0) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNullParameter(function0, "$task");
        dVar.h(function0);
    }

    @Override // ab.f
    public void c(double delay, @NotNull final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (delay <= 0.0d) {
            this.executor.execute(new Runnable() { // from class: ab.b
                @Override // java.lang.Runnable
                public final void run() {
                    d.j(this.f632a, task);
                }
            });
        } else {
            this.executor.schedule(new Runnable() { // from class: ab.a
                @Override // java.lang.Runnable
                public final void run() {
                    d.i(this.f630a, task);
                }
            }, w.f(delay), TimeUnit.MILLISECONDS);
        }
    }
}
