package z5;

import java.lang.Exception;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class g0<R, E extends Exception> implements RunnableFuture<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f24777a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f24778b = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f24779c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Exception f24780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private R f24781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Thread f24782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24783g;

    protected g0() {
    }

    private R e() throws ExecutionException {
        if (this.f24783g) {
            throw new CancellationException();
        }
        if (this.f24780d == null) {
            return this.f24781e;
        }
        throw new ExecutionException(this.f24780d);
    }

    public final void a() {
        this.f24778b.c();
    }

    public final void b() {
        this.f24777a.c();
    }

    protected void c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z6) {
        synchronized (this.f24779c) {
            try {
                if (!this.f24783g && !this.f24778b.f()) {
                    this.f24783g = true;
                    c();
                    Thread thread = this.f24782f;
                    if (thread == null) {
                        this.f24777a.g();
                        this.f24778b.g();
                    } else if (z6) {
                        thread.interrupt();
                    }
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract R d() throws Exception;

    @Override // java.util.concurrent.Future
    public final R get() throws ExecutionException, InterruptedException {
        this.f24778b.a();
        return e();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f24783g;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f24778b.f();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.f24779c) {
            try {
                if (this.f24783g) {
                    return;
                }
                this.f24782f = Thread.currentThread();
                this.f24777a.g();
                try {
                    try {
                        this.f24781e = d();
                        synchronized (this.f24779c) {
                            this.f24778b.g();
                            this.f24782f = null;
                            Thread.interrupted();
                        }
                    } catch (Throwable th) {
                        synchronized (this.f24779c) {
                            this.f24778b.g();
                            this.f24782f = null;
                            Thread.interrupted();
                            throw th;
                        }
                    }
                } catch (Exception e7) {
                    this.f24780d = e7;
                    synchronized (this.f24779c) {
                        this.f24778b.g();
                        this.f24782f = null;
                        Thread.interrupted();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final R get(long j6, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f24778b.b(TimeUnit.MILLISECONDS.convert(j6, timeUnit))) {
            return e();
        }
        throw new TimeoutException();
    }
}
