package V4;

import A4.g;
import A4.n;
import A4.p;
import N4.h;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.internal.stats.zzi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-stats@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f11927r = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile ScheduledExecutorService f11928s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f11929t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile e f11930u = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f11931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f11932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Future<?> f11934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f11935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<f> f11936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    N4.b f11939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private A4.d f11940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WorkSource f11941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f11942l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f11943m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Context f11944n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map<String, d> f11945o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AtomicInteger f11946p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ScheduledExecutorService f11947q;

    public a(Context context, int i10, String str) {
        String packageName = context.getPackageName();
        this.f11931a = new Object();
        this.f11933c = 0;
        this.f11936f = new HashSet();
        this.f11937g = true;
        this.f11940j = g.d();
        this.f11945o = new HashMap();
        this.f11946p = new AtomicInteger(0);
        C2608m.m(context, "WakeLock: context must not be null");
        C2608m.g(str, "WakeLock: wakeLockName must not be empty");
        this.f11944n = context.getApplicationContext();
        this.f11943m = str;
        this.f11939i = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f11942l = str;
        } else {
            String strValueOf = String.valueOf(str);
            this.f11942l = strValueOf.length() != 0 ? "*gcore*:".concat(strValueOf) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new zzi(sb2.toString());
        }
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(i10, str);
        this.f11932b = wakeLockNewWakeLock;
        if (p.c(context)) {
            WorkSource workSourceB = p.b(context, n.a(packageName) ? context.getPackageName() : packageName);
            this.f11941k = workSourceB;
            if (workSourceB != null) {
                i(wakeLockNewWakeLock, workSourceB);
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f11928s;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f11929t) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f11928s;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        h.a();
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f11928s = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f11947q = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    public static /* synthetic */ void e(a aVar) {
        synchronized (aVar.f11931a) {
            try {
                if (aVar.b()) {
                    Log.e("WakeLock", String.valueOf(aVar.f11942l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                    aVar.g();
                    if (aVar.b()) {
                        aVar.f11933c = 1;
                        aVar.h(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final String f(String str) {
        if (this.f11937g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    private final void g() {
        if (this.f11936f.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f11936f);
        this.f11936f.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        throw null;
    }

    private final void h(int i10) {
        synchronized (this.f11931a) {
            try {
                if (b()) {
                    if (this.f11937g) {
                        int i11 = this.f11933c - 1;
                        this.f11933c = i11;
                        if (i11 > 0) {
                            return;
                        }
                    } else {
                        this.f11933c = 0;
                    }
                    g();
                    Iterator<d> it = this.f11945o.values().iterator();
                    while (it.hasNext()) {
                        it.next().f11949a = 0;
                    }
                    this.f11945o.clear();
                    Future<?> future = this.f11934d;
                    if (future != null) {
                        future.cancel(false);
                        this.f11934d = null;
                        this.f11935e = 0L;
                    }
                    this.f11938h = 0;
                    if (this.f11932b.isHeld()) {
                        try {
                            try {
                                this.f11932b.release();
                                if (this.f11939i != null) {
                                    this.f11939i = null;
                                }
                            } catch (RuntimeException e10) {
                                if (!e10.getClass().equals(RuntimeException.class)) {
                                    throw e10;
                                }
                                Log.e("WakeLock", String.valueOf(this.f11942l).concat(" failed to release!"), e10);
                                if (this.f11939i != null) {
                                    this.f11939i = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f11939i != null) {
                                this.f11939i = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f11942l).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void i(PowerManager.WakeLock wakeLock, WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e10) {
            Log.wtf("WakeLock", e10.toString());
        }
    }

    public void a(long j10) {
        this.f11946p.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f11927r), 1L);
        if (j10 > 0) {
            jMax = Math.min(j10, jMax);
        }
        synchronized (this.f11931a) {
            try {
                if (!b()) {
                    this.f11939i = N4.b.a(false, null);
                    this.f11932b.acquire();
                    this.f11940j.c();
                }
                this.f11933c++;
                this.f11938h++;
                f(null);
                d dVar = this.f11945o.get(null);
                if (dVar == null) {
                    dVar = new d(null);
                    this.f11945o.put(null, dVar);
                }
                dVar.f11949a++;
                long jC = this.f11940j.c();
                long j11 = Long.MAX_VALUE - jC > jMax ? jC + jMax : Long.MAX_VALUE;
                if (j11 > this.f11935e) {
                    this.f11935e = j11;
                    Future<?> future = this.f11934d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f11934d = this.f11947q.schedule(new Runnable() { // from class: V4.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.e(this.f11948a);
                        }
                    }, jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b() {
        boolean z10;
        synchronized (this.f11931a) {
            z10 = this.f11933c > 0;
        }
        return z10;
    }

    public void c() {
        if (this.f11946p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f11942l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f11931a) {
            try {
                f(null);
                if (this.f11945o.containsKey(null)) {
                    d dVar = this.f11945o.get(null);
                    if (dVar != null) {
                        int i10 = dVar.f11949a - 1;
                        dVar.f11949a = i10;
                        if (i10 == 0) {
                            this.f11945o.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f11942l).concat(" counter does not exist"));
                }
                h(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(boolean z10) {
        synchronized (this.f11931a) {
            this.f11937g = z10;
        }
    }
}
