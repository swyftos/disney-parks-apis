package androidx.core.view;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DisplayCutout f7421a;

    static class a {
        static List<Rect> a(DisplayCutout displayCutout) {
            return displayCutout.getBoundingRects();
        }

        static int b(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        static int c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        static int d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        static int e(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    static class b {
        static Insets a(DisplayCutout displayCutout) {
            return displayCutout.getWaterfallInsets();
        }
    }

    private k(DisplayCutout displayCutout) {
        this.f7421a = displayCutout;
    }

    static k g(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new k(displayCutout);
    }

    public List<Rect> a() {
        return a.a(this.f7421a);
    }

    public int b() {
        return a.b(this.f7421a);
    }

    public int c() {
        return a.c(this.f7421a);
    }

    public int d() {
        return a.d(this.f7421a);
    }

    public int e() {
        return a.e(this.f7421a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        return x4.d.a(this.f7421a, ((k) obj).f7421a);
    }

    public m4.e f() {
        return Build.VERSION.SDK_INT >= 30 ? m4.e.e(b.a(this.f7421a)) : m4.e.f19366e;
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f7421a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f7421a + "}";
    }
}
