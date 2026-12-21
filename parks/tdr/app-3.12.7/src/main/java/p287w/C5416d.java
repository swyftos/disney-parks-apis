package p287w;

import G.B;
import p261u.G;

/* JADX INFO: renamed from: w.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_JpegBytes2Disk_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5416d extends A.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B<byte[]> f57840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G.g f57841b;

    C5416d(B<byte[]> b10, G.g gVar) {
        if (b10 == null) {
            throw new NullPointerException("Null packet");
        }
        this.f57840a = b10;
        throw new NullPointerException("Null outputFileOptions");
    }

    @Override // w.A.a
    G.g a() {
        return this.f57841b;
    }

    @Override // w.A.a
    B<byte[]> b() {
        return this.f57840a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.a) {
            A.a aVar = (A.a) obj;
            if (this.f57840a.equals(aVar.b()) && this.f57841b.equals(aVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f57841b.hashCode() ^ ((this.f57840a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "In{packet=" + this.f57840a + ", outputFileOptions=" + this.f57841b + "}";
    }
}
