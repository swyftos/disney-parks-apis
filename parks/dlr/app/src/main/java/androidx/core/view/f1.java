package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class f1 {

    static class a {
        static void a(Window window, boolean z5) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z5 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    static class b {
        static void a(Window window, boolean z5) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z5 ? systemUiVisibility & (-257) : systemUiVisibility | 256);
            window.setDecorFitsSystemWindows(z5);
        }
    }

    static class c {
        static void a(Window window, boolean z5) {
            window.setDecorFitsSystemWindows(z5);
        }
    }

    public static void a(Window window) {
        Objects.requireNonNull(window);
        window.getDecorView();
        c(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        int i6 = Build.VERSION.SDK_INT >= 30 ? 3 : 1;
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes.layoutInDisplayCutoutMode != i6) {
            attributes.layoutInDisplayCutoutMode = i6;
            window.setAttributes(attributes);
        }
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(false);
    }

    public static n1 b(Window window, View view) {
        return new n1(window, view);
    }

    public static void c(Window window, boolean z5) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 35) {
            c.a(window, z5);
        } else if (i6 >= 30) {
            b.a(window, z5);
        } else {
            a.a(window, z5);
        }
    }
}
