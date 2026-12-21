package G;

/* JADX INFO: renamed from: G.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_DefaultSurfaceProcessor_PendingSnapshot.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C0798a extends C0816t.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.concurrent.futures.c.a<Void> f2157c;

    C0798a(int i10, int i11, androidx.concurrent.futures.c.a<Void> aVar) {
        this.f2155a = i10;
        this.f2156b = i11;
        if (aVar == null) {
            throw new NullPointerException("Null completer");
        }
        this.f2157c = aVar;
    }

    @Override // G.C0816t.b
    androidx.concurrent.futures.c.a<Void> a() {
        return this.f2157c;
    }

    @Override // G.C0816t.b
    int b() {
        return this.f2155a;
    }

    @Override // G.C0816t.b
    int c() {
        return this.f2156b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0816t.b) {
            C0816t.b bVar = (C0816t.b) obj;
            if (this.f2155a == bVar.b() && this.f2156b == bVar.c() && this.f2157c.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f2157c.hashCode() ^ ((((this.f2155a ^ 1000003) * 1000003) ^ this.f2156b) * 1000003);
    }

    public String toString() {
        return "PendingSnapshot{jpegQuality=" + this.f2155a + ", rotationDegrees=" + this.f2156b + ", completer=" + this.f2157c + "}";
    }
}
