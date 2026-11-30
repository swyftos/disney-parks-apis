package wd0;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class e {
    private static final char[] a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();
    private static final char[] b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();
    private static final BigInteger[] c;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private enum b {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = c;
            if (i >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i] = bigIntegerArr2[i - 1].multiply(bigIntegerValueOf);
            i++;
        }
    }

    private static int a(int i, int[] iArr, int i2, id0.j jVar) throws com.google.zxing.h {
        int i3;
        int i4;
        boolean z = false;
        while (i2 < iArr[0] && !z) {
            while (true) {
                i3 = iArr[0];
                if (i2 >= i3 || iArr[i2] != 927) {
                    break;
                }
                jVar.f(iArr[i2 + 1]);
                i2 += 2;
            }
            if (i2 >= i3 || iArr[i2] >= 900) {
                z = true;
            } else {
                long j = 0;
                int i5 = 0;
                while (true) {
                    i4 = i2 + 1;
                    j = (j * 900) + ((long) iArr[i2]);
                    i5++;
                    if (i5 >= 5 || i4 >= iArr[0] || iArr[i4] >= 900) {
                        break;
                    }
                    i2 = i4;
                }
                if (i5 != 5 || (i != 924 && (i4 >= iArr[0] || iArr[i4] >= 900))) {
                    i4 -= i5;
                    while (i4 < iArr[0] && !z) {
                        int i6 = i4 + 1;
                        int i7 = iArr[i4];
                        if (i7 < 900) {
                            jVar.a((byte) i7);
                            i4 = i6;
                        } else if (i7 == 927) {
                            i4 += 2;
                            jVar.f(iArr[i6]);
                        } else {
                            z = true;
                        }
                    }
                } else {
                    for (int i8 = 0; i8 < 6; i8++) {
                        jVar.a((byte) (j >> ((5 - i8) * 8)));
                    }
                }
                i2 = i4;
            }
        }
        return i2;
    }

    static id0.e b(int[] iArr, String str) throws com.google.zxing.h {
        id0.j jVar = new id0.j(iArr.length * 2);
        int iG = g(iArr, 1, jVar);
        vd0.c cVar = new vd0.c();
        while (iG < iArr[0]) {
            int i = iG + 1;
            int i2 = iArr[iG];
            if (i2 != 913) {
                switch (i2) {
                    case 900:
                        iG = g(iArr, i, jVar);
                        continue;
                    case 901:
                        break;
                    case 902:
                        iG = f(iArr, i, jVar);
                        continue;
                    default:
                        switch (i2) {
                            case 922:
                            case 923:
                                throw com.google.zxing.h.a();
                            case 924:
                                break;
                            case 925:
                                iG += 2;
                                continue;
                            case 926:
                                iG += 3;
                                continue;
                            case 927:
                                iG += 2;
                                jVar.f(iArr[i]);
                                continue;
                            case 928:
                                iG = d(iArr, i, cVar);
                                continue;
                            default:
                                iG = g(iArr, iG, jVar);
                                continue;
                        }
                        break;
                }
                iG = a(i2, iArr, i, jVar);
            } else {
                iG += 2;
                jVar.b((char) iArr[i]);
            }
        }
        if (jVar.h() && cVar.a() == null) {
            throw com.google.zxing.h.a();
        }
        id0.e eVar = new id0.e(null, jVar.toString(), null, str);
        eVar.p(cVar);
        return eVar;
    }

    private static String c(int[] iArr, int i) throws com.google.zxing.h {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i2 = 0; i2 < i; i2++) {
            bigIntegerAdd = bigIntegerAdd.add(c[(i - i2) - 1].multiply(BigInteger.valueOf(iArr[i2])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw com.google.zxing.h.a();
    }

    static int d(int[] iArr, int i, vd0.c cVar) throws com.google.zxing.h {
        int i2;
        if (i + 2 > iArr[0]) {
            throw com.google.zxing.h.a();
        }
        int[] iArr2 = new int[2];
        int i3 = 0;
        while (i3 < 2) {
            iArr2[i3] = iArr[i];
            i3++;
            i++;
        }
        String strC = c(iArr2, 2);
        if (strC.isEmpty()) {
            cVar.k(0);
        } else {
            try {
                cVar.k(Integer.parseInt(strC));
            } catch (NumberFormatException unused) {
                throw com.google.zxing.h.a();
            }
        }
        StringBuilder sb = new StringBuilder();
        while (i < iArr[0] && i < iArr.length && (i2 = iArr[i]) != 922 && i2 != 923) {
            sb.append(String.format("%03d", Integer.valueOf(i2)));
            i++;
        }
        if (sb.length() == 0) {
            throw com.google.zxing.h.a();
        }
        cVar.e(sb.toString());
        int i4 = iArr[i] == 923 ? i + 1 : -1;
        while (i < iArr[0]) {
            int i5 = iArr[i];
            if (i5 == 922) {
                i++;
                cVar.h(true);
            } else {
                if (i5 != 923) {
                    throw com.google.zxing.h.a();
                }
                switch (iArr[i + 1]) {
                    case 0:
                        id0.j jVar = new id0.j();
                        i = g(iArr, i + 2, jVar);
                        cVar.f(jVar.toString());
                        break;
                    case 1:
                        id0.j jVar2 = new id0.j();
                        i = f(iArr, i + 2, jVar2);
                        try {
                            cVar.j(Integer.parseInt(jVar2.toString()));
                        } catch (NumberFormatException unused2) {
                            throw com.google.zxing.h.a();
                        }
                        break;
                    case 2:
                        id0.j jVar3 = new id0.j();
                        i = f(iArr, i + 2, jVar3);
                        try {
                            cVar.m(Long.parseLong(jVar3.toString()));
                        } catch (NumberFormatException unused3) {
                            throw com.google.zxing.h.a();
                        }
                        break;
                    case 3:
                        id0.j jVar4 = new id0.j();
                        i = g(iArr, i + 2, jVar4);
                        cVar.l(jVar4.toString());
                        break;
                    case 4:
                        id0.j jVar5 = new id0.j();
                        i = g(iArr, i + 2, jVar5);
                        cVar.c(jVar5.toString());
                        break;
                    case 5:
                        id0.j jVar6 = new id0.j();
                        i = f(iArr, i + 2, jVar6);
                        try {
                            cVar.g(Long.parseLong(jVar6.toString()));
                        } catch (NumberFormatException unused4) {
                            throw com.google.zxing.h.a();
                        }
                        break;
                    case 6:
                        id0.j jVar7 = new id0.j();
                        i = f(iArr, i + 2, jVar7);
                        try {
                            cVar.d(Integer.parseInt(jVar7.toString()));
                        } catch (NumberFormatException unused5) {
                            throw com.google.zxing.h.a();
                        }
                        break;
                    default:
                        throw com.google.zxing.h.a();
                }
            }
        }
        if (i4 != -1) {
            int i6 = i - i4;
            if (cVar.b()) {
                i6--;
            }
            if (i6 > 0) {
                cVar.i(Arrays.copyOfRange(iArr, i4, i6 + i4));
            }
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0052 A[FALL_THROUGH, PHI: r3 r4
  0x0052: PHI (r3v10 wd0.e$b) = 
  (r3v1 wd0.e$b)
  (r3v1 wd0.e$b)
  (r3v2 wd0.e$b)
  (r3v1 wd0.e$b)
  (r3v1 wd0.e$b)
  (r3v3 wd0.e$b)
  (r3v1 wd0.e$b)
  (r3v1 wd0.e$b)
  (r3v5 wd0.e$b)
  (r3v12 wd0.e$b)
 binds: [B:70:0x00dd, B:65:0x00cc, B:67:0x00d0, B:59:0x00b9, B:53:0x00a9, B:56:0x00af, B:46:0x0095, B:40:0x0083, B:42:0x0087, B:23:0x0050] A[DONT_GENERATE, DONT_INLINE]
  0x0052: PHI (r4v13 wd0.e$b) = 
  (r4v1 wd0.e$b)
  (r4v1 wd0.e$b)
  (r4v3 wd0.e$b)
  (r4v1 wd0.e$b)
  (r4v1 wd0.e$b)
  (r4v6 wd0.e$b)
  (r4v1 wd0.e$b)
  (r4v1 wd0.e$b)
  (r4v9 wd0.e$b)
  (r4v1 wd0.e$b)
 binds: [B:70:0x00dd, B:65:0x00cc, B:67:0x00d0, B:59:0x00b9, B:53:0x00a9, B:56:0x00af, B:46:0x0095, B:40:0x0083, B:42:0x0087, B:23:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x009c  */
    private static b e(int[] iArr, int[] iArr2, int i, id0.j jVar, b bVar) {
        int i2;
        char c2;
        b bVar2;
        char c3;
        b bVar3;
        b bVar4 = bVar;
        b bVar5 = bVar4;
        b bVar6 = bVar5;
        int i3 = 0;
        while (i3 < i) {
            int i4 = iArr[i3];
            int i5 = a.a[bVar5.ordinal()];
            char c4 = SafeJsonPrimitive.NULL_CHAR;
            switch (i5) {
                case 1:
                    if (i4 >= 26) {
                        if (i4 != 900) {
                            if (i4 != 913) {
                                switch (i4) {
                                    case 26:
                                        break;
                                    case 27:
                                        bVar4 = b.LOWER;
                                        break;
                                    case 28:
                                        bVar4 = b.MIXED;
                                        break;
                                    case 29:
                                        bVar6 = bVar5;
                                        bVar5 = b.PUNCT_SHIFT;
                                    default:
                                        c4 = 0;
                                        break;
                                }
                                bVar3 = bVar6;
                                bVar6 = bVar5;
                                c3 = c4;
                            } else {
                                jVar.b((char) iArr2[i3]);
                            }
                            c4 = 0;
                            bVar3 = bVar6;
                            bVar6 = bVar5;
                            c3 = c4;
                        } else {
                            bVar4 = b.ALPHA;
                        }
                        c4 = 0;
                        bVar5 = bVar4;
                        bVar3 = bVar6;
                        bVar6 = bVar5;
                        c3 = c4;
                    } else {
                        i2 = i4 + 65;
                        c2 = (char) i2;
                        b bVar7 = bVar6;
                        bVar6 = bVar5;
                        c3 = c2;
                        bVar3 = bVar7;
                    }
                    break;
                case 2:
                    if (i4 >= 26) {
                        if (i4 != 900) {
                            if (i4 != 913) {
                                switch (i4) {
                                    case 27:
                                        bVar2 = b.ALPHA_SHIFT;
                                        b bVar8 = bVar2;
                                        bVar6 = bVar5;
                                        bVar5 = bVar8;
                                        break;
                                    case 28:
                                        bVar4 = b.MIXED;
                                        break;
                                    case 29:
                                        bVar2 = b.PUNCT_SHIFT;
                                        b bVar9 = bVar2;
                                        bVar6 = bVar5;
                                        bVar5 = bVar9;
                                        break;
                                }
                                bVar3 = bVar6;
                                bVar6 = bVar5;
                                c3 = c4;
                            } else {
                                jVar.b((char) iArr2[i3]);
                            }
                            c4 = 0;
                            bVar3 = bVar6;
                            bVar6 = bVar5;
                            c3 = c4;
                        } else {
                            bVar4 = b.ALPHA;
                        }
                        c4 = 0;
                        bVar5 = bVar4;
                        bVar3 = bVar6;
                        bVar6 = bVar5;
                        c3 = c4;
                    } else {
                        i2 = i4 + 97;
                        c2 = (char) i2;
                        b bVar10 = bVar6;
                        bVar6 = bVar5;
                        c3 = c2;
                        bVar3 = bVar10;
                    }
                    break;
                case 3:
                    if (i4 >= 25) {
                        if (i4 == 900) {
                            bVar4 = b.ALPHA;
                            c4 = 0;
                            bVar5 = bVar4;
                        } else {
                            if (i4 != 913) {
                                switch (i4) {
                                    case 25:
                                        bVar4 = b.PUNCT;
                                        c4 = 0;
                                        bVar5 = bVar4;
                                        break;
                                    case 26:
                                        break;
                                    case 27:
                                        bVar4 = b.LOWER;
                                        c4 = 0;
                                        bVar5 = bVar4;
                                        break;
                                    case 28:
                                        bVar4 = b.ALPHA;
                                        c4 = 0;
                                        bVar5 = bVar4;
                                        break;
                                    case 29:
                                        bVar6 = bVar5;
                                        bVar5 = b.PUNCT_SHIFT;
                                    default:
                                        c4 = 0;
                                        break;
                                }
                            } else {
                                jVar.b((char) iArr2[i3]);
                            }
                            c4 = 0;
                        }
                        bVar3 = bVar6;
                        bVar6 = bVar5;
                        c3 = c4;
                    } else {
                        c2 = b[i4];
                        b bVar11 = bVar6;
                        bVar6 = bVar5;
                        c3 = c2;
                        bVar3 = bVar11;
                    }
                    break;
                case 4:
                    if (i4 >= 29) {
                        if (i4 == 29 || i4 == 900) {
                            bVar4 = b.ALPHA;
                            bVar5 = bVar4;
                        } else if (i4 == 913) {
                            jVar.b((char) iArr2[i3]);
                        }
                        bVar3 = bVar6;
                        bVar6 = bVar5;
                        c3 = 0;
                    } else {
                        c2 = a[i4];
                        b bVar12 = bVar6;
                        bVar6 = bVar5;
                        c3 = c2;
                        bVar3 = bVar12;
                    }
                    break;
                case 5:
                    if (i4 >= 26) {
                        if (i4 != 26) {
                            if (i4 == 900) {
                                bVar5 = b.ALPHA;
                                c4 = 0;
                                bVar3 = bVar6;
                                bVar6 = bVar5;
                                c3 = c4;
                            } else {
                                c4 = 0;
                            }
                        }
                        bVar5 = bVar6;
                        bVar3 = bVar6;
                        bVar6 = bVar5;
                        c3 = c4;
                    } else {
                        c3 = (char) (i4 + 65);
                        bVar3 = bVar6;
                    }
                    break;
                case 6:
                    if (i4 < 29) {
                        c3 = a[i4];
                    } else if (i4 == 29 || i4 == 900) {
                        bVar5 = b.ALPHA;
                        bVar3 = bVar6;
                        bVar6 = bVar5;
                        c3 = 0;
                    } else {
                        if (i4 == 913) {
                            jVar.b((char) iArr2[i3]);
                        }
                        c3 = 0;
                    }
                    bVar3 = bVar6;
                    break;
                default:
                    bVar3 = bVar6;
                    bVar6 = bVar5;
                    c3 = 0;
                    break;
            }
            if (c3 != 0) {
                jVar.b(c3);
            }
            i3++;
            bVar5 = bVar6;
            bVar6 = bVar3;
        }
        return bVar4;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0007 A[SYNTHETIC] */
    private static int f(int[] iArr, int i, id0.j jVar) throws com.google.zxing.h {
        int[] iArr2 = new int[15];
        boolean z = false;
        int i2 = 0;
        while (true) {
            int i3 = iArr[0];
            if (i < i3 && !z) {
                int i4 = i + 1;
                int i5 = iArr[i];
                if (i4 == i3) {
                    z = true;
                }
                if (i5 < 900) {
                    iArr2[i2] = i5;
                    i2++;
                } else {
                    if (i5 != 900 && i5 != 901 && i5 != 927 && i5 != 928) {
                        switch (i5) {
                            case 922:
                            case 923:
                            case 924:
                                z = true;
                                break;
                        }
                    } else {
                        z = true;
                    }
                    if (i2 % 15 != 0 || i5 == 902 || z) {
                        if (i2 > 0) {
                            jVar.d(c(iArr2, i2));
                            i2 = 0;
                        }
                    }
                }
                i = i4;
                if (i2 % 15 != 0) {
                }
                if (i2 > 0) {
                    jVar.d(c(iArr2, i2));
                    i2 = 0;
                }
            }
        }
        return i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x003a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x003d. Please report as an issue. */
    private static int g(int[] iArr, int i, id0.j jVar) throws com.google.zxing.h {
        int i2 = iArr[0];
        int[] iArr2 = new int[(i2 - i) * 2];
        int[] iArr3 = new int[(i2 - i) * 2];
        b bVar = b.ALPHA;
        boolean z = false;
        int i3 = 0;
        while (i < iArr[0] && !z) {
            int i4 = i + 1;
            int i5 = iArr[i];
            if (i5 < 900) {
                iArr2[i3] = i5 / 30;
                iArr2[i3 + 1] = i5 % 30;
                i3 += 2;
            } else if (i5 == 913) {
                iArr2[i3] = 913;
                i += 2;
                iArr3[i3] = iArr[i4];
                i3++;
            } else if (i5 != 927) {
                if (i5 != 928) {
                    switch (i5) {
                        case 900:
                            iArr2[i3] = 900;
                            i3++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i5) {
                                case 922:
                                case 923:
                                case 924:
                                    break;
                                default:
                                    break;
                            }
                            break;
                    }
                }
                z = true;
            } else {
                b bVarE = e(iArr2, iArr3, i3, jVar, bVar);
                i += 2;
                jVar.f(iArr[i4]);
                int i6 = iArr[0];
                if (i > i6) {
                    throw com.google.zxing.h.a();
                }
                bVar = bVarE;
                iArr3 = new int[(i6 - i) * 2];
                iArr2 = new int[(i6 - i) * 2];
                i3 = 0;
            }
            i = i4;
        }
        e(iArr2, iArr3, i3, jVar, bVar);
        return i;
    }
}
