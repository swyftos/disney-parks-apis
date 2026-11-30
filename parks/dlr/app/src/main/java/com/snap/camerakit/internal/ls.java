package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ls {
    public static yh a(t70 t70Var) throws z11 {
        c(1, t70Var, false);
        int iE = t70Var.e();
        if (iE < 0) {
            throw new IllegalStateException(ue5.a(iE, "Top bit not zero: "));
        }
        int iP = t70Var.p();
        int iE2 = t70Var.e();
        if (iE2 < 0) {
            throw new IllegalStateException(ue5.a(iE2, "Top bit not zero: "));
        }
        int iE3 = t70Var.e();
        int i = iE3 <= 0 ? -1 : iE3;
        int iE4 = t70Var.e();
        int i2 = iE4 <= 0 ? -1 : iE4;
        t70Var.e();
        int iP2 = t70Var.p();
        int iPow = (int) Math.pow(2.0d, iP2 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iP2 & n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER) >> 4);
        t70Var.p();
        return new yh(iP, iE2, i, i2, iPow, iPow2, Arrays.copyOf(t70Var.a, t70Var.c));
    }

    public static cb6 b(t70 t70Var, boolean z, boolean z2) throws z11 {
        if (z) {
            c(3, t70Var, false);
        }
        t70Var.b((int) t70Var.i(), ox0.b);
        long jI = t70Var.i();
        String[] strArr = new String[(int) jI];
        for (int i = 0; i < jI; i++) {
            strArr[i] = t70Var.b((int) t70Var.i(), ox0.b);
        }
        if (z2 && (t70Var.p() & 1) == 0) {
            throw new z11("framing bit expected to be set", null, true, 1);
        }
        return new cb6(strArr);
    }

    public static boolean c(int i, t70 t70Var, boolean z) throws z11 {
        if (t70Var.c - t70Var.b < 7) {
            if (z) {
                return false;
            }
            throw new z11("too short header: " + (t70Var.c - t70Var.b), null, true, 1);
        }
        if (t70Var.p() != i) {
            if (z) {
                return false;
            }
            throw new z11("expected header type " + Integer.toHexString(i), null, true, 1);
        }
        if (t70Var.p() == 118 && t70Var.p() == 111 && t70Var.p() == 114 && t70Var.p() == 98 && t70Var.p() == 105 && t70Var.p() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw new z11("expected characters 'vorbis'", null, true, 1);
    }
}
