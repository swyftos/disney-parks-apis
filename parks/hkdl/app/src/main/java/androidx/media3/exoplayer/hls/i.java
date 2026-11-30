package androidx.media3.exoplayer.hls;

import com.google.common.base.p;
import f6.d0;
import java.io.IOException;
import z6.b1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class i implements b1 {
    private final int a;
    private final m b;
    private int c = -1;

    public i(m mVar, int i) {
        this.b = mVar;
        this.a = i;
    }

    private boolean c() {
        int i = this.c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // z6.b1
    public void a() throws IOException {
        int i = this.c;
        if (i == -2) {
            throw new m6.j(this.b.q().b(this.a).a(0).o);
        }
        if (i == -1) {
            this.b.Z();
        } else if (i != -3) {
            this.b.a0(i);
        }
    }

    public void b() {
        p.d(this.c == -1);
        this.c = this.b.B(this.a);
    }

    @Override // z6.b1
    public int d(d0 d0Var, e6.f fVar, int i) {
        if (this.c == -3) {
            fVar.f(4);
            return -4;
        }
        if (c()) {
            return this.b.k0(this.c, d0Var, fVar, i);
        }
        return -3;
    }

    public void e() {
        if (this.c != -1) {
            this.b.v0(this.a);
            this.c = -1;
        }
    }

    @Override // z6.b1
    public boolean isReady() {
        if (this.c != -3) {
            return c() && this.b.U(this.c);
        }
        return true;
    }

    @Override // z6.b1
    public int k(long j) {
        if (c()) {
            return this.b.u0(this.c, j);
        }
        return 0;
    }
}
