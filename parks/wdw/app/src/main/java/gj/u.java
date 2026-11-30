package gj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u000bB\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0019\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lgj/u;", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/util/concurrent/BlockingQueue;", "Ljava/lang/Runnable;", "workQueue", "<init>", "(Ljava/util/concurrent/BlockingQueue;)V", "T", "Ljava/util/concurrent/Callable;", "task", "Ljava/util/concurrent/Future;", "a", "(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;", "Ljava/util/concurrent/BlockingQueue;", "getWorkQueue", "()Ljava/util/concurrent/BlockingQueue;", "Ljava/util/concurrent/ThreadPoolExecutor;", "b", "Ljava/util/concurrent/ThreadPoolExecutor;", "getExecutor", "()Ljava/util/concurrent/ThreadPoolExecutor;", "setExecutor", "(Ljava/util/concurrent/ThreadPoolExecutor;)V", "getExecutor$annotations", "()V", "executor", "c", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class u {
    private static final int d = Runtime.getRuntime().availableProcessors();

    @NotNull
    private static final TimeUnit e = TimeUnit.SECONDS;

    @NotNull
    private static final cj.c f = new cj.c("ThreadExecutor");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final BlockingQueue<Runnable> workQueue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private ThreadPoolExecutor executor;

    /* JADX WARN: Illegal instructions before constructor call */
    public u() {
        BlockingQueue blockingQueue = null;
        this(blockingQueue, 1, blockingQueue);
    }

    @NotNull
    public final <T> Future<T> a(Callable<T> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Future<T> futureSubmit = this.executor.submit(task);
        Intrinsics.checkNotNullExpressionValue(futureSubmit, "executor.submit(task)");
        return futureSubmit;
    }

    public u(BlockingQueue<Runnable> blockingQueue) {
        Intrinsics.checkNotNullParameter(blockingQueue, "workQueue");
        this.workQueue = blockingQueue;
        cj.c cVar = f;
        StringBuilder sb = new StringBuilder("Building a ThreadPoolExecutor maxSize ");
        int i = d;
        sb.append(i);
        cVar.f(sb.toString());
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, i, 30L, e, blockingQueue);
        this.executor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(false);
    }

    public /* synthetic */ u(BlockingQueue blockingQueue, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayBlockingQueue(10) : blockingQueue);
    }
}
