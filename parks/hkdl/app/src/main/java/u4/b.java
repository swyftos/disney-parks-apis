package u4;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class b {

    static class a {
        static void a(AccessibilityEvent accessibilityEvent, boolean z6) {
            accessibilityEvent.setAccessibilityDataSensitive(z6);
        }
    }

    @SuppressLint({"WrongConstant"})
    @Deprecated
    public static int a(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getContentChangeTypes();
    }

    public static void b(AccessibilityEvent accessibilityEvent, boolean z6) {
        if (Build.VERSION.SDK_INT >= 34) {
            a.a(accessibilityEvent, z6);
        }
    }

    @SuppressLint({"WrongConstant"})
    @Deprecated
    public static void c(AccessibilityEvent accessibilityEvent, int i6) {
        accessibilityEvent.setContentChangeTypes(i6);
    }
}
