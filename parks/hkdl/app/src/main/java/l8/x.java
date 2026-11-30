package l8;

import e7.u0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class x implements d0 {
    private androidx.media3.common.a a;
    private z5.o0 b;
    private u0 c;

    public x(String str, String str2) {
        this.a = new androidx.media3.common.a.b().W(str2).y0(str).P();
    }

    private void c() {
        com.google.common.base.p.s(this.b);
        t0.i(this.c);
    }

    @Override // l8.d0
    public void a(z5.o0 o0Var, e7.s sVar, l0.d dVar) {
        this.b = o0Var;
        dVar.a();
        u0 u0VarD = sVar.d(dVar.c(), 5);
        this.c = u0VarD;
        u0VarD.g(this.a);
    }

    @Override // l8.d0
    public void b(z5.e0 e0Var) {
        c();
        long jE = this.b.e();
        long jF = this.b.f();
        if (jE == -9223372036854775807L || jF == -9223372036854775807L) {
            return;
        }
        androidx.media3.common.a aVar = this.a;
        if (jF != aVar.t) {
            androidx.media3.common.a aVarP = aVar.b().C0(jF).P();
            this.a = aVarP;
            this.c.g(aVarP);
        }
        int iA = e0Var.a();
        this.c.a(e0Var, iA);
        this.c.b(jE, 1, iA, 0, null);
    }
}
