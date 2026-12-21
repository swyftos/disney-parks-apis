package D6;

import K4.AbstractExecutorServiceC0961u;
import com.google.android.gms.common.internal.C2608m;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: D6.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C0770j extends AbstractExecutorServiceC0961u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f1551b = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadPoolExecutor f1552a;

    public C0770j() {
        final ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: D6.w
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(final Runnable runnable) {
                return threadFactoryDefaultThreadFactory.newThread(new Runnable() { // from class: D6.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0770j.k(runnable);
                    }
                });
            }
        });
        this.f1552a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void D(Deque deque, Runnable runnable) {
        C2608m.l(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = (Runnable) deque.peekFirst();
            } while (runnable != null);
        }
    }

    static /* synthetic */ void k(Runnable runnable) {
        f1551b.set(new ArrayDeque());
        runnable.run();
    }

    @Override // K4.c0
    protected final /* synthetic */ Object a() {
        return this.f1552a;
    }

    @Override // K4.AbstractExecutorServiceC0961u
    protected final ExecutorService c() {
        return this.f1552a;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        Deque deque = (Deque) f1551b.get();
        if (deque == null || deque.size() > 1) {
            this.f1552a.execute(new Runnable() { // from class: D6.v
                @Override // java.lang.Runnable
                public final void run() {
                    C0770j.D((Deque) C0770j.f1551b.get(), runnable);
                }
            });
        } else {
            D(deque, runnable);
        }
    }
}
