package p316y2;

import Eb.C0797d;
import Eb.f;
import Eb.g;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: JsonUtf8Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class e extends c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final g f60902n = g.i("'\\");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final g f60903o = g.i("\"\\");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final g f60904p = g.i("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final g f60905q = g.i("\n\r");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final g f60906r = g.i("*/");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f60907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C0797d f60908i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f60909j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f60910k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f60911l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f60912m;

    e(f fVar) {
        if (fVar == null) {
            throw new NullPointerException("source == null");
        }
        this.f60907h = fVar;
        this.f60908i = fVar.q();
        W(6);
    }

    private int G0() throws IOException {
        int[] iArr = this.f60884b;
        int i10 = this.f60883a;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iM0 = M0(true);
            this.f60908i.readByte();
            if (iM0 != 44) {
                if (iM0 != 59) {
                    if (iM0 != 93) {
                        throw t0("Unterminated array");
                    }
                    this.f60909j = 4;
                    return 4;
                }
                y0();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5) {
                    int iM1 = M0(true);
                    this.f60908i.readByte();
                    if (iM1 != 44) {
                        if (iM1 != 59) {
                            if (iM1 != 125) {
                                throw t0("Unterminated object");
                            }
                            this.f60909j = 2;
                            return 2;
                        }
                        y0();
                    }
                }
                int iM2 = M0(true);
                if (iM2 == 34) {
                    this.f60908i.readByte();
                    this.f60909j = 13;
                    return 13;
                }
                if (iM2 == 39) {
                    this.f60908i.readByte();
                    y0();
                    this.f60909j = 12;
                    return 12;
                }
                if (iM2 != 125) {
                    y0();
                    if (!L0((char) iM2)) {
                        throw t0("Expected name");
                    }
                    this.f60909j = 14;
                    return 14;
                }
                if (i11 == 5) {
                    throw t0("Expected name");
                }
                this.f60908i.readByte();
                this.f60909j = 2;
                return 2;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iM3 = M0(true);
                this.f60908i.readByte();
                if (iM3 != 58) {
                    if (iM3 != 61) {
                        throw t0("Expected ':'");
                    }
                    y0();
                    if (this.f60907h.f(1L) && this.f60908i.m0(0L) == 62) {
                        this.f60908i.readByte();
                    }
                }
            } else if (i11 == 6) {
                iArr[i10 - 1] = 7;
            } else if (i11 == 7) {
                if (M0(false) == -1) {
                    this.f60909j = 18;
                    return 18;
                }
                y0();
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM4 = M0(true);
        if (iM4 == 34) {
            this.f60908i.readByte();
            this.f60909j = 9;
            return 9;
        }
        if (iM4 == 39) {
            y0();
            this.f60908i.readByte();
            this.f60909j = 8;
            return 8;
        }
        if (iM4 != 44 && iM4 != 59) {
            if (iM4 == 91) {
                this.f60908i.readByte();
                this.f60909j = 3;
                return 3;
            }
            if (iM4 != 93) {
                if (iM4 == 123) {
                    this.f60908i.readByte();
                    this.f60909j = 1;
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
                if (!L0(this.f60908i.m0(0L))) {
                    throw t0("Expected value");
                }
                y0();
                this.f60909j = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f60908i.readByte();
                this.f60909j = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw t0("Unexpected value");
        }
        y0();
        this.f60909j = 7;
        return 7;
    }

    private int H0(String str, c.a aVar) {
        int length = aVar.f60889a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f60889a[i10])) {
                this.f60909j = 0;
                this.f60885c[this.f60883a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    private boolean L0(int i10) throws IOException {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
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
        y0();
        return false;
    }

    private int M0(boolean z10) throws IOException {
        byte bM0;
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (!this.f60907h.f(i11)) {
                    if (z10) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bM0 = this.f60908i.m0(i10);
                if (bM0 == 10 || bM0 == 32 || bM0 == 13 || bM0 == 9) {
                    i10 = i11;
                }
            }
            this.f60908i.l(i10);
            if (bM0 == 47) {
                if (this.f60907h.f(2L)) {
                    y0();
                    byte bM1 = this.f60908i.m0(1L);
                    if (bM1 == 42) {
                        this.f60908i.readByte();
                        this.f60908i.readByte();
                        if (!a1()) {
                            throw t0("Unterminated comment");
                        }
                    } else if (bM1 == 47) {
                        this.f60908i.readByte();
                        this.f60908i.readByte();
                        b1();
                    }
                }
                return bM0;
            }
            if (bM0 != 35) {
                return bM0;
            }
            y0();
            b1();
        }
    }

    private String N0(g gVar) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jT = this.f60907h.t(gVar);
            if (jT == -1) {
                throw t0("Unterminated string");
            }
            if (this.f60908i.m0(jT) != 92) {
                if (sb2 == null) {
                    String strY0 = this.f60908i.Y0(jT);
                    this.f60908i.readByte();
                    return strY0;
                }
                sb2.append(this.f60908i.Y0(jT));
                this.f60908i.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.f60908i.Y0(jT));
            this.f60908i.readByte();
            sb2.append(Y0());
        }
    }

    private String V0() throws IOException {
        long jT = this.f60907h.t(f60904p);
        C0797d c0797d = this.f60908i;
        return jT != -1 ? c0797d.Y0(jT) : c0797d.X0();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private int W0() throws IOException {
        String str;
        String str2;
        int i10;
        byte bM0 = this.f60908i.m0(0L);
        if (bM0 == 116 || bM0 == 84) {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (bM0 == 102 || bM0 == 70) {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (bM0 != 110 && bM0 != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i10 = 7;
        }
        int length = str.length();
        int i11 = 1;
        while (i11 < length) {
            int i12 = i11 + 1;
            if (!this.f60907h.f(i12)) {
                return 0;
            }
            byte bM1 = this.f60908i.m0(i11);
            if (bM1 != str.charAt(i11) && bM1 != str2.charAt(i11)) {
                return 0;
            }
            i11 = i12;
        }
        if (this.f60907h.f(length + 1) && L0(this.f60908i.m0(length))) {
            return 0;
        }
        this.f60908i.l(length);
        this.f60909j = i10;
        return i10;
    }

    private int X0() throws IOException {
        long j10;
        int i10;
        boolean z10 = true;
        int i11 = 0;
        char c10 = 0;
        long j11 = 0;
        boolean z11 = false;
        while (true) {
            int i12 = i11 + 1;
            if (!this.f60907h.f(i12)) {
                j10 = 0;
                i10 = 0;
                break;
            }
            j10 = 0;
            byte bM0 = this.f60908i.m0(i11);
            i10 = 0;
            if (bM0 != 43) {
                if (bM0 == 69 || bM0 == 101) {
                    if (c10 != 2 && c10 != 4) {
                        return 0;
                    }
                    c10 = 5;
                } else if (bM0 != 45) {
                    if (bM0 != 46) {
                        if (bM0 < 48 || bM0 > 57) {
                            if (!L0(bM0)) {
                                break;
                            }
                            return 0;
                        }
                        if (c10 == 1 || c10 == 0) {
                            j11 = -(bM0 - 48);
                            c10 = 2;
                        } else if (c10 == 2) {
                            if (j11 == 0) {
                                return 0;
                            }
                            long j12 = (10 * j11) - ((long) (bM0 - 48));
                            z10 &= j11 > -922337203685477580L || (j11 == -922337203685477580L && j12 < j11);
                            j11 = j12;
                        } else if (c10 == 3) {
                            c10 = 4;
                        } else if (c10 == 5 || c10 == 6) {
                            c10 = 7;
                        }
                    } else {
                        if (c10 != 2) {
                            return 0;
                        }
                        c10 = 3;
                    }
                } else if (c10 == 0) {
                    c10 = 1;
                    z11 = true;
                } else if (c10 != 5) {
                    return 0;
                }
                i11 = i12;
            } else if (c10 != 5) {
                return 0;
            }
            c10 = 6;
            i11 = i12;
        }
        if (c10 == 2 && z10 && ((j11 != Long.MIN_VALUE || z11) && (j11 != j10 || !z11))) {
            if (!z11) {
                j11 = -j11;
            }
            this.f60910k = j11;
            this.f60908i.l(i11);
            this.f60909j = 16;
            return 16;
        }
        if (c10 != 2 && c10 != 4 && c10 != 7) {
            return i10;
        }
        this.f60911l = i11;
        this.f60909j = 17;
        return 17;
    }

    private char Y0() throws IOException {
        int i10;
        if (!this.f60907h.f(1L)) {
            throw t0("Unterminated escape sequence");
        }
        byte b10 = this.f60908i.readByte();
        if (b10 == 10 || b10 == 34 || b10 == 39 || b10 == 47 || b10 == 92) {
            return (char) b10;
        }
        if (b10 == 98) {
            return '\b';
        }
        if (b10 == 102) {
            return '\f';
        }
        if (b10 == 110) {
            return '\n';
        }
        if (b10 == 114) {
            return '\r';
        }
        if (b10 == 116) {
            return '\t';
        }
        if (b10 != 117) {
            if (this.f60887e) {
                return (char) b10;
            }
            throw t0("Invalid escape sequence: \\" + ((char) b10));
        }
        if (!this.f60907h.f(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            byte bM0 = this.f60908i.m0(i11);
            char c11 = (char) (c10 << 4);
            if (bM0 >= 48 && bM0 <= 57) {
                i10 = bM0 - 48;
            } else if (bM0 >= 97 && bM0 <= 102) {
                i10 = bM0 - 87;
            } else {
                if (bM0 < 65 || bM0 > 70) {
                    throw t0("\\u" + this.f60908i.Y0(4L));
                }
                i10 = bM0 - 55;
            }
            c10 = (char) (c11 + i10);
        }
        this.f60908i.l(4L);
        return c10;
    }

    private void Z0(g gVar) throws IOException {
        while (true) {
            long jT = this.f60907h.t(gVar);
            if (jT == -1) {
                throw t0("Unterminated string");
            }
            if (this.f60908i.m0(jT) != 92) {
                this.f60908i.l(jT + 1);
                return;
            } else {
                this.f60908i.l(jT + 1);
                Y0();
            }
        }
    }

    private boolean a1() throws IOException {
        f fVar = this.f60907h;
        g gVar = f60906r;
        long jB = fVar.B(gVar);
        boolean z10 = jB != -1;
        C0797d c0797d = this.f60908i;
        c0797d.l(z10 ? jB + ((long) gVar.x()) : c0797d.getSize());
        return z10;
    }

    private void b1() throws IOException {
        long jT = this.f60907h.t(f60905q);
        C0797d c0797d = this.f60908i;
        c0797d.l(jT != -1 ? jT + 1 : c0797d.getSize());
    }

    private void c1() throws IOException {
        long jT = this.f60907h.t(f60904p);
        C0797d c0797d = this.f60908i;
        if (jT == -1) {
            jT = c0797d.getSize();
        }
        c0797d.l(jT);
    }

    private void y0() throws IOException {
        if (!this.f60887e) {
            throw t0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    @Override // p316y2.c
    public boolean D() throws IOException {
        int iG0 = this.f60909j;
        if (iG0 == 0) {
            iG0 = G0();
        }
        return (iG0 == 2 || iG0 == 4 || iG0 == 18) ? false : true;
    }

    @Override // p316y2.c
    public boolean H() throws IOException {
        int iG0 = this.f60909j;
        if (iG0 == 0) {
            iG0 = G0();
        }
        if (iG0 == 5) {
            this.f60909j = 0;
            int[] iArr = this.f60886d;
            int i10 = this.f60883a - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iG0 == 6) {
            this.f60909j = 0;
            int[] iArr2 = this.f60886d;
            int i11 = this.f60883a - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new a("Expected a boolean but was " + U() + " at path " + getPath());
    }

    @Override // p316y2.c
    public double I() throws IOException {
        int iG0 = this.f60909j;
        if (iG0 == 0) {
            iG0 = G0();
        }
        if (iG0 == 16) {
            this.f60909j = 0;
            int[] iArr = this.f60886d;
            int i10 = this.f60883a - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f60910k;
        }
        if (iG0 == 17) {
            this.f60912m = this.f60908i.Y0(this.f60911l);
        } else if (iG0 == 9) {
            this.f60912m = N0(f60903o);
        } else if (iG0 == 8) {
            this.f60912m = N0(f60902n);
        } else if (iG0 == 10) {
            this.f60912m = V0();
        } else if (iG0 != 11) {
            throw new a("Expected a double but was " + U() + " at path " + getPath());
        }
        this.f60909j = 11;
        try {
            double d10 = Double.parseDouble(this.f60912m);
            if (this.f60887e || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
                this.f60912m = null;
                this.f60909j = 0;
                int[] iArr2 = this.f60886d;
                int i11 = this.f60883a - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return d10;
            }
            throw new b("JSON forbids NaN and infinities: " + d10 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new a("Expected a double but was " + this.f60912m + " at path " + getPath());
        }
    }

    @Override // p316y2.c
    public int K() throws IOException {
        int iG0 = this.f60909j;
        if (iG0 == 0) {
            iG0 = G0();
        }
        if (iG0 == 16) {
            long j10 = this.f60910k;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f60909j = 0;
                int[] iArr = this.f60886d;
                int i11 = this.f60883a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new a("Expected an int but was " + this.f60910k + " at path " + getPath());
        }
        if (iG0 == 17) {
            this.f60912m = this.f60908i.Y0(this.f60911l);
        } else if (iG0 == 9 || iG0 == 8) {
            String strN0 = iG0 == 9 ? N0(f60903o) : N0(f60902n);
            this.f60912m = strN0;
            try {
                int i12 = Integer.parseInt(strN0);
                this.f60909j = 0;
                int[] iArr2 = this.f60886d;
                int i13 = this.f60883a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iG0 != 11) {
            throw new a("Expected an int but was " + U() + " at path " + getPath());
        }
        this.f60909j = 11;
        try {
            double d10 = Double.parseDouble(this.f60912m);
            int i14 = (int) d10;
            if (i14 == d10) {
                this.f60912m = null;
                this.f60909j = 0;
                int[] iArr3 = this.f60886d;
                int i15 = this.f60883a - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new a("Expected an int but was " + this.f60912m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new a("Expected an int but was " + this.f60912m + " at path " + getPath());
        }
    }

    @Override // p316y2.c
    public String R() throws IOException {
        String strN0;
        int iG0 = this.f60909j;
        if (iG0 == 0) {
            iG0 = G0();
        }
        if (iG0 == 14) {
            strN0 = V0();
        } else if (iG0 == 13) {
            strN0 = N0(f60903o);
        } else if (iG0 == 12) {
            strN0 = N0(f60902n);
        } else {
            if (iG0 != 15) {
                throw new a("Expected a name but was " + U() + " at path " + getPath());
            }
            strN0 = this.f60912m;
        }
        this.f60909j = 0;
        this.f60885c[this.f60883a - 1] = strN0;
        return strN0;
    }

    @Override // p316y2.c
    public String S() throws IOException {
        String strY0;
        int iG0 = this.f60909j;
        if (iG0 == 0) {
            iG0 = G0();
        }
        if (iG0 == 10) {
            strY0 = V0();
        } else if (iG0 == 9) {
            strY0 = N0(f60903o);
        } else if (iG0 == 8) {
            strY0 = N0(f60902n);
        } else if (iG0 == 11) {
            strY0 = this.f60912m;
            this.f60912m = null;
        } else if (iG0 == 16) {
            strY0 = Long.toString(this.f60910k);
        } else {
            if (iG0 != 17) {
                throw new a("Expected a string but was " + U() + " at path " + getPath());
            }
            strY0 = this.f60908i.Y0(this.f60911l);
        }
        this.f60909j = 0;
        int[] iArr = this.f60886d;
        int i10 = this.f60883a - 1;
        iArr[i10] = iArr[i10] + 1;
        return strY0;
    }

    @Override // p316y2.c
    public c.b U() throws IOException {
        int iG0 = this.f60909j;
        if (iG0 == 0) {
            iG0 = G0();
        }
        switch (iG0) {
            case 1:
                return c.b.BEGIN_OBJECT;
            case 2:
                return c.b.END_OBJECT;
            case 3:
                return c.b.BEGIN_ARRAY;
            case 4:
                return c.b.END_ARRAY;
            case 5:
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return c.b.BOOLEAN;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return c.b.NULL;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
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

    @Override // p316y2.c
    public int X(c.a aVar) throws IOException {
        int iG0 = this.f60909j;
        if (iG0 == 0) {
            iG0 = G0();
        }
        if (iG0 < 12 || iG0 > 15) {
            return -1;
        }
        if (iG0 == 15) {
            return H0(this.f60912m, aVar);
        }
        int iC = this.f60907h.C(aVar.f60890b);
        if (iC != -1) {
            this.f60909j = 0;
            this.f60885c[this.f60883a - 1] = aVar.f60889a[iC];
            return iC;
        }
        String str = this.f60885c[this.f60883a - 1];
        String strR = R();
        int iH0 = H0(strR, aVar);
        if (iH0 == -1) {
            this.f60909j = 15;
            this.f60912m = strR;
            this.f60885c[this.f60883a - 1] = str;
        }
        return iH0;
    }

    @Override // p316y2.c
    public void b0() throws IOException {
        if (this.f60888f) {
            throw new a("Cannot skip unexpected " + U() + " at " + getPath());
        }
        int iG0 = this.f60909j;
        if (iG0 == 0) {
            iG0 = G0();
        }
        if (iG0 == 14) {
            c1();
        } else if (iG0 == 13) {
            Z0(f60903o);
        } else if (iG0 == 12) {
            Z0(f60902n);
        } else if (iG0 != 15) {
            throw new a("Expected a name but was " + U() + " at path " + getPath());
        }
        this.f60909j = 0;
        this.f60885c[this.f60883a - 1] = "null";
    }

    @Override // p316y2.c
    public void c() throws IOException {
        int iG0 = this.f60909j;
        if (iG0 == 0) {
            iG0 = G0();
        }
        if (iG0 == 3) {
            W(1);
            this.f60886d[this.f60883a - 1] = 0;
            this.f60909j = 0;
        } else {
            throw new a("Expected BEGIN_ARRAY but was " + U() + " at path " + getPath());
        }
    }

    @Override // p316y2.c
    public void c0() throws IOException {
        if (this.f60888f) {
            throw new a("Cannot skip unexpected " + U() + " at " + getPath());
        }
        int i10 = 0;
        do {
            int iG0 = this.f60909j;
            if (iG0 == 0) {
                iG0 = G0();
            }
            if (iG0 == 3) {
                W(1);
            } else {
                if (iG0 == 1) {
                    W(3);
                } else if (iG0 == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new a("Expected a value but was " + U() + " at path " + getPath());
                    }
                    this.f60883a--;
                } else if (iG0 == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new a("Expected a value but was " + U() + " at path " + getPath());
                    }
                    this.f60883a--;
                } else if (iG0 == 14 || iG0 == 10) {
                    c1();
                } else if (iG0 == 9 || iG0 == 13) {
                    Z0(f60903o);
                } else if (iG0 == 8 || iG0 == 12) {
                    Z0(f60902n);
                } else if (iG0 == 17) {
                    this.f60908i.l(this.f60911l);
                } else if (iG0 == 18) {
                    throw new a("Expected a value but was " + U() + " at path " + getPath());
                }
                this.f60909j = 0;
            }
            i10++;
            this.f60909j = 0;
        } while (i10 != 0);
        int[] iArr = this.f60886d;
        int i11 = this.f60883a;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f60885c[i11 - 1] = "null";
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f60909j = 0;
        this.f60884b[0] = 8;
        this.f60883a = 1;
        this.f60908i.U();
        this.f60907h.close();
    }

    @Override // p316y2.c
    public void h() throws IOException {
        int iG0 = this.f60909j;
        if (iG0 == 0) {
            iG0 = G0();
        }
        if (iG0 == 1) {
            W(3);
            this.f60909j = 0;
            return;
        }
        throw new a("Expected BEGIN_OBJECT but was " + U() + " at path " + getPath());
    }

    @Override // p316y2.c
    public void i() throws IOException {
        int iG0 = this.f60909j;
        if (iG0 == 0) {
            iG0 = G0();
        }
        if (iG0 != 4) {
            throw new a("Expected END_ARRAY but was " + U() + " at path " + getPath());
        }
        int i10 = this.f60883a;
        this.f60883a = i10 - 1;
        int[] iArr = this.f60886d;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f60909j = 0;
    }

    @Override // p316y2.c
    public void k() throws IOException {
        int iG0 = this.f60909j;
        if (iG0 == 0) {
            iG0 = G0();
        }
        if (iG0 != 2) {
            throw new a("Expected END_OBJECT but was " + U() + " at path " + getPath());
        }
        int i10 = this.f60883a;
        int i11 = i10 - 1;
        this.f60883a = i11;
        this.f60885c[i11] = null;
        int[] iArr = this.f60886d;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f60909j = 0;
    }

    public String toString() {
        return "JsonReader(" + this.f60907h + ")";
    }
}
