package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class WindowCompat {
    public static final int FEATURE_ACTION_BAR = 8;
    public static final int FEATURE_ACTION_BAR_OVERLAY = 9;
    public static final int FEATURE_ACTION_MODE_OVERLAY = 10;

    static class Api16Impl {
        private Api16Impl() {
        }

        static void setDecorFitsSystemWindows(Window r1, boolean r2) {
            View r3 = r1.getDecorView();
            int r0 = r3.getSystemUiVisibility();
            if (r2 == false) goto L5;
            int r4 = r0 & (-1793);
        L6:
            r3.setSystemUiVisibility(r4);
            return;
        L5:
            r4 = r0 | 1792;
            goto L6
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static <T> T requireViewById(Window r0, int r1) {
            return (T) r0.requireViewById(r1);
        }
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        static void setDecorFitsSystemWindows(Window r2, boolean r3) {
            View r0 = r2.getDecorView();
            int r1 = r0.getSystemUiVisibility();
            if (r3 == false) goto L5;
            int r4 = r1 & (-257);
        L6:
            r0.setSystemUiVisibility(r4);
            r2.setDecorFitsSystemWindows(r3);
            return;
        L5:
            r4 = r1 | 256;
            goto L6
        }
    }

    static class Api35Impl {
        private Api35Impl() {
        }

        static void setDecorFitsSystemWindows(Window r0, boolean r1) {
            r0.setDecorFitsSystemWindows(r1);
        }
    }

    private WindowCompat() {
    }

    public static <T extends View> T requireViewById(Window r0, int r1) {
        return (T) Api28Impl.requireViewById(r0, r1);
    }

    public static void setDecorFitsSystemWindows(Window r2, boolean r3) {
        if (Build.VERSION.SDK_INT < 35) goto L6;
        Api35Impl.setDecorFitsSystemWindows(r2, r3);
        return;
    L6:
        Api30Impl.setDecorFitsSystemWindows(r2, r3);
    }

    public static WindowInsetsControllerCompat getInsetsController(Window r1, View r2) {
        return new WindowInsetsControllerCompat(r1, r2);
    }

    public static void enableEdgeToEdge(Window r4) {
        Objects.requireNonNull(r4);
        r4.getDecorView();
        setDecorFitsSystemWindows(r4, false);
        r4.setStatusBarColor(0);
        r4.setNavigationBarColor(0);
        WindowManager.LayoutParams r1 = r4.getAttributes();
        if (r1.layoutInDisplayCutoutMode == 3) goto L5;
        r1.layoutInDisplayCutoutMode = 3;
        r4.setAttributes(r1);
    L5:
        r4.setStatusBarContrastEnforced(false);
        r4.setNavigationBarContrastEnforced(false);
    }
}
