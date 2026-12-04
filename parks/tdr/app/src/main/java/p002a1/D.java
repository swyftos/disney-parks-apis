package p002a1;

import K0.I;
import N0.C0574a;
import N0.G;
import R0.p;

/* JADX INFO: compiled from: TrackSelectorResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p[] f5441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x[] f5442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I f5443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f5444e;

    public D(p[] pVarArr, x[] xVarArr, I i5, Object obj) {
        C0574a.a(pVarArr.length == xVarArr.length);
        this.f5441b = pVarArr;
        this.f5442c = (x[]) xVarArr.clone();
        this.f5443d = i5;
        this.f5444e = obj;
        this.f5440a = pVarArr.length;
    }

    public boolean a(D d5) {
        if (d5 == null || d5.f5442c.length != this.f5442c.length) {
            return false;
        }
        for (int i5 = 0; i5 < this.f5442c.length; i5++) {
            if (!b(d5, i5)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(D d5, int i5) {
        return d5 != null && G.c(this.f5441b[i5], d5.f5441b[i5]) && G.c(this.f5442c[i5], d5.f5442c[i5]);
    }

    public boolean c(int i5) {
        return this.f5441b[i5] != null;
    }
}
