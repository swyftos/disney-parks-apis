package lh0;

/* JADX INFO: loaded from: classes3.dex */
public final class q2 implements z2 {
    public final /* synthetic */ j0 a;

    public q2(j0 j0Var) {
        this.a = j0Var;
    }

    @Override // lh0.z2
    public final boolean a() {
        int i = this.a.g.c;
        return i == 4 || i == 2;
    }

    @Override // lh0.z2
    public final boolean b() {
        q1 q1Var = this.a.a;
        return q1Var == null || q1Var.c.get();
    }

    @Override // lh0.z2
    public final void c() {
        j0 j0Var = this.a;
        int i = j0Var.A.g;
        if (i == 4 || i == 3) {
            return;
        }
        j0Var.w(j0Var.q);
    }

    @Override // lh0.z2
    public final boolean d() {
        l2 l2Var = this.a.j;
        return l2Var != null && l2Var.d();
    }

    @Override // lh0.z2
    public final void e(r1 r1Var) {
        l2 l2Var = this.a.j;
        if (l2Var != null) {
            l2Var.f(r1Var);
        }
    }
}
