package oe;

import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.EOFException;
import java.io.IOException;
import okio.BufferedSource;
import okio.g;

/* JADX INFO: loaded from: classes24.dex */
final class e extends c {
    private static final g n = g.f("'\\");
    private static final g o = g.f("\"\\");
    private static final g p = g.f("{}[]:, \n\t\r\f/\\;#=");
    private static final g q = g.f("\n\r");
    private static final g r = g.f("*/");
    private final BufferedSource h;
    private final okio.e i;
    private int j = 0;
    private long k;
    private int l;
    private String m;

    e(BufferedSource bufferedSource) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.h = bufferedSource;
        this.i = bufferedSource.E0();
        b0(6);
    }

    private String H0(g gVar) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jY = this.h.y(gVar);
            if (jY == -1) {
                throw n0("Unterminated string");
            }
            if (this.i.U(jY) != 92) {
                if (sb2 == null) {
                    String strN = this.i.N(jY);
                    this.i.readByte();
                    return strN;
                }
                sb2.append(this.i.N(jY));
                this.i.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.i.N(jY));
            this.i.readByte();
            sb2.append(S0());
        }
    }

    private String I0() throws IOException {
        long jY = this.h.y(p);
        okio.e eVar = this.i;
        return jY != -1 ? eVar.N(jY) : eVar.p0();
    }

    private int L0() throws IOException {
        String str;
        String str2;
        int i;
        byte bU = this.i.U(0L);
        if (bU == 116 || bU == 84) {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (bU == 102 || bU == 70) {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (bU != 110 && bU != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (!this.h.request(i3)) {
                return 0;
            }
            char cU = this.i.U(i2);
            if (cU != str.charAt(i2) && cU != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.h.request(length + 1) && y0(this.i.U(length))) {
            return 0;
        }
        this.i.skip(length);
        this.j = i;
        return i;
    }

    private int N0() throws IOException {
        long j;
        int i;
        boolean z = true;
        int i2 = 0;
        char c = 0;
        long j2 = 0;
        boolean z2 = false;
        while (true) {
            int i3 = i2 + 1;
            if (!this.h.request(i3)) {
                j = 0;
                i = 0;
                break;
            }
            j = 0;
            byte bU = this.i.U(i2);
            i = 0;
            if (bU != 43) {
                if (bU == 69 || bU == 101) {
                    if (c != 2 && c != 4) {
                        return 0;
                    }
                    c = 5;
                } else if (bU != 45) {
                    if (bU != 46) {
                        if (bU < 48 || bU > 57) {
                            if (!y0(bU)) {
                                break;
                            }
                            return 0;
                        }
                        if (c == 1 || c == 0) {
                            j2 = -(bU - 48);
                            c = 2;
                        } else if (c == 2) {
                            if (j2 == 0) {
                                return 0;
                            }
                            long j3 = (10 * j2) - ((long) (bU - 48));
                            z &= j2 > -922337203685477580L || (j2 == -922337203685477580L && j3 < j2);
                            j2 = j3;
                        } else if (c == 3) {
                            c = 4;
                        } else if (c == 5 || c == 6) {
                            c = 7;
                        }
                    } else {
                        if (c != 2) {
                            return 0;
                        }
                        c = 3;
                    }
                } else if (c == 0) {
                    c = 1;
                    z2 = true;
                } else if (c != 5) {
                    return 0;
                }
                i2 = i3;
            } else if (c != 5) {
                return 0;
            }
            c = 6;
            i2 = i3;
        }
        if (c == 2 && z && ((j2 != Long.MIN_VALUE || z2) && (j2 != j || !z2))) {
            if (!z2) {
                j2 = -j2;
            }
            this.k = j2;
            this.i.skip(i2);
            this.j = 16;
            return 16;
        }
        if (c != 2 && c != 4 && c != 7) {
            return i;
        }
        this.l = i2;
        this.j = 17;
        return 17;
    }

    private char S0() throws IOException {
        int i;
        if (!this.h.request(1L)) {
            throw n0("Unterminated escape sequence");
        }
        byte b = this.i.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            if (this.e) {
                return (char) b;
            }
            throw n0("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.h.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte bU = this.i.U(i2);
            char c2 = (char) (c << 4);
            if (bU >= 48 && bU <= 57) {
                i = bU - 48;
            } else if (bU >= 97 && bU <= 102) {
                i = bU - 87;
            } else {
                if (bU < 65 || bU > 70) {
                    throw n0("\\u" + this.i.N(4L));
                }
                i = bU - 55;
            }
            c = (char) (c2 + i);
        }
        this.i.skip(4L);
        return c;
    }

    private void g1(g gVar) throws IOException {
        while (true) {
            long jY = this.h.y(gVar);
            if (jY == -1) {
                throw n0("Unterminated string");
            }
            if (this.i.U(jY) != 92) {
                this.i.skip(jY + 1);
                return;
            } else {
                this.i.skip(jY + 1);
                S0();
            }
        }
    }

    private boolean h1() throws IOException {
        BufferedSource bufferedSource = this.h;
        g gVar = r;
        long jX = bufferedSource.x(gVar);
        boolean z = jX != -1;
        okio.e eVar = this.i;
        eVar.skip(z ? jX + ((long) gVar.size()) : eVar.size());
        return z;
    }

    private void j1() throws IOException {
        long jY = this.h.y(q);
        okio.e eVar = this.i;
        eVar.skip(jY != -1 ? jY + 1 : eVar.size());
    }

    private void k1() throws IOException {
        long jY = this.h.y(p);
        okio.e eVar = this.i;
        if (jY == -1) {
            jY = eVar.size();
        }
        eVar.skip(jY);
    }

    private void o0() throws IOException {
        if (!this.e) {
            throw n0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int q0() throws IOException {
        int[] iArr = this.b;
        int i = this.a;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iZ0 = z0(true);
            this.i.readByte();
            if (iZ0 != 44) {
                if (iZ0 != 59) {
                    if (iZ0 != 93) {
                        throw n0("Unterminated array");
                    }
                    this.j = 4;
                    return 4;
                }
                o0();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5) {
                    int iZ1 = z0(true);
                    this.i.readByte();
                    if (iZ1 != 44) {
                        if (iZ1 != 59) {
                            if (iZ1 != 125) {
                                throw n0("Unterminated object");
                            }
                            this.j = 2;
                            return 2;
                        }
                        o0();
                    }
                }
                int iZ2 = z0(true);
                if (iZ2 == 34) {
                    this.i.readByte();
                    this.j = 13;
                    return 13;
                }
                if (iZ2 == 39) {
                    this.i.readByte();
                    o0();
                    this.j = 12;
                    return 12;
                }
                if (iZ2 != 125) {
                    o0();
                    if (!y0((char) iZ2)) {
                        throw n0("Expected name");
                    }
                    this.j = 14;
                    return 14;
                }
                if (i2 == 5) {
                    throw n0("Expected name");
                }
                this.i.readByte();
                this.j = 2;
                return 2;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iZ3 = z0(true);
                this.i.readByte();
                if (iZ3 != 58) {
                    if (iZ3 != 61) {
                        throw n0("Expected ':'");
                    }
                    o0();
                    if (this.h.request(1L) && this.i.U(0L) == 62) {
                        this.i.readByte();
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (z0(false) == -1) {
                    this.j = 18;
                    return 18;
                }
                o0();
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iZ4 = z0(true);
        if (iZ4 == 34) {
            this.i.readByte();
            this.j = 9;
            return 9;
        }
        if (iZ4 == 39) {
            o0();
            this.i.readByte();
            this.j = 8;
            return 8;
        }
        if (iZ4 != 44 && iZ4 != 59) {
            if (iZ4 == 91) {
                this.i.readByte();
                this.j = 3;
                return 3;
            }
            if (iZ4 != 93) {
                if (iZ4 == 123) {
                    this.i.readByte();
                    this.j = 1;
                    return 1;
                }
                int iL0 = L0();
                if (iL0 != 0) {
                    return iL0;
                }
                int iN0 = N0();
                if (iN0 != 0) {
                    return iN0;
                }
                if (!y0(this.i.U(0L))) {
                    throw n0("Expected value");
                }
                o0();
                this.j = 10;
                return 10;
            }
            if (i2 == 1) {
                this.i.readByte();
                this.j = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            throw n0("Unexpected value");
        }
        o0();
        this.j = 7;
        return 7;
    }

    private int u0(String str, c.a aVar) {
        int length = aVar.a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(aVar.a[i])) {
                this.j = 0;
                this.c[this.a - 1] = str;
                return i;
            }
        }
        return -1;
    }

    private boolean y0(int i) throws IOException {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        o0();
        return false;
    }

    private int z0(boolean z) throws IOException {
        byte bU;
        while (true) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (!this.h.request(i2)) {
                    if (z) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bU = this.i.U(i);
                if (bU == 10 || bU == 32 || bU == 13 || bU == 9) {
                    i = i2;
                }
            }
            this.i.skip(i);
            if (bU == 47) {
                if (this.h.request(2L)) {
                    o0();
                    byte bU2 = this.i.U(1L);
                    if (bU2 == 42) {
                        this.i.readByte();
                        this.i.readByte();
                        if (!h1()) {
                            throw n0("Unterminated comment");
                        }
                    } else if (bU2 == 47) {
                        this.i.readByte();
                        this.i.readByte();
                        j1();
                    }
                }
                return bU;
            }
            if (bU != 35) {
                return bU;
            }
            o0();
            j1();
        }
    }

    @Override // oe.c
    public void E() throws IOException {
        int iQ0 = this.j;
        if (iQ0 == 0) {
            iQ0 = q0();
        }
        if (iQ0 != 2) {
            throw new a("Expected END_OBJECT but was " + X() + " at path " + getPath());
        }
        int i = this.a;
        int i2 = i - 1;
        this.a = i2;
        this.c[i2] = null;
        int[] iArr = this.d;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.j = 0;
    }

    @Override // oe.c
    public boolean F() throws IOException {
        int iQ0 = this.j;
        if (iQ0 == 0) {
            iQ0 = q0();
        }
        return (iQ0 == 2 || iQ0 == 4 || iQ0 == 18) ? false : true;
    }

    @Override // oe.c
    public boolean H() throws IOException {
        int iQ0 = this.j;
        if (iQ0 == 0) {
            iQ0 = q0();
        }
        if (iQ0 == 5) {
            this.j = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iQ0 == 6) {
            this.j = 0;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new a("Expected a boolean but was " + X() + " at path " + getPath());
    }

    @Override // oe.c
    public double K() throws IOException {
        int iQ0 = this.j;
        if (iQ0 == 0) {
            iQ0 = q0();
        }
        if (iQ0 == 16) {
            this.j = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.k;
        }
        if (iQ0 == 17) {
            this.m = this.i.N(this.l);
        } else if (iQ0 == 9) {
            this.m = H0(o);
        } else if (iQ0 == 8) {
            this.m = H0(n);
        } else if (iQ0 == 10) {
            this.m = I0();
        } else if (iQ0 != 11) {
            throw new a("Expected a double but was " + X() + " at path " + getPath());
        }
        this.j = 11;
        try {
            double d = Double.parseDouble(this.m);
            if (this.e || !(Double.isNaN(d) || Double.isInfinite(d))) {
                this.m = null;
                this.j = 0;
                int[] iArr2 = this.d;
                int i2 = this.a - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return d;
            }
            throw new b("JSON forbids NaN and infinities: " + d + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new a("Expected a double but was " + this.m + " at path " + getPath());
        }
    }

    @Override // oe.c
    public int M() throws IOException {
        int iQ0 = this.j;
        if (iQ0 == 0) {
            iQ0 = q0();
        }
        if (iQ0 == 16) {
            long j = this.k;
            int i = (int) j;
            if (j == i) {
                this.j = 0;
                int[] iArr = this.d;
                int i2 = this.a - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new a("Expected an int but was " + this.k + " at path " + getPath());
        }
        if (iQ0 == 17) {
            this.m = this.i.N(this.l);
        } else if (iQ0 == 9 || iQ0 == 8) {
            String strH0 = iQ0 == 9 ? H0(o) : H0(n);
            this.m = strH0;
            try {
                int i3 = Integer.parseInt(strH0);
                this.j = 0;
                int[] iArr2 = this.d;
                int i4 = this.a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iQ0 != 11) {
            throw new a("Expected an int but was " + X() + " at path " + getPath());
        }
        this.j = 11;
        try {
            double d = Double.parseDouble(this.m);
            int i5 = (int) d;
            if (i5 == d) {
                this.m = null;
                this.j = 0;
                int[] iArr3 = this.d;
                int i6 = this.a - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new a("Expected an int but was " + this.m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new a("Expected an int but was " + this.m + " at path " + getPath());
        }
    }

    @Override // oe.c
    public String Q() throws IOException {
        String strH0;
        int iQ0 = this.j;
        if (iQ0 == 0) {
            iQ0 = q0();
        }
        if (iQ0 == 14) {
            strH0 = I0();
        } else if (iQ0 == 13) {
            strH0 = H0(o);
        } else if (iQ0 == 12) {
            strH0 = H0(n);
        } else {
            if (iQ0 != 15) {
                throw new a("Expected a name but was " + X() + " at path " + getPath());
            }
            strH0 = this.m;
        }
        this.j = 0;
        this.c[this.a - 1] = strH0;
        return strH0;
    }

    @Override // oe.c
    public String U() throws IOException {
        String strN;
        int iQ0 = this.j;
        if (iQ0 == 0) {
            iQ0 = q0();
        }
        if (iQ0 == 10) {
            strN = I0();
        } else if (iQ0 == 9) {
            strN = H0(o);
        } else if (iQ0 == 8) {
            strN = H0(n);
        } else if (iQ0 == 11) {
            strN = this.m;
            this.m = null;
        } else if (iQ0 == 16) {
            strN = Long.toString(this.k);
        } else {
            if (iQ0 != 17) {
                throw new a("Expected a string but was " + X() + " at path " + getPath());
            }
            strN = this.i.N(this.l);
        }
        this.j = 0;
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return strN;
    }

    @Override // oe.c
    public c.b X() throws IOException {
        int iQ0 = this.j;
        if (iQ0 == 0) {
            iQ0 = q0();
        }
        switch (iQ0) {
            case 1:
                return c.b.BEGIN_OBJECT;
            case 2:
                return c.b.END_OBJECT;
            case 3:
                return c.b.BEGIN_ARRAY;
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                return c.b.END_ARRAY;
            case 5:
            case 6:
                return c.b.BOOLEAN;
            case 7:
                return c.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return c.b.STRING;
            case 12:
            case 13:
            case 14:
            case Constants.API_VERSION /* 15 */:
                return c.b.NAME;
            case 16:
            case 17:
                return c.b.NUMBER;
            case 18:
                return c.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // oe.c
    public void b() throws IOException {
        int iQ0 = this.j;
        if (iQ0 == 0) {
            iQ0 = q0();
        }
        if (iQ0 == 3) {
            b0(1);
            this.d[this.a - 1] = 0;
            this.j = 0;
        } else {
            throw new a("Expected BEGIN_ARRAY but was " + X() + " at path " + getPath());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.j = 0;
        this.b[0] = 8;
        this.a = 1;
        this.i.b();
        this.h.close();
    }

    @Override // oe.c
    public int d0(c.a aVar) throws IOException {
        int iQ0 = this.j;
        if (iQ0 == 0) {
            iQ0 = q0();
        }
        if (iQ0 < 12 || iQ0 > 15) {
            return -1;
        }
        if (iQ0 == 15) {
            return u0(this.m, aVar);
        }
        int iA2 = this.h.a2(aVar.b);
        if (iA2 != -1) {
            this.j = 0;
            this.c[this.a - 1] = aVar.a[iA2];
            return iA2;
        }
        String str = this.c[this.a - 1];
        String strQ = Q();
        int iU0 = u0(strQ, aVar);
        if (iU0 == -1) {
            this.j = 15;
            this.m = strQ;
            this.c[this.a - 1] = str;
        }
        return iU0;
    }

    @Override // oe.c
    public void i0() throws IOException {
        if (this.f) {
            throw new a("Cannot skip unexpected " + X() + " at " + getPath());
        }
        int iQ0 = this.j;
        if (iQ0 == 0) {
            iQ0 = q0();
        }
        if (iQ0 == 14) {
            k1();
        } else if (iQ0 == 13) {
            g1(o);
        } else if (iQ0 == 12) {
            g1(n);
        } else if (iQ0 != 15) {
            throw new a("Expected a name but was " + X() + " at path " + getPath());
        }
        this.j = 0;
        this.c[this.a - 1] = "null";
    }

    @Override // oe.c
    public void j0() throws IOException {
        if (this.f) {
            throw new a("Cannot skip unexpected " + X() + " at " + getPath());
        }
        int i = 0;
        do {
            int iQ0 = this.j;
            if (iQ0 == 0) {
                iQ0 = q0();
            }
            if (iQ0 == 3) {
                b0(1);
            } else {
                if (iQ0 == 1) {
                    b0(3);
                } else if (iQ0 == 4) {
                    i--;
                    if (i < 0) {
                        throw new a("Expected a value but was " + X() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iQ0 == 2) {
                    i--;
                    if (i < 0) {
                        throw new a("Expected a value but was " + X() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iQ0 == 14 || iQ0 == 10) {
                    k1();
                } else if (iQ0 == 9 || iQ0 == 13) {
                    g1(o);
                } else if (iQ0 == 8 || iQ0 == 12) {
                    g1(n);
                } else if (iQ0 == 17) {
                    this.i.skip(this.l);
                } else if (iQ0 == 18) {
                    throw new a("Expected a value but was " + X() + " at path " + getPath());
                }
                this.j = 0;
            }
            i++;
            this.j = 0;
        } while (i != 0);
        int[] iArr = this.d;
        int i2 = this.a;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.c[i2 - 1] = "null";
    }

    @Override // oe.c
    public void n() throws IOException {
        int iQ0 = this.j;
        if (iQ0 == 0) {
            iQ0 = q0();
        }
        if (iQ0 == 1) {
            b0(3);
            this.j = 0;
            return;
        }
        throw new a("Expected BEGIN_OBJECT but was " + X() + " at path " + getPath());
    }

    @Override // oe.c
    public void q() throws IOException {
        int iQ0 = this.j;
        if (iQ0 == 0) {
            iQ0 = q0();
        }
        if (iQ0 != 4) {
            throw new a("Expected END_ARRAY but was " + X() + " at path " + getPath());
        }
        int i = this.a;
        this.a = i - 1;
        int[] iArr = this.d;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.j = 0;
    }

    public String toString() {
        return "JsonReader(" + this.h + ")";
    }
}
