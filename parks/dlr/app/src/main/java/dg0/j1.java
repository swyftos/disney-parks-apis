package dg0;

/* JADX INFO: loaded from: classes8.dex */
public final class j1 implements kf0.a {
    public final /* synthetic */ j0 b;

    public j1(j0 j0Var) {
        this.b = j0Var;
    }

    @Override // kf0.a
    public final void a() {
        com.microblink.blinkcard.util.b.k(this, "Shaking stopped", new Object[0]);
        this.b.m.a();
        this.b.l.a();
        j0 j0Var = this.b;
        o2 o2Var = j0Var.b;
        if (o2Var == null || !o2Var.j) {
            return;
        }
        j0Var.j();
    }

    @Override // kf0.a
    public final void b() {
        com.microblink.blinkcard.util.b.k(this, "Shaking started", new Object[0]);
        this.b.m.b();
        this.b.l.b();
    }
}
