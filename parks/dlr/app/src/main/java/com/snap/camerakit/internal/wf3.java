package com.snap.camerakit.internal;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLUtils;
import android.view.Surface;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wf3 {
    public static EGLSurface a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Surface surface, int[] iArr) throws q72 {
        EGLSurface eGLSurfaceEglCreateWindowSurface;
        synchronized (e14.a) {
            eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, iArr, 0);
        }
        h("eglCreateWindowSurface", true);
        return eGLSurfaceEglCreateWindowSurface;
    }

    public static EGLSurface b(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int[] iArr) throws q72 {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        synchronized (e14.a) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, iArr, 0);
        }
        h("eglCreatePbufferSurface", true);
        return eGLSurfaceEglCreatePbufferSurface;
    }

    public static void c() throws q72 {
        boolean zEglReleaseThread;
        synchronized (e14.a) {
            zEglReleaseThread = EGL14.eglReleaseThread();
        }
        h("eglReleaseThread", zEglReleaseThread);
    }

    public static void d(EGLDisplay eGLDisplay) throws q72 {
        vc0.j(eGLDisplay, "eglDisplay");
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        vc0.i(eGLSurface, "EGL_NO_SURFACE");
        EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
        vc0.i(eGLSurface2, "EGL_NO_SURFACE");
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        vc0.i(eGLContext, "EGL_NO_CONTEXT");
        i(eGLDisplay, eGLSurface, eGLSurface2, eGLContext);
    }

    public static void e(EGLDisplay eGLDisplay, EGLSurface eGLSurface) throws q72 {
        boolean zEglDestroySurface;
        synchronized (e14.a) {
            zEglDestroySurface = EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
        }
        h("eglDestroySurface", zEglDestroySurface);
    }

    public static void f(EGLDisplay eGLDisplay, EGLSurface eGLSurface, int i, int[] iArr, int i2) throws q72 {
        h("eglQuerySurface", EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i, iArr, i2));
    }

    public static void g(EGLDisplay eGLDisplay, EGLSurface eGLSurface, long j) throws q72 {
        h("eglPresentationTimeANDROID", EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j));
    }

    public static void h(String str, boolean z) throws q72 {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288 && z) {
            return;
        }
        r90 r90Var = fu0.a;
        r90Var.c("Egl14Wrapper", str + ": glError " + iEglGetError + ' ' + GLUtils.getEGLErrorString(iEglGetError), new Object[0]);
        if (iEglGetError == 12291) {
            r90Var.c("Egl14Wrapper", t2.a(), new Object[0]);
        }
        throw new q72("Command: " + str + ", EGL error: " + GLUtils.getEGLErrorString(iEglGetError));
    }

    public static boolean i(EGLDisplay eGLDisplay, EGLSurface eGLSurface, EGLSurface eGLSurface2, EGLContext eGLContext) throws q72 {
        boolean zK;
        vc0.j(eGLSurface, "drawSurface");
        vc0.j(eGLSurface2, "readSurface");
        vc0.j(eGLContext, "eglContext");
        synchronized (e14.a) {
            zK = k(eGLDisplay, eGLSurface, eGLSurface2, eGLContext);
        }
        h("eglMakeCurrent", zK);
        return zK;
    }

    public static boolean j(EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        boolean zEglSwapBuffers;
        synchronized (e14.a) {
            zEglSwapBuffers = EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        }
        return zEglSwapBuffers;
    }

    public static boolean k(EGLDisplay eGLDisplay, EGLSurface eGLSurface, EGLSurface eGLSurface2, EGLContext eGLContext) {
        boolean zEglMakeCurrent;
        synchronized (e14.a) {
            zEglMakeCurrent = EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface2, eGLContext);
        }
        return zEglMakeCurrent;
    }
}
