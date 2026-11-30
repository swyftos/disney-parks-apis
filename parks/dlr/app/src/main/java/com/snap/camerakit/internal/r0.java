package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r0 implements yd1 {
    public final yd1 a;
    public final z1 b;
    public final pm0 c;

    public r0(yd1 yd1Var, z1 z1Var, pm0 pm0Var) {
        this.a = yd1Var;
        this.b = z1Var;
        this.c = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        yq5 yq5Var = (yq5) this.b.get();
        cs1 cs1Var = (cs1) this.c.a;
        vc0.j(bd4Var, "lensCore");
        if (cs1Var == null) {
            return d30.a;
        }
        a5 a5Var = new a5(new l2("ProfilingEventReporters"), yq5Var.a);
        a aVar = a.a;
        List<d03> listC = ss5.c(new qn5(bd4Var, cs1Var, aVar), new j90(bd4Var, a5Var, cs1Var, aVar));
        ArrayList arrayList = new ArrayList(listC.size());
        for (d03 d03Var : listC) {
            vc0.j(d03Var, "attachable");
            arrayList.add(new un0(d03Var));
        }
        return wy4.r(arrayList);
    }
}
