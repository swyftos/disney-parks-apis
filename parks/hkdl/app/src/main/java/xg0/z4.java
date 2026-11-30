package xg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class z4 implements eg0.a {
    public final /* synthetic */ g6 b;

    public z4(g6 g6Var) {
        this.b = g6Var;
    }

    @Override // eg0.a
    public final void a() {
        g6 g6Var = this.b;
        zg0.e.k(this, "shaking stopped, this = {}, focus manager: {}, camera queue: {}", this, g6Var.n, g6Var.s);
        g6 g6Var2 = this.b;
        if (g6Var2.n != null) {
            g6Var2.s.b(new Runnable() { // from class: xg0.x4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c();
                }
            });
        }
        eg0.a aVar = this.b.i;
        if (aVar != null) {
            aVar.a();
        }
        eg0.a aVar2 = this.b.j;
        if (aVar2 != null) {
            aVar2.a();
        }
    }

    @Override // eg0.a
    public final void b() {
        g6 g6Var = this.b;
        zg0.e.k(this, "shaking started, this = {}, focus manager: {}, camera queue: {}", this, g6Var.n, g6Var.s);
        g6 g6Var2 = this.b;
        if (g6Var2.n != null) {
            g6Var2.s.b(new Runnable() { // from class: xg0.y4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d();
                }
            });
        }
        eg0.a aVar = this.b.i;
        if (aVar != null) {
            aVar.b();
        }
        eg0.a aVar2 = this.b.j;
        if (aVar2 != null) {
            aVar2.b();
        }
    }

    public final void c() {
        r5 r5Var = this.b.n;
        if (r5Var != null) {
            r5Var.f();
            if (!r5Var.i() || this.b.h.j) {
                r5Var.j();
            }
            r5Var.l(false);
        }
    }

    public final /* synthetic */ void d() {
        r5 r5Var = this.b.n;
        if (r5Var != null) {
            r5Var.e();
        }
    }
}
