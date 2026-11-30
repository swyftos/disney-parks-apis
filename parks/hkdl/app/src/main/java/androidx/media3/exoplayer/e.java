package androidx.media3.exoplayer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class e implements f6.f0 {
    private final f6.m0 a;
    private final a b;
    private h2 c;
    private f6.f0 d;
    private boolean e = true;
    private boolean f;

    public interface a {
        void onPlaybackParametersChanged(x5.y yVar);
    }

    public e(a aVar, z5.i iVar) {
        this.b = aVar;
        this.a = new f6.m0(iVar);
    }

    private boolean f(boolean z) {
        h2 h2Var = this.c;
        if (h2Var == null || h2Var.isEnded()) {
            return true;
        }
        if (z && this.c.getState() != 2) {
            return true;
        }
        if (this.c.isReady()) {
            return false;
        }
        return z || this.c.f();
    }

    private void l(boolean z) {
        if (f(z)) {
            this.e = true;
            if (this.f) {
                this.a.d();
                return;
            }
            return;
        }
        f6.f0 f0Var = (f6.f0) com.google.common.base.p.s(this.d);
        long jH = f0Var.h();
        if (this.e) {
            if (jH < this.a.h()) {
                this.a.e();
                return;
            } else {
                this.e = false;
                if (this.f) {
                    this.a.d();
                }
            }
        }
        this.a.a(jH);
        x5.y yVarC = f0Var.c();
        if (yVarC.equals(this.a.c())) {
            return;
        }
        this.a.b(yVarC);
        this.b.onPlaybackParametersChanged(yVarC);
    }

    public void a(h2 h2Var) {
        if (h2Var == this.c) {
            this.d = null;
            this.c = null;
            this.e = true;
        }
    }

    @Override // f6.f0
    public void b(x5.y yVar) {
        f6.f0 f0Var = this.d;
        if (f0Var != null) {
            f0Var.b(yVar);
            yVar = this.d.c();
        }
        this.a.b(yVar);
    }

    @Override // f6.f0
    public x5.y c() {
        f6.f0 f0Var = this.d;
        return f0Var != null ? f0Var.c() : this.a.c();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    public void d(h2 h2Var) throws x5.x {
        f6.f0 f0Var;
        f6.f0 f0VarX = h2Var.x();
        if (f0VarX == null || f0VarX == (f0Var = this.d)) {
            return;
        }
        if (f0Var != null) {
            throw m.f(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.d = f0VarX;
        this.c = h2Var;
        f0VarX.b(this.a.c());
    }

    public void e(long j) {
        this.a.a(j);
    }

    public void g() {
        this.f = true;
        this.a.d();
    }

    @Override // f6.f0
    public long h() {
        return this.e ? this.a.h() : ((f6.f0) com.google.common.base.p.s(this.d)).h();
    }

    public void i() {
        this.f = false;
        this.a.e();
    }

    public long j(boolean z) {
        l(z);
        return h();
    }

    @Override // f6.f0
    public boolean k() {
        return this.e ? this.a.k() : ((f6.f0) com.google.common.base.p.s(this.d)).k();
    }
}
