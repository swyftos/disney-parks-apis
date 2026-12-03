package I;

import android.opengl.EGLSurface;

/* JADX INFO: compiled from: AutoValue_OutputSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EGLSurface f1275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1277c;

    c(EGLSurface eGLSurface, int i5, int i6) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.f1275a = eGLSurface;
        this.f1276b = i5;
        this.f1277c = i6;
    }

    @Override // I.g
    public EGLSurface a() {
        return this.f1275a;
    }

    @Override // I.g
    public int b() {
        return this.f1277c;
    }

    @Override // I.g
    public int c() {
        return this.f1276b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f1275a.equals(gVar.a()) && this.f1276b == gVar.c() && this.f1277c == gVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f1277c ^ ((((this.f1275a.hashCode() ^ 1000003) * 1000003) ^ this.f1276b) * 1000003);
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.f1275a + ", width=" + this.f1276b + ", height=" + this.f1277c + "}";
    }
}
