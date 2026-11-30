package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class u0 {

    static class a {
        static float a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }

        static float b(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }
    }

    static class b {
        static boolean a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    static class c {
        static int a(ViewConfiguration viewConfiguration, int i6, int i7, int i8) {
            return viewConfiguration.getScaledMaximumFlingVelocity(i6, i7, i8);
        }

        static int b(ViewConfiguration viewConfiguration, int i6, int i7, int i8) {
            return viewConfiguration.getScaledMinimumFlingVelocity(i6, i7, i8);
        }
    }

    private static int a(Resources resources, int i6, x4.l<Integer> lVar, int i7) {
        int dimensionPixelSize;
        if (i6 != -1) {
            return (i6 == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i6)) < 0) ? i7 : dimensionPixelSize;
        }
        return lVar.get().intValue();
    }

    private static int b(Resources resources, String str, String str2) {
        return resources.getIdentifier(str, str2, "android");
    }

    private static int c(Resources resources, int i6, int i7) {
        if (i6 == 4194304 && i7 == 26) {
            return b(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    private static int d(Resources resources, int i6, int i7) {
        if (i6 == 4194304 && i7 == 26) {
            return b(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    public static float e(ViewConfiguration viewConfiguration, Context context) {
        return a.a(viewConfiguration);
    }

    public static int f(Context context, final ViewConfiguration viewConfiguration, int i6, int i7, int i8) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c.a(viewConfiguration, i6, i7, i8);
        }
        if (!i(i6, i7, i8)) {
            return androidx.customview.widget.a.INVALID_ID;
        }
        Resources resources = context.getResources();
        int iC = c(resources, i8, i7);
        Objects.requireNonNull(viewConfiguration);
        return a(resources, iC, new x4.l() { // from class: androidx.core.view.s0
            @Override // x4.l
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
            }
        }, androidx.customview.widget.a.INVALID_ID);
    }

    public static int g(Context context, final ViewConfiguration viewConfiguration, int i6, int i7, int i8) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c.b(viewConfiguration, i6, i7, i8);
        }
        if (!i(i6, i7, i8)) {
            return Integer.MAX_VALUE;
        }
        Resources resources = context.getResources();
        int iD = d(resources, i8, i7);
        Objects.requireNonNull(viewConfiguration);
        return a(resources, iD, new x4.l() { // from class: androidx.core.view.t0
            @Override // x4.l
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
            }
        }, Integer.MAX_VALUE);
    }

    public static float h(ViewConfiguration viewConfiguration, Context context) {
        return a.b(viewConfiguration);
    }

    private static boolean i(int i6, int i7, int i8) {
        InputDevice device = InputDevice.getDevice(i6);
        return (device == null || device.getMotionRange(i7, i8) == null) ? false : true;
    }

    public static boolean j(ViewConfiguration viewConfiguration, Context context) {
        return b.a(viewConfiguration);
    }
}
