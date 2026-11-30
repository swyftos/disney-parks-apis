package ud0;

import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.util.SafeJsonPrimitive;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class s {
    private final id0.a a;
    private final m b = new m();
    private final StringBuilder c = new StringBuilder();

    s(id0.a aVar) {
        this.a = aVar;
    }

    private n b(int i) {
        char c;
        int iF = f(i, 5);
        if (iF == 15) {
            return new n(i + 5, '$');
        }
        if (iF >= 5 && iF < 15) {
            return new n(i + 5, (char) (iF + 43));
        }
        int iF2 = f(i, 6);
        if (iF2 >= 32 && iF2 < 58) {
            return new n(i + 6, (char) (iF2 + 33));
        }
        switch (iF2) {
            case 58:
                c = '*';
                break;
            case 59:
                c = ',';
                break;
            case 60:
                c = '-';
                break;
            case 61:
                c = '.';
                break;
            case 62:
                c = '/';
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: " + iF2);
        }
        return new n(i + 6, c);
    }

    private n d(int i) throws com.google.zxing.h {
        int iF = f(i, 5);
        if (iF == 15) {
            return new n(i + 5, '$');
        }
        char c = '+';
        if (iF >= 5 && iF < 15) {
            return new n(i + 5, (char) (iF + 43));
        }
        int iF2 = f(i, 7);
        if (iF2 >= 64 && iF2 < 90) {
            return new n(i + 7, (char) (iF2 + 1));
        }
        if (iF2 >= 90 && iF2 < 116) {
            return new n(i + 7, (char) (iF2 + 7));
        }
        switch (f(i, 8)) {
            case 232:
                c = '!';
                break;
            case 233:
                c = '\"';
                break;
            case 234:
                c = '%';
                break;
            case 235:
                c = '&';
                break;
            case 236:
                c = '\'';
                break;
            case 237:
                c = '(';
                break;
            case 238:
                c = ')';
                break;
            case 239:
                c = '*';
                break;
            case 240:
                break;
            case 241:
                c = ',';
                break;
            case 242:
                c = '-';
                break;
            case 243:
                c = '.';
                break;
            case 244:
                c = '/';
                break;
            case 245:
                c = ':';
                break;
            case 246:
                c = ';';
                break;
            case 247:
                c = '<';
                break;
            case 248:
                c = '=';
                break;
            case 249:
                c = '>';
                break;
            case AnalyticsEvent.EVENT_TYPE_LIMIT /* 250 */:
                c = '?';
                break;
            case 251:
                c = '_';
                break;
            case 252:
                c = SafeJsonPrimitive.NULL_CHAR;
                break;
            default:
                throw com.google.zxing.h.a();
        }
        return new n(i + 8, c);
    }

    private p e(int i) throws com.google.zxing.h {
        int i2 = i + 7;
        if (i2 > this.a.k()) {
            int iF = f(i, 4);
            return iF == 0 ? new p(this.a.k(), 10, 10) : new p(this.a.k(), iF - 1, 10);
        }
        int iF2 = f(i, 7) - 8;
        return new p(i2, iF2 / 11, iF2 % 11);
    }

    static int g(id0.a aVar, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (aVar.g(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    private boolean h(int i) {
        int i2 = i + 3;
        if (i2 > this.a.k()) {
            return false;
        }
        while (i < i2) {
            if (this.a.g(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    private boolean i(int i) {
        int i2;
        if (i + 1 > this.a.k()) {
            return false;
        }
        for (int i3 = 0; i3 < 5 && (i2 = i3 + i) < this.a.k(); i3++) {
            if (i3 == 2) {
                if (!this.a.g(i + 2)) {
                    return false;
                }
            } else if (this.a.g(i2)) {
                return false;
            }
        }
        return true;
    }

    private boolean j(int i) {
        int i2;
        if (i + 1 > this.a.k()) {
            return false;
        }
        for (int i3 = 0; i3 < 4 && (i2 = i3 + i) < this.a.k(); i3++) {
            if (this.a.g(i2)) {
                return false;
            }
        }
        return true;
    }

    private boolean k(int i) {
        int iF;
        if (i + 5 > this.a.k()) {
            return false;
        }
        int iF2 = f(i, 5);
        if (iF2 < 5 || iF2 >= 16) {
            return i + 6 <= this.a.k() && (iF = f(i, 6)) >= 16 && iF < 63;
        }
        return true;
    }

    private boolean l(int i) {
        int iF;
        if (i + 5 > this.a.k()) {
            return false;
        }
        int iF2 = f(i, 5);
        if (iF2 >= 5 && iF2 < 16) {
            return true;
        }
        if (i + 7 > this.a.k()) {
            return false;
        }
        int iF3 = f(i, 7);
        if (iF3 < 64 || iF3 >= 116) {
            return i + 8 <= this.a.k() && (iF = f(i, 8)) >= 232 && iF < 253;
        }
        return true;
    }

    private boolean m(int i) {
        if (i + 7 > this.a.k()) {
            return i + 4 <= this.a.k();
        }
        int i2 = i;
        while (true) {
            int i3 = i + 3;
            if (i2 >= i3) {
                return this.a.g(i3);
            }
            if (this.a.g(i2)) {
                return true;
            }
            i2++;
        }
    }

    private l n() {
        while (k(this.b.a())) {
            n nVarB = b(this.b.a());
            this.b.h(nVarB.a());
            if (nVarB.c()) {
                return new l(new o(this.b.a(), this.c.toString()), true);
            }
            this.c.append(nVarB.b());
        }
        if (h(this.b.a())) {
            this.b.b(3);
            this.b.g();
        } else if (i(this.b.a())) {
            if (this.b.a() + 5 < this.a.k()) {
                this.b.b(5);
            } else {
                this.b.h(this.a.k());
            }
            this.b.f();
        }
        return new l();
    }

    private o o() throws com.google.zxing.h {
        l lVarQ;
        boolean zB;
        do {
            int iA = this.b.a();
            if (this.b.c()) {
                lVarQ = n();
                zB = lVarQ.b();
            } else if (this.b.d()) {
                lVarQ = p();
                zB = lVarQ.b();
            } else {
                lVarQ = q();
                zB = lVarQ.b();
            }
            if (iA == this.b.a() && !zB) {
                break;
            }
        } while (!zB);
        return lVarQ.a();
    }

    private l p() throws com.google.zxing.h {
        while (l(this.b.a())) {
            n nVarD = d(this.b.a());
            this.b.h(nVarD.a());
            if (nVarD.c()) {
                return new l(new o(this.b.a(), this.c.toString()), true);
            }
            this.c.append(nVarD.b());
        }
        if (h(this.b.a())) {
            this.b.b(3);
            this.b.g();
        } else if (i(this.b.a())) {
            if (this.b.a() + 5 < this.a.k()) {
                this.b.b(5);
            } else {
                this.b.h(this.a.k());
            }
            this.b.e();
        }
        return new l();
    }

    private l q() throws com.google.zxing.h {
        while (m(this.b.a())) {
            p pVarE = e(this.b.a());
            this.b.h(pVarE.a());
            if (pVarE.d()) {
                return new l(pVarE.e() ? new o(this.b.a(), this.c.toString()) : new o(this.b.a(), this.c.toString(), pVarE.c()), true);
            }
            this.c.append(pVarE.b());
            if (pVarE.e()) {
                return new l(new o(this.b.a(), this.c.toString()), true);
            }
            this.c.append(pVarE.c());
        }
        if (j(this.b.a())) {
            this.b.e();
            this.b.b(4);
        }
        return new l();
    }

    String a(StringBuilder sb, int i) throws com.google.zxing.m, com.google.zxing.h {
        String str = null;
        while (true) {
            o oVarC = c(i, str);
            String strA = r.a(oVarC.b());
            if (strA != null) {
                sb.append(strA);
            }
            String strValueOf = oVarC.d() ? String.valueOf(oVarC.c()) : null;
            if (i == oVarC.a()) {
                return sb.toString();
            }
            i = oVarC.a();
            str = strValueOf;
        }
    }

    o c(int i, String str) throws com.google.zxing.h {
        this.c.setLength(0);
        if (str != null) {
            this.c.append(str);
        }
        this.b.h(i);
        o oVarO = o();
        return (oVarO == null || !oVarO.d()) ? new o(this.b.a(), this.c.toString()) : new o(this.b.a(), this.c.toString(), oVarO.c());
    }

    int f(int i, int i2) {
        return g(this.a, i, i2);
    }
}
