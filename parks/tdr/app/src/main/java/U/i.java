package U;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: SolverVariable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i implements Comparable<i> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f4409r = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4411b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4415f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f4419j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4412c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f4413d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4414e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4416g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float[] f4417h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float[] f4418i = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b[] f4420k = new b[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f4421l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4422m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f4423n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f4424o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f4425p = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    HashSet<b> f4426q = null;

    /* JADX INFO: compiled from: SolverVariable.java */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f4419j = aVar;
    }

    static void g() {
        f4409r++;
    }

    public final void a(b bVar) {
        int i5 = 0;
        while (true) {
            int i6 = this.f4421l;
            if (i5 >= i6) {
                b[] bVarArr = this.f4420k;
                if (i6 >= bVarArr.length) {
                    this.f4420k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f4420k;
                int i7 = this.f4421l;
                bVarArr2[i7] = bVar;
                this.f4421l = i7 + 1;
                return;
            }
            if (this.f4420k[i5] == bVar) {
                return;
            } else {
                i5++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        return this.f4412c - iVar.f4412c;
    }

    public final void i(b bVar) {
        int i5 = this.f4421l;
        int i6 = 0;
        while (i6 < i5) {
            if (this.f4420k[i6] == bVar) {
                while (i6 < i5 - 1) {
                    b[] bVarArr = this.f4420k;
                    int i7 = i6 + 1;
                    bVarArr[i6] = bVarArr[i7];
                    i6 = i7;
                }
                this.f4421l--;
                return;
            }
            i6++;
        }
    }

    public void j() {
        this.f4411b = null;
        this.f4419j = a.UNKNOWN;
        this.f4414e = 0;
        this.f4412c = -1;
        this.f4413d = -1;
        this.f4415f = 0.0f;
        this.f4416g = false;
        this.f4423n = false;
        this.f4424o = -1;
        this.f4425p = 0.0f;
        int i5 = this.f4421l;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f4420k[i6] = null;
        }
        this.f4421l = 0;
        this.f4422m = 0;
        this.f4410a = false;
        Arrays.fill(this.f4418i, 0.0f);
    }

    public void k(d dVar, float f5) {
        this.f4415f = f5;
        this.f4416g = true;
        this.f4423n = false;
        this.f4424o = -1;
        this.f4425p = 0.0f;
        int i5 = this.f4421l;
        this.f4413d = -1;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f4420k[i6].A(dVar, this, false);
        }
        this.f4421l = 0;
    }

    public void l(a aVar, String str) {
        this.f4419j = aVar;
    }

    public final void m(d dVar, b bVar) {
        int i5 = this.f4421l;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f4420k[i6].B(dVar, bVar, false);
        }
        this.f4421l = 0;
    }

    public String toString() {
        if (this.f4411b != null) {
            return "" + this.f4411b;
        }
        return "" + this.f4412c;
    }
}
