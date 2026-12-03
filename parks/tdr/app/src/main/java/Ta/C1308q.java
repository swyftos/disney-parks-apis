package Ta;

import android.view.DisplayCutout;
import p062m0.c;

/* JADX INFO: renamed from: n0.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DisplayCutoutCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1308q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DisplayCutout f19028a;

    /* JADX INFO: renamed from: n0.q$a */
    /* JADX INFO: compiled from: DisplayCutoutCompat.java */
    static class a {
        static int a(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        static int b(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        static int c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        static int d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    private C1308q(DisplayCutout displayCutout) {
        this.f19028a = displayCutout;
    }

    static C1308q e(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new C1308q(displayCutout);
    }

    public int a() {
        return a.a(this.f19028a);
    }

    public int b() {
        return a.b(this.f19028a);
    }

    public int c() {
        return a.c(this.f19028a);
    }

    public int d() {
        return a.d(this.f19028a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1308q.class != obj.getClass()) {
            return false;
        }
        return c.a(this.f19028a, ((C1308q) obj).f19028a);
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f19028a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f19028a + "}";
    }
}
