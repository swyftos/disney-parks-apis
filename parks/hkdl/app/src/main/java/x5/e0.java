package x5;

import android.text.TextUtils;
import java.util.Arrays;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f23013f = t0.F0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f23014g = t0.F0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.common.a[] f23018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23019e;

    public e0(androidx.media3.common.a... aVarArr) {
        this("", aVarArr);
    }

    private static void c(String str, String str2, String str3, int i6) {
        z5.v.d("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i6 + ")"));
    }

    private static String d(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    private static int e(int i6) {
        return i6 | 16384;
    }

    private void f() {
        String strD = d(this.f23018d[0].f8716d);
        int iE = e(this.f23018d[0].f8718f);
        int i6 = 1;
        while (true) {
            androidx.media3.common.a[] aVarArr = this.f23018d;
            if (i6 >= aVarArr.length) {
                return;
            }
            if (!strD.equals(d(aVarArr[i6].f8716d))) {
                androidx.media3.common.a[] aVarArr2 = this.f23018d;
                c("languages", aVarArr2[0].f8716d, aVarArr2[i6].f8716d, i6);
                return;
            } else {
                if (iE != e(this.f23018d[i6].f8718f)) {
                    c("role flags", Integer.toBinaryString(this.f23018d[0].f8718f), Integer.toBinaryString(this.f23018d[i6].f8718f), i6);
                    return;
                }
                i6++;
            }
        }
    }

    public androidx.media3.common.a a(int i6) {
        return this.f23018d[i6];
    }

    public int b(androidx.media3.common.a aVar) {
        int i6 = 0;
        while (true) {
            androidx.media3.common.a[] aVarArr = this.f23018d;
            if (i6 >= aVarArr.length) {
                return -1;
            }
            if (aVar == aVarArr[i6]) {
                return i6;
            }
            i6++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e0.class == obj.getClass()) {
            e0 e0Var = (e0) obj;
            if (this.f23016b.equals(e0Var.f23016b) && Arrays.equals(this.f23018d, e0Var.f23018d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f23019e == 0) {
            this.f23019e = ((527 + this.f23016b.hashCode()) * 31) + Arrays.hashCode(this.f23018d);
        }
        return this.f23019e;
    }

    public String toString() {
        return this.f23016b + ": " + Arrays.toString(this.f23018d);
    }

    public e0(String str, androidx.media3.common.a... aVarArr) {
        com.google.common.base.p.d(aVarArr.length > 0);
        this.f23016b = str;
        this.f23018d = aVarArr;
        this.f23015a = aVarArr.length;
        String str2 = aVarArr[0].f8727o;
        this.f23017c = TextUtils.isEmpty(str2) ? v.k(aVarArr[0].f8726n) : v.k(str2);
        f();
    }
}
