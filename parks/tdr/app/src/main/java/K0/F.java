package K0;

import N0.C0574a;
import java.util.Arrays;

/* JADX INFO: compiled from: TrackGroup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class F {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f1609f = N0.G.y0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f1610g = N0.G.y0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r[] f1614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1615e;

    public F(r... rVarArr) {
        this("", rVarArr);
    }

    private static void c(String str, String str2, String str3, int i5) {
        N0.m.d("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i5 + ")"));
    }

    private static String d(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    private static int e(int i5) {
        return i5 | 16384;
    }

    private void f() {
        String strD = d(this.f1614d[0].f1898d);
        int iE = e(this.f1614d[0].f1900f);
        int i5 = 1;
        while (true) {
            r[] rVarArr = this.f1614d;
            if (i5 >= rVarArr.length) {
                return;
            }
            if (!strD.equals(d(rVarArr[i5].f1898d))) {
                r[] rVarArr2 = this.f1614d;
                c("languages", rVarArr2[0].f1898d, rVarArr2[i5].f1898d, i5);
                return;
            } else {
                if (iE != e(this.f1614d[i5].f1900f)) {
                    c("role flags", Integer.toBinaryString(this.f1614d[0].f1900f), Integer.toBinaryString(this.f1614d[i5].f1900f), i5);
                    return;
                }
                i5++;
            }
        }
    }

    public r a(int i5) {
        return this.f1614d[i5];
    }

    public int b(r rVar) {
        int i5 = 0;
        while (true) {
            r[] rVarArr = this.f1614d;
            if (i5 >= rVarArr.length) {
                return -1;
            }
            if (rVar == rVarArr[i5]) {
                return i5;
            }
            i5++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && F.class == obj.getClass()) {
            F f5 = (F) obj;
            if (this.f1612b.equals(f5.f1612b) && Arrays.equals(this.f1614d, f5.f1614d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f1615e == 0) {
            this.f1615e = ((527 + this.f1612b.hashCode()) * 31) + Arrays.hashCode(this.f1614d);
        }
        return this.f1615e;
    }

    public F(String str, r... rVarArr) {
        C0574a.a(rVarArr.length > 0);
        this.f1612b = str;
        this.f1614d = rVarArr;
        this.f1611a = rVarArr.length;
        int i5 = y.i(rVarArr[0].f1908n);
        this.f1613c = i5 == -1 ? y.i(rVarArr[0].f1907m) : i5;
        f();
    }
}
