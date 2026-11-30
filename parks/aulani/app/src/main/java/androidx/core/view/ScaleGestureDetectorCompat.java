package androidx.core.view;

import android.view.ScaleGestureDetector;
import androidx.annotation.ReplaceWith;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class ScaleGestureDetectorCompat {
    private ScaleGestureDetectorCompat() {
    }

    @Deprecated
    public static void setQuickScaleEnabled(Object r0, boolean r1) {
        setQuickScaleEnabled((ScaleGestureDetector) r0, r1);
    }

    @ReplaceWith(expression = "scaleGestureDetector.setQuickScaleEnabled(enabled)")
    @Deprecated
    public static void setQuickScaleEnabled(ScaleGestureDetector r0, boolean r1) {
        r0.setQuickScaleEnabled(r1);
    }

    @Deprecated
    public static boolean isQuickScaleEnabled(Object r0) {
        return isQuickScaleEnabled((ScaleGestureDetector) r0);
    }

    @ReplaceWith(expression = "scaleGestureDetector.isQuickScaleEnabled()")
    @Deprecated
    public static boolean isQuickScaleEnabled(ScaleGestureDetector r0) {
        return r0.isQuickScaleEnabled();
    }
}
