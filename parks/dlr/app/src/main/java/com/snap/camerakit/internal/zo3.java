package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zo3 implements dn4 {
    @Override // com.snap.camerakit.internal.dn4
    public final Object a(Object obj) {
        yv4 yv4Var;
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue == 0) {
            yv4Var = yv4.METHOD_UNSET;
        } else if (iIntValue == 1) {
            yv4Var = yv4.GET;
        } else if (iIntValue == 2) {
            yv4Var = yv4.POST;
        } else if (iIntValue == 3) {
            yv4Var = yv4.PUT;
        } else if (iIntValue != 4) {
            yv4Var = iIntValue != 5 ? null : yv4.PATCH;
        } else {
            yv4Var = yv4.DELETE;
        }
        return yv4Var == null ? yv4.UNRECOGNIZED : yv4Var;
    }
}
