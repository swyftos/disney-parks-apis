package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class md1 implements pq2 {
    public static final md1 a = new md1();

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        boolean z;
        jh5 jh5Var = (jh5) obj;
        vc0.j(jh5Var, "openedContent");
        gr grVar = jh5Var.b;
        if (grVar != ea4.a) {
            jh5Var.d.a();
            z = jh5Var.a.j() == 1;
        }
        return new k1(grVar, z, jh5Var);
    }
}
