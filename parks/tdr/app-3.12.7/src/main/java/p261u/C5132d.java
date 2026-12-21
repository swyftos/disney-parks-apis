package p261u;

import android.graphics.Matrix;
import p300x.w0;

/* JADX INFO: renamed from: u.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ImmutableImageInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5132d extends M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w0 f54668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f54669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f54670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f54671d;

    C5132d(w0 w0Var, long j10, int i10, Matrix matrix) {
        if (w0Var == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.f54668a = w0Var;
        this.f54669b = j10;
        this.f54670c = i10;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.f54671d = matrix;
    }

    @Override // p261u.M, p261u.H
    public w0 b() {
        return this.f54668a;
    }

    @Override // p261u.M, p261u.H
    public long c() {
        return this.f54669b;
    }

    @Override // p261u.M, p261u.H
    public int d() {
        return this.f54670c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof M) {
            M m10 = (M) obj;
            if (this.f54668a.equals(m10.b()) && this.f54669b == m10.c() && this.f54670c == m10.d() && this.f54671d.equals(m10.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // p261u.M
    public Matrix f() {
        return this.f54671d;
    }

    public int hashCode() {
        int iHashCode = (this.f54668a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f54669b;
        return this.f54671d.hashCode() ^ ((((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f54670c) * 1000003);
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f54668a + ", timestamp=" + this.f54669b + ", rotationDegrees=" + this.f54670c + ", sensorToBufferTransformMatrix=" + this.f54671d + "}";
    }
}
