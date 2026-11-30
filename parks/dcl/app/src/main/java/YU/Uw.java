package YU;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class Uw {
    public static int INZ = 3931;
    public static int XRK = 2901;
    static String nhfkeI;

    static {
        Flj(false);
    }

    public static /* synthetic */ void Flj(boolean z) {
        if (z) {
            Flj(false);
        }
        nhfkeI = J.UuL("mxvhAj\u0001N_Z\\\u0007LH\f[lGKz _T\u0013\b");
    }

    public static void vKmZji(float[] fArr) {
        Objects.requireNonNull(fArr);
        int length = fArr.length;
        if (Integer.bitCount(length) != 1) {
            throw new IllegalArgumentException(nhfkeI);
        }
        vKmZji(fArr, 0, length, new float[length]);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:138:0x00f8
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void vKmZji(float[] r12, int r13, int r14, float[] r15) {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: YU.Uw.vKmZji(float[], int, int, float[]):void");
    }
}
