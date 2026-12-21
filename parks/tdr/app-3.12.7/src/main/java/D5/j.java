package D5;

import com.google.android.gms.common.internal.C2608m;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: SequentialExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class j implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f1509f = Logger.getLogger(j.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f1510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Deque<Runnable> f1511b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f1512c = c.IDLE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f1513d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f1514e = new b(this, null);

    /* JADX INFO: compiled from: SequentialExecutor.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f1515a;

        a(Runnable runnable) {
            this.f1515a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1515a.run();
        }

        public String toString() {
            return this.f1515a.toString();
        }
    }

    /* JADX INFO: compiled from: SequentialExecutor.java */
    private final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Runnable f1517a;

        private b() {
        }

        /* JADX WARN: Code duplicated, block: B:46:0x003d A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        
            if (r1 == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
        
            r8.f1517a.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
        
            D5.j.f1509f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r8.f1517a, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
        
            r8.f1517a = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void a() {
            Runnable runnable;
            boolean z10 = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (j.this.f1511b) {
                        if (z10) {
                            runnable = (Runnable) j.this.f1511b.poll();
                            this.f1517a = runnable;
                            if (runnable == null) {
                                j.this.f1512c = c.IDLE;
                            }
                        } else {
                            c cVar = j.this.f1512c;
                            c cVar2 = c.RUNNING;
                            if (cVar != cVar2) {
                                j.d(j.this);
                                j.this.f1512c = cVar2;
                                z10 = true;
                                runnable = (Runnable) j.this.f1511b.poll();
                                this.f1517a = runnable;
                                if (runnable == null) {
                                    j.this.f1512c = c.IDLE;
                                }
                            }
                        }
                    }
                    if (zInterrupted) {
                        break;
                    } else {
                        return;
                    }
                    this.f1517a = null;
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
                synchronized (j.this.f1511b) {
                    j.this.f1512c = c.IDLE;
                    throw e10;
                }
            }
        }

        public String toString() {
            Runnable runnable = this.f1517a;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + j.this.f1512c + "}";
        }

        /* synthetic */ b(j jVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SequentialExecutor.java */
    enum c {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    j(Executor executor) {
        this.f1510a = (Executor) C2608m.l(executor);
    }

    static /* synthetic */ long d(j jVar) {
        long j10 = jVar.f1513d;
        jVar.f1513d = 1 + j10;
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x005f  */
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        c cVar;
        boolean z10;
        C2608m.l(runnable);
        synchronized (this.f1511b) {
            c cVar2 = this.f1512c;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j10 = this.f1513d;
                a aVar = new a(runnable);
                this.f1511b.add(aVar);
                c cVar3 = c.QUEUING;
                this.f1512c = cVar3;
                try {
                    this.f1510a.execute(this.f1514e);
                    if (this.f1512c != cVar3) {
                        return;
                    }
                    synchronized (this.f1511b) {
                        try {
                            if (this.f1513d == j10 && this.f1512c == cVar3) {
                                this.f1512c = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f1511b) {
                        try {
                            c cVar4 = this.f1512c;
                            if (cVar4 != c.IDLE && cVar4 != c.QUEUING) {
                                z10 = false;
                            } else if (this.f1511b.removeLastOccurrence(aVar)) {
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
            this.f1511b.add(runnable);
        }
    }

    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f1510a + "}";
    }
}
