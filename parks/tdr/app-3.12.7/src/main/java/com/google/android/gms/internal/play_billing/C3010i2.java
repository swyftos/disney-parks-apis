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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3010i2<T> implements InterfaceC3045p2<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f29131l = new int[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Unsafe f29132m = I2.l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f29133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f29134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f29136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC2995f2 f29137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f29138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f29139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f29140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f29141i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final B2 f29142j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AbstractC3044p1 f29143k;

    private C3010i2(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC2995f2 interfaceC2995f2, boolean z10, int[] iArr2, int i12, int i13, C3020k2 c3020k2, R1 r10, B2 b10, AbstractC3044p1 abstractC3044p1, C2970a2 c2970a2) {
        this.f29133a = iArr;
        this.f29134b = objArr;
        this.f29135c = i10;
        this.f29136d = i11;
        boolean z11 = false;
        if (abstractC3044p1 != null && (interfaceC2995f2 instanceof A1)) {
            z11 = true;
        }
        this.f29138f = z11;
        this.f29139g = iArr2;
        this.f29140h = i12;
        this.f29141i = i13;
        this.f29142j = b10;
        this.f29143k = abstractC3044p1;
        this.f29137e = interfaceC2995f2;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0274  */
    /* JADX WARN: Code duplicated, block: B:131:0x028c  */
    /* JADX WARN: Code duplicated, block: B:132:0x028f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03b0  */
    static C3010i2 A(Class cls, InterfaceC2980c2 interfaceC2980c2, C3020k2 c3020k2, R1 r10, B2 b10, AbstractC3044p1 abstractC3044p1, C2970a2 c2970a2) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        char cCharAt;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int iObjectFieldOffset;
        char c10;
        int iObjectFieldOffset2;
        int i28;
        int i29;
        int i30;
        Field fieldO;
        char cCharAt9;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        Object obj;
        Field fieldO2;
        int i36;
        Object obj2;
        Field fieldO3;
        int i37;
        char cCharAt10;
        int i38;
        char cCharAt11;
        int i39;
        char cCharAt12;
        int i40;
        char cCharAt13;
        if (!(interfaceC2980c2 instanceof C3040o2)) {
            throw null;
        }
        C3040o2 c3040o2 = (C3040o2) interfaceC2980c2;
        String strA = c3040o2.a();
        int length = strA.length();
        char c11 = 55296;
        if (strA.charAt(0) >= 55296) {
            int i41 = 1;
            while (true) {
                i10 = i41 + 1;
                if (strA.charAt(i41) < 55296) {
                    break;
                }
                i41 = i10;
            }
        } else {
            i10 = 1;
        }
        int i42 = i10 + 1;
        int iCharAt2 = strA.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i43 = iCharAt2 & 8191;
            int i44 = 13;
            while (true) {
                i40 = i42 + 1;
                cCharAt13 = strA.charAt(i42);
                if (cCharAt13 < 55296) {
                    break;
                }
                i43 |= (cCharAt13 & 8191) << i44;
                i44 += 13;
                i42 = i40;
            }
            iCharAt2 = i43 | (cCharAt13 << i44);
            i42 = i40;
        }
        if (iCharAt2 == 0) {
            i12 = 0;
            i15 = 0;
            iCharAt = 0;
            i11 = 0;
            i13 = 0;
            i14 = 0;
            iArr = f29131l;
            i16 = 0;
        } else {
            int i45 = i42 + 1;
            int iCharAt3 = strA.charAt(i42);
            if (iCharAt3 >= 55296) {
                int i46 = iCharAt3 & 8191;
                int i47 = 13;
                while (true) {
                    i24 = i45 + 1;
                    cCharAt8 = strA.charAt(i45);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt8 & 8191) << i47;
                    i47 += 13;
                    i45 = i24;
                }
                iCharAt3 = i46 | (cCharAt8 << i47);
                i45 = i24;
            }
            int i48 = i45 + 1;
            int iCharAt4 = strA.charAt(i45);
            if (iCharAt4 >= 55296) {
                int i49 = iCharAt4 & 8191;
                int i50 = 13;
                while (true) {
                    i23 = i48 + 1;
                    cCharAt7 = strA.charAt(i48);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt7 & 8191) << i50;
                    i50 += 13;
                    i48 = i23;
                }
                iCharAt4 = i49 | (cCharAt7 << i50);
                i48 = i23;
            }
            int i51 = i48 + 1;
            int iCharAt5 = strA.charAt(i48);
            if (iCharAt5 >= 55296) {
                int i52 = iCharAt5 & 8191;
                int i53 = 13;
                while (true) {
                    i22 = i51 + 1;
                    cCharAt6 = strA.charAt(i51);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt6 & 8191) << i53;
                    i53 += 13;
                    i51 = i22;
                }
                iCharAt5 = i52 | (cCharAt6 << i53);
                i51 = i22;
            }
            int i54 = i51 + 1;
            int iCharAt6 = strA.charAt(i51);
            if (iCharAt6 >= 55296) {
                int i55 = iCharAt6 & 8191;
                int i56 = 13;
                while (true) {
                    i21 = i54 + 1;
                    cCharAt5 = strA.charAt(i54);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt5 & 8191) << i56;
                    i56 += 13;
                    i54 = i21;
                }
                iCharAt6 = i55 | (cCharAt5 << i56);
                i54 = i21;
            }
            int i57 = i54 + 1;
            iCharAt = strA.charAt(i54);
            if (iCharAt >= 55296) {
                int i58 = iCharAt & 8191;
                int i59 = 13;
                while (true) {
                    i20 = i57 + 1;
                    cCharAt4 = strA.charAt(i57);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt4 & 8191) << i59;
                    i59 += 13;
                    i57 = i20;
                }
                iCharAt = i58 | (cCharAt4 << i59);
                i57 = i20;
            }
            int i60 = i57 + 1;
            int iCharAt7 = strA.charAt(i57);
            if (iCharAt7 >= 55296) {
                int i61 = iCharAt7 & 8191;
                int i62 = 13;
                while (true) {
                    i19 = i60 + 1;
                    cCharAt3 = strA.charAt(i60);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt3 & 8191) << i62;
                    i62 += 13;
                    i60 = i19;
                }
                iCharAt7 = i61 | (cCharAt3 << i62);
                i60 = i19;
            }
            int i63 = i60 + 1;
            int iCharAt8 = strA.charAt(i60);
            if (iCharAt8 >= 55296) {
                int i64 = iCharAt8 & 8191;
                int i65 = 13;
                while (true) {
                    i18 = i63 + 1;
                    cCharAt2 = strA.charAt(i63);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt2 & 8191) << i65;
                    i65 += 13;
                    i63 = i18;
                }
                iCharAt8 = i64 | (cCharAt2 << i65);
                i63 = i18;
            }
            int i66 = i63 + 1;
            int iCharAt9 = strA.charAt(i63);
            if (iCharAt9 >= 55296) {
                int i67 = iCharAt9 & 8191;
                int i68 = 13;
                while (true) {
                    i17 = i66 + 1;
                    cCharAt = strA.charAt(i66);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i67 |= (cCharAt & 8191) << i68;
                    i68 += 13;
                    i66 = i17;
                }
                iCharAt9 = i67 | (cCharAt << i68);
                i66 = i17;
            }
            int i69 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i70 = iCharAt7;
            i11 = iCharAt5;
            i12 = i70;
            i13 = iCharAt6;
            i14 = iCharAt9;
            i15 = i69;
            iArr = iArr2;
            i16 = iCharAt3;
            i42 = i66;
        }
        Unsafe unsafe = f29132m;
        Object[] objArrB = c3040o2.b();
        Class<?> cls2 = c3040o2.zza().getClass();
        int i71 = i14 + i12;
        int i72 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i72];
        int i73 = i14;
        int i74 = i71;
        int i75 = 0;
        int i76 = 0;
        while (i42 < length) {
            int i77 = i42 + 1;
            int iCharAt10 = strA.charAt(i42);
            if (iCharAt10 >= c11) {
                int i78 = iCharAt10 & 8191;
                int i79 = i77;
                int i80 = 13;
                while (true) {
                    i39 = i79 + 1;
                    cCharAt12 = strA.charAt(i79);
                    if (cCharAt12 < c11) {
                        break;
                    }
                    i78 |= (cCharAt12 & 8191) << i80;
                    i80 += 13;
                    i79 = i39;
                }
                iCharAt10 = i78 | (cCharAt12 << i80);
                i25 = i39;
            } else {
                i25 = i77;
            }
            int i81 = i25 + 1;
            int iCharAt11 = strA.charAt(i25);
            if (iCharAt11 >= c11) {
                int i82 = iCharAt11 & 8191;
                int i83 = i81;
                int i84 = 13;
                while (true) {
                    i38 = i83 + 1;
                    cCharAt11 = strA.charAt(i83);
                    if (cCharAt11 < c11) {
                        break;
                    }
                    i82 |= (cCharAt11 & 8191) << i84;
                    i84 += 13;
                    i83 = i38;
                }
                iCharAt11 = i82 | (cCharAt11 << i84);
                i26 = i38;
            } else {
                i26 = i81;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i75] = i76;
                i75++;
            }
            int i85 = iCharAt11 & 255;
            C3040o2 c3040o3 = c3040o2;
            int i86 = iCharAt11 & 2048;
            if (i85 >= 51) {
                int i87 = i26 + 1;
                int iCharAt12 = strA.charAt(i26);
                char c12 = 55296;
                if (iCharAt12 >= 55296) {
                    int i88 = iCharAt12 & 8191;
                    int i89 = i87;
                    int i90 = 13;
                    while (true) {
                        i37 = i89 + 1;
                        cCharAt10 = strA.charAt(i89);
                        if (cCharAt10 < c12) {
                            break;
                        }
                        i88 |= (cCharAt10 & 8191) << i90;
                        i90 += 13;
                        i89 = i37;
                        c12 = 55296;
                    }
                    iCharAt12 = i88 | (cCharAt10 << i90);
                    i32 = i37;
                } else {
                    i32 = i87;
                }
                int i91 = i32;
                int i92 = i85 - 51;
                if (i92 == 9 || i92 == 17) {
                    i33 = i15 + 1;
                    int i93 = i76 / 3;
                    objArr[i93 + i93 + 1] = objArrB[i15];
                } else {
                    if (i92 != 12) {
                        i34 = i86;
                    } else if (c3040o3.c() == 1 || i86 != 0) {
                        i33 = i15 + 1;
                        int i94 = i76 / 3;
                        objArr[i94 + i94 + 1] = objArrB[i15];
                    } else {
                        i34 = 0;
                    }
                    i35 = iCharAt12 + iCharAt12;
                    obj = objArrB[i35];
                    int i95 = i34;
                    if (obj instanceof Field) {
                        fieldO2 = (Field) obj;
                    } else {
                        fieldO2 = O(cls2, (String) obj);
                        objArrB[i35] = fieldO2;
                    }
                    int i96 = i16;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO2);
                    i36 = i35 + 1;
                    obj2 = objArrB[i36];
                    i27 = i96;
                    if (obj2 instanceof Field) {
                        fieldO3 = (Field) obj2;
                    } else {
                        fieldO3 = O(cls2, (String) obj2);
                        objArrB[i36] = fieldO3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                    strA = strA;
                    i29 = i95;
                    i26 = i91;
                    i28 = 0;
                    c10 = 55296;
                }
                i15 = i33;
                i34 = i86;
                i35 = iCharAt12 + iCharAt12;
                obj = objArrB[i35];
                int i97 = i34;
                if (obj instanceof Field) {
                    fieldO2 = (Field) obj;
                } else {
                    fieldO2 = O(cls2, (String) obj);
                    objArrB[i35] = fieldO2;
                }
                int i98 = i16;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO2);
                i36 = i35 + 1;
                obj2 = objArrB[i36];
                i27 = i98;
                if (obj2 instanceof Field) {
                    fieldO3 = (Field) obj2;
                } else {
                    fieldO3 = O(cls2, (String) obj2);
                    objArrB[i36] = fieldO3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                strA = strA;
                i29 = i97;
                i26 = i91;
                i28 = 0;
                c10 = 55296;
            } else {
                i27 = i16;
                int i99 = i15 + 1;
                Field fieldO4 = O(cls2, (String) objArrB[i15]);
                if (i85 == 9 || i85 == 17) {
                    int i100 = i76 / 3;
                    objArr[i100 + i100 + 1] = fieldO4.getType();
                } else {
                    if (i85 != 27) {
                        if (i85 == 49) {
                            i15 += 2;
                            i31 = 1;
                        } else if (i85 == 12 || i85 == 30 || i85 == 44) {
                            if (c3040o3.c() == 1 || i86 != 0) {
                                i15 += 2;
                                int i101 = i76 / 3;
                                objArr[i101 + i101 + 1] = objArrB[i99];
                            } else {
                                i15 = i99;
                                i86 = 0;
                            }
                        } else if (i85 == 50) {
                            int i102 = i15 + 2;
                            int i103 = i73 + 1;
                            iArr[i73] = i76;
                            int i104 = i76 / 3;
                            int i105 = i104 + i104;
                            objArr[i105] = objArrB[i99];
                            if (i86 != 0) {
                                objArr[i105 + 1] = objArrB[i102];
                                i15 += 3;
                                i73 = i103;
                            } else {
                                i15 = i102;
                                i73 = i103;
                                i86 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                        if ((iCharAt11 & 4096) != 0 || i85 > 17) {
                            c10 = 55296;
                            iObjectFieldOffset2 = 1048575;
                            i28 = 0;
                        } else {
                            int i106 = i26 + 1;
                            int iCharAt13 = strA.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i107 = iCharAt13 & 8191;
                                int i108 = 13;
                                while (true) {
                                    i30 = i106 + 1;
                                    cCharAt9 = strA.charAt(i106);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i107 |= (cCharAt9 & 8191) << i108;
                                    i108 += 13;
                                    i106 = i30;
                                }
                                iCharAt13 = i107 | (cCharAt9 << i108);
                            } else {
                                i30 = i106;
                            }
                            int i109 = i27 + i27 + (iCharAt13 / 32);
                            Object obj3 = objArrB[i109];
                            if (obj3 instanceof Field) {
                                fieldO = (Field) obj3;
                            } else {
                                fieldO = O(cls2, (String) obj3);
                                objArrB[i109] = fieldO;
                            }
                            int i110 = iCharAt13;
                            int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO);
                            i28 = i110 % 32;
                            i26 = i30;
                            c10 = 55296;
                            iObjectFieldOffset2 = iObjectFieldOffset3;
                        }
                        if (i85 >= 18 && i85 <= 49) {
                            iArr[i74] = iObjectFieldOffset;
                            i74++;
                        }
                        i29 = i86;
                    } else {
                        i31 = 1;
                        i15 += 2;
                    }
                    int i111 = i76 / 3;
                    objArr[i111 + i111 + i31] = objArrB[i99];
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                    if ((iCharAt11 & 4096) != 0) {
                        c10 = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i28 = 0;
                    } else {
                        c10 = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i28 = 0;
                    }
                    if (i85 >= 18) {
                        iArr[i74] = iObjectFieldOffset;
                        i74++;
                    }
                    i29 = i86;
                }
                i15 = i99;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                if ((iCharAt11 & 4096) != 0) {
                    c10 = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i28 = 0;
                } else {
                    c10 = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i28 = 0;
                }
                if (i85 >= 18) {
                    iArr[i74] = iObjectFieldOffset;
                    i74++;
                }
                i29 = i86;
            }
            int i112 = i76 + 1;
            iArr3[i76] = iCharAt10;
            int i113 = i76 + 2;
            iArr3[i112] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i29 != 0 ? Integer.MIN_VALUE : 0) | (i85 << 20) | iObjectFieldOffset;
            i76 += 3;
            iArr3[i113] = (i28 << 20) | iObjectFieldOffset2;
            i42 = i26;
            strA = strA;
            c11 = c10;
            c3040o2 = c3040o3;
            length = length;
            i16 = i27;
        }
        return new C3010i2(iArr3, objArr, i11, i13, c3040o2.zza(), false, iArr, i14, i71, c3020k2, r10, b10, abstractC3044p1, c2970a2);
    }

    private static double B(Object obj, long j10) {
        return ((Double) I2.k(obj, j10)).doubleValue();
    }

    private static float C(Object obj, long j10) {
        return ((Float) I2.k(obj, j10)).floatValue();
    }

    private static int D(Object obj, long j10) {
        return ((Integer) I2.k(obj, j10)).intValue();
    }

    private final int E(int i10) {
        return this.f29133a[i10 + 2];
    }

    private final int F(int i10, int i11) {
        int[] iArr = this.f29133a;
        int length = (iArr.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = iArr[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private static int G(int i10) {
        return (i10 >>> 20) & 255;
    }

    private final int H(int i10) {
        return this.f29133a[i10 + 1];
    }

    private static long I(Object obj, long j10) {
        return ((Long) I2.k(obj, j10)).longValue();
    }

    private final G1 J(int i10) {
        int i11 = i10 / 3;
        return (G1) this.f29134b[i11 + i11 + 1];
    }

    private final InterfaceC3045p2 K(int i10) {
        Object[] objArr = this.f29134b;
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        InterfaceC3045p2 interfaceC3045p2 = (InterfaceC3045p2) objArr[i12];
        if (interfaceC3045p2 != null) {
            return interfaceC3045p2;
        }
        InterfaceC3045p2 interfaceC3045p2B = C3030m2.a().b((Class) objArr[i12 + 1]);
        objArr[i12] = interfaceC3045p2B;
        return interfaceC3045p2B;
    }

    private final Object L(int i10) {
        int i11 = i10 / 3;
        return this.f29134b[i11 + i11];
    }

    private final Object M(Object obj, int i10) {
        InterfaceC3045p2 interfaceC3045p2K = K(i10);
        int iH = H(i10) & 1048575;
        if (!r(obj, i10)) {
            return interfaceC3045p2K.e();
        }
        Object object = f29132m.getObject(obj, iH);
        if (u(object)) {
            return object;
        }
        Object objE = interfaceC3045p2K.e();
        if (object != null) {
            interfaceC3045p2K.d(objE, object);
        }
        return objE;
    }

    private final Object N(Object obj, int i10, int i11) {
        InterfaceC3045p2 interfaceC3045p2K = K(i11);
        if (!v(obj, i10, i11)) {
            return interfaceC3045p2K.e();
        }
        Object object = f29132m.getObject(obj, H(i11) & 1048575);
        if (u(object)) {
            return object;
        }
        Object objE = interfaceC3045p2K.e();
        if (object != null) {
            interfaceC3045p2K.d(objE, object);
        }
        return objE;
    }

    private static Field O(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e10) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e10);
        }
    }

    private static void j(Object obj) {
        if (!u(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void k(Object obj, Object obj2, int i10) {
        if (r(obj2, i10)) {
            int iH = H(i10) & 1048575;
            Unsafe unsafe = f29132m;
            long j10 = iH;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f29133a[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC3045p2 interfaceC3045p2K = K(i10);
            if (!r(obj, i10)) {
                if (u(object)) {
                    Object objE = interfaceC3045p2K.e();
                    interfaceC3045p2K.d(objE, object);
                    unsafe.putObject(obj, j10, objE);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!u(object2)) {
                Object objE2 = interfaceC3045p2K.e();
                interfaceC3045p2K.d(objE2, object2);
                unsafe.putObject(obj, j10, objE2);
                object2 = objE2;
            }
            interfaceC3045p2K.d(object2, object);
        }
    }

    private final void l(Object obj, Object obj2, int i10) {
        int[] iArr = this.f29133a;
        int i11 = iArr[i10];
        if (v(obj2, i11, i10)) {
            int iH = H(i10) & 1048575;
            Unsafe unsafe = f29132m;
            long j10 = iH;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC3045p2 interfaceC3045p2K = K(i10);
            if (!v(obj, i11, i10)) {
                if (u(object)) {
                    Object objE = interfaceC3045p2K.e();
                    interfaceC3045p2K.d(objE, object);
                    unsafe.putObject(obj, j10, objE);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                n(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!u(object2)) {
                Object objE2 = interfaceC3045p2K.e();
                interfaceC3045p2K.d(objE2, object2);
                unsafe.putObject(obj, j10, objE2);
                object2 = objE2;
            }
            interfaceC3045p2K.d(object2, object);
        }
    }

    private final void m(Object obj, int i10) {
        int iE = E(i10);
        long j10 = 1048575 & iE;
        if (j10 == 1048575) {
            return;
        }
        I2.v(obj, j10, (1 << (iE >>> 20)) | I2.h(obj, j10));
    }

    private final void n(Object obj, int i10, int i11) {
        I2.v(obj, E(i11) & 1048575, i10);
    }

    private final void o(Object obj, int i10, Object obj2) {
        f29132m.putObject(obj, H(i10) & 1048575, obj2);
        m(obj, i10);
    }

    private final void p(Object obj, int i10, int i11, Object obj2) {
        f29132m.putObject(obj, H(i11) & 1048575, obj2);
        n(obj, i10, i11);
    }

    private final boolean q(Object obj, Object obj2, int i10) {
        return r(obj, i10) == r(obj2, i10);
    }

    private final boolean r(Object obj, int i10) {
        int iE = E(i10);
        long j10 = iE & 1048575;
        if (j10 != 1048575) {
            return ((1 << (iE >>> 20)) & I2.h(obj, j10)) != 0;
        }
        int iH = H(i10);
        long j11 = iH & 1048575;
        switch (G(iH)) {
            case 0:
                return Double.doubleToRawLongBits(I2.f(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(I2.g(obj, j11)) != 0;
            case 2:
                return I2.i(obj, j11) != 0;
            case 3:
                return I2.i(obj, j11) != 0;
            case 4:
                return I2.h(obj, j11) != 0;
            case 5:
                return I2.i(obj, j11) != 0;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return I2.h(obj, j11) != 0;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return I2.B(obj, j11);
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                Object objK = I2.k(obj, j11);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof AbstractC2984d1) {
                    return !AbstractC2984d1.f29088b.equals(objK);
                }
                throw new IllegalArgumentException();
            case 9:
                return I2.k(obj, j11) != null;
            case 10:
                return !AbstractC2984d1.f29088b.equals(I2.k(obj, j11));
            case 11:
                return I2.h(obj, j11) != 0;
            case 12:
                return I2.h(obj, j11) != 0;
            case 13:
                return I2.h(obj, j11) != 0;
            case 14:
                return I2.i(obj, j11) != 0;
            case 15:
                return I2.h(obj, j11) != 0;
            case 16:
                return I2.i(obj, j11) != 0;
            case 17:
                return I2.k(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean s(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return r(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    private static boolean t(Object obj, int i10, InterfaceC3045p2 interfaceC3045p2) {
        return interfaceC3045p2.g(I2.k(obj, i10 & 1048575));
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

    private final boolean v(Object obj, int i10, int i11) {
        return I2.h(obj, (long) (E(i11) & 1048575)) == i10;
    }

    private static boolean w(Object obj, long j10) {
        return ((Boolean) I2.k(obj, j10)).booleanValue();
    }

    private static final void x(int i10, Object obj, O2 o10) throws IOException {
        if (obj instanceof String) {
            o10.s(i10, (String) obj);
        } else {
            o10.J(i10, (AbstractC2984d1) obj);
        }
    }

    static C2 z(Object obj) {
        D1 d10 = (D1) obj;
        C2 c10 = d10.zzc;
        if (c10 != C2.c()) {
            return c10;
        }
        C2 c2F = C2.f();
        d10.zzc = c2F;
        return c2F;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final int a(Object obj) {
        int i10;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i11;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f29133a;
            if (i12 >= iArr.length) {
                int iHashCode = (i13 * 53) + ((D1) obj).zzc.hashCode();
                return this.f29138f ? (iHashCode * 53) + ((A1) obj).zzb.f29195a.hashCode() : iHashCode;
            }
            int iH = H(i12);
            int i14 = 1048575 & iH;
            int iG = G(iH);
            int i15 = iArr[i12];
            long j10 = i14;
            int iHashCode2 = 37;
            switch (iG) {
                case 0:
                    i10 = i13 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(I2.f(obj, j10));
                    byte[] bArr = J1.f28800b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 1:
                    i10 = i13 * 53;
                    iFloatToIntBits = Float.floatToIntBits(I2.g(obj, j10));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 2:
                    i10 = i13 * 53;
                    jDoubleToLongBits = I2.i(obj, j10);
                    byte[] bArr2 = J1.f28800b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 3:
                    i10 = i13 * 53;
                    jDoubleToLongBits = I2.i(obj, j10);
                    byte[] bArr3 = J1.f28800b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 4:
                    i10 = i13 * 53;
                    iFloatToIntBits = I2.h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 5:
                    i10 = i13 * 53;
                    jDoubleToLongBits = I2.i(obj, j10);
                    byte[] bArr4 = J1.f28800b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    i10 = i13 * 53;
                    iFloatToIntBits = I2.h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    i10 = i13 * 53;
                    iFloatToIntBits = J1.a(I2.B(obj, j10));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    i10 = i13 * 53;
                    iFloatToIntBits = ((String) I2.k(obj, j10)).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 9:
                    i11 = i13 * 53;
                    Object objK = I2.k(obj, j10);
                    if (objK != null) {
                        iHashCode2 = objK.hashCode();
                    }
                    i13 = i11 + iHashCode2;
                    break;
                case 10:
                    i10 = i13 * 53;
                    iFloatToIntBits = I2.k(obj, j10).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 11:
                    i10 = i13 * 53;
                    iFloatToIntBits = I2.h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 12:
                    i10 = i13 * 53;
                    iFloatToIntBits = I2.h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 13:
                    i10 = i13 * 53;
                    iFloatToIntBits = I2.h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 14:
                    i10 = i13 * 53;
                    jDoubleToLongBits = I2.i(obj, j10);
                    byte[] bArr5 = J1.f28800b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 15:
                    i10 = i13 * 53;
                    iFloatToIntBits = I2.h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 16:
                    i10 = i13 * 53;
                    jDoubleToLongBits = I2.i(obj, j10);
                    byte[] bArr6 = J1.f28800b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 17:
                    i11 = i13 * 53;
                    Object objK2 = I2.k(obj, j10);
                    if (objK2 != null) {
                        iHashCode2 = objK2.hashCode();
                    }
                    i13 = i11 + iHashCode2;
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
                    i10 = i13 * 53;
                    iFloatToIntBits = I2.k(obj, j10).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 50:
                    i10 = i13 * 53;
                    iFloatToIntBits = I2.k(obj, j10).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 51:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(B(obj, j10));
                        byte[] bArr7 = J1.f28800b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = Float.floatToIntBits(C(obj, j10));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr8 = J1.f28800b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr9 = J1.f28800b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr10 = J1.f28800b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = J1.a(w(obj, j10));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = ((String) I2.k(obj, j10)).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = I2.k(obj, j10).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = I2.k(obj, j10).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr11 = J1.f28800b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr12 = J1.f28800b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = I2.k(obj, j10).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
            }
            i12 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final void b(Object obj) {
        if (u(obj)) {
            if (obj instanceof D1) {
                D1 d10 = (D1) obj;
                d10.B(Integer.MAX_VALUE);
                d10.zza = 0;
                d10.z();
            }
            int[] iArr = this.f29133a;
            for (int i10 = 0; i10 < iArr.length; i10 += 3) {
                int iH = H(i10);
                int i11 = 1048575 & iH;
                int iG = G(iH);
                long j10 = i11;
                if (iG != 9) {
                    if (iG != 60 && iG != 68) {
                        switch (iG) {
                            case 17:
                                if (r(obj, i10)) {
                                    K(i10).b(f29132m.getObject(obj, j10));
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
                                ((I1) I2.k(obj, j10)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = f29132m;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((Z1) object).e();
                                    unsafe.putObject(obj, j10, object);
                                }
                                break;
                        }
                    } else if (v(obj, iArr[i10], i10)) {
                        K(i10).b(f29132m.getObject(obj, j10));
                    }
                } else if (r(obj, i10)) {
                    K(i10).b(f29132m.getObject(obj, j10));
                }
            }
            this.f29142j.b(obj);
            if (this.f29138f) {
                this.f29143k.a(obj);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:144:0x03ac A[PHI: r17
  0x03ac: PHI (r17v46 int) = (r17v29 int), (r17v30 int), (r17v33 int), (r17v39 int), (r17v40 int), (r17v43 int), (r17v47 int) binds: [B:211:0x056c, B:207:0x054e, B:201:0x0515, B:159:0x041d, B:155:0x0401, B:149:0x03cb, B:143:0x03aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:182:0x04b1 A[PHI: r17
  0x04b1: PHI (r17v35 int) = (r17v28 int), (r17v36 int) binds: [B:215:0x058a, B:181:0x04af] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final int c(Object obj) {
        int i10;
        int i11;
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
        C3010i2<T> c3010i2 = this;
        int i12 = 1;
        Unsafe unsafe = f29132m;
        int i13 = 0;
        int i14 = 0;
        int iC18 = 0;
        int i15 = 1048575;
        while (true) {
            int[] iArr = c3010i2.f29133a;
            if (i13 >= iArr.length) {
                int iA = iC18 + ((D1) obj).zzc.a();
                if (!c3010i2.f29138f) {
                    return iA;
                }
                C3089y2 c3089y2 = ((A1) obj).zzb.f29195a;
                int iC19 = c3089y2.c();
                int iC20 = 0;
                for (int i16 = 0; i16 < iC19; i16++) {
                    Map.Entry entryG = c3089y2.g(i16);
                    iC20 += C3063t1.c((InterfaceC3058s1) ((C3064t2) entryG).a(), entryG.getValue());
                }
                for (Map.Entry entry : c3089y2.d()) {
                    iC20 += C3063t1.c((InterfaceC3058s1) entry.getKey(), entry.getValue());
                }
                return iA + iC20;
            }
            int iH = c3010i2.H(i13);
            int iG3 = G(iH);
            int i17 = iArr[i13];
            int i18 = iArr[i13 + 2];
            int i19 = i18 & 1048575;
            if (iG3 <= 17) {
                if (i19 != i15) {
                    i14 = i19 == 1048575 ? 0 : unsafe.getInt(obj, i19);
                    i15 = i19;
                }
                i10 = i12 << (i18 >>> 20);
            } else {
                i10 = 0;
            }
            int i20 = iH & 1048575;
            if (iG3 >= EnumC3073v1.f29216V.zza()) {
                EnumC3073v1.f29245q0.zza();
            }
            long j10 = i20;
            switch (iG3) {
                case 0:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        iC18 += AbstractC3014j1.c(i17 << 3) + 8;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 1:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        iC = AbstractC3014j1.c(i17 << 3);
                        iC4 = iC + 4;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 2:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        iC2 = AbstractC3014j1.c(i17 << 3);
                        iD = AbstractC3014j1.d(j11);
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 3:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        long j12 = unsafe.getLong(obj, j10);
                        iC2 = AbstractC3014j1.c(i17 << 3);
                        iD = AbstractC3014j1.d(j12);
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 4:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        long j13 = unsafe.getInt(obj, j10);
                        iC2 = AbstractC3014j1.c(i17 << 3);
                        iD = AbstractC3014j1.d(j13);
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 5:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        iC3 = AbstractC3014j1.c(i17 << 3);
                        iC4 = iC3 + 8;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        iC = AbstractC3014j1.c(i17 << 3);
                        iC4 = iC + 4;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        iC4 = AbstractC3014j1.c(i17 << 3) + 1;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        int i21 = i17 << 3;
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof AbstractC2984d1) {
                            iC5 = AbstractC3014j1.c(i21);
                            iG = ((AbstractC2984d1) object).g();
                            iC6 = AbstractC3014j1.c(iG);
                            iC4 = iC5 + iC6 + iG;
                            iC18 += iC4;
                        } else {
                            iC2 = AbstractC3014j1.c(i21);
                            iD = AbstractC3014j1.b((String) object);
                            iC4 = iC2 + iD;
                            iC18 += iC4;
                        }
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 9:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        iM = C3054r2.m(i17, unsafe.getObject(obj, j10), c3010i2.K(i13));
                        iC18 += iM;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 10:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        AbstractC2984d1 abstractC2984d1 = (AbstractC2984d1) unsafe.getObject(obj, j10);
                        iC5 = AbstractC3014j1.c(i17 << 3);
                        iG = abstractC2984d1.g();
                        iC6 = AbstractC3014j1.c(iG);
                        iC4 = iC5 + iC6 + iG;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 11:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        int i22 = unsafe.getInt(obj, j10);
                        iC2 = AbstractC3014j1.c(i17 << 3);
                        iD = AbstractC3014j1.c(i22);
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 12:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        long j14 = unsafe.getInt(obj, j10);
                        iC2 = AbstractC3014j1.c(i17 << 3);
                        iD = AbstractC3014j1.d(j14);
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 13:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        iC = AbstractC3014j1.c(i17 << 3);
                        iC4 = iC + 4;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 14:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        iC3 = AbstractC3014j1.c(i17 << 3);
                        iC4 = iC3 + 8;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 15:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        int i23 = unsafe.getInt(obj, j10);
                        iC2 = AbstractC3014j1.c(i17 << 3);
                        iD = AbstractC3014j1.c((i23 >> 31) ^ (i23 + i23));
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 16:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        long j15 = unsafe.getLong(obj, j10);
                        iC2 = AbstractC3014j1.c(i17 << 3);
                        iD = AbstractC3014j1.d((j15 >> 63) ^ (j15 + j15));
                        iC4 = iC2 + iD;
                        iC18 += iC4;
                    }
                    c3010i2 = this;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 17:
                    i11 = i12;
                    if (c3010i2.s(obj, i13, i15, i14, i10)) {
                        iM = AbstractC3014j1.B(i17, (InterfaceC2995f2) unsafe.getObject(obj, j10), c3010i2.K(i13));
                        iC18 += iM;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 18:
                    i11 = i12;
                    iM = C3054r2.i(i17, (List) unsafe.getObject(obj, j10), false);
                    iC18 += iM;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 19:
                    i11 = i12;
                    iM = C3054r2.g(i17, (List) unsafe.getObject(obj, j10), false);
                    iC18 += iM;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 20:
                    i11 = i12;
                    List list = (List) unsafe.getObject(obj, j10);
                    int i24 = C3054r2.f29190b;
                    if (list.size() == 0) {
                        iL = 0;
                    } else {
                        iL = C3054r2.l(list) + (list.size() * AbstractC3014j1.c(i17 << 3));
                    }
                    iC18 += iL;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 21:
                    i11 = i12;
                    List list2 = (List) unsafe.getObject(obj, j10);
                    int i25 = C3054r2.f29190b;
                    size = list2.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C3054r2.q(list2);
                        iC7 = AbstractC3014j1.c(i17 << 3);
                        iM = iQ + (size * iC7);
                    }
                    iC18 += iM;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 22:
                    i11 = i12;
                    List list3 = (List) unsafe.getObject(obj, j10);
                    int i26 = C3054r2.f29190b;
                    size = list3.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C3054r2.k(list3);
                        iC7 = AbstractC3014j1.c(i17 << 3);
                        iM = iQ + (size * iC7);
                    }
                    iC18 += iM;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 23:
                    i11 = i12;
                    iM = C3054r2.i(i17, (List) unsafe.getObject(obj, j10), false);
                    iC18 += iM;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 24:
                    i11 = i12;
                    iM = C3054r2.g(i17, (List) unsafe.getObject(obj, j10), false);
                    iC18 += iM;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 25:
                    i11 = i12;
                    List list4 = (List) unsafe.getObject(obj, j10);
                    int i27 = C3054r2.f29190b;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iM = 0;
                    } else {
                        iM = size2 * (AbstractC3014j1.c(i17 << 3) + 1);
                    }
                    iC18 += iM;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 26:
                    i11 = i12;
                    List list5 = (List) unsafe.getObject(obj, j10);
                    int i28 = C3054r2.f29190b;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iL = 0;
                    } else {
                        iL = AbstractC3014j1.c(i17 << 3) * size3;
                        if (list5 instanceof Q1) {
                            Q1 q10 = (Q1) list5;
                            for (int i29 = 0; i29 < size3; i29++) {
                                Object objZza = q10.zza();
                                if (objZza instanceof AbstractC2984d1) {
                                    int iG4 = ((AbstractC2984d1) objZza).g();
                                    iL += AbstractC3014j1.c(iG4) + iG4;
                                } else {
                                    iL += AbstractC3014j1.b((String) objZza);
                                }
                            }
                        } else {
                            for (int i30 = 0; i30 < size3; i30++) {
                                Object obj2 = list5.get(i30);
                                if (obj2 instanceof AbstractC2984d1) {
                                    int iG5 = ((AbstractC2984d1) obj2).g();
                                    iL += AbstractC3014j1.c(iG5) + iG5;
                                } else {
                                    iL += AbstractC3014j1.b((String) obj2);
                                }
                            }
                        }
                    }
                    iC18 += iL;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 27:
                    i11 = i12;
                    List list6 = (List) unsafe.getObject(obj, j10);
                    InterfaceC3045p2 interfaceC3045p2K = c3010i2.K(i13);
                    int i31 = C3054r2.f29190b;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iC8 = 0;
                    } else {
                        iC8 = AbstractC3014j1.c(i17 << 3) * size4;
                        for (int i32 = 0; i32 < size4; i32++) {
                            Object obj3 = list6.get(i32);
                            if (obj3 instanceof P1) {
                                int iA2 = ((P1) obj3).a();
                                iC8 += AbstractC3014j1.c(iA2) + iA2;
                            } else {
                                iC8 += AbstractC3014j1.a((InterfaceC2995f2) obj3, interfaceC3045p2K);
                            }
                        }
                    }
                    iC18 += iC8;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 28:
                    i11 = i12;
                    List list7 = (List) unsafe.getObject(obj, j10);
                    int i33 = C3054r2.f29190b;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iC9 = 0;
                    } else {
                        iC9 = size5 * AbstractC3014j1.c(i17 << 3);
                        for (int i34 = 0; i34 < list7.size(); i34++) {
                            int iG6 = ((AbstractC2984d1) list7.get(i34)).g();
                            iC9 += AbstractC3014j1.c(iG6) + iG6;
                        }
                    }
                    iC18 += iC9;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 29:
                    i11 = i12;
                    List list8 = (List) unsafe.getObject(obj, j10);
                    int i35 = C3054r2.f29190b;
                    size = list8.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C3054r2.p(list8);
                        iC7 = AbstractC3014j1.c(i17 << 3);
                        iM = iQ + (size * iC7);
                    }
                    iC18 += iM;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 30:
                    i11 = i12;
                    List list9 = (List) unsafe.getObject(obj, j10);
                    int i36 = C3054r2.f29190b;
                    size = list9.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C3054r2.f(list9);
                        iC7 = AbstractC3014j1.c(i17 << 3);
                        iM = iQ + (size * iC7);
                    }
                    iC18 += iM;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 31:
                    i11 = i12;
                    iM = C3054r2.g(i17, (List) unsafe.getObject(obj, j10), false);
                    iC18 += iM;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 32:
                    i11 = i12;
                    iM = C3054r2.i(i17, (List) unsafe.getObject(obj, j10), false);
                    iC18 += iM;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 33:
                    i11 = i12;
                    List list10 = (List) unsafe.getObject(obj, j10);
                    int i37 = C3054r2.f29190b;
                    size = list10.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C3054r2.n(list10);
                        iC7 = AbstractC3014j1.c(i17 << 3);
                        iM = iQ + (size * iC7);
                    }
                    iC18 += iM;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 34:
                    i11 = i12;
                    List list11 = (List) unsafe.getObject(obj, j10);
                    int i38 = C3054r2.f29190b;
                    size = list11.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C3054r2.o(list11);
                        iC7 = AbstractC3014j1.c(i17 << 3);
                        iM = iQ + (size * iC7);
                    }
                    iC18 += iM;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 35:
                    i11 = i12;
                    iJ = C3054r2.j((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 36:
                    i11 = i12;
                    iJ = C3054r2.h((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 37:
                    i11 = i12;
                    iJ = C3054r2.l((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 38:
                    i11 = i12;
                    iJ = C3054r2.q((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 39:
                    i11 = i12;
                    iJ = C3054r2.k((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 40:
                    i11 = i12;
                    iJ = C3054r2.j((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 41:
                    i11 = i12;
                    iJ = C3054r2.h((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 42:
                    i11 = i12;
                    List list12 = (List) unsafe.getObject(obj, j10);
                    int i39 = C3054r2.f29190b;
                    iJ = list12.size();
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 43:
                    i11 = i12;
                    iJ = C3054r2.p((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 44:
                    i11 = i12;
                    iJ = C3054r2.f((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 45:
                    i11 = i12;
                    iJ = C3054r2.h((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 46:
                    i11 = i12;
                    iJ = C3054r2.j((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 47:
                    i11 = i12;
                    iJ = C3054r2.n((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 48:
                    i11 = i12;
                    iJ = C3054r2.o((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC3014j1.c(i17 << 3);
                        iC11 = AbstractC3014j1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC18 += iC9;
                    }
                    i13 += 3;
                    i12 = i11;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j10);
                    InterfaceC3045p2 interfaceC3045p2K2 = c3010i2.K(i13);
                    int i40 = C3054r2.f29190b;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iB = 0;
                    } else {
                        int i41 = 0;
                        iB = 0;
                        while (i41 < size6) {
                            iB += AbstractC3014j1.B(i17, (InterfaceC2995f2) list13.get(i41), interfaceC3045p2K2);
                            i41++;
                            i12 = i12;
                        }
                    }
                    i11 = i12;
                    iC18 += iB;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 50:
                    Z1 z10 = (Z1) unsafe.getObject(obj, j10);
                    if (!z10.isEmpty()) {
                        Iterator it = z10.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            entry2.getKey();
                            entry2.getValue();
                            throw null;
                        }
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 51:
                    if (c3010i2.v(obj, i17, i13)) {
                        iC12 = AbstractC3014j1.c(i17 << 3);
                        iC15 = iC12 + 8;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 52:
                    if (c3010i2.v(obj, i17, i13)) {
                        iC13 = AbstractC3014j1.c(i17 << 3);
                        iC15 = iC13 + 4;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 53:
                    if (c3010i2.v(obj, i17, i13)) {
                        long jI = I(obj, j10);
                        iC14 = AbstractC3014j1.c(i17 << 3);
                        iD2 = AbstractC3014j1.d(jI);
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 54:
                    if (c3010i2.v(obj, i17, i13)) {
                        long jI2 = I(obj, j10);
                        iC14 = AbstractC3014j1.c(i17 << 3);
                        iD2 = AbstractC3014j1.d(jI2);
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 55:
                    if (c3010i2.v(obj, i17, i13)) {
                        long jD = D(obj, j10);
                        iC14 = AbstractC3014j1.c(i17 << 3);
                        iD2 = AbstractC3014j1.d(jD);
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 56:
                    if (c3010i2.v(obj, i17, i13)) {
                        iC12 = AbstractC3014j1.c(i17 << 3);
                        iC15 = iC12 + 8;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 57:
                    if (c3010i2.v(obj, i17, i13)) {
                        iC13 = AbstractC3014j1.c(i17 << 3);
                        iC15 = iC13 + 4;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 58:
                    if (c3010i2.v(obj, i17, i13)) {
                        iC15 = AbstractC3014j1.c(i17 << 3) + i12;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 59:
                    if (c3010i2.v(obj, i17, i13)) {
                        int i42 = i17 << 3;
                        Object object2 = unsafe.getObject(obj, j10);
                        if (object2 instanceof AbstractC2984d1) {
                            iC16 = AbstractC3014j1.c(i42);
                            iG2 = ((AbstractC2984d1) object2).g();
                            iC17 = AbstractC3014j1.c(iG2);
                            iC15 = iC16 + iC17 + iG2;
                            iC18 += iC15;
                        } else {
                            iC14 = AbstractC3014j1.c(i42);
                            iD2 = AbstractC3014j1.b((String) object2);
                            iC15 = iC14 + iD2;
                            iC18 += iC15;
                        }
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 60:
                    if (c3010i2.v(obj, i17, i13)) {
                        iC15 = C3054r2.m(i17, unsafe.getObject(obj, j10), c3010i2.K(i13));
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 61:
                    if (c3010i2.v(obj, i17, i13)) {
                        AbstractC2984d1 abstractC2984d2 = (AbstractC2984d1) unsafe.getObject(obj, j10);
                        iC16 = AbstractC3014j1.c(i17 << 3);
                        iG2 = abstractC2984d2.g();
                        iC17 = AbstractC3014j1.c(iG2);
                        iC15 = iC16 + iC17 + iG2;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 62:
                    if (c3010i2.v(obj, i17, i13)) {
                        int iD3 = D(obj, j10);
                        iC14 = AbstractC3014j1.c(i17 << 3);
                        iD2 = AbstractC3014j1.c(iD3);
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 63:
                    if (c3010i2.v(obj, i17, i13)) {
                        long jD2 = D(obj, j10);
                        iC14 = AbstractC3014j1.c(i17 << 3);
                        iD2 = AbstractC3014j1.d(jD2);
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 64:
                    if (c3010i2.v(obj, i17, i13)) {
                        iC13 = AbstractC3014j1.c(i17 << 3);
                        iC15 = iC13 + 4;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 65:
                    if (c3010i2.v(obj, i17, i13)) {
                        iC12 = AbstractC3014j1.c(i17 << 3);
                        iC15 = iC12 + 8;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 66:
                    if (c3010i2.v(obj, i17, i13)) {
                        int iD4 = D(obj, j10);
                        iC14 = AbstractC3014j1.c(i17 << 3);
                        iD2 = AbstractC3014j1.c((iD4 >> 31) ^ (iD4 + iD4));
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 67:
                    if (c3010i2.v(obj, i17, i13)) {
                        long jI3 = I(obj, j10);
                        iC14 = AbstractC3014j1.c(i17 << 3);
                        iD2 = AbstractC3014j1.d((jI3 >> 63) ^ (jI3 + jI3));
                        iC15 = iC14 + iD2;
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                case 68:
                    if (c3010i2.v(obj, i17, i13)) {
                        iC15 = AbstractC3014j1.B(i17, (InterfaceC2995f2) unsafe.getObject(obj, j10), c3010i2.K(i13));
                        iC18 += iC15;
                    }
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
                default:
                    i11 = i12;
                    i13 += 3;
                    i12 = i11;
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final void d(Object obj, Object obj2) {
        j(obj);
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f29133a;
            if (i10 >= iArr.length) {
                C3054r2.u(this.f29142j, obj, obj2);
                if (this.f29138f) {
                    C3054r2.t(this.f29143k, obj, obj2);
                    return;
                }
                return;
            }
            int iH = H(i10);
            int i11 = 1048575 & iH;
            int iG = G(iH);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iG) {
                case 0:
                    if (r(obj2, i10)) {
                        I2.t(obj, j10, I2.f(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 1:
                    if (r(obj2, i10)) {
                        I2.u(obj, j10, I2.g(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 2:
                    if (r(obj2, i10)) {
                        I2.w(obj, j10, I2.i(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 3:
                    if (r(obj2, i10)) {
                        I2.w(obj, j10, I2.i(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 4:
                    if (r(obj2, i10)) {
                        I2.v(obj, j10, I2.h(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 5:
                    if (r(obj2, i10)) {
                        I2.w(obj, j10, I2.i(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (r(obj2, i10)) {
                        I2.v(obj, j10, I2.h(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (r(obj2, i10)) {
                        I2.r(obj, j10, I2.B(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (r(obj2, i10)) {
                        I2.x(obj, j10, I2.k(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 9:
                    k(obj, obj2, i10);
                    break;
                case 10:
                    if (r(obj2, i10)) {
                        I2.x(obj, j10, I2.k(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 11:
                    if (r(obj2, i10)) {
                        I2.v(obj, j10, I2.h(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 12:
                    if (r(obj2, i10)) {
                        I2.v(obj, j10, I2.h(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 13:
                    if (r(obj2, i10)) {
                        I2.v(obj, j10, I2.h(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 14:
                    if (r(obj2, i10)) {
                        I2.w(obj, j10, I2.i(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 15:
                    if (r(obj2, i10)) {
                        I2.v(obj, j10, I2.h(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 16:
                    if (r(obj2, i10)) {
                        I2.w(obj, j10, I2.i(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 17:
                    k(obj, obj2, i10);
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
                    I1 i1F = (I1) I2.k(obj, j10);
                    I1 i13 = (I1) I2.k(obj2, j10);
                    int size = i1F.size();
                    int size2 = i13.size();
                    if (size > 0 && size2 > 0) {
                        if (!i1F.c()) {
                            i1F = i1F.f(size2 + size);
                        }
                        i1F.addAll(i13);
                    }
                    if (size > 0) {
                        i13 = i1F;
                    }
                    I2.x(obj, j10, i13);
                    break;
                case 50:
                    int i14 = C3054r2.f29190b;
                    I2.x(obj, j10, C2970a2.a(I2.k(obj, j10), I2.k(obj2, j10)));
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
                    if (v(obj2, i12, i10)) {
                        I2.x(obj, j10, I2.k(obj2, j10));
                        n(obj, i12, i10);
                    }
                    break;
                case 60:
                    l(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (v(obj2, i12, i10)) {
                        I2.x(obj, j10, I2.k(obj2, j10));
                        n(obj, i12, i10);
                    }
                    break;
                case 68:
                    l(obj, obj2, i10);
                    break;
            }
            i10 += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final Object e() {
        return ((D1) this.f29137e).s();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final boolean f(Object obj, Object obj2) {
        boolean zE;
        for (int i10 = 0; i10 < this.f29133a.length; i10 += 3) {
            int iH = H(i10);
            long j10 = iH & 1048575;
            switch (G(iH)) {
                case 0:
                    if (!q(obj, obj2, i10) || Double.doubleToLongBits(I2.f(obj, j10)) != Double.doubleToLongBits(I2.f(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!q(obj, obj2, i10) || Float.floatToIntBits(I2.g(obj, j10)) != Float.floatToIntBits(I2.g(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!q(obj, obj2, i10) || I2.i(obj, j10) != I2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!q(obj, obj2, i10) || I2.i(obj, j10) != I2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!q(obj, obj2, i10) || I2.h(obj, j10) != I2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!q(obj, obj2, i10) || I2.i(obj, j10) != I2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (!q(obj, obj2, i10) || I2.h(obj, j10) != I2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (!q(obj, obj2, i10) || I2.B(obj, j10) != I2.B(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (!q(obj, obj2, i10) || !C3054r2.e(I2.k(obj, j10), I2.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!q(obj, obj2, i10) || !C3054r2.e(I2.k(obj, j10), I2.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!q(obj, obj2, i10) || !C3054r2.e(I2.k(obj, j10), I2.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!q(obj, obj2, i10) || I2.h(obj, j10) != I2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!q(obj, obj2, i10) || I2.h(obj, j10) != I2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!q(obj, obj2, i10) || I2.h(obj, j10) != I2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!q(obj, obj2, i10) || I2.i(obj, j10) != I2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!q(obj, obj2, i10) || I2.h(obj, j10) != I2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!q(obj, obj2, i10) || I2.i(obj, j10) != I2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!q(obj, obj2, i10) || !C3054r2.e(I2.k(obj, j10), I2.k(obj2, j10))) {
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
                    zE = C3054r2.e(I2.k(obj, j10), I2.k(obj2, j10));
                    break;
                case 50:
                    zE = C3054r2.e(I2.k(obj, j10), I2.k(obj2, j10));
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
                    long jE = E(i10) & 1048575;
                    if (I2.h(obj, jE) != I2.h(obj2, jE) || !C3054r2.e(I2.k(obj, j10), I2.k(obj2, j10))) {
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
        if (this.f29138f) {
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
    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final boolean g(Object obj) {
        int i10;
        int i11;
        List list;
        InterfaceC3045p2 interfaceC3045p2K;
        int i12;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i14 < this.f29140h) {
            int[] iArr = this.f29139g;
            int[] iArr2 = this.f29133a;
            int i16 = iArr[i14];
            int i17 = iArr2[i16];
            int iH = H(i16);
            int i18 = iArr2[i16 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i15) {
                if (i19 != 1048575) {
                    i13 = f29132m.getInt(obj, i19);
                }
                i11 = i13;
                i10 = i19;
            } else {
                int i21 = i13;
                i10 = i15;
                i11 = i21;
            }
            if ((268435456 & iH) != 0 && !s(obj, i16, i10, i11, i20)) {
                return false;
            }
            int iG = G(iH);
            if (iG == 9 || iG == 17) {
                if (s(obj, i16, i10, i11, i20) && !t(obj, iH, K(i16))) {
                    return false;
                }
            } else if (iG == 27) {
                list = (List) I2.k(obj, iH & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    interfaceC3045p2K = K(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!interfaceC3045p2K.g(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iG == 60 || iG == 68) {
                if (v(obj, i17, i16) && !t(obj, iH, K(i16))) {
                    return false;
                }
            } else if (iG == 49) {
                list = (List) I2.k(obj, iH & 1048575);
                if (list.isEmpty()) {
                    interfaceC3045p2K = K(i16);
                    while (i12 < list.size()) {
                        if (!interfaceC3045p2K.g(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iG == 50 && !((Z1) I2.k(obj, iH & 1048575)).isEmpty()) {
                throw null;
            }
            i14++;
            i15 = i10;
            i13 = i11;
        }
        return !this.f29138f || ((A1) obj).zzb.i();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final void h(Object obj, O2 o10) throws IOException {
        Map.Entry entry;
        int i10;
        C3010i2<T> c3010i2 = this;
        if (c3010i2.f29138f) {
            C3063t1 c3063t1 = ((A1) obj).zzb;
            if (c3063t1.f29195a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c3063t1.f().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = c3010i2.f29133a;
        Unsafe unsafe = f29132m;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < iArr.length) {
            int iH = c3010i2.H(i13);
            int iG = G(iH);
            int i15 = iArr[i13];
            if (iG <= 17) {
                int i16 = iArr[i13 + 2];
                int i17 = i16 & i11;
                if (i17 != i12) {
                    i14 = i17 == i11 ? 0 : unsafe.getInt(obj, i17);
                    i12 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j10 = iH & i11;
            switch (iG) {
                case 0:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.g(i15, I2.f(obj, j10));
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 1:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.o(i15, I2.g(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 2:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.c(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 3:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.H(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 4:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.f(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 5:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.r(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.k(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.b(i15, I2.B(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        x(i15, unsafe.getObject(obj, j10), o10);
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 9:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.K(i15, unsafe.getObject(obj, j10), c3010i2.K(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 10:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.J(i15, (AbstractC2984d1) unsafe.getObject(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 11:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.z(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 12:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.m(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 13:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.w(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 14:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.C(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 15:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.x(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 16:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.u(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 17:
                    if (c3010i2.s(obj, i13, i12, i14, i10)) {
                        o10.I(i15, unsafe.getObject(obj, j10), c3010i2.K(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 18:
                    C3054r2.w(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 19:
                    C3054r2.A(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 20:
                    C3054r2.C(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 21:
                    C3054r2.d(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 22:
                    C3054r2.B(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 23:
                    C3054r2.z(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 24:
                    C3054r2.y(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 25:
                    C3054r2.v(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 26:
                    int i18 = iArr[i13];
                    List list = (List) unsafe.getObject(obj, j10);
                    int i19 = C3054r2.f29190b;
                    if (list != null && !list.isEmpty()) {
                        o10.G(i18, list);
                    }
                    break;
                case 27:
                    int i20 = iArr[i13];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    InterfaceC3045p2 interfaceC3045p2K = c3010i2.K(i13);
                    int i21 = C3054r2.f29190b;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i22 = 0; i22 < list2.size(); i22++) {
                            ((C3019k1) o10).K(i20, list2.get(i22), interfaceC3045p2K);
                        }
                    }
                    break;
                case 28:
                    int i23 = iArr[i13];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    int i24 = C3054r2.f29190b;
                    if (list3 != null && !list3.isEmpty()) {
                        o10.a(i23, list3);
                    }
                    break;
                case 29:
                    C3054r2.c(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 30:
                    C3054r2.x(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 31:
                    C3054r2.D(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 32:
                    C3054r2.E(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 33:
                    C3054r2.a(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 34:
                    C3054r2.b(iArr[i13], (List) unsafe.getObject(obj, j10), o10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c3010i2 = this;
                    break;
                case 35:
                    C3054r2.w(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 36:
                    C3054r2.A(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 37:
                    C3054r2.C(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 38:
                    C3054r2.d(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 39:
                    C3054r2.B(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 40:
                    C3054r2.z(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 41:
                    C3054r2.y(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 42:
                    C3054r2.v(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 43:
                    C3054r2.c(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 44:
                    C3054r2.x(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 45:
                    C3054r2.D(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 46:
                    C3054r2.E(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 47:
                    C3054r2.a(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 48:
                    C3054r2.b(iArr[i13], (List) unsafe.getObject(obj, j10), o10, true);
                    break;
                case 49:
                    int i25 = iArr[i13];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    InterfaceC3045p2 interfaceC3045p2K2 = c3010i2.K(i13);
                    int i26 = C3054r2.f29190b;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i27 = 0; i27 < list4.size(); i27++) {
                            ((C3019k1) o10).I(i25, list4.get(i27), interfaceC3045p2K2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j10) != null) {
                        throw null;
                    }
                    break;
                case 51:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.g(i15, B(obj, j10));
                    }
                    break;
                case 52:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.o(i15, C(obj, j10));
                    }
                    break;
                case 53:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.c(i15, I(obj, j10));
                    }
                    break;
                case 54:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.H(i15, I(obj, j10));
                    }
                    break;
                case 55:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.f(i15, D(obj, j10));
                    }
                    break;
                case 56:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.r(i15, I(obj, j10));
                    }
                    break;
                case 57:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.k(i15, D(obj, j10));
                    }
                    break;
                case 58:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.b(i15, w(obj, j10));
                    }
                    break;
                case 59:
                    if (c3010i2.v(obj, i15, i13)) {
                        x(i15, unsafe.getObject(obj, j10), o10);
                    }
                    break;
                case 60:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.K(i15, unsafe.getObject(obj, j10), c3010i2.K(i13));
                    }
                    break;
                case 61:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.J(i15, (AbstractC2984d1) unsafe.getObject(obj, j10));
                    }
                    break;
                case 62:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.z(i15, D(obj, j10));
                    }
                    break;
                case 63:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.m(i15, D(obj, j10));
                    }
                    break;
                case 64:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.w(i15, D(obj, j10));
                    }
                    break;
                case 65:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.C(i15, I(obj, j10));
                    }
                    break;
                case 66:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.x(i15, D(obj, j10));
                    }
                    break;
                case 67:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.u(i15, I(obj, j10));
                    }
                    break;
                case 68:
                    if (c3010i2.v(obj, i15, i13)) {
                        o10.I(i15, unsafe.getObject(obj, j10), c3010i2.K(i13));
                    }
                    break;
            }
            i13 += 3;
            i11 = 1048575;
            c3010i2 = this;
        }
        if (entry != null) {
            throw null;
        }
        ((D1) obj).zzc.l(o10);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final void i(Object obj, byte[] bArr, int i10, int i11, Q0 q10) throws IOException {
        y(obj, bArr, i10, i11, 0, q10);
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C3010i2.y(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.Q0):int");
    }
}
