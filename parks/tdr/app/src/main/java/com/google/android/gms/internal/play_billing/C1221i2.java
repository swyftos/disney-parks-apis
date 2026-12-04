package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1221i2<T> implements InterfaceC1256p2<T> {
    private static final int[] l = new int[0];
    private static final Unsafe m = I2.l();
    private final int[] a;
    private final Object[] b;
    private final int c;
    private final int d;
    private final InterfaceC1206f2 e;
    private final boolean f;
    private final int[] g;
    private final int h;
    private final int i;
    private final B2 j;
    private final AbstractC1255p1 k;

    private C1221i2(int[] iArr, Object[] objArr, int i, int i2, InterfaceC1206f2 interfaceC1206f2, boolean z, int[] iArr2, int i3, int i4, C1231k2 c1231k2, R1 r1, B2 b2, AbstractC1255p1 abstractC1255p1, C1181a2 c1181a2) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        boolean z2 = false;
        if (abstractC1255p1 != null && (interfaceC1206f2 instanceof A1)) {
            z2 = true;
        }
        this.f = z2;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = b2;
        this.k = abstractC1255p1;
        this.e = interfaceC1206f2;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0274  */
    /* JADX WARN: Code duplicated, block: B:131:0x028c  */
    /* JADX WARN: Code duplicated, block: B:132:0x028f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03b0  */
    static C1221i2 A(Class cls, InterfaceC1191c2 interfaceC1191c2, C1231k2 c1231k2, R1 r1, B2 b2, AbstractC1255p1 abstractC1255p1, C1181a2 c1181a2) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        char cCharAt;
        int i13;
        char cCharAt2;
        int i14;
        char cCharAt3;
        int i15;
        char cCharAt4;
        int i16;
        char cCharAt5;
        int i17;
        char cCharAt6;
        int i18;
        char cCharAt7;
        int i19;
        char cCharAt8;
        int i20;
        int i21;
        int i22;
        int iObjectFieldOffset;
        char c;
        int iObjectFieldOffset2;
        int i23;
        int i24;
        int i25;
        Field fieldO;
        char cCharAt9;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field fieldO2;
        int i31;
        Object obj2;
        Field fieldO3;
        int i32;
        char cCharAt10;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        int i35;
        char cCharAt13;
        if (!(interfaceC1191c2 instanceof C1251o2)) {
            throw null;
        }
        C1251o2 c1251o2 = (C1251o2) interfaceC1191c2;
        String strA = c1251o2.a();
        int length = strA.length();
        char c2 = 55296;
        if (strA.charAt(0) >= 55296) {
            int i36 = 1;
            while (true) {
                i = i36 + 1;
                if (strA.charAt(i36) < 55296) {
                    break;
                }
                i36 = i;
            }
        } else {
            i = 1;
        }
        int i37 = i + 1;
        int iCharAt2 = strA.charAt(i);
        if (iCharAt2 >= 55296) {
            int i38 = iCharAt2 & 8191;
            int i39 = 13;
            while (true) {
                i35 = i37 + 1;
                cCharAt13 = strA.charAt(i37);
                if (cCharAt13 < 55296) {
                    break;
                }
                i38 |= (cCharAt13 & 8191) << i39;
                i39 += 13;
                i37 = i35;
            }
            iCharAt2 = i38 | (cCharAt13 << i39);
            i37 = i35;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i10 = 0;
            iCharAt = 0;
            i2 = 0;
            i4 = 0;
            i9 = 0;
            iArr = l;
            i11 = 0;
        } else {
            int i40 = i37 + 1;
            int iCharAt3 = strA.charAt(i37);
            if (iCharAt3 >= 55296) {
                int i41 = iCharAt3 & 8191;
                int i42 = 13;
                while (true) {
                    i19 = i40 + 1;
                    cCharAt8 = strA.charAt(i40);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt8 & 8191) << i42;
                    i42 += 13;
                    i40 = i19;
                }
                iCharAt3 = i41 | (cCharAt8 << i42);
                i40 = i19;
            }
            int i43 = i40 + 1;
            int iCharAt4 = strA.charAt(i40);
            if (iCharAt4 >= 55296) {
                int i44 = iCharAt4 & 8191;
                int i45 = 13;
                while (true) {
                    i18 = i43 + 1;
                    cCharAt7 = strA.charAt(i43);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt7 & 8191) << i45;
                    i45 += 13;
                    i43 = i18;
                }
                iCharAt4 = i44 | (cCharAt7 << i45);
                i43 = i18;
            }
            int i46 = i43 + 1;
            int iCharAt5 = strA.charAt(i43);
            if (iCharAt5 >= 55296) {
                int i47 = iCharAt5 & 8191;
                int i48 = 13;
                while (true) {
                    i17 = i46 + 1;
                    cCharAt6 = strA.charAt(i46);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt6 & 8191) << i48;
                    i48 += 13;
                    i46 = i17;
                }
                iCharAt5 = i47 | (cCharAt6 << i48);
                i46 = i17;
            }
            int i49 = i46 + 1;
            int iCharAt6 = strA.charAt(i46);
            if (iCharAt6 >= 55296) {
                int i50 = iCharAt6 & 8191;
                int i51 = 13;
                while (true) {
                    i16 = i49 + 1;
                    cCharAt5 = strA.charAt(i49);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt5 & 8191) << i51;
                    i51 += 13;
                    i49 = i16;
                }
                iCharAt6 = i50 | (cCharAt5 << i51);
                i49 = i16;
            }
            int i52 = i49 + 1;
            iCharAt = strA.charAt(i49);
            if (iCharAt >= 55296) {
                int i53 = iCharAt & 8191;
                int i54 = 13;
                while (true) {
                    i15 = i52 + 1;
                    cCharAt4 = strA.charAt(i52);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt4 & 8191) << i54;
                    i54 += 13;
                    i52 = i15;
                }
                iCharAt = i53 | (cCharAt4 << i54);
                i52 = i15;
            }
            int i55 = i52 + 1;
            int iCharAt7 = strA.charAt(i52);
            if (iCharAt7 >= 55296) {
                int i56 = iCharAt7 & 8191;
                int i57 = 13;
                while (true) {
                    i14 = i55 + 1;
                    cCharAt3 = strA.charAt(i55);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt3 & 8191) << i57;
                    i57 += 13;
                    i55 = i14;
                }
                iCharAt7 = i56 | (cCharAt3 << i57);
                i55 = i14;
            }
            int i58 = i55 + 1;
            int iCharAt8 = strA.charAt(i55);
            if (iCharAt8 >= 55296) {
                int i59 = iCharAt8 & 8191;
                int i60 = 13;
                while (true) {
                    i13 = i58 + 1;
                    cCharAt2 = strA.charAt(i58);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt2 & 8191) << i60;
                    i60 += 13;
                    i58 = i13;
                }
                iCharAt8 = i59 | (cCharAt2 << i60);
                i58 = i13;
            }
            int i61 = i58 + 1;
            int iCharAt9 = strA.charAt(i58);
            if (iCharAt9 >= 55296) {
                int i62 = iCharAt9 & 8191;
                int i63 = 13;
                while (true) {
                    i12 = i61 + 1;
                    cCharAt = strA.charAt(i61);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i62 |= (cCharAt & 8191) << i63;
                    i63 += 13;
                    i61 = i12;
                }
                iCharAt9 = i62 | (cCharAt << i63);
                i61 = i12;
            }
            int i64 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i65 = iCharAt7;
            i2 = iCharAt5;
            i3 = i65;
            i4 = iCharAt6;
            i9 = iCharAt9;
            i10 = i64;
            iArr = iArr2;
            i11 = iCharAt3;
            i37 = i61;
        }
        Unsafe unsafe = m;
        Object[] objArrB = c1251o2.b();
        Class<?> cls2 = c1251o2.zza().getClass();
        int i66 = i9 + i3;
        int i67 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i67];
        int i68 = i9;
        int i69 = i66;
        int i70 = 0;
        int i71 = 0;
        while (i37 < length) {
            int i72 = i37 + 1;
            int iCharAt10 = strA.charAt(i37);
            if (iCharAt10 >= c2) {
                int i73 = iCharAt10 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i34 = i74 + 1;
                    cCharAt12 = strA.charAt(i74);
                    if (cCharAt12 < c2) {
                        break;
                    }
                    i73 |= (cCharAt12 & 8191) << i75;
                    i75 += 13;
                    i74 = i34;
                }
                iCharAt10 = i73 | (cCharAt12 << i75);
                i20 = i34;
            } else {
                i20 = i72;
            }
            int i76 = i20 + 1;
            int iCharAt11 = strA.charAt(i20);
            if (iCharAt11 >= c2) {
                int i77 = iCharAt11 & 8191;
                int i78 = i76;
                int i79 = 13;
                while (true) {
                    i33 = i78 + 1;
                    cCharAt11 = strA.charAt(i78);
                    if (cCharAt11 < c2) {
                        break;
                    }
                    i77 |= (cCharAt11 & 8191) << i79;
                    i79 += 13;
                    i78 = i33;
                }
                iCharAt11 = i77 | (cCharAt11 << i79);
                i21 = i33;
            } else {
                i21 = i76;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i70] = i71;
                i70++;
            }
            int i80 = iCharAt11 & 255;
            C1251o2 c1251o3 = c1251o2;
            int i81 = iCharAt11 & 2048;
            if (i80 >= 51) {
                int i82 = i21 + 1;
                int iCharAt12 = strA.charAt(i21);
                char c3 = 55296;
                if (iCharAt12 >= 55296) {
                    int i83 = iCharAt12 & 8191;
                    int i84 = i82;
                    int i85 = 13;
                    while (true) {
                        i32 = i84 + 1;
                        cCharAt10 = strA.charAt(i84);
                        if (cCharAt10 < c3) {
                            break;
                        }
                        i83 |= (cCharAt10 & 8191) << i85;
                        i85 += 13;
                        i84 = i32;
                        c3 = 55296;
                    }
                    iCharAt12 = i83 | (cCharAt10 << i85);
                    i27 = i32;
                } else {
                    i27 = i82;
                }
                int i86 = i27;
                int i87 = i80 - 51;
                if (i87 == 9 || i87 == 17) {
                    i28 = i10 + 1;
                    int i88 = i71 / 3;
                    objArr[i88 + i88 + 1] = objArrB[i10];
                } else {
                    if (i87 != 12) {
                        i29 = i81;
                    } else if (c1251o3.c() == 1 || i81 != 0) {
                        i28 = i10 + 1;
                        int i89 = i71 / 3;
                        objArr[i89 + i89 + 1] = objArrB[i10];
                    } else {
                        i29 = 0;
                    }
                    i30 = iCharAt12 + iCharAt12;
                    obj = objArrB[i30];
                    int i90 = i29;
                    if (obj instanceof Field) {
                        fieldO2 = (Field) obj;
                    } else {
                        fieldO2 = O(cls2, (String) obj);
                        objArrB[i30] = fieldO2;
                    }
                    int i91 = i11;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO2);
                    i31 = i30 + 1;
                    obj2 = objArrB[i31];
                    i22 = i91;
                    if (obj2 instanceof Field) {
                        fieldO3 = (Field) obj2;
                    } else {
                        fieldO3 = O(cls2, (String) obj2);
                        objArrB[i31] = fieldO3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                    strA = strA;
                    i24 = i90;
                    i21 = i86;
                    i23 = 0;
                    c = 55296;
                }
                i10 = i28;
                i29 = i81;
                i30 = iCharAt12 + iCharAt12;
                obj = objArrB[i30];
                int i92 = i29;
                if (obj instanceof Field) {
                    fieldO2 = (Field) obj;
                } else {
                    fieldO2 = O(cls2, (String) obj);
                    objArrB[i30] = fieldO2;
                }
                int i93 = i11;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO2);
                i31 = i30 + 1;
                obj2 = objArrB[i31];
                i22 = i93;
                if (obj2 instanceof Field) {
                    fieldO3 = (Field) obj2;
                } else {
                    fieldO3 = O(cls2, (String) obj2);
                    objArrB[i31] = fieldO3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                strA = strA;
                i24 = i92;
                i21 = i86;
                i23 = 0;
                c = 55296;
            } else {
                i22 = i11;
                int i94 = i10 + 1;
                Field fieldO4 = O(cls2, (String) objArrB[i10]);
                if (i80 == 9 || i80 == 17) {
                    int i95 = i71 / 3;
                    objArr[i95 + i95 + 1] = fieldO4.getType();
                } else {
                    if (i80 != 27) {
                        if (i80 == 49) {
                            i10 += 2;
                            i26 = 1;
                        } else if (i80 == 12 || i80 == 30 || i80 == 44) {
                            if (c1251o3.c() == 1 || i81 != 0) {
                                i10 += 2;
                                int i96 = i71 / 3;
                                objArr[i96 + i96 + 1] = objArrB[i94];
                            } else {
                                i10 = i94;
                                i81 = 0;
                            }
                        } else if (i80 == 50) {
                            int i97 = i10 + 2;
                            int i98 = i68 + 1;
                            iArr[i68] = i71;
                            int i99 = i71 / 3;
                            int i100 = i99 + i99;
                            objArr[i100] = objArrB[i94];
                            if (i81 != 0) {
                                objArr[i100 + 1] = objArrB[i97];
                                i10 += 3;
                                i68 = i98;
                            } else {
                                i10 = i97;
                                i68 = i98;
                                i81 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                        if ((iCharAt11 & 4096) != 0 || i80 > 17) {
                            c = 55296;
                            iObjectFieldOffset2 = 1048575;
                            i23 = 0;
                        } else {
                            int i101 = i21 + 1;
                            int iCharAt13 = strA.charAt(i21);
                            if (iCharAt13 >= 55296) {
                                int i102 = iCharAt13 & 8191;
                                int i103 = 13;
                                while (true) {
                                    i25 = i101 + 1;
                                    cCharAt9 = strA.charAt(i101);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i102 |= (cCharAt9 & 8191) << i103;
                                    i103 += 13;
                                    i101 = i25;
                                }
                                iCharAt13 = i102 | (cCharAt9 << i103);
                            } else {
                                i25 = i101;
                            }
                            int i104 = i22 + i22 + (iCharAt13 / 32);
                            Object obj3 = objArrB[i104];
                            if (obj3 instanceof Field) {
                                fieldO = (Field) obj3;
                            } else {
                                fieldO = O(cls2, (String) obj3);
                                objArrB[i104] = fieldO;
                            }
                            int i105 = iCharAt13;
                            int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO);
                            i23 = i105 % 32;
                            i21 = i25;
                            c = 55296;
                            iObjectFieldOffset2 = iObjectFieldOffset3;
                        }
                        if (i80 >= 18 && i80 <= 49) {
                            iArr[i69] = iObjectFieldOffset;
                            i69++;
                        }
                        i24 = i81;
                    } else {
                        i26 = 1;
                        i10 += 2;
                    }
                    int i106 = i71 / 3;
                    objArr[i106 + i106 + i26] = objArrB[i94];
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                    if ((iCharAt11 & 4096) != 0) {
                        c = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i23 = 0;
                    } else {
                        c = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i23 = 0;
                    }
                    if (i80 >= 18) {
                        iArr[i69] = iObjectFieldOffset;
                        i69++;
                    }
                    i24 = i81;
                }
                i10 = i94;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                if ((iCharAt11 & 4096) != 0) {
                    c = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i23 = 0;
                } else {
                    c = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i23 = 0;
                }
                if (i80 >= 18) {
                    iArr[i69] = iObjectFieldOffset;
                    i69++;
                }
                i24 = i81;
            }
            int i107 = i71 + 1;
            iArr3[i71] = iCharAt10;
            int i108 = i71 + 2;
            iArr3[i107] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i24 != 0 ? Integer.MIN_VALUE : 0) | (i80 << 20) | iObjectFieldOffset;
            i71 += 3;
            iArr3[i108] = (i23 << 20) | iObjectFieldOffset2;
            i37 = i21;
            strA = strA;
            c2 = c;
            c1251o2 = c1251o3;
            length = length;
            i11 = i22;
        }
        return new C1221i2(iArr3, objArr, i2, i4, c1251o2.zza(), false, iArr, i9, i66, c1231k2, r1, b2, abstractC1255p1, c1181a2);
    }

    private static double B(Object obj, long j) {
        return ((Double) I2.k(obj, j)).doubleValue();
    }

    private static float C(Object obj, long j) {
        return ((Float) I2.k(obj, j)).floatValue();
    }

    private static int D(Object obj, long j) {
        return ((Integer) I2.k(obj, j)).intValue();
    }

    private final int E(int i) {
        return this.a[i + 2];
    }

    private final int F(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i9 = iArr[i4];
            if (i == i9) {
                return i4;
            }
            if (i < i9) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int G(int i) {
        return (i >>> 20) & 255;
    }

    private final int H(int i) {
        return this.a[i + 1];
    }

    private static long I(Object obj, long j) {
        return ((Long) I2.k(obj, j)).longValue();
    }

    private final G1 J(int i) {
        int i2 = i / 3;
        return (G1) this.b[i2 + i2 + 1];
    }

    private final InterfaceC1256p2 K(int i) {
        Object[] objArr = this.b;
        int i2 = i / 3;
        int i3 = i2 + i2;
        InterfaceC1256p2 interfaceC1256p2 = (InterfaceC1256p2) objArr[i3];
        if (interfaceC1256p2 != null) {
            return interfaceC1256p2;
        }
        InterfaceC1256p2 interfaceC1256p2B = C1241m2.a().b((Class) objArr[i3 + 1]);
        objArr[i3] = interfaceC1256p2B;
        return interfaceC1256p2B;
    }

    private final Object L(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
    }

    private final Object M(Object obj, int i) {
        InterfaceC1256p2 interfaceC1256p2K = K(i);
        int iH = H(i) & 1048575;
        if (!r(obj, i)) {
            return interfaceC1256p2K.e();
        }
        Object object = m.getObject(obj, iH);
        if (u(object)) {
            return object;
        }
        Object objE = interfaceC1256p2K.e();
        if (object != null) {
            interfaceC1256p2K.d(objE, object);
        }
        return objE;
    }

    private final Object N(Object obj, int i, int i2) {
        InterfaceC1256p2 interfaceC1256p2K = K(i2);
        if (!v(obj, i, i2)) {
            return interfaceC1256p2K.e();
        }
        Object object = m.getObject(obj, H(i2) & 1048575);
        if (u(object)) {
            return object;
        }
        Object objE = interfaceC1256p2K.e();
        if (object != null) {
            interfaceC1256p2K.d(objE, object);
        }
        return objE;
    }

    private static Field O(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e);
        }
    }

    private static void j(Object obj) {
        if (!u(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void k(Object obj, Object obj2, int i) {
        if (r(obj2, i)) {
            int iH = H(i) & 1048575;
            Unsafe unsafe = m;
            long j = iH;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2.toString());
            }
            InterfaceC1256p2 interfaceC1256p2K = K(i);
            if (!r(obj, i)) {
                if (u(object)) {
                    Object objE = interfaceC1256p2K.e();
                    interfaceC1256p2K.d(objE, object);
                    unsafe.putObject(obj, j, objE);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                m(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!u(object2)) {
                Object objE2 = interfaceC1256p2K.e();
                interfaceC1256p2K.d(objE2, object2);
                unsafe.putObject(obj, j, objE2);
                object2 = objE2;
            }
            interfaceC1256p2K.d(object2, object);
        }
    }

    private final void l(Object obj, Object obj2, int i) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (v(obj2, i2, i)) {
            int iH = H(i) & 1048575;
            Unsafe unsafe = m;
            long j = iH;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2.toString());
            }
            InterfaceC1256p2 interfaceC1256p2K = K(i);
            if (!v(obj, i2, i)) {
                if (u(object)) {
                    Object objE = interfaceC1256p2K.e();
                    interfaceC1256p2K.d(objE, object);
                    unsafe.putObject(obj, j, objE);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                n(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!u(object2)) {
                Object objE2 = interfaceC1256p2K.e();
                interfaceC1256p2K.d(objE2, object2);
                unsafe.putObject(obj, j, objE2);
                object2 = objE2;
            }
            interfaceC1256p2K.d(object2, object);
        }
    }

    private final void m(Object obj, int i) {
        int iE = E(i);
        long j = 1048575 & iE;
        if (j == 1048575) {
            return;
        }
        I2.v(obj, j, (1 << (iE >>> 20)) | I2.h(obj, j));
    }

    private final void n(Object obj, int i, int i2) {
        I2.v(obj, E(i2) & 1048575, i);
    }

    private final void o(Object obj, int i, Object obj2) {
        m.putObject(obj, H(i) & 1048575, obj2);
        m(obj, i);
    }

    private final void p(Object obj, int i, int i2, Object obj2) {
        m.putObject(obj, H(i2) & 1048575, obj2);
        n(obj, i, i2);
    }

    private final boolean q(Object obj, Object obj2, int i) {
        return r(obj, i) == r(obj2, i);
    }

    private final boolean r(Object obj, int i) {
        int iE = E(i);
        long j = iE & 1048575;
        if (j != 1048575) {
            return ((1 << (iE >>> 20)) & I2.h(obj, j)) != 0;
        }
        int iH = H(i);
        long j2 = iH & 1048575;
        switch (G(iH)) {
            case 0:
                return Double.doubleToRawLongBits(I2.f(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(I2.g(obj, j2)) != 0;
            case 2:
                return I2.i(obj, j2) != 0;
            case 3:
                return I2.i(obj, j2) != 0;
            case 4:
                return I2.h(obj, j2) != 0;
            case 5:
                return I2.i(obj, j2) != 0;
            case 6:
                return I2.h(obj, j2) != 0;
            case 7:
                return I2.B(obj, j2);
            case 8:
                Object objK = I2.k(obj, j2);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof AbstractC1195d1) {
                    return !AbstractC1195d1.b.equals(objK);
                }
                throw new IllegalArgumentException();
            case 9:
                return I2.k(obj, j2) != null;
            case 10:
                return !AbstractC1195d1.b.equals(I2.k(obj, j2));
            case 11:
                return I2.h(obj, j2) != 0;
            case 12:
                return I2.h(obj, j2) != 0;
            case 13:
                return I2.h(obj, j2) != 0;
            case 14:
                return I2.i(obj, j2) != 0;
            case 15:
                return I2.h(obj, j2) != 0;
            case 16:
                return I2.i(obj, j2) != 0;
            case 17:
                return I2.k(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean s(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return r(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean t(Object obj, int i, InterfaceC1256p2 interfaceC1256p2) {
        return interfaceC1256p2.g(I2.k(obj, i & 1048575));
    }

    private static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof D1) {
            return ((D1) obj).D();
        }
        return true;
    }

    private final boolean v(Object obj, int i, int i2) {
        return I2.h(obj, (long) (E(i2) & 1048575)) == i;
    }

    private static boolean w(Object obj, long j) {
        return ((Boolean) I2.k(obj, j)).booleanValue();
    }

    private static final void x(int i, Object obj, O2 o2) throws IOException {
        if (obj instanceof String) {
            o2.s(i, (String) obj);
        } else {
            o2.J(i, (AbstractC1195d1) obj);
        }
    }

    static C2 z(Object obj) {
        D1 d1 = (D1) obj;
        C2 c2 = d1.zzc;
        if (c2 != C2.c()) {
            return c2;
        }
        C2 c2F = C2.f();
        d1.zzc = c2F;
        return c2F;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final int a(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i3 >= iArr.length) {
                int iHashCode = (i4 * 53) + ((D1) obj).zzc.hashCode();
                return this.f ? (iHashCode * 53) + ((A1) obj).zzb.a.hashCode() : iHashCode;
            }
            int iH = H(i3);
            int i9 = 1048575 & iH;
            int iG = G(iH);
            int i10 = iArr[i3];
            long j = i9;
            int iHashCode2 = 37;
            switch (iG) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(I2.f(obj, j));
                    byte[] bArr = J1.b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(I2.g(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = I2.i(obj, j);
                    byte[] bArr2 = J1.b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = I2.i(obj, j);
                    byte[] bArr3 = J1.b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i4 * 53;
                    iFloatToIntBits = I2.h(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = I2.i(obj, j);
                    byte[] bArr4 = J1.b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i4 * 53;
                    iFloatToIntBits = I2.h(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i4 * 53;
                    iFloatToIntBits = J1.a(I2.B(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i4 * 53;
                    iFloatToIntBits = ((String) I2.k(obj, j)).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i4 * 53;
                    Object objK = I2.k(obj, j);
                    if (objK != null) {
                        iHashCode2 = objK.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 10:
                    i = i4 * 53;
                    iFloatToIntBits = I2.k(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i4 * 53;
                    iFloatToIntBits = I2.h(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i4 * 53;
                    iFloatToIntBits = I2.h(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i4 * 53;
                    iFloatToIntBits = I2.h(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = I2.i(obj, j);
                    byte[] bArr5 = J1.b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i4 * 53;
                    iFloatToIntBits = I2.h(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = I2.i(obj, j);
                    byte[] bArr6 = J1.b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i4 * 53;
                    Object objK2 = I2.k(obj, j);
                    if (objK2 != null) {
                        iHashCode2 = objK2.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i4 * 53;
                    iFloatToIntBits = I2.k(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i4 * 53;
                    iFloatToIntBits = I2.k(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(B(obj, j));
                        byte[] bArr7 = J1.b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(C(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = I(obj, j);
                        byte[] bArr8 = J1.b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = I(obj, j);
                        byte[] bArr9 = J1.b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = D(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = I(obj, j);
                        byte[] bArr10 = J1.b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = D(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = J1.a(w(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = ((String) I2.k(obj, j)).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = I2.k(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = I2.k(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = D(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = D(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = D(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = I(obj, j);
                        byte[] bArr11 = J1.b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = D(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = I(obj, j);
                        byte[] bArr12 = J1.b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (v(obj, i10, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = I2.k(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
            }
            i3 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final void b(Object obj) {
        if (u(obj)) {
            if (obj instanceof D1) {
                D1 d1 = (D1) obj;
                d1.B(Integer.MAX_VALUE);
                d1.zza = 0;
                d1.z();
            }
            int[] iArr = this.a;
            for (int i = 0; i < iArr.length; i += 3) {
                int iH = H(i);
                int i2 = 1048575 & iH;
                int iG = G(iH);
                long j = i2;
                if (iG != 9) {
                    if (iG != 60 && iG != 68) {
                        switch (iG) {
                            case 17:
                                if (r(obj, i)) {
                                    K(i).b(m.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((I1) I2.k(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = m;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((Z1) object).e();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (v(obj, iArr[i], i)) {
                        K(i).b(m.getObject(obj, j));
                    }
                } else if (r(obj, i)) {
                    K(i).b(m.getObject(obj, j));
                }
            }
            this.j.b(obj);
            if (this.f) {
                this.k.a(obj);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:144:0x03ac A[PHI: r17
  0x03ac: PHI (r17v46 int) = (r17v29 int), (r17v30 int), (r17v33 int), (r17v39 int), (r17v40 int), (r17v43 int), (r17v47 int) binds: [B:211:0x056c, B:207:0x054e, B:201:0x0515, B:159:0x041d, B:155:0x0401, B:149:0x03cb, B:143:0x03aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:182:0x04b1 A[PHI: r17
  0x04b1: PHI (r17v35 int) = (r17v28 int), (r17v36 int) binds: [B:215:0x058a, B:181:0x04af] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final int c(Object obj) {
        int i;
        int i2;
        int iC;
        int iC2;
        int iD;
        int iC3;
        int iC4;
        int iC5;
        int iG;
        int iC6;
        int iM;
        int iL;
        int size;
        int iQ;
        int iC7;
        int iC8;
        int iC9;
        int iJ;
        int iC10;
        int iC11;
        int iB;
        int iC12;
        int iC13;
        int iC14;
        int iD2;
        int iC15;
        int iC16;
        int iG2;
        int iC17;
        C1221i2<T> c1221i2 = this;
        int i3 = 1;
        Unsafe unsafe = m;
        int i4 = 0;
        int i9 = 0;
        int iC18 = 0;
        int i10 = 1048575;
        while (true) {
            int[] iArr = c1221i2.a;
            if (i4 >= iArr.length) {
                int iA = iC18 + ((D1) obj).zzc.a();
                if (!c1221i2.f) {
                    return iA;
                }
                C1300y2 c1300y2 = ((A1) obj).zzb.a;
                int iC19 = c1300y2.c();
                int iC20 = 0;
                for (int i11 = 0; i11 < iC19; i11++) {
                    Map.Entry entryG = c1300y2.g(i11);
                    iC20 += C1274t1.c((InterfaceC1269s1) ((C1275t2) entryG).a(), entryG.getValue());
                }
                for (Map.Entry entry : c1300y2.d()) {
                    iC20 += C1274t1.c((InterfaceC1269s1) entry.getKey(), entry.getValue());
                }
                return iA + iC20;
            }
            int iH = c1221i2.H(i4);
            int iG3 = G(iH);
            int i12 = iArr[i4];
            int i13 = iArr[i4 + 2];
            int i14 = i13 & 1048575;
            if (iG3 <= 17) {
                if (i14 != i10) {
                    i9 = i14 == 1048575 ? 0 : unsafe.getInt(obj, i14);
                    i10 = i14;
                }
                i = i3 << (i13 >>> 20);
            } else {
                i = 0;
            }
            int i15 = iH & 1048575;
            if (iG3 >= EnumC1284v1.V.zza()) {
                EnumC1284v1.q0.zza();
            }
            long j = i15;
            switch (iG3) {
                case 0:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        iC18 += AbstractC1225j1.c(i12 << 3) + 8;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 1:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        iC = AbstractC1225j1.c(i12 << 3);
                        iC4 = iC + 4;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 2:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        iC2 = AbstractC1225j1.c(i12 << 3);
                        iD = AbstractC1225j1.d(j2);
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 3:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        long j3 = unsafe.getLong(obj, j);
                        iC2 = AbstractC1225j1.c(i12 << 3);
                        iD = AbstractC1225j1.d(j3);
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 4:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        long j4 = unsafe.getInt(obj, j);
                        iC2 = AbstractC1225j1.c(i12 << 3);
                        iD = AbstractC1225j1.d(j4);
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 5:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        iC3 = AbstractC1225j1.c(i12 << 3);
                        iC4 = iC3 + 8;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 6:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        iC = AbstractC1225j1.c(i12 << 3);
                        iC4 = iC + 4;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 7:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        iC4 = AbstractC1225j1.c(i12 << 3) + 1;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 8:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        int i16 = i12 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof AbstractC1195d1) {
                            iC5 = AbstractC1225j1.c(i16);
                            iG = ((AbstractC1195d1) object).g();
                            iC6 = AbstractC1225j1.c(iG);
                            iC4 = iC5 + iC6 + iG;
                            iC18 += iC4;
                        } else {
                            iC2 = AbstractC1225j1.c(i16);
                            iD = AbstractC1225j1.b((String) object);
                            iC4 = iC2 + iD;
                            iC18 += iC4;
                        }
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 9:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        iM = C1265r2.m(i12, unsafe.getObject(obj, j), c1221i2.K(i4));
                        iC18 += iM;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 10:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        AbstractC1195d1 abstractC1195d1 = (AbstractC1195d1) unsafe.getObject(obj, j);
                        iC5 = AbstractC1225j1.c(i12 << 3);
                        iG = abstractC1195d1.g();
                        iC6 = AbstractC1225j1.c(iG);
                        iC4 = iC5 + iC6 + iG;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 11:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        int i17 = unsafe.getInt(obj, j);
                        iC2 = AbstractC1225j1.c(i12 << 3);
                        iD = AbstractC1225j1.c(i17);
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 12:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        long j9 = unsafe.getInt(obj, j);
                        iC2 = AbstractC1225j1.c(i12 << 3);
                        iD = AbstractC1225j1.d(j9);
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 13:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        iC = AbstractC1225j1.c(i12 << 3);
                        iC4 = iC + 4;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 14:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        iC3 = AbstractC1225j1.c(i12 << 3);
                        iC4 = iC3 + 8;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 15:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        int i18 = unsafe.getInt(obj, j);
                        iC2 = AbstractC1225j1.c(i12 << 3);
                        iD = AbstractC1225j1.c((i18 >> 31) ^ (i18 + i18));
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 16:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        long j10 = unsafe.getLong(obj, j);
                        iC2 = AbstractC1225j1.c(i12 << 3);
                        iD = AbstractC1225j1.d((j10 >> 63) ^ (j10 + j10));
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c1221i2 = this;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 17:
                    i2 = i3;
                    if (c1221i2.s(obj, i4, i10, i9, i)) {
                        iM = AbstractC1225j1.B(i12, (InterfaceC1206f2) unsafe.getObject(obj, j), c1221i2.K(i4));
                        iC18 += iM;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 18:
                    i2 = i3;
                    iM = C1265r2.i(i12, (List) unsafe.getObject(obj, j), false);
                    iC18 += iM;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 19:
                    i2 = i3;
                    iM = C1265r2.g(i12, (List) unsafe.getObject(obj, j), false);
                    iC18 += iM;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 20:
                    i2 = i3;
                    List list = (List) unsafe.getObject(obj, j);
                    int i19 = C1265r2.b;
                    if (list.size() == 0) {
                        iL = 0;
                    } else {
                        iL = C1265r2.l(list) + (list.size() * AbstractC1225j1.c(i12 << 3));
                    }
                    iC18 += iL;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 21:
                    i2 = i3;
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i20 = C1265r2.b;
                    size = list2.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C1265r2.q(list2);
                        iC7 = AbstractC1225j1.c(i12 << 3);
                        iM = iQ + (size * iC7);
                    }
                    iC18 += iM;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 22:
                    i2 = i3;
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i21 = C1265r2.b;
                    size = list3.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C1265r2.k(list3);
                        iC7 = AbstractC1225j1.c(i12 << 3);
                        iM = iQ + (size * iC7);
                    }
                    iC18 += iM;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 23:
                    i2 = i3;
                    iM = C1265r2.i(i12, (List) unsafe.getObject(obj, j), false);
                    iC18 += iM;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 24:
                    i2 = i3;
                    iM = C1265r2.g(i12, (List) unsafe.getObject(obj, j), false);
                    iC18 += iM;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 25:
                    i2 = i3;
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i22 = C1265r2.b;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iM = 0;
                    } else {
                        iM = size2 * (AbstractC1225j1.c(i12 << 3) + 1);
                    }
                    iC18 += iM;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 26:
                    i2 = i3;
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i23 = C1265r2.b;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iL = 0;
                    } else {
                        iL = AbstractC1225j1.c(i12 << 3) * size3;
                        if (list5 instanceof Q1) {
                            Q1 q1 = (Q1) list5;
                            for (int i24 = 0; i24 < size3; i24++) {
                                Object objZza = q1.zza();
                                if (objZza instanceof AbstractC1195d1) {
                                    int iG4 = ((AbstractC1195d1) objZza).g();
                                    iL += AbstractC1225j1.c(iG4) + iG4;
                                } else {
                                    iL += AbstractC1225j1.b((String) objZza);
                                }
                            }
                        } else {
                            for (int i25 = 0; i25 < size3; i25++) {
                                Object obj2 = list5.get(i25);
                                if (obj2 instanceof AbstractC1195d1) {
                                    int iG5 = ((AbstractC1195d1) obj2).g();
                                    iL += AbstractC1225j1.c(iG5) + iG5;
                                } else {
                                    iL += AbstractC1225j1.b((String) obj2);
                                }
                            }
                        }
                    }
                    iC18 += iL;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 27:
                    i2 = i3;
                    List list6 = (List) unsafe.getObject(obj, j);
                    InterfaceC1256p2 interfaceC1256p2K = c1221i2.K(i4);
                    int i26 = C1265r2.b;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iC8 = 0;
                    } else {
                        iC8 = AbstractC1225j1.c(i12 << 3) * size4;
                        for (int i27 = 0; i27 < size4; i27++) {
                            Object obj3 = list6.get(i27);
                            if (obj3 instanceof P1) {
                                int iA2 = ((P1) obj3).a();
                                iC8 += AbstractC1225j1.c(iA2) + iA2;
                            } else {
                                iC8 += AbstractC1225j1.a((InterfaceC1206f2) obj3, interfaceC1256p2K);
                            }
                        }
                    }
                    iC18 += iC8;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 28:
                    i2 = i3;
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i28 = C1265r2.b;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iC9 = 0;
                    } else {
                        iC9 = size5 * AbstractC1225j1.c(i12 << 3);
                        for (int i29 = 0; i29 < list7.size(); i29++) {
                            int iG6 = ((AbstractC1195d1) list7.get(i29)).g();
                            iC9 += AbstractC1225j1.c(iG6) + iG6;
                        }
                    }
                    iC18 += iC9;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 29:
                    i2 = i3;
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i30 = C1265r2.b;
                    size = list8.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C1265r2.p(list8);
                        iC7 = AbstractC1225j1.c(i12 << 3);
                        iM = iQ + (size * iC7);
                    }
                    iC18 += iM;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 30:
                    i2 = i3;
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i31 = C1265r2.b;
                    size = list9.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C1265r2.f(list9);
                        iC7 = AbstractC1225j1.c(i12 << 3);
                        iM = iQ + (size * iC7);
                    }
                    iC18 += iM;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 31:
                    i2 = i3;
                    iM = C1265r2.g(i12, (List) unsafe.getObject(obj, j), false);
                    iC18 += iM;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 32:
                    i2 = i3;
                    iM = C1265r2.i(i12, (List) unsafe.getObject(obj, j), false);
                    iC18 += iM;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 33:
                    i2 = i3;
                    List list10 = (List) unsafe.getObject(obj, j);
                    int i32 = C1265r2.b;
                    size = list10.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C1265r2.n(list10);
                        iC7 = AbstractC1225j1.c(i12 << 3);
                        iM = iQ + (size * iC7);
                    }
                    iC18 += iM;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 34:
                    i2 = i3;
                    List list11 = (List) unsafe.getObject(obj, j);
                    int i33 = C1265r2.b;
                    size = list11.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C1265r2.o(list11);
                        iC7 = AbstractC1225j1.c(i12 << 3);
                        iM = iQ + (size * iC7);
                    }
                    iC18 += iM;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 35:
                    i2 = i3;
                    iJ = C1265r2.j((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 36:
                    i2 = i3;
                    iJ = C1265r2.h((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 37:
                    i2 = i3;
                    iJ = C1265r2.l((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 38:
                    i2 = i3;
                    iJ = C1265r2.q((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 39:
                    i2 = i3;
                    iJ = C1265r2.k((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 40:
                    i2 = i3;
                    iJ = C1265r2.j((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 41:
                    i2 = i3;
                    iJ = C1265r2.h((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 42:
                    i2 = i3;
                    List list12 = (List) unsafe.getObject(obj, j);
                    int i34 = C1265r2.b;
                    iJ = list12.size();
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 43:
                    i2 = i3;
                    iJ = C1265r2.p((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 44:
                    i2 = i3;
                    iJ = C1265r2.f((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 45:
                    i2 = i3;
                    iJ = C1265r2.h((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 46:
                    i2 = i3;
                    iJ = C1265r2.j((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 47:
                    i2 = i3;
                    iJ = C1265r2.n((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 48:
                    i2 = i3;
                    iJ = C1265r2.o((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iC10 = AbstractC1225j1.c(i12 << 3);
                        iC11 = AbstractC1225j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i4 += 3;
                    i3 = i2;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j);
                    InterfaceC1256p2 interfaceC1256p2K2 = c1221i2.K(i4);
                    int i35 = C1265r2.b;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iB = 0;
                    } else {
                        int i36 = 0;
                        iB = 0;
                        while (i36 < size6) {
                            iB += AbstractC1225j1.B(i12, (InterfaceC1206f2) list13.get(i36), interfaceC1256p2K2);
                            i36++;
                            i3 = i3;
                        }
                    }
                    i2 = i3;
                    iC18 += iB;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 50:
                    Z1 z1 = (Z1) unsafe.getObject(obj, j);
                    if (!z1.isEmpty()) {
                        Iterator it = z1.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            entry2.getKey();
                            entry2.getValue();
                            throw null;
                        }
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 51:
                    if (c1221i2.v(obj, i12, i4)) {
                        iC12 = AbstractC1225j1.c(i12 << 3);
                        iC15 = iC12 + 8;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 52:
                    if (c1221i2.v(obj, i12, i4)) {
                        iC13 = AbstractC1225j1.c(i12 << 3);
                        iC15 = iC13 + 4;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 53:
                    if (c1221i2.v(obj, i12, i4)) {
                        long jI = I(obj, j);
                        iC14 = AbstractC1225j1.c(i12 << 3);
                        iD2 = AbstractC1225j1.d(jI);
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 54:
                    if (c1221i2.v(obj, i12, i4)) {
                        long jI2 = I(obj, j);
                        iC14 = AbstractC1225j1.c(i12 << 3);
                        iD2 = AbstractC1225j1.d(jI2);
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 55:
                    if (c1221i2.v(obj, i12, i4)) {
                        long jD = D(obj, j);
                        iC14 = AbstractC1225j1.c(i12 << 3);
                        iD2 = AbstractC1225j1.d(jD);
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 56:
                    if (c1221i2.v(obj, i12, i4)) {
                        iC12 = AbstractC1225j1.c(i12 << 3);
                        iC15 = iC12 + 8;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 57:
                    if (c1221i2.v(obj, i12, i4)) {
                        iC13 = AbstractC1225j1.c(i12 << 3);
                        iC15 = iC13 + 4;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 58:
                    if (c1221i2.v(obj, i12, i4)) {
                        iC15 = AbstractC1225j1.c(i12 << 3) + i3;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 59:
                    if (c1221i2.v(obj, i12, i4)) {
                        int i37 = i12 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof AbstractC1195d1) {
                            iC16 = AbstractC1225j1.c(i37);
                            iG2 = ((AbstractC1195d1) object2).g();
                            iC17 = AbstractC1225j1.c(iG2);
                            iC15 = iC16 + iC17 + iG2;
                            iC18 += iC15;
                        } else {
                            iC14 = AbstractC1225j1.c(i37);
                            iD2 = AbstractC1225j1.b((String) object2);
                            iC15 = iC14 + iD2;
                            iC18 += iC15;
                        }
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 60:
                    if (c1221i2.v(obj, i12, i4)) {
                        iC15 = C1265r2.m(i12, unsafe.getObject(obj, j), c1221i2.K(i4));
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 61:
                    if (c1221i2.v(obj, i12, i4)) {
                        AbstractC1195d1 abstractC1195d2 = (AbstractC1195d1) unsafe.getObject(obj, j);
                        iC16 = AbstractC1225j1.c(i12 << 3);
                        iG2 = abstractC1195d2.g();
                        iC17 = AbstractC1225j1.c(iG2);
                        iC15 = iC16 + iC17 + iG2;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 62:
                    if (c1221i2.v(obj, i12, i4)) {
                        int iD3 = D(obj, j);
                        iC14 = AbstractC1225j1.c(i12 << 3);
                        iD2 = AbstractC1225j1.c(iD3);
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 63:
                    if (c1221i2.v(obj, i12, i4)) {
                        long jD2 = D(obj, j);
                        iC14 = AbstractC1225j1.c(i12 << 3);
                        iD2 = AbstractC1225j1.d(jD2);
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 64:
                    if (c1221i2.v(obj, i12, i4)) {
                        iC13 = AbstractC1225j1.c(i12 << 3);
                        iC15 = iC13 + 4;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 65:
                    if (c1221i2.v(obj, i12, i4)) {
                        iC12 = AbstractC1225j1.c(i12 << 3);
                        iC15 = iC12 + 8;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 66:
                    if (c1221i2.v(obj, i12, i4)) {
                        int iD4 = D(obj, j);
                        iC14 = AbstractC1225j1.c(i12 << 3);
                        iD2 = AbstractC1225j1.c((iD4 >> 31) ^ (iD4 + iD4));
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 67:
                    if (c1221i2.v(obj, i12, i4)) {
                        long jI3 = I(obj, j);
                        iC14 = AbstractC1225j1.c(i12 << 3);
                        iD2 = AbstractC1225j1.d((jI3 >> 63) ^ (jI3 + jI3));
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                case 68:
                    if (c1221i2.v(obj, i12, i4)) {
                        iC15 = AbstractC1225j1.B(i12, (InterfaceC1206f2) unsafe.getObject(obj, j), c1221i2.K(i4));
                        iC18 += iC15;
                    }
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
                default:
                    i2 = i3;
                    i4 += 3;
                    i3 = i2;
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final void d(Object obj, Object obj2) {
        j(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                C1265r2.u(this.j, obj, obj2);
                if (this.f) {
                    C1265r2.t(this.k, obj, obj2);
                    return;
                }
                return;
            }
            int iH = H(i);
            int i2 = 1048575 & iH;
            int iG = G(iH);
            int i3 = iArr[i];
            long j = i2;
            switch (iG) {
                case 0:
                    if (r(obj2, i)) {
                        I2.t(obj, j, I2.f(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 1:
                    if (r(obj2, i)) {
                        I2.u(obj, j, I2.g(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 2:
                    if (r(obj2, i)) {
                        I2.w(obj, j, I2.i(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 3:
                    if (r(obj2, i)) {
                        I2.w(obj, j, I2.i(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 4:
                    if (r(obj2, i)) {
                        I2.v(obj, j, I2.h(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 5:
                    if (r(obj2, i)) {
                        I2.w(obj, j, I2.i(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 6:
                    if (r(obj2, i)) {
                        I2.v(obj, j, I2.h(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 7:
                    if (r(obj2, i)) {
                        I2.r(obj, j, I2.B(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 8:
                    if (r(obj2, i)) {
                        I2.x(obj, j, I2.k(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 9:
                    k(obj, obj2, i);
                    break;
                case 10:
                    if (r(obj2, i)) {
                        I2.x(obj, j, I2.k(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 11:
                    if (r(obj2, i)) {
                        I2.v(obj, j, I2.h(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 12:
                    if (r(obj2, i)) {
                        I2.v(obj, j, I2.h(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 13:
                    if (r(obj2, i)) {
                        I2.v(obj, j, I2.h(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 14:
                    if (r(obj2, i)) {
                        I2.w(obj, j, I2.i(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 15:
                    if (r(obj2, i)) {
                        I2.v(obj, j, I2.h(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 16:
                    if (r(obj2, i)) {
                        I2.w(obj, j, I2.i(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 17:
                    k(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    I1 i1F = (I1) I2.k(obj, j);
                    I1 i1 = (I1) I2.k(obj2, j);
                    int size = i1F.size();
                    int size2 = i1.size();
                    if (size > 0 && size2 > 0) {
                        if (!i1F.c()) {
                            i1F = i1F.f(size2 + size);
                        }
                        i1F.addAll(i1);
                    }
                    if (size > 0) {
                        i1 = i1F;
                    }
                    I2.x(obj, j, i1);
                    break;
                case 50:
                    int i4 = C1265r2.b;
                    I2.x(obj, j, C1181a2.a(I2.k(obj, j), I2.k(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (v(obj2, i3, i)) {
                        I2.x(obj, j, I2.k(obj2, j));
                        n(obj, i3, i);
                    }
                    break;
                case 60:
                    l(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (v(obj2, i3, i)) {
                        I2.x(obj, j, I2.k(obj2, j));
                        n(obj, i3, i);
                    }
                    break;
                case 68:
                    l(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final Object e() {
        return ((D1) this.e).s();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final boolean f(Object obj, Object obj2) {
        boolean zE;
        for (int i = 0; i < this.a.length; i += 3) {
            int iH = H(i);
            long j = iH & 1048575;
            switch (G(iH)) {
                case 0:
                    if (!q(obj, obj2, i) || Double.doubleToLongBits(I2.f(obj, j)) != Double.doubleToLongBits(I2.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!q(obj, obj2, i) || Float.floatToIntBits(I2.g(obj, j)) != Float.floatToIntBits(I2.g(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!q(obj, obj2, i) || I2.i(obj, j) != I2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!q(obj, obj2, i) || I2.i(obj, j) != I2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!q(obj, obj2, i) || I2.h(obj, j) != I2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!q(obj, obj2, i) || I2.i(obj, j) != I2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!q(obj, obj2, i) || I2.h(obj, j) != I2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!q(obj, obj2, i) || I2.B(obj, j) != I2.B(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!q(obj, obj2, i) || !C1265r2.e(I2.k(obj, j), I2.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!q(obj, obj2, i) || !C1265r2.e(I2.k(obj, j), I2.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!q(obj, obj2, i) || !C1265r2.e(I2.k(obj, j), I2.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!q(obj, obj2, i) || I2.h(obj, j) != I2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!q(obj, obj2, i) || I2.h(obj, j) != I2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!q(obj, obj2, i) || I2.h(obj, j) != I2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!q(obj, obj2, i) || I2.i(obj, j) != I2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!q(obj, obj2, i) || I2.h(obj, j) != I2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!q(obj, obj2, i) || I2.i(obj, j) != I2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!q(obj, obj2, i) || !C1265r2.e(I2.k(obj, j), I2.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zE = C1265r2.e(I2.k(obj, j), I2.k(obj2, j));
                    break;
                case 50:
                    zE = C1265r2.e(I2.k(obj, j), I2.k(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jE = E(i) & 1048575;
                    if (I2.h(obj, jE) != I2.h(obj2, jE) || !C1265r2.e(I2.k(obj, j), I2.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zE) {
                return false;
            }
        }
        if (!((D1) obj).zzc.equals(((D1) obj2).zzc)) {
            return false;
        }
        if (this.f) {
            return ((A1) obj).zzb.equals(((A1) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2 A[LOOP:1: B:45:0x00a1->B:50:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final boolean g(Object obj) {
        int i;
        int i2;
        List list;
        InterfaceC1256p2 interfaceC1256p2K;
        int i3;
        int i4 = 0;
        int i9 = 0;
        int i10 = 1048575;
        while (i9 < this.h) {
            int[] iArr = this.g;
            int[] iArr2 = this.a;
            int i11 = iArr[i9];
            int i12 = iArr2[i11];
            int iH = H(i11);
            int i13 = iArr2[i11 + 2];
            int i14 = i13 & 1048575;
            int i15 = 1 << (i13 >>> 20);
            if (i14 != i10) {
                if (i14 != 1048575) {
                    i4 = m.getInt(obj, i14);
                }
                i2 = i4;
                i = i14;
            } else {
                int i16 = i4;
                i = i10;
                i2 = i16;
            }
            if ((268435456 & iH) != 0 && !s(obj, i11, i, i2, i15)) {
                return false;
            }
            int iG = G(iH);
            if (iG == 9 || iG == 17) {
                if (s(obj, i11, i, i2, i15) && !t(obj, iH, K(i11))) {
                    return false;
                }
            } else if (iG == 27) {
                list = (List) I2.k(obj, iH & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    interfaceC1256p2K = K(i11);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!interfaceC1256p2K.g(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iG == 60 || iG == 68) {
                if (v(obj, i12, i11) && !t(obj, iH, K(i11))) {
                    return false;
                }
            } else if (iG == 49) {
                list = (List) I2.k(obj, iH & 1048575);
                if (list.isEmpty()) {
                    interfaceC1256p2K = K(i11);
                    while (i3 < list.size()) {
                        if (!interfaceC1256p2K.g(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iG == 50 && !((Z1) I2.k(obj, iH & 1048575)).isEmpty()) {
                throw null;
            }
            i9++;
            i10 = i;
            i4 = i2;
        }
        return !this.f || ((A1) obj).zzb.i();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final void h(Object obj, O2 o2) throws IOException {
        Map.Entry entry;
        int i;
        C1221i2<T> c1221i2 = this;
        if (c1221i2.f) {
            C1274t1 c1274t1 = ((A1) obj).zzb;
            if (c1274t1.a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c1274t1.f().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = c1221i2.a;
        Unsafe unsafe = m;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i9 = 0;
        while (i4 < iArr.length) {
            int iH = c1221i2.H(i4);
            int iG = G(iH);
            int i10 = iArr[i4];
            if (iG <= 17) {
                int i11 = iArr[i4 + 2];
                int i12 = i11 & i2;
                if (i12 != i3) {
                    i9 = i12 == i2 ? 0 : unsafe.getInt(obj, i12);
                    i3 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j = iH & i2;
            switch (iG) {
                case 0:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.g(i10, I2.f(obj, j));
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 1:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.o(i10, I2.g(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 2:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.c(i10, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 3:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.H(i10, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 4:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.f(i10, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 5:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.r(i10, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 6:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.k(i10, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 7:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.b(i10, I2.B(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 8:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        x(i10, unsafe.getObject(obj, j), o2);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 9:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.K(i10, unsafe.getObject(obj, j), c1221i2.K(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 10:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.J(i10, (AbstractC1195d1) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 11:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.z(i10, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 12:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.m(i10, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 13:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.w(i10, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 14:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.C(i10, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 15:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.x(i10, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 16:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.u(i10, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 17:
                    if (c1221i2.s(obj, i4, i3, i9, i)) {
                        o2.I(i10, unsafe.getObject(obj, j), c1221i2.K(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 18:
                    C1265r2.w(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 19:
                    C1265r2.A(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 20:
                    C1265r2.C(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 21:
                    C1265r2.d(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 22:
                    C1265r2.B(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 23:
                    C1265r2.z(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 24:
                    C1265r2.y(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 25:
                    C1265r2.v(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 26:
                    int i13 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    int i14 = C1265r2.b;
                    if (list != null && !list.isEmpty()) {
                        o2.G(i13, list);
                    }
                    break;
                case 27:
                    int i15 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    InterfaceC1256p2 interfaceC1256p2K = c1221i2.K(i4);
                    int i16 = C1265r2.b;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            ((C1230k1) o2).K(i15, list2.get(i17), interfaceC1256p2K);
                        }
                    }
                    break;
                case 28:
                    int i18 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i19 = C1265r2.b;
                    if (list3 != null && !list3.isEmpty()) {
                        o2.a(i18, list3);
                    }
                    break;
                case 29:
                    C1265r2.c(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 30:
                    C1265r2.x(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 31:
                    C1265r2.D(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 32:
                    C1265r2.E(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 33:
                    C1265r2.a(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 34:
                    C1265r2.b(iArr[i4], (List) unsafe.getObject(obj, j), o2, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    c1221i2 = this;
                    break;
                case 35:
                    C1265r2.w(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 36:
                    C1265r2.A(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 37:
                    C1265r2.C(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 38:
                    C1265r2.d(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 39:
                    C1265r2.B(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 40:
                    C1265r2.z(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 41:
                    C1265r2.y(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 42:
                    C1265r2.v(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 43:
                    C1265r2.c(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 44:
                    C1265r2.x(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 45:
                    C1265r2.D(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 46:
                    C1265r2.E(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 47:
                    C1265r2.a(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 48:
                    C1265r2.b(iArr[i4], (List) unsafe.getObject(obj, j), o2, true);
                    break;
                case 49:
                    int i20 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    InterfaceC1256p2 interfaceC1256p2K2 = c1221i2.K(i4);
                    int i21 = C1265r2.b;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i22 = 0; i22 < list4.size(); i22++) {
                            ((C1230k1) o2).I(i20, list4.get(i22), interfaceC1256p2K2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    break;
                case 51:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.g(i10, B(obj, j));
                    }
                    break;
                case 52:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.o(i10, C(obj, j));
                    }
                    break;
                case 53:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.c(i10, I(obj, j));
                    }
                    break;
                case 54:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.H(i10, I(obj, j));
                    }
                    break;
                case 55:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.f(i10, D(obj, j));
                    }
                    break;
                case 56:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.r(i10, I(obj, j));
                    }
                    break;
                case 57:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.k(i10, D(obj, j));
                    }
                    break;
                case 58:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.b(i10, w(obj, j));
                    }
                    break;
                case 59:
                    if (c1221i2.v(obj, i10, i4)) {
                        x(i10, unsafe.getObject(obj, j), o2);
                    }
                    break;
                case 60:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.K(i10, unsafe.getObject(obj, j), c1221i2.K(i4));
                    }
                    break;
                case 61:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.J(i10, (AbstractC1195d1) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.z(i10, D(obj, j));
                    }
                    break;
                case 63:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.m(i10, D(obj, j));
                    }
                    break;
                case 64:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.w(i10, D(obj, j));
                    }
                    break;
                case 65:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.C(i10, I(obj, j));
                    }
                    break;
                case 66:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.x(i10, D(obj, j));
                    }
                    break;
                case 67:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.u(i10, I(obj, j));
                    }
                    break;
                case 68:
                    if (c1221i2.v(obj, i10, i4)) {
                        o2.I(i10, unsafe.getObject(obj, j), c1221i2.K(i4));
                    }
                    break;
            }
            i4 += 3;
            i2 = 1048575;
            c1221i2 = this;
        }
        if (entry != null) {
            throw null;
        }
        ((D1) obj).zzc.l(o2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final void i(Object obj, byte[] bArr, int i, int i2, Q0 q0) throws IOException {
        y(obj, bArr, i, i2, 0, q0);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 40181. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int y(java.lang.Object r36, byte[] r37, int r38, int r39, int r40, com.google.android.gms.internal.play_billing.Q0 r41) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 4018
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1221i2.y(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.Q0):int");
    }
}
