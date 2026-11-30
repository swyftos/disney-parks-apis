package org.chromium.base.task;

import android.os.Process;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;
import org.chromium.base.n;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class c<Result> {
    public static final Executor e = new Executor() { // from class: org.chromium.base.task.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            PostTask.k(1, runnable);
        }
    };
    public static final Executor f = new h();
    private static final b g = new b();
    private final c<Result>.a a;
    private volatile int b;
    private final AtomicBoolean c;
    private final int d;

    class a extends FutureTask<Result> {
        final /* synthetic */ c a;

        Class a() {
            return this.a.getClass();
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                this.a.k(get());
            } catch (InterruptedException e) {
                n.o("AsyncTask", e.toString());
            } catch (CancellationException unused) {
                this.a.k(null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
            }
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            try {
                TraceEvent traceEventO = TraceEvent.O("AsyncTask.run: " + this.a.a.a().getName());
                try {
                    super.run();
                    if (traceEventO != null) {
                        traceEventO.close();
                    }
                    Thread.interrupted();
                } catch (Throwable th) {
                    if (traceEventO != null) {
                        try {
                            traceEventO.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                Thread.interrupted();
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements RejectedExecutionHandler {
        public static /* synthetic */ void a(Runnable runnable) {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            try {
                runnable.run();
            } finally {
                Process.setThreadPriority(Process.myTid(), threadPriority);
            }
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(final Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            c.e.execute(new Runnable() { // from class: org.chromium.base.task.d
                @Override // java.lang.Runnable
                public final void run() {
                    c.b.a(runnable);
                }
            });
        }

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void g(Result result) {
        if (f()) {
            h(result);
        } else {
            i(result);
        }
        this.b = 2;
    }

    private void j(final Result result) {
        if (this.d == PostTask.j) {
            ThreadUtils.f(new Runnable() { // from class: org.chromium.base.task.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.g(result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(Result result) {
        if (this.c.get()) {
            return;
        }
        j(result);
    }

    public abstract boolean f();

    protected abstract void h(Result result);

    protected abstract void i(Result result);
}
