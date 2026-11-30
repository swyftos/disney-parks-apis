package zb0;

import android.annotation.SuppressLint;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public class b {
    private static final zb0.a a;
    private static volatile zb0.a b;

    /* JADX INFO: renamed from: zb0.b$b, reason: collision with other inner class name */
    private static class C0017b implements zb0.a {
        private C0017b() {
        }

        @Override // zb0.a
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
        C0017b c0017b = new C0017b();
        a = c0017b;
        b = c0017b;
    }

    public static zb0.a a() {
        return b;
    }
}
