package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k85 implements dn4 {
    @Override // com.snap.camerakit.internal.dn4
    public final Object a(Object obj) {
        fs5 fs5Var;
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue != 0) {
            fs5Var = iIntValue != 1 ? null : fs5.EXPERIMENTAL;
        } else {
            fs5Var = fs5.NONE;
        }
        return fs5Var == null ? fs5.UNRECOGNIZED : fs5Var;
    }
}
