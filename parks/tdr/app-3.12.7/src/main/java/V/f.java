package V;

import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: TimeCycleSplineSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected a f11902a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f11906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f11907f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected long f11910i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f11903b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int[] f11904c = new int[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float[][] f11905d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected float[] f11908g = new float[3];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f11909h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected float f11911j = Float.NaN;

    public String toString() {
        String str = this.f11907f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f11906e; i10++) {
            str = str + "[" + this.f11904c[i10] + " , " + decimalFormat.format(this.f11905d[i10]) + "] ";
        }
        return str;
    }
}
