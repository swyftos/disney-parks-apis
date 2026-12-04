package p064v6;

import com.google.gson.internal.bind.b;
import com.google.gson.stream.MalformedJsonException;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import p053s6.e;

/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a implements Closeable {
    private final Reader a;
    private long i;
    private int j;
    private String k;
    private int[] l;
    private String[] n;
    private int[] o;
    private boolean b = false;
    private final char[] c = new char[1024];
    private int d = 0;
    private int e = 0;
    private int f = 0;
    private int g = 0;
    int h = 0;
    private int m = 1;

    /* JADX INFO: renamed from: v6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JsonReader.java */
    class C0119a extends e {
        C0119a() {
        }

        @Override // p053s6.e
        public void a(a aVar) throws IOException {
            if (aVar instanceof b) {
                ((b) aVar).k1();
                return;
            }
            int iK = aVar.h;
            if (iK == 0) {
                iK = aVar.k();
            }
            if (iK == 13) {
                aVar.h = 9;
                return;
            }
            if (iK == 12) {
                aVar.h = 8;
                return;
            }
            if (iK == 14) {
                aVar.h = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + aVar.U0() + aVar.Y());
        }
    }

    static {
        e.a = new C0119a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.l = iArr;
        iArr[0] = 6;
        this.n = new String[32];
        this.o = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.a = reader;
    }

    private int E0(boolean z) throws IOException {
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
                    throw new EOFException("End of input" + Y());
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
                    h();
                    int i4 = this.d;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.d = i4 + 1;
                        if (!b1("*/")) {
                            throw f1("Unterminated comment");
                        }
                        i = this.d + 2;
                        i2 = this.e;
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.d = i4 + 1;
                        c1();
                        i = this.d;
                        i2 = this.e;
                    }
                } else {
                    if (c != '#') {
                        this.d = i3;
                        return c;
                    }
                    this.d = i3;
                    h();
                    c1();
                    i = this.d;
                    i2 = this.e;
                }
            }
            i = i3;
        }
    }

    private String K0(char c) throws IOException {
        int i;
        char[] cArr = this.c;
        StringBuilder sb = null;
        do {
            int i2 = this.d;
            int i3 = this.e;
            while (true) {
                int i4 = i3;
                i = i2;
                while (true) {
                    if (i2 < i4) {
                        int i9 = i2 + 1;
                        char c2 = cArr[i2];
                        if (c2 == c) {
                            this.d = i9;
                            int i10 = (i9 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i10);
                            }
                            sb.append(cArr, i, i10);
                            return sb.toString();
                        }
                        if (c2 == '\\') {
                            this.d = i9;
                            int i11 = i9 - i;
                            int i12 = i11 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i11 * 2, 16));
                            }
                            sb.append(cArr, i, i12);
                            sb.append(Y0());
                            i2 = this.d;
                            i3 = this.e;
                        } else {
                            if (c2 == '\n') {
                                this.f++;
                                this.g = i9;
                            }
                            i2 = i9;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i2 - i) * 2, 16));
            }
            sb.append(cArr, i, i2 - i);
            this.d = i2;
        } while (O(1));
        throw f1("Unterminated string");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    private String N0() throws IOException {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.d;
                if (i3 + i2 < this.e) {
                    char c = this.c[i3 + i2];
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
                        h();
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

    private boolean O(int i) throws IOException {
        int i2;
        int i3;
        char[] cArr = this.c;
        int i4 = this.g;
        int i9 = this.d;
        this.g = i4 - i9;
        int i10 = this.e;
        if (i10 != i9) {
            int i11 = i10 - i9;
            this.e = i11;
            System.arraycopy(cArr, i9, cArr, 0, i11);
        } else {
            this.e = 0;
        }
        this.d = 0;
        do {
            Reader reader = this.a;
            int i12 = this.e;
            int i13 = reader.read(cArr, i12, cArr.length - i12);
            if (i13 == -1) {
                return false;
            }
            i2 = this.e + i13;
            this.e = i2;
            if (this.f == 0 && (i3 = this.g) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.d++;
                this.g = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    private String P(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = 0;
        while (true) {
            int i2 = this.m;
            if (i >= i2) {
                return sb.toString();
            }
            int i3 = this.l[i];
            if (i3 == 1 || i3 == 2) {
                int i4 = this.o[i];
                if (z && i4 > 0 && i == i2 - 1) {
                    i4--;
                }
                sb.append('[');
                sb.append(i4);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = this.n[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    private boolean U(char c) throws IOException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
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
        int i;
        char c = this.c[this.d];
        if (c == 't' || c == 'T') {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (c == 'f' || c == 'F') {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (c != 'n' && c != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.d + i2 >= this.e && !O(i2 + 1)) {
                return 0;
            }
            char c2 = this.c[this.d + i2];
            if (c2 != str.charAt(i2) && c2 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.d + length < this.e || O(length + 1)) && U(this.c[this.d + length])) {
            return 0;
        }
        this.d += length;
        this.h = i;
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:85:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00da  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e1  */
    private int W0() throws IOException {
        char c;
        int i;
        char[] cArr = this.c;
        int i2 = this.d;
        int i3 = this.e;
        int i4 = 0;
        int i9 = 0;
        char c2 = 0;
        boolean z = false;
        int i10 = 1;
        long j = 0;
        while (true) {
            char c3 = 2;
            if (i2 + i9 != i3) {
                c = cArr[i2 + i9];
                i = i4;
                if (c != '+') {
                    if (c != 'E' || c == 'e') {
                        if (c2 == 2 && c2 != 4) {
                            return i;
                        }
                        c2 = 5;
                    } else if (c == '-') {
                        c3 = 6;
                        if (c2 == 0) {
                            c2 = 1;
                            z = true;
                        } else if (c2 != 5) {
                            return i;
                        }
                    } else if (c != '.') {
                        if (c < '0' || c > '9') {
                            if (!U(c)) {
                                break;
                            }
                            return i;
                        }
                        if (c2 == 1 || c2 == 0) {
                            j = -(c - '0');
                        } else if (c2 == 2) {
                            if (j == 0) {
                                return i;
                            }
                            long j2 = (10 * j) - ((long) (c - '0'));
                            i10 &= (j > -922337203685477580L || (j == -922337203685477580L && j2 < j)) ? 1 : i;
                            j = j2;
                        } else if (c2 == 3) {
                            c2 = 4;
                        } else if (c2 == 5 || c2 == 6) {
                            c2 = 7;
                        }
                    } else {
                        if (c2 != 2) {
                            return i;
                        }
                        c2 = 3;
                    }
                    i9++;
                    i4 = i;
                } else {
                    c3 = 6;
                    if (c2 != 5) {
                        return i;
                    }
                }
                c2 = c3;
                i9++;
                i4 = i;
            } else {
                if (i9 == cArr.length) {
                    return i4;
                }
                if (!O(i9 + 1)) {
                    i = i4;
                    break;
                }
                i2 = this.d;
                i3 = this.e;
                c = cArr[i2 + i9];
                i = i4;
                if (c != '+') {
                    if (c != 'E') {
                        if (c2 == 2) {
                        }
                        c2 = 5;
                    } else {
                        if (c2 == 2) {
                        }
                        c2 = 5;
                    }
                    i9++;
                    i4 = i;
                } else {
                    c3 = 6;
                    if (c2 != 5) {
                        return i;
                    }
                }
                c2 = c3;
                i9++;
                i4 = i;
            }
        }
        if (c2 == 2 && i10 != 0 && ((j != Long.MIN_VALUE || z) && (j != 0 || !z))) {
            if (!z) {
                j = -j;
            }
            this.i = j;
            this.d += i9;
            this.h = 15;
            return 15;
        }
        if (c2 != 2 && c2 != 4 && c2 != 7) {
            return i;
        }
        this.j = i9;
        this.h = 16;
        return 16;
    }

    private void X0(int i) {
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

    private char Y0() throws IOException {
        int i;
        if (this.d == this.e && !O(1)) {
            throw f1("Unterminated escape sequence");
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
            throw f1("Invalid escape sequence");
        }
        if (i2 + 5 > this.e && !O(4)) {
            throw f1("Unterminated escape sequence");
        }
        int i4 = this.d;
        int i9 = i4 + 4;
        char c2 = 0;
        while (i4 < i9) {
            char c3 = this.c[i4];
            char c4 = (char) (c2 << 4);
            if (c3 >= '0' && c3 <= '9') {
                i = c3 - '0';
            } else if (c3 >= 'a' && c3 <= 'f') {
                i = c3 - 'W';
            } else {
                if (c3 < 'A' || c3 > 'F') {
                    throw new NumberFormatException("\\u" + new String(this.c, this.d, 4));
                }
                i = c3 - '7';
            }
            c2 = (char) (c4 + i);
            i4++;
        }
        this.d += 4;
        return c2;
    }

    private void a1(char c) throws IOException {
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
                    Y0();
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
        throw f1("Unterminated string");
    }

    private boolean b1(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.d + length > this.e && !O(length)) {
                return false;
            }
            char[] cArr = this.c;
            int i = this.d;
            if (cArr[i] != '\n') {
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.c[this.d + i2] == str.charAt(i2)) {
                    }
                }
                return true;
            }
            this.f++;
            this.g = i + 1;
            this.d++;
        }
    }

    private void c1() throws IOException {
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

    private void d1() throws IOException {
        do {
            int i = 0;
            while (true) {
                int i2 = this.d;
                if (i2 + i < this.e) {
                    char c = this.c[i2 + i];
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
                                                    i++;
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
                    this.d += i;
                    return;
                }
                this.d = i2 + i;
            }
        } while (O(1));
    }

    private IOException f1(String str) throws IOException {
        throw new MalformedJsonException(str + Y());
    }

    private void h() throws IOException {
        if (!this.b) {
            throw f1("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void i() throws IOException {
        E0(true);
        int i = this.d;
        this.d = i - 1;
        if (i + 4 <= this.e || O(5)) {
            int i2 = this.d;
            char[] cArr = this.c;
            if (cArr[i2] == ')' && cArr[i2 + 1] == ']' && cArr[i2 + 2] == '}' && cArr[i2 + 3] == '\'' && cArr[i2 + 4] == '\n') {
                this.d = i2 + 5;
            }
        }
    }

    public void E() throws IOException {
        int iK = this.h;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + U0() + Y());
        }
        int i = this.m;
        this.m = i - 1;
        int[] iArr = this.o;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.h = 0;
    }

    public void F0() throws IOException {
        int iK = this.h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 7) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + U0() + Y());
    }

    public void G() throws IOException {
        int iK = this.h;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + U0() + Y());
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

    public String L0() throws IOException {
        String str;
        int iK = this.h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 10) {
            str = N0();
        } else if (iK == 8) {
            str = K0('\'');
        } else if (iK == 9) {
            str = K0('\"');
        } else if (iK == 11) {
            str = this.k;
            this.k = null;
        } else if (iK == 15) {
            str = Long.toString(this.i);
        } else {
            if (iK != 16) {
                throw new IllegalStateException("Expected a string but was " + U0() + Y());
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

    public String Q() {
        return P(true);
    }

    public boolean R() throws IOException {
        int iK = this.h;
        if (iK == 0) {
            iK = k();
        }
        return (iK == 2 || iK == 4 || iK == 17) ? false : true;
    }

    public final boolean T() {
        return this.b;
    }

    public b U0() throws IOException {
        int iK = this.h;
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
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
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

    String Y() {
        return " at line " + (this.f + 1) + " column " + ((this.d - this.g) + 1) + " path " + getPath();
    }

    public boolean Z() throws IOException {
        int iK = this.h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 5) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iK == 6) {
            this.h = 0;
            int[] iArr2 = this.o;
            int i2 = this.m - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + U0() + Y());
    }

    public final void Z0(boolean z) {
        this.b = z;
    }

    public void a() throws IOException {
        int iK = this.h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 3) {
            X0(1);
            this.o[this.m - 1] = 0;
            this.h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + U0() + Y());
        }
    }

    public double b0() throws IOException {
        int iK = this.h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 15) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iK == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else if (iK == 8 || iK == 9) {
            this.k = K0(iK == 8 ? '\'' : '\"');
        } else if (iK == 10) {
            this.k = N0();
        } else if (iK != 11) {
            throw new IllegalStateException("Expected a double but was " + U0() + Y());
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        if (!this.b && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d + Y());
        }
        this.k = null;
        this.h = 0;
        int[] iArr2 = this.o;
        int i2 = this.m - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public void c() throws IOException {
        int iK = this.h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 1) {
            X0(3);
            this.h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + U0() + Y());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.h = 0;
        this.l[0] = 8;
        this.m = 1;
        this.a.close();
    }

    public void e1() throws IOException {
        int i = 0;
        do {
            int iK = this.h;
            if (iK == 0) {
                iK = k();
            }
            if (iK == 3) {
                X0(1);
            } else {
                if (iK == 1) {
                    X0(3);
                } else if (iK == 4 || iK == 2) {
                    this.m--;
                    i--;
                } else if (iK == 14 || iK == 10) {
                    d1();
                } else if (iK == 8 || iK == 12) {
                    a1('\'');
                } else if (iK == 9 || iK == 13) {
                    a1('\"');
                } else if (iK == 16) {
                    this.d += this.j;
                }
                this.h = 0;
            }
            i++;
            this.h = 0;
        } while (i != 0);
        int[] iArr = this.o;
        int i2 = this.m;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.n[i2 - 1] = "null";
    }

    public String getPath() {
        return P(false);
    }

    public int j0() throws IOException {
        int iK = this.h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 15) {
            long j = this.i;
            int i = (int) j;
            if (j == i) {
                this.h = 0;
                int[] iArr = this.o;
                int i2 = this.m - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new NumberFormatException("Expected an int but was " + this.i + Y());
        }
        if (iK == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else {
            if (iK != 8 && iK != 9 && iK != 10) {
                throw new IllegalStateException("Expected an int but was " + U0() + Y());
            }
            if (iK == 10) {
                this.k = N0();
            } else {
                this.k = K0(iK == 8 ? '\'' : '\"');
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
        int i9 = (int) d;
        if (i9 != d) {
            throw new NumberFormatException("Expected an int but was " + this.k + Y());
        }
        this.k = null;
        this.h = 0;
        int[] iArr3 = this.o;
        int i10 = this.m - 1;
        iArr3[i10] = iArr3[i10] + 1;
        return i9;
    }

    int k() throws IOException {
        int iE0;
        int[] iArr = this.l;
        int i = this.m;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iE1 = E0(true);
            if (iE1 != 44) {
                if (iE1 != 59) {
                    if (iE1 != 93) {
                        throw f1("Unterminated array");
                    }
                    this.h = 4;
                    return 4;
                }
                h();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5 && (iE0 = E0(true)) != 44) {
                    if (iE0 != 59) {
                        if (iE0 != 125) {
                            throw f1("Unterminated object");
                        }
                        this.h = 2;
                        return 2;
                    }
                    h();
                }
                int iE2 = E0(true);
                if (iE2 == 34) {
                    this.h = 13;
                    return 13;
                }
                if (iE2 == 39) {
                    h();
                    this.h = 12;
                    return 12;
                }
                if (iE2 == 125) {
                    if (i2 == 5) {
                        throw f1("Expected name");
                    }
                    this.h = 2;
                    return 2;
                }
                h();
                this.d--;
                if (!U((char) iE2)) {
                    throw f1("Expected name");
                }
                this.h = 14;
                return 14;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iE3 = E0(true);
                if (iE3 != 58) {
                    if (iE3 != 61) {
                        throw f1("Expected ':'");
                    }
                    h();
                    if (this.d < this.e || O(1)) {
                        char[] cArr = this.c;
                        int i3 = this.d;
                        if (cArr[i3] == '>') {
                            this.d = i3 + 1;
                        }
                    }
                }
            } else if (i2 == 6) {
                if (this.b) {
                    i();
                }
                this.l[this.m - 1] = 7;
            } else if (i2 == 7) {
                if (E0(false) == -1) {
                    this.h = 17;
                    return 17;
                }
                h();
                this.d--;
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iE4 = E0(true);
        if (iE4 == 34) {
            this.h = 9;
            return 9;
        }
        if (iE4 == 39) {
            h();
            this.h = 8;
            return 8;
        }
        if (iE4 != 44 && iE4 != 59) {
            if (iE4 == 91) {
                this.h = 3;
                return 3;
            }
            if (iE4 != 93) {
                if (iE4 == 123) {
                    this.h = 1;
                    return 1;
                }
                this.d--;
                int iV0 = V0();
                if (iV0 != 0) {
                    return iV0;
                }
                int iW0 = W0();
                if (iW0 != 0) {
                    return iW0;
                }
                if (!U(this.c[this.d])) {
                    throw f1("Expected value");
                }
                h();
                this.h = 10;
                return 10;
            }
            if (i2 == 1) {
                this.h = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            throw f1("Unexpected value");
        }
        h();
        this.d--;
        this.h = 7;
        return 7;
    }

    public long q0() throws IOException {
        int iK = this.h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 15) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iK == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else {
            if (iK != 8 && iK != 9 && iK != 10) {
                throw new IllegalStateException("Expected a long but was " + U0() + Y());
            }
            if (iK == 10) {
                this.k = N0();
            } else {
                this.k = K0(iK == 8 ? '\'' : '\"');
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
            throw new NumberFormatException("Expected a long but was " + this.k + Y());
        }
        this.k = null;
        this.h = 0;
        int[] iArr3 = this.o;
        int i3 = this.m - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    public String toString() {
        return getClass().getSimpleName() + Y();
    }

    public String w0() throws IOException {
        String strK0;
        int iK = this.h;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 14) {
            strK0 = N0();
        } else if (iK == 12) {
            strK0 = K0('\'');
        } else {
            if (iK != 13) {
                throw new IllegalStateException("Expected a name but was " + U0() + Y());
            }
            strK0 = K0('\"');
        }
        this.h = 0;
        this.n[this.m - 1] = strK0;
        return strK0;
    }
}
