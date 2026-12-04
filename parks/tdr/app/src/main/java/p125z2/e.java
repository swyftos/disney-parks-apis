package p125z2;

import Eb.d;
import Eb.f;
import Eb.g;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: JsonUtf8Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class e extends c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final g f21883n = g.i("'\\");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final g f21884o = g.i("\"\\");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final g f21885p = g.i("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final g f21886q = g.i("\n\r");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final g f21887r = g.i("*/");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f21888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d f21889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f21890j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f21891k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f21892l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f21893m;

    e(f fVar) {
        if (fVar == null) {
            throw new NullPointerException("source == null");
        }
        this.f21888h = fVar;
        this.f21889i = fVar.p();
        Y(6);
    }

    private void E0() throws IOException {
        if (!this.f21868e) {
            throw w0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int F0() throws IOException {
        int[] iArr = this.f21865b;
        int i5 = this.f21864a;
        int i6 = iArr[i5 - 1];
        if (i6 == 1) {
            iArr[i5 - 1] = 2;
        } else if (i6 == 2) {
            int iN0 = N0(true);
            this.f21889i.readByte();
            if (iN0 != 44) {
                if (iN0 != 59) {
                    if (iN0 != 93) {
                        throw w0("Unterminated array");
                    }
                    this.f21890j = 4;
                    return 4;
                }
                E0();
            }
        } else {
            if (i6 == 3 || i6 == 5) {
                iArr[i5 - 1] = 4;
                if (i6 == 5) {
                    int iN1 = N0(true);
                    this.f21889i.readByte();
                    if (iN1 != 44) {
                        if (iN1 != 59) {
                            if (iN1 != 125) {
                                throw w0("Unterminated object");
                            }
                            this.f21890j = 2;
                            return 2;
                        }
                        E0();
                    }
                }
                int iN2 = N0(true);
                if (iN2 == 34) {
                    this.f21889i.readByte();
                    this.f21890j = 13;
                    return 13;
                }
                if (iN2 == 39) {
                    this.f21889i.readByte();
                    E0();
                    this.f21890j = 12;
                    return 12;
                }
                if (iN2 != 125) {
                    E0();
                    if (!L0((char) iN2)) {
                        throw w0("Expected name");
                    }
                    this.f21890j = 14;
                    return 14;
                }
                if (i6 == 5) {
                    throw w0("Expected name");
                }
                this.f21889i.readByte();
                this.f21890j = 2;
                return 2;
            }
            if (i6 == 4) {
                iArr[i5 - 1] = 5;
                int iN3 = N0(true);
                this.f21889i.readByte();
                if (iN3 != 58) {
                    if (iN3 != 61) {
                        throw w0("Expected ':'");
                    }
                    E0();
                    if (this.f21888h.f(1L) && this.f21889i.q0(0L) == 62) {
                        this.f21889i.readByte();
                    }
                }
            } else if (i6 == 6) {
                iArr[i5 - 1] = 7;
            } else if (i6 == 7) {
                if (N0(false) == -1) {
                    this.f21890j = 18;
                    return 18;
                }
                E0();
            } else if (i6 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iN4 = N0(true);
        if (iN4 == 34) {
            this.f21889i.readByte();
            this.f21890j = 9;
            return 9;
        }
        if (iN4 == 39) {
            E0();
            this.f21889i.readByte();
            this.f21890j = 8;
            return 8;
        }
        if (iN4 != 44 && iN4 != 59) {
            if (iN4 == 91) {
                this.f21889i.readByte();
                this.f21890j = 3;
                return 3;
            }
            if (iN4 != 93) {
                if (iN4 == 123) {
                    this.f21889i.readByte();
                    this.f21890j = 1;
                    return 1;
                }
                int iW0 = W0();
                if (iW0 != 0) {
                    return iW0;
                }
                int iX0 = X0();
                if (iX0 != 0) {
                    return iX0;
                }
                if (!L0(this.f21889i.q0(0L))) {
                    throw w0("Expected value");
                }
                E0();
                this.f21890j = 10;
                return 10;
            }
            if (i6 == 1) {
                this.f21889i.readByte();
                this.f21890j = 4;
                return 4;
            }
        }
        if (i6 != 1 && i6 != 2) {
            throw w0("Unexpected value");
        }
        E0();
        this.f21890j = 7;
        return 7;
    }

    private int K0(String str, c.a aVar) {
        int length = aVar.f21870a.length;
        for (int i5 = 0; i5 < length; i5++) {
            if (str.equals(aVar.f21870a[i5])) {
                this.f21890j = 0;
                this.f21866c[this.f21864a - 1] = str;
                return i5;
            }
        }
        return -1;
    }

    private boolean L0(int i5) throws IOException {
        if (i5 == 9 || i5 == 10 || i5 == 12 || i5 == 13 || i5 == 32) {
            return false;
        }
        if (i5 != 35) {
            if (i5 == 44) {
                return false;
            }
            if (i5 != 47 && i5 != 61) {
                if (i5 == 123 || i5 == 125 || i5 == 58) {
                    return false;
                }
                if (i5 != 59) {
                    switch (i5) {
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
        E0();
        return false;
    }

    private int N0(boolean z4) throws IOException {
        byte bQ0;
        while (true) {
            int i5 = 0;
            while (true) {
                int i6 = i5 + 1;
                if (!this.f21888h.f(i6)) {
                    if (z4) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bQ0 = this.f21889i.q0(i5);
                if (bQ0 == 10 || bQ0 == 32 || bQ0 == 13 || bQ0 == 9) {
                    i5 = i6;
                }
            }
            this.f21889i.l(i5);
            if (bQ0 == 47) {
                if (this.f21888h.f(2L)) {
                    E0();
                    byte bQ1 = this.f21889i.q0(1L);
                    if (bQ1 == 42) {
                        this.f21889i.readByte();
                        this.f21889i.readByte();
                        if (!a1()) {
                            throw w0("Unterminated comment");
                        }
                    } else if (bQ1 == 47) {
                        this.f21889i.readByte();
                        this.f21889i.readByte();
                        b1();
                    }
                }
                return bQ0;
            }
            if (bQ0 != 35) {
                return bQ0;
            }
            E0();
            b1();
        }
    }

    private String U0(g gVar) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jS = this.f21888h.s(gVar);
            if (jS == -1) {
                throw w0("Unterminated string");
            }
            if (this.f21889i.q0(jS) != 92) {
                if (sb == null) {
                    String strY0 = this.f21889i.Y0(jS);
                    this.f21889i.readByte();
                    return strY0;
                }
                sb.append(this.f21889i.Y0(jS));
                this.f21889i.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.f21889i.Y0(jS));
            this.f21889i.readByte();
            sb.append(Y0());
        }
    }

    private String V0() throws IOException {
        long jS = this.f21888h.s(f21885p);
        d dVar = this.f21889i;
        return jS != -1 ? dVar.Y0(jS) : dVar.X0();
    }

    private int W0() throws IOException {
        String str;
        String str2;
        int i5;
        byte bQ0 = this.f21889i.q0(0L);
        if (bQ0 == 116 || bQ0 == 84) {
            str = "true";
            str2 = "TRUE";
            i5 = 5;
        } else if (bQ0 == 102 || bQ0 == 70) {
            str = "false";
            str2 = "FALSE";
            i5 = 6;
        } else {
            if (bQ0 != 110 && bQ0 != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i5 = 7;
        }
        int length = str.length();
        int i6 = 1;
        while (i6 < length) {
            int i7 = i6 + 1;
            if (!this.f21888h.f(i7)) {
                return 0;
            }
            char cQ0 = this.f21889i.q0(i6);
            if (cQ0 != str.charAt(i6) && cQ0 != str2.charAt(i6)) {
                return 0;
            }
            i6 = i7;
        }
        if (this.f21888h.f(length + 1) && L0(this.f21889i.q0(length))) {
            return 0;
        }
        this.f21889i.l(length);
        this.f21890j = i5;
        return i5;
    }

    private int X0() throws IOException {
        long j5;
        int i5;
        boolean z4 = true;
        int i6 = 0;
        char c5 = 0;
        long j6 = 0;
        boolean z5 = false;
        while (true) {
            int i7 = i6 + 1;
            if (!this.f21888h.f(i7)) {
                j5 = 0;
                i5 = 0;
                break;
            }
            j5 = 0;
            byte bQ0 = this.f21889i.q0(i6);
            i5 = 0;
            if (bQ0 != 43) {
                if (bQ0 == 69 || bQ0 == 101) {
                    if (c5 != 2 && c5 != 4) {
                        return 0;
                    }
                    c5 = 5;
                } else if (bQ0 != 45) {
                    if (bQ0 != 46) {
                        if (bQ0 < 48 || bQ0 > 57) {
                            if (!L0(bQ0)) {
                                break;
                            }
                            return 0;
                        }
                        if (c5 == 1 || c5 == 0) {
                            j6 = -(bQ0 - 48);
                            c5 = 2;
                        } else if (c5 == 2) {
                            if (j6 == 0) {
                                return 0;
                            }
                            long j7 = (10 * j6) - ((long) (bQ0 - 48));
                            z4 &= j6 > -922337203685477580L || (j6 == -922337203685477580L && j7 < j6);
                            j6 = j7;
                        } else if (c5 == 3) {
                            c5 = 4;
                        } else if (c5 == 5 || c5 == 6) {
                            c5 = 7;
                        }
                    } else {
                        if (c5 != 2) {
                            return 0;
                        }
                        c5 = 3;
                    }
                } else if (c5 == 0) {
                    c5 = 1;
                    z5 = true;
                } else if (c5 != 5) {
                    return 0;
                }
                i6 = i7;
            } else if (c5 != 5) {
                return 0;
            }
            c5 = 6;
            i6 = i7;
        }
        if (c5 == 2 && z4 && ((j6 != Long.MIN_VALUE || z5) && (j6 != j5 || !z5))) {
            if (!z5) {
                j6 = -j6;
            }
            this.f21891k = j6;
            this.f21889i.l(i6);
            this.f21890j = 16;
            return 16;
        }
        if (c5 != 2 && c5 != 4 && c5 != 7) {
            return i5;
        }
        this.f21892l = i6;
        this.f21890j = 17;
        return 17;
    }

    private char Y0() throws IOException {
        int i5;
        if (!this.f21888h.f(1L)) {
            throw w0("Unterminated escape sequence");
        }
        byte b5 = this.f21889i.readByte();
        if (b5 == 10 || b5 == 34 || b5 == 39 || b5 == 47 || b5 == 92) {
            return (char) b5;
        }
        if (b5 == 98) {
            return '\b';
        }
        if (b5 == 102) {
            return '\f';
        }
        if (b5 == 110) {
            return '\n';
        }
        if (b5 == 114) {
            return '\r';
        }
        if (b5 == 116) {
            return '\t';
        }
        if (b5 != 117) {
            if (this.f21868e) {
                return (char) b5;
            }
            throw w0("Invalid escape sequence: \\" + ((char) b5));
        }
        if (!this.f21888h.f(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c5 = 0;
        for (int i6 = 0; i6 < 4; i6++) {
            byte bQ0 = this.f21889i.q0(i6);
            char c6 = (char) (c5 << 4);
            if (bQ0 >= 48 && bQ0 <= 57) {
                i5 = bQ0 - 48;
            } else if (bQ0 >= 97 && bQ0 <= 102) {
                i5 = bQ0 - 87;
            } else {
                if (bQ0 < 65 || bQ0 > 70) {
                    throw w0("\\u" + this.f21889i.Y0(4L));
                }
                i5 = bQ0 - 55;
            }
            c5 = (char) (c6 + i5);
        }
        this.f21889i.l(4L);
        return c5;
    }

    private void Z0(g gVar) throws IOException {
        while (true) {
            long jS = this.f21888h.s(gVar);
            if (jS == -1) {
                throw w0("Unterminated string");
            }
            if (this.f21889i.q0(jS) != 92) {
                this.f21889i.l(jS + 1);
                return;
            } else {
                this.f21889i.l(jS + 1);
                Y0();
            }
        }
    }

    private boolean a1() throws IOException {
        f fVar = this.f21888h;
        g gVar = f21887r;
        long jZ = fVar.z(gVar);
        boolean z4 = jZ != -1;
        d dVar = this.f21889i;
        dVar.l(z4 ? jZ + ((long) gVar.x()) : dVar.b1());
        return z4;
    }

    private void b1() throws IOException {
        long jS = this.f21888h.s(f21886q);
        d dVar = this.f21889i;
        dVar.l(jS != -1 ? jS + 1 : dVar.b1());
    }

    private void c1() throws IOException {
        long jS = this.f21888h.s(f21885p);
        d dVar = this.f21889i;
        if (jS == -1) {
            jS = dVar.b1();
        }
        dVar.l(jS);
    }

    @Override // p125z2.c
    public boolean E() throws IOException {
        int iF0 = this.f21890j;
        if (iF0 == 0) {
            iF0 = F0();
        }
        return (iF0 == 2 || iF0 == 4 || iF0 == 18) ? false : true;
    }

    @Override // p125z2.c
    public boolean G() throws IOException {
        int iF0 = this.f21890j;
        if (iF0 == 0) {
            iF0 = F0();
        }
        if (iF0 == 5) {
            this.f21890j = 0;
            int[] iArr = this.f21867d;
            int i5 = this.f21864a - 1;
            iArr[i5] = iArr[i5] + 1;
            return true;
        }
        if (iF0 == 6) {
            this.f21890j = 0;
            int[] iArr2 = this.f21867d;
            int i6 = this.f21864a - 1;
            iArr2[i6] = iArr2[i6] + 1;
            return false;
        }
        throw new a("Expected a boolean but was " + U() + " at path " + getPath());
    }

    @Override // p125z2.c
    public double O() throws IOException {
        int iF0 = this.f21890j;
        if (iF0 == 0) {
            iF0 = F0();
        }
        if (iF0 == 16) {
            this.f21890j = 0;
            int[] iArr = this.f21867d;
            int i5 = this.f21864a - 1;
            iArr[i5] = iArr[i5] + 1;
            return this.f21891k;
        }
        if (iF0 == 17) {
            this.f21893m = this.f21889i.Y0(this.f21892l);
        } else if (iF0 == 9) {
            this.f21893m = U0(f21884o);
        } else if (iF0 == 8) {
            this.f21893m = U0(f21883n);
        } else if (iF0 == 10) {
            this.f21893m = V0();
        } else if (iF0 != 11) {
            throw new a("Expected a double but was " + U() + " at path " + getPath());
        }
        this.f21890j = 11;
        try {
            double d5 = Double.parseDouble(this.f21893m);
            if (this.f21868e || !(Double.isNaN(d5) || Double.isInfinite(d5))) {
                this.f21893m = null;
                this.f21890j = 0;
                int[] iArr2 = this.f21867d;
                int i6 = this.f21864a - 1;
                iArr2[i6] = iArr2[i6] + 1;
                return d5;
            }
            throw new b("JSON forbids NaN and infinities: " + d5 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new a("Expected a double but was " + this.f21893m + " at path " + getPath());
        }
    }

    @Override // p125z2.c
    public int P() throws IOException {
        int iF0 = this.f21890j;
        if (iF0 == 0) {
            iF0 = F0();
        }
        if (iF0 == 16) {
            long j5 = this.f21891k;
            int i5 = (int) j5;
            if (j5 == i5) {
                this.f21890j = 0;
                int[] iArr = this.f21867d;
                int i6 = this.f21864a - 1;
                iArr[i6] = iArr[i6] + 1;
                return i5;
            }
            throw new a("Expected an int but was " + this.f21891k + " at path " + getPath());
        }
        if (iF0 == 17) {
            this.f21893m = this.f21889i.Y0(this.f21892l);
        } else if (iF0 == 9 || iF0 == 8) {
            String strU0 = iF0 == 9 ? U0(f21884o) : U0(f21883n);
            this.f21893m = strU0;
            try {
                int i7 = Integer.parseInt(strU0);
                this.f21890j = 0;
                int[] iArr2 = this.f21867d;
                int i8 = this.f21864a - 1;
                iArr2[i8] = iArr2[i8] + 1;
                return i7;
            } catch (NumberFormatException unused) {
            }
        } else if (iF0 != 11) {
            throw new a("Expected an int but was " + U() + " at path " + getPath());
        }
        this.f21890j = 11;
        try {
            double d5 = Double.parseDouble(this.f21893m);
            int i9 = (int) d5;
            if (i9 == d5) {
                this.f21893m = null;
                this.f21890j = 0;
                int[] iArr3 = this.f21867d;
                int i10 = this.f21864a - 1;
                iArr3[i10] = iArr3[i10] + 1;
                return i9;
            }
            throw new a("Expected an int but was " + this.f21893m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new a("Expected an int but was " + this.f21893m + " at path " + getPath());
        }
    }

    @Override // p125z2.c
    public String Q() throws IOException {
        String strU0;
        int iF0 = this.f21890j;
        if (iF0 == 0) {
            iF0 = F0();
        }
        if (iF0 == 14) {
            strU0 = V0();
        } else if (iF0 == 13) {
            strU0 = U0(f21884o);
        } else if (iF0 == 12) {
            strU0 = U0(f21883n);
        } else {
            if (iF0 != 15) {
                throw new a("Expected a name but was " + U() + " at path " + getPath());
            }
            strU0 = this.f21893m;
        }
        this.f21890j = 0;
        this.f21866c[this.f21864a - 1] = strU0;
        return strU0;
    }

    @Override // p125z2.c
    public String R() throws IOException {
        String strY0;
        int iF0 = this.f21890j;
        if (iF0 == 0) {
            iF0 = F0();
        }
        if (iF0 == 10) {
            strY0 = V0();
        } else if (iF0 == 9) {
            strY0 = U0(f21884o);
        } else if (iF0 == 8) {
            strY0 = U0(f21883n);
        } else if (iF0 == 11) {
            strY0 = this.f21893m;
            this.f21893m = null;
        } else if (iF0 == 16) {
            strY0 = Long.toString(this.f21891k);
        } else {
            if (iF0 != 17) {
                throw new a("Expected a string but was " + U() + " at path " + getPath());
            }
            strY0 = this.f21889i.Y0(this.f21892l);
        }
        this.f21890j = 0;
        int[] iArr = this.f21867d;
        int i5 = this.f21864a - 1;
        iArr[i5] = iArr[i5] + 1;
        return strY0;
    }

    @Override // p125z2.c
    public c.b U() throws IOException {
        int iF0 = this.f21890j;
        if (iF0 == 0) {
            iF0 = F0();
        }
        switch (iF0) {
            case 1:
                return c.b.BEGIN_OBJECT;
            case 2:
                return c.b.END_OBJECT;
            case 3:
                return c.b.BEGIN_ARRAY;
            case 4:
                return c.b.END_ARRAY;
            case 5:
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return c.b.BOOLEAN;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return c.b.NULL;
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
            case 11:
                return c.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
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

    @Override // p125z2.c
    public int Z(c.a aVar) throws IOException {
        int iF0 = this.f21890j;
        if (iF0 == 0) {
            iF0 = F0();
        }
        if (iF0 < 12 || iF0 > 15) {
            return -1;
        }
        if (iF0 == 15) {
            return K0(this.f21893m, aVar);
        }
        int iA = this.f21888h.A(aVar.f21871b);
        if (iA != -1) {
            this.f21890j = 0;
            this.f21866c[this.f21864a - 1] = aVar.f21870a[iA];
            return iA;
        }
        String str = this.f21866c[this.f21864a - 1];
        String strQ = Q();
        int iK0 = K0(strQ, aVar);
        if (iK0 == -1) {
            this.f21890j = 15;
            this.f21893m = strQ;
            this.f21866c[this.f21864a - 1] = str;
        }
        return iK0;
    }

    @Override // p125z2.c
    public void b0() throws IOException {
        if (this.f21869f) {
            throw new a("Cannot skip unexpected " + U() + " at " + getPath());
        }
        int iF0 = this.f21890j;
        if (iF0 == 0) {
            iF0 = F0();
        }
        if (iF0 == 14) {
            c1();
        } else if (iF0 == 13) {
            Z0(f21884o);
        } else if (iF0 == 12) {
            Z0(f21883n);
        } else if (iF0 != 15) {
            throw new a("Expected a name but was " + U() + " at path " + getPath());
        }
        this.f21890j = 0;
        this.f21866c[this.f21864a - 1] = "null";
    }

    @Override // p125z2.c
    public void c() throws IOException {
        int iF0 = this.f21890j;
        if (iF0 == 0) {
            iF0 = F0();
        }
        if (iF0 == 3) {
            Y(1);
            this.f21867d[this.f21864a - 1] = 0;
            this.f21890j = 0;
        } else {
            throw new a("Expected BEGIN_ARRAY but was " + U() + " at path " + getPath());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f21890j = 0;
        this.f21865b[0] = 8;
        this.f21864a = 1;
        this.f21889i.U();
        this.f21888h.close();
    }

    @Override // p125z2.c
    public void h() throws IOException {
        int iF0 = this.f21890j;
        if (iF0 == 0) {
            iF0 = F0();
        }
        if (iF0 == 1) {
            Y(3);
            this.f21890j = 0;
            return;
        }
        throw new a("Expected BEGIN_OBJECT but was " + U() + " at path " + getPath());
    }

    @Override // p125z2.c
    public void i() throws IOException {
        int iF0 = this.f21890j;
        if (iF0 == 0) {
            iF0 = F0();
        }
        if (iF0 != 4) {
            throw new a("Expected END_ARRAY but was " + U() + " at path " + getPath());
        }
        int i5 = this.f21864a;
        this.f21864a = i5 - 1;
        int[] iArr = this.f21867d;
        int i6 = i5 - 2;
        iArr[i6] = iArr[i6] + 1;
        this.f21890j = 0;
    }

    @Override // p125z2.c
    public void j0() throws IOException {
        if (this.f21869f) {
            throw new a("Cannot skip unexpected " + U() + " at " + getPath());
        }
        int i5 = 0;
        do {
            int iF0 = this.f21890j;
            if (iF0 == 0) {
                iF0 = F0();
            }
            if (iF0 == 3) {
                Y(1);
            } else {
                if (iF0 == 1) {
                    Y(3);
                } else if (iF0 == 4) {
                    i5--;
                    if (i5 < 0) {
                        throw new a("Expected a value but was " + U() + " at path " + getPath());
                    }
                    this.f21864a--;
                } else if (iF0 == 2) {
                    i5--;
                    if (i5 < 0) {
                        throw new a("Expected a value but was " + U() + " at path " + getPath());
                    }
                    this.f21864a--;
                } else if (iF0 == 14 || iF0 == 10) {
                    c1();
                } else if (iF0 == 9 || iF0 == 13) {
                    Z0(f21884o);
                } else if (iF0 == 8 || iF0 == 12) {
                    Z0(f21883n);
                } else if (iF0 == 17) {
                    this.f21889i.l(this.f21892l);
                } else if (iF0 == 18) {
                    throw new a("Expected a value but was " + U() + " at path " + getPath());
                }
                this.f21890j = 0;
            }
            i5++;
            this.f21890j = 0;
        } while (i5 != 0);
        int[] iArr = this.f21867d;
        int i6 = this.f21864a;
        int i7 = i6 - 1;
        iArr[i7] = iArr[i7] + 1;
        this.f21866c[i6 - 1] = "null";
    }

    @Override // p125z2.c
    public void k() throws IOException {
        int iF0 = this.f21890j;
        if (iF0 == 0) {
            iF0 = F0();
        }
        if (iF0 != 2) {
            throw new a("Expected END_OBJECT but was " + U() + " at path " + getPath());
        }
        int i5 = this.f21864a;
        int i6 = i5 - 1;
        this.f21864a = i6;
        this.f21866c[i6] = null;
        int[] iArr = this.f21867d;
        int i7 = i5 - 2;
        iArr[i7] = iArr[i7] + 1;
        this.f21890j = 0;
    }

    public String toString() {
        return "JsonReader(" + this.f21888h + ")";
    }
}
