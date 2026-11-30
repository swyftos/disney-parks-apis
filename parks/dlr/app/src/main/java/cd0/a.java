package cd0;

import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.google.zxing.h;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import id0.d;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kd0.e;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private static final String[] b = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    private static final String[] c = {"CTRL_PS", " ", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "t", "u", "v", "w", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    private static final String[] d = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", ComposeSessionReplayConstants.CacheKeys.SEPARATOR, "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};
    private static final String[] e = {"FLG(n)", "\r", "\r\n", ". ", ", ", ComposeSessionReplayConstants.Formats.COLON_SPACE, "!", "\"", ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, "$", "%", "&", "'", "(", ")", ComposeSessionReplayConstants.Masking.MASK_CHARACTER, "+", ",", "-", ".", "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};
    private static final String[] f = {"CTRL_PS", " ", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};
    private static final Charset g = StandardCharsets.ISO_8859_1;
    private bd0.a a;

    /* JADX INFO: renamed from: cd0.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0002a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            a = iArr;
            try {
                iArr[c.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[c.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[c.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static final class b {
        private final boolean[] a;
        private final int b;
        private final int c;

        b(boolean[] zArr, int i, int i2) {
            this.a = zArr;
            this.b = i;
            this.c = i2;
        }
    }

    private enum c {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    static byte[] a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = h(zArr, i * 8);
        }
        return bArr;
    }

    private b b(boolean[] zArr) throws h {
        int i;
        kd0.a aVar;
        if (this.a.e() <= 2) {
            aVar = kd0.a.j;
            i = 6;
        } else {
            i = 8;
            if (this.a.e() <= 8) {
                aVar = kd0.a.n;
            } else if (this.a.e() <= 22) {
                aVar = kd0.a.i;
                i = 10;
            } else {
                aVar = kd0.a.h;
                i = 12;
            }
        }
        int iD = this.a.d();
        int length = zArr.length / i;
        if (length < iD) {
            throw h.a();
        }
        int length2 = zArr.length % i;
        int[] iArr = new int[length];
        int i2 = 0;
        while (i2 < length) {
            iArr[i2] = i(zArr, length2, i);
            i2++;
            length2 += i;
        }
        try {
            kd0.c cVar = new kd0.c(aVar);
            int i3 = length - iD;
            int iA = cVar.a(iArr, i3);
            int i4 = 1 << i;
            int i5 = i4 - 1;
            int i6 = 0;
            for (int i7 = 0; i7 < iD; i7++) {
                int i8 = iArr[i7];
                if (i8 == 0 || i8 == i5) {
                    throw h.a();
                }
                if (i8 == 1 || i8 == i4 - 2) {
                    i6++;
                }
            }
            boolean[] zArr2 = new boolean[(iD * i) - i6];
            int i9 = 0;
            for (int i10 = 0; i10 < iD; i10++) {
                int i11 = iArr[i10];
                if (i11 == 1 || i11 == i4 - 2) {
                    Arrays.fill(zArr2, i9, (i9 + i) - 1, i11 > 1);
                    i9 += i - 1;
                } else {
                    int i12 = i - 1;
                    while (i12 >= 0) {
                        int i13 = i9 + 1;
                        zArr2[i9] = (i11 & (1 << i12)) != 0;
                        i12--;
                        i9 = i13;
                    }
                }
            }
            return new b(zArr2, iA, (i3 * 100) / length);
        } catch (e e2) {
            throw h.b(e2);
        }
    }

    private boolean[] d(id0.b bVar) {
        boolean zF = this.a.f();
        int iE = this.a.e();
        int i = (zF ? 11 : 14) + (iE * 4);
        int[] iArr = new int[i];
        boolean[] zArr = new boolean[j(iE, zF)];
        int i2 = 2;
        if (zF) {
            for (int i3 = 0; i3 < i; i3++) {
                iArr[i3] = i3;
            }
        } else {
            int i4 = i / 2;
            int i5 = ((i + 1) + (((i4 - 1) / 15) * 2)) / 2;
            for (int i6 = 0; i6 < i4; i6++) {
                int i7 = (i6 / 15) + i6;
                iArr[(i4 - i6) - 1] = (i5 - i7) - 1;
                iArr[i4 + i6] = i7 + i5 + 1;
            }
        }
        int i8 = 0;
        int i9 = 0;
        while (i8 < iE) {
            int i10 = ((iE - i8) * 4) + (zF ? 9 : 12);
            int i11 = i8 * 2;
            int i12 = (i - 1) - i11;
            int i13 = 0;
            while (i13 < i10) {
                int i14 = i13 * 2;
                int i15 = 0;
                while (i15 < i2) {
                    int i16 = i11 + i15;
                    int i17 = i11 + i13;
                    zArr[i9 + i14 + i15] = bVar.f(iArr[i16], iArr[i17]);
                    int i18 = i12 - i15;
                    zArr[(i10 * 2) + i9 + i14 + i15] = bVar.f(iArr[i17], iArr[i18]);
                    int i19 = i12 - i13;
                    zArr[(i10 * 4) + i9 + i14 + i15] = bVar.f(iArr[i18], iArr[i19]);
                    zArr[(i10 * 6) + i9 + i14 + i15] = bVar.f(iArr[i19], iArr[i16]);
                    i15++;
                    iE = iE;
                    i2 = 2;
                }
                i13++;
                i2 = 2;
            }
            i9 += i10 * 8;
            i8++;
            i2 = 2;
        }
        return zArr;
    }

    private static String e(c cVar, int i) {
        int i2 = C0002a.a[cVar.ordinal()];
        if (i2 == 1) {
            return b[i];
        }
        if (i2 == 2) {
            return c[i];
        }
        if (i2 == 3) {
            return d[i];
        }
        if (i2 == 4) {
            return e[i];
        }
        if (i2 == 5) {
            return f[i];
        }
        throw new IllegalStateException("Bad table");
    }

    private static String f(boolean[] zArr) throws h {
        int length = zArr.length;
        c cVar = c.UPPER;
        StringBuilder sb = new StringBuilder((zArr.length - 5) / 4);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Charset charset = g;
        int i = 0;
        c cVarG = cVar;
        while (i < length) {
            if (cVar != c.BINARY) {
                int i2 = cVar == c.DIGIT ? 4 : 5;
                if (length - i < i2) {
                    break;
                }
                int i3 = i(zArr, i, i2);
                i += i2;
                String strE = e(cVar, i3);
                if ("FLG(n)".equals(strE)) {
                    if (length - i < 3) {
                        break;
                    }
                    int i4 = i(zArr, i, 3);
                    i += 3;
                    try {
                        sb.append(byteArrayOutputStream.toString(charset.name()));
                        byteArrayOutputStream.reset();
                        if (i4 == 0) {
                            sb.append((char) 29);
                        } else {
                            if (i4 == 7) {
                                throw h.a();
                            }
                            if (length - i >= i4 * 4) {
                                int i5 = 0;
                                while (true) {
                                    int i6 = i4 - 1;
                                    if (i4 <= 0) {
                                        d characterSetECIByValue = d.getCharacterSetECIByValue(i5);
                                        if (characterSetECIByValue == null) {
                                            throw h.a();
                                        }
                                        charset = characterSetECIByValue.getCharset();
                                        break;
                                    }
                                    int i7 = i(zArr, i, 4);
                                    i += 4;
                                    if (i7 < 2 || i7 > 11) {
                                        throw h.a();
                                    }
                                    i5 = (i5 * 10) + (i7 - 2);
                                    i4 = i6;
                                }
                            }
                        }
                    } catch (UnsupportedEncodingException e2) {
                        throw new IllegalStateException(e2);
                    }
                } else if (strE.startsWith("CTRL_")) {
                    cVarG = g(strE.charAt(5));
                    if (strE.charAt(6) != 'L') {
                        cVarG = cVar;
                        cVar = cVarG;
                    }
                } else {
                    byte[] bytes = strE.getBytes(StandardCharsets.US_ASCII);
                    byteArrayOutputStream.write(bytes, 0, bytes.length);
                }
                cVar = cVarG;
            } else {
                if (length - i < 5) {
                    break;
                }
                int i8 = i(zArr, i, 5);
                int i9 = i + 5;
                if (i8 == 0) {
                    if (length - i9 < 11) {
                        break;
                    }
                    i8 = i(zArr, i9, 11) + 31;
                    i9 = i + 16;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= i8) {
                        i = i9;
                        break;
                    }
                    if (length - i9 < 8) {
                        i = length;
                        break;
                    }
                    byteArrayOutputStream.write((byte) i(zArr, i9, 8));
                    i9 += 8;
                    i10++;
                }
                cVar = cVarG;
            }
        }
        try {
            sb.append(byteArrayOutputStream.toString(charset.name()));
            return sb.toString();
        } catch (UnsupportedEncodingException e3) {
            throw new IllegalStateException(e3);
        }
    }

    private static c g(char c2) {
        if (c2 == 'B') {
            return c.BINARY;
        }
        if (c2 == 'D') {
            return c.DIGIT;
        }
        if (c2 == 'P') {
            return c.PUNCT;
        }
        if (c2 != 'L') {
            return c2 != 'M' ? c.UPPER : c.MIXED;
        }
        return c.LOWER;
    }

    private static byte h(boolean[] zArr, int i) {
        int length = zArr.length - i;
        return (byte) (length >= 8 ? i(zArr, i, 8) : i(zArr, i, length) << (8 - length));
    }

    private static int i(boolean[] zArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = i; i4 < i + i2; i4++) {
            i3 <<= 1;
            if (zArr[i4]) {
                i3 |= 1;
            }
        }
        return i3;
    }

    private static int j(int i, boolean z) {
        return ((z ? 88 : 112) + (i * 16)) * i;
    }

    public id0.e c(bd0.a aVar) throws h {
        this.a = aVar;
        b bVarB = b(d(aVar.a()));
        id0.e eVar = new id0.e(a(bVarB.a), f(bVarB.a), null, String.format("%d%%", Integer.valueOf(bVarB.c)));
        eVar.o(bVarB.a.length);
        eVar.n(Integer.valueOf(bVarB.b));
        return eVar;
    }
}
