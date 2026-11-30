package e8;

import e6.w;
import h6.c0;
import j7.m0;
import j7.q;
import j7.r;
import j7.s;
import j7.u0;
import j7.v;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public class d implements q {
    public static final v d = new v() { // from class: e8.c
        @Override // j7.v
        public final q[] createExtractors() {
            return d.a();
        }
    };
    private s a;
    private i b;
    private boolean c;

    public static /* synthetic */ q[] a() {
        return new q[]{new d()};
    }

    private static c0 g(c0 c0Var) {
        c0Var.f0(0);
        return c0Var;
    }

    private boolean h(r rVar) throws IOException {
        f fVar = new f();
        if (fVar.a(rVar, true) && (fVar.b & 2) == 2) {
            int iMin = Math.min(fVar.i, 8);
            c0 c0Var = new c0(iMin);
            rVar.peekFully(c0Var.f(), 0, iMin);
            if (b.p(g(c0Var))) {
                this.b = new b();
            } else if (j.r(g(c0Var))) {
                this.b = new j();
            } else if (h.o(g(c0Var))) {
                this.b = new h();
            }
            return true;
        }
        return false;
    }

    @Override // j7.q
    public void b(s sVar) {
        this.a = sVar;
    }

    @Override // j7.q
    public int e(r rVar, m0 m0Var) throws IOException {
        com.google.common.base.s.s(this.a);
        if (this.b == null) {
            if (!h(rVar)) {
                throw w.a("Failed to determine bitstream type", null);
            }
            rVar.resetPeekPosition();
        }
        if (!this.c) {
            u0 u0VarTrack = this.a.track(0, 1);
            this.a.endTracks();
            this.b.d(this.a, u0VarTrack);
            this.c = true;
        }
        return this.b.g(rVar, m0Var);
    }

    @Override // j7.q
    public boolean f(r rVar) throws IOException {
        try {
            return h(rVar);
        } catch (w unused) {
            return false;
        }
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        i iVar = this.b;
        if (iVar != null) {
            iVar.m(j, j2);
        }
    }
}
