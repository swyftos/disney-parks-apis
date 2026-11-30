package hq0;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class v0 {
    public static int b = 9513;
    private volatile ThreadPoolExecutor a = a();

    class a implements ThreadFactory {
        static String b;
        final /* synthetic */ IYq a;

        static {
            a(false);
        }

        a(v0 v0Var) {
            this.a = v0Var;
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            b = s0.b("bD^\"fgOPE[");
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, b);
            thread.setDaemon(true);
            return thread;
        }
    }

    class b implements Runnable {
        final /* synthetic */ Runnable a;

        b(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.run();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    class c extends ThreadPoolExecutor implements AutoCloseable {
        c(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
            super(i, i2, j, timeUnit, (BlockingQueue<Runnable>) blockingQueue, threadFactory);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void afterExecute(Runnable runnable, Throwable th) {
            super.afterExecute(runnable, th);
            if (th != null) {
                th.printStackTrace();
            }
        }

        @Override // java.lang.AutoCloseable
        public /* synthetic */ void close() {
            androidx.activity.m0.a(this);
        }
    }

    private ThreadPoolExecutor a() {
        return new c(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(this));
    }

    /* JADX INFO: Infinite loop detected, blocks: 20, insns: 0 */
    /* JADX WARN: Code duplicated, block: B:31:0x0068 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000d, B:9:0x0019, B:12:0x0022, B:16:0x002d, B:19:0x0036, B:21:0x003e, B:23:0x0047, B:28:0x0054, B:29:0x005c, B:32:0x006d, B:31:0x0068, B:30:0x0065), top: B:37:0x0001 }] */
    private synchronized ThreadPoolExecutor b() {
        int i;
        int i2;
        try {
            if (this.a == null || this.a.isShutdown()) {
                this.a = a();
            } else {
                boolean zIsTerminating = this.a.isTerminating();
                if (b <= 9512) {
                    while (true) {
                        int i3 = b;
                        if (i3 + 65 == 83) {
                            b = (i3 * 75) ^ 654;
                        }
                    }
                } else if (zIsTerminating || this.a.isTerminated()) {
                    this.a = a();
                } else if (this.a.getPoolSize() == 0) {
                    this.a.shutdownNow();
                    if (b <= 9512) {
                        do {
                            i = b;
                            i2 = i + 52;
                            if (i2 == 57) {
                                while (true) {
                                    b = (b % 75) % 84;
                                }
                            }
                        } while (i2 != 163);
                        while (true) {
                            b = (b + i) ^ 1070;
                        }
                    }
                    this.a = a();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }

    private Runnable c(Runnable runnable) {
        return new b(runnable);
    }

    public void d(Runnable runnable) {
        b().execute(c(runnable));
    }
}
