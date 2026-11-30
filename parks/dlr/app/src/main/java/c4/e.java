package c4;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c4.b f10347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f10348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f10349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10350d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f10351e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10352f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<c> f10353g = new ArrayList<>();

    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar.f10371a, cVar2.f10371a);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f10356b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f10357c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f10358d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f10359e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float[] f10360f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double[] f10361g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float[] f10362h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float[] f10363i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float[] f10364j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float[] f10365k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f10366l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        c4.b f10367m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double[] f10368n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double[] f10369o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f10370p;

        b(int i6, String str, int i7, int i8) {
            h hVar = new h();
            this.f10356b = hVar;
            this.f10357c = 0;
            this.f10358d = 1;
            this.f10359e = 2;
            this.f10366l = i6;
            this.f10355a = i7;
            hVar.e(i6, str);
            this.f10360f = new float[i8];
            this.f10361g = new double[i8];
            this.f10362h = new float[i8];
            this.f10363i = new float[i8];
            this.f10364j = new float[i8];
            this.f10365k = new float[i8];
        }

        public double a(float f6) {
            c4.b bVar = this.f10367m;
            if (bVar != null) {
                bVar.d(f6, this.f10368n);
            } else {
                double[] dArr = this.f10368n;
                dArr[0] = this.f10363i[0];
                dArr[1] = this.f10364j[0];
                dArr[2] = this.f10360f[0];
            }
            double[] dArr2 = this.f10368n;
            return dArr2[0] + (this.f10356b.c(f6, dArr2[1]) * this.f10368n[2]);
        }

        public void b(int i6, int i7, float f6, float f7, float f8, float f9) {
            this.f10361g[i6] = ((double) i7) / 100.0d;
            this.f10362h[i6] = f6;
            this.f10363i[i6] = f7;
            this.f10364j[i6] = f8;
            this.f10360f[i6] = f9;
        }

        public void c(float f6) {
            this.f10370p = f6;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f10361g.length, 3);
            float[] fArr = this.f10360f;
            this.f10368n = new double[fArr.length + 2];
            this.f10369o = new double[fArr.length + 2];
            if (this.f10361g[0] > 0.0d) {
                this.f10356b.a(0.0d, this.f10362h[0]);
            }
            double[] dArr2 = this.f10361g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f10356b.a(1.0d, this.f10362h[length]);
            }
            for (int i6 = 0; i6 < dArr.length; i6++) {
                double[] dArr3 = dArr[i6];
                dArr3[0] = this.f10363i[i6];
                dArr3[1] = this.f10364j[i6];
                dArr3[2] = this.f10360f[i6];
                this.f10356b.a(this.f10361g[i6], this.f10362h[i6]);
            }
            this.f10356b.d();
            double[] dArr4 = this.f10361g;
            if (dArr4.length > 1) {
                this.f10367m = c4.b.a(0, dArr4, dArr);
            } else {
                this.f10367m = null;
            }
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f10372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f10373c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f10374d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f10375e;

        public c(int i6, float f6, float f7, float f8, float f9) {
            this.f10371a = i6;
            this.f10372b = f9;
            this.f10373c = f7;
            this.f10374d = f6;
            this.f10375e = f8;
        }
    }

    public float a(float f6) {
        return (float) this.f10348b.a(f6);
    }

    protected void b(Object obj) {
    }

    public void c(int i6, int i7, String str, int i8, float f6, float f7, float f8, float f9) {
        this.f10353g.add(new c(i6, f6, f7, f8, f9));
        if (i8 != -1) {
            this.f10352f = i8;
        }
        this.f10350d = i7;
        this.f10351e = str;
    }

    public void d(int i6, int i7, String str, int i8, float f6, float f7, float f8, float f9, Object obj) {
        this.f10353g.add(new c(i6, f6, f7, f8, f9));
        if (i8 != -1) {
            this.f10352f = i8;
        }
        this.f10350d = i7;
        b(obj);
        this.f10351e = str;
    }

    public void e(String str) {
        this.f10349c = str;
    }

    public void f(float f6) {
        int size = this.f10353g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f10353g, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f10348b = new b(this.f10350d, this.f10351e, this.f10352f, size);
        int i6 = 0;
        for (c cVar : this.f10353g) {
            float f7 = cVar.f10374d;
            dArr[i6] = ((double) f7) * 0.01d;
            double[] dArr3 = dArr2[i6];
            float f8 = cVar.f10372b;
            dArr3[0] = f8;
            float f9 = cVar.f10373c;
            dArr3[1] = f9;
            float f10 = cVar.f10375e;
            dArr3[2] = f10;
            this.f10348b.b(i6, cVar.f10371a, f7, f9, f10, f8);
            i6++;
        }
        this.f10348b.c(f6);
        this.f10347a = c4.b.a(0, dArr, dArr2);
    }

    public boolean g() {
        return this.f10352f == 1;
    }

    public String toString() {
        String str = this.f10349c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (c cVar : this.f10353g) {
            str = str + "[" + cVar.f10371a + " , " + decimalFormat.format(cVar.f10372b) + "] ";
        }
        return str;
    }
}
