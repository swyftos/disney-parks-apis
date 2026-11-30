package y3;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y3.b f23868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f23869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f23870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23871d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f23872e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23873f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<c> f23874g = new ArrayList<>();

    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar.f23892a, cVar2.f23892a);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f23876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f23877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f23878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f23879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f23880e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float[] f23881f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double[] f23882g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float[] f23883h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float[] f23884i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float[] f23885j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float[] f23886k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f23887l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        y3.b f23888m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double[] f23889n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double[] f23890o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f23891p;

        b(int i6, String str, int i7, int i8) {
            h hVar = new h();
            this.f23877b = hVar;
            this.f23878c = 0;
            this.f23879d = 1;
            this.f23880e = 2;
            this.f23887l = i6;
            this.f23876a = i7;
            hVar.e(i6, str);
            this.f23881f = new float[i8];
            this.f23882g = new double[i8];
            this.f23883h = new float[i8];
            this.f23884i = new float[i8];
            this.f23885j = new float[i8];
            this.f23886k = new float[i8];
        }

        public double a(float f6) {
            y3.b bVar = this.f23888m;
            if (bVar != null) {
                bVar.d(f6, this.f23889n);
            } else {
                double[] dArr = this.f23889n;
                dArr[0] = this.f23884i[0];
                dArr[1] = this.f23885j[0];
                dArr[2] = this.f23881f[0];
            }
            double[] dArr2 = this.f23889n;
            return dArr2[0] + (this.f23877b.c(f6, dArr2[1]) * this.f23889n[2]);
        }

        public void b(int i6, int i7, float f6, float f7, float f8, float f9) {
            this.f23882g[i6] = ((double) i7) / 100.0d;
            this.f23883h[i6] = f6;
            this.f23884i[i6] = f7;
            this.f23885j[i6] = f8;
            this.f23881f[i6] = f9;
        }

        public void c(float f6) {
            this.f23891p = f6;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f23882g.length, 3);
            float[] fArr = this.f23881f;
            this.f23889n = new double[fArr.length + 2];
            this.f23890o = new double[fArr.length + 2];
            if (this.f23882g[0] > 0.0d) {
                this.f23877b.a(0.0d, this.f23883h[0]);
            }
            double[] dArr2 = this.f23882g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f23877b.a(1.0d, this.f23883h[length]);
            }
            for (int i6 = 0; i6 < dArr.length; i6++) {
                double[] dArr3 = dArr[i6];
                dArr3[0] = this.f23884i[i6];
                dArr3[1] = this.f23885j[i6];
                dArr3[2] = this.f23881f[i6];
                this.f23877b.a(this.f23882g[i6], this.f23883h[i6]);
            }
            this.f23877b.d();
            double[] dArr4 = this.f23882g;
            if (dArr4.length > 1) {
                this.f23888m = y3.b.a(0, dArr4, dArr);
            } else {
                this.f23888m = null;
            }
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f23893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f23894c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f23895d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f23896e;

        public c(int i6, float f6, float f7, float f8, float f9) {
            this.f23892a = i6;
            this.f23893b = f9;
            this.f23894c = f7;
            this.f23895d = f6;
            this.f23896e = f8;
        }
    }

    public float a(float f6) {
        return (float) this.f23869b.a(f6);
    }

    protected void b(Object obj) {
    }

    public void c(int i6, int i7, String str, int i8, float f6, float f7, float f8, float f9) {
        this.f23874g.add(new c(i6, f6, f7, f8, f9));
        if (i8 != -1) {
            this.f23873f = i8;
        }
        this.f23871d = i7;
        this.f23872e = str;
    }

    public void d(int i6, int i7, String str, int i8, float f6, float f7, float f8, float f9, Object obj) {
        this.f23874g.add(new c(i6, f6, f7, f8, f9));
        if (i8 != -1) {
            this.f23873f = i8;
        }
        this.f23871d = i7;
        b(obj);
        this.f23872e = str;
    }

    public void e(String str) {
        this.f23870c = str;
    }

    public void f(float f6) {
        int size = this.f23874g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f23874g, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f23869b = new b(this.f23871d, this.f23872e, this.f23873f, size);
        int i6 = 0;
        for (c cVar : this.f23874g) {
            float f7 = cVar.f23895d;
            dArr[i6] = ((double) f7) * 0.01d;
            double[] dArr3 = dArr2[i6];
            float f8 = cVar.f23893b;
            dArr3[0] = f8;
            float f9 = cVar.f23894c;
            dArr3[1] = f9;
            float f10 = cVar.f23896e;
            dArr3[2] = f10;
            this.f23869b.b(i6, cVar.f23892a, f7, f9, f10, f8);
            i6++;
        }
        this.f23869b.c(f6);
        this.f23868a = y3.b.a(0, dArr, dArr2);
    }

    public boolean g() {
        return this.f23873f == 1;
    }

    public String toString() {
        String str = this.f23870c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (c cVar : this.f23874g) {
            str = str + "[" + cVar.f23892a + " , " + decimalFormat.format(cVar.f23893b) + "] ";
        }
        return str;
    }
}
