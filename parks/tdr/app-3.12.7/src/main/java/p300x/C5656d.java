package p300x;

/* JADX INFO: renamed from: x.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_OutputSurfaceConfiguration.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5656d extends f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f59970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0 f59971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0 f59972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e0 f59973d;

    C5656d(e0 e0Var, e0 e0Var2, e0 e0Var3, e0 e0Var4) {
        if (e0Var == null) {
            throw new NullPointerException("Null previewOutputSurface");
        }
        this.f59970a = e0Var;
        if (e0Var2 == null) {
            throw new NullPointerException("Null imageCaptureOutputSurface");
        }
        this.f59971b = e0Var2;
        this.f59972c = e0Var3;
        this.f59973d = e0Var4;
    }

    @Override // p300x.f0
    public e0 b() {
        return this.f59972c;
    }

    @Override // p300x.f0
    public e0 c() {
        return this.f59971b;
    }

    @Override // p300x.f0
    public e0 d() {
        return this.f59973d;
    }

    @Override // p300x.f0
    public e0 e() {
        return this.f59970a;
    }

    public boolean equals(Object obj) {
        e0 e0Var;
        e0 e0Var2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (this.f59970a.equals(f0Var.e()) && this.f59971b.equals(f0Var.c()) && ((e0Var = this.f59972c) != null ? e0Var.equals(f0Var.b()) : f0Var.b() == null) && ((e0Var2 = this.f59973d) != null ? e0Var2.equals(f0Var.d()) : f0Var.d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f59970a.hashCode() ^ 1000003) * 1000003) ^ this.f59971b.hashCode()) * 1000003;
        e0 e0Var = this.f59972c;
        int iHashCode2 = (iHashCode ^ (e0Var == null ? 0 : e0Var.hashCode())) * 1000003;
        e0 e0Var2 = this.f59973d;
        return iHashCode2 ^ (e0Var2 != null ? e0Var2.hashCode() : 0);
    }

    public String toString() {
        return "OutputSurfaceConfiguration{previewOutputSurface=" + this.f59970a + ", imageCaptureOutputSurface=" + this.f59971b + ", imageAnalysisOutputSurface=" + this.f59972c + ", postviewOutputSurface=" + this.f59973d + "}";
    }
}
