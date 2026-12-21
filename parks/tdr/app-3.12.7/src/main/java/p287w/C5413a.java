package p287w;

import G.B;
import android.graphics.Bitmap;

/* JADX INFO: renamed from: w.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Bitmap2JpegBytes_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5413a extends C5420h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B<Bitmap> f57821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f57822b;

    C5413a(B<Bitmap> b10, int i10) {
        if (b10 == null) {
            throw new NullPointerException("Null packet");
        }
        this.f57821a = b10;
        this.f57822b = i10;
    }

    @Override // p287w.C5420h.b
    int a() {
        return this.f57822b;
    }

    @Override // p287w.C5420h.b
    B<Bitmap> b() {
        return this.f57821a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5420h.b) {
            C5420h.b bVar = (C5420h.b) obj;
            if (this.f57821a.equals(bVar.b()) && this.f57822b == bVar.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f57822b ^ ((this.f57821a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "In{packet=" + this.f57821a + ", jpegQuality=" + this.f57822b + "}";
    }
}
