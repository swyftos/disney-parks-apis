package p108w;

import G.B;
import p098u.G;

/* JADX INFO: renamed from: w.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_JpegBytes2Disk_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1408d extends A.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B<byte[]> f20525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G.g f20526b;

    C1408d(B<byte[]> b5, G.g gVar) {
        if (b5 == null) {
            throw new NullPointerException("Null packet");
        }
        this.f20525a = b5;
        throw new NullPointerException("Null outputFileOptions");
    }

    @Override // w.A.a
    G.g a() {
        return this.f20526b;
    }

    @Override // w.A.a
    B<byte[]> b() {
        return this.f20525a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.a) {
            A.a aVar = (A.a) obj;
            if (this.f20525a.equals(aVar.b()) && this.f20526b.equals(aVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f20526b.hashCode() ^ ((this.f20525a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "In{packet=" + this.f20525a + ", outputFileOptions=" + this.f20526b + "}";
    }
}
