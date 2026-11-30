package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.Map;
import java.util.logging.Level;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s93 implements Runnable {
    public final b96 b;
    public final /* synthetic */ qk3 d;
    public final oh4 a = new oh4(Level.FINE);
    public boolean c = true;

    public s93(qk3 qk3Var, b96 b96Var) {
        this.d = qk3Var;
        this.b = b96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qk3 qk3Var;
        lg2 lg2VarE;
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("OkHttpClientTransport");
        while (this.b.m(this)) {
            try {
                e85 e85Var = this.d.F;
                if (e85Var != null) {
                    e85Var.a();
                }
            } catch (Throwable th) {
                try {
                    qk3 qk3Var2 = this.d;
                    aw2 aw2Var = aw2.PROTOCOL_ERROR;
                    lg2 lg2VarB = lg2.n.e("error in frame handler").b(th);
                    Map map = qk3.P;
                    qk3Var2.j(0, aw2Var, lg2VarB);
                    try {
                        this.b.a.close();
                    } catch (IOException e) {
                        qk3.Q.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
                    } catch (RuntimeException e2) {
                        if (!"bio == null".equals(e2.getMessage())) {
                            throw e2;
                        }
                    }
                    qk3Var = this.d;
                } catch (Throwable th2) {
                    try {
                        this.b.a.close();
                    } catch (IOException e3) {
                        qk3.Q.log(Level.INFO, "Exception closing frame reader", (Throwable) e3);
                    } catch (RuntimeException e4) {
                        if (!"bio == null".equals(e4.getMessage())) {
                            throw e4;
                        }
                    }
                    this.d.h.a();
                    Thread.currentThread().setName(name);
                    throw th2;
                }
            }
        }
        synchronized (this.d.k) {
            lg2VarE = this.d.v;
        }
        if (lg2VarE == null) {
            lg2VarE = lg2.o.e("End of stream or IOException");
        }
        this.d.j(0, aw2.INTERNAL_ERROR, lg2VarE);
        try {
            this.b.a.close();
        } catch (IOException e5) {
            qk3.Q.log(Level.INFO, "Exception closing frame reader", (Throwable) e5);
        } catch (RuntimeException e6) {
            if (!"bio == null".equals(e6.getMessage())) {
                throw e6;
            }
        }
        qk3Var = this.d;
        qk3Var.h.a();
        Thread.currentThread().setName(name);
    }
}
