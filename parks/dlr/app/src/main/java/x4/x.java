package x4;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class x implements wa.a {
    private final Executor b;
    private Runnable c;
    private final ArrayDeque<a> a = new ArrayDeque<>();
    final Object d = new Object();

    static class a implements Runnable {
        final x a;
        final Runnable b;

        a(x xVar, Runnable runnable) {
            this.a = xVar;
            this.b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.b.run();
                synchronized (this.a.d) {
                    this.a.a();
                }
            } catch (Throwable th2) {
                synchronized (this.a.d) {
                    this.a.a();
                    throw th2;
                }
            }
        }
    }

    public x(Executor executor) {
        this.b = executor;
    }

    void a() {
        a aVarPoll = this.a.poll();
        this.c = aVarPoll;
        if (aVarPoll != null) {
            this.b.execute(aVarPoll);
        }
    }

    @Override // wa.a
    public boolean c0() {
        boolean z;
        synchronized (this.d) {
            z = !this.a.isEmpty();
        }
        return z;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.d) {
            try {
                this.a.add(new a(this, runnable));
                if (this.c == null) {
                    a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
