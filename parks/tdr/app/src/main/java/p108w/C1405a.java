package p108w;

import G.B;
import android.graphics.Bitmap;

/* JADX INFO: renamed from: w.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Bitmap2JpegBytes_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1405a extends C1412h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B<Bitmap> f20506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20507b;

    C1405a(B<Bitmap> b5, int i5) {
        if (b5 == null) {
            throw new NullPointerException("Null packet");
        }
        this.f20506a = b5;
        this.f20507b = i5;
    }

    @Override // p108w.C1412h.b
    int a() {
        return this.f20507b;
    }

    @Override // p108w.C1412h.b
    B<Bitmap> b() {
        return this.f20506a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1412h.b) {
            C1412h.b bVar = (C1412h.b) obj;
            if (this.f20506a.equals(bVar.b()) && this.f20507b == bVar.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f20507b ^ ((this.f20506a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "In{packet=" + this.f20506a + ", jpegQuality=" + this.f20507b + "}";
    }
}
