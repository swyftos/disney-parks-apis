package p326z;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p146l0.h;

/* JADX INFO: compiled from: SequentialExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class g implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f61219b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Deque<Runnable> f61218a = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f61220c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    c f61221d = c.IDLE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f61222e = 0;

    /* JADX INFO: compiled from: SequentialExecutor.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f61223a;

        a(Runnable runnable) {
            this.f61223a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61223a.run();
        }
    }

    /* JADX INFO: compiled from: SequentialExecutor.java */
    final class b implements Runnable {
        b() {
        }

        /* JADX WARN: Code duplicated, block: B:41:0x0034 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        
            if (r1 == false) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
        
            r3.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
        
            p261u.O.d("SequentialExecutor", "Exception while executing runnable " + r3, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void a() {
            Runnable runnablePoll;
            boolean z10 = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (g.this.f61218a) {
                        if (z10) {
                            runnablePoll = g.this.f61218a.poll();
                            if (runnablePoll == null) {
                                g.this.f61221d = c.IDLE;
                            }
                        } else {
                            g gVar = g.this;
                            c cVar = gVar.f61221d;
                            c cVar2 = c.RUNNING;
                            if (cVar != cVar2) {
                                gVar.f61222e++;
                                gVar.f61221d = cVar2;
                                z10 = true;
                                runnablePoll = g.this.f61218a.poll();
                                if (runnablePoll == null) {
                                    g.this.f61221d = c.IDLE;
                                }
                            }
                        }
                    }
                    if (zInterrupted) {
                        break;
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            Thread.currentThread().interrupt();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a();
            } catch (Error e10) {
                synchronized (g.this.f61218a) {
                    g.this.f61221d = c.IDLE;
                    throw e10;
                }
            }
        }
    }

    /* JADX INFO: compiled from: SequentialExecutor.java */
    enum c {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    g(Executor executor) {
        this.f61219b = (Executor) h.g(executor);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x005f  */
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        c cVar;
        boolean z10;
        h.g(runnable);
        synchronized (this.f61218a) {
            c cVar2 = this.f61221d;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j10 = this.f61222e;
                a aVar = new a(runnable);
                this.f61218a.add(aVar);
                c cVar3 = c.QUEUING;
                this.f61221d = cVar3;
                try {
                    this.f61219b.execute(this.f61220c);
                    if (this.f61221d != cVar3) {
                        return;
                    }
                    synchronized (this.f61218a) {
                        try {
                            if (this.f61222e == j10 && this.f61221d == cVar3) {
                                this.f61221d = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f61218a) {
                        try {
                            c cVar4 = this.f61221d;
                            if (cVar4 != c.IDLE && cVar4 != c.QUEUING) {
                                z10 = false;
                            } else if (this.f61218a.removeLastOccurrence(aVar)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!(e10 instanceof RejectedExecutionException) || z10) {
                                throw e10;
                            }
                            return;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            this.f61218a.add(runnable);
        }
    }
}
