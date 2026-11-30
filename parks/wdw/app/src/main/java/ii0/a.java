package ii0;

import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import di0.f;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import p000kotlin.text.Typography;

/* JADX INFO: loaded from: classes4.dex */
public class a implements Closeable {
    private final Reader a;
    private long i;
    private int j;
    private String k;
    private int[] l;
    private String[] n;
    private int[] o;
    private boolean b = false;
    private final char[] c = new char[Defaults.RESPONSE_BODY_LIMIT];
    private int d = 0;
    private int e = 0;
    private int f = 0;
    private int g = 0;
    int h = 0;
    private int m = 1;

    /* JADX INFO: renamed from: ii0.a$a, reason: collision with other inner class name */
    class C0022a extends f {
        C0022a() {
        }

        @Override // di0.f
        public void a(a aVar) throws IOException {
            if (aVar instanceof ei0.f) {
                ((ei0.f) aVar).H1();
                return;
            }
            int iF = aVar.h;
            if (iF == 0) {
                iF = aVar.F();
            }
            if (iF == 13) {
                aVar.h = 9;
                return;
            }
            if (iF == 12) {
                aVar.h = 8;
                return;
            }
            if (iF == 14) {
                aVar.h = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + aVar.z0() + aVar.X());
        }
    }

    static {
        f.a = new C0022a();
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

    private void E() throws IOException {
        n0(true);
        int i = this.d;
        int i2 = i - 1;
        this.d = i2;
        if (i + 4 <= this.e || M(5)) {
            char[] cArr = this.c;
            if (cArr[i2] == ')' && cArr[i] == ']' && cArr[i + 1] == '}' && cArr[i + 2] == '\'' && cArr[i + 3] == '\n') {
                this.d += 5;
            }
        }
    }

    private int H0() throws IOException {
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
            str = SafeJsonPrimitive.NULL_STRING;
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.d + i2 >= this.e && !M(i2 + 1)) {
                return 0;
            }
            char c2 = this.c[this.d + i2];
            if (c2 != str.charAt(i2) && c2 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.d + length < this.e || M(length + 1)) && V(this.c[this.d + length])) {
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
    private int I0() throws IOException {
        char c;
        int i;
        char[] cArr = this.c;
        int i2 = this.d;
        int i3 = this.e;
        int i4 = 0;
        int i5 = 0;
        char c2 = 0;
        boolean z = false;
        int i6 = 1;
        long j = 0;
        while (true) {
            char c3 = 2;
            if (i2 + i5 != i3) {
                c = cArr[i2 + i5];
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
                            if (!V(c)) {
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
                            i6 &= (j > -922337203685477580L || (j == -922337203685477580L && j2 < j)) ? 1 : i;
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
                    i5++;
                    i4 = i;
                } else {
                    c3 = 6;
                    if (c2 != 5) {
                        return i;
                    }
                }
                c2 = c3;
                i5++;
                i4 = i;
            } else {
                if (i5 == cArr.length) {
                    return i4;
                }
                if (!M(i5 + 1)) {
                    i = i4;
                    break;
                }
                i2 = this.d;
                i3 = this.e;
                c = cArr[i2 + i5];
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
                    i5++;
                    i4 = i;
                } else {
                    c3 = 6;
                    if (c2 != 5) {
                        return i;
                    }
                }
                c2 = c3;
                i5++;
                i4 = i;
            }
        }
        if (c2 == 2 && i6 != 0 && ((j != Long.MIN_VALUE || z) && (j != 0 || !z))) {
            if (!z) {
                j = -j;
            }
            this.i = j;
            this.d += i5;
            this.h = 15;
            return 15;
        }
        if (c2 != 2 && c2 != 4 && c2 != 7) {
            return i;
        }
        this.j = i5;
        this.h = 16;
        return 16;
    }

