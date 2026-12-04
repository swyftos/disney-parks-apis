package V;

import java.text.DecimalFormat;

/* JADX INFO: compiled from: SplineSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected a f4516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int[] f4517b = new int[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected float[] f4518c = new float[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f4520e;

    public float a(float f5) {
        return (float) this.f4516a.a(f5, 0);
    }

    public String toString() {
        String str = this.f4520e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i5 = 0; i5 < this.f4519d; i5++) {
            str = str + "[" + this.f4517b[i5] + " , " + decimalFormat.format(this.f4518c[i5]) + "] ";
        }
        return str;
    }
}
