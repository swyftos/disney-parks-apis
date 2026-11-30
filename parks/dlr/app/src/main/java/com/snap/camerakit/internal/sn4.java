package com.snap.camerakit.internal;

import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sn4 implements kq3 {
    public final Surface a;
    public final o53 b;
    public final zb3 c;
    public final boolean d;
    public final EGLSurface e;
    public uf2 f;

    public sn4(Surface surface, o53 o53Var, zb3 zb3Var, boolean z) throws q72 {
        vc0.j(surface, "surface");
        vc0.j(o53Var, "egl14ContextWrapper");
        vc0.j(zb3Var, "gles20Wrapper");
        this.a = surface;
        this.b = o53Var;
        this.c = zb3Var;
        this.d = z;
        y35 y35Var = (y35) o53Var;
        EGLSurface eGLSurfaceA = wf3.a(y35Var.b, y35Var.d, surface, new int[]{12344});
        if (eGLSurfaceA == null) {
            throw new q72("Could not create a window surface");
        }
        this.e = eGLSurfaceA;
    }

    @Override // com.snap.camerakit.internal.kq3
    public final void a(long j) throws q72 {
        o53 o53Var = this.b;
        EGLSurface eGLSurface = this.e;
        y35 y35Var = (y35) o53Var;
        y35Var.getClass();
        vc0.j(eGLSurface, "eglSurface");
        wf3.g(y35Var.b, eGLSurface, j);
    }

    @Override // com.snap.camerakit.internal.kq3
    public final Surface c() {
        return this.a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws q72 {
        o53 o53Var = this.b;
        EGLSurface eGLSurface = this.e;
        y35 y35Var = (y35) o53Var;
        y35Var.getClass();
        vc0.j(eGLSurface, "eglSurface");
        wf3.e(y35Var.b, eGLSurface);
        if (this.d) {
            this.a.release();
        }
    }

    @Override // com.snap.camerakit.internal.kq3
    public final boolean d() throws q72 {
        boolean zJ;
        o53 o53Var = this.b;
        EGLSurface eGLSurface = this.e;
        y35 y35Var = (y35) o53Var;
        y35Var.getClass();
        vc0.j(eGLSurface, "eglSurface");
        EGLDisplay eGLDisplay = y35Var.b;
        vc0.j(eGLDisplay, "eglDisplay");
        synchronized (e14.a) {
            zJ = wf3.j(eGLDisplay, eGLSurface);
        }
        wf3.h("eglSwapBuffers", zJ);
        return zJ;
    }

    @Override // com.snap.camerakit.internal.kq3
    public final uf2 i() throws q72 {
        o53 o53Var = this.b;
        EGLSurface eGLSurface = this.e;
        y35 y35Var = (y35) o53Var;
        y35Var.getClass();
        vc0.j(eGLSurface, "eglSurface");
        int[] iArr = new int[2];
        wf3.f(y35Var.b, eGLSurface, 12375, iArr, 0);
        wf3.f(y35Var.b, eGLSurface, 12374, iArr, 1);
        int i = iArr[0];
        int i2 = iArr[1];
        uf2 uf2Var = this.f;
        if (uf2Var != null && i == uf2Var.a && i2 == uf2Var.b) {
            return uf2Var;
        }
        uf2 uf2Var2 = new uf2(i, i2, new int[]{0, 0, i, i2}, this.c);
        this.f = uf2Var2;
        return uf2Var2;
    }

    @Override // com.snap.camerakit.internal.kq3
    public final void k() throws q72 {
        ((y35) this.b).a(this.e);
    }
}
