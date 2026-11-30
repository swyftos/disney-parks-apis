package androidx.core.view;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.annotation.ReplaceWith;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class VelocityTrackerCompat {
    private static Map<VelocityTracker, VelocityTrackerFallback> sFallbackTrackers;

    private static class Api34Impl {
        private Api34Impl() {
        }

        static boolean isAxisSupported(VelocityTracker r0, int r1) {
            return r0.isAxisSupported(r1);
        }

        static float getAxisVelocity(VelocityTracker r0, int r1, int r2) {
            return r0.getAxisVelocity(r1, r2);
        }

        static float getAxisVelocity(VelocityTracker r0, int r1) {
            return r0.getAxisVelocity(r1);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface VelocityTrackableMotionEventAxis {
    }

    static {
        sFallbackTrackers = Collections.synchronizedMap(new WeakHashMap());
    }

    @ReplaceWith(expression = "tracker.getXVelocity(pointerId)")
    @Deprecated
    public static float getXVelocity(VelocityTracker r0, int r1) {
        return r0.getXVelocity(r1);
    }

    @ReplaceWith(expression = "tracker.getYVelocity(pointerId)")
    @Deprecated
    public static float getYVelocity(VelocityTracker r0, int r1) {
        return r0.getYVelocity(r1);
    }

    public static boolean isAxisSupported(VelocityTracker r2, int r3) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.isAxisSupported(r2, r3);
    L7:
        if (r3 == 26) goto L13;
        if (r3 == 0) goto L13;
        if (r3 == 1) goto L13;
        return false;
    L13:
        return true;
    }

    public static float getAxisVelocity(VelocityTracker r2, int r3) {
        if (Build.VERSION.SDK_INT >= 34) goto L5;
        if (r3 != 0) goto L10;
        return r2.getXVelocity();
    L10:
        if (r3 == 1) goto L12;
        VelocityTrackerFallback r4 = getFallbackTrackerOrNull(r2);
        if (r4 != null) goto L16;
        return 0.0f;
    L16:
        return r4.getAxisVelocity(r3);
    L12:
        return r2.getYVelocity();
    L5:
        return Api34Impl.getAxisVelocity(r2, r3);
    }

    public static float getAxisVelocity(VelocityTracker r2, int r3, int r4) {
        if (Build.VERSION.SDK_INT >= 34) goto L5;
        if (r3 != 0) goto L10;
        return r2.getXVelocity(r4);
    L10:
        if (r3 == 1) goto L12;
        return 0.0f;
    L12:
        return r2.getYVelocity(r4);
    L5:
        return Api34Impl.getAxisVelocity(r2, r3, r4);
    }

    public static void clear(VelocityTracker r0) {
        r0.clear();
        removeFallbackForTracker(r0);
    }

    public static void recycle(VelocityTracker r0) {
        r0.recycle();
        removeFallbackForTracker(r0);
    }

    public static void computeCurrentVelocity(VelocityTracker r0, int r1, float r2) {
        r0.computeCurrentVelocity(r1, r2);
        VelocityTrackerFallback r3 = getFallbackTrackerOrNull(r0);
        if (r3 == null) goto L6;
        r3.computeCurrentVelocity(r1, r2);
        return;
    }

    public static void computeCurrentVelocity(VelocityTracker r1, int r2) {
        computeCurrentVelocity(r1, r2, Float.MAX_VALUE);
    }

    public static void addMovement(VelocityTracker r2, MotionEvent r3) {
        r2.addMovement(r3);
        if (Build.VERSION.SDK_INT < 34) goto L6;
        return;
    L6:
        if (r3.getSource() == 4194304) goto L8;
        return;
    L8:
        if (sFallbackTrackers.containsKey(r2) == true) goto L10;
        sFallbackTrackers.put(r2, new VelocityTrackerFallback());
    L10:
        sFallbackTrackers.get(r2).addMovement(r3);
    }

    private static void removeFallbackForTracker(VelocityTracker r1) {
        sFallbackTrackers.remove(r1);
    }

    private static VelocityTrackerFallback getFallbackTrackerOrNull(VelocityTracker r1) {
        return sFallbackTrackers.get(r1);
    }

    private VelocityTrackerCompat() {
    }
}
