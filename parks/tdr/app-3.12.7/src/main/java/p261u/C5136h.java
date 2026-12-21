package p261u;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: renamed from: u.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceRequest_TransformationInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5136h extends n0.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f54687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f54688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f54689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f54690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Matrix f54691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f54692f;

    C5136h(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f54687a = rect;
        this.f54688b = i10;
        this.f54689c = i11;
        this.f54690d = z10;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.f54691e = matrix;
        this.f54692f = z11;
    }

    @Override // u.n0.h
    public Rect a() {
        return this.f54687a;
    }

    @Override // u.n0.h
    public int b() {
        return this.f54688b;
    }

    @Override // u.n0.h
    public Matrix c() {
        return this.f54691e;
    }

    @Override // u.n0.h
    public int d() {
        return this.f54689c;
    }

    @Override // u.n0.h
    public boolean e() {
        return this.f54690d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n0.h) {
            n0.h hVar = (n0.h) obj;
            if (this.f54687a.equals(hVar.a()) && this.f54688b == hVar.b() && this.f54689c == hVar.d() && this.f54690d == hVar.e() && this.f54691e.equals(hVar.c()) && this.f54692f == hVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // u.n0.h
    public boolean f() {
        return this.f54692f;
    }

    public int hashCode() {
        return ((((((((((this.f54687a.hashCode() ^ 1000003) * 1000003) ^ this.f54688b) * 1000003) ^ this.f54689c) * 1000003) ^ (this.f54690d ? 1231 : 1237)) * 1000003) ^ this.f54691e.hashCode()) * 1000003) ^ (this.f54692f ? 1231 : 1237);
    }

    public String toString() {
        return "TransformationInfo{getCropRect=" + this.f54687a + ", getRotationDegrees=" + this.f54688b + ", getTargetRotation=" + this.f54689c + ", hasCameraTransform=" + this.f54690d + ", getSensorToBufferTransform=" + this.f54691e + ", isMirroring=" + this.f54692f + "}";
    }
}
