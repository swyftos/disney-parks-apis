package xg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class p2 implements y2 {
    public final /* synthetic */ j0 a;

    public p2(j0 j0Var) {
        this.a = j0Var;
    }

    @Override // xg0.y2
    public final boolean a() {
        int i = this.a.g.c;
        return i == 4 || i == 2;
    }

    @Override // xg0.y2
    public final boolean b() {
        q1 q1Var = this.a.a;
        return q1Var == null || q1Var.c.get();
    }

    @Override // xg0.y2
    public final void c() {
        j0 j0Var = this.a;
        int i = j0Var.A.g;
        if (i == 4 || i == 3) {
            return;
        }
        j0Var.w(j0Var.q);
    }

    @Override // xg0.y2
    public final boolean d() {
        k2 k2Var = this.a.j;
        return k2Var != null && k2Var.d();
    }

    @Override // xg0.y2
    public final void e(r1 r1Var) {
        k2 k2Var = this.a.j;
        if (k2Var != null) {
            k2Var.g(r1Var);
        }
    }
}
