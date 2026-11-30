package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ze0 implements yd1 {
    public final po3 a;
    public final po3 b;
    public final ip2 c;
    public final g56 d;
    public final pm0 e;
    public final pm0 f;

    public ze0(po3 po3Var, po3 po3Var2, ip2 ip2Var, g56 g56Var, pm0 pm0Var, pm0 pm0Var2) {
        this.a = po3Var;
        this.b = po3Var2;
        this.c = ip2Var;
        this.d = g56Var;
        this.e = pm0Var;
        this.f = pm0Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        po3 po3Var = this.a;
        po3 po3Var2 = this.b;
        cs1 cs1Var = (cs1) this.c.get();
        cs1 cs1Var2 = (cs1) this.d.get();
        ImageProcessor imageProcessor = (ImageProcessor) this.e.a;
        cs1 cs1Var3 = (cs1) this.f.a;
        vc0.j(po3Var, "lensCoreWithImageProcessor");
        vc0.j(po3Var2, "internalLensCore");
        g42 g42VarJ0 = imageProcessor != null ? bd4.j0(imageProcessor) : null;
        if (g42VarJ0 != null) {
            return g42VarJ0;
        }
        Object obj = po3Var2.get();
        vc0.i(obj, "internalLensCore.get()");
        Object obj2 = po3Var.get();
        vc0.i(obj2, "lensCoreWithImageProcessor.get()");
        return bd4.u(va1.a, (bd4) obj2, (bd4) obj).q0(new dj(cs1Var, cs1Var2, cs1Var3)).r0().B0();
    }
}
