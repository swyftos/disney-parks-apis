package G1;

import android.text.TextUtils;
import java.util.regex.Pattern;
import p267u5.AbstractC5175v;
import p267u5.C5176w;
import p267u5.U;

/* JADX INFO: compiled from: TextEmphasis.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f2241d = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AbstractC5175v<String> f2242e = AbstractC5175v.C("auto", "none");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AbstractC5175v<String> f2243f = AbstractC5175v.D("dot", "sesame", "circle");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AbstractC5175v<String> f2244g = AbstractC5175v.C("filled", "open");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AbstractC5175v<String> f2245h = AbstractC5175v.D("after", "before", "outside");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2248c;

    private b(int i10, int i11, int i12) {
        this.f2246a = i10;
        this.f2247b = i11;
        this.f2248c = i12;
    }

    public static b a(String str) {
        if (str == null) {
            return null;
        }
        String strE = p254t5.b.e(str.trim());
        if (strE.isEmpty()) {
            return null;
        }
        return b(AbstractC5175v.v(TextUtils.split(strE, f2241d)));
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
    private static b b(AbstractC5175v<String> abstractC5175v) {
        byte b10;
        int i10;
        int i11;
        String str;
        int iHashCode;
        String str2 = (String) C5176w.c(U.e(f2245h, abstractC5175v), "outside");
        int iHashCode2 = str2.hashCode();
        int i12 = 2;
        byte b11 = 0;
        int i13 = -1;
        if (iHashCode2 != -1392885889) {
            if (iHashCode2 != -1106037339) {
                if (iHashCode2 == 92734940 && str2.equals("after")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (str2.equals("outside")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
        } else if (str2.equals("before")) {
            b10 = 2;
        } else {
            b10 = -1;
        }
        if (b10 != 0) {
            i10 = b10 != 1 ? 1 : -2;
        } else {
            i10 = 2;
        }
        U.e eVarE = U.e(f2242e, abstractC5175v);
        if (!eVarE.isEmpty()) {
            String str3 = (String) eVarE.iterator().next();
            int iHashCode3 = str3.hashCode();
            if (iHashCode3 == 3005871) {
                str3.equals("auto");
            } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                i13 = 0;
            }
            return new b(i13, 0, i10);
        }
        U.e eVarE2 = U.e(f2244g, abstractC5175v);
        U.e eVarE3 = U.e(f2243f, abstractC5175v);
        if (eVarE2.isEmpty() && eVarE3.isEmpty()) {
            return new b(-1, 0, i10);
        }
        String str4 = (String) C5176w.c(eVarE2, "filled");
        int iHashCode4 = str4.hashCode();
        if (iHashCode4 != -1274499742) {
            if (iHashCode4 == 3417674 && str4.equals("open")) {
                i11 = 2;
            }
            str = (String) C5176w.c(eVarE3, "circle");
            iHashCode = str.hashCode();
            if (iHashCode != -1360216880) {
                if (iHashCode != -905816648) {
                    if (iHashCode == 99657 || !str.equals("dot")) {
                        b11 = -1;
                    }
                } else if (str.equals("sesame")) {
                    b11 = 1;
                } else {
                    b11 = -1;
                }
            } else if (str.equals("circle")) {
                b11 = 2;
            } else {
                b11 = -1;
            }
            if (b11 != 0) {
                if (b11 != 1) {
                    i12 = 1;
                } else {
                    i12 = 3;
                }
            }
            return new b(i12, i11, i10);
        }
        str4.equals("filled");
        i11 = 1;
        str = (String) C5176w.c(eVarE3, "circle");
        iHashCode = str.hashCode();
        if (iHashCode != -1360216880) {
            if (iHashCode != -905816648) {
                if (iHashCode == 99657) {
                    b11 = -1;
                } else {
                    b11 = -1;
                }
            } else if (str.equals("sesame")) {
                b11 = 1;
            } else {
                b11 = -1;
            }
        } else if (str.equals("circle")) {
            b11 = 2;
        } else {
            b11 = -1;
        }
        if (b11 != 0) {
            if (b11 != 1) {
                i12 = 1;
            } else {
                i12 = 3;
            }
        }
        return new b(i12, i11, i10);
    }
}
