package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gb4 implements pq2 {
    public static final gb4 a = new gb4();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        xh xhVar = (xh) obj;
        vc0.j(xhVar, "it");
        if (xhVar instanceof bb6) {
            return ((bb6) xhVar).a;
        }
        if (xhVar.equals(j16.a)) {
            return ae2.G(Float.valueOf(0.0f));
        }
        if (xhVar.equals(t7.a)) {
            return ae2.G(Float.valueOf(1.0f));
        }
        throw new vh3();
    }
}
