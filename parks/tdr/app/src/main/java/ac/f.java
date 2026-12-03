package ac;

import Tb.h;
import bc.j;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rx.exceptions.OnErrorNotImplementedException;

/* JADX INFO: compiled from: ScheduledAction.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class f extends AtomicReference<Thread> implements Runnable, h {
    final j a;
    final Xb.a b;

    /* JADX INFO: compiled from: ScheduledAction.java */
    private final class a implements h {
        private final Future<?> a;

        a(Future<?> future) {
            this.a = future;
        }

        @Override // Tb.h
        public boolean b() {
            return this.a.isCancelled();
        }

        @Override // Tb.h
        public void d() {
            if (f.this.get() != Thread.currentThread()) {
                this.a.cancel(true);
            } else {
                this.a.cancel(false);
            }
        }
    }

    /* JADX INFO: compiled from: ScheduledAction.java */
    private static final class b extends AtomicBoolean implements h {
        final f a;
        final j b;

        public b(f fVar, j jVar) {
            this.a = fVar;
            this.b = jVar;
        }

        @Override // Tb.h
        public boolean b() {
            return this.a.b();
        }

        @Override // Tb.h
        public void d() {
            if (compareAndSet(false, true)) {
                this.b.c(this.a);
            }
        }
    }

    /* JADX INFO: compiled from: ScheduledAction.java */
    private static final class c extends AtomicBoolean implements h {
        final f a;
        final ic.b b;

        public c(f fVar, ic.b bVar) {
            this.a = fVar;
            this.b = bVar;
        }

        @Override // Tb.h
        public boolean b() {
            return this.a.b();
        }

        @Override // Tb.h
        public void d() {
            if (compareAndSet(false, true)) {
                this.b.e(this.a);
            }
        }
    }

    public f(Xb.a aVar) {
        this.b = aVar;
        this.a = new j();
    }

    public void a(Future<?> future) {
        this.a.a(new a(future));
    }

    @Override // Tb.h
    public boolean b() {
        return this.a.b();
    }

    public void c(ic.b bVar) {
        this.a.a(new c(this, bVar));
    }

    @Override // Tb.h
    public void d() {
        if (this.a.b()) {
            return;
        }
        this.a.d();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            lazySet(Thread.currentThread());
            this.b.call();
            d();
        } catch (Throwable th) {
            try {
                IllegalStateException illegalStateException = th instanceof OnErrorNotImplementedException ? new IllegalStateException("Exception thrown on Scheduler.Worker thread. Add `onError` handling.", th) : new IllegalStateException("Fatal Exception thrown on Scheduler.Worker thread.", th);
                fc.d.b().a().a(illegalStateException);
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, illegalStateException);
            } finally {
                d();
            }
        }
    }

    public f(Xb.a aVar, ic.b bVar) {
        this.b = aVar;
        this.a = new j(new c(this, bVar));
    }

    public f(Xb.a aVar, j jVar) {
        this.b = aVar;
        this.a = new j(new b(this, jVar));
    }
}
