package l8;

import e7.u0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class l implements m {
    private final List<l0.a> a;
    private final String b;
    private final u0[] c;
    private boolean d;
    private int e;
    private int f;
    private long g = -9223372036854775807L;

    public l(List<l0.a> list, String str) {
        this.a = list;
        this.b = str;
        this.c = new u0[list.size()];
    }

    private boolean a(z5.e0 e0Var, int i) {
        if (e0Var.a() == 0) {
            return false;
        }
        if (e0Var.Q() != i) {
            this.d = false;
        }
        this.e--;
        return this.d;
    }

    @Override // l8.m
    public void b(z5.e0 e0Var) {
        if (this.d) {
            if (this.e != 2 || a(e0Var, 32)) {
                if (this.e != 1 || a(e0Var, 0)) {
                    int iG = e0Var.g();
                    int iA = e0Var.a();
                    for (u0 u0Var : this.c) {
                        e0Var.f0(iG);
                        u0Var.a(e0Var, iA);
                    }
                    this.f += iA;
                }
            }
        }
    }

    @Override // l8.m
    public void c() {
        this.d = false;
        this.g = -9223372036854775807L;
    }

    @Override // l8.m
    public void d(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.d = true;
        this.g = j;
        this.f = 0;
        this.e = 2;
    }

    @Override // l8.m
    public void e(e7.s sVar, l0.d dVar) {
        for (int i = 0; i < this.c.length; i++) {
            l0.a aVar = this.a.get(i);
            dVar.a();
            u0 u0VarD = sVar.d(dVar.c(), 3);
            u0VarD.g(new androidx.media3.common.a.b().j0(dVar.b()).W(this.b).y0("application/dvbsubs").k0(Collections.singletonList(aVar.c)).n0(aVar.a).P());
            this.c[i] = u0VarD;
        }
    }

    @Override // l8.m
    public void f(boolean z) {
        if (this.d) {
            com.google.common.base.p.y(this.g != -9223372036854775807L);
            for (u0 u0Var : this.c) {
                u0Var.b(this.g, 1, this.f, 0, null);
            }
            this.d = false;
        }
    }
}
