package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gc implements pq2 {
    public static final gc a = new gc();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        com.snap.camerakit.c.a.c cVar = (com.snap.camerakit.c.a.c) obj;
        vc0.j(cVar, "result");
        if (cVar.equals(com.snap.camerakit.c.a.c.c.a)) {
            return lt5.a;
        }
        if (cVar.equals(com.snap.camerakit.c.a.c.a.a)) {
            return bd4.j0(Boolean.TRUE);
        }
        if (cVar.equals(com.snap.camerakit.c.a.c.b.a)) {
            return bd4.j0(Boolean.FALSE);
        }
        throw new vh3();
    }
}
