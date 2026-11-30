package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p90 {
    /* JADX WARN: Code duplicated, block: B:50:0x0145  */
    /* JADX WARN: Code duplicated, block: B:55:0x0156  */
    /* JADX WARN: Code duplicated, block: B:57:0x015a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0166  */
    /* JADX WARN: Code duplicated, block: B:59:0x0172  */
    /* JADX WARN: Code duplicated, block: B:60:0x0182  */
    /* JADX WARN: Code duplicated, block: B:61:0x0192  */
    /* JADX WARN: Code duplicated, block: B:63:0x019b  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01af  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:80:0x0200  */
    /* JADX WARN: Code duplicated, block: B:82:0x0208  */
    /* JADX WARN: Code duplicated, block: B:83:0x020d  */
    /* JADX WARN: Code duplicated, block: B:84:0x020f  */
    /* JADX WARN: Code duplicated, block: B:85:0x021a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0225  */
    /* JADX WARN: Code duplicated, block: B:87:0x022c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0150 A[SYNTHETIC] */
    public static int a(int i, Object obj, Object obj2) {
        int iH;
        int iA;
        int iQ;
        int i2;
        a85 a85Var;
        int iP;
        int iIntValue;
        int iA2;
        int iQ2;
        wo woVar = (wo) obj;
        m4 m4Var = (m4) obj2;
        int iA3 = 0;
        if (woVar.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : woVar.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            m4Var.getClass();
            int iP2 = l26.P(i);
            w76 w76Var = m4Var.a;
            a85 a85Var2 = w76Var.a;
            int i3 = pu.c;
            int iH2 = 1;
            int iP3 = l26.P(1);
            a85 a85Var3 = a85.GROUP;
            if (a85Var2 == a85Var3) {
                iP3 *= 2;
            }
            int[] iArr = zj.b;
            switch (iArr[a85Var2.ordinal()]) {
                case 1:
                    ((Double) key).getClass();
                    iH = 8;
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i4 = iH2 + iP + i2;
                            iA3 = lz.a(i4, i4, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i5 = iH2 + iP + i2;
                            iA3 = lz.a(i5, i5, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i6 = iH2 + iP + i2;
                            iA3 = lz.a(i6, i6, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i7 = iH2 + iP + i2;
                            iA3 = lz.a(i7, i7, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i8 = iH2 + iP + i2;
                            iA3 = lz.a(i8, i8, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i9 = iH2 + iP + i2;
                            iA3 = lz.a(i9, i9, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i10 = iH2 + iP + i2;
                            iA3 = lz.a(i10, i10, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i11 = iH2 + iP + i2;
                            iA3 = lz.a(i11, i11, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i12 = iH2 + iP + i2;
                            iA3 = lz.a(i12, i12, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i13 = iH2 + iP + i2;
                            iA3 = lz.a(i13, i13, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i14 = iH2 + iP + i2;
                            iA3 = lz.a(i14, i14, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i15 = iH2 + iP + i2;
                            iA3 = lz.a(i15, i15, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i16 = iH2 + iP + i2;
                            iA3 = lz.a(i16, i16, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i17 = iH2 + iP + i2;
                            iA3 = lz.a(i17, i17, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i18 = iH2 + iP + i2;
                            iA3 = lz.a(i18, i18, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i19 = iH2 + iP + i2;
                            iA3 = lz.a(i19, i19, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i110 = iH2 + iP + i2;
                            iA3 = lz.a(i110, i110, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i111 = iH2 + iP + i2;
                            iA3 = lz.a(i111, i111, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 2:
                    ((Float) key).getClass();
                    iH = 4;
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i112 = iH2 + iP + i2;
                            iA3 = lz.a(i112, i112, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i113 = iH2 + iP + i2;
                            iA3 = lz.a(i113, i113, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i114 = iH2 + iP + i2;
                            iA3 = lz.a(i114, i114, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i115 = iH2 + iP + i2;
                            iA3 = lz.a(i115, i115, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i116 = iH2 + iP + i2;
                            iA3 = lz.a(i116, i116, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i117 = iH2 + iP + i2;
                            iA3 = lz.a(i117, i117, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i118 = iH2 + iP + i2;
                            iA3 = lz.a(i118, i118, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i119 = iH2 + iP + i2;
                            iA3 = lz.a(i119, i119, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i1110 = iH2 + iP + i2;
                            iA3 = lz.a(i1110, i1110, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i1111 = iH2 + iP + i2;
                            iA3 = lz.a(i1111, i1111, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i1112 = iH2 + iP + i2;
                            iA3 = lz.a(i1112, i1112, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i1113 = iH2 + iP + i2;
                            iA3 = lz.a(i1113, i1113, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i1114 = iH2 + iP + i2;
                            iA3 = lz.a(i1114, i1114, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i1115 = iH2 + iP + i2;
                            iA3 = lz.a(i1115, i1115, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i1116 = iH2 + iP + i2;
                            iA3 = lz.a(i1116, i1116, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i1117 = iH2 + iP + i2;
                            iA3 = lz.a(i1117, i1117, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i1118 = iH2 + iP + i2;
                            iA3 = lz.a(i1118, i1118, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i1119 = iH2 + iP + i2;
                            iA3 = lz.a(i1119, i1119, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 3:
                    iH = l26.h(((Long) key).longValue());
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i11110 = iH2 + iP + i2;
                            iA3 = lz.a(i11110, i11110, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i11111 = iH2 + iP + i2;
                            iA3 = lz.a(i11111, i11111, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11112 = iH2 + iP + i2;
                            iA3 = lz.a(i11112, i11112, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11113 = iH2 + iP + i2;
                            iA3 = lz.a(i11113, i11113, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i11114 = iH2 + iP + i2;
                            iA3 = lz.a(i11114, i11114, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i11115 = iH2 + iP + i2;
                            iA3 = lz.a(i11115, i11115, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i11116 = iH2 + iP + i2;
                            iA3 = lz.a(i11116, i11116, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i11117 = iH2 + iP + i2;
                            iA3 = lz.a(i11117, i11117, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i11118 = iH2 + iP + i2;
                            iA3 = lz.a(i11118, i11118, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i11119 = iH2 + iP + i2;
                            iA3 = lz.a(i11119, i11119, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i111110 = iH2 + iP + i2;
                            iA3 = lz.a(i111110, i111110, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i111111 = iH2 + iP + i2;
                            iA3 = lz.a(i111111, i111111, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i111112 = iH2 + iP + i2;
                            iA3 = lz.a(i111112, i111112, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i111113 = iH2 + iP + i2;
                            iA3 = lz.a(i111113, i111113, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i111114 = iH2 + iP + i2;
                            iA3 = lz.a(i111114, i111114, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i111115 = iH2 + iP + i2;
                            iA3 = lz.a(i111115, i111115, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i111116 = iH2 + iP + i2;
                            iA3 = lz.a(i111116, i111116, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i111117 = iH2 + iP + i2;
                            iA3 = lz.a(i111117, i111117, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 4:
                    iH = l26.h(((Long) key).longValue());
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i111118 = iH2 + iP + i2;
                            iA3 = lz.a(i111118, i111118, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i111119 = iH2 + iP + i2;
                            iA3 = lz.a(i111119, i111119, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i1111110 = iH2 + iP + i2;
                            iA3 = lz.a(i1111110, i1111110, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i1111111 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111, i1111111, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i1111112 = iH2 + iP + i2;
                            iA3 = lz.a(i1111112, i1111112, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i1111113 = iH2 + iP + i2;
                            iA3 = lz.a(i1111113, i1111113, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i1111114 = iH2 + iP + i2;
                            iA3 = lz.a(i1111114, i1111114, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i1111115 = iH2 + iP + i2;
                            iA3 = lz.a(i1111115, i1111115, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i1111116 = iH2 + iP + i2;
                            iA3 = lz.a(i1111116, i1111116, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i1111117 = iH2 + iP + i2;
                            iA3 = lz.a(i1111117, i1111117, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i1111118 = iH2 + iP + i2;
                            iA3 = lz.a(i1111118, i1111118, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i1111119 = iH2 + iP + i2;
                            iA3 = lz.a(i1111119, i1111119, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i11111110 = iH2 + iP + i2;
                            iA3 = lz.a(i11111110, i11111110, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i11111111 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111, i11111111, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i11111112 = iH2 + iP + i2;
                            iA3 = lz.a(i11111112, i11111112, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i11111113 = iH2 + iP + i2;
                            iA3 = lz.a(i11111113, i11111113, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i11111114 = iH2 + iP + i2;
                            iA3 = lz.a(i11111114, i11111114, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i11111115 = iH2 + iP + i2;
                            iA3 = lz.a(i11111115, i11111115, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 5:
                    int iIntValue2 = ((Integer) key).intValue();
                    iH = iIntValue2 >= 0 ? l26.Q(iIntValue2) : 10;
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i11111116 = iH2 + iP + i2;
                            iA3 = lz.a(i11111116, i11111116, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i11111117 = iH2 + iP + i2;
                            iA3 = lz.a(i11111117, i11111117, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11111118 = iH2 + iP + i2;
                            iA3 = lz.a(i11111118, i11111118, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11111119 = iH2 + iP + i2;
                            iA3 = lz.a(i11111119, i11111119, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i111111110, i111111110, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111, i111111111, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i111111112, i111111112, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i111111113, i111111113, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i111111114, i111111114, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i111111115, i111111115, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i111111116, i111111116, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i111111117, i111111117, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i111111118, i111111118, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i111111119, i111111119, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i1111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111110, i1111111110, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i1111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111, i1111111111, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i1111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111112, i1111111112, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i1111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111113, i1111111113, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 6:
                    ((Long) key).getClass();
                    iH = 8;
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i1111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111114, i1111111114, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i1111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111115, i1111111115, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i1111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111116, i1111111116, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i1111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111117, i1111111117, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i1111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111118, i1111111118, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i1111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111119, i1111111119, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i11111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111110, i11111111110, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i11111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111, i11111111111, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i11111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111112, i11111111112, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i11111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111113, i11111111113, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i11111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111114, i11111111114, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i11111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111115, i11111111115, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i11111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111116, i11111111116, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i11111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111117, i11111111117, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i11111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111118, i11111111118, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i11111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111119, i11111111119, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111110, i111111111110, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111, i111111111111, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 7:
                    ((Integer) key).getClass();
                    iH = 4;
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111112, i111111111112, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111113, i111111111113, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111114, i111111111114, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111115, i111111111115, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111116, i111111111116, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111117, i111111111117, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111118, i111111111118, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111119, i111111111119, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i1111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111110, i1111111111110, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i1111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111, i1111111111111, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i1111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111112, i1111111111112, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i1111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111113, i1111111111113, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i1111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111114, i1111111111114, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i1111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111115, i1111111111115, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i1111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111116, i1111111111116, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i1111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111117, i1111111111117, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i1111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111118, i1111111111118, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i1111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111119, i1111111111119, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 8:
                    ((Boolean) key).getClass();
                    iH = 1;
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i11111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111110, i11111111111110, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i11111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111, i11111111111111, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111112, i11111111111112, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111113, i11111111111113, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i11111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111114, i11111111111114, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i11111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111115, i11111111111115, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i11111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111116, i11111111111116, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i11111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111117, i11111111111117, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i11111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111118, i11111111111118, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i11111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111119, i11111111111119, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111110, i111111111111110, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111, i111111111111111, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111112, i111111111111112, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111113, i111111111111113, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111114, i111111111111114, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111115, i111111111111115, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111116, i111111111111116, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111117, i111111111111117, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 9:
                    iH = ((sm1) ((t40) key)).a(null);
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111118, i111111111111118, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111119, i111111111111119, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i1111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111110, i1111111111111110, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i1111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111, i1111111111111111, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i1111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111112, i1111111111111112, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i1111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111113, i1111111111111113, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i1111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111114, i1111111111111114, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i1111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111115, i1111111111111115, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i1111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111116, i1111111111111116, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i1111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111117, i1111111111111117, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i1111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111118, i1111111111111118, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i1111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111119, i1111111111111119, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i11111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111110, i11111111111111110, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i11111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111, i11111111111111111, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i11111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111112, i11111111111111112, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i11111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111113, i11111111111111113, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i11111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111114, i11111111111111114, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i11111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111115, i11111111111111115, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 10:
                    iA = ((sm1) ((t40) key)).a(null);
                    iQ = l26.Q(iA);
                    iH = iA + iQ;
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i11111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111116, i11111111111111116, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i11111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111117, i11111111111111117, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111118, i11111111111111118, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111119, i11111111111111119, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111110, i111111111111111110, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111, i111111111111111111, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111112, i111111111111111112, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111113, i111111111111111113, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111114, i111111111111111114, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111115, i111111111111111115, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111116, i111111111111111116, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111117, i111111111111111117, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111118, i111111111111111118, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111119, i111111111111111119, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i1111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111110, i1111111111111111110, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i1111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111, i1111111111111111111, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i1111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111112, i1111111111111111112, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i1111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111113, i1111111111111111113, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 11:
                    iH = key instanceof cy3 ? l26.i((cy3) key) : l26.j((String) key);
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i1111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111114, i1111111111111111114, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i1111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111115, i1111111111111111115, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i1111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111116, i1111111111111111116, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i1111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111117, i1111111111111111117, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i1111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111118, i1111111111111111118, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i1111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111119, i1111111111111111119, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i11111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111110, i11111111111111111110, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i11111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111, i11111111111111111111, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i11111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111112, i11111111111111111112, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i11111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111113, i11111111111111111113, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i11111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111114, i11111111111111111114, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i11111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111115, i11111111111111111115, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i11111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111116, i11111111111111111116, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i11111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111117, i11111111111111111117, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i11111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111118, i11111111111111111118, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i11111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111119, i11111111111111111119, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i111111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111110, i111111111111111111110, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i111111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111, i111111111111111111111, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 12:
                    if (key instanceof cy3) {
                        iH = l26.i((cy3) key);
                    } else {
                        iA = ((byte[]) key).length;
                        iQ = l26.Q(iA);
                        iH = iA + iQ;
                    }
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i111111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111112, i111111111111111111112, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i111111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111113, i111111111111111111113, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i111111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111114, i111111111111111111114, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i111111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111115, i111111111111111111115, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i111111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111116, i111111111111111111116, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i111111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111117, i111111111111111111117, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i111111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111118, i111111111111111111118, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i111111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111119, i111111111111111111119, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i1111111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111110, i1111111111111111111110, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i1111111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111, i1111111111111111111111, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i1111111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111112, i1111111111111111111112, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i1111111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111113, i1111111111111111111113, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i1111111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111114, i1111111111111111111114, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i1111111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111115, i1111111111111111111115, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i1111111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111116, i1111111111111111111116, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i1111111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111117, i1111111111111111111117, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i1111111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111118, i1111111111111111111118, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i1111111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111119, i1111111111111111111119, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 13:
                    iH = l26.Q(((Integer) key).intValue());
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i11111111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111110, i11111111111111111111110, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i11111111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111, i11111111111111111111111, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11111111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111112, i11111111111111111111112, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11111111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111113, i11111111111111111111113, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i11111111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111114, i11111111111111111111114, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i11111111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111115, i11111111111111111111115, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i11111111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111116, i11111111111111111111116, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i11111111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111117, i11111111111111111111117, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i11111111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111118, i11111111111111111111118, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i11111111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111119, i11111111111111111111119, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i111111111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111110, i111111111111111111111110, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i111111111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111, i111111111111111111111111, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i111111111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111112, i111111111111111111111112, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i111111111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111113, i111111111111111111111113, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i111111111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111114, i111111111111111111111114, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i111111111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111115, i111111111111111111111115, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i111111111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111116, i111111111111111111111116, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i111111111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111117, i111111111111111111111117, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 14:
                    ((Integer) key).getClass();
                    iH = 4;
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i111111111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111118, i111111111111111111111118, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i111111111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111119, i111111111111111111111119, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i1111111111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111110, i1111111111111111111111110, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i1111111111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111, i1111111111111111111111111, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i1111111111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111112, i1111111111111111111111112, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i1111111111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111113, i1111111111111111111111113, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i1111111111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111114, i1111111111111111111111114, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i1111111111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111115, i1111111111111111111111115, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i1111111111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111116, i1111111111111111111111116, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i1111111111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111117, i1111111111111111111111117, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i1111111111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111118, i1111111111111111111111118, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i1111111111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111119, i1111111111111111111111119, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i11111111111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111110, i11111111111111111111111110, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i11111111111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111, i11111111111111111111111111, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i11111111111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111112, i11111111111111111111111112, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i11111111111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111113, i11111111111111111111111113, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i11111111111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111114, i11111111111111111111111114, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i11111111111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111115, i11111111111111111111111115, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 15:
                    ((Long) key).getClass();
                    iH = 8;
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i11111111111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111116, i11111111111111111111111116, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i11111111111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111117, i11111111111111111111111117, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11111111111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111118, i11111111111111111111111118, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11111111111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111119, i11111111111111111111111119, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i111111111111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111110, i111111111111111111111111110, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i111111111111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111, i111111111111111111111111111, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i111111111111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111112, i111111111111111111111111112, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i111111111111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111113, i111111111111111111111111113, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i111111111111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111114, i111111111111111111111111114, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i111111111111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111115, i111111111111111111111111115, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i111111111111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111116, i111111111111111111111111116, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i111111111111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111117, i111111111111111111111111117, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i111111111111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111118, i111111111111111111111111118, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i111111111111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111119, i111111111111111111111111119, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i1111111111111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111110, i1111111111111111111111111110, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i1111111111111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111111, i1111111111111111111111111111, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i1111111111111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111112, i1111111111111111111111111112, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i1111111111111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111113, i1111111111111111111111111113, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 16:
                    iH = l26.Q(l26.R(((Integer) key).intValue()));
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i1111111111111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111114, i1111111111111111111111111114, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i1111111111111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111115, i1111111111111111111111111115, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i1111111111111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111116, i1111111111111111111111111116, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i1111111111111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111117, i1111111111111111111111111117, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i1111111111111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111118, i1111111111111111111111111118, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i1111111111111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111119, i1111111111111111111111111119, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i11111111111111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111110, i11111111111111111111111111110, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i11111111111111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111111, i11111111111111111111111111111, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i11111111111111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111112, i11111111111111111111111111112, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i11111111111111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111113, i11111111111111111111111111113, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i11111111111111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111114, i11111111111111111111111111114, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i11111111111111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111115, i11111111111111111111111111115, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i11111111111111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111116, i11111111111111111111111111116, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i11111111111111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111117, i11111111111111111111111111117, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i11111111111111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111118, i11111111111111111111111111118, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i11111111111111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111119, i11111111111111111111111111119, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i111111111111111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111110, i111111111111111111111111111110, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i111111111111111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111111, i111111111111111111111111111111, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 17:
                    iH = l26.h(l26.s(((Long) key).longValue()));
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i111111111111111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111112, i111111111111111111111111111112, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i111111111111111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111113, i111111111111111111111111111113, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i111111111111111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111114, i111111111111111111111111111114, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i111111111111111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111115, i111111111111111111111111111115, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i111111111111111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111116, i111111111111111111111111111116, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i111111111111111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111117, i111111111111111111111111111117, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i111111111111111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111118, i111111111111111111111111111118, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i111111111111111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111119, i111111111111111111111111111119, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i1111111111111111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111111110, i1111111111111111111111111111110, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i1111111111111111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111111111, i1111111111111111111111111111111, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i1111111111111111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111111112, i1111111111111111111111111111112, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i1111111111111111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111111113, i1111111111111111111111111111113, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i1111111111111111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111111114, i1111111111111111111111111111114, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i1111111111111111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111111115, i1111111111111111111111111111115, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i1111111111111111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111111116, i1111111111111111111111111111116, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i1111111111111111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111111117, i1111111111111111111111111111117, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i1111111111111111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111111118, i1111111111111111111111111111118, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i1111111111111111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i1111111111111111111111111111119, i1111111111111111111111111111119, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                case 18:
                    iH = key instanceof yp3 ? l26.y(((yp3) key).a()) : l26.y(((Integer) key).intValue());
                    i2 = iH + iP3;
                    a85Var = w76Var.c;
                    iP = l26.P(2);
                    if (a85Var == a85Var3) {
                        iP *= 2;
                    }
                    switch (iArr[a85Var.ordinal()]) {
                        case 1:
                            ((Double) value).getClass();
                            iH2 = 8;
                            int i11111111111111111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111111110, i11111111111111111111111111111110, iP2, iA3);
                            break;
                        case 2:
                            ((Float) value).getClass();
                            iH2 = 4;
                            int i11111111111111111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111111111, i11111111111111111111111111111111, iP2, iA3);
                            break;
                        case 3:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11111111111111111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111111112, i11111111111111111111111111111112, iP2, iA3);
                            break;
                        case 4:
                            iH2 = l26.h(((Long) value).longValue());
                            int i11111111111111111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111111113, i11111111111111111111111111111113, iP2, iA3);
                            break;
                        case 5:
                            iIntValue = ((Integer) value).intValue();
                            if (iIntValue >= 0) {
                                iH2 = l26.Q(iIntValue);
                            } else {
                                iH2 = 10;
                            }
                            int i11111111111111111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111111114, i11111111111111111111111111111114, iP2, iA3);
                            break;
                        case 6:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i11111111111111111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111111115, i11111111111111111111111111111115, iP2, iA3);
                            break;
                        case 7:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i11111111111111111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111111116, i11111111111111111111111111111116, iP2, iA3);
                            break;
                        case 8:
                            ((Boolean) value).getClass();
                            int i11111111111111111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111111117, i11111111111111111111111111111117, iP2, iA3);
                            break;
                        case 9:
                            iH2 = ((sm1) ((t40) value)).a(null);
                            int i11111111111111111111111111111118 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111111118, i11111111111111111111111111111118, iP2, iA3);
                            break;
                        case 10:
                            iA2 = ((sm1) ((t40) value)).a(null);
                            iQ2 = l26.Q(iA2);
                            iH2 = iQ2 + iA2;
                            int i11111111111111111111111111111119 = iH2 + iP + i2;
                            iA3 = lz.a(i11111111111111111111111111111119, i11111111111111111111111111111119, iP2, iA3);
                            break;
                        case 11:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iH2 = l26.j((String) value);
                            }
                            int i111111111111111111111111111111110 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111111110, i111111111111111111111111111111110, iP2, iA3);
                            break;
                        case 12:
                            if (value instanceof cy3) {
                                iH2 = l26.i((cy3) value);
                            } else {
                                iA2 = ((byte[]) value).length;
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                            }
                            int i111111111111111111111111111111111 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111111111, i111111111111111111111111111111111, iP2, iA3);
                            break;
                        case 13:
                            iH2 = l26.Q(((Integer) value).intValue());
                            int i111111111111111111111111111111112 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111111112, i111111111111111111111111111111112, iP2, iA3);
                            break;
                        case 14:
                            ((Integer) value).getClass();
                            iH2 = 4;
                            int i111111111111111111111111111111113 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111111113, i111111111111111111111111111111113, iP2, iA3);
                            break;
                        case 15:
                            ((Long) value).getClass();
                            iH2 = 8;
                            int i111111111111111111111111111111114 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111111114, i111111111111111111111111111111114, iP2, iA3);
                            break;
                        case 16:
                            iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                            int i111111111111111111111111111111115 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111111115, i111111111111111111111111111111115, iP2, iA3);
                            break;
                        case 17:
                            iH2 = l26.h(l26.s(((Long) value).longValue()));
                            int i111111111111111111111111111111116 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111111116, i111111111111111111111111111111116, iP2, iA3);
                            break;
                        case 18:
                            if (value instanceof yp3) {
                                iH2 = l26.y(((yp3) value).a());
                            } else {
                                iH2 = l26.y(((Integer) value).intValue());
                            }
                            int i111111111111111111111111111111117 = iH2 + iP + i2;
                            iA3 = lz.a(i111111111111111111111111111111117, i111111111111111111111111111111117, iP2, iA3);
                            break;
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                    break;
                default:
                    throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
            }
        }
        return iA3;
    }

    public static wo b() {
        wo woVar = wo.b;
        return woVar.isEmpty() ? new wo() : new wo(woVar);
    }

    public static wo c(Object obj, Object obj2) {
        wo woVar = (wo) obj;
        wo woVar2 = (wo) obj2;
        if (woVar2.isEmpty()) {
            return woVar;
        }
        if (!woVar.a) {
            woVar = woVar.isEmpty() ? new wo() : new wo(woVar);
        }
        if (!woVar.a) {
            throw new UnsupportedOperationException();
        }
        if (!woVar2.isEmpty()) {
            woVar.putAll(woVar2);
        }
        return woVar;
    }

    public static w76 d(Object obj) {
        return ((m4) obj).a;
    }

    public static wo e(Object obj) {
        return (wo) obj;
    }

    public static boolean f(Object obj) {
        return !((wo) obj).a;
    }

    public static Object g(Object obj) {
        ((wo) obj).a = false;
        return obj;
    }
}
