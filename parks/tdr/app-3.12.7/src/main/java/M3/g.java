package M3;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: RequestFutureTarget.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g<R> implements d<R>, h<R> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f7554k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f7558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private R f7559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f7560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f7562h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7563i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private GlideException f7564j;

    /* JADX INFO: compiled from: RequestFutureTarget.java */
    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j10) throws InterruptedException {
            obj.wait(j10);
        }
    }

    public g(int i10, int i11) {
        this(i10, i11, true, f7554k);
    }

    private synchronized R m(Long l10) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            if (this.f7557c && !isDone()) {
                Q3.l.a();
            }
            if (this.f7561g) {
                throw new CancellationException();
            }
            if (this.f7563i) {
                throw new ExecutionException(this.f7564j);
            }
            if (this.f7562h) {
                return this.f7559e;
            }
            if (l10 == null) {
                this.f7558d.b(this, 0L);
            } else if (l10.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l10.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f7558d.b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f7563i) {
                throw new ExecutionException(this.f7564j);
            }
            if (this.f7561g) {
                throw new CancellationException();
            }
            if (!this.f7562h) {
                throw new TimeoutException();
            }
            return this.f7559e;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // N3.i
    public synchronized void a(e eVar) {
        this.f7560f = eVar;
    }

    @Override // M3.h
    public synchronized boolean b(R r10, Object obj, N3.i<R> iVar, p291w3.a aVar, boolean z10) {
        this.f7562h = true;
        this.f7559e = r10;
        this.f7558d.a(this);
        return false;
    }

    @Override // N3.i
    public synchronized void c(R r10, O3.d<? super R> dVar) {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f7561g = true;
                this.f7558d.a(this);
                e eVar = null;
                if (z10) {
                    e eVar2 = this.f7560f;
                    this.f7560f = null;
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

    @Override // M3.h
    public synchronized boolean d(GlideException glideException, Object obj, N3.i<R> iVar, boolean z10) {
        this.f7563i = true;
        this.f7564j = glideException;
        this.f7558d.a(this);
        return false;
    }

    @Override // N3.i
    public synchronized e f() {
        return this.f7560f;
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return m(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // N3.i
    public void h(N3.h hVar) {
        hVar.e(this.f7555a, this.f7556b);
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f7561g;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.f7561g || this.f7562h || this.f7563i;
    }

    @Override // N3.i
    public synchronized void j(Drawable drawable) {
    }

    public String toString() {
        e eVar;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                eVar = null;
                if (this.f7561g) {
                    str = "CANCELLED";
                } else if (this.f7563i) {
                    str = "FAILURE";
                } else if (this.f7562h) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    eVar = this.f7560f;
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

    g(int i10, int i11, boolean z10, a aVar) {
        this.f7555a = i10;
        this.f7556b = i11;
        this.f7557c = z10;
        this.f7558d = aVar;
    }

    @Override // java.util.concurrent.Future
    public R get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return m(Long.valueOf(timeUnit.toMillis(j10)));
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

    @Override // N3.i
    public void e(Drawable drawable) {
    }

    @Override // N3.i
    public void g(Drawable drawable) {
    }

    @Override // N3.i
    public void k(N3.h hVar) {
    }
}
