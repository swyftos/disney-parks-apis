package ac;

import Tb.h;
import bc.j;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rx.exceptions.OnErrorNotImplementedException;

/* JADX INFO: compiled from: ScheduledAction.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class f extends AtomicReference<Thread> implements Runnable, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final j f15002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Xb.a f15003b;

    /* JADX INFO: compiled from: ScheduledAction.java */
    private final class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Future<?> f15004a;

        a(Future<?> future) {
            this.f15004a = future;
        }

        @Override // Tb.h
        public boolean b() {
            return this.f15004a.isCancelled();
        }

        @Override // Tb.h
        public void d() {
            if (f.this.get() != Thread.currentThread()) {
                this.f15004a.cancel(true);
            } else {
                this.f15004a.cancel(false);
            }
        }
    }

    /* JADX INFO: compiled from: ScheduledAction.java */
    private static final class b extends AtomicBoolean implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f f15006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final j f15007b;

        public b(f fVar, j jVar) {
            this.f15006a = fVar;
            this.f15007b = jVar;
        }

        @Override // Tb.h
        public boolean b() {
            return this.f15006a.b();
        }

        @Override // Tb.h
        public void d() {
            if (compareAndSet(false, true)) {
                this.f15007b.c(this.f15006a);
            }
        }
    }

    /* JADX INFO: compiled from: ScheduledAction.java */
    private static final class c extends AtomicBoolean implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f f15008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ic.b f15009b;

        public c(f fVar, ic.b bVar) {
            this.f15008a = fVar;
            this.f15009b = bVar;
        }

        @Override // Tb.h
        public boolean b() {
            return this.f15008a.b();
        }

        @Override // Tb.h
        public void d() {
            if (compareAndSet(false, true)) {
                this.f15009b.e(this.f15008a);
            }
        }
    }

    public f(Xb.a aVar) {
        this.f15003b = aVar;
        this.f15002a = new j();
    }

    public void a(Future<?> future) {
        this.f15002a.a(new a(future));
    }

    @Override // Tb.h
    public boolean b() {
        return this.f15002a.b();
    }

    public void c(ic.b bVar) {
        this.f15002a.a(new c(this, bVar));
    }

    @Override // Tb.h
    public void d() {
        if (this.f15002a.b()) {
            return;
        }
        this.f15002a.d();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            lazySet(Thread.currentThread());
            this.f15003b.call();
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
        this.f15003b = aVar;
        this.f15002a = new j(new c(this, bVar));
    }

    public f(Xb.a aVar, j jVar) {
        this.f15003b = aVar;
        this.f15002a = new j(new b(this, jVar));
    }
}
