package e7;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class v0 {
    private final byte[] a = new byte[10];
    private boolean b;
    private int c;
    private long d;
    private int e;
    private int f;
    private int g;

    public void a(u0 u0Var, u0.a aVar) {
        if (this.c > 0) {
            u0Var.b(this.d, this.e, this.f, this.g, aVar);
            this.c = 0;
        }
    }

    public void b() {
        this.b = false;
        this.c = 0;
    }

    public void c(u0 u0Var, long j, int i, int i2, int i3, u0.a aVar) {
        com.google.common.base.p.z(this.g <= i2 + i3, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(u0Var, aVar);
            }
        }
    }

    public void d(r rVar) throws IOException {
        if (this.b) {
            return;
        }
        rVar.f(this.a, 0, 10);
        rVar.i();
        if (b.j(this.a) == 0) {
            return;
        }
        this.b = true;
    }
}
