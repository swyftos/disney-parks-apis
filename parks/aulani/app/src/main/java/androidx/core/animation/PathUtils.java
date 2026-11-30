package androidx.core.animation;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
class PathUtils {
    private static final float EPSILON = 1.0E-4f;
    private static final int MAX_NUM_POINTS = 100;
    private static final int NUM_COMPONENTS = 3;

    private PathUtils() {
    }

    static float[] createKeyFrameData(Path path, float f) {
        return path.approximate(f);
    }

    private static boolean twoPointsOnTheSameLinePath(float[] fArr, float[] fArr2, float f, float f2, float f3, float f4) {
        return Math.abs(fArr[0] - fArr2[0]) <= EPSILON && Math.abs(fArr[1] - fArr2[1]) <= EPSILON && Math.abs(((f - f3) * fArr[1]) - ((f2 - f4) * fArr[0])) < EPSILON;
    }

    private static void addDataEntry(List<Float> list, float f, float f2, float f3) {
        list.add(Float.valueOf(f));
        list.add(Float.valueOf(f2));
        list.add(Float.valueOf(f3));
    }
}
