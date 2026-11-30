package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p63 implements pq2 {
    public static final p63 a = new p63();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        qk2 qk2Var = (qk2) y56Var.a;
        Boolean bool = (Boolean) y56Var.b;
        if (!(qk2Var instanceof ra2)) {
            return qk2Var;
        }
        vc0.i(bool, "recording");
        return bool.booleanValue() ? p02.a : qk2Var;
    }
}
