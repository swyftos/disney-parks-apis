package p229r6;

import com.google.gson.internal.bind.b;
import com.google.gson.stream.MalformedJsonException;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import p190o6.e;

/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Reader f51007a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f51015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f51016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f51017k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f51018l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String[] f51020n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int[] f51021o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f51008b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final char[] f51009c = new char[1024];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f51010d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f51011e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f51012f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f51013g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f51014h = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f51019m = 1;

    /* JADX INFO: renamed from: r6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JsonReader.java */
    class C0480a extends e {
        C0480a() {
        }

        @Override // p190o6.e
        public void a(a aVar) throws IOException {
            if (aVar instanceof b) {
                ((b) aVar).k1();
                return;
            }
            int iK = aVar.f51014h;
            if (iK == 0) {
                iK = aVar.k();
            }
            if (iK == 13) {
                aVar.f51014h = 9;
                return;
            }
            if (iK == 12) {
                aVar.f51014h = 8;
                return;
            }
            if (iK == 14) {
                aVar.f51014h = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + aVar.N0() + aVar.W());
        }
    }

    static {
        e.f49486a = new C0480a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f51018l = iArr;
        iArr[0] = 6;
        this.f51020n = new String[32];
        this.f51021o = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f51007a = reader;
    }

    private String H0(char c10) throws IOException {
        int i10;
        char[] cArr = this.f51009c;
        StringBuilder sb2 = null;
        do {
            int i11 = this.f51010d;
            int i12 = this.f51011e;
            while (true) {
                int i13 = i12;
                i10 = i11;
                while (true) {
                    if (i11 < i13) {
                        int i14 = i11 + 1;
                        char c11 = cArr[i11];
                        if (c11 == c10) {
                            this.f51010d = i14;
                            int i15 = (i14 - i10) - 1;
                            if (sb2 == null) {
                                return new String(cArr, i10, i15);
                            }
                            sb2.append(cArr, i10, i15);
                            return sb2.toString();
                        }
                        if (c11 == '\\') {
                            this.f51010d = i14;
                            int i16 = i14 - i10;
                            int i17 = i16 - 1;
                            if (sb2 == null) {
                                sb2 = new StringBuilder(Math.max(i16 * 2, 16));
                            }
                            sb2.append(cArr, i10, i17);
                            sb2.append(Y0());
                            i11 = this.f51010d;
                            i12 = this.f51011e;
                        } else {
                            if (c11 == '\n') {
                                this.f51012f++;
                                this.f51013g = i14;
                            }
                            i11 = i14;
                        }
                    }
                }
            }
            if (sb2 == null) {
                sb2 = new StringBuilder(Math.max((i11 - i10) * 2, 16));
            }
            sb2.append(cArr, i10, i11 - i10);
            this.f51010d = i11;
        } while (I(1));
        throw f1("Unterminated string");
    }

    private boolean I(int i10) throws IOException {
        int i11;
        int i12;
        char[] cArr = this.f51009c;
        int i13 = this.f51013g;
        int i14 = this.f51010d;
        this.f51013g = i13 - i14;
        int i15 = this.f51011e;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f51011e = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f51011e = 0;
        }
        this.f51010d = 0;
        do {
            Reader reader = this.f51007a;
            int i17 = this.f51011e;
            int i18 = reader.read(cArr, i17, cArr.length - i17);
            if (i18 == -1) {
                return false;
            }
            i11 = this.f51011e + i18;
            this.f51011e = i11;
            if (this.f51012f == 0 && (i12 = this.f51013g) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f51010d++;
                this.f51013g = i12 + 1;
                i10++;
            }
        } while (i11 < i10);
        return true;
    }

    private String K(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i10 = 0;
        while (true) {
            int i11 = this.f51019m;
            if (i10 >= i11) {
                return sb2.toString();
            }
            int i12 = this.f51018l[i10];
            if (i12 == 1 || i12 == 2) {
                int i13 = this.f51021o[i10];
                if (z10 && i13 > 0 && i10 == i11 - 1) {
                    i13--;
                }
                sb2.append('[');
                sb2.append(i13);
                sb2.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb2.append('.');
                String str = this.f51020n[i10];
                if (str != null) {
                    sb2.append(str);
                }
            }
            i10++;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    private String M0() throws IOException {
        String string;
        StringBuilder sb2 = null;
        int i10 = 0;
        while (true) {
            int i11 = 0;
            while (true) {
                int i12 = this.f51010d;
                if (i12 + i11 < this.f51011e) {
                    char c10 = this.f51009c[i12 + i11];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i11++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        h();
                    }
                    i10 = i11;
                } else if (i11 >= this.f51009c.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i11, 16));
                    }
                    sb2.append(this.f51009c, this.f51010d, i11);
                    this.f51010d += i11;
                    if (!I(1)) {
                    }
                } else if (!I(i11 + 1)) {
                    i10 = i11;
                }
                if (sb2 == null) {
                    string = new String(this.f51009c, this.f51010d, i10);
                } else {
                    sb2.append(this.f51009c, this.f51010d, i10);
                    string = sb2.toString();
                }
                this.f51010d += i10;
                return string;
            }
        }
    }

    private boolean U(char c10) throws IOException {
        if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
            return false;
        }
        if (c10 != '#') {
            if (c10 == ',') {
                return false;
            }
            if (c10 != '/' && c10 != '=') {
                if (c10 == '{' || c10 == '}' || c10 == ':') {
                    return false;
                }
                if (c10 != ';') {
                    switch (c10) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        h();
        return false;
    }

    private int V0() throws IOException {
        String str;
        String str2;
        int i10;
        char c10 = this.f51009c[this.f51010d];
        if (c10 == 't' || c10 == 'T') {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (c10 == 'f' || c10 == 'F') {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (c10 != 'n' && c10 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i10 = 7;
        }
        int length = str.length();
        for (int i11 = 1; i11 < length; i11++) {
            if (this.f51010d + i11 >= this.f51011e && !I(i11 + 1)) {
                return 0;
            }
            char c11 = this.f51009c[this.f51010d + i11];
            if (c11 != str.charAt(i11) && c11 != str2.charAt(i11)) {
                return 0;
            }
        }
        if ((this.f51010d + length < this.f51011e || I(length + 1)) && U(this.f51009c[this.f51010d + length])) {
            return 0;
        }
        this.f51010d += length;
        this.f51014h = i10;
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:85:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00da  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e1  */
    private int W0() throws IOException {
        char c10;
        int i10;
        char[] cArr = this.f51009c;
        int i11 = this.f51010d;
        int i12 = this.f51011e;
        int i13 = 0;
        int i14 = 0;
        char c11 = 0;
        boolean z10 = false;
        int i15 = 1;
        long j10 = 0;
        while (true) {
            char c12 = 2;
            if (i11 + i14 != i12) {
                c10 = cArr[i11 + i14];
                i10 = i13;
                if (c10 != '+') {
                    if (c10 != 'E' || c10 == 'e') {
                        if (c11 == 2 && c11 != 4) {
                            return i10;
                        }
                        c11 = 5;
                    } else if (c10 == '-') {
                        c12 = 6;
                        if (c11 == 0) {
                            c11 = 1;
                            z10 = true;
                        } else if (c11 != 5) {
                            return i10;
                        }
                    } else if (c10 != '.') {
                        if (c10 < '0' || c10 > '9') {
                            if (!U(c10)) {
                                break;
                            }
                            return i10;
                        }
                        if (c11 == 1 || c11 == 0) {
                            j10 = -(c10 - '0');
                        } else if (c11 == 2) {
                            if (j10 == 0) {
                                return i10;
                            }
                            long j11 = (10 * j10) - ((long) (c10 - '0'));
                            i15 &= (j10 > -922337203685477580L || (j10 == -922337203685477580L && j11 < j10)) ? 1 : i10;
                            j10 = j11;
                        } else if (c11 == 3) {
                            c11 = 4;
                        } else if (c11 == 5 || c11 == 6) {
                            c11 = 7;
                        }
                    } else {
                        if (c11 != 2) {
                            return i10;
                        }
                        c11 = 3;
                    }
                    i14++;
                    i13 = i10;
                } else {
                    c12 = 6;
                    if (c11 != 5) {
                        return i10;
                    }
                }
                c11 = c12;
                i14++;
                i13 = i10;
            } else {
                if (i14 == cArr.length) {
                    return i13;
                }
                if (!I(i14 + 1)) {
                    i10 = i13;
                    break;
                }
                i11 = this.f51010d;
                i12 = this.f51011e;
                c10 = cArr[i11 + i14];
                i10 = i13;
                if (c10 != '+') {
                    if (c10 != 'E') {
                        if (c11 == 2) {
                        }
                        c11 = 5;
                    } else {
                        if (c11 == 2) {
                        }
                        c11 = 5;
                    }
                    i14++;
                    i13 = i10;
                } else {
                    c12 = 6;
                    if (c11 != 5) {
                        return i10;
                    }
                }
                c11 = c12;
                i14++;
                i13 = i10;
            }
        }
        if (c11 == 2 && i15 != 0 && ((j10 != Long.MIN_VALUE || z10) && (j10 != 0 || !z10))) {
            if (!z10) {
                j10 = -j10;
            }
            this.f51015i = j10;
            this.f51010d += i14;
            this.f51014h = 15;
            return 15;
        }
        if (c11 != 2 && c11 != 4 && c11 != 7) {
            return i10;
        }
        this.f51016j = i14;
        this.f51014h = 16;
        return 16;
    }

    private void X0(int i10) {
        int i11 = this.f51019m;
        int[] iArr = this.f51018l;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f51018l = Arrays.copyOf(iArr, i12);
            this.f51021o = Arrays.copyOf(this.f51021o, i12);
            this.f51020n = (String[]) Arrays.copyOf(this.f51020n, i12);
        }
        int[] iArr2 = this.f51018l;
        int i13 = this.f51019m;
        this.f51019m = i13 + 1;
        iArr2[i13] = i10;
    }

    private char Y0() throws IOException {
        int i10;
        if (this.f51010d == this.f51011e && !I(1)) {
            throw f1("Unterminated escape sequence");
        }
        char[] cArr = this.f51009c;
        int i11 = this.f51010d;
        int i12 = i11 + 1;
        this.f51010d = i12;
        char c10 = cArr[i11];
        if (c10 == '\n') {
            this.f51012f++;
            this.f51013g = i12;
            return c10;
        }
        if (c10 == '\"' || c10 == '\'' || c10 == '/' || c10 == '\\') {
            return c10;
        }
        if (c10 == 'b') {
            return '\b';
        }
        if (c10 == 'f') {
            return '\f';
        }
        if (c10 == 'n') {
            return '\n';
        }
        if (c10 == 'r') {
            return '\r';
        }
        if (c10 == 't') {
            return '\t';
        }
        if (c10 != 'u') {
            throw f1("Invalid escape sequence");
        }
        if (i11 + 5 > this.f51011e && !I(4)) {
            throw f1("Unterminated escape sequence");
        }
        int i13 = this.f51010d;
        int i14 = i13 + 4;
        char c11 = 0;
        while (i13 < i14) {
            char c12 = this.f51009c[i13];
            char c13 = (char) (c11 << 4);
            if (c12 >= '0' && c12 <= '9') {
                i10 = c12 - '0';
            } else if (c12 >= 'a' && c12 <= 'f') {
                i10 = c12 - 'W';
            } else {
                if (c12 < 'A' || c12 > 'F') {
                    throw new NumberFormatException("\\u" + new String(this.f51009c, this.f51010d, 4));
                }
                i10 = c12 - '7';
            }
            c11 = (char) (c13 + i10);
            i13++;
        }
        this.f51010d += 4;
        return c11;
    }

    private void a1(char c10) throws IOException {
        char[] cArr = this.f51009c;
        do {
            int i10 = this.f51010d;
            int i11 = this.f51011e;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char c11 = cArr[i10];
                if (c11 == c10) {
                    this.f51010d = i12;
                    return;
                }
                if (c11 == '\\') {
                    this.f51010d = i12;
                    Y0();
                    i10 = this.f51010d;
                    i11 = this.f51011e;
                } else {
                    if (c11 == '\n') {
                        this.f51012f++;
                        this.f51013g = i12;
                    }
                    i10 = i12;
                }
            }
            this.f51010d = i10;
        } while (I(1));
        throw f1("Unterminated string");
    }

    private boolean b1(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.f51010d + length > this.f51011e && !I(length)) {
                return false;
            }
            char[] cArr = this.f51009c;
            int i10 = this.f51010d;
            if (cArr[i10] != '\n') {
                for (int i11 = 0; i11 < length; i11++) {
                    if (this.f51009c[this.f51010d + i11] == str.charAt(i11)) {
                    }
                }
                return true;
            }
            this.f51012f++;
            this.f51013g = i10 + 1;
            this.f51010d++;
        }
    }

    private void c1() throws IOException {
        char c10;
        do {
            if (this.f51010d >= this.f51011e && !I(1)) {
                return;
            }
            char[] cArr = this.f51009c;
            int i10 = this.f51010d;
            int i11 = i10 + 1;
            this.f51010d = i11;
            c10 = cArr[i10];
            if (c10 == '\n') {
                this.f51012f++;
                this.f51013g = i11;
                return;
            }
        } while (c10 != '\r');
    }

    private void d1() throws IOException {
        do {
            int i10 = 0;
            while (true) {
                int i11 = this.f51010d;
                if (i11 + i10 < this.f51011e) {
                    char c10 = this.f51009c[i11 + i10];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i10++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        h();
                    }
                    this.f51010d += i10;
                    return;
                }
                this.f51010d = i11 + i10;
            }
        } while (I(1));
    }

    private IOException f1(String str) throws IOException {
        throw new MalformedJsonException(str + W());
    }

    private void h() throws IOException {
        if (!this.f51008b) {
            throw f1("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void i() throws IOException {
        y0(true);
        int i10 = this.f51010d;
        this.f51010d = i10 - 1;
        if (i10 + 4 <= this.f51011e || I(5)) {
            int i11 = this.f51010d;
            char[] cArr = this.f51009c;
            if (cArr[i11] == ')' && cArr[i11 + 1] == ']' && cArr[i11 + 2] == '}' && cArr[i11 + 3] == '\'' && cArr[i11 + 4] == '\n') {
                this.f51010d = i11 + 5;
            }
        }
    }

    private int y0(boolean z10) throws IOException {
        char[] cArr = this.f51009c;
        int i10 = this.f51010d;
        int i11 = this.f51011e;
        while (true) {
            if (i10 == i11) {
                this.f51010d = i10;
                if (!I(1)) {
                    if (!z10) {
                        return -1;
                    }
                    throw new EOFException("End of input" + W());
                }
                i10 = this.f51010d;
                i11 = this.f51011e;
            }
            int i12 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 == '\n') {
                this.f51012f++;
                this.f51013g = i12;
            } else if (c10 != ' ' && c10 != '\r' && c10 != '\t') {
                if (c10 == '/') {
                    this.f51010d = i12;
                    if (i12 == i11) {
                        this.f51010d = i10;
                        boolean zI = I(2);
                        this.f51010d++;
                        if (!zI) {
                        }
                        return c10;
                    }
                    h();
                    int i13 = this.f51010d;
                    char c11 = cArr[i13];
                    if (c11 == '*') {
                        this.f51010d = i13 + 1;
                        if (!b1("*/")) {
                            throw f1("Unterminated comment");
                        }
                        i10 = this.f51010d + 2;
                        i11 = this.f51011e;
                    } else {
                        if (c11 != '/') {
                            return c10;
                        }
                        this.f51010d = i13 + 1;
                        c1();
                        i10 = this.f51010d;
                        i11 = this.f51011e;
                    }
                } else {
                    if (c10 != '#') {
                        this.f51010d = i12;
                        return c10;
                    }
                    this.f51010d = i12;
                    h();
                    c1();
                    i10 = this.f51010d;
                    i11 = this.f51011e;
                }
            }
            i10 = i12;
        }
    }

    public void D() throws IOException {
        int iK = this.f51014h;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + N0() + W());
        }
        int i10 = this.f51019m;
        this.f51019m = i10 - 1;
        int[] iArr = this.f51021o;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f51014h = 0;
    }

    public void G0() throws IOException {
        int iK = this.f51014h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 7) {
            this.f51014h = 0;
            int[] iArr = this.f51021o;
            int i10 = this.f51019m - 1;
            iArr[i10] = iArr[i10] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + N0() + W());
    }

    public void H() throws IOException {
        int iK = this.f51014h;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + N0() + W());
        }
        int i10 = this.f51019m;
        int i11 = i10 - 1;
        this.f51019m = i11;
        this.f51020n[i11] = null;
        int[] iArr = this.f51021o;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f51014h = 0;
    }

    public String L0() throws IOException {
        String str;
        int iK = this.f51014h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 10) {
            str = M0();
        } else if (iK == 8) {
            str = H0('\'');
        } else if (iK == 9) {
            str = H0('\"');
        } else if (iK == 11) {
            str = this.f51017k;
            this.f51017k = null;
        } else if (iK == 15) {
            str = Long.toString(this.f51015i);
        } else {
            if (iK != 16) {
                throw new IllegalStateException("Expected a string but was " + N0() + W());
            }
            str = new String(this.f51009c, this.f51010d, this.f51016j);
            this.f51010d += this.f51016j;
        }
        this.f51014h = 0;
        int[] iArr = this.f51021o;
        int i10 = this.f51019m - 1;
        iArr[i10] = iArr[i10] + 1;
        return str;
    }

    public b N0() throws IOException {
        int iK = this.f51014h;
        if (iK == 0) {
            iK = k();
        }
        switch (iK) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return b.BOOLEAN;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return b.NULL;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public String R() {
        return K(true);
    }

    public boolean S() throws IOException {
        int iK = this.f51014h;
        if (iK == 0) {
            iK = k();
        }
        return (iK == 2 || iK == 4 || iK == 17) ? false : true;
    }

    public final boolean T() {
        return this.f51008b;
    }

    String W() {
        return " at line " + (this.f51012f + 1) + " column " + ((this.f51010d - this.f51013g) + 1) + " path " + getPath();
    }

    public boolean X() throws IOException {
        int iK = this.f51014h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 5) {
            this.f51014h = 0;
            int[] iArr = this.f51021o;
            int i10 = this.f51019m - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iK == 6) {
            this.f51014h = 0;
            int[] iArr2 = this.f51021o;
            int i11 = this.f51019m - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + N0() + W());
    }

    public final void Z0(boolean z10) {
        this.f51008b = z10;
    }

    public void a() throws IOException {
        int iK = this.f51014h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 3) {
            X0(1);
            this.f51021o[this.f51019m - 1] = 0;
            this.f51014h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + N0() + W());
        }
    }

    public double b0() throws IOException {
        int iK = this.f51014h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 15) {
            this.f51014h = 0;
            int[] iArr = this.f51021o;
            int i10 = this.f51019m - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f51015i;
        }
        if (iK == 16) {
            this.f51017k = new String(this.f51009c, this.f51010d, this.f51016j);
            this.f51010d += this.f51016j;
        } else if (iK == 8 || iK == 9) {
            this.f51017k = H0(iK == 8 ? '\'' : '\"');
        } else if (iK == 10) {
            this.f51017k = M0();
        } else if (iK != 11) {
            throw new IllegalStateException("Expected a double but was " + N0() + W());
        }
        this.f51014h = 11;
        double d10 = Double.parseDouble(this.f51017k);
        if (!this.f51008b && (Double.isNaN(d10) || Double.isInfinite(d10))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d10 + W());
        }
        this.f51017k = null;
        this.f51014h = 0;
        int[] iArr2 = this.f51021o;
        int i11 = this.f51019m - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return d10;
    }

    public void c() throws IOException {
        int iK = this.f51014h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 1) {
            X0(3);
            this.f51014h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + N0() + W());
        }
    }

    public int c0() throws IOException {
        int iK = this.f51014h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 15) {
            long j10 = this.f51015i;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f51014h = 0;
                int[] iArr = this.f51021o;
                int i11 = this.f51019m - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new NumberFormatException("Expected an int but was " + this.f51015i + W());
        }
        if (iK == 16) {
            this.f51017k = new String(this.f51009c, this.f51010d, this.f51016j);
            this.f51010d += this.f51016j;
        } else {
            if (iK != 8 && iK != 9 && iK != 10) {
                throw new IllegalStateException("Expected an int but was " + N0() + W());
            }
            if (iK == 10) {
                this.f51017k = M0();
            } else {
                this.f51017k = H0(iK == 8 ? '\'' : '\"');
            }
            try {
                int i12 = Integer.parseInt(this.f51017k);
                this.f51014h = 0;
                int[] iArr2 = this.f51021o;
                int i13 = this.f51019m - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        }
        this.f51014h = 11;
        double d10 = Double.parseDouble(this.f51017k);
        int i14 = (int) d10;
        if (i14 != d10) {
            throw new NumberFormatException("Expected an int but was " + this.f51017k + W());
        }
        this.f51017k = null;
        this.f51014h = 0;
        int[] iArr3 = this.f51021o;
        int i15 = this.f51019m - 1;
        iArr3[i15] = iArr3[i15] + 1;
        return i14;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f51014h = 0;
        this.f51018l[0] = 8;
        this.f51019m = 1;
        this.f51007a.close();
    }

    public void e1() throws IOException {
        int i10 = 0;
        do {
            int iK = this.f51014h;
            if (iK == 0) {
                iK = k();
            }
            if (iK == 3) {
                X0(1);
            } else {
                if (iK == 1) {
                    X0(3);
                } else if (iK == 4 || iK == 2) {
                    this.f51019m--;
                    i10--;
                } else if (iK == 14 || iK == 10) {
                    d1();
                } else if (iK == 8 || iK == 12) {
                    a1('\'');
                } else if (iK == 9 || iK == 13) {
                    a1('\"');
                } else if (iK == 16) {
                    this.f51010d += this.f51016j;
                }
                this.f51014h = 0;
            }
            i10++;
            this.f51014h = 0;
        } while (i10 != 0);
        int[] iArr = this.f51021o;
        int i11 = this.f51019m;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f51020n[i11 - 1] = "null";
    }

    public String getPath() {
        return K(false);
    }

    int k() throws IOException {
        int iY0;
        int[] iArr = this.f51018l;
        int i10 = this.f51019m;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iY1 = y0(true);
            if (iY1 != 44) {
                if (iY1 != 59) {
                    if (iY1 != 93) {
                        throw f1("Unterminated array");
                    }
                    this.f51014h = 4;
                    return 4;
                }
                h();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5 && (iY0 = y0(true)) != 44) {
                    if (iY0 != 59) {
                        if (iY0 != 125) {
                            throw f1("Unterminated object");
                        }
                        this.f51014h = 2;
                        return 2;
                    }
                    h();
                }
                int iY2 = y0(true);
                if (iY2 == 34) {
                    this.f51014h = 13;
                    return 13;
                }
                if (iY2 == 39) {
                    h();
                    this.f51014h = 12;
                    return 12;
                }
                if (iY2 == 125) {
                    if (i11 == 5) {
                        throw f1("Expected name");
                    }
                    this.f51014h = 2;
                    return 2;
                }
                h();
                this.f51010d--;
                if (!U((char) iY2)) {
                    throw f1("Expected name");
                }
                this.f51014h = 14;
                return 14;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iY3 = y0(true);
                if (iY3 != 58) {
                    if (iY3 != 61) {
                        throw f1("Expected ':'");
                    }
                    h();
                    if (this.f51010d < this.f51011e || I(1)) {
                        char[] cArr = this.f51009c;
                        int i12 = this.f51010d;
                        if (cArr[i12] == '>') {
                            this.f51010d = i12 + 1;
                        }
                    }
                }
            } else if (i11 == 6) {
                if (this.f51008b) {
                    i();
                }
                this.f51018l[this.f51019m - 1] = 7;
            } else if (i11 == 7) {
                if (y0(false) == -1) {
                    this.f51014h = 17;
                    return 17;
                }
                h();
                this.f51010d--;
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iY4 = y0(true);
        if (iY4 == 34) {
            this.f51014h = 9;
            return 9;
        }
        if (iY4 == 39) {
            h();
            this.f51014h = 8;
            return 8;
        }
        if (iY4 != 44 && iY4 != 59) {
            if (iY4 == 91) {
                this.f51014h = 3;
                return 3;
            }
            if (iY4 != 93) {
                if (iY4 == 123) {
                    this.f51014h = 1;
                    return 1;
                }
                this.f51010d--;
                int iV0 = V0();
                if (iV0 != 0) {
                    return iV0;
                }
                int iW0 = W0();
                if (iW0 != 0) {
                    return iW0;
                }
                if (!U(this.f51009c[this.f51010d])) {
                    throw f1("Expected value");
                }
                h();
                this.f51014h = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f51014h = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw f1("Unexpected value");
        }
        h();
        this.f51010d--;
        this.f51014h = 7;
        return 7;
    }

    public long m0() throws IOException {
        int iK = this.f51014h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 15) {
            this.f51014h = 0;
            int[] iArr = this.f51021o;
            int i10 = this.f51019m - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f51015i;
        }
        if (iK == 16) {
            this.f51017k = new String(this.f51009c, this.f51010d, this.f51016j);
            this.f51010d += this.f51016j;
        } else {
            if (iK != 8 && iK != 9 && iK != 10) {
                throw new IllegalStateException("Expected a long but was " + N0() + W());
            }
            if (iK == 10) {
                this.f51017k = M0();
            } else {
                this.f51017k = H0(iK == 8 ? '\'' : '\"');
            }
            try {
                long j10 = Long.parseLong(this.f51017k);
                this.f51014h = 0;
                int[] iArr2 = this.f51021o;
                int i11 = this.f51019m - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return j10;
            } catch (NumberFormatException unused) {
            }
        }
        this.f51014h = 11;
        double d10 = Double.parseDouble(this.f51017k);
        long j11 = (long) d10;
        if (j11 != d10) {
            throw new NumberFormatException("Expected a long but was " + this.f51017k + W());
        }
        this.f51017k = null;
        this.f51014h = 0;
        int[] iArr3 = this.f51021o;
        int i12 = this.f51019m - 1;
        iArr3[i12] = iArr3[i12] + 1;
        return j11;
    }

    public String t0() throws IOException {
        String strH0;
        int iK = this.f51014h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 14) {
            strH0 = M0();
        } else if (iK == 12) {
            strH0 = H0('\'');
        } else {
            if (iK != 13) {
                throw new IllegalStateException("Expected a name but was " + N0() + W());
            }
            strH0 = H0('\"');
        }
        this.f51014h = 0;
        this.f51020n[this.f51019m - 1] = strH0;
        return strH0;
    }

    public String toString() {
        return getClass().getSimpleName() + W();
    }
}
