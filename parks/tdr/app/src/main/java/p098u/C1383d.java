package p098u;

import android.graphics.Matrix;
import p112x.w0;

/* JADX INFO: renamed from: u.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ImmutableImageInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1383d extends M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w0 f19987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f19988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f19990d;

    C1383d(w0 w0Var, long j5, int i5, Matrix matrix) {
        if (w0Var == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.f19987a = w0Var;
        this.f19988b = j5;
        this.f19989c = i5;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.f19990d = matrix;
    }

    @Override // p098u.M, p098u.H
    public w0 b() {
        return this.f19987a;
    }

    @Override // p098u.M, p098u.H
    public long c() {
        return this.f19988b;
    }

    @Override // p098u.M, p098u.H
    public int d() {
        return this.f19989c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof M) {
            M m5 = (M) obj;
            if (this.f19987a.equals(m5.b()) && this.f19988b == m5.c() && this.f19989c == m5.d() && this.f19990d.equals(m5.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // p098u.M
    public Matrix f() {
        return this.f19990d;
    }

    public int hashCode() {
        int iHashCode = (this.f19987a.hashCode() ^ 1000003) * 1000003;
        long j5 = this.f19988b;
        return this.f19990d.hashCode() ^ ((((iHashCode ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003) ^ this.f19989c) * 1000003);
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f19987a + ", timestamp=" + this.f19988b + ", rotationDegrees=" + this.f19989c + ", sensorToBufferTransformMatrix=" + this.f19990d + "}";
    }
}
