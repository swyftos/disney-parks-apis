package kf0;

import com.google.zxing.qrcode.decoder.h;
import com.google.zxing.qrcode.decoder.j;
import com.google.zxing.w;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import qe0.p;

/* JADX INFO: loaded from: classes36.dex */
public final class c {
    private static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    static final Charset b = StandardCharsets.ISO_8859_1;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[h.values().length];
            a = iArr;
            try {
                iArr[h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static void a(String str, qe0.a aVar, Charset charset) {
        for (byte b2 : str.getBytes(charset)) {
            aVar.c(b2, 8);
        }
    }

    static void b(CharSequence charSequence, qe0.a aVar) throws w {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iP = p(charSequence.charAt(i));
            if (iP == -1) {
                throw new w();
            }
            int i2 = i + 1;
            if (i2 < length) {
                int iP2 = p(charSequence.charAt(i2));
                if (iP2 == -1) {
                    throw new w();
                }
                aVar.c((iP * 45) + iP2, 11);
                i += 2;
            } else {
                aVar.c(iP, 6);
                i = i2;
            }
        }
    }

    static void c(String str, h hVar, qe0.a aVar, Charset charset) throws w {
        int i = a.a[hVar.ordinal()];
        if (i == 1) {
            h(str, aVar);
            return;
        }
        if (i == 2) {
            b(str, aVar);
            return;
        }
        if (i == 3) {
            a(str, aVar, charset);
        } else {
            if (i == 4) {
                e(str, aVar);
                return;
            }
            throw new w("Invalid mode: " + hVar);
        }
    }

    private static void d(qe0.d dVar, qe0.a aVar) {
        aVar.c(h.ECI.getBits(), 4);
        aVar.c(dVar.getValue(), 8);
    }

    static void e(String str, qe0.a aVar) throws w {
        int i;
        byte[] bytes = str.getBytes(p.b);
        if (bytes.length % 2 != 0) {
            throw new w("Kanji byte size not even");
        }
        int length = bytes.length - 1;
        for (int i2 = 0; i2 < length; i2 += 2) {
            int i3 = ((bytes[i2] & 255) << 8) | (bytes[i2 + 1] & 255);
            int i4 = 33088;
            if (i3 >= 33088 && i3 <= 40956) {
                i = i3 - i4;
            } else if (i3 < 57408 || i3 > 60351) {
                i = -1;
            } else {
                i4 = 49472;
                i = i3 - i4;
            }
            if (i == -1) {
                throw new w("Invalid byte sequence");
            }
            aVar.c(((i >> 8) * 192) + (i & 255), 13);
        }
    }

    static void f(int i, j jVar, h hVar, qe0.a aVar) throws w {
        int characterCountBits = hVar.getCharacterCountBits(jVar);
        int i2 = 1 << characterCountBits;
        if (i < i2) {
            aVar.c(i, characterCountBits);
            return;
        }
        throw new w(i + " is bigger than " + (i2 - 1));
    }

    static void g(h hVar, qe0.a aVar) {
        aVar.c(hVar.getBits(), 4);
    }

    static void h(CharSequence charSequence, qe0.a aVar) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iCharAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                aVar.c((iCharAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    aVar.c((iCharAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    aVar.c(iCharAt, 4);
                }
            }
        }
    }

    private static int i(h hVar, qe0.a aVar, qe0.a aVar2, j jVar) {
        return aVar.k() + hVar.getCharacterCountBits(jVar) + aVar2.k();
    }

    private static int j(b bVar) {
        return d.a(bVar) + d.c(bVar) + d.d(bVar) + d.e(bVar);
    }

    private static int k(qe0.a aVar, com.google.zxing.qrcode.decoder.f fVar, j jVar, b bVar) throws w {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            e.a(aVar, fVar, jVar, i3, bVar);
            int iJ = j(bVar);
            if (iJ < i) {
                i2 = i3;
                i = iJ;
            }
        }
        return i2;
    }

