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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class e extends Tb.f.a implements h {
    private static final boolean d;
    private static volatile Object h;
    private static final Object i;
    private final ScheduledExecutorService a;
    private final fc.e b;
    volatile boolean c;
    private static final ConcurrentHashMap<ScheduledThreadPoolExecutor, ScheduledThreadPoolExecutor> f = new ConcurrentHashMap<>();
    private static final AtomicReference<ScheduledExecutorService> g = new AtomicReference<>();
    public static final int e = Integer.getInteger("rx.scheduler.jdk6.purge-frequency-millis", 1000).intValue();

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
        boolean z = Boolean.getBoolean("rx.scheduler.jdk6.purge-force");
        int iA = bc.e.a();
        d = !z && (iA == 0 || iA >= 21);
        i = new Object();
    }

    public e(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (!n(scheduledExecutorServiceNewScheduledThreadPool) && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            j((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.b = fc.d.b().e();
        this.a = scheduledExecutorServiceNewScheduledThreadPool;
    }

    public static void g(ScheduledExecutorService scheduledExecutorService) {
        f.remove(scheduledExecutorService);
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
            Iterator<ScheduledThreadPoolExecutor> it = f.keySet().iterator();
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
            AtomicReference<ScheduledExecutorService> atomicReference = g;
            if (atomicReference.get() != null) {
                break;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new bc.h("RxSchedulerPurge-"));
            if (O.d.a(atomicReference, (Object) null, scheduledExecutorServiceNewScheduledThreadPool)) {
                a aVar = new a();
                int i2 = e;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(aVar, i2, i2, TimeUnit.MILLISECONDS);
                break;
            }
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
        f.putIfAbsent(scheduledThreadPoolExecutor, scheduledThreadPoolExecutor);
    }

    public static boolean n(ScheduledExecutorService scheduledExecutorService) {
        Method methodH;
        if (d) {
            if (scheduledExecutorService instanceof ScheduledThreadPoolExecutor) {
                Object obj = h;
                Object obj2 = i;
                if (obj == obj2) {
                    return false;
                }
                if (obj == null) {
                    methodH = h(scheduledExecutorService);
                    if (methodH != null) {
                        obj2 = methodH;
                    }
                    h = obj2;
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
                } catch (Exception e2) {
                    fc.d.b().a().a(e2);
                }
            }
        }
        return false;
    }

    @Override // Tb.h
    public boolean b() {
        return this.c;
    }

    @Override // Tb.f.a
    public h c(Xb.a aVar) {
        return e(aVar, 0L, null);
    }

    @Override // Tb.h
    public void d() {
        this.c = true;
        this.a.shutdownNow();
        g(this.a);
    }

    @Override // Tb.f.a
    public h e(Xb.a aVar, long j, TimeUnit timeUnit) {
        return this.c ? ic.e.c() : k(aVar, j, timeUnit);
    }

    public f k(Xb.a aVar, long j, TimeUnit timeUnit) {
        f fVar = new f(this.b.k(aVar));
        fVar.a(j <= 0 ? this.a.submit(fVar) : this.a.schedule(fVar, j, timeUnit));
        return fVar;
    }

    public f l(Xb.a aVar, long j, TimeUnit timeUnit, j jVar) {
        f fVar = new f(this.b.k(aVar), jVar);
        jVar.a(fVar);
        fVar.a(j <= 0 ? this.a.submit(fVar) : this.a.schedule(fVar, j, timeUnit));
        return fVar;
    }

    public f m(Xb.a aVar, long j, TimeUnit timeUnit, ic.b bVar) {
        f fVar = new f(this.b.k(aVar), bVar);
        bVar.a(fVar);
        fVar.a(j <= 0 ? this.a.submit(fVar) : this.a.schedule(fVar, j, timeUnit));
        return fVar;
    }
}
