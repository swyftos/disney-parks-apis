package e7;

import androidx.media3.exoplayer.h2;
import androidx.media3.exoplayer.i2;
import b7.d0;
import b7.l1;
import e6.g0;

/* JADX INFO: loaded from: classes13.dex */
public abstract class x {
    private a a;
    private f7.d b;

    public interface a {
        default void a(h2 h2Var) {
        }

        void onTrackSelectionsInvalidated();
    }

    protected final f7.d b() {
        return (f7.d) com.google.common.base.s.s(this.b);
    }

    public g0 c() {
        return g0.J;
    }

    public i2.a d() {
        return null;
    }

    public void e(a aVar, f7.d dVar) {
        com.google.common.base.s.y(this.a == null);
        this.a = aVar;
        this.b = dVar;
    }

    protected final void f() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.onTrackSelectionsInvalidated();
        }
    }

    protected final void g(h2 h2Var) {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(h2Var);
        }
    }

    public boolean h() {
        return false;
    }

    public abstract void i(Object obj);

    public void j() {
        this.a = null;
        this.b = null;
    }

    public abstract y k(i2[] i2VarArr, l1 l1Var, d0.b bVar, e6.d0 d0Var) throws androidx.media3.exoplayer.m;

    public void l(e6.c cVar) {
    }

    public void m(g0 g0Var) {
    }
}
