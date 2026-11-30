package j6;

import h6.q0;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class b implements f {
    private final boolean a;
    private final ArrayList<x> b = new ArrayList<>(1);
    private int c;
    private j d;

    protected b(boolean z) {
        this.a = z;
    }

    @Override // j6.f
    public final void a(x xVar) {
        com.google.common.base.s.s(xVar);
        if (this.b.contains(xVar)) {
            return;
        }
        this.b.add(xVar);
        this.c++;
    }

    protected final void f(int i) {
        j jVar = (j) q0.i(this.d);
        for (int i2 = 0; i2 < this.c; i2++) {
            this.b.get(i2).c(this, jVar, this.a, i);
        }
    }

    protected final void g() {
        j jVar = (j) q0.i(this.d);
        for (int i = 0; i < this.c; i++) {
            this.b.get(i).a(this, jVar, this.a);
        }
        this.d = null;
    }

    protected final void h(j jVar) {
        for (int i = 0; i < this.c; i++) {
            this.b.get(i).d(this, jVar, this.a);
        }
    }

    protected final void i(j jVar) {
        this.d = jVar;
        for (int i = 0; i < this.c; i++) {
            this.b.get(i).f(this, jVar, this.a);
        }
    }
}
