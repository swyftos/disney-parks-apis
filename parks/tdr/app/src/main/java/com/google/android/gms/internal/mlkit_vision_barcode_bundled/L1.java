package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class L1<T> implements InterfaceC1057b2<T> {
    private static final int[] l = new int[0];
    private static final Unsafe m = C1156v2.l();
    private final int[] a;
    private final Object[] b;
    private final int c;
    private final int d;
    private final I1 e;
    private final boolean f;
    private final int[] g;
    private final int h;
    private final int i;
    private final AbstractC1122o2 j;
    private final Q0 k;

    private L1(int[] iArr, Object[] objArr, int i, int i2, I1 i1, boolean z, int[] iArr2, int i3, int i4, O1 o1, C1150u1 c1150u1, AbstractC1122o2 abstractC1122o2, Q0 q0, D1 d1) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        boolean z2 = false;
        if (q0 != null && (i1 instanceof AbstractC1056b1)) {
            z2 = true;
        }
        this.f = z2;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = abstractC1122o2;
        this.k = q0;
        this.e = i1;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0274  */
    /* JADX WARN: Code duplicated, block: B:131:0x028c  */
    /* JADX WARN: Code duplicated, block: B:132:0x028f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03b0  */
    static L1 A(Class cls, F1 f1, O1 o1, C1150u1 c1150u1, AbstractC1122o2 abstractC1122o2, Q0 q0, D1 d1) {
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
        if (!(f1 instanceof S1)) {
            throw null;
        }
        S1 s1 = (S1) f1;
        String strA = s1.a();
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
        Object[] objArrB = s1.b();
        Class<?> cls2 = s1.zza().getClass();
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
            S1 s2 = s1;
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
                    } else if (s2.c() == 1 || i81 != 0) {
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
                            if (s2.c() == 1 || i81 != 0) {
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
            s1 = s2;
            length = length;
            i11 = i22;
        }
        return new L1(iArr3, objArr, i2, i4, s1.zza(), false, iArr, i9, i66, o1, c1150u1, abstractC1122o2, q0, d1);
    }

    private static double B(Object obj, long j) {
        return ((Double) C1156v2.k(obj, j)).doubleValue();
    }

    private static float C(Object obj, long j) {
        return ((Float) C1156v2.k(obj, j)).floatValue();
    }

    private static int D(Object obj, long j) {
        return ((Integer) C1156v2.k(obj, j)).intValue();
    }

    private final int E(int i) {
        return this.a[i + 2];
    }

    private final int F(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i9 = this.a[i4];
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
        return ((Long) C1156v2.k(obj, j)).longValue();
    }

    private final InterfaceC1091i1 J(int i) {
        int i2 = i / 3;
        return (InterfaceC1091i1) this.b[i2 + i2 + 1];
    }

    private final InterfaceC1057b2 K(int i) {
        Object[] objArr = this.b;
        int i2 = i / 3;
        int i3 = i2 + i2;
        InterfaceC1057b2 interfaceC1057b2 = (InterfaceC1057b2) objArr[i3];
        if (interfaceC1057b2 != null) {
            return interfaceC1057b2;
        }
        InterfaceC1057b2 interfaceC1057b2B = Q1.a().b((Class) objArr[i3 + 1]);
        this.b[i3] = interfaceC1057b2B;
        return interfaceC1057b2B;
    }

    private final Object L(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
    }

    private final Object M(Object obj, int i) {
        InterfaceC1057b2 interfaceC1057b2K = K(i);
        int iH = H(i) & 1048575;
        if (!r(obj, i)) {
            return interfaceC1057b2K.e();
        }
        Object object = m.getObject(obj, iH);
        if (u(object)) {
            return object;
        }
        Object objE = interfaceC1057b2K.e();
        if (object != null) {
            interfaceC1057b2K.d(objE, object);
        }
        return objE;
    }

    private final Object N(Object obj, int i, int i2) {
        InterfaceC1057b2 interfaceC1057b2K = K(i2);
        if (!v(obj, i, i2)) {
            return interfaceC1057b2K.e();
        }
        Object object = m.getObject(obj, H(i2) & 1048575);
        if (u(object)) {
            return object;
        }
        Object objE = interfaceC1057b2K.e();
        if (object != null) {
            interfaceC1057b2K.d(objE, object);
        }
        return objE;
    }

    private static Field O(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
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
            InterfaceC1057b2 interfaceC1057b2K = K(i);
            if (!r(obj, i)) {
                if (u(object)) {
                    Object objE = interfaceC1057b2K.e();
                    interfaceC1057b2K.d(objE, object);
                    unsafe.putObject(obj, j, objE);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                m(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!u(object2)) {
                Object objE2 = interfaceC1057b2K.e();
                interfaceC1057b2K.d(objE2, object2);
                unsafe.putObject(obj, j, objE2);
                object2 = objE2;
            }
            interfaceC1057b2K.d(object2, object);
        }
    }

    private final void l(Object obj, Object obj2, int i) {
        int i2 = this.a[i];
        if (v(obj2, i2, i)) {
            int iH = H(i) & 1048575;
            Unsafe unsafe = m;
            long j = iH;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2.toString());
            }
            InterfaceC1057b2 interfaceC1057b2K = K(i);
            if (!v(obj, i2, i)) {
                if (u(object)) {
                    Object objE = interfaceC1057b2K.e();
                    interfaceC1057b2K.d(objE, object);
                    unsafe.putObject(obj, j, objE);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                n(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!u(object2)) {
                Object objE2 = interfaceC1057b2K.e();
                interfaceC1057b2K.d(objE2, object2);
                unsafe.putObject(obj, j, objE2);
                object2 = objE2;
            }
            interfaceC1057b2K.d(object2, object);
        }
    }

    private final void m(Object obj, int i) {
        int iE = E(i);
        long j = 1048575 & iE;
        if (j == 1048575) {
            return;
        }
        C1156v2.v(obj, j, (1 << (iE >>> 20)) | C1156v2.h(obj, j));
    }

    private final void n(Object obj, int i, int i2) {
        C1156v2.v(obj, E(i2) & 1048575, i);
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
            return ((1 << (iE >>> 20)) & C1156v2.h(obj, j)) != 0;
        }
        int iH = H(i);
        long j2 = iH & 1048575;
        switch (G(iH)) {
            case 0:
                return Double.doubleToRawLongBits(C1156v2.f(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(C1156v2.g(obj, j2)) != 0;
            case 2:
                return C1156v2.i(obj, j2) != 0;
            case 3:
                return C1156v2.i(obj, j2) != 0;
            case 4:
                return C1156v2.h(obj, j2) != 0;
            case 5:
                return C1156v2.i(obj, j2) != 0;
            case 6:
                return C1156v2.h(obj, j2) != 0;
            case 7:
                return C1156v2.B(obj, j2);
            case 8:
                Object objK = C1156v2.k(obj, j2);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof D0) {
                    return !D0.b.equals(objK);
                }
                throw new IllegalArgumentException();
            case 9:
                return C1156v2.k(obj, j2) != null;
            case 10:
                return !D0.b.equals(C1156v2.k(obj, j2));
            case 11:
                return C1156v2.h(obj, j2) != 0;
            case 12:
                return C1156v2.h(obj, j2) != 0;
            case 13:
                return C1156v2.h(obj, j2) != 0;
            case 14:
                return C1156v2.i(obj, j2) != 0;
            case 15:
                return C1156v2.h(obj, j2) != 0;
            case 16:
                return C1156v2.i(obj, j2) != 0;
            case 17:
                return C1156v2.k(obj, j2) != null;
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

    private static boolean t(Object obj, int i, InterfaceC1057b2 interfaceC1057b2) {
        return interfaceC1057b2.g(C1156v2.k(obj, i & 1048575));
    }

    private static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1071e1) {
            return ((AbstractC1071e1) obj).F();
        }
        return true;
    }

    private final boolean v(Object obj, int i, int i2) {
        return C1156v2.h(obj, (long) (E(i2) & 1048575)) == i;
    }

    private static boolean w(Object obj, long j) {
        return ((Boolean) C1156v2.k(obj, j)).booleanValue();
    }

    private static final void x(int i, Object obj, E2 e2) throws IOException {
        if (obj instanceof String) {
            e2.s(i, (String) obj);
        } else {
            e2.J(i, (D0) obj);
        }
    }

    static C1127p2 z(Object obj) {
        AbstractC1071e1 abstractC1071e1 = (AbstractC1071e1) obj;
        C1127p2 c1127p2 = abstractC1071e1.zzc;
        if (c1127p2 != C1127p2.c()) {
            return c1127p2;
        }
        C1127p2 c1127p2F = C1127p2.f();
        abstractC1071e1.zzc = c1127p2F;
        return c1127p2F;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final int a(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < this.a.length; i4 += 3) {
            int iH = H(i4);
            int[] iArr = this.a;
            int i9 = 1048575 & iH;
            int iG = G(iH);
            int i10 = iArr[i4];
            long j = i9;
            int iHashCode = 37;
            switch (iG) {
                case 0:
                    i = i3 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(C1156v2.f(obj, j));
                    byte[] bArr = C1111m1.b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i3 * 53;
                    iFloatToIntBits = Float.floatToIntBits(C1156v2.g(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i3 * 53;
                    jDoubleToLongBits = C1156v2.i(obj, j);
                    byte[] bArr2 = C1111m1.b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i3 * 53;
                    jDoubleToLongBits = C1156v2.i(obj, j);
                    byte[] bArr3 = C1111m1.b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i3 * 53;
                    iFloatToIntBits = C1156v2.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i3 * 53;
                    jDoubleToLongBits = C1156v2.i(obj, j);
                    byte[] bArr4 = C1111m1.b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i3 * 53;
                    iFloatToIntBits = C1156v2.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i3 * 53;
                    iFloatToIntBits = C1111m1.a(C1156v2.B(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i3 * 53;
                    iFloatToIntBits = ((String) C1156v2.k(obj, j)).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i3 * 53;
                    Object objK = C1156v2.k(obj, j);
                    if (objK != null) {
                        iHashCode = objK.hashCode();
                    }
                    i3 = i2 + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iFloatToIntBits = C1156v2.k(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i3 * 53;
                    iFloatToIntBits = C1156v2.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i3 * 53;
                    iFloatToIntBits = C1156v2.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i3 * 53;
                    iFloatToIntBits = C1156v2.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i3 * 53;
                    jDoubleToLongBits = C1156v2.i(obj, j);
                    byte[] bArr5 = C1111m1.b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i3 * 53;
                    iFloatToIntBits = C1156v2.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i3 * 53;
                    jDoubleToLongBits = C1156v2.i(obj, j);
                    byte[] bArr6 = C1111m1.b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i3 * 53;
                    Object objK2 = C1156v2.k(obj, j);
                    if (objK2 != null) {
                        iHashCode = objK2.hashCode();
                    }
                    i3 = i2 + iHashCode;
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
                    i = i3 * 53;
                    iFloatToIntBits = C1156v2.k(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i3 * 53;
                    iFloatToIntBits = C1156v2.k(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(B(obj, j));
                        byte[] bArr7 = C1111m1.b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = Float.floatToIntBits(C(obj, j));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = I(obj, j);
                        byte[] bArr8 = C1111m1.b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = I(obj, j);
                        byte[] bArr9 = C1111m1.b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = D(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = I(obj, j);
                        byte[] bArr10 = C1111m1.b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = D(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = C1111m1.a(w(obj, j));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = ((String) C1156v2.k(obj, j)).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = C1156v2.k(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = C1156v2.k(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = D(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = D(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = D(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = I(obj, j);
                        byte[] bArr11 = C1111m1.b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = D(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = I(obj, j);
                        byte[] bArr12 = C1111m1.b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (v(obj, i10, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = C1156v2.k(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i3 * 53) + ((AbstractC1071e1) obj).zzc.hashCode();
        return this.f ? (iHashCode2 * 53) + ((AbstractC1056b1) obj).zzb.a.hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final void b(Object obj) {
        if (u(obj)) {
            if (obj instanceof AbstractC1071e1) {
                AbstractC1071e1 abstractC1071e1 = (AbstractC1071e1) obj;
                abstractC1071e1.D(Integer.MAX_VALUE);
                abstractC1071e1.zza = 0;
                abstractC1071e1.B();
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
                                ((InterfaceC1106l1) C1156v2.k(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = m;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((C1) object).e();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (v(obj, this.a[i], i)) {
                        K(i).b(m.getObject(obj, j));
                    }
                } else if (r(obj, i)) {
                    K(i).b(m.getObject(obj, j));
                }
            }
            this.j.a(obj);
            if (this.f) {
                this.k.a(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x03b5 A[PHI: r17
  0x03b5: PHI (r17v45 int) = (r17v28 int), (r17v29 int), (r17v32 int), (r17v38 int), (r17v39 int), (r17v42 int), (r17v46 int) binds: [B:210:0x0577, B:206:0x0559, B:200:0x0520, B:158:0x0427, B:154:0x040b, B:148:0x03d5, B:142:0x03b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:181:0x04bb A[PHI: r17
  0x04bb: PHI (r17v34 int) = (r17v27 int), (r17v35 int) binds: [B:214:0x0595, B:180:0x04b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:282:0x0785 A[PHI: r0 r17
  0x0785: PHI (r0v56 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>) = 
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v45 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
 binds: [B:280:0x0778, B:250:0x06a1, B:227:0x0603, B:220:0x05ce, B:139:0x0397, B:136:0x037d, B:133:0x0363, B:130:0x0349, B:127:0x032f, B:124:0x0315, B:121:0x02fb, B:118:0x02e1, B:115:0x02c5, B:112:0x02ac, B:109:0x0293, B:106:0x027a, B:103:0x0261, B:98:0x0243, B:337:?, B:338:?, B:336:?, B:335:?, B:334:?, B:333:?, B:332:?, B:331:?, B:330:?, B:329:?, B:328:?, B:327:?, B:326:?, B:325:?, B:324:?, B:323:?, B:322:?, B:321:?, B:320:?, B:319:?, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0785: PHI (r17v87 int) = 
  (r17v1 int)
  (r17v10 int)
  (r17v20 int)
  (r17v24 int)
  (r17v47 int)
  (r17v48 int)
  (r17v49 int)
  (r17v50 int)
  (r17v51 int)
  (r17v52 int)
  (r17v53 int)
  (r17v54 int)
  (r17v55 int)
  (r17v56 int)
  (r17v57 int)
  (r17v58 int)
  (r17v59 int)
  (r17v62 int)
  (r17v65 int)
  (r17v66 int)
  (r17v67 int)
  (r17v68 int)
  (r17v69 int)
  (r17v70 int)
  (r17v71 int)
  (r17v72 int)
  (r17v73 int)
  (r17v74 int)
  (r17v75 int)
  (r17v76 int)
  (r17v77 int)
  (r17v78 int)
  (r17v79 int)
  (r17v80 int)
  (r17v81 int)
  (r17v82 int)
  (r17v83 int)
  (r17v85 int)
  (r17v88 int)
 binds: [B:280:0x0778, B:250:0x06a1, B:227:0x0603, B:220:0x05ce, B:139:0x0397, B:136:0x037d, B:133:0x0363, B:130:0x0349, B:127:0x032f, B:124:0x0315, B:121:0x02fb, B:118:0x02e1, B:115:0x02c5, B:112:0x02ac, B:109:0x0293, B:106:0x027a, B:103:0x0261, B:98:0x0243, B:337:?, B:338:?, B:336:?, B:335:?, B:334:?, B:333:?, B:332:?, B:331:?, B:330:?, B:329:?, B:328:?, B:327:?, B:326:?, B:325:?, B:324:?, B:323:?, B:322:?, B:321:?, B:320:?, B:319:?, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final int c(Object obj) {
        int i;
        int i2;
        int iA;
        int iA2;
        int iB;
        int iA3;
        int iA4;
        int iA5;
        int iH;
        int iA6;
        int iM;
        int iL;
        int size;
        int iQ;
        int iA7;
        int iA8;
        int iA9;
        int iJ;
        int iA10;
        int iA11;
        int iZ;
        int iA12;
        int iA13;
        int iA14;
        int iB2;
        int iA15;
        int iA16;
        int iH2;
        int iA17;
        L1<T> l1 = this;
        int i3 = 1;
        Unsafe unsafe = m;
        int i4 = 1048575;
        int i9 = 0;
        int i10 = 0;
        int iA18 = 0;
        int i11 = 1048575;
        while (i9 < l1.a.length) {
            int iH3 = l1.H(i9);
            int iG = G(iH3);
            int[] iArr = l1.a;
            int i12 = iArr[i9];
            int i13 = iArr[i9 + 2];
            int i14 = i13 & i4;
            if (iG <= 17) {
                if (i14 != i11) {
                    i10 = i14 == i4 ? 0 : unsafe.getInt(obj, i14);
                    i11 = i14;
                }
                i = i3 << (i13 >>> 20);
            } else {
                i = 0;
            }
            int i15 = iH3 & i4;
            if (iG >= V0.V.zza()) {
                V0.q0.zza();
            }
            int i16 = iA18;
            long j = i15;
            switch (iG) {
                case 0:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        iA18 = i16 + K0.a(i12 << 3) + 8;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 1:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        iA = K0.a(i12 << 3);
                        iA4 = iA + 4;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 2:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        iA2 = K0.a(i12 << 3);
                        iB = K0.b(j2);
                        iA4 = iA2 + iB;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 3:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        long j3 = unsafe.getLong(obj, j);
                        iA2 = K0.a(i12 << 3);
                        iB = K0.b(j3);
                        iA4 = iA2 + iB;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 4:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        long j4 = unsafe.getInt(obj, j);
                        iA2 = K0.a(i12 << 3);
                        iB = K0.b(j4);
                        iA4 = iA2 + iB;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 5:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        iA3 = K0.a(i12 << 3);
                        iA4 = iA3 + 8;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 6:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        iA = K0.a(i12 << 3);
                        iA4 = iA + 4;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 7:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        iA4 = K0.a(i12 << 3) + 1;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 8:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        int i17 = i12 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof D0) {
                            iA5 = K0.a(i17);
                            iH = ((D0) object).h();
                            iA6 = K0.a(iH);
                            iA4 = iA5 + iA6 + iH;
                            iA18 = i16 + iA4;
                            l1 = this;
                            i9 += 3;
                            i3 = i2;
                            i4 = 1048575;
                        } else {
                            iA2 = K0.a(i17);
                            iB = K0.C((String) object);
                            iA4 = iA2 + iB;
                            iA18 = i16 + iA4;
                            l1 = this;
                            i9 += 3;
                            i3 = i2;
                            i4 = 1048575;
                        }
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 9:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        iM = C1067d2.m(i12, unsafe.getObject(obj, j), l1.K(i9));
                        iA18 = i16 + iM;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 10:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        D0 d0 = (D0) unsafe.getObject(obj, j);
                        iA5 = K0.a(i12 << 3);
                        iH = d0.h();
                        iA6 = K0.a(iH);
                        iA4 = iA5 + iA6 + iH;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 11:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        int i18 = unsafe.getInt(obj, j);
                        iA2 = K0.a(i12 << 3);
                        iB = K0.a(i18);
                        iA4 = iA2 + iB;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 12:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        long j9 = unsafe.getInt(obj, j);
                        iA2 = K0.a(i12 << 3);
                        iB = K0.b(j9);
                        iA4 = iA2 + iB;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 13:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        iA = K0.a(i12 << 3);
                        iA4 = iA + 4;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 14:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        iA3 = K0.a(i12 << 3);
                        iA4 = iA3 + 8;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 15:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        int i19 = unsafe.getInt(obj, j);
                        iA2 = K0.a(i12 << 3);
                        iB = K0.a((i19 >> 31) ^ (i19 + i19));
                        iA4 = iA2 + iB;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 16:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        long j10 = unsafe.getLong(obj, j);
                        iA2 = K0.a(i12 << 3);
                        iB = K0.b((j10 >> 63) ^ (j10 + j10));
                        iA4 = iA2 + iB;
                        iA18 = i16 + iA4;
                        l1 = this;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    l1 = this;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 17:
                    i2 = i3;
                    if (l1.s(obj, i9, i11, i10, i)) {
                        iM = K0.z(i12, (I1) unsafe.getObject(obj, j), l1.K(i9));
                        iA18 = i16 + iM;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 18:
                    i2 = i3;
                    iM = C1067d2.i(i12, (List) unsafe.getObject(obj, j), false);
                    iA18 = i16 + iM;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 19:
                    i2 = i3;
                    iM = C1067d2.g(i12, (List) unsafe.getObject(obj, j), false);
                    iA18 = i16 + iM;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 20:
                    i2 = i3;
                    List list = (List) unsafe.getObject(obj, j);
                    int i20 = C1067d2.b;
                    if (list.size() == 0) {
                        iL = 0;
                    } else {
                        iL = C1067d2.l(list) + (list.size() * K0.a(i12 << 3));
                    }
                    iA18 = i16 + iL;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 21:
                    i2 = i3;
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i21 = C1067d2.b;
                    size = list2.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C1067d2.q(list2);
                        iA7 = K0.a(i12 << 3);
                        iM = iQ + (size * iA7);
                    }
                    iA18 = i16 + iM;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 22:
                    i2 = i3;
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i22 = C1067d2.b;
                    size = list3.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C1067d2.k(list3);
                        iA7 = K0.a(i12 << 3);
                        iM = iQ + (size * iA7);
                    }
                    iA18 = i16 + iM;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 23:
                    i2 = i3;
                    iM = C1067d2.i(i12, (List) unsafe.getObject(obj, j), false);
                    iA18 = i16 + iM;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 24:
                    i2 = i3;
                    iM = C1067d2.g(i12, (List) unsafe.getObject(obj, j), false);
                    iA18 = i16 + iM;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 25:
                    i2 = i3;
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i23 = C1067d2.b;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iM = 0;
                    } else {
                        iM = size2 * (K0.a(i12 << 3) + 1);
                    }
                    iA18 = i16 + iM;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 26:
                    i2 = i3;
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i24 = C1067d2.b;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iL = 0;
                    } else {
                        iL = K0.a(i12 << 3) * size3;
                        if (list5 instanceof InterfaceC1145t1) {
                            InterfaceC1145t1 interfaceC1145t1 = (InterfaceC1145t1) list5;
                            for (int i25 = 0; i25 < size3; i25++) {
                                Object objZza = interfaceC1145t1.zza();
                                if (objZza instanceof D0) {
                                    int iH4 = ((D0) objZza).h();
                                    iL += K0.a(iH4) + iH4;
                                } else {
                                    iL += K0.C((String) objZza);
                                }
                            }
                        } else {
                            for (int i26 = 0; i26 < size3; i26++) {
                                Object obj2 = list5.get(i26);
                                if (obj2 instanceof D0) {
                                    int iH5 = ((D0) obj2).h();
                                    iL += K0.a(iH5) + iH5;
                                } else {
                                    iL += K0.C((String) obj2);
                                }
                            }
                        }
                    }
                    iA18 = i16 + iL;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 27:
                    i2 = i3;
                    List list6 = (List) unsafe.getObject(obj, j);
                    InterfaceC1057b2 interfaceC1057b2K = l1.K(i9);
                    int i27 = C1067d2.b;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iA8 = 0;
                    } else {
                        iA8 = K0.a(i12 << 3) * size4;
                        for (int i28 = 0; i28 < size4; i28++) {
                            Object obj3 = list6.get(i28);
                            if (obj3 instanceof C1140s1) {
                                int iA19 = ((C1140s1) obj3).a();
                                iA8 += K0.a(iA19) + iA19;
                            } else {
                                iA8 += K0.B((I1) obj3, interfaceC1057b2K);
                            }
                        }
                    }
                    iA18 = iA8 + i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 28:
                    i2 = i3;
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i29 = C1067d2.b;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iA9 = 0;
                    } else {
                        iA9 = size5 * K0.a(i12 << 3);
                        for (int i30 = 0; i30 < list7.size(); i30++) {
                            int iH6 = ((D0) list7.get(i30)).h();
                            iA9 += K0.a(iH6) + iH6;
                        }
                    }
                    iA18 = i16 + iA9;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 29:
                    i2 = i3;
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i31 = C1067d2.b;
                    size = list8.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C1067d2.p(list8);
                        iA7 = K0.a(i12 << 3);
                        iM = iQ + (size * iA7);
                    }
                    iA18 = i16 + iM;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 30:
                    i2 = i3;
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i32 = C1067d2.b;
                    size = list9.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C1067d2.f(list9);
                        iA7 = K0.a(i12 << 3);
                        iM = iQ + (size * iA7);
                    }
                    iA18 = i16 + iM;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 31:
                    i2 = i3;
                    iM = C1067d2.g(i12, (List) unsafe.getObject(obj, j), false);
                    iA18 = i16 + iM;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 32:
                    i2 = i3;
                    iM = C1067d2.i(i12, (List) unsafe.getObject(obj, j), false);
                    iA18 = i16 + iM;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 33:
                    i2 = i3;
                    List list10 = (List) unsafe.getObject(obj, j);
                    int i33 = C1067d2.b;
                    size = list10.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C1067d2.n(list10);
                        iA7 = K0.a(i12 << 3);
                        iM = iQ + (size * iA7);
                    }
                    iA18 = i16 + iM;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 34:
                    i2 = i3;
                    List list11 = (List) unsafe.getObject(obj, j);
                    int i34 = C1067d2.b;
                    size = list11.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C1067d2.o(list11);
                        iA7 = K0.a(i12 << 3);
                        iM = iQ + (size * iA7);
                    }
                    iA18 = i16 + iM;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 35:
                    i2 = i3;
                    iJ = C1067d2.j((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 36:
                    i2 = i3;
                    iJ = C1067d2.h((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 37:
                    i2 = i3;
                    iJ = C1067d2.l((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 38:
                    i2 = i3;
                    iJ = C1067d2.q((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 39:
                    i2 = i3;
                    iJ = C1067d2.k((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 40:
                    i2 = i3;
                    iJ = C1067d2.j((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 41:
                    i2 = i3;
                    iJ = C1067d2.h((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 42:
                    i2 = i3;
                    List list12 = (List) unsafe.getObject(obj, j);
                    int i35 = C1067d2.b;
                    iJ = list12.size();
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 43:
                    i2 = i3;
                    iJ = C1067d2.p((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 44:
                    i2 = i3;
                    iJ = C1067d2.f((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 45:
                    i2 = i3;
                    iJ = C1067d2.h((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 46:
                    i2 = i3;
                    iJ = C1067d2.j((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 47:
                    i2 = i3;
                    iJ = C1067d2.n((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 48:
                    i2 = i3;
                    iJ = C1067d2.o((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = K0.a(i12 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i16 + iA9;
                    } else {
                        iA18 = i16;
                    }
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j);
                    InterfaceC1057b2 interfaceC1057b2K2 = l1.K(i9);
                    int i36 = C1067d2.b;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZ = 0;
                    } else {
                        int i37 = 0;
                        iZ = 0;
                        while (i37 < size6) {
                            iZ += K0.z(i12, (I1) list13.get(i37), interfaceC1057b2K2);
                            i37++;
                            i3 = i3;
                        }
                    }
                    i2 = i3;
                    iA18 = i16 + iZ;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 50:
                    C1 c1 = (C1) unsafe.getObject(obj, j);
                    if (c1.isEmpty()) {
                        i2 = i3;
                    } else {
                        Iterator it = c1.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                        i2 = i3;
                    }
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 51:
                    if (l1.v(obj, i12, i9)) {
                        iA12 = K0.a(i12 << 3);
                        iA15 = iA12 + 8;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 52:
                    if (l1.v(obj, i12, i9)) {
                        iA13 = K0.a(i12 << 3);
                        iA15 = iA13 + 4;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 53:
                    if (l1.v(obj, i12, i9)) {
                        long jI = I(obj, j);
                        iA14 = K0.a(i12 << 3);
                        iB2 = K0.b(jI);
                        iA15 = iA14 + iB2;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 54:
                    if (l1.v(obj, i12, i9)) {
                        long jI2 = I(obj, j);
                        iA14 = K0.a(i12 << 3);
                        iB2 = K0.b(jI2);
                        iA15 = iA14 + iB2;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 55:
                    if (l1.v(obj, i12, i9)) {
                        long jD = D(obj, j);
                        iA14 = K0.a(i12 << 3);
                        iB2 = K0.b(jD);
                        iA15 = iA14 + iB2;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 56:
                    if (l1.v(obj, i12, i9)) {
                        iA12 = K0.a(i12 << 3);
                        iA15 = iA12 + 8;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 57:
                    if (l1.v(obj, i12, i9)) {
                        iA13 = K0.a(i12 << 3);
                        iA15 = iA13 + 4;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 58:
                    if (l1.v(obj, i12, i9)) {
                        iA15 = K0.a(i12 << 3) + i3;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 59:
                    if (l1.v(obj, i12, i9)) {
                        int i38 = i12 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof D0) {
                            iA16 = K0.a(i38);
                            iH2 = ((D0) object2).h();
                            iA17 = K0.a(iH2);
                            iA15 = iA16 + iA17 + iH2;
                            iA18 = i16 + iA15;
                            i2 = i3;
                            i9 += 3;
                            i3 = i2;
                            i4 = 1048575;
                        } else {
                            iA14 = K0.a(i38);
                            iB2 = K0.C((String) object2);
                            iA15 = iA14 + iB2;
                            iA18 = i16 + iA15;
                            i2 = i3;
                            i9 += 3;
                            i3 = i2;
                            i4 = 1048575;
                        }
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 60:
                    if (l1.v(obj, i12, i9)) {
                        iA15 = C1067d2.m(i12, unsafe.getObject(obj, j), l1.K(i9));
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 61:
                    if (l1.v(obj, i12, i9)) {
                        D0 d1 = (D0) unsafe.getObject(obj, j);
                        iA16 = K0.a(i12 << 3);
                        iH2 = d1.h();
                        iA17 = K0.a(iH2);
                        iA15 = iA16 + iA17 + iH2;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 62:
                    if (l1.v(obj, i12, i9)) {
                        int iD = D(obj, j);
                        iA14 = K0.a(i12 << 3);
                        iB2 = K0.a(iD);
                        iA15 = iA14 + iB2;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 63:
                    if (l1.v(obj, i12, i9)) {
                        long jD2 = D(obj, j);
                        iA14 = K0.a(i12 << 3);
                        iB2 = K0.b(jD2);
                        iA15 = iA14 + iB2;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 64:
                    if (l1.v(obj, i12, i9)) {
                        iA13 = K0.a(i12 << 3);
                        iA15 = iA13 + 4;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 65:
                    if (l1.v(obj, i12, i9)) {
                        iA12 = K0.a(i12 << 3);
                        iA15 = iA12 + 8;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 66:
                    if (l1.v(obj, i12, i9)) {
                        int iD2 = D(obj, j);
                        iA14 = K0.a(i12 << 3);
                        iB2 = K0.a((iD2 >> 31) ^ (iD2 + iD2));
                        iA15 = iA14 + iB2;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 67:
                    if (l1.v(obj, i12, i9)) {
                        long jI3 = I(obj, j);
                        iA14 = K0.a(i12 << 3);
                        iB2 = K0.b((jI3 >> 63) ^ (jI3 + jI3));
                        iA15 = iA14 + iB2;
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                case 68:
                    if (l1.v(obj, i12, i9)) {
                        iA15 = K0.z(i12, (I1) unsafe.getObject(obj, j), l1.K(i9));
                        iA18 = i16 + iA15;
                        i2 = i3;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    } else {
                        i2 = i3;
                        iA18 = i16;
                        i9 += 3;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    break;
                default:
                    i2 = i3;
                    iA18 = i16;
                    i9 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
            }
        }
        int iA20 = iA18 + ((AbstractC1071e1) obj).zzc.a();
        if (!l1.f) {
            return iA20;
        }
        U0 u0 = ((AbstractC1056b1) obj).zzb;
        int iC = u0.a.c();
        int iA21 = 0;
        for (int i39 = 0; i39 < iC; i39++) {
            Map.Entry entryG = u0.a.g(i39);
            iA21 += U0.a((T0) ((C1077f2) entryG).a(), entryG.getValue());
        }
        for (Map.Entry entry2 : u0.a.d()) {
            iA21 += U0.a((T0) entry2.getKey(), entry2.getValue());
        }
        return iA20 + iA21;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final void d(Object obj, Object obj2) {
        j(obj);
        obj2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            int iH = H(i);
            int i2 = 1048575 & iH;
            int[] iArr = this.a;
            int iG = G(iH);
            int i3 = iArr[i];
            long j = i2;
            switch (iG) {
                case 0:
                    if (r(obj2, i)) {
                        C1156v2.t(obj, j, C1156v2.f(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 1:
                    if (r(obj2, i)) {
                        C1156v2.u(obj, j, C1156v2.g(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 2:
                    if (r(obj2, i)) {
                        C1156v2.w(obj, j, C1156v2.i(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 3:
                    if (r(obj2, i)) {
                        C1156v2.w(obj, j, C1156v2.i(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 4:
                    if (r(obj2, i)) {
                        C1156v2.v(obj, j, C1156v2.h(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 5:
                    if (r(obj2, i)) {
                        C1156v2.w(obj, j, C1156v2.i(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 6:
                    if (r(obj2, i)) {
                        C1156v2.v(obj, j, C1156v2.h(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 7:
                    if (r(obj2, i)) {
                        C1156v2.r(obj, j, C1156v2.B(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 8:
                    if (r(obj2, i)) {
                        C1156v2.x(obj, j, C1156v2.k(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 9:
                    k(obj, obj2, i);
                    break;
                case 10:
                    if (r(obj2, i)) {
                        C1156v2.x(obj, j, C1156v2.k(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 11:
                    if (r(obj2, i)) {
                        C1156v2.v(obj, j, C1156v2.h(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 12:
                    if (r(obj2, i)) {
                        C1156v2.v(obj, j, C1156v2.h(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 13:
                    if (r(obj2, i)) {
                        C1156v2.v(obj, j, C1156v2.h(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 14:
                    if (r(obj2, i)) {
                        C1156v2.w(obj, j, C1156v2.i(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 15:
                    if (r(obj2, i)) {
                        C1156v2.v(obj, j, C1156v2.h(obj2, j));
                        m(obj, i);
                    }
                    break;
                case 16:
                    if (r(obj2, i)) {
                        C1156v2.w(obj, j, C1156v2.i(obj2, j));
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
                    InterfaceC1106l1 interfaceC1106l1F = (InterfaceC1106l1) C1156v2.k(obj, j);
                    InterfaceC1106l1 interfaceC1106l1 = (InterfaceC1106l1) C1156v2.k(obj2, j);
                    int size = interfaceC1106l1F.size();
                    int size2 = interfaceC1106l1.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC1106l1F.c()) {
                            interfaceC1106l1F = interfaceC1106l1F.f(size2 + size);
                        }
                        interfaceC1106l1F.addAll(interfaceC1106l1);
                    }
                    if (size > 0) {
                        interfaceC1106l1 = interfaceC1106l1F;
                    }
                    C1156v2.x(obj, j, interfaceC1106l1);
                    break;
                case 50:
                    int i4 = C1067d2.b;
                    C1156v2.x(obj, j, D1.a(C1156v2.k(obj, j), C1156v2.k(obj2, j)));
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
                        C1156v2.x(obj, j, C1156v2.k(obj2, j));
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
                        C1156v2.x(obj, j, C1156v2.k(obj2, j));
                        n(obj, i3, i);
                    }
                    break;
                case 68:
                    l(obj, obj2, i);
                    break;
            }
        }
        C1067d2.u(this.j, obj, obj2);
        if (this.f) {
            C1067d2.t(this.k, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final Object e() {
        return ((AbstractC1071e1) this.e).r();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final boolean f(Object obj, Object obj2) {
        boolean zE;
        for (int i = 0; i < this.a.length; i += 3) {
            int iH = H(i);
            long j = iH & 1048575;
            switch (G(iH)) {
                case 0:
                    if (!q(obj, obj2, i) || Double.doubleToLongBits(C1156v2.f(obj, j)) != Double.doubleToLongBits(C1156v2.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!q(obj, obj2, i) || Float.floatToIntBits(C1156v2.g(obj, j)) != Float.floatToIntBits(C1156v2.g(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!q(obj, obj2, i) || C1156v2.i(obj, j) != C1156v2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!q(obj, obj2, i) || C1156v2.i(obj, j) != C1156v2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!q(obj, obj2, i) || C1156v2.h(obj, j) != C1156v2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!q(obj, obj2, i) || C1156v2.i(obj, j) != C1156v2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!q(obj, obj2, i) || C1156v2.h(obj, j) != C1156v2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!q(obj, obj2, i) || C1156v2.B(obj, j) != C1156v2.B(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!q(obj, obj2, i) || !C1067d2.e(C1156v2.k(obj, j), C1156v2.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!q(obj, obj2, i) || !C1067d2.e(C1156v2.k(obj, j), C1156v2.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!q(obj, obj2, i) || !C1067d2.e(C1156v2.k(obj, j), C1156v2.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!q(obj, obj2, i) || C1156v2.h(obj, j) != C1156v2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!q(obj, obj2, i) || C1156v2.h(obj, j) != C1156v2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!q(obj, obj2, i) || C1156v2.h(obj, j) != C1156v2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!q(obj, obj2, i) || C1156v2.i(obj, j) != C1156v2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!q(obj, obj2, i) || C1156v2.h(obj, j) != C1156v2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!q(obj, obj2, i) || C1156v2.i(obj, j) != C1156v2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!q(obj, obj2, i) || !C1067d2.e(C1156v2.k(obj, j), C1156v2.k(obj2, j))) {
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
                    zE = C1067d2.e(C1156v2.k(obj, j), C1156v2.k(obj2, j));
                    break;
                case 50:
                    zE = C1067d2.e(C1156v2.k(obj, j), C1156v2.k(obj2, j));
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
                    if (C1156v2.h(obj, jE) != C1156v2.h(obj2, jE) || !C1067d2.e(C1156v2.k(obj, j), C1156v2.k(obj2, j))) {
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
        if (!((AbstractC1071e1) obj).zzc.equals(((AbstractC1071e1) obj2).zzc)) {
            return false;
        }
        if (this.f) {
            return ((AbstractC1056b1) obj).zzb.equals(((AbstractC1056b1) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2 A[LOOP:1: B:45:0x00a1->B:50:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final boolean g(Object obj) {
        int i;
        int i2;
        List list;
        InterfaceC1057b2 interfaceC1057b2K;
        int i3;
        int i4 = 0;
        int i9 = 0;
        int i10 = 1048575;
        while (i4 < this.h) {
            int[] iArr = this.g;
            int[] iArr2 = this.a;
            int i11 = iArr[i4];
            int i12 = iArr2[i11];
            int iH = this.H(i11);
            int i13 = this.a[i11 + 2];
            int i14 = i13 & 1048575;
            int i15 = 1 << (i13 >>> 20);
            if (i14 != i10) {
                if (i14 != 1048575) {
                    i9 = m.getInt(obj, i14);
                }
                i2 = i9;
                i = i14;
            } else {
                i = i10;
                i2 = i9;
            }
            L1<T> l1 = this;
            Object obj2 = obj;
            if ((268435456 & iH) != 0 && !l1.s(obj2, i11, i, i2, i15)) {
                return false;
            }
            int iG = G(iH);
            if (iG == 9 || iG == 17) {
                if (l1.s(obj2, i11, i, i2, i15) && !t(obj2, iH, l1.K(i11))) {
                    return false;
                }
            } else if (iG == 27) {
                list = (List) C1156v2.k(obj2, iH & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    interfaceC1057b2K = l1.K(i11);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!interfaceC1057b2K.g(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iG == 60 || iG == 68) {
                if (l1.v(obj2, i12, i11) && !t(obj2, iH, l1.K(i11))) {
                    return false;
                }
            } else if (iG == 49) {
                list = (List) C1156v2.k(obj2, iH & 1048575);
                if (list.isEmpty()) {
                    interfaceC1057b2K = l1.K(i11);
                    while (i3 < list.size()) {
                        if (!interfaceC1057b2K.g(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iG == 50 && !((C1) C1156v2.k(obj2, iH & 1048575)).isEmpty()) {
                throw null;
            }
            i4++;
            this = l1;
            obj = obj2;
            i10 = i;
            i9 = i2;
        }
        return !this.f || ((AbstractC1056b1) obj).zzb.k();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final void h(Object obj, E2 e2) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i;
        int i2;
        int i3;
        L1<T> l1 = this;
        if (l1.f) {
            U0 u0 = ((AbstractC1056b1) obj).zzb;
            if (u0.a.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itF = u0.f();
                entry = (Map.Entry) itF.next();
                it = itF;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = l1.a;
        Unsafe unsafe = m;
        int i4 = 1048575;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        while (i10 < iArr.length) {
            int iH = l1.H(i10);
            int[] iArr2 = l1.a;
            int iG = G(iH);
            int i12 = iArr2[i10];
            if (iG <= 17) {
                int i13 = iArr2[i10 + 2];
                int i14 = i13 & i4;
                if (i14 != i9) {
                    i11 = i14 == i4 ? 0 : unsafe.getInt(obj, i14);
                    i9 = i14;
                }
                i = i9;
                i2 = i11;
                i3 = 1 << (i13 >>> 20);
            } else {
                i = i9;
                i2 = i11;
                i3 = 0;
            }
            while (entry != null && ((C1061c1) entry.getKey()).a <= i12) {
                l1.k.b(e2, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iH & i4;
            switch (iG) {
                case 0:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.g(i12, C1156v2.f(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 1:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.o(i12, C1156v2.g(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 2:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.c(i12, unsafe.getLong(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 3:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.H(i12, unsafe.getLong(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 4:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.f(i12, unsafe.getInt(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 5:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.r(i12, unsafe.getLong(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 6:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.k(i12, unsafe.getInt(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 7:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.b(i12, C1156v2.B(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 8:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        x(i12, unsafe.getObject(obj, j), e2);
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 9:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.I(i12, unsafe.getObject(obj, j), l1.K(i10));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 10:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.J(i12, (D0) unsafe.getObject(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 11:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.z(i12, unsafe.getInt(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 12:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.m(i12, unsafe.getInt(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 13:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.w(i12, unsafe.getInt(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 14:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.C(i12, unsafe.getLong(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 15:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.x(i12, unsafe.getInt(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 16:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.u(i12, unsafe.getLong(obj, j));
                    }
                    l1 = this;
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 17:
                    if (l1.s(obj, i10, i, i2, i3)) {
                        e2.K(i12, unsafe.getObject(obj, j), l1.K(i10));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 18:
                    C1067d2.w(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 19:
                    C1067d2.A(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 20:
                    C1067d2.C(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 21:
                    C1067d2.d(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 22:
                    C1067d2.B(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 23:
                    C1067d2.z(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 24:
                    C1067d2.y(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 25:
                    C1067d2.v(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 26:
                    int i15 = l1.a[i10];
                    List list = (List) unsafe.getObject(obj, j);
                    int i16 = C1067d2.b;
                    if (list != null && !list.isEmpty()) {
                        e2.G(i15, list);
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 27:
                    int i17 = l1.a[i10];
                    List list2 = (List) unsafe.getObject(obj, j);
                    InterfaceC1057b2 interfaceC1057b2K = l1.K(i10);
                    int i18 = C1067d2.b;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i19 = 0; i19 < list2.size(); i19++) {
                            ((L0) e2).I(i17, list2.get(i19), interfaceC1057b2K);
                        }
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 28:
                    int i20 = l1.a[i10];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i21 = C1067d2.b;
                    if (list3 != null && !list3.isEmpty()) {
                        e2.a(i20, list3);
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 29:
                    C1067d2.c(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 30:
                    C1067d2.x(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 31:
                    C1067d2.D(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 32:
                    C1067d2.E(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 33:
                    C1067d2.a(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 34:
                    C1067d2.b(l1.a[i10], (List) unsafe.getObject(obj, j), e2, false);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 35:
                    C1067d2.w(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 36:
                    C1067d2.A(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 37:
                    C1067d2.C(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 38:
                    C1067d2.d(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 39:
                    C1067d2.B(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 40:
                    C1067d2.z(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 41:
                    C1067d2.y(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 42:
                    C1067d2.v(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 43:
                    C1067d2.c(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 44:
                    C1067d2.x(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 45:
                    C1067d2.D(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 46:
                    C1067d2.E(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 47:
                    C1067d2.a(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 48:
                    C1067d2.b(l1.a[i10], (List) unsafe.getObject(obj, j), e2, true);
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 49:
                    int i22 = l1.a[i10];
                    List list4 = (List) unsafe.getObject(obj, j);
                    InterfaceC1057b2 interfaceC1057b2K2 = l1.K(i10);
                    int i23 = C1067d2.b;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i24 = 0; i24 < list4.size(); i24++) {
                            ((L0) e2).K(i22, list4.get(i24), interfaceC1057b2K2);
                        }
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 51:
                    if (l1.v(obj, i12, i10)) {
                        e2.g(i12, B(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 52:
                    if (l1.v(obj, i12, i10)) {
                        e2.o(i12, C(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 53:
                    if (l1.v(obj, i12, i10)) {
                        e2.c(i12, I(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 54:
                    if (l1.v(obj, i12, i10)) {
                        e2.H(i12, I(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 55:
                    if (l1.v(obj, i12, i10)) {
                        e2.f(i12, D(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 56:
                    if (l1.v(obj, i12, i10)) {
                        e2.r(i12, I(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 57:
                    if (l1.v(obj, i12, i10)) {
                        e2.k(i12, D(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 58:
                    if (l1.v(obj, i12, i10)) {
                        e2.b(i12, w(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 59:
                    if (l1.v(obj, i12, i10)) {
                        x(i12, unsafe.getObject(obj, j), e2);
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 60:
                    if (l1.v(obj, i12, i10)) {
                        e2.I(i12, unsafe.getObject(obj, j), l1.K(i10));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 61:
                    if (l1.v(obj, i12, i10)) {
                        e2.J(i12, (D0) unsafe.getObject(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 62:
                    if (l1.v(obj, i12, i10)) {
                        e2.z(i12, D(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 63:
                    if (l1.v(obj, i12, i10)) {
                        e2.m(i12, D(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 64:
                    if (l1.v(obj, i12, i10)) {
                        e2.w(i12, D(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 65:
                    if (l1.v(obj, i12, i10)) {
                        e2.C(i12, I(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 66:
                    if (l1.v(obj, i12, i10)) {
                        e2.x(i12, D(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 67:
                    if (l1.v(obj, i12, i10)) {
                        e2.u(i12, I(obj, j));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                case 68:
                    if (l1.v(obj, i12, i10)) {
                        e2.K(i12, unsafe.getObject(obj, j), l1.K(i10));
                    }
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
                default:
                    i10 += 3;
                    i11 = i2;
                    i4 = 1048575;
                    i9 = i;
                    entry = entry;
                    break;
            }
        }
        while (entry != null) {
            l1.k.b(e2, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        ((AbstractC1071e1) obj).zzc.l(e2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final void i(Object obj, byte[] bArr, int i, int i2, C1134r0 c1134r0) throws IOException {
        y(obj, bArr, i, i2, 0, c1134r0);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:465:0x0c27 A[PHI: r0 r2 r7 r8 r11 r13 r14 r18 r25 r30
  0x0c27: PHI (r0v56 'this' com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>) = 
  (r0v2 'this' com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v2 'this' com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v2 'this' com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v2 'this' com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v53 'this' com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
  (r0v2 'this' com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1<T>)
 binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r2v102 byte[]) = (r2v74 byte[]), (r2v75 byte[]), (r2v77 byte[]), (r2v84 byte[]), (r2v97 byte[]), (r2v108 byte[]) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r7v126 int) = (r7v72 int), (r7v73 int), (r7v75 int), (r7v102 int), (r7v120 int), (r7v131 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r8v96 int) = (r8v61 int), (r8v62 int), (r8v64 int), (r8v73 int), (r8v91 int), (r8v101 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r11v67 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0) = 
  (r11v35 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r11v36 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r11v38 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r11v58 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r11v66 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r11v70 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
 binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r13v71 int) = (r13v39 int), (r13v40 int), (r13v42 int), (r13v51 int), (r13v67 int), (r13v76 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r14v62 int) = (r14v48 int), (r14v48 int), (r14v48 int), (r14v48 int), (r14v61 int), (r14v48 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r18v60 int) = (r18v26 int), (r18v27 int), (r18v29 int), (r18v36 int), (r11v32 int), (r18v65 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r25v61 int) = (r25v33 int), (r25v34 int), (r25v36 int), (r25v43 int), (r25v54 int), (r25v65 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r30v35 int) = (r30v7 int), (r30v8 int), (r30v10 int), (r30v17 int), (r30v28 int), (r30v39 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:486:0x0cbb A[PHI: r2 r5 r7 r14 r18
  0x0cbb: PHI (r2v144 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0) = 
  (r2v119 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r2v120 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r2v145 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
 binds: [B:533:0x0e2f, B:519:0x0ded, B:485:0x0cba] A[DONT_GENERATE, DONT_INLINE]
  0x0cbb: PHI (r5v153 byte[]) = (r5v135 byte[]), (r5v136 byte[]), (r5v154 byte[]) binds: [B:533:0x0e2f, B:519:0x0ded, B:485:0x0cba] A[DONT_GENERATE, DONT_INLINE]
  0x0cbb: PHI (r7v157 int) = (r7v140 int), (r7v141 int), (r7v158 int) binds: [B:533:0x0e2f, B:519:0x0ded, B:485:0x0cba] A[DONT_GENERATE, DONT_INLINE]
  0x0cbb: PHI (r14v82 int) = (r14v72 int), (r14v73 int), (r14v83 int) binds: [B:533:0x0e2f, B:519:0x0ded, B:485:0x0cba] A[DONT_GENERATE, DONT_INLINE]
  0x0cbb: PHI (r18v94 int) = (r18v74 int), (r18v75 int), (r14v48 int) binds: [B:533:0x0e2f, B:519:0x0ded, B:485:0x0cba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:557:0x0f0f A[PHI: r2 r5 r7 r13 r14 r18
  0x0f0f: PHI (r2v143 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0) = 
  (r2v113 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r2v114 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r2v115 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r2v116 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r2v117 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r2v118 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r2v131 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
  (r2v144 com.google.android.gms.internal.mlkit_vision_barcode_bundled.r0)
 binds: [B:555:0x0ef8, B:552:0x0ed5, B:549:0x0eb6, B:546:0x0e97, B:543:0x0e78, B:540:0x0e58, B:500:0x0d42, B:486:0x0cbb] A[DONT_GENERATE, DONT_INLINE]
  0x0f0f: PHI (r5v152 byte[]) = 
  (r5v129 byte[])
  (r5v130 byte[])
  (r5v131 byte[])
  (r5v132 byte[])
  (r5v133 byte[])
  (r5v134 byte[])
  (r5v142 byte[])
  (r5v153 byte[])
 binds: [B:555:0x0ef8, B:552:0x0ed5, B:549:0x0eb6, B:546:0x0e97, B:543:0x0e78, B:540:0x0e58, B:500:0x0d42, B:486:0x0cbb] A[DONT_GENERATE, DONT_INLINE]
  0x0f0f: PHI (r7v156 int) = (r7v134 int), (r7v135 int), (r7v136 int), (r7v137 int), (r7v138 int), (r7v139 int), (r7v145 int), (r7v157 int) binds: [B:555:0x0ef8, B:552:0x0ed5, B:549:0x0eb6, B:546:0x0e97, B:543:0x0e78, B:540:0x0e58, B:500:0x0d42, B:486:0x0cbb] A[DONT_GENERATE, DONT_INLINE]
  0x0f0f: PHI (r13v97 int) = (r13v78 int), (r13v79 int), (r13v80 int), (r13v81 int), (r13v82 int), (r13v83 int), (r13v91 int), (r13v98 int) binds: [B:555:0x0ef8, B:552:0x0ed5, B:549:0x0eb6, B:546:0x0e97, B:543:0x0e78, B:540:0x0e58, B:500:0x0d42, B:486:0x0cbb] A[DONT_GENERATE, DONT_INLINE]
  0x0f0f: PHI (r14v81 int) = (r14v66 int), (r14v67 int), (r14v68 int), (r14v69 int), (r14v70 int), (r14v71 int), (r14v76 int), (r14v82 int) binds: [B:555:0x0ef8, B:552:0x0ed5, B:549:0x0eb6, B:546:0x0e97, B:543:0x0e78, B:540:0x0e58, B:500:0x0d42, B:486:0x0cbb] A[DONT_GENERATE, DONT_INLINE]
  0x0f0f: PHI (r18v93 int) = (r18v68 int), (r18v69 int), (r18v70 int), (r18v71 int), (r18v72 int), (r18v73 int), (r18v83 int), (r18v94 int) binds: [B:555:0x0ef8, B:552:0x0ed5, B:549:0x0eb6, B:546:0x0e97, B:543:0x0e78, B:540:0x0e58, B:500:0x0d42, B:486:0x0cbb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:562:0x0f39 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:566:0x0f48  */
    /* JADX WARN: Code duplicated, block: B:568:0x0f52  */
    /* JADX WARN: Code duplicated, block: B:570:0x0f5e  */
    /* JADX WARN: Code duplicated, block: B:572:0x0f71  */
    /* JADX WARN: Code duplicated, block: B:573:0x0f87  */
    /* JADX WARN: Code duplicated, block: B:650:0x0c2a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x0f12 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x0c46 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:0x0f2d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    final int y(Object obj, byte[] bArr, int i, int i2, int i3, C1134r0 c1134r0) throws IOException {
        Unsafe unsafe;
        Object obj2;
        int i4;
        int i9;
        int iF;
        Unsafe unsafe2;
        C1134r0 c1134r1;
        int i10;
        int i11;
        int i12;
        int i13;
        P0 p0;
        AbstractC1122o2 abstractC1122o2;
        C1066d1 c1066d1B;
        Unsafe unsafe3;
        C1134r0 c1134r2;
        int i14;
        int i15;
        int i16;
        int i17;
        byte[] bArr2;
        int iM;
        int i18;
        int iJ;
        Unsafe unsafe4;
        Object obj3;
        C1134r0 c1134r3;
        byte[] bArr3;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        byte[] bArr4;
        C1134r0 c1134r4;
        int iJ2;
        int i24;
        int i25;
        int i26;
        byte[] bArr5;
        int i27;
        byte[] bArr6;
        int i28;
        int i29;
        int i30;
        C1134r0 c1134r5;
        int iG;
        int iJ3;
        int i31;
        int i32;
        int i33;
        C1134r0 c1134r6;
        int i34;
        int iJ4;
        C1134r0 c1134r7;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int iG2;
        int i40;
        int i41;
        int iJ5;
        int i42;
        int i43;
        int iM2;
        C1134r0 c1134r8;
        char c;
        int i44;
        int i45;
        int iJ6;
        this = this;
        Object obj4 = obj;
        byte[] bArr7 = bArr;
        i2 = i2;
        C1134r0 c1134r9 = c1134r0;
        j(obj4);
        Unsafe unsafe5 = m;
        int i46 = 0;
        int i47 = -1;
        int iO = i;
        int i48 = 0;
        int i49 = 0;
        int i50 = 0;
        int i51 = -1;
        int i52 = 1048575;
        while (true) {
            int i53 = 1;
            int i54 = 2;
            while (true) {
                if (iO < i2) {
                    int iK = iO + 1;
                    int i55 = bArr7[iO];
                    if (i55 < 0) {
                        iK = C1139s0.k(i55, bArr7, iK, c1134r9);
                        i55 = c1134r9.a;
                    }
                    i50 = i55;
                    int i56 = (i50 == true ? 1 : 0) >>> 3;
                    if (i56 > i51) {
                        int i57 = i48 / 3;
                        if (i56 < this.c || i56 > this.d) {
                            iF = i47;
                        } else {
                            iF = this.F(i56, i57);
                        }
                    } else if (i56 < this.c || i56 > this.d) {
                        iF = i47;
                    } else {
                        iF = this.F(i56, i46);
                    }
                    if (iF == i47) {
                        unsafe2 = unsafe5;
                        obj2 = obj4;
                        c1134r1 = c1134r9;
                        i10 = iK;
                        i48 = i46;
                        i11 = i48;
                        i47 = i47;
                        i4 = i50 == true ? 1 : 0;
                        i12 = 1048575;
                    } else {
                        int i58 = (i50 == true ? 1 : 0) & 7;
                        i47 = i47;
                        int[] iArr = this.a;
                        int i59 = iArr[iF + 1];
                        int iG3 = G(i59);
                        long j = i59 & 1048575;
                        if (iG3 <= 17) {
                            int i60 = iArr[iF + 2];
                            int i61 = i53 << (i60 >>> 20);
                            int i62 = i60 & 1048575;
                            int i63 = iK;
                            i12 = 1048575;
                            if (i62 != i52) {
                                if (i52 != 1048575) {
                                    unsafe5.putInt(obj4, i52, i49);
                                }
                                i49 = i62 == 1048575 ? 0 : unsafe5.getInt(obj4, i62);
                                i52 = i62;
                            }
                            switch (iG3) {
                                case 0:
                                    Object obj5 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj5;
                                    i12 = 1048575;
                                    i51 = i56;
                                    c1134r2 = c1134r0;
                                    i48 = iF;
                                    i16 = i63;
                                    i14 = i49;
                                    i15 = i52;
                                    if (i58 == i53) {
                                        i49 = i14 | i61;
                                        C1156v2.t(obj4, j, Double.longBitsToDouble(C1139s0.q(bArr, i16)));
                                        obj4 = obj4;
                                        unsafe5 = unsafe3;
                                        bArr7 = bArr;
                                        iO = i16 + 8;
                                        c1134r9 = c1134r2;
                                        i51 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i46 = 0;
                                    }
                                    unsafe2 = unsafe3;
                                    i10 = i16;
                                    c1134r1 = c1134r2;
                                    i56 = i51;
                                    i48 = i48;
                                    i52 = i15;
                                    i49 = i14;
                                    i11 = 0;
                                    obj2 = obj4;
                                    i4 = i50;
                                    if (i4 == i3 || i3 == 0) {
                                        if (this.f) {
                                            p0 = c1134r1.d;
                                            P0 p1 = P0.b;
                                            int i64 = Q1.d;
                                            if (p0 != P0.b) {
                                                I1 i1 = this.e;
                                                abstractC1122o2 = this.j;
                                                int i65 = C1139s0.b;
                                                c1066d1B = p0.b(i1, i56);
                                                if (c1066d1B == null) {
                                                    i2 = i2;
                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                } else {
                                                    AbstractC1056b1 abstractC1056b1 = (AbstractC1056b1) obj2;
                                                    abstractC1056b1.J();
                                                    i2 = i2;
                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b1, c1066d1B, abstractC1122o2, c1134r0);
                                                }
                                            } else {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                        iO = i13;
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        obj4 = obj2;
                                        i51 = i56;
                                        i47 = i47;
                                        i53 = 1;
                                        i54 = 2;
                                        i50 = i4 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i46 = i11;
                                    } else {
                                        i2 = i2;
                                        iO = i10;
                                        unsafe = unsafe2;
                                        i9 = i12;
                                    }
                                    break;
                                case 1:
                                    Object obj6 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj6;
                                    i12 = 1048575;
                                    i51 = i56;
                                    c1134r2 = c1134r0;
                                    i48 = iF;
                                    i16 = i63;
                                    i14 = i49;
                                    i15 = i52;
                                    if (i58 == 5) {
                                        i49 = i14 | i61;
                                        C1156v2.u(obj4, j, Float.intBitsToFloat(C1139s0.c(bArr, i16)));
                                        obj4 = obj4;
                                        unsafe5 = unsafe3;
                                        i2 = i2;
                                        bArr7 = bArr;
                                        i51 = i51;
                                        i48 = i48;
                                        i47 = i47;
                                        i52 = i15;
                                        i53 = 1;
                                        i54 = 2;
                                        i46 = 0;
                                        iO = i16 + 4;
                                        c1134r9 = c1134r2;
                                    } else {
                                        unsafe2 = unsafe3;
                                        i10 = i16;
                                        c1134r1 = c1134r2;
                                        i56 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i49 = i14;
                                        i11 = 0;
                                        obj2 = obj4;
                                        i4 = i50;
                                        if (i4 == i3) {
                                        }
                                        if (this.f) {
                                            p0 = c1134r1.d;
                                            P0 p2 = P0.b;
                                            int i66 = Q1.d;
                                            if (p0 != P0.b) {
                                                I1 i67 = this.e;
                                                abstractC1122o2 = this.j;
                                                int i68 = C1139s0.b;
                                                c1066d1B = p0.b(i67, i56);
                                                if (c1066d1B == null) {
                                                    i2 = i2;
                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                } else {
                                                    AbstractC1056b1 abstractC1056b2 = (AbstractC1056b1) obj2;
                                                    abstractC1056b2.J();
                                                    i2 = i2;
                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b2, c1066d1B, abstractC1122o2, c1134r0);
                                                }
                                            } else {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                        iO = i13;
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        obj4 = obj2;
                                        i51 = i56;
                                        i47 = i47;
                                        i53 = 1;
                                        i54 = 2;
                                        i50 = i4 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i46 = i11;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    i51 = i56;
                                    c1134r2 = c1134r0;
                                    i48 = iF;
                                    i16 = i63;
                                    i17 = 0;
                                    bArr2 = bArr;
                                    i14 = i49;
                                    i15 = i52;
                                    if (i58 == 0) {
                                        i49 = i14 | i61;
                                        iM = C1139s0.m(bArr2, i16, c1134r2);
                                        unsafe5.putLong(obj4, j, c1134r2.b);
                                        obj4 = obj4;
                                        unsafe5 = unsafe5;
                                        int i69 = i48;
                                        i46 = i17;
                                        iO = iM;
                                        i48 = i69;
                                        bArr7 = bArr2;
                                        c1134r9 = c1134r2;
                                        i51 = i51;
                                        i52 = i15;
                                    }
                                    Object obj7 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj7;
                                    unsafe2 = unsafe3;
                                    i10 = i16;
                                    c1134r1 = c1134r2;
                                    i56 = i51;
                                    i48 = i48;
                                    i52 = i15;
                                    i49 = i14;
                                    i11 = 0;
                                    obj2 = obj4;
                                    i4 = i50;
                                    if (i4 == i3) {
                                    }
                                    if (this.f) {
                                        p0 = c1134r1.d;
                                        P0 p3 = P0.b;
                                        int i610 = Q1.d;
                                        if (p0 != P0.b) {
                                            I1 i611 = this.e;
                                            abstractC1122o2 = this.j;
                                            int i612 = C1139s0.b;
                                            c1066d1B = p0.b(i611, i56);
                                            if (c1066d1B == null) {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                            } else {
                                                AbstractC1056b1 abstractC1056b3 = (AbstractC1056b1) obj2;
                                                abstractC1056b3.J();
                                                i2 = i2;
                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b3, c1066d1B, abstractC1122o2, c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                    } else {
                                        i2 = i2;
                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                    }
                                    iO = i13;
                                    bArr7 = bArr;
                                    c1134r9 = c1134r0;
                                    obj4 = obj2;
                                    i51 = i56;
                                    i47 = i47;
                                    i53 = 1;
                                    i54 = 2;
                                    i50 = i4 == true ? 1 : 0;
                                    unsafe5 = unsafe2;
                                    i46 = i11;
                                    break;
                                case 4:
                                case 11:
                                    i51 = i56;
                                    c1134r2 = c1134r0;
                                    i48 = iF;
                                    i16 = i63;
                                    i18 = 0;
                                    i14 = i49;
                                    i15 = i52;
                                    if (i58 == 0) {
                                        i49 = i14 | i61;
                                        iJ = C1139s0.j(bArr, i16, c1134r2);
                                        unsafe5.putInt(obj4, j, c1134r2.a);
                                        bArr7 = bArr;
                                        c1134r9 = c1134r2;
                                        i51 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i53 = 1;
                                        i54 = 2;
                                        i46 = i18;
                                        iO = iJ;
                                    } else {
                                        Object obj8 = obj4;
                                        unsafe3 = unsafe5;
                                        obj4 = obj8;
                                        unsafe2 = unsafe3;
                                        i10 = i16;
                                        c1134r1 = c1134r2;
                                        i56 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i49 = i14;
                                        i11 = 0;
                                        obj2 = obj4;
                                        i4 = i50;
                                        if (i4 == i3) {
                                        }
                                        if (this.f) {
                                            p0 = c1134r1.d;
                                            P0 p4 = P0.b;
                                            int i613 = Q1.d;
                                            if (p0 != P0.b) {
                                                I1 i614 = this.e;
                                                abstractC1122o2 = this.j;
                                                int i615 = C1139s0.b;
                                                c1066d1B = p0.b(i614, i56);
                                                if (c1066d1B == null) {
                                                    i2 = i2;
                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                } else {
                                                    AbstractC1056b1 abstractC1056b4 = (AbstractC1056b1) obj2;
                                                    abstractC1056b4.J();
                                                    i2 = i2;
                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b4, c1066d1B, abstractC1122o2, c1134r0);
                                                }
                                            } else {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                        iO = i13;
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        obj4 = obj2;
                                        i51 = i56;
                                        i47 = i47;
                                        i53 = 1;
                                        i54 = 2;
                                        i50 = i4 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i46 = i11;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    i12 = 1048575;
                                    i51 = i56;
                                    i48 = iF;
                                    i16 = i63;
                                    i17 = 0;
                                    Object obj9 = obj4;
                                    i14 = i49;
                                    i15 = i52;
                                    unsafe4 = unsafe5;
                                    if (i58 == i53) {
                                        iM = i16 + 8;
                                        i49 = i14 | i61;
                                        c1134r2 = c1134r0;
                                        obj4 = obj9;
                                        bArr2 = bArr;
                                        unsafe5 = unsafe4;
                                        unsafe5.putLong(obj4, j, C1139s0.q(bArr, i16));
                                        int i616 = i48;
                                        i46 = i17;
                                        iO = iM;
                                        i48 = i616;
                                        bArr7 = bArr2;
                                        c1134r9 = c1134r2;
                                        i51 = i51;
                                        i52 = i15;
                                    } else {
                                        c1134r2 = c1134r0;
                                        obj4 = obj9;
                                        unsafe3 = unsafe4;
                                        unsafe2 = unsafe3;
                                        i10 = i16;
                                        c1134r1 = c1134r2;
                                        i56 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i49 = i14;
                                        i11 = 0;
                                        obj2 = obj4;
                                        i4 = i50;
                                        if (i4 == i3) {
                                        }
                                        if (this.f) {
                                            p0 = c1134r1.d;
                                            P0 p9 = P0.b;
                                            int i617 = Q1.d;
                                            if (p0 != P0.b) {
                                                I1 i618 = this.e;
                                                abstractC1122o2 = this.j;
                                                int i619 = C1139s0.b;
                                                c1066d1B = p0.b(i618, i56);
                                                if (c1066d1B == null) {
                                                    i2 = i2;
                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                } else {
                                                    AbstractC1056b1 abstractC1056b5 = (AbstractC1056b1) obj2;
                                                    abstractC1056b5.J();
                                                    i2 = i2;
                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b5, c1066d1B, abstractC1122o2, c1134r0);
                                                }
                                            } else {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                        iO = i13;
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        obj4 = obj2;
                                        i51 = i56;
                                        i47 = i47;
                                        i53 = 1;
                                        i54 = 2;
                                        i50 = i4 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i46 = i11;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    i51 = i56;
                                    i48 = iF;
                                    i16 = i63;
                                    obj3 = obj4;
                                    i14 = i49;
                                    i15 = i52;
                                    c1134r3 = c1134r0;
                                    unsafe4 = unsafe5;
                                    if (i58 == 5) {
                                        i49 = i14 | i61;
                                        unsafe4.putInt(obj3, j, C1139s0.c(bArr, i16));
                                        i2 = i2;
                                        bArr7 = bArr;
                                        unsafe5 = unsafe4;
                                        i48 = i48;
                                        i47 = i47;
                                        i52 = i15;
                                        i54 = 2;
                                        i46 = 0;
                                        iO = i16 + 4;
                                        c1134r9 = c1134r3;
                                        obj4 = obj3;
                                        i51 = i51;
                                    } else {
                                        c1134r2 = c1134r3;
                                        obj4 = obj3;
                                        unsafe3 = unsafe4;
                                        unsafe2 = unsafe3;
                                        i10 = i16;
                                        c1134r1 = c1134r2;
                                        i56 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i49 = i14;
                                        i11 = 0;
                                        obj2 = obj4;
                                        i4 = i50;
                                        if (i4 == i3) {
                                        }
                                        if (this.f) {
                                            p0 = c1134r1.d;
                                            P0 p10 = P0.b;
                                            int i6110 = Q1.d;
                                            if (p0 != P0.b) {
                                                I1 i6111 = this.e;
                                                abstractC1122o2 = this.j;
                                                int i6112 = C1139s0.b;
                                                c1066d1B = p0.b(i6111, i56);
                                                if (c1066d1B == null) {
                                                    i2 = i2;
                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                } else {
                                                    AbstractC1056b1 abstractC1056b6 = (AbstractC1056b1) obj2;
                                                    abstractC1056b6.J();
                                                    i2 = i2;
                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b6, c1066d1B, abstractC1122o2, c1134r0);
                                                }
                                            } else {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                        iO = i13;
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        obj4 = obj2;
                                        i51 = i56;
                                        i47 = i47;
                                        i53 = 1;
                                        i54 = 2;
                                        i50 = i4 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i46 = i11;
                                    }
                                    break;
                                case 7:
                                    i51 = i56;
                                    i48 = iF;
                                    i16 = i63;
                                    i18 = 0;
                                    obj3 = obj4;
                                    i14 = i49;
                                    i15 = i52;
                                    c1134r3 = c1134r0;
                                    unsafe4 = unsafe5;
                                    bArr3 = bArr;
                                    if (i58 == 0) {
                                        i49 = i14 | i61;
                                        iJ = C1139s0.m(bArr3, i16, c1134r3);
                                        C1156v2.r(obj3, j, c1134r3.b != 0 ? i53 : 0);
                                        bArr7 = bArr3;
                                        c1134r9 = c1134r3;
                                        obj4 = obj3;
                                        i51 = i51;
                                        unsafe5 = unsafe4;
                                        i48 = i48;
                                        i52 = i15;
                                        i54 = 2;
                                        i46 = i18;
                                        iO = iJ;
                                    } else {
                                        c1134r2 = c1134r3;
                                        obj4 = obj3;
                                        unsafe3 = unsafe4;
                                        unsafe2 = unsafe3;
                                        i10 = i16;
                                        c1134r1 = c1134r2;
                                        i56 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i49 = i14;
                                        i11 = 0;
                                        obj2 = obj4;
                                        i4 = i50;
                                        if (i4 == i3) {
                                        }
                                        if (this.f) {
                                            p0 = c1134r1.d;
                                            P0 p11 = P0.b;
                                            int i6113 = Q1.d;
                                            if (p0 != P0.b) {
                                                I1 i6114 = this.e;
                                                abstractC1122o2 = this.j;
                                                int i6115 = C1139s0.b;
                                                c1066d1B = p0.b(i6114, i56);
                                                if (c1066d1B == null) {
                                                    i2 = i2;
                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                } else {
                                                    AbstractC1056b1 abstractC1056b7 = (AbstractC1056b1) obj2;
                                                    abstractC1056b7.J();
                                                    i2 = i2;
                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b7, c1066d1B, abstractC1122o2, c1134r0);
                                                }
                                            } else {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                        iO = i13;
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        obj4 = obj2;
                                        i51 = i56;
                                        i47 = i47;
                                        i53 = 1;
                                        i54 = 2;
                                        i50 = i4 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i46 = i11;
                                    }
                                    break;
                                case 8:
                                    i51 = i56;
                                    i48 = iF;
                                    i16 = i63;
                                    obj3 = obj4;
                                    c1134r3 = c1134r0;
                                    i14 = i49;
                                    i15 = i52;
                                    unsafe4 = unsafe5;
                                    bArr3 = bArr;
                                    if (i58 == i54) {
                                        if ((i59 & 536870912) != 0) {
                                            iJ = C1139s0.j(bArr3, i16, c1134r3);
                                            int i70 = c1134r3.a;
                                            if (i70 < 0) {
                                                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            int i71 = i14 | i61;
                                            if (i70 == 0) {
                                                c1134r3.c = "";
                                                i20 = i71;
                                                i18 = 0;
                                            } else {
                                                int length = bArr3.length;
                                                int i72 = B2.b;
                                                if ((iJ | i70 | ((length - iJ) - i70)) < 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iJ), Integer.valueOf(i70)));
                                                }
                                                int i73 = iJ + i70;
                                                char[] cArr = new char[i70];
                                                int i74 = 0;
                                                while (true) {
                                                    i19 = iJ;
                                                    if (iJ < i73) {
                                                        byte b = bArr3[i19];
                                                        if (C1166x2.d(b)) {
                                                            cArr[i74] = (char) b;
                                                            iJ = i19 + 1;
                                                            i74++;
                                                        }
                                                    }
                                                }
                                                while (true) {
                                                    int i75 = i19;
                                                    while (true) {
                                                        if (i75 < i73) {
                                                            int i76 = i75;
                                                            i75 = i76 + 1;
                                                            i71 = i71;
                                                            byte b2 = bArr3[i76];
                                                            if (C1166x2.d(b2)) {
                                                                int i77 = i74 + 1;
                                                                cArr[i74] = (char) b2;
                                                                while (true) {
                                                                    i74 = i77;
                                                                    if (i75 < i73) {
                                                                        byte b3 = bArr3[i75];
                                                                        if (C1166x2.d(b3)) {
                                                                            i75++;
                                                                            i77 = i74 + 1;
                                                                            cArr[i74] = (char) b3;
                                                                        }
                                                                    }
                                                                }
                                                                i71 = i71;
                                                            } else if (b2 >= -32) {
                                                                if (b2 >= -16) {
                                                                    i21 = i73;
                                                                    if (i75 >= i21 - 2) {
                                                                        throw new zzer("Protocol message had invalid UTF-8.");
                                                                    }
                                                                    char[] cArr2 = cArr;
                                                                    int i78 = i74;
                                                                    C1166x2.a(b2, bArr3[i75], bArr3[i76 + 2], bArr3[i76 + 3], cArr2, i78);
                                                                    i74 = i78 + 2;
                                                                    cArr = cArr2;
                                                                    i75 = i76 + 4;
                                                                } else {
                                                                    if (i75 >= i73 - 1) {
                                                                        throw new zzer("Protocol message had invalid UTF-8.");
                                                                    }
                                                                    i21 = i73;
                                                                    C1166x2.b(b2, bArr3[i75], bArr3[i76 + 2], cArr, i74);
                                                                    i74++;
                                                                    i75 = i76 + 3;
                                                                }
                                                                i73 = i21;
                                                            } else {
                                                                if (i75 >= i73) {
                                                                    throw new zzer("Protocol message had invalid UTF-8.");
                                                                }
                                                                i19 = i76 + 2;
                                                                C1166x2.c(b2, bArr3[i75], cArr, i74);
                                                                i71 = i71;
                                                                i74++;
                                                            }
                                                        } else {
                                                            i20 = i71;
                                                            i18 = 0;
                                                            c1134r3.c = new String(cArr, 0, i74);
                                                            iJ = i73;
                                                        }
                                                    }
                                                }
                                            }
                                            i49 = i20;
                                        } else {
                                            i18 = 0;
                                            iJ = C1139s0.h(bArr3, i16, c1134r3);
                                            i49 = i14 | i61;
                                        }
                                        unsafe4.putObject(obj3, j, c1134r3.c);
                                        bArr7 = bArr3;
                                        c1134r9 = c1134r3;
                                        obj4 = obj3;
                                        i51 = i51;
                                        unsafe5 = unsafe4;
                                        i48 = i48;
                                        i52 = i15;
                                        i54 = 2;
                                        i46 = i18;
                                        iO = iJ;
                                    } else {
                                        c1134r2 = c1134r3;
                                        obj4 = obj3;
                                        unsafe3 = unsafe4;
                                        unsafe2 = unsafe3;
                                        i10 = i16;
                                        c1134r1 = c1134r2;
                                        i56 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i49 = i14;
                                        i11 = 0;
                                        obj2 = obj4;
                                        i4 = i50;
                                        if (i4 == i3) {
                                        }
                                        if (this.f) {
                                            p0 = c1134r1.d;
                                            P0 p12 = P0.b;
                                            int i6116 = Q1.d;
                                            if (p0 != P0.b) {
                                                I1 i6117 = this.e;
                                                abstractC1122o2 = this.j;
                                                int i6118 = C1139s0.b;
                                                c1066d1B = p0.b(i6117, i56);
                                                if (c1066d1B == null) {
                                                    i2 = i2;
                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                } else {
                                                    AbstractC1056b1 abstractC1056b8 = (AbstractC1056b1) obj2;
                                                    abstractC1056b8.J();
                                                    i2 = i2;
                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b8, c1066d1B, abstractC1122o2, c1134r0);
                                                }
                                            } else {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                        iO = i13;
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        obj4 = obj2;
                                        i51 = i56;
                                        i47 = i47;
                                        i53 = 1;
                                        i54 = 2;
                                        i50 = i4 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i46 = i11;
                                    }
                                    break;
                                case 9:
                                    Object obj10 = obj4;
                                    Unsafe unsafe6 = unsafe5;
                                    i48 = iF;
                                    i14 = i49;
                                    i15 = i52;
                                    int i79 = i54;
                                    i51 = i56;
                                    if (i58 == i79) {
                                        Object objM = this.M(obj10, i48);
                                        InterfaceC1057b2 interfaceC1057b2K = this.K(i48);
                                        i50 = i50 == true ? 1 : 0;
                                        c1134r9 = c1134r0;
                                        iO = C1139s0.o(objM, interfaceC1057b2K, bArr, i63, i2, c1134r9);
                                        this.o(obj10, i48, objM);
                                        bArr7 = bArr;
                                        obj4 = obj10;
                                        i51 = i51;
                                        i54 = i79;
                                        unsafe5 = unsafe6;
                                        i52 = i15;
                                        i49 = i14 | i61;
                                        i48 = i48;
                                        i46 = 0;
                                    } else {
                                        i50 = i50 == true ? 1 : 0;
                                        i16 = i63;
                                        c1134r2 = c1134r0;
                                        obj4 = obj10;
                                        unsafe3 = unsafe6;
                                        i12 = 1048575;
                                        unsafe2 = unsafe3;
                                        i10 = i16;
                                        c1134r1 = c1134r2;
                                        i56 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i49 = i14;
                                        i11 = 0;
                                        obj2 = obj4;
                                        i4 = i50;
                                        if (i4 == i3) {
                                        }
                                        if (this.f) {
                                            p0 = c1134r1.d;
                                            P0 p13 = P0.b;
                                            int i6119 = Q1.d;
                                            if (p0 != P0.b) {
                                                I1 i61110 = this.e;
                                                abstractC1122o2 = this.j;
                                                int i61111 = C1139s0.b;
                                                c1066d1B = p0.b(i61110, i56);
                                                if (c1066d1B == null) {
                                                    i2 = i2;
                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                } else {
                                                    AbstractC1056b1 abstractC1056b9 = (AbstractC1056b1) obj2;
                                                    abstractC1056b9.J();
                                                    i2 = i2;
                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b9, c1066d1B, abstractC1122o2, c1134r0);
                                                }
                                            } else {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                        iO = i13;
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        obj4 = obj2;
                                        i51 = i56;
                                        i47 = i47;
                                        i53 = 1;
                                        i54 = 2;
                                        i50 = i4 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i46 = i11;
                                    }
                                    break;
                                case 10:
                                    Object obj11 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj11;
                                    i48 = iF;
                                    i22 = i50 == true ? 1 : 0;
                                    i51 = i56;
                                    i23 = i63;
                                    c1134r9 = c1134r0;
                                    i14 = i49;
                                    i15 = i52;
                                    int i80 = i54;
                                    if (i58 == i80) {
                                        int iA = C1139s0.a(bArr, i23, c1134r9);
                                        unsafe3.putObject(obj4, j, c1134r9.c);
                                        obj4 = obj4;
                                        unsafe5 = unsafe3;
                                        i50 = i22 == true ? 1 : 0;
                                        bArr7 = bArr;
                                        i54 = i80;
                                        i52 = i15;
                                        iO = iA;
                                        c1134r9 = c1134r9;
                                        i49 = i14 | i61;
                                        i51 = i51;
                                        i48 = i48;
                                        i46 = 0;
                                    } else {
                                        i50 = i22;
                                        i16 = i23;
                                        c1134r2 = c1134r9;
                                        i12 = 1048575;
                                        unsafe2 = unsafe3;
                                        i10 = i16;
                                        c1134r1 = c1134r2;
                                        i56 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i49 = i14;
                                        i11 = 0;
                                        obj2 = obj4;
                                        i4 = i50;
                                        if (i4 == i3) {
                                        }
                                        if (this.f) {
                                            p0 = c1134r1.d;
                                            P0 p14 = P0.b;
                                            int i61112 = Q1.d;
                                            if (p0 != P0.b) {
                                                I1 i61113 = this.e;
                                                abstractC1122o2 = this.j;
                                                int i61114 = C1139s0.b;
                                                c1066d1B = p0.b(i61113, i56);
                                                if (c1066d1B == null) {
                                                    i2 = i2;
                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                } else {
                                                    AbstractC1056b1 abstractC1056b10 = (AbstractC1056b1) obj2;
                                                    abstractC1056b10.J();
                                                    i2 = i2;
                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b10, c1066d1B, abstractC1122o2, c1134r0);
                                                }
                                            } else {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                        iO = i13;
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        obj4 = obj2;
                                        i51 = i56;
                                        i47 = i47;
                                        i53 = 1;
                                        i54 = 2;
                                        i50 = i4 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i46 = i11;
                                    }
                                    break;
                                case 12:
                                    Object obj12 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj12;
                                    bArr7 = bArr;
                                    i48 = iF;
                                    i22 = i50 == true ? 1 : 0;
                                    i51 = i56;
                                    i23 = i63;
                                    c1134r9 = c1134r0;
                                    if (i58 == 0) {
                                        int iJ7 = C1139s0.j(bArr7, i23, c1134r9);
                                        int i81 = c1134r9.a;
                                        iO = iJ7;
                                        InterfaceC1091i1 interfaceC1091i1J = this.J(i48);
                                        if ((i59 & Integer.MIN_VALUE) == 0 || interfaceC1091i1J == null || interfaceC1091i1J.l(i81)) {
                                            int i82 = i52;
                                            i49 |= i61;
                                            unsafe3.putInt(obj4, j, i81);
                                            unsafe5 = unsafe3;
                                            i52 = i82;
                                        } else {
                                            z(obj4).j(i22 == true ? 1 : 0, Long.valueOf(i81));
                                            unsafe5 = unsafe3;
                                            i52 = i52;
                                            i49 = i49;
                                        }
                                        i46 = 0;
                                        i50 = i22 == true ? 1 : 0;
                                    } else {
                                        i14 = i49;
                                        i15 = i52;
                                        i50 = i22;
                                        i16 = i23;
                                        c1134r2 = c1134r9;
                                        i12 = 1048575;
                                        unsafe2 = unsafe3;
                                        i10 = i16;
                                        c1134r1 = c1134r2;
                                        i56 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i49 = i14;
                                        i11 = 0;
                                        obj2 = obj4;
                                        i4 = i50;
                                        if (i4 == i3) {
                                        }
                                        if (this.f) {
                                            p0 = c1134r1.d;
                                            P0 p15 = P0.b;
                                            int i61115 = Q1.d;
                                            if (p0 != P0.b) {
                                                I1 i61116 = this.e;
                                                abstractC1122o2 = this.j;
                                                int i61117 = C1139s0.b;
                                                c1066d1B = p0.b(i61116, i56);
                                                if (c1066d1B == null) {
                                                    i2 = i2;
                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                } else {
                                                    AbstractC1056b1 abstractC1056b11 = (AbstractC1056b1) obj2;
                                                    abstractC1056b11.J();
                                                    i2 = i2;
                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b11, c1066d1B, abstractC1122o2, c1134r0);
                                                }
                                            } else {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                        iO = i13;
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        obj4 = obj2;
                                        i51 = i56;
                                        i47 = i47;
                                        i53 = 1;
                                        i54 = 2;
                                        i50 = i4 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i46 = i11;
                                    }
                                    break;
                                case 15:
                                    Object obj13 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj13;
                                    bArr4 = bArr;
                                    i48 = iF;
                                    i51 = i56;
                                    c1134r4 = c1134r0;
                                    if (i58 == 0) {
                                        i49 |= i61;
                                        iJ2 = C1139s0.j(bArr4, i63, c1134r4);
                                        unsafe3.putInt(obj4, j, H0.a(c1134r4.a));
                                        obj4 = obj4;
                                        unsafe5 = unsafe3;
                                        i50 = i50 == true ? 1 : 0;
                                        bArr7 = bArr4;
                                        c1134r9 = c1134r4;
                                        iO = iJ2;
                                        i51 = i51;
                                        i48 = i48;
                                        i47 = i47;
                                        i46 = 0;
                                    } else {
                                        i12 = 1048575;
                                        i50 = i50 == true ? 1 : 0;
                                        c1134r2 = c1134r4;
                                        i14 = i49;
                                        i15 = i52;
                                        i16 = i63;
                                        unsafe2 = unsafe3;
                                        i10 = i16;
                                        c1134r1 = c1134r2;
                                        i56 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i49 = i14;
                                        i11 = 0;
                                        obj2 = obj4;
                                        i4 = i50;
                                        if (i4 == i3) {
                                        }
                                        if (this.f) {
                                            p0 = c1134r1.d;
                                            P0 p16 = P0.b;
                                            int i61118 = Q1.d;
                                            if (p0 != P0.b) {
                                                I1 i61119 = this.e;
                                                abstractC1122o2 = this.j;
                                                int i611110 = C1139s0.b;
                                                c1066d1B = p0.b(i61119, i56);
                                                if (c1066d1B == null) {
                                                    i2 = i2;
                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                } else {
                                                    AbstractC1056b1 abstractC1056b12 = (AbstractC1056b1) obj2;
                                                    abstractC1056b12.J();
                                                    i2 = i2;
                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b12, c1066d1B, abstractC1122o2, c1134r0);
                                                }
                                            } else {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                        iO = i13;
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        obj4 = obj2;
                                        i51 = i56;
                                        i47 = i47;
                                        i53 = 1;
                                        i54 = 2;
                                        i50 = i4 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i46 = i11;
                                    }
                                    break;
                                case 16:
                                    bArr4 = bArr;
                                    i48 = iF;
                                    i51 = i56;
                                    c1134r4 = c1134r0;
                                    if (i58 == 0) {
                                        i49 |= i61;
                                        iJ2 = C1139s0.m(bArr4, i63, c1134r4);
                                        unsafe5.putLong(obj4, j, H0.b(c1134r4.b));
                                        obj4 = obj4;
                                        unsafe5 = unsafe5;
                                        bArr7 = bArr4;
                                        c1134r9 = c1134r4;
                                        iO = iJ2;
                                        i51 = i51;
                                        i48 = i48;
                                        i47 = i47;
                                        i46 = 0;
                                    } else {
                                        Object obj14 = obj4;
                                        unsafe3 = unsafe5;
                                        obj4 = obj14;
                                        i16 = i63;
                                        c1134r2 = c1134r4;
                                        i14 = i49;
                                        i15 = i52;
                                        i12 = 1048575;
                                        unsafe2 = unsafe3;
                                        i10 = i16;
                                        c1134r1 = c1134r2;
                                        i56 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i49 = i14;
                                        i11 = 0;
                                        obj2 = obj4;
                                        i4 = i50;
                                        if (i4 == i3) {
                                        }
                                        if (this.f) {
                                            p0 = c1134r1.d;
                                            P0 p17 = P0.b;
                                            int i611111 = Q1.d;
                                            if (p0 != P0.b) {
                                                I1 i611112 = this.e;
                                                abstractC1122o2 = this.j;
                                                int i611113 = C1139s0.b;
                                                c1066d1B = p0.b(i611112, i56);
                                                if (c1066d1B == null) {
                                                    i2 = i2;
                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                } else {
                                                    AbstractC1056b1 abstractC1056b13 = (AbstractC1056b1) obj2;
                                                    abstractC1056b13.J();
                                                    i2 = i2;
                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b13, c1066d1B, abstractC1122o2, c1134r0);
                                                }
                                            } else {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                        iO = i13;
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        obj4 = obj2;
                                        i51 = i56;
                                        i47 = i47;
                                        i53 = 1;
                                        i54 = 2;
                                        i50 = i4 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i46 = i11;
                                    }
                                    break;
                                default:
                                    if (i58 == 3) {
                                        i49 |= i61;
                                        Object objM2 = this.M(obj4, iF);
                                        int i83 = iF;
                                        int iN = C1139s0.n(objM2, this.K(iF), bArr, i63, i2, (i56 << 3) | 4, c1134r0);
                                        this.o(obj4, i83, objM2);
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        i51 = i56;
                                        i48 = i83;
                                        i47 = i47;
                                        i46 = 0;
                                        iO = iN;
                                        i2 = i2;
                                    } else {
                                        i48 = iF;
                                        i51 = i56;
                                        Object obj15 = obj4;
                                        unsafe3 = unsafe5;
                                        obj4 = obj15;
                                        c1134r2 = c1134r0;
                                        i14 = i49;
                                        i15 = i52;
                                        i12 = 1048575;
                                        i16 = i63;
                                        unsafe2 = unsafe3;
                                        i10 = i16;
                                        c1134r1 = c1134r2;
                                        i56 = i51;
                                        i48 = i48;
                                        i52 = i15;
                                        i49 = i14;
                                        i11 = 0;
                                        obj2 = obj4;
                                        i4 = i50;
                                        if (i4 == i3) {
                                        }
                                        if (this.f) {
                                            p0 = c1134r1.d;
                                            P0 p18 = P0.b;
                                            int i611114 = Q1.d;
                                            if (p0 != P0.b) {
                                                I1 i611115 = this.e;
                                                abstractC1122o2 = this.j;
                                                int i611116 = C1139s0.b;
                                                c1066d1B = p0.b(i611115, i56);
                                                if (c1066d1B == null) {
                                                    i2 = i2;
                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                } else {
                                                    AbstractC1056b1 abstractC1056b14 = (AbstractC1056b1) obj2;
                                                    abstractC1056b14.J();
                                                    i2 = i2;
                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b14, c1066d1B, abstractC1122o2, c1134r0);
                                                }
                                            } else {
                                                i2 = i2;
                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                            }
                                        } else {
                                            i2 = i2;
                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                        }
                                        iO = i13;
                                        bArr7 = bArr;
                                        c1134r9 = c1134r0;
                                        obj4 = obj2;
                                        i51 = i56;
                                        i47 = i47;
                                        i53 = 1;
                                        i54 = 2;
                                        i50 = i4 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i46 = i11;
                                    }
                                    break;
                            }
                        } else {
                            Object obj16 = obj4;
                            Unsafe unsafe7 = unsafe5;
                            int i84 = iK;
                            i56 = i56;
                            i11 = 0;
                            i12 = 1048575;
                            int i85 = iF;
                            if (iG3 != 27) {
                                unsafe2 = unsafe7;
                                if (iG3 <= 49) {
                                    long j2 = i59;
                                    Unsafe unsafe8 = m;
                                    InterfaceC1106l1 interfaceC1106l1F = (InterfaceC1106l1) unsafe8.getObject(obj16, j);
                                    if (!interfaceC1106l1F.c()) {
                                        int size = interfaceC1106l1F.size();
                                        interfaceC1106l1F = interfaceC1106l1F.f(size != 0 ? size + size : 10);
                                        unsafe8.putObject(obj16, j, interfaceC1106l1F);
                                    }
                                    InterfaceC1106l1 interfaceC1106l1 = interfaceC1106l1F;
                                    switch (iG3) {
                                        case 18:
                                        case 35:
                                            bArr6 = bArr;
                                            i28 = i2;
                                            i24 = i52;
                                            i29 = i50 == true ? 1 : 0;
                                            i30 = i84;
                                            i56 = i56;
                                            i27 = i49;
                                            c1134r5 = c1134r0;
                                            if (i58 == 2) {
                                                int i86 = C1139s0.b;
                                                M0 m0 = (M0) interfaceC1106l1;
                                                iJ3 = C1139s0.j(bArr6, i30, c1134r5);
                                                int i87 = c1134r5.a + iJ3;
                                                while (iJ3 < i87) {
                                                    m0.g(Double.longBitsToDouble(C1139s0.q(bArr6, iJ3)));
                                                    iJ3 += 8;
                                                }
                                                if (iJ3 != i87) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iG = iJ3;
                                            } else if (i58 == 1) {
                                                iG = i30 + 8;
                                                int i88 = C1139s0.b;
                                                M0 m1 = (M0) interfaceC1106l1;
                                                m1.g(Double.longBitsToDouble(C1139s0.q(bArr6, i30)));
                                                while (iG < i28) {
                                                    int iJ8 = C1139s0.j(bArr6, iG, c1134r5);
                                                    if (i29 == c1134r5.a) {
                                                        m1.g(Double.longBitsToDouble(C1139s0.q(bArr6, iJ8)));
                                                        iG = iJ8 + 8;
                                                    }
                                                }
                                            } else {
                                                iG = i30;
                                            }
                                            if (iG != i30) {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                int i89 = i56;
                                                i50 = i29;
                                                i51 = i89;
                                                bArr7 = bArr6;
                                                i2 = i28;
                                                c1134r9 = c1134r5;
                                                i48 = i85;
                                                i47 = i47;
                                                i46 = 0;
                                                i52 = i24;
                                                i49 = i27;
                                                i53 = 1;
                                                i54 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i10 = iG;
                                                i4 = i29;
                                                c1134r1 = c1134r5;
                                                i48 = i85;
                                                i56 = i56;
                                                i52 = i24;
                                                i49 = i27;
                                            }
                                            break;
                                        case 19:
                                        case 36:
                                            bArr6 = bArr;
                                            i28 = i2;
                                            i24 = i52;
                                            i29 = i50 == true ? 1 : 0;
                                            i30 = i84;
                                            i56 = i56;
                                            i27 = i49;
                                            c1134r5 = c1134r0;
                                            if (i58 == 2) {
                                                int i90 = C1139s0.b;
                                                W0 w0 = (W0) interfaceC1106l1;
                                                iJ3 = C1139s0.j(bArr6, i30, c1134r5);
                                                int i91 = c1134r5.a + iJ3;
                                                while (iJ3 < i91) {
                                                    w0.A(Float.intBitsToFloat(C1139s0.c(bArr6, iJ3)));
                                                    iJ3 += 4;
                                                }
                                                if (iJ3 != i91) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iG = iJ3;
                                            } else if (i58 == 5) {
                                                iG = i30 + 4;
                                                int i92 = C1139s0.b;
                                                W0 w1 = (W0) interfaceC1106l1;
                                                w1.A(Float.intBitsToFloat(C1139s0.c(bArr6, i30)));
                                                while (iG < i28) {
                                                    int iJ9 = C1139s0.j(bArr6, iG, c1134r5);
                                                    if (i29 == c1134r5.a) {
                                                        w1.A(Float.intBitsToFloat(C1139s0.c(bArr6, iJ9)));
                                                        iG = iJ9 + 4;
                                                    }
                                                }
                                            } else {
                                                iG = i30;
                                            }
                                            if (iG != i30) {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                int i810 = i56;
                                                i50 = i29;
                                                i51 = i810;
                                                bArr7 = bArr6;
                                                i2 = i28;
                                                c1134r9 = c1134r5;
                                                i48 = i85;
                                                i47 = i47;
                                                i46 = 0;
                                                i52 = i24;
                                                i49 = i27;
                                                i53 = 1;
                                                i54 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i10 = iG;
                                                i4 = i29;
                                                c1134r1 = c1134r5;
                                                i48 = i85;
                                                i56 = i56;
                                                i52 = i24;
                                                i49 = i27;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            bArr6 = bArr;
                                            i28 = i2;
                                            i24 = i52;
                                            i29 = i50 == true ? 1 : 0;
                                            i30 = i84;
                                            i56 = i56;
                                            i27 = i49;
                                            c1134r5 = c1134r0;
                                            if (i58 == 2) {
                                                int i93 = C1139s0.b;
                                                C1165x1 c1165x1 = (C1165x1) interfaceC1106l1;
                                                iJ3 = C1139s0.j(bArr6, i30, c1134r5);
                                                int i94 = c1134r5.a + iJ3;
                                                while (iJ3 < i94) {
                                                    iJ3 = C1139s0.m(bArr6, iJ3, c1134r5);
                                                    c1165x1.g(c1134r5.b);
                                                }
                                                if (iJ3 != i94) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iG = iJ3;
                                            } else if (i58 == 0) {
                                                int i95 = C1139s0.b;
                                                C1165x1 c1165x2 = (C1165x1) interfaceC1106l1;
                                                int iM3 = C1139s0.m(bArr6, i30, c1134r5);
                                                c1165x2.g(c1134r5.b);
                                                while (iM3 < i28) {
                                                    int iJ10 = C1139s0.j(bArr6, iM3, c1134r5);
                                                    if (i29 == c1134r5.a) {
                                                        iM3 = C1139s0.m(bArr6, iJ10, c1134r5);
                                                        c1165x2.g(c1134r5.b);
                                                    } else {
                                                        iG = iM3;
                                                    }
                                                }
                                                iG = iM3;
                                            } else {
                                                iG = i30;
                                            }
                                            if (iG != i30) {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                int i811 = i56;
                                                i50 = i29;
                                                i51 = i811;
                                                bArr7 = bArr6;
                                                i2 = i28;
                                                c1134r9 = c1134r5;
                                                i48 = i85;
                                                i47 = i47;
                                                i46 = 0;
                                                i52 = i24;
                                                i49 = i27;
                                                i53 = 1;
                                                i54 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i10 = iG;
                                                i4 = i29;
                                                c1134r1 = c1134r5;
                                                i48 = i85;
                                                i56 = i56;
                                                i52 = i24;
                                                i49 = i27;
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            bArr6 = bArr;
                                            i31 = i2;
                                            i24 = i52;
                                            i32 = i50 == true ? 1 : 0;
                                            i33 = i84;
                                            i56 = i56;
                                            i27 = i49;
                                            c1134r6 = c1134r0;
                                            if (i58 == 2) {
                                                iG = C1139s0.g(bArr6, i33, interfaceC1106l1, c1134r6);
                                                i30 = i33;
                                                i28 = i31;
                                                c1134r5 = c1134r6;
                                                i29 = i32;
                                            } else if (i58 == 0) {
                                                int iL = C1139s0.l(i32 == true ? 1 : 0, bArr6, i33, i31, interfaceC1106l1, c1134r6);
                                                i29 = i32 == true ? 1 : 0;
                                                i30 = i33;
                                                i28 = i31;
                                                c1134r5 = c1134r6;
                                                iG = iL;
                                            } else {
                                                i30 = i33;
                                                i28 = i31;
                                                c1134r5 = c1134r6;
                                                i29 = i32;
                                                iG = i30;
                                            }
                                            if (iG != i30) {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                int i812 = i56;
                                                i50 = i29;
                                                i51 = i812;
                                                bArr7 = bArr6;
                                                i2 = i28;
                                                c1134r9 = c1134r5;
                                                i48 = i85;
                                                i47 = i47;
                                                i46 = 0;
                                                i52 = i24;
                                                i49 = i27;
                                                i53 = 1;
                                                i54 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i10 = iG;
                                                i4 = i29;
                                                c1134r1 = c1134r5;
                                                i48 = i85;
                                                i56 = i56;
                                                i52 = i24;
                                                i49 = i27;
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            bArr6 = bArr;
                                            i31 = i2;
                                            i24 = i52;
                                            i32 = i50 == true ? 1 : 0;
                                            i33 = i84;
                                            i56 = i56;
                                            i27 = i49;
                                            c1134r6 = c1134r0;
                                            if (i58 != 2) {
                                                if (i58 == 1) {
                                                    i34 = i33 + 8;
                                                    int i96 = C1139s0.b;
                                                    C1165x1 c1165x3 = (C1165x1) interfaceC1106l1;
                                                    c1165x3.g(C1139s0.q(bArr6, i33));
                                                    while (i34 < i31) {
                                                        int iJ11 = C1139s0.j(bArr6, i34, c1134r6);
                                                        if (i32 != c1134r6.a) {
                                                            i30 = i33;
                                                            i28 = i31;
                                                            iG = i34;
                                                            c1134r5 = c1134r6;
                                                            i29 = i32;
                                                            if (iG != i30) {
                                                                i85 = i85;
                                                                bArr6 = bArr6;
                                                                int i813 = i56;
                                                                i50 = i29;
                                                                i51 = i813;
                                                                bArr7 = bArr6;
                                                                i2 = i28;
                                                                c1134r9 = c1134r5;
                                                                i48 = i85;
                                                                i47 = i47;
                                                                i46 = 0;
                                                                i52 = i24;
                                                                i49 = i27;
                                                                i53 = 1;
                                                                i54 = 2;
                                                                obj4 = obj;
                                                                iO = iG;
                                                                unsafe5 = unsafe2;
                                                            } else {
                                                                i85 = i85;
                                                                bArr6 = bArr6;
                                                                obj2 = obj;
                                                                i10 = iG;
                                                                i4 = i29;
                                                                c1134r1 = c1134r5;
                                                                i48 = i85;
                                                                i56 = i56;
                                                                i52 = i24;
                                                                i49 = i27;
                                                            }
                                                        } else {
                                                            c1165x3.g(C1139s0.q(bArr6, iJ11));
                                                            i34 = iJ11 + 8;
                                                        }
                                                        break;
                                                    }
                                                    i30 = i33;
                                                    i28 = i31;
                                                    iG = i34;
                                                    c1134r5 = c1134r6;
                                                    i29 = i32;
                                                    if (iG != i30) {
                                                        i85 = i85;
                                                        bArr6 = bArr6;
                                                        int i814 = i56;
                                                        i50 = i29;
                                                        i51 = i814;
                                                        bArr7 = bArr6;
                                                        i2 = i28;
                                                        c1134r9 = c1134r5;
                                                        i48 = i85;
                                                        i47 = i47;
                                                        i46 = 0;
                                                        i52 = i24;
                                                        i49 = i27;
                                                        i53 = 1;
                                                        i54 = 2;
                                                        obj4 = obj;
                                                        iO = iG;
                                                        unsafe5 = unsafe2;
                                                    } else {
                                                        i85 = i85;
                                                        bArr6 = bArr6;
                                                        obj2 = obj;
                                                        i10 = iG;
                                                        i4 = i29;
                                                        c1134r1 = c1134r5;
                                                        i48 = i85;
                                                        i56 = i56;
                                                        i52 = i24;
                                                        i49 = i27;
                                                    }
                                                }
                                                i30 = i33;
                                                i28 = i31;
                                                c1134r5 = c1134r6;
                                                i29 = i32;
                                                iG = i30;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i815 = i56;
                                                    i50 = i29;
                                                    i51 = i815;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                                break;
                                            } else {
                                                int i97 = C1139s0.b;
                                                C1165x1 c1165x4 = (C1165x1) interfaceC1106l1;
                                                iJ4 = C1139s0.j(bArr6, i33, c1134r6);
                                                int i98 = c1134r6.a + iJ4;
                                                while (iJ4 < i98) {
                                                    c1165x4.g(C1139s0.q(bArr6, iJ4));
                                                    iJ4 += 8;
                                                }
                                                if (iJ4 != i98) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i30 = i33;
                                                iG = iJ4;
                                                c1134r5 = c1134r6;
                                                i28 = i31;
                                                i29 = i32;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i816 = i56;
                                                    i50 = i29;
                                                    i51 = i816;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            bArr6 = bArr;
                                            i31 = i2;
                                            i24 = i52;
                                            i32 = i50 == true ? 1 : 0;
                                            i33 = i84;
                                            i56 = i56;
                                            i27 = i49;
                                            c1134r6 = c1134r0;
                                            if (i58 != 2) {
                                                if (i58 == 5) {
                                                    i34 = i33 + 4;
                                                    int i99 = C1139s0.b;
                                                    C1076f1 c1076f1 = (C1076f1) interfaceC1106l1;
                                                    c1076f1.h(C1139s0.c(bArr6, i33));
                                                    while (i34 < i31) {
                                                        int iJ12 = C1139s0.j(bArr6, i34, c1134r6);
                                                        if (i32 != c1134r6.a) {
                                                            i30 = i33;
                                                            i28 = i31;
                                                            iG = i34;
                                                            c1134r5 = c1134r6;
                                                            i29 = i32;
                                                            if (iG != i30) {
                                                                i85 = i85;
                                                                bArr6 = bArr6;
                                                                int i817 = i56;
                                                                i50 = i29;
                                                                i51 = i817;
                                                                bArr7 = bArr6;
                                                                i2 = i28;
                                                                c1134r9 = c1134r5;
                                                                i48 = i85;
                                                                i47 = i47;
                                                                i46 = 0;
                                                                i52 = i24;
                                                                i49 = i27;
                                                                i53 = 1;
                                                                i54 = 2;
                                                                obj4 = obj;
                                                                iO = iG;
                                                                unsafe5 = unsafe2;
                                                            } else {
                                                                i85 = i85;
                                                                bArr6 = bArr6;
                                                                obj2 = obj;
                                                                i10 = iG;
                                                                i4 = i29;
                                                                c1134r1 = c1134r5;
                                                                i48 = i85;
                                                                i56 = i56;
                                                                i52 = i24;
                                                                i49 = i27;
                                                            }
                                                        } else {
                                                            c1076f1.h(C1139s0.c(bArr6, iJ12));
                                                            i34 = iJ12 + 4;
                                                        }
                                                        break;
                                                    }
                                                    i30 = i33;
                                                    i28 = i31;
                                                    iG = i34;
                                                    c1134r5 = c1134r6;
                                                    i29 = i32;
                                                    if (iG != i30) {
                                                        i85 = i85;
                                                        bArr6 = bArr6;
                                                        int i818 = i56;
                                                        i50 = i29;
                                                        i51 = i818;
                                                        bArr7 = bArr6;
                                                        i2 = i28;
                                                        c1134r9 = c1134r5;
                                                        i48 = i85;
                                                        i47 = i47;
                                                        i46 = 0;
                                                        i52 = i24;
                                                        i49 = i27;
                                                        i53 = 1;
                                                        i54 = 2;
                                                        obj4 = obj;
                                                        iO = iG;
                                                        unsafe5 = unsafe2;
                                                    } else {
                                                        i85 = i85;
                                                        bArr6 = bArr6;
                                                        obj2 = obj;
                                                        i10 = iG;
                                                        i4 = i29;
                                                        c1134r1 = c1134r5;
                                                        i48 = i85;
                                                        i56 = i56;
                                                        i52 = i24;
                                                        i49 = i27;
                                                    }
                                                }
                                                i30 = i33;
                                                i28 = i31;
                                                c1134r5 = c1134r6;
                                                i29 = i32;
                                                iG = i30;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i819 = i56;
                                                    i50 = i29;
                                                    i51 = i819;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                                break;
                                            } else {
                                                int i100 = C1139s0.b;
                                                C1076f1 c1076f2 = (C1076f1) interfaceC1106l1;
                                                iJ4 = C1139s0.j(bArr6, i33, c1134r6);
                                                int i101 = c1134r6.a + iJ4;
                                                while (iJ4 < i101) {
                                                    c1076f2.h(C1139s0.c(bArr6, iJ4));
                                                    iJ4 += 4;
                                                }
                                                if (iJ4 != i101) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i30 = i33;
                                                iG = iJ4;
                                                c1134r5 = c1134r6;
                                                i28 = i31;
                                                i29 = i32;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i8110 = i56;
                                                    i50 = i29;
                                                    i51 = i8110;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            bArr6 = bArr;
                                            i31 = i2;
                                            i24 = i52;
                                            i32 = i50 == true ? 1 : 0;
                                            i33 = i84;
                                            i56 = i56;
                                            i27 = i49;
                                            c1134r6 = c1134r0;
                                            if (i58 != 2) {
                                                if (i58 == 0) {
                                                    int i102 = C1139s0.b;
                                                    C1144t0 c1144t0 = (C1144t0) interfaceC1106l1;
                                                    int iM4 = C1139s0.m(bArr6, i33, c1134r6);
                                                    c1144t0.d(c1134r6.b != 0);
                                                    while (iM4 < i31) {
                                                        int iJ13 = C1139s0.j(bArr6, iM4, c1134r6);
                                                        if (i32 != c1134r6.a) {
                                                            i30 = i33;
                                                            i28 = i31;
                                                            iG = iM4;
                                                            c1134r5 = c1134r6;
                                                            i29 = i32;
                                                            if (iG != i30) {
                                                                i85 = i85;
                                                                bArr6 = bArr6;
                                                                int i8111 = i56;
                                                                i50 = i29;
                                                                i51 = i8111;
                                                                bArr7 = bArr6;
                                                                i2 = i28;
                                                                c1134r9 = c1134r5;
                                                                i48 = i85;
                                                                i47 = i47;
                                                                i46 = 0;
                                                                i52 = i24;
                                                                i49 = i27;
                                                                i53 = 1;
                                                                i54 = 2;
                                                                obj4 = obj;
                                                                iO = iG;
                                                                unsafe5 = unsafe2;
                                                            } else {
                                                                i85 = i85;
                                                                bArr6 = bArr6;
                                                                obj2 = obj;
                                                                i10 = iG;
                                                                i4 = i29;
                                                                c1134r1 = c1134r5;
                                                                i48 = i85;
                                                                i56 = i56;
                                                                i52 = i24;
                                                                i49 = i27;
                                                            }
                                                        } else {
                                                            iM4 = C1139s0.m(bArr6, iJ13, c1134r6);
                                                            c1144t0.d(c1134r6.b != 0);
                                                        }
                                                        break;
                                                    }
                                                    i30 = i33;
                                                    i28 = i31;
                                                    iG = iM4;
                                                    c1134r5 = c1134r6;
                                                    i29 = i32;
                                                    if (iG != i30) {
                                                        i85 = i85;
                                                        bArr6 = bArr6;
                                                        int i8112 = i56;
                                                        i50 = i29;
                                                        i51 = i8112;
                                                        bArr7 = bArr6;
                                                        i2 = i28;
                                                        c1134r9 = c1134r5;
                                                        i48 = i85;
                                                        i47 = i47;
                                                        i46 = 0;
                                                        i52 = i24;
                                                        i49 = i27;
                                                        i53 = 1;
                                                        i54 = 2;
                                                        obj4 = obj;
                                                        iO = iG;
                                                        unsafe5 = unsafe2;
                                                    } else {
                                                        i85 = i85;
                                                        bArr6 = bArr6;
                                                        obj2 = obj;
                                                        i10 = iG;
                                                        i4 = i29;
                                                        c1134r1 = c1134r5;
                                                        i48 = i85;
                                                        i56 = i56;
                                                        i52 = i24;
                                                        i49 = i27;
                                                    }
                                                }
                                                i30 = i33;
                                                i28 = i31;
                                                c1134r5 = c1134r6;
                                                i29 = i32;
                                                iG = i30;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i8113 = i56;
                                                    i50 = i29;
                                                    i51 = i8113;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                                break;
                                            } else {
                                                int i103 = C1139s0.b;
                                                C1144t0 c1144t1 = (C1144t0) interfaceC1106l1;
                                                iJ4 = C1139s0.j(bArr6, i33, c1134r6);
                                                int i104 = c1134r6.a + iJ4;
                                                while (iJ4 < i104) {
                                                    iJ4 = C1139s0.m(bArr6, iJ4, c1134r6);
                                                    c1144t1.d(c1134r6.b != 0);
                                                }
                                                if (iJ4 != i104) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i30 = i33;
                                                iG = iJ4;
                                                c1134r5 = c1134r6;
                                                i28 = i31;
                                                i29 = i32;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i8114 = i56;
                                                    i50 = i29;
                                                    i51 = i8114;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                            }
                                            break;
                                        case 26:
                                            bArr6 = bArr;
                                            i31 = i2;
                                            i24 = i52;
                                            i32 = i50 == true ? 1 : 0;
                                            i33 = i84;
                                            i27 = i49;
                                            c1134r6 = c1134r0;
                                            if (i58 == 2) {
                                                if ((j2 & 536870912) == 0) {
                                                    iG = C1139s0.j(bArr6, i33, c1134r6);
                                                    int i105 = c1134r6.a;
                                                    if (i105 < 0) {
                                                        throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i105 == 0) {
                                                        interfaceC1106l1.add("");
                                                    } else {
                                                        interfaceC1106l1.add(new String(bArr6, iG, i105, C1111m1.a));
                                                        iG += i105;
                                                    }
                                                    while (iG < i31) {
                                                        int iJ14 = C1139s0.j(bArr6, iG, c1134r6);
                                                        if (i32 == c1134r6.a) {
                                                            iG = C1139s0.j(bArr6, iJ14, c1134r6);
                                                            int i106 = c1134r6.a;
                                                            if (i106 < 0) {
                                                                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i106 == 0) {
                                                                interfaceC1106l1.add("");
                                                            } else {
                                                                interfaceC1106l1.add(new String(bArr6, iG, i106, C1111m1.a));
                                                                iG += i106;
                                                            }
                                                        } else {
                                                            i30 = i33;
                                                            i28 = i31;
                                                            i56 = i56;
                                                        }
                                                    }
                                                    i30 = i33;
                                                    i28 = i31;
                                                    i56 = i56;
                                                } else {
                                                    iG = C1139s0.j(bArr6, i33, c1134r6);
                                                    int i107 = c1134r6.a;
                                                    if (i107 < 0) {
                                                        throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i107 == 0) {
                                                        interfaceC1106l1.add("");
                                                    } else {
                                                        int i108 = iG + i107;
                                                        if (!B2.g(bArr6, iG, i108)) {
                                                            throw new zzer("Protocol message had invalid UTF-8.");
                                                        }
                                                        interfaceC1106l1.add(new String(bArr6, iG, i107, C1111m1.a));
                                                        iG = i108;
                                                    }
                                                    while (iG < i31) {
                                                        int iJ15 = C1139s0.j(bArr6, iG, c1134r6);
                                                        if (i32 == c1134r6.a) {
                                                            iG = C1139s0.j(bArr6, iJ15, c1134r6);
                                                            int i109 = c1134r6.a;
                                                            if (i109 < 0) {
                                                                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i109 == 0) {
                                                                interfaceC1106l1.add("");
                                                            } else {
                                                                int i110 = iG + i109;
                                                                if (!B2.g(bArr6, iG, i110)) {
                                                                    throw new zzer("Protocol message had invalid UTF-8.");
                                                                }
                                                                interfaceC1106l1.add(new String(bArr6, iG, i109, C1111m1.a));
                                                                iG = i110;
                                                            }
                                                        } else {
                                                            i30 = i33;
                                                            i28 = i31;
                                                        }
                                                    }
                                                    i30 = i33;
                                                    i28 = i31;
                                                }
                                                c1134r5 = c1134r6;
                                                i29 = i32;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i8115 = i56;
                                                    i50 = i29;
                                                    i51 = i8115;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                            } else {
                                                i56 = i56;
                                                i30 = i33;
                                                i28 = i31;
                                                c1134r5 = c1134r6;
                                                i29 = i32;
                                                iG = i30;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i8116 = i56;
                                                    i50 = i29;
                                                    i51 = i8116;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                            }
                                            break;
                                        case 27:
                                            bArr6 = bArr;
                                            c1134r7 = c1134r0;
                                            i24 = i52;
                                            i27 = i49;
                                            if (i58 == 2) {
                                                this = this;
                                                iG = C1139s0.f(this.K(i85), i50 == true ? 1 : 0, bArr6, i84, i2, interfaceC1106l1, c1134r7);
                                                i30 = i84;
                                                i29 = i50 == true ? 1 : 0;
                                                i56 = i56;
                                                c1134r5 = c1134r7;
                                                i28 = i2;
                                            } else {
                                                i85 = i85;
                                                i30 = i84;
                                                i28 = i2;
                                                i29 = i50 == true ? 1 : 0;
                                                c1134r5 = c1134r7;
                                                iG = i30;
                                            }
                                            if (iG != i30) {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                int i8117 = i56;
                                                i50 = i29;
                                                i51 = i8117;
                                                bArr7 = bArr6;
                                                i2 = i28;
                                                c1134r9 = c1134r5;
                                                i48 = i85;
                                                i47 = i47;
                                                i46 = 0;
                                                i52 = i24;
                                                i49 = i27;
                                                i53 = 1;
                                                i54 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i10 = iG;
                                                i4 = i29;
                                                c1134r1 = c1134r5;
                                                i48 = i85;
                                                i56 = i56;
                                                i52 = i24;
                                                i49 = i27;
                                            }
                                            break;
                                        case 28:
                                            bArr6 = bArr;
                                            c1134r7 = c1134r0;
                                            i24 = i52;
                                            i27 = i49;
                                            if (i58 == 2) {
                                                int iJ16 = C1139s0.j(bArr6, i84, c1134r7);
                                                int i111 = c1134r7.a;
                                                if (i111 < 0) {
                                                    throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i111 > bArr6.length - iJ16) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i111 == 0) {
                                                    interfaceC1106l1.add(D0.b);
                                                } else {
                                                    interfaceC1106l1.add(D0.z(bArr6, iJ16, i111));
                                                    iJ16 += i111;
                                                }
                                                while (iJ16 < i2) {
                                                    int iJ17 = C1139s0.j(bArr6, iJ16, c1134r7);
                                                    if (i50 != c1134r7.a) {
                                                        iG = iJ16;
                                                        i30 = i84;
                                                        i28 = i2;
                                                        i29 = i50 == true ? 1 : 0;
                                                        i85 = i85;
                                                        i56 = i56;
                                                        c1134r5 = c1134r7;
                                                        if (iG != i30) {
                                                            i85 = i85;
                                                            bArr6 = bArr6;
                                                            int i8118 = i56;
                                                            i50 = i29;
                                                            i51 = i8118;
                                                            bArr7 = bArr6;
                                                            i2 = i28;
                                                            c1134r9 = c1134r5;
                                                            i48 = i85;
                                                            i47 = i47;
                                                            i46 = 0;
                                                            i52 = i24;
                                                            i49 = i27;
                                                            i53 = 1;
                                                            i54 = 2;
                                                            obj4 = obj;
                                                            iO = iG;
                                                            unsafe5 = unsafe2;
                                                        } else {
                                                            i85 = i85;
                                                            bArr6 = bArr6;
                                                            obj2 = obj;
                                                            i10 = iG;
                                                            i4 = i29;
                                                            c1134r1 = c1134r5;
                                                            i48 = i85;
                                                            i56 = i56;
                                                            i52 = i24;
                                                            i49 = i27;
                                                        }
                                                        break;
                                                    } else {
                                                        iJ16 = C1139s0.j(bArr6, iJ17, c1134r7);
                                                        int i112 = c1134r7.a;
                                                        if (i112 < 0) {
                                                            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i112 > bArr6.length - iJ16) {
                                                            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i112 == 0) {
                                                            interfaceC1106l1.add(D0.b);
                                                        } else {
                                                            interfaceC1106l1.add(D0.z(bArr6, iJ16, i112));
                                                            iJ16 += i112;
                                                        }
                                                    }
                                                }
                                                iG = iJ16;
                                                i30 = i84;
                                                i28 = i2;
                                                i29 = i50 == true ? 1 : 0;
                                                i85 = i85;
                                                i56 = i56;
                                                c1134r5 = c1134r7;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i8119 = i56;
                                                    i50 = i29;
                                                    i51 = i8119;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                            } else {
                                                i30 = i84;
                                                i28 = i2;
                                                i29 = i50 == true ? 1 : 0;
                                                i85 = i85;
                                                c1134r5 = c1134r7;
                                                iG = i30;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i81110 = i56;
                                                    i50 = i29;
                                                    i51 = i81110;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            bArr6 = bArr;
                                            i35 = i2;
                                            c1134r7 = c1134r0;
                                            i24 = i52;
                                            i36 = i50 == true ? 1 : 0;
                                            i37 = i84;
                                            i27 = i49;
                                            if (i58 == 2) {
                                                iG2 = C1139s0.g(bArr6, i37, interfaceC1106l1, c1134r7);
                                                i39 = i36 == true ? 1 : 0;
                                                i38 = i37;
                                            } else if (i58 != 0) {
                                                this = this;
                                                i29 = i36;
                                                i30 = i37;
                                                i28 = i35;
                                                c1134r5 = c1134r7;
                                                iG = i30;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i81111 = i56;
                                                    i50 = i29;
                                                    i51 = i81111;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                            } else {
                                                i38 = i37;
                                                int iL2 = C1139s0.l(i36 == true ? 1 : 0, bArr6, i38, i35, interfaceC1106l1, c1134r7);
                                                i39 = i36 == true ? 1 : 0;
                                                iG2 = iL2;
                                            }
                                            InterfaceC1091i1 interfaceC1091i1J2 = this.J(i85);
                                            AbstractC1122o2 abstractC1122o3 = this.j;
                                            int i113 = C1067d2.b;
                                            if (interfaceC1091i1J2 == null) {
                                                i40 = iG2;
                                                i41 = i85;
                                            } else if (interfaceC1106l1 != null) {
                                                int size2 = interfaceC1106l1.size();
                                                i40 = iG2;
                                                Object objS = null;
                                                int i114 = 0;
                                                int i115 = 0;
                                                while (i114 < size2) {
                                                    Integer num = (Integer) interfaceC1106l1.get(i114);
                                                    int i116 = i85;
                                                    int iIntValue = num.intValue();
                                                    if (interfaceC1091i1J2.l(iIntValue)) {
                                                        if (i114 != i115) {
                                                            interfaceC1106l1.set(i115, num);
                                                        }
                                                        i115++;
                                                    } else {
                                                        objS = C1067d2.s(obj16, i56, iIntValue, objS, abstractC1122o3);
                                                    }
                                                    i114++;
                                                    i85 = i116;
                                                }
                                                i41 = i85;
                                                if (i115 != size2) {
                                                    interfaceC1106l1.subList(i115, size2).clear();
                                                }
                                            } else {
                                                i40 = iG2;
                                                i41 = i85;
                                                Iterator it = interfaceC1106l1.iterator();
                                                Object objS2 = null;
                                                while (it.hasNext()) {
                                                    int iIntValue2 = ((Integer) it.next()).intValue();
                                                    if (!interfaceC1091i1J2.l(iIntValue2)) {
                                                        objS2 = C1067d2.s(obj16, i56, iIntValue2, objS2, abstractC1122o3);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            iG = i40;
                                            i30 = i38;
                                            i28 = i35;
                                            i29 = i39;
                                            i85 = i41;
                                            i56 = i56;
                                            c1134r5 = c1134r7;
                                            if (iG != i30) {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                int i81112 = i56;
                                                i50 = i29;
                                                i51 = i81112;
                                                bArr7 = bArr6;
                                                i2 = i28;
                                                c1134r9 = c1134r5;
                                                i48 = i85;
                                                i47 = i47;
                                                i46 = 0;
                                                i52 = i24;
                                                i49 = i27;
                                                i53 = 1;
                                                i54 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i10 = iG;
                                                i4 = i29;
                                                c1134r1 = c1134r5;
                                                i48 = i85;
                                                i56 = i56;
                                                i52 = i24;
                                                i49 = i27;
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            bArr6 = bArr;
                                            i35 = i2;
                                            c1134r7 = c1134r0;
                                            i24 = i52;
                                            i36 = i50 == true ? 1 : 0;
                                            i37 = i84;
                                            i27 = i49;
                                            if (i58 != 2) {
                                                if (i58 == 0) {
                                                    int i117 = C1139s0.b;
                                                    C1076f1 c1076f3 = (C1076f1) interfaceC1106l1;
                                                    iG = C1139s0.j(bArr6, i37, c1134r7);
                                                    c1076f3.h(H0.a(c1134r7.a));
                                                    while (iG < i35) {
                                                        int iJ18 = C1139s0.j(bArr6, iG, c1134r7);
                                                        if (i36 == c1134r7.a) {
                                                            iG = C1139s0.j(bArr6, iJ18, c1134r7);
                                                            c1076f3.h(H0.a(c1134r7.a));
                                                        }
                                                    }
                                                }
                                                i29 = i36;
                                                i30 = i37;
                                                i28 = i35;
                                                c1134r5 = c1134r7;
                                                iG = i30;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i81113 = i56;
                                                    i50 = i29;
                                                    i51 = i81113;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                            } else {
                                                int i118 = C1139s0.b;
                                                C1076f1 c1076f4 = (C1076f1) interfaceC1106l1;
                                                iJ5 = C1139s0.j(bArr6, i37, c1134r7);
                                                int i119 = c1134r7.a + iJ5;
                                                while (iJ5 < i119) {
                                                    iJ5 = C1139s0.j(bArr6, iJ5, c1134r7);
                                                    c1076f4.h(H0.a(c1134r7.a));
                                                }
                                                if (iJ5 != i119) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iG = iJ5;
                                            }
                                            i29 = i36;
                                            i30 = i37;
                                            i28 = i35;
                                            c1134r5 = c1134r7;
                                            if (iG != i30) {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                int i81114 = i56;
                                                i50 = i29;
                                                i51 = i81114;
                                                bArr7 = bArr6;
                                                i2 = i28;
                                                c1134r9 = c1134r5;
                                                i48 = i85;
                                                i47 = i47;
                                                i46 = 0;
                                                i52 = i24;
                                                i49 = i27;
                                                i53 = 1;
                                                i54 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i10 = iG;
                                                i4 = i29;
                                                c1134r1 = c1134r5;
                                                i48 = i85;
                                                i56 = i56;
                                                i52 = i24;
                                                i49 = i27;
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            bArr6 = bArr;
                                            i35 = i2;
                                            c1134r7 = c1134r0;
                                            i36 = i50 == true ? 1 : 0;
                                            i37 = i84;
                                            if (i58 != 2) {
                                                i27 = i49;
                                                i24 = i52;
                                                if (i58 == 0) {
                                                    int i120 = C1139s0.b;
                                                    C1165x1 c1165x5 = (C1165x1) interfaceC1106l1;
                                                    iG = C1139s0.m(bArr6, i37, c1134r7);
                                                    c1165x5.g(H0.b(c1134r7.b));
                                                    while (iG < i35) {
                                                        int iJ19 = C1139s0.j(bArr6, iG, c1134r7);
                                                        if (i36 == c1134r7.a) {
                                                            iG = C1139s0.m(bArr6, iJ19, c1134r7);
                                                            c1165x5.g(H0.b(c1134r7.b));
                                                        }
                                                    }
                                                }
                                                i29 = i36;
                                                i30 = i37;
                                                i28 = i35;
                                                c1134r5 = c1134r7;
                                                iG = i30;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i81115 = i56;
                                                    i50 = i29;
                                                    i51 = i81115;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                            } else {
                                                int i121 = C1139s0.b;
                                                C1165x1 c1165x6 = (C1165x1) interfaceC1106l1;
                                                iJ5 = C1139s0.j(bArr6, i37, c1134r7);
                                                int i122 = c1134r7.a + iJ5;
                                                while (iJ5 < i122) {
                                                    iJ5 = C1139s0.m(bArr6, iJ5, c1134r7);
                                                    c1165x6.g(H0.b(c1134r7.b));
                                                    i52 = i52;
                                                    i49 = i49;
                                                }
                                                i27 = i49;
                                                i24 = i52;
                                                if (iJ5 != i122) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iG = iJ5;
                                            }
                                            i29 = i36;
                                            i30 = i37;
                                            i28 = i35;
                                            c1134r5 = c1134r7;
                                            if (iG != i30) {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                int i81116 = i56;
                                                i50 = i29;
                                                i51 = i81116;
                                                bArr7 = bArr6;
                                                i2 = i28;
                                                c1134r9 = c1134r5;
                                                i48 = i85;
                                                i47 = i47;
                                                i46 = 0;
                                                i52 = i24;
                                                i49 = i27;
                                                i53 = 1;
                                                i54 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i85 = i85;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i10 = iG;
                                                i4 = i29;
                                                c1134r1 = c1134r5;
                                                i48 = i85;
                                                i56 = i56;
                                                i52 = i24;
                                                i49 = i27;
                                            }
                                            break;
                                        default:
                                            if (i58 == 3) {
                                                int i123 = ((i50 == true ? 1 : 0) & (-8)) | 4;
                                                InterfaceC1057b2 interfaceC1057b2K2 = this.K(i85);
                                                bArr6 = bArr;
                                                i35 = i2;
                                                c1134r7 = c1134r0;
                                                int iD = C1139s0.d(interfaceC1057b2K2, bArr6, i84, i35, i123, c1134r7);
                                                i37 = i84;
                                                interfaceC1106l1.add(c1134r7.c);
                                                while (iD < i35) {
                                                    int iJ20 = C1139s0.j(bArr6, iD, c1134r7);
                                                    InterfaceC1057b2 interfaceC1057b2 = interfaceC1057b2K2;
                                                    if (i50 != c1134r7.a) {
                                                        i29 = i50 == true ? 1 : 0;
                                                        iG = iD;
                                                        i27 = i49;
                                                        i24 = i52;
                                                        i30 = i37;
                                                        i28 = i35;
                                                        c1134r5 = c1134r7;
                                                        if (iG != i30) {
                                                            i85 = i85;
                                                            bArr6 = bArr6;
                                                            int i81117 = i56;
                                                            i50 = i29;
                                                            i51 = i81117;
                                                            bArr7 = bArr6;
                                                            i2 = i28;
                                                            c1134r9 = c1134r5;
                                                            i48 = i85;
                                                            i47 = i47;
                                                            i46 = 0;
                                                            i52 = i24;
                                                            i49 = i27;
                                                            i53 = 1;
                                                            i54 = 2;
                                                            obj4 = obj;
                                                            iO = iG;
                                                            unsafe5 = unsafe2;
                                                        } else {
                                                            i85 = i85;
                                                            bArr6 = bArr6;
                                                            obj2 = obj;
                                                            i10 = iG;
                                                            i4 = i29;
                                                            c1134r1 = c1134r5;
                                                            i48 = i85;
                                                            i56 = i56;
                                                            i52 = i24;
                                                            i49 = i27;
                                                        }
                                                    } else {
                                                        interfaceC1057b2K2 = interfaceC1057b2;
                                                        iD = C1139s0.d(interfaceC1057b2K2, bArr6, iJ20, i35, i123, c1134r7);
                                                        interfaceC1106l1.add(c1134r7.c);
                                                    }
                                                    break;
                                                }
                                                i29 = i50 == true ? 1 : 0;
                                                iG = iD;
                                                i27 = i49;
                                                i24 = i52;
                                                i30 = i37;
                                                i28 = i35;
                                                c1134r5 = c1134r7;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i81118 = i56;
                                                    i50 = i29;
                                                    i51 = i81118;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                            } else {
                                                bArr6 = bArr;
                                                i28 = i2;
                                                i24 = i52;
                                                i29 = i50 == true ? 1 : 0;
                                                i30 = i84;
                                                i56 = i56;
                                                i27 = i49;
                                                c1134r5 = c1134r0;
                                                iG = i30;
                                                if (iG != i30) {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    int i81119 = i56;
                                                    i50 = i29;
                                                    i51 = i81119;
                                                    bArr7 = bArr6;
                                                    i2 = i28;
                                                    c1134r9 = c1134r5;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    i46 = 0;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i85 = i85;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i10 = iG;
                                                    i4 = i29;
                                                    c1134r1 = c1134r5;
                                                    i48 = i85;
                                                    i56 = i56;
                                                    i52 = i24;
                                                    i49 = i27;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    bArr5 = bArr;
                                    i24 = i52;
                                    i26 = i84;
                                    unsafe2 = unsafe2;
                                    i27 = i49;
                                    i25 = i50 == true ? 1 : 0;
                                    i56 = i56;
                                    if (iG3 != 50) {
                                        obj2 = obj;
                                        Unsafe unsafe9 = m;
                                        long j3 = iArr[i85 + 2] & 1048575;
                                        switch (iG3) {
                                            case 51:
                                                bArr5 = bArr5;
                                                i56 = i56;
                                                c1134r1 = c1134r0;
                                                i85 = i85;
                                                i42 = i26;
                                                i43 = i25 == true ? 1 : 0;
                                                if (i58 == 1) {
                                                    iM2 = i42 + 8;
                                                    unsafe9.putObject(obj2, j, Double.valueOf(Double.longBitsToDouble(C1139s0.q(bArr5, i42))));
                                                    unsafe9.putInt(obj2, j3, i56);
                                                } else {
                                                    iM2 = i42;
                                                }
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p19 = P0.b;
                                                        int i611117 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i611118 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i611119 = C1139s0.b;
                                                            c1066d1B = p0.b(i611118, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b15 = (AbstractC1056b1) obj2;
                                                                abstractC1056b15.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b15, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                            case 52:
                                                bArr5 = bArr5;
                                                i56 = i56;
                                                c1134r1 = c1134r0;
                                                i85 = i85;
                                                i42 = i26;
                                                i43 = i25 == true ? 1 : 0;
                                                if (i58 == 5) {
                                                    iM2 = i42 + 4;
                                                    unsafe9.putObject(obj2, j, Float.valueOf(Float.intBitsToFloat(C1139s0.c(bArr5, i42))));
                                                    unsafe9.putInt(obj2, j3, i56);
                                                } else {
                                                    iM2 = i42;
                                                }
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p110 = P0.b;
                                                        int i6111110 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i6111111 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i6111112 = C1139s0.b;
                                                            c1066d1B = p0.b(i6111111, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b16 = (AbstractC1056b1) obj2;
                                                                abstractC1056b16.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b16, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                bArr5 = bArr5;
                                                i56 = i56;
                                                c1134r1 = c1134r0;
                                                i85 = i85;
                                                i42 = i26;
                                                i43 = i25 == true ? 1 : 0;
                                                if (i58 == 0) {
                                                    iM2 = C1139s0.m(bArr5, i42, c1134r1);
                                                    unsafe9.putObject(obj2, j, Long.valueOf(c1134r1.b));
                                                    unsafe9.putInt(obj2, j3, i56);
                                                } else {
                                                    iM2 = i42;
                                                }
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p111 = P0.b;
                                                        int i6111113 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i6111114 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i6111115 = C1139s0.b;
                                                            c1066d1B = p0.b(i6111114, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b17 = (AbstractC1056b1) obj2;
                                                                abstractC1056b17.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b17, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                bArr5 = bArr5;
                                                i56 = i56;
                                                c1134r1 = c1134r0;
                                                i85 = i85;
                                                i42 = i26;
                                                i43 = i25 == true ? 1 : 0;
                                                if (i58 == 0) {
                                                    iM2 = C1139s0.j(bArr5, i42, c1134r1);
                                                    unsafe9.putObject(obj2, j, Integer.valueOf(c1134r1.a));
                                                    unsafe9.putInt(obj2, j3, i56);
                                                } else {
                                                    iM2 = i42;
                                                }
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p112 = P0.b;
                                                        int i6111116 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i6111117 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i6111118 = C1139s0.b;
                                                            c1066d1B = p0.b(i6111117, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b18 = (AbstractC1056b1) obj2;
                                                                abstractC1056b18.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b18, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                bArr5 = bArr5;
                                                i56 = i56;
                                                c1134r1 = c1134r0;
                                                i85 = i85;
                                                i42 = i26;
                                                i43 = i25 == true ? 1 : 0;
                                                if (i58 == 1) {
                                                    iM2 = i42 + 8;
                                                    unsafe9.putObject(obj2, j, Long.valueOf(C1139s0.q(bArr5, i42)));
                                                    unsafe9.putInt(obj2, j3, i56);
                                                } else {
                                                    iM2 = i42;
                                                }
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p113 = P0.b;
                                                        int i6111119 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i61111110 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i61111111 = C1139s0.b;
                                                            c1066d1B = p0.b(i61111110, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b19 = (AbstractC1056b1) obj2;
                                                                abstractC1056b19.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b19, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                bArr5 = bArr5;
                                                i56 = i56;
                                                c1134r1 = c1134r0;
                                                i85 = i85;
                                                i42 = i26;
                                                i43 = i25 == true ? 1 : 0;
                                                if (i58 == 5) {
                                                    iM2 = i42 + 4;
                                                    unsafe9.putObject(obj2, j, Integer.valueOf(C1139s0.c(bArr5, i42)));
                                                    unsafe9.putInt(obj2, j3, i56);
                                                } else {
                                                    iM2 = i42;
                                                }
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p114 = P0.b;
                                                        int i61111112 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i61111113 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i61111114 = C1139s0.b;
                                                            c1066d1B = p0.b(i61111113, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b110 = (AbstractC1056b1) obj2;
                                                                abstractC1056b110.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b110, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                            case 58:
                                                bArr5 = bArr5;
                                                i56 = i56;
                                                c1134r1 = c1134r0;
                                                i85 = i85;
                                                i42 = i26;
                                                if (i58 == 0) {
                                                    iM2 = C1139s0.m(bArr5, i42, c1134r1);
                                                    i43 = i25 == true ? 1 : 0;
                                                    unsafe9.putObject(obj2, j, Boolean.valueOf(c1134r1.b != 0));
                                                    unsafe9.putInt(obj2, j3, i56);
                                                } else {
                                                    i43 = i25 == true ? 1 : 0;
                                                    iM2 = i42;
                                                }
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p115 = P0.b;
                                                        int i61111115 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i61111116 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i61111117 = C1139s0.b;
                                                            c1066d1B = p0.b(i61111116, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b111 = (AbstractC1056b1) obj2;
                                                                abstractC1056b111.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b111, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                            case 59:
                                                bArr5 = bArr5;
                                                i56 = i56;
                                                c1134r1 = c1134r0;
                                                i85 = i85;
                                                i42 = i26;
                                                if (i58 == 2) {
                                                    int iJ21 = C1139s0.j(bArr5, i42, c1134r1);
                                                    int i124 = c1134r1.a;
                                                    if (i124 == 0) {
                                                        unsafe9.putObject(obj2, j, "");
                                                    } else {
                                                        int i125 = iJ21 + i124;
                                                        if ((i59 & 536870912) != 0 && !B2.g(bArr5, iJ21, i125)) {
                                                            throw new zzer("Protocol message had invalid UTF-8.");
                                                        }
                                                        unsafe9.putObject(obj2, j, new String(bArr5, iJ21, i124, C1111m1.a));
                                                        iJ21 = i125;
                                                    }
                                                    unsafe9.putInt(obj2, j3, i56);
                                                    i43 = i25 == true ? 1 : 0;
                                                    iM2 = iJ21;
                                                } else {
                                                    i43 = i25 == true ? 1 : 0;
                                                    iM2 = i42;
                                                }
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p116 = P0.b;
                                                        int i61111118 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i61111119 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i611111110 = C1139s0.b;
                                                            c1066d1B = p0.b(i61111119, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b112 = (AbstractC1056b1) obj2;
                                                                abstractC1056b112.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b112, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                            case 60:
                                                bArr5 = bArr5;
                                                i56 = i56;
                                                if (i58 == 2) {
                                                    Object objN = this.N(obj2, i56, i85);
                                                    int iO2 = C1139s0.o(objN, this.K(i85), bArr5, i26, i2, c1134r0);
                                                    this.p(obj2, i56, i85, objN);
                                                    iM2 = iO2;
                                                    i43 = i25 == true ? 1 : 0;
                                                    i85 = i85;
                                                    c1134r1 = c1134r0;
                                                    i42 = i26;
                                                } else {
                                                    c1134r1 = c1134r0;
                                                    i42 = i26;
                                                    i43 = i25 == true ? 1 : 0;
                                                    iM2 = i42;
                                                }
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p117 = P0.b;
                                                        int i611111111 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i611111112 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i611111113 = C1139s0.b;
                                                            c1066d1B = p0.b(i611111112, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b113 = (AbstractC1056b1) obj2;
                                                                abstractC1056b113.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b113, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                            case 61:
                                                c1134r8 = c1134r0;
                                                bArr5 = bArr5;
                                                i56 = i56;
                                                c = 3;
                                                if (i58 == 2) {
                                                    int iA2 = C1139s0.a(bArr5, i26, c1134r8);
                                                    unsafe9.putObject(obj2, j, c1134r8.c);
                                                    unsafe9.putInt(obj2, j3, i56);
                                                    c1134r1 = c1134r8;
                                                    iM2 = iA2;
                                                    i42 = i26;
                                                    i43 = i25 == true ? 1 : 0;
                                                    if (iM2 != i42) {
                                                        bArr5 = bArr5;
                                                        i2 = i2;
                                                        bArr7 = bArr5;
                                                        i51 = i56;
                                                        i48 = i85;
                                                        i47 = i47;
                                                        unsafe5 = unsafe2;
                                                        i46 = 0;
                                                        i49 = i27;
                                                        i53 = 1;
                                                        i54 = 2;
                                                        iO = iM2;
                                                        i50 = i43;
                                                        i52 = i24;
                                                        c1134r9 = c1134r1;
                                                        obj4 = obj2;
                                                    } else {
                                                        bArr5 = bArr5;
                                                        i10 = iM2;
                                                        i4 = i43;
                                                        i48 = i85;
                                                        i52 = i24;
                                                        i49 = i27;
                                                        if (i4 == i3) {
                                                        }
                                                        if (this.f) {
                                                            p0 = c1134r1.d;
                                                            P0 p118 = P0.b;
                                                            int i611111114 = Q1.d;
                                                            if (p0 != P0.b) {
                                                                I1 i611111115 = this.e;
                                                                abstractC1122o2 = this.j;
                                                                int i611111116 = C1139s0.b;
                                                                c1066d1B = p0.b(i611111115, i56);
                                                                if (c1066d1B == null) {
                                                                    i2 = i2;
                                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                                } else {
                                                                    AbstractC1056b1 abstractC1056b114 = (AbstractC1056b1) obj2;
                                                                    abstractC1056b114.J();
                                                                    i2 = i2;
                                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b114, c1066d1B, abstractC1122o2, c1134r0);
                                                                }
                                                            } else {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                        iO = i13;
                                                        bArr7 = bArr;
                                                        c1134r9 = c1134r0;
                                                        obj4 = obj2;
                                                        i51 = i56;
                                                        i47 = i47;
                                                        i53 = 1;
                                                        i54 = 2;
                                                        i50 = i4 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i46 = i11;
                                                    }
                                                }
                                                c1134r1 = c1134r8;
                                                i42 = i26;
                                                i43 = i25 == true ? 1 : 0;
                                                iM2 = i42;
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p119 = P0.b;
                                                        int i611111117 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i611111118 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i611111119 = C1139s0.b;
                                                            c1066d1B = p0.b(i611111118, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b115 = (AbstractC1056b1) obj2;
                                                                abstractC1056b115.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b115, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                            case 63:
                                                c1134r8 = c1134r0;
                                                bArr5 = bArr5;
                                                i56 = i56;
                                                c = 3;
                                                i44 = i25 == true ? 1 : 0;
                                                if (i58 == 0) {
                                                    int iJ22 = C1139s0.j(bArr5, i26, c1134r8);
                                                    int i126 = c1134r8.a;
                                                    InterfaceC1091i1 interfaceC1091i1J3 = this.J(i85);
                                                    if (interfaceC1091i1J3 == null || interfaceC1091i1J3.l(i126)) {
                                                        i45 = i44 == true ? 1 : 0;
                                                        unsafe9.putObject(obj2, j, Integer.valueOf(i126));
                                                        unsafe9.putInt(obj2, j3, i56);
                                                    } else {
                                                        C1127p2 c1127p2Z = z(obj2);
                                                        Long lValueOf = Long.valueOf(i126);
                                                        i45 = i44 == true ? 1 : 0;
                                                        c1127p2Z.j(i45 == true ? 1 : 0, lValueOf);
                                                    }
                                                    iM2 = iJ22;
                                                    c1134r1 = c1134r8;
                                                    i85 = i85;
                                                    i42 = i26;
                                                    i43 = i45;
                                                } else {
                                                    i42 = i26;
                                                    i43 = i44;
                                                    i85 = i85;
                                                    c1134r1 = c1134r8;
                                                    iM2 = i42;
                                                }
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p1110 = P0.b;
                                                        int i6111111110 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i6111111111 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i6111111112 = C1139s0.b;
                                                            c1066d1B = p0.b(i6111111111, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b116 = (AbstractC1056b1) obj2;
                                                                abstractC1056b116.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b116, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                            case 66:
                                                c1134r8 = c1134r0;
                                                bArr5 = bArr5;
                                                i56 = i56;
                                                c = 3;
                                                i44 = i25 == true ? 1 : 0;
                                                if (i58 == 0) {
                                                    iJ6 = C1139s0.j(bArr5, i26, c1134r8);
                                                    unsafe9.putObject(obj2, j, Integer.valueOf(H0.a(c1134r8.a)));
                                                    unsafe9.putInt(obj2, j3, i56);
                                                    C1134r0 c1134r10 = c1134r8;
                                                    iM2 = iJ6;
                                                    c1134r1 = c1134r10;
                                                    i42 = i26;
                                                    i43 = i44;
                                                    i85 = i85;
                                                    if (iM2 != i42) {
                                                        bArr5 = bArr5;
                                                        i2 = i2;
                                                        bArr7 = bArr5;
                                                        i51 = i56;
                                                        i48 = i85;
                                                        i47 = i47;
                                                        unsafe5 = unsafe2;
                                                        i46 = 0;
                                                        i49 = i27;
                                                        i53 = 1;
                                                        i54 = 2;
                                                        iO = iM2;
                                                        i50 = i43;
                                                        i52 = i24;
                                                        c1134r9 = c1134r1;
                                                        obj4 = obj2;
                                                    } else {
                                                        bArr5 = bArr5;
                                                        i10 = iM2;
                                                        i4 = i43;
                                                        i48 = i85;
                                                        i52 = i24;
                                                        i49 = i27;
                                                        if (i4 == i3) {
                                                        }
                                                        if (this.f) {
                                                            p0 = c1134r1.d;
                                                            P0 p1111 = P0.b;
                                                            int i6111111113 = Q1.d;
                                                            if (p0 != P0.b) {
                                                                I1 i6111111114 = this.e;
                                                                abstractC1122o2 = this.j;
                                                                int i6111111115 = C1139s0.b;
                                                                c1066d1B = p0.b(i6111111114, i56);
                                                                if (c1066d1B == null) {
                                                                    i2 = i2;
                                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                                } else {
                                                                    AbstractC1056b1 abstractC1056b117 = (AbstractC1056b1) obj2;
                                                                    abstractC1056b117.J();
                                                                    i2 = i2;
                                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b117, c1066d1B, abstractC1122o2, c1134r0);
                                                                }
                                                            } else {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                        iO = i13;
                                                        bArr7 = bArr;
                                                        c1134r9 = c1134r0;
                                                        obj4 = obj2;
                                                        i51 = i56;
                                                        i47 = i47;
                                                        i53 = 1;
                                                        i54 = 2;
                                                        i50 = i4 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i46 = i11;
                                                    }
                                                }
                                                i42 = i26;
                                                i43 = i44;
                                                i85 = i85;
                                                c1134r1 = c1134r8;
                                                iM2 = i42;
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p1112 = P0.b;
                                                        int i6111111116 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i6111111117 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i6111111118 = C1139s0.b;
                                                            c1066d1B = p0.b(i6111111117, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b118 = (AbstractC1056b1) obj2;
                                                                abstractC1056b118.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b118, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                            case 67:
                                                c1134r8 = c1134r0;
                                                bArr5 = bArr5;
                                                i56 = i56;
                                                c = 3;
                                                if (i58 == 0) {
                                                    iJ6 = C1139s0.m(bArr5, i26, c1134r8);
                                                    i44 = i25 == true ? 1 : 0;
                                                    unsafe9.putObject(obj2, j, Long.valueOf(H0.b(c1134r8.b)));
                                                    unsafe9.putInt(obj2, j3, i56);
                                                    C1134r0 c1134r11 = c1134r8;
                                                    iM2 = iJ6;
                                                    c1134r1 = c1134r11;
                                                    i42 = i26;
                                                    i43 = i44;
                                                    i85 = i85;
                                                    if (iM2 != i42) {
                                                        bArr5 = bArr5;
                                                        i2 = i2;
                                                        bArr7 = bArr5;
                                                        i51 = i56;
                                                        i48 = i85;
                                                        i47 = i47;
                                                        unsafe5 = unsafe2;
                                                        i46 = 0;
                                                        i49 = i27;
                                                        i53 = 1;
                                                        i54 = 2;
                                                        iO = iM2;
                                                        i50 = i43;
                                                        i52 = i24;
                                                        c1134r9 = c1134r1;
                                                        obj4 = obj2;
                                                    } else {
                                                        bArr5 = bArr5;
                                                        i10 = iM2;
                                                        i4 = i43;
                                                        i48 = i85;
                                                        i52 = i24;
                                                        i49 = i27;
                                                        if (i4 == i3) {
                                                        }
                                                        if (this.f) {
                                                            p0 = c1134r1.d;
                                                            P0 p1113 = P0.b;
                                                            int i6111111119 = Q1.d;
                                                            if (p0 != P0.b) {
                                                                I1 i61111111110 = this.e;
                                                                abstractC1122o2 = this.j;
                                                                int i61111111111 = C1139s0.b;
                                                                c1066d1B = p0.b(i61111111110, i56);
                                                                if (c1066d1B == null) {
                                                                    i2 = i2;
                                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                                } else {
                                                                    AbstractC1056b1 abstractC1056b119 = (AbstractC1056b1) obj2;
                                                                    abstractC1056b119.J();
                                                                    i2 = i2;
                                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b119, c1066d1B, abstractC1122o2, c1134r0);
                                                                }
                                                            } else {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                        iO = i13;
                                                        bArr7 = bArr;
                                                        c1134r9 = c1134r0;
                                                        obj4 = obj2;
                                                        i51 = i56;
                                                        i47 = i47;
                                                        i53 = 1;
                                                        i54 = 2;
                                                        i50 = i4 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i46 = i11;
                                                    }
                                                }
                                                c1134r1 = c1134r8;
                                                i42 = i26;
                                                i43 = i25 == true ? 1 : 0;
                                                iM2 = i42;
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p1114 = P0.b;
                                                        int i61111111112 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i61111111113 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i61111111114 = C1139s0.b;
                                                            c1066d1B = p0.b(i61111111113, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b1110 = (AbstractC1056b1) obj2;
                                                                abstractC1056b1110.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b1110, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                            case 68:
                                                if (i58 == 3) {
                                                    int i127 = ((i25 == true ? 1 : 0) & (-8)) | 4;
                                                    Object objN2 = this.N(obj2, i56, i85);
                                                    int iN2 = C1139s0.n(objN2, this.K(i85), bArr, i26, i2, i127, c1134r0);
                                                    bArr5 = bArr;
                                                    this.p(obj2, i56, i85, objN2);
                                                    iM2 = iN2;
                                                    c1134r1 = c1134r0;
                                                    i56 = i56;
                                                    i42 = i26;
                                                    i43 = i25 == true ? 1 : 0;
                                                    if (iM2 != i42) {
                                                        bArr5 = bArr5;
                                                        i2 = i2;
                                                        bArr7 = bArr5;
                                                        i51 = i56;
                                                        i48 = i85;
                                                        i47 = i47;
                                                        unsafe5 = unsafe2;
                                                        i46 = 0;
                                                        i49 = i27;
                                                        i53 = 1;
                                                        i54 = 2;
                                                        iO = iM2;
                                                        i50 = i43;
                                                        i52 = i24;
                                                        c1134r9 = c1134r1;
                                                        obj4 = obj2;
                                                    } else {
                                                        bArr5 = bArr5;
                                                        i10 = iM2;
                                                        i4 = i43;
                                                        i48 = i85;
                                                        i52 = i24;
                                                        i49 = i27;
                                                        if (i4 == i3) {
                                                        }
                                                        if (this.f) {
                                                            p0 = c1134r1.d;
                                                            P0 p1115 = P0.b;
                                                            int i61111111115 = Q1.d;
                                                            if (p0 != P0.b) {
                                                                I1 i61111111116 = this.e;
                                                                abstractC1122o2 = this.j;
                                                                int i61111111117 = C1139s0.b;
                                                                c1066d1B = p0.b(i61111111116, i56);
                                                                if (c1066d1B == null) {
                                                                    i2 = i2;
                                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                                } else {
                                                                    AbstractC1056b1 abstractC1056b1111 = (AbstractC1056b1) obj2;
                                                                    abstractC1056b1111.J();
                                                                    i2 = i2;
                                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b1111, c1066d1B, abstractC1122o2, c1134r0);
                                                                }
                                                            } else {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                        iO = i13;
                                                        bArr7 = bArr;
                                                        c1134r9 = c1134r0;
                                                        obj4 = obj2;
                                                        i51 = i56;
                                                        i47 = i47;
                                                        i53 = 1;
                                                        i54 = 2;
                                                        i50 = i4 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i46 = i11;
                                                    }
                                                } else {
                                                    c1134r1 = c1134r0;
                                                    i42 = i26;
                                                    i43 = i25 == true ? 1 : 0;
                                                    iM2 = i42;
                                                    if (iM2 != i42) {
                                                        bArr5 = bArr5;
                                                        i2 = i2;
                                                        bArr7 = bArr5;
                                                        i51 = i56;
                                                        i48 = i85;
                                                        i47 = i47;
                                                        unsafe5 = unsafe2;
                                                        i46 = 0;
                                                        i49 = i27;
                                                        i53 = 1;
                                                        i54 = 2;
                                                        iO = iM2;
                                                        i50 = i43;
                                                        i52 = i24;
                                                        c1134r9 = c1134r1;
                                                        obj4 = obj2;
                                                    } else {
                                                        bArr5 = bArr5;
                                                        i10 = iM2;
                                                        i4 = i43;
                                                        i48 = i85;
                                                        i52 = i24;
                                                        i49 = i27;
                                                        if (i4 == i3) {
                                                        }
                                                        if (this.f) {
                                                            p0 = c1134r1.d;
                                                            P0 p1116 = P0.b;
                                                            int i61111111118 = Q1.d;
                                                            if (p0 != P0.b) {
                                                                I1 i61111111119 = this.e;
                                                                abstractC1122o2 = this.j;
                                                                int i611111111110 = C1139s0.b;
                                                                c1066d1B = p0.b(i61111111119, i56);
                                                                if (c1066d1B == null) {
                                                                    i2 = i2;
                                                                    i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                                } else {
                                                                    AbstractC1056b1 abstractC1056b1112 = (AbstractC1056b1) obj2;
                                                                    abstractC1056b1112.J();
                                                                    i2 = i2;
                                                                    i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b1112, c1066d1B, abstractC1122o2, c1134r0);
                                                                }
                                                            } else {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                        iO = i13;
                                                        bArr7 = bArr;
                                                        c1134r9 = c1134r0;
                                                        obj4 = obj2;
                                                        i51 = i56;
                                                        i47 = i47;
                                                        i53 = 1;
                                                        i54 = 2;
                                                        i50 = i4 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i46 = i11;
                                                    }
                                                }
                                                break;
                                            default:
                                                c1134r1 = c1134r0;
                                                i42 = i26;
                                                i43 = i25 == true ? 1 : 0;
                                                iM2 = i42;
                                                if (iM2 != i42) {
                                                    bArr5 = bArr5;
                                                    i2 = i2;
                                                    bArr7 = bArr5;
                                                    i51 = i56;
                                                    i48 = i85;
                                                    i47 = i47;
                                                    unsafe5 = unsafe2;
                                                    i46 = 0;
                                                    i49 = i27;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    iO = iM2;
                                                    i50 = i43;
                                                    i52 = i24;
                                                    c1134r9 = c1134r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i10 = iM2;
                                                    i4 = i43;
                                                    i48 = i85;
                                                    i52 = i24;
                                                    i49 = i27;
                                                    if (i4 == i3) {
                                                    }
                                                    if (this.f) {
                                                        p0 = c1134r1.d;
                                                        P0 p1117 = P0.b;
                                                        int i611111111111 = Q1.d;
                                                        if (p0 != P0.b) {
                                                            I1 i611111111112 = this.e;
                                                            abstractC1122o2 = this.j;
                                                            int i611111111113 = C1139s0.b;
                                                            c1066d1B = p0.b(i611111111112, i56);
                                                            if (c1066d1B == null) {
                                                                i2 = i2;
                                                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                                                            } else {
                                                                AbstractC1056b1 abstractC1056b1113 = (AbstractC1056b1) obj2;
                                                                abstractC1056b1113.J();
                                                                i2 = i2;
                                                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b1113, c1066d1B, abstractC1122o2, c1134r0);
                                                            }
                                                        } else {
                                                            i2 = i2;
                                                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                        }
                                                    } else {
                                                        i2 = i2;
                                                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                                                    }
                                                    iO = i13;
                                                    bArr7 = bArr;
                                                    c1134r9 = c1134r0;
                                                    obj4 = obj2;
                                                    i51 = i56;
                                                    i47 = i47;
                                                    i53 = 1;
                                                    i54 = 2;
                                                    i50 = i4 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i46 = i11;
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i58 == 2) {
                                            Unsafe unsafe10 = m;
                                            Object objL = this.L(i85);
                                            Object object = unsafe10.getObject(obj, j);
                                            if (!((C1) object).g()) {
                                                C1 c1D = C1.b().d();
                                                D1.a(c1D, object);
                                                unsafe10.putObject(obj, j, c1D);
                                            }
                                            throw null;
                                        }
                                        obj2 = obj;
                                    }
                                }
                            } else if (i58 == 2) {
                                InterfaceC1106l1 interfaceC1106l1F2 = (InterfaceC1106l1) unsafe7.getObject(obj16, j);
                                if (!interfaceC1106l1F2.c()) {
                                    int size3 = interfaceC1106l1F2.size();
                                    interfaceC1106l1F2 = interfaceC1106l1F2.f(size3 != 0 ? size3 + size3 : 10);
                                    unsafe7.putObject(obj16, j, interfaceC1106l1F2);
                                }
                                bArr7 = bArr;
                                c1134r9 = c1134r0;
                                iO = C1139s0.f(this.K(i85), i50 == true ? 1 : 0, bArr7, i84, i2, interfaceC1106l1F2, c1134r0);
                                unsafe5 = unsafe7;
                                obj4 = obj;
                                i51 = i56;
                                i48 = i85;
                                i46 = 0;
                            } else {
                                obj2 = obj16;
                                unsafe2 = unsafe7;
                                i24 = i52;
                                i25 = i50 == true ? 1 : 0;
                                i26 = i84;
                                bArr5 = bArr;
                                i56 = i56;
                                i27 = i49;
                            }
                            i4 = i25;
                            c1134r1 = c1134r0;
                            i10 = i26;
                            i48 = i85;
                            i56 = i56;
                            i52 = i24;
                            i49 = i27;
                        }
                    }
                    if (i4 == i3) {
                    }
                    if (this.f) {
                        p0 = c1134r1.d;
                        P0 p1118 = P0.b;
                        int i611111111114 = Q1.d;
                        if (p0 != P0.b) {
                            I1 i611111111115 = this.e;
                            abstractC1122o2 = this.j;
                            int i611111111116 = C1139s0.b;
                            c1066d1B = p0.b(i611111111115, i56);
                            if (c1066d1B == null) {
                                i2 = i2;
                                i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r1);
                            } else {
                                AbstractC1056b1 abstractC1056b1114 = (AbstractC1056b1) obj2;
                                abstractC1056b1114.J();
                                i2 = i2;
                                i13 = C1139s0.b(i4 == true ? 1 : 0, bArr, i10, i2, abstractC1056b1114, c1066d1B, abstractC1122o2, c1134r0);
                            }
                        } else {
                            i2 = i2;
                            i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                        }
                    } else {
                        i2 = i2;
                        i13 = C1139s0.i(i4 == true ? 1 : 0, bArr, i10, i2, z(obj2), c1134r0);
                    }
                    iO = i13;
                    bArr7 = bArr;
                    c1134r9 = c1134r0;
                    obj4 = obj2;
                    i51 = i56;
                    i47 = i47;
                    i53 = 1;
                    i54 = 2;
                    i50 = i4 == true ? 1 : 0;
                    unsafe5 = unsafe2;
                    i46 = i11;
                } else {
                    i3 = i3;
                    unsafe = unsafe5;
                    obj2 = obj4;
                    i4 = i50;
                    i9 = 1048575;
                }
            }
        }
        if (i52 != i9) {
            unsafe.putInt(obj2, i52, i49);
        }
        for (int i128 = this.h; i128 < this.i; i128++) {
            int[] iArr2 = this.g;
            int[] iArr3 = this.a;
            int i129 = iArr2[i128];
            int i130 = iArr3[i129];
            Object objK = C1156v2.k(obj2, this.H(i129) & 1048575);
            if (objK != null && this.J(i129) != null) {
                throw null;
            }
        }
        if (i3 == 0) {
            if (iO != i2) {
                throw new zzer("Failed to parse the message.");
            }
        } else if (iO > i2 || i4 != i3) {
            throw new zzer("Failed to parse the message.");
        }
        return iO;
    }
}
