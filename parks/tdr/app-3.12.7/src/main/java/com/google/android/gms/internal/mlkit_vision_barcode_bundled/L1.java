package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class L1<T> implements InterfaceC2846b2<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f27795l = new int[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Unsafe f27796m = C2945v2.l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f27797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f27798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final I1 f27801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f27802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f27803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f27804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f27805i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AbstractC2911o2 f27806j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Q0 f27807k;

    private L1(int[] iArr, Object[] objArr, int i10, int i11, I1 i12, boolean z10, int[] iArr2, int i13, int i14, O1 o10, C2939u1 c2939u1, AbstractC2911o2 abstractC2911o2, Q0 q10, D1 d10) {
        this.f27797a = iArr;
        this.f27798b = objArr;
        this.f27799c = i10;
        this.f27800d = i11;
        boolean z11 = false;
        if (q10 != null && (i12 instanceof AbstractC2845b1)) {
            z11 = true;
        }
        this.f27802f = z11;
        this.f27803g = iArr2;
        this.f27804h = i13;
        this.f27805i = i14;
        this.f27806j = abstractC2911o2;
        this.f27807k = q10;
        this.f27801e = i12;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0274  */
    /* JADX WARN: Code duplicated, block: B:131:0x028c  */
    /* JADX WARN: Code duplicated, block: B:132:0x028f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03b0  */
    static L1 A(Class cls, F1 f10, O1 o10, C2939u1 c2939u1, AbstractC2911o2 abstractC2911o2, Q0 q10, D1 d10) {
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
        if (!(f10 instanceof S1)) {
            throw null;
        }
        S1 s10 = (S1) f10;
        String strA = s10.a();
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
            iArr = f27795l;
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
        Unsafe unsafe = f27796m;
        Object[] objArrB = s10.b();
        Class<?> cls2 = s10.zza().getClass();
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
            S1 s11 = s10;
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
                    } else if (s11.c() == 1 || i86 != 0) {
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
                            if (s11.c() == 1 || i86 != 0) {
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
            s10 = s11;
            length = length;
            i16 = i27;
        }
        return new L1(iArr3, objArr, i11, i13, s10.zza(), false, iArr, i14, i71, o10, c2939u1, abstractC2911o2, q10, d10);
    }

    private static double B(Object obj, long j10) {
        return ((Double) C2945v2.k(obj, j10)).doubleValue();
    }

    private static float C(Object obj, long j10) {
        return ((Float) C2945v2.k(obj, j10)).floatValue();
    }

    private static int D(Object obj, long j10) {
        return ((Integer) C2945v2.k(obj, j10)).intValue();
    }

    private final int E(int i10) {
        return this.f27797a[i10 + 2];
    }

    private final int F(int i10, int i11) {
        int length = (this.f27797a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.f27797a[i13];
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
        return this.f27797a[i10 + 1];
    }

    private static long I(Object obj, long j10) {
        return ((Long) C2945v2.k(obj, j10)).longValue();
    }

    private final InterfaceC2880i1 J(int i10) {
        int i11 = i10 / 3;
        return (InterfaceC2880i1) this.f27798b[i11 + i11 + 1];
    }

    private final InterfaceC2846b2 K(int i10) {
        Object[] objArr = this.f27798b;
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        InterfaceC2846b2 interfaceC2846b2 = (InterfaceC2846b2) objArr[i12];
        if (interfaceC2846b2 != null) {
            return interfaceC2846b2;
        }
        InterfaceC2846b2 interfaceC2846b2B = Q1.a().b((Class) objArr[i12 + 1]);
        this.f27798b[i12] = interfaceC2846b2B;
        return interfaceC2846b2B;
    }

    private final Object L(int i10) {
        int i11 = i10 / 3;
        return this.f27798b[i11 + i11];
    }

    private final Object M(Object obj, int i10) {
        InterfaceC2846b2 interfaceC2846b2K = K(i10);
        int iH = H(i10) & 1048575;
        if (!r(obj, i10)) {
            return interfaceC2846b2K.e();
        }
        Object object = f27796m.getObject(obj, iH);
        if (u(object)) {
            return object;
        }
        Object objE = interfaceC2846b2K.e();
        if (object != null) {
            interfaceC2846b2K.d(objE, object);
        }
        return objE;
    }

    private final Object N(Object obj, int i10, int i11) {
        InterfaceC2846b2 interfaceC2846b2K = K(i11);
        if (!v(obj, i10, i11)) {
            return interfaceC2846b2K.e();
        }
        Object object = f27796m.getObject(obj, H(i11) & 1048575);
        if (u(object)) {
            return object;
        }
        Object objE = interfaceC2846b2K.e();
        if (object != null) {
            interfaceC2846b2K.d(objE, object);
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

    private final void k(Object obj, Object obj2, int i10) {
        if (r(obj2, i10)) {
            int iH = H(i10) & 1048575;
            Unsafe unsafe = f27796m;
            long j10 = iH;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f27797a[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC2846b2 interfaceC2846b2K = K(i10);
            if (!r(obj, i10)) {
                if (u(object)) {
                    Object objE = interfaceC2846b2K.e();
                    interfaceC2846b2K.d(objE, object);
                    unsafe.putObject(obj, j10, objE);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!u(object2)) {
                Object objE2 = interfaceC2846b2K.e();
                interfaceC2846b2K.d(objE2, object2);
                unsafe.putObject(obj, j10, objE2);
                object2 = objE2;
            }
            interfaceC2846b2K.d(object2, object);
        }
    }

    private final void l(Object obj, Object obj2, int i10) {
        int i11 = this.f27797a[i10];
        if (v(obj2, i11, i10)) {
            int iH = H(i10) & 1048575;
            Unsafe unsafe = f27796m;
            long j10 = iH;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f27797a[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC2846b2 interfaceC2846b2K = K(i10);
            if (!v(obj, i11, i10)) {
                if (u(object)) {
                    Object objE = interfaceC2846b2K.e();
                    interfaceC2846b2K.d(objE, object);
                    unsafe.putObject(obj, j10, objE);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                n(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!u(object2)) {
                Object objE2 = interfaceC2846b2K.e();
                interfaceC2846b2K.d(objE2, object2);
                unsafe.putObject(obj, j10, objE2);
                object2 = objE2;
            }
            interfaceC2846b2K.d(object2, object);
        }
    }

    private final void m(Object obj, int i10) {
        int iE = E(i10);
        long j10 = 1048575 & iE;
        if (j10 == 1048575) {
            return;
        }
        C2945v2.v(obj, j10, (1 << (iE >>> 20)) | C2945v2.h(obj, j10));
    }

    private final void n(Object obj, int i10, int i11) {
        C2945v2.v(obj, E(i11) & 1048575, i10);
    }

    private final void o(Object obj, int i10, Object obj2) {
        f27796m.putObject(obj, H(i10) & 1048575, obj2);
        m(obj, i10);
    }

    private final void p(Object obj, int i10, int i11, Object obj2) {
        f27796m.putObject(obj, H(i11) & 1048575, obj2);
        n(obj, i10, i11);
    }

    private final boolean q(Object obj, Object obj2, int i10) {
        return r(obj, i10) == r(obj2, i10);
    }

    private final boolean r(Object obj, int i10) {
        int iE = E(i10);
        long j10 = iE & 1048575;
        if (j10 != 1048575) {
            return ((1 << (iE >>> 20)) & C2945v2.h(obj, j10)) != 0;
        }
        int iH = H(i10);
        long j11 = iH & 1048575;
        switch (G(iH)) {
            case 0:
                return Double.doubleToRawLongBits(C2945v2.f(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(C2945v2.g(obj, j11)) != 0;
            case 2:
                return C2945v2.i(obj, j11) != 0;
            case 3:
                return C2945v2.i(obj, j11) != 0;
            case 4:
                return C2945v2.h(obj, j11) != 0;
            case 5:
                return C2945v2.i(obj, j11) != 0;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return C2945v2.h(obj, j11) != 0;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return C2945v2.B(obj, j11);
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                Object objK = C2945v2.k(obj, j11);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof D0) {
                    return !D0.f27767b.equals(objK);
                }
                throw new IllegalArgumentException();
            case 9:
                return C2945v2.k(obj, j11) != null;
            case 10:
                return !D0.f27767b.equals(C2945v2.k(obj, j11));
            case 11:
                return C2945v2.h(obj, j11) != 0;
            case 12:
                return C2945v2.h(obj, j11) != 0;
            case 13:
                return C2945v2.h(obj, j11) != 0;
            case 14:
                return C2945v2.i(obj, j11) != 0;
            case 15:
                return C2945v2.h(obj, j11) != 0;
            case 16:
                return C2945v2.i(obj, j11) != 0;
            case 17:
                return C2945v2.k(obj, j11) != null;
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

    private static boolean t(Object obj, int i10, InterfaceC2846b2 interfaceC2846b2) {
        return interfaceC2846b2.g(C2945v2.k(obj, i10 & 1048575));
    }

    private static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC2860e1) {
            return ((AbstractC2860e1) obj).F();
        }
        return true;
    }

    private final boolean v(Object obj, int i10, int i11) {
        return C2945v2.h(obj, (long) (E(i11) & 1048575)) == i10;
    }

    private static boolean w(Object obj, long j10) {
        return ((Boolean) C2945v2.k(obj, j10)).booleanValue();
    }

    private static final void x(int i10, Object obj, E2 e10) throws IOException {
        if (obj instanceof String) {
            e10.s(i10, (String) obj);
        } else {
            e10.J(i10, (D0) obj);
        }
    }

    static C2916p2 z(Object obj) {
        AbstractC2860e1 abstractC2860e1 = (AbstractC2860e1) obj;
        C2916p2 c2916p2 = abstractC2860e1.zzc;
        if (c2916p2 != C2916p2.c()) {
            return c2916p2;
        }
        C2916p2 c2916p2F = C2916p2.f();
        abstractC2860e1.zzc = c2916p2F;
        return c2916p2F;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final int a(Object obj) {
        int i10;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i11;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f27797a.length; i13 += 3) {
            int iH = H(i13);
            int[] iArr = this.f27797a;
            int i14 = 1048575 & iH;
            int iG = G(iH);
            int i15 = iArr[i13];
            long j10 = i14;
            int iHashCode = 37;
            switch (iG) {
                case 0:
                    i10 = i12 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(C2945v2.f(obj, j10));
                    byte[] bArr = C2900m1.f28630b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iFloatToIntBits = Float.floatToIntBits(C2945v2.g(obj, j10));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 2:
                    i10 = i12 * 53;
                    jDoubleToLongBits = C2945v2.i(obj, j10);
                    byte[] bArr2 = C2900m1.f28630b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 3:
                    i10 = i12 * 53;
                    jDoubleToLongBits = C2945v2.i(obj, j10);
                    byte[] bArr3 = C2900m1.f28630b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 4:
                    i10 = i12 * 53;
                    iFloatToIntBits = C2945v2.h(obj, j10);
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 5:
                    i10 = i12 * 53;
                    jDoubleToLongBits = C2945v2.i(obj, j10);
                    byte[] bArr4 = C2900m1.f28630b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    i10 = i12 * 53;
                    iFloatToIntBits = C2945v2.h(obj, j10);
                    i12 = i10 + iFloatToIntBits;
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    i10 = i12 * 53;
                    iFloatToIntBits = C2900m1.a(C2945v2.B(obj, j10));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    i10 = i12 * 53;
                    iFloatToIntBits = ((String) C2945v2.k(obj, j10)).hashCode();
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 9:
                    i11 = i12 * 53;
                    Object objK = C2945v2.k(obj, j10);
                    if (objK != null) {
                        iHashCode = objK.hashCode();
                    }
                    i12 = i11 + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iFloatToIntBits = C2945v2.k(obj, j10).hashCode();
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 11:
                    i10 = i12 * 53;
                    iFloatToIntBits = C2945v2.h(obj, j10);
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 12:
                    i10 = i12 * 53;
                    iFloatToIntBits = C2945v2.h(obj, j10);
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 13:
                    i10 = i12 * 53;
                    iFloatToIntBits = C2945v2.h(obj, j10);
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 14:
                    i10 = i12 * 53;
                    jDoubleToLongBits = C2945v2.i(obj, j10);
                    byte[] bArr5 = C2900m1.f28630b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 15:
                    i10 = i12 * 53;
                    iFloatToIntBits = C2945v2.h(obj, j10);
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 16:
                    i10 = i12 * 53;
                    jDoubleToLongBits = C2945v2.i(obj, j10);
                    byte[] bArr6 = C2900m1.f28630b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 17:
                    i11 = i12 * 53;
                    Object objK2 = C2945v2.k(obj, j10);
                    if (objK2 != null) {
                        iHashCode = objK2.hashCode();
                    }
                    i12 = i11 + iHashCode;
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
                    i10 = i12 * 53;
                    iFloatToIntBits = C2945v2.k(obj, j10).hashCode();
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iFloatToIntBits = C2945v2.k(obj, j10).hashCode();
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 51:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(B(obj, j10));
                        byte[] bArr7 = C2900m1.f28630b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = Float.floatToIntBits(C(obj, j10));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr8 = C2900m1.f28630b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr9 = C2900m1.f28630b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr10 = C2900m1.f28630b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = C2900m1.a(w(obj, j10));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = ((String) C2945v2.k(obj, j10)).hashCode();
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = C2945v2.k(obj, j10).hashCode();
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = C2945v2.k(obj, j10).hashCode();
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr11 = C2900m1.f28630b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr12 = C2900m1.f28630b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (v(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = C2945v2.k(obj, j10).hashCode();
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i12 * 53) + ((AbstractC2860e1) obj).zzc.hashCode();
        return this.f27802f ? (iHashCode2 * 53) + ((AbstractC2845b1) obj).zzb.f27847a.hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final void b(Object obj) {
        if (u(obj)) {
            if (obj instanceof AbstractC2860e1) {
                AbstractC2860e1 abstractC2860e1 = (AbstractC2860e1) obj;
                abstractC2860e1.D(Integer.MAX_VALUE);
                abstractC2860e1.zza = 0;
                abstractC2860e1.B();
            }
            int[] iArr = this.f27797a;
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
                                    K(i10).b(f27796m.getObject(obj, j10));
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
                                ((InterfaceC2895l1) C2945v2.k(obj, j10)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = f27796m;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((C1) object).e();
                                    unsafe.putObject(obj, j10, object);
                                }
                                break;
                        }
                    } else if (v(obj, this.f27797a[i10], i10)) {
                        K(i10).b(f27796m.getObject(obj, j10));
                    }
                } else if (r(obj, i10)) {
                    K(i10).b(f27796m.getObject(obj, j10));
                }
            }
            this.f27806j.a(obj);
            if (this.f27802f) {
                this.f27807k.a(obj);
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
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final int c(Object obj) {
        int i10;
        int i11;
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
        L1<T> l10 = this;
        int i12 = 1;
        Unsafe unsafe = f27796m;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int iA18 = 0;
        int i16 = 1048575;
        while (i14 < l10.f27797a.length) {
            int iH3 = l10.H(i14);
            int iG = G(iH3);
            int[] iArr = l10.f27797a;
            int i17 = iArr[i14];
            int i18 = iArr[i14 + 2];
            int i19 = i18 & i13;
            if (iG <= 17) {
                if (i19 != i16) {
                    i15 = i19 == i13 ? 0 : unsafe.getInt(obj, i19);
                    i16 = i19;
                }
                i10 = i12 << (i18 >>> 20);
            } else {
                i10 = 0;
            }
            int i20 = iH3 & i13;
            if (iG >= V0.f27861V.zza()) {
                V0.f27890q0.zza();
            }
            int i21 = iA18;
            long j10 = i20;
            switch (iG) {
                case 0:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        iA18 = i21 + K0.a(i17 << 3) + 8;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 1:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        iA = K0.a(i17 << 3);
                        iA4 = iA + 4;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 2:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        iA2 = K0.a(i17 << 3);
                        iB = K0.b(j11);
                        iA4 = iA2 + iB;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 3:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        long j12 = unsafe.getLong(obj, j10);
                        iA2 = K0.a(i17 << 3);
                        iB = K0.b(j12);
                        iA4 = iA2 + iB;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 4:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        long j13 = unsafe.getInt(obj, j10);
                        iA2 = K0.a(i17 << 3);
                        iB = K0.b(j13);
                        iA4 = iA2 + iB;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 5:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        iA3 = K0.a(i17 << 3);
                        iA4 = iA3 + 8;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        iA = K0.a(i17 << 3);
                        iA4 = iA + 4;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        iA4 = K0.a(i17 << 3) + 1;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        int i22 = i17 << 3;
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof D0) {
                            iA5 = K0.a(i22);
                            iH = ((D0) object).h();
                            iA6 = K0.a(iH);
                            iA4 = iA5 + iA6 + iH;
                            iA18 = i21 + iA4;
                            l10 = this;
                            i14 += 3;
                            i12 = i11;
                            i13 = 1048575;
                        } else {
                            iA2 = K0.a(i22);
                            iB = K0.C((String) object);
                            iA4 = iA2 + iB;
                            iA18 = i21 + iA4;
                            l10 = this;
                            i14 += 3;
                            i12 = i11;
                            i13 = 1048575;
                        }
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 9:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        iM = C2856d2.m(i17, unsafe.getObject(obj, j10), l10.K(i14));
                        iA18 = i21 + iM;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 10:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        D0 d10 = (D0) unsafe.getObject(obj, j10);
                        iA5 = K0.a(i17 << 3);
                        iH = d10.h();
                        iA6 = K0.a(iH);
                        iA4 = iA5 + iA6 + iH;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 11:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        int i23 = unsafe.getInt(obj, j10);
                        iA2 = K0.a(i17 << 3);
                        iB = K0.a(i23);
                        iA4 = iA2 + iB;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 12:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        long j14 = unsafe.getInt(obj, j10);
                        iA2 = K0.a(i17 << 3);
                        iB = K0.b(j14);
                        iA4 = iA2 + iB;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 13:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        iA = K0.a(i17 << 3);
                        iA4 = iA + 4;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 14:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        iA3 = K0.a(i17 << 3);
                        iA4 = iA3 + 8;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 15:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        int i24 = unsafe.getInt(obj, j10);
                        iA2 = K0.a(i17 << 3);
                        iB = K0.a((i24 >> 31) ^ (i24 + i24));
                        iA4 = iA2 + iB;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 16:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        long j15 = unsafe.getLong(obj, j10);
                        iA2 = K0.a(i17 << 3);
                        iB = K0.b((j15 >> 63) ^ (j15 + j15));
                        iA4 = iA2 + iB;
                        iA18 = i21 + iA4;
                        l10 = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    l10 = this;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 17:
                    i11 = i12;
                    if (l10.s(obj, i14, i16, i15, i10)) {
                        iM = K0.z(i17, (I1) unsafe.getObject(obj, j10), l10.K(i14));
                        iA18 = i21 + iM;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 18:
                    i11 = i12;
                    iM = C2856d2.i(i17, (List) unsafe.getObject(obj, j10), false);
                    iA18 = i21 + iM;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 19:
                    i11 = i12;
                    iM = C2856d2.g(i17, (List) unsafe.getObject(obj, j10), false);
                    iA18 = i21 + iM;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 20:
                    i11 = i12;
                    List list = (List) unsafe.getObject(obj, j10);
                    int i25 = C2856d2.f28602b;
                    if (list.size() == 0) {
                        iL = 0;
                    } else {
                        iL = C2856d2.l(list) + (list.size() * K0.a(i17 << 3));
                    }
                    iA18 = i21 + iL;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 21:
                    i11 = i12;
                    List list2 = (List) unsafe.getObject(obj, j10);
                    int i26 = C2856d2.f28602b;
                    size = list2.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C2856d2.q(list2);
                        iA7 = K0.a(i17 << 3);
                        iM = iQ + (size * iA7);
                    }
                    iA18 = i21 + iM;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 22:
                    i11 = i12;
                    List list3 = (List) unsafe.getObject(obj, j10);
                    int i27 = C2856d2.f28602b;
                    size = list3.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C2856d2.k(list3);
                        iA7 = K0.a(i17 << 3);
                        iM = iQ + (size * iA7);
                    }
                    iA18 = i21 + iM;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 23:
                    i11 = i12;
                    iM = C2856d2.i(i17, (List) unsafe.getObject(obj, j10), false);
                    iA18 = i21 + iM;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 24:
                    i11 = i12;
                    iM = C2856d2.g(i17, (List) unsafe.getObject(obj, j10), false);
                    iA18 = i21 + iM;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 25:
                    i11 = i12;
                    List list4 = (List) unsafe.getObject(obj, j10);
                    int i28 = C2856d2.f28602b;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iM = 0;
                    } else {
                        iM = size2 * (K0.a(i17 << 3) + 1);
                    }
                    iA18 = i21 + iM;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 26:
                    i11 = i12;
                    List list5 = (List) unsafe.getObject(obj, j10);
                    int i29 = C2856d2.f28602b;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iL = 0;
                    } else {
                        iL = K0.a(i17 << 3) * size3;
                        if (list5 instanceof InterfaceC2934t1) {
                            InterfaceC2934t1 interfaceC2934t1 = (InterfaceC2934t1) list5;
                            for (int i30 = 0; i30 < size3; i30++) {
                                Object objZza = interfaceC2934t1.zza();
                                if (objZza instanceof D0) {
                                    int iH4 = ((D0) objZza).h();
                                    iL += K0.a(iH4) + iH4;
                                } else {
                                    iL += K0.C((String) objZza);
                                }
                            }
                        } else {
                            for (int i31 = 0; i31 < size3; i31++) {
                                Object obj2 = list5.get(i31);
                                if (obj2 instanceof D0) {
                                    int iH5 = ((D0) obj2).h();
                                    iL += K0.a(iH5) + iH5;
                                } else {
                                    iL += K0.C((String) obj2);
                                }
                            }
                        }
                    }
                    iA18 = i21 + iL;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 27:
                    i11 = i12;
                    List list6 = (List) unsafe.getObject(obj, j10);
                    InterfaceC2846b2 interfaceC2846b2K = l10.K(i14);
                    int i32 = C2856d2.f28602b;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iA8 = 0;
                    } else {
                        iA8 = K0.a(i17 << 3) * size4;
                        for (int i33 = 0; i33 < size4; i33++) {
                            Object obj3 = list6.get(i33);
                            if (obj3 instanceof C2929s1) {
                                int iA19 = ((C2929s1) obj3).a();
                                iA8 += K0.a(iA19) + iA19;
                            } else {
                                iA8 += K0.B((I1) obj3, interfaceC2846b2K);
                            }
                        }
                    }
                    iA18 = iA8 + i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 28:
                    i11 = i12;
                    List list7 = (List) unsafe.getObject(obj, j10);
                    int i34 = C2856d2.f28602b;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iA9 = 0;
                    } else {
                        iA9 = size5 * K0.a(i17 << 3);
                        for (int i35 = 0; i35 < list7.size(); i35++) {
                            int iH6 = ((D0) list7.get(i35)).h();
                            iA9 += K0.a(iH6) + iH6;
                        }
                    }
                    iA18 = i21 + iA9;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 29:
                    i11 = i12;
                    List list8 = (List) unsafe.getObject(obj, j10);
                    int i36 = C2856d2.f28602b;
                    size = list8.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C2856d2.p(list8);
                        iA7 = K0.a(i17 << 3);
                        iM = iQ + (size * iA7);
                    }
                    iA18 = i21 + iM;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 30:
                    i11 = i12;
                    List list9 = (List) unsafe.getObject(obj, j10);
                    int i37 = C2856d2.f28602b;
                    size = list9.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C2856d2.f(list9);
                        iA7 = K0.a(i17 << 3);
                        iM = iQ + (size * iA7);
                    }
                    iA18 = i21 + iM;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 31:
                    i11 = i12;
                    iM = C2856d2.g(i17, (List) unsafe.getObject(obj, j10), false);
                    iA18 = i21 + iM;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 32:
                    i11 = i12;
                    iM = C2856d2.i(i17, (List) unsafe.getObject(obj, j10), false);
                    iA18 = i21 + iM;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 33:
                    i11 = i12;
                    List list10 = (List) unsafe.getObject(obj, j10);
                    int i38 = C2856d2.f28602b;
                    size = list10.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C2856d2.n(list10);
                        iA7 = K0.a(i17 << 3);
                        iM = iQ + (size * iA7);
                    }
                    iA18 = i21 + iM;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 34:
                    i11 = i12;
                    List list11 = (List) unsafe.getObject(obj, j10);
                    int i39 = C2856d2.f28602b;
                    size = list11.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = C2856d2.o(list11);
                        iA7 = K0.a(i17 << 3);
                        iM = iQ + (size * iA7);
                    }
                    iA18 = i21 + iM;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 35:
                    i11 = i12;
                    iJ = C2856d2.j((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 36:
                    i11 = i12;
                    iJ = C2856d2.h((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 37:
                    i11 = i12;
                    iJ = C2856d2.l((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 38:
                    i11 = i12;
                    iJ = C2856d2.q((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 39:
                    i11 = i12;
                    iJ = C2856d2.k((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 40:
                    i11 = i12;
                    iJ = C2856d2.j((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 41:
                    i11 = i12;
                    iJ = C2856d2.h((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 42:
                    i11 = i12;
                    List list12 = (List) unsafe.getObject(obj, j10);
                    int i40 = C2856d2.f28602b;
                    iJ = list12.size();
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 43:
                    i11 = i12;
                    iJ = C2856d2.p((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 44:
                    i11 = i12;
                    iJ = C2856d2.f((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 45:
                    i11 = i12;
                    iJ = C2856d2.h((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 46:
                    i11 = i12;
                    iJ = C2856d2.j((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 47:
                    i11 = i12;
                    iJ = C2856d2.n((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 48:
                    i11 = i12;
                    iJ = C2856d2.o((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iA10 = K0.a(i17 << 3);
                        iA11 = K0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i21 + iA9;
                    } else {
                        iA18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j10);
                    InterfaceC2846b2 interfaceC2846b2K2 = l10.K(i14);
                    int i41 = C2856d2.f28602b;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZ = 0;
                    } else {
                        int i42 = 0;
                        iZ = 0;
                        while (i42 < size6) {
                            iZ += K0.z(i17, (I1) list13.get(i42), interfaceC2846b2K2);
                            i42++;
                            i12 = i12;
                        }
                    }
                    i11 = i12;
                    iA18 = i21 + iZ;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 50:
                    C1 c10 = (C1) unsafe.getObject(obj, j10);
                    if (c10.isEmpty()) {
                        i11 = i12;
                    } else {
                        Iterator it = c10.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                        i11 = i12;
                    }
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 51:
                    if (l10.v(obj, i17, i14)) {
                        iA12 = K0.a(i17 << 3);
                        iA15 = iA12 + 8;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 52:
                    if (l10.v(obj, i17, i14)) {
                        iA13 = K0.a(i17 << 3);
                        iA15 = iA13 + 4;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 53:
                    if (l10.v(obj, i17, i14)) {
                        long jI = I(obj, j10);
                        iA14 = K0.a(i17 << 3);
                        iB2 = K0.b(jI);
                        iA15 = iA14 + iB2;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 54:
                    if (l10.v(obj, i17, i14)) {
                        long jI2 = I(obj, j10);
                        iA14 = K0.a(i17 << 3);
                        iB2 = K0.b(jI2);
                        iA15 = iA14 + iB2;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 55:
                    if (l10.v(obj, i17, i14)) {
                        long jD = D(obj, j10);
                        iA14 = K0.a(i17 << 3);
                        iB2 = K0.b(jD);
                        iA15 = iA14 + iB2;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 56:
                    if (l10.v(obj, i17, i14)) {
                        iA12 = K0.a(i17 << 3);
                        iA15 = iA12 + 8;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 57:
                    if (l10.v(obj, i17, i14)) {
                        iA13 = K0.a(i17 << 3);
                        iA15 = iA13 + 4;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 58:
                    if (l10.v(obj, i17, i14)) {
                        iA15 = K0.a(i17 << 3) + i12;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 59:
                    if (l10.v(obj, i17, i14)) {
                        int i43 = i17 << 3;
                        Object object2 = unsafe.getObject(obj, j10);
                        if (object2 instanceof D0) {
                            iA16 = K0.a(i43);
                            iH2 = ((D0) object2).h();
                            iA17 = K0.a(iH2);
                            iA15 = iA16 + iA17 + iH2;
                            iA18 = i21 + iA15;
                            i11 = i12;
                            i14 += 3;
                            i12 = i11;
                            i13 = 1048575;
                        } else {
                            iA14 = K0.a(i43);
                            iB2 = K0.C((String) object2);
                            iA15 = iA14 + iB2;
                            iA18 = i21 + iA15;
                            i11 = i12;
                            i14 += 3;
                            i12 = i11;
                            i13 = 1048575;
                        }
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 60:
                    if (l10.v(obj, i17, i14)) {
                        iA15 = C2856d2.m(i17, unsafe.getObject(obj, j10), l10.K(i14));
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 61:
                    if (l10.v(obj, i17, i14)) {
                        D0 d11 = (D0) unsafe.getObject(obj, j10);
                        iA16 = K0.a(i17 << 3);
                        iH2 = d11.h();
                        iA17 = K0.a(iH2);
                        iA15 = iA16 + iA17 + iH2;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 62:
                    if (l10.v(obj, i17, i14)) {
                        int iD = D(obj, j10);
                        iA14 = K0.a(i17 << 3);
                        iB2 = K0.a(iD);
                        iA15 = iA14 + iB2;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 63:
                    if (l10.v(obj, i17, i14)) {
                        long jD2 = D(obj, j10);
                        iA14 = K0.a(i17 << 3);
                        iB2 = K0.b(jD2);
                        iA15 = iA14 + iB2;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 64:
                    if (l10.v(obj, i17, i14)) {
                        iA13 = K0.a(i17 << 3);
                        iA15 = iA13 + 4;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 65:
                    if (l10.v(obj, i17, i14)) {
                        iA12 = K0.a(i17 << 3);
                        iA15 = iA12 + 8;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 66:
                    if (l10.v(obj, i17, i14)) {
                        int iD2 = D(obj, j10);
                        iA14 = K0.a(i17 << 3);
                        iB2 = K0.a((iD2 >> 31) ^ (iD2 + iD2));
                        iA15 = iA14 + iB2;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 67:
                    if (l10.v(obj, i17, i14)) {
                        long jI3 = I(obj, j10);
                        iA14 = K0.a(i17 << 3);
                        iB2 = K0.b((jI3 >> 63) ^ (jI3 + jI3));
                        iA15 = iA14 + iB2;
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 68:
                    if (l10.v(obj, i17, i14)) {
                        iA15 = K0.z(i17, (I1) unsafe.getObject(obj, j10), l10.K(i14));
                        iA18 = i21 + iA15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iA18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                default:
                    i11 = i12;
                    iA18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
            }
        }
        int iA20 = iA18 + ((AbstractC2860e1) obj).zzc.a();
        if (!l10.f27802f) {
            return iA20;
        }
        U0 u10 = ((AbstractC2845b1) obj).zzb;
        int iC = u10.f27847a.c();
        int iA21 = 0;
        for (int i44 = 0; i44 < iC; i44++) {
            Map.Entry entryG = u10.f27847a.g(i44);
            iA21 += U0.a((T0) ((C2866f2) entryG).a(), entryG.getValue());
        }
        for (Map.Entry entry2 : u10.f27847a.d()) {
            iA21 += U0.a((T0) entry2.getKey(), entry2.getValue());
        }
        return iA20 + iA21;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final void d(Object obj, Object obj2) {
        j(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.f27797a.length; i10 += 3) {
            int iH = H(i10);
            int i11 = 1048575 & iH;
            int[] iArr = this.f27797a;
            int iG = G(iH);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iG) {
                case 0:
                    if (r(obj2, i10)) {
                        C2945v2.t(obj, j10, C2945v2.f(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 1:
                    if (r(obj2, i10)) {
                        C2945v2.u(obj, j10, C2945v2.g(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 2:
                    if (r(obj2, i10)) {
                        C2945v2.w(obj, j10, C2945v2.i(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 3:
                    if (r(obj2, i10)) {
                        C2945v2.w(obj, j10, C2945v2.i(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 4:
                    if (r(obj2, i10)) {
                        C2945v2.v(obj, j10, C2945v2.h(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 5:
                    if (r(obj2, i10)) {
                        C2945v2.w(obj, j10, C2945v2.i(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (r(obj2, i10)) {
                        C2945v2.v(obj, j10, C2945v2.h(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (r(obj2, i10)) {
                        C2945v2.r(obj, j10, C2945v2.B(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (r(obj2, i10)) {
                        C2945v2.x(obj, j10, C2945v2.k(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 9:
                    k(obj, obj2, i10);
                    break;
                case 10:
                    if (r(obj2, i10)) {
                        C2945v2.x(obj, j10, C2945v2.k(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 11:
                    if (r(obj2, i10)) {
                        C2945v2.v(obj, j10, C2945v2.h(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 12:
                    if (r(obj2, i10)) {
                        C2945v2.v(obj, j10, C2945v2.h(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 13:
                    if (r(obj2, i10)) {
                        C2945v2.v(obj, j10, C2945v2.h(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 14:
                    if (r(obj2, i10)) {
                        C2945v2.w(obj, j10, C2945v2.i(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 15:
                    if (r(obj2, i10)) {
                        C2945v2.v(obj, j10, C2945v2.h(obj2, j10));
                        m(obj, i10);
                    }
                    break;
                case 16:
                    if (r(obj2, i10)) {
                        C2945v2.w(obj, j10, C2945v2.i(obj2, j10));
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
                    InterfaceC2895l1 interfaceC2895l1F = (InterfaceC2895l1) C2945v2.k(obj, j10);
                    InterfaceC2895l1 interfaceC2895l1 = (InterfaceC2895l1) C2945v2.k(obj2, j10);
                    int size = interfaceC2895l1F.size();
                    int size2 = interfaceC2895l1.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC2895l1F.c()) {
                            interfaceC2895l1F = interfaceC2895l1F.f(size2 + size);
                        }
                        interfaceC2895l1F.addAll(interfaceC2895l1);
                    }
                    if (size > 0) {
                        interfaceC2895l1 = interfaceC2895l1F;
                    }
                    C2945v2.x(obj, j10, interfaceC2895l1);
                    break;
                case 50:
                    int i13 = C2856d2.f28602b;
                    C2945v2.x(obj, j10, D1.a(C2945v2.k(obj, j10), C2945v2.k(obj2, j10)));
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
                        C2945v2.x(obj, j10, C2945v2.k(obj2, j10));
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
                        C2945v2.x(obj, j10, C2945v2.k(obj2, j10));
                        n(obj, i12, i10);
                    }
                    break;
                case 68:
                    l(obj, obj2, i10);
                    break;
            }
        }
        C2856d2.u(this.f27806j, obj, obj2);
        if (this.f27802f) {
            C2856d2.t(this.f27807k, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final Object e() {
        return ((AbstractC2860e1) this.f27801e).r();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final boolean f(Object obj, Object obj2) {
        boolean zE;
        for (int i10 = 0; i10 < this.f27797a.length; i10 += 3) {
            int iH = H(i10);
            long j10 = iH & 1048575;
            switch (G(iH)) {
                case 0:
                    if (!q(obj, obj2, i10) || Double.doubleToLongBits(C2945v2.f(obj, j10)) != Double.doubleToLongBits(C2945v2.f(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!q(obj, obj2, i10) || Float.floatToIntBits(C2945v2.g(obj, j10)) != Float.floatToIntBits(C2945v2.g(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!q(obj, obj2, i10) || C2945v2.i(obj, j10) != C2945v2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!q(obj, obj2, i10) || C2945v2.i(obj, j10) != C2945v2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!q(obj, obj2, i10) || C2945v2.h(obj, j10) != C2945v2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!q(obj, obj2, i10) || C2945v2.i(obj, j10) != C2945v2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (!q(obj, obj2, i10) || C2945v2.h(obj, j10) != C2945v2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (!q(obj, obj2, i10) || C2945v2.B(obj, j10) != C2945v2.B(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (!q(obj, obj2, i10) || !C2856d2.e(C2945v2.k(obj, j10), C2945v2.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!q(obj, obj2, i10) || !C2856d2.e(C2945v2.k(obj, j10), C2945v2.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!q(obj, obj2, i10) || !C2856d2.e(C2945v2.k(obj, j10), C2945v2.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!q(obj, obj2, i10) || C2945v2.h(obj, j10) != C2945v2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!q(obj, obj2, i10) || C2945v2.h(obj, j10) != C2945v2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!q(obj, obj2, i10) || C2945v2.h(obj, j10) != C2945v2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!q(obj, obj2, i10) || C2945v2.i(obj, j10) != C2945v2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!q(obj, obj2, i10) || C2945v2.h(obj, j10) != C2945v2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!q(obj, obj2, i10) || C2945v2.i(obj, j10) != C2945v2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!q(obj, obj2, i10) || !C2856d2.e(C2945v2.k(obj, j10), C2945v2.k(obj2, j10))) {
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
                    zE = C2856d2.e(C2945v2.k(obj, j10), C2945v2.k(obj2, j10));
                    break;
                case 50:
                    zE = C2856d2.e(C2945v2.k(obj, j10), C2945v2.k(obj2, j10));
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
                    if (C2945v2.h(obj, jE) != C2945v2.h(obj2, jE) || !C2856d2.e(C2945v2.k(obj, j10), C2945v2.k(obj2, j10))) {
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
        if (!((AbstractC2860e1) obj).zzc.equals(((AbstractC2860e1) obj2).zzc)) {
            return false;
        }
        if (this.f27802f) {
            return ((AbstractC2845b1) obj).zzb.equals(((AbstractC2845b1) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2 A[LOOP:1: B:45:0x00a1->B:50:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final boolean g(Object obj) {
        int i10;
        int i11;
        List list;
        InterfaceC2846b2 interfaceC2846b2K;
        int i12;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i13 < this.f27804h) {
            int[] iArr = this.f27803g;
            int[] iArr2 = this.f27797a;
            int i16 = iArr[i13];
            int i17 = iArr2[i16];
            int iH = this.H(i16);
            int i18 = this.f27797a[i16 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i15) {
                if (i19 != 1048575) {
                    i14 = f27796m.getInt(obj, i19);
                }
                i11 = i14;
                i10 = i19;
            } else {
                i10 = i15;
                i11 = i14;
            }
            L1<T> l10 = this;
            Object obj2 = obj;
            if ((268435456 & iH) != 0 && !l10.s(obj2, i16, i10, i11, i20)) {
                return false;
            }
            int iG = G(iH);
            if (iG == 9 || iG == 17) {
                if (l10.s(obj2, i16, i10, i11, i20) && !t(obj2, iH, l10.K(i16))) {
                    return false;
                }
            } else if (iG == 27) {
                list = (List) C2945v2.k(obj2, iH & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    interfaceC2846b2K = l10.K(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!interfaceC2846b2K.g(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iG == 60 || iG == 68) {
                if (l10.v(obj2, i17, i16) && !t(obj2, iH, l10.K(i16))) {
                    return false;
                }
            } else if (iG == 49) {
                list = (List) C2945v2.k(obj2, iH & 1048575);
                if (list.isEmpty()) {
                    interfaceC2846b2K = l10.K(i16);
                    while (i12 < list.size()) {
                        if (!interfaceC2846b2K.g(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iG == 50 && !((C1) C2945v2.k(obj2, iH & 1048575)).isEmpty()) {
                throw null;
            }
            i13++;
            this = l10;
            obj = obj2;
            i15 = i10;
            i14 = i11;
        }
        return !this.f27802f || ((AbstractC2845b1) obj).zzb.k();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final void h(Object obj, E2 e10) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i10;
        int i11;
        int i12;
        L1<T> l10 = this;
        if (l10.f27802f) {
            U0 u10 = ((AbstractC2845b1) obj).zzb;
            if (u10.f27847a.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itF = u10.f();
                entry = (Map.Entry) itF.next();
                it = itF;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = l10.f27797a;
        Unsafe unsafe = f27796m;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (i15 < iArr.length) {
            int iH = l10.H(i15);
            int[] iArr2 = l10.f27797a;
            int iG = G(iH);
            int i17 = iArr2[i15];
            if (iG <= 17) {
                int i18 = iArr2[i15 + 2];
                int i19 = i18 & i13;
                if (i19 != i14) {
                    i16 = i19 == i13 ? 0 : unsafe.getInt(obj, i19);
                    i14 = i19;
                }
                i10 = i14;
                i11 = i16;
                i12 = 1 << (i18 >>> 20);
            } else {
                i10 = i14;
                i11 = i16;
                i12 = 0;
            }
            while (entry != null && ((C2850c1) entry.getKey()).f27929a <= i17) {
                l10.f27807k.b(e10, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j10 = iH & i13;
            switch (iG) {
                case 0:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.g(i17, C2945v2.f(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 1:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.o(i17, C2945v2.g(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 2:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.c(i17, unsafe.getLong(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 3:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.H(i17, unsafe.getLong(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 4:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.f(i17, unsafe.getInt(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 5:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.r(i17, unsafe.getLong(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.k(i17, unsafe.getInt(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.b(i17, C2945v2.B(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        x(i17, unsafe.getObject(obj, j10), e10);
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 9:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.I(i17, unsafe.getObject(obj, j10), l10.K(i15));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 10:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.J(i17, (D0) unsafe.getObject(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 11:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.z(i17, unsafe.getInt(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 12:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.m(i17, unsafe.getInt(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 13:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.w(i17, unsafe.getInt(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 14:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.C(i17, unsafe.getLong(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 15:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.x(i17, unsafe.getInt(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 16:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.u(i17, unsafe.getLong(obj, j10));
                    }
                    l10 = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 17:
                    if (l10.s(obj, i15, i10, i11, i12)) {
                        e10.K(i17, unsafe.getObject(obj, j10), l10.K(i15));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 18:
                    C2856d2.w(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 19:
                    C2856d2.A(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 20:
                    C2856d2.C(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 21:
                    C2856d2.d(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 22:
                    C2856d2.B(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 23:
                    C2856d2.z(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 24:
                    C2856d2.y(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 25:
                    C2856d2.v(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 26:
                    int i20 = l10.f27797a[i15];
                    List list = (List) unsafe.getObject(obj, j10);
                    int i21 = C2856d2.f28602b;
                    if (list != null && !list.isEmpty()) {
                        e10.G(i20, list);
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 27:
                    int i22 = l10.f27797a[i15];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    InterfaceC2846b2 interfaceC2846b2K = l10.K(i15);
                    int i23 = C2856d2.f28602b;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i24 = 0; i24 < list2.size(); i24++) {
                            ((L0) e10).I(i22, list2.get(i24), interfaceC2846b2K);
                        }
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 28:
                    int i25 = l10.f27797a[i15];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    int i26 = C2856d2.f28602b;
                    if (list3 != null && !list3.isEmpty()) {
                        e10.a(i25, list3);
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 29:
                    C2856d2.c(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 30:
                    C2856d2.x(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 31:
                    C2856d2.D(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 32:
                    C2856d2.E(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 33:
                    C2856d2.a(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 34:
                    C2856d2.b(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 35:
                    C2856d2.w(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 36:
                    C2856d2.A(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 37:
                    C2856d2.C(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 38:
                    C2856d2.d(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 39:
                    C2856d2.B(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 40:
                    C2856d2.z(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 41:
                    C2856d2.y(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 42:
                    C2856d2.v(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 43:
                    C2856d2.c(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 44:
                    C2856d2.x(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 45:
                    C2856d2.D(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 46:
                    C2856d2.E(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 47:
                    C2856d2.a(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 48:
                    C2856d2.b(l10.f27797a[i15], (List) unsafe.getObject(obj, j10), e10, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 49:
                    int i27 = l10.f27797a[i15];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    InterfaceC2846b2 interfaceC2846b2K2 = l10.K(i15);
                    int i28 = C2856d2.f28602b;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i29 = 0; i29 < list4.size(); i29++) {
                            ((L0) e10).K(i27, list4.get(i29), interfaceC2846b2K2);
                        }
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j10) != null) {
                        throw null;
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 51:
                    if (l10.v(obj, i17, i15)) {
                        e10.g(i17, B(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 52:
                    if (l10.v(obj, i17, i15)) {
                        e10.o(i17, C(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 53:
                    if (l10.v(obj, i17, i15)) {
                        e10.c(i17, I(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 54:
                    if (l10.v(obj, i17, i15)) {
                        e10.H(i17, I(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 55:
                    if (l10.v(obj, i17, i15)) {
                        e10.f(i17, D(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 56:
                    if (l10.v(obj, i17, i15)) {
                        e10.r(i17, I(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 57:
                    if (l10.v(obj, i17, i15)) {
                        e10.k(i17, D(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 58:
                    if (l10.v(obj, i17, i15)) {
                        e10.b(i17, w(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 59:
                    if (l10.v(obj, i17, i15)) {
                        x(i17, unsafe.getObject(obj, j10), e10);
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 60:
                    if (l10.v(obj, i17, i15)) {
                        e10.I(i17, unsafe.getObject(obj, j10), l10.K(i15));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 61:
                    if (l10.v(obj, i17, i15)) {
                        e10.J(i17, (D0) unsafe.getObject(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 62:
                    if (l10.v(obj, i17, i15)) {
                        e10.z(i17, D(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 63:
                    if (l10.v(obj, i17, i15)) {
                        e10.m(i17, D(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 64:
                    if (l10.v(obj, i17, i15)) {
                        e10.w(i17, D(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 65:
                    if (l10.v(obj, i17, i15)) {
                        e10.C(i17, I(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 66:
                    if (l10.v(obj, i17, i15)) {
                        e10.x(i17, D(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 67:
                    if (l10.v(obj, i17, i15)) {
                        e10.u(i17, I(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 68:
                    if (l10.v(obj, i17, i15)) {
                        e10.K(i17, unsafe.getObject(obj, j10), l10.K(i15));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                default:
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
            }
        }
        while (entry != null) {
            l10.f27807k.b(e10, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        ((AbstractC2860e1) obj).zzc.l(e10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final void i(Object obj, byte[] bArr, int i10, int i11, C2923r0 c2923r0) throws IOException {
        y(obj, bArr, i10, i11, 0, c2923r0);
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
    final int y(Object obj, byte[] bArr, int i10, int i11, int i12, C2923r0 c2923r0) throws IOException {
        Unsafe unsafe;
        Object obj2;
        int i13;
        int i14;
        int iF;
        Unsafe unsafe2;
        C2923r0 c2923r1;
        int i15;
        int i16;
        int i17;
        int i18;
        P0 p10;
        AbstractC2911o2 abstractC2911o2;
        C2855d1 c2855d1B;
        Unsafe unsafe3;
        C2923r0 c2923r2;
        int i19;
        int i20;
        int i21;
        int i22;
        byte[] bArr2;
        int iM;
        int i23;
        int iJ;
        Unsafe unsafe4;
        Object obj3;
        C2923r0 c2923r3;
        byte[] bArr3;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        byte[] bArr4;
        C2923r0 c2923r4;
        int iJ2;
        int i29;
        int i30;
        int i31;
        byte[] bArr5;
        int i32;
        byte[] bArr6;
        int i33;
        int i34;
        int i35;
        C2923r0 c2923r5;
        int iG;
        int iJ3;
        int i36;
        int i37;
        int i38;
        C2923r0 c2923r6;
        int i39;
        int iJ4;
        C2923r0 c2923r7;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int iG2;
        int i45;
        int i46;
        int iJ5;
        int i47;
        int i48;
        int iM2;
        C2923r0 c2923r8;
        char c10;
        int i49;
        int i50;
        int iJ6;
        this = this;
        Object obj4 = obj;
        byte[] bArr7 = bArr;
        i11 = i11;
        C2923r0 c2923r9 = c2923r0;
        j(obj4);
        Unsafe unsafe5 = f27796m;
        int i51 = 0;
        int i52 = -1;
        int iO = i10;
        int i53 = 0;
        int i54 = 0;
        int i55 = 0;
        int i56 = -1;
        int i57 = 1048575;
        while (true) {
            int i58 = 1;
            int i59 = 2;
            while (true) {
                if (iO < i11) {
                    int iK = iO + 1;
                    int i60 = bArr7[iO];
                    if (i60 < 0) {
                        iK = C2928s0.k(i60, bArr7, iK, c2923r9);
                        i60 = c2923r9.f28696a;
                    }
                    i55 = i60;
                    int i61 = (i55 == true ? 1 : 0) >>> 3;
                    if (i61 > i56) {
                        int i62 = i53 / 3;
                        if (i61 < this.f27799c || i61 > this.f27800d) {
                            iF = i52;
                        } else {
                            iF = this.F(i61, i62);
                        }
                    } else if (i61 < this.f27799c || i61 > this.f27800d) {
                        iF = i52;
                    } else {
                        iF = this.F(i61, i51);
                    }
                    if (iF == i52) {
                        unsafe2 = unsafe5;
                        obj2 = obj4;
                        c2923r1 = c2923r9;
                        i15 = iK;
                        i53 = i51;
                        i16 = i53;
                        i52 = i52;
                        i13 = i55 == true ? 1 : 0;
                        i17 = 1048575;
                    } else {
                        int i63 = (i55 == true ? 1 : 0) & 7;
                        i52 = i52;
                        int[] iArr = this.f27797a;
                        int i64 = iArr[iF + 1];
                        int iG3 = G(i64);
                        long j10 = i64 & 1048575;
                        if (iG3 <= 17) {
                            int i65 = iArr[iF + 2];
                            int i66 = i58 << (i65 >>> 20);
                            int i67 = i65 & 1048575;
                            int i68 = iK;
                            i17 = 1048575;
                            if (i67 != i57) {
                                if (i57 != 1048575) {
                                    unsafe5.putInt(obj4, i57, i54);
                                }
                                i54 = i67 == 1048575 ? 0 : unsafe5.getInt(obj4, i67);
                                i57 = i67;
                            }
                            switch (iG3) {
                                case 0:
                                    Object obj5 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj5;
                                    i17 = 1048575;
                                    i56 = i61;
                                    c2923r2 = c2923r0;
                                    i53 = iF;
                                    i21 = i68;
                                    i19 = i54;
                                    i20 = i57;
                                    if (i63 == i58) {
                                        i54 = i19 | i66;
                                        C2945v2.t(obj4, j10, Double.longBitsToDouble(C2928s0.q(bArr, i21)));
                                        obj4 = obj4;
                                        unsafe5 = unsafe3;
                                        bArr7 = bArr;
                                        iO = i21 + 8;
                                        c2923r9 = c2923r2;
                                        i56 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i51 = 0;
                                    }
                                    unsafe2 = unsafe3;
                                    i15 = i21;
                                    c2923r1 = c2923r2;
                                    i61 = i56;
                                    i53 = i53;
                                    i57 = i20;
                                    i54 = i19;
                                    i16 = 0;
                                    obj2 = obj4;
                                    i13 = i55;
                                    if (i13 == i12 || i12 == 0) {
                                        if (this.f27802f) {
                                            p10 = c2923r1.f28699d;
                                            P0 p11 = P0.f27824b;
                                            int i69 = Q1.f27831d;
                                            if (p10 != P0.f27824b) {
                                                I1 i70 = this.f27801e;
                                                abstractC2911o2 = this.f27806j;
                                                int i71 = C2928s0.f28705b;
                                                c2855d1B = p10.b(i70, i61);
                                                if (c2855d1B == null) {
                                                    i11 = i11;
                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                } else {
                                                    AbstractC2845b1 abstractC2845b1 = (AbstractC2845b1) obj2;
                                                    abstractC2845b1.J();
                                                    i11 = i11;
                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b1, c2855d1B, abstractC2911o2, c2923r0);
                                                }
                                            } else {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                        iO = i18;
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        obj4 = obj2;
                                        i56 = i61;
                                        i52 = i52;
                                        i58 = 1;
                                        i59 = 2;
                                        i55 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i51 = i16;
                                    } else {
                                        i11 = i11;
                                        iO = i15;
                                        unsafe = unsafe2;
                                        i14 = i17;
                                    }
                                    break;
                                case 1:
                                    Object obj6 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj6;
                                    i17 = 1048575;
                                    i56 = i61;
                                    c2923r2 = c2923r0;
                                    i53 = iF;
                                    i21 = i68;
                                    i19 = i54;
                                    i20 = i57;
                                    if (i63 == 5) {
                                        i54 = i19 | i66;
                                        C2945v2.u(obj4, j10, Float.intBitsToFloat(C2928s0.c(bArr, i21)));
                                        obj4 = obj4;
                                        unsafe5 = unsafe3;
                                        i11 = i11;
                                        bArr7 = bArr;
                                        i56 = i56;
                                        i53 = i53;
                                        i52 = i52;
                                        i57 = i20;
                                        i58 = 1;
                                        i59 = 2;
                                        i51 = 0;
                                        iO = i21 + 4;
                                        c2923r9 = c2923r2;
                                    } else {
                                        unsafe2 = unsafe3;
                                        i15 = i21;
                                        c2923r1 = c2923r2;
                                        i61 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i54 = i19;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i55;
                                        if (i13 == i12) {
                                        }
                                        if (this.f27802f) {
                                            p10 = c2923r1.f28699d;
                                            P0 p12 = P0.f27824b;
                                            int i610 = Q1.f27831d;
                                            if (p10 != P0.f27824b) {
                                                I1 i72 = this.f27801e;
                                                abstractC2911o2 = this.f27806j;
                                                int i73 = C2928s0.f28705b;
                                                c2855d1B = p10.b(i72, i61);
                                                if (c2855d1B == null) {
                                                    i11 = i11;
                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                } else {
                                                    AbstractC2845b1 abstractC2845b2 = (AbstractC2845b1) obj2;
                                                    abstractC2845b2.J();
                                                    i11 = i11;
                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b2, c2855d1B, abstractC2911o2, c2923r0);
                                                }
                                            } else {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                        iO = i18;
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        obj4 = obj2;
                                        i56 = i61;
                                        i52 = i52;
                                        i58 = 1;
                                        i59 = 2;
                                        i55 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i51 = i16;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    i56 = i61;
                                    c2923r2 = c2923r0;
                                    i53 = iF;
                                    i21 = i68;
                                    i22 = 0;
                                    bArr2 = bArr;
                                    i19 = i54;
                                    i20 = i57;
                                    if (i63 == 0) {
                                        i54 = i19 | i66;
                                        iM = C2928s0.m(bArr2, i21, c2923r2);
                                        unsafe5.putLong(obj4, j10, c2923r2.f28697b);
                                        obj4 = obj4;
                                        unsafe5 = unsafe5;
                                        int i74 = i53;
                                        i51 = i22;
                                        iO = iM;
                                        i53 = i74;
                                        bArr7 = bArr2;
                                        c2923r9 = c2923r2;
                                        i56 = i56;
                                        i57 = i20;
                                    }
                                    Object obj7 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj7;
                                    unsafe2 = unsafe3;
                                    i15 = i21;
                                    c2923r1 = c2923r2;
                                    i61 = i56;
                                    i53 = i53;
                                    i57 = i20;
                                    i54 = i19;
                                    i16 = 0;
                                    obj2 = obj4;
                                    i13 = i55;
                                    if (i13 == i12) {
                                    }
                                    if (this.f27802f) {
                                        p10 = c2923r1.f28699d;
                                        P0 p13 = P0.f27824b;
                                        int i611 = Q1.f27831d;
                                        if (p10 != P0.f27824b) {
                                            I1 i75 = this.f27801e;
                                            abstractC2911o2 = this.f27806j;
                                            int i76 = C2928s0.f28705b;
                                            c2855d1B = p10.b(i75, i61);
                                            if (c2855d1B == null) {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                            } else {
                                                AbstractC2845b1 abstractC2845b3 = (AbstractC2845b1) obj2;
                                                abstractC2845b3.J();
                                                i11 = i11;
                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b3, c2855d1B, abstractC2911o2, c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                    } else {
                                        i11 = i11;
                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                    }
                                    iO = i18;
                                    bArr7 = bArr;
                                    c2923r9 = c2923r0;
                                    obj4 = obj2;
                                    i56 = i61;
                                    i52 = i52;
                                    i58 = 1;
                                    i59 = 2;
                                    i55 = i13 == true ? 1 : 0;
                                    unsafe5 = unsafe2;
                                    i51 = i16;
                                    break;
                                case 4:
                                case 11:
                                    i56 = i61;
                                    c2923r2 = c2923r0;
                                    i53 = iF;
                                    i21 = i68;
                                    i23 = 0;
                                    i19 = i54;
                                    i20 = i57;
                                    if (i63 == 0) {
                                        i54 = i19 | i66;
                                        iJ = C2928s0.j(bArr, i21, c2923r2);
                                        unsafe5.putInt(obj4, j10, c2923r2.f28696a);
                                        bArr7 = bArr;
                                        c2923r9 = c2923r2;
                                        i56 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i58 = 1;
                                        i59 = 2;
                                        i51 = i23;
                                        iO = iJ;
                                    } else {
                                        Object obj8 = obj4;
                                        unsafe3 = unsafe5;
                                        obj4 = obj8;
                                        unsafe2 = unsafe3;
                                        i15 = i21;
                                        c2923r1 = c2923r2;
                                        i61 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i54 = i19;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i55;
                                        if (i13 == i12) {
                                        }
                                        if (this.f27802f) {
                                            p10 = c2923r1.f28699d;
                                            P0 p14 = P0.f27824b;
                                            int i612 = Q1.f27831d;
                                            if (p10 != P0.f27824b) {
                                                I1 i77 = this.f27801e;
                                                abstractC2911o2 = this.f27806j;
                                                int i78 = C2928s0.f28705b;
                                                c2855d1B = p10.b(i77, i61);
                                                if (c2855d1B == null) {
                                                    i11 = i11;
                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                } else {
                                                    AbstractC2845b1 abstractC2845b4 = (AbstractC2845b1) obj2;
                                                    abstractC2845b4.J();
                                                    i11 = i11;
                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b4, c2855d1B, abstractC2911o2, c2923r0);
                                                }
                                            } else {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                        iO = i18;
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        obj4 = obj2;
                                        i56 = i61;
                                        i52 = i52;
                                        i58 = 1;
                                        i59 = 2;
                                        i55 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i51 = i16;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    i17 = 1048575;
                                    i56 = i61;
                                    i53 = iF;
                                    i21 = i68;
                                    i22 = 0;
                                    Object obj9 = obj4;
                                    i19 = i54;
                                    i20 = i57;
                                    unsafe4 = unsafe5;
                                    if (i63 == i58) {
                                        iM = i21 + 8;
                                        i54 = i19 | i66;
                                        c2923r2 = c2923r0;
                                        obj4 = obj9;
                                        bArr2 = bArr;
                                        unsafe5 = unsafe4;
                                        unsafe5.putLong(obj4, j10, C2928s0.q(bArr, i21));
                                        int i79 = i53;
                                        i51 = i22;
                                        iO = iM;
                                        i53 = i79;
                                        bArr7 = bArr2;
                                        c2923r9 = c2923r2;
                                        i56 = i56;
                                        i57 = i20;
                                    } else {
                                        c2923r2 = c2923r0;
                                        obj4 = obj9;
                                        unsafe3 = unsafe4;
                                        unsafe2 = unsafe3;
                                        i15 = i21;
                                        c2923r1 = c2923r2;
                                        i61 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i54 = i19;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i55;
                                        if (i13 == i12) {
                                        }
                                        if (this.f27802f) {
                                            p10 = c2923r1.f28699d;
                                            P0 p15 = P0.f27824b;
                                            int i613 = Q1.f27831d;
                                            if (p10 != P0.f27824b) {
                                                I1 i710 = this.f27801e;
                                                abstractC2911o2 = this.f27806j;
                                                int i711 = C2928s0.f28705b;
                                                c2855d1B = p10.b(i710, i61);
                                                if (c2855d1B == null) {
                                                    i11 = i11;
                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                } else {
                                                    AbstractC2845b1 abstractC2845b5 = (AbstractC2845b1) obj2;
                                                    abstractC2845b5.J();
                                                    i11 = i11;
                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b5, c2855d1B, abstractC2911o2, c2923r0);
                                                }
                                            } else {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                        iO = i18;
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        obj4 = obj2;
                                        i56 = i61;
                                        i52 = i52;
                                        i58 = 1;
                                        i59 = 2;
                                        i55 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i51 = i16;
                                    }
                                    break;
                                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                                case 13:
                                    i56 = i61;
                                    i53 = iF;
                                    i21 = i68;
                                    obj3 = obj4;
                                    i19 = i54;
                                    i20 = i57;
                                    c2923r3 = c2923r0;
                                    unsafe4 = unsafe5;
                                    if (i63 == 5) {
                                        i54 = i19 | i66;
                                        unsafe4.putInt(obj3, j10, C2928s0.c(bArr, i21));
                                        i11 = i11;
                                        bArr7 = bArr;
                                        unsafe5 = unsafe4;
                                        i53 = i53;
                                        i52 = i52;
                                        i57 = i20;
                                        i59 = 2;
                                        i51 = 0;
                                        iO = i21 + 4;
                                        c2923r9 = c2923r3;
                                        obj4 = obj3;
                                        i56 = i56;
                                    } else {
                                        c2923r2 = c2923r3;
                                        obj4 = obj3;
                                        unsafe3 = unsafe4;
                                        unsafe2 = unsafe3;
                                        i15 = i21;
                                        c2923r1 = c2923r2;
                                        i61 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i54 = i19;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i55;
                                        if (i13 == i12) {
                                        }
                                        if (this.f27802f) {
                                            p10 = c2923r1.f28699d;
                                            P0 p16 = P0.f27824b;
                                            int i614 = Q1.f27831d;
                                            if (p10 != P0.f27824b) {
                                                I1 i712 = this.f27801e;
                                                abstractC2911o2 = this.f27806j;
                                                int i713 = C2928s0.f28705b;
                                                c2855d1B = p10.b(i712, i61);
                                                if (c2855d1B == null) {
                                                    i11 = i11;
                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                } else {
                                                    AbstractC2845b1 abstractC2845b6 = (AbstractC2845b1) obj2;
                                                    abstractC2845b6.J();
                                                    i11 = i11;
                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b6, c2855d1B, abstractC2911o2, c2923r0);
                                                }
                                            } else {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                        iO = i18;
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        obj4 = obj2;
                                        i56 = i61;
                                        i52 = i52;
                                        i58 = 1;
                                        i59 = 2;
                                        i55 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i51 = i16;
                                    }
                                    break;
                                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                                    i56 = i61;
                                    i53 = iF;
                                    i21 = i68;
                                    i23 = 0;
                                    obj3 = obj4;
                                    i19 = i54;
                                    i20 = i57;
                                    c2923r3 = c2923r0;
                                    unsafe4 = unsafe5;
                                    bArr3 = bArr;
                                    if (i63 == 0) {
                                        i54 = i19 | i66;
                                        iJ = C2928s0.m(bArr3, i21, c2923r3);
                                        C2945v2.r(obj3, j10, c2923r3.f28697b != 0 ? i58 : 0);
                                        bArr7 = bArr3;
                                        c2923r9 = c2923r3;
                                        obj4 = obj3;
                                        i56 = i56;
                                        unsafe5 = unsafe4;
                                        i53 = i53;
                                        i57 = i20;
                                        i59 = 2;
                                        i51 = i23;
                                        iO = iJ;
                                    } else {
                                        c2923r2 = c2923r3;
                                        obj4 = obj3;
                                        unsafe3 = unsafe4;
                                        unsafe2 = unsafe3;
                                        i15 = i21;
                                        c2923r1 = c2923r2;
                                        i61 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i54 = i19;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i55;
                                        if (i13 == i12) {
                                        }
                                        if (this.f27802f) {
                                            p10 = c2923r1.f28699d;
                                            P0 p17 = P0.f27824b;
                                            int i615 = Q1.f27831d;
                                            if (p10 != P0.f27824b) {
                                                I1 i714 = this.f27801e;
                                                abstractC2911o2 = this.f27806j;
                                                int i715 = C2928s0.f28705b;
                                                c2855d1B = p10.b(i714, i61);
                                                if (c2855d1B == null) {
                                                    i11 = i11;
                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                } else {
                                                    AbstractC2845b1 abstractC2845b7 = (AbstractC2845b1) obj2;
                                                    abstractC2845b7.J();
                                                    i11 = i11;
                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b7, c2855d1B, abstractC2911o2, c2923r0);
                                                }
                                            } else {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                        iO = i18;
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        obj4 = obj2;
                                        i56 = i61;
                                        i52 = i52;
                                        i58 = 1;
                                        i59 = 2;
                                        i55 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i51 = i16;
                                    }
                                    break;
                                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                                    i56 = i61;
                                    i53 = iF;
                                    i21 = i68;
                                    obj3 = obj4;
                                    c2923r3 = c2923r0;
                                    i19 = i54;
                                    i20 = i57;
                                    unsafe4 = unsafe5;
                                    bArr3 = bArr;
                                    if (i63 == i59) {
                                        if ((i64 & 536870912) != 0) {
                                            iJ = C2928s0.j(bArr3, i21, c2923r3);
                                            int i80 = c2923r3.f28696a;
                                            if (i80 < 0) {
                                                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            int i81 = i19 | i66;
                                            if (i80 == 0) {
                                                c2923r3.f28698c = "";
                                                i25 = i81;
                                                i23 = 0;
                                            } else {
                                                int length = bArr3.length;
                                                int i82 = B2.f27739b;
                                                if ((iJ | i80 | ((length - iJ) - i80)) < 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iJ), Integer.valueOf(i80)));
                                                }
                                                int i83 = iJ + i80;
                                                char[] cArr = new char[i80];
                                                int i84 = 0;
                                                while (true) {
                                                    i24 = iJ;
                                                    if (iJ < i83) {
                                                        byte b10 = bArr3[i24];
                                                        if (C2955x2.d(b10)) {
                                                            cArr[i84] = (char) b10;
                                                            iJ = i24 + 1;
                                                            i84++;
                                                        }
                                                    }
                                                }
                                                while (true) {
                                                    int i85 = i24;
                                                    while (true) {
                                                        if (i85 < i83) {
                                                            int i86 = i85;
                                                            i85 = i86 + 1;
                                                            i81 = i81;
                                                            byte b11 = bArr3[i86];
                                                            if (C2955x2.d(b11)) {
                                                                int i87 = i84 + 1;
                                                                cArr[i84] = (char) b11;
                                                                while (true) {
                                                                    i84 = i87;
                                                                    if (i85 < i83) {
                                                                        byte b12 = bArr3[i85];
                                                                        if (C2955x2.d(b12)) {
                                                                            i85++;
                                                                            i87 = i84 + 1;
                                                                            cArr[i84] = (char) b12;
                                                                        }
                                                                    }
                                                                }
                                                                i81 = i81;
                                                            } else if (b11 >= -32) {
                                                                if (b11 >= -16) {
                                                                    i26 = i83;
                                                                    if (i85 >= i26 - 2) {
                                                                        throw new zzer("Protocol message had invalid UTF-8.");
                                                                    }
                                                                    char[] cArr2 = cArr;
                                                                    int i88 = i84;
                                                                    C2955x2.a(b11, bArr3[i85], bArr3[i86 + 2], bArr3[i86 + 3], cArr2, i88);
                                                                    i84 = i88 + 2;
                                                                    cArr = cArr2;
                                                                    i85 = i86 + 4;
                                                                } else {
                                                                    if (i85 >= i83 - 1) {
                                                                        throw new zzer("Protocol message had invalid UTF-8.");
                                                                    }
                                                                    i26 = i83;
                                                                    C2955x2.b(b11, bArr3[i85], bArr3[i86 + 2], cArr, i84);
                                                                    i84++;
                                                                    i85 = i86 + 3;
                                                                }
                                                                i83 = i26;
                                                            } else {
                                                                if (i85 >= i83) {
                                                                    throw new zzer("Protocol message had invalid UTF-8.");
                                                                }
                                                                i24 = i86 + 2;
                                                                C2955x2.c(b11, bArr3[i85], cArr, i84);
                                                                i81 = i81;
                                                                i84++;
                                                            }
                                                        } else {
                                                            i25 = i81;
                                                            i23 = 0;
                                                            c2923r3.f28698c = new String(cArr, 0, i84);
                                                            iJ = i83;
                                                        }
                                                    }
                                                }
                                            }
                                            i54 = i25;
                                        } else {
                                            i23 = 0;
                                            iJ = C2928s0.h(bArr3, i21, c2923r3);
                                            i54 = i19 | i66;
                                        }
                                        unsafe4.putObject(obj3, j10, c2923r3.f28698c);
                                        bArr7 = bArr3;
                                        c2923r9 = c2923r3;
                                        obj4 = obj3;
                                        i56 = i56;
                                        unsafe5 = unsafe4;
                                        i53 = i53;
                                        i57 = i20;
                                        i59 = 2;
                                        i51 = i23;
                                        iO = iJ;
                                    } else {
                                        c2923r2 = c2923r3;
                                        obj4 = obj3;
                                        unsafe3 = unsafe4;
                                        unsafe2 = unsafe3;
                                        i15 = i21;
                                        c2923r1 = c2923r2;
                                        i61 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i54 = i19;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i55;
                                        if (i13 == i12) {
                                        }
                                        if (this.f27802f) {
                                            p10 = c2923r1.f28699d;
                                            P0 p18 = P0.f27824b;
                                            int i616 = Q1.f27831d;
                                            if (p10 != P0.f27824b) {
                                                I1 i716 = this.f27801e;
                                                abstractC2911o2 = this.f27806j;
                                                int i717 = C2928s0.f28705b;
                                                c2855d1B = p10.b(i716, i61);
                                                if (c2855d1B == null) {
                                                    i11 = i11;
                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                } else {
                                                    AbstractC2845b1 abstractC2845b8 = (AbstractC2845b1) obj2;
                                                    abstractC2845b8.J();
                                                    i11 = i11;
                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b8, c2855d1B, abstractC2911o2, c2923r0);
                                                }
                                            } else {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                        iO = i18;
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        obj4 = obj2;
                                        i56 = i61;
                                        i52 = i52;
                                        i58 = 1;
                                        i59 = 2;
                                        i55 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i51 = i16;
                                    }
                                    break;
                                case 9:
                                    Object obj10 = obj4;
                                    Unsafe unsafe6 = unsafe5;
                                    i53 = iF;
                                    i19 = i54;
                                    i20 = i57;
                                    int i89 = i59;
                                    i56 = i61;
                                    if (i63 == i89) {
                                        Object objM = this.M(obj10, i53);
                                        InterfaceC2846b2 interfaceC2846b2K = this.K(i53);
                                        i55 = i55 == true ? 1 : 0;
                                        c2923r9 = c2923r0;
                                        iO = C2928s0.o(objM, interfaceC2846b2K, bArr, i68, i11, c2923r9);
                                        this.o(obj10, i53, objM);
                                        bArr7 = bArr;
                                        obj4 = obj10;
                                        i56 = i56;
                                        i59 = i89;
                                        unsafe5 = unsafe6;
                                        i57 = i20;
                                        i54 = i19 | i66;
                                        i53 = i53;
                                        i51 = 0;
                                    } else {
                                        i55 = i55 == true ? 1 : 0;
                                        i21 = i68;
                                        c2923r2 = c2923r0;
                                        obj4 = obj10;
                                        unsafe3 = unsafe6;
                                        i17 = 1048575;
                                        unsafe2 = unsafe3;
                                        i15 = i21;
                                        c2923r1 = c2923r2;
                                        i61 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i54 = i19;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i55;
                                        if (i13 == i12) {
                                        }
                                        if (this.f27802f) {
                                            p10 = c2923r1.f28699d;
                                            P0 p19 = P0.f27824b;
                                            int i617 = Q1.f27831d;
                                            if (p10 != P0.f27824b) {
                                                I1 i718 = this.f27801e;
                                                abstractC2911o2 = this.f27806j;
                                                int i719 = C2928s0.f28705b;
                                                c2855d1B = p10.b(i718, i61);
                                                if (c2855d1B == null) {
                                                    i11 = i11;
                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                } else {
                                                    AbstractC2845b1 abstractC2845b9 = (AbstractC2845b1) obj2;
                                                    abstractC2845b9.J();
                                                    i11 = i11;
                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b9, c2855d1B, abstractC2911o2, c2923r0);
                                                }
                                            } else {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                        iO = i18;
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        obj4 = obj2;
                                        i56 = i61;
                                        i52 = i52;
                                        i58 = 1;
                                        i59 = 2;
                                        i55 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i51 = i16;
                                    }
                                    break;
                                case 10:
                                    Object obj11 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj11;
                                    i53 = iF;
                                    i27 = i55 == true ? 1 : 0;
                                    i56 = i61;
                                    i28 = i68;
                                    c2923r9 = c2923r0;
                                    i19 = i54;
                                    i20 = i57;
                                    int i90 = i59;
                                    if (i63 == i90) {
                                        int iA = C2928s0.a(bArr, i28, c2923r9);
                                        unsafe3.putObject(obj4, j10, c2923r9.f28698c);
                                        obj4 = obj4;
                                        unsafe5 = unsafe3;
                                        i55 = i27 == true ? 1 : 0;
                                        bArr7 = bArr;
                                        i59 = i90;
                                        i57 = i20;
                                        iO = iA;
                                        c2923r9 = c2923r9;
                                        i54 = i19 | i66;
                                        i56 = i56;
                                        i53 = i53;
                                        i51 = 0;
                                    } else {
                                        i55 = i27;
                                        i21 = i28;
                                        c2923r2 = c2923r9;
                                        i17 = 1048575;
                                        unsafe2 = unsafe3;
                                        i15 = i21;
                                        c2923r1 = c2923r2;
                                        i61 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i54 = i19;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i55;
                                        if (i13 == i12) {
                                        }
                                        if (this.f27802f) {
                                            p10 = c2923r1.f28699d;
                                            P0 p110 = P0.f27824b;
                                            int i618 = Q1.f27831d;
                                            if (p10 != P0.f27824b) {
                                                I1 i7110 = this.f27801e;
                                                abstractC2911o2 = this.f27806j;
                                                int i7111 = C2928s0.f28705b;
                                                c2855d1B = p10.b(i7110, i61);
                                                if (c2855d1B == null) {
                                                    i11 = i11;
                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                } else {
                                                    AbstractC2845b1 abstractC2845b10 = (AbstractC2845b1) obj2;
                                                    abstractC2845b10.J();
                                                    i11 = i11;
                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b10, c2855d1B, abstractC2911o2, c2923r0);
                                                }
                                            } else {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                        iO = i18;
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        obj4 = obj2;
                                        i56 = i61;
                                        i52 = i52;
                                        i58 = 1;
                                        i59 = 2;
                                        i55 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i51 = i16;
                                    }
                                    break;
                                case 12:
                                    Object obj12 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj12;
                                    bArr7 = bArr;
                                    i53 = iF;
                                    i27 = i55 == true ? 1 : 0;
                                    i56 = i61;
                                    i28 = i68;
                                    c2923r9 = c2923r0;
                                    if (i63 == 0) {
                                        int iJ7 = C2928s0.j(bArr7, i28, c2923r9);
                                        int i91 = c2923r9.f28696a;
                                        iO = iJ7;
                                        InterfaceC2880i1 interfaceC2880i1J = this.J(i53);
                                        if ((i64 & Integer.MIN_VALUE) == 0 || interfaceC2880i1J == null || interfaceC2880i1J.l(i91)) {
                                            int i92 = i57;
                                            i54 |= i66;
                                            unsafe3.putInt(obj4, j10, i91);
                                            unsafe5 = unsafe3;
                                            i57 = i92;
                                        } else {
                                            z(obj4).j(i27 == true ? 1 : 0, Long.valueOf(i91));
                                            unsafe5 = unsafe3;
                                            i57 = i57;
                                            i54 = i54;
                                        }
                                        i51 = 0;
                                        i55 = i27 == true ? 1 : 0;
                                    } else {
                                        i19 = i54;
                                        i20 = i57;
                                        i55 = i27;
                                        i21 = i28;
                                        c2923r2 = c2923r9;
                                        i17 = 1048575;
                                        unsafe2 = unsafe3;
                                        i15 = i21;
                                        c2923r1 = c2923r2;
                                        i61 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i54 = i19;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i55;
                                        if (i13 == i12) {
                                        }
                                        if (this.f27802f) {
                                            p10 = c2923r1.f28699d;
                                            P0 p111 = P0.f27824b;
                                            int i619 = Q1.f27831d;
                                            if (p10 != P0.f27824b) {
                                                I1 i7112 = this.f27801e;
                                                abstractC2911o2 = this.f27806j;
                                                int i7113 = C2928s0.f28705b;
                                                c2855d1B = p10.b(i7112, i61);
                                                if (c2855d1B == null) {
                                                    i11 = i11;
                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                } else {
                                                    AbstractC2845b1 abstractC2845b11 = (AbstractC2845b1) obj2;
                                                    abstractC2845b11.J();
                                                    i11 = i11;
                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b11, c2855d1B, abstractC2911o2, c2923r0);
                                                }
                                            } else {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                        iO = i18;
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        obj4 = obj2;
                                        i56 = i61;
                                        i52 = i52;
                                        i58 = 1;
                                        i59 = 2;
                                        i55 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i51 = i16;
                                    }
                                    break;
                                case 15:
                                    Object obj13 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj13;
                                    bArr4 = bArr;
                                    i53 = iF;
                                    i56 = i61;
                                    c2923r4 = c2923r0;
                                    if (i63 == 0) {
                                        i54 |= i66;
                                        iJ2 = C2928s0.j(bArr4, i68, c2923r4);
                                        unsafe3.putInt(obj4, j10, H0.a(c2923r4.f28696a));
                                        obj4 = obj4;
                                        unsafe5 = unsafe3;
                                        i55 = i55 == true ? 1 : 0;
                                        bArr7 = bArr4;
                                        c2923r9 = c2923r4;
                                        iO = iJ2;
                                        i56 = i56;
                                        i53 = i53;
                                        i52 = i52;
                                        i51 = 0;
                                    } else {
                                        i17 = 1048575;
                                        i55 = i55 == true ? 1 : 0;
                                        c2923r2 = c2923r4;
                                        i19 = i54;
                                        i20 = i57;
                                        i21 = i68;
                                        unsafe2 = unsafe3;
                                        i15 = i21;
                                        c2923r1 = c2923r2;
                                        i61 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i54 = i19;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i55;
                                        if (i13 == i12) {
                                        }
                                        if (this.f27802f) {
                                            p10 = c2923r1.f28699d;
                                            P0 p112 = P0.f27824b;
                                            int i6110 = Q1.f27831d;
                                            if (p10 != P0.f27824b) {
                                                I1 i7114 = this.f27801e;
                                                abstractC2911o2 = this.f27806j;
                                                int i7115 = C2928s0.f28705b;
                                                c2855d1B = p10.b(i7114, i61);
                                                if (c2855d1B == null) {
                                                    i11 = i11;
                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                } else {
                                                    AbstractC2845b1 abstractC2845b12 = (AbstractC2845b1) obj2;
                                                    abstractC2845b12.J();
                                                    i11 = i11;
                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b12, c2855d1B, abstractC2911o2, c2923r0);
                                                }
                                            } else {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                        iO = i18;
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        obj4 = obj2;
                                        i56 = i61;
                                        i52 = i52;
                                        i58 = 1;
                                        i59 = 2;
                                        i55 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i51 = i16;
                                    }
                                    break;
                                case 16:
                                    bArr4 = bArr;
                                    i53 = iF;
                                    i56 = i61;
                                    c2923r4 = c2923r0;
                                    if (i63 == 0) {
                                        i54 |= i66;
                                        iJ2 = C2928s0.m(bArr4, i68, c2923r4);
                                        unsafe5.putLong(obj4, j10, H0.b(c2923r4.f28697b));
                                        obj4 = obj4;
                                        unsafe5 = unsafe5;
                                        bArr7 = bArr4;
                                        c2923r9 = c2923r4;
                                        iO = iJ2;
                                        i56 = i56;
                                        i53 = i53;
                                        i52 = i52;
                                        i51 = 0;
                                    } else {
                                        Object obj14 = obj4;
                                        unsafe3 = unsafe5;
                                        obj4 = obj14;
                                        i21 = i68;
                                        c2923r2 = c2923r4;
                                        i19 = i54;
                                        i20 = i57;
                                        i17 = 1048575;
                                        unsafe2 = unsafe3;
                                        i15 = i21;
                                        c2923r1 = c2923r2;
                                        i61 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i54 = i19;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i55;
                                        if (i13 == i12) {
                                        }
                                        if (this.f27802f) {
                                            p10 = c2923r1.f28699d;
                                            P0 p113 = P0.f27824b;
                                            int i6111 = Q1.f27831d;
                                            if (p10 != P0.f27824b) {
                                                I1 i7116 = this.f27801e;
                                                abstractC2911o2 = this.f27806j;
                                                int i7117 = C2928s0.f28705b;
                                                c2855d1B = p10.b(i7116, i61);
                                                if (c2855d1B == null) {
                                                    i11 = i11;
                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                } else {
                                                    AbstractC2845b1 abstractC2845b13 = (AbstractC2845b1) obj2;
                                                    abstractC2845b13.J();
                                                    i11 = i11;
                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b13, c2855d1B, abstractC2911o2, c2923r0);
                                                }
                                            } else {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                        iO = i18;
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        obj4 = obj2;
                                        i56 = i61;
                                        i52 = i52;
                                        i58 = 1;
                                        i59 = 2;
                                        i55 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i51 = i16;
                                    }
                                    break;
                                default:
                                    if (i63 == 3) {
                                        i54 |= i66;
                                        Object objM2 = this.M(obj4, iF);
                                        int i93 = iF;
                                        int iN = C2928s0.n(objM2, this.K(iF), bArr, i68, i11, (i61 << 3) | 4, c2923r0);
                                        this.o(obj4, i93, objM2);
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        i56 = i61;
                                        i53 = i93;
                                        i52 = i52;
                                        i51 = 0;
                                        iO = iN;
                                        i11 = i11;
                                    } else {
                                        i53 = iF;
                                        i56 = i61;
                                        Object obj15 = obj4;
                                        unsafe3 = unsafe5;
                                        obj4 = obj15;
                                        c2923r2 = c2923r0;
                                        i19 = i54;
                                        i20 = i57;
                                        i17 = 1048575;
                                        i21 = i68;
                                        unsafe2 = unsafe3;
                                        i15 = i21;
                                        c2923r1 = c2923r2;
                                        i61 = i56;
                                        i53 = i53;
                                        i57 = i20;
                                        i54 = i19;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i55;
                                        if (i13 == i12) {
                                        }
                                        if (this.f27802f) {
                                            p10 = c2923r1.f28699d;
                                            P0 p114 = P0.f27824b;
                                            int i6112 = Q1.f27831d;
                                            if (p10 != P0.f27824b) {
                                                I1 i7118 = this.f27801e;
                                                abstractC2911o2 = this.f27806j;
                                                int i7119 = C2928s0.f28705b;
                                                c2855d1B = p10.b(i7118, i61);
                                                if (c2855d1B == null) {
                                                    i11 = i11;
                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                } else {
                                                    AbstractC2845b1 abstractC2845b14 = (AbstractC2845b1) obj2;
                                                    abstractC2845b14.J();
                                                    i11 = i11;
                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b14, c2855d1B, abstractC2911o2, c2923r0);
                                                }
                                            } else {
                                                i11 = i11;
                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                            }
                                        } else {
                                            i11 = i11;
                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                        }
                                        iO = i18;
                                        bArr7 = bArr;
                                        c2923r9 = c2923r0;
                                        obj4 = obj2;
                                        i56 = i61;
                                        i52 = i52;
                                        i58 = 1;
                                        i59 = 2;
                                        i55 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i51 = i16;
                                    }
                                    break;
                            }
                        } else {
                            Object obj16 = obj4;
                            Unsafe unsafe7 = unsafe5;
                            int i94 = iK;
                            i61 = i61;
                            i16 = 0;
                            i17 = 1048575;
                            int i95 = iF;
                            if (iG3 != 27) {
                                unsafe2 = unsafe7;
                                if (iG3 <= 49) {
                                    long j11 = i64;
                                    Unsafe unsafe8 = f27796m;
                                    InterfaceC2895l1 interfaceC2895l1F = (InterfaceC2895l1) unsafe8.getObject(obj16, j10);
                                    if (!interfaceC2895l1F.c()) {
                                        int size = interfaceC2895l1F.size();
                                        interfaceC2895l1F = interfaceC2895l1F.f(size != 0 ? size + size : 10);
                                        unsafe8.putObject(obj16, j10, interfaceC2895l1F);
                                    }
                                    InterfaceC2895l1 interfaceC2895l1 = interfaceC2895l1F;
                                    switch (iG3) {
                                        case 18:
                                        case 35:
                                            bArr6 = bArr;
                                            i33 = i11;
                                            i29 = i57;
                                            i34 = i55 == true ? 1 : 0;
                                            i35 = i94;
                                            i61 = i61;
                                            i32 = i54;
                                            c2923r5 = c2923r0;
                                            if (i63 == 2) {
                                                int i96 = C2928s0.f28705b;
                                                M0 m10 = (M0) interfaceC2895l1;
                                                iJ3 = C2928s0.j(bArr6, i35, c2923r5);
                                                int i97 = c2923r5.f28696a + iJ3;
                                                while (iJ3 < i97) {
                                                    m10.g(Double.longBitsToDouble(C2928s0.q(bArr6, iJ3)));
                                                    iJ3 += 8;
                                                }
                                                if (iJ3 != i97) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iG = iJ3;
                                            } else if (i63 == 1) {
                                                iG = i35 + 8;
                                                int i98 = C2928s0.f28705b;
                                                M0 m11 = (M0) interfaceC2895l1;
                                                m11.g(Double.longBitsToDouble(C2928s0.q(bArr6, i35)));
                                                while (iG < i33) {
                                                    int iJ8 = C2928s0.j(bArr6, iG, c2923r5);
                                                    if (i34 == c2923r5.f28696a) {
                                                        m11.g(Double.longBitsToDouble(C2928s0.q(bArr6, iJ8)));
                                                        iG = iJ8 + 8;
                                                    }
                                                }
                                            } else {
                                                iG = i35;
                                            }
                                            if (iG != i35) {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                int i99 = i61;
                                                i55 = i34;
                                                i56 = i99;
                                                bArr7 = bArr6;
                                                i11 = i33;
                                                c2923r9 = c2923r5;
                                                i53 = i95;
                                                i52 = i52;
                                                i51 = 0;
                                                i57 = i29;
                                                i54 = i32;
                                                i58 = 1;
                                                i59 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i15 = iG;
                                                i13 = i34;
                                                c2923r1 = c2923r5;
                                                i53 = i95;
                                                i61 = i61;
                                                i57 = i29;
                                                i54 = i32;
                                            }
                                            break;
                                        case 19:
                                        case 36:
                                            bArr6 = bArr;
                                            i33 = i11;
                                            i29 = i57;
                                            i34 = i55 == true ? 1 : 0;
                                            i35 = i94;
                                            i61 = i61;
                                            i32 = i54;
                                            c2923r5 = c2923r0;
                                            if (i63 == 2) {
                                                int i100 = C2928s0.f28705b;
                                                W0 w10 = (W0) interfaceC2895l1;
                                                iJ3 = C2928s0.j(bArr6, i35, c2923r5);
                                                int i101 = c2923r5.f28696a + iJ3;
                                                while (iJ3 < i101) {
                                                    w10.z(Float.intBitsToFloat(C2928s0.c(bArr6, iJ3)));
                                                    iJ3 += 4;
                                                }
                                                if (iJ3 != i101) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iG = iJ3;
                                            } else if (i63 == 5) {
                                                iG = i35 + 4;
                                                int i102 = C2928s0.f28705b;
                                                W0 w11 = (W0) interfaceC2895l1;
                                                w11.z(Float.intBitsToFloat(C2928s0.c(bArr6, i35)));
                                                while (iG < i33) {
                                                    int iJ9 = C2928s0.j(bArr6, iG, c2923r5);
                                                    if (i34 == c2923r5.f28696a) {
                                                        w11.z(Float.intBitsToFloat(C2928s0.c(bArr6, iJ9)));
                                                        iG = iJ9 + 4;
                                                    }
                                                }
                                            } else {
                                                iG = i35;
                                            }
                                            if (iG != i35) {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                int i910 = i61;
                                                i55 = i34;
                                                i56 = i910;
                                                bArr7 = bArr6;
                                                i11 = i33;
                                                c2923r9 = c2923r5;
                                                i53 = i95;
                                                i52 = i52;
                                                i51 = 0;
                                                i57 = i29;
                                                i54 = i32;
                                                i58 = 1;
                                                i59 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i15 = iG;
                                                i13 = i34;
                                                c2923r1 = c2923r5;
                                                i53 = i95;
                                                i61 = i61;
                                                i57 = i29;
                                                i54 = i32;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            bArr6 = bArr;
                                            i33 = i11;
                                            i29 = i57;
                                            i34 = i55 == true ? 1 : 0;
                                            i35 = i94;
                                            i61 = i61;
                                            i32 = i54;
                                            c2923r5 = c2923r0;
                                            if (i63 == 2) {
                                                int i103 = C2928s0.f28705b;
                                                C2954x1 c2954x1 = (C2954x1) interfaceC2895l1;
                                                iJ3 = C2928s0.j(bArr6, i35, c2923r5);
                                                int i104 = c2923r5.f28696a + iJ3;
                                                while (iJ3 < i104) {
                                                    iJ3 = C2928s0.m(bArr6, iJ3, c2923r5);
                                                    c2954x1.g(c2923r5.f28697b);
                                                }
                                                if (iJ3 != i104) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iG = iJ3;
                                            } else if (i63 == 0) {
                                                int i105 = C2928s0.f28705b;
                                                C2954x1 c2954x2 = (C2954x1) interfaceC2895l1;
                                                int iM3 = C2928s0.m(bArr6, i35, c2923r5);
                                                c2954x2.g(c2923r5.f28697b);
                                                while (iM3 < i33) {
                                                    int iJ10 = C2928s0.j(bArr6, iM3, c2923r5);
                                                    if (i34 == c2923r5.f28696a) {
                                                        iM3 = C2928s0.m(bArr6, iJ10, c2923r5);
                                                        c2954x2.g(c2923r5.f28697b);
                                                    } else {
                                                        iG = iM3;
                                                    }
                                                }
                                                iG = iM3;
                                            } else {
                                                iG = i35;
                                            }
                                            if (iG != i35) {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                int i911 = i61;
                                                i55 = i34;
                                                i56 = i911;
                                                bArr7 = bArr6;
                                                i11 = i33;
                                                c2923r9 = c2923r5;
                                                i53 = i95;
                                                i52 = i52;
                                                i51 = 0;
                                                i57 = i29;
                                                i54 = i32;
                                                i58 = 1;
                                                i59 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i15 = iG;
                                                i13 = i34;
                                                c2923r1 = c2923r5;
                                                i53 = i95;
                                                i61 = i61;
                                                i57 = i29;
                                                i54 = i32;
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            bArr6 = bArr;
                                            i36 = i11;
                                            i29 = i57;
                                            i37 = i55 == true ? 1 : 0;
                                            i38 = i94;
                                            i61 = i61;
                                            i32 = i54;
                                            c2923r6 = c2923r0;
                                            if (i63 == 2) {
                                                iG = C2928s0.g(bArr6, i38, interfaceC2895l1, c2923r6);
                                                i35 = i38;
                                                i33 = i36;
                                                c2923r5 = c2923r6;
                                                i34 = i37;
                                            } else if (i63 == 0) {
                                                int iL = C2928s0.l(i37 == true ? 1 : 0, bArr6, i38, i36, interfaceC2895l1, c2923r6);
                                                i34 = i37 == true ? 1 : 0;
                                                i35 = i38;
                                                i33 = i36;
                                                c2923r5 = c2923r6;
                                                iG = iL;
                                            } else {
                                                i35 = i38;
                                                i33 = i36;
                                                c2923r5 = c2923r6;
                                                i34 = i37;
                                                iG = i35;
                                            }
                                            if (iG != i35) {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                int i912 = i61;
                                                i55 = i34;
                                                i56 = i912;
                                                bArr7 = bArr6;
                                                i11 = i33;
                                                c2923r9 = c2923r5;
                                                i53 = i95;
                                                i52 = i52;
                                                i51 = 0;
                                                i57 = i29;
                                                i54 = i32;
                                                i58 = 1;
                                                i59 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i15 = iG;
                                                i13 = i34;
                                                c2923r1 = c2923r5;
                                                i53 = i95;
                                                i61 = i61;
                                                i57 = i29;
                                                i54 = i32;
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            bArr6 = bArr;
                                            i36 = i11;
                                            i29 = i57;
                                            i37 = i55 == true ? 1 : 0;
                                            i38 = i94;
                                            i61 = i61;
                                            i32 = i54;
                                            c2923r6 = c2923r0;
                                            if (i63 != 2) {
                                                if (i63 == 1) {
                                                    i39 = i38 + 8;
                                                    int i106 = C2928s0.f28705b;
                                                    C2954x1 c2954x3 = (C2954x1) interfaceC2895l1;
                                                    c2954x3.g(C2928s0.q(bArr6, i38));
                                                    while (i39 < i36) {
                                                        int iJ11 = C2928s0.j(bArr6, i39, c2923r6);
                                                        if (i37 != c2923r6.f28696a) {
                                                            i35 = i38;
                                                            i33 = i36;
                                                            iG = i39;
                                                            c2923r5 = c2923r6;
                                                            i34 = i37;
                                                            if (iG != i35) {
                                                                i95 = i95;
                                                                bArr6 = bArr6;
                                                                int i913 = i61;
                                                                i55 = i34;
                                                                i56 = i913;
                                                                bArr7 = bArr6;
                                                                i11 = i33;
                                                                c2923r9 = c2923r5;
                                                                i53 = i95;
                                                                i52 = i52;
                                                                i51 = 0;
                                                                i57 = i29;
                                                                i54 = i32;
                                                                i58 = 1;
                                                                i59 = 2;
                                                                obj4 = obj;
                                                                iO = iG;
                                                                unsafe5 = unsafe2;
                                                            } else {
                                                                i95 = i95;
                                                                bArr6 = bArr6;
                                                                obj2 = obj;
                                                                i15 = iG;
                                                                i13 = i34;
                                                                c2923r1 = c2923r5;
                                                                i53 = i95;
                                                                i61 = i61;
                                                                i57 = i29;
                                                                i54 = i32;
                                                            }
                                                        } else {
                                                            c2954x3.g(C2928s0.q(bArr6, iJ11));
                                                            i39 = iJ11 + 8;
                                                        }
                                                        break;
                                                    }
                                                    i35 = i38;
                                                    i33 = i36;
                                                    iG = i39;
                                                    c2923r5 = c2923r6;
                                                    i34 = i37;
                                                    if (iG != i35) {
                                                        i95 = i95;
                                                        bArr6 = bArr6;
                                                        int i914 = i61;
                                                        i55 = i34;
                                                        i56 = i914;
                                                        bArr7 = bArr6;
                                                        i11 = i33;
                                                        c2923r9 = c2923r5;
                                                        i53 = i95;
                                                        i52 = i52;
                                                        i51 = 0;
                                                        i57 = i29;
                                                        i54 = i32;
                                                        i58 = 1;
                                                        i59 = 2;
                                                        obj4 = obj;
                                                        iO = iG;
                                                        unsafe5 = unsafe2;
                                                    } else {
                                                        i95 = i95;
                                                        bArr6 = bArr6;
                                                        obj2 = obj;
                                                        i15 = iG;
                                                        i13 = i34;
                                                        c2923r1 = c2923r5;
                                                        i53 = i95;
                                                        i61 = i61;
                                                        i57 = i29;
                                                        i54 = i32;
                                                    }
                                                }
                                                i35 = i38;
                                                i33 = i36;
                                                c2923r5 = c2923r6;
                                                i34 = i37;
                                                iG = i35;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i915 = i61;
                                                    i55 = i34;
                                                    i56 = i915;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                                break;
                                            } else {
                                                int i107 = C2928s0.f28705b;
                                                C2954x1 c2954x4 = (C2954x1) interfaceC2895l1;
                                                iJ4 = C2928s0.j(bArr6, i38, c2923r6);
                                                int i108 = c2923r6.f28696a + iJ4;
                                                while (iJ4 < i108) {
                                                    c2954x4.g(C2928s0.q(bArr6, iJ4));
                                                    iJ4 += 8;
                                                }
                                                if (iJ4 != i108) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i35 = i38;
                                                iG = iJ4;
                                                c2923r5 = c2923r6;
                                                i33 = i36;
                                                i34 = i37;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i916 = i61;
                                                    i55 = i34;
                                                    i56 = i916;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            bArr6 = bArr;
                                            i36 = i11;
                                            i29 = i57;
                                            i37 = i55 == true ? 1 : 0;
                                            i38 = i94;
                                            i61 = i61;
                                            i32 = i54;
                                            c2923r6 = c2923r0;
                                            if (i63 != 2) {
                                                if (i63 == 5) {
                                                    i39 = i38 + 4;
                                                    int i109 = C2928s0.f28705b;
                                                    C2865f1 c2865f1 = (C2865f1) interfaceC2895l1;
                                                    c2865f1.h(C2928s0.c(bArr6, i38));
                                                    while (i39 < i36) {
                                                        int iJ12 = C2928s0.j(bArr6, i39, c2923r6);
                                                        if (i37 != c2923r6.f28696a) {
                                                            i35 = i38;
                                                            i33 = i36;
                                                            iG = i39;
                                                            c2923r5 = c2923r6;
                                                            i34 = i37;
                                                            if (iG != i35) {
                                                                i95 = i95;
                                                                bArr6 = bArr6;
                                                                int i917 = i61;
                                                                i55 = i34;
                                                                i56 = i917;
                                                                bArr7 = bArr6;
                                                                i11 = i33;
                                                                c2923r9 = c2923r5;
                                                                i53 = i95;
                                                                i52 = i52;
                                                                i51 = 0;
                                                                i57 = i29;
                                                                i54 = i32;
                                                                i58 = 1;
                                                                i59 = 2;
                                                                obj4 = obj;
                                                                iO = iG;
                                                                unsafe5 = unsafe2;
                                                            } else {
                                                                i95 = i95;
                                                                bArr6 = bArr6;
                                                                obj2 = obj;
                                                                i15 = iG;
                                                                i13 = i34;
                                                                c2923r1 = c2923r5;
                                                                i53 = i95;
                                                                i61 = i61;
                                                                i57 = i29;
                                                                i54 = i32;
                                                            }
                                                        } else {
                                                            c2865f1.h(C2928s0.c(bArr6, iJ12));
                                                            i39 = iJ12 + 4;
                                                        }
                                                        break;
                                                    }
                                                    i35 = i38;
                                                    i33 = i36;
                                                    iG = i39;
                                                    c2923r5 = c2923r6;
                                                    i34 = i37;
                                                    if (iG != i35) {
                                                        i95 = i95;
                                                        bArr6 = bArr6;
                                                        int i918 = i61;
                                                        i55 = i34;
                                                        i56 = i918;
                                                        bArr7 = bArr6;
                                                        i11 = i33;
                                                        c2923r9 = c2923r5;
                                                        i53 = i95;
                                                        i52 = i52;
                                                        i51 = 0;
                                                        i57 = i29;
                                                        i54 = i32;
                                                        i58 = 1;
                                                        i59 = 2;
                                                        obj4 = obj;
                                                        iO = iG;
                                                        unsafe5 = unsafe2;
                                                    } else {
                                                        i95 = i95;
                                                        bArr6 = bArr6;
                                                        obj2 = obj;
                                                        i15 = iG;
                                                        i13 = i34;
                                                        c2923r1 = c2923r5;
                                                        i53 = i95;
                                                        i61 = i61;
                                                        i57 = i29;
                                                        i54 = i32;
                                                    }
                                                }
                                                i35 = i38;
                                                i33 = i36;
                                                c2923r5 = c2923r6;
                                                i34 = i37;
                                                iG = i35;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i919 = i61;
                                                    i55 = i34;
                                                    i56 = i919;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                                break;
                                            } else {
                                                int i110 = C2928s0.f28705b;
                                                C2865f1 c2865f2 = (C2865f1) interfaceC2895l1;
                                                iJ4 = C2928s0.j(bArr6, i38, c2923r6);
                                                int i111 = c2923r6.f28696a + iJ4;
                                                while (iJ4 < i111) {
                                                    c2865f2.h(C2928s0.c(bArr6, iJ4));
                                                    iJ4 += 4;
                                                }
                                                if (iJ4 != i111) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i35 = i38;
                                                iG = iJ4;
                                                c2923r5 = c2923r6;
                                                i33 = i36;
                                                i34 = i37;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i9110 = i61;
                                                    i55 = i34;
                                                    i56 = i9110;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            bArr6 = bArr;
                                            i36 = i11;
                                            i29 = i57;
                                            i37 = i55 == true ? 1 : 0;
                                            i38 = i94;
                                            i61 = i61;
                                            i32 = i54;
                                            c2923r6 = c2923r0;
                                            if (i63 != 2) {
                                                if (i63 == 0) {
                                                    int i112 = C2928s0.f28705b;
                                                    C2933t0 c2933t0 = (C2933t0) interfaceC2895l1;
                                                    int iM4 = C2928s0.m(bArr6, i38, c2923r6);
                                                    c2933t0.d(c2923r6.f28697b != 0);
                                                    while (iM4 < i36) {
                                                        int iJ13 = C2928s0.j(bArr6, iM4, c2923r6);
                                                        if (i37 != c2923r6.f28696a) {
                                                            i35 = i38;
                                                            i33 = i36;
                                                            iG = iM4;
                                                            c2923r5 = c2923r6;
                                                            i34 = i37;
                                                            if (iG != i35) {
                                                                i95 = i95;
                                                                bArr6 = bArr6;
                                                                int i9111 = i61;
                                                                i55 = i34;
                                                                i56 = i9111;
                                                                bArr7 = bArr6;
                                                                i11 = i33;
                                                                c2923r9 = c2923r5;
                                                                i53 = i95;
                                                                i52 = i52;
                                                                i51 = 0;
                                                                i57 = i29;
                                                                i54 = i32;
                                                                i58 = 1;
                                                                i59 = 2;
                                                                obj4 = obj;
                                                                iO = iG;
                                                                unsafe5 = unsafe2;
                                                            } else {
                                                                i95 = i95;
                                                                bArr6 = bArr6;
                                                                obj2 = obj;
                                                                i15 = iG;
                                                                i13 = i34;
                                                                c2923r1 = c2923r5;
                                                                i53 = i95;
                                                                i61 = i61;
                                                                i57 = i29;
                                                                i54 = i32;
                                                            }
                                                        } else {
                                                            iM4 = C2928s0.m(bArr6, iJ13, c2923r6);
                                                            c2933t0.d(c2923r6.f28697b != 0);
                                                        }
                                                        break;
                                                    }
                                                    i35 = i38;
                                                    i33 = i36;
                                                    iG = iM4;
                                                    c2923r5 = c2923r6;
                                                    i34 = i37;
                                                    if (iG != i35) {
                                                        i95 = i95;
                                                        bArr6 = bArr6;
                                                        int i9112 = i61;
                                                        i55 = i34;
                                                        i56 = i9112;
                                                        bArr7 = bArr6;
                                                        i11 = i33;
                                                        c2923r9 = c2923r5;
                                                        i53 = i95;
                                                        i52 = i52;
                                                        i51 = 0;
                                                        i57 = i29;
                                                        i54 = i32;
                                                        i58 = 1;
                                                        i59 = 2;
                                                        obj4 = obj;
                                                        iO = iG;
                                                        unsafe5 = unsafe2;
                                                    } else {
                                                        i95 = i95;
                                                        bArr6 = bArr6;
                                                        obj2 = obj;
                                                        i15 = iG;
                                                        i13 = i34;
                                                        c2923r1 = c2923r5;
                                                        i53 = i95;
                                                        i61 = i61;
                                                        i57 = i29;
                                                        i54 = i32;
                                                    }
                                                }
                                                i35 = i38;
                                                i33 = i36;
                                                c2923r5 = c2923r6;
                                                i34 = i37;
                                                iG = i35;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i9113 = i61;
                                                    i55 = i34;
                                                    i56 = i9113;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                                break;
                                            } else {
                                                int i113 = C2928s0.f28705b;
                                                C2933t0 c2933t1 = (C2933t0) interfaceC2895l1;
                                                iJ4 = C2928s0.j(bArr6, i38, c2923r6);
                                                int i114 = c2923r6.f28696a + iJ4;
                                                while (iJ4 < i114) {
                                                    iJ4 = C2928s0.m(bArr6, iJ4, c2923r6);
                                                    c2933t1.d(c2923r6.f28697b != 0);
                                                }
                                                if (iJ4 != i114) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i35 = i38;
                                                iG = iJ4;
                                                c2923r5 = c2923r6;
                                                i33 = i36;
                                                i34 = i37;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i9114 = i61;
                                                    i55 = i34;
                                                    i56 = i9114;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                            }
                                            break;
                                        case 26:
                                            bArr6 = bArr;
                                            i36 = i11;
                                            i29 = i57;
                                            i37 = i55 == true ? 1 : 0;
                                            i38 = i94;
                                            i32 = i54;
                                            c2923r6 = c2923r0;
                                            if (i63 == 2) {
                                                if ((j11 & 536870912) == 0) {
                                                    iG = C2928s0.j(bArr6, i38, c2923r6);
                                                    int i115 = c2923r6.f28696a;
                                                    if (i115 < 0) {
                                                        throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i115 == 0) {
                                                        interfaceC2895l1.add("");
                                                    } else {
                                                        interfaceC2895l1.add(new String(bArr6, iG, i115, C2900m1.f28629a));
                                                        iG += i115;
                                                    }
                                                    while (iG < i36) {
                                                        int iJ14 = C2928s0.j(bArr6, iG, c2923r6);
                                                        if (i37 == c2923r6.f28696a) {
                                                            iG = C2928s0.j(bArr6, iJ14, c2923r6);
                                                            int i116 = c2923r6.f28696a;
                                                            if (i116 < 0) {
                                                                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i116 == 0) {
                                                                interfaceC2895l1.add("");
                                                            } else {
                                                                interfaceC2895l1.add(new String(bArr6, iG, i116, C2900m1.f28629a));
                                                                iG += i116;
                                                            }
                                                        } else {
                                                            i35 = i38;
                                                            i33 = i36;
                                                            i61 = i61;
                                                        }
                                                    }
                                                    i35 = i38;
                                                    i33 = i36;
                                                    i61 = i61;
                                                } else {
                                                    iG = C2928s0.j(bArr6, i38, c2923r6);
                                                    int i117 = c2923r6.f28696a;
                                                    if (i117 < 0) {
                                                        throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i117 == 0) {
                                                        interfaceC2895l1.add("");
                                                    } else {
                                                        int i118 = iG + i117;
                                                        if (!B2.g(bArr6, iG, i118)) {
                                                            throw new zzer("Protocol message had invalid UTF-8.");
                                                        }
                                                        interfaceC2895l1.add(new String(bArr6, iG, i117, C2900m1.f28629a));
                                                        iG = i118;
                                                    }
                                                    while (iG < i36) {
                                                        int iJ15 = C2928s0.j(bArr6, iG, c2923r6);
                                                        if (i37 == c2923r6.f28696a) {
                                                            iG = C2928s0.j(bArr6, iJ15, c2923r6);
                                                            int i119 = c2923r6.f28696a;
                                                            if (i119 < 0) {
                                                                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i119 == 0) {
                                                                interfaceC2895l1.add("");
                                                            } else {
                                                                int i120 = iG + i119;
                                                                if (!B2.g(bArr6, iG, i120)) {
                                                                    throw new zzer("Protocol message had invalid UTF-8.");
                                                                }
                                                                interfaceC2895l1.add(new String(bArr6, iG, i119, C2900m1.f28629a));
                                                                iG = i120;
                                                            }
                                                        } else {
                                                            i35 = i38;
                                                            i33 = i36;
                                                        }
                                                    }
                                                    i35 = i38;
                                                    i33 = i36;
                                                }
                                                c2923r5 = c2923r6;
                                                i34 = i37;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i9115 = i61;
                                                    i55 = i34;
                                                    i56 = i9115;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                            } else {
                                                i61 = i61;
                                                i35 = i38;
                                                i33 = i36;
                                                c2923r5 = c2923r6;
                                                i34 = i37;
                                                iG = i35;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i9116 = i61;
                                                    i55 = i34;
                                                    i56 = i9116;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                            }
                                            break;
                                        case 27:
                                            bArr6 = bArr;
                                            c2923r7 = c2923r0;
                                            i29 = i57;
                                            i32 = i54;
                                            if (i63 == 2) {
                                                this = this;
                                                iG = C2928s0.f(this.K(i95), i55 == true ? 1 : 0, bArr6, i94, i11, interfaceC2895l1, c2923r7);
                                                i35 = i94;
                                                i34 = i55 == true ? 1 : 0;
                                                i61 = i61;
                                                c2923r5 = c2923r7;
                                                i33 = i11;
                                            } else {
                                                i95 = i95;
                                                i35 = i94;
                                                i33 = i11;
                                                i34 = i55 == true ? 1 : 0;
                                                c2923r5 = c2923r7;
                                                iG = i35;
                                            }
                                            if (iG != i35) {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                int i9117 = i61;
                                                i55 = i34;
                                                i56 = i9117;
                                                bArr7 = bArr6;
                                                i11 = i33;
                                                c2923r9 = c2923r5;
                                                i53 = i95;
                                                i52 = i52;
                                                i51 = 0;
                                                i57 = i29;
                                                i54 = i32;
                                                i58 = 1;
                                                i59 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i15 = iG;
                                                i13 = i34;
                                                c2923r1 = c2923r5;
                                                i53 = i95;
                                                i61 = i61;
                                                i57 = i29;
                                                i54 = i32;
                                            }
                                            break;
                                        case 28:
                                            bArr6 = bArr;
                                            c2923r7 = c2923r0;
                                            i29 = i57;
                                            i32 = i54;
                                            if (i63 == 2) {
                                                int iJ16 = C2928s0.j(bArr6, i94, c2923r7);
                                                int i121 = c2923r7.f28696a;
                                                if (i121 < 0) {
                                                    throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i121 > bArr6.length - iJ16) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i121 == 0) {
                                                    interfaceC2895l1.add(D0.f27767b);
                                                } else {
                                                    interfaceC2895l1.add(D0.B(bArr6, iJ16, i121));
                                                    iJ16 += i121;
                                                }
                                                while (iJ16 < i11) {
                                                    int iJ17 = C2928s0.j(bArr6, iJ16, c2923r7);
                                                    if (i55 != c2923r7.f28696a) {
                                                        iG = iJ16;
                                                        i35 = i94;
                                                        i33 = i11;
                                                        i34 = i55 == true ? 1 : 0;
                                                        i95 = i95;
                                                        i61 = i61;
                                                        c2923r5 = c2923r7;
                                                        if (iG != i35) {
                                                            i95 = i95;
                                                            bArr6 = bArr6;
                                                            int i9118 = i61;
                                                            i55 = i34;
                                                            i56 = i9118;
                                                            bArr7 = bArr6;
                                                            i11 = i33;
                                                            c2923r9 = c2923r5;
                                                            i53 = i95;
                                                            i52 = i52;
                                                            i51 = 0;
                                                            i57 = i29;
                                                            i54 = i32;
                                                            i58 = 1;
                                                            i59 = 2;
                                                            obj4 = obj;
                                                            iO = iG;
                                                            unsafe5 = unsafe2;
                                                        } else {
                                                            i95 = i95;
                                                            bArr6 = bArr6;
                                                            obj2 = obj;
                                                            i15 = iG;
                                                            i13 = i34;
                                                            c2923r1 = c2923r5;
                                                            i53 = i95;
                                                            i61 = i61;
                                                            i57 = i29;
                                                            i54 = i32;
                                                        }
                                                        break;
                                                    } else {
                                                        iJ16 = C2928s0.j(bArr6, iJ17, c2923r7);
                                                        int i122 = c2923r7.f28696a;
                                                        if (i122 < 0) {
                                                            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i122 > bArr6.length - iJ16) {
                                                            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i122 == 0) {
                                                            interfaceC2895l1.add(D0.f27767b);
                                                        } else {
                                                            interfaceC2895l1.add(D0.B(bArr6, iJ16, i122));
                                                            iJ16 += i122;
                                                        }
                                                    }
                                                }
                                                iG = iJ16;
                                                i35 = i94;
                                                i33 = i11;
                                                i34 = i55 == true ? 1 : 0;
                                                i95 = i95;
                                                i61 = i61;
                                                c2923r5 = c2923r7;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i9119 = i61;
                                                    i55 = i34;
                                                    i56 = i9119;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                            } else {
                                                i35 = i94;
                                                i33 = i11;
                                                i34 = i55 == true ? 1 : 0;
                                                i95 = i95;
                                                c2923r5 = c2923r7;
                                                iG = i35;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i91110 = i61;
                                                    i55 = i34;
                                                    i56 = i91110;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            bArr6 = bArr;
                                            i40 = i11;
                                            c2923r7 = c2923r0;
                                            i29 = i57;
                                            i41 = i55 == true ? 1 : 0;
                                            i42 = i94;
                                            i32 = i54;
                                            if (i63 == 2) {
                                                iG2 = C2928s0.g(bArr6, i42, interfaceC2895l1, c2923r7);
                                                i44 = i41 == true ? 1 : 0;
                                                i43 = i42;
                                            } else if (i63 != 0) {
                                                this = this;
                                                i34 = i41;
                                                i35 = i42;
                                                i33 = i40;
                                                c2923r5 = c2923r7;
                                                iG = i35;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i91111 = i61;
                                                    i55 = i34;
                                                    i56 = i91111;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                            } else {
                                                i43 = i42;
                                                int iL2 = C2928s0.l(i41 == true ? 1 : 0, bArr6, i43, i40, interfaceC2895l1, c2923r7);
                                                i44 = i41 == true ? 1 : 0;
                                                iG2 = iL2;
                                            }
                                            InterfaceC2880i1 interfaceC2880i1J2 = this.J(i95);
                                            AbstractC2911o2 abstractC2911o3 = this.f27806j;
                                            int i123 = C2856d2.f28602b;
                                            if (interfaceC2880i1J2 == null) {
                                                i45 = iG2;
                                                i46 = i95;
                                            } else if (interfaceC2895l1 != null) {
                                                int size2 = interfaceC2895l1.size();
                                                i45 = iG2;
                                                Object objS = null;
                                                int i124 = 0;
                                                int i125 = 0;
                                                while (i124 < size2) {
                                                    Integer num = (Integer) interfaceC2895l1.get(i124);
                                                    int i126 = i95;
                                                    int iIntValue = num.intValue();
                                                    if (interfaceC2880i1J2.l(iIntValue)) {
                                                        if (i124 != i125) {
                                                            interfaceC2895l1.set(i125, num);
                                                        }
                                                        i125++;
                                                    } else {
                                                        objS = C2856d2.s(obj16, i61, iIntValue, objS, abstractC2911o3);
                                                    }
                                                    i124++;
                                                    i95 = i126;
                                                }
                                                i46 = i95;
                                                if (i125 != size2) {
                                                    interfaceC2895l1.subList(i125, size2).clear();
                                                }
                                            } else {
                                                i45 = iG2;
                                                i46 = i95;
                                                Iterator it = interfaceC2895l1.iterator();
                                                Object objS2 = null;
                                                while (it.hasNext()) {
                                                    int iIntValue2 = ((Integer) it.next()).intValue();
                                                    if (!interfaceC2880i1J2.l(iIntValue2)) {
                                                        objS2 = C2856d2.s(obj16, i61, iIntValue2, objS2, abstractC2911o3);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            iG = i45;
                                            i35 = i43;
                                            i33 = i40;
                                            i34 = i44;
                                            i95 = i46;
                                            i61 = i61;
                                            c2923r5 = c2923r7;
                                            if (iG != i35) {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                int i91112 = i61;
                                                i55 = i34;
                                                i56 = i91112;
                                                bArr7 = bArr6;
                                                i11 = i33;
                                                c2923r9 = c2923r5;
                                                i53 = i95;
                                                i52 = i52;
                                                i51 = 0;
                                                i57 = i29;
                                                i54 = i32;
                                                i58 = 1;
                                                i59 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i15 = iG;
                                                i13 = i34;
                                                c2923r1 = c2923r5;
                                                i53 = i95;
                                                i61 = i61;
                                                i57 = i29;
                                                i54 = i32;
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            bArr6 = bArr;
                                            i40 = i11;
                                            c2923r7 = c2923r0;
                                            i29 = i57;
                                            i41 = i55 == true ? 1 : 0;
                                            i42 = i94;
                                            i32 = i54;
                                            if (i63 != 2) {
                                                if (i63 == 0) {
                                                    int i127 = C2928s0.f28705b;
                                                    C2865f1 c2865f3 = (C2865f1) interfaceC2895l1;
                                                    iG = C2928s0.j(bArr6, i42, c2923r7);
                                                    c2865f3.h(H0.a(c2923r7.f28696a));
                                                    while (iG < i40) {
                                                        int iJ18 = C2928s0.j(bArr6, iG, c2923r7);
                                                        if (i41 == c2923r7.f28696a) {
                                                            iG = C2928s0.j(bArr6, iJ18, c2923r7);
                                                            c2865f3.h(H0.a(c2923r7.f28696a));
                                                        }
                                                    }
                                                }
                                                i34 = i41;
                                                i35 = i42;
                                                i33 = i40;
                                                c2923r5 = c2923r7;
                                                iG = i35;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i91113 = i61;
                                                    i55 = i34;
                                                    i56 = i91113;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                            } else {
                                                int i128 = C2928s0.f28705b;
                                                C2865f1 c2865f4 = (C2865f1) interfaceC2895l1;
                                                iJ5 = C2928s0.j(bArr6, i42, c2923r7);
                                                int i129 = c2923r7.f28696a + iJ5;
                                                while (iJ5 < i129) {
                                                    iJ5 = C2928s0.j(bArr6, iJ5, c2923r7);
                                                    c2865f4.h(H0.a(c2923r7.f28696a));
                                                }
                                                if (iJ5 != i129) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iG = iJ5;
                                            }
                                            i34 = i41;
                                            i35 = i42;
                                            i33 = i40;
                                            c2923r5 = c2923r7;
                                            if (iG != i35) {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                int i91114 = i61;
                                                i55 = i34;
                                                i56 = i91114;
                                                bArr7 = bArr6;
                                                i11 = i33;
                                                c2923r9 = c2923r5;
                                                i53 = i95;
                                                i52 = i52;
                                                i51 = 0;
                                                i57 = i29;
                                                i54 = i32;
                                                i58 = 1;
                                                i59 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i15 = iG;
                                                i13 = i34;
                                                c2923r1 = c2923r5;
                                                i53 = i95;
                                                i61 = i61;
                                                i57 = i29;
                                                i54 = i32;
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            bArr6 = bArr;
                                            i40 = i11;
                                            c2923r7 = c2923r0;
                                            i41 = i55 == true ? 1 : 0;
                                            i42 = i94;
                                            if (i63 != 2) {
                                                i32 = i54;
                                                i29 = i57;
                                                if (i63 == 0) {
                                                    int i130 = C2928s0.f28705b;
                                                    C2954x1 c2954x5 = (C2954x1) interfaceC2895l1;
                                                    iG = C2928s0.m(bArr6, i42, c2923r7);
                                                    c2954x5.g(H0.b(c2923r7.f28697b));
                                                    while (iG < i40) {
                                                        int iJ19 = C2928s0.j(bArr6, iG, c2923r7);
                                                        if (i41 == c2923r7.f28696a) {
                                                            iG = C2928s0.m(bArr6, iJ19, c2923r7);
                                                            c2954x5.g(H0.b(c2923r7.f28697b));
                                                        }
                                                    }
                                                }
                                                i34 = i41;
                                                i35 = i42;
                                                i33 = i40;
                                                c2923r5 = c2923r7;
                                                iG = i35;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i91115 = i61;
                                                    i55 = i34;
                                                    i56 = i91115;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                            } else {
                                                int i131 = C2928s0.f28705b;
                                                C2954x1 c2954x6 = (C2954x1) interfaceC2895l1;
                                                iJ5 = C2928s0.j(bArr6, i42, c2923r7);
                                                int i132 = c2923r7.f28696a + iJ5;
                                                while (iJ5 < i132) {
                                                    iJ5 = C2928s0.m(bArr6, iJ5, c2923r7);
                                                    c2954x6.g(H0.b(c2923r7.f28697b));
                                                    i57 = i57;
                                                    i54 = i54;
                                                }
                                                i32 = i54;
                                                i29 = i57;
                                                if (iJ5 != i132) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iG = iJ5;
                                            }
                                            i34 = i41;
                                            i35 = i42;
                                            i33 = i40;
                                            c2923r5 = c2923r7;
                                            if (iG != i35) {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                int i91116 = i61;
                                                i55 = i34;
                                                i56 = i91116;
                                                bArr7 = bArr6;
                                                i11 = i33;
                                                c2923r9 = c2923r5;
                                                i53 = i95;
                                                i52 = i52;
                                                i51 = 0;
                                                i57 = i29;
                                                i54 = i32;
                                                i58 = 1;
                                                i59 = 2;
                                                obj4 = obj;
                                                iO = iG;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i95 = i95;
                                                bArr6 = bArr6;
                                                obj2 = obj;
                                                i15 = iG;
                                                i13 = i34;
                                                c2923r1 = c2923r5;
                                                i53 = i95;
                                                i61 = i61;
                                                i57 = i29;
                                                i54 = i32;
                                            }
                                            break;
                                        default:
                                            if (i63 == 3) {
                                                int i133 = ((i55 == true ? 1 : 0) & (-8)) | 4;
                                                InterfaceC2846b2 interfaceC2846b2K2 = this.K(i95);
                                                bArr6 = bArr;
                                                i40 = i11;
                                                c2923r7 = c2923r0;
                                                int iD = C2928s0.d(interfaceC2846b2K2, bArr6, i94, i40, i133, c2923r7);
                                                i42 = i94;
                                                interfaceC2895l1.add(c2923r7.f28698c);
                                                while (iD < i40) {
                                                    int iJ20 = C2928s0.j(bArr6, iD, c2923r7);
                                                    InterfaceC2846b2 interfaceC2846b2 = interfaceC2846b2K2;
                                                    if (i55 != c2923r7.f28696a) {
                                                        i34 = i55 == true ? 1 : 0;
                                                        iG = iD;
                                                        i32 = i54;
                                                        i29 = i57;
                                                        i35 = i42;
                                                        i33 = i40;
                                                        c2923r5 = c2923r7;
                                                        if (iG != i35) {
                                                            i95 = i95;
                                                            bArr6 = bArr6;
                                                            int i91117 = i61;
                                                            i55 = i34;
                                                            i56 = i91117;
                                                            bArr7 = bArr6;
                                                            i11 = i33;
                                                            c2923r9 = c2923r5;
                                                            i53 = i95;
                                                            i52 = i52;
                                                            i51 = 0;
                                                            i57 = i29;
                                                            i54 = i32;
                                                            i58 = 1;
                                                            i59 = 2;
                                                            obj4 = obj;
                                                            iO = iG;
                                                            unsafe5 = unsafe2;
                                                        } else {
                                                            i95 = i95;
                                                            bArr6 = bArr6;
                                                            obj2 = obj;
                                                            i15 = iG;
                                                            i13 = i34;
                                                            c2923r1 = c2923r5;
                                                            i53 = i95;
                                                            i61 = i61;
                                                            i57 = i29;
                                                            i54 = i32;
                                                        }
                                                    } else {
                                                        interfaceC2846b2K2 = interfaceC2846b2;
                                                        iD = C2928s0.d(interfaceC2846b2K2, bArr6, iJ20, i40, i133, c2923r7);
                                                        interfaceC2895l1.add(c2923r7.f28698c);
                                                    }
                                                    break;
                                                }
                                                i34 = i55 == true ? 1 : 0;
                                                iG = iD;
                                                i32 = i54;
                                                i29 = i57;
                                                i35 = i42;
                                                i33 = i40;
                                                c2923r5 = c2923r7;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i91118 = i61;
                                                    i55 = i34;
                                                    i56 = i91118;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                            } else {
                                                bArr6 = bArr;
                                                i33 = i11;
                                                i29 = i57;
                                                i34 = i55 == true ? 1 : 0;
                                                i35 = i94;
                                                i61 = i61;
                                                i32 = i54;
                                                c2923r5 = c2923r0;
                                                iG = i35;
                                                if (iG != i35) {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    int i91119 = i61;
                                                    i55 = i34;
                                                    i56 = i91119;
                                                    bArr7 = bArr6;
                                                    i11 = i33;
                                                    c2923r9 = c2923r5;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    i51 = 0;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    obj4 = obj;
                                                    iO = iG;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i95 = i95;
                                                    bArr6 = bArr6;
                                                    obj2 = obj;
                                                    i15 = iG;
                                                    i13 = i34;
                                                    c2923r1 = c2923r5;
                                                    i53 = i95;
                                                    i61 = i61;
                                                    i57 = i29;
                                                    i54 = i32;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    bArr5 = bArr;
                                    i29 = i57;
                                    i31 = i94;
                                    unsafe2 = unsafe2;
                                    i32 = i54;
                                    i30 = i55 == true ? 1 : 0;
                                    i61 = i61;
                                    if (iG3 != 50) {
                                        obj2 = obj;
                                        Unsafe unsafe9 = f27796m;
                                        long j12 = iArr[i95 + 2] & 1048575;
                                        switch (iG3) {
                                            case 51:
                                                bArr5 = bArr5;
                                                i61 = i61;
                                                c2923r1 = c2923r0;
                                                i95 = i95;
                                                i47 = i31;
                                                i48 = i30 == true ? 1 : 0;
                                                if (i63 == 1) {
                                                    iM2 = i47 + 8;
                                                    unsafe9.putObject(obj2, j10, Double.valueOf(Double.longBitsToDouble(C2928s0.q(bArr5, i47))));
                                                    unsafe9.putInt(obj2, j12, i61);
                                                } else {
                                                    iM2 = i47;
                                                }
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p115 = P0.f27824b;
                                                        int i6113 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i71110 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i71111 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i71110, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b15 = (AbstractC2845b1) obj2;
                                                                abstractC2845b15.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b15, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                            case 52:
                                                bArr5 = bArr5;
                                                i61 = i61;
                                                c2923r1 = c2923r0;
                                                i95 = i95;
                                                i47 = i31;
                                                i48 = i30 == true ? 1 : 0;
                                                if (i63 == 5) {
                                                    iM2 = i47 + 4;
                                                    unsafe9.putObject(obj2, j10, Float.valueOf(Float.intBitsToFloat(C2928s0.c(bArr5, i47))));
                                                    unsafe9.putInt(obj2, j12, i61);
                                                } else {
                                                    iM2 = i47;
                                                }
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p116 = P0.f27824b;
                                                        int i6114 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i71112 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i71113 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i71112, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b16 = (AbstractC2845b1) obj2;
                                                                abstractC2845b16.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b16, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                bArr5 = bArr5;
                                                i61 = i61;
                                                c2923r1 = c2923r0;
                                                i95 = i95;
                                                i47 = i31;
                                                i48 = i30 == true ? 1 : 0;
                                                if (i63 == 0) {
                                                    iM2 = C2928s0.m(bArr5, i47, c2923r1);
                                                    unsafe9.putObject(obj2, j10, Long.valueOf(c2923r1.f28697b));
                                                    unsafe9.putInt(obj2, j12, i61);
                                                } else {
                                                    iM2 = i47;
                                                }
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p117 = P0.f27824b;
                                                        int i6115 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i71114 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i71115 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i71114, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b17 = (AbstractC2845b1) obj2;
                                                                abstractC2845b17.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b17, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                bArr5 = bArr5;
                                                i61 = i61;
                                                c2923r1 = c2923r0;
                                                i95 = i95;
                                                i47 = i31;
                                                i48 = i30 == true ? 1 : 0;
                                                if (i63 == 0) {
                                                    iM2 = C2928s0.j(bArr5, i47, c2923r1);
                                                    unsafe9.putObject(obj2, j10, Integer.valueOf(c2923r1.f28696a));
                                                    unsafe9.putInt(obj2, j12, i61);
                                                } else {
                                                    iM2 = i47;
                                                }
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p118 = P0.f27824b;
                                                        int i6116 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i71116 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i71117 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i71116, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b18 = (AbstractC2845b1) obj2;
                                                                abstractC2845b18.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b18, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                bArr5 = bArr5;
                                                i61 = i61;
                                                c2923r1 = c2923r0;
                                                i95 = i95;
                                                i47 = i31;
                                                i48 = i30 == true ? 1 : 0;
                                                if (i63 == 1) {
                                                    iM2 = i47 + 8;
                                                    unsafe9.putObject(obj2, j10, Long.valueOf(C2928s0.q(bArr5, i47)));
                                                    unsafe9.putInt(obj2, j12, i61);
                                                } else {
                                                    iM2 = i47;
                                                }
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p119 = P0.f27824b;
                                                        int i6117 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i71118 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i71119 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i71118, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b19 = (AbstractC2845b1) obj2;
                                                                abstractC2845b19.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b19, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                bArr5 = bArr5;
                                                i61 = i61;
                                                c2923r1 = c2923r0;
                                                i95 = i95;
                                                i47 = i31;
                                                i48 = i30 == true ? 1 : 0;
                                                if (i63 == 5) {
                                                    iM2 = i47 + 4;
                                                    unsafe9.putObject(obj2, j10, Integer.valueOf(C2928s0.c(bArr5, i47)));
                                                    unsafe9.putInt(obj2, j12, i61);
                                                } else {
                                                    iM2 = i47;
                                                }
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p1110 = P0.f27824b;
                                                        int i6118 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i711110 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i711111 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i711110, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b110 = (AbstractC2845b1) obj2;
                                                                abstractC2845b110.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b110, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                            case 58:
                                                bArr5 = bArr5;
                                                i61 = i61;
                                                c2923r1 = c2923r0;
                                                i95 = i95;
                                                i47 = i31;
                                                if (i63 == 0) {
                                                    iM2 = C2928s0.m(bArr5, i47, c2923r1);
                                                    i48 = i30 == true ? 1 : 0;
                                                    unsafe9.putObject(obj2, j10, Boolean.valueOf(c2923r1.f28697b != 0));
                                                    unsafe9.putInt(obj2, j12, i61);
                                                } else {
                                                    i48 = i30 == true ? 1 : 0;
                                                    iM2 = i47;
                                                }
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p1111 = P0.f27824b;
                                                        int i6119 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i711112 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i711113 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i711112, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b111 = (AbstractC2845b1) obj2;
                                                                abstractC2845b111.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b111, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                            case 59:
                                                bArr5 = bArr5;
                                                i61 = i61;
                                                c2923r1 = c2923r0;
                                                i95 = i95;
                                                i47 = i31;
                                                if (i63 == 2) {
                                                    int iJ21 = C2928s0.j(bArr5, i47, c2923r1);
                                                    int i134 = c2923r1.f28696a;
                                                    if (i134 == 0) {
                                                        unsafe9.putObject(obj2, j10, "");
                                                    } else {
                                                        int i135 = iJ21 + i134;
                                                        if ((i64 & 536870912) != 0 && !B2.g(bArr5, iJ21, i135)) {
                                                            throw new zzer("Protocol message had invalid UTF-8.");
                                                        }
                                                        unsafe9.putObject(obj2, j10, new String(bArr5, iJ21, i134, C2900m1.f28629a));
                                                        iJ21 = i135;
                                                    }
                                                    unsafe9.putInt(obj2, j12, i61);
                                                    i48 = i30 == true ? 1 : 0;
                                                    iM2 = iJ21;
                                                } else {
                                                    i48 = i30 == true ? 1 : 0;
                                                    iM2 = i47;
                                                }
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p1112 = P0.f27824b;
                                                        int i61110 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i711114 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i711115 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i711114, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b112 = (AbstractC2845b1) obj2;
                                                                abstractC2845b112.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b112, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                            case 60:
                                                bArr5 = bArr5;
                                                i61 = i61;
                                                if (i63 == 2) {
                                                    Object objN = this.N(obj2, i61, i95);
                                                    int iO2 = C2928s0.o(objN, this.K(i95), bArr5, i31, i11, c2923r0);
                                                    this.p(obj2, i61, i95, objN);
                                                    iM2 = iO2;
                                                    i48 = i30 == true ? 1 : 0;
                                                    i95 = i95;
                                                    c2923r1 = c2923r0;
                                                    i47 = i31;
                                                } else {
                                                    c2923r1 = c2923r0;
                                                    i47 = i31;
                                                    i48 = i30 == true ? 1 : 0;
                                                    iM2 = i47;
                                                }
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p1113 = P0.f27824b;
                                                        int i61111 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i711116 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i711117 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i711116, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b113 = (AbstractC2845b1) obj2;
                                                                abstractC2845b113.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b113, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                            case 61:
                                                c2923r8 = c2923r0;
                                                bArr5 = bArr5;
                                                i61 = i61;
                                                c10 = 3;
                                                if (i63 == 2) {
                                                    int iA2 = C2928s0.a(bArr5, i31, c2923r8);
                                                    unsafe9.putObject(obj2, j10, c2923r8.f28698c);
                                                    unsafe9.putInt(obj2, j12, i61);
                                                    c2923r1 = c2923r8;
                                                    iM2 = iA2;
                                                    i47 = i31;
                                                    i48 = i30 == true ? 1 : 0;
                                                    if (iM2 != i47) {
                                                        bArr5 = bArr5;
                                                        i11 = i11;
                                                        bArr7 = bArr5;
                                                        i56 = i61;
                                                        i53 = i95;
                                                        i52 = i52;
                                                        unsafe5 = unsafe2;
                                                        i51 = 0;
                                                        i54 = i32;
                                                        i58 = 1;
                                                        i59 = 2;
                                                        iO = iM2;
                                                        i55 = i48;
                                                        i57 = i29;
                                                        c2923r9 = c2923r1;
                                                        obj4 = obj2;
                                                    } else {
                                                        bArr5 = bArr5;
                                                        i15 = iM2;
                                                        i13 = i48;
                                                        i53 = i95;
                                                        i57 = i29;
                                                        i54 = i32;
                                                        if (i13 == i12) {
                                                        }
                                                        if (this.f27802f) {
                                                            p10 = c2923r1.f28699d;
                                                            P0 p1114 = P0.f27824b;
                                                            int i61112 = Q1.f27831d;
                                                            if (p10 != P0.f27824b) {
                                                                I1 i711118 = this.f27801e;
                                                                abstractC2911o2 = this.f27806j;
                                                                int i711119 = C2928s0.f28705b;
                                                                c2855d1B = p10.b(i711118, i61);
                                                                if (c2855d1B == null) {
                                                                    i11 = i11;
                                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                                } else {
                                                                    AbstractC2845b1 abstractC2845b114 = (AbstractC2845b1) obj2;
                                                                    abstractC2845b114.J();
                                                                    i11 = i11;
                                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b114, c2855d1B, abstractC2911o2, c2923r0);
                                                                }
                                                            } else {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                        iO = i18;
                                                        bArr7 = bArr;
                                                        c2923r9 = c2923r0;
                                                        obj4 = obj2;
                                                        i56 = i61;
                                                        i52 = i52;
                                                        i58 = 1;
                                                        i59 = 2;
                                                        i55 = i13 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i51 = i16;
                                                    }
                                                }
                                                c2923r1 = c2923r8;
                                                i47 = i31;
                                                i48 = i30 == true ? 1 : 0;
                                                iM2 = i47;
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p1115 = P0.f27824b;
                                                        int i61113 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i7111110 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i7111111 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i7111110, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b115 = (AbstractC2845b1) obj2;
                                                                abstractC2845b115.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b115, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                            case 63:
                                                c2923r8 = c2923r0;
                                                bArr5 = bArr5;
                                                i61 = i61;
                                                c10 = 3;
                                                i49 = i30 == true ? 1 : 0;
                                                if (i63 == 0) {
                                                    int iJ22 = C2928s0.j(bArr5, i31, c2923r8);
                                                    int i136 = c2923r8.f28696a;
                                                    InterfaceC2880i1 interfaceC2880i1J3 = this.J(i95);
                                                    if (interfaceC2880i1J3 == null || interfaceC2880i1J3.l(i136)) {
                                                        i50 = i49 == true ? 1 : 0;
                                                        unsafe9.putObject(obj2, j10, Integer.valueOf(i136));
                                                        unsafe9.putInt(obj2, j12, i61);
                                                    } else {
                                                        C2916p2 c2916p2Z = z(obj2);
                                                        Long lValueOf = Long.valueOf(i136);
                                                        i50 = i49 == true ? 1 : 0;
                                                        c2916p2Z.j(i50 == true ? 1 : 0, lValueOf);
                                                    }
                                                    iM2 = iJ22;
                                                    c2923r1 = c2923r8;
                                                    i95 = i95;
                                                    i47 = i31;
                                                    i48 = i50;
                                                } else {
                                                    i47 = i31;
                                                    i48 = i49;
                                                    i95 = i95;
                                                    c2923r1 = c2923r8;
                                                    iM2 = i47;
                                                }
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p1116 = P0.f27824b;
                                                        int i61114 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i7111112 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i7111113 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i7111112, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b116 = (AbstractC2845b1) obj2;
                                                                abstractC2845b116.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b116, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                            case 66:
                                                c2923r8 = c2923r0;
                                                bArr5 = bArr5;
                                                i61 = i61;
                                                c10 = 3;
                                                i49 = i30 == true ? 1 : 0;
                                                if (i63 == 0) {
                                                    iJ6 = C2928s0.j(bArr5, i31, c2923r8);
                                                    unsafe9.putObject(obj2, j10, Integer.valueOf(H0.a(c2923r8.f28696a)));
                                                    unsafe9.putInt(obj2, j12, i61);
                                                    C2923r0 c2923r10 = c2923r8;
                                                    iM2 = iJ6;
                                                    c2923r1 = c2923r10;
                                                    i47 = i31;
                                                    i48 = i49;
                                                    i95 = i95;
                                                    if (iM2 != i47) {
                                                        bArr5 = bArr5;
                                                        i11 = i11;
                                                        bArr7 = bArr5;
                                                        i56 = i61;
                                                        i53 = i95;
                                                        i52 = i52;
                                                        unsafe5 = unsafe2;
                                                        i51 = 0;
                                                        i54 = i32;
                                                        i58 = 1;
                                                        i59 = 2;
                                                        iO = iM2;
                                                        i55 = i48;
                                                        i57 = i29;
                                                        c2923r9 = c2923r1;
                                                        obj4 = obj2;
                                                    } else {
                                                        bArr5 = bArr5;
                                                        i15 = iM2;
                                                        i13 = i48;
                                                        i53 = i95;
                                                        i57 = i29;
                                                        i54 = i32;
                                                        if (i13 == i12) {
                                                        }
                                                        if (this.f27802f) {
                                                            p10 = c2923r1.f28699d;
                                                            P0 p1117 = P0.f27824b;
                                                            int i61115 = Q1.f27831d;
                                                            if (p10 != P0.f27824b) {
                                                                I1 i7111114 = this.f27801e;
                                                                abstractC2911o2 = this.f27806j;
                                                                int i7111115 = C2928s0.f28705b;
                                                                c2855d1B = p10.b(i7111114, i61);
                                                                if (c2855d1B == null) {
                                                                    i11 = i11;
                                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                                } else {
                                                                    AbstractC2845b1 abstractC2845b117 = (AbstractC2845b1) obj2;
                                                                    abstractC2845b117.J();
                                                                    i11 = i11;
                                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b117, c2855d1B, abstractC2911o2, c2923r0);
                                                                }
                                                            } else {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                        iO = i18;
                                                        bArr7 = bArr;
                                                        c2923r9 = c2923r0;
                                                        obj4 = obj2;
                                                        i56 = i61;
                                                        i52 = i52;
                                                        i58 = 1;
                                                        i59 = 2;
                                                        i55 = i13 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i51 = i16;
                                                    }
                                                }
                                                i47 = i31;
                                                i48 = i49;
                                                i95 = i95;
                                                c2923r1 = c2923r8;
                                                iM2 = i47;
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p1118 = P0.f27824b;
                                                        int i61116 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i7111116 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i7111117 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i7111116, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b118 = (AbstractC2845b1) obj2;
                                                                abstractC2845b118.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b118, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                            case 67:
                                                c2923r8 = c2923r0;
                                                bArr5 = bArr5;
                                                i61 = i61;
                                                c10 = 3;
                                                if (i63 == 0) {
                                                    iJ6 = C2928s0.m(bArr5, i31, c2923r8);
                                                    i49 = i30 == true ? 1 : 0;
                                                    unsafe9.putObject(obj2, j10, Long.valueOf(H0.b(c2923r8.f28697b)));
                                                    unsafe9.putInt(obj2, j12, i61);
                                                    C2923r0 c2923r11 = c2923r8;
                                                    iM2 = iJ6;
                                                    c2923r1 = c2923r11;
                                                    i47 = i31;
                                                    i48 = i49;
                                                    i95 = i95;
                                                    if (iM2 != i47) {
                                                        bArr5 = bArr5;
                                                        i11 = i11;
                                                        bArr7 = bArr5;
                                                        i56 = i61;
                                                        i53 = i95;
                                                        i52 = i52;
                                                        unsafe5 = unsafe2;
                                                        i51 = 0;
                                                        i54 = i32;
                                                        i58 = 1;
                                                        i59 = 2;
                                                        iO = iM2;
                                                        i55 = i48;
                                                        i57 = i29;
                                                        c2923r9 = c2923r1;
                                                        obj4 = obj2;
                                                    } else {
                                                        bArr5 = bArr5;
                                                        i15 = iM2;
                                                        i13 = i48;
                                                        i53 = i95;
                                                        i57 = i29;
                                                        i54 = i32;
                                                        if (i13 == i12) {
                                                        }
                                                        if (this.f27802f) {
                                                            p10 = c2923r1.f28699d;
                                                            P0 p1119 = P0.f27824b;
                                                            int i61117 = Q1.f27831d;
                                                            if (p10 != P0.f27824b) {
                                                                I1 i7111118 = this.f27801e;
                                                                abstractC2911o2 = this.f27806j;
                                                                int i7111119 = C2928s0.f28705b;
                                                                c2855d1B = p10.b(i7111118, i61);
                                                                if (c2855d1B == null) {
                                                                    i11 = i11;
                                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                                } else {
                                                                    AbstractC2845b1 abstractC2845b119 = (AbstractC2845b1) obj2;
                                                                    abstractC2845b119.J();
                                                                    i11 = i11;
                                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b119, c2855d1B, abstractC2911o2, c2923r0);
                                                                }
                                                            } else {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                        iO = i18;
                                                        bArr7 = bArr;
                                                        c2923r9 = c2923r0;
                                                        obj4 = obj2;
                                                        i56 = i61;
                                                        i52 = i52;
                                                        i58 = 1;
                                                        i59 = 2;
                                                        i55 = i13 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i51 = i16;
                                                    }
                                                }
                                                c2923r1 = c2923r8;
                                                i47 = i31;
                                                i48 = i30 == true ? 1 : 0;
                                                iM2 = i47;
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p11110 = P0.f27824b;
                                                        int i61118 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i71111110 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i71111111 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i71111110, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b1110 = (AbstractC2845b1) obj2;
                                                                abstractC2845b1110.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b1110, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                            case 68:
                                                if (i63 == 3) {
                                                    int i137 = ((i30 == true ? 1 : 0) & (-8)) | 4;
                                                    Object objN2 = this.N(obj2, i61, i95);
                                                    int iN2 = C2928s0.n(objN2, this.K(i95), bArr, i31, i11, i137, c2923r0);
                                                    bArr5 = bArr;
                                                    this.p(obj2, i61, i95, objN2);
                                                    iM2 = iN2;
                                                    c2923r1 = c2923r0;
                                                    i61 = i61;
                                                    i47 = i31;
                                                    i48 = i30 == true ? 1 : 0;
                                                    if (iM2 != i47) {
                                                        bArr5 = bArr5;
                                                        i11 = i11;
                                                        bArr7 = bArr5;
                                                        i56 = i61;
                                                        i53 = i95;
                                                        i52 = i52;
                                                        unsafe5 = unsafe2;
                                                        i51 = 0;
                                                        i54 = i32;
                                                        i58 = 1;
                                                        i59 = 2;
                                                        iO = iM2;
                                                        i55 = i48;
                                                        i57 = i29;
                                                        c2923r9 = c2923r1;
                                                        obj4 = obj2;
                                                    } else {
                                                        bArr5 = bArr5;
                                                        i15 = iM2;
                                                        i13 = i48;
                                                        i53 = i95;
                                                        i57 = i29;
                                                        i54 = i32;
                                                        if (i13 == i12) {
                                                        }
                                                        if (this.f27802f) {
                                                            p10 = c2923r1.f28699d;
                                                            P0 p11111 = P0.f27824b;
                                                            int i61119 = Q1.f27831d;
                                                            if (p10 != P0.f27824b) {
                                                                I1 i71111112 = this.f27801e;
                                                                abstractC2911o2 = this.f27806j;
                                                                int i71111113 = C2928s0.f28705b;
                                                                c2855d1B = p10.b(i71111112, i61);
                                                                if (c2855d1B == null) {
                                                                    i11 = i11;
                                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                                } else {
                                                                    AbstractC2845b1 abstractC2845b1111 = (AbstractC2845b1) obj2;
                                                                    abstractC2845b1111.J();
                                                                    i11 = i11;
                                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b1111, c2855d1B, abstractC2911o2, c2923r0);
                                                                }
                                                            } else {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                        iO = i18;
                                                        bArr7 = bArr;
                                                        c2923r9 = c2923r0;
                                                        obj4 = obj2;
                                                        i56 = i61;
                                                        i52 = i52;
                                                        i58 = 1;
                                                        i59 = 2;
                                                        i55 = i13 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i51 = i16;
                                                    }
                                                } else {
                                                    c2923r1 = c2923r0;
                                                    i47 = i31;
                                                    i48 = i30 == true ? 1 : 0;
                                                    iM2 = i47;
                                                    if (iM2 != i47) {
                                                        bArr5 = bArr5;
                                                        i11 = i11;
                                                        bArr7 = bArr5;
                                                        i56 = i61;
                                                        i53 = i95;
                                                        i52 = i52;
                                                        unsafe5 = unsafe2;
                                                        i51 = 0;
                                                        i54 = i32;
                                                        i58 = 1;
                                                        i59 = 2;
                                                        iO = iM2;
                                                        i55 = i48;
                                                        i57 = i29;
                                                        c2923r9 = c2923r1;
                                                        obj4 = obj2;
                                                    } else {
                                                        bArr5 = bArr5;
                                                        i15 = iM2;
                                                        i13 = i48;
                                                        i53 = i95;
                                                        i57 = i29;
                                                        i54 = i32;
                                                        if (i13 == i12) {
                                                        }
                                                        if (this.f27802f) {
                                                            p10 = c2923r1.f28699d;
                                                            P0 p11112 = P0.f27824b;
                                                            int i611110 = Q1.f27831d;
                                                            if (p10 != P0.f27824b) {
                                                                I1 i71111114 = this.f27801e;
                                                                abstractC2911o2 = this.f27806j;
                                                                int i71111115 = C2928s0.f28705b;
                                                                c2855d1B = p10.b(i71111114, i61);
                                                                if (c2855d1B == null) {
                                                                    i11 = i11;
                                                                    i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                                } else {
                                                                    AbstractC2845b1 abstractC2845b1112 = (AbstractC2845b1) obj2;
                                                                    abstractC2845b1112.J();
                                                                    i11 = i11;
                                                                    i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b1112, c2855d1B, abstractC2911o2, c2923r0);
                                                                }
                                                            } else {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                        iO = i18;
                                                        bArr7 = bArr;
                                                        c2923r9 = c2923r0;
                                                        obj4 = obj2;
                                                        i56 = i61;
                                                        i52 = i52;
                                                        i58 = 1;
                                                        i59 = 2;
                                                        i55 = i13 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i51 = i16;
                                                    }
                                                }
                                                break;
                                            default:
                                                c2923r1 = c2923r0;
                                                i47 = i31;
                                                i48 = i30 == true ? 1 : 0;
                                                iM2 = i47;
                                                if (iM2 != i47) {
                                                    bArr5 = bArr5;
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i56 = i61;
                                                    i53 = i95;
                                                    i52 = i52;
                                                    unsafe5 = unsafe2;
                                                    i51 = 0;
                                                    i54 = i32;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    iO = iM2;
                                                    i55 = i48;
                                                    i57 = i29;
                                                    c2923r9 = c2923r1;
                                                    obj4 = obj2;
                                                } else {
                                                    bArr5 = bArr5;
                                                    i15 = iM2;
                                                    i13 = i48;
                                                    i53 = i95;
                                                    i57 = i29;
                                                    i54 = i32;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.f27802f) {
                                                        p10 = c2923r1.f28699d;
                                                        P0 p11113 = P0.f27824b;
                                                        int i611111 = Q1.f27831d;
                                                        if (p10 != P0.f27824b) {
                                                            I1 i71111116 = this.f27801e;
                                                            abstractC2911o2 = this.f27806j;
                                                            int i71111117 = C2928s0.f28705b;
                                                            c2855d1B = p10.b(i71111116, i61);
                                                            if (c2855d1B == null) {
                                                                i11 = i11;
                                                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                                                            } else {
                                                                AbstractC2845b1 abstractC2845b1113 = (AbstractC2845b1) obj2;
                                                                abstractC2845b1113.J();
                                                                i11 = i11;
                                                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b1113, c2855d1B, abstractC2911o2, c2923r0);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                                                    }
                                                    iO = i18;
                                                    bArr7 = bArr;
                                                    c2923r9 = c2923r0;
                                                    obj4 = obj2;
                                                    i56 = i61;
                                                    i52 = i52;
                                                    i58 = 1;
                                                    i59 = 2;
                                                    i55 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i51 = i16;
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i63 == 2) {
                                            Unsafe unsafe10 = f27796m;
                                            Object objL = this.L(i95);
                                            Object object = unsafe10.getObject(obj, j10);
                                            if (!((C1) object).g()) {
                                                C1 c1D = C1.b().d();
                                                D1.a(c1D, object);
                                                unsafe10.putObject(obj, j10, c1D);
                                            }
                                            throw null;
                                        }
                                        obj2 = obj;
                                    }
                                }
                            } else if (i63 == 2) {
                                InterfaceC2895l1 interfaceC2895l1F2 = (InterfaceC2895l1) unsafe7.getObject(obj16, j10);
                                if (!interfaceC2895l1F2.c()) {
                                    int size3 = interfaceC2895l1F2.size();
                                    interfaceC2895l1F2 = interfaceC2895l1F2.f(size3 != 0 ? size3 + size3 : 10);
                                    unsafe7.putObject(obj16, j10, interfaceC2895l1F2);
                                }
                                bArr7 = bArr;
                                c2923r9 = c2923r0;
                                iO = C2928s0.f(this.K(i95), i55 == true ? 1 : 0, bArr7, i94, i11, interfaceC2895l1F2, c2923r0);
                                unsafe5 = unsafe7;
                                obj4 = obj;
                                i56 = i61;
                                i53 = i95;
                                i51 = 0;
                            } else {
                                obj2 = obj16;
                                unsafe2 = unsafe7;
                                i29 = i57;
                                i30 = i55 == true ? 1 : 0;
                                i31 = i94;
                                bArr5 = bArr;
                                i61 = i61;
                                i32 = i54;
                            }
                            i13 = i30;
                            c2923r1 = c2923r0;
                            i15 = i31;
                            i53 = i95;
                            i61 = i61;
                            i57 = i29;
                            i54 = i32;
                        }
                    }
                    if (i13 == i12) {
                    }
                    if (this.f27802f) {
                        p10 = c2923r1.f28699d;
                        P0 p11114 = P0.f27824b;
                        int i611112 = Q1.f27831d;
                        if (p10 != P0.f27824b) {
                            I1 i71111118 = this.f27801e;
                            abstractC2911o2 = this.f27806j;
                            int i71111119 = C2928s0.f28705b;
                            c2855d1B = p10.b(i71111118, i61);
                            if (c2855d1B == null) {
                                i11 = i11;
                                i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r1);
                            } else {
                                AbstractC2845b1 abstractC2845b1114 = (AbstractC2845b1) obj2;
                                abstractC2845b1114.J();
                                i11 = i11;
                                i18 = C2928s0.b(i13 == true ? 1 : 0, bArr, i15, i11, abstractC2845b1114, c2855d1B, abstractC2911o2, c2923r0);
                            }
                        } else {
                            i11 = i11;
                            i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                        }
                    } else {
                        i11 = i11;
                        i18 = C2928s0.i(i13 == true ? 1 : 0, bArr, i15, i11, z(obj2), c2923r0);
                    }
                    iO = i18;
                    bArr7 = bArr;
                    c2923r9 = c2923r0;
                    obj4 = obj2;
                    i56 = i61;
                    i52 = i52;
                    i58 = 1;
                    i59 = 2;
                    i55 = i13 == true ? 1 : 0;
                    unsafe5 = unsafe2;
                    i51 = i16;
                } else {
                    i12 = i12;
                    unsafe = unsafe5;
                    obj2 = obj4;
                    i13 = i55;
                    i14 = 1048575;
                }
            }
        }
        if (i57 != i14) {
            unsafe.putInt(obj2, i57, i54);
        }
        for (int i138 = this.f27804h; i138 < this.f27805i; i138++) {
            int[] iArr2 = this.f27803g;
            int[] iArr3 = this.f27797a;
            int i139 = iArr2[i138];
            int i140 = iArr3[i139];
            Object objK = C2945v2.k(obj2, this.H(i139) & 1048575);
            if (objK != null && this.J(i139) != null) {
                throw null;
            }
        }
        if (i12 == 0) {
            if (iO != i11) {
                throw new zzer("Failed to parse the message.");
            }
        } else if (iO > i11 || i13 != i12) {
            throw new zzer("Failed to parse the message.");
        }
        return iO;
    }
}
