package x4;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
public class y implements wa.a {
    private final Executor b;
    private Runnable c;
    private final ArrayDeque<a> a = new ArrayDeque<>();
    final Object d = new Object();

    static class a implements Runnable {
        final y a;
        final Runnable b;

        a(y yVar, Runnable runnable) {
            this.a = yVar;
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

    public y(Executor executor) {
        this.b = executor;
    }

    @Override // wa.a
    public boolean K() {
        boolean z;
        synchronized (this.d) {
            z = !this.a.isEmpty();
        }
        return z;
    }

    void a() {
        a aVarPoll = this.a.poll();
        this.c = aVarPoll;
        if (aVarPoll != null) {
            this.b.execute(aVarPoll);
        }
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
