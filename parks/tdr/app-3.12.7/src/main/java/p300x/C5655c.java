package p300x;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: renamed from: x.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_OutputSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5655c extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Surface f59967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f59968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f59969c;

    C5655c(Surface surface, Size size, int i10) {
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f59967a = surface;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f59968b = size;
        this.f59969c = i10;
    }

    @Override // p300x.e0
    public int b() {
        return this.f59969c;
    }

    @Override // p300x.e0
    public Size c() {
        return this.f59968b;
    }

    @Override // p300x.e0
    public Surface d() {
        return this.f59967a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            if (this.f59967a.equals(e0Var.d()) && this.f59968b.equals(e0Var.c()) && this.f59969c == e0Var.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f59969c ^ ((((this.f59967a.hashCode() ^ 1000003) * 1000003) ^ this.f59968b.hashCode()) * 1000003);
    }

    public String toString() {
        return "OutputSurface{surface=" + this.f59967a + ", size=" + this.f59968b + ", imageFormat=" + this.f59969c + "}";
    }
}
