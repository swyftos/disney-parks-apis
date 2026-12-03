package p032l6;

import android.annotation.SuppressLint;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PoolableExecutors.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class b {
    private static final p032l6.a a;
    private static volatile p032l6.a b;

    /* JADX INFO: renamed from: l6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PoolableExecutors.java */
    private static class C0091b implements p032l6.a {
        private C0091b() {
        }

        @Override // p032l6.a
        public ExecutorService a(ThreadFactory threadFactory, c cVar) {
            return b(1, threadFactory, cVar);
        }

        @SuppressLint({"ThreadPoolCreation"})
        public ExecutorService b(int i, ThreadFactory threadFactory, c cVar) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(threadPoolExecutor);
        }
    }

    static {
        C0091b c0091b = new C0091b();
        a = c0091b;
        b = c0091b;
    }

    public static p032l6.a a() {
        return b;
    }
}
