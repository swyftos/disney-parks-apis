package kf0;

import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.google.zxing.qrcode.decoder.j;
import com.google.zxing.w;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import qe0.h;

/* JADX INFO: loaded from: classes36.dex */
final class f {
    private final String a;
    private final boolean b;
    private final h c;
    private final com.google.zxing.qrcode.decoder.f d;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[com.google.zxing.qrcode.decoder.h.values().length];
            b = iArr;
            try {
                iArr[com.google.zxing.qrcode.decoder.h.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[com.google.zxing.qrcode.decoder.h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[com.google.zxing.qrcode.decoder.h.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[com.google.zxing.qrcode.decoder.h.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[com.google.zxing.qrcode.decoder.h.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[d.values().length];
            a = iArr2;
            try {
                iArr2[d.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[d.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[d.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private final class b {
        private final com.google.zxing.qrcode.decoder.h a;
        private final int b;
        private final int c;
        private final int d;
        private final b e;
        private final int f;

        /* synthetic */ b(f fVar, com.google.zxing.qrcode.decoder.h hVar, int i, int i2, int i3, b bVar, j jVar, a aVar) {
            this(hVar, i, i2, i3, bVar, jVar);
        }

        private b(com.google.zxing.qrcode.decoder.h hVar, int i, int i2, int i3, b bVar, j jVar) {
            this.a = hVar;
            this.b = i;
            com.google.zxing.qrcode.decoder.h hVar2 = com.google.zxing.qrcode.decoder.h.BYTE;
            int i4 = (hVar == hVar2 || bVar == null) ? i2 : bVar.c;
            this.c = i4;
            this.d = i3;
            this.e = bVar;
            boolean z = false;
            int characterCountBits = bVar != null ? bVar.f : 0;
            if ((hVar == hVar2 && bVar == null && i4 != 0) || (bVar != null && i4 != bVar.c)) {
                z = true;
            }
            characterCountBits = (bVar == null || hVar != bVar.a || z) ? characterCountBits + hVar.getCharacterCountBits(jVar) + 4 : characterCountBits;
            int i5 = a.b[hVar.ordinal()];
            if (i5 == 1) {
                characterCountBits += 13;
            } else if (i5 == 2) {
                characterCountBits += i3 == 1 ? 6 : 11;
            } else if (i5 == 3) {
                characterCountBits += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
            } else if (i5 == 4) {
                characterCountBits += f.this.c.c(f.this.a.substring(i, i3 + i), i2).length * 8;
                if (z) {
                    characterCountBits += 12;
                }
            }
            this.f = characterCountBits;
        }
    }

    final class c {
        private final List<a> a = new ArrayList();
        private final j b;

        final class a {
            private final com.google.zxing.qrcode.decoder.h a;
            private final int b;
            private final int c;
            private final int d;

            a(com.google.zxing.qrcode.decoder.h hVar, int i, int i2, int i3) {
                this.a = hVar;
                this.b = i;
                this.c = i2;
                this.d = i3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d(qe0.a aVar) throws w {
                aVar.c(this.a.getBits(), 4);
                if (this.d > 0) {
                    aVar.c(e(), this.a.getCharacterCountBits(c.this.b));
                }
                if (this.a == com.google.zxing.qrcode.decoder.h.ECI) {
                    aVar.c(f.this.c.e(this.c), 8);
                } else if (this.d > 0) {
                    String str = f.this.a;
                    int i = this.b;
                    kf0.c.c(str.substring(i, this.d + i), this.a, aVar, f.this.c.d(this.c));
                }
            }

            private int e() {
                if (this.a != com.google.zxing.qrcode.decoder.h.BYTE) {
                    return this.d;
                }
                h hVar = f.this.c;
                String str = f.this.a;
                int i = this.b;
                return hVar.c(str.substring(i, this.d + i), this.c).length;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int f(j jVar) {
                int iE;
                int characterCountBits = this.a.getCharacterCountBits(jVar);
                int i = characterCountBits + 4;
                int i2 = a.b[this.a.ordinal()];
                if (i2 != 1) {
                    int i3 = 0;
                    if (i2 == 2) {
                        int i4 = this.d;
                        return i + ((i4 / 2) * 11) + (i4 % 2 == 1 ? 6 : 0);
                    }
                    if (i2 == 3) {
                        int i5 = this.d;
                        int i6 = i + ((i5 / 3) * 10);
                        int i7 = i5 % 3;
                        if (i7 == 1) {
                            i3 = 4;
                        } else if (i7 == 2) {
                            i3 = 7;
                        }
                        return i6 + i3;
                    }
                    if (i2 != 4) {
                        return i2 != 5 ? i : characterCountBits + 12;
                    }
                    iE = e() * 8;
                } else {
                    iE = this.d * 13;
                }
                return i + iE;
            }

            private String g(String str) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < str.length(); i++) {
                    if (str.charAt(i) < ' ' || str.charAt(i) > '~') {
                        sb.append('.');
                    } else {
                        sb.append(str.charAt(i));
                    }
                }
                return sb.toString();
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append('(');
                if (this.a == com.google.zxing.qrcode.decoder.h.ECI) {
                    sb.append(f.this.c.d(this.c).displayName());
                } else {
                    String str = f.this.a;
                    int i = this.b;
                    sb.append(g(str.substring(i, this.d + i)));
                }
                sb.append(')');
                return sb.toString();
            }
        }

        c(j jVar, b bVar) {
            int i;
            int i2;
            int i3;
            b bVar2 = bVar;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (bVar2 == null) {
                    break;
                }
                int i6 = i4 + bVar2.d;
                b bVar3 = bVar2.e;
                boolean z = (bVar2.a == com.google.zxing.qrcode.decoder.h.BYTE && bVar3 == null && bVar2.c != 0) || !(bVar3 == null || bVar2.c == bVar3.c);
                i = z ? 1 : i5;
                if (bVar3 == null || bVar3.a != bVar2.a || z) {
                    this.a.add(0, new a(bVar2.a, bVar2.b, bVar2.c, i6));
                    i3 = 0;
                } else {
                    i3 = i6;
                }
                if (z) {
                    this.a.add(0, new a(com.google.zxing.qrcode.decoder.h.ECI, bVar2.b, bVar2.c, 0));
                }
                i5 = i;
                bVar2 = bVar3;
                i4 = i3;
            }
            if (f.this.b) {
                a aVar = this.a.get(0);
                if (aVar != null) {
                    com.google.zxing.qrcode.decoder.h hVar = aVar.a;
                    int i7 = i5;
                    com.google.zxing.qrcode.decoder.h hVar2 = com.google.zxing.qrcode.decoder.h.ECI;
                    if (hVar != hVar2 && i7 != 0) {
                        this.a.add(0, new a(hVar2, 0, 0, 0));
                    }
                }
                this.a.add(this.a.get(0).a == com.google.zxing.qrcode.decoder.h.ECI ? 1 : 0, new a(com.google.zxing.qrcode.decoder.h.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int iJ = jVar.j();
            int i8 = a.a[f.m(jVar).ordinal()];
            if (i8 == 1) {
                i2 = 9;
            } else if (i8 != 2) {
                i = 27;
                i2 = 40;
            } else {
                i = 10;
                i2 = 26;
            }
            int iD = d(jVar);
            while (iJ < i2 && !kf0.c.v(iD, j.i(iJ), f.this.d)) {
                iJ++;
            }
            while (iJ > i && kf0.c.v(iD, j.i(iJ - 1), f.this.d)) {
                iJ--;
            }
            this.b = j.i(iJ);
        }

        private int d(j jVar) {
            Iterator<a> it = this.a.iterator();
            int iF = 0;
            while (it.hasNext()) {
                iF += it.next().f(jVar);
            }
            return iF;
        }

        void b(qe0.a aVar) throws w {
            Iterator<a> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().d(aVar);
            }
        }

        int c() {
            return d(this.b);
        }

        j e() {
            return this.b;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            a aVar = null;
            for (a aVar2 : this.a) {
                if (aVar != null) {
                    sb.append(EventConstantsKt.CHECK_IN_COMMA_SYMBOL);
                }
                sb.append(aVar2.toString());
                aVar = aVar2;
            }
            return sb.toString();
        }
    }

    private enum d {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");

        private final String description;

        d(String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }
    }

    f(String str, Charset charset, boolean z, com.google.zxing.qrcode.decoder.f fVar) {
        this.a = str;
        this.b = z;
        this.c = new h(str, charset, -1);
        this.d = fVar;
    }

    static c i(String str, j jVar, Charset charset, boolean z, com.google.zxing.qrcode.decoder.f fVar) throws w {
        return new f(str, charset, z, fVar).h(jVar);
    }

    static int k(com.google.zxing.qrcode.decoder.h hVar) {
        int i;
        if (hVar == null || (i = a.b[hVar.ordinal()]) == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        throw new IllegalStateException("Illegal mode " + hVar);
    }

    static j l(d dVar) {
        int i = a.a[dVar.ordinal()];
        if (i != 1) {
            return i != 2 ? j.i(40) : j.i(26);
        }
        return j.i(9);
    }

    static d m(j jVar) {
        if (jVar.j() <= 9) {
            return d.SMALL;
        }
        return jVar.j() <= 26 ? d.MEDIUM : d.LARGE;
    }

    static boolean n(char c2) {
        return kf0.c.p(c2) != -1;
    }

    static boolean o(char c2) {
        return kf0.c.s(String.valueOf(c2));
    }

    static boolean p(char c2) {
        return c2 >= '0' && c2 <= '9';
    }

    void e(b[][][] bVarArr, int i, b bVar) {
        b[] bVarArr2 = bVarArr[i + bVar.d][bVar.c];
        int iK = k(bVar.a);
        b bVar2 = bVarArr2[iK];
        if (bVar2 == null || bVar2.f > bVar.f) {
            bVarArr2[iK] = bVar;
        }
    }

    void f(j jVar, b[][][] bVarArr, int i, b bVar) {
        int i2;
        int iG = this.c.g();
        int iF = this.c.f();
        if (iF < 0 || !this.c.a(this.a.charAt(i), iF)) {
            iF = 0;
        } else {
            iG = iF + 1;
        }
        int i3 = iG;
        for (int i4 = iF; i4 < i3; i4++) {
            if (this.c.a(this.a.charAt(i), i4)) {
                e(bVarArr, i, new b(this, com.google.zxing.qrcode.decoder.h.BYTE, i, i4, 1, bVar, jVar, null));
            }
        }
        com.google.zxing.qrcode.decoder.h hVar = com.google.zxing.qrcode.decoder.h.KANJI;
        if (g(hVar, this.a.charAt(i))) {
            e(bVarArr, i, new b(this, hVar, i, 0, 1, bVar, jVar, null));
        }
        int length = this.a.length();
        com.google.zxing.qrcode.decoder.h hVar2 = com.google.zxing.qrcode.decoder.h.ALPHANUMERIC;
        int i5 = 2;
        if (g(hVar2, this.a.charAt(i))) {
            int i6 = i + 1;
            e(bVarArr, i, new b(this, hVar2, i, 0, (i6 >= length || !g(hVar2, this.a.charAt(i6))) ? 1 : 2, bVar, jVar, null));
        }
        com.google.zxing.qrcode.decoder.h hVar3 = com.google.zxing.qrcode.decoder.h.NUMERIC;
        if (g(hVar3, this.a.charAt(i))) {
            int i7 = i + 1;
            if (i7 >= length || !g(hVar3, this.a.charAt(i7))) {
                i2 = 1;
            } else {
                int i8 = i + 2;
                if (i8 < length && g(hVar3, this.a.charAt(i8))) {
                    i5 = 3;
                }
                i2 = i5;
            }
            e(bVarArr, i, new b(this, hVar3, i, 0, i2, bVar, jVar, null));
        }
    }

    boolean g(com.google.zxing.qrcode.decoder.h hVar, char c2) {
        int i = a.b[hVar.ordinal()];
        if (i == 1) {
            return o(c2);
        }
        if (i == 2) {
            return n(c2);
        }
        if (i != 3) {
            return i == 4;
        }
        return p(c2);
    }

    c h(j jVar) throws w {
        if (jVar != null) {
            c cVarJ = j(jVar);
            if (kf0.c.v(cVarJ.c(), l(m(cVarJ.e())), this.d)) {
                return cVarJ;
            }
            throw new w("Data too big for version" + jVar);
        }
        j[] jVarArr = {l(d.SMALL), l(d.MEDIUM), l(d.LARGE)};
        c[] cVarArr = {j(jVarArr[0]), j(jVarArr[1]), j(jVarArr[2])};
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 3; i3++) {
            int iC = cVarArr[i3].c();
            if (kf0.c.v(iC, jVarArr[i3], this.d) && iC < i) {
                i2 = i3;
                i = iC;
            }
        }
        if (i2 >= 0) {
            return cVarArr[i2];
        }
        throw new w("Data too big for any version");
    }

    c j(j jVar) throws w {
        int length = this.a.length();
        b[][][] bVarArr = (b[][][]) Array.newInstance((Class<?>) b.class, length + 1, this.c.g(), 4);
        f(jVar, bVarArr, 0, null);
        for (int i = 1; i <= length; i++) {
            for (int i2 = 0; i2 < this.c.g(); i2++) {
                for (int i3 = 0; i3 < 4; i3++) {
                    b bVar = bVarArr[i][i2][i3];
                    if (bVar != null && i < length) {
                        f(jVar, bVarArr, i, bVar);
                    }
                }
            }
        }
        int i4 = -1;
        int i5 = Integer.MAX_VALUE;
        int i6 = -1;
        for (int i7 = 0; i7 < this.c.g(); i7++) {
            for (int i8 = 0; i8 < 4; i8++) {
                b bVar2 = bVarArr[length][i7][i8];
                if (bVar2 != null && bVar2.f < i5) {
                    i5 = bVar2.f;
                    i4 = i7;
                    i6 = i8;
                }
            }
        }
        if (i4 >= 0) {
            return new c(jVar, bVarArr[length][i4][i6]);
        }
        throw new w("Internal error: failed to encode \"" + this.a + "\"");
    }
}
