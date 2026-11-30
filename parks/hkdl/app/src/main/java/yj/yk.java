package yj;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class yk {
    public final ThreadPoolExecutor a;
    public final aj.c b;

    public static final class a {
        public static final Thread a(String str, Runnable runnable) {
            Intrinsics.checkNotNullParameter(str, "$threadName");
            Intrinsics.checkNotNullParameter(runnable, "task");
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName(str);
            return thread;
        }

        public final ThreadPoolExecutor b(int i, TimeUnit timeUnit, ArrayBlockingQueue arrayBlockingQueue, ThreadPoolExecutor.AbortPolicy abortPolicy, final String str) {
            Intrinsics.checkNotNullParameter(timeUnit, "unit");
            Intrinsics.checkNotNullParameter(arrayBlockingQueue, "workQueue");
            Intrinsics.checkNotNullParameter(abortPolicy, "rejectedExecutionHandler");
            Intrinsics.checkNotNullParameter(str, "threadName");
            return new ThreadPoolExecutor(i, 1, 30L, timeUnit, arrayBlockingQueue, new ThreadFactory() { // from class: yj.xk
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return yk.a.a(str, runnable);
                }
            }, abortPolicy);
        }
    }

    public yk(int i) {
        int i2;
        int i3;
        a aVar = new a();
        Intrinsics.checkNotNullParameter(aVar, "threadPoolExecutorProvider");
        this.b = new aj.c("ThreadPool");
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(60, true);
        if (i != 0) {
            i2 = 1;
            i3 = 1;
        } else {
            i2 = 0;
            i3 = 1;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor.AbortPolicy abortPolicy = (i == 0 || i != i3) ? new ThreadPoolExecutor.AbortPolicy() : new ThreadPoolExecutor.AbortPolicy();
        this.a = aVar.b(i2, timeUnit, arrayBlockingQueue, abortPolicy, i != 0 ? i != i3 ? "cs" : "cs-cpu" : "cs-io");
    }
}
