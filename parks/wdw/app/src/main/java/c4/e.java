package c4;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c4.b f10116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f10117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f10118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10119d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f10120e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10121f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<c> f10122g = new ArrayList<>();

    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar.f10140a, cVar2.f10140a);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f10125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f10126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f10127d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f10128e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float[] f10129f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double[] f10130g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float[] f10131h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float[] f10132i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float[] f10133j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float[] f10134k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f10135l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        c4.b f10136m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double[] f10137n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double[] f10138o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f10139p;

        b(int i6, String str, int i7, int i8) {
            h hVar = new h();
            this.f10125b = hVar;
            this.f10126c = 0;
            this.f10127d = 1;
            this.f10128e = 2;
            this.f10135l = i6;
            this.f10124a = i7;
            hVar.e(i6, str);
            this.f10129f = new float[i8];
            this.f10130g = new double[i8];
            this.f10131h = new float[i8];
            this.f10132i = new float[i8];
            this.f10133j = new float[i8];
            this.f10134k = new float[i8];
        }

        public double a(float f6) {
            c4.b bVar = this.f10136m;
            if (bVar != null) {
                bVar.d(f6, this.f10137n);
            } else {
                double[] dArr = this.f10137n;
                dArr[0] = this.f10132i[0];
                dArr[1] = this.f10133j[0];
                dArr[2] = this.f10129f[0];
            }
            double[] dArr2 = this.f10137n;
            return dArr2[0] + (this.f10125b.c(f6, dArr2[1]) * this.f10137n[2]);
        }

        public void b(int i6, int i7, float f6, float f7, float f8, float f9) {
            this.f10130g[i6] = ((double) i7) / 100.0d;
            this.f10131h[i6] = f6;
            this.f10132i[i6] = f7;
            this.f10133j[i6] = f8;
            this.f10129f[i6] = f9;
        }

        public void c(float f6) {
            this.f10139p = f6;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f10130g.length, 3);
            float[] fArr = this.f10129f;
            this.f10137n = new double[fArr.length + 2];
            this.f10138o = new double[fArr.length + 2];
            if (this.f10130g[0] > 0.0d) {
                this.f10125b.a(0.0d, this.f10131h[0]);
            }
            double[] dArr2 = this.f10130g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f10125b.a(1.0d, this.f10131h[length]);
            }
            for (int i6 = 0; i6 < dArr.length; i6++) {
                double[] dArr3 = dArr[i6];
                dArr3[0] = this.f10132i[i6];
                dArr3[1] = this.f10133j[i6];
                dArr3[2] = this.f10129f[i6];
                this.f10125b.a(this.f10130g[i6], this.f10131h[i6]);
            }
            this.f10125b.d();
            double[] dArr4 = this.f10130g;
            if (dArr4.length > 1) {
                this.f10136m = c4.b.a(0, dArr4, dArr);
            } else {
                this.f10136m = null;
            }
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f10141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f10142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f10143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f10144e;

        public c(int i6, float f6, float f7, float f8, float f9) {
            this.f10140a = i6;
            this.f10141b = f9;
            this.f10142c = f7;
            this.f10143d = f6;
            this.f10144e = f8;
        }
    }

    public float a(float f6) {
        return (float) this.f10117b.a(f6);
    }

    protected void b(Object obj) {
    }

    public void c(int i6, int i7, String str, int i8, float f6, float f7, float f8, float f9) {
        this.f10122g.add(new c(i6, f6, f7, f8, f9));
        if (i8 != -1) {
            this.f10121f = i8;
        }
        this.f10119d = i7;
        this.f10120e = str;
    }

    public void d(int i6, int i7, String str, int i8, float f6, float f7, float f8, float f9, Object obj) {
        this.f10122g.add(new c(i6, f6, f7, f8, f9));
        if (i8 != -1) {
            this.f10121f = i8;
        }
        this.f10119d = i7;
        b(obj);
        this.f10120e = str;
    }

    public void e(String str) {
        this.f10118c = str;
    }

    public void f(float f6) {
        int size = this.f10122g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f10122g, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f10117b = new b(this.f10119d, this.f10120e, this.f10121f, size);
        int i6 = 0;
        for (c cVar : this.f10122g) {
            float f7 = cVar.f10143d;
            dArr[i6] = ((double) f7) * 0.01d;
            double[] dArr3 = dArr2[i6];
            float f8 = cVar.f10141b;
            dArr3[0] = f8;
            float f9 = cVar.f10142c;
            dArr3[1] = f9;
            float f10 = cVar.f10144e;
            dArr3[2] = f10;
            this.f10117b.b(i6, cVar.f10140a, f7, f9, f10, f8);
            i6++;
        }
        this.f10117b.c(f6);
        this.f10116a = c4.b.a(0, dArr, dArr2);
    }

    public boolean g() {
        return this.f10121f == 1;
    }

    public String toString() {
        String str = this.f10118c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (c cVar : this.f10122g) {
            str = str + "[" + cVar.f10140a + " , " + decimalFormat.format(cVar.f10141b) + "] ";
        }
        return str;
    }
}
