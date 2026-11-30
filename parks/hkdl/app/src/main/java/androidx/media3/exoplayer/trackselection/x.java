package androidx.media3.exoplayer.trackselection;

import androidx.media3.exoplayer.h2;
import androidx.media3.exoplayer.i2;
import x5.g0;
import z6.d0;
import z6.l1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class x {
    private a a;
    private androidx.media3.exoplayer.upstream.d b;

    public interface a {
        default void b(h2 h2Var) {
        }

        void c();
    }

    protected final androidx.media3.exoplayer.upstream.d a() {
        return (androidx.media3.exoplayer.upstream.d) com.google.common.base.p.s(this.b);
    }

    public g0 c() {
        return g0.J;
    }

    public i2.a d() {
        return null;
    }

    public void e(a aVar, androidx.media3.exoplayer.upstream.d dVar) {
        com.google.common.base.p.y(this.a == null);
        this.a = aVar;
        this.b = dVar;
    }

    protected final void f() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.c();
        }
    }

    protected final void g(h2 h2Var) {
        a aVar = this.a;
        if (aVar != null) {
            aVar.b(h2Var);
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

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    public abstract y k(i2[] i2VarArr, l1 l1Var, d0.b bVar, x5.d0 d0Var);

    public void l(x5.c cVar) {
    }

    public void m(g0 g0Var) {
    }
}
