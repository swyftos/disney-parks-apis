package lo0;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class l implements Executor {
    private boolean b;
    private boolean c;
    private InterruptedIOException d;
    private RuntimeException e;
    private long f = -1;
    private final BlockingQueue<Runnable> a = new LinkedBlockingQueue();

    l() {
    }

    private Runnable d(boolean z, long j) throws InterruptedIOException {
        try {
            Runnable runnableTake = !z ? this.a.take() : this.a.poll(j, TimeUnit.NANOSECONDS);
            if (runnableTake != null) {
                return runnableTake;
            }
            throw new SocketTimeoutException();
        } catch (InterruptedException e) {
            InterruptedIOException interruptedIOException = new InterruptedIOException();
            interruptedIOException.initCause(e);
            throw interruptedIOException;
        }
    }

    public void a() throws IOException {
        b(0);
    }

    public void b(int i) throws IOException {
        Runnable runnableD;
        go0.c cVarA = go0.c.a("Cronet MessageLoop#loop");
        try {
            long jNanoTime = System.nanoTime();
            long jConvert = TimeUnit.NANOSECONDS.convert(i, TimeUnit.MILLISECONDS);
            if (this.c) {
                InterruptedIOException interruptedIOException = this.d;
                if (interruptedIOException == null) {
                    throw this.e;
                }
                throw interruptedIOException;
            }
            if (this.b) {
                throw new IllegalStateException("Cannot run loop when it is already running.");
            }
            this.b = true;
            while (this.b) {
                if (i == 0) {
                    try {
                        runnableD = d(false, 0L);
                    } catch (InterruptedIOException e) {
                        this.b = false;
                        this.c = true;
                        this.d = e;
                        throw e;
                    } catch (RuntimeException e2) {
                        this.b = false;
                        this.c = true;
                        this.e = e2;
                        throw e2;
                    }
                } else {
                    runnableD = d(true, (jConvert - System.nanoTime()) + jNanoTime);
                }
                go0.c cVarA2 = go0.c.a("Cronet MessageLoop#loop running task");
                try {
                    runnableD.run();
                    if (cVarA2 != null) {
                        cVarA2.close();
                    }
                } catch (Throwable th) {
                    if (cVarA2 != null) {
                        try {
                            cVarA2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            if (cVarA != null) {
                cVarA.close();
            }
        } catch (Throwable th3) {
            if (cVarA != null) {
                try {
                    cVarA.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    public void c() {
        this.b = false;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) throws RejectedExecutionException {
        if (runnable == null) {
            throw new IllegalArgumentException();
        }
        try {
            this.a.put(runnable);
        } catch (InterruptedException e) {
            throw new RejectedExecutionException(e);
        }
    }
}
