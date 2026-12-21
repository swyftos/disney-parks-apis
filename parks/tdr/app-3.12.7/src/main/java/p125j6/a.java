package p125j6;

/* JADX INFO: compiled from: AutoValue_LibraryVersion.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f37596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f37597b;

    a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f37596a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f37597b = str2;
    }

    @Override // p125j6.f
    public String b() {
        return this.f37596a;
    }

    @Override // p125j6.f
    public String c() {
        return this.f37597b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f37596a.equals(fVar.b()) && this.f37597b.equals(fVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f37597b.hashCode() ^ ((this.f37596a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f37596a + ", version=" + this.f37597b + "}";
    }
}
