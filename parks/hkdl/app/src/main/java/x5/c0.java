package x5;

import android.view.Surface;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Surface f22963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f22967e;

    public c0(Surface surface, int i6, int i7) {
        this(surface, i6, i7, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f22964b == c0Var.f22964b && this.f22965c == c0Var.f22965c && this.f22966d == c0Var.f22966d && this.f22967e == c0Var.f22967e && this.f22963a.equals(c0Var.f22963a);
    }

    public int hashCode() {
        return (((((((this.f22963a.hashCode() * 31) + this.f22964b) * 31) + this.f22965c) * 31) + this.f22966d) * 31) + (this.f22967e ? 1 : 0);
    }

    public c0(Surface surface, int i6, int i7, int i8) {
        this(surface, i6, i7, i8, false);
    }

    public c0(Surface surface, int i6, int i7, int i8, boolean z6) {
        com.google.common.base.p.e(i8 == 0 || i8 == 90 || i8 == 180 || i8 == 270, "orientationDegrees must be 0, 90, 180, or 270");
        this.f22963a = surface;
        this.f22964b = i6;
        this.f22965c = i7;
        this.f22966d = i8;
        this.f22967e = z6;
    }
}
