package q8;

import h6.q0;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class x implements d0 {
    private androidx.media3.common.a a;
    private h6.l0 b;
    private u0 c;

    public x(String str, String str2) {
        this.a = new androidx.media3.common.a.b().W(str2).y0(str).P();
    }

    private void c() {
        com.google.common.base.s.s(this.b);
        q0.i(this.c);
    }

    @Override // q8.d0
    public void a(h6.c0 c0Var) {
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
            this.c.d(aVarP);
        }
        int iA = c0Var.a();
        this.c.e(c0Var, iA);
        this.c.c(jE, 1, iA, 0, null);
    }

    @Override // q8.d0
    public void b(h6.l0 l0Var, j7.s sVar, l0.d dVar) {
        this.b = l0Var;
        dVar.a();
        u0 u0VarTrack = sVar.track(dVar.c(), 5);
        this.c = u0VarTrack;
        u0VarTrack.d(this.a);
    }
}
