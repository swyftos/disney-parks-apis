package V;

import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: TimeCycleSplineSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected a f4521a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f4525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f4526f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected long f4529i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f4522b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int[] f4523c = new int[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float[][] f4524d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected float[] f4527g = new float[3];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f4528h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected float f4530j = Float.NaN;

    public String toString() {
        String str = this.f4526f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i5 = 0; i5 < this.f4525e; i5++) {
            str = str + "[" + this.f4523c[i5] + " , " + decimalFormat.format(this.f4524d[i5]) + "] ";
        }
        return str;
    }
}
