package com.squareup.moshi;

import java.io.EOFException;
import java.io.IOException;
import java.math.BigDecimal;
import okio.BufferedSource;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
final class o extends m {
    private static final okio.g m = okio.g.f("'\\");
    private static final okio.g n = okio.g.f("\"\\");
    private static final okio.g o = okio.g.f("{}[]:, \n\t\r\f/\\;#=");
    private static final okio.g p = okio.g.f("\n\r");
    private static final okio.g q = okio.g.f("*/");
    private final BufferedSource g;
    private final okio.e h;
    private int i;
    private long j;
    private int k;
    private String l;

    o(BufferedSource bufferedSource) {
        this.i = 0;
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.g = bufferedSource;
        this.h = bufferedSource.getBuffer();
        j0(6);
    }

    private void J0() throws IOException {
        if (!this.e) {
            throw z0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int K0() throws IOException {
        int[] iArr = this.b;
        int i = this.a;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iC1 = c1(true);
            this.h.readByte();
            if (iC1 != 44) {
                if (iC1 != 59) {
                    if (iC1 != 93) {
                        throw z0("Unterminated array");
                    }
                    this.i = 4;
                    return 4;
                }
                J0();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5) {
                    int iC2 = c1(true);
                    this.h.readByte();
                    if (iC2 != 44) {
                        if (iC2 != 59) {
                            if (iC2 != 125) {
                                throw z0("Unterminated object");
                            }
                            this.i = 2;
                            return 2;
                        }
                        J0();
                    }
                }
                int iC3 = c1(true);
                if (iC3 == 34) {
                    this.h.readByte();
                    this.i = 13;
                    return 13;
                }
                if (iC3 == 39) {
                    this.h.readByte();
                    J0();
                    this.i = 12;
                    return 12;
                }
                if (iC3 != 125) {
                    J0();
                    if (!S0((char) iC3)) {
                        throw z0("Expected name");
                    }
                    this.i = 14;
                    return 14;
                }
                if (i2 == 5) {
                    throw z0("Expected name");
                }
                this.h.readByte();
                this.i = 2;
                return 2;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iC4 = c1(true);
                this.h.readByte();
                if (iC4 != 58) {
                    if (iC4 != 61) {
                        throw z0("Expected ':'");
                    }
                    J0();
                    if (this.g.request(1L) && this.h.P(0L) == 62) {
                        this.h.readByte();
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (c1(false) == -1) {
                    this.i = 18;
                    return 18;
                }
                J0();
            } else {
                if (i2 == 9) {
                    throw null;
                }
                if (i2 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
            }
        }
        int iC5 = c1(true);
        if (iC5 == 34) {
            this.h.readByte();
            this.i = 9;
            return 9;
        }
        if (iC5 == 39) {
            J0();
            this.h.readByte();
            this.i = 8;
            return 8;
        }
        if (iC5 != 44 && iC5 != 59) {
            if (iC5 == 91) {
                this.h.readByte();
                this.i = 3;
                return 3;
            }
            if (iC5 != 93) {
                if (iC5 == 123) {
                    this.h.readByte();
                    this.i = 1;
                    return 1;
                }
                int iN1 = n1();
                if (iN1 != 0) {
                    return iN1;
                }
                int iP1 = p1();
                if (iP1 != 0) {
                    return iP1;
                }
                if (!S0(this.h.P(0L))) {
                    throw z0("Expected value");
                }
                J0();
                this.i = 10;
                return 10;
            }
            if (i2 == 1) {
                this.h.readByte();
                this.i = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            throw z0("Unexpected value");
        }
        J0();
        this.i = 7;
        return 7;
    }

    private int N0(String str, m.a aVar) {
        int length = aVar.a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(aVar.a[i])) {
                this.i = 0;
                this.c[this.a - 1] = str;
                return i;
            }
        }
        return -1;
    }

    private int P0(String str, m.a aVar) {
        int length = aVar.a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(aVar.a[i])) {
                this.i = 0;
                int[] iArr = this.d;
                int i2 = this.a - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
        }
        return -1;
    }

    private boolean S0(int i) throws IOException {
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
        J0();
        return false;
    }

    private int c1(boolean z) throws IOException {
        byte bP;
        while (true) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (!this.g.request(i2)) {
                    if (z) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bP = this.h.P(i);
                if (bP == 10 || bP == 32 || bP == 13 || bP == 9) {
                    i = i2;
                }
            }
            this.h.skip(i);
            if (bP == 47) {
                if (this.g.request(2L)) {
                    J0();
                    byte bP2 = this.h.P(1L);
                    if (bP2 == 42) {
                        this.h.readByte();
                        this.h.readByte();
                        if (!t1()) {
                            throw z0("Unterminated comment");
                        }
                    } else if (bP2 == 47) {
                        this.h.readByte();
                        this.h.readByte();
                        v1();
                    }
                }
                return bP;
            }
            if (bP != 35) {
                return bP;
            }
            J0();
            v1();
        }
    }

