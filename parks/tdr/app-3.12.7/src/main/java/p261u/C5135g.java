package p261u;

import android.view.Surface;

/* JADX INFO: renamed from: u.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceRequest_Result.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5135g extends n0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f54683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Surface f54684b;

    C5135g(int i10, Surface surface) {
        this.f54683a = i10;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f54684b = surface;
    }

    @Override // u.n0.g
    public int a() {
        return this.f54683a;
    }

    @Override // u.n0.g
    public Surface b() {
        return this.f54684b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n0.g) {
            n0.g gVar = (n0.g) obj;
            if (this.f54683a == gVar.a() && this.f54684b.equals(gVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f54684b.hashCode() ^ ((this.f54683a ^ 1000003) * 1000003);
    }

    public String toString() {
        return "Result{resultCode=" + this.f54683a + ", surface=" + this.f54684b + "}";
    }
}
