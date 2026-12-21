package ac;

import bc.h;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: GenericScheduledExecutorService.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class c implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h f14986b = new h("RxScheduledExecutorPool-");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ScheduledExecutorService[] f14987c = new ScheduledExecutorService[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ScheduledExecutorService f14988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f14989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f14990f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<ScheduledExecutorService[]> f14991a = new AtomicReference<>(f14987c);

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f14988d = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f14989e = new c();
    }

    private c() {
        b();
    }

    public static ScheduledExecutorService a() {
        ScheduledExecutorService[] scheduledExecutorServiceArr = f14989e.f14991a.get();
        if (scheduledExecutorServiceArr == f14987c) {
            return f14988d;
        }
        int i10 = f14990f + 1;
        if (i10 >= scheduledExecutorServiceArr.length) {
            i10 = 0;
        }
        f14990f = i10;
        return scheduledExecutorServiceArr[i10];
    }

    public void b() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors > 4) {
            iAvailableProcessors /= 2;
        }
        if (iAvailableProcessors > 8) {
            iAvailableProcessors = 8;
        }
        ScheduledExecutorService[] scheduledExecutorServiceArr = new ScheduledExecutorService[iAvailableProcessors];
        int i10 = 0;
        for (int i11 = 0; i11 < iAvailableProcessors; i11++) {
            scheduledExecutorServiceArr[i11] = Executors.newScheduledThreadPool(1, f14986b);
        }
        if (!O.d.a(this.f14991a, f14987c, scheduledExecutorServiceArr)) {
            while (i10 < iAvailableProcessors) {
                scheduledExecutorServiceArr[i10].shutdownNow();
                i10++;
            }
        } else {
            while (i10 < iAvailableProcessors) {
                ScheduledExecutorService scheduledExecutorService = scheduledExecutorServiceArr[i10];
                if (!e.n(scheduledExecutorService) && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
                    e.j((ScheduledThreadPoolExecutor) scheduledExecutorService);
                }
                i10++;
            }
        }
    }

    @Override // ac.g
    public void shutdown() {
        ScheduledExecutorService[] scheduledExecutorServiceArr;
        ScheduledExecutorService[] scheduledExecutorServiceArr2;
        do {
            scheduledExecutorServiceArr = this.f14991a.get();
            scheduledExecutorServiceArr2 = f14987c;
            if (scheduledExecutorServiceArr == scheduledExecutorServiceArr2) {
                return;
            }
        } while (!O.d.a(this.f14991a, scheduledExecutorServiceArr, scheduledExecutorServiceArr2));
        for (ScheduledExecutorService scheduledExecutorService : scheduledExecutorServiceArr) {
            e.g(scheduledExecutorService);
            scheduledExecutorService.shutdownNow();
        }
    }
}
