package com.snap.camerakit.internal;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qq3 implements pq2 {
    public final /* synthetic */ sp5 a;

    public qq3(sp5 sp5Var) {
        this.a = sp5Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        LinkedHashSet linkedHashSet;
        com.snap.camerakit.e.a aVar = (com.snap.camerakit.e.a) obj;
        vc0.j(aVar, "input");
        sp5 sp5Var = this.a;
        Set set = ux4.a;
        if (sp5Var instanceof yo3) {
            linkedHashSet = (LinkedHashSet) me2.f(new com.snap.camerakit.e.a.a.a.b.a[]{com.snap.camerakit.e.a.a.a.b.a.a}, new LinkedHashSet(i45.a(1)));
        } else if (sp5Var instanceof cm4) {
            linkedHashSet = (LinkedHashSet) me2.f(new com.snap.camerakit.e.a.a.a.b.b[]{com.snap.camerakit.e.a.a.a.b.b.a}, new LinkedHashSet(i45.a(1)));
        } else if (sp5Var instanceof y55) {
            linkedHashSet = (LinkedHashSet) me2.f(new com.snap.camerakit.e.a.a.a[]{com.snap.camerakit.e.a.a.a.c.a.a, com.snap.camerakit.e.a.a.a.b.b.a}, new LinkedHashSet(i45.a(2)));
        } else {
            linkedHashSet = sp5Var instanceof vf5 ? (LinkedHashSet) me2.f(new com.snap.camerakit.e.a.a.a.c.a[]{com.snap.camerakit.e.a.a.a.c.a.a}, new LinkedHashSet(i45.a(1))) : (LinkedHashSet) me2.f(new com.snap.camerakit.e.a.a.a[]{com.snap.camerakit.e.a.a.a.a.a, com.snap.camerakit.e.a.a.a.c.a.a, com.snap.camerakit.e.a.a.a.b.a.a}, new LinkedHashSet(i45.a(3)));
        }
        return ux4.c(aVar, new com.snap.camerakit.e.a.a.b(linkedHashSet)).v0(new cg3(this.a));
    }
}
