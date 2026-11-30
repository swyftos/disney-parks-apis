package com.snap.camerakit.internal;

import android.graphics.Color;
import android.opengl.EGLSurface;
import android.view.Surface;
import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cl implements ImageProcessor, Closeable {
    public final gb2 a;
    public final gy b;
    public final zb3 c;
    public final o53 d;
    public final hc e;
    public final bd4 f;
    public final bd4 g;
    public final hx h;
    public final hb4 i;
    public final int j;
    public final AtomicBoolean k;
    public final ConcurrentHashMap l;
    public final AtomicBoolean m;
    public final f55 n;
    public final f55 o;
    public final z40 p;
    public h61 q;
    public Integer r;
    public int s;
    public int t;
    public vz2 u;
    public volatile boolean v;
    public final nj1 w;

    public cl(gb2 gb2Var, qk qkVar, v72 v72Var, gy gyVar, zb3 zb3Var, o53 o53Var, bd4 bd4Var, bd4 bd4Var2, bd4 bd4Var3, hx hxVar) throws q72 {
        kj3 kj3Var = new kj3(qkVar, v72Var, zb3Var);
        vc0.j(qkVar, "shaderCache");
        vc0.j(v72Var, "texturedQuadFactory");
        vc0.j(gyVar, "cameraLifecycle");
        vc0.j(zb3Var, "gles20Wrapper");
        vc0.j(o53Var, "egL14ContextWrapper");
        vc0.j(bd4Var, "processingDisplayRotationObservable");
        vc0.j(bd4Var2, "defaultDisplayRotationObservable");
        vc0.j(bd4Var3, "glFinishEnabledObservable");
        vc0.j(hxVar, "runOnGlThread");
        this.a = gb2Var;
        this.b = gyVar;
        this.c = zb3Var;
        this.d = o53Var;
        this.e = kj3Var;
        this.f = bd4Var;
        this.g = bd4Var3;
        this.h = hxVar;
        hb4 hb4Var = new hb4(o53Var, zb3Var);
        ((y35) o53Var).a(hb4Var.c);
        this.i = hb4Var;
        int[] iArr = new int[1];
        hj0 hj0Var = new hj0(iArr);
        zb3Var.e();
        hj0Var.a();
        zb3Var.f("glGenTextures");
        int i = iArr[0];
        o74 o74Var = new o74(36197, i);
        zb3Var.e();
        o74Var.a();
        zb3Var.f("glBindTexture");
        vn1 vn1Var = new vn1(10241, 9729);
        zb3Var.e();
        vn1Var.a();
        zb3Var.f("glTexParameteri");
        vn1 vn1Var2 = new vn1(10240, 9729);
        zb3Var.e();
        vn1Var2.a();
        zb3Var.f("glTexParameteri");
        vn1 vn1Var3 = new vn1(10242, 33071);
        zb3Var.e();
        vn1Var3.a();
        zb3Var.f("glTexParameteri");
        vn1 vn1Var4 = new vn1(10243, 33071);
        zb3Var.e();
        vn1Var4.a();
        zb3Var.f("glTexParameteri");
        this.j = i;
        this.k = new AtomicBoolean();
        this.l = new ConcurrentHashMap();
        this.m = new AtomicBoolean();
        this.n = new f55(3, null);
        this.o = new f55(3, null);
        this.p = new z40();
        this.u = new vz2(0, 0);
        this.v = true;
        nj1 nj1Var = new nj1();
        this.w = nj1Var;
        e81.c(bd4Var2, new ft3(this), nj1Var);
    }

    public static final void H(Closeable closeable) throws IOException {
        vc0.j(closeable, "$inputAttachment");
        closeable.close();
    }

    public static final void K(AtomicBoolean atomicBoolean, ImageProcessor.c cVar, Set set, cl clVar, y56 y56Var, Surface surface, boolean z) throws IOException {
        sn4 sn4Var = null;
        if (atomicBoolean.get()) {
            fu0.a.a("LensCoreImageProcessor", "Connection to [" + cVar + "] has been cancelled", new Object[0]);
        } else {
            r90 r90Var = fu0.a;
            r90Var.a("LensCoreImageProcessor", "Connecting new output: " + cVar + " with options: " + set, new Object[0]);
            try {
                sn4 sn4Var2 = new sn4(surface, clVar.d, clVar.c, z);
                if (atomicBoolean.get()) {
                    r90Var.a("LensCoreImageProcessor", "Connection to [" + cVar + "] has been closed while creating window surface, releasing it", new Object[0]);
                    sn4Var2.close();
                } else if (surface.isValid()) {
                    kq3 kq3Var = (kq3) clVar.l.put(y56Var, sn4Var2);
                    clVar.m.set(true);
                    if (kq3Var != null) {
                        kq3Var.close();
                    }
                    r90Var.a("LensCoreImageProcessor", "Connected output: " + cVar, new Object[0]);
                } else {
                    r90Var.a("LensCoreImageProcessor", "Connection to [" + cVar + "] is not possible due to its surface being invalid", new Object[0]);
                    sn4Var2.close();
                }
                sn4Var = sn4Var2;
            } catch (q72 e) {
                fu0.a.d("LensCoreImageProcessor", e, "Could not create connection to [" + cVar + "] due to a GL error", new Object[0]);
            } catch (IllegalArgumentException e2) {
                fu0.a.f("LensCoreImageProcessor", "Could not create connection to [" + cVar + "] due to: " + e2.getMessage(), new Object[0]);
            }
        }
        if (sn4Var == null && z && surface.isValid()) {
            surface.release();
            fu0.a.a("LensCoreImageProcessor", "Released unused surface: " + surface + " created for output: " + cVar, new Object[0]);
        }
    }

    public static final void O(AtomicBoolean atomicBoolean, final cl clVar, final ImageProcessor.c cVar, final y56 y56Var, final Set set) {
        vc0.j(atomicBoolean, "$closed");
        vc0.j(clVar, "this$0");
        vc0.j(cVar, "$output");
        vc0.j(y56Var, "$outputWithOptions");
        vc0.j(set, "$options");
        if (atomicBoolean.compareAndSet(false, true)) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            clVar.h.a(new Runnable() { // from class: com.snap.camerakit.internal.bl
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    cl.w(this.a, y56Var, countDownLatch, cVar, set);
                }
            });
            if (countDownLatch.await(1L, TimeUnit.SECONDS)) {
                return;
            }
            fu0.a.f("LensCoreImageProcessor", "Timed out while waiting to release output: " + cVar, new Object[0]);
        }
    }

    public static final void P(AtomicBoolean atomicBoolean, Closeable closeable) throws IOException {
        vc0.j(atomicBoolean, "$closed");
        vc0.j(closeable, "$inputAttachment");
        if (atomicBoolean.compareAndSet(false, true)) {
            closeable.close();
        }
    }

    public static final void Q(ImageProcessor.c cVar, AtomicBoolean atomicBoolean, Set set, cl clVar, y56 y56Var) throws IOException {
        vc0.j(cVar, "$output");
        vc0.j(atomicBoolean, "$closed");
        vc0.j(set, "$options");
        vc0.j(clVar, "this$0");
        vc0.j(y56Var, "$outputWithOptions");
        K(atomicBoolean, cVar, set, clVar, y56Var, ((ImageProcessor.c.a) cVar).b(), false);
    }

    public static final void n(ImageProcessor.c cVar, AtomicBoolean atomicBoolean, Set set, cl clVar, y56 y56Var) throws IOException {
        vc0.j(cVar, "$output");
        vc0.j(atomicBoolean, "$closed");
        vc0.j(set, "$options");
        vc0.j(clVar, "this$0");
        vc0.j(y56Var, "$outputWithOptions");
        K(atomicBoolean, cVar, set, clVar, y56Var, new Surface(((ImageProcessor.c.b) cVar).b()), true);
    }

    public static final void q(cl clVar, int i, ImageProcessor.Input input, af1 af1Var, af1 af1Var2, gv0 gv0Var, gv0 gv0Var2, sk0 sk0Var, int i2, int i3, f55 f55Var, f55 f55Var2, o5 o5Var, f55 f55Var3, Set set, ImageProcessor.Input input2) {
        vc0.j(clVar, "this$0");
        vc0.j(input, "$input");
        vc0.j(af1Var, "$processingMode");
        vc0.j(af1Var2, "$maxOutputSize");
        vc0.j(gv0Var, "$inputWidthRelativeToRotation");
        vc0.j(gv0Var2, "$inputHeightRelativeToRotation");
        vc0.j(sk0Var, "$shouldSwapInputDimensions");
        vc0.j(f55Var, "$textureTransform");
        vc0.j(f55Var2, "$viewTransform");
        vc0.j(f55Var3, "$inputFrameTransform");
        vc0.j(set, "$options");
        Integer num = clVar.r;
        int iIntValue = num != null ? num.intValue() : clVar.s;
        int i4 = ((iIntValue - clVar.s) + n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER;
        int i5 = input.c() ? (i + iIntValue) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER : ((i - iIntValue) + n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER;
        clVar.h.a(new ia5(clVar, input2, clVar, af1Var, af1Var2, gv0Var, gv0Var2, sk0Var, i5, i2, i3, f55Var, f55Var2, o5Var, f55Var3, iIntValue, set, i4, i5, sk0Var));
    }

    public static final void u(cl clVar, b93 b93Var, Set set, int i, ImageProcessor.Input input) {
        vc0.j(clVar, "this$0");
        vc0.j(b93Var, "$input");
        vc0.j(set, "$options");
        clVar.h.a(new fu5(clVar, b93Var, set, i, clVar));
    }

    public static final void w(cl clVar, y56 y56Var, CountDownLatch countDownLatch, ImageProcessor.c cVar, Set set) throws IOException {
        vc0.j(clVar, "this$0");
        vc0.j(y56Var, "$outputWithOptions");
        vc0.j(countDownLatch, "$lock");
        vc0.j(cVar, "$output");
        vc0.j(set, "$options");
        kq3 kq3Var = (kq3) clVar.l.remove(y56Var);
        clVar.m.set(true);
        if (kq3Var != null) {
            fu0.a.a("LensCoreImageProcessor", "Attempting to release output: " + cVar, new Object[0]);
            try {
                try {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        ImageProcessor.c.e.a aVar = (ImageProcessor.c.e) it.next();
                        if (aVar instanceof ImageProcessor.c.e.a) {
                            clVar.D(kq3Var, aVar.a());
                        }
                    }
                    kq3Var.close();
                } catch (q72 e) {
                    fu0.a.d("LensCoreImageProcessor", e, "Could not apply options " + set + " to [" + cVar + "] on disconnect due to a GL error", new Object[0]);
                    kq3Var.close();
                }
                fu0.a.a("LensCoreImageProcessor", "Released output: " + cVar, new Object[0]);
            } catch (Throwable th) {
                kq3Var.close();
                throw th;
            }
        }
        countDownLatch.countDown();
    }

    public final void D(kq3 kq3Var, int i) throws q72 {
        if (kq3Var.c().isValid()) {
            kq3Var.k();
            zb3 zb3Var = this.c;
            float fRed = Color.red(i) / 255.0f;
            float fGreen = Color.green(i) / 255.0f;
            float fBlue = Color.blue(i) / 255.0f;
            float fAlpha = Color.alpha(i) / 255.0f;
            zb3Var.getClass();
            qt4 qt4Var = new qt4(fRed, fGreen, fBlue, fAlpha);
            zb3Var.e();
            qt4Var.a();
            zb3Var.f("glClearColor");
            zb3 zb3Var2 = this.c;
            zb3Var2.getClass();
            vj4 vj4Var = new vj4();
            zb3Var2.e();
            vj4Var.a();
            zb3Var2.f("glClear");
            kq3Var.d();
        }
    }

    public final Closeable a(final ImageProcessor.Input input, final Set set) {
        Object next;
        this.k.set(true);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.h.a(new jg4(this, atomicBoolean, input, this));
        this.t = this.s;
        int rotationDegrees = input.getRotationDegrees();
        int i = this.t;
        int i2 = input.c() ? ((rotationDegrees - i) + n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER : (rotationDegrees + i) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER;
        o5 o5Var = null;
        final f55 f55Var = new f55(3, null);
        final f55 f55Var2 = new f55(3, null);
        final f55 f55Var3 = new f55(3, null);
        final sk0 sk0Var = new sk0();
        sk0Var.a = input.getRotationDegrees() % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER != 0;
        Iterator it = set.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((ImageProcessor.Input.d) next) instanceof ImageProcessor.Input.d.a.a));
        ImageProcessor.Input.d.a.a aVar = next instanceof ImageProcessor.Input.d.a.a ? (ImageProcessor.Input.d.a.a) next : null;
        if (aVar != null) {
            float width = (input.getWidth() / input.getHeight()) / (aVar.b() / aVar.a());
            float fMax = Math.max(width, 1.0f);
            float fMax2 = Math.max(1.0f / width, 1.0f);
            int width2 = (((int) (input.getWidth() / fMax)) / 2) * 2;
            int height = (((int) (input.getHeight() / fMax2)) / 2) * 2;
            f55 f55Var4 = new f55(3, null);
            y50.a(f55Var4, aVar.b(), aVar.a(), false, input.getWidth(), input.getHeight(), false);
            o5Var = new o5(Integer.valueOf(width2), Integer.valueOf(height), f55Var4);
        }
        final o5 o5Var2 = o5Var;
        final int iIntValue = o5Var2 != null ? ((Number) o5Var2.a).intValue() : input.getWidth();
        final int iIntValue2 = o5Var2 != null ? ((Number) o5Var2.b).intValue() : input.getHeight();
        y56 y56Var = !sk0Var.a ? new y56(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)) : new y56(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
        final gv0 gv0Var = new gv0();
        gv0Var.a = ((Number) y56Var.a).intValue();
        final gv0 gv0Var2 = new gv0();
        int iIntValue3 = ((Number) y56Var.b).intValue();
        gv0Var2.a = iIntValue3;
        int i3 = gv0Var.a;
        this.u = new vz2(i3, iIntValue3);
        final af1 af1Var = new af1();
        af1Var.a = wt0.PREVIEW;
        final int i4 = i2;
        final af1 af1Var2 = new af1();
        af1Var2.a = new vz2(i3, iIntValue3);
        nj1 nj1Var = new nj1();
        e81.c(this.f, new iq4(this), nj1Var);
        e81.c(this.g, new i05(this), nj1Var);
        final Closeable closeableA = input.a(new Consumer() { // from class: com.snap.camerakit.internal.yk
            public final void accept(Object obj) {
                cl.q(this.a, i4, input, af1Var, af1Var2, gv0Var, gv0Var2, sk0Var, iIntValue, iIntValue2, f55Var2, f55Var, o5Var2, f55Var3, set, (ImageProcessor.Input) obj);
            }
        });
        nj1Var.a(gc0.i(new jz4() { // from class: com.snap.camerakit.internal.zk
            @Override // com.snap.camerakit.internal.jz4
            public final void run() throws IOException {
                cl.H(closeableA);
            }
        }));
        d04.b(this.p.a, nj1Var);
        return new Closeable() { // from class: com.snap.camerakit.internal.al
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                cl.P(atomicBoolean, closeableA);
            }
        };
    }

    public final Closeable b(final b93 b93Var, final Set set) {
        int i = b93Var.d;
        int i2 = this.t;
        int i3 = b93Var.e ? ((i - i2) + n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER : (i + i2) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER;
        Integer num = this.r;
        int iIntValue = num != null ? num.intValue() : this.s;
        final int i4 = b93Var.e ? (i3 + iIntValue) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER : ((i3 - iIntValue) + n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER;
        this.h.a(new jk5(this, b93Var, this));
        return b93Var.a(new Consumer() { // from class: com.snap.camerakit.internal.uk
            public final void accept(Object obj) {
                cl.u(this.a, b93Var, set, i4, (ImageProcessor.Input) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws q72 {
        hb4 hb4Var = this.i;
        ((y35) hb4Var.a).a(hb4Var.c);
        try {
            this.w.c();
            this.a.c();
            h61 h61Var = this.q;
            if (h61Var != null) {
                h61Var.close();
            }
            d04.a(this.p.a);
            Collection collectionValues = this.l.values();
            vc0.i(collectionValues, "outputs.values");
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((kq3) it.next()).close();
            }
            this.l.clear();
            zb3 zb3Var = this.c;
            int[] iArr = {this.j};
            zb3Var.getClass();
            n76 n76Var = new n76(iArr);
            zb3Var.e();
            n76Var.a();
            zb3Var.f("glDeleteTextures");
        } finally {
            y35 y35Var = (y35) this.i.a;
            wf3 wf3Var = y35Var.a;
            wf3.d(y35Var.b);
            hb4 hb4Var2 = this.i;
            o53 o53Var = hb4Var2.a;
            EGLSurface eGLSurface = hb4Var2.c;
            y35 y35Var2 = (y35) o53Var;
            y35Var2.getClass();
            vc0.j(eGLSurface, "eglSurface");
            wf3.e(y35Var2.b, eGLSurface);
        }
    }

    public final Closeable connectInput(ImageProcessor.Input input) {
        vc0.j(input, "input");
        return connectInput(input, d30.a);
    }

    public final Closeable connectOutput(ImageProcessor.c cVar) {
        vc0.j(cVar, "output");
        return connectOutput(cVar, d30.a);
    }

    public final Closeable observeRequiredCapabilities(final Consumer consumer) {
        vc0.j(consumer, "onCapabilitiesRequested");
        return ki1.c(bd4.E(bd4.j0(d30.a), this.a.n.c().e(e46.a).q0(z0.a)).i(new mo2() { // from class: com.snap.camerakit.internal.qa
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                consumer.accept((Set) obj);
            }
        }, oi4.e, oi4.c));
    }

    public final Closeable connectInput(ImageProcessor.Input input, Set set) {
        vc0.j(input, "input");
        vc0.j(set, "options");
        fu0.a.a("LensCoreImageProcessor", "Input available " + input + ", width: " + input.getWidth() + ", height: " + input.getHeight(), new Object[0]);
        return input instanceof b93 ? b((b93) input, set) : a(input, set);
    }

    public final Closeable connectOutput(ImageProcessor.c cVar, Set set) {
        final cl clVar;
        final ImageProcessor.c cVar2;
        final Set set2;
        vc0.j(cVar, "output");
        vc0.j(set, "options");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final y56 y56Var = new y56(cVar, set);
        if (this.l.containsKey(y56Var)) {
            clVar = this;
            cVar2 = cVar;
            set2 = set;
        } else if (cVar instanceof ImageProcessor.c.b) {
            clVar = this;
            cVar2 = cVar;
            set2 = set;
            this.h.a(new Runnable() { // from class: com.snap.camerakit.internal.vk
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    cl.n(cVar2, atomicBoolean, set2, clVar, y56Var);
                }
            });
        } else {
            clVar = this;
            cVar2 = cVar;
            set2 = set;
            if (cVar2 instanceof ImageProcessor.c.a) {
                clVar.h.a(new Runnable() { // from class: com.snap.camerakit.internal.wk
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        cl.Q(cVar2, atomicBoolean, set2, clVar, y56Var);
                    }
                });
            }
        }
        final Set set3 = set2;
        final ImageProcessor.c cVar3 = cVar2;
        final cl clVar2 = clVar;
        return new Closeable() { // from class: com.snap.camerakit.internal.xk
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                cl.O(atomicBoolean, clVar2, cVar3, y56Var, set3);
            }
        };
    }
}
