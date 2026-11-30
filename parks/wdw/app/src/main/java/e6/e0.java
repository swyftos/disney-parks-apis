package e6;

import android.text.TextUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import h6.q0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public final class e0 {
    private static final String f = q0.F0(0);
    private static final String g = q0.F0(1);
    public final int a;
    public final String b;
    public final int c;
    private final androidx.media3.common.a[] d;
    private int e;

    public e0(androidx.media3.common.a... aVarArr) {
        this(ResidentOffersDataFactory.EMPTY_STRING, aVarArr);
    }

    private static void c(String str, String str2, String str3, int i) {
        h6.t.d("TrackGroup", ResidentOffersDataFactory.EMPTY_STRING, new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i + ")"));
    }

    private static String d(String str) {
        return (str == null || str.equals("und")) ? ResidentOffersDataFactory.EMPTY_STRING : str;
    }

    private static int e(int i) {
        return i | 16384;
    }

    private void f() {
        String strD = d(this.d[0].d);
        int iE = e(this.d[0].f);
        int i = 1;
        while (true) {
            androidx.media3.common.a[] aVarArr = this.d;
            if (i >= aVarArr.length) {
                return;
            }
            if (!strD.equals(d(aVarArr[i].d))) {
                androidx.media3.common.a[] aVarArr2 = this.d;
                c("languages", aVarArr2[0].d, aVarArr2[i].d, i);
                return;
            } else {
                if (iE != e(this.d[i].f)) {
                    c("role flags", Integer.toBinaryString(this.d[0].f), Integer.toBinaryString(this.d[i].f), i);
                    return;
                }
                i++;
            }
        }
    }

    public androidx.media3.common.a a(int i) {
        return this.d[i];
    }

    public int b(androidx.media3.common.a aVar) {
        int i = 0;
        while (true) {
            androidx.media3.common.a[] aVarArr = this.d;
            if (i >= aVarArr.length) {
                return -1;
            }
            if (aVar == aVarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e0.class == obj.getClass()) {
            e0 e0Var = (e0) obj;
            if (this.b.equals(e0Var.b) && Arrays.equals(this.d, e0Var.d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.e == 0) {
            this.e = ((527 + this.b.hashCode()) * 31) + Arrays.hashCode(this.d);
        }
        return this.e;
    }

    public String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }

    public e0(String str, androidx.media3.common.a... aVarArr) {
        com.google.common.base.s.d(aVarArr.length > 0);
        this.b = str;
        this.d = aVarArr;
        this.a = aVarArr.length;
        String str2 = aVarArr[0].o;
        this.c = TextUtils.isEmpty(str2) ? v.k(aVarArr[0].n) : v.k(str2);
        f();
    }
}
