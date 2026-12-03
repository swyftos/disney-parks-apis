package p112x;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: renamed from: x.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_OutputSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1442c extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Surface f21172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f21173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21174c;

    C1442c(Surface surface, Size size, int i5) {
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f21172a = surface;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f21173b = size;
        this.f21174c = i5;
    }

    @Override // p112x.e0
    public int b() {
        return this.f21174c;
    }

    @Override // p112x.e0
    public Size c() {
        return this.f21173b;
    }

    @Override // p112x.e0
    public Surface d() {
        return this.f21172a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            if (this.f21172a.equals(e0Var.d()) && this.f21173b.equals(e0Var.c()) && this.f21174c == e0Var.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f21174c ^ ((((this.f21172a.hashCode() ^ 1000003) * 1000003) ^ this.f21173b.hashCode()) * 1000003);
    }

    public String toString() {
        return "OutputSurface{surface=" + this.f21172a + ", size=" + this.f21173b + ", imageFormat=" + this.f21174c + "}";
    }
}
