package androidx.media3.exoplayer;

import N0.C0574a;
import N0.InterfaceC0576c;

/* JADX INFO: renamed from: androidx.media3.exoplayer.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultMediaClock.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0875g implements R0.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R0.s f10728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f10729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p0 f10730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private R0.o f10731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10732e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10733f;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.g$a */
    /* JADX INFO: compiled from: DefaultMediaClock.java */
    public interface a {
        void s(K0.z zVar);
    }

    public C0875g(a aVar, InterfaceC0576c interfaceC0576c) {
        this.f10729b = aVar;
        this.f10728a = new R0.s(interfaceC0576c);
    }

    private boolean d(boolean z4) {
        p0 p0Var = this.f10730c;
        if (p0Var == null || p0Var.d()) {
            return true;
        }
        if (z4 && this.f10730c.getState() != 2) {
            return true;
        }
        if (this.f10730c.e()) {
            return false;
        }
        return z4 || this.f10730c.l();
    }

    private void h(boolean z4) {
        if (d(z4)) {
            this.f10732e = true;
            if (this.f10733f) {
                this.f10728a.b();
                return;
            }
            return;
        }
        R0.o oVar = (R0.o) C0574a.e(this.f10731d);
        long jL = oVar.L();
        if (this.f10732e) {
            if (jL < this.f10728a.L()) {
                this.f10728a.c();
                return;
            } else {
                this.f10732e = false;
                if (this.f10733f) {
                    this.f10728a.b();
                }
            }
        }
        this.f10728a.a(jL);
        K0.z zVarO = oVar.o();
        if (zVarO.equals(this.f10728a.o())) {
            return;
        }
        this.f10728a.z(zVarO);
        this.f10729b.s(zVarO);
    }

    @Override // R0.o
    public long L() {
        return this.f10732e ? this.f10728a.L() : ((R0.o) C0574a.e(this.f10731d)).L();
    }

    public void a(p0 p0Var) {
        if (p0Var == this.f10730c) {
            this.f10731d = null;
            this.f10730c = null;
            this.f10732e = true;
        }
    }

    public void b(p0 p0Var) throws ExoPlaybackException {
        R0.o oVar;
        R0.o oVarS = p0Var.S();
        if (oVarS == null || oVarS == (oVar = this.f10731d)) {
            return;
        }
        if (oVar != null) {
            throw ExoPlaybackException.d(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f10731d = oVarS;
        this.f10730c = p0Var;
        oVarS.z(this.f10728a.o());
    }

    public void c(long j5) {
        this.f10728a.a(j5);
    }

    public void e() {
        this.f10733f = true;
        this.f10728a.b();
    }

    public void f() {
        this.f10733f = false;
        this.f10728a.c();
    }

    public long g(boolean z4) {
        h(z4);
        return L();
    }

    @Override // R0.o
    public K0.z o() {
        R0.o oVar = this.f10731d;
        return oVar != null ? oVar.o() : this.f10728a.o();
    }

    @Override // R0.o
    public boolean x() {
        return this.f10732e ? this.f10728a.x() : ((R0.o) C0574a.e(this.f10731d)).x();
    }

    @Override // R0.o
    public void z(K0.z zVar) {
        R0.o oVar = this.f10731d;
        if (oVar != null) {
            oVar.z(zVar);
            zVar = this.f10731d.o();
        }
        this.f10728a.z(zVar);
    }
}
