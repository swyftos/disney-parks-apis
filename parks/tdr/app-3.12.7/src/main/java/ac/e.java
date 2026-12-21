package ac;

import Tb.h;
import bc.j;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: NewThreadWorker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class e extends Tb.f.a implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f14993d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile Object f14997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f14998i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f14999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final fc.e f15000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile boolean f15001c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ConcurrentHashMap<ScheduledThreadPoolExecutor, ScheduledThreadPoolExecutor> f14995f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicReference<ScheduledExecutorService> f14996g = new AtomicReference<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f14994e = Integer.getInteger("rx.scheduler.jdk6.purge-frequency-millis", 1000).intValue();

    /* JADX INFO: compiled from: NewThreadWorker.java */
    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.i();
        }
    }

    static {
        boolean z10 = Boolean.getBoolean("rx.scheduler.jdk6.purge-force");
        int iA = bc.e.a();
        f14993d = !z10 && (iA == 0 || iA >= 21);
        f14998i = new Object();
    }

    public e(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (!n(scheduledExecutorServiceNewScheduledThreadPool) && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            j((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.f15000b = fc.d.b().e();
        this.f14999a = scheduledExecutorServiceNewScheduledThreadPool;
    }

    public static void g(ScheduledExecutorService scheduledExecutorService) {
        f14995f.remove(scheduledExecutorService);
    }

    static Method h(ScheduledExecutorService scheduledExecutorService) {
        for (Method method : scheduledExecutorService.getClass().getMethods()) {
            if (method.getName().equals("setRemoveOnCancelPolicy")) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0] == Boolean.TYPE) {
                    return method;
                }
            }
        }
        return null;
    }

    static void i() {
        try {
            Iterator<ScheduledThreadPoolExecutor> it = f14995f.keySet().iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor next = it.next();
                if (next.isShutdown()) {
                    it.remove();
                } else {
                    next.purge();
                }
            }
        } catch (Throwable th) {
            Wb.a.d(th);
            fc.d.b().a().a(th);
        }
    }

    public static void j(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        while (true) {
            AtomicReference<ScheduledExecutorService> atomicReference = f14996g;
            if (atomicReference.get() != null) {
                break;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new bc.h("RxSchedulerPurge-"));
            if (O.d.a(atomicReference, null, scheduledExecutorServiceNewScheduledThreadPool)) {
                a aVar = new a();
                int i10 = f14994e;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(aVar, i10, i10, TimeUnit.MILLISECONDS);
                break;
            }
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
        f14995f.putIfAbsent(scheduledThreadPoolExecutor, scheduledThreadPoolExecutor);
    }

    public static boolean n(ScheduledExecutorService scheduledExecutorService) {
        Method methodH;
        if (f14993d) {
            if (scheduledExecutorService instanceof ScheduledThreadPoolExecutor) {
                Object obj = f14997h;
                Object obj2 = f14998i;
                if (obj == obj2) {
                    return false;
                }
                if (obj == null) {
                    methodH = h(scheduledExecutorService);
                    if (methodH != null) {
                        obj2 = methodH;
                    }
                    f14997h = obj2;
                } else {
                    methodH = (Method) obj;
                }
            } else {
                methodH = h(scheduledExecutorService);
            }
            if (methodH != null) {
                try {
                    methodH.invoke(scheduledExecutorService, Boolean.TRUE);
                    return true;
                } catch (Exception e10) {
                    fc.d.b().a().a(e10);
                }
            }
        }
        return false;
    }

    @Override // Tb.h
    public boolean b() {
        return this.f15001c;
    }

    @Override // Tb.f.a
    public h c(Xb.a aVar) {
        return e(aVar, 0L, null);
    }

    @Override // Tb.h
    public void d() {
        this.f15001c = true;
        this.f14999a.shutdownNow();
        g(this.f14999a);
    }

    @Override // Tb.f.a
    public h e(Xb.a aVar, long j10, TimeUnit timeUnit) {
        return this.f15001c ? ic.e.c() : k(aVar, j10, timeUnit);
    }

    public f k(Xb.a aVar, long j10, TimeUnit timeUnit) {
        f fVar = new f(this.f15000b.k(aVar));
        fVar.a(j10 <= 0 ? this.f14999a.submit(fVar) : this.f14999a.schedule(fVar, j10, timeUnit));
        return fVar;
    }

    public f l(Xb.a aVar, long j10, TimeUnit timeUnit, j jVar) {
        f fVar = new f(this.f15000b.k(aVar), jVar);
        jVar.a(fVar);
        fVar.a(j10 <= 0 ? this.f14999a.submit(fVar) : this.f14999a.schedule(fVar, j10, timeUnit));
        return fVar;
    }

    public f m(Xb.a aVar, long j10, TimeUnit timeUnit, ic.b bVar) {
        f fVar = new f(this.f15000b.k(aVar), bVar);
        bVar.a(fVar);
        fVar.a(j10 <= 0 ? this.f14999a.submit(fVar) : this.f14999a.schedule(fVar, j10, timeUnit));
        return fVar;
    }
}
