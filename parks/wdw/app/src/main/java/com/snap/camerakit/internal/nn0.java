package com.snap.camerakit.internal;

/* JADX INFO: loaded from: classes31.dex */
public final class nn0 extends d24 {
    public final zh5 b;
    public long c;
    public final /* synthetic */ mt0 d;

    public nn0(mt0 mt0Var, zh5 zh5Var) {
        this.d = mt0Var;
        this.b = zh5Var;
    }

    @Override // com.snap.camerakit.internal.d24
    public final void a(long j) {
        if (this.d.o.f != null) {
            return;
        }
        synchronized (this.d.i) {
            try {
                if (this.d.o.f == null) {
                    zh5 zh5Var = this.b;
                    if (!zh5Var.b) {
                        long j2 = this.c + j;
                        this.c = j2;
                        mt0 mt0Var = this.d;
                        long j3 = mt0Var.t;
                        if (j2 <= j3) {
                            return;
                        }
                        if (j2 > mt0Var.k) {
                            zh5Var.c = true;
                        } else {
                            long jAddAndGet = mt0Var.j.a.addAndGet(j2 - j3);
                            mt0 mt0Var2 = this.d;
                            mt0Var2.t = this.c;
                            if (jAddAndGet > mt0Var2.l) {
                                this.b.c = true;
                            }
                        }
                        zh5 zh5Var2 = this.b;
                        nq3 nq3VarJ = zh5Var2.c ? this.d.j(zh5Var2) : null;
                        if (nq3VarJ != null) {
                            nq3VarJ.run();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
