package l8;

import e7.u0;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class o0 {
    private final List<androidx.media3.common.a> a;
    private final String b;
    private final u0[] c;
    private final a6.j d;

    public o0(List<androidx.media3.common.a> list, String str) {
        this.a = list;
        this.b = str;
        this.c = new u0[list.size()];
        a6.j jVar = new a6.j(new a6.j.b() { // from class: l8.n0
            public final void a(long j, z5.e0 e0Var) {
                e7.f.b(j, e0Var, this.a.c);
            }
        });
        this.d = jVar;
        jVar.g(3);
    }

    public void b(long j, z5.e0 e0Var) {
        if (e0Var.a() < 9) {
            return;
        }
        int iZ = e0Var.z();
        int iZ2 = e0Var.z();
        int iQ = e0Var.Q();
        if (iZ == 434 && iZ2 == 1195456820 && iQ == 3) {
            this.d.a(j, e0Var);
        }
    }

    public void c(e7.s sVar, l0.d dVar) {
        for (int i = 0; i < this.c.length; i++) {
            dVar.a();
            u0 u0VarD = sVar.d(dVar.c(), 3);
            androidx.media3.common.a aVar = this.a.get(i);
            String str = aVar.o;
            com.google.common.base.p.l("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
            u0VarD.g(new androidx.media3.common.a.b().j0(dVar.b()).W(this.b).y0(str).A0(aVar.e).n0(aVar.d).Q(aVar.L).k0(aVar.r).P());
            this.c[i] = u0VarD;
        }
    }
}
