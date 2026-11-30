package he;

import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.EOFException;
import java.io.IOException;
import okio.BufferedSource;
import okio.g;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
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
        O(6);
    }

    private void Y() throws IOException {
        if (!this.e) {
            throw X("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int a0() throws IOException {
        int[] iArr = this.b;
        int i = this.a;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iJ0 = j0(true);
            this.i.readByte();
            if (iJ0 != 44) {
                if (iJ0 != 59) {
                    if (iJ0 != 93) {
                        throw X("Unterminated array");
                    }
                    this.j = 4;
                    return 4;
                }
                Y();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5) {
                    int iJ1 = j0(true);
                    this.i.readByte();
                    if (iJ1 != 44) {
                        if (iJ1 != 59) {
                            if (iJ1 != 125) {
                                throw X("Unterminated object");
                            }
                            this.j = 2;
                            return 2;
                        }
                        Y();
                    }
                }
                int iJ2 = j0(true);
                if (iJ2 == 34) {
                    this.i.readByte();
                    this.j = 13;
                    return 13;
                }
                if (iJ2 == 39) {
                    this.i.readByte();
                    Y();
                    this.j = 12;
                    return 12;
                }
                if (iJ2 != 125) {
                    Y();
                    if (!i0((char) iJ2)) {
                        throw X("Expected name");
                    }
                    this.j = 14;
                    return 14;
                }
                if (i2 == 5) {
                    throw X("Expected name");
                }
                this.i.readByte();
                this.j = 2;
                return 2;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iJ3 = j0(true);
                this.i.readByte();
                if (iJ3 != 58) {
                    if (iJ3 != 61) {
                        throw X("Expected ':'");
                    }
                    Y();
                    if (this.h.request(1L) && this.i.M(0L) == 62) {
                        this.i.readByte();
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (j0(false) == -1) {
                    this.j = 18;
                    return 18;
                }
                Y();
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iJ4 = j0(true);
        if (iJ4 == 34) {
            this.i.readByte();
            this.j = 9;
            return 9;
        }
        if (iJ4 == 39) {
            Y();
            this.i.readByte();
            this.j = 8;
            return 8;
        }
        if (iJ4 != 44 && iJ4 != 59) {
            if (iJ4 == 91) {
                this.i.readByte();
                this.j = 3;
                return 3;
            }
            if (iJ4 != 93) {
                if (iJ4 == 123) {
                    this.i.readByte();
                    this.j = 1;
                    return 1;
                }
                int iN0 = n0();
                if (iN0 != 0) {
                    return iN0;
                }
                int iO0 = o0();
                if (iO0 != 0) {
                    return iO0;
                }
                if (!i0(this.i.M(0L))) {
                    throw X("Expected value");
                }
                Y();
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
            throw X("Unexpected value");
        }
        Y();
        this.j = 7;
        return 7;
    }

    private int f0(String str, c.a aVar) {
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

    private boolean i0(int i) throws IOException {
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
        Y();
        return false;
    }

    private int j0(boolean z) throws IOException {
        byte bM;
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
                bM = this.i.M(i);
                if (bM == 10 || bM == 32 || bM == 13 || bM == 9) {
                    i = i2;
                }
            }
            this.i.skip(i);
            if (bM == 47) {
                if (this.h.request(2L)) {
                    Y();
                    byte bM2 = this.i.M(1L);
                    if (bM2 == 42) {
                        this.i.readByte();
                        this.i.readByte();
                        if (!w0()) {
                            throw X("Unterminated comment");
                        }
                    } else if (bM2 == 47) {
                        this.i.readByte();
                        this.i.readByte();
                        y0();
                    }
                }
                return bM;
            }
            if (bM != 35) {
                return bM;
            }
            Y();
            y0();
        }
    }

    private String l0(g gVar) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jV = this.h.v(gVar);
            if (jV == -1) {
                throw X("Unterminated string");
            }
            if (this.i.M(jV) != 92) {
                if (sb2 == null) {
                    String strJ = this.i.J(jV);
                    this.i.readByte();
                    return strJ;
                }
                sb2.append(this.i.J(jV));
                this.i.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.i.J(jV));
            this.i.readByte();
            sb2.append(q0());
        }
    }

    private String m0() throws IOException {
        long jV = this.h.v(p);
        okio.e eVar = this.i;
        return jV != -1 ? eVar.J(jV) : eVar.o0();
    }

    private int n0() throws IOException {
        String str;
        String str2;
        int i;
        byte bM = this.i.M(0L);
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
            if (!this.h.request(i3)) {
                return 0;
            }
            char cM = this.i.M(i2);
            if (cM != str.charAt(i2) && cM != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.h.request(length + 1) && i0(this.i.M(length))) {
            return 0;
        }
        this.i.skip(length);
        this.j = i;
        return i;
    }

    private int o0() throws IOException {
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
            byte bM = this.i.M(i2);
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
                            if (!i0(bM)) {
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

    private char q0() throws IOException {
        int i;
        if (!this.h.request(1L)) {
            throw X("Unterminated escape sequence");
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
            throw X("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.h.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte bM = this.i.M(i2);
            char c2 = (char) (c << 4);
            if (bM >= 48 && bM <= 57) {
                i = bM - 48;
            } else if (bM >= 97 && bM <= 102) {
                i = bM - 87;
            } else {
                if (bM < 65 || bM > 70) {
                    throw X("\\u" + this.i.J(4L));
                }
                i = bM - 55;
            }
            c = (char) (c2 + i);
        }
        this.i.skip(4L);
        return c;
    }

    private void t0(g gVar) throws IOException {
        while (true) {
            long jV = this.h.v(gVar);
            if (jV == -1) {
                throw X("Unterminated string");
            }
            if (this.i.M(jV) != 92) {
                this.i.skip(jV + 1);
                return;
            } else {
                this.i.skip(jV + 1);
                q0();
            }
        }
    }

    private boolean w0() throws IOException {
        BufferedSource bufferedSource = this.h;
        g gVar = r;
        long jT = bufferedSource.t(gVar);
        boolean z = jT != -1;
        okio.e eVar = this.i;
        eVar.skip(z ? jT + ((long) gVar.size()) : eVar.size());
        return z;
    }

    private void y0() throws IOException {
        long jV = this.h.v(q);
        okio.e eVar = this.i;
        eVar.skip(jV != -1 ? jV + 1 : eVar.size());
    }

    private void z0() throws IOException {
        long jV = this.h.v(p);
        okio.e eVar = this.i;
        if (jV == -1) {
            jV = eVar.size();
        }
        eVar.skip(jV);
    }

    @Override // he.c
    public String A() throws IOException {
        String strL0;
        int iA0 = this.j;
        if (iA0 == 0) {
            iA0 = a0();
        }
        if (iA0 == 14) {
            strL0 = m0();
        } else if (iA0 == 13) {
            strL0 = l0(o);
        } else if (iA0 == 12) {
            strL0 = l0(n);
        } else {
            if (iA0 != 15) {
                throw new a("Expected a name but was " + M() + " at path " + getPath());
            }
            strL0 = this.m;
        }
        this.j = 0;
        this.c[this.a - 1] = strL0;
        return strL0;
    }

    @Override // he.c
    public String B() throws IOException {
        String strJ;
        int iA0 = this.j;
        if (iA0 == 0) {
            iA0 = a0();
        }
        if (iA0 == 10) {
            strJ = m0();
        } else if (iA0 == 9) {
            strJ = l0(o);
        } else if (iA0 == 8) {
            strJ = l0(n);
        } else if (iA0 == 11) {
            strJ = this.m;
            this.m = null;
        } else if (iA0 == 16) {
            strJ = Long.toString(this.k);
        } else {
            if (iA0 != 17) {
                throw new a("Expected a string but was " + M() + " at path " + getPath());
            }
            strJ = this.i.J(this.l);
        }
        this.j = 0;
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return strJ;
    }

    @Override // he.c
    public c.b M() throws IOException {
        int iA0 = this.j;
        if (iA0 == 0) {
            iA0 = a0();
        }
        switch (iA0) {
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

    @Override // he.c
    public int S(c.a aVar) throws IOException {
        int iA0 = this.j;
        if (iA0 == 0) {
            iA0 = a0();
        }
        if (iA0 < 12 || iA0 > 15) {
            return -1;
        }
        if (iA0 == 15) {
            return f0(this.m, aVar);
        }
        int iJ2 = this.h.j2(aVar.b);
        if (iJ2 != -1) {
            this.j = 0;
            this.c[this.a - 1] = aVar.a[iJ2];
            return iJ2;
        }
        String str = this.c[this.a - 1];
        String strA = A();
        int iF0 = f0(strA, aVar);
        if (iF0 == -1) {
            this.j = 15;
            this.m = strA;
            this.c[this.a - 1] = str;
        }
        return iF0;
    }

    @Override // he.c
    public void T() throws IOException {
        if (this.f) {
            throw new a("Cannot skip unexpected " + M() + " at " + getPath());
        }
        int iA0 = this.j;
        if (iA0 == 0) {
            iA0 = a0();
        }
        if (iA0 == 14) {
            z0();
        } else if (iA0 == 13) {
            t0(o);
        } else if (iA0 == 12) {
            t0(n);
        } else if (iA0 != 15) {
            throw new a("Expected a name but was " + M() + " at path " + getPath());
        }
        this.j = 0;
        this.c[this.a - 1] = "null";
    }

    @Override // he.c
    public void V() throws IOException {
        if (this.f) {
            throw new a("Cannot skip unexpected " + M() + " at " + getPath());
        }
        int i = 0;
        do {
            int iA0 = this.j;
            if (iA0 == 0) {
                iA0 = a0();
            }
            if (iA0 == 3) {
                O(1);
            } else {
                if (iA0 == 1) {
                    O(3);
                } else if (iA0 == 4) {
                    i--;
                    if (i < 0) {
                        throw new a("Expected a value but was " + M() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iA0 == 2) {
                    i--;
                    if (i < 0) {
                        throw new a("Expected a value but was " + M() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iA0 == 14 || iA0 == 10) {
                    z0();
                } else if (iA0 == 9 || iA0 == 13) {
                    t0(o);
                } else if (iA0 == 8 || iA0 == 12) {
                    t0(n);
                } else if (iA0 == 17) {
                    this.i.skip(this.l);
                } else if (iA0 == 18) {
                    throw new a("Expected a value but was " + M() + " at path " + getPath());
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

    @Override // he.c
    public void b() throws IOException {
        int iA0 = this.j;
        if (iA0 == 0) {
            iA0 = a0();
        }
        if (iA0 == 3) {
            O(1);
            this.d[this.a - 1] = 0;
            this.j = 0;
        } else {
            throw new a("Expected BEGIN_ARRAY but was " + M() + " at path " + getPath());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.j = 0;
        this.b[0] = 8;
        this.a = 1;
        this.i.a();
        this.h.close();
    }

    @Override // he.c
    public void f() throws IOException {
        int iA0 = this.j;
        if (iA0 == 0) {
            iA0 = a0();
        }
        if (iA0 == 1) {
            O(3);
            this.j = 0;
            return;
        }
        throw new a("Expected BEGIN_OBJECT but was " + M() + " at path " + getPath());
    }

    @Override // he.c
    public void i() throws IOException {
        int iA0 = this.j;
        if (iA0 == 0) {
            iA0 = a0();
        }
        if (iA0 != 4) {
            throw new a("Expected END_ARRAY but was " + M() + " at path " + getPath());
        }
        int i = this.a;
        this.a = i - 1;
        int[] iArr = this.d;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.j = 0;
    }

    @Override // he.c
    public void k() throws IOException {
        int iA0 = this.j;
        if (iA0 == 0) {
            iA0 = a0();
        }
        if (iA0 != 2) {
            throw new a("Expected END_OBJECT but was " + M() + " at path " + getPath());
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

    @Override // he.c
    public boolean l() throws IOException {
        int iA0 = this.j;
        if (iA0 == 0) {
            iA0 = a0();
        }
        return (iA0 == 2 || iA0 == 4 || iA0 == 18) ? false : true;
    }

    @Override // he.c
    public boolean q() throws IOException {
        int iA0 = this.j;
        if (iA0 == 0) {
            iA0 = a0();
        }
        if (iA0 == 5) {
            this.j = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iA0 == 6) {
            this.j = 0;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new a("Expected a boolean but was " + M() + " at path " + getPath());
    }

    @Override // he.c
    public double s() throws IOException {
        int iA0 = this.j;
        if (iA0 == 0) {
            iA0 = a0();
        }
        if (iA0 == 16) {
            this.j = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.k;
        }
        if (iA0 == 17) {
            this.m = this.i.J(this.l);
        } else if (iA0 == 9) {
            this.m = l0(o);
        } else if (iA0 == 8) {
            this.m = l0(n);
        } else if (iA0 == 10) {
            this.m = m0();
        } else if (iA0 != 11) {
            throw new a("Expected a double but was " + M() + " at path " + getPath());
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

    public String toString() {
        return "JsonReader(" + this.h + ")";
    }

    @Override // he.c
    public int y() throws IOException {
        int iA0 = this.j;
        if (iA0 == 0) {
            iA0 = a0();
        }
        if (iA0 == 16) {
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
        if (iA0 == 17) {
            this.m = this.i.J(this.l);
        } else if (iA0 == 9 || iA0 == 8) {
            String strL0 = iA0 == 9 ? l0(o) : l0(n);
            this.m = strL0;
            try {
                int i3 = Integer.parseInt(strL0);
                this.j = 0;
                int[] iArr2 = this.d;
                int i4 = this.a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iA0 != 11) {
            throw new a("Expected an int but was " + M() + " at path " + getPath());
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
}
