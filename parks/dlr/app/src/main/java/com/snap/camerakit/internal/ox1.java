package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ox1 implements au4 {
    public final /* synthetic */ wn1 a;

    public ox1(wn1 wn1Var) {
        this.a = wn1Var;
    }

    @Override // com.snap.camerakit.internal.au4
    public final void a(boolean z) {
        wn1 wn1Var = this.a;
        wn1Var.b0.b(wn1Var.G, z);
        if (z) {
            this.a.k();
        }
    }

    @Override // com.snap.camerakit.internal.au4
    public final am1 b(am1 am1Var) {
        return am1Var;
    }

    @Override // com.snap.camerakit.internal.au4
    public final void d(lg2 lg2Var) {
        gt0.f("Channel must have been shut down", this.a.I.get());
    }

    @Override // com.snap.camerakit.internal.au4
    public final void b() {
    }

    @Override // com.snap.camerakit.internal.au4
    public final void a() throws IOException {
        gt0.f("Channel must have been shut down", this.a.I.get());
        wn1 wn1Var = this.a;
        wn1Var.J = true;
        wn1Var.j(false);
        this.a.getClass();
        wn1.i(this.a);
    }
}
