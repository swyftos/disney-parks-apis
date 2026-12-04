package Ta;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: WindowCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e0 {

    /* JADX INFO: compiled from: WindowCompat.java */
    static class a {
        static void a(Window window, boolean z4) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z4 ? systemUiVisibility & (-257) : systemUiVisibility | 256);
            window.setDecorFitsSystemWindows(z4);
        }
    }

    /* JADX INFO: compiled from: WindowCompat.java */
    static class b {
        static void a(Window window, boolean z4) {
            window.setDecorFitsSystemWindows(z4);
        }
    }

    public static g0 a(Window window, View view) {
        return new g0(window, view);
    }

    public static void b(Window window, boolean z4) {
        if (Build.VERSION.SDK_INT >= 35) {
            b.a(window, z4);
        } else {
            a.a(window, z4);
        }
    }
}
