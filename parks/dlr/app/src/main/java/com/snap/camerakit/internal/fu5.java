package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fu5 implements Runnable {
    public final /* synthetic */ cl a;
    public final /* synthetic */ b93 b;
    public final /* synthetic */ Set c;
    public final /* synthetic */ int d;
    public final /* synthetic */ cl e;

    public fu5(cl clVar, b93 b93Var, Set set, int i, cl clVar2) {
        this.a = clVar;
        this.b = b93Var;
        this.c = set;
        this.d = i;
        this.e = clVar2;
    }

    @Override // java.lang.Runnable
    public final void run() throws q72 {
        float f;
        int i;
        vz2 vz2Var;
        o00 o00Var;
        Object ou2Var;
        hb4 hb4Var = this.a.i;
        ((y35) hb4Var.a).a(hb4Var.c);
        yp2 yp2Var = this.b.f;
        boolean zContains = this.c.contains(ImageProcessor.Input.d.b.a);
        boolean zContains2 = this.c.contains(ImageProcessor.Input.d.c.a);
        int i2 = zContains2 ? 180 : 0;
        b93 b93Var = this.b;
        int i3 = (b93Var.h + i2) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER;
        boolean z = b93Var.e ^ (zContains ^ zContains2);
        if (this.d % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER != 0) {
            vz2 vz2Var2 = this.e.u;
            f = vz2Var2.b;
            i = vz2Var2.a;
        } else {
            vz2 vz2Var3 = this.e.u;
            f = vz2Var3.a;
            i = vz2Var3.b;
        }
        float f2 = f / i;
        boolean z2 = yp2Var instanceof g72;
        if (z2) {
            g72 g72Var = (g72) yp2Var;
            vz2Var = new vz2(g72Var.a.getWidth(), g72Var.a.getHeight());
        } else {
            if (!(yp2Var instanceof eq1)) {
                throw new IllegalArgumentException("Unexpected frame " + this.e);
            }
            eq1 eq1Var = (eq1) yp2Var;
            vz2Var = new vz2(eq1Var.a.getWidth(), eq1Var.a.getHeight());
        }
        float f3 = vz2Var.a / vz2Var.b;
        if (Math.abs(f3 - f2) < 0.002f) {
            o00Var = new o00(0, 0, vz2Var.a, vz2Var.b);
        } else {
            float f4 = f3 / f2;
            float fMin = Math.min(1 / f4, 1.0f);
            float fMin2 = Math.min(f4, 1.0f);
            int i4 = vz2Var.a;
            int i5 = (((int) (i4 * fMin)) / 2) * 2;
            int i6 = vz2Var.b;
            int i7 = (((int) (i6 * fMin2)) / 2) * 2;
            int i8 = (i4 - i5) / 2;
            int i9 = (i6 - i7) / 2;
            o00Var = new o00(i8, i9, i5 + i8, i7 + i9);
        }
        fu0.a.a("LensCoreImageProcessor", "Process frame " + yp2Var + ", crop " + o00Var + ", processedSize " + this.e.u, new Object[0]);
        if (z2) {
            g72 g72Var2 = (g72) yp2Var;
            ou2Var = new fk2(g72Var2.a, this.d, z, g72Var2.e, o00Var, i3, this.b.g);
        } else {
            if (!(yp2Var instanceof eq1)) {
                throw new IllegalArgumentException("Unexpected image processor input " + yp2Var);
            }
            eq1 eq1Var2 = (eq1) yp2Var;
            ou2Var = new ou2(eq1Var2.a, this.d, z, eq1Var2.b, o00Var, i3, this.b.g);
        }
        l65 l65Var = (l65) this.e.a.k.a().a(ou2Var);
        yp2Var.e().accept(l65Var instanceof kw4 ? ((kw4) l65Var).a : null);
    }
}
