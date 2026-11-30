package org.jsoup.parser;

import java.util.Arrays;
import kotlin.text.Typography;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class k {
    private static final char[] r;
    static final int[] s;
    private final a a;
    private final e b;
    private i d;
    i.AbstractC0089i i;
    private String o;
    private l c = l.Data;
    private boolean e = false;
    private String f = null;
    private StringBuilder g = new StringBuilder(1024);
    StringBuilder h = new StringBuilder(1024);
    i.h j = new i.h();
    i.g k = new i.g();
    i.c l = new i.c();
    i.e m = new i.e();
    i.d n = new i.d();
    private final int[] p = new int[1];
    private final int[] q = new int[2];

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', Typography.less, Typography.amp};
        r = cArr;
        s = new int[]{8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
        Arrays.sort(cArr);
    }

    k(a aVar, e eVar) {
        this.a = aVar;
        this.b = eVar;
    }

    private void c(String str) {
        if (this.b.a()) {
            this.b.add(new d(this.a.H(), "Invalid character reference: %s", str));
        }
    }

    void a(l lVar) {
        this.a.a();
        this.c = lVar;
    }

    String b() {
        return this.o;
    }

    int[] d(Character ch, boolean z) {
        int iIntValue;
        if (this.a.t()) {
            return null;
        }
        if ((ch != null && ch.charValue() == this.a.s()) || this.a.B(r)) {
            return null;
        }
        int[] iArr = this.p;
        this.a.v();
        if (this.a.w("#")) {
            boolean zX = this.a.x("X");
            a aVar = this.a;
            String strH = zX ? aVar.h() : aVar.g();
            if (strH.length() == 0) {
                c("numeric reference with no numerals");
                this.a.J();
                return null;
            }
            this.a.L();
            if (!this.a.w(";")) {
                c("missing semicolon");
            }
            try {
                iIntValue = Integer.valueOf(strH, zX ? 16 : 10).intValue();
            } catch (NumberFormatException unused) {
                iIntValue = -1;
            }
            if (iIntValue == -1 || ((iIntValue >= 55296 && iIntValue <= 57343) || iIntValue > 1114111)) {
                c("character outside of valid range");
                iArr[0] = 65533;
                return iArr;
            }
            if (iIntValue >= 128) {
                int[] iArr2 = s;
                if (iIntValue < iArr2.length + 128) {
                    c("character is not a valid unicode code point");
                    iIntValue = iArr2[iIntValue - 128];
                }
            }
            iArr[0] = iIntValue;
            return iArr;
        }
        String strJ = this.a.j();
        boolean zY = this.a.y(';');
        if (!org.jsoup.nodes.i.f(strJ) && (!org.jsoup.nodes.i.g(strJ) || !zY)) {
            this.a.J();
            if (zY) {
                c("invalid named reference");
            }
            return null;
        }
        if (z && (this.a.E() || this.a.C() || this.a.A('=', '-', '_'))) {
            this.a.J();
            return null;
        }
        this.a.L();
        if (!this.a.w(";")) {
            c("missing semicolon");
        }
        int iD = org.jsoup.nodes.i.d(strJ, this.q);
        if (iD == 1) {
            iArr[0] = this.q[0];
            return iArr;
        }
        if (iD == 2) {
            return this.q;
        }
        zp0.b.a("Unexpected characters returned for " + strJ);
        return this.q;
    }

    void e() {
        this.n.m();
        this.n.d = true;
    }

    void f() {
        this.n.m();
    }

    void g() {
        this.m.m();
    }

    i.AbstractC0089i h(boolean z) {
        i.AbstractC0089i abstractC0089iM = z ? this.j.m() : this.k.m();
        this.i = abstractC0089iM;
        return abstractC0089iM;
    }

    void i() {
        i.n(this.h);
    }

    void j(char c) {
        k(String.valueOf(c));
    }

    void k(String str) {
        if (this.f == null) {
            this.f = str;
            return;
        }
        if (this.g.length() == 0) {
            this.g.append(this.f);
        }
        this.g.append(str);
    }

    void l(i iVar) {
        zp0.b.b(this.e);
        this.d = iVar;
        this.e = true;
        i.j jVar = iVar.a;
        if (jVar == i.j.StartTag) {
            this.o = ((i.h) iVar).b;
        } else {
            if (jVar != i.j.EndTag || ((i.g) iVar).j == null) {
                return;
            }
            r("Attributes incorrectly present on end tag");
        }
    }

    void m(int[] iArr) {
        k(new String(iArr, 0, iArr.length));
    }

    void n() {
        l(this.n);
    }

    void o() {
        l(this.m);
    }

    void p() {
        this.i.x();
        l(this.i);
    }

    void q(l lVar) {
        if (this.b.a()) {
            this.b.add(new d(this.a.H(), "Unexpectedly reached end of file (EOF) in input state [%s]", lVar));
        }
    }

    void r(String str) {
        if (this.b.a()) {
            this.b.add(new d(this.a.H(), str));
        }
    }

    void s(l lVar) {
        if (this.b.a()) {
            this.b.add(new d(this.a.H(), "Unexpected character '%s' in input state [%s]", Character.valueOf(this.a.s()), lVar));
        }
    }

    boolean t() {
        return this.o != null && this.i.A().equalsIgnoreCase(this.o);
    }

    i u() {
        while (!this.e) {
            this.c.read(this, this.a);
        }
        StringBuilder sb = this.g;
        if (sb.length() != 0) {
            String string = sb.toString();
            sb.delete(0, sb.length());
            this.f = null;
            return this.l.p(string);
        }
        String str = this.f;
        if (str == null) {
            this.e = false;
            return this.d;
        }
        i.c cVarP = this.l.p(str);
        this.f = null;
        return cVarP;
    }

    void v(l lVar) {
        this.c = lVar;
    }
}
