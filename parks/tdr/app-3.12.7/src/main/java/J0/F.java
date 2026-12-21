package J0;

import M0.C1466a;
import java.util.Arrays;

/* JADX INFO: compiled from: TrackGroup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class F {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f3164f = M0.G.y0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f3165g = M0.G.y0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r[] f3169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3170e;

    public F(r... rVarArr) {
        this("", rVarArr);
    }

    private static void c(String str, String str2, String str3, int i10) {
        M0.m.d("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i10 + ")"));
    }

    private static String d(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    private static int e(int i10) {
        return i10 | 16384;
    }

    private void f() {
        String strD = d(this.f3169d[0].f3453d);
        int iE = e(this.f3169d[0].f3455f);
        int i10 = 1;
        while (true) {
            r[] rVarArr = this.f3169d;
            if (i10 >= rVarArr.length) {
                return;
            }
            if (!strD.equals(d(rVarArr[i10].f3453d))) {
                r[] rVarArr2 = this.f3169d;
                c("languages", rVarArr2[0].f3453d, rVarArr2[i10].f3453d, i10);
                return;
            } else {
                if (iE != e(this.f3169d[i10].f3455f)) {
                    c("role flags", Integer.toBinaryString(this.f3169d[0].f3455f), Integer.toBinaryString(this.f3169d[i10].f3455f), i10);
                    return;
                }
                i10++;
            }
        }
    }

    public r a(int i10) {
        return this.f3169d[i10];
    }

    public int b(r rVar) {
        int i10 = 0;
        while (true) {
            r[] rVarArr = this.f3169d;
            if (i10 >= rVarArr.length) {
                return -1;
            }
            if (rVar == rVarArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && F.class == obj.getClass()) {
            F f10 = (F) obj;
            if (this.f3167b.equals(f10.f3167b) && Arrays.equals(this.f3169d, f10.f3169d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f3170e == 0) {
            this.f3170e = ((527 + this.f3167b.hashCode()) * 31) + Arrays.hashCode(this.f3169d);
        }
        return this.f3170e;
    }

    public F(String str, r... rVarArr) {
        C1466a.a(rVarArr.length > 0);
        this.f3167b = str;
        this.f3169d = rVarArr;
        this.f3166a = rVarArr.length;
        int i10 = y.i(rVarArr[0].f3463n);
        this.f3168c = i10 == -1 ? y.i(rVarArr[0].f3462m) : i10;
        f();
    }
}