    private void L0(int i) {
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

    private boolean M(int i) throws IOException {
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

    private char N0() throws IOException {
        int i;
        if (this.d == this.e && !M(1)) {
            throw m1("Unterminated escape sequence");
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
            throw m1("Invalid escape sequence");
        }
        if (i2 + 5 > this.e && !M(4)) {
            throw m1("Unterminated escape sequence");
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

    private boolean V(char c) throws IOException {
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
        q();
        return false;
    }

    private void g1(char c) throws IOException {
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
                    N0();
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
        } while (M(1));
        throw m1("Unterminated string");
    }

    private boolean h1(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.d + length > this.e && !M(length)) {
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

    private void j1() throws IOException {
        char c;
        do {
            if (this.d >= this.e && !M(1)) {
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

    private void k1() throws IOException {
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
                        q();
                    }
                    this.d += i;
                    return;
                }
                this.d = i2 + i;
            }
        } while (M(1));
    }

    private IOException m1(String str) throws IOException {
        throw new d(str + X());
    }

    private int n0(boolean z) throws IOException {
        char[] cArr = this.c;
        int i = this.d;
        int i2 = this.e;
        while (true) {
            if (i == i2) {
                this.d = i;
                if (!M(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + X());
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
                        boolean zM = M(2);
                        this.d++;
                        if (!zM) {
                        }
                        return c;
                    }
                    q();
                    int i4 = this.d;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.d = i4 + 1;
                        if (!h1("*/")) {
                            throw m1("Unterminated comment");
                        }
                        i = this.d + 2;
                        i2 = this.e;
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.d = i4 + 1;
                        j1();
                        i = this.d;
                        i2 = this.e;
                    }
                } else {
                    if (c != '#') {
                        this.d = i3;
                        return c;
                    }
                    this.d = i3;
                    q();
                    j1();
                    i = this.d;
                    i2 = this.e;
                }
            }
            i = i3;
        }
    }

    private void q() throws IOException {
        if (!this.b) {
            throw m1("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private String q0(char c) throws IOException {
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
                        int i5 = i2 + 1;
                        char c2 = cArr[i2];
                        if (c2 == c) {
                            this.d = i5;
                            int i6 = (i5 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i6);
                            }
                            sb.append(cArr, i, i6);
                            return sb.toString();
                        }
                        if (c2 == '\\') {
                            this.d = i5;
                            int i7 = i5 - i;
                            int i8 = i7 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i7 * 2, 16));
                            }
                            sb.append(cArr, i, i8);
                            sb.append(N0());
                            i2 = this.d;
                            i3 = this.e;
                        } else {
                            if (c2 == '\n') {
                                this.f++;
                                this.g = i5;
                            }
                            i2 = i5;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i2 - i) * 2, 16));
            }
            sb.append(cArr, i, i2 - i);
            this.d = i2;
        } while (M(1));
        throw m1("Unterminated string");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    private String y0() throws IOException {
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
                        q();
                    }
                    i = i2;
                } else if (i2 >= this.c.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(this.c, this.d, i2);
                    this.d += i2;
                    if (!M(1)) {
                    }
                } else if (!M(i2 + 1)) {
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

    int F() throws IOException {
        int iN0;
        int[] iArr = this.l;
        int i = this.m;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iN1 = n0(true);
            if (iN1 != 44) {
                if (iN1 != 59) {
                    if (iN1 != 93) {
                        throw m1("Unterminated array");
                    }
                    this.h = 4;
                    return 4;
                }
                q();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5 && (iN0 = n0(true)) != 44) {
                    if (iN0 != 59) {
                        if (iN0 != 125) {
                            throw m1("Unterminated object");
                        }
                        this.h = 2;
                        return 2;
                    }
                    q();
                }
                int iN2 = n0(true);
                if (iN2 == 34) {
                    this.h = 13;
                    return 13;
                }
                if (iN2 == 39) {
                    q();
                    this.h = 12;
                    return 12;
                }
                if (iN2 == 125) {
                    if (i2 == 5) {
                        throw m1("Expected name");
                    }
                    this.h = 2;
                    return 2;
                }
                q();
                this.d--;
                if (!V((char) iN2)) {
                    throw m1("Expected name");
                }
                this.h = 14;
                return 14;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iN3 = n0(true);
                if (iN3 != 58) {
                    if (iN3 != 61) {
                        throw m1("Expected ':'");
                    }
                    q();
                    if (this.d < this.e || M(1)) {
                        char[] cArr = this.c;
                        int i3 = this.d;
                        if (cArr[i3] == '>') {
                            this.d = i3 + 1;
                        }
                    }
                }
            } else if (i2 == 6) {
                if (this.b) {
                    E();
                }
                this.l[this.m - 1] = 7;
            } else if (i2 == 7) {
                if (n0(false) == -1) {
                    this.h = 17;
                    return 17;
                }
                q();
                this.d--;
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iN4 = n0(true);
        if (iN4 == 34) {
            this.h = 9;
            return 9;
        }
        if (iN4 == 39) {
            q();
            this.h = 8;
            return 8;
        }
        if (iN4 != 44 && iN4 != 59) {
            if (iN4 == 91) {
                this.h = 3;
                return 3;
            }
            if (iN4 != 93) {
                if (iN4 == 123) {
                    this.h = 1;
                    return 1;
                }
                this.d--;
                int iH0 = H0();
                if (iH0 != 0) {
                    return iH0;
                }
                int iI0 = I0();
                if (iI0 != 0) {
                    return iI0;
                }
                if (!V(this.c[this.d])) {
                    throw m1("Expected value");
                }
                q();
                this.h = 10;
                return 10;
            }
            if (i2 == 1) {
                this.h = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            throw m1("Unexpected value");
        }
        q();
        this.d--;
        this.h = 7;
        return 7;
    }

    public void H() throws IOException {
        int iF = this.h;
        if (iF == 0) {
            iF = F();
        }
        if (iF != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + z0() + X());
        }
        int i = this.m;
        this.m = i - 1;
        int[] iArr = this.o;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.h = 0;
    }

    public void K() throws IOException {
        int iF = this.h;
        if (iF == 0) {
            iF = F();
        }
        if (iF != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + z0() + X());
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

    public boolean Q() throws IOException {
        int iF = this.h;
        if (iF == 0) {
            iF = F();
        }
        return (iF == 2 || iF == 4) ? false : true;
    }

    public final void S0(boolean z) {
        this.b = z;
    }

    public final boolean U() {
        return this.b;
    }

    String X() {
        return " at line " + (this.f + 1) + " column " + ((this.d - this.g) + 1) + " path " + getPath();
    }

    public void b() throws IOException {
        int iF = this.h;
        if (iF == 0) {
            iF = F();
        }
        if (iF == 3) {
            L0(1);
            this.o[this.m - 1] = 0;
            this.h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + z0() + X());
        }
    }

    public boolean b0() throws IOException {
        int iF = this.h;
        if (iF == 0) {
            iF = F();
        }
        if (iF == 5) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iF == 6) {
            this.h = 0;
            int[] iArr2 = this.o;
            int i2 = this.m - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + z0() + X());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.h = 0;
        this.l[0] = 8;
        this.m = 1;
        this.a.close();
    }

    public double d0() throws IOException {
        int iF = this.h;
        if (iF == 0) {
            iF = F();
        }
        if (iF == 15) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iF == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else if (iF == 8 || iF == 9) {
            this.k = q0(iF == 8 ? '\'' : Typography.quote);
        } else if (iF == 10) {
            this.k = y0();
        } else if (iF != 11) {
            throw new IllegalStateException("Expected a double but was " + z0() + X());
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        if (!this.b && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new d("JSON forbids NaN and infinities: " + d + X());
        }
        this.k = null;
        this.h = 0;
        int[] iArr2 = this.o;
        int i2 = this.m - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public String getPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.dollar);
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.l[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.o[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = this.n[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public int i0() throws IOException {
        int iF = this.h;
        if (iF == 0) {
            iF = F();
        }
        if (iF == 15) {
            long j = this.i;
            int i = (int) j;
            if (j == i) {
                this.h = 0;
                int[] iArr = this.o;
                int i2 = this.m - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new NumberFormatException("Expected an int but was " + this.i + X());
        }
        if (iF == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else {
            if (iF != 8 && iF != 9 && iF != 10) {
                throw new IllegalStateException("Expected an int but was " + z0() + X());
            }
            if (iF == 10) {
                this.k = y0();
            } else {
                this.k = q0(iF == 8 ? '\'' : Typography.quote);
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
            throw new NumberFormatException("Expected an int but was " + this.k + X());
        }
        this.k = null;
        this.h = 0;
        int[] iArr3 = this.o;
        int i6 = this.m - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public long j0() throws IOException {
        int iF = this.h;
        if (iF == 0) {
            iF = F();
        }
        if (iF == 15) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iF == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else {
            if (iF != 8 && iF != 9 && iF != 10) {
                throw new IllegalStateException("Expected a long but was " + z0() + X());
            }
            if (iF == 10) {
                this.k = y0();
            } else {
                this.k = q0(iF == 8 ? '\'' : Typography.quote);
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
            throw new NumberFormatException("Expected a long but was " + this.k + X());
        }
        this.k = null;
        this.h = 0;
        int[] iArr3 = this.o;
        int i3 = this.m - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    public void l1() throws IOException {
        int i = 0;
        do {
            int iF = this.h;
            if (iF == 0) {
                iF = F();
            }
            if (iF == 3) {
                L0(1);
            } else {
                if (iF == 1) {
                    L0(3);
                } else if (iF == 4 || iF == 2) {
                    this.m--;
                    i--;
                } else if (iF == 14 || iF == 10) {
                    k1();
                } else if (iF == 8 || iF == 12) {
                    g1('\'');
                } else if (iF == 9 || iF == 13) {
                    g1(Typography.quote);
                } else if (iF == 16) {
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
        this.n[i2 - 1] = SafeJsonPrimitive.NULL_STRING;
    }

    public String m0() throws IOException {
        String strQ0;
        int iF = this.h;
        if (iF == 0) {
            iF = F();
        }
        if (iF == 14) {
            strQ0 = y0();
        } else if (iF == 12) {
            strQ0 = q0('\'');
        } else {
            if (iF != 13) {
                throw new IllegalStateException("Expected a name but was " + z0() + X());
            }
            strQ0 = q0(Typography.quote);
        }
        this.h = 0;
        this.n[this.m - 1] = strQ0;
        return strQ0;
    }

    public void n() throws IOException {
        int iF = this.h;
        if (iF == 0) {
            iF = F();
        }
        if (iF == 1) {
            L0(3);
            this.h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + z0() + X());
        }
    }

    public void o0() throws IOException {
        int iF = this.h;
        if (iF == 0) {
            iF = F();
        }
        if (iF == 7) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + z0() + X());
    }

    public String toString() {
        return getClass().getSimpleName() + X();
    }

    public String u0() throws IOException {
        String str;
        int iF = this.h;
        if (iF == 0) {
            iF = F();
        }
        if (iF == 10) {
            str = y0();
        } else if (iF == 8) {
            str = q0('\'');
        } else if (iF == 9) {
            str = q0(Typography.quote);
        } else if (iF == 11) {
            str = this.k;
            this.k = null;
        } else if (iF == 15) {
            str = Long.toString(this.i);
        } else {
            if (iF != 16) {
                throw new IllegalStateException("Expected a string but was " + z0() + X());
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

    public b z0() throws IOException {
        int iF = this.h;
        if (iF == 0) {
            iF = F();
        }
        switch (iF) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case AgentLog.DEBUG /* 5 */:
            case 6:
                return b.BOOLEAN;
            case RRWebMouseInteractionType.TOUCH_START /* 7 */:
                return b.NULL;
            case 8:
            case RRWebMouseInteractionType.TOUCH_END /* 9 */:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case FriendUtils.CANNOT_HAVE_DISNEY_ACCOUNT_AGE /* 13 */:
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
}
