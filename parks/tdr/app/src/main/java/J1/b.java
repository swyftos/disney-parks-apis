package J1;

import N0.C0574a;
import N0.C0578e;
import N0.G;
import N0.m;
import N0.v;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebvttCssParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f1367c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f1368d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f1369a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f1370b = new StringBuilder();

    private void a(c cVar, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f1367c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                cVar.z((String) C0574a.e(matcher.group(1)));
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
        int i5 = iF + 1;
        if (bArrE[iF] != 47) {
            return false;
        }
        int i6 = iF + 2;
        if (bArrE[i5] != 42) {
            return false;
        }
        while (true) {
            int i7 = i6 + 1;
            if (i7 >= iG) {
                vVar.V(iG - vVar.f());
                return true;
            }
            if (((char) bArrE[i6]) == '*' && ((char) bArrE[i7]) == '/') {
                i6 += 2;
                iG = i6;
            } else {
                i6 = i7;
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
        Matcher matcher = f1368d.matcher(u5.b.e(str));
        if (!matcher.matches()) {
            m.h("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) C0574a.e(matcher.group(2));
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
        cVar.s(Float.parseFloat((String) C0574a.e(matcher.group(1))));
    }

    private static String f(v vVar, StringBuilder sb) {
        boolean z4 = false;
        sb.setLength(0);
        int iF = vVar.f();
        int iG = vVar.g();
        while (iF < iG && !z4) {
            char c5 = (char) vVar.e()[iF];
            if ((c5 < 'A' || c5 > 'Z') && ((c5 < 'a' || c5 > 'z') && !((c5 >= '0' && c5 <= '9') || c5 == '#' || c5 == '-' || c5 == '.' || c5 == '_'))) {
                z4 = true;
            } else {
                iF++;
                sb.append(c5);
            }
        }
        vVar.V(iF - vVar.f());
        return sb.toString();
    }

    static String g(v vVar, StringBuilder sb) {
        n(vVar);
        if (vVar.a() == 0) {
            return null;
        }
        String strF = f(vVar, sb);
        if (!"".equals(strF)) {
            return strF;
        }
        return "" + ((char) vVar.H());
    }

    private static String h(v vVar, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z4 = false;
        while (!z4) {
            int iF = vVar.f();
            String strG = g(vVar, sb);
            if (strG == null) {
                return null;
            }
            if ("}".equals(strG) || ";".equals(strG)) {
                vVar.U(iF);
                z4 = true;
            } else {
                sb2.append(strG);
            }
        }
        return sb2.toString();
    }

    private static String i(v vVar, StringBuilder sb) {
        n(vVar);
        if (vVar.a() < 5 || !"::cue".equals(vVar.E(5))) {
            return null;
        }
        int iF = vVar.f();
        String strG = g(vVar, sb);
        if (strG == null) {
            return null;
        }
        if ("{".equals(strG)) {
            vVar.U(iF);
            return "";
        }
        String strL = "(".equals(strG) ? l(vVar) : null;
        if (")".equals(g(vVar, sb))) {
            return strL;
        }
        return null;
    }

    private static void j(v vVar, c cVar, StringBuilder sb) {
        n(vVar);
        String strF = f(vVar, sb);
        if (!"".equals(strF) && ":".equals(g(vVar, sb))) {
            n(vVar);
            String strH = h(vVar, sb);
            if (strH == null || "".equals(strH)) {
                return;
            }
            int iF = vVar.f();
            String strG = g(vVar, sb);
            if (!";".equals(strG)) {
                if (!"}".equals(strG)) {
                    return;
                } else {
                    vVar.U(iF);
                }
            }
            if ("color".equals(strF)) {
                cVar.q(C0578e.b(strH));
                return;
            }
            if ("background-color".equals(strF)) {
                cVar.n(C0578e.b(strH));
                return;
            }
            boolean z4 = true;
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
                    z4 = false;
                }
                cVar.p(z4);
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

    private static char k(v vVar, int i5) {
        return (char) vVar.e()[i5];
    }

    private static String l(v vVar) {
        int iF = vVar.f();
        int iG = vVar.g();
        boolean z4 = false;
        while (iF < iG && !z4) {
            int i5 = iF + 1;
            z4 = ((char) vVar.e()[iF]) == ')';
            iF = i5;
        }
        return vVar.E((iF - 1) - vVar.f()).trim();
    }

    static void m(v vVar) {
        while (!TextUtils.isEmpty(vVar.s())) {
        }
    }

    static void n(v vVar) {
        while (true) {
            for (boolean z4 = true; vVar.a() > 0 && z4; z4 = false) {
                if (!c(vVar) && !b(vVar)) {
                }
            }
            return;
        }
    }

    public List<c> d(v vVar) {
        this.f1370b.setLength(0);
        int iF = vVar.f();
        m(vVar);
        this.f1369a.S(vVar.e(), vVar.f());
        this.f1369a.U(iF);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strI = i(this.f1369a, this.f1370b);
            if (strI == null || !"{".equals(g(this.f1369a, this.f1370b))) {
                break;
            }
            c cVar = new c();
            a(cVar, strI);
            String str = null;
            boolean z4 = false;
            while (!z4) {
                int iF2 = this.f1369a.f();
                String strG = g(this.f1369a, this.f1370b);
                boolean z5 = strG == null || "}".equals(strG);
                if (!z5) {
                    this.f1369a.U(iF2);
                    j(this.f1369a, cVar, this.f1370b);
                }
                str = strG;
                z4 = z5;
            }
            if ("}".equals(str)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }
}
