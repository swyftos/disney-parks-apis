package dg0;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements z2 {
    public final /* synthetic */ j0 a;

    public s(j0 j0Var) {
        this.a = j0Var;
    }

    @Override // dg0.z2
    public final boolean a() {
        int i = this.a.g.c;
        return i == 4 || i == 2;
    }

    @Override // dg0.z2
    public final boolean b() {
        q1 q1Var = this.a.a;
        return q1Var != null && q1Var.c.get();
    }

    @Override // dg0.z2
    public final void c() {
    }

    @Override // dg0.z2
    public final boolean d() {
        return true;
    }

    @Override // dg0.z2
    public final void e(r1 r1Var) {
        l2 l2Var = this.a.j;
        if (l2Var != null) {
            l2Var.e(r1Var);
        }
        r1Var.b();
    }
}
