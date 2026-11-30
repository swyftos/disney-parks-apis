package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ki5 {
    public final z82 a;
    public final di5 b;
    public final g26 c;
    public final es5 d;
    public boolean e;
    public final gd3 f;

    public ki5(z82 z82Var, di5 di5Var, g26 g26Var, es5 es5Var) {
        vc0.j(z82Var, "call");
        vc0.j(di5Var, "eventListener");
        vc0.j(g26Var, "finder");
        this.a = z82Var;
        this.b = di5Var;
        this.c = g26Var;
        this.d = es5Var;
        this.f = es5Var.d();
    }

    public final ks a(boolean z) throws IOException {
        try {
            ks ksVarA = this.d.a(z);
            if (ksVarA == null) {
                return ksVarA;
            }
            ksVarA.i = this;
            return ksVarA;
        } catch (IOException e) {
            di5 di5Var = this.b;
            z82 z82Var = this.a;
            di5Var.getClass();
            vc0.j(z82Var, "call");
            f(e);
            throw e;
        }
    }

    public final f33 b() throws SocketException {
        z82 z82Var = this.a;
        if (z82Var.k) {
            throw new IllegalStateException("Check failed.");
        }
        z82Var.k = true;
        z82Var.f.j();
        gd3 gd3VarD = this.d.d();
        gd3VarD.getClass();
        Socket socket = gd3VarD.d;
        vc0.d(socket);
        t41 t41Var = gd3VarD.h;
        vc0.d(t41Var);
        lk0 lk0Var = gd3VarD.i;
        vc0.d(lk0Var);
        socket.setSoTimeout(0);
        synchronized (gd3VarD) {
            gd3VarD.j = true;
        }
        return new f33(t41Var, lk0Var, this);
    }

    public final hl4 c(z20 z20Var) throws IOException {
        try {
            z20.a(z20Var, "Content-Type");
            long jB = this.d.b(z20Var);
            return new hl4(jB, new t41(new j85(this, this.d.c(z20Var), jB)));
        } catch (IOException e) {
            di5 di5Var = this.b;
            z82 z82Var = this.a;
            di5Var.getClass();
            vc0.j(z82Var, "call");
            f(e);
            throw e;
        }
    }

    public final IOException d(boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            f(iOException);
        }
        if (z2) {
            if (iOException != null) {
                di5 di5Var = this.b;
                z82 z82Var = this.a;
                di5Var.getClass();
                vc0.j(z82Var, "call");
            } else {
                di5 di5Var2 = this.b;
                z82 z82Var2 = this.a;
                di5Var2.getClass();
                vc0.j(z82Var2, "call");
            }
        }
        if (z) {
            if (iOException != null) {
                di5 di5Var3 = this.b;
                z82 z82Var3 = this.a;
                di5Var3.getClass();
                vc0.j(z82Var3, "call");
            } else {
                di5 di5Var4 = this.b;
                z82 z82Var4 = this.a;
                di5Var4.getClass();
                vc0.j(z82Var4, "call");
            }
        }
        return this.a.a(this, z2, z, iOException);
    }

    public final void e(w43 w43Var) throws IOException {
        try {
            di5 di5Var = this.b;
            z82 z82Var = this.a;
            di5Var.getClass();
            vc0.j(z82Var, "call");
            this.d.d(w43Var);
            di5 di5Var2 = this.b;
            z82 z82Var2 = this.a;
            di5Var2.getClass();
            vc0.j(z82Var2, "call");
        } catch (IOException e) {
            di5 di5Var3 = this.b;
            z82 z82Var3 = this.a;
            di5Var3.getClass();
            vc0.j(z82Var3, "call");
            f(e);
            throw e;
        }
    }

    public final void f(IOException iOException) {
        this.e = true;
        this.c.b(iOException);
        gd3 gd3VarD = this.d.d();
        z82 z82Var = this.a;
        synchronized (gd3VarD) {
            try {
                vc0.j(z82Var, "call");
                if (iOException instanceof tw1) {
                    ql2 ql2Var = ((tw1) iOException).a;
                    if (ql2Var == ql2.REFUSED_STREAM) {
                        int i = gd3VarD.n + 1;
                        gd3VarD.n = i;
                        if (i > 1) {
                            gd3VarD.j = true;
                            gd3VarD.l++;
                        }
                    } else if (ql2Var != ql2.CANCEL || !z82Var.p) {
                        gd3VarD.j = true;
                        gd3VarD.l++;
                    }
                } else if (gd3VarD.g == null || (iOException instanceof xt1)) {
                    gd3VarD.j = true;
                    if (gd3VarD.m == 0) {
                        gd3.h(z82Var.a, gd3VarD.b, iOException);
                        gd3VarD.l++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        gd3 gd3VarD = this.d.d();
        synchronized (gd3VarD) {
            gd3VarD.j = true;
        }
    }
}
