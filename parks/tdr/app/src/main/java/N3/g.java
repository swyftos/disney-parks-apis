package N3;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: RequestFutureTarget.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g<R> implements d<R>, h<R> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f3207k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f3211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private R f3212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f3213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private GlideException f3217j;

    /* JADX INFO: compiled from: RequestFutureTarget.java */
    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j5) throws InterruptedException {
            obj.wait(j5);
        }
    }

    public g(int i5, int i6) {
        this(i5, i6, true, f3207k);
    }

    private synchronized R m(Long l5) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            if (this.f3210c && !isDone()) {
                R3.l.a();
            }
            if (this.f3214g) {
                throw new CancellationException();
            }
            if (this.f3216i) {
                throw new ExecutionException(this.f3217j);
            }
            if (this.f3215h) {
                return this.f3212e;
            }
            if (l5 == null) {
                this.f3211d.b(this, 0L);
            } else if (l5.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l5.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f3211d.b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f3216i) {
                throw new ExecutionException(this.f3217j);
            }
            if (this.f3214g) {
                throw new CancellationException();
            }
            if (!this.f3215h) {
                throw new TimeoutException();
            }
            return this.f3212e;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // O3.i
    public void c(O3.h hVar) {
        hVar.d(this.f3208a, this.f3209b);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z4) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f3214g = true;
                this.f3211d.a(this);
                e eVar = null;
                if (z4) {
                    e eVar2 = this.f3213f;
                    this.f3213f = null;
                    eVar = eVar2;
                }
                if (eVar != null) {
                    eVar.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O3.i
    public synchronized void d(R r5, P3.d<? super R> dVar) {
    }

    @Override // O3.i
    public synchronized void e(e eVar) {
        this.f3213f = eVar;
    }

    @Override // N3.h
    public synchronized boolean f(R r5, Object obj, O3.i<R> iVar, p116x3.a aVar, boolean z4) {
        this.f3215h = true;
        this.f3212e = r5;
        this.f3211d.a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return m(null);
        } catch (TimeoutException e5) {
            throw new AssertionError(e5);
        }
    }

    @Override // O3.i
    public synchronized e h() {
        return this.f3213f;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f3214g;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.f3214g || this.f3215h || this.f3216i;
    }

    @Override // O3.i
    public synchronized void j(Drawable drawable) {
    }

    @Override // N3.h
    public synchronized boolean k(GlideException glideException, Object obj, O3.i<R> iVar, boolean z4) {
        this.f3216i = true;
        this.f3217j = glideException;
        this.f3211d.a(this);
        return false;
    }

    public String toString() {
        e eVar;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                eVar = null;
                if (this.f3214g) {
                    str = "CANCELLED";
                } else if (this.f3216i) {
                    str = "FAILURE";
                } else if (this.f3215h) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    eVar = this.f3213f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (eVar == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + eVar + "]]";
    }

    g(int i5, int i6, boolean z4, a aVar) {
        this.f3208a = i5;
        this.f3209b = i6;
        this.f3210c = z4;
        this.f3211d = aVar;
    }

    @Override // java.util.concurrent.Future
    public R get(long j5, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return m(Long.valueOf(timeUnit.toMillis(j5)));
    }

    @Override // com.bumptech.glide.manager.k
    public void o() {
    }

    @Override // com.bumptech.glide.manager.k
    public void r() {
    }

    @Override // com.bumptech.glide.manager.k
    public void w() {
    }

    @Override // O3.i
    public void a(O3.h hVar) {
    }

    @Override // O3.i
    public void g(Drawable drawable) {
    }

    @Override // O3.i
    public void i(Drawable drawable) {
    }
}
