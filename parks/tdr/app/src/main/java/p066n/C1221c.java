package p066n;

/* JADX INFO: renamed from: n.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SupportedSurfaceCombination_FeatureSettings.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1221c extends G1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f18700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f18701d;

    C1221c(int i5, int i6, boolean z4, boolean z5) {
        this.f18698a = i5;
        this.f18699b = i6;
        this.f18700c = z4;
        this.f18701d = z5;
    }

    @Override // n.G1.b
    int a() {
        return this.f18698a;
    }

    @Override // n.G1.b
    int b() {
        return this.f18699b;
    }

    @Override // n.G1.b
    boolean c() {
        return this.f18700c;
    }

    @Override // n.G1.b
    boolean d() {
        return this.f18701d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof G1.b) {
            G1.b bVar = (G1.b) obj;
            if (this.f18698a == bVar.a() && this.f18699b == bVar.b() && this.f18700c == bVar.c() && this.f18701d == bVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f18698a ^ 1000003) * 1000003) ^ this.f18699b) * 1000003) ^ (this.f18700c ? 1231 : 1237)) * 1000003) ^ (this.f18701d ? 1231 : 1237);
    }

    public String toString() {
        return "FeatureSettings{cameraMode=" + this.f18698a + ", requiredMaxBitDepth=" + this.f18699b + ", previewStabilizationOn=" + this.f18700c + ", ultraHdrOn=" + this.f18701d + "}";
    }
}
