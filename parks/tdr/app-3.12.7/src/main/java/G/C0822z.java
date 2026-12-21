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
import p261u.C5151x;

/* JADX INFO: renamed from: G.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OpenGlRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C0822z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Thread f2224c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected EGLConfig f2228g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Surface f2230i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AtomicBoolean f2222a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map<Surface, I.g> f2223b = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected EGLDisplay f2225d = EGL14.EGL_NO_DISPLAY;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected EGLContext f2226e = EGL14.EGL_NO_CONTEXT;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int[] f2227f = I.d.f2641a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected EGLSurface f2229h = EGL14.EGL_NO_SURFACE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected Map<I.d.e, I.d.f> f2231j = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected I.d.f f2232k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected I.d.e f2233l = I.d.e.UNKNOWN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2234m = -1;

    private void a(int i10) {
        GLES20.glActiveTexture(33984);
        I.d.g("glActiveTexture");
        GLES20.glBindTexture(36197, i10);
        I.d.g("glBindTexture");
    }

    private void b(C5151x c5151x, I.e.a aVar) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f2225d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.f2225d, iArr, 0, iArr, 1)) {
            this.f2225d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        if (aVar != null) {
            aVar.c(iArr[0] + "." + iArr[1]);
        }
        int i10 = c5151x.d() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f2225d, new int[]{12324, i10, 12323, i10, 12322, i10, 12321, c5151x.d() ? 2 : 8, 12325, 0, 12326, 0, 12352, c5151x.d() ? 64 : 4, 12610, c5151x.d() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f2225d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, c5151x.d() ? 3 : 2, 12344}, 0);
        I.d.f("eglCreateContext");
        this.f2228g = eGLConfig;
        this.f2226e = eGLContextEglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext(this.f2225d, eGLContextEglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    private void d() {
        EGLDisplay eGLDisplay = this.f2225d;
        EGLConfig eGLConfig = this.f2228g;
        Objects.requireNonNull(eGLConfig);
        this.f2229h = I.d.n(eGLDisplay, eGLConfig, 1, 1);
    }

    private p146l0.d<String, String> e(C5151x c5151x) {
        I.d.i(this.f2222a, false);
        try {
            b(c5151x, null);
            d();
            i(this.f2229h);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.f2225d, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new p146l0.d<>(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e10) {
            p261u.O.m("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e10.getMessage(), e10);
            return new p146l0.d<>("", "");
        } finally {
            l();
        }
    }

    private void l() {
        Iterator<I.d.f> it = this.f2231j.values().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.f2231j = Collections.EMPTY_MAP;
        this.f2232k = null;
        if (!Objects.equals(this.f2225d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f2225d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (I.g gVar : this.f2223b.values()) {
                if (!Objects.equals(gVar.a(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.f2225d, gVar.a())) {
                    I.d.e("eglDestroySurface");
                }
            }
            this.f2223b.clear();
            if (!Objects.equals(this.f2229h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f2225d, this.f2229h);
                this.f2229h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.f2226e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.f2225d, this.f2226e);
                this.f2226e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f2225d);
            this.f2225d = EGL14.EGL_NO_DISPLAY;
        }
        this.f2228g = null;
        this.f2234m = -1;
        this.f2233l = I.d.e.UNKNOWN;
        this.f2230i = null;
        this.f2224c = null;
    }

    private void q(ByteBuffer byteBuffer, Size size, float[] fArr) {
        p146l0.h.b(byteBuffer.capacity() == (size.getWidth() * size.getHeight()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        p146l0.h.b(byteBuffer.isDirect(), "ByteBuffer is not direct.");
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
        GLES20.glBindTexture(36197, this.f2234m);
        I.d.g("glBindTexture");
        this.f2230i = null;
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
        GLES20.glScissor(0, 0, size.getWidth(), size.getHeight());
        I.d.f fVar = (I.d.f) p146l0.h.g(this.f2232k);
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
        a(this.f2234m);
    }

    protected I.g c(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.f2225d;
            EGLConfig eGLConfig = this.f2228g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceQ = I.d.q(eGLDisplay, eGLConfig, surface, this.f2227f);
            Size sizeX = I.d.x(this.f2225d, eGLSurfaceQ);
            return I.g.d(eGLSurfaceQ, sizeX.getWidth(), sizeX.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e10) {
            p261u.O.m("OpenGlRenderer", "Failed to create EGL surface: " + e10.getMessage(), e10);
            return null;
        }
    }

    protected I.g f(Surface surface) {
        p146l0.h.j(this.f2223b.containsKey(surface), "The surface is not registered.");
        I.g gVar = this.f2223b.get(surface);
        Objects.requireNonNull(gVar);
        return gVar;
    }

    public int g() {
        I.d.i(this.f2222a, true);
        I.d.h(this.f2224c);
        return this.f2234m;
    }

    public I.e h(C5151x c5151x, Map<I.d.e, C> map) {
        I.d.i(this.f2222a, false);
        I.e.a aVarA = I.e.a();
        try {
            if (c5151x.d()) {
                p146l0.d<String, String> dVarE = e(c5151x);
                String str = (String) p146l0.h.g(dVarE.f47324a);
                String str2 = (String) p146l0.h.g(dVarE.f47325b);
                if (!str.contains("GL_EXT_YUV_target")) {
                    p261u.O.l("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    c5151x = C5151x.f54835d;
                }
                this.f2227f = I.d.k(str2, c5151x);
                aVarA.d(str);
                aVarA.b(str2);
            }
            b(c5151x, aVarA);
            d();
            i(this.f2229h);
            aVarA.e(I.d.w());
            this.f2231j = I.d.o(c5151x, map);
            int iP = I.d.p();
            this.f2234m = iP;
            s(iP);
            this.f2224c = Thread.currentThread();
            this.f2222a.set(true);
            return aVarA.a();
        } catch (IllegalArgumentException | IllegalStateException e10) {
            l();
            throw e10;
        }
    }

    protected void i(EGLSurface eGLSurface) {
        p146l0.h.g(this.f2225d);
        p146l0.h.g(this.f2226e);
        if (!EGL14.eglMakeCurrent(this.f2225d, eGLSurface, eGLSurface, this.f2226e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public void j(Surface surface) {
        I.d.i(this.f2222a, true);
        I.d.h(this.f2224c);
        if (this.f2223b.containsKey(surface)) {
            return;
        }
        this.f2223b.put(surface, I.d.f2652l);
    }

    public void k() {
        if (this.f2222a.getAndSet(false)) {
            I.d.h(this.f2224c);
            l();
        }
    }

    protected void m(Surface surface, boolean z10) {
        if (this.f2230i == surface) {
            this.f2230i = null;
            i(this.f2229h);
        }
        I.g gVarRemove = z10 ? this.f2223b.remove(surface) : this.f2223b.put(surface, I.d.f2652l);
        if (gVarRemove == null || gVarRemove == I.d.f2652l) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.f2225d, gVarRemove.a());
        } catch (RuntimeException e10) {
            p261u.O.m("OpenGlRenderer", "Failed to destroy EGL surface: " + e10.getMessage(), e10);
        }
    }

    public void n(long j10, float[] fArr, Surface surface) {
        I.d.i(this.f2222a, true);
        I.d.h(this.f2224c);
        I.g gVarF = f(surface);
        if (gVarF == I.d.f2652l) {
            gVarF = c(surface);
            if (gVarF == null) {
                return;
            } else {
                this.f2223b.put(surface, gVarF);
            }
        }
        if (surface != this.f2230i) {
            i(gVarF.a());
            this.f2230i = surface;
            GLES20.glViewport(0, 0, gVarF.c(), gVarF.b());
            GLES20.glScissor(0, 0, gVarF.c(), gVarF.b());
        }
        I.d.f fVar = (I.d.f) p146l0.h.g(this.f2232k);
        if (fVar instanceof I.d.g) {
            ((I.d.g) fVar).h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        I.d.g("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.f2225d, gVarF.a(), j10);
        if (EGL14.eglSwapBuffers(this.f2225d, gVarF.a())) {
            return;
        }
        p261u.O.l("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m(surface, false);
    }

    public void o(I.d.e eVar) {
        I.d.i(this.f2222a, true);
        I.d.h(this.f2224c);
        if (this.f2233l != eVar) {
            this.f2233l = eVar;
            s(this.f2234m);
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
        I.d.i(this.f2222a, true);
        I.d.h(this.f2224c);
        m(surface, true);
    }

    protected void s(int i10) {
        I.d.f fVar = this.f2231j.get(this.f2233l);
        if (fVar == null) {
            throw new IllegalStateException("Unable to configure program for input format: " + this.f2233l);
        }
        if (this.f2232k != fVar) {
            this.f2232k = fVar;
            fVar.f();
            Log.d("OpenGlRenderer", "Using program for input format " + this.f2233l + ": " + this.f2232k);
        }
        a(i10);
    }
}
