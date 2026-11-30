package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.venuenext.vnlocationservice.Analytics;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ui4 implements b03 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final ec6 b;
    public final sc3 c;
    public final /* synthetic */ gb2 d;
    public final /* synthetic */ sk0 e;
    public final /* synthetic */ w25 f;
    public final /* synthetic */ af1 g;
    public final /* synthetic */ af1 h;

    public ui4(gb2 gb2Var, sk0 sk0Var, w25 w25Var, af1 af1Var, af1 af1Var2) {
        this.d = gb2Var;
        this.e = sk0Var;
        this.f = w25Var;
        this.g = af1Var;
        this.h = af1Var2;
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
        return this.d.i ? wj3.m(u92.a) : wj3.o(new y03(this.d, hcVar, this, obj, hxVar));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return d(jfVar);
    }

    public final Object d(Object obj) {
        u92 u92Var;
        byte[] bArr;
        gb2 gb2Var = this.d;
        u92 u92Var2 = u92.a;
        boolean zIsEmpty = this.a.isEmpty();
        long jA = !zIsEmpty ? this.b.a(TimeUnit.MILLISECONDS) : 0L;
        boolean z = gb2Var.i;
        rb6 rb6Var = gb2Var.c;
        if (!rb6Var.e.a() || z) {
            u92Var = null;
        } else {
            LSCoreManagerWrapper lSCoreManagerWrapper = ((zs) rb6Var.e.getValue()).a;
            zx4 zx4Var = (zx4) obj;
            sk0 sk0Var = this.e;
            this.f.getClass();
            sk0Var.a = false;
            int i = zx4Var.c;
            zx4 zx4Var2 = (zx4) this.g.a;
            if (i != zx4Var2.c || zx4Var.d != zx4Var2.d || zx4Var.e != zx4Var2.e) {
                if (this.e.a) {
                    this.h.a = new byte[zx4Var.e];
                }
                lSCoreManagerWrapper.setAudioParameters(zx4Var.d, zx4Var.e, i);
            }
            af1 af1Var = this.g;
            zx4 zx4Var3 = (zx4) af1Var.a;
            zx4Var3.getClass();
            x4.i iVar = m62.a;
            iVar.a(zx4Var3);
            byte[] bArr2 = zx4Var.a;
            int i2 = zx4Var.b;
            int i3 = zx4Var.c;
            int i4 = zx4Var.d;
            int i5 = zx4Var.e;
            vc0.j(bArr2, Analytics.DataStore.COLUMN);
            zx4 zx4Var4 = (zx4) iVar.acquire();
            if (zx4Var4 == null) {
                zx4Var4 = new zx4();
            }
            zx4Var4.a = bArr2;
            zx4Var4.b = i2;
            zx4Var4.c = i3;
            zx4Var4.d = i4;
            zx4Var4.e = i5;
            af1Var.a = zx4Var4;
            if (this.e.a) {
                byte[] bArr3 = zx4Var.a;
                int length = bArr3.length;
                af1 af1Var2 = this.h;
                if (length != ((byte[]) af1Var2.a).length) {
                    af1Var2.a = new byte[bArr3.length];
                }
                az2.b(bArr3, (byte[]) af1Var2.a, 0, 0, 14);
                bArr = (byte[]) this.h.a;
            } else {
                bArr = zx4Var.a;
            }
            lSCoreManagerWrapper.applySoundEffectsToInt16Data(bArr, zx4Var.b, zx4Var.d);
            u92Var = u92Var2;
        }
        if (u92Var != null) {
            u92Var2 = u92Var;
        }
        if (!zIsEmpty) {
            long jA2 = this.b.a(TimeUnit.MILLISECONDS) - jA;
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((ai0) it.next()).c(jA2);
            }
        }
        return u92Var2;
    }

    public final String toString() {
        return fn.a(new StringBuilder("Operation[name: DefaultAudioProcessor#process, defaultValue: "), u92.a, ", trace: false]");
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return bd4.r(new wl3(this)).v0(new r64(j, timeUnit, this));
    }
}
