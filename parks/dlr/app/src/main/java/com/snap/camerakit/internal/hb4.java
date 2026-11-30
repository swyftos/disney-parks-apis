package com.snap.camerakit.internal;

import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hb4 implements kq3 {
    public final o53 a;
    public final zb3 b;
    public final EGLSurface c;
    public uf2 d;

    public hb4(o53 o53Var, zb3 zb3Var) throws q72 {
        vc0.j(o53Var, "egl14ContextWrapper");
        vc0.j(zb3Var, "gles20Wrapper");
        this.a = o53Var;
        this.b = zb3Var;
        y35 y35Var = (y35) o53Var;
        EGLSurface eGLSurfaceB = wf3.b(y35Var.b, y35Var.d, new int[]{12375, 1, 12374, 1, 12344});
        if (eGLSurfaceB == null) {
            throw new q72("Could not create a pBuffer surface");
        }
        this.c = eGLSurfaceB;
    }

    @Override // com.snap.camerakit.internal.kq3
    public final void a(long j) throws q72 {
        o53 o53Var = this.a;
        EGLSurface eGLSurface = this.c;
        y35 y35Var = (y35) o53Var;
        y35Var.getClass();
        vc0.j(eGLSurface, "eglSurface");
        wf3.g(y35Var.b, eGLSurface, j);
    }

    @Override // com.snap.camerakit.internal.kq3
    public final Surface c() {
        throw new UnsupportedOperationException("No backing Surface available in EglPixelBufferInputSurface");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws q72 {
        o53 o53Var = this.a;
        EGLSurface eGLSurface = this.c;
        y35 y35Var = (y35) o53Var;
        y35Var.getClass();
        vc0.j(eGLSurface, "eglSurface");
        wf3.e(y35Var.b, eGLSurface);
    }

    @Override // com.snap.camerakit.internal.kq3
    public final boolean d() throws q72 {
        boolean zJ;
        o53 o53Var = this.a;
        EGLSurface eGLSurface = this.c;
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
        o53 o53Var = this.a;
        EGLSurface eGLSurface = this.c;
        y35 y35Var = (y35) o53Var;
        y35Var.getClass();
        vc0.j(eGLSurface, "eglSurface");
        int[] iArr = new int[2];
        wf3.f(y35Var.b, eGLSurface, 12375, iArr, 0);
        wf3.f(y35Var.b, eGLSurface, 12374, iArr, 1);
        int i = iArr[0];
        int i2 = iArr[1];
        uf2 uf2Var = this.d;
        if (uf2Var != null && i == uf2Var.a && i2 == uf2Var.b) {
            return uf2Var;
        }
        uf2 uf2Var2 = new uf2(i, i2, new int[]{0, 0, i, i2}, this.b);
        this.d = uf2Var2;
        return uf2Var2;
    }

    @Override // com.snap.camerakit.internal.kq3
    public final void k() throws q72 {
        ((y35) this.a).a(this.c);
    }
}
