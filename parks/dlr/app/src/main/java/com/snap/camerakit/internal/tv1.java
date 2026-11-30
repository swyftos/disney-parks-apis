package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tv1 implements pq2 {
    public static final tv1 a = new tv1();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        androidx.lifecycle.u.a aVar = (androidx.lifecycle.u.a) obj;
        vc0.j(aVar, "event");
        switch (vl1.a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return bd4.j0(Boolean.TRUE);
            case 4:
            case 5:
            case 6:
                return bd4.j0(Boolean.FALSE);
            case 7:
                return lt5.a;
            default:
                throw new vh3();
        }
    }
}