    private String l1(okio.g gVar) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jY = this.g.y(gVar);
            if (jY == -1) {
                throw z0("Unterminated string");
            }
            if (this.h.P(jY) != 92) {
                if (sb == null) {
                    String strL = this.h.L(jY);
                    this.h.readByte();
                    return strL;
                }
                sb.append(this.h.L(jY));
                this.h.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.h.L(jY));
            this.h.readByte();
            sb.append(q1());
        }
    }

    private String m1() throws IOException {
        long jY = this.g.y(o);
        okio.e eVar = this.h;
        return jY != -1 ? eVar.L(jY) : eVar.q0();
    }

    private int n1() throws IOException {
        String str;
        String str2;
        int i;
        byte bP = this.h.P(0L);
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
            if (!this.g.request(i3)) {
                return 0;
            }
            char cP = this.h.P(i2);
            if (cP != str.charAt(i2) && cP != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.g.request(length + 1) && S0(this.h.P(length))) {
            return 0;
        }
        this.h.skip(length);
        this.i = i;
        return i;
    }

    private int p1() throws IOException {
        long j;
        int i;
        boolean z = true;
        int i2 = 0;
        char c = 0;
        long j2 = 0;
        boolean z2 = false;
        while (true) {
            int i3 = i2 + 1;
            if (!this.g.request(i3)) {
                j = 0;
                i = 0;
                break;
            }
            j = 0;
            byte bP = this.h.P(i2);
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
                            if (!S0(bP)) {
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
            this.j = j2;
            this.h.skip(i2);
            this.i = 16;
            return 16;
        }
        if (c != 2 && c != 4 && c != 7) {
            return i;
        }
        this.k = i2;
        this.i = 17;
        return 17;
    }

    private char q1() throws IOException {
        int i;
        if (!this.g.request(1L)) {
            throw z0("Unterminated escape sequence");
        }
        byte b = this.h.readByte();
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
            throw z0("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.g.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte bP = this.h.P(i2);
            char c2 = (char) (c << 4);
            if (bP >= 48 && bP <= 57) {
                i = bP - 48;
            } else if (bP >= 97 && bP <= 102) {
                i = bP - 87;
            } else {
                if (bP < 65 || bP > 70) {
                    throw z0("\\u" + this.h.L(4L));
                }
                i = bP - 55;
            }
            c = (char) (c2 + i);
        }
        this.h.skip(4L);
        return c;
    }

    private void r1(okio.g gVar) throws IOException {
        while (true) {
            long jY = this.g.y(gVar);
            if (jY == -1) {
                throw z0("Unterminated string");
            }
            if (this.h.P(jY) != 92) {
                this.h.skip(jY + 1);
                return;
            } else {
                this.h.skip(jY + 1);
                q1();
            }
        }
    }

    private boolean t1() throws IOException {
        BufferedSource bufferedSource = this.g;
        okio.g gVar = q;
        long jX = bufferedSource.x(gVar);
        boolean z = jX != -1;
        okio.e eVar = this.h;
        eVar.skip(z ? jX + ((long) gVar.size()) : eVar.size());
        return z;
    }

    private void v1() throws IOException {
        long jY = this.g.y(p);
        okio.e eVar = this.h;
        eVar.skip(jY != -1 ? jY + 1 : eVar.size());
    }

    private void y1() throws IOException {
        long jY = this.g.y(o);
        okio.e eVar = this.h;
        if (jY == -1) {
            jY = eVar.size();
        }
        eVar.skip(jY);
    }

    @Override // com.squareup.moshi.m
    public boolean D() throws IOException {
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        return (iK0 == 2 || iK0 == 4 || iK0 == 18) ? false : true;
    }

    @Override // com.squareup.moshi.m
    public boolean K() throws IOException {
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 == 5) {
            this.i = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iK0 == 6) {
            this.i = 0;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new j("Expected a boolean but was " + b0() + " at path " + getPath());
    }

    @Override // com.squareup.moshi.m
    public double O() throws IOException {
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 == 16) {
            this.i = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iK0 == 17) {
            this.l = this.h.L(this.k);
        } else if (iK0 == 9) {
            this.l = l1(n);
        } else if (iK0 == 8) {
            this.l = l1(m);
        } else if (iK0 == 10) {
            this.l = m1();
        } else if (iK0 != 11) {
            throw new j("Expected a double but was " + b0() + " at path " + getPath());
        }
        this.i = 11;
        try {
            double d = Double.parseDouble(this.l);
            if (this.e || !(Double.isNaN(d) || Double.isInfinite(d))) {
                this.l = null;
                this.i = 0;
                int[] iArr2 = this.d;
                int i2 = this.a - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return d;
            }
            throw new k("JSON forbids NaN and infinities: " + d + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new j("Expected a double but was " + this.l + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.m
    public int P() throws IOException {
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 == 16) {
            long j = this.j;
            int i = (int) j;
            if (j == i) {
                this.i = 0;
                int[] iArr = this.d;
                int i2 = this.a - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new j("Expected an int but was " + this.j + " at path " + getPath());
        }
        if (iK0 == 17) {
            this.l = this.h.L(this.k);
        } else if (iK0 == 9 || iK0 == 8) {
            String strL1 = iK0 == 9 ? l1(n) : l1(m);
            this.l = strL1;
            try {
                int i3 = Integer.parseInt(strL1);
                this.i = 0;
                int[] iArr2 = this.d;
                int i4 = this.a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iK0 != 11) {
            throw new j("Expected an int but was " + b0() + " at path " + getPath());
        }
        this.i = 11;
        try {
            double d = Double.parseDouble(this.l);
            int i5 = (int) d;
            if (i5 == d) {
                this.l = null;
                this.i = 0;
                int[] iArr3 = this.d;
                int i6 = this.a - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new j("Expected an int but was " + this.l + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new j("Expected an int but was " + this.l + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.m
    public long Q() throws IOException {
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 == 16) {
            this.i = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iK0 == 17) {
            this.l = this.h.L(this.k);
        } else if (iK0 == 9 || iK0 == 8) {
            String strL1 = iK0 == 9 ? l1(n) : l1(m);
            this.l = strL1;
            try {
                long j = Long.parseLong(strL1);
                this.i = 0;
                int[] iArr2 = this.d;
                int i2 = this.a - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        } else if (iK0 != 11) {
            throw new j("Expected a long but was " + b0() + " at path " + getPath());
        }
        this.i = 11;
        try {
            long jLongValueExact = new BigDecimal(this.l).longValueExact();
            this.l = null;
            this.i = 0;
            int[] iArr3 = this.d;
            int i3 = this.a - 1;
            iArr3[i3] = iArr3[i3] + 1;
            return jLongValueExact;
        } catch (ArithmeticException | NumberFormatException unused2) {
            throw new j("Expected a long but was " + this.l + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.m
    public <T> T V() throws IOException {
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 == 7) {
            this.i = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return null;
        }
        throw new j("Expected null but was " + b0() + " at path " + getPath());
    }

    public String V0() throws IOException {
        String strL1;
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 == 14) {
            strL1 = m1();
        } else if (iK0 == 13) {
            strL1 = l1(n);
        } else if (iK0 == 12) {
            strL1 = l1(m);
        } else {
            if (iK0 != 15) {
                throw new j("Expected a name but was " + b0() + " at path " + getPath());
            }
            strL1 = this.l;
            this.l = null;
        }
        this.i = 0;
        this.c[this.a - 1] = strL1;
        return strL1;
    }

    @Override // com.squareup.moshi.m
    public String W() throws IOException {
        String strL;
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 == 10) {
            strL = m1();
        } else if (iK0 == 9) {
            strL = l1(n);
        } else if (iK0 == 8) {
            strL = l1(m);
        } else if (iK0 == 11) {
            strL = this.l;
            this.l = null;
        } else if (iK0 == 16) {
            strL = Long.toString(this.j);
        } else {
            if (iK0 != 17) {
                throw new j("Expected a string but was " + b0() + " at path " + getPath());
            }
            strL = this.h.L(this.k);
        }
        this.i = 0;
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return strL;
    }

    @Override // com.squareup.moshi.m
    public void b() throws IOException {
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 == 3) {
            j0(1);
            this.d[this.a - 1] = 0;
            this.i = 0;
        } else {
            throw new j("Expected BEGIN_ARRAY but was " + b0() + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.m
    public m.b b0() throws IOException {
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        switch (iK0) {
            case 1:
                return m.b.BEGIN_OBJECT;
            case 2:
                return m.b.END_OBJECT;
            case 3:
                return m.b.BEGIN_ARRAY;
            case 4:
                return m.b.END_ARRAY;
            case 5:
            case 6:
                return m.b.BOOLEAN;
            case 7:
                return m.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return m.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return m.b.NAME;
            case 16:
            case 17:
                return m.b.NUMBER;
            case 18:
                return m.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.squareup.moshi.m
    public m c0() {
        return new o(this);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.i = 0;
        this.b[0] = 8;
        this.a = 1;
        this.h.b();
        this.g.close();
    }

    @Override // com.squareup.moshi.m
    public void d0() throws IOException {
        if (D()) {
            this.l = V0();
            this.i = 11;
        }
    }

    @Override // com.squareup.moshi.m
    public int k0(m.a aVar) throws IOException {
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 < 12 || iK0 > 15) {
            return -1;
        }
        if (iK0 == 15) {
            return N0(this.l, aVar);
        }
        int iG2 = this.g.g2(aVar.b);
        if (iG2 != -1) {
            this.i = 0;
            this.c[this.a - 1] = aVar.a[iG2];
            return iG2;
        }
        String str = this.c[this.a - 1];
        String strV0 = V0();
        int iN0 = N0(strV0, aVar);
        if (iN0 == -1) {
            this.i = 15;
            this.l = strV0;
            this.c[this.a - 1] = str;
        }
        return iN0;
    }

    @Override // com.squareup.moshi.m
    public void n() throws IOException {
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 == 1) {
            j0(3);
            this.i = 0;
            return;
        }
        throw new j("Expected BEGIN_OBJECT but was " + b0() + " at path " + getPath());
    }

    @Override // com.squareup.moshi.m
    public int n0(m.a aVar) throws IOException {
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 < 8 || iK0 > 11) {
            return -1;
        }
        if (iK0 == 11) {
            return P0(this.l, aVar);
        }
        int iG2 = this.g.g2(aVar.b);
        if (iG2 != -1) {
            this.i = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return iG2;
        }
        String strW = W();
        int iP0 = P0(strW, aVar);
        if (iP0 == -1) {
            this.i = 11;
            this.l = strW;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] - 1;
        }
        return iP0;
    }

    @Override // com.squareup.moshi.m
    public void q() throws IOException {
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 != 4) {
            throw new j("Expected END_ARRAY but was " + b0() + " at path " + getPath());
        }
        int i = this.a;
        this.a = i - 1;
        int[] iArr = this.d;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.i = 0;
    }

    @Override // com.squareup.moshi.m
    public void r0() throws IOException {
        if (this.f) {
            m.b bVarB0 = b0();
            V0();
            throw new j("Cannot skip unexpected " + bVarB0 + " at " + getPath());
        }
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 == 14) {
            y1();
        } else if (iK0 == 13) {
            r1(n);
        } else if (iK0 == 12) {
            r1(m);
        } else if (iK0 != 15) {
            throw new j("Expected a name but was " + b0() + " at path " + getPath());
        }
        this.i = 0;
        this.c[this.a - 1] = "null";
    }

    public String toString() {
        return "JsonReader(" + this.g + ")";
    }

    @Override // com.squareup.moshi.m
    public void u() throws IOException {
        int iK0 = this.i;
        if (iK0 == 0) {
            iK0 = K0();
        }
        if (iK0 != 2) {
            throw new j("Expected END_OBJECT but was " + b0() + " at path " + getPath());
        }
        int i = this.a;
        int i2 = i - 1;
        this.a = i2;
        this.c[i2] = null;
        int[] iArr = this.d;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.i = 0;
    }

    @Override // com.squareup.moshi.m
    public void v0() throws IOException {
        if (this.f) {
            throw new j("Cannot skip unexpected " + b0() + " at " + getPath());
        }
        int i = 0;
        do {
            int iK0 = this.i;
            if (iK0 == 0) {
                iK0 = K0();
            }
            if (iK0 == 3) {
                j0(1);
            } else {
                if (iK0 == 1) {
                    j0(3);
                } else if (iK0 == 4) {
                    i--;
                    if (i < 0) {
                        throw new j("Expected a value but was " + b0() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iK0 == 2) {
                    i--;
                    if (i < 0) {
                        throw new j("Expected a value but was " + b0() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iK0 == 14 || iK0 == 10) {
                    y1();
                } else if (iK0 == 9 || iK0 == 13) {
                    r1(n);
                } else if (iK0 == 8 || iK0 == 12) {
                    r1(m);
                } else if (iK0 == 17) {
                    this.h.skip(this.k);
                } else if (iK0 == 18) {
                    throw new j("Expected a value but was " + b0() + " at path " + getPath());
                }
                this.i = 0;
            }
            i++;
            this.i = 0;
        } while (i != 0);
        int[] iArr = this.d;
        int i2 = this.a;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.c[i2 - 1] = "null";
    }

    o(o oVar) {
        super(oVar);
        this.i = 0;
        BufferedSource bufferedSourcePeek = oVar.g.peek();
        this.g = bufferedSourcePeek;
        this.h = bufferedSourcePeek.getBuffer();
        this.i = oVar.i;
        this.j = oVar.j;
        this.k = oVar.k;
        this.l = oVar.l;
        try {
            bufferedSourcePeek.w1(oVar.h.size());
        } catch (IOException unused) {
            throw new AssertionError();
        }
    }
}
