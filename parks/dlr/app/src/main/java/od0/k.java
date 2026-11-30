package od0;

import com.newrelic.agent.android.analytics.AnalyticsEvent;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class k {
    static final char[] a = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_'};

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[m.values().length];
            b = iArr;
            try {
                iArr[m.FORCE_SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[m.FORCE_RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[d.values().length];
            a = iArr2;
            try {
                iArr2[d.ASCII.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[d.B256.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[d.C40.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[d.TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[d.X12.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[d.EDF.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private static final class b {
        private static final int[] g = {3, 5, 8, 10, 12, 16, 18, 22, 30, 32, 36, 44, 49, 62, 86, 114, 144, 174, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};
        private static final int[] h = {3, 5, 8, 12, 18, 22, 30, 36, 44, 62, 86, 114, 144, 174, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};
        private static final int[] i = {5, 10, 16, 33, 32, 49};
        private final c a;
        private final d b;
        private final int c;
        private final int d;
        private final b e;
        private final int f;

        /* synthetic */ b(c cVar, d dVar, int i2, int i3, b bVar, a aVar) {
            this(cVar, dVar, i2, i3, bVar);
        }

        static byte[] h(int i2) {
            return new byte[]{(byte) i2};
        }

        static byte[] i(int i2, int i3) {
            return new byte[]{(byte) i2, (byte) i3};
        }

        private static int j(boolean z, int i2, char c, int i3) {
            if (c == i3) {
                return 27;
            }
            if (z) {
                if (c <= 31) {
                    return c;
                }
                if (c == ' ') {
                    return 3;
                }
                if (c <= '/') {
                    return c - '!';
                }
                if (c <= '9') {
                    return c - ',';
                }
                if (c <= '@') {
                    return c - '+';
                }
                if (c <= 'Z') {
                    return c - '3';
                }
                if (c <= '_') {
                    return c - 'E';
                }
                return c <= 127 ? c - '`' : c;
            }
            if (c == 0) {
                return 0;
            }
            if (i2 == 0 && c <= 3) {
                return c - 1;
            }
            if (i2 == 1 && c <= 31) {
                return c;
            }
            if (c == ' ') {
                return 3;
            }
            if (c >= '!' && c <= '/') {
                return c - '!';
            }
            if (c >= '0' && c <= '9') {
                return c - ',';
            }
            if (c >= ':' && c <= '@') {
                return c - '+';
            }
            if (c >= 'A' && c <= 'Z') {
                return c - '@';
            }
            if (c >= '[' && c <= '_') {
                return c - 'E';
            }
            if (c == '`') {
                return 0;
            }
            if (c < 'a' || c > 'z') {
                return (c < '{' || c > 127) ? c : c - '`';
            }
            return c - 'S';
        }

        static int v(char c, boolean z, int i2) {
            if (z && k.l(c)) {
                return 0;
            }
            if (!z && k.n(c)) {
                return 0;
            }
            if (z && k.m(c, i2)) {
                return 1;
            }
            return (z || !k.o(c, i2)) ? 2 : 1;
        }

        private static int w(char c) {
            if (c == '\r') {
                return 0;
            }
            if (c == '*') {
                return 1;
            }
            if (c == '>') {
                return 2;
            }
            if (c == ' ') {
                return 3;
            }
            if (c < '0' || c > '9') {
                return (c < 'A' || c > 'Z') ? c : c - '3';
            }
            return c - ',';
        }

        static void y(byte[] bArr, int i2, int i3, int i4, int i5) {
            int i6 = ((i3 & 255) * 1600) + ((i4 & 255) * 40) + (i5 & 255) + 1;
            bArr[i2] = (byte) (i6 / 256);
            bArr[i2 + 1] = (byte) (i6 % 256);
        }

        int g() {
            int i2 = 0;
            while (this != null && this.b == d.B256 && i2 <= 250) {
                i2++;
                this = this.e;
            }
            return i2;
        }

        byte[] k(boolean z, int i2) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < this.d; i3++) {
                char cCharAt = this.a.charAt(this.c + i3);
                if ((z && j.h(cCharAt)) || (!z && j.j(cCharAt))) {
                    arrayList.add(Byte.valueOf((byte) j(z, 0, cCharAt, i2)));
                } else if (k.k(cCharAt, i2)) {
                    char c = (char) ((cCharAt & 255) - 128);
                    if (!(z && j.h(c)) && (z || !j.j(c))) {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        int iV = v(c, z, i2);
                        arrayList.add(Byte.valueOf((byte) iV));
                        arrayList.add(Byte.valueOf((byte) j(z, iV, c, i2)));
                    } else {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        arrayList.add(Byte.valueOf((byte) j(z, 0, c, i2)));
                    }
                } else {
                    int iV2 = v(cCharAt, z, i2);
                    arrayList.add(Byte.valueOf((byte) iV2));
                    arrayList.add(Byte.valueOf((byte) j(z, iV2, cCharAt, i2)));
                }
            }
            if (arrayList.size() % 3 != 0) {
                arrayList.add((byte) 0);
            }
            byte[] bArr = new byte[(arrayList.size() / 3) * 2];
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList.size(); i5 += 3) {
                y(bArr, i4, ((Byte) arrayList.get(i5)).byteValue() & 255, ((Byte) arrayList.get(i5 + 1)).byteValue() & 255, ((Byte) arrayList.get(i5 + 2)).byteValue() & 255);
                i4 += 2;
            }
            return bArr;
        }

        int l(int i2) {
            return r(i2) - i2;
        }

        byte[] m() {
            switch (a.a[this.b.ordinal()]) {
                case 1:
                    if (this.a.b(this.c)) {
                        return i(241, this.a.a(this.c) + 1);
                    }
                    if (k.k(this.a.charAt(this.c), this.a.f())) {
                        return i(235, this.a.charAt(this.c) - 127);
                    }
                    if (this.d == 2) {
                        return h(((this.a.charAt(this.c) - '0') * 10) + this.a.charAt(this.c + 1) + 82);
                    }
                    return this.a.h(this.c) ? h(232) : h(this.a.charAt(this.c) + 1);
                case 2:
                    return h(this.a.charAt(this.c));
                case 3:
                    return k(true, this.a.f());
                case 4:
                    return k(false, this.a.f());
                case 5:
                    return x();
                case 6:
                    return n();
                default:
                    return new byte[0];
            }
        }

        byte[] n() {
            int iCeil = (int) Math.ceil(((double) this.d) / 4.0d);
            byte[] bArr = new byte[iCeil * 3];
            int i2 = this.c;
            int iMin = Math.min((this.d + i2) - 1, this.a.length() - 1);
            for (int i3 = 0; i3 < iCeil; i3 += 3) {
                int[] iArr = new int[4];
                for (int i4 = 0; i4 < 4; i4++) {
                    if (i2 <= iMin) {
                        iArr[i4] = this.a.charAt(i2) & '?';
                        i2++;
                    } else {
                        iArr[i4] = i2 == iMin + 1 ? 31 : 0;
                    }
                }
                int i5 = (iArr[0] << 18) | (iArr[1] << 12) | (iArr[2] << 6) | iArr[3];
                bArr[i3] = (byte) ((i5 >> 16) & 255);
                bArr[i3 + 1] = (byte) ((i5 >> 8) & 255);
                bArr[i3 + 2] = (byte) (i5 & 255);
            }
            return bArr;
        }

        d o() {
            if (this.b == d.EDF) {
                if (this.d < 4) {
                    return d.ASCII;
                }
                int iP = p();
                if (iP > 0 && l(this.f + iP) <= 2 - iP) {
                    return d.ASCII;
                }
            }
            d dVar = this.b;
            if (dVar == d.C40 || dVar == d.TEXT || dVar == d.X12) {
                if (this.c + this.d >= this.a.length() && l(this.f) == 0) {
                    return d.ASCII;
                }
                if (p() == 1 && l(this.f + 1) == 0) {
                    return d.ASCII;
                }
            }
            return this.b;
        }

        int p() {
            int length = this.a.length();
            int i2 = this.c + this.d;
            int i3 = length - i2;
            if (i3 <= 4 && i2 < length) {
                if (i3 == 1) {
                    return k.k(this.a.charAt(i2), this.a.f()) ? 0 : 1;
                }
                if (i3 == 2) {
                    if (!k.k(this.a.charAt(i2), this.a.f())) {
                        int i4 = i2 + 1;
                        if (!k.k(this.a.charAt(i4), this.a.f())) {
                            return (j.f(this.a.charAt(i2)) && j.f(this.a.charAt(i4))) ? 1 : 2;
                        }
                    }
                    return 0;
                }
                if (i3 == 3) {
                    if (j.f(this.a.charAt(i2)) && j.f(this.a.charAt(i2 + 1)) && !k.k(this.a.charAt(i2 + 2), this.a.f())) {
                        return 2;
                    }
                    return (j.f(this.a.charAt(i2 + 1)) && j.f(this.a.charAt(i2 + 2)) && !k.k(this.a.charAt(i2), this.a.f())) ? 2 : 0;
                }
                if (j.f(this.a.charAt(i2)) && j.f(this.a.charAt(i2 + 1)) && j.f(this.a.charAt(i2 + 2)) && j.f(this.a.charAt(i2 + 3))) {
                    return 2;
                }
            }
            return 0;
        }

        byte[] q() {
            int[] iArr = a.a;
            switch (iArr[t().ordinal()]) {
                case 1:
                case 2:
                    int i2 = iArr[this.b.ordinal()];
                    if (i2 == 2) {
                        return h(231);
                    }
                    if (i2 == 3) {
                        return h(230);
                    }
                    if (i2 == 4) {
                        return h(239);
                    }
                    if (i2 == 5) {
                        return h(238);
                    }
                    if (i2 == 6) {
                        return h(240);
                    }
                    break;
                case 3:
                case 4:
                case 5:
                    if (this.b != t()) {
                        switch (iArr[this.b.ordinal()]) {
                            case 1:
                                return h(254);
                            case 2:
                                return i(254, 231);
                            case 3:
                                return i(254, 230);
                            case 4:
                                return i(254, 239);
                            case 5:
                                return i(254, 238);
                            case 6:
                                return i(254, 240);
                        }
                    }
                    break;
            }
            return new byte[0];
        }

        int r(int i2) {
            int i3 = a.b[this.a.l().ordinal()];
            if (i3 == 1) {
                for (int i4 : h) {
                    if (i4 >= i2) {
                        return i4;
                    }
                }
            } else if (i3 == 2) {
                for (int i5 : i) {
                    if (i5 >= i2) {
                        return i5;
                    }
                }
            }
            for (int i6 : g) {
                if (i6 >= i2) {
                    return i6;
                }
            }
            int[] iArr = g;
            return iArr[iArr.length - 1];
        }

        d s() {
            return this.b;
        }

        d t() {
            b bVar = this.e;
            return bVar == null ? d.ASCII : bVar.o();
        }

        d u() {
            b bVar = this.e;
            return bVar == null ? d.ASCII : bVar.b;
        }

        byte[] x() {
            int i2 = (this.d / 3) * 2;
            byte[] bArr = new byte[i2];
            for (int i3 = 0; i3 < i2; i3 += 2) {
                int i4 = (i3 / 2) * 3;
                y(bArr, i3, w(this.a.charAt(this.c + i4)), w(this.a.charAt(this.c + i4 + 1)), w(this.a.charAt(this.c + i4 + 2)));
            }
            return bArr;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x0073 A[PHI: r10
  0x0073: PHI (r10v12 int) = (r10v8 int), (r10v8 int), (r10v8 int), (r10v15 int), (r10v15 int), (r10v15 int) binds: [B:55:0x0093, B:57:0x0097, B:59:0x009b, B:38:0x006b, B:40:0x006f, B:41:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:43:0x0076 A[PHI: r10
  0x0076: PHI (r10v10 int) = (r10v5 int), (r10v5 int), (r10v5 int), (r10v8 int), (r10v15 int), (r10v15 int) binds: [B:69:0x00bb, B:71:0x00bf, B:73:0x00c3, B:52:0x008e, B:32:0x0060, B:34:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
        private b(c cVar, d dVar, int i2, int i3, b bVar) {
            this.a = cVar;
            this.b = dVar;
            this.c = i2;
            this.d = i3;
            this.e = bVar;
            int iJ = bVar != null ? bVar.f : 0;
            d dVarT = t();
            switch (a.a[dVar.ordinal()]) {
                case 1:
                    iJ = (cVar.b(i2) || k.k(cVar.charAt(i2), cVar.f())) ? iJ + 2 : iJ + 1;
                    if (dVarT == d.C40 || dVarT == d.TEXT || dVarT == d.X12) {
                        iJ++;
                    }
                    break;
                case 2:
                    iJ = (dVarT == d.B256 && g() != 250) ? iJ + 1 : iJ + 2;
                    if (dVarT == d.ASCII) {
                        iJ++;
                    } else if (dVarT == d.C40 || dVarT == d.TEXT || dVarT == d.X12) {
                        iJ += 2;
                    }
                    break;
                case 3:
                case 4:
                case 5:
                    d dVar2 = d.X12;
                    if (dVar == dVar2) {
                        iJ += 2;
                    } else {
                        iJ += k.j(cVar, i2, dVar == d.C40, new int[1]) * 2;
                    }
                    if (dVarT == d.ASCII || dVarT == d.B256) {
                        iJ++;
                    } else if (dVarT != dVar && (dVarT == d.C40 || dVarT == d.TEXT || dVarT == dVar2)) {
                        iJ += 2;
                    }
                    break;
                case 6:
                    iJ = (dVarT != d.ASCII && dVarT != d.B256) ? (dVarT != d.C40 && dVarT != d.TEXT && dVarT != d.X12) ? iJ + 3 : iJ + 5 : iJ + 4;
                    break;
            }
            this.f = iJ;
        }
    }

    private static final class c extends id0.n {
        private final m c;
        private final int d;

        /* synthetic */ c(String str, Charset charset, int i, m mVar, int i2, a aVar) {
            this(str, charset, i, mVar, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int k() {
            return this.d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public m l() {
            return this.c;
        }

        private c(String str, Charset charset, int i, m mVar, int i2) {
            super(str, charset, i);
            this.c = mVar;
            this.d = i2;
        }
    }

    enum d {
        ASCII,
        C40,
        TEXT,
        X12,
        EDF,
        B256
    }

    private static final class e {
        private final byte[] a;

        e(b bVar) {
            int i;
            c cVar = bVar.a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i2 = 0;
            int iC = ((bVar.b == d.C40 || bVar.b == d.TEXT || bVar.b == d.X12) && bVar.o() != d.ASCII) ? c(b.h(254), arrayList) : 0;
            for (b bVar2 = bVar; bVar2 != null; bVar2 = bVar2.e) {
                iC += c(bVar2.m(), arrayList);
                if (bVar2.e == null || bVar2.u() != bVar2.s()) {
                    if (bVar2.s() == d.B256) {
                        if (iC <= 249) {
                            arrayList.add(0, Byte.valueOf((byte) iC));
                            i = iC + 1;
                        } else {
                            arrayList.add(0, Byte.valueOf((byte) (iC % AnalyticsEvent.EVENT_TYPE_LIMIT)));
                            arrayList.add(0, Byte.valueOf((byte) ((iC / AnalyticsEvent.EVENT_TYPE_LIMIT) + 249)));
                            i = iC + 2;
                        }
                        arrayList2.add(Integer.valueOf(arrayList.size()));
                        arrayList3.add(Integer.valueOf(i));
                    }
                    c(bVar2.q(), arrayList);
                    iC = 0;
                }
            }
            if (cVar.k() == 5) {
                c(b.h(236), arrayList);
            } else if (cVar.k() == 6) {
                c(b.h(237), arrayList);
            }
            if (cVar.f() > 0) {
                c(b.h(232), arrayList);
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                a(arrayList, arrayList.size() - ((Integer) arrayList2.get(i3)).intValue(), ((Integer) arrayList3.get(i3)).intValue());
            }
            int iR = bVar.r(arrayList.size());
            if (arrayList.size() < iR) {
                arrayList.add((byte) -127);
            }
            while (arrayList.size() < iR) {
                arrayList.add(Byte.valueOf((byte) d(arrayList.size() + 1)));
            }
            this.a = new byte[arrayList.size()];
            while (true) {
                byte[] bArr = this.a;
                if (i2 >= bArr.length) {
                    return;
                }
                bArr[i2] = ((Byte) arrayList.get(i2)).byteValue();
                i2++;
            }
        }

        static void a(List<Byte> list, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i + i3;
                int iByteValue = (list.get(i4).byteValue() & 255) + (((i4 + 1) * 149) % 255) + 1;
                if (iByteValue > 255) {
                    iByteValue -= 256;
                }
                list.set(i4, Byte.valueOf((byte) iByteValue));
            }
        }

        static int c(byte[] bArr, List<Byte> list) {
            for (int length = bArr.length - 1; length >= 0; length--) {
                list.add(0, Byte.valueOf(bArr[length]));
            }
            return bArr.length;
        }

        private static int d(int i) {
            int i2 = (i * 149) % 253;
            int i3 = i2 + 130;
            return i3 <= 254 ? i3 : i2 - 124;
        }

        public byte[] b() {
            return this.a;
        }
    }

    static void e(b[][] bVarArr, b bVar) {
        int i = bVar.c + bVar.d;
        if (bVarArr[i][bVar.o().ordinal()] == null || bVarArr[i][bVar.o().ordinal()].f > bVar.f) {
            bVarArr[i][bVar.o().ordinal()] = bVar;
        }
    }

    static void f(c cVar, b[][] bVarArr, int i, b bVar) {
        if (cVar.b(i)) {
            e(bVarArr, new b(cVar, d.ASCII, i, 1, bVar, null));
            return;
        }
        char cCharAt = cVar.charAt(i);
        int i2 = 0;
        if (bVar == null || bVar.o() != d.EDF) {
            if (j.f(cCharAt) && cVar.g(i, 2) && j.f(cVar.charAt(i + 1))) {
                e(bVarArr, new b(cVar, d.ASCII, i, 2, bVar, null));
            } else {
                e(bVarArr, new b(cVar, d.ASCII, i, 1, bVar, null));
            }
            d[] dVarArr = {d.C40, d.TEXT};
            for (int i3 = 0; i3 < 2; i3++) {
                d dVar = dVarArr[i3];
                int[] iArr = new int[1];
                if (j(cVar, i, dVar == d.C40, iArr) > 0) {
                    e(bVarArr, new b(cVar, dVar, i, iArr[0], bVar, null));
                }
            }
            if (cVar.g(i, 3) && j.k(cVar.charAt(i)) && j.k(cVar.charAt(i + 1)) && j.k(cVar.charAt(i + 2))) {
                e(bVarArr, new b(cVar, d.X12, i, 3, bVar, null));
            }
            e(bVarArr, new b(cVar, d.B256, i, 1, bVar, null));
        }
        while (i2 < 3) {
            int i4 = i + i2;
            if (!cVar.g(i4, 1) || !j.i(cVar.charAt(i4))) {
                break;
            }
            int i5 = i2 + 1;
            e(bVarArr, new b(cVar, d.EDF, i, i5, bVar, null));
            i2 = i5;
        }
        if (i2 == 3 && cVar.g(i, 4) && j.i(cVar.charAt(i + 3))) {
            e(bVarArr, new b(cVar, d.EDF, i, 4, bVar, null));
        }
    }

    static byte[] g(String str, Charset charset, int i, m mVar, int i2) {
        return i(new c(str, charset, i, mVar, i2, null)).b();
    }

    public static String h(String str, Charset charset, int i, m mVar) {
        int i2;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i2 = 5;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i2 = 6;
        } else {
            i2 = 0;
        }
        return new String(g(str, charset, i, mVar, i2), StandardCharsets.ISO_8859_1);
    }

    static e i(c cVar) {
        int length = cVar.length();
        int i = 0;
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, length + 1, 6);
        f(cVar, bVarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < 6; i3++) {
                b bVar = bVarArr[i2][i3];
                if (bVar != null && i2 < length) {
                    f(cVar, bVarArr, i2, bVar);
                }
            }
            for (int i4 = 0; i4 < 6; i4++) {
                bVarArr[i2 - 1][i4] = null;
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        while (i < 6) {
            b bVar2 = bVarArr[length][i];
            if (bVar2 != null) {
                int i7 = (i < 1 || i > 3) ? bVar2.f : bVar2.f + 1;
                if (i7 < i6) {
                    i5 = i;
                    i6 = i7;
                }
            }
            i++;
        }
        if (i5 >= 0) {
            return new e(bVarArr[length][i5]);
        }
        throw new IllegalStateException("Failed to encode \"" + cVar + "\"");
    }

    static int j(c cVar, int i, boolean z, int[] iArr) {
        int i2 = 0;
        for (int i3 = i; i3 < cVar.length(); i3++) {
            if (cVar.b(i3)) {
                iArr[0] = 0;
                return 0;
            }
            char cCharAt = cVar.charAt(i3);
            if ((z && j.h(cCharAt)) || (!z && j.j(cCharAt))) {
                i2++;
            } else if (k(cCharAt, cVar.f())) {
                int i4 = cCharAt & 255;
                i2 = (i4 < 128 || (!(z && j.h((char) (i4 + (-128)))) && (z || !j.j((char) (i4 + (-128)))))) ? i2 + 4 : i2 + 3;
            } else {
                i2 += 2;
            }
            if (i2 % 3 == 0 || ((i2 - 2) % 3 == 0 && i3 + 1 == cVar.length())) {
                iArr[0] = (i3 - i) + 1;
                return (int) Math.ceil(((double) i2) / 3.0d);
            }
        }
        iArr[0] = 0;
        return 0;
    }

    static boolean k(char c2, int i) {
        return c2 != i && c2 >= 128 && c2 <= 255;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(char c2) {
        return c2 <= 31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m(char c2, int i) {
        for (char c3 : a) {
            if (c3 == c2) {
                return true;
            }
        }
        return c2 == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean n(char c2) {
        return l(c2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean o(char c2, int i) {
        return m(c2, i);
    }
}
