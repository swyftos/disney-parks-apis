package oe;

import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.EOFException;
import java.io.IOException;
import okio.BufferedSource;
import okio.g;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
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
        this.i = bufferedSource.F0();
        W(6);
    }

    private int A0() throws IOException {
        String str;
        String str2;
        int i;
        byte bP = this.i.P(0L);
        if (bP == 116 || bP == 84) {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (bP == 102 || bP == 70) {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (bP != 110 && bP != 78) {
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
            char cP = this.i.P(i2);
            if (cP != str.charAt(i2) && cP != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.h.request(length + 1) && p0(this.i.P(length))) {
            return 0;
        }
        this.i.skip(length);
        this.j = i;
        return i;
    }

    private int J0() throws IOException {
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
            byte bP = this.i.P(i2);
            i = 0;
            if (bP != 43) {
                if (bP == 69 || bP == 101) {
                    if (c != 2 && c != 4) {
                        return 0;
                    }
                    c = 5;
                } else if (bP != 45) {
                    if (bP != 46) {
                        if (bP < 48 || bP > 57) {
                            if (!p0(bP)) {
                                break;
                            }
                            return 0;
                        }
                        if (c == 1 || c == 0) {
                            j2 = -(bP - 48);
                            c = 2;
                        } else if (c == 2) {
                            if (j2 == 0) {
                                return 0;
                            }
                            long j3 = (10 * j2) - ((long) (bP - 48));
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

    private char K0() throws IOException {
        int i;
        if (!this.h.request(1L)) {
            throw j0("Unterminated escape sequence");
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
            throw j0("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.h.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte bP = this.i.P(i2);
            char c2 = (char) (c << 4);
            if (bP >= 48 && bP <= 57) {
                i = bP - 48;
            } else if (bP >= 97 && bP <= 102) {
                i = bP - 87;
            } else {
                if (bP < 65 || bP > 70) {
                    throw j0("\\u" + this.i.L(4L));
                }
                i = bP - 55;
            }
            c = (char) (c2 + i);
        }
        this.i.skip(4L);
        return c;
    }

    private void N0(g gVar) throws IOException {
        while (true) {
            long jY = this.h.y(gVar);
            if (jY == -1) {
                throw j0("Unterminated string");
            }
            if (this.i.P(jY) != 92) {
                this.i.skip(jY + 1);
                return;
            } else {
                this.i.skip(jY + 1);
                K0();
            }
        }
    }

    private boolean P0() throws IOException {
        BufferedSource bufferedSource = this.h;
        g gVar = r;
        long jX = bufferedSource.x(gVar);
        boolean z = jX != -1;
        okio.e eVar = this.i;
        eVar.skip(z ? jX + ((long) gVar.size()) : eVar.size());
        return z;
    }

    private void S0() throws IOException {
        long jY = this.h.y(q);
        okio.e eVar = this.i;
        eVar.skip(jY != -1 ? jY + 1 : eVar.size());
    }

    private void V0() throws IOException {
        long jY = this.h.y(p);
        okio.e eVar = this.i;
        if (jY == -1) {
            jY = eVar.size();
        }
        eVar.skip(jY);
    }

    private void k0() throws IOException {
        if (!this.e) {
            throw j0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int n0() throws IOException {
        int[] iArr = this.b;
        int i = this.a;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iR0 = r0(true);
            this.i.readByte();
            if (iR0 != 44) {
                if (iR0 != 59) {
                    if (iR0 != 93) {
                        throw j0("Unterminated array");
                    }
                    this.j = 4;
                    return 4;
                }
                k0();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5) {
                    int iR1 = r0(true);
                    this.i.readByte();
                    if (iR1 != 44) {
                        if (iR1 != 59) {
                            if (iR1 != 125) {
                                throw j0("Unterminated object");
                            }
                            this.j = 2;
                            return 2;
                        }
                        k0();
                    }
                }
                int iR2 = r0(true);
                if (iR2 == 34) {
                    this.i.readByte();
                    this.j = 13;
                    return 13;
                }
                if (iR2 == 39) {
                    this.i.readByte();
                    k0();
                    this.j = 12;
                    return 12;
                }
                if (iR2 != 125) {
                    k0();
                    if (!p0((char) iR2)) {
                        throw j0("Expected name");
                    }
                    this.j = 14;
                    return 14;
                }
                if (i2 == 5) {
                    throw j0("Expected name");
                }
                this.i.readByte();
                this.j = 2;
                return 2;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iR3 = r0(true);
                this.i.readByte();
                if (iR3 != 58) {
                    if (iR3 != 61) {
                        throw j0("Expected ':'");
                    }
                    k0();
                    if (this.h.request(1L) && this.i.P(0L) == 62) {
                        this.i.readByte();
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (r0(false) == -1) {
                    this.j = 18;
                    return 18;
                }
                k0();
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iR4 = r0(true);
        if (iR4 == 34) {
            this.i.readByte();
            this.j = 9;
            return 9;
        }
        if (iR4 == 39) {
            k0();
            this.i.readByte();
            this.j = 8;
            return 8;
        }
        if (iR4 != 44 && iR4 != 59) {
            if (iR4 == 91) {
                this.i.readByte();
                this.j = 3;
                return 3;
            }
            if (iR4 != 93) {
                if (iR4 == 123) {
                    this.i.readByte();
                    this.j = 1;
                    return 1;
                }
                int iA0 = A0();
                if (iA0 != 0) {
                    return iA0;
                }
                int iJ0 = J0();
                if (iJ0 != 0) {
                    return iJ0;
                }
                if (!p0(this.i.P(0L))) {
                    throw j0("Expected value");
                }
                k0();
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
            throw j0("Unexpected value");
        }
        k0();
        this.j = 7;
        return 7;
    }

    private int o0(String str, c.a aVar) {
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

    private boolean p0(int i) throws IOException {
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
        k0();
        return false;
    }

    private int r0(boolean z) throws IOException {
        byte bP;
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
                bP = this.i.P(i);
                if (bP == 10 || bP == 32 || bP == 13 || bP == 9) {
                    i = i2;
                }
            }
            this.i.skip(i);
            if (bP == 47) {
                if (this.h.request(2L)) {
                    k0();
                    byte bP2 = this.i.P(1L);
                    if (bP2 == 42) {
                        this.i.readByte();
                        this.i.readByte();
                        if (!P0()) {
                            throw j0("Unterminated comment");
                        }
                    } else if (bP2 == 47) {
                        this.i.readByte();
                        this.i.readByte();
                        S0();
                    }
                }
                return bP;
            }
            if (bP != 35) {
                return bP;
            }
            k0();
            S0();
        }
    }

    private String v0(g gVar) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jY = this.h.y(gVar);
            if (jY == -1) {
                throw j0("Unterminated string");
            }
            if (this.i.P(jY) != 92) {
                if (sb2 == null) {
                    String strL = this.i.L(jY);
                    this.i.readByte();
                    return strL;
                }
                sb2.append(this.i.L(jY));
                this.i.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.i.L(jY));
            this.i.readByte();
            sb2.append(K0());
        }
    }

    private String z0() throws IOException {
        long jY = this.h.y(p);
        okio.e eVar = this.i;
        return jY != -1 ? eVar.L(jY) : eVar.q0();
    }

    @Override // oe.c
    public boolean D() throws IOException {
        int iN0 = this.j;
        if (iN0 == 0) {
            iN0 = n0();
        }
        if (iN0 == 5) {
            this.j = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iN0 == 6) {
            this.j = 0;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new a("Expected a boolean but was " + V() + " at path " + getPath());
    }

    @Override // oe.c
    public double H() throws IOException {
        int iN0 = this.j;
        if (iN0 == 0) {
            iN0 = n0();
        }
        if (iN0 == 16) {
            this.j = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.k;
        }
        if (iN0 == 17) {
            this.m = this.i.L(this.l);
        } else if (iN0 == 9) {
            this.m = v0(o);
        } else if (iN0 == 8) {
            this.m = v0(n);
        } else if (iN0 == 10) {
            this.m = z0();
        } else if (iN0 != 11) {
            throw new a("Expected a double but was " + V() + " at path " + getPath());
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
    public int K() throws IOException {
        int iN0 = this.j;
        if (iN0 == 0) {
            iN0 = n0();
        }
        if (iN0 == 16) {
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
        if (iN0 == 17) {
            this.m = this.i.L(this.l);
        } else if (iN0 == 9 || iN0 == 8) {
            String strV0 = iN0 == 9 ? v0(o) : v0(n);
            this.m = strV0;
            try {
                int i3 = Integer.parseInt(strV0);
                this.j = 0;
                int[] iArr2 = this.d;
                int i4 = this.a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iN0 != 11) {
            throw new a("Expected an int but was " + V() + " at path " + getPath());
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
    public String O() throws IOException {
        String strV0;
        int iN0 = this.j;
        if (iN0 == 0) {
            iN0 = n0();
        }
        if (iN0 == 14) {
            strV0 = z0();
        } else if (iN0 == 13) {
            strV0 = v0(o);
        } else if (iN0 == 12) {
            strV0 = v0(n);
        } else {
            if (iN0 != 15) {
                throw new a("Expected a name but was " + V() + " at path " + getPath());
            }
            strV0 = this.m;
        }
        this.j = 0;
        this.c[this.a - 1] = strV0;
        return strV0;
    }

    @Override // oe.c
    public String P() throws IOException {
        String strL;
        int iN0 = this.j;
        if (iN0 == 0) {
            iN0 = n0();
        }
        if (iN0 == 10) {
            strL = z0();
        } else if (iN0 == 9) {
            strL = v0(o);
        } else if (iN0 == 8) {
            strL = v0(n);
        } else if (iN0 == 11) {
            strL = this.m;
            this.m = null;
        } else if (iN0 == 16) {
            strL = Long.toString(this.k);
        } else {
            if (iN0 != 17) {
                throw new a("Expected a string but was " + V() + " at path " + getPath());
            }
            strL = this.i.L(this.l);
        }
        this.j = 0;
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return strL;
    }

    @Override // oe.c
    public c.b V() throws IOException {
        int iN0 = this.j;
        if (iN0 == 0) {
            iN0 = n0();
        }
        switch (iN0) {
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
    public int Y(c.a aVar) throws IOException {
        int iN0 = this.j;
        if (iN0 == 0) {
            iN0 = n0();
        }
        if (iN0 < 12 || iN0 > 15) {
            return -1;
        }
        if (iN0 == 15) {
            return o0(this.m, aVar);
        }
        int iG2 = this.h.g2(aVar.b);
        if (iG2 != -1) {
            this.j = 0;
            this.c[this.a - 1] = aVar.a[iG2];
            return iG2;
        }
        String str = this.c[this.a - 1];
        String strO = O();
        int iO0 = o0(strO, aVar);
        if (iO0 == -1) {
            this.j = 15;
            this.m = strO;
            this.c[this.a - 1] = str;
        }
        return iO0;
    }

    @Override // oe.c
    public void b() throws IOException {
        int iN0 = this.j;
        if (iN0 == 0) {
            iN0 = n0();
        }
        if (iN0 == 3) {
            W(1);
            this.d[this.a - 1] = 0;
            this.j = 0;
        } else {
            throw new a("Expected BEGIN_ARRAY but was " + V() + " at path " + getPath());
        }
    }

    @Override // oe.c
    public void b0() throws IOException {
        if (this.f) {
            throw new a("Cannot skip unexpected " + V() + " at " + getPath());
        }
        int iN0 = this.j;
        if (iN0 == 0) {
            iN0 = n0();
        }
        if (iN0 == 14) {
            V0();
        } else if (iN0 == 13) {
            N0(o);
        } else if (iN0 == 12) {
            N0(n);
        } else if (iN0 != 15) {
            throw new a("Expected a name but was " + V() + " at path " + getPath());
        }
        this.j = 0;
        this.c[this.a - 1] = "null";
    }

    @Override // oe.c
    public void c0() throws IOException {
        if (this.f) {
            throw new a("Cannot skip unexpected " + V() + " at " + getPath());
        }
        int i = 0;
        do {
            int iN0 = this.j;
            if (iN0 == 0) {
                iN0 = n0();
            }
            if (iN0 == 3) {
                W(1);
            } else {
                if (iN0 == 1) {
                    W(3);
                } else if (iN0 == 4) {
                    i--;
                    if (i < 0) {
                        throw new a("Expected a value but was " + V() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iN0 == 2) {
                    i--;
                    if (i < 0) {
                        throw new a("Expected a value but was " + V() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iN0 == 14 || iN0 == 10) {
                    V0();
                } else if (iN0 == 9 || iN0 == 13) {
                    N0(o);
                } else if (iN0 == 8 || iN0 == 12) {
                    N0(n);
                } else if (iN0 == 17) {
                    this.i.skip(this.l);
                } else if (iN0 == 18) {
                    throw new a("Expected a value but was " + V() + " at path " + getPath());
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

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.j = 0;
        this.b[0] = 8;
        this.a = 1;
        this.i.b();
        this.h.close();
    }

    @Override // oe.c
    public void n() throws IOException {
        int iN0 = this.j;
        if (iN0 == 0) {
            iN0 = n0();
        }
        if (iN0 == 1) {
            W(3);
            this.j = 0;
            return;
        }
        throw new a("Expected BEGIN_OBJECT but was " + V() + " at path " + getPath());
    }

    @Override // oe.c
    public void q() throws IOException {
        int iN0 = this.j;
        if (iN0 == 0) {
            iN0 = n0();
        }
        if (iN0 != 4) {
            throw new a("Expected END_ARRAY but was " + V() + " at path " + getPath());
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

    @Override // oe.c
    public void u() throws IOException {
        int iN0 = this.j;
        if (iN0 == 0) {
            iN0 = n0();
        }
        if (iN0 != 2) {
            throw new a("Expected END_OBJECT but was " + V() + " at path " + getPath());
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
    public boolean w() throws IOException {
        int iN0 = this.j;
        if (iN0 == 0) {
            iN0 = n0();
        }
        return (iN0 == 2 || iN0 == 4 || iN0 == 18) ? false : true;
    }
}
