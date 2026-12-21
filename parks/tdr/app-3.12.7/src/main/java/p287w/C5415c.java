package p287w;

import G.B;
import androidx.camera.core.n;

/* JADX INFO: renamed from: w.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Image2JpegBytes_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5415c extends C5434w.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B<n> f57836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f57837b;

    C5415c(B<n> b10, int i10) {
        if (b10 == null) {
            throw new NullPointerException("Null packet");
        }
        this.f57836a = b10;
        this.f57837b = i10;
    }

    @Override // p287w.C5434w.a
    int a() {
        return this.f57837b;
    }

    @Override // p287w.C5434w.a
    B<n> b() {
        return this.f57836a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5434w.a) {
            C5434w.a aVar = (C5434w.a) obj;
            if (this.f57836a.equals(aVar.b()) && this.f57837b == aVar.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f57837b ^ ((this.f57836a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "In{packet=" + this.f57836a + ", jpegQuality=" + this.f57837b + "}";
    }
}
