package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rf0 implements Runnable {
    public final /* synthetic */ eq0 a;
    public final /* synthetic */ c01 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ aa1 d;

    public rf0(aa1 aa1Var, eq0 eq0Var, c01 c01Var, Object obj) {
        this.d = aa1Var;
        this.a = eq0Var;
        this.b = c01Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.d) {
            try {
                if (this.a.b == 0) {
                    try {
                        this.b.a(this.c);
                        this.d.a.remove(this.b);
                        if (this.d.a.isEmpty()) {
                            this.d.c.shutdown();
                            this.d.c = null;
                        }
                    } catch (Throwable th) {
                        this.d.a.remove(this.b);
                        if (this.d.a.isEmpty()) {
                            this.d.c.shutdown();
                            this.d.c = null;
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
