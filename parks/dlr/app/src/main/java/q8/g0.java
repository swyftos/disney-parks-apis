package q8;

import j7.u0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class g0 {
    private final List<androidx.media3.common.a> a;
    private final String b;
    private final u0[] c;
    private final i6.j d = new i6.j(new i6.j.b() { // from class: q8.f0
        @Override // i6.j.b
        public final void a(long j, h6.c0 c0Var) {
            j7.f.a(j, c0Var, this.a.c);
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

    public void c(long j, h6.c0 c0Var) {
        this.d.a(j, c0Var);
    }

    public void d(j7.s sVar, l0.d dVar) {
        for (int i = 0; i < this.c.length; i++) {
            dVar.a();
            u0 u0VarTrack = sVar.track(dVar.c(), 3);
            androidx.media3.common.a aVar = this.a.get(i);
            String str = aVar.o;
            com.google.common.base.s.l("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
            String strB = aVar.a;
            if (strB == null) {
                strB = dVar.b();
            }
            u0VarTrack.d(new androidx.media3.common.a.b().j0(strB).W(this.b).y0(str).A0(aVar.e).n0(aVar.d).Q(aVar.L).k0(aVar.r).P());
            this.c[i] = u0VarTrack;
        }
    }

    public void e() {
        this.d.d();
    }

    public void f(int i) {
        this.d.g(i);
    }
}
