package G;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: renamed from: G.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Packet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C0799b<T> extends B<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f2158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p313y.f f2159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f2161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f2162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f2163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Matrix f2164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p300x.r f2165h;

    C0799b(T t10, p313y.f fVar, int i10, Size size, Rect rect, int i11, Matrix matrix, p300x.r rVar) {
        if (t10 == null) {
            throw new NullPointerException("Null data");
        }
        this.f2158a = t10;
        this.f2159b = fVar;
        this.f2160c = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f2161d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f2162e = rect;
        this.f2163f = i11;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f2164g = matrix;
        if (rVar == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.f2165h = rVar;
    }

    @Override // G.B
    public p300x.r a() {
        return this.f2165h;
    }

    @Override // G.B
    public Rect b() {
        return this.f2162e;
    }

    @Override // G.B
    public T c() {
        return this.f2158a;
    }

    @Override // G.B
    public p313y.f d() {
        return this.f2159b;
    }

    @Override // G.B
    public int e() {
        return this.f2160c;
    }

    public boolean equals(Object obj) {
        p313y.f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof B) {
            B b10 = (B) obj;
            if (this.f2158a.equals(b10.c()) && ((fVar = this.f2159b) != null ? fVar.equals(b10.d()) : b10.d() == null) && this.f2160c == b10.e() && this.f2161d.equals(b10.h()) && this.f2162e.equals(b10.b()) && this.f2163f == b10.f() && this.f2164g.equals(b10.g()) && this.f2165h.equals(b10.a())) {
                return true;
            }
        }
        return false;
    }

    @Override // G.B
    public int f() {
        return this.f2163f;
    }

    @Override // G.B
    public Matrix g() {
        return this.f2164g;
    }

    @Override // G.B
    public Size h() {
        return this.f2161d;
    }

    public int hashCode() {
        int iHashCode = (this.f2158a.hashCode() ^ 1000003) * 1000003;
        p313y.f fVar = this.f2159b;
        return this.f2165h.hashCode() ^ ((((((((((((iHashCode ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003) ^ this.f2160c) * 1000003) ^ this.f2161d.hashCode()) * 1000003) ^ this.f2162e.hashCode()) * 1000003) ^ this.f2163f) * 1000003) ^ this.f2164g.hashCode()) * 1000003);
    }

    public String toString() {
        return "Packet{data=" + this.f2158a + ", exif=" + this.f2159b + ", format=" + this.f2160c + ", size=" + this.f2161d + ", cropRect=" + this.f2162e + ", rotationDegrees=" + this.f2163f + ", sensorToBufferTransform=" + this.f2164g + ", cameraCaptureResult=" + this.f2165h + "}";
    }
}
