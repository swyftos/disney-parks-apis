package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class uk {
    public final m3 a;
    public boolean b = false;
    public volatile boolean c = false;

    public uk(jf jfVar) {
        this.a = new m3("Stage", jfVar);
    }

    public abstract String a();

    public final synchronized boolean b() {
        return this.b;
    }

    public final void c() {
        synchronized (this) {
            try {
                if (!b()) {
                    m3 m3Var = this.a;
                    Object[] objArr = {a()};
                    m3Var.getClass();
                    m3.b("%s Marking stage done", objArr);
                    this.b = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void d() {
        this.c = true;
    }

    public final String toString() {
        return "Stage@" + a();
    }
}
