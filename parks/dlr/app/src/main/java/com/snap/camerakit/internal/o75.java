package com.snap.camerakit.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class o75 {
    public static final tk a(ArrayList arrayList) {
        final et4 et4Var = new et4(new lx4(arrayList));
        return ae2.e(new f72() { // from class: com.snap.camerakit.internal.n75
            @Override // com.snap.camerakit.internal.f72
            public final Object get() {
                return o75.b(et4Var);
            }
        });
    }

    public static final mx3 b(sc2 sc2Var) {
        vc0.j(sc2Var, "$progress");
        return (mx3) sc2Var.getValue();
    }
}
