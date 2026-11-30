package p8;

import android.text.TextUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.base.s;
import h6.c0;
import h6.q0;
import h6.t;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
final class b {
    private static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private final c0 a = new c0();
    private final StringBuilder b = new StringBuilder();

    private void a(c cVar, String str) {
        if (str.isEmpty()) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                cVar.z((String) s.s(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrS1 = q0.s1(str, "\\.");
        String str2 = strArrS1[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            cVar.y(str2.substring(0, iIndexOf2));
            cVar.x(str2.substring(iIndexOf2 + 1));
        } else {
            cVar.y(str2);
        }
        if (strArrS1.length > 1) {
            cVar.w((String[]) q0.b1(strArrS1, 1, strArrS1.length));
        }
    }

    private static boolean b(c0 c0Var) {
        int iG = c0Var.g();
        int iJ = c0Var.j();
        byte[] bArrF = c0Var.f();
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
                c0Var.g0(iJ - c0Var.g());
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

    private static boolean c(c0 c0Var) {
        char cK = k(c0Var, c0Var.g());
        if (cK != '\t' && cK != '\n' && cK != '\f' && cK != '\r' && cK != ' ') {
            return false;
        }
        c0Var.g0(1);
        return true;
    }

    private static void e(String str, c cVar) {
        Matcher matcher = d.matcher(com.google.common.base.c.f(str));
        if (!matcher.matches()) {
            t.h("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) s.s(matcher.group(2));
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
        cVar.s(Float.parseFloat((String) s.s(matcher.group(1))));
    }

    private static String f(c0 c0Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int iG = c0Var.g();
        int iJ = c0Var.j();
        while (iG < iJ && !z) {
            char c2 = (char) c0Var.f()[iG];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                iG++;
                sb.append(c2);
            }
        }
        c0Var.g0(iG - c0Var.g());
        return sb.toString();
    }

    static String g(c0 c0Var, StringBuilder sb) {
        n(c0Var);
        if (c0Var.a() == 0) {
            return null;
        }
        String strF = f(c0Var, sb);
        if (!strF.isEmpty()) {
            return strF;
        }
        return ResidentOffersDataFactory.EMPTY_STRING + ((char) c0Var.Q());
    }

    private static String h(c0 c0Var, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int iG = c0Var.g();
            String strG = g(c0Var, sb);
            if (strG == null) {
                return null;
            }
            if ("}".equals(strG) || ";".equals(strG)) {
                c0Var.f0(iG);
                z = true;
            } else {
                sb2.append(strG);
            }
        }
        return sb2.toString();
    }

    private static String i(c0 c0Var, StringBuilder sb) {
        n(c0Var);
        if (c0Var.a() < 5 || !"::cue".equals(c0Var.N(5))) {
            return null;
        }
        int iG = c0Var.g();
        String strG = g(c0Var, sb);
        if (strG == null) {
            return null;
        }
        if ("{".equals(strG)) {
            c0Var.f0(iG);
            return ResidentOffersDataFactory.EMPTY_STRING;
        }
        String strL = "(".equals(strG) ? l(c0Var) : null;
        if (")".equals(g(c0Var, sb))) {
            return strL;
        }
        return null;
    }

    private static void j(c0 c0Var, c cVar, StringBuilder sb) {
        n(c0Var);
        String strF = f(c0Var, sb);
        if (!strF.isEmpty() && ":".equals(g(c0Var, sb))) {
            n(c0Var);
            String strH = h(c0Var, sb);
            if (strH == null || strH.isEmpty()) {
                return;
            }
            int iG = c0Var.g();
            String strG = g(c0Var, sb);
            if (!";".equals(strG)) {
                if (!"}".equals(strG)) {
                    return;
                } else {
                    c0Var.f0(iG);
                }
            }
            if ("color".equals(strF)) {
                cVar.q(h6.i.b(strH));
                return;
            }
            if ("background-color".equals(strF)) {
                cVar.n(h6.i.b(strH));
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

    private static char k(c0 c0Var, int i) {
        return (char) c0Var.f()[i];
    }

    private static String l(c0 c0Var) {
        int iG = c0Var.g();
        int iJ = c0Var.j();
        boolean z = false;
        while (iG < iJ && !z) {
            int i = iG + 1;
            z = ((char) c0Var.f()[iG]) == ')';
            iG = i;
        }
        return c0Var.N((iG - 1) - c0Var.g()).trim();
    }

    static void m(c0 c0Var) {
        while (!TextUtils.isEmpty(c0Var.B())) {
        }
    }

    static void n(c0 c0Var) {
        while (true) {
            for (boolean z = true; c0Var.a() > 0 && z; z = false) {
                if (!c(c0Var) && !b(c0Var)) {
                }
            }
            return;
        }
    }

    public List<c> d(c0 c0Var) {
        this.b.setLength(0);
        int iG = c0Var.g();
        m(c0Var);
        this.a.d0(c0Var.f(), c0Var.g());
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
