package x3;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class i implements Comparable<i> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f22856r = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f22858b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22862f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f22866j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22859c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f22860d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22861e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22863g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float[] f22864h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float[] f22865i = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b[] f22867k = new b[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f22868l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f22869m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f22870n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f22871o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f22872p = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    HashSet<b> f22873q = null;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f22866j = aVar;
    }

    static void d() {
        f22856r++;
    }

    public final void b(b bVar) {
        int i6 = 0;
        while (true) {
            int i7 = this.f22868l;
            if (i6 >= i7) {
                b[] bVarArr = this.f22867k;
                if (i7 >= bVarArr.length) {
                    this.f22867k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f22867k;
                int i8 = this.f22868l;
                bVarArr2[i8] = bVar;
                this.f22868l = i8 + 1;
                return;
            }
            if (this.f22867k[i6] == bVar) {
                return;
            } else {
                i6++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        return this.f22859c - iVar.f22859c;
    }

    public final void e(b bVar) {
        int i6 = this.f22868l;
        int i7 = 0;
        while (i7 < i6) {
            if (this.f22867k[i7] == bVar) {
                while (i7 < i6 - 1) {
                    b[] bVarArr = this.f22867k;
                    int i8 = i7 + 1;
                    bVarArr[i7] = bVarArr[i8];
                    i7 = i8;
                }
                this.f22868l--;
                return;
            }
            i7++;
        }
    }

    public void f() {
        this.f22858b = null;
        this.f22866j = a.UNKNOWN;
        this.f22861e = 0;
        this.f22859c = -1;
        this.f22860d = -1;
        this.f22862f = 0.0f;
        this.f22863g = false;
        this.f22870n = false;
        this.f22871o = -1;
        this.f22872p = 0.0f;
        int i6 = this.f22868l;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f22867k[i7] = null;
        }
        this.f22868l = 0;
        this.f22869m = 0;
        this.f22857a = false;
        Arrays.fill(this.f22865i, 0.0f);
    }

    public void g(d dVar, float f6) {
        this.f22862f = f6;
        this.f22863g = true;
        this.f22870n = false;
        this.f22871o = -1;
        this.f22872p = 0.0f;
        int i6 = this.f22868l;
        this.f22860d = -1;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f22867k[i7].A(dVar, this, false);
        }
        this.f22868l = 0;
    }

    public void h(a aVar, String str) {
        this.f22866j = aVar;
    }

    public final void j(d dVar, b bVar) {
        int i6 = this.f22868l;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f22867k[i7].B(dVar, bVar, false);
        }
        this.f22868l = 0;
    }

    public String toString() {
        if (this.f22858b != null) {
            return "" + this.f22858b;
        }
        return "" + this.f22859c;
    }
}
