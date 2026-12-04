package p112x;

/* JADX INFO: renamed from: x.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1445f extends u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u0.b f21180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u0.a f21181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21182c;

    C1445f(u0.b bVar, u0.a aVar, long j5) {
        if (bVar == null) {
            throw new NullPointerException("Null configType");
        }
        this.f21180a = bVar;
        if (aVar == null) {
            throw new NullPointerException("Null configSize");
        }
        this.f21181b = aVar;
        this.f21182c = j5;
    }

    @Override // p112x.u0
    public u0.a c() {
        return this.f21181b;
    }

    @Override // p112x.u0
    public u0.b d() {
        return this.f21180a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u0) {
            u0 u0Var = (u0) obj;
            if (this.f21180a.equals(u0Var.d()) && this.f21181b.equals(u0Var.c()) && this.f21182c == u0Var.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // p112x.u0
    public long f() {
        return this.f21182c;
    }

    public int hashCode() {
        int iHashCode = (((this.f21180a.hashCode() ^ 1000003) * 1000003) ^ this.f21181b.hashCode()) * 1000003;
        long j5 = this.f21182c;
        return ((int) (j5 ^ (j5 >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "SurfaceConfig{configType=" + this.f21180a + ", configSize=" + this.f21181b + ", streamUseCase=" + this.f21182c + "}";
    }
}
