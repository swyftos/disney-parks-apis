package y4;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class b {

    static class a {
        static void a(AccessibilityEvent accessibilityEvent, boolean z5) {
            accessibilityEvent.setAccessibilityDataSensitive(z5);
        }
    }

    @Deprecated
    public static l a(AccessibilityEvent accessibilityEvent) {
        return new l(accessibilityEvent);
    }

    @SuppressLint({"WrongConstant"})
    @Deprecated
    public static int b(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getContentChangeTypes();
    }

    public static void c(AccessibilityEvent accessibilityEvent, boolean z5) {
        if (Build.VERSION.SDK_INT >= 34) {
            a.a(accessibilityEvent, z5);
        }
    }

    @SuppressLint({"WrongConstant"})
    @Deprecated
    public static void d(AccessibilityEvent accessibilityEvent, int i6) {
        accessibilityEvent.setContentChangeTypes(i6);
    }
}
