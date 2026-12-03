package p017d0;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: DrawableCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: d0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DrawableCompat.java */
    static class C0165a {
        static void a(Drawable drawable, float f5, float f6) {
            drawable.setHotspot(f5, f6);
        }

        static void b(Drawable drawable, int i5, int i6, int i7, int i8) {
            drawable.setHotspotBounds(i5, i6, i7, i8);
        }

        static void c(Drawable drawable, int i5) {
            drawable.setTint(i5);
        }

        static void d(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        static void e(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }
    }

    /* JADX INFO: compiled from: DrawableCompat.java */
    static class b {
        static int a(Drawable drawable) {
            return drawable.getLayoutDirection();
        }

        static boolean b(Drawable drawable, int i5) {
            return drawable.setLayoutDirection(i5);
        }
    }

    public static void a(Drawable drawable) {
        drawable.clearColorFilter();
    }

    public static int b(Drawable drawable) {
        return b.a(drawable);
    }

    @Deprecated
    public static boolean c(Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    @Deprecated
    public static void d(Drawable drawable, boolean z4) {
        drawable.setAutoMirrored(z4);
    }

    public static void e(Drawable drawable, float f5, float f6) {
        C0165a.a(drawable, f5, f6);
    }

    public static void f(Drawable drawable, int i5, int i6, int i7, int i8) {
        C0165a.b(drawable, i5, i6, i7, i8);
    }

    public static boolean g(Drawable drawable, int i5) {
        return b.b(drawable, i5);
    }

    public static void h(Drawable drawable, int i5) {
        C0165a.c(drawable, i5);
    }

    public static void i(Drawable drawable, ColorStateList colorStateList) {
        C0165a.d(drawable, colorStateList);
    }

    public static void j(Drawable drawable, PorterDuff.Mode mode) {
        C0165a.e(drawable, mode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Drawable> T k(Drawable drawable) {
        return drawable instanceof p017d0.b ? (T) ((p017d0.b) drawable).a() : drawable;
    }

    public static Drawable l(Drawable drawable) {
        return drawable;
    }
}
