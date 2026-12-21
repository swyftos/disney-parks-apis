package Z0;

import J0.I;
import M0.C1466a;
import M0.G;

/* JADX INFO: compiled from: TrackSelectorResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q0.p[] f13902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x[] f13903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I f13904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f13905e;

    public D(Q0.p[] pVarArr, x[] xVarArr, I i10, Object obj) {
        C1466a.a(pVarArr.length == xVarArr.length);
        this.f13902b = pVarArr;
        this.f13903c = (x[]) xVarArr.clone();
        this.f13904d = i10;
        this.f13905e = obj;
        this.f13901a = pVarArr.length;
    }

    public boolean a(D d10) {
        if (d10 == null || d10.f13903c.length != this.f13903c.length) {
            return false;
        }
        for (int i10 = 0; i10 < this.f13903c.length; i10++) {
            if (!b(d10, i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(D d10, int i10) {
        return d10 != null && G.c(this.f13902b[i10], d10.f13902b[i10]) && G.c(this.f13903c[i10], d10.f13903c[i10]);
    }

    public boolean c(int i10) {
        return this.f13902b[i10] != null;
    }
}
