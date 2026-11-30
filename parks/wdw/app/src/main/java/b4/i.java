package b4;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class i implements Comparable<i> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f8293r = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8295b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8299f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f8303j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8296c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8297d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8298e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8300g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float[] f8301h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float[] f8302i = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b[] f8304k = new b[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f8305l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8306m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f8307n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f8308o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f8309p = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    HashSet<b> f8310q = null;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f8303j = aVar;
    }

    static void d() {
        f8293r++;
    }

    public final void a(b bVar) {
        int i6 = 0;
        while (true) {
            int i7 = this.f8305l;
            if (i6 >= i7) {
                b[] bVarArr = this.f8304k;
                if (i7 >= bVarArr.length) {
                    this.f8304k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f8304k;
                int i8 = this.f8305l;
                bVarArr2[i8] = bVar;
                this.f8305l = i8 + 1;
                return;
            }
            if (this.f8304k[i6] == bVar) {
                return;
            } else {
                i6++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        return this.f8296c - iVar.f8296c;
    }

    public final void e(b bVar) {
        int i6 = this.f8305l;
        int i7 = 0;
        while (i7 < i6) {
            if (this.f8304k[i7] == bVar) {
                while (i7 < i6 - 1) {
                    b[] bVarArr = this.f8304k;
                    int i8 = i7 + 1;
                    bVarArr[i7] = bVarArr[i8];
                    i7 = i8;
                }
                this.f8305l--;
                return;
            }
            i7++;
        }
    }

    public void f() {
        this.f8295b = null;
        this.f8303j = a.UNKNOWN;
        this.f8298e = 0;
        this.f8296c = -1;
        this.f8297d = -1;
        this.f8299f = 0.0f;
        this.f8300g = false;
        this.f8307n = false;
        this.f8308o = -1;
        this.f8309p = 0.0f;
        int i6 = this.f8305l;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f8304k[i7] = null;
        }
        this.f8305l = 0;
        this.f8306m = 0;
        this.f8294a = false;
        Arrays.fill(this.f8302i, 0.0f);
    }

    public void g(d dVar, float f6) {
        this.f8299f = f6;
        this.f8300g = true;
        this.f8307n = false;
        this.f8308o = -1;
        this.f8309p = 0.0f;
        int i6 = this.f8305l;
        this.f8297d = -1;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f8304k[i7].A(dVar, this, false);
        }
        this.f8305l = 0;
    }

    public void h(a aVar, String str) {
        this.f8303j = aVar;
    }

    public final void i(d dVar, b bVar) {
        int i6 = this.f8305l;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f8304k[i7].B(dVar, bVar, false);
        }
        this.f8305l = 0;
    }

    public String toString() {
        if (this.f8295b != null) {
            return "" + this.f8295b;
        }
        return "" + this.f8296c;
    }
}
