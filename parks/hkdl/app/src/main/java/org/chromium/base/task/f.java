package org.chromium.base.task;

import android.os.AsyncTask;
import androidx.activity.m0;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class f extends ThreadPoolExecutor implements AutoCloseable {
    private static final int a;
    private static final int b;
    private static final int c;
    private static final ThreadFactory d;
    private static final BlockingQueue<Runnable> e;

    class a implements ThreadFactory {
        private final AtomicInteger a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "CrAsyncTask #" + this.a.getAndIncrement());
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        a = iAvailableProcessors;
        b = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        c = (iAvailableProcessors * 2) + 1;
        d = new a();
        e = new ArrayBlockingQueue(128);
    }

    f() {
        this(b, c, 30L, TimeUnit.SECONDS, e, d);
    }

    private String a(Map<String, Integer> map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue().intValue() > 32) {
                sb.append(entry.getKey());
                sb.append(' ');
            }
        }
        return sb.length() == 0 ? "NO CLASSES FOUND" : sb.toString();
    }

    private static String b(Runnable runnable) {
        Class clsA = runnable.getClass();
        if (clsA == c.a.class) {
            clsA = ((c.a) runnable).a();
        } else if (clsA.getEnclosingClass() == AsyncTask.class) {
            clsA = AsyncTask.class;
        }
        return clsA.getName();
    }

    private Map<String, Integer> f() {
        HashMap map = new HashMap();
        for (Runnable runnable : (Runnable[]) getQueue().toArray(new Runnable[0])) {
            String strB = b(runnable);
            map.put(strB, Integer.valueOf((map.containsKey(strB) ? ((Integer) map.get(strB)).intValue() : 0) + 1));
        }
        return map;
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        m0.a(this);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        try {
            super.execute(runnable);
        } catch (RejectedExecutionException e2) {
            throw new RejectedExecutionException("Prominent classes in AsyncTask: " + a(f()), e2);
        }
    }

    f(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory);
        allowCoreThreadTimeOut(true);
    }
}
