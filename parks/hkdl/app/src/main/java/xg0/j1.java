package xg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class j1 implements eg0.a {
    public final /* synthetic */ j0 b;

    public j1(j0 j0Var) {
        this.b = j0Var;
    }

    @Override // eg0.a
    public final void a() {
        zg0.e.k(this, "Shaking stopped", new Object[0]);
        this.b.m.a();
        this.b.l.a();
        j0 j0Var = this.b;
        n2 n2Var = j0Var.b;
        if (n2Var == null || !n2Var.j) {
            return;
        }
        j0Var.j();
    }

    @Override // eg0.a
    public final void b() {
        zg0.e.k(this, "Shaking started", new Object[0]);
        this.b.m.b();
        this.b.l.b();
    }
}
