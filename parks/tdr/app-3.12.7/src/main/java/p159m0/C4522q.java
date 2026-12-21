package p159m0;

import android.view.DisplayCutout;
import p146l0.c;

/* JADX INFO: renamed from: m0.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DisplayCutoutCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C4522q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DisplayCutout f47773a;

    /* JADX INFO: renamed from: m0.q$a */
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

    private C4522q(DisplayCutout displayCutout) {
        this.f47773a = displayCutout;
    }

    static C4522q e(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new C4522q(displayCutout);
    }

    public int a() {
        return a.a(this.f47773a);
    }

    public int b() {
        return a.b(this.f47773a);
    }

    public int c() {
        return a.c(this.f47773a);
    }

    public int d() {
        return a.d(this.f47773a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4522q.class != obj.getClass()) {
            return false;
        }
        return c.a(this.f47773a, ((C4522q) obj).f47773a);
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f47773a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f47773a + "}";
    }
}
