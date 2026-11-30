package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ej implements gj4 {
    public final /* synthetic */ rt a;

    public ej(rt rtVar) {
        this.a = rtVar;
    }

    @Override // com.snap.camerakit.internal.c74
    public final void I(boolean z) {
    }

    @Override // com.snap.camerakit.internal.c74
    public final void K(int i, boolean z) {
        if (i != 3) {
            if (i == 4 && this.a.e != 4 && this.a.a.t() == 0) {
                this.a.f++;
            }
        } else if (this.a.d == 0) {
            rt rtVar = this.a;
            le2 le2Var = rtVar.a;
            le2Var.v();
            rtVar.d = le2Var.d.O();
        }
        this.a.e = i;
    }

    @Override // com.snap.camerakit.internal.c74
    public final void M(ps2 ps2Var, int i) {
        vc0.j(ps2Var, "timeline");
    }

    @Override // com.snap.camerakit.internal.gj4
    public final void a() {
        this.a.i = true;
    }

    @Override // com.snap.camerakit.internal.c74
    public final void b() {
    }

    @Override // com.snap.camerakit.internal.c74
    public final void c(int i) {
    }

    @Override // com.snap.camerakit.internal.c74
    public final void d(int i) {
    }

    @Override // com.snap.camerakit.internal.gj4
    public final void i(in4 in4Var) {
        vc0.j(in4Var, "size");
        this.a.g = in4Var.a;
        this.a.h = in4Var.b;
    }

    @Override // com.snap.camerakit.internal.c74
    public final void m(hb3 hb3Var) {
        vc0.j(hb3Var, "playbackParameters");
    }

    @Override // com.snap.camerakit.internal.c74
    public final void r(ct2 ct2Var, by3 by3Var) {
        vc0.j(ct2Var, "trackGroups");
        vc0.j(by3Var, "trackSelections");
    }

    @Override // com.snap.camerakit.internal.c74
    public final void s(lr2 lr2Var) {
        vc0.j(lr2Var, "error");
        fu0.a.d("ExoPlayerVideoStream", lr2Var, "onPlayerError:", new Object[0]);
    }

    @Override // com.snap.camerakit.internal.c74
    public final void b(int i) {
        if (i == 0 && this.a.a.t() == 2) {
            this.a.f++;
        }
    }
}
