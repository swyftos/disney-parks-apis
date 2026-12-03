package K0;

import N0.C0574a;
import android.view.Surface;

/* JADX INFO: compiled from: SurfaceInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Surface f1557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1560d;

    public D(Surface surface, int i5, int i6) {
        this(surface, i5, i6, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d5 = (D) obj;
        return this.f1558b == d5.f1558b && this.f1559c == d5.f1559c && this.f1560d == d5.f1560d && this.f1557a.equals(d5.f1557a);
    }

    public int hashCode() {
        return (((((this.f1557a.hashCode() * 31) + this.f1558b) * 31) + this.f1559c) * 31) + this.f1560d;
    }

    public D(Surface surface, int i5, int i6, int i7) {
        C0574a.b(i7 == 0 || i7 == 90 || i7 == 180 || i7 == 270, "orientationDegrees must be 0, 90, 180, or 270");
        this.f1557a = surface;
        this.f1558b = i5;
        this.f1559c = i6;
        this.f1560d = i7;
    }
}
