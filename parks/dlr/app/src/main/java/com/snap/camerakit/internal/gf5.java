package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gf5 implements es5 {
    public final e11 a;
    public final gd3 b;
    public final t41 c;
    public final lk0 d;
    public int e;
    public final f00 f;
    public ff g;

    public gf5(e11 e11Var, gd3 gd3Var, t41 t41Var, lk0 lk0Var) {
        vc0.j(gd3Var, "connection");
        vc0.j(t41Var, "source");
        vc0.j(lk0Var, "sink");
        this.a = e11Var;
        this.b = gd3Var;
        this.c = t41Var;
        this.d = lk0Var;
        this.f = new f00(t41Var);
    }

    @Override // com.snap.camerakit.internal.es5
    public final void a() {
        this.d.flush();
    }

    @Override // com.snap.camerakit.internal.es5
    public final void b() {
        Socket socket = this.b.c;
        if (socket != null) {
            bf3.p(socket);
        }
    }

    @Override // com.snap.camerakit.internal.es5
    public final void c() {
        this.d.flush();
    }

    @Override // com.snap.camerakit.internal.es5
    public final void d(w43 w43Var) {
        Proxy.Type type = this.b.b.b.type();
        vc0.i(type, "connection.route().proxy.type()");
        StringBuilder sb = new StringBuilder();
        sb.append(w43Var.b);
        sb.append(' ');
        g43 g43Var = w43Var.a;
        if (g43Var.j || type != Proxy.Type.HTTP) {
            String strB = g43Var.b();
            String strD = g43Var.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append(g43Var);
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        vc0.i(string, "StringBuilder().apply(builderAction).toString()");
        g(w43Var.c, string);
    }

    @Override // com.snap.camerakit.internal.es5
    public final np2 e(w43 w43Var, long j) {
        if ("chunked".equalsIgnoreCase(w43Var.c.d("Transfer-Encoding"))) {
            if (this.e == 1) {
                this.e = 2;
                return new oy3(this);
            }
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.e == 1) {
            this.e = 2;
            return new iv4(this);
        }
        throw new IllegalStateException(("state: " + this.e).toString());
    }

    public final ml4 f(long j) {
        if (this.e == 4) {
            this.e = 5;
            return new ml4(this, j);
        }
        throw new IllegalStateException(("state: " + this.e).toString());
    }

    public final void g(ff ffVar, String str) {
        vc0.j(str, "requestLine");
        if (this.e != 0) {
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        ((lk0) this.d.a(str)).a("\r\n");
        int length = ffVar.a.length / 2;
        for (int i = 0; i < length; i++) {
            ((lk0) this.d.a(ffVar.a[i * 2])).a(": ").a(ffVar.e(i)).a("\r\n");
        }
        this.d.a("\r\n");
        this.e = 1;
    }

    @Override // com.snap.camerakit.internal.es5
    public final ks a(boolean z) {
        int i = this.e;
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        try {
            f00 f00Var = this.f;
            String strB = f00Var.a.b(f00Var.b);
            f00Var.b -= (long) strB.length();
            ua3 ua3VarA = w03.a(strB);
            ks ksVar = new ks();
            qj0 qj0Var = ua3VarA.a;
            vc0.j(qj0Var, "protocol");
            ksVar.b = qj0Var;
            ksVar.c = ua3VarA.b;
            ksVar.d = ua3VarA.c;
            ksVar.f = this.f.a().a();
            if (z && ua3VarA.b == 100) {
                return null;
            }
            int i2 = ua3VarA.b;
            if (i2 == 100) {
                this.e = 3;
                return ksVar;
            }
            if (102 > i2 || i2 >= 200) {
                this.e = 4;
                return ksVar;
            }
            this.e = 3;
            return ksVar;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.b.b.a.h.e()), e);
        }
    }

    @Override // com.snap.camerakit.internal.es5
    public final f25 c(z20 z20Var) {
        if (!r92.b(z20Var)) {
            return f(0L);
        }
        if ("chunked".equalsIgnoreCase(z20.a(z20Var, "Transfer-Encoding"))) {
            g43 g43Var = z20Var.a.a;
            if (this.e == 4) {
                this.e = 5;
                return new g94(this, g43Var);
            }
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        long jF = bf3.f(z20Var);
        if (jF != -1) {
            return f(jF);
        }
        if (this.e != 4) {
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        this.e = 5;
        gd3 gd3Var = this.b;
        synchronized (gd3Var) {
            gd3Var.j = true;
        }
        return new j55(this);
    }

    @Override // com.snap.camerakit.internal.es5
    public final long b(z20 z20Var) {
        if (!r92.b(z20Var)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(z20.a(z20Var, "Transfer-Encoding"))) {
            return -1L;
        }
        return bf3.f(z20Var);
    }

    @Override // com.snap.camerakit.internal.es5
    public final gd3 d() {
        return this.b;
    }
}
