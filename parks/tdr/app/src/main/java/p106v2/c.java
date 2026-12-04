package p106v2;

import A2.b;
import A2.g;

/* JADX INFO: compiled from: GradientColor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f20273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f20274b;

    public c(float[] fArr, int[] iArr) {
        this.f20273a = fArr;
        this.f20274b = iArr;
    }

    public int[] a() {
        return this.f20274b;
    }

    public float[] b() {
        return this.f20273a;
    }

    public int c() {
        return this.f20274b.length;
    }

    public void d(c cVar, c cVar2, float f5) {
        if (cVar.f20274b.length == cVar2.f20274b.length) {
            for (int i5 = 0; i5 < cVar.f20274b.length; i5++) {
                this.f20273a[i5] = g.k(cVar.f20273a[i5], cVar2.f20273a[i5], f5);
                this.f20274b[i5] = b.c(f5, cVar.f20274b[i5], cVar2.f20274b[i5]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + cVar.f20274b.length + " vs " + cVar2.f20274b.length + ")");
    }
}
