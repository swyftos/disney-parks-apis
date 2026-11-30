package z7;

import com.google.common.base.p;
import e7.m0;
import e7.q;
import e7.r;
import e7.s;
import e7.u0;
import e7.v;
import java.io.IOException;
import x5.w;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d implements q {
    public static final v d = new v() { // from class: z7.c
        @Override // e7.v
        public final q[] e() {
            return d.g();
        }
    };
    private s a;
    private i b;
    private boolean c;

    public static /* synthetic */ q[] g() {
        return new q[]{new d()};
    }

    private static e0 h(e0 e0Var) {
        e0Var.f0(0);
        return e0Var;
    }

    private boolean i(r rVar) throws IOException {
        f fVar = new f();
        if (fVar.a(rVar, true) && (fVar.b & 2) == 2) {
            int iMin = Math.min(fVar.i, 8);
            e0 e0Var = new e0(iMin);
            rVar.f(e0Var.f(), 0, iMin);
            if (b.p(h(e0Var))) {
                this.b = new b();
            } else if (j.r(h(e0Var))) {
                this.b = new j();
            } else if (h.o(h(e0Var))) {
                this.b = new h();
            }
            return true;
        }
        return false;
    }

    @Override // e7.q
    public void a(long j, long j2) {
        i iVar = this.b;
        if (iVar != null) {
            iVar.m(j, j2);
        }
    }

    @Override // e7.q
    public void b(s sVar) {
        this.a = sVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // e7.q
    public int c(r rVar, m0 m0Var) throws w, IOException {
        p.s(this.a);
        if (this.b == null) {
            if (!i(rVar)) {
                throw w.a("Failed to determine bitstream type", (Throwable) null);
            }
            rVar.i();
        }
        if (!this.c) {
            u0 u0VarD = this.a.d(0, 1);
            this.a.p();
            this.b.d(this.a, u0VarD);
            this.c = true;
        }
        return this.b.g(rVar, m0Var);
    }

    @Override // e7.q
    public boolean f(r rVar) throws IOException {
        try {
            return i(rVar);
        } catch (w unused) {
            return false;
        }
    }

    @Override // e7.q
    public void release() {
    }
}
