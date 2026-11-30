package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class jo3 implements f25 {
    public final wl1 a;
    public boolean b;
    public final /* synthetic */ gf5 c;

    public jo3(gf5 gf5Var) {
        this.c = gf5Var;
        this.a = new wl1(gf5Var.c.a.a());
    }

    @Override // com.snap.camerakit.internal.f25
    public final mc3 a() {
        return this.a;
    }

    public final void b() {
        int i = this.c.e;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            throw new IllegalStateException("state: " + this.c.e);
        }
        wl1 wl1Var = this.a;
        mc3 mc3Var = wl1Var.e;
        wl1Var.e = mc3.d;
        mc3Var.a();
        mc3Var.d();
        this.c.e = 6;
    }

    @Override // com.snap.camerakit.internal.f25
    public long c2(long j, ox3 ox3Var) throws IOException {
        vc0.j(ox3Var, "sink");
        try {
            return this.c.c.c2(j, ox3Var);
        } catch (IOException e) {
            gd3 gd3Var = this.c.b;
            synchronized (gd3Var) {
                gd3Var.j = true;
                b();
                throw e;
            }
        }
    }
}
