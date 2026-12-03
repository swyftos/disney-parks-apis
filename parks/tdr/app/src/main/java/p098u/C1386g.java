package p098u;

import android.view.Surface;

/* JADX INFO: renamed from: u.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceRequest_Result.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1386g extends n0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Surface f20003b;

    C1386g(int i5, Surface surface) {
        this.f20002a = i5;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f20003b = surface;
    }

    @Override // u.n0.g
    public int a() {
        return this.f20002a;
    }

    @Override // u.n0.g
    public Surface b() {
        return this.f20003b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n0.g) {
            n0.g gVar = (n0.g) obj;
            if (this.f20002a == gVar.a() && this.f20003b.equals(gVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f20003b.hashCode() ^ ((this.f20002a ^ 1000003) * 1000003);
    }

    public String toString() {
        return "Result{resultCode=" + this.f20002a + ", surface=" + this.f20003b + "}";
    }
}
