package p098u;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: renamed from: u.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceRequest_TransformationInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1387h extends n0.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f20006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f20009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Matrix f20010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f20011f;

    C1387h(Rect rect, int i5, int i6, boolean z4, Matrix matrix, boolean z5) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f20006a = rect;
        this.f20007b = i5;
        this.f20008c = i6;
        this.f20009d = z4;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.f20010e = matrix;
        this.f20011f = z5;
    }

    @Override // u.n0.h
    public Rect a() {
        return this.f20006a;
    }

    @Override // u.n0.h
    public int b() {
        return this.f20007b;
    }

    @Override // u.n0.h
    public Matrix c() {
        return this.f20010e;
    }

    @Override // u.n0.h
    public int d() {
        return this.f20008c;
    }

    @Override // u.n0.h
    public boolean e() {
        return this.f20009d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n0.h) {
            n0.h hVar = (n0.h) obj;
            if (this.f20006a.equals(hVar.a()) && this.f20007b == hVar.b() && this.f20008c == hVar.d() && this.f20009d == hVar.e() && this.f20010e.equals(hVar.c()) && this.f20011f == hVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // u.n0.h
    public boolean f() {
        return this.f20011f;
    }

    public int hashCode() {
        return ((((((((((this.f20006a.hashCode() ^ 1000003) * 1000003) ^ this.f20007b) * 1000003) ^ this.f20008c) * 1000003) ^ (this.f20009d ? 1231 : 1237)) * 1000003) ^ this.f20010e.hashCode()) * 1000003) ^ (this.f20011f ? 1231 : 1237);
    }

    public String toString() {
        return "TransformationInfo{getCropRect=" + this.f20006a + ", getRotationDegrees=" + this.f20007b + ", getTargetRotation=" + this.f20008c + ", hasCameraTransform=" + this.f20009d + ", getSensorToBufferTransform=" + this.f20010e + ", isMirroring=" + this.f20011f + "}";
    }
}
