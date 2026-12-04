package p108w;

import G.B;
import androidx.camera.core.n;

/* JADX INFO: renamed from: w.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Image2JpegBytes_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1407c extends C1426w.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B<n> f20521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20522b;

    C1407c(B<n> b5, int i5) {
        if (b5 == null) {
            throw new NullPointerException("Null packet");
        }
        this.f20521a = b5;
        this.f20522b = i5;
    }

    @Override // p108w.C1426w.a
    int a() {
        return this.f20522b;
    }

    @Override // p108w.C1426w.a
    B<n> b() {
        return this.f20521a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1426w.a) {
            C1426w.a aVar = (C1426w.a) obj;
            if (this.f20521a.equals(aVar.b()) && this.f20522b == aVar.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f20522b ^ ((this.f20521a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "In{packet=" + this.f20521a + ", jpegQuality=" + this.f20522b + "}";
    }
}
