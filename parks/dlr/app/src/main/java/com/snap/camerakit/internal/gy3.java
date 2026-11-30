package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.listener.PlatformTrackingDelegate;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gy3 implements ue1, PlatformTrackingDelegate {
    public final gb2 a;
    public final lj1 b;
    public final Object c;
    public final ReentrantLock d;
    public final Condition e;
    public boolean f;
    public volatile Boolean g;
    public volatile jf h;
    public final et4 i;
    public final Object j;
    public final Object k;
    public final i41 l;

    public gy3(gb2 gb2Var, g53 g53Var, bb bbVar, bd4 bd4Var, sc3 sc3Var) {
        vc0.j(gb2Var, "lensCore");
        vc0.j(bbVar, "coreResourceManager");
        vc0.j(bd4Var, "platformTrackingAvailability");
        vc0.j(sc3Var, "qualifiedSchedulers");
        this.a = gb2Var;
        this.b = l15.a();
        this.c = w24.a(zy4.NONE, new g45(this));
        ReentrantLock reentrantLock = new ReentrantLock();
        this.d = reentrantLock;
        this.e = reentrantLock.newCondition();
        this.h = h5.a;
        this.i = new et4(new xx3(this, bd4Var, sc3Var));
        zy4 zy4Var = zy4.PUBLICATION;
        this.j = w24.a(zy4Var, new gu4(this));
        this.k = w24.a(zy4Var, new uj0(this));
        w24.a(zy4Var, new bo3(this));
        w24.a(zy4Var, new qe1(this));
        w24.a(zy4Var, new n86(this));
        gi2 gi2Var = new gi2(gb2Var, g53Var);
        r90 r90Var = fu0.a;
        r90Var.a("DefaultLensCore", "Created: " + gi2Var, new Object[0]);
        r90Var.a("DefaultLensCore", "Created: " + new qk4(gb2Var), new Object[0]);
        r90Var.a("DefaultLensCore", "Created: " + new x4(gb2Var), new Object[0]);
        i41 i41Var = new i41(gb2Var, this);
        r90Var.a("DefaultLensCore", "Created: " + i41Var, new Object[0]);
        this.l = i41Var;
        r90Var.a("DefaultLensCore", "Created: " + new v23(gb2Var), new Object[0]);
        bd4.r(new u0() { // from class: com.snap.camerakit.internal.ey3
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                gy3.c(this.a, oj5Var);
            }
        }).t0();
    }

    public static final void e(gy3 gy3Var) {
        vc0.j(gy3Var, "this$0");
        fu0.a.a("DefaultTracker", "Canceling raw TrackingData subscription", new Object[0]);
        gb2 gb2Var = gy3Var.a;
        de5 de5Var = de5.b;
        gb2Var.getClass();
        gb2Var.d.a(gb2Var.b(de5Var));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.ue1
    public final b03 a() {
        return (b03) this.k.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.ue1
    public final b03 b() {
        return (b03) this.j.getValue();
    }

    @Override // com.snap.camerakit.internal.ue1
    public final bd4 c() {
        return (bd4) this.i.getValue();
    }

    @Override // com.snap.camerakit.internal.ue1
    public final b03 d() {
        return this.l;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    public final boolean isDeviceSupported() {
        return ((Boolean) this.c.getValue()).booleanValue() && d(false);
    }

    public final float requestAnchorScale() {
        return 0.0f;
    }

    public final boolean requestTrackingBegin() {
        if (!d(true)) {
            return false;
        }
        this.b.a(mk0.a);
        return true;
    }

    public final boolean requestTrackingDataGeneration(float[] fArr, float[] fArr2, boolean z) {
        return false;
    }

    public final boolean requestTrackingEnd() {
        if (!d(true)) {
            return false;
        }
        this.b.a(av0.a);
        return true;
    }

    public final boolean requestTrackingReset() {
        return false;
    }

    public final boolean requestTrackingRestartAtPoint(float f, float f2) {
        return false;
    }

    public final boolean requestTrackingRestartWithExistingTransform(float[] fArr) {
        return false;
    }

    public static final void b(gy3 gy3Var) {
        if (gy3Var.f) {
            return;
        }
        gb2 gb2Var = gy3Var.a;
        boolean z = gb2Var.i;
        rb6 rb6Var = gb2Var.c;
        if (!z) {
            zs zsVar = (zs) rb6Var.e.getValue();
            if (zsVar.c != Thread.currentThread().getId()) {
                throw new IllegalStateException(w95.a(tx.a(new StringBuilder("Called on a thread with id ["), "] while expecting id ["), zsVar.c, ']'));
            }
            LSCoreManagerWrapper lSCoreManagerWrapper = zsVar.a;
            rb6.b(rb6Var, lSCoreManagerWrapper);
            lSCoreManagerWrapper.setPlatformTrackingDelegate(gy3Var);
        }
        gy3Var.f = true;
    }

    public static final void c(final gy3 gy3Var, oj5 oj5Var) {
        vc0.j(gy3Var, "this$0");
        vc0.j(oj5Var, "emitter");
        d04.b((bs3) oj5Var, gc0.i(new jz4() { // from class: com.snap.camerakit.internal.fy3
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                gy3.e(this.a);
            }
        }));
        gb2 gb2Var = gy3Var.a;
        bo5 bo5Var = bo5.b;
        gb2Var.getClass();
        gb2Var.d.a(gb2Var.b(bo5Var));
    }

    public final boolean d(boolean z) {
        if (!vc0.f(this.h, h5.a)) {
            return true;
        }
        if (!this.i.a()) {
            return false;
        }
        Boolean bool = this.g;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!z) {
            return !vc0.f(bool, Boolean.FALSE);
        }
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        while (!this.a.i && this.g == null) {
            try {
                try {
                    if (!this.e.await(3000L, TimeUnit.MILLISECONDS)) {
                        break;
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        reentrantLock.unlock();
        Boolean bool2 = this.g;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return false;
    }
}
