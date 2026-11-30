package e7;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class p0 implements q {
    private final int a;
    private final int b;
    private final String c;
    private int d;
    private int e;
    private s f;
    private u0 g;

    public p0(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    private void g(String str) {
        u0 u0VarD = this.f.d(BmLocated.HALF_TOP, 4);
        this.g = u0VarD;
        u0VarD.g(new androidx.media3.common.a.b().W(str).y0(str).P());
        this.f.p();
        this.f.k(new q0(-9223372036854775807L));
        this.e = 1;
    }

    private void h(r rVar) throws IOException {
        int iD = ((u0) com.google.common.base.p.s(this.g)).d(rVar, BmLocated.HALF_TOP, true);
        if (iD != -1) {
            this.d += iD;
            return;
        }
        this.e = 2;
        this.g.b(0L, 1, this.d, 0, null);
        this.d = 0;
    }

    @Override // e7.q
    public void a(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = 1;
            this.d = 0;
        }
    }

    @Override // e7.q
    public void b(s sVar) {
        this.f = sVar;
        g(this.c);
    }

    @Override // e7.q
    public int c(r rVar, m0 m0Var) throws IOException {
        int i = this.e;
        if (i == 1) {
            h(rVar);
            return 0;
        }
        if (i == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @Override // e7.q
    public boolean f(r rVar) throws IOException {
        com.google.common.base.p.y((this.a == -1 || this.b == -1) ? false : true);
        z5.e0 e0Var = new z5.e0(this.b);
        rVar.f(e0Var.f(), 0, this.b);
        return e0Var.Y() == this.a;
    }

    @Override // e7.q
    public void release() {
    }
}
