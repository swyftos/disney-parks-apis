package k8;

import android.text.TextUtils;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import z5.e0;
import z5.k;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class b {
    private static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private final e0 a = new e0();
    private final StringBuilder b = new StringBuilder();

    private void a(c cVar, String str) {
        if (str.isEmpty()) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                cVar.z((String) p.s(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrV1 = t0.v1(str, "\\.");
        String str2 = strArrV1[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            cVar.y(str2.substring(0, iIndexOf2));
            cVar.x(str2.substring(iIndexOf2 + 1));
        } else {
            cVar.y(str2);
        }
        if (strArrV1.length > 1) {
            cVar.w((String[]) t0.b1(strArrV1, 1, strArrV1.length));
        }
    }

    private static boolean b(e0 e0Var) {
        int iG = e0Var.g();
        int iJ = e0Var.j();
        byte[] bArrF = e0Var.f();
        if (iG + 2 > iJ) {
            return false;
        }
        int i = iG + 1;
        if (bArrF[iG] != 47) {
            return false;
        }
        int i2 = iG + 2;
        if (bArrF[i] != 42) {
            return false;
        }
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iJ) {
                e0Var.g0(iJ - e0Var.g());
                return true;
            }
            if (((char) bArrF[i2]) == '*' && ((char) bArrF[i3]) == '/') {
                i2 += 2;
                iJ = i2;
            } else {
                i2 = i3;
            }
        }
    }

    private static boolean c(e0 e0Var) {
        char cK = k(e0Var, e0Var.g());
        if (cK != '\t' && cK != '\n' && cK != '\f' && cK != '\r' && cK != ' ') {
            return false;
        }
        e0Var.g0(1);
        return true;
    }

    private static void e(String str, c cVar) {
        Matcher matcher = d.matcher(com.google.common.base.c.f(str));
        if (!matcher.matches()) {
            v.h("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) p.s(matcher.group(2));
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
        cVar.s(Float.parseFloat((String) p.s(matcher.group(1))));
    }

    private static String f(e0 e0Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int iG = e0Var.g();
        int iJ = e0Var.j();
        while (iG < iJ && !z) {
            char c2 = (char) e0Var.f()[iG];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                iG++;
                sb.append(c2);
            }
        }
        e0Var.g0(iG - e0Var.g());
        return sb.toString();
    }

    static String g(e0 e0Var, StringBuilder sb) {
        n(e0Var);
        if (e0Var.a() == 0) {
            return null;
        }
        String strF = f(e0Var, sb);
        if (!strF.isEmpty()) {
            return strF;
        }
        return "" + ((char) e0Var.Q());
    }

    private static String h(e0 e0Var, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int iG = e0Var.g();
            String strG = g(e0Var, sb);
            if (strG == null) {
                return null;
            }
            if ("}".equals(strG) || ";".equals(strG)) {
                e0Var.f0(iG);
                z = true;
            } else {
                sb2.append(strG);
            }
        }
        return sb2.toString();
    }

    private static String i(e0 e0Var, StringBuilder sb) {
        n(e0Var);
        if (e0Var.a() < 5 || !"::cue".equals(e0Var.N(5))) {
            return null;
        }
        int iG = e0Var.g();
        String strG = g(e0Var, sb);
        if (strG == null) {
            return null;
        }
        if ("{".equals(strG)) {
            e0Var.f0(iG);
            return "";
        }
        String strL = "(".equals(strG) ? l(e0Var) : null;
        if (")".equals(g(e0Var, sb))) {
            return strL;
        }
        return null;
    }

    private static void j(e0 e0Var, c cVar, StringBuilder sb) {
        n(e0Var);
        String strF = f(e0Var, sb);
        if (!strF.isEmpty() && ":".equals(g(e0Var, sb))) {
            n(e0Var);
            String strH = h(e0Var, sb);
            if (strH == null || strH.isEmpty()) {
                return;
            }
            int iG = e0Var.g();
            String strG = g(e0Var, sb);
            if (!";".equals(strG)) {
                if (!"}".equals(strG)) {
                    return;
                } else {
                    e0Var.f0(iG);
                }
            }
            if ("color".equals(strF)) {
                cVar.q(k.b(strH));
                return;
            }
            if ("background-color".equals(strF)) {
                cVar.n(k.b(strH));
                return;
            }
            boolean z = true;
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
                    z = false;
                }
                cVar.p(z);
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

    private static char k(e0 e0Var, int i) {
        return (char) e0Var.f()[i];
    }

    private static String l(e0 e0Var) {
        int iG = e0Var.g();
        int iJ = e0Var.j();
        boolean z = false;
        while (iG < iJ && !z) {
            int i = iG + 1;
            z = ((char) e0Var.f()[iG]) == ')';
            iG = i;
        }
        return e0Var.N((iG - 1) - e0Var.g()).trim();
    }

    static void m(e0 e0Var) {
        while (!TextUtils.isEmpty(e0Var.B())) {
        }
    }

    static void n(e0 e0Var) {
        while (true) {
            for (boolean z = true; e0Var.a() > 0 && z; z = false) {
                if (!c(e0Var) && !b(e0Var)) {
                }
            }
            return;
        }
    }

    public List<c> d(e0 e0Var) {
        this.b.setLength(0);
        int iG = e0Var.g();
        m(e0Var);
        this.a.d0(e0Var.f(), e0Var.g());
        this.a.f0(iG);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strI = i(this.a, this.b);
            if (strI == null || !"{".equals(g(this.a, this.b))) {
                break;
            }
            c cVar = new c();
            a(cVar, strI);
            String str = null;
            boolean z = false;
            while (!z) {
                int iG2 = this.a.g();
                String strG = g(this.a, this.b);
                boolean z2 = strG == null || "}".equals(strG);
                if (!z2) {
                    this.a.f0(iG2);
                    j(this.a, cVar, this.b);
                }
                str = strG;
                z = z2;
            }
            if ("}".equals(str)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }
}
