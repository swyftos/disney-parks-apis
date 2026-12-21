package U;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: SolverVariable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i implements Comparable<i> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f11514r = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11516b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11520f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f11524j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11517c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f11518d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11519e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11521g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float[] f11522h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float[] f11523i = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b[] f11525k = new b[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f11526l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11527m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f11528n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f11529o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f11530p = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    HashSet<b> f11531q = null;

    /* JADX INFO: compiled from: SolverVariable.java */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f11524j = aVar;
    }

    static void g() {
        f11514r++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f11526l;
            if (i10 >= i11) {
                b[] bVarArr = this.f11525k;
                if (i11 >= bVarArr.length) {
                    this.f11525k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f11525k;
                int i12 = this.f11526l;
                bVarArr2[i12] = bVar;
                this.f11526l = i12 + 1;
                return;
            }
            if (this.f11525k[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        return this.f11517c - iVar.f11517c;
    }

    public final void i(b bVar) {
        int i10 = this.f11526l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f11525k[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f11525k;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f11526l--;
                return;
            }
            i11++;
        }
    }

    public void j() {
        this.f11516b = null;
        this.f11524j = a.UNKNOWN;
        this.f11519e = 0;
        this.f11517c = -1;
        this.f11518d = -1;
        this.f11520f = 0.0f;
        this.f11521g = false;
        this.f11528n = false;
        this.f11529o = -1;
        this.f11530p = 0.0f;
        int i10 = this.f11526l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f11525k[i11] = null;
        }
        this.f11526l = 0;
        this.f11527m = 0;
        this.f11515a = false;
        Arrays.fill(this.f11523i, 0.0f);
    }

    public void k(d dVar, float f10) {
        this.f11520f = f10;
        this.f11521g = true;
        this.f11528n = false;
        this.f11529o = -1;
        this.f11530p = 0.0f;
        int i10 = this.f11526l;
        this.f11518d = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f11525k[i11].A(dVar, this, false);
        }
        this.f11526l = 0;
    }

    public void l(a aVar, String str) {
        this.f11524j = aVar;
    }

    public final void m(d dVar, b bVar) {
        int i10 = this.f11526l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f11525k[i11].B(dVar, bVar, false);
        }
        this.f11526l = 0;
    }

    public String toString() {
        if (this.f11516b != null) {
            return "" + this.f11516b;
        }
        return "" + this.f11517c;
    }
}
