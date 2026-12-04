package p117y;

import p098u.O;

/* JADX INFO: compiled from: CameraOrientationUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {
    public static int a(int i5, int i6, boolean z4) {
        int i7 = z4 ? ((i6 - i5) + 360) % 360 : (i6 + i5) % 360;
        if (O.h("CameraOrientationUtil")) {
            O.a("CameraOrientationUtil", String.format("getRelativeImageRotation: destRotationDegrees=%s, sourceRotationDegrees=%s, isOppositeFacing=%s, result=%s", Integer.valueOf(i5), Integer.valueOf(i6), Boolean.valueOf(z4), Integer.valueOf(i7)));
        }
        return i7;
    }

    public static int b(int i5) {
        if (i5 == 0) {
            return 0;
        }
        if (i5 == 1) {
            return 90;
        }
        if (i5 == 2) {
            return 180;
        }
        if (i5 == 3) {
            return 270;
        }
        throw new IllegalArgumentException("Unsupported surface rotation: " + i5);
    }
}
