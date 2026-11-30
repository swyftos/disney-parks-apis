package q8;

import j7.u0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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

    private boolean d(h6.c0 c0Var, int i) {
        if (c0Var.a() == 0) {
            return false;
        }
        if (c0Var.Q() != i) {
            this.d = false;
        }
        this.e--;
        return this.d;
    }

    @Override // q8.m
    public void a(h6.c0 c0Var) {
        if (this.d) {
            if (this.e != 2 || d(c0Var, 32)) {
                if (this.e != 1 || d(c0Var, 0)) {
                    int iG = c0Var.g();
                    int iA = c0Var.a();
                    for (u0 u0Var : this.c) {
                        c0Var.f0(iG);
                        u0Var.e(c0Var, iA);
                    }
                    this.f += iA;
                }
            }
        }
    }

    @Override // q8.m
    public void b(j7.s sVar, l0.d dVar) {
        for (int i = 0; i < this.c.length; i++) {
            l0.a aVar = this.a.get(i);
            dVar.a();
            u0 u0VarTrack = sVar.track(dVar.c(), 3);
            u0VarTrack.d(new androidx.media3.common.a.b().j0(dVar.b()).W(this.b).y0("application/dvbsubs").k0(Collections.singletonList(aVar.c)).n0(aVar.a).P());
            this.c[i] = u0VarTrack;
        }
    }

    @Override // q8.m
    public void c(boolean z) {
        if (this.d) {
            com.google.common.base.s.y(this.g != -9223372036854775807L);
            for (u0 u0Var : this.c) {
                u0Var.c(this.g, 1, this.f, 0, null);
            }
            this.d = false;
        }
    }

    @Override // q8.m
    public void packetStarted(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.d = true;
        this.g = j;
        this.f = 0;
        this.e = 2;
    }

    @Override // q8.m
    public void seek() {
        this.d = false;
        this.g = -9223372036854775807L;
    }
}
