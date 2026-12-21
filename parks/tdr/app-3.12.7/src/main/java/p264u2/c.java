package p264u2;

import p329z2.b;
import p329z2.g;

/* JADX INFO: compiled from: GradientColor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f54851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f54852b;

    public c(float[] fArr, int[] iArr) {
        this.f54851a = fArr;
        this.f54852b = iArr;
    }

    public int[] a() {
        return this.f54852b;
    }

    public float[] b() {
        return this.f54851a;
    }

    public int c() {
        return this.f54852b.length;
    }

    public void d(c cVar, c cVar2, float f10) {
        if (cVar.f54852b.length == cVar2.f54852b.length) {
            for (int i10 = 0; i10 < cVar.f54852b.length; i10++) {
                this.f54851a[i10] = g.k(cVar.f54851a[i10], cVar2.f54851a[i10], f10);
                this.f54852b[i10] = b.c(f10, cVar.f54852b[i10], cVar2.f54852b[i10]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + cVar.f54852b.length + " vs " + cVar2.f54852b.length + ")");
    }
}
