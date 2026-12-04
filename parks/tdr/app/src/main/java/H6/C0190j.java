package H6;

import L4.AbstractExecutorServiceC0211u;
import com.google.android.gms.common.internal.C0819m;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: H6.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0190j extends AbstractExecutorServiceC0211u {
    private static final ThreadLocal b = new ThreadLocal();
    private final ThreadPoolExecutor a;

    public C0190j() {
        final ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: H6.w
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(final Runnable runnable) {
                return threadFactoryDefaultThreadFactory.newThread(new Runnable() { // from class: H6.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0190j.k(runnable);
                    }
                });
            }
        });
        this.a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void E(Deque deque, Runnable runnable) {
        C0819m.l(deque);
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
        b.set(new ArrayDeque());
        runnable.run();
    }

    @Override // L4.c0
    protected final /* synthetic */ Object a() {
        return this.a;
    }

    @Override // L4.AbstractExecutorServiceC0211u
    protected final ExecutorService c() {
        return this.a;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        Deque deque = (Deque) b.get();
        if (deque == null || deque.size() > 1) {
            this.a.execute(new Runnable() { // from class: H6.v
                @Override // java.lang.Runnable
                public final void run() {
                    C0190j.E((Deque) C0190j.b.get(), runnable);
                }
            });
        } else {
            E(deque, runnable);
        }
    }
}
