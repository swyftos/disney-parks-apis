package com.baidu.platform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import com.baidu.platform.comapi.util.EglConfigUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.nio.IntBuffer;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class GLTextureView extends TextureView implements TextureView.SurfaceTextureListener {
    public static final int DEBUG_CHECK_GL_ERROR = 1;
    public static final int DEBUG_LOG_GL_CALLS = 2;
    public static final int RENDERMODE_CONTINUOUSLY = 1;
    public static final int RENDERMODE_WHEN_DIRTY = 0;
    private static final h a = new h(null);
    private int b;
    private final View.OnLayoutChangeListener c;
    private final WeakReference<GLTextureView> d;
    private g e;
    private SurfaceRenderer f;
    private boolean g;
    private GLSurfaceView.EGLConfigChooser h;
    private GLSurfaceView.EGLContextFactory i;
    private GLSurfaceView.EGLWindowSurfaceFactory j;
    private GLSurfaceView.GLWrapper k;
    private int l;
    private int m;
    private boolean n;

    class a implements View.OnLayoutChangeListener {
        a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12) {
            GLTextureView gLTextureView = GLTextureView.this;
            gLTextureView.onSurfaceTextureSizeChanged(gLTextureView.getSurfaceTexture(), i3 - i, i4 - i2);
        }
    }

    private abstract class b implements GLSurfaceView.EGLConfigChooser {
        protected int[] a;

        public b(int[] iArr) {
            this.a = a(iArr);
        }

        private int[] a(int[] iArr) {
            if (GLTextureView.this.m != 2 && GLTextureView.this.m != 3) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i);
            iArr2[i] = 12352;
            if (GLTextureView.this.m == 2) {
                iArr2[length] = 4;
            } else {
                iArr2[length] = 64;
            }
            iArr2[length + 1] = 12344;
            return iArr2;
        }

        abstract EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.a, null, 0, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i = iArr[0];
            if (i <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i];
            if (!egl10.eglChooseConfig(eGLDisplay, this.a, eGLConfigArr, i, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            EGLConfig eGLConfigA = a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigA != null) {
                return eGLConfigA;
            }
            throw new IllegalArgumentException("No config chosen");
        }
    }

    @Instrumented
    private static class e implements GLSurfaceView.EGLWindowSurfaceFactory {
        private e() {
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e) {
                LogInstrumentation.e("GLTextureView", "eglCreateWindowSurface", e);
                return null;
            }
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    @Instrumented
    private static class f {
        private WeakReference<GLTextureView> a;
        EGL10 b;
        EGLDisplay c;
        EGLSurface d;
        EGLConfig e;
        EGLContext f;

        public f(WeakReference<GLTextureView> weakReference) {
            this.a = weakReference;
        }

        public static void a(String str, String str2, int i) {
        }

        private void d() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.b.eglMakeCurrent(this.c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            GLTextureView gLTextureView = this.a.get();
            if (gLTextureView != null) {
                gLTextureView.j.destroySurface(this.b, this.c, this.d);
            }
            this.d = null;
        }

        public boolean b() {
            LogInstrumentation.w("EglHelper", "createSurface()  tid=" + Thread.currentThread().getId());
            if (this.b == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.c == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.e == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            d();
            GLTextureView gLTextureView = this.a.get();
            if (gLTextureView != null) {
                this.d = gLTextureView.j.createWindowSurface(this.b, this.c, this.e, gLTextureView.getSurfaceTexture());
            } else {
                this.d = null;
            }
            EGLSurface eGLSurface = this.d;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.b.eglGetError() == 12299) {
                    LogInstrumentation.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.b.eglMakeCurrent(this.c, eGLSurface, eGLSurface, this.f)) {
                return true;
            }
            a("EGLHelper", "eglMakeCurrent", this.b.eglGetError());
            return false;
        }

        public void c() {
            LogInstrumentation.w("EglHelper", "destroySurface()  tid=" + Thread.currentThread().getId());
            d();
        }

        public void e() {
            LogInstrumentation.w("EglHelper", "finish() tid=" + Thread.currentThread().getId());
            if (this.f != null) {
                GLTextureView gLTextureView = this.a.get();
                if (gLTextureView != null) {
                    gLTextureView.i.destroyContext(this.b, this.c, this.f);
                }
                this.f = null;
            }
            EGLDisplay eGLDisplay = this.c;
            if (eGLDisplay != null) {
                this.b.eglTerminate(eGLDisplay);
                this.c = null;
            }
        }

        public void f() {
            LogInstrumentation.w("EglHelper", "start() tid=" + Thread.currentThread().getId());
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.b = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.c = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("eglGetDisplay failed");
            }
            if (!this.b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                throw new RuntimeException("eglInitialize failed");
            }
            GLTextureView gLTextureView = this.a.get();
            if (gLTextureView == null) {
                this.e = null;
                this.f = null;
            } else {
                this.e = gLTextureView.h.chooseConfig(this.b, this.c);
                this.f = gLTextureView.i.createContext(this.b, this.c, this.e);
            }
            EGLContext eGLContext = this.f;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f = null;
                a("createContext");
            }
            LogInstrumentation.w("EglHelper", "createContext " + this.f + " tid=" + Thread.currentThread().getId());
            this.d = null;
        }

        public int g() {
            if (this.b.eglSwapBuffers(this.c, this.d)) {
                return 12288;
            }
            return this.b.eglGetError();
        }

        GL a() {
            GL gl = this.f.getGL();
            GLTextureView gLTextureView = this.a.get();
            if (gLTextureView != null) {
                if (gLTextureView.k != null) {
                    gl = gLTextureView.k.wrap(gl);
                }
                if ((gLTextureView.l & 3) != 0) {
                    return GLDebugHelper.wrap(gl, (gLTextureView.l & 1) == 0 ? 0 : 1, (gLTextureView.l & 2) != 0 ? new i() : null);
                }
            }
            return gl;
        }

        private void a(String str) {
            b(str, this.b.eglGetError());
        }

        public static String a(String str, int i) {
            return str + " EGL failed code: " + i;
        }

        public static void b(String str, int i) {
            throw new RuntimeException(a(str, i));
        }
    }

    @Instrumented
    static class g extends Thread {
        private boolean a;
        private boolean b;
        private boolean c;
        private boolean d;
        private boolean e;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean o;
        private f r;
        private WeakReference<GLTextureView> s;
        private ArrayList<Runnable> p = new ArrayList<>();
        private boolean q = true;
        private int k = 0;
        private int l = 0;
        private boolean n = true;
        private int m = 1;

        g(WeakReference<GLTextureView> weakReference) {
            this.s = weakReference;
        }

        /* JADX WARN: Code duplicated, block: B:160:0x0359  */
        /* JADX WARN: Code duplicated, block: B:163:0x0362 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:166:0x0371 A[Catch: all -> 0x0250, TryCatch #0 {all -> 0x0250, blocks: (B:4:0x001c, B:5:0x001e, B:106:0x0248, B:110:0x0255, B:112:0x0264, B:113:0x0266, B:120:0x0275, B:123:0x0279, B:126:0x028f, B:128:0x02a0, B:135:0x02c2, B:137:0x02ed, B:139:0x02f5, B:141:0x0303, B:143:0x0311, B:147:0x031f, B:148:0x0328, B:155:0x0335, B:157:0x0339, B:161:0x035a, B:164:0x0364, B:166:0x0371, B:167:0x0373, B:173:0x037b, B:178:0x0392, B:6:0x001f, B:8:0x0023, B:19:0x0035, B:21:0x003d, B:104:0x0245, B:22:0x004b, B:24:0x0051, B:26:0x005c, B:28:0x0089, B:31:0x008f, B:33:0x00b3, B:36:0x00bf, B:39:0x00c5, B:42:0x00e7, B:44:0x00eb, B:46:0x00f5, B:48:0x00fb, B:50:0x0105, B:52:0x010a, B:54:0x0124, B:56:0x012e, B:58:0x0135, B:59:0x014d, B:61:0x0151, B:64:0x0157, B:66:0x0173, B:67:0x0176, B:68:0x0181, B:70:0x0185, B:73:0x018b, B:76:0x01af, B:77:0x01d1, B:79:0x01d7, B:83:0x01df, B:85:0x01e9, B:87:0x01ef, B:89:0x01f9, B:90:0x0200, B:91:0x0201, B:93:0x0205, B:95:0x0209, B:96:0x020f, B:98:0x0213, B:100:0x0217, B:102:0x021d, B:103:0x023b, B:176:0x0384, B:150:0x032a, B:151:0x032f, B:115:0x0268, B:116:0x026d, B:168:0x0374, B:169:0x0377), top: B:187:0x001c, inners: #2, #3, #4, #5 }] */
        /* JADX WARN: Code duplicated, block: B:195:0x0374 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:0x00e3  */
        private void c() throws InterruptedException {
            GL10 gl10;
            boolean z;
            int fps;
            long jCurrentTimeMillis;
            long j;
            Object obj;
            boolean z2;
            boolean z3;
            GLTextureView gLTextureView;
            g gVar = this;
            gVar.r = new f(gVar.s);
            gVar.h = false;
            gVar.i = false;
            boolean z4 = false;
            boolean z5 = false;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            int i = 0;
            int i2 = 0;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            GL10 gl11 = null;
            while (true) {
                Runnable runnableRemove = null;
                while (true) {
                    try {
                        synchronized (com.baidu.platform.b.a.a) {
                            while (true) {
                                if (gVar.a) {
                                    synchronized (com.baidu.platform.b.a.a) {
                                        gVar.k();
                                        gVar.j();
                                    }
                                    return;
                                }
                                if (!gVar.p.isEmpty()) {
                                    runnableRemove = gVar.p.remove(0);
                                    gl11 = gl11;
                                    break;
                                }
                                boolean z16 = gVar.d;
                                boolean z17 = gVar.c;
                                if (z16 != z17) {
                                    gVar.d = z17;
                                    com.baidu.platform.b.a.a.notifyAll();
                                    z2 = z17;
                                    LogInstrumentation.i("GLThread", "mPaused is now " + gVar.d + " tid=" + gVar.getId());
                                } else {
                                    z2 = false;
                                }
                                if (gVar.j) {
                                    LogInstrumentation.i("GLThread", "releasing EGL context because asked to tid=" + gVar.getId());
                                    gVar.k();
                                    gVar.j();
                                    gVar.j = false;
                                    z15 = true;
                                }
                                if (z4 != 0) {
                                    gVar.k();
                                    gVar.j();
                                    z3 = false;
                                }
                                if (z2) {
                                    z3 = z4;
                                    if (gVar.i) {
                                        LogInstrumentation.i("GLThread", "releasing EGL surface because paused tid=" + gVar.getId());
                                        gVar.k();
                                    } else {
                                        z3 = z4;
                                    }
                                } else {
                                    z3 = z4;
                                }
                                if (z2 && gVar.h && ((gLTextureView = gVar.s.get()) == null || !gLTextureView.n || GLTextureView.a.b())) {
                                    gVar.j();
                                    LogInstrumentation.i("GLThread", "releasing EGL context because paused tid=" + gVar.getId());
                                }
                                if (z2 && GLTextureView.a.c()) {
                                    gVar.r.e();
                                    LogInstrumentation.i("GLThread", "terminating EGL because paused tid=" + gVar.getId());
                                }
                                if (!gVar.e && !gVar.g) {
                                    LogInstrumentation.i("GLThread", "noticed surfaceView surface lost tid=" + gVar.getId());
                                    if (gVar.i) {
                                        gVar.k();
                                    }
                                    gVar.g = true;
                                    gVar.f = false;
                                    com.baidu.platform.b.a.a.notifyAll();
                                }
                                if (gVar.e && gVar.g) {
                                    LogInstrumentation.i("GLThread", "noticed surfaceView surface acquired tid=" + gVar.getId());
                                    gVar.g = false;
                                    com.baidu.platform.b.a.a.notifyAll();
                                }
                                if (z14) {
                                    LogInstrumentation.i("GLThread", "sending render notification tid=" + gVar.getId());
                                    gVar.o = true;
                                    com.baidu.platform.b.a.a.notifyAll();
                                    z13 = false;
                                    z14 = false;
                                }
                                if (gVar.f()) {
                                    if (!gVar.h) {
                                        if (z15) {
                                            z15 = false;
                                        } else if (GLTextureView.a.c(gVar)) {
                                            try {
                                                gVar.r.f();
                                                gVar.h = true;
                                                com.baidu.platform.b.a.a.notifyAll();
                                                z5 = true;
                                            } catch (RuntimeException e) {
                                                GLTextureView.a.a(gVar);
                                                throw e;
                                            }
                                        }
                                    }
                                    if (gVar.h && !gVar.i) {
                                        gVar.i = true;
                                        z10 = true;
                                        z11 = true;
                                        z12 = true;
                                    }
                                    if (gVar.i) {
                                        if (gVar.q) {
                                            i = gVar.k;
                                            i2 = gVar.l;
                                            LogInstrumentation.i("GLThread", "noticing that we want render notification tid=" + gVar.getId());
                                            gVar.q = false;
                                            z10 = true;
                                            z12 = true;
                                            z13 = true;
                                        }
                                        gVar.n = false;
                                        com.baidu.platform.b.a.a.notifyAll();
                                        z4 = z3;
                                        break;
                                    }
                                }
                                com.baidu.platform.b.a.a.wait();
                                gVar = this;
                                z4 = z3;
                                gl11 = gl11;
                            }
                        }
                        if (runnableRemove != null) {
                            break;
                        }
                        if (z10) {
                            LogInstrumentation.w("GLThread", "egl createSurface");
                            if (gVar.r.b()) {
                                z10 = false;
                            } else {
                                Object obj2 = com.baidu.platform.b.a.a;
                                synchronized (obj2) {
                                    gVar.f = true;
                                    obj2.notifyAll();
                                }
                                gl11 = gl11;
                            }
                        }
                        if (z11) {
                            GL10 gl12 = (GL10) gVar.r.a();
                            GLTextureView.a.a(gl12);
                            gl10 = gl12;
                            z11 = false;
                        } else {
                            gl10 = gl11;
                        }
                        if (z5) {
                            LogInstrumentation.w("GLThread", "onSurfaceCreated");
                            GLTextureView gLTextureView2 = gVar.s.get();
                            if (gLTextureView2 != null) {
                                z = false;
                                gLTextureView2.f.onSurfaceCreated(null, gLTextureView2.getWidth(), gLTextureView2.getHeight(), 0);
                            } else {
                                z = false;
                            }
                            z5 = z;
                        } else {
                            z4 = z4;
                            z = false;
                        }
                        if (z12) {
                            LogInstrumentation.w("GLThread", "onSurfaceChanged(" + i + ", " + i2 + ")");
                            GLTextureView gLTextureView3 = gVar.s.get();
                            if (gLTextureView3 != null) {
                                gLTextureView3.f.onSurfaceChanged(i, i2);
                            }
                            z12 = z;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        GLTextureView gLTextureView4 = gVar.s.get();
                        if (gLTextureView4 != null) {
                            gLTextureView4.f.onDrawFrame(gl10);
                            fps = gLTextureView4.getFPS();
                        } else {
                            fps = 60;
                        }
                        int iG = gVar.r.g();
                        if (iG == 12288) {
                            z4 = z4;
                            if (z13) {
                                z14 = true;
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (fps < 60 && fps > 0) {
                                j = ((long) (1000 / fps)) - (jCurrentTimeMillis - jCurrentTimeMillis2);
                                if (j > 1) {
                                    obj = com.baidu.platform.b.a.a;
                                    synchronized (obj) {
                                        obj.wait(j);
                                    }
                                }
                            }
                            gVar = this;
                            gl11 = gl10;
                        } else if (iG != 12302) {
                            f.a("GLThread", "eglSwapBuffers", iG);
                            Object obj3 = com.baidu.platform.b.a.a;
                            synchronized (obj3) {
                                gVar.f = true;
                                obj3.notifyAll();
                            }
                            z4 = z4;
                            if (z13) {
                                z14 = true;
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (fps < 60) {
                                j = ((long) (1000 / fps)) - (jCurrentTimeMillis - jCurrentTimeMillis2);
                                if (j > 1) {
                                    obj = com.baidu.platform.b.a.a;
                                    synchronized (obj) {
                                        obj.wait(j);
                                    }
                                }
                            }
                            gVar = this;
                            gl11 = gl10;
                        } else {
                            LogInstrumentation.i("GLThread", "egl context lost tid=" + gVar.getId());
                            z4 = true;
                            if (z13) {
                                z14 = true;
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (fps < 60) {
                                j = ((long) (1000 / fps)) - (jCurrentTimeMillis - jCurrentTimeMillis2);
                                if (j > 1) {
                                    obj = com.baidu.platform.b.a.a;
                                    synchronized (obj) {
                                        obj.wait(j);
                                    }
                                }
                            }
                            gVar = this;
                            gl11 = gl10;
                        }
                    } catch (Throwable th2) {
                        synchronized (com.baidu.platform.b.a.a) {
                            k();
                            j();
                            throw th2;
                        }
                    }
                }
                runnableRemove.run();
                gl11 = gl11;
            }
        }

        private boolean f() {
            if (this.d || !this.e || this.f || this.k <= 0 || this.l <= 0) {
                return false;
            }
            return this.n || this.m == 1;
        }

        private void j() {
            if (this.h) {
                this.r.e();
                this.h = false;
                GLTextureView.a.a(this);
            }
        }

        private void k() {
            if (this.i) {
                this.i = false;
                this.r.c();
            }
        }

        public int b() {
            int i;
            synchronized (com.baidu.platform.b.a.a) {
                i = this.m;
            }
            return i;
        }

        public void d() {
            Object obj = com.baidu.platform.b.a.a;
            synchronized (obj) {
                LogInstrumentation.i("GLThread", "onPause tid=" + getId());
                this.c = true;
                obj.notifyAll();
                while (!this.b && !this.d) {
                    LogInstrumentation.i("Main thread", "onPause waiting for mPaused.");
                    try {
                        com.baidu.platform.b.a.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void e() {
            Object obj = com.baidu.platform.b.a.a;
            synchronized (obj) {
                LogInstrumentation.i("GLThread", "onResume tid=" + getId());
                this.c = false;
                this.n = true;
                this.o = false;
                obj.notifyAll();
                while (!this.b && this.d && !this.o) {
                    LogInstrumentation.i("Main thread", "onResume waiting for !mPaused.");
                    try {
                        com.baidu.platform.b.a.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void g() {
            Object obj = com.baidu.platform.b.a.a;
            synchronized (obj) {
                this.a = true;
                obj.notifyAll();
                while (!this.b) {
                    try {
                        com.baidu.platform.b.a.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void h() {
            this.j = true;
            com.baidu.platform.b.a.a.notifyAll();
        }

        public void i() {
            Object obj = com.baidu.platform.b.a.a;
            synchronized (obj) {
                this.n = true;
                obj.notifyAll();
            }
        }

        public void l() {
            Object obj = com.baidu.platform.b.a.a;
            synchronized (obj) {
                this.e = true;
                obj.notifyAll();
                while (this.g && !this.b) {
                    try {
                        com.baidu.platform.b.a.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void m() {
            Object obj = com.baidu.platform.b.a.a;
            synchronized (obj) {
                this.e = false;
                obj.notifyAll();
                while (!this.g && !this.b) {
                    try {
                        com.baidu.platform.b.a.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                c();
            } catch (InterruptedException unused) {
            } finally {
                GLTextureView.a.b(this);
            }
        }

        public boolean a() {
            return this.h && this.i && f();
        }

        public void a(int i) {
            if (i >= 0 && i <= 1) {
                Object obj = com.baidu.platform.b.a.a;
                synchronized (obj) {
                    this.m = i;
                    obj.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("renderMode");
        }

        public void a(int i, int i2) {
            Object obj = com.baidu.platform.b.a.a;
            synchronized (obj) {
                this.k = i;
                this.l = i2;
                this.q = true;
                this.n = true;
                this.o = false;
                obj.notifyAll();
                while (!this.b && !this.d && !this.o && a()) {
                    LogInstrumentation.i("Main thread", "onWindowResize waiting for render complete from tid=" + getId());
                    try {
                        com.baidu.platform.b.a.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void a(Runnable runnable) {
            if (runnable != null) {
                Object obj = com.baidu.platform.b.a.a;
                synchronized (obj) {
                    this.p.add(runnable);
                    obj.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    @Instrumented
    private static class h {
        private static String a = "GLThreadManager";
        private static final Class b;
        private static final Method c;
        private boolean d;
        private int e;
        private boolean f;
        private boolean g;
        private boolean h;
        private g i;

        static {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                b = cls;
                Method declaredMethod = cls.getDeclaredMethod("getInt", String.class, Integer.TYPE);
                c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        private h() {
        }

        public void a(g gVar) {
            if (this.i == gVar) {
                this.i = null;
            }
            com.baidu.platform.b.a.a.notifyAll();
        }

        public void b(g gVar) {
            Object obj = com.baidu.platform.b.a.a;
            synchronized (obj) {
                try {
                    gVar.b = true;
                    if (this.i == gVar) {
                        this.i = null;
                    }
                    obj.notifyAll();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public boolean c(g gVar) {
            g gVar2 = this.i;
            if (gVar2 == gVar || gVar2 == null) {
                this.i = gVar;
                com.baidu.platform.b.a.a.notifyAll();
                return true;
            }
            a();
            if (this.g) {
                return true;
            }
            g gVar3 = this.i;
            if (gVar3 == null) {
                return false;
            }
            gVar3.h();
            return false;
        }

        /* synthetic */ h(a aVar) {
            this();
        }

        public void a(GL10 gl10) {
            Object obj = com.baidu.platform.b.a.a;
            synchronized (obj) {
                try {
                    if (!this.f) {
                        a();
                        String strGlGetString = gl10.glGetString(7937);
                        if (this.e < 131072) {
                            this.g = !strGlGetString.startsWith("Q3Dimension MSM7500 ");
                            obj.notifyAll();
                        }
                        this.h = !this.g;
                        LogInstrumentation.w(a, "checkGLDriver renderer = \"" + strGlGetString + "\" multipleContextsAllowed = " + this.g + " mLimitedGLESContexts = " + this.h);
                        this.f = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public boolean b() {
            boolean z;
            synchronized (com.baidu.platform.b.a.a) {
                z = this.h;
            }
            return z;
        }

        public boolean c() {
            boolean z;
            synchronized (com.baidu.platform.b.a.a) {
                a();
                z = !this.g;
            }
            return z;
        }

        private void a() {
            if (this.d) {
                return;
            }
            try {
                this.e = ((Integer) c.invoke(null, "ro.opengles.version", 0)).intValue();
            } catch (Exception unused) {
                this.e = 65536;
            }
            if (this.e >= 131072) {
                this.g = true;
            }
            LogInstrumentation.w(a, "checkGLESVersion mGLESVersion = " + this.e + " mMultipleGLESContextsAllowed = " + this.g);
            this.d = true;
        }
    }

    static class i extends Writer {
        private StringBuilder a = new StringBuilder();

        i() {
        }

        private void a() {
            if (this.a.length() > 0) {
                StringBuilder sb = this.a;
                sb.delete(0, sb.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                char c = cArr[i + i3];
                if (c == '\n') {
                    a();
                } else {
                    this.a.append(c);
                }
            }
        }
    }

    private class j extends c {
        public j(boolean z) {
            super(8, 8, 8, 0, z ? 16 : 0, 0);
        }
    }

    public GLTextureView(Context context) {
        super(context);
        this.b = 60;
        this.c = new a();
        this.d = new WeakReference<>(this);
        c();
    }

    public Bitmap captureImageFromSurface(int i2, int i3, int i4, int i5, Object obj, Bitmap.Config config) {
        return a(i2, i3, i4, i5, (GL10) obj, config);
    }

    protected void finalize() throws Throwable {
        try {
            g gVar = this.e;
            if (gVar != null) {
                gVar.g();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.l;
    }

    public int getFPS() {
        return this.b;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.n;
    }

    public int getRenderMode() {
        return this.e.b();
    }

    @Override // android.view.TextureView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        LogInstrumentation.d("GLTextureView", "onAttachedToWindow reattach =" + this.g);
        if (this.g && this.f != null) {
            g gVar = this.e;
            int iB = gVar != null ? gVar.b() : 1;
            g gVar2 = new g(this.d);
            this.e = gVar2;
            if (iB != 1) {
                gVar2.a(iB);
            }
            this.e.start();
        }
        this.g = false;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        LogInstrumentation.d("GLTextureView", "onDetachedFromWindow");
        g gVar = this.e;
        if (gVar != null) {
            gVar.g();
        }
        this.g = true;
        super.onDetachedFromWindow();
    }

    public void onPause() {
        g gVar = this.e;
        if (gVar != null) {
            gVar.d();
        }
    }

    public void onResume() {
        g gVar = this.e;
        if (gVar != null) {
            gVar.e();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        surfaceCreated(surfaceTexture);
        surfaceChanged(surfaceTexture, 0, i2, i3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        surfaceDestroyed(surfaceTexture);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        surfaceChanged(surfaceTexture, 0, i2, i3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public void queueEvent(Runnable runnable) {
        g gVar = this.e;
        if (gVar != null) {
            gVar.a(runnable);
        }
    }

    public void requestRender() {
        g gVar = this.e;
        if (gVar != null) {
            gVar.i();
        }
    }

    public void setDebugFlags(int i2) {
        this.l = i2;
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        b();
        this.h = eGLConfigChooser;
    }

    public void setEGLContextClientVersion(int i2) {
        b();
        this.m = i2;
    }

    public void setEGLContextFactory(GLSurfaceView.EGLContextFactory eGLContextFactory) {
        b();
        this.i = eGLContextFactory;
    }

    public void setEGLWindowSurfaceFactory(GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory) {
        b();
        this.j = eGLWindowSurfaceFactory;
    }

    public void setFPS(int i2) {
        this.b = i2;
    }

    public void setGLWrapper(GLSurfaceView.GLWrapper gLWrapper) {
        this.k = gLWrapper;
    }

    public void setPreserveEGLContextOnPause(boolean z) {
        this.n = z;
    }

    public void setRenderMode(int i2) {
        this.e.a(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.baidu.platform.comapi.map.GLTextureView] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.baidu.platform.comapi.map.GLTextureView] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public void setRenderer(SurfaceRenderer surfaceRenderer) {
        ?? r2;
        b();
        if (this.h == null) {
            r2 = 8;
            try {
                try {
                    if (EglConfigUtils.isSupportConfig(8, 8, 8, 0, 24, 8, 0, 0)) {
                        GLTextureView gLTextureView = this;
                        gLTextureView.setEGLConfigChooser(8, 8, 8, 0, 24, 8);
                        r2 = gLTextureView;
                    } else {
                        GLTextureView gLTextureView2 = this;
                        gLTextureView2.setEGLConfigChooser(true);
                        r2 = gLTextureView2;
                    }
                } catch (IllegalArgumentException unused) {
                    r2.setEGLConfigChooser(true);
                }
            } catch (IllegalArgumentException unused2) {
                r2 = this;
            }
        } else {
            r2 = this;
        }
        a aVar = null;
        if (r2.i == null) {
            r2.i = new d(r2, aVar);
        }
        if (r2.j == null) {
            r2.j = new e(aVar);
        }
        r2.f = surfaceRenderer;
        g gVar = new g(r2.d);
        r2.e = gVar;
        gVar.start();
    }

    public void surfaceChanged(SurfaceTexture surfaceTexture, int i2, int i3, int i4) {
        g gVar = this.e;
        if (gVar != null) {
            gVar.a(i3, i4);
        }
    }

    public void surfaceCreated(SurfaceTexture surfaceTexture) {
        g gVar = this.e;
        if (gVar != null) {
            gVar.l();
        }
    }

    public void surfaceDestroyed(SurfaceTexture surfaceTexture) {
        g gVar = this.e;
        if (gVar != null) {
            gVar.m();
        }
    }

    private class d implements GLSurfaceView.EGLContextFactory {
        private int a;

        private d() {
            this.a = 12440;
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.a, GLTextureView.this.m, 12344};
            if (GLTextureView.this.m == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            f.b("eglDestroyContex", egl10.eglGetError());
        }

        /* synthetic */ d(GLTextureView gLTextureView, a aVar) {
            this();
        }
    }

    private void b() {
        if (this.e != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    private void c() {
        setSurfaceTextureListener(this);
        addOnLayoutChangeListener(this.c);
    }

    private Bitmap a(int i2, int i3, int i4, int i5, GL10 gl10, Bitmap.Config config) {
        int i10 = i4 * i5;
        int[] iArr = new int[i10];
        int[] iArr2 = new int[i10];
        IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
        intBufferWrap.position(0);
        try {
            gl10.glReadPixels(i2, i3, i4, i5, 6408, 5121, intBufferWrap);
            for (int i11 = 0; i11 < i5; i11++) {
                int i12 = i11 * i4;
                int i13 = ((i5 - i11) - 1) * i4;
                for (int i14 = 0; i14 < i4; i14++) {
                    int i15 = iArr[i12 + i14];
                    iArr2[i13 + i14] = (i15 & (-16711936)) | ((i15 << 16) & 16711680) | ((i15 >> 16) & 255);
                }
            }
            if (config == null) {
                return Bitmap.createBitmap(iArr2, i4, i5, Bitmap.Config.ARGB_8888);
            }
            return Bitmap.createBitmap(iArr2, i4, i5, config);
        } catch (GLException unused) {
            return null;
        } catch (OutOfMemoryError e2) {
            LogInstrumentation.e("OutOfMemoryError", " createBitmap cause OutOfMemoryError : " + e2.getMessage());
            return null;
        }
    }

    public void setEGLConfigChooser(boolean z) {
        setEGLConfigChooser(new j(z));
    }

    public void setEGLConfigChooser(int i2, int i3, int i4, int i5, int i10, int i11) {
        setEGLConfigChooser(new c(i2, i3, i4, i5, i10, i11));
    }

    public void setEGLConfigChooser(int i2, int i3, int i4, int i5, int i10, int i11, int i12) {
        setEGLConfigChooser(new c(i2, i3, i4, i5, i10, i11, i12));
    }

    public GLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 60;
        this.c = new a();
        this.d = new WeakReference<>(this);
        c();
    }

    private class c extends b {
        private int[] c;
        protected int d;
        protected int e;
        protected int f;
        protected int g;
        protected int h;
        protected int i;
        protected int j;

        public c(int i, int i2, int i3, int i4, int i5, int i10) {
            super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i10, 12344});
            this.c = new int[1];
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = i5;
            this.i = i10;
            this.j = 1;
        }

        @Override // com.baidu.platform.comapi.map.GLTextureView.b
        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            EGLConfig eGLConfig = null;
            int i = 0;
            while (i < length) {
                EGLConfig eGLConfig2 = eGLConfigArr[i];
                c cVar = this;
                EGL10 egl11 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iA = cVar.a(egl11, eGLDisplay2, eGLConfig2, 12325, 0);
                int iA2 = cVar.a(egl11, eGLDisplay2, eGLConfig2, 12326, 0);
                if (iA >= cVar.h && iA2 >= cVar.i) {
                    int iA3 = cVar.a(egl11, eGLDisplay2, eGLConfig2, 12324, 0);
                    int iA4 = cVar.a(egl11, eGLDisplay2, eGLConfig2, 12323, 0);
                    int iA5 = cVar.a(egl11, eGLDisplay2, eGLConfig2, 12322, 0);
                    int iA6 = cVar.a(egl11, eGLDisplay2, eGLConfig2, 12321, 0);
                    if (iA3 == cVar.d && iA4 == cVar.e && iA5 == cVar.f && iA6 == cVar.g) {
                        if (eGLConfig == null) {
                            eGLConfig = eGLConfig2;
                        }
                        if (cVar.a(egl11, eGLDisplay2, eGLConfig2, 12337, 0) == cVar.j) {
                            return eGLConfig2;
                        }
                    }
                }
                i++;
                this = cVar;
                egl10 = egl11;
                eGLDisplay = eGLDisplay2;
            }
            return eGLConfig;
        }

        public c(int i, int i2, int i3, int i4, int i5, int i10, int i11) {
            super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i10, 12338, 1, 12337, i11, 12344});
            this.c = new int[1];
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = i5;
            this.i = i10;
            this.j = i11;
        }

        private int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.c) ? this.c[0] : i2;
        }
    }

    public GLTextureView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.b = 60;
        this.c = new a();
        this.d = new WeakReference<>(this);
        c();
    }
}
