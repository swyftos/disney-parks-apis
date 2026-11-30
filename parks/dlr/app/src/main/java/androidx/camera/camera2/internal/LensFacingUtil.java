package androidx.camera.camera2.internal;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class LensFacingUtil {
    private LensFacingUtil() {
    }

    public static int getCameraSelectorLensFacing(int i6) {
        if (i6 == 0) {
            return 0;
        }
        if (i6 == 1) {
            return 1;
        }
        if (i6 == 2) {
            return 2;
        }
        throw new IllegalArgumentException("The given lens facing integer: " + i6 + " can not be recognized.");
    }

    public static int getLensFacingInt(int i6) {
        if (i6 == 0) {
            return 0;
        }
        if (i6 == 1) {
            return 1;
        }
        if (i6 == 2) {
            return 2;
        }
        throw new IllegalArgumentException("The given lens facing: " + i6 + " can not be recognized.");
    }
}
