package p112x;

/* JADX INFO: renamed from: x.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_OutputSurfaceConfiguration.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1443d extends f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f21175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0 f21176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0 f21177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e0 f21178d;

    C1443d(e0 e0Var, e0 e0Var2, e0 e0Var3, e0 e0Var4) {
        if (e0Var == null) {
            throw new NullPointerException("Null previewOutputSurface");
        }
        this.f21175a = e0Var;
        if (e0Var2 == null) {
            throw new NullPointerException("Null imageCaptureOutputSurface");
        }
        this.f21176b = e0Var2;
        this.f21177c = e0Var3;
        this.f21178d = e0Var4;
    }

    @Override // p112x.f0
    public e0 b() {
        return this.f21177c;
    }

    @Override // p112x.f0
    public e0 c() {
        return this.f21176b;
    }

    @Override // p112x.f0
    public e0 d() {
        return this.f21178d;
    }

    @Override // p112x.f0
    public e0 e() {
        return this.f21175a;
    }

    public boolean equals(Object obj) {
        e0 e0Var;
        e0 e0Var2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (this.f21175a.equals(f0Var.e()) && this.f21176b.equals(f0Var.c()) && ((e0Var = this.f21177c) != null ? e0Var.equals(f0Var.b()) : f0Var.b() == null) && ((e0Var2 = this.f21178d) != null ? e0Var2.equals(f0Var.d()) : f0Var.d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f21175a.hashCode() ^ 1000003) * 1000003) ^ this.f21176b.hashCode()) * 1000003;
        e0 e0Var = this.f21177c;
        int iHashCode2 = (iHashCode ^ (e0Var == null ? 0 : e0Var.hashCode())) * 1000003;
        e0 e0Var2 = this.f21178d;
        return iHashCode2 ^ (e0Var2 != null ? e0Var2.hashCode() : 0);
    }

    public String toString() {
        return "OutputSurfaceConfiguration{previewOutputSurface=" + this.f21175a + ", imageCaptureOutputSurface=" + this.f21176b + ", imageAnalysisOutputSurface=" + this.f21177c + ", postviewOutputSurface=" + this.f21178d + "}";
    }
}
