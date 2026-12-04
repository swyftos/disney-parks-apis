package G;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import p098u.C1402x;

/* JADX INFO: renamed from: G.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OpenGlRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0368z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Thread f1083c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected EGLConfig f1087g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Surface f1089i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AtomicBoolean f1081a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map<Surface, I.g> f1082b = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected EGLDisplay f1084d = EGL14.EGL_NO_DISPLAY;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected EGLContext f1085e = EGL14.EGL_NO_CONTEXT;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int[] f1086f = I.d.f1278a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected EGLSurface f1088h = EGL14.EGL_NO_SURFACE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected Map<I.d.e, I.d.f> f1090j = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected I.d.f f1091k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected I.d.e f1092l = I.d.e.UNKNOWN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1093m = -1;

    private void a(int i5) {
        GLES20.glActiveTexture(33984);
        I.d.g("glActiveTexture");
        GLES20.glBindTexture(36197, i5);
        I.d.g("glBindTexture");
    }

    private void b(C1402x c1402x, I.e.a aVar) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f1084d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.f1084d, iArr, 0, iArr, 1)) {
            this.f1084d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        if (aVar != null) {
            aVar.c(iArr[0] + "." + iArr[1]);
        }
        int i5 = c1402x.d() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f1084d, new int[]{12324, i5, 12323, i5, 12322, i5, 12321, c1402x.d() ? 2 : 8, 12325, 0, 12326, 0, 12352, c1402x.d() ? 64 : 4, 12610, c1402x.d() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f1084d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, c1402x.d() ? 3 : 2, 12344}, 0);
        I.d.f("eglCreateContext");
        this.f1087g = eGLConfig;
        this.f1085e = eGLContextEglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext(this.f1084d, eGLContextEglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    private void d() {
        EGLDisplay eGLDisplay = this.f1084d;
        EGLConfig eGLConfig = this.f1087g;
        Objects.requireNonNull(eGLConfig);
        this.f1088h = I.d.n(eGLDisplay, eGLConfig, 1, 1);
    }

    private p062m0.d<String, String> e(C1402x c1402x) {
        I.d.i(this.f1081a, false);
        try {
            b(c1402x, null);
            d();
            i(this.f1088h);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.f1084d, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new p062m0.d<>(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e5) {
            p098u.O.m("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e5.getMessage(), e5);
            return new p062m0.d<>("", "");
        } finally {
            l();
        }
    }

    private void l() {
        Iterator<I.d.f> it = this.f1090j.values().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.f1090j = Collections.EMPTY_MAP;
        this.f1091k = null;
        if (!Objects.equals(this.f1084d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f1084d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (I.g gVar : this.f1082b.values()) {
                if (!Objects.equals(gVar.a(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.f1084d, gVar.a())) {
                    I.d.e("eglDestroySurface");
                }
            }
            this.f1082b.clear();
            if (!Objects.equals(this.f1088h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f1084d, this.f1088h);
                this.f1088h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.f1085e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.f1084d, this.f1085e);
                this.f1085e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f1084d);
            this.f1084d = EGL14.EGL_NO_DISPLAY;
        }
        this.f1087g = null;
        this.f1093m = -1;
        this.f1092l = I.d.e.UNKNOWN;
        this.f1089i = null;
        this.f1083c = null;
    }

    private void q(ByteBuffer byteBuffer, Size size, float[] fArr) {
        p062m0.h.b(byteBuffer.capacity() == (size.getWidth() * size.getHeight()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        p062m0.h.b(byteBuffer.isDirect(), "ByteBuffer is not direct.");
        int iU = I.d.u();
        GLES20.glActiveTexture(33985);
        I.d.g("glActiveTexture");
        GLES20.glBindTexture(3553, iU);
        I.d.g("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, size.getWidth(), size.getHeight(), 0, 6407, 5121, null);
        I.d.g("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int iT = I.d.t();
        GLES20.glBindFramebuffer(36160, iT);
        I.d.g("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iU, 0);
        I.d.g("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        I.d.g("glActiveTexture");
        GLES20.glBindTexture(36197, this.f1093m);
        I.d.g("glBindTexture");
        this.f1089i = null;
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
        GLES20.glScissor(0, 0, size.getWidth(), size.getHeight());
        I.d.f fVar = (I.d.f) p062m0.h.g(this.f1091k);
        if (fVar instanceof I.d.g) {
            ((I.d.g) fVar).h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        I.d.g("glDrawArrays");
        GLES20.glReadPixels(0, 0, size.getWidth(), size.getHeight(), 6408, 5121, byteBuffer);
        I.d.g("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        I.d.s(iU);
        I.d.r(iT);
        a(this.f1093m);
    }

    protected I.g c(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.f1084d;
            EGLConfig eGLConfig = this.f1087g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceQ = I.d.q(eGLDisplay, eGLConfig, surface, this.f1086f);
            Size sizeX = I.d.x(this.f1084d, eGLSurfaceQ);
            return I.g.d(eGLSurfaceQ, sizeX.getWidth(), sizeX.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e5) {
            p098u.O.m("OpenGlRenderer", "Failed to create EGL surface: " + e5.getMessage(), e5);
            return null;
        }
    }

    protected I.g f(Surface surface) {
        p062m0.h.j(this.f1082b.containsKey(surface), "The surface is not registered.");
        I.g gVar = this.f1082b.get(surface);
        Objects.requireNonNull(gVar);
        return gVar;
    }

    public int g() {
        I.d.i(this.f1081a, true);
        I.d.h(this.f1083c);
        return this.f1093m;
    }

    public I.e h(C1402x c1402x, Map<I.d.e, C> map) {
        I.d.i(this.f1081a, false);
        I.e.a aVarA = I.e.a();
        try {
            if (c1402x.d()) {
                p062m0.d<String, String> dVarE = e(c1402x);
                String str = (String) p062m0.h.g(dVarE.f18202a);
                String str2 = (String) p062m0.h.g(dVarE.f18203b);
                if (!str.contains("GL_EXT_YUV_target")) {
                    p098u.O.l("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    c1402x = C1402x.f20154d;
                }
                this.f1086f = I.d.k(str2, c1402x);
                aVarA.d(str);
                aVarA.b(str2);
            }
            b(c1402x, aVarA);
            d();
            i(this.f1088h);
            aVarA.e(I.d.w());
            this.f1090j = I.d.o(c1402x, map);
            int iP = I.d.p();
            this.f1093m = iP;
            s(iP);
            this.f1083c = Thread.currentThread();
            this.f1081a.set(true);
            return aVarA.a();
        } catch (IllegalArgumentException | IllegalStateException e5) {
            l();
            throw e5;
        }
    }

    protected void i(EGLSurface eGLSurface) {
        p062m0.h.g(this.f1084d);
        p062m0.h.g(this.f1085e);
        if (!EGL14.eglMakeCurrent(this.f1084d, eGLSurface, eGLSurface, this.f1085e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public void j(Surface surface) {
        I.d.i(this.f1081a, true);
        I.d.h(this.f1083c);
        if (this.f1082b.containsKey(surface)) {
            return;
        }
        this.f1082b.put(surface, I.d.f1289l);
    }

    public void k() {
        if (this.f1081a.getAndSet(false)) {
            I.d.h(this.f1083c);
            l();
        }
    }

    protected void m(Surface surface, boolean z4) {
        if (this.f1089i == surface) {
            this.f1089i = null;
            i(this.f1088h);
        }
        I.g gVarRemove = z4 ? this.f1082b.remove(surface) : this.f1082b.put(surface, I.d.f1289l);
        if (gVarRemove == null || gVarRemove == I.d.f1289l) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.f1084d, gVarRemove.a());
        } catch (RuntimeException e5) {
            p098u.O.m("OpenGlRenderer", "Failed to destroy EGL surface: " + e5.getMessage(), e5);
        }
    }

    public void n(long j5, float[] fArr, Surface surface) {
        I.d.i(this.f1081a, true);
        I.d.h(this.f1083c);
        I.g gVarF = f(surface);
        if (gVarF == I.d.f1289l) {
            gVarF = c(surface);
            if (gVarF == null) {
                return;
            } else {
                this.f1082b.put(surface, gVarF);
            }
        }
        if (surface != this.f1089i) {
            i(gVarF.a());
            this.f1089i = surface;
            GLES20.glViewport(0, 0, gVarF.c(), gVarF.b());
            GLES20.glScissor(0, 0, gVarF.c(), gVarF.b());
        }
        I.d.f fVar = (I.d.f) p062m0.h.g(this.f1091k);
        if (fVar instanceof I.d.g) {
            ((I.d.g) fVar).h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        I.d.g("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.f1084d, gVarF.a(), j5);
        if (EGL14.eglSwapBuffers(this.f1084d, gVarF.a())) {
            return;
        }
        p098u.O.l("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m(surface, false);
    }

    public void o(I.d.e eVar) {
        I.d.i(this.f1081a, true);
        I.d.h(this.f1083c);
        if (this.f1092l != eVar) {
            this.f1092l = eVar;
            s(this.f1093m);
        }
    }

    public Bitmap p(Size size, float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(size.getWidth() * size.getHeight() * 4);
        q(byteBufferAllocateDirect, size, fArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.j(bitmapCreateBitmap, byteBufferAllocateDirect, size.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public void r(Surface surface) {
        I.d.i(this.f1081a, true);
        I.d.h(this.f1083c);
        m(surface, true);
    }

    protected void s(int i5) {
        I.d.f fVar = this.f1090j.get(this.f1092l);
        if (fVar == null) {
            throw new IllegalStateException("Unable to configure program for input format: " + this.f1092l);
        }
        if (this.f1091k != fVar) {
            this.f1091k = fVar;
            fVar.f();
            Log.d("OpenGlRenderer", "Using program for input format " + this.f1092l + ": " + this.f1091k);
        }
        a(i5);
    }
}
