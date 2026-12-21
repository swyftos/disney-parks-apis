package J0;

import M0.C1466a;
import android.view.Surface;

/* JADX INFO: compiled from: SurfaceInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Surface f3112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3115d;

    public D(Surface surface, int i10, int i11) {
        this(surface, i10, i11, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d10 = (D) obj;
        return this.f3113b == d10.f3113b && this.f3114c == d10.f3114c && this.f3115d == d10.f3115d && this.f3112a.equals(d10.f3112a);
    }

    public int hashCode() {
        return (((((this.f3112a.hashCode() * 31) + this.f3113b) * 31) + this.f3114c) * 31) + this.f3115d;
    }

    public D(Surface surface, int i10, int i11, int i12) {
        C1466a.b(i12 == 0 || i12 == 90 || i12 == 180 || i12 == 270, "orientationDegrees must be 0, 90, 180, or 270");
        this.f3112a = surface;
        this.f3113b = i10;
        this.f3114c = i11;
        this.f3115d = i12;
    }
}
