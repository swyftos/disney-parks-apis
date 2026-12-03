package p122z;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p062m0.h;

/* JADX INFO: compiled from: SequentialExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class g implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f21763b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Deque<Runnable> f21762a = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f21764c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    c f21765d = c.IDLE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f21766e = 0;

    /* JADX INFO: compiled from: SequentialExecutor.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f21767a;

        a(Runnable runnable) {
            this.f21767a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21767a.run();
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
        
            p098u.O.d("SequentialExecutor", "Exception while executing runnable " + r3, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void a() {
            Runnable runnablePoll;
            boolean z4 = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (g.this.f21762a) {
                        if (z4) {
                            runnablePoll = g.this.f21762a.poll();
                            if (runnablePoll == null) {
                                g.this.f21765d = c.IDLE;
                            }
                        } else {
                            g gVar = g.this;
                            c cVar = gVar.f21765d;
                            c cVar2 = c.RUNNING;
                            if (cVar != cVar2) {
                                gVar.f21766e++;
                                gVar.f21765d = cVar2;
                                z4 = true;
                                runnablePoll = g.this.f21762a.poll();
                                if (runnablePoll == null) {
                                    g.this.f21765d = c.IDLE;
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
            } catch (Error e5) {
                synchronized (g.this.f21762a) {
                    g.this.f21765d = c.IDLE;
                    throw e5;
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
        this.f21763b = (Executor) h.g(executor);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x005f  */
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        c cVar;
        boolean z4;
        h.g(runnable);
        synchronized (this.f21762a) {
            c cVar2 = this.f21765d;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j5 = this.f21766e;
                a aVar = new a(runnable);
                this.f21762a.add(aVar);
                c cVar3 = c.QUEUING;
                this.f21765d = cVar3;
                try {
                    this.f21763b.execute(this.f21764c);
                    if (this.f21765d != cVar3) {
                        return;
                    }
                    synchronized (this.f21762a) {
                        try {
                            if (this.f21766e == j5 && this.f21765d == cVar3) {
                                this.f21765d = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e5) {
                    synchronized (this.f21762a) {
                        try {
                            c cVar4 = this.f21765d;
                            if (cVar4 != c.IDLE && cVar4 != c.QUEUING) {
                                z4 = false;
                            } else if (this.f21762a.removeLastOccurrence(aVar)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (!(e5 instanceof RejectedExecutionException) || z4) {
                                throw e5;
                            }
                            return;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            this.f21762a.add(runnable);
        }
    }
}
