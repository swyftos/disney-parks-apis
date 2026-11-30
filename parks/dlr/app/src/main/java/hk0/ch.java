package hk0;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ch extends ScheduledThreadPoolExecutor implements n6, AutoCloseable {
    public final AtomicLong a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch(int i, hd threadFactory, String name) {
        super(i, threadFactory);
        Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = new AtomicLong(0L);
    }

    public static final void a(Runnable command, ch this$0) {
        Intrinsics.checkNotNullParameter(command, "$command");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            command.run();
            this$0.a.decrementAndGet();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                this$0.a.decrementAndGet();
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable r, Throwable th) {
        Intrinsics.checkNotNullParameter(r, "r");
        super.afterExecute(r, th);
        re reVar = xf.b;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread t, Runnable r) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(r, "r");
        super.beforeExecute(t, r);
    }

    @Override // hk0.n6, java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.activity.m0.a(this);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(final Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.execute(new Runnable() { // from class: hk0.bh
            @Override // java.lang.Runnable
            public final void run() {
                ch.a(command, this);
            }
        });
        this.a.getAndIncrement();
    }
}
