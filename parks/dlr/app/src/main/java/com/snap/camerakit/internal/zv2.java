package com.snap.camerakit.internal;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zv2 implements pq2 {
    public final /* synthetic */ com.snap.camerakit.e.a a;

    public zv2(com.snap.camerakit.e.a aVar) {
        this.a = aVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        LinkedHashSet linkedHashSet;
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        qy2 qy2Var = (qy2) y56Var.a;
        mm2 mm2Var = (mm2) y56Var.b;
        vc0.i(mm2Var, "request");
        Set set = ux4.a;
        if (!(mm2Var instanceof j22) || !(((j22) mm2Var).b instanceof q8)) {
            return lt5.a;
        }
        f81 f81VarA = mm2Var.a();
        vc0.g(f81VarA, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.ClientInterfaceProcessor.InterfaceControl.MediaPicker");
        com.snap.camerakit.e.a aVar = this.a;
        switch (xn4.a[((q8) f81VarA).a.ordinal()]) {
            case 1:
                linkedHashSet = (LinkedHashSet) me2.f(new com.snap.camerakit.e.a.a.a.b.a[]{com.snap.camerakit.e.a.a.a.b.a.a}, new LinkedHashSet(i45.a(1)));
                break;
            case 2:
                linkedHashSet = (LinkedHashSet) me2.f(new com.snap.camerakit.e.a.a.a.b.b[]{com.snap.camerakit.e.a.a.a.b.b.a}, new LinkedHashSet(i45.a(1)));
                break;
            case 3:
                throw new IllegalStateException("IMAGES_WITH_MULTIPLE_FACES is not supported");
            case 4:
                linkedHashSet = (LinkedHashSet) me2.f(new com.snap.camerakit.e.a.a.a[]{com.snap.camerakit.e.a.a.a.c.a.a, com.snap.camerakit.e.a.a.a.b.b.a}, new LinkedHashSet(i45.a(2)));
                break;
            case 5:
                linkedHashSet = (LinkedHashSet) me2.f(new com.snap.camerakit.e.a.a.a.c.a[]{com.snap.camerakit.e.a.a.a.c.a.a}, new LinkedHashSet(i45.a(1)));
                break;
            case 6:
                linkedHashSet = (LinkedHashSet) me2.f(new com.snap.camerakit.e.a.a.a[]{com.snap.camerakit.e.a.a.a.a.a, com.snap.camerakit.e.a.a.a.c.a.a, com.snap.camerakit.e.a.a.a.b.a.a}, new LinkedHashSet(i45.a(3)));
                break;
            default:
                throw new vh3();
        }
        return ux4.c(aVar, new com.snap.camerakit.e.a.a.c(linkedHashSet)).x0(new pl2(qy2Var));
    }
}
