package l8;

import e7.u0;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g0 {
    private final List<androidx.media3.common.a> a;
    private final String b;
    private final u0[] c;
    private final a6.j d = new a6.j(new a6.j.b() { // from class: l8.f0
        public final void a(long j, z5.e0 e0Var) {
            e7.f.a(j, e0Var, this.a.c);
        }
    });

    public g0(List<androidx.media3.common.a> list, String str) {
        this.a = list;
        this.b = str;
        this.c = new u0[list.size()];
    }

    public void b() {
        this.d.d();
    }

    public void c(long j, z5.e0 e0Var) {
        this.d.a(j, e0Var);
    }

    public void d(e7.s sVar, l0.d dVar) {
        for (int i = 0; i < this.c.length; i++) {
            dVar.a();
            u0 u0VarD = sVar.d(dVar.c(), 3);
            androidx.media3.common.a aVar = this.a.get(i);
            String str = aVar.o;
            com.google.common.base.p.l("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
            String strB = aVar.a;
            if (strB == null) {
                strB = dVar.b();
            }
            u0VarD.g(new androidx.media3.common.a.b().j0(strB).W(this.b).y0(str).A0(aVar.e).n0(aVar.d).Q(aVar.L).k0(aVar.r).P());
            this.c[i] = u0VarD;
        }
    }

    public void e() {
        this.d.d();
    }

    public void f(int i) {
        this.d.g(i);
    }
}
