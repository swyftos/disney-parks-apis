package I1;

import M0.C1466a;
import M0.C1470e;
import M0.G;
import M0.m;
import M0.v;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebvttCssParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f2670c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f2671d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f2672a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f2673b = new StringBuilder();

    private void a(c cVar, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f2670c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                cVar.z((String) C1466a.e(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrA1 = G.a1(str, "\\.");
        String str2 = strArrA1[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            cVar.y(str2.substring(0, iIndexOf2));
            cVar.x(str2.substring(iIndexOf2 + 1));
        } else {
            cVar.y(str2);
        }
        if (strArrA1.length > 1) {
            cVar.w((String[]) G.Q0(strArrA1, 1, strArrA1.length));
        }
    }

    private static boolean b(v vVar) {
        int iF = vVar.f();
        int iG = vVar.g();
        byte[] bArrE = vVar.e();
        if (iF + 2 > iG) {
            return false;
        }
        int i10 = iF + 1;
        if (bArrE[iF] != 47) {
            return false;
        }
        int i11 = iF + 2;
        if (bArrE[i10] != 42) {
            return false;
        }
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iG) {
                vVar.V(iG - vVar.f());
                return true;
            }
            if (((char) bArrE[i11]) == '*' && ((char) bArrE[i12]) == '/') {
                i11 += 2;
                iG = i11;
            } else {
                i11 = i12;
            }
        }
    }

    private static boolean c(v vVar) {
        char cK = k(vVar, vVar.f());
        if (cK != '\t' && cK != '\n' && cK != '\f' && cK != '\r' && cK != ' ') {
            return false;
        }
        vVar.V(1);
        return true;
    }

    private static void e(String str, c cVar) {
        Matcher matcher = f2671d.matcher(p254t5.b.e(str));
        if (!matcher.matches()) {
            m.h("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) C1466a.e(matcher.group(2));
        str2.getClass();
        switch (str2) {
            case "%":
                cVar.t(3);
                break;
            case "em":
                cVar.t(2);
                break;
            case "px":
                cVar.t(1);
                break;
            default:
                throw new IllegalStateException();
        }
        cVar.s(Float.parseFloat((String) C1466a.e(matcher.group(1))));
    }

    private static String f(v vVar, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int iF = vVar.f();
        int iG = vVar.g();
        while (iF < iG && !z10) {
            char c10 = (char) vVar.e()[iF];
            if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                z10 = true;
            } else {
                iF++;
                sb2.append(c10);
            }
        }
        vVar.V(iF - vVar.f());
        return sb2.toString();
    }

    static String g(v vVar, StringBuilder sb2) {
        n(vVar);
        if (vVar.a() == 0) {
            return null;
        }
        String strF = f(vVar, sb2);
        if (!"".equals(strF)) {
            return strF;
        }
        return "" + ((char) vVar.H());
    }

    private static String h(v vVar, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder();
        boolean z10 = false;
        while (!z10) {
            int iF = vVar.f();
            String strG = g(vVar, sb2);
            if (strG == null) {
                return null;
            }
            if ("}".equals(strG) || ";".equals(strG)) {
                vVar.U(iF);
                z10 = true;
            } else {
                sb3.append(strG);
            }
        }
        return sb3.toString();
    }

    private static String i(v vVar, StringBuilder sb2) {
        n(vVar);
        if (vVar.a() < 5 || !"::cue".equals(vVar.E(5))) {
            return null;
        }
        int iF = vVar.f();
        String strG = g(vVar, sb2);
        if (strG == null) {
            return null;
        }
        if ("{".equals(strG)) {
            vVar.U(iF);
            return "";
        }
        String strL = "(".equals(strG) ? l(vVar) : null;
        if (")".equals(g(vVar, sb2))) {
            return strL;
        }
        return null;
    }

    private static void j(v vVar, c cVar, StringBuilder sb2) {
        n(vVar);
        String strF = f(vVar, sb2);
        if (!"".equals(strF) && ":".equals(g(vVar, sb2))) {
            n(vVar);
            String strH = h(vVar, sb2);
            if (strH == null || "".equals(strH)) {
                return;
            }
            int iF = vVar.f();
            String strG = g(vVar, sb2);
            if (!";".equals(strG)) {
                if (!"}".equals(strG)) {
                    return;
                } else {
                    vVar.U(iF);
                }
            }
            if ("color".equals(strF)) {
                cVar.q(C1470e.b(strH));
                return;
            }
            if ("background-color".equals(strF)) {
                cVar.n(C1470e.b(strH));
                return;
            }
            boolean z10 = true;
            if ("ruby-position".equals(strF)) {
                if ("over".equals(strH)) {
                    cVar.v(1);
                    return;
                } else {
                    if ("under".equals(strH)) {
                        cVar.v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strF)) {
                if (!"all".equals(strH) && !strH.startsWith("digits")) {
                    z10 = false;
                }
                cVar.p(z10);
                return;
            }
            if ("text-decoration".equals(strF)) {
                if ("underline".equals(strH)) {
                    cVar.A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strF)) {
                cVar.r(strH);
                return;
            }
            if ("font-weight".equals(strF)) {
                if ("bold".equals(strH)) {
                    cVar.o(true);
                }
            } else if ("font-style".equals(strF)) {
                if ("italic".equals(strH)) {
                    cVar.u(true);
                }
            } else if ("font-size".equals(strF)) {
                e(strH, cVar);
            }
        }
    }

    private static char k(v vVar, int i10) {
        return (char) vVar.e()[i10];
    }

    private static String l(v vVar) {
        int iF = vVar.f();
        int iG = vVar.g();
        boolean z10 = false;
        while (iF < iG && !z10) {
            int i10 = iF + 1;
            z10 = ((char) vVar.e()[iF]) == ')';
            iF = i10;
        }
        return vVar.E((iF - 1) - vVar.f()).trim();
    }

    static void m(v vVar) {
        while (!TextUtils.isEmpty(vVar.s())) {
        }
    }

    static void n(v vVar) {
        while (true) {
            for (boolean z10 = true; vVar.a() > 0 && z10; z10 = false) {
                if (!c(vVar) && !b(vVar)) {
                }
            }
            return;
        }
    }

    public List<c> d(v vVar) {
        this.f2673b.setLength(0);
        int iF = vVar.f();
        m(vVar);
        this.f2672a.S(vVar.e(), vVar.f());
        this.f2672a.U(iF);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strI = i(this.f2672a, this.f2673b);
            if (strI == null || !"{".equals(g(this.f2672a, this.f2673b))) {
                break;
            }
            c cVar = new c();
            a(cVar, strI);
            String str = null;
            boolean z10 = false;
            while (!z10) {
                int iF2 = this.f2672a.f();
                String strG = g(this.f2672a, this.f2673b);
                boolean z11 = strG == null || "}".equals(strG);
                if (!z11) {
                    this.f2672a.U(iF2);
                    j(this.f2672a, cVar, this.f2673b);
                }
                str = strG;
                z10 = z11;
            }
            if ("}".equals(str)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }
}
