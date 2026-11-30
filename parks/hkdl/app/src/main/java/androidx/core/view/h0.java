package androidx.core.view;

import android.graphics.Point;
import android.view.RoundedCorner;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Point f7477c;

    public h0(int i6, int i7, int i8, int i9) {
        this.f7475a = i6;
        this.f7476b = i7;
        this.f7477c = new Point(i8, i9);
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

    static h0 d(RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            return new h0(c(roundedCorner.getPosition()), roundedCorner.getRadius(), roundedCorner.getCenter());
        }
        return null;
    }

    public int b() {
        return this.f7476b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h0) {
            h0 h0Var = (h0) obj;
            if (this.f7475a == h0Var.f7475a && this.f7476b == h0Var.f7476b && this.f7477c.equals(h0Var.f7477c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f7475a * 31) + this.f7476b) * 31) + this.f7477c.hashCode();
    }

    public String toString() {
        return "RoundedCornerCompat{position=" + a(this.f7475a) + ", radius=" + this.f7476b + ", center=" + this.f7477c + '}';
    }

    private h0(int i6, int i7, Point point) {
        this(i6, i7, point.x, point.y);
    }
}
