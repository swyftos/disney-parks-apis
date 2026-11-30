package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.opengl.GLDebugHelper;
import android.opengl.GLException;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Writer;
import java.lang.ref.WeakReference;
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
class e implements r {
    private static final k a = new k();
    private WeakReference<SurfaceView> b;
    private int c = 60;
    private final WeakReference<e> d = new WeakReference<>(this);
    private j e;
    private SurfaceRenderer f;
    private boolean g;
    private f h;
    private g i;
    private h j;
    private l k;
    private int l;
    private int m;
    private boolean n;

    private abstract class b implements f {
        protected int[] a;

        public b(int[] iArr) {
            this.a = a(iArr);
        }

        private int[] a(int[] iArr) {
            if (e.this.m != 2 && e.this.m != 3) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i);
            iArr2[i] = 12352;
            if (e.this.m == 2) {
                iArr2[length] = 4;
            } else {
                iArr2[length] = 64;
            }
            iArr2[length + 1] = 12344;
            return iArr2;
        }

        abstract EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // com.baidu.platform.comapi.map.e.f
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
    private class d implements g {
        private int a;

        private d() {
            this.a = 12440;
        }

        @Override // com.baidu.platform.comapi.map.e.g
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.a, e.this.m, 12344};
            if (e.this.m == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        @Override // com.baidu.platform.comapi.map.e.g
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (eGLContext == null || eGLDisplay == null) {
                return;
            }
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            LogInstrumentation.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
            i.b("eglDestroyContex", egl10.eglGetError());
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$e, reason: collision with other inner class name */
    @Instrumented
    private static class C0124e implements h {
        private C0124e() {
        }

        @Override // com.baidu.platform.comapi.map.e.h
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e) {
                LogInstrumentation.e("GLRenderControl", "eglCreateWindowSurface", e);
                return null;
            }
        }

        @Override // com.baidu.platform.comapi.map.e.h
        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    interface f {
        EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    interface g {
        EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    interface h {
        EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);

        void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);
    }

    @Instrumented
    static class j extends Thread {
        private volatile boolean a;
        private volatile boolean b;
        private volatile boolean c;
        private volatile boolean d;
        private volatile boolean e;
        private volatile boolean f;
        private volatile boolean g;
        private volatile boolean h;
        private volatile boolean i;
        private volatile boolean j;
        private volatile boolean k;
        private volatile boolean q;
        private i u;
        private long v;
        private long w;
        private WeakReference<e> y;
        private volatile ArrayList<Runnable> r = new ArrayList<>();
        private volatile boolean s = true;
        private volatile Runnable t = null;
        private int x = 60;
        private volatile int l = 0;
        private volatile int m = 0;
        private volatile boolean o = true;
        private volatile int n = 1;
        private volatile boolean p = false;

        j(WeakReference<e> weakReference) {
            this.y = weakReference;
            setPriority(10);
        }

