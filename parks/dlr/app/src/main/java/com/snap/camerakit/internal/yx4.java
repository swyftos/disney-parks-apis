package com.snap.camerakit.internal;

import io.jsonwebtoken.JwtParser;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class yx4 implements Closeable {
    public final Reader a;
    public long i;
    public int j;
    public String k;
    public int[] l;
    public String[] n;
    public int[] o;
    public boolean b = false;
    public final char[] c = new char[1024];
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int m = 1;

    static {
        zn4.a = new zn4();
    }

    public yx4(Reader reader) {
        int[] iArr = new int[32];
        this.l = iArr;
        iArr[0] = 6;
        this.n = new String[32];
        this.o = new int[32];
        this.a = reader;
    }

    public final String A0() throws IOException {
        String strK;
        int iC0 = this.h;
        if (iC0 == 0) {
            iC0 = c0();
        }
        if (iC0 == 14) {
            strK = n();
        } else if (iC0 == 12) {
            strK = K('\'');
        } else {
            if (iC0 != 13) {
                throw new IllegalStateException("Expected a name but was " + q() + o0());
            }
            strK = K('\"');
        }
        this.h = 0;
        this.n[this.m - 1] = strK;
        return strK;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x009b. Please report as an issue. */
    public final void D() throws IOException {
        int i = 0;
        do {
            int iC0 = this.h;
            if (iC0 == 0) {
                iC0 = c0();
            }
            if (iC0 == 3) {
                V(1);
            } else {
                if (iC0 == 1) {
                    V(3);
                } else if (iC0 == 4 || iC0 == 2) {
                    this.m--;
                    i--;
                } else if (iC0 == 14 || iC0 == 10) {
                    while (true) {
                        int i2 = 0;
                        while (true) {
                            int i3 = this.d + i2;
                            if (i3 < this.e) {
                                char c = this.c[i3];
                                if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                                    if (c != '#') {
                                        if (c != ',') {
                                            if (c != '/' && c != '=') {
                                                if (c != '{' && c != '}' && c != ':') {
                                                    if (c != ';') {
                                                        switch (c) {
                                                            case '[':
                                                            case ']':
                                                                break;
                                                            case '\\':
                                                                break;
                                                            default:
                                                                i2++;
                                                                break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    b0();
                                }
                                this.d += i2;
                            } else {
                                this.d = i3;
                                if (!O(1)) {
                                }
                            }
                        }
                    }
                } else if (iC0 == 8 || iC0 == 12) {
                    Q('\'');
                } else if (iC0 == 9 || iC0 == 13) {
                    Q('\"');
                } else if (iC0 == 16) {
                    this.d += this.j;
                }
                this.h = 0;
            }
            i++;
            this.h = 0;
        } while (i != 0);
        int[] iArr = this.o;
        int i4 = this.m - 1;
        iArr[i4] = iArr[i4] + 1;
        this.n[i4] = "null";
    }

    public final int H(boolean z) throws IOException {
        char[] cArr = this.c;
        int i = this.d;
        int i2 = this.e;
        while (true) {
            if (i == i2) {
                this.d = i;
                if (!O(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + o0());
                }
                i = this.d;
                i2 = this.e;
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.f++;
                this.g = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.d = i3;
                    if (i3 == i2) {
                        this.d = i;
                        boolean zO = O(2);
                        this.d++;
                        if (!zO) {
                        }
                        return c;
                    }
                    b0();
                    int i4 = this.d;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.d = i4 + 1;
                        while (true) {
                            if (this.d + 2 > this.e && !O(2)) {
                                W("Unterminated comment");
                                throw null;
                            }
                            char[] cArr2 = this.c;
                            int i5 = this.d;
                            if (cArr2[i5] != '\n') {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= 2) {
                                        i = this.d + 2;
                                        i2 = this.e;
                                        break;
                                    }
                                    if (this.c[this.d + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                this.f++;
                                this.g = i5 + 1;
                            }
                            this.d++;
                        }
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.d = i4 + 1;
                        w();
                        i = this.d;
                        i2 = this.e;
                    }
                } else {
                    if (c != '#') {
                        this.d = i3;
                        return c;
                    }
                    this.d = i3;
                    b0();
                    w();
                    i = this.d;
                    i2 = this.e;
                }
            }
            i = i3;
        }
    }

    public final void J0() throws IOException {
        int iC0 = this.h;
        if (iC0 == 0) {
            iC0 = c0();
        }
        if (iC0 != 7) {
            throw new IllegalStateException("Expected null but was " + q() + o0());
        }
        this.h = 0;
        int[] iArr = this.o;
        int i = this.m - 1;
        iArr[i] = iArr[i] + 1;
    }

    public final String K(char c) throws jt4 {
        char[] cArr = this.c;
        StringBuilder sb = null;
        do {
            int i = this.d;
            int i2 = this.e;
            int i3 = i;
            while (i < i2) {
                int i4 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.d = i4;
                    int i5 = (i4 - i3) - 1;
                    if (sb == null) {
                        return new String(cArr, i3, i5);
                    }
                    sb.append(cArr, i3, i5);
                    return sb.toString();
                }
                if (c2 == '\\') {
                    this.d = i4;
                    int i6 = i4 - i3;
                    int i7 = i6 - 1;
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i6 * 2, 16));
                    }
                    sb.append(cArr, i3, i7);
                    sb.append(u());
                    i3 = this.d;
                    i2 = this.e;
                    i = i3;
                } else {
                    if (c2 == '\n') {
                        this.f++;
                        this.g = i4;
                    }
                    i = i4;
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i - i3) * 2, 16));
            }
            sb.append(cArr, i3, i - i3);
            this.d = i;
        } while (O(1));
        W("Unterminated string");
        throw null;
    }

    public final boolean O(int i) throws IOException {
        int i2;
        int i3;
        char[] cArr = this.c;
        int i4 = this.g;
        int i5 = this.d;
        this.g = i4 - i5;
        int i6 = this.e;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.e = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.e = 0;
        }
        this.d = 0;
        do {
            Reader reader = this.a;
            int i8 = this.e;
            int i9 = reader.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.e + i9;
            this.e = i2;
            if (this.f == 0 && (i3 = this.g) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.d++;
                this.g = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public final void P() throws IOException {
        int iC0 = this.h;
        if (iC0 == 0) {
            iC0 = c0();
        }
        if (iC0 == 3) {
            V(1);
            this.o[this.m - 1] = 0;
            this.h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + q() + o0());
        }
    }

    public final void Q(char c) throws jt4 {
        char[] cArr = this.c;
        do {
            int i = this.d;
            int i2 = this.e;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.d = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.d = i3;
                    u();
                    i = this.d;
                    i2 = this.e;
                } else {
                    if (c2 == '\n') {
                        this.f++;
                        this.g = i3;
                    }
                    i = i3;
                }
            }
            this.d = i;
        } while (O(1));
        W("Unterminated string");
        throw null;
    }

    public final void V(int i) {
        int i2 = this.m;
        int[] iArr = this.l;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.l = Arrays.copyOf(iArr, i3);
            this.o = Arrays.copyOf(this.o, i3);
            this.n = (String[]) Arrays.copyOf(this.n, i3);
        }
        int[] iArr2 = this.l;
        int i4 = this.m;
        this.m = i4 + 1;
        iArr2[i4] = i;
    }

    public final void W(String str) throws jt4 {
        throw new jt4(str + o0());
    }

    public final void Y() throws IOException {
        int iC0 = this.h;
        if (iC0 == 0) {
            iC0 = c0();
        }
        if (iC0 == 1) {
            V(3);
            this.h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + q() + o0());
        }
    }

    public final String b() throws IOException {
        String str;
        int iC0 = this.h;
        if (iC0 == 0) {
            iC0 = c0();
        }
        if (iC0 == 10) {
            str = n();
        } else if (iC0 == 8) {
            str = K('\'');
        } else if (iC0 == 9) {
            str = K('\"');
        } else if (iC0 == 11) {
            str = this.k;
            this.k = null;
        } else if (iC0 == 15) {
            str = Long.toString(this.i);
        } else {
            if (iC0 != 16) {
                throw new IllegalStateException("Expected a string but was " + q() + o0());
            }
            str = new String(this.c, this.d, this.j);
            this.d += this.j;
        }
        this.h = 0;
        int[] iArr = this.o;
        int i = this.m - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    public final void b0() throws jt4 {
        if (this.b) {
            return;
        }
        W("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:135:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:145:0x01db A[PHI: r2 r4
  0x01db: PHI (r2v54 int) = (r2v53 int), (r2v75 int) binds: [B:137:0x01c6, B:144:0x01d7] A[DONT_GENERATE, DONT_INLINE]
  0x01db: PHI (r4v7 int) = (r4v6 int), (r4v14 int) binds: [B:137:0x01c6, B:144:0x01d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:147:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:210:0x0280  */
    /* JADX WARN: Code duplicated, block: B:211:0x0283 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x0285 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:223:0x02a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:238:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:240:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:243:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:249:0x02e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:250:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:252:0x02f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:261:0x0305  */
    /* JADX WARN: Code duplicated, block: B:262:0x0307  */
    /* JADX WARN: Code duplicated, block: B:264:0x030b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:275:0x0324  */
    /* JADX WARN: Code duplicated, block: B:286:0x033c  */
    /* JADX WARN: Code duplicated, block: B:294:0x0354  */
    /* JADX WARN: Code duplicated, block: B:296:0x035e  */
    /* JADX WARN: Code duplicated, block: B:342:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:355:0x02e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x02e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    public final int c0() throws IOException {
        int iH;
        int iH2;
        int i;
        String str;
        String str2;
        int i2;
        char c;
        char c2;
        char[] cArr;
        int i3;
        int i4;
        char c3;
        int i5;
        char c4;
        int i6;
        char c5;
        int i7;
        char c6;
        int[] iArr = this.l;
        boolean z = true;
        int i8 = this.m - 1;
        int i9 = iArr[i8];
        if (i9 == 1) {
            iArr[i8] = 2;
        } else if (i9 == 2) {
            int iH3 = H(true);
            if (iH3 != 44) {
                if (iH3 != 59) {
                    if (iH3 == 93) {
                        this.h = 4;
                        return 4;
                    }
                    W("Unterminated array");
                    throw null;
                }
                b0();
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i8] = 4;
                if (i9 == 5 && (iH = H(true)) != 44) {
                    if (iH != 59) {
                        if (iH == 125) {
                            this.h = 2;
                            return 2;
                        }
                        W("Unterminated object");
                        throw null;
                    }
                    b0();
                }
                int iH4 = H(true);
                if (iH4 == 34) {
                    this.h = 13;
                    return 13;
                }
                if (iH4 == 39) {
                    b0();
                    this.h = 12;
                    return 12;
                }
                if (iH4 == 125) {
                    if (i9 != 5) {
                        this.h = 2;
                        return 2;
                    }
                    W("Expected name");
                    throw null;
                }
                b0();
                this.d--;
                char c7 = (char) iH4;
                if (c7 != '\t' && c7 != '\n' && c7 != '\f' && c7 != '\r' && c7 != ' ') {
                    if (c7 == '#') {
                        b0();
                    } else if (c7 != ',') {
                        if (c7 == '/' || c7 == '=') {
                            b0();
                        } else if (c7 != '{' && c7 != '}' && c7 != ':') {
                            if (c7 != ';') {
                                switch (c7) {
                                    case '[':
                                    case ']':
                                        break;
                                    case '\\':
                                        b0();
                                        break;
                                    default:
                                        this.h = 14;
                                        return 14;
                                }
                            } else {
                                b0();
                            }
                        }
                    }
                }
                W("Expected name");
                throw null;
            }
            if (i9 != 4) {
                if (i9 == 6) {
                    if (this.b) {
                        H(true);
                        int i10 = this.d;
                        int i11 = i10 - 1;
                        this.d = i11;
                        if (i10 + 4 <= this.e || O(5)) {
                            char[] cArr2 = this.c;
                            if (cArr2[i11] == ')' && cArr2[i10] == ']' && cArr2[i10 + 1] == '}' && cArr2[i10 + 2] == '\'' && cArr2[i10 + 3] == '\n') {
                                this.d += 5;
                            }
                        }
                    }
                    this.l[this.m - 1] = 7;
                } else if (i9 == 7) {
                    if (H(false) == -1) {
                        this.h = 17;
                        return 17;
                    }
                    b0();
                    this.d--;
                } else if (i9 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                iH2 = H(true);
                if (iH2 != 34) {
                    this.h = 9;
                    return 9;
                }
                if (iH2 != 39) {
                    b0();
                    this.h = 8;
                    return 8;
                }
                if (iH2 != 44 || iH2 == 59) {
                    i = 1;
                } else {
                    if (iH2 == 91) {
                        this.h = 3;
                        return 3;
                    }
                    if (iH2 != 93) {
                        if (iH2 == 123) {
                            this.h = 1;
                            return 1;
                        }
                        int i12 = this.d - 1;
                        this.d = i12;
                        char c8 = this.c[i12];
                        if (c8 == 't' || c8 == 'T') {
                            str = "true";
                            str2 = "TRUE";
                            i2 = 5;
                        } else {
                            if (c8 != 'f' && c8 != 'F') {
                                if (c8 == 'n' || c8 == 'N') {
                                    str = "null";
                                    str2 = "NULL";
                                    i2 = 7;
                                } else {
                                    i2 = 0;
                                }
                                if (i2 != 0) {
                                    return i2;
                                }
                                cArr = this.c;
                                i3 = this.d;
                                i4 = this.e;
                                long j = 0;
                                boolean z2 = true;
                                c3 = 0;
                                i5 = 0;
                                boolean z3 = false;
                                while (true) {
                                    if (i3 + i5 != i4) {
                                        c4 = cArr[i3 + i5];
                                        if (c4 != '+') {
                                            if (c4 != 'E' || c4 == 'e') {
                                                i6 = i4;
                                                if (c3 != 2 || c3 == 4) {
                                                    c3 = 5;
                                                    i5++;
                                                    i4 = i6;
                                                    z = true;
                                                }
                                            } else if (c4 == '-') {
                                                i6 = i4;
                                                c5 = 6;
                                                if (c3 == 0) {
                                                    c3 = 1;
                                                    z3 = true;
                                                } else {
                                                    if (c3 != 5) {
                                                    }
                                                    c3 = c5;
                                                }
                                                i5++;
                                                i4 = i6;
                                                z = true;
                                            } else if (c4 == '.') {
                                                i6 = i4;
                                                if (c3 == 2) {
                                                    c3 = 3;
                                                    i5++;
                                                    i4 = i6;
                                                    z = true;
                                                }
                                            } else if (c4 >= '0' && c4 <= '9') {
                                                if (c3 == z || c3 == 0) {
                                                    i6 = i4;
                                                    j = -(c4 - '0');
                                                    c3 = 2;
                                                } else if (c3 != 2) {
                                                    i6 = i4;
                                                    if (c3 == 3) {
                                                        c3 = 4;
                                                    } else if (c3 == 5 || c3 == 6) {
                                                        c3 = 7;
                                                    }
                                                } else if (j != 0) {
                                                    i6 = i4;
                                                    long j2 = (10 * j) - ((long) (c4 - '0'));
                                                    z2 &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                                    j = j2;
                                                }
                                                i5++;
                                                i4 = i6;
                                                z = true;
                                            } else if (c4 == '\t' || c4 == '\n' || c4 == '\f' || c4 == '\r' || c4 == ' ') {
                                                if (c3 != 2 && z2 && ((j != Long.MIN_VALUE || z3) && !(j == 0 && z3))) {
                                                    if (!z3) {
                                                        j = -j;
                                                    }
                                                    this.i = j;
                                                    this.d += i5;
                                                    i7 = 15;
                                                    this.h = 15;
                                                } else if (c3 != 2 || c3 == 4 || c3 == 7) {
                                                    this.j = i5;
                                                    i7 = 16;
                                                    this.h = 16;
                                                }
                                            } else if (c4 == '#') {
                                                b0();
                                                if (c3 != 2) {
                                                    if (c3 != 2) {
                                                    }
                                                    this.j = i5;
                                                    i7 = 16;
                                                    this.h = 16;
                                                } else {
                                                    if (c3 != 2) {
                                                    }
                                                    this.j = i5;
                                                    i7 = 16;
                                                    this.h = 16;
                                                }
                                            } else if (c4 == ',') {
                                                if (c3 != 2) {
                                                    if (c3 != 2) {
                                                    }
                                                    this.j = i5;
                                                    i7 = 16;
                                                    this.h = 16;
                                                } else {
                                                    if (c3 != 2) {
                                                    }
                                                    this.j = i5;
                                                    i7 = 16;
                                                    this.h = 16;
                                                }
                                            } else if (c4 == '/' || c4 == '=') {
                                                b0();
                                                if (c3 != 2) {
                                                    if (c3 != 2) {
                                                    }
                                                    this.j = i5;
                                                    i7 = 16;
                                                    this.h = 16;
                                                } else {
                                                    if (c3 != 2) {
                                                    }
                                                    this.j = i5;
                                                    i7 = 16;
                                                    this.h = 16;
                                                }
                                            } else if (c4 == '{' || c4 == '}' || c4 == ':') {
                                                if (c3 != 2) {
                                                    if (c3 != 2) {
                                                    }
                                                    this.j = i5;
                                                    i7 = 16;
                                                    this.h = 16;
                                                } else {
                                                    if (c3 != 2) {
                                                    }
                                                    this.j = i5;
                                                    i7 = 16;
                                                    this.h = 16;
                                                }
                                            } else if (c4 != ';') {
                                                switch (c4) {
                                                    case '\\':
                                                        b0();
                                                    case '[':
                                                    case ']':
                                                        if (c3 != 2) {
                                                            if (c3 != 2) {
                                                            }
                                                            this.j = i5;
                                                            i7 = 16;
                                                            this.h = 16;
                                                            break;
                                                        } else {
                                                            if (c3 != 2) {
                                                            }
                                                            this.j = i5;
                                                            i7 = 16;
                                                            this.h = 16;
                                                            break;
                                                        }
                                                    default:
                                                        i7 = 0;
                                                        break;
                                                }
                                            } else {
                                                b0();
                                                if (c3 != 2) {
                                                    if (c3 != 2) {
                                                    }
                                                    this.j = i5;
                                                    i7 = 16;
                                                    this.h = 16;
                                                } else {
                                                    if (c3 != 2) {
                                                    }
                                                    this.j = i5;
                                                    i7 = 16;
                                                    this.h = 16;
                                                }
                                            }
                                            if (i7 != 0) {
                                                return i7;
                                            }
                                            c6 = this.c[this.d];
                                            if (c6 != '\t' && c6 != '\n' && c6 != '\f' && c6 != '\r' && c6 != ' ') {
                                                if (c6 == '#') {
                                                    b0();
                                                } else if (c6 != ',') {
                                                    if (c6 != '/' || c6 == '=') {
                                                        b0();
                                                    } else if (c6 != '{' && c6 != '}' && c6 != ':') {
                                                        if (c6 != ';') {
                                                            switch (c6) {
                                                                case '[':
                                                                case ']':
                                                                    break;
                                                                case '\\':
                                                                    b0();
                                                                    break;
                                                                default:
                                                                    b0();
                                                                    this.h = 10;
                                                                    return 10;
                                                            }
                                                        } else {
                                                            b0();
                                                        }
                                                    }
                                                }
                                            }
                                            W("Expected value");
                                            throw null;
                                        }
                                        i6 = i4;
                                        c5 = 6;
                                        if (c3 != 5) {
                                        }
                                        c3 = c5;
                                        i5++;
                                        i4 = i6;
                                        z = true;
                                    } else if (i5 != cArr.length) {
                                        if (!O(i5 + 1)) {
                                            i3 = this.d;
                                            i4 = this.e;
                                            c4 = cArr[i3 + i5];
                                            if (c4 != '+') {
                                                if (c4 != 'E') {
                                                    i6 = i4;
                                                    if (c3 != 2) {
                                                    }
                                                    c3 = 5;
                                                    i5++;
                                                    i4 = i6;
                                                    z = true;
                                                } else {
                                                    i6 = i4;
                                                    if (c3 != 2) {
                                                    }
                                                    c3 = 5;
                                                    i5++;
                                                    i4 = i6;
                                                    z = true;
                                                }
                                                if (i7 != 0) {
                                                    return i7;
                                                }
                                                c6 = this.c[this.d];
                                                if (c6 != '\t') {
                                                    if (c6 == '#') {
                                                        b0();
                                                    } else if (c6 != ',') {
                                                        if (c6 != '/') {
                                                            b0();
                                                        } else {
                                                            b0();
                                                        }
                                                    }
                                                }
                                                W("Expected value");
                                                throw null;
                                            }
                                            i6 = i4;
                                            c5 = 6;
                                            if (c3 != 5) {
                                            }
                                            c3 = c5;
                                            i5++;
                                            i4 = i6;
                                            z = true;
                                        }
                                        if (c3 != 2) {
                                            if (c3 != 2) {
                                            }
                                            this.j = i5;
                                            i7 = 16;
                                            this.h = 16;
                                        } else {
                                            if (c3 != 2) {
                                            }
                                            this.j = i5;
                                            i7 = 16;
                                            this.h = 16;
                                        }
                                        if (i7 != 0) {
                                            return i7;
                                        }
                                        c6 = this.c[this.d];
                                        if (c6 != '\t') {
                                            if (c6 == '#') {
                                                b0();
                                            } else if (c6 != ',') {
                                                if (c6 != '/') {
                                                    b0();
                                                } else {
                                                    b0();
                                                }
                                            }
                                        }
                                        W("Expected value");
                                        throw null;
                                    }
                                    i7 = 0;
                                    if (i7 != 0) {
                                        return i7;
                                    }
                                    c6 = this.c[this.d];
                                    if (c6 != '\t') {
                                        if (c6 == '#') {
                                            b0();
                                        } else if (c6 != ',') {
                                            if (c6 != '/') {
                                                b0();
                                            } else {
                                                b0();
                                            }
                                        }
                                    }
                                    W("Expected value");
                                    throw null;
                                }
                            }
                            str = "false";
                            str2 = "FALSE";
                            i2 = 6;
                        }
                        int length = str.length();
                        int i13 = 1;
                        while (true) {
                            if (i13 >= length) {
                                if ((this.d + length < this.e || O(length + 1)) && (c = this.c[this.d + length]) != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                                    if (c == '#') {
                                        b0();
                                    } else if (c != ',') {
                                        if (c == '/' || c == '=') {
                                            b0();
                                        } else if (c != '{' && c != '}' && c != ':') {
                                            if (c != ';') {
                                                switch (c) {
                                                    case '\\':
                                                        b0();
                                                    case '[':
                                                    case ']':
                                                        this.d += length;
                                                        this.h = i2;
                                                        break;
                                                }
                                            } else {
                                                b0();
                                            }
                                        }
                                    }
                                }
                                this.d += length;
                                this.h = i2;
                            } else if ((this.d + i13 < this.e || O(i13 + 1)) && ((c2 = this.c[this.d + i13]) == str.charAt(i13) || c2 == str2.charAt(i13))) {
                                i13++;
                            }
                            i2 = 0;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        cArr = this.c;
                        i3 = this.d;
                        i4 = this.e;
                        long j3 = 0;
                        boolean z4 = true;
                        c3 = 0;
                        i5 = 0;
                        boolean z5 = false;
                        while (true) {
                            if (i3 + i5 != i4) {
                                c4 = cArr[i3 + i5];
                                if (c4 != '+') {
                                    if (c4 != 'E') {
                                        i6 = i4;
                                        if (c3 != 2) {
                                        }
                                        c3 = 5;
                                        i5++;
                                        i4 = i6;
                                        z = true;
                                    } else {
                                        i6 = i4;
                                        if (c3 != 2) {
                                        }
                                        c3 = 5;
                                        i5++;
                                        i4 = i6;
                                        z = true;
                                    }
                                    if (i7 != 0) {
                                        return i7;
                                    }
                                    c6 = this.c[this.d];
                                    if (c6 != '\t') {
                                        if (c6 == '#') {
                                            b0();
                                        } else if (c6 != ',') {
                                            if (c6 != '/') {
                                                b0();
                                            } else {
                                                b0();
                                            }
                                        }
                                    }
                                    W("Expected value");
                                    throw null;
                                }
                                i6 = i4;
                                c5 = 6;
                                if (c3 != 5) {
                                }
                                c3 = c5;
                                i5++;
                                i4 = i6;
                                z = true;
                            } else if (i5 != cArr.length) {
                                if (!O(i5 + 1)) {
                                    i3 = this.d;
                                    i4 = this.e;
                                    c4 = cArr[i3 + i5];
                                    if (c4 != '+') {
                                        if (c4 != 'E') {
                                            i6 = i4;
                                            if (c3 != 2) {
                                            }
                                            c3 = 5;
                                            i5++;
                                            i4 = i6;
                                            z = true;
                                        } else {
                                            i6 = i4;
                                            if (c3 != 2) {
                                            }
                                            c3 = 5;
                                            i5++;
                                            i4 = i6;
                                            z = true;
                                        }
                                        if (i7 != 0) {
                                            return i7;
                                        }
                                        c6 = this.c[this.d];
                                        if (c6 != '\t') {
                                            if (c6 == '#') {
                                                b0();
                                            } else if (c6 != ',') {
                                                if (c6 != '/') {
                                                    b0();
                                                } else {
                                                    b0();
                                                }
                                            }
                                        }
                                        W("Expected value");
                                        throw null;
                                    }
                                    i6 = i4;
                                    c5 = 6;
                                    if (c3 != 5) {
                                    }
                                    c3 = c5;
                                    i5++;
                                    i4 = i6;
                                    z = true;
                                }
                                if (c3 != 2) {
                                    if (c3 != 2) {
                                    }
                                    this.j = i5;
                                    i7 = 16;
                                    this.h = 16;
                                } else {
                                    if (c3 != 2) {
                                    }
                                    this.j = i5;
                                    i7 = 16;
                                    this.h = 16;
                                }
                                if (i7 != 0) {
                                    return i7;
                                }
                                c6 = this.c[this.d];
                                if (c6 != '\t') {
                                    if (c6 == '#') {
                                        b0();
                                    } else if (c6 != ',') {
                                        if (c6 != '/') {
                                            b0();
                                        } else {
                                            b0();
                                        }
                                    }
                                }
                                W("Expected value");
                                throw null;
                            }
                            i7 = 0;
                            if (i7 != 0) {
                                return i7;
                            }
                            c6 = this.c[this.d];
                            if (c6 != '\t') {
                                if (c6 == '#') {
                                    b0();
                                } else if (c6 != ',') {
                                    if (c6 != '/') {
                                        b0();
                                    } else {
                                        b0();
                                    }
                                }
                            }
                            W("Expected value");
                            throw null;
                        }
                    }
                    i = 1;
                    if (i9 == 1) {
                        this.h = 4;
                        return 4;
                    }
                }
                if (i9 == i && i9 != 2) {
                    W("Unexpected value");
                    throw null;
                }
                b0();
                this.d -= i;
                this.h = 7;
                return 7;
            }
            iArr[i8] = 5;
            int iH5 = H(true);
            if (iH5 != 58) {
                if (iH5 != 61) {
                    W("Expected ':'");
                    throw null;
                }
                b0();
                if (this.d < this.e || O(1)) {
                    char[] cArr3 = this.c;
                    int i14 = this.d;
                    if (cArr3[i14] == '>') {
                        this.d = i14 + 1;
                    }
                }
            }
        }
        iH2 = H(true);
        if (iH2 != 34) {
            this.h = 9;
            return 9;
        }
        if (iH2 != 39) {
            b0();
            this.h = 8;
            return 8;
        }
        if (iH2 != 44) {
            i = 1;
        } else {
            i = 1;
        }
        if (i9 == i) {
        }
        b0();
        this.d -= i;
        this.h = 7;
        return 7;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.h = 0;
        this.l[0] = 8;
        this.m = 1;
        this.a.close();
    }

    public final void d0() throws IOException {
        int iC0 = this.h;
        if (iC0 == 0) {
            iC0 = c0();
        }
        if (iC0 != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + q() + o0());
        }
        int i = this.m;
        this.m = i - 1;
        int[] iArr = this.o;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.h = 0;
    }

    public final void j0() throws IOException {
        int iC0 = this.h;
        if (iC0 == 0) {
            iC0 = c0();
        }
        if (iC0 != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + q() + o0());
        }
        int i = this.m;
        int i2 = i - 1;
        this.m = i2;
        this.n[i2] = null;
        int[] iArr = this.o;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.h = 0;
    }

    public final String k0() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.l[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.o[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append(JwtParser.SEPARATOR_CHAR);
                String str = this.n[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    public final String n() throws jt4 {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.d + i2;
                if (i3 < this.e) {
                    char c = this.c[i3];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        b0();
                    }
                    i = i2;
                } else if (i2 >= this.c.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(this.c, this.d, i2);
                    this.d += i2;
                    if (!O(1)) {
                    }
                } else if (!O(i2 + 1)) {
                    i = i2;
                }
                if (sb == null) {
                    string = new String(this.c, this.d, i);
                } else {
                    sb.append(this.c, this.d, i);
                    string = sb.toString();
                }
                this.d += i;
                return string;
            }
        }
    }

    public final boolean n0() throws IOException {
        int iC0 = this.h;
        if (iC0 == 0) {
            iC0 = c0();
        }
        return (iC0 == 2 || iC0 == 4) ? false : true;
    }

    public final String o0() {
        return " at line " + (this.f + 1) + " column " + ((this.d - this.g) + 1) + " path " + k0();
    }

    public final boolean p0() throws IOException {
        int iC0 = this.h;
        if (iC0 == 0) {
            iC0 = c0();
        }
        if (iC0 == 5) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iC0 != 6) {
            throw new IllegalStateException("Expected a boolean but was " + q() + o0());
        }
        this.h = 0;
        int[] iArr2 = this.o;
        int i2 = this.m - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    public final u16 q() throws IOException {
        int iC0 = this.h;
        if (iC0 == 0) {
            iC0 = c0();
        }
        switch (iC0) {
            case 1:
                return u16.BEGIN_OBJECT;
            case 2:
                return u16.END_OBJECT;
            case 3:
                return u16.BEGIN_ARRAY;
            case 4:
                return u16.END_ARRAY;
            case 5:
            case 6:
                return u16.BOOLEAN;
            case 7:
                return u16.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return u16.STRING;
            case 12:
            case 13:
            case 14:
                return u16.NAME;
            case 15:
            case 16:
                return u16.NUMBER;
            case 17:
                return u16.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final double r0() throws IOException {
        int iC0 = this.h;
        if (iC0 == 0) {
            iC0 = c0();
        }
        if (iC0 == 15) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iC0 == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else if (iC0 == 8 || iC0 == 9) {
            this.k = K(iC0 == 8 ? '\'' : '\"');
        } else if (iC0 == 10) {
            this.k = n();
        } else if (iC0 != 11) {
            throw new IllegalStateException("Expected a double but was " + q() + o0());
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        if (!this.b && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new jt4("JSON forbids NaN and infinities: " + d + o0());
        }
        this.k = null;
        this.h = 0;
        int[] iArr2 = this.o;
        int i2 = this.m - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public final String toString() {
        return yx4.class.getSimpleName() + o0();
    }

    public final char u() throws jt4 {
        int i;
        if (this.d == this.e && !O(1)) {
            W("Unterminated escape sequence");
            throw null;
        }
        char[] cArr = this.c;
        int i2 = this.d;
        int i3 = i2 + 1;
        this.d = i3;
        char c = cArr[i2];
        if (c == '\n') {
            this.f++;
            this.g = i3;
            return c;
        }
        if (c == '\"' || c == '\'' || c == '/' || c == '\\') {
            return c;
        }
        if (c == 'b') {
            return '\b';
        }
        if (c == 'f') {
            return '\f';
        }
        if (c == 'n') {
            return '\n';
        }
        if (c == 'r') {
            return '\r';
        }
        if (c == 't') {
            return '\t';
        }
        if (c != 'u') {
            W("Invalid escape sequence");
            throw null;
        }
        if (i2 + 5 > this.e && !O(4)) {
            W("Unterminated escape sequence");
            throw null;
        }
        int i4 = this.d;
        int i5 = i4 + 4;
        char c2 = 0;
        while (i4 < i5) {
            char c3 = this.c[i4];
            char c4 = (char) (c2 << 4);
            if (c3 >= '0' && c3 <= '9') {
                i = c3 - '0';
            } else if (c3 >= 'a' && c3 <= 'f') {
                i = c3 - 'W';
            } else {
                if (c3 < 'A' || c3 > 'F') {
                    throw new NumberFormatException("\\u".concat(new String(this.c, this.d, 4)));
                }
                i = c3 - '7';
            }
            c2 = (char) (i + c4);
            i4++;
        }
        this.d += 4;
        return c2;
    }

    public final int v0() throws IOException {
        int iC0 = this.h;
        if (iC0 == 0) {
            iC0 = c0();
        }
        if (iC0 == 15) {
            long j = this.i;
            int i = (int) j;
            if (j != i) {
                throw new NumberFormatException("Expected an int but was " + this.i + o0());
            }
            this.h = 0;
            int[] iArr = this.o;
            int i2 = this.m - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iC0 == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else {
            if (iC0 != 8 && iC0 != 9 && iC0 != 10) {
                throw new IllegalStateException("Expected an int but was " + q() + o0());
            }
            if (iC0 == 10) {
                this.k = n();
            } else {
                this.k = K(iC0 == 8 ? '\'' : '\"');
            }
            try {
                int i3 = Integer.parseInt(this.k);
                this.h = 0;
                int[] iArr2 = this.o;
                int i4 = this.m - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        int i5 = (int) d;
        if (i5 != d) {
            throw new NumberFormatException("Expected an int but was " + this.k + o0());
        }
        this.k = null;
        this.h = 0;
        int[] iArr3 = this.o;
        int i6 = this.m - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public final void w() {
        char c;
        do {
            if (this.d >= this.e && !O(1)) {
                return;
            }
            char[] cArr = this.c;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            c = cArr[i];
            if (c == '\n') {
                this.f++;
                this.g = i2;
                return;
            }
        } while (c != '\r');
    }

    public final long z0() throws IOException {
        int iC0 = this.h;
        if (iC0 == 0) {
            iC0 = c0();
        }
        if (iC0 == 15) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iC0 == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else {
            if (iC0 != 8 && iC0 != 9 && iC0 != 10) {
                throw new IllegalStateException("Expected a long but was " + q() + o0());
            }
            if (iC0 == 10) {
                this.k = n();
            } else {
                this.k = K(iC0 == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.k);
                this.h = 0;
                int[] iArr2 = this.o;
                int i2 = this.m - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        long j2 = (long) d;
        if (j2 != d) {
            throw new NumberFormatException("Expected a long but was " + this.k + o0());
        }
        this.k = null;
        this.h = 0;
        int[] iArr3 = this.o;
        int i3 = this.m - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }
}
