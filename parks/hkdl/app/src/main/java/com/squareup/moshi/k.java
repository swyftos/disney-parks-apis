package com.squareup.moshi;

import com.venuenext.vnfmdata.data.Order;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigDecimal;
import okio.BufferedSource;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class k extends i {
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

    k(BufferedSource bufferedSource) {
        this.i = 0;
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.g = bufferedSource;
        this.h = bufferedSource.getBuffer();
        W(6);
    }

    private String A0(okio.g gVar) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jV = this.g.v(gVar);
            if (jV == -1) {
                throw l0("Unterminated string");
            }
            if (this.h.M(jV) != 92) {
                if (sb == null) {
                    String strJ = this.h.J(jV);
                    this.h.readByte();
                    return strJ;
                }
                sb.append(this.h.J(jV));
                this.h.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.h.J(jV));
            this.h.readByte();
            sb.append(T0());
        }
    }

    private String J0() throws IOException {
        long jV = this.g.v(o);
        okio.e eVar = this.h;
        return jV != -1 ? eVar.J(jV) : eVar.o0();
    }

    private int K0() throws IOException {
        String str;
        String str2;
        int i;
        byte bM = this.h.M(0L);
        if (bM == 116 || bM == 84) {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (bM == 102 || bM == 70) {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (bM != 110 && bM != 78) {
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
            char cM = this.h.M(i2);
            if (cM != str.charAt(i2) && cM != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.g.request(length + 1) && w0(this.h.M(length))) {
            return 0;
        }
        this.h.skip(length);
        this.i = i;
        return i;
    }

    private int M0() throws IOException {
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
            byte bM = this.h.M(i2);
            i = 0;
            if (bM != 43) {
                if (bM == 69 || bM == 101) {
                    if (c != 2 && c != 4) {
                        return 0;
                    }
                    c = 5;
                } else if (bM != 45) {
                    if (bM != 46) {
                        if (bM < 48 || bM > 57) {
                            if (!w0(bM)) {
                                break;
                            }
                            return 0;
                        }
                        if (c == 1 || c == 0) {
                            j2 = -(bM - 48);
                            c = 2;
                        } else if (c == 2) {
                            if (j2 == 0) {
                                return 0;
                            }
                            long j3 = (10 * j2) - ((long) (bM - 48));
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

    private char T0() throws IOException {
        int i;
        if (!this.g.request(1L)) {
            throw l0("Unterminated escape sequence");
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
            throw l0("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.g.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte bM = this.h.M(i2);
            char c2 = (char) (c << 4);
            if (bM >= 48 && bM <= 57) {
                i = bM - 48;
            } else if (bM >= 97 && bM <= 102) {
                i = bM - 87;
            } else {
                if (bM < 65 || bM > 70) {
                    throw l0("\\u" + this.h.J(4L));
                }
                i = bM - 55;
            }
            c = (char) (c2 + i);
        }
        this.h.skip(4L);
        return c;
    }

    private void V0(okio.g gVar) throws IOException {
        while (true) {
            long jV = this.g.v(gVar);
            if (jV == -1) {
                throw l0("Unterminated string");
            }
            if (this.h.M(jV) != 92) {
                this.h.skip(jV + 1);
                return;
            } else {
                this.h.skip(jV + 1);
                T0();
            }
        }
    }

    private boolean f1() throws IOException {
        BufferedSource bufferedSource = this.g;
        okio.g gVar = q;
        long jT = bufferedSource.t(gVar);
        boolean z = jT != -1;
        okio.e eVar = this.h;
        eVar.skip(z ? jT + ((long) gVar.size()) : eVar.size());
        return z;
    }

    private void g1() throws IOException {
        long jV = this.g.v(p);
        okio.e eVar = this.h;
        eVar.skip(jV != -1 ? jV + 1 : eVar.size());
    }

    private void i1() throws IOException {
        long jV = this.g.v(o);
        okio.e eVar = this.h;
        if (jV == -1) {
            jV = eVar.size();
        }
        eVar.skip(jV);
    }

    private void n0() throws IOException {
        if (!this.e) {
            throw l0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int o0() throws IOException {
        int[] iArr = this.b;
        int i = this.a;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iZ0 = z0(true);
            this.h.readByte();
            if (iZ0 != 44) {
                if (iZ0 != 59) {
                    if (iZ0 != 93) {
                        throw l0("Unterminated array");
                    }
                    this.i = 4;
                    return 4;
                }
                n0();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5) {
                    int iZ1 = z0(true);
                    this.h.readByte();
                    if (iZ1 != 44) {
                        if (iZ1 != 59) {
                            if (iZ1 != 125) {
                                throw l0("Unterminated object");
                            }
                            this.i = 2;
                            return 2;
                        }
                        n0();
                    }
                }
                int iZ2 = z0(true);
                if (iZ2 == 34) {
                    this.h.readByte();
                    this.i = 13;
                    return 13;
                }
                if (iZ2 == 39) {
                    this.h.readByte();
                    n0();
                    this.i = 12;
                    return 12;
                }
                if (iZ2 != 125) {
                    n0();
                    if (!w0((char) iZ2)) {
                        throw l0("Expected name");
                    }
                    this.i = 14;
                    return 14;
                }
                if (i2 == 5) {
                    throw l0("Expected name");
                }
                this.h.readByte();
                this.i = 2;
                return 2;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iZ3 = z0(true);
                this.h.readByte();
                if (iZ3 != 58) {
                    if (iZ3 != 61) {
                        throw l0("Expected ':'");
                    }
                    n0();
                    if (this.g.request(1L) && this.h.M(0L) == 62) {
                        this.h.readByte();
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (z0(false) == -1) {
                    this.i = 18;
                    return 18;
                }
                n0();
            } else {
                if (i2 == 9) {
                    throw null;
                }
                if (i2 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
            }
        }
        int iZ4 = z0(true);
        if (iZ4 == 34) {
            this.h.readByte();
            this.i = 9;
            return 9;
        }
        if (iZ4 == 39) {
            n0();
            this.h.readByte();
            this.i = 8;
            return 8;
        }
        if (iZ4 != 44 && iZ4 != 59) {
            if (iZ4 == 91) {
                this.h.readByte();
                this.i = 3;
                return 3;
            }
            if (iZ4 != 93) {
                if (iZ4 == 123) {
                    this.h.readByte();
                    this.i = 1;
                    return 1;
                }
                int iK0 = K0();
                if (iK0 != 0) {
                    return iK0;
                }
                int iM0 = M0();
                if (iM0 != 0) {
                    return iM0;
                }
                if (!w0(this.h.M(0L))) {
                    throw l0("Expected value");
                }
                n0();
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
            throw l0("Unexpected value");
        }
        n0();
        this.i = 7;
        return 7;
    }

    private int q0(String str, i.a aVar) {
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

    private int t0(String str, i.a aVar) {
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

    private boolean w0(int i) throws IOException {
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
        n0();
        return false;
    }

    private int z0(boolean z) throws IOException {
        byte bM;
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
                bM = this.h.M(i);
                if (bM == 10 || bM == 32 || bM == 13 || bM == 9) {
                    i = i2;
                }
            }
            this.h.skip(i);
            if (bM == 47) {
                if (this.g.request(2L)) {
                    n0();
                    byte bM2 = this.h.M(1L);
                    if (bM2 == 42) {
                        this.h.readByte();
                        this.h.readByte();
                        if (!f1()) {
                            throw l0("Unterminated comment");
                        }
                    } else if (bM2 == 47) {
                        this.h.readByte();
                        this.h.readByte();
                        g1();
                    }
                }
                return bM;
            }
            if (bM != 35) {
                return bM;
            }
            n0();
            g1();
        }
    }

    @Override // com.squareup.moshi.i
    public int A() throws IOException {
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 == 16) {
            long j = this.j;
            int i = (int) j;
            if (j == i) {
                this.i = 0;
                int[] iArr = this.d;
                int i2 = this.a - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new f("Expected an int but was " + this.j + " at path " + getPath());
        }
        if (iO0 == 17) {
            this.l = this.h.J(this.k);
        } else if (iO0 == 9 || iO0 == 8) {
            String strA0 = iO0 == 9 ? A0(n) : A0(m);
            this.l = strA0;
            try {
                int i3 = Integer.parseInt(strA0);
                this.i = 0;
                int[] iArr2 = this.d;
                int i4 = this.a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iO0 != 11) {
            throw new f("Expected an int but was " + S() + " at path " + getPath());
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
            throw new f("Expected an int but was " + this.l + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new f("Expected an int but was " + this.l + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.i
    public long B() throws IOException {
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 == 16) {
            this.i = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iO0 == 17) {
            this.l = this.h.J(this.k);
        } else if (iO0 == 9 || iO0 == 8) {
            String strA0 = iO0 == 9 ? A0(n) : A0(m);
            this.l = strA0;
            try {
                long j = Long.parseLong(strA0);
                this.i = 0;
                int[] iArr2 = this.d;
                int i2 = this.a - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        } else if (iO0 != 11) {
            throw new f("Expected a long but was " + S() + " at path " + getPath());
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
            throw new f("Expected a long but was " + this.l + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.i
    public <T> T F() throws IOException {
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 == 7) {
            this.i = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return null;
        }
        throw new f("Expected null but was " + S() + " at path " + getPath());
    }

    @Override // com.squareup.moshi.i
    public String M() throws IOException {
        String strJ;
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 == 10) {
            strJ = J0();
        } else if (iO0 == 9) {
            strJ = A0(n);
        } else if (iO0 == 8) {
            strJ = A0(m);
        } else if (iO0 == 11) {
            strJ = this.l;
            this.l = null;
        } else if (iO0 == 16) {
            strJ = Long.toString(this.j);
        } else {
            if (iO0 != 17) {
                throw new f("Expected a string but was " + S() + " at path " + getPath());
            }
            strJ = this.h.J(this.k);
        }
        this.i = 0;
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return strJ;
    }

    @Override // com.squareup.moshi.i
    public i.b S() throws IOException {
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        switch (iO0) {
            case 1:
                return i.b.BEGIN_OBJECT;
            case 2:
                return i.b.END_OBJECT;
            case 3:
                return i.b.BEGIN_ARRAY;
            case 4:
                return i.b.END_ARRAY;
            case 5:
            case 6:
                return i.b.BOOLEAN;
            case 7:
                return i.b.NULL;
            case 8:
            case Order.State.DeliveryFailed /* 9 */:
            case Order.State.SubmissionFailed /* 10 */:
            case Order.State.PaymentFailed /* 11 */:
                return i.b.STRING;
            case Order.State.OrderCancelled /* 12 */:
            case Order.State.ProblemReported /* 13 */:
            case Order.State.DeliveredWithoutAlcohol /* 14 */:
            case Order.State.ClosedWithoutAlcohol /* 15 */:
                return i.b.NAME;
            case Order.State.PickupFailed /* 16 */:
            case Order.State.REFUNDED /* 17 */:
                return i.b.NUMBER;
            case Order.State.PARTIALLY_REFUNDED /* 18 */:
                return i.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.squareup.moshi.i
    public i T() {
        return new k(this);
    }

    @Override // com.squareup.moshi.i
    public void V() throws IOException {
        if (l()) {
            this.l = y0();
            this.i = 11;
        }
    }

    @Override // com.squareup.moshi.i
    public int X(i.a aVar) throws IOException {
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 < 12 || iO0 > 15) {
            return -1;
        }
        if (iO0 == 15) {
            return q0(this.l, aVar);
        }
        int iJ2 = this.g.j2(aVar.b);
        if (iJ2 != -1) {
            this.i = 0;
            this.c[this.a - 1] = aVar.a[iJ2];
            return iJ2;
        }
        String str = this.c[this.a - 1];
        String strY0 = y0();
        int iQ0 = q0(strY0, aVar);
        if (iQ0 == -1) {
            this.i = 15;
            this.l = strY0;
            this.c[this.a - 1] = str;
        }
        return iQ0;
    }

    @Override // com.squareup.moshi.i
    public int Y(i.a aVar) throws IOException {
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 < 8 || iO0 > 11) {
            return -1;
        }
        if (iO0 == 11) {
            return t0(this.l, aVar);
        }
        int iJ2 = this.g.j2(aVar.b);
        if (iJ2 != -1) {
            this.i = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return iJ2;
        }
        String strM = M();
        int iT0 = t0(strM, aVar);
        if (iT0 == -1) {
            this.i = 11;
            this.l = strM;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] - 1;
        }
        return iT0;
    }

    @Override // com.squareup.moshi.i
    public void a() throws IOException {
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 == 3) {
            W(1);
            this.d[this.a - 1] = 0;
            this.i = 0;
        } else {
            throw new f("Expected BEGIN_ARRAY but was " + S() + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.i
    public void b() throws IOException {
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 == 1) {
            W(3);
            this.i = 0;
            return;
        }
        throw new f("Expected BEGIN_OBJECT but was " + S() + " at path " + getPath());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.i = 0;
        this.b[0] = 8;
        this.a = 1;
        this.h.a();
        this.g.close();
    }

    @Override // com.squareup.moshi.i
    public void f() throws IOException {
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 != 4) {
            throw new f("Expected END_ARRAY but was " + S() + " at path " + getPath());
        }
        int i = this.a;
        this.a = i - 1;
        int[] iArr = this.d;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.i = 0;
    }

    @Override // com.squareup.moshi.i
    public void i() throws IOException {
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 != 2) {
            throw new f("Expected END_OBJECT but was " + S() + " at path " + getPath());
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

    @Override // com.squareup.moshi.i
    public void i0() throws IOException {
        if (this.f) {
            i.b bVarS = S();
            y0();
            throw new f("Cannot skip unexpected " + bVarS + " at " + getPath());
        }
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 == 14) {
            i1();
        } else if (iO0 == 13) {
            V0(n);
        } else if (iO0 == 12) {
            V0(m);
        } else if (iO0 != 15) {
            throw new f("Expected a name but was " + S() + " at path " + getPath());
        }
        this.i = 0;
        this.c[this.a - 1] = "null";
    }

    @Override // com.squareup.moshi.i
    public void j0() throws IOException {
        if (this.f) {
            throw new f("Cannot skip unexpected " + S() + " at " + getPath());
        }
        int i = 0;
        do {
            int iO0 = this.i;
            if (iO0 == 0) {
                iO0 = o0();
            }
            if (iO0 == 3) {
                W(1);
            } else {
                if (iO0 == 1) {
                    W(3);
                } else if (iO0 == 4) {
                    i--;
                    if (i < 0) {
                        throw new f("Expected a value but was " + S() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iO0 == 2) {
                    i--;
                    if (i < 0) {
                        throw new f("Expected a value but was " + S() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iO0 == 14 || iO0 == 10) {
                    i1();
                } else if (iO0 == 9 || iO0 == 13) {
                    V0(n);
                } else if (iO0 == 8 || iO0 == 12) {
                    V0(m);
                } else if (iO0 == 17) {
                    this.h.skip(this.k);
                } else if (iO0 == 18) {
                    throw new f("Expected a value but was " + S() + " at path " + getPath());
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

    @Override // com.squareup.moshi.i
    public boolean l() throws IOException {
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        return (iO0 == 2 || iO0 == 4 || iO0 == 18) ? false : true;
    }

    @Override // com.squareup.moshi.i
    public boolean s() throws IOException {
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 == 5) {
            this.i = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iO0 == 6) {
            this.i = 0;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new f("Expected a boolean but was " + S() + " at path " + getPath());
    }

    public String toString() {
        return "JsonReader(" + this.g + ")";
    }

    @Override // com.squareup.moshi.i
    public double y() throws IOException {
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 == 16) {
            this.i = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iO0 == 17) {
            this.l = this.h.J(this.k);
        } else if (iO0 == 9) {
            this.l = A0(n);
        } else if (iO0 == 8) {
            this.l = A0(m);
        } else if (iO0 == 10) {
            this.l = J0();
        } else if (iO0 != 11) {
            throw new f("Expected a double but was " + S() + " at path " + getPath());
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
            throw new g("JSON forbids NaN and infinities: " + d + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new f("Expected a double but was " + this.l + " at path " + getPath());
        }
    }

    public String y0() throws IOException {
        String strA0;
        int iO0 = this.i;
        if (iO0 == 0) {
            iO0 = o0();
        }
        if (iO0 == 14) {
            strA0 = J0();
        } else if (iO0 == 13) {
            strA0 = A0(n);
        } else if (iO0 == 12) {
            strA0 = A0(m);
        } else {
            if (iO0 != 15) {
                throw new f("Expected a name but was " + S() + " at path " + getPath());
            }
            strA0 = this.l;
            this.l = null;
        }
        this.i = 0;
        this.c[this.a - 1] = strA0;
        return strA0;
    }

    k(k kVar) {
        super(kVar);
        this.i = 0;
        BufferedSource bufferedSourcePeek = kVar.g.peek();
        this.g = bufferedSourcePeek;
        this.h = bufferedSourcePeek.getBuffer();
        this.i = kVar.i;
        this.j = kVar.j;
        this.k = kVar.k;
        this.l = kVar.l;
        try {
            bufferedSourcePeek.t1(kVar.h.size());
        } catch (IOException unused) {
            throw new AssertionError();
        }
    }
}
