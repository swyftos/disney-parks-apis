package p110i4;

/* JADX INFO: compiled from: AutoValue_BackendResponse.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f34407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f34408b;

    b(g.a aVar, long j10) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f34407a = aVar;
        this.f34408b = j10;
    }

    @Override // p110i4.g
    public long b() {
        return this.f34408b;
    }

    @Override // p110i4.g
    public g.a c() {
        return this.f34407a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f34407a.equals(gVar.c()) && this.f34408b == gVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f34407a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f34408b;
        return ((int) (j10 ^ (j10 >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "BackendResponse{status=" + this.f34407a + ", nextRequestWaitMillis=" + this.f34408b + "}";
    }
}
