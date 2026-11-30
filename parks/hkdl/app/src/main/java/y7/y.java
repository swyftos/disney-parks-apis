package y7;

import java.io.IOException;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class y {
    public c a;
    public long b;
    public long c;
    public long d;
    public int e;
    public int f;
    public boolean l;
    public x n;
    public boolean p;
    public long q;
    public boolean r;
    public long[] g = new long[0];
    public int[] h = new int[0];
    public int[] i = new int[0];
    public long[] j = new long[0];
    public boolean[] k = new boolean[0];
    public boolean[] m = new boolean[0];
    public final e0 o = new e0();

    public void a(e7.r rVar) throws IOException {
        rVar.readFully(this.o.f(), 0, this.o.j());
        this.o.f0(0);
        this.p = false;
    }

    public void b(e0 e0Var) {
        e0Var.u(this.o.f(), 0, this.o.j());
        this.o.f0(0);
        this.p = false;
    }

    public long c(int i) {
        return this.j[i];
    }

    public void d(int i) {
        this.o.b0(i);
        this.l = true;
        this.p = true;
    }

    public void e(int i, int i2) {
        this.e = i;
        this.f = i2;
        if (this.h.length < i) {
            this.g = new long[i];
            this.h = new int[i];
        }
        if (this.i.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.i = new int[i3];
            this.j = new long[i3];
            this.k = new boolean[i3];
            this.m = new boolean[i3];
        }
    }

    public void f() {
        this.e = 0;
        this.q = 0L;
        this.r = false;
        this.l = false;
        this.p = false;
        this.n = null;
    }

    public boolean g(int i) {
        return this.l && this.m[i];
    }
}
