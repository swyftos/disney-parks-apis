package androidx.appcompat.widget;

import android.graphics.Insets;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class ViewUtils {
    static final boolean SDK_LEVEL_SUPPORTS_AUTOSIZE = false;
    private static final String TAG = "ViewUtils";
    private static Method sComputeFitSystemWindowsMethod;
    private static boolean sInitComputeFitSystemWindowsMethod;

    static class Api29Impl {
        private Api29Impl() {
        }

        static void computeFitSystemWindows(View r2, Rect r3, Rect r4) {
            Insets r5 = r2.computeSystemWindowInsets(new WindowInsets.Builder().setSystemWindowInsets(Insets.of(r3)).build(), r4).getSystemWindowInsets();
            r3.set(r5.left, r5.top, r5.right, r5.bottom);
        }
    }

    static {
        SDK_LEVEL_SUPPORTS_AUTOSIZE = true;
    }

    private ViewUtils() {
    }

    public static boolean isLayoutRtl(View r1) {
        if (r1.getLayoutDirection() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static void computeFitSystemWindows(View r0, Rect r1, Rect r2) {
        Api29Impl.computeFitSystemWindows(r0, r1, r2);
    }

    public static void makeOptionalFitsSystemWindows(View r6) {
        Method r2 = r6.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);     // Catch: IllegalAccessException -> L8 InvocationTargetException -> L10 NoSuchMethodException -> L12
        if (r2.isAccessible() == true) goto L6;
        r2.setAccessible(true);     // Catch: IllegalAccessException -> L8 InvocationTargetException -> L10 NoSuchMethodException -> L12
    L6:
        r2.invoke(r6, new Object[0]);     // Catch: IllegalAccessException -> L8 InvocationTargetException -> L10 NoSuchMethodException -> L12
        return;
    L8:
        e = move-exception;
        Log.d(TAG, "Could not invoke makeOptionalFitsSystemWindows", e);
        return;
    L12:
        Log.d(TAG, "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        return;
    L10:
        e = move-exception;
        Log.d(TAG, "Could not invoke makeOptionalFitsSystemWindows", e);
    }
}
