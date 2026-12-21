package p171n;

/* JADX INFO: renamed from: n.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SupportedSurfaceCombination_FeatureSettings.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C4567c extends G1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f48448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f48449d;

    C4567c(int i10, int i11, boolean z10, boolean z11) {
        this.f48446a = i10;
        this.f48447b = i11;
        this.f48448c = z10;
        this.f48449d = z11;
    }

    @Override // n.G1.b
    int a() {
        return this.f48446a;
    }

    @Override // n.G1.b
    int b() {
        return this.f48447b;
    }

    @Override // n.G1.b
    boolean c() {
        return this.f48448c;
    }

    @Override // n.G1.b
    boolean d() {
        return this.f48449d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof G1.b) {
            G1.b bVar = (G1.b) obj;
            if (this.f48446a == bVar.a() && this.f48447b == bVar.b() && this.f48448c == bVar.c() && this.f48449d == bVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f48446a ^ 1000003) * 1000003) ^ this.f48447b) * 1000003) ^ (this.f48448c ? 1231 : 1237)) * 1000003) ^ (this.f48449d ? 1231 : 1237);
    }

    public String toString() {
        return "FeatureSettings{cameraMode=" + this.f48446a + ", requiredMaxBitDepth=" + this.f48447b + ", previewStabilizationOn=" + this.f48448c + ", ultraHdrOn=" + this.f48449d + "}";
    }
}
