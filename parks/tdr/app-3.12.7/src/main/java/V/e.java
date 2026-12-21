package V;

import java.text.DecimalFormat;

/* JADX INFO: compiled from: SplineSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected a f11897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int[] f11898b = new int[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected float[] f11899c = new float[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f11901e;

    public float a(float f10) {
        return (float) this.f11897a.a(f10, 0);
    }

    public String toString() {
        String str = this.f11901e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f11900d; i10++) {
            str = str + "[" + this.f11898b[i10] + " , " + decimalFormat.format(this.f11899c[i10]) + "] ";
        }
        return str;
    }
}
