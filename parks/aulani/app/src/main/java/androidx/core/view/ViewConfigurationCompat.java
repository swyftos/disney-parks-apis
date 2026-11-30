package androidx.core.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import androidx.annotation.ReplaceWith;
import androidx.core.util.Supplier;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class ViewConfigurationCompat {
    private static final int NO_FLING_MAX_VELOCITY = Integer.MIN_VALUE;
    private static final int NO_FLING_MIN_VELOCITY = Integer.MAX_VALUE;
    private static final int RESOURCE_ID_NOT_SUPPORTED = -1;
    private static final int RESOURCE_ID_SUPPORTED_BUT_NOT_FOUND = 0;
    private static final String TAG = "ViewConfigCompat";
    private static Method sGetScaledScrollFactorMethod;

    static class Api26Impl {
        private Api26Impl() {
        }

        static float getScaledHorizontalScrollFactor(ViewConfiguration r0) {
            return r0.getScaledHorizontalScrollFactor();
        }

        static float getScaledVerticalScrollFactor(ViewConfiguration r0) {
            return r0.getScaledVerticalScrollFactor();
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static int getScaledHoverSlop(ViewConfiguration r0) {
            return r0.getScaledHoverSlop();
        }

        static boolean shouldShowMenuShortcutsWhenKeyboardPresent(ViewConfiguration r0) {
            return r0.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    static class Api34Impl {
        private Api34Impl() {
        }

        static int getScaledMaximumFlingVelocity(ViewConfiguration r0, int r1, int r2, int r3) {
            return r0.getScaledMaximumFlingVelocity(r1, r2, r3);
        }

        static int getScaledMinimumFlingVelocity(ViewConfiguration r0, int r1, int r2, int r3) {
            return r0.getScaledMinimumFlingVelocity(r1, r2, r3);
        }
    }

    public static /* synthetic */ int $r8$lambda$DUnOdzWd_GMixRu8Q8mhfglZyiM(ViewConfiguration r0) {
        return r0.getScaledMinimumFlingVelocity();
    }

    public static /* synthetic */ int $r8$lambda$u_xUdJpIAAO3758SdHprtx7JUP0(ViewConfiguration r0) {
        return r0.getScaledMaximumFlingVelocity();
    }

    static {
    }

    @ReplaceWith(expression = "config.getScaledPagingTouchSlop()")
    @Deprecated
    public static int getScaledPagingTouchSlop(ViewConfiguration r0) {
        return r0.getScaledPagingTouchSlop();
    }

    @ReplaceWith(expression = "config.hasPermanentMenuKey()")
    @Deprecated
    public static boolean hasPermanentMenuKey(ViewConfiguration r0) {
        return r0.hasPermanentMenuKey();
    }

    public static float getScaledHorizontalScrollFactor(ViewConfiguration r0, Context r1) {
        return Api26Impl.getScaledHorizontalScrollFactor(r0);
    }

    public static float getScaledVerticalScrollFactor(ViewConfiguration r0, Context r1) {
        return Api26Impl.getScaledVerticalScrollFactor(r0);
    }

    private static float getLegacyScrollFactor(ViewConfiguration r3, Context r4) {
        Method r0 = sGetScaledScrollFactorMethod;
        if (r0 != null) goto L15;
    L9:
        TypedValue r5 = new TypedValue();
        if (r4.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, r5, true) == true) goto L12;
        return 0.0f;
    L12:
        return r5.getDimension(r4.getResources().getDisplayMetrics());
    L15:
        return ((Integer) r0.invoke(r3, new Object[0])).intValue();
    L8:
        Log.i(TAG, "Could not find method getScaledScrollFactor() on ViewConfiguration");
        goto L9
    }

    public static int getScaledHoverSlop(ViewConfiguration r0) {
        return Api28Impl.getScaledHoverSlop(r0);
    }

    public static boolean shouldShowMenuShortcutsWhenKeyboardPresent(ViewConfiguration r0, Context r1) {
        return Api28Impl.shouldShowMenuShortcutsWhenKeyboardPresent(r0);
    }

    public static int getScaledMinimumFlingVelocity(Context r2, final ViewConfiguration r3, int r4, int r5, int r6) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.getScaledMinimumFlingVelocity(r3, r4, r5, r6);
    L7:
        if (isInputDeviceInfoValid(r4, r5, r6) == true) goto L9;
        return Integer.MAX_VALUE;
    L9:
        Resources r7 = r2.getResources();
        int r8 = getPreApi34MinimumFlingVelocityResId(r7, r6, r5);
        Objects.requireNonNull(r3);
        return getCompatFlingVelocityThreshold(r7, r8, new ViewConfigurationCompat$$ExternalSyntheticLambda1(r3), Integer.MAX_VALUE);
    }

    public static int getScaledMaximumFlingVelocity(Context r2, final ViewConfiguration r3, int r4, int r5, int r6) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.getScaledMaximumFlingVelocity(r3, r4, r5, r6);
    L7:
        if (isInputDeviceInfoValid(r4, r5, r6) == true) goto L9;
        return Integer.MIN_VALUE;
    L9:
        Resources r7 = r2.getResources();
        int r8 = getPreApi34MaximumFlingVelocityResId(r7, r6, r5);
        Objects.requireNonNull(r3);
        return getCompatFlingVelocityThreshold(r7, r8, new ViewConfigurationCompat$$ExternalSyntheticLambda0(r3), Integer.MIN_VALUE);
    }

    private ViewConfigurationCompat() {
    }

    private static int getPreApi34MaximumFlingVelocityResId(Resources r1, int r2, int r3) {
        if (r2 == 4194304) goto L5;
        return -1;
    L5:
        if (r3 == 26) goto L7;
        return -1;
    L7:
        return getPlatformResId(r1, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
    }

    private static int getPreApi34MinimumFlingVelocityResId(Resources r1, int r2, int r3) {
        if (r2 == 4194304) goto L5;
        return -1;
    L5:
        if (r3 == 26) goto L7;
        return -1;
    L7:
        return getPlatformResId(r1, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
    }

    private static int getPlatformResId(Resources r1, String r2, String r3) {
        return r1.getIdentifier(r2, r3, "android");
    }

    private static boolean isInputDeviceInfoValid(int r0, int r1, int r2) {
        InputDevice r3 = InputDevice.getDevice(r0);
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.getMotionRange(r1, r2) == null) goto L10;
        return true;
    L10:
        return false;
    }

    private static int getCompatFlingVelocityThreshold(Resources r1, int r2, Supplier<Integer> r3, int r4) {
        if (r2 == (-1)) goto L11;
        if (r2 == 0) goto L9;
        int r5 = r1.getDimensionPixelSize(r2);
        if (r5 < 0) goto L9;
        return r5;
    L9:
        return r4;
    L11:
        return ((Integer) r3.get()).intValue();
    }
}
