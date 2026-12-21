package I;

import android.opengl.EGLSurface;

/* JADX INFO: compiled from: AutoValue_OutputSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EGLSurface f2638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2640c;

    c(EGLSurface eGLSurface, int i10, int i11) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.f2638a = eGLSurface;
        this.f2639b = i10;
        this.f2640c = i11;
    }

    @Override // I.g
    public EGLSurface a() {
        return this.f2638a;
    }

    @Override // I.g
    public int b() {
        return this.f2640c;
    }

    @Override // I.g
    public int c() {
        return this.f2639b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f2638a.equals(gVar.a()) && this.f2639b == gVar.c() && this.f2640c == gVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f2640c ^ ((((this.f2638a.hashCode() ^ 1000003) * 1000003) ^ this.f2639b) * 1000003);
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.f2638a + ", width=" + this.f2639b + ", height=" + this.f2640c + "}";
    }
}