        /* JADX WARN: Code duplicated, block: B:114:0x0185 A[Catch: all -> 0x0149, TryCatch #9 {all -> 0x0149, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x0143, B:93:0x014e, B:95:0x0156, B:96:0x015a, B:103:0x016a, B:104:0x016b, B:105:0x016f, B:112:0x0182, B:114:0x0185, B:116:0x0191, B:119:0x01b0, B:127:0x01d1, B:130:0x01e2, B:132:0x01eb, B:133:0x01f2, B:135:0x01f4, B:146:0x021a, B:150:0x0228, B:151:0x0233, B:167:0x0256, B:169:0x0268, B:170:0x026c, B:176:0x027f, B:177:0x0280, B:158:0x0242, B:144:0x0217, B:121:0x01b9, B:122:0x01c0, B:183:0x02a5, B:153:0x0235, B:154:0x023e, B:137:0x0202, B:139:0x020b, B:142:0x0212, B:107:0x0171, B:108:0x017c, B:118:0x019b, B:98:0x015c, B:99:0x0165, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x0140, B:22:0x0050, B:24:0x0056, B:26:0x0065, B:28:0x0069, B:30:0x0075, B:32:0x007e, B:34:0x0082, B:36:0x0087, B:38:0x008b, B:43:0x009d, B:41:0x0097, B:44:0x00a0, B:46:0x00a4, B:48:0x00a8, B:50:0x00ac, B:51:0x00af, B:52:0x00bc, B:54:0x00c0, B:56:0x00c4, B:58:0x00d0, B:59:0x00de, B:61:0x00e2, B:62:0x00e7, B:64:0x00ed, B:68:0x00f5, B:70:0x00fb, B:72:0x0107, B:73:0x010e, B:74:0x010f, B:76:0x0113, B:78:0x0117, B:79:0x011d, B:81:0x0121, B:83:0x0125, B:84:0x0131, B:181:0x029a, B:180:0x028f, B:129:0x01db, B:171:0x026d, B:172:0x027b), top: B:209:0x001f, inners: #1, #2, #3, #6, #7, #8, #10, #11 }] */
        /* JADX WARN: Code duplicated, block: B:116:0x0191 A[Catch: all -> 0x0149, TRY_LEAVE, TryCatch #9 {all -> 0x0149, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x0143, B:93:0x014e, B:95:0x0156, B:96:0x015a, B:103:0x016a, B:104:0x016b, B:105:0x016f, B:112:0x0182, B:114:0x0185, B:116:0x0191, B:119:0x01b0, B:127:0x01d1, B:130:0x01e2, B:132:0x01eb, B:133:0x01f2, B:135:0x01f4, B:146:0x021a, B:150:0x0228, B:151:0x0233, B:167:0x0256, B:169:0x0268, B:170:0x026c, B:176:0x027f, B:177:0x0280, B:158:0x0242, B:144:0x0217, B:121:0x01b9, B:122:0x01c0, B:183:0x02a5, B:153:0x0235, B:154:0x023e, B:137:0x0202, B:139:0x020b, B:142:0x0212, B:107:0x0171, B:108:0x017c, B:118:0x019b, B:98:0x015c, B:99:0x0165, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x0140, B:22:0x0050, B:24:0x0056, B:26:0x0065, B:28:0x0069, B:30:0x0075, B:32:0x007e, B:34:0x0082, B:36:0x0087, B:38:0x008b, B:43:0x009d, B:41:0x0097, B:44:0x00a0, B:46:0x00a4, B:48:0x00a8, B:50:0x00ac, B:51:0x00af, B:52:0x00bc, B:54:0x00c0, B:56:0x00c4, B:58:0x00d0, B:59:0x00de, B:61:0x00e2, B:62:0x00e7, B:64:0x00ed, B:68:0x00f5, B:70:0x00fb, B:72:0x0107, B:73:0x010e, B:74:0x010f, B:76:0x0113, B:78:0x0117, B:79:0x011d, B:81:0x0121, B:83:0x0125, B:84:0x0131, B:181:0x029a, B:180:0x028f, B:129:0x01db, B:171:0x026d, B:172:0x027b), top: B:209:0x001f, inners: #1, #2, #3, #6, #7, #8, #10, #11 }] */
        /* JADX WARN: Code duplicated, block: B:123:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:125:0x01c9  */
        /* JADX WARN: Code duplicated, block: B:127:0x01d1 A[Catch: all -> 0x0149, TRY_LEAVE, TryCatch #9 {all -> 0x0149, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x0143, B:93:0x014e, B:95:0x0156, B:96:0x015a, B:103:0x016a, B:104:0x016b, B:105:0x016f, B:112:0x0182, B:114:0x0185, B:116:0x0191, B:119:0x01b0, B:127:0x01d1, B:130:0x01e2, B:132:0x01eb, B:133:0x01f2, B:135:0x01f4, B:146:0x021a, B:150:0x0228, B:151:0x0233, B:167:0x0256, B:169:0x0268, B:170:0x026c, B:176:0x027f, B:177:0x0280, B:158:0x0242, B:144:0x0217, B:121:0x01b9, B:122:0x01c0, B:183:0x02a5, B:153:0x0235, B:154:0x023e, B:137:0x0202, B:139:0x020b, B:142:0x0212, B:107:0x0171, B:108:0x017c, B:118:0x019b, B:98:0x015c, B:99:0x0165, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x0140, B:22:0x0050, B:24:0x0056, B:26:0x0065, B:28:0x0069, B:30:0x0075, B:32:0x007e, B:34:0x0082, B:36:0x0087, B:38:0x008b, B:43:0x009d, B:41:0x0097, B:44:0x00a0, B:46:0x00a4, B:48:0x00a8, B:50:0x00ac, B:51:0x00af, B:52:0x00bc, B:54:0x00c0, B:56:0x00c4, B:58:0x00d0, B:59:0x00de, B:61:0x00e2, B:62:0x00e7, B:64:0x00ed, B:68:0x00f5, B:70:0x00fb, B:72:0x0107, B:73:0x010e, B:74:0x010f, B:76:0x0113, B:78:0x0117, B:79:0x011d, B:81:0x0121, B:83:0x0125, B:84:0x0131, B:181:0x029a, B:180:0x028f, B:129:0x01db, B:171:0x026d, B:172:0x027b), top: B:209:0x001f, inners: #1, #2, #3, #6, #7, #8, #10, #11 }] */
        /* JADX WARN: Code duplicated, block: B:139:0x020b A[Catch: all -> 0x0210, TryCatch #2 {all -> 0x0210, blocks: (B:137:0x0202, B:139:0x020b, B:142:0x0212), top: B:196:0x0202, outer: #9 }] */
        /* JADX WARN: Code duplicated, block: B:145:0x0218  */
        /* JADX WARN: Code duplicated, block: B:148:0x0224  */
        /* JADX WARN: Code duplicated, block: B:150:0x0228 A[Catch: all -> 0x0149, TryCatch #9 {all -> 0x0149, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x0143, B:93:0x014e, B:95:0x0156, B:96:0x015a, B:103:0x016a, B:104:0x016b, B:105:0x016f, B:112:0x0182, B:114:0x0185, B:116:0x0191, B:119:0x01b0, B:127:0x01d1, B:130:0x01e2, B:132:0x01eb, B:133:0x01f2, B:135:0x01f4, B:146:0x021a, B:150:0x0228, B:151:0x0233, B:167:0x0256, B:169:0x0268, B:170:0x026c, B:176:0x027f, B:177:0x0280, B:158:0x0242, B:144:0x0217, B:121:0x01b9, B:122:0x01c0, B:183:0x02a5, B:153:0x0235, B:154:0x023e, B:137:0x0202, B:139:0x020b, B:142:0x0212, B:107:0x0171, B:108:0x017c, B:118:0x019b, B:98:0x015c, B:99:0x0165, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x0140, B:22:0x0050, B:24:0x0056, B:26:0x0065, B:28:0x0069, B:30:0x0075, B:32:0x007e, B:34:0x0082, B:36:0x0087, B:38:0x008b, B:43:0x009d, B:41:0x0097, B:44:0x00a0, B:46:0x00a4, B:48:0x00a8, B:50:0x00ac, B:51:0x00af, B:52:0x00bc, B:54:0x00c0, B:56:0x00c4, B:58:0x00d0, B:59:0x00de, B:61:0x00e2, B:62:0x00e7, B:64:0x00ed, B:68:0x00f5, B:70:0x00fb, B:72:0x0107, B:73:0x010e, B:74:0x010f, B:76:0x0113, B:78:0x0117, B:79:0x011d, B:81:0x0121, B:83:0x0125, B:84:0x0131, B:181:0x029a, B:180:0x028f, B:129:0x01db, B:171:0x026d, B:172:0x027b), top: B:209:0x001f, inners: #1, #2, #3, #6, #7, #8, #10, #11 }] */
        /* JADX WARN: Code duplicated, block: B:152:0x0234  */
        /* JADX WARN: Code duplicated, block: B:159:0x0243  */
        /* JADX WARN: Code duplicated, block: B:160:0x0247  */
        /* JADX WARN: Code duplicated, block: B:162:0x024a  */
        /* JADX WARN: Code duplicated, block: B:164:0x024f  */
        /* JADX WARN: Code duplicated, block: B:169:0x0268 A[Catch: all -> 0x0149, TryCatch #9 {all -> 0x0149, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x0143, B:93:0x014e, B:95:0x0156, B:96:0x015a, B:103:0x016a, B:104:0x016b, B:105:0x016f, B:112:0x0182, B:114:0x0185, B:116:0x0191, B:119:0x01b0, B:127:0x01d1, B:130:0x01e2, B:132:0x01eb, B:133:0x01f2, B:135:0x01f4, B:146:0x021a, B:150:0x0228, B:151:0x0233, B:167:0x0256, B:169:0x0268, B:170:0x026c, B:176:0x027f, B:177:0x0280, B:158:0x0242, B:144:0x0217, B:121:0x01b9, B:122:0x01c0, B:183:0x02a5, B:153:0x0235, B:154:0x023e, B:137:0x0202, B:139:0x020b, B:142:0x0212, B:107:0x0171, B:108:0x017c, B:118:0x019b, B:98:0x015c, B:99:0x0165, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x0140, B:22:0x0050, B:24:0x0056, B:26:0x0065, B:28:0x0069, B:30:0x0075, B:32:0x007e, B:34:0x0082, B:36:0x0087, B:38:0x008b, B:43:0x009d, B:41:0x0097, B:44:0x00a0, B:46:0x00a4, B:48:0x00a8, B:50:0x00ac, B:51:0x00af, B:52:0x00bc, B:54:0x00c0, B:56:0x00c4, B:58:0x00d0, B:59:0x00de, B:61:0x00e2, B:62:0x00e7, B:64:0x00ed, B:68:0x00f5, B:70:0x00fb, B:72:0x0107, B:73:0x010e, B:74:0x010f, B:76:0x0113, B:78:0x0117, B:79:0x011d, B:81:0x0121, B:83:0x0125, B:84:0x0131, B:181:0x029a, B:180:0x028f, B:129:0x01db, B:171:0x026d, B:172:0x027b), top: B:209:0x001f, inners: #1, #2, #3, #6, #7, #8, #10, #11 }] */
        /* JADX WARN: Code duplicated, block: B:196:0x0202 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:200:0x02ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:204:0x019b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:210:0x01db A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:212:0x026d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        private void c() throws InterruptedException {
            boolean z;
            long jCurrentTimeMillis;
            e eVar;
            int fps;
            int iG;
            boolean z2;
            long jCurrentTimeMillis2;
            e eVar2;
            e eVar3;
            boolean z3;
            this.u = new i(this.y);
            this.h = false;
            this.i = false;
            this.p = false;
            boolean z4 = false;
            boolean z5 = false;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            int i = 0;
            int i2 = 0;
            Runnable runnable = null;
            GL10 gl10 = null;
            while (true) {
                Runnable runnableRemove = null;
                while (true) {
                    try {
                        synchronized (e.a) {
                            while (true) {
                                if (this.a) {
                                    synchronized (e.a) {
                                        j();
                                        i();
                                    }
                                    return;
                                }
                                if (!this.r.isEmpty()) {
                                    runnableRemove = this.r.remove(0);
                                    break;
                                }
                                if (this.d != this.c) {
                                    z3 = this.c;
                                    this.d = this.c;
                                    e.a.notifyAll();
                                } else {
                                    z3 = false;
                                }
                                if (this.k) {
                                    j();
                                    i();
                                    this.k = false;
                                    z10 = true;
                                }
                                if (z4) {
                                    j();
                                    i();
                                    z4 = false;
                                }
                                if (z3 && this.i) {
                                    j();
                                }
                                if (z3 && this.h) {
                                    e eVar4 = this.y.get();
                                    if (!(eVar4 == null ? false : eVar4.n)) {
                                        i();
                                    }
                                }
                                if (!this.e && !this.g) {
                                    if (this.i) {
                                        j();
                                    }
                                    this.g = true;
                                    this.f = false;
                                    e.a.notifyAll();
                                }
                                if (this.e && this.g) {
                                    this.g = false;
                                    e.a.notifyAll();
                                }
                                if (z5) {
                                    this.p = false;
                                    this.q = true;
                                    e.a.notifyAll();
                                    z5 = false;
                                }
                                if (this.t != null) {
                                    runnable = this.t;
                                    this.t = null;
                                }
                                if (f()) {
                                    if (!this.h) {
                                        if (z10) {
                                            z10 = false;
                                        } else {
                                            try {
                                                this.u.f();
                                                this.h = true;
                                                e.a.notifyAll();
                                                z11 = true;
                                            } catch (RuntimeException e) {
                                                e.a.a(this);
                                                throw e;
                                            }
                                        }
                                    }
                                    if (this.h && !this.i) {
                                        this.i = true;
                                        z12 = true;
                                        z13 = true;
                                        z14 = true;
                                    }
                                    if (this.i) {
                                        if (this.s) {
                                            i = this.l;
                                            i2 = this.m;
                                            this.p = true;
                                            this.s = false;
                                            z12 = true;
                                            z14 = true;
                                        }
                                        this.o = false;
                                        e.a.notifyAll();
                                        if (!this.p) {
                                            break;
                                        }
                                        z15 = true;
                                        break;
                                    }
                                } else if (runnable != null) {
                                    LogInstrumentation.w("GLRenderControl", "Warning, !readyToDraw() but waiting for draw finished! Early reporting draw finished.");
                                    runnable.run();
                                    runnable = null;
                                }
                                e.a.wait();
                            }
                        }
                        if (runnableRemove != null) {
                            break;
                        }
                        if (z12) {
                            if (this.u.b()) {
                                synchronized (e.a) {
                                    this.j = true;
                                    e.a.notifyAll();
                                }
                                z12 = false;
                                if (z13) {
                                    gl10 = (GL10) this.u.a();
                                    z13 = false;
                                }
                                if (z11) {
                                    eVar3 = this.y.get();
                                    if (eVar3 != null) {
                                        z = false;
                                        eVar3.f.onSurfaceCreated(null, eVar3.e(), eVar3.c(), 0);
                                        LogInstrumentation.d("GLRenderControl", "mRenderer.onSurfaceCreated");
                                    } else {
                                        z = false;
                                    }
                                    z11 = z;
                                } else {
                                    z4 = z4;
                                    z5 = z5;
                                    z = false;
                                }
                                if (z14) {
                                    eVar2 = this.y.get();
                                    if (eVar2 != null) {
                                        eVar2.f.onSurfaceChanged(i, i2);
                                        LogInstrumentation.d("GLRenderControl", "mRenderer.onSurfaceChanged");
                                    }
                                    z14 = z;
                                }
                                jCurrentTimeMillis = System.currentTimeMillis();
                                eVar = this.y.get();
                                if (eVar != null) {
                                    eVar.f.onDrawFrame(gl10);
                                    if (runnable != null) {
                                        runnable.run();
                                        runnable = null;
                                    }
                                    fps = eVar.getFPS();
                                } else {
                                    fps = 60;
                                }
                                iG = this.u.g();
                                if (iG != 12288) {
                                    z2 = true;
                                } else if (iG != 12302) {
                                    i.a("GLThread", "eglSwapBuffers", iG);
                                    synchronized (e.a) {
                                        z2 = true;
                                        this.f = true;
                                        e.a.notifyAll();
                                    }
                                } else {
                                    z2 = true;
                                    z4 = true;
                                }
                                if (z15) {
                                    z5 = z2;
                                    z15 = false;
                                } else {
                                    z5 = z5;
                                }
                                if (fps <= 60) {
                                    jCurrentTimeMillis2 = ((long) (1000 / fps)) - (System.currentTimeMillis() - jCurrentTimeMillis);
                                    if (jCurrentTimeMillis2 > 1) {
                                        synchronized (e.a) {
                                            e.a.notifyAll();
                                            e.a.wait(jCurrentTimeMillis2);
                                        }
                                    }
                                }
                                a(System.currentTimeMillis() - jCurrentTimeMillis);
                                z4 = z4;
                            } else {
                                synchronized (e.a) {
                                    this.j = true;
                                    this.f = true;
                                    e.a.notifyAll();
                                }
                            }
                            synchronized (e.a) {
                                j();
                                i();
                                throw th;
                            }
                        }
                        if (z13) {
                            gl10 = (GL10) this.u.a();
                            z13 = false;
                        }
                        if (z11) {
                            eVar3 = this.y.get();
                            if (eVar3 != null) {
                                try {
                                    z = false;
                                    eVar3.f.onSurfaceCreated(null, eVar3.e(), eVar3.c(), 0);
                                    LogInstrumentation.d("GLRenderControl", "mRenderer.onSurfaceCreated");
                                } catch (Throwable th2) {
                                    LogInstrumentation.d("GLRenderControl", "mRenderer.onSurfaceCreated");
                                    throw th2;
                                }
                            } else {
                                z = false;
                            }
                            z11 = z;
                        } else {
                            z4 = z4;
                            z5 = z5;
                            z = false;
                        }
                        if (z14) {
                            eVar2 = this.y.get();
                            if (eVar2 != null) {
                                try {
                                    eVar2.f.onSurfaceChanged(i, i2);
                                    LogInstrumentation.d("GLRenderControl", "mRenderer.onSurfaceChanged");
                                } catch (Throwable th3) {
                                    LogInstrumentation.d("GLRenderControl", "mRenderer.onSurfaceChanged");
                                    throw th3;
                                }
                            }
                            z14 = z;
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                        eVar = this.y.get();
                        if (eVar != null) {
                            try {
                                eVar.f.onDrawFrame(gl10);
                                if (runnable != null) {
                                    runnable.run();
                                    runnable = null;
                                }
                                fps = eVar.getFPS();
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        } else {
                            fps = 60;
                        }
                        iG = this.u.g();
                        if (iG != 12288) {
                            z2 = true;
                        } else if (iG != 12302) {
                            i.a("GLThread", "eglSwapBuffers", iG);
                            synchronized (e.a) {
                                z2 = true;
                                this.f = true;
                                e.a.notifyAll();
                            }
                        } else {
                            z2 = true;
                            z4 = true;
                        }
                        if (z15) {
                            z5 = z2;
                            z15 = false;
                        } else {
                            z5 = z5;
                        }
                        if (fps <= 60 && fps > 0) {
                            jCurrentTimeMillis2 = ((long) (1000 / fps)) - (System.currentTimeMillis() - jCurrentTimeMillis);
                            if (jCurrentTimeMillis2 > 1) {
                                synchronized (e.a) {
                                    e.a.notifyAll();
                                    e.a.wait(jCurrentTimeMillis2);
                                }
                            }
                        }
                        a(System.currentTimeMillis() - jCurrentTimeMillis);
                        z4 = z4;
                    } catch (Throwable th5) {
                        synchronized (e.a) {
                            j();
                            i();
                            throw th5;
                        }
                    }
                }
                runnableRemove.run();
            }
        }

        private boolean f() {
            if (this.d || !this.e || this.f || this.l <= 0 || this.m <= 0) {
                return false;
            }
            return this.o || this.n == 1;
        }

        private void i() {
            if (this.h) {
                this.u.e();
                this.h = false;
                e.a.a(this);
            }
        }

        private void j() {
            if (this.i) {
                this.i = false;
                this.u.c();
            }
        }

        public int b() {
            int i;
            synchronized (e.a) {
                i = this.n;
            }
            return i;
        }

        public void d() {
            synchronized (e.a) {
                this.c = true;
                while (!this.b && !this.d) {
                    try {
                        e.a.notifyAll();
                        e.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void e() {
            synchronized (e.a) {
                this.c = false;
                this.o = true;
                this.q = false;
                while (!this.b && this.d && !this.q) {
                    try {
                        e.a.notifyAll();
                        e.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void g() {
            synchronized (e.a) {
                this.a = true;
                while (!this.b) {
                    try {
                        e.a.notifyAll();
                        e.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void h() {
            synchronized (e.a) {
                this.o = true;
                e.a.notifyAll();
            }
        }

        public void k() {
            synchronized (e.a) {
                this.e = true;
                this.j = false;
                while (this.g && !this.j && !this.b) {
                    try {
                        e.a.notifyAll();
                        e.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void l() {
            synchronized (e.a) {
                this.e = false;
                while (!this.g && !this.b) {
                    try {
                        e.a.notifyAll();
                        e.a.wait();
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
                e.a.b(this);
            }
        }

        private void a(long j) {
            long j2 = this.v + 1;
            this.v = j2;
            long j3 = this.w + j;
            this.w = j3;
            if (j2 >= 10) {
                int i = (int) (j3 / j2);
                if (i <= 0) {
                    this.v = 0L;
                    this.w = 0L;
                } else {
                    this.x = (this.x + (1000 / i)) / 2;
                    this.v = 0L;
                    this.w = 0L;
                }
            }
        }

        public void b(Runnable runnable) {
            synchronized (e.a) {
                try {
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    this.p = true;
                    this.o = true;
                    this.q = false;
                    this.t = runnable;
                    e.a.notifyAll();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public boolean a() {
            return this.h && this.i && f();
        }

        public void a(int i) {
            if (i >= 0 && i <= 1) {
                synchronized (e.a) {
                    this.n = i;
                    e.a.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("renderMode");
        }

        public void a(int i, int i2) {
            synchronized (e.a) {
                try {
                    this.l = i;
                    this.m = i2;
                    this.s = true;
                    this.o = true;
                    this.q = false;
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    while (!this.b && !this.d && !this.q && a()) {
                        try {
                            e.a.notifyAll();
                            e.a.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void a(Runnable runnable) {
            if (runnable != null) {
                synchronized (e.a) {
                    this.r.add(runnable);
                    e.a.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    private static class k {
        private k() {
        }

        public synchronized void a(j jVar) {
            notifyAll();
        }

        public synchronized void b(j jVar) {
            jVar.b = true;
            notifyAll();
        }
    }

    interface l {
        GL a(GL gl);
    }

    @Instrumented
    static class m extends Writer {
        private StringBuilder a = new StringBuilder();

        m() {
        }

        private void a() {
            if (this.a.length() > 0) {
                LogInstrumentation.v("GLSurfaceView26", this.a.toString());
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

    private class n extends c {
        public n(boolean z) {
            super(8, 8, 8, 0, z ? 16 : 0, 0, 0, 0);
        }
    }

    public e(SurfaceView surfaceView) {
        this.b = new WeakReference<>(surfaceView);
    }

    @Override // com.baidu.platform.comapi.map.r
    public Bitmap captureImageFromSurface(int i2, int i3, int i4, int i5, Object obj, Bitmap.Config config) {
        return a(i2, i3, i4, i5, (GL10) obj, config);
    }

    protected void finalize() throws Throwable {
        try {
            j jVar = this.e;
            if (jVar != null) {
                jVar.g();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // com.baidu.platform.comapi.map.r
    public int getDebugFlags() {
        return this.l;
    }

    @Override // com.baidu.platform.comapi.map.r
    public int getFPS() {
        return this.c;
    }

    @Override // com.baidu.platform.comapi.map.r
    public int getRenderMode() {
        return this.e.b();
    }

    @Override // com.baidu.platform.comapi.map.r
    public s.a getViewType() {
        return s.a.OPENGL_ES;
    }

    @Override // com.baidu.platform.comapi.map.r
    public void onAttachedToWindow() {
        if (this.g && this.f != null) {
            j jVar = this.e;
            int iB = jVar != null ? jVar.b() : 1;
            j jVar2 = new j(this.d);
            this.e = jVar2;
            if (iB != 1) {
                jVar2.a(iB);
            }
            this.e.start();
        }
        this.g = false;
    }

    @Override // com.baidu.platform.comapi.map.r
    public void onDetachedFromWindow() {
        j jVar = this.e;
        if (jVar != null) {
            jVar.g();
        }
        this.g = true;
    }

    @Override // com.baidu.platform.comapi.map.r
    public void onPause() {
        this.e.d();
    }

    @Override // com.baidu.platform.comapi.map.r
    public void onResume() {
        this.e.e();
    }

    @Override // com.baidu.platform.comapi.map.r
    public void queueEvent(Runnable runnable) {
        this.e.a(runnable);
    }

    @Override // com.baidu.platform.comapi.map.r
    public void requestRender() {
        this.e.h();
    }

    @Override // com.baidu.platform.comapi.map.r
    public void setDebugFlags(int i2) {
        this.l = i2;
    }

    @Override // com.baidu.platform.comapi.map.r
    public void setFPS(int i2) {
        if (i2 <= 0) {
            return;
        }
        if (i2 > 60) {
            i2 = 60;
        }
        this.c = i2;
    }

    @Override // com.baidu.platform.comapi.map.r
    public void setRenderMode(int i2) {
        this.e.a(i2);
    }

    @Override // com.baidu.platform.comapi.map.r
    public void setRenderer(SurfaceRenderer surfaceRenderer) {
        b();
        if (this.h == null) {
            this.h = new n(true);
        }
        if (this.i == null) {
            this.i = new d();
        }
        if (this.j == null) {
            this.j = new C0124e();
        }
        this.f = surfaceRenderer;
        j jVar = new j(this.d);
        this.e = jVar;
        jVar.start();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        this.e.a(i3, i4);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.e.k();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.e.l();
    }

    @Override // android.view.SurfaceHolder.Callback2
    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        j jVar = this.e;
        if (jVar != null) {
            jVar.b(runnable);
        }
    }

    public void b(boolean z) {
        this.n = z;
    }

    public int c() {
        SurfaceView surfaceView = this.b.get();
        if (surfaceView != null) {
            return surfaceView.getHeight();
        }
        return 0;
    }

    public SurfaceHolder d() {
        SurfaceView surfaceView = this.b.get();
        if (surfaceView != null) {
            return surfaceView.getHolder();
        }
        return null;
    }

    public int e() {
        SurfaceView surfaceView = this.b.get();
        if (surfaceView != null) {
            return surfaceView.getWidth();
        }
        return 0;
    }

    private void b() {
        if (this.e != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    public void a(g gVar) {
        b();
        this.i = gVar;
    }

    public void a(f fVar) {
        b();
        this.h = fVar;
    }

    public void a(boolean z) {
        a(new n(z));
    }

    public void a(int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13) {
        a(new c(i2, i3, i4, i5, i10, i11, i12, i13));
    }

    @Instrumented
    private static class i {
        private WeakReference<e> a;
        EGL10 b;
        EGLDisplay c;
        EGLSurface d;
        EGLConfig e;
        EGLContext f;

        public i(WeakReference<e> weakReference) {
            this.a = weakReference;
        }

        private void d() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.b.eglMakeCurrent(this.c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            e eVar = this.a.get();
            if (eVar != null) {
                eVar.j.destroySurface(this.b, this.c, this.d);
            }
            this.d = null;
        }

        GL a() {
            GL gl = this.f.getGL();
            e eVar = this.a.get();
            if (eVar != null) {
                if (eVar.k != null) {
                    gl = eVar.k.a(gl);
                }
                if ((eVar.l & 3) != 0) {
                    return GLDebugHelper.wrap(gl, (eVar.l & 1) == 0 ? 0 : 1, (eVar.l & 2) != 0 ? new m() : null);
                }
            }
            return gl;
        }

        public boolean b() {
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
            e eVar = this.a.get();
            if (eVar != null) {
                this.d = eVar.j.createWindowSurface(this.b, this.c, this.e, eVar.d());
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
            d();
        }

        public void e() {
            if (this.f != null) {
                e eVar = this.a.get();
                if (eVar != null) {
                    eVar.i.destroyContext(this.b, this.c, this.f);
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
            e eVar = this.a.get();
            if (eVar == null) {
                this.e = null;
                this.f = null;
            } else {
                try {
                    this.e = eVar.h.chooseConfig(this.b, this.c);
                    this.f = eVar.i.createContext(this.b, this.c, this.e);
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                    return;
                }
            }
            EGLContext eGLContext = this.f;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f = null;
                a("createContext");
            }
            this.d = null;
        }

        public int g() {
            if (this.b.eglSwapBuffers(this.c, this.d)) {
                return 12288;
            }
            return this.b.eglGetError();
        }

        private void a(String str) {
            b(str, this.b.eglGetError());
        }

        public static void a(String str, String str2, int i) {
            LogInstrumentation.w(str, a(str2, i));
        }

        public static String a(String str, int i) {
            return str + " failed: " + a(i);
        }

        private static String a(int i) {
            switch (i) {
                case 12288:
                    return "EGL_SUCCESS";
                case 12289:
                    return "EGL_NOT_INITIALIZED";
                case 12290:
                    return "EGL_BAD_ACCESS";
                case 12291:
                    return "EGL_BAD_ALLOC";
                case 12292:
                    return "EGL_BAD_ATTRIBUTE";
                case 12293:
                    return "EGL_BAD_CONFIG";
                case 12294:
                    return "EGL_BAD_CONTEXT";
                case 12295:
                    return "EGL_BAD_CURRENT_SURFACE";
                case 12296:
                    return "EGL_BAD_DISPLAY";
                case 12297:
                    return "EGL_BAD_MATCH";
                case 12298:
                    return "EGL_BAD_NATIVE_PIXMAP";
                case 12299:
                    return "EGL_BAD_NATIVE_WINDOW";
                case 12300:
                    return "EGL_BAD_PARAMETER";
                case 12301:
                    return "EGL_BAD_SURFACE";
                case 12302:
                    return "EGL_CONTEXT_LOST";
                default:
                    return b(i);
            }
        }

        public static void b(String str, int i) {
            throw new RuntimeException(a(str, i));
        }

        private static String b(int i) {
            return "0x" + Integer.toHexString(i);
        }
    }

    public void a(int i2) {
        b();
        this.m = i2;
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
        protected int k;

        public c(int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12) {
            super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i10, 12338, i11, 12337, i12, 12344});
            this.c = new int[1];
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = i5;
            this.i = i10;
            this.j = i11;
            this.k = i12;
        }

        @Override // com.baidu.platform.comapi.map.e.b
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
                        if (cVar.a(egl11, eGLDisplay2, eGLConfig2, 12337, 0) == cVar.k) {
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

        private int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.c) ? this.c[0] : i2;
        }
    }

    private Bitmap a(int i2, int i3, int i4, int i5, GL10 gl10, Bitmap.Config config) {
        Bitmap bitmapCreateBitmap;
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
                bitmapCreateBitmap = Bitmap.createBitmap(iArr2, i4, i5, Bitmap.Config.ARGB_8888);
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(iArr2, i4, i5, config);
            }
            return a(bitmapCreateBitmap);
        } catch (GLException unused) {
            return null;
        }
    }

    public Bitmap a(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = (iArr[i3] & 16777215) | (-16777216);
        }
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }
}
