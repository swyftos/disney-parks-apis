package H1;

import android.text.TextUtils;
import java.util.regex.Pattern;
import v5.U;
import v5.v;
import v5.w;

/* JADX INFO: compiled from: TextEmphasis.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f1177d = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final v<String> f1178e = v.C("auto", "none");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final v<String> f1179f = v.D("dot", "sesame", "circle");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final v<String> f1180g = v.C("filled", "open");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final v<String> f1181h = v.D("after", "before", "outside");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1184c;

    private b(int i5, int i6, int i7) {
        this.f1182a = i5;
        this.f1183b = i6;
        this.f1184c = i7;
    }

    public static b a(String str) {
        if (str == null) {
            return null;
        }
        String strE = u5.b.e(str.trim());
        if (strE.isEmpty()) {
            return null;
        }
        return b(v.v(TextUtils.split(strE, f1177d)));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x0100  */
    /* JADX WARN: Code duplicated, block: B:69:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0107  */
    /* JADX WARN: Code duplicated, block: B:73:0x0109  */
    private static b b(v<String> vVar) {
        byte b5;
        int i5;
        int i6;
        String str;
        int iHashCode;
        String str2 = (String) w.c(U.e(f1181h, vVar), "outside");
        int iHashCode2 = str2.hashCode();
        int i7 = 2;
        byte b6 = 0;
        int i8 = -1;
        if (iHashCode2 != -1392885889) {
            if (iHashCode2 != -1106037339) {
                if (iHashCode2 == 92734940 && str2.equals("after")) {
                    b5 = 0;
                } else {
                    b5 = -1;
                }
            } else if (str2.equals("outside")) {
                b5 = 1;
            } else {
                b5 = -1;
            }
        } else if (str2.equals("before")) {
            b5 = 2;
        } else {
            b5 = -1;
        }
        if (b5 != 0) {
            i5 = b5 != 1 ? 1 : -2;
        } else {
            i5 = 2;
        }
        U.e eVarE = U.e(f1178e, vVar);
        if (!eVarE.isEmpty()) {
            String str3 = (String) eVarE.iterator().next();
            int iHashCode3 = str3.hashCode();
            if (iHashCode3 == 3005871) {
                str3.equals("auto");
            } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                i8 = 0;
            }
            return new b(i8, 0, i5);
        }
        U.e eVarE2 = U.e(f1180g, vVar);
        U.e eVarE3 = U.e(f1179f, vVar);
        if (eVarE2.isEmpty() && eVarE3.isEmpty()) {
            return new b(-1, 0, i5);
        }
        String str4 = (String) w.c(eVarE2, "filled");
        int iHashCode4 = str4.hashCode();
        if (iHashCode4 != -1274499742) {
            if (iHashCode4 == 3417674 && str4.equals("open")) {
                i6 = 2;
            }
            str = (String) w.c(eVarE3, "circle");
            iHashCode = str.hashCode();
            if (iHashCode != -1360216880) {
                if (iHashCode != -905816648) {
                    if (iHashCode == 99657 || !str.equals("dot")) {
                        b6 = -1;
                    }
                } else if (str.equals("sesame")) {
                    b6 = 1;
                } else {
                    b6 = -1;
                }
            } else if (str.equals("circle")) {
                b6 = 2;
            } else {
                b6 = -1;
            }
            if (b6 != 0) {
                if (b6 != 1) {
                    i7 = 1;
                } else {
                    i7 = 3;
                }
            }
            return new b(i7, i6, i5);
        }
        str4.equals("filled");
        i6 = 1;
        str = (String) w.c(eVarE3, "circle");
        iHashCode = str.hashCode();
        if (iHashCode != -1360216880) {
            if (iHashCode != -905816648) {
                if (iHashCode == 99657) {
                    b6 = -1;
                } else {
                    b6 = -1;
                }
            } else if (str.equals("sesame")) {
                b6 = 1;
            } else {
                b6 = -1;
            }
        } else if (str.equals("circle")) {
            b6 = 2;
        } else {
            b6 = -1;
        }
        if (b6 != 0) {
            if (b6 != 1) {
                i7 = 1;
            } else {
                i7 = 3;
            }
        }
        return new b(i7, i6, i5);
    }
}
