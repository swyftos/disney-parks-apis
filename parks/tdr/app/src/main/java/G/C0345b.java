package G;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: renamed from: G.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Packet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0345b<T> extends B<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f1017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p117y.f f1018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f1020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f1021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f1022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Matrix f1023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p112x.r f1024h;

    C0345b(T t5, p117y.f fVar, int i5, Size size, Rect rect, int i6, Matrix matrix, p112x.r rVar) {
        if (t5 == null) {
            throw new NullPointerException("Null data");
        }
        this.f1017a = t5;
        this.f1018b = fVar;
        this.f1019c = i5;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f1020d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f1021e = rect;
        this.f1022f = i6;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f1023g = matrix;
        if (rVar == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.f1024h = rVar;
    }

    @Override // G.B
    public p112x.r a() {
        return this.f1024h;
    }

    @Override // G.B
    public Rect b() {
        return this.f1021e;
    }

    @Override // G.B
    public T c() {
        return this.f1017a;
    }

    @Override // G.B
    public p117y.f d() {
        return this.f1018b;
    }

    @Override // G.B
    public int e() {
        return this.f1019c;
    }

    public boolean equals(Object obj) {
        p117y.f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof B) {
            B b5 = (B) obj;
            if (this.f1017a.equals(b5.c()) && ((fVar = this.f1018b) != null ? fVar.equals(b5.d()) : b5.d() == null) && this.f1019c == b5.e() && this.f1020d.equals(b5.h()) && this.f1021e.equals(b5.b()) && this.f1022f == b5.f() && this.f1023g.equals(b5.g()) && this.f1024h.equals(b5.a())) {
                return true;
            }
        }
        return false;
    }

    @Override // G.B
    public int f() {
        return this.f1022f;
    }

    @Override // G.B
    public Matrix g() {
        return this.f1023g;
    }

    @Override // G.B
    public Size h() {
        return this.f1020d;
    }

    public int hashCode() {
        int iHashCode = (this.f1017a.hashCode() ^ 1000003) * 1000003;
        p117y.f fVar = this.f1018b;
        return this.f1024h.hashCode() ^ ((((((((((((iHashCode ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003) ^ this.f1019c) * 1000003) ^ this.f1020d.hashCode()) * 1000003) ^ this.f1021e.hashCode()) * 1000003) ^ this.f1022f) * 1000003) ^ this.f1023g.hashCode()) * 1000003);
    }

    public String toString() {
        return "Packet{data=" + this.f1017a + ", exif=" + this.f1018b + ", format=" + this.f1019c + ", size=" + this.f1020d + ", cropRect=" + this.f1021e + ", rotationDegrees=" + this.f1022f + ", sensorToBufferTransform=" + this.f1023g + ", cameraCaptureResult=" + this.f1024h + "}";
    }
}
