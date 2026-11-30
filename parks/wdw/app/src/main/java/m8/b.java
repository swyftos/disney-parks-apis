package m8;

import android.text.TextUtils;
import com.google.common.collect.h1;
import com.google.common.collect.k1;
import com.google.common.collect.w2;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
final class b {
    private static final Pattern d = Pattern.compile("\\s+");
    private static final h1<String> e = h1.A("auto", "none");
    private static final h1<String> f = h1.B("dot", "sesame", "circle");
    private static final h1<String> g = h1.A("filled", "open");
    private static final h1<String> h = h1.B("after", "before", "outside");
    public final int a;
    public final int b;
    public final int c;

    private b(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public static b a(String str) {
        if (str == null) {
            return null;
        }
        String strF = com.google.common.base.c.f(str.trim());
        if (strF.isEmpty()) {
            return null;
        }
        return b(h1.v(TextUtils.split(strF, d)));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ef  */
    private static b b(h1<String> h1Var) {
        int i;
        w2.e eVarE;
        int i2;
        w2.e eVarE2;
        w2.e eVarE3;
        String str;
        int iHashCode;
        int i3;
        String str2;
        int iHashCode2;
        String str3;
        int iHashCode3;
        String str4 = (String) k1.h(w2.e(h, h1Var), "outside");
        int iHashCode4 = str4.hashCode();
        int i4 = 1;
        if (iHashCode4 != -1392885889) {
            if (iHashCode4 != -1106037339) {
                if (iHashCode4 == 92734940 && str4.equals("after")) {
                    i = 2;
                }
            } else if (str4.equals("outside")) {
                i = -2;
            }
            eVarE = w2.e(e, h1Var);
            i2 = -1;
            if (!eVarE.isEmpty()) {
                str3 = (String) eVarE.iterator().next();
                iHashCode3 = str3.hashCode();
                if (iHashCode3 != 3005871) {
                    str3.equals("auto");
                } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                    i2 = 0;
                }
                return new b(i2, 0, i);
            }
            eVarE2 = w2.e(g, h1Var);
            eVarE3 = w2.e(f, h1Var);
            if (!eVarE2.isEmpty() && eVarE3.isEmpty()) {
                return new b(-1, 0, i);
            }
            str = (String) k1.h(eVarE2, "filled");
            iHashCode = str.hashCode();
            if (iHashCode != -1274499742) {
                if (iHashCode == 3417674 && str.equals("open")) {
                    i3 = 2;
                }
                str2 = (String) k1.h(eVarE3, "circle");
                iHashCode2 = str2.hashCode();
                if (iHashCode2 != -1360216880) {
                    str2.equals("circle");
                } else if (iHashCode2 != -905816648) {
                    if (iHashCode2 == 99657 && str2.equals("dot")) {
                        i4 = 2;
                    }
                } else if (str2.equals("sesame")) {
                    i4 = 3;
                }
                return new b(i4, i3, i);
            }
            str.equals("filled");
            i3 = 1;
            str2 = (String) k1.h(eVarE3, "circle");
            iHashCode2 = str2.hashCode();
            if (iHashCode2 != -1360216880) {
                str2.equals("circle");
            } else if (iHashCode2 != -905816648) {
                if (iHashCode2 == 99657) {
                    i4 = 2;
                }
            } else if (str2.equals("sesame")) {
                i4 = 3;
            }
            return new b(i4, i3, i);
        }
        str4.equals("before");
        i = 1;
        eVarE = w2.e(e, h1Var);
        i2 = -1;
        if (!eVarE.isEmpty()) {
            str3 = (String) eVarE.iterator().next();
            iHashCode3 = str3.hashCode();
            if (iHashCode3 != 3005871) {
                str3.equals("auto");
            } else if (iHashCode3 == 3387192) {
                i2 = 0;
            }
            return new b(i2, 0, i);
        }
        eVarE2 = w2.e(g, h1Var);
        eVarE3 = w2.e(f, h1Var);
        if (!eVarE2.isEmpty()) {
        }
        str = (String) k1.h(eVarE2, "filled");
        iHashCode = str.hashCode();
        if (iHashCode != -1274499742) {
            if (iHashCode == 3417674) {
                i3 = 2;
            }
            str2 = (String) k1.h(eVarE3, "circle");
            iHashCode2 = str2.hashCode();
            if (iHashCode2 != -1360216880) {
                str2.equals("circle");
            } else if (iHashCode2 != -905816648) {
                if (iHashCode2 == 99657) {
                    i4 = 2;
                }
            } else if (str2.equals("sesame")) {
                i4 = 3;
            }
            return new b(i4, i3, i);
        }
        str.equals("filled");
        i3 = 1;
        str2 = (String) k1.h(eVarE3, "circle");
        iHashCode2 = str2.hashCode();
        if (iHashCode2 != -1360216880) {
            str2.equals("circle");
        } else if (iHashCode2 != -905816648) {
            if (iHashCode2 == 99657) {
                i4 = 2;
            }
        } else if (str2.equals("sesame")) {
            i4 = 3;
        }
        return new b(i4, i3, i);
    }
}
