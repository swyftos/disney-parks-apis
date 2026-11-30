package com.google.zxing.qrcode.decoder;

import com.looksery.sdk.touch.Gestures;
import id0.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class d {
    private static final char[] a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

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
            try {
                a[h.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[h.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[h.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[h.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[h.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[h.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00da  */
    /* JADX WARN: Code duplicated, block: B:50:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00df  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ff A[LOOP:0: B:64:0x001e->B:61:0x00ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8 A[SYNTHETIC] */
    static id0.e a(byte[] bArr, j jVar, f fVar, Map<com.google.zxing.e, ?> map) throws com.google.zxing.h {
        int i;
        int i2;
        String string;
        byte[] bArr2 = bArr;
        id0.c cVar = new id0.c(bArr2);
        StringBuilder sb = new StringBuilder(50);
        int i3 = 1;
        ArrayList arrayList = new ArrayList(1);
        int iD = -1;
        int iD2 = -1;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        id0.d characterSetECIByValue = null;
        while (true) {
            try {
                h hVarForBits = cVar.a() < 4 ? h.TERMINATOR : h.forBits(cVar.d(4));
                int[] iArr = a.a;
                switch (iArr[hVarForBits.ordinal()]) {
                    case 5:
                        i = 4;
                        if (hVarForBits == h.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i2 = i;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = 2;
                                }
                            } else if (z2) {
                                i2 = 3;
                            } else {
                                if (z3) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            String string2 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (fVar == null) {
                                string = null;
                            } else {
                                string = fVar.toString();
                            }
                            return new id0.e(bArr2, string2, arrayList, string, iD, iD2, i2);
                        }
                        bArr2 = bArr;
                        break;
                    case 6:
                        hVarForBits = hVarForBits;
                        i = 4;
                        z = true;
                        z2 = true;
                        if (hVarForBits == h.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i2 = i;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = 2;
                                }
                            } else if (z2) {
                                i2 = 3;
                            } else {
                                if (z3) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            String string3 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (fVar == null) {
                                string = null;
                            } else {
                                string = fVar.toString();
                            }
                            return new id0.e(bArr2, string3, arrayList, string, iD, iD2, i2);
                        }
                        bArr2 = bArr;
                        break;
                    case 7:
                        hVarForBits = hVarForBits;
                        i = 4;
                        z = true;
                        z3 = true;
                        if (hVarForBits == h.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i2 = i;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = 2;
                                }
                            } else if (z2) {
                                i2 = 3;
                            } else {
                                if (z3) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            String string4 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (fVar == null) {
                                string = null;
                            } else {
                                string = fVar.toString();
                            }
                            return new id0.e(bArr2, string4, arrayList, string, iD, iD2, i2);
                        }
                        bArr2 = bArr;
                        break;
                    case 8:
                        hVarForBits = hVarForBits;
                        i = 4;
                        if (cVar.a() < 16) {
                            throw com.google.zxing.h.a();
                        }
                        iD = cVar.d(8);
                        iD2 = cVar.d(8);
                        if (hVarForBits == h.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i2 = i;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = 2;
                                }
                            } else if (z2) {
                                i2 = 3;
                            } else {
                                if (z3) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            String string5 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (fVar == null) {
                                string = null;
                            } else {
                                string = fVar.toString();
                            }
                            return new id0.e(bArr2, string5, arrayList, string, iD, iD2, i2);
                        }
                        bArr2 = bArr;
                        break;
                        break;
                    case 9:
                        hVarForBits = hVarForBits;
                        i = 4;
                        characterSetECIByValue = id0.d.getCharacterSetECIByValue(g(cVar));
                        if (characterSetECIByValue == null) {
                            throw com.google.zxing.h.a();
                        }
                        if (hVarForBits == h.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i2 = i;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = 2;
                                }
                            } else if (z2) {
                                i2 = 3;
                            } else {
                                if (z3) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            String string6 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (fVar == null) {
                                string = null;
                            } else {
                                string = fVar.toString();
                            }
                            return new id0.e(bArr2, string6, arrayList, string, iD, iD2, i2);
                        }
                        bArr2 = bArr;
                        break;
                        break;
                    case 10:
                        hVarForBits = hVarForBits;
                        i = 4;
                        int iD3 = cVar.d(4);
                        int iD4 = cVar.d(hVarForBits.getCharacterCountBits(jVar));
                        if (iD3 == 1) {
                            d(cVar, sb, iD4);
                        }
                        if (hVarForBits == h.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i2 = i;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = 2;
                                }
                            } else if (z2) {
                                i2 = 3;
                            } else {
                                if (z3) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            String string7 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (fVar == null) {
                                string = null;
                            } else {
                                string = fVar.toString();
                            }
                            return new id0.e(bArr2, string7, arrayList, string, iD, iD2, i2);
                        }
                        bArr2 = bArr;
                        break;
                    default:
                        int iD5 = cVar.d(hVarForBits.getCharacterCountBits(jVar));
                        int i4 = iArr[hVarForBits.ordinal()];
                        if (i4 == 1) {
                            f(cVar, sb, iD5);
                        } else if (i4 == 2) {
                            b(cVar, sb, iD5, z);
                        } else if (i4 == 3) {
                            c(cVar, sb, iD5, characterSetECIByValue, arrayList, map);
                        } else {
                            if (i4 != 4) {
                                throw com.google.zxing.h.a();
                            }
                            e(cVar, sb, iD5);
                        }
                        i = 4;
                        if (hVarForBits == h.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i2 = i;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = 2;
                                }
                            } else if (z2) {
                                i2 = 3;
                            } else {
                                if (z3) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            String string8 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (fVar == null) {
                                string = null;
                            } else {
                                string = fVar.toString();
                            }
                            return new id0.e(bArr2, string8, arrayList, string, iD, iD2, i2);
                        }
                        bArr2 = bArr;
                        break;
                }
            } catch (IllegalArgumentException unused) {
                throw com.google.zxing.h.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    private static void b(id0.c cVar, StringBuilder sb, int i, boolean z) throws com.google.zxing.h {
        while (i > 1) {
            if (cVar.a() < 11) {
                throw com.google.zxing.h.a();
            }
            int iD = cVar.d(11);
            sb.append(h(iD / 45));
            sb.append(h(iD % 45));
            i -= 2;
        }
        if (i == 1) {
            if (cVar.a() < 6) {
                throw com.google.zxing.h.a();
            }
            sb.append(h(cVar.d(6)));
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    private static void c(id0.c cVar, StringBuilder sb, int i, id0.d dVar, Collection<byte[]> collection, Map<com.google.zxing.e, ?> map) throws com.google.zxing.h {
        if (i * 8 > cVar.a()) {
            throw com.google.zxing.h.a();
        }
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) cVar.d(8);
        }
        sb.append(new String(bArr, dVar == null ? p.a(bArr, map) : dVar.getCharset()));
        collection.add(bArr);
    }

    private static void d(id0.c cVar, StringBuilder sb, int i) throws com.google.zxing.h {
        if (p.c == null) {
            throw com.google.zxing.h.a();
        }
        if (i * 13 > cVar.a()) {
            throw com.google.zxing.h.a();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iD = cVar.d(13);
            int i3 = (iD % 96) | ((iD / 96) << 8);
            int i4 = i3 + (i3 < 2560 ? 41377 : 42657);
            bArr[i2] = (byte) ((i4 >> 8) & 255);
            bArr[i2 + 1] = (byte) (i4 & 255);
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, p.c));
    }

    private static void e(id0.c cVar, StringBuilder sb, int i) throws com.google.zxing.h {
        if (i * 13 > cVar.a()) {
            throw com.google.zxing.h.a();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iD = cVar.d(13);
            int i3 = (iD % 192) | ((iD / 192) << 8);
            int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, p.b));
    }

    private static void f(id0.c cVar, StringBuilder sb, int i) throws com.google.zxing.h {
        while (i >= 3) {
            if (cVar.a() < 10) {
                throw com.google.zxing.h.a();
            }
            int iD = cVar.d(10);
            if (iD >= 1000) {
                throw com.google.zxing.h.a();
            }
            sb.append(h(iD / 100));
            sb.append(h((iD / 10) % 10));
            sb.append(h(iD % 10));
            i -= 3;
        }
        if (i == 2) {
            if (cVar.a() < 7) {
                throw com.google.zxing.h.a();
            }
            int iD2 = cVar.d(7);
            if (iD2 >= 100) {
                throw com.google.zxing.h.a();
            }
            sb.append(h(iD2 / 10));
            sb.append(h(iD2 % 10));
            return;
        }
        if (i == 1) {
            if (cVar.a() < 4) {
                throw com.google.zxing.h.a();
            }
            int iD3 = cVar.d(4);
            if (iD3 >= 10) {
                throw com.google.zxing.h.a();
            }
            sb.append(h(iD3));
        }
    }

    private static int g(id0.c cVar) throws com.google.zxing.h {
        int iD = cVar.d(8);
        if ((iD & Gestures.TYPE_LONG_PRESS) == 0) {
            return iD & 127;
        }
        if ((iD & 192) == 128) {
            return cVar.d(8) | ((iD & 63) << 8);
        }
        if ((iD & 224) == 192) {
            return cVar.d(16) | ((iD & 31) << 16);
        }
        throw com.google.zxing.h.a();
    }

    private static char h(int i) throws com.google.zxing.h {
        char[] cArr = a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw com.google.zxing.h.a();
    }
}
