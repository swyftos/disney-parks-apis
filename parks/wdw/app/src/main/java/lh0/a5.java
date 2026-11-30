package lh0;

/* JADX INFO: loaded from: classes3.dex */
public final class a5 implements sg0.a {
    public final /* synthetic */ h6 b;

    public a5(h6 h6Var) {
        this.b = h6Var;
    }

    @Override // sg0.a
    public final void a() {
        h6 h6Var = this.b;
        com.microblink.blinkcard.util.b.k(this, "shaking stopped, this = {}, focus manager: {}, camera queue: {}", this, h6Var.n, h6Var.s);
        h6 h6Var2 = this.b;
        if (h6Var2.n != null) {
            h6Var2.s.b(new Runnable() { // from class: lh0.y4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c();
                }
            });
        }
        sg0.a aVar = this.b.i;
        if (aVar != null) {
            aVar.a();
        }
        sg0.a aVar2 = this.b.j;
        if (aVar2 != null) {
            aVar2.a();
        }
    }

    @Override // sg0.a
    public final void b() {
        h6 h6Var = this.b;
        com.microblink.blinkcard.util.b.k(this, "shaking started, this = {}, focus manager: {}, camera queue: {}", this, h6Var.n, h6Var.s);
        h6 h6Var2 = this.b;
        if (h6Var2.n != null) {
            h6Var2.s.b(new Runnable() { // from class: lh0.z4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d();
                }
            });
        }
        sg0.a aVar = this.b.i;
        if (aVar != null) {
            aVar.b();
        }
        sg0.a aVar2 = this.b.j;
        if (aVar2 != null) {
            aVar2.b();
        }
    }

    public final void c() {
        s5 s5Var = this.b.n;
        if (s5Var != null) {
            s5Var.f();
            if (!s5Var.i() || this.b.h.j) {
                s5Var.j();
            }
            s5Var.l(false);
        }
    }

    public final /* synthetic */ void d() {
        s5 s5Var = this.b.n;
        if (s5Var != null) {
            s5Var.e();
        }
    }
}
