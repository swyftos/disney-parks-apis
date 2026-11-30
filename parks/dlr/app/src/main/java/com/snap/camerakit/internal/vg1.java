package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vg1 {
    public final String a;

    public vg1(String str) {
        this.a = str;
    }

    public static vg1 a(t70 t70Var) {
        String str;
        t70Var.l(t70Var.b + 2);
        int iP = t70Var.p();
        int i = iP >> 1;
        int iP2 = ((t70Var.p() >> 3) & 31) | ((iP & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else {
            if (i != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i);
        sb.append(iP2 >= 10 ? "." : ".0");
        sb.append(iP2);
        return new vg1(sb.toString());
    }
}
