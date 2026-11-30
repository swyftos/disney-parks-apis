package e6;

import android.view.Surface;

/* JADX INFO: loaded from: classes13.dex */
public final class c0 {
    public final Surface a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public c0(Surface surface, int i, int i2) {
        this(surface, i, i2, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.b == c0Var.b && this.c == c0Var.c && this.d == c0Var.d && this.e == c0Var.e && this.a.equals(c0Var.a);
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + (this.e ? 1 : 0);
    }

    public c0(Surface surface, int i, int i2, int i3) {
        this(surface, i, i2, i3, false);
    }

    public c0(Surface surface, int i, int i2, int i3, boolean z) {
        com.google.common.base.s.e(i3 == 0 || i3 == 90 || i3 == 180 || i3 == 270, "orientationDegrees must be 0, 90, 180, or 270");
        this.a = surface;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
    }
}
