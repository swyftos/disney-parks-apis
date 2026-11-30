package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.domain.ImageProcessingConfig;
import com.looksery.sdk.domain.RecordingState;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sx5 implements b03 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final ec6 b;
    public final sc3 c;
    public final /* synthetic */ gb2 d;
    public final /* synthetic */ od1 e;
    public final /* synthetic */ af1 f;
    public final /* synthetic */ af1 g;
    public final /* synthetic */ mo2 h;
    public final /* synthetic */ nu3 i;

    public sx5(gb2 gb2Var, od1 od1Var, af1 af1Var, af1 af1Var2, mo2 mo2Var, nu3 nu3Var) {
        this.d = gb2Var;
        this.e = od1Var;
        this.f = af1Var;
        this.g = af1Var2;
        this.h = mo2Var;
        this.i = nu3Var;
        gb2Var.getClass();
        this.b = ec6.a;
        this.c = gb2Var.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        return d(obj);
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        return this.d.i ? wj3.m(q31.a) : wj3.o(new uj4(this.d, hcVar, this, obj, hxVar));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return d(jfVar);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00fd  */
    public final Object d(Object obj) {
        q31 q31Var;
        Object obj2;
        RecordingState recordingState;
        boolean z;
        z12 z12Var;
        gb2 gb2Var = this.d;
        q31 q31Var2 = q31.a;
        boolean zIsEmpty = this.a.isEmpty();
        long jA = !zIsEmpty ? this.b.a(TimeUnit.MILLISECONDS) : 0L;
        boolean z2 = gb2Var.i;
        rb6 rb6Var = gb2Var.c;
        if (z2) {
            q31Var = q31Var2;
            obj2 = null;
        } else {
            zs zsVar = (zs) rb6Var.e.getValue();
            if (zsVar.c != Thread.currentThread().getId()) {
                throw new IllegalStateException(w95.a(tx.a(new StringBuilder("Called on a thread with id ["), "] while expecting id ["), zsVar.c, ']'));
            }
            LSCoreManagerWrapper lSCoreManagerWrapper = zsVar.a;
            rb6.b(rb6Var, lSCoreManagerWrapper);
            yr1 yr1Var = (yr1) obj;
            od1 od1Var = this.e;
            wt0 wt0Var = yr1Var.n;
            od1Var.getClass();
            int i = mn1.a[wt0Var.ordinal()];
            if (i == 1) {
                recordingState = RecordingState.PREVIEW;
            } else if (i == 2) {
                recordingState = RecordingState.VIDEO;
            } else {
                if (i != 3) {
                    throw new vh3();
                }
                recordingState = RecordingState.PHOTO;
            }
            lSCoreManagerWrapper.setRecordingState(recordingState);
            lSCoreManagerWrapper.setFrontCameraEnabled(yr1Var.m);
            ((yr1) this.f.a).getClass();
            int i2 = yr1Var.f;
            yr1 yr1Var2 = (yr1) this.f.a;
            if (i2 == yr1Var2.f && yr1Var.g == yr1Var2.g) {
                z = false;
            } else {
                lSCoreManagerWrapper.setInputImageSize(i2, yr1Var.g);
                this.g.a = new vz2(yr1Var.f, yr1Var.g);
                z = true;
            }
            int i3 = yr1Var.h;
            yr1 yr1Var3 = (yr1) this.f.a;
            if (i3 != yr1Var3.h || yr1Var.i != yr1Var3.i) {
                lSCoreManagerWrapper.setScreenSize(i3, yr1Var.i);
                z = true;
            }
            if (z) {
                mo2 mo2Var = this.h;
                this.e.getClass();
                mo2Var.accept(new vz2(yr1Var.f, yr1Var.g));
            }
            int i4 = yr1Var.f;
            yr1 yr1Var4 = (yr1) this.f.a;
            if (i4 == yr1Var4.f && yr1Var.g == yr1Var4.g) {
                if (yr1Var.j == yr1Var4.j) {
                    if (!(yr1Var.k == yr1Var4.k) || yr1Var.l != yr1Var4.l) {
                        lSCoreManagerWrapper.setCameraParams(yr1Var.j, yr1Var.k, yr1Var.l);
                    }
                } else {
                    lSCoreManagerWrapper.setCameraParams(yr1Var.j, yr1Var.k, yr1Var.l);
                }
            } else {
                lSCoreManagerWrapper.setCameraParams(yr1Var.j, yr1Var.k, yr1Var.l);
            }
            vz2 vz2Var = (vz2) this.i.a(this.g.a);
            boolean z3 = vz2Var.a > 0 && vz2Var.b > 0 && lSCoreManagerWrapper.hasLens() && !yr1Var.o;
            od1 od1Var2 = this.e;
            int i5 = z3 ? vz2Var.a : yr1Var.f;
            od1Var2.a = i5;
            int i6 = z3 ? vz2Var.b : yr1Var.g;
            od1Var2.b = i6;
            int iProcessFrameToTexture = lSCoreManagerWrapper.processFrameToTexture(yr1Var.a, yr1Var.b, yr1Var.c, yr1Var.d, yr1Var.e, i5, i6, (ImageProcessingConfig) null);
            af1 af1Var = this.f;
            yr1 yr1Var5 = (yr1) af1Var.a;
            yr1Var5.getClass();
            uh2.b.a(yr1Var5);
            q31Var = q31Var2;
            af1Var.a = z72.a(yr1Var.a, yr1Var.b, yr1Var.c, yr1Var.d, yr1Var.e, yr1Var.f, yr1Var.g, yr1Var.h, yr1Var.i, yr1Var.j, yr1Var.k, yr1Var.l, yr1Var.m, yr1Var.n);
            od1 od1Var3 = this.e;
            int i7 = od1Var3.a;
            int i8 = od1Var3.b;
            if (iProcessFrameToTexture == 0) {
                obj2 = q31Var;
            } else {
                z12 z12Var2 = (z12) is2.a.acquire();
                if (z12Var2 == null) {
                    z12Var = z12Var2;
                    z12Var = new z12();
                }
                z12Var = z12Var2;
                z12Var.a = iProcessFrameToTexture;
                z12Var.b = i7;
                z12Var.c = i8;
                obj2 = z12Var;
            }
        }
        Object obj3 = obj2 == null ? q31Var : obj2;
        if (!zIsEmpty) {
            long jA2 = this.b.a(TimeUnit.MILLISECONDS) - jA;
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((ai0) it.next()).c(jA2);
            }
        }
        return obj3;
    }

    public final String toString() {
        return "Operation[name: DefaultTextureProcessor#process, defaultValue: " + q31.a + ", trace: false]";
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return bd4.r(new s35(this)).v0(new nn5(j, timeUnit, this));
    }
}