    private static h l(String str, Charset charset) {
        if (p.b.equals(charset) && s(str)) {
            return h.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z2 = true;
            } else {
                if (p(cCharAt) == -1) {
                    return h.BYTE;
                }
                z = true;
            }
        }
        if (z) {
            return h.ALPHANUMERIC;
        }
        return z2 ? h.NUMERIC : h.BYTE;
    }

    private static j m(int i, com.google.zxing.qrcode.decoder.f fVar) throws w {
        for (int i2 = 1; i2 <= 40; i2++) {
            j jVarI = j.i(i2);
            if (v(i, jVarI, fVar)) {
                return jVarI;
            }
        }
        throw new w("Data too big");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:60:0x013d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public static g n(String str, com.google.zxing.qrcode.decoder.f fVar, Map<com.google.zxing.g, ?> map) throws w {
        boolean z;
        boolean z2;
        j jVarT;
        j jVarE;
        qe0.a aVar;
        h hVar;
        qe0.d characterSetECI;
        int iK;
        boolean z3 = false;
        if (map != null) {
            com.google.zxing.g gVar = com.google.zxing.g.GS1_FORMAT;
            if (map.containsKey(gVar) && Boolean.parseBoolean(map.get(gVar).toString())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (map != null) {
            com.google.zxing.g gVar2 = com.google.zxing.g.QR_COMPACT;
            if (map.containsKey(gVar2) && Boolean.parseBoolean(map.get(gVar2).toString())) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        Object obj = b;
        if (map != null && map.containsKey(com.google.zxing.g.CHARACTER_SET)) {
            z3 = true;
        }
        Charset charsetForName = z3 ? Charset.forName(map.get(com.google.zxing.g.CHARACTER_SET).toString()) : obj;
        if (z2) {
            hVar = h.BYTE;
            if (charsetForName.equals(obj)) {
                charsetForName = null;
            }
            f.c cVarI = f.i(str, null, charsetForName, z, fVar);
            aVar = new qe0.a();
            cVarI.b(aVar);
            jVarE = cVarI.e();
        } else {
            h hVarL = l(str, charsetForName);
            qe0.a aVar2 = new qe0.a();
            h hVar2 = h.BYTE;
            if (hVarL == hVar2 && z3 && (characterSetECI = qe0.d.getCharacterSetECI(charsetForName)) != null) {
                d(characterSetECI, aVar2);
            }
            if (z) {
                g(h.FNC1_FIRST_POSITION, aVar2);
            }
            g(hVarL, aVar2);
            qe0.a aVar3 = new qe0.a();
            c(str, hVarL, aVar3, charsetForName);
            if (map != null) {
                com.google.zxing.g gVar3 = com.google.zxing.g.QR_VERSION;
                if (map.containsKey(gVar3)) {
                    jVarT = j.i(Integer.parseInt(map.get(gVar3).toString()));
                    if (!v(i(hVarL, aVar2, aVar3, jVarT), jVarT, fVar)) {
                        throw new w("Data too big for requested version");
                    }
                } else {
                    jVarT = t(fVar, hVarL, aVar2, aVar3);
                }
            } else {
                jVarT = t(fVar, hVarL, aVar2, aVar3);
            }
            qe0.a aVar4 = new qe0.a();
            aVar4.b(aVar2);
            f(hVarL == hVar2 ? aVar3.m() : str.length(), jVarT, hVarL, aVar4);
            aVar4.b(aVar3);
            jVarE = jVarT;
            aVar = aVar4;
            hVar = hVarL;
        }
        j.b bVarF = jVarE.f(fVar);
        int iH = jVarE.h() - bVarF.d();
        u(iH, aVar);
        qe0.a aVarR = r(aVar, jVarE.h(), iH, bVarF.c());
        g gVar4 = new g();
        gVar4.c(fVar);
        gVar4.f(hVar);
        gVar4.g(jVarE);
        int iE = jVarE.e();
        b bVar = new b(iE, iE);
        if (map != null) {
            com.google.zxing.g gVar5 = com.google.zxing.g.QR_MASK_PATTERN;
            if (map.containsKey(gVar5)) {
                iK = Integer.parseInt(map.get(gVar5).toString());
                if (!g.b(iK)) {
                    iK = -1;
                }
            } else {
                iK = -1;
            }
        } else {
            iK = -1;
        }
        if (iK == -1) {
            iK = k(aVarR, fVar, jVarE, bVar);
        }
        gVar4.d(iK);
        e.a(aVarR, fVar, jVarE, iK, bVar);
        gVar4.e(bVar);
        return gVar4;
    }

    static byte[] o(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new se0.d(se0.a.l).b(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    static int p(int i) {
        int[] iArr = a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    static void q(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws w {
        if (i4 >= i3) {
            throw new w("Block ID too large");
        }
        int i5 = i % i3;
        int i6 = i3 - i5;
        int i7 = i / i3;
        int i8 = i7 + 1;
        int i9 = i2 / i3;
        int i10 = i9 + 1;
        int i11 = i7 - i9;
        int i12 = i8 - i10;
        if (i11 != i12) {
            throw new w("EC bytes mismatch");
        }
        if (i3 != i6 + i5) {
            throw new w("RS blocks mismatch");
        }
        if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
            throw new w("Total bytes mismatch");
        }
        if (i4 < i6) {
            iArr[0] = i9;
            iArr2[0] = i11;
        } else {
            iArr[0] = i10;
            iArr2[0] = i12;
        }
    }

    static qe0.a r(qe0.a aVar, int i, int i2, int i3) throws w {
        if (aVar.m() != i2) {
            throw new w("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i3);
        int i4 = 0;
        int i5 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i4 < i3) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int i6 = i;
            int i7 = i2;
            int i8 = i3;
            q(i6, i7, i8, i4, iArr, iArr2);
            int i9 = iArr[0];
            byte[] bArr = new byte[i9];
            aVar.t(i5 * 8, bArr, 0, i9);
            byte[] bArrO = o(bArr, iArr2[0]);
            arrayList.add(new kf0.a(bArr, bArrO));
            iMax = Math.max(iMax, i9);
            iMax2 = Math.max(iMax2, bArrO.length);
            i5 += iArr[0];
            i4++;
            i = i6;
            i2 = i7;
            i3 = i8;
        }
        int i10 = i;
        if (i2 != i5) {
            throw new w("Data bytes does not match offset");
        }
        qe0.a aVar2 = new qe0.a();
        for (int i11 = 0; i11 < iMax; i11++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrA = ((kf0.a) it.next()).a();
                if (i11 < bArrA.length) {
                    aVar2.c(bArrA[i11], 8);
                }
            }
        }
        for (int i12 = 0; i12 < iMax2; i12++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrB = ((kf0.a) it2.next()).b();
                if (i12 < bArrB.length) {
                    aVar2.c(bArrB[i12], 8);
                }
            }
        }
        if (i10 == aVar2.m()) {
            return aVar2;
        }
        throw new w("Interleaving error: " + i10 + " and " + aVar2.m() + " differ.");
    }

    static boolean s(String str) {
        byte[] bytes = str.getBytes(p.b);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i = 0; i < length; i += 2) {
            int i2 = bytes[i] & 255;
            if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                return false;
            }
        }
        return true;
    }

    private static j t(com.google.zxing.qrcode.decoder.f fVar, h hVar, qe0.a aVar, qe0.a aVar2) throws w {
        return m(i(hVar, aVar, aVar2, m(i(hVar, aVar, aVar2, j.i(1)), fVar)), fVar);
    }

    static void u(int i, qe0.a aVar) throws w {
        int i2 = i * 8;
        if (aVar.k() > i2) {
            throw new w("data bits cannot fit in the QR Code" + aVar.k() + " > " + i2);
        }
        for (int i3 = 0; i3 < 4 && aVar.k() < i2; i3++) {
            aVar.a(false);
        }
        int iK = aVar.k() & 7;
        if (iK > 0) {
            while (iK < 8) {
                aVar.a(false);
                iK++;
            }
        }
        int iM = i - aVar.m();
        for (int i4 = 0; i4 < iM; i4++) {
            aVar.c((i4 & 1) == 0 ? 236 : 17, 8);
        }
        if (aVar.k() != i2) {
            throw new w("Bits size does not equal capacity");
        }
    }

    static boolean v(int i, j jVar, com.google.zxing.qrcode.decoder.f fVar) {
        return jVar.h() - jVar.f(fVar).d() >= (i + 7) / 8;
    }
}
