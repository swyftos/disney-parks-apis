package com.snap.camerakit.internal;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y35 implements o53 {
    public final wf3 a;
    public EGLDisplay b;
    public EGLContext c;
    public EGLConfig d;
    public EGLSurface e;

    public y35(ym3 ym3Var, wf3 wf3Var) throws q72 {
        EGLContext eGLContextEglCreateContext;
        vc0.j(ym3Var, "glesVersion");
        this.a = wf3Var;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        wf3.h("eglGetDisplay", true);
        vc0.i(eGLDisplayEglGetDisplay, "eglGetDisplay(display).a…Display\", true)\n        }");
        this.b = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new q72("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        boolean zEglInitialize = EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
        wf3.h("eglInitialize", zEglInitialize);
        if (!zEglInitialize) {
            EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
            vc0.i(eGLDisplay, "EGL_NO_DISPLAY");
            this.b = eGLDisplay;
            throw new q72("Unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(this.b, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12610, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
        wf3.h("eglChooseConfig", zEglChooseConfig);
        if (!zEglChooseConfig) {
            throw new q72("unable to find RGB888+recordable ES2 EGL config");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.d = eGLConfig;
        int[] iArr2 = {12440, ym3Var == ym3.GLES30 ? 3 : 2, 12344};
        EGLDisplay eGLDisplay2 = this.b;
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        synchronized (e14.a) {
            eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, iArr2, 0);
        }
        wf3.h("eglCreateContext", true);
        this.c = eGLContextEglCreateContext;
        if (eGLContextEglCreateContext == null || eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT) {
            throw new q72(String.format("Null context? %b; NO_CONTEXT? %b; requested version %s", Arrays.copyOf(new Object[]{Boolean.valueOf(this.c == null), Boolean.valueOf(this.c == EGL14.EGL_NO_CONTEXT), ym3Var.toString()}, 3)));
        }
    }

    public final void a(EGLSurface eGLSurface) throws q72 {
        u92 u92Var;
        vc0.j(eGLSurface, "eglSurface");
        EGLContext eGLContext = this.c;
        if (eGLContext == null) {
            u92Var = null;
        } else {
            if (!wf3.i(this.b, eGLSurface, eGLSurface, eGLContext)) {
                throw new q72("eglMakeCurrent failed");
            }
            u92Var = u92.a;
        }
        if (u92Var == null) {
            throw new q72("Cannot call makeCurrent without an EGL context");
        }
    }

    public final void b() throws q72 {
        EGLDisplay eGLDisplay = this.b;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        vc0.i(eGLSurface, "EGL_NO_SURFACE");
        EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
        vc0.i(eGLSurface2, "EGL_NO_SURFACE");
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        vc0.i(eGLContext, "EGL_NO_CONTEXT");
        wf3.i(eGLDisplay, eGLSurface, eGLSurface2, eGLContext);
        EGLContext eGLContext2 = this.c;
        if (eGLContext2 == null) {
            throw new q72("Cannot call makeCurrent without an EGL context");
        }
        try {
            EGLSurface eGLSurfaceB = this.e;
            if (eGLSurfaceB == null || eGLSurfaceB == EGL14.EGL_NO_SURFACE) {
                eGLSurfaceB = wf3.b(this.b, this.d, new int[]{12375, 1, 12374, 1, 12344});
                if (eGLSurfaceB == null) {
                    throw new q72("Could not create a pBuffer surface");
                }
                this.e = eGLSurfaceB;
            }
            wf3.i(this.b, eGLSurfaceB, eGLSurfaceB, eGLContext2);
        } catch (q72 unused) {
            EGLDisplay eGLDisplay2 = this.b;
            EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
            vc0.i(eGLSurface3, "EGL_NO_SURFACE");
            EGLSurface eGLSurface4 = EGL14.EGL_NO_SURFACE;
            vc0.i(eGLSurface4, "EGL_NO_SURFACE");
            wf3.i(eGLDisplay2, eGLSurface3, eGLSurface4, eGLContext2);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws q72 {
        boolean zEglDestroyContext;
        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
        wf3.h("eglGetCurrentContext", true);
        vc0.i(eGLContextEglGetCurrentContext, "eglGetCurrentContext().a…Context\", true)\n        }");
        if (eGLContextEglGetCurrentContext.equals(this.c)) {
            EGLDisplay eGLDisplay = this.b;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            vc0.i(eGLSurface, "EGL_NO_SURFACE");
            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            vc0.i(eGLSurface2, "EGL_NO_SURFACE");
            EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
            vc0.i(eGLContext, "EGL_NO_CONTEXT");
            wf3.i(eGLDisplay, eGLSurface, eGLSurface2, eGLContext);
        }
        EGLSurface eGLSurface3 = this.e;
        if (eGLSurface3 != null) {
            wf3.e(this.b, eGLSurface3);
        }
        EGLDisplay eGLDisplay2 = this.b;
        EGLContext eGLContext2 = this.c;
        r90 r90Var = fu0.a;
        StringBuilder sb = new StringBuilder("eglDestroyContext eglContext:");
        sb.append(vc0.f(eGLContext2, EGL14.EGL_NO_CONTEXT) ? "NO_CONTEXT" : eGLContext2);
        sb.append(" thread:");
        Thread threadCurrentThread = Thread.currentThread();
        vc0.i(threadCurrentThread, "currentThread()");
        sb.append(threadCurrentThread.getId() + '(' + threadCurrentThread.getName() + ')');
        r90Var.a("Egl14Wrapper", sb.toString(), new Object[0]);
        synchronized (e14.a) {
            zEglDestroyContext = EGL14.eglDestroyContext(eGLDisplay2, eGLContext2);
        }
        wf3.h("eglDestroyContext", zEglDestroyContext);
        wf3.c();
        EGLDisplay eGLDisplay3 = EGL14.EGL_NO_DISPLAY;
        vc0.i(eGLDisplay3, "EGL_NO_DISPLAY");
        this.b = eGLDisplay3;
        this.c = EGL14.EGL_NO_CONTEXT;
        this.e = null;
        this.d = null;
    }
}
