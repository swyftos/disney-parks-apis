package androidx.media3.exoplayer;

import M0.C1466a;
import M0.InterfaceC1468c;

/* JADX INFO: renamed from: androidx.media3.exoplayer.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultMediaClock.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2348g implements Q0.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q0.s f20080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f20081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p0 f20082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Q0.o f20083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f20084e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f20085f;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.g$a */
    /* JADX INFO: compiled from: DefaultMediaClock.java */
    public interface a {
        void Q(J0.z zVar);
    }

    public C2348g(a aVar, InterfaceC1468c interfaceC1468c) {
        this.f20081b = aVar;
        this.f20080a = new Q0.s(interfaceC1468c);
    }

    private boolean d(boolean z10) {
        p0 p0Var = this.f20082c;
        if (p0Var == null || p0Var.d()) {
            return true;
        }
        if (z10 && this.f20082c.getState() != 2) {
            return true;
        }
        if (this.f20082c.e()) {
            return false;
        }
        return z10 || this.f20082c.l();
    }

    private void h(boolean z10) {
        if (d(z10)) {
            this.f20084e = true;
            if (this.f20085f) {
                this.f20080a.b();
                return;
            }
            return;
        }
        Q0.o oVar = (Q0.o) C1466a.e(this.f20083d);
        long jM = oVar.M();
        if (this.f20084e) {
            if (jM < this.f20080a.M()) {
                this.f20080a.c();
                return;
            } else {
                this.f20084e = false;
                if (this.f20085f) {
                    this.f20080a.b();
                }
            }
        }
        this.f20080a.a(jM);
        J0.z zVarP = oVar.p();
        if (zVarP.equals(this.f20080a.p())) {
            return;
        }
        this.f20080a.n(zVarP);
        this.f20081b.Q(zVarP);
    }

    @Override // Q0.o
    public long M() {
        return this.f20084e ? this.f20080a.M() : ((Q0.o) C1466a.e(this.f20083d)).M();
    }

    public void a(p0 p0Var) {
        if (p0Var == this.f20082c) {
            this.f20083d = null;
            this.f20082c = null;
            this.f20084e = true;
        }
    }

    public void b(p0 p0Var) throws ExoPlaybackException {
        Q0.o oVar;
        Q0.o oVarS = p0Var.S();
        if (oVarS == null || oVarS == (oVar = this.f20083d)) {
            return;
        }
        if (oVar != null) {
            throw ExoPlaybackException.d(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f20083d = oVarS;
        this.f20082c = p0Var;
        oVarS.n(this.f20080a.p());
    }

    public void c(long j10) {
        this.f20080a.a(j10);
    }

    public void e() {
        this.f20085f = true;
        this.f20080a.b();
    }

    public void f() {
        this.f20085f = false;
        this.f20080a.c();
    }

    public long g(boolean z10) {
        h(z10);
        return M();
    }

    @Override // Q0.o
    public void n(J0.z zVar) {
        Q0.o oVar = this.f20083d;
        if (oVar != null) {
            oVar.n(zVar);
            zVar = this.f20083d.p();
        }
        this.f20080a.n(zVar);
    }

    @Override // Q0.o
    public J0.z p() {
        Q0.o oVar = this.f20083d;
        return oVar != null ? oVar.p() : this.f20080a.p();
    }

    @Override // Q0.o
    public boolean z() {
        return this.f20084e ? this.f20080a.z() : ((Q0.o) C1466a.e(this.f20083d)).z();
    }
}
