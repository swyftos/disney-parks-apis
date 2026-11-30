package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s7 implements p4, Runnable {
    public final Runnable a;
    public final s8 b;
    public Thread c;

    public s7(Runnable runnable, s8 s8Var) {
        this.a = runnable;
        this.b = s8Var;
    }

    @Override // hk0.p4
    public final void b() {
        if (this.c == Thread.currentThread()) {
            s8 s8Var = this.b;
            if (s8Var instanceof qk) {
                qk qkVar = (qk) s8Var;
                if (qkVar.b) {
                    return;
                }
                qkVar.b = true;
                qkVar.a.shutdown();
                return;
            }
        }
        this.b.b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c = Thread.currentThread();
        try {
            this.a.run();
            b();
            this.c = null;
        } catch (Throwable th) {
            try {
                w.f(th);
                throw th;
            } catch (Throwable th2) {
                b();
                this.c = null;
                throw th2;
            }
        }
    }
}
