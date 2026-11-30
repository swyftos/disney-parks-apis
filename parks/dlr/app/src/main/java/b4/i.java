package b4;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class i implements Comparable<i> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f8522r = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8524b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8528f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f8532j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8525c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8526d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8527e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8529g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float[] f8530h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float[] f8531i = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b[] f8533k = new b[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f8534l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8535m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f8536n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f8537o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f8538p = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    HashSet<b> f8539q = null;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f8532j = aVar;
    }

    static void d() {
        f8522r++;
    }

    public final void a(b bVar) {
        int i6 = 0;
        while (true) {
            int i7 = this.f8534l;
            if (i6 >= i7) {
                b[] bVarArr = this.f8533k;
                if (i7 >= bVarArr.length) {
                    this.f8533k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f8533k;
                int i8 = this.f8534l;
                bVarArr2[i8] = bVar;
                this.f8534l = i8 + 1;
                return;
            }
            if (this.f8533k[i6] == bVar) {
                return;
            } else {
                i6++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        return this.f8525c - iVar.f8525c;
    }

    public final void e(b bVar) {
        int i6 = this.f8534l;
        int i7 = 0;
        while (i7 < i6) {
            if (this.f8533k[i7] == bVar) {
                while (i7 < i6 - 1) {
                    b[] bVarArr = this.f8533k;
                    int i8 = i7 + 1;
                    bVarArr[i7] = bVarArr[i8];
                    i7 = i8;
                }
                this.f8534l--;
                return;
            }
            i7++;
        }
    }

    public void f() {
        this.f8524b = null;
        this.f8532j = a.UNKNOWN;
        this.f8527e = 0;
        this.f8525c = -1;
        this.f8526d = -1;
        this.f8528f = 0.0f;
        this.f8529g = false;
        this.f8536n = false;
        this.f8537o = -1;
        this.f8538p = 0.0f;
        int i6 = this.f8534l;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f8533k[i7] = null;
        }
        this.f8534l = 0;
        this.f8535m = 0;
        this.f8523a = false;
        Arrays.fill(this.f8531i, 0.0f);
    }

    public void g(d dVar, float f6) {
        this.f8528f = f6;
        this.f8529g = true;
        this.f8536n = false;
        this.f8537o = -1;
        this.f8538p = 0.0f;
        int i6 = this.f8534l;
        this.f8526d = -1;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f8533k[i7].A(dVar, this, false);
        }
        this.f8534l = 0;
    }

    public void h(a aVar, String str) {
        this.f8532j = aVar;
    }

    public final void i(d dVar, b bVar) {
        int i6 = this.f8534l;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f8533k[i7].B(dVar, bVar, false);
        }
        this.f8534l = 0;
    }

    public String toString() {
        if (this.f8524b != null) {
            return "" + this.f8524b;
        }
        return "" + this.f8525c;
    }
}
