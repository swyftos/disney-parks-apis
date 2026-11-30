package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h70 implements pq2 {
    public final /* synthetic */ y52 a;
    public final /* synthetic */ r36 b;

    public h70(y52 y52Var, r36 r36Var) {
        this.a = y52Var;
        this.b = r36Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        mm2 mm2Var = (mm2) obj;
        vc0.j(mm2Var, "request");
        y52 y52Var = this.a;
        r36 r36Var = this.b;
        y52Var.getClass();
        f81 f81VarA = mm2Var.a();
        vc0.g(f81VarA, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.ClientInterfaceProcessor.InterfaceControl.MediaPicker");
        yb6 yb6Var = ((q8) f81VarA).a;
        List list = r36Var.c ? r36Var.j : y7.a;
        if (!(mm2Var instanceof hc2 ? true : mm2Var instanceof j22)) {
            if (mm2Var instanceof gs1) {
                return of5.a;
            }
            throw new vh3();
        }
        switch (pb5.a[yb6Var.ordinal()]) {
            case 1:
                return new j96(mm2Var.b(), list);
            case 2:
                return new rq(mm2Var.b(), list);
            case 3:
                return new b6(mm2Var.b(), list);
            case 4:
                return new cg(mm2Var.b(), list);
            case 5:
                return new a10(mm2Var.b(), list);
            case 6:
                return new hb0(mm2Var.b(), list);
            default:
                throw new vh3();
        }
    }
}
