package G;

/* JADX INFO: renamed from: G.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_DefaultSurfaceProcessor_PendingSnapshot.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0344a extends C0362t.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.concurrent.futures.c.a<Void> f1016c;

    C0344a(int i5, int i6, androidx.concurrent.futures.c.a<Void> aVar) {
        this.f1014a = i5;
        this.f1015b = i6;
        if (aVar == null) {
            throw new NullPointerException("Null completer");
        }
        this.f1016c = aVar;
    }

    @Override // G.C0362t.b
    androidx.concurrent.futures.c.a<Void> a() {
        return this.f1016c;
    }

    @Override // G.C0362t.b
    int b() {
        return this.f1014a;
    }

    @Override // G.C0362t.b
    int c() {
        return this.f1015b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0362t.b) {
            C0362t.b bVar = (C0362t.b) obj;
            if (this.f1014a == bVar.b() && this.f1015b == bVar.c() && this.f1016c.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f1016c.hashCode() ^ ((((this.f1014a ^ 1000003) * 1000003) ^ this.f1015b) * 1000003);
    }

    public String toString() {
        return "PendingSnapshot{jpegQuality=" + this.f1014a + ", rotationDegrees=" + this.f1015b + ", completer=" + this.f1016c + "}";
    }
}
