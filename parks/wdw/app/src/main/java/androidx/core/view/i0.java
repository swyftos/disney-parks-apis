package androidx.core.view;

import android.graphics.Point;
import android.view.RoundedCorner;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Point f7182c;

    public i0(int i6, int i7, int i8, int i9) {
        this.f7180a = i6;
        this.f7181b = i7;
        this.f7182c = new Point(i8, i9);
    }

    private String a(int i6) {
        if (i6 == 0) {
            return "TopLeft";
        }
        if (i6 == 1) {
            return "TopRight";
        }
        if (i6 != 2) {
            return i6 != 3 ? "Invalid" : "BottomLeft";
        }
        return "BottomRight";
    }

    private static int c(int i6) {
        if (i6 == 0) {
            return 0;
        }
        int i7 = 1;
        if (i6 != 1) {
            i7 = 2;
            if (i6 != 2) {
                if (i6 == 3) {
                    return 3;
                }
                throw new IllegalArgumentException("Invalid position: " + i6);
            }
        }
        return i7;
    }

    static i0 d(RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            return new i0(c(roundedCorner.getPosition()), roundedCorner.getRadius(), roundedCorner.getCenter());
        }
        return null;
    }

    public int b() {
        return this.f7181b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i0) {
            i0 i0Var = (i0) obj;
            if (this.f7180a == i0Var.f7180a && this.f7181b == i0Var.f7181b && this.f7182c.equals(i0Var.f7182c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f7180a * 31) + this.f7181b) * 31) + this.f7182c.hashCode();
    }

    public String toString() {
        return "RoundedCornerCompat{position=" + a(this.f7180a) + ", radius=" + this.f7181b + ", center=" + this.f7182c + '}';
    }

    private i0(int i6, int i7, Point point) {
        this(i6, i7, point.x, point.y);
    }
}
