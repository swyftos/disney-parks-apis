package f8;

import android.text.TextUtils;
import com.google.common.base.p;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class a {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    private a(int i, int i2, int i3, int i4, int i5, int i10) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i10;
    }

    public static a a(String str) {
        p.d(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String strF = com.google.common.base.c.f(strArrSplit[i10].trim());
            strF.getClass();
            switch (strF) {
                case "end":
                    i3 = i10;
                    break;
                case "text":
                    i5 = i10;
                    break;
                case "layer":
                    i = i10;
                    break;
                case "start":
                    i2 = i10;
                    break;
                case "style":
                    i4 = i10;
                    break;
            }
        }
        if (i2 == -1 || i3 == -1 || i5 == -1) {
            return null;
        }
        return new a(i, i2, i3, i4, i5, strArrSplit.length);
    }
}
