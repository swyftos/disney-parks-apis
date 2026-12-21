package p300x;

/* JADX INFO: renamed from: x.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5658f extends u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u0.b f59975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u0.a f59976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f59977c;

    C5658f(u0.b bVar, u0.a aVar, long j10) {
        if (bVar == null) {
            throw new NullPointerException("Null configType");
        }
        this.f59975a = bVar;
        if (aVar == null) {
            throw new NullPointerException("Null configSize");
        }
        this.f59976b = aVar;
        this.f59977c = j10;
    }

    @Override // p300x.u0
    public u0.a c() {
        return this.f59976b;
    }

    @Override // p300x.u0
    public u0.b d() {
        return this.f59975a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u0) {
            u0 u0Var = (u0) obj;
            if (this.f59975a.equals(u0Var.d()) && this.f59976b.equals(u0Var.c()) && this.f59977c == u0Var.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // p300x.u0
    public long f() {
        return this.f59977c;
    }

    public int hashCode() {
        int iHashCode = (((this.f59975a.hashCode() ^ 1000003) * 1000003) ^ this.f59976b.hashCode()) * 1000003;
        long j10 = this.f59977c;
        return ((int) (j10 ^ (j10 >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "SurfaceConfig{configType=" + this.f59975a + ", configSize=" + this.f59976b + ", streamUseCase=" + this.f59977c + "}";
    }
}
