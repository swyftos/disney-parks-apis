package q8;

import j7.u0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class o0 {
    private final List<androidx.media3.common.a> a;
    private final String b;
    private final u0[] c;
    private final i6.j d;

    public o0(List<androidx.media3.common.a> list, String str) {
        this.a = list;
        this.b = str;
        this.c = new u0[list.size()];
        i6.j jVar = new i6.j(new i6.j.b() { // from class: q8.n0
            @Override // i6.j.b
            public final void a(long j, h6.c0 c0Var) {
                j7.f.b(j, c0Var, this.a.c);
            }
        });
        this.d = jVar;
        jVar.g(3);
    }

    public void b(long j, h6.c0 c0Var) {
        if (c0Var.a() < 9) {
            return;
        }
        int iZ = c0Var.z();
        int iZ2 = c0Var.z();
        int iQ = c0Var.Q();
        if (iZ == 434 && iZ2 == 1195456820 && iQ == 3) {
            this.d.a(j, c0Var);
        }
    }

    public void c(j7.s sVar, l0.d dVar) {
        for (int i = 0; i < this.c.length; i++) {
            dVar.a();
            u0 u0VarTrack = sVar.track(dVar.c(), 3);
            androidx.media3.common.a aVar = this.a.get(i);
            String str = aVar.o;
            com.google.common.base.s.l("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
            u0VarTrack.d(new androidx.media3.common.a.b().j0(dVar.b()).W(this.b).y0(str).A0(aVar.e).n0(aVar.d).Q(aVar.L).k0(aVar.r).P());
            this.c[i] = u0VarTrack;
        }
    }
}
