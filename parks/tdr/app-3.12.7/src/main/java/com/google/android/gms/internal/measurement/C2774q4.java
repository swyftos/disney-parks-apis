package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2774q4<T> implements InterfaceC2829y4<T> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f27574p = new int[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Unsafe f27575q = Z4.l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f27576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f27577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC2753n4 f27580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f27581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f27582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f27583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f27584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f27585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AbstractC2650a4 f27586k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final P4 f27587l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AbstractC2814w3 f27588m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C2787s4 f27589n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C2714i4 f27590o;

    private C2774q4(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC2753n4 interfaceC2753n4, boolean z10, boolean z11, int[] iArr2, int i12, int i13, C2787s4 c2787s4, AbstractC2650a4 abstractC2650a4, P4 p10, AbstractC2814w3 abstractC2814w3, C2714i4 c2714i4, byte[] bArr) {
        this.f27576a = iArr;
        this.f27577b = objArr;
        this.f27578c = i10;
        this.f27579d = i11;
        this.f27582g = z10;
        boolean z12 = false;
        if (abstractC2814w3 != null && abstractC2814w3.c(interfaceC2753n4)) {
            z12 = true;
        }
        this.f27581f = z12;
        this.f27583h = iArr2;
        this.f27584i = i12;
        this.f27585j = i13;
        this.f27589n = c2787s4;
        this.f27586k = abstractC2650a4;
        this.f27587l = p10;
        this.f27588m = abstractC2814w3;
        this.f27580e = interfaceC2753n4;
        this.f27590o = c2714i4;
    }

    private final boolean A(Object obj, int i10, int i11) {
        return Z4.h(obj, (long) (S(i11) & 1048575)) == i10;
    }

    private static boolean B(Object obj, long j10) {
        return ((Boolean) Z4.k(obj, j10)).booleanValue();
    }

    private static final void C(int i10, Object obj, InterfaceC2715i5 interfaceC2715i5) throws IOException {
        if (obj instanceof String) {
            interfaceC2715i5.t(i10, (String) obj);
        } else {
            interfaceC2715i5.u(i10, (AbstractC2721j3) obj);
        }
    }

    static Q4 E(Object obj) {
        J3 j10 = (J3) obj;
        Q4 q10 = j10.zzc;
        if (q10 != Q4.c()) {
            return q10;
        }
        Q4 q4E = Q4.e();
        j10.zzc = q4E;
        return q4E;
    }

    static C2774q4 F(Class cls, InterfaceC2730k4 interfaceC2730k4, C2787s4 c2787s4, AbstractC2650a4 abstractC2650a4, P4 p10, AbstractC2814w3 abstractC2814w3, C2714i4 c2714i4) {
        if (interfaceC2730k4 instanceof C2822x4) {
            return G((C2822x4) interfaceC2730k4, c2787s4, abstractC2650a4, p10, abstractC2814w3, c2714i4);
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0263  */
    /* JADX WARN: Code duplicated, block: B:128:0x027b  */
    /* JADX WARN: Code duplicated, block: B:129:0x027e  */
    /* JADX WARN: Code duplicated, block: B:177:0x0375  */
    /* JADX WARN: Code duplicated, block: B:184:0x038c  */
    static C2774q4 G(C2822x4 c2822x4, C2787s4 c2787s4, AbstractC2650a4 abstractC2650a4, P4 p10, AbstractC2814w3 abstractC2814w3, C2714i4 c2714i4) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        char cCharAt;
        int i15;
        char cCharAt2;
        int i16;
        char cCharAt3;
        int i17;
        char cCharAt4;
        int i18;
        char cCharAt5;
        int i19;
        char cCharAt6;
        int i20;
        char cCharAt7;
        int i21;
        char cCharAt8;
        int i22;
        int i23;
        int i24;
        int iObjectFieldOffset;
        int i25;
        int i26;
        int i27;
        Field fieldP;
        char cCharAt9;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field fieldP2;
        int i31;
        Object obj2;
        Field fieldP3;
        int i32;
        char cCharAt10;
        int i33;
        int i34;
        char cCharAt11;
        int i35;
        char cCharAt12;
        int i36;
        char cCharAt13;
        boolean z10 = c2822x4.c() == 2;
        String strA = c2822x4.a();
        int length = strA.length();
        char c10 = 55296;
        if (strA.charAt(0) >= 55296) {
            int i37 = 1;
            while (true) {
                i10 = i37 + 1;
                if (strA.charAt(i37) < 55296) {
                    break;
                }
                i37 = i10;
            }
        } else {
            i10 = 1;
        }
        int i38 = i10 + 1;
        int iCharAt5 = strA.charAt(i10);
        if (iCharAt5 >= 55296) {
            int i39 = iCharAt5 & 8191;
            int i40 = 13;
            while (true) {
                i36 = i38 + 1;
                cCharAt13 = strA.charAt(i38);
                if (cCharAt13 < 55296) {
                    break;
                }
                i39 |= (cCharAt13 & 8191) << i40;
                i40 += 13;
                i38 = i36;
            }
            iCharAt5 = i39 | (cCharAt13 << i40);
            i38 = i36;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i12 = 0;
            iCharAt4 = 0;
            i11 = 0;
            iArr = f27574p;
            i13 = 0;
        } else {
            int i41 = i38 + 1;
            int iCharAt6 = strA.charAt(i38);
            if (iCharAt6 >= 55296) {
                int i42 = iCharAt6 & 8191;
                int i43 = 13;
                while (true) {
                    i21 = i41 + 1;
                    cCharAt8 = strA.charAt(i41);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt8 & 8191) << i43;
                    i43 += 13;
                    i41 = i21;
                }
                iCharAt6 = i42 | (cCharAt8 << i43);
                i41 = i21;
            }
            int i44 = i41 + 1;
            int iCharAt7 = strA.charAt(i41);
            if (iCharAt7 >= 55296) {
                int i45 = iCharAt7 & 8191;
                int i46 = 13;
                while (true) {
                    i20 = i44 + 1;
                    cCharAt7 = strA.charAt(i44);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt7 & 8191) << i46;
                    i46 += 13;
                    i44 = i20;
                }
                iCharAt7 = i45 | (cCharAt7 << i46);
                i44 = i20;
            }
            int i47 = i44 + 1;
            iCharAt = strA.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i19 = i47 + 1;
                    cCharAt6 = strA.charAt(i47);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt6 & 8191) << i49;
                    i49 += 13;
                    i47 = i19;
                }
                iCharAt = i48 | (cCharAt6 << i49);
                i47 = i19;
            }
            int i50 = i47 + 1;
            iCharAt2 = strA.charAt(i47);
            if (iCharAt2 >= 55296) {
                int i51 = iCharAt2 & 8191;
                int i52 = 13;
                while (true) {
                    i18 = i50 + 1;
                    cCharAt5 = strA.charAt(i50);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt5 & 8191) << i52;
                    i52 += 13;
                    i50 = i18;
                }
                iCharAt2 = i51 | (cCharAt5 << i52);
                i50 = i18;
            }
            int i53 = i50 + 1;
            iCharAt3 = strA.charAt(i50);
            if (iCharAt3 >= 55296) {
                int i54 = iCharAt3 & 8191;
                int i55 = 13;
                while (true) {
                    i17 = i53 + 1;
                    cCharAt4 = strA.charAt(i53);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt4 & 8191) << i55;
                    i55 += 13;
                    i53 = i17;
                }
                iCharAt3 = i54 | (cCharAt4 << i55);
                i53 = i17;
            }
            int i56 = i53 + 1;
            int iCharAt8 = strA.charAt(i53);
            if (iCharAt8 >= 55296) {
                int i57 = iCharAt8 & 8191;
                int i58 = 13;
                while (true) {
                    i16 = i56 + 1;
                    cCharAt3 = strA.charAt(i56);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt3 & 8191) << i58;
                    i58 += 13;
                    i56 = i16;
                }
                iCharAt8 = i57 | (cCharAt3 << i58);
                i56 = i16;
            }
            int i59 = i56 + 1;
            int iCharAt9 = strA.charAt(i56);
            if (iCharAt9 >= 55296) {
                int i60 = iCharAt9 & 8191;
                int i61 = 13;
                while (true) {
                    i15 = i59 + 1;
                    cCharAt2 = strA.charAt(i59);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt2 & 8191) << i61;
                    i61 += 13;
                    i59 = i15;
                }
                iCharAt9 = i60 | (cCharAt2 << i61);
                i59 = i15;
            }
            int i62 = i59 + 1;
            iCharAt4 = strA.charAt(i59);
            if (iCharAt4 >= 55296) {
                int i63 = iCharAt4 & 8191;
                int i64 = 13;
                while (true) {
                    i14 = i62 + 1;
                    cCharAt = strA.charAt(i62);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i63 |= (cCharAt & 8191) << i64;
                    i64 += 13;
                    i62 = i14;
                }
                iCharAt4 = i63 | (cCharAt << i64);
                i62 = i14;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i11 = iCharAt6 + iCharAt6 + iCharAt7;
            i12 = iCharAt8;
            iArr = iArr2;
            i13 = iCharAt6;
            i38 = i62;
        }
        Unsafe unsafe = f27575q;
        Object[] objArrB = c2822x4.b();
        Class<?> cls = c2822x4.zza().getClass();
        int[] iArr3 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 + iCharAt3];
        int i65 = i12 + iCharAt4;
        int i66 = i65;
        int i67 = iCharAt4;
        int i68 = 0;
        int i69 = 0;
        while (i38 < length) {
            int i70 = i38 + 1;
            int iCharAt10 = strA.charAt(i38);
            if (iCharAt10 >= c10) {
                int i71 = iCharAt10 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i35 = i72 + 1;
                    cCharAt12 = strA.charAt(i72);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i71 |= (cCharAt12 & 8191) << i73;
                    i73 += 13;
                    i72 = i35;
                }
                iCharAt10 = i71 | (cCharAt12 << i73);
                i22 = i35;
            } else {
                i22 = i70;
            }
            int i74 = i22 + 1;
            int iCharAt11 = strA.charAt(i22);
            if (iCharAt11 >= c10) {
                int i75 = iCharAt11 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i34 = i76 + 1;
                    cCharAt11 = strA.charAt(i76);
                    i23 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i75 |= (cCharAt11 & 8191) << i77;
                    i77 += 13;
                    i76 = i34;
                    length = i23;
                }
                iCharAt11 = i75 | (cCharAt11 << i77);
                i24 = i34;
            } else {
                i23 = length;
                i24 = i74;
            }
            int i78 = iCharAt11 & 255;
            int[] iArr4 = iArr3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i69] = i68;
                i69++;
            }
            if (i78 >= 51) {
                int i79 = i24 + 1;
                int iCharAt12 = strA.charAt(i24);
                if (iCharAt12 >= 55296) {
                    int i80 = iCharAt12 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i32 = i81 + 1;
                        cCharAt10 = strA.charAt(i81);
                        i33 = i80;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i80 = i33 | ((cCharAt10 & 8191) << i82);
                        i82 += 13;
                        i81 = i32;
                    }
                    iCharAt12 = i33 | (cCharAt10 << i82);
                    i28 = i32;
                } else {
                    i28 = i79;
                }
                int i83 = iCharAt12;
                int i84 = i78 - 51;
                int i85 = i28;
                if (i84 == 9 || i84 == 17) {
                    int i86 = i68 / 3;
                    i29 = i11 + 1;
                    objArr[i86 + i86 + 1] = objArrB[i11];
                } else {
                    if (i84 == 12 && !z10) {
                        int i87 = i68 / 3;
                        i29 = i11 + 1;
                        objArr[i87 + i87 + 1] = objArrB[i11];
                    }
                    i30 = i83 + i83;
                    obj = objArrB[i30];
                    if (obj instanceof Field) {
                        fieldP2 = (Field) obj;
                    } else {
                        fieldP2 = p(cls, (String) obj);
                        objArrB[i30] = fieldP2;
                    }
                    int iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP2);
                    i31 = i30 + 1;
                    obj2 = objArrB[i31];
                    if (obj2 instanceof Field) {
                        fieldP3 = (Field) obj2;
                    } else {
                        fieldP3 = p(cls, (String) obj2);
                        objArrB[i31] = fieldP3;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP3);
                    i26 = iObjectFieldOffset2;
                    strA = strA;
                    i38 = i85;
                    i25 = 0;
                }
                i11 = i29;
                i30 = i83 + i83;
                obj = objArrB[i30];
                if (obj instanceof Field) {
                    fieldP2 = (Field) obj;
                } else {
                    fieldP2 = p(cls, (String) obj);
                    objArrB[i30] = fieldP2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldP2);
                i31 = i30 + 1;
                obj2 = objArrB[i31];
                if (obj2 instanceof Field) {
                    fieldP3 = (Field) obj2;
                } else {
                    fieldP3 = p(cls, (String) obj2);
                    objArrB[i31] = fieldP3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP3);
                i26 = iObjectFieldOffset3;
                strA = strA;
                i38 = i85;
                i25 = 0;
            } else {
                int i88 = i11 + 1;
                Field fieldP4 = p(cls, (String) objArrB[i11]);
                if (i78 == 9 || i78 == 17) {
                    int i89 = i68 / 3;
                    objArr[i89 + i89 + 1] = fieldP4.getType();
                } else {
                    if (i78 == 27 || i78 == 49) {
                        int i90 = i68 / 3;
                        i11 += 2;
                        objArr[i90 + i90 + 1] = objArrB[i88];
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        if (!z10) {
                            int i91 = i68 / 3;
                            i11 += 2;
                            objArr[i91 + i91 + 1] = objArrB[i88];
                        }
                    } else if (i78 == 50) {
                        int i92 = i67 + 1;
                        iArr[i67] = i68;
                        int i93 = i68 / 3;
                        int i94 = i93 + i93;
                        int i95 = i11 + 2;
                        objArr[i94] = objArrB[i88];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr[i94 + 1] = objArrB[i95];
                            i11 += 3;
                        } else {
                            i11 = i95;
                        }
                        i67 = i92;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldP4);
                    iObjectFieldOffset = 1048575;
                    if ((iCharAt11 & 4096) == 4096 || i78 > 17) {
                        i38 = i24;
                        i25 = 0;
                    } else {
                        int i96 = i24 + 1;
                        int iCharAt13 = strA.charAt(i24);
                        if (iCharAt13 >= 55296) {
                            int i97 = iCharAt13 & 8191;
                            int i98 = 13;
                            while (true) {
                                i27 = i96 + 1;
                                cCharAt9 = strA.charAt(i96);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i97 |= (cCharAt9 & 8191) << i98;
                                i98 += 13;
                                i96 = i27;
                            }
                            iCharAt13 = i97 | (cCharAt9 << i98);
                        } else {
                            i27 = i96;
                        }
                        int i99 = i13 + i13 + (iCharAt13 / 32);
                        Object obj3 = objArrB[i99];
                        if (obj3 instanceof Field) {
                            fieldP = (Field) obj3;
                        } else {
                            fieldP = p(cls, (String) obj3);
                            objArrB[i99] = fieldP;
                        }
                        i25 = iCharAt13 % 32;
                        int i100 = i27;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP);
                        i38 = i100;
                    }
                    if (i78 < 18 && i78 <= 49) {
                        iArr[i66] = iObjectFieldOffset4;
                        i66++;
                    }
                    i26 = iObjectFieldOffset4;
                }
                i11 = i88;
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldP4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 4096) {
                    i38 = i24;
                    i25 = 0;
                } else {
                    i38 = i24;
                    i25 = 0;
                }
                if (i78 < 18) {
                }
                i26 = iObjectFieldOffset5;
            }
            int i101 = i68 + 1;
            iArr4[i68] = iCharAt10;
            int i102 = i68 + 2;
            int i103 = i25;
            iArr4[i101] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i78 << 20) | i26;
            i68 += 3;
            iArr4[i102] = (i103 << 20) | iObjectFieldOffset;
            iArr3 = iArr4;
            length = i23;
            strA = strA;
            c10 = 55296;
        }
        return new C2774q4(iArr3, objArr, iCharAt, iCharAt2, c2822x4.zza(), z10, false, iArr, iCharAt4, i65, c2787s4, abstractC2650a4, p10, abstractC2814w3, c2714i4, null);
    }

    private static double H(Object obj, long j10) {
        return ((Double) Z4.k(obj, j10)).doubleValue();
    }

    private static float I(Object obj, long j10) {
        return ((Float) Z4.k(obj, j10)).floatValue();
    }

    private final int J(Object obj) {
        int i10;
        int iA;
        int iA2;
        int iA3;
        int iB;
        int iA4;
        int iZ;
        int iA5;
        int iA6;
        int iG;
        int iA7;
        int iQ;
        int iD;
        int iA8;
        int i11;
        Unsafe unsafe = f27575q;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        for (int i15 = 0; i15 < this.f27576a.length; i15 += 3) {
            int iK = k(i15);
            int[] iArr = this.f27576a;
            int i16 = iArr[i15];
            int iJ = j(iK);
            if (iJ <= 17) {
                int i17 = iArr[i15 + 2];
                int i18 = i17 & 1048575;
                i10 = 1 << (i17 >>> 20);
                if (i18 != i14) {
                    i13 = unsafe.getInt(obj, i18);
                    i14 = i18;
                }
            } else {
                i10 = 0;
            }
            long j10 = iK & 1048575;
            switch (iJ) {
                case 0:
                    if ((i13 & i10) != 0) {
                        iA = AbstractC2773q3.a(i16 << 3);
                        iQ = iA + 8;
                        i12 += iQ;
                    }
                    break;
                case 1:
                    if ((i13 & i10) != 0) {
                        iA2 = AbstractC2773q3.a(i16 << 3);
                        iQ = iA2 + 4;
                        i12 += iQ;
                    }
                    break;
                case 2:
                    if ((i13 & i10) != 0) {
                        long j11 = unsafe.getLong(obj, j10);
                        iA3 = AbstractC2773q3.a(i16 << 3);
                        iB = AbstractC2773q3.b(j11);
                        i12 += iA3 + iB;
                    }
                    break;
                case 3:
                    if ((i13 & i10) != 0) {
                        long j12 = unsafe.getLong(obj, j10);
                        iA3 = AbstractC2773q3.a(i16 << 3);
                        iB = AbstractC2773q3.b(j12);
                        i12 += iA3 + iB;
                    }
                    break;
                case 4:
                    if ((i13 & i10) != 0) {
                        int i19 = unsafe.getInt(obj, j10);
                        iA4 = AbstractC2773q3.a(i16 << 3);
                        iZ = AbstractC2773q3.z(i19);
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 5:
                    if ((i13 & i10) != 0) {
                        iA = AbstractC2773q3.a(i16 << 3);
                        iQ = iA + 8;
                        i12 += iQ;
                    }
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if ((i13 & i10) != 0) {
                        iA2 = AbstractC2773q3.a(i16 << 3);
                        iQ = iA2 + 4;
                        i12 += iQ;
                    }
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if ((i13 & i10) != 0) {
                        iA5 = AbstractC2773q3.a(i16 << 3);
                        iQ = iA5 + 1;
                        i12 += iQ;
                    }
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if ((i13 & i10) != 0) {
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof AbstractC2721j3) {
                            iA6 = AbstractC2773q3.a(i16 << 3);
                            iG = ((AbstractC2721j3) object).g();
                            iA7 = AbstractC2773q3.a(iG);
                            i11 = iA6 + iA7 + iG;
                            i12 += i11;
                        } else {
                            iA4 = AbstractC2773q3.a(i16 << 3);
                            iZ = AbstractC2773q3.C((String) object);
                            i11 = iA4 + iZ;
                            i12 += i11;
                        }
                    }
                    break;
                case 9:
                    if ((i13 & i10) != 0) {
                        iQ = A4.Q(i16, unsafe.getObject(obj, j10), n(i15));
                        i12 += iQ;
                    }
                    break;
                case 10:
                    if ((i13 & i10) != 0) {
                        AbstractC2721j3 abstractC2721j3 = (AbstractC2721j3) unsafe.getObject(obj, j10);
                        iA6 = AbstractC2773q3.a(i16 << 3);
                        iG = abstractC2721j3.g();
                        iA7 = AbstractC2773q3.a(iG);
                        i11 = iA6 + iA7 + iG;
                        i12 += i11;
                    }
                    break;
                case 11:
                    if ((i13 & i10) != 0) {
                        int i20 = unsafe.getInt(obj, j10);
                        iA4 = AbstractC2773q3.a(i16 << 3);
                        iZ = AbstractC2773q3.a(i20);
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 12:
                    if ((i13 & i10) != 0) {
                        int i21 = unsafe.getInt(obj, j10);
                        iA4 = AbstractC2773q3.a(i16 << 3);
                        iZ = AbstractC2773q3.z(i21);
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 13:
                    if ((i13 & i10) != 0) {
                        iA2 = AbstractC2773q3.a(i16 << 3);
                        iQ = iA2 + 4;
                        i12 += iQ;
                    }
                    break;
                case 14:
                    if ((i13 & i10) != 0) {
                        iA = AbstractC2773q3.a(i16 << 3);
                        iQ = iA + 8;
                        i12 += iQ;
                    }
                    break;
                case 15:
                    if ((i13 & i10) != 0) {
                        int i22 = unsafe.getInt(obj, j10);
                        iA4 = AbstractC2773q3.a(i16 << 3);
                        iZ = AbstractC2773q3.a((i22 >> 31) ^ (i22 + i22));
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 16:
                    if ((i10 & i13) != 0) {
                        long j13 = unsafe.getLong(obj, j10);
                        iA4 = AbstractC2773q3.a(i16 << 3);
                        iZ = AbstractC2773q3.b((j13 >> 63) ^ (j13 + j13));
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 17:
                    if ((i13 & i10) != 0) {
                        iQ = AbstractC2773q3.y(i16, (InterfaceC2753n4) unsafe.getObject(obj, j10), n(i15));
                        i12 += iQ;
                    }
                    break;
                case 18:
                    iQ = A4.J(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 19:
                    iQ = A4.H(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 20:
                    iQ = A4.O(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 21:
                    iQ = A4.Z(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 22:
                    iQ = A4.M(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 23:
                    iQ = A4.J(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 24:
                    iQ = A4.H(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 25:
                    iQ = A4.A(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 26:
                    iQ = A4.W(i16, (List) unsafe.getObject(obj, j10));
                    i12 += iQ;
                    break;
                case 27:
                    iQ = A4.R(i16, (List) unsafe.getObject(obj, j10), n(i15));
                    i12 += iQ;
                    break;
                case 28:
                    iQ = A4.E(i16, (List) unsafe.getObject(obj, j10));
                    i12 += iQ;
                    break;
                case 29:
                    iQ = A4.X(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 30:
                    iQ = A4.F(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 31:
                    iQ = A4.H(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 32:
                    iQ = A4.J(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 33:
                    iQ = A4.S(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 34:
                    iQ = A4.U(i16, (List) unsafe.getObject(obj, j10), false);
                    i12 += iQ;
                    break;
                case 35:
                    iZ = A4.K((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 36:
                    iZ = A4.I((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 37:
                    iZ = A4.P((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 38:
                    iZ = A4.a0((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 39:
                    iZ = A4.N((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 40:
                    iZ = A4.K((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 41:
                    iZ = A4.I((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 42:
                    iZ = A4.D((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 43:
                    iZ = A4.Y((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 44:
                    iZ = A4.G((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 45:
                    iZ = A4.I((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 46:
                    iZ = A4.K((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 47:
                    iZ = A4.T((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 48:
                    iZ = A4.V((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i16);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 49:
                    iQ = A4.L(i16, (List) unsafe.getObject(obj, j10), n(i15));
                    i12 += iQ;
                    break;
                case 50:
                    C2714i4.a(i16, unsafe.getObject(obj, j10), o(i15));
                    break;
                case 51:
                    if (A(obj, i16, i15)) {
                        iA = AbstractC2773q3.a(i16 << 3);
                        iQ = iA + 8;
                        i12 += iQ;
                    }
                    break;
                case 52:
                    if (A(obj, i16, i15)) {
                        iA2 = AbstractC2773q3.a(i16 << 3);
                        iQ = iA2 + 4;
                        i12 += iQ;
                    }
                    break;
                case 53:
                    if (A(obj, i16, i15)) {
                        long jL = l(obj, j10);
                        iA3 = AbstractC2773q3.a(i16 << 3);
                        iB = AbstractC2773q3.b(jL);
                        i12 += iA3 + iB;
                    }
                    break;
                case 54:
                    if (A(obj, i16, i15)) {
                        long jL2 = l(obj, j10);
                        iA3 = AbstractC2773q3.a(i16 << 3);
                        iB = AbstractC2773q3.b(jL2);
                        i12 += iA3 + iB;
                    }
                    break;
                case 55:
                    if (A(obj, i16, i15)) {
                        int iL = L(obj, j10);
                        iA4 = AbstractC2773q3.a(i16 << 3);
                        iZ = AbstractC2773q3.z(iL);
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 56:
                    if (A(obj, i16, i15)) {
                        iA = AbstractC2773q3.a(i16 << 3);
                        iQ = iA + 8;
                        i12 += iQ;
                    }
                    break;
                case 57:
                    if (A(obj, i16, i15)) {
                        iA2 = AbstractC2773q3.a(i16 << 3);
                        iQ = iA2 + 4;
                        i12 += iQ;
                    }
                    break;
                case 58:
                    if (A(obj, i16, i15)) {
                        iA5 = AbstractC2773q3.a(i16 << 3);
                        iQ = iA5 + 1;
                        i12 += iQ;
                    }
                    break;
                case 59:
                    if (A(obj, i16, i15)) {
                        Object object2 = unsafe.getObject(obj, j10);
                        if (object2 instanceof AbstractC2721j3) {
                            iA6 = AbstractC2773q3.a(i16 << 3);
                            iG = ((AbstractC2721j3) object2).g();
                            iA7 = AbstractC2773q3.a(iG);
                            i11 = iA6 + iA7 + iG;
                            i12 += i11;
                        } else {
                            iA4 = AbstractC2773q3.a(i16 << 3);
                            iZ = AbstractC2773q3.C((String) object2);
                            i11 = iA4 + iZ;
                            i12 += i11;
                        }
                    }
                    break;
                case 60:
                    if (A(obj, i16, i15)) {
                        iQ = A4.Q(i16, unsafe.getObject(obj, j10), n(i15));
                        i12 += iQ;
                    }
                    break;
                case 61:
                    if (A(obj, i16, i15)) {
                        AbstractC2721j3 abstractC2721j4 = (AbstractC2721j3) unsafe.getObject(obj, j10);
                        iA6 = AbstractC2773q3.a(i16 << 3);
                        iG = abstractC2721j4.g();
                        iA7 = AbstractC2773q3.a(iG);
                        i11 = iA6 + iA7 + iG;
                        i12 += i11;
                    }
                    break;
                case 62:
                    if (A(obj, i16, i15)) {
                        int iL2 = L(obj, j10);
                        iA4 = AbstractC2773q3.a(i16 << 3);
                        iZ = AbstractC2773q3.a(iL2);
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 63:
                    if (A(obj, i16, i15)) {
                        int iL3 = L(obj, j10);
                        iA4 = AbstractC2773q3.a(i16 << 3);
                        iZ = AbstractC2773q3.z(iL3);
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 64:
                    if (A(obj, i16, i15)) {
                        iA2 = AbstractC2773q3.a(i16 << 3);
                        iQ = iA2 + 4;
                        i12 += iQ;
                    }
                    break;
                case 65:
                    if (A(obj, i16, i15)) {
                        iA = AbstractC2773q3.a(i16 << 3);
                        iQ = iA + 8;
                        i12 += iQ;
                    }
                    break;
                case 66:
                    if (A(obj, i16, i15)) {
                        int iL4 = L(obj, j10);
                        iA4 = AbstractC2773q3.a(i16 << 3);
                        iZ = AbstractC2773q3.a((iL4 >> 31) ^ (iL4 + iL4));
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 67:
                    if (A(obj, i16, i15)) {
                        long jL3 = l(obj, j10);
                        iA4 = AbstractC2773q3.a(i16 << 3);
                        iZ = AbstractC2773q3.b((jL3 >> 63) ^ (jL3 + jL3));
                        i11 = iA4 + iZ;
                        i12 += i11;
                    }
                    break;
                case 68:
                    if (A(obj, i16, i15)) {
                        iQ = AbstractC2773q3.y(i16, (InterfaceC2753n4) unsafe.getObject(obj, j10), n(i15));
                        i12 += iQ;
                    }
                    break;
            }
        }
        P4 p10 = this.f27587l;
        int iA9 = i12 + p10.a(p10.c(obj));
        if (!this.f27581f) {
            return iA9;
        }
        this.f27588m.a(obj);
        throw null;
    }

    private final int K(Object obj) {
        int iA;
        int iA2;
        int iA3;
        int iB;
        int iA4;
        int iZ;
        int iA5;
        int iA6;
        int iG;
        int iA7;
        int iQ;
        int iD;
        int iA8;
        int i10;
        Unsafe unsafe = f27575q;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f27576a.length; i12 += 3) {
            int iK = k(i12);
            int iJ = j(iK);
            int i13 = this.f27576a[i12];
            long j10 = iK & 1048575;
            if (iJ >= B3.f27017X.zza() && iJ <= B3.f27046s0.zza()) {
                int i14 = this.f27576a[i12 + 2];
            }
            switch (iJ) {
                case 0:
                    if (x(obj, i12)) {
                        iA = AbstractC2773q3.a(i13 << 3);
                        iQ = iA + 8;
                        i11 += iQ;
                    }
                    break;
                case 1:
                    if (x(obj, i12)) {
                        iA2 = AbstractC2773q3.a(i13 << 3);
                        iQ = iA2 + 4;
                        i11 += iQ;
                    }
                    break;
                case 2:
                    if (x(obj, i12)) {
                        long jI = Z4.i(obj, j10);
                        iA3 = AbstractC2773q3.a(i13 << 3);
                        iB = AbstractC2773q3.b(jI);
                        i11 += iA3 + iB;
                    }
                    break;
                case 3:
                    if (x(obj, i12)) {
                        long jI2 = Z4.i(obj, j10);
                        iA3 = AbstractC2773q3.a(i13 << 3);
                        iB = AbstractC2773q3.b(jI2);
                        i11 += iA3 + iB;
                    }
                    break;
                case 4:
                    if (x(obj, i12)) {
                        int iH = Z4.h(obj, j10);
                        iA4 = AbstractC2773q3.a(i13 << 3);
                        iZ = AbstractC2773q3.z(iH);
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 5:
                    if (x(obj, i12)) {
                        iA = AbstractC2773q3.a(i13 << 3);
                        iQ = iA + 8;
                        i11 += iQ;
                    }
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (x(obj, i12)) {
                        iA2 = AbstractC2773q3.a(i13 << 3);
                        iQ = iA2 + 4;
                        i11 += iQ;
                    }
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (x(obj, i12)) {
                        iA5 = AbstractC2773q3.a(i13 << 3);
                        iQ = iA5 + 1;
                        i11 += iQ;
                    }
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (x(obj, i12)) {
                        Object objK = Z4.k(obj, j10);
                        if (objK instanceof AbstractC2721j3) {
                            iA6 = AbstractC2773q3.a(i13 << 3);
                            iG = ((AbstractC2721j3) objK).g();
                            iA7 = AbstractC2773q3.a(iG);
                            i10 = iA6 + iA7 + iG;
                            i11 += i10;
                        } else {
                            iA4 = AbstractC2773q3.a(i13 << 3);
                            iZ = AbstractC2773q3.C((String) objK);
                            i10 = iA4 + iZ;
                            i11 += i10;
                        }
                    }
                    break;
                case 9:
                    if (x(obj, i12)) {
                        iQ = A4.Q(i13, Z4.k(obj, j10), n(i12));
                        i11 += iQ;
                    }
                    break;
                case 10:
                    if (x(obj, i12)) {
                        AbstractC2721j3 abstractC2721j3 = (AbstractC2721j3) Z4.k(obj, j10);
                        iA6 = AbstractC2773q3.a(i13 << 3);
                        iG = abstractC2721j3.g();
                        iA7 = AbstractC2773q3.a(iG);
                        i10 = iA6 + iA7 + iG;
                        i11 += i10;
                    }
                    break;
                case 11:
                    if (x(obj, i12)) {
                        int iH2 = Z4.h(obj, j10);
                        iA4 = AbstractC2773q3.a(i13 << 3);
                        iZ = AbstractC2773q3.a(iH2);
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 12:
                    if (x(obj, i12)) {
                        int iH3 = Z4.h(obj, j10);
                        iA4 = AbstractC2773q3.a(i13 << 3);
                        iZ = AbstractC2773q3.z(iH3);
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 13:
                    if (x(obj, i12)) {
                        iA2 = AbstractC2773q3.a(i13 << 3);
                        iQ = iA2 + 4;
                        i11 += iQ;
                    }
                    break;
                case 14:
                    if (x(obj, i12)) {
                        iA = AbstractC2773q3.a(i13 << 3);
                        iQ = iA + 8;
                        i11 += iQ;
                    }
                    break;
                case 15:
                    if (x(obj, i12)) {
                        int iH4 = Z4.h(obj, j10);
                        iA4 = AbstractC2773q3.a(i13 << 3);
                        iZ = AbstractC2773q3.a((iH4 >> 31) ^ (iH4 + iH4));
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 16:
                    if (x(obj, i12)) {
                        long jI3 = Z4.i(obj, j10);
                        iA4 = AbstractC2773q3.a(i13 << 3);
                        iZ = AbstractC2773q3.b((jI3 >> 63) ^ (jI3 + jI3));
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 17:
                    if (x(obj, i12)) {
                        iQ = AbstractC2773q3.y(i13, (InterfaceC2753n4) Z4.k(obj, j10), n(i12));
                        i11 += iQ;
                    }
                    break;
                case 18:
                    iQ = A4.J(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 19:
                    iQ = A4.H(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 20:
                    iQ = A4.O(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 21:
                    iQ = A4.Z(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 22:
                    iQ = A4.M(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 23:
                    iQ = A4.J(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 24:
                    iQ = A4.H(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 25:
                    iQ = A4.A(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 26:
                    iQ = A4.W(i13, (List) Z4.k(obj, j10));
                    i11 += iQ;
                    break;
                case 27:
                    iQ = A4.R(i13, (List) Z4.k(obj, j10), n(i12));
                    i11 += iQ;
                    break;
                case 28:
                    iQ = A4.E(i13, (List) Z4.k(obj, j10));
                    i11 += iQ;
                    break;
                case 29:
                    iQ = A4.X(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 30:
                    iQ = A4.F(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 31:
                    iQ = A4.H(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 32:
                    iQ = A4.J(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 33:
                    iQ = A4.S(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 34:
                    iQ = A4.U(i13, (List) Z4.k(obj, j10), false);
                    i11 += iQ;
                    break;
                case 35:
                    iZ = A4.K((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 36:
                    iZ = A4.I((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 37:
                    iZ = A4.P((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 38:
                    iZ = A4.a0((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 39:
                    iZ = A4.N((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 40:
                    iZ = A4.K((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 41:
                    iZ = A4.I((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 42:
                    iZ = A4.D((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 43:
                    iZ = A4.Y((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 44:
                    iZ = A4.G((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 45:
                    iZ = A4.I((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 46:
                    iZ = A4.K((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 47:
                    iZ = A4.T((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 48:
                    iZ = A4.V((List) unsafe.getObject(obj, j10));
                    if (iZ > 0) {
                        iD = AbstractC2773q3.D(i13);
                        iA8 = AbstractC2773q3.a(iZ);
                        iA4 = iD + iA8;
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 49:
                    iQ = A4.L(i13, (List) Z4.k(obj, j10), n(i12));
                    i11 += iQ;
                    break;
                case 50:
                    C2714i4.a(i13, Z4.k(obj, j10), o(i12));
                    break;
                case 51:
                    if (A(obj, i13, i12)) {
                        iA = AbstractC2773q3.a(i13 << 3);
                        iQ = iA + 8;
                        i11 += iQ;
                    }
                    break;
                case 52:
                    if (A(obj, i13, i12)) {
                        iA2 = AbstractC2773q3.a(i13 << 3);
                        iQ = iA2 + 4;
                        i11 += iQ;
                    }
                    break;
                case 53:
                    if (A(obj, i13, i12)) {
                        long jL = l(obj, j10);
                        iA3 = AbstractC2773q3.a(i13 << 3);
                        iB = AbstractC2773q3.b(jL);
                        i11 += iA3 + iB;
                    }
                    break;
                case 54:
                    if (A(obj, i13, i12)) {
                        long jL2 = l(obj, j10);
                        iA3 = AbstractC2773q3.a(i13 << 3);
                        iB = AbstractC2773q3.b(jL2);
                        i11 += iA3 + iB;
                    }
                    break;
                case 55:
                    if (A(obj, i13, i12)) {
                        int iL = L(obj, j10);
                        iA4 = AbstractC2773q3.a(i13 << 3);
                        iZ = AbstractC2773q3.z(iL);
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 56:
                    if (A(obj, i13, i12)) {
                        iA = AbstractC2773q3.a(i13 << 3);
                        iQ = iA + 8;
                        i11 += iQ;
                    }
                    break;
                case 57:
                    if (A(obj, i13, i12)) {
                        iA2 = AbstractC2773q3.a(i13 << 3);
                        iQ = iA2 + 4;
                        i11 += iQ;
                    }
                    break;
                case 58:
                    if (A(obj, i13, i12)) {
                        iA5 = AbstractC2773q3.a(i13 << 3);
                        iQ = iA5 + 1;
                        i11 += iQ;
                    }
                    break;
                case 59:
                    if (A(obj, i13, i12)) {
                        Object objK2 = Z4.k(obj, j10);
                        if (objK2 instanceof AbstractC2721j3) {
                            iA6 = AbstractC2773q3.a(i13 << 3);
                            iG = ((AbstractC2721j3) objK2).g();
                            iA7 = AbstractC2773q3.a(iG);
                            i10 = iA6 + iA7 + iG;
                            i11 += i10;
                        } else {
                            iA4 = AbstractC2773q3.a(i13 << 3);
                            iZ = AbstractC2773q3.C((String) objK2);
                            i10 = iA4 + iZ;
                            i11 += i10;
                        }
                    }
                    break;
                case 60:
                    if (A(obj, i13, i12)) {
                        iQ = A4.Q(i13, Z4.k(obj, j10), n(i12));
                        i11 += iQ;
                    }
                    break;
                case 61:
                    if (A(obj, i13, i12)) {
                        AbstractC2721j3 abstractC2721j4 = (AbstractC2721j3) Z4.k(obj, j10);
                        iA6 = AbstractC2773q3.a(i13 << 3);
                        iG = abstractC2721j4.g();
                        iA7 = AbstractC2773q3.a(iG);
                        i10 = iA6 + iA7 + iG;
                        i11 += i10;
                    }
                    break;
                case 62:
                    if (A(obj, i13, i12)) {
                        int iL2 = L(obj, j10);
                        iA4 = AbstractC2773q3.a(i13 << 3);
                        iZ = AbstractC2773q3.a(iL2);
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 63:
                    if (A(obj, i13, i12)) {
                        int iL3 = L(obj, j10);
                        iA4 = AbstractC2773q3.a(i13 << 3);
                        iZ = AbstractC2773q3.z(iL3);
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 64:
                    if (A(obj, i13, i12)) {
                        iA2 = AbstractC2773q3.a(i13 << 3);
                        iQ = iA2 + 4;
                        i11 += iQ;
                    }
                    break;
                case 65:
                    if (A(obj, i13, i12)) {
                        iA = AbstractC2773q3.a(i13 << 3);
                        iQ = iA + 8;
                        i11 += iQ;
                    }
                    break;
                case 66:
                    if (A(obj, i13, i12)) {
                        int iL4 = L(obj, j10);
                        iA4 = AbstractC2773q3.a(i13 << 3);
                        iZ = AbstractC2773q3.a((iL4 >> 31) ^ (iL4 + iL4));
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 67:
                    if (A(obj, i13, i12)) {
                        long jL3 = l(obj, j10);
                        iA4 = AbstractC2773q3.a(i13 << 3);
                        iZ = AbstractC2773q3.b((jL3 >> 63) ^ (jL3 + jL3));
                        i10 = iA4 + iZ;
                        i11 += i10;
                    }
                    break;
                case 68:
                    if (A(obj, i13, i12)) {
                        iQ = AbstractC2773q3.y(i13, (InterfaceC2753n4) Z4.k(obj, j10), n(i12));
                        i11 += iQ;
                    }
                    break;
            }
        }
        P4 p10 = this.f27587l;
        return i11 + p10.a(p10.c(obj));
    }

    private static int L(Object obj, long j10) {
        return ((Integer) Z4.k(obj, j10)).intValue();
    }

    private final int M(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, V2 v10) throws IOException {
        Unsafe unsafe = f27575q;
        Object objO = o(i12);
        Object object = unsafe.getObject(obj, j10);
        if (!((C2706h4) object).g()) {
            C2706h4 c2706h4D = C2706h4.b().d();
            C2714i4.b(c2706h4D, object);
            unsafe.putObject(obj, j10, c2706h4D);
        }
        throw null;
    }

    private final int N(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, V2 v10) throws IOException {
        Object object;
        Unsafe unsafe = f27575q;
        long j11 = this.f27576a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Double.valueOf(Double.longBitsToDouble(W2.n(bArr, i10))));
                unsafe.putInt(obj, j11, i13);
                return i10 + 8;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Float.valueOf(Float.intBitsToFloat(W2.b(bArr, i10))));
                unsafe.putInt(obj, j11, i13);
                return i10 + 4;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int iM = W2.m(bArr, i10, v10);
                unsafe.putObject(obj, j10, Long.valueOf(v10.f27302b));
                unsafe.putInt(obj, j11, i13);
                return iM;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int iJ = W2.j(bArr, i10, v10);
                unsafe.putObject(obj, j10, Integer.valueOf(v10.f27301a));
                unsafe.putInt(obj, j11, i13);
                return iJ;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Long.valueOf(W2.n(bArr, i10)));
                unsafe.putInt(obj, j11, i13);
                return i10 + 8;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(W2.b(bArr, i10)));
                unsafe.putInt(obj, j11, i13);
                return i10 + 4;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iM2 = W2.m(bArr, i10, v10);
                unsafe.putObject(obj, j10, Boolean.valueOf(v10.f27302b != 0));
                unsafe.putInt(obj, j11, i13);
                return iM2;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int iJ2 = W2.j(bArr, i10, v10);
                int i18 = v10.f27301a;
                if (i18 == 0) {
                    unsafe.putObject(obj, j10, "");
                } else {
                    if ((i15 & 536870912) != 0 && !C2691f5.f(bArr, iJ2, iJ2 + i18)) {
                        throw zzko.c();
                    }
                    unsafe.putObject(obj, j10, new String(bArr, iJ2, i18, Q3.f27249b));
                    iJ2 += i18;
                }
                unsafe.putInt(obj, j11, i13);
                return iJ2;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                int iD = W2.d(n(i17), bArr, i10, i11, v10);
                object = unsafe.getInt(obj, j11) == i13 ? unsafe.getObject(obj, j10) : null;
                if (object == null) {
                    unsafe.putObject(obj, j10, v10.f27303c);
                } else {
                    unsafe.putObject(obj, j10, Q3.g(object, v10.f27303c));
                }
                unsafe.putInt(obj, j11, i13);
                return iD;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int iA = W2.a(bArr, i10, v10);
                unsafe.putObject(obj, j10, v10.f27303c);
                unsafe.putInt(obj, j11, i13);
                return iA;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int iJ3 = W2.j(bArr, i10, v10);
                int i19 = v10.f27301a;
                M3 m3M = m(i17);
                if (m3M != null && !m3M.l(i19)) {
                    E(obj).h(i12, Long.valueOf(i19));
                    return iJ3;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(i19));
                unsafe.putInt(obj, j11, i13);
                return iJ3;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int iJ4 = W2.j(bArr, i10, v10);
                unsafe.putObject(obj, j10, Integer.valueOf(C2752n3.a(v10.f27301a)));
                unsafe.putInt(obj, j11, i13);
                return iJ4;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int iM3 = W2.m(bArr, i10, v10);
                unsafe.putObject(obj, j10, Long.valueOf(C2752n3.b(v10.f27302b)));
                unsafe.putInt(obj, j11, i13);
                return iM3;
            case 68:
                if (i14 == 3) {
                    int iC = W2.c(n(i17), bArr, i10, i11, (i12 & (-8)) | 4, v10);
                    object = unsafe.getInt(obj, j11) == i13 ? unsafe.getObject(obj, j10) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j10, v10.f27303c);
                    } else {
                        unsafe.putObject(obj, j10, Q3.g(object, v10.f27303c));
                    }
                    unsafe.putInt(obj, j11, i13);
                    return iC;
                }
                break;
        }
        return i10;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x0080. Please report as an issue. */
    private final int O(Object obj, byte[] bArr, int i10, int i11, V2 v10) throws IOException {
        Unsafe unsafe;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        this = this;
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i22 = i11;
        v10 = v10;
        Unsafe unsafe2 = f27575q;
        int i23 = -1;
        int iM = i10;
        int i24 = -1;
        int i25 = 0;
        int i26 = 0;
        int i27 = 1048575;
        while (iM < i22) {
            int iK = iM + 1;
            int i28 = bArr2[iM];
            if (i28 < 0) {
                iK = W2.k(i28, bArr2, iK, v10);
                i28 = v10.f27301a;
            }
            int i29 = iK;
            int i30 = i28 >>> 3;
            int i31 = i28 & 7;
            int iR = i30 > i24 ? this.R(i30, i25 / 3) : this.Q(i30);
            if (iR == i23) {
                unsafe = unsafe2;
                i12 = i28;
                i13 = i23;
                i14 = i30;
                i15 = 0;
                obj = obj2;
            } else {
                int[] iArr = this.f27576a;
                int i32 = iArr[iR + 1];
                int iJ = j(i32);
                int i33 = i28;
                int i34 = iR;
                long j10 = i32 & 1048575;
                if (iJ <= 17) {
                    int i35 = iArr[i34 + 2];
                    int i36 = 1 << (i35 >>> 20);
                    int i37 = i35 & 1048575;
                    if (i37 != i27) {
                        int i38 = 1048575;
                        if (i27 != 1048575) {
                            unsafe2.putInt(obj2, i27, i26);
                            i38 = 1048575;
                        }
                        if (i37 != i38) {
                            i26 = unsafe2.getInt(obj2, i37);
                        }
                        i27 = i37;
                    }
                    switch (iJ) {
                        case 0:
                            i21 = i34;
                            if (i31 != 1) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i14 = i30;
                                i15 = i21;
                                i13 = -1;
                                i12 = i33 == true ? 1 : 0;
                            } else {
                                Z4.t(obj2, j10, Double.longBitsToDouble(W2.n(bArr2, i29)));
                                iM = i29 + 8;
                                i26 |= i36;
                                i22 = i11;
                                i24 = i30;
                                i25 = i21;
                                i23 = -1;
                            }
                            break;
                        case 1:
                            i21 = i34;
                            if (i31 != 5) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i14 = i30;
                                i15 = i21;
                                i13 = -1;
                                i12 = i33 == true ? 1 : 0;
                            } else {
                                Z4.u(obj2, j10, Float.intBitsToFloat(W2.b(bArr2, i29)));
                                iM = i29 + 4;
                                i26 |= i36;
                                i22 = i11;
                                i24 = i30;
                                i25 = i21;
                                i23 = -1;
                            }
                            break;
                        case 2:
                        case 3:
                            i21 = i34;
                            if (i31 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i14 = i30;
                                i15 = i21;
                                i13 = -1;
                                i12 = i33 == true ? 1 : 0;
                            } else {
                                int iM2 = W2.m(bArr2, i29, v10);
                                Unsafe unsafe3 = unsafe2;
                                Object obj3 = obj2;
                                unsafe3.putLong(obj3, j10, v10.f27302b);
                                unsafe2 = unsafe3;
                                obj2 = obj3;
                                i26 |= i36;
                                iM = iM2;
                                i24 = i30;
                                i25 = i21;
                                i23 = -1;
                                i22 = i11;
                            }
                            break;
                        case 4:
                        case 11:
                            i21 = i34;
                            if (i31 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i14 = i30;
                                i15 = i21;
                                i13 = -1;
                                i12 = i33 == true ? 1 : 0;
                            } else {
                                int iJ2 = W2.j(bArr2, i29, v10);
                                unsafe2.putInt(obj2, j10, v10.f27301a);
                                i26 |= i36;
                                i22 = i11;
                                iM = iJ2;
                                i24 = i30;
                                i25 = i21;
                                i23 = -1;
                            }
                            break;
                        case 5:
                        case 14:
                            i21 = i34;
                            if (i31 != 1) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i14 = i30;
                                i15 = i21;
                                i13 = -1;
                                i12 = i33 == true ? 1 : 0;
                            } else {
                                Unsafe unsafe4 = unsafe2;
                                Object obj4 = obj2;
                                unsafe4.putLong(obj4, j10, W2.n(bArr2, i29));
                                unsafe2 = unsafe4;
                                obj2 = obj4;
                                iM = i29 + 8;
                                i26 |= i36;
                                i22 = i11;
                                i24 = i30;
                                i25 = i21;
                                i23 = -1;
                            }
                            break;
                        case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        case 13:
                            i21 = i34;
                            if (i31 != 5) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i14 = i30;
                                i15 = i21;
                                i13 = -1;
                                i12 = i33 == true ? 1 : 0;
                            } else {
                                unsafe2.putInt(obj2, j10, W2.b(bArr2, i29));
                                iM = i29 + 4;
                                i26 |= i36;
                                i22 = i11;
                                i24 = i30;
                                i25 = i21;
                                i23 = -1;
                            }
                            break;
                        case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                            i21 = i34;
                            if (i31 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i14 = i30;
                                i15 = i21;
                                i13 = -1;
                                i12 = i33 == true ? 1 : 0;
                            } else {
                                iM = W2.m(bArr2, i29, v10);
                                Z4.r(obj2, j10, v10.f27302b != 0);
                                i26 |= i36;
                                i22 = i11;
                                i24 = i30;
                                i25 = i21;
                                i23 = -1;
                            }
                            break;
                        case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                            i21 = i34;
                            if (i31 != 2) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i14 = i30;
                                i15 = i21;
                                i13 = -1;
                                i12 = i33 == true ? 1 : 0;
                            } else {
                                iM = (536870912 & i32) == 0 ? W2.g(bArr2, i29, v10) : W2.h(bArr2, i29, v10);
                                unsafe2.putObject(obj2, j10, v10.f27303c);
                                i26 |= i36;
                                i24 = i30;
                                i25 = i21;
                                i23 = -1;
                            }
                            break;
                        case 9:
                            i21 = i34;
                            if (i31 != 2) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i14 = i30;
                                i15 = i21;
                                i13 = -1;
                                i12 = i33 == true ? 1 : 0;
                            } else {
                                iM = W2.d(this.n(i21), bArr2, i29, i22, v10);
                                Object object = unsafe2.getObject(obj2, j10);
                                if (object == null) {
                                    unsafe2.putObject(obj2, j10, v10.f27303c);
                                } else {
                                    unsafe2.putObject(obj2, j10, Q3.g(object, v10.f27303c));
                                }
                                i26 |= i36;
                                i24 = i30;
                                i25 = i21;
                                i23 = -1;
                            }
                            break;
                        case 10:
                            i21 = i34;
                            if (i31 != 2) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i14 = i30;
                                i15 = i21;
                                i13 = -1;
                                i12 = i33 == true ? 1 : 0;
                            } else {
                                iM = W2.a(bArr2, i29, v10);
                                unsafe2.putObject(obj2, j10, v10.f27303c);
                                i26 |= i36;
                                i24 = i30;
                                i25 = i21;
                                i23 = -1;
                            }
                            break;
                        case 12:
                            i21 = i34;
                            if (i31 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i14 = i30;
                                i15 = i21;
                                i13 = -1;
                                i12 = i33 == true ? 1 : 0;
                            } else {
                                iM = W2.j(bArr2, i29, v10);
                                unsafe2.putInt(obj2, j10, v10.f27301a);
                                i26 |= i36;
                                i24 = i30;
                                i25 = i21;
                                i23 = -1;
                            }
                            break;
                        case 15:
                            i21 = i34;
                            if (i31 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i14 = i30;
                                i15 = i21;
                                i13 = -1;
                                i12 = i33 == true ? 1 : 0;
                            } else {
                                iM = W2.j(bArr2, i29, v10);
                                unsafe2.putInt(obj2, j10, C2752n3.a(v10.f27301a));
                                i26 |= i36;
                                i24 = i30;
                                i25 = i21;
                                i23 = -1;
                            }
                            break;
                        case 16:
                            if (i31 != 0) {
                                i21 = i34;
                                obj = obj2;
                                unsafe = unsafe2;
                                i14 = i30;
                                i15 = i21;
                                i13 = -1;
                                i12 = i33 == true ? 1 : 0;
                            } else {
                                int iM3 = W2.m(bArr2, i29, v10);
                                Unsafe unsafe5 = unsafe2;
                                Object obj5 = obj2;
                                i21 = i34;
                                unsafe5.putLong(obj5, j10, C2752n3.b(v10.f27302b));
                                unsafe2 = unsafe5;
                                obj2 = obj5;
                                i26 |= i36;
                                iM = iM3;
                                i24 = i30;
                                i25 = i21;
                                i23 = -1;
                            }
                            break;
                        default:
                            i21 = i34;
                            obj = obj2;
                            unsafe = unsafe2;
                            i14 = i30;
                            i15 = i21;
                            i13 = -1;
                            i12 = i33 == true ? 1 : 0;
                            break;
                    }
                } else {
                    i15 = i34;
                    if (iJ != 27) {
                        i16 = i29;
                        Unsafe unsafe6 = unsafe2;
                        if (iJ <= 49) {
                            i17 = i26;
                            unsafe = unsafe6;
                            i13 = -1;
                            i19 = i27;
                            int iP = this.P(obj, bArr, i16, i11, i33 == true ? 1 : 0, i30, i31, i15, i32, iJ, j10, v10);
                            i18 = i33 == true ? 1 : 0;
                            i20 = i30;
                            if (iP != i16) {
                                obj2 = obj;
                                iM = iP;
                                i25 = i15;
                                i24 = i20;
                                i27 = i19;
                                i23 = i13;
                                i26 = i17;
                                unsafe2 = unsafe;
                                bArr2 = bArr;
                                i22 = i11;
                            } else {
                                i29 = iP;
                                i14 = i20;
                                i12 = i18;
                            }
                        } else {
                            i17 = i26;
                            unsafe = unsafe6;
                            i13 = -1;
                            i18 = i33 == true ? 1 : 0;
                            i19 = i27;
                            i20 = i30;
                            if (iJ == 50) {
                                if (i31 == 2) {
                                    int iM4 = M(obj, bArr, i16, i11, i15, j10, v10);
                                    if (iM4 != i16) {
                                        i15 = i15;
                                        this = this;
                                        obj2 = obj;
                                        bArr2 = bArr;
                                        v10 = v10;
                                        iM = iM4;
                                        i25 = i15;
                                        i24 = i20;
                                        i27 = i19;
                                        i23 = -1;
                                        i26 = i17;
                                        unsafe2 = unsafe;
                                        i22 = i11;
                                    } else {
                                        i15 = i15;
                                        i29 = iM4;
                                    }
                                } else {
                                    i15 = i15;
                                    i29 = i16;
                                }
                                i14 = i20;
                                i12 = i18;
                            } else {
                                i14 = i20;
                                int iN = N(obj, bArr, i16, i11, i18 == true ? 1 : 0, i14, i31, i32, iJ, j10, i15, v10);
                                obj = obj;
                                i12 = i18 == true ? 1 : 0;
                                if (iN != i16) {
                                    i15 = i15;
                                    i24 = i14;
                                    iM = iN;
                                    i25 = i15;
                                    obj2 = obj;
                                    i27 = i19;
                                    i23 = i13;
                                    i26 = i17;
                                    unsafe2 = unsafe;
                                    bArr2 = bArr;
                                    i22 = i11;
                                } else {
                                    i15 = i15;
                                    i29 = iN;
                                }
                            }
                        }
                    } else if (i31 == 2) {
                        P3 p3F = (P3) unsafe2.getObject(obj2, j10);
                        if (!p3F.c()) {
                            int size = p3F.size();
                            p3F = p3F.f(size == 0 ? 10 : size + size);
                            unsafe2.putObject(obj2, j10, p3F);
                        }
                        int iE = W2.e(this.n(i15), i33 == true ? 1 : 0, bArr2, i29, i11, p3F, v10);
                        bArr2 = bArr;
                        v10 = v10;
                        iM = iE;
                        i25 = i15;
                        unsafe2 = unsafe2;
                        i24 = i30;
                        i23 = -1;
                        obj2 = obj;
                        i22 = i11;
                    } else {
                        i16 = i29;
                        i19 = i27;
                        i17 = i26;
                        unsafe = unsafe2;
                        i20 = i30;
                        i13 = -1;
                        i18 = i33 == true ? 1 : 0;
                        i29 = i16;
                        i14 = i20;
                        i12 = i18;
                    }
                    i27 = i19;
                    i26 = i17;
                }
            }
            int i39 = W2.i(i12 == true ? 1 : 0, bArr, i29, i11, E(obj), v10);
            bArr2 = bArr;
            v10 = v10;
            i24 = i14;
            i25 = i15;
            obj2 = obj;
            i23 = i13;
            unsafe2 = unsafe;
            i22 = i11;
            iM = i39;
            this = this;
        }
        Object obj6 = obj2;
        Unsafe unsafe7 = unsafe2;
        int i40 = i22;
        int i41 = i27;
        int i42 = i26;
        if (i41 != 1048575) {
            unsafe7.putInt(obj6, i41, i42);
        }
        if (iM == i40) {
            return iM;
        }
        throw zzko.e();
    }

    private final int P(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, V2 v10) throws IOException {
        int iL;
        Unsafe unsafe = f27575q;
        P3 p3F = (P3) unsafe.getObject(obj, j11);
        if (!p3F.c()) {
            int size = p3F.size();
            p3F = p3F.f(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j11, p3F);
        }
        P3 p10 = p3F;
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    C2786s3 c2786s3 = (C2786s3) p10;
                    int iJ = W2.j(bArr, i10, v10);
                    int i17 = v10.f27301a + iJ;
                    while (iJ < i17) {
                        c2786s3.d(Double.longBitsToDouble(W2.n(bArr, iJ)));
                        iJ += 8;
                    }
                    if (iJ == i17) {
                        return iJ;
                    }
                    throw zzko.f();
                }
                if (i14 == 1) {
                    C2786s3 c2786s4 = (C2786s3) p10;
                    c2786s4.d(Double.longBitsToDouble(W2.n(bArr, i10)));
                    int i18 = i10 + 8;
                    while (i18 < i11) {
                        int iJ2 = W2.j(bArr, i18, v10);
                        if (i12 != v10.f27301a) {
                            return i18;
                        }
                        c2786s4.d(Double.longBitsToDouble(W2.n(bArr, iJ2)));
                        i18 = iJ2 + 8;
                    }
                    return i18;
                }
                return i10;
            case 19:
            case 36:
                if (i14 == 2) {
                    C3 c10 = (C3) p10;
                    int iJ3 = W2.j(bArr, i10, v10);
                    int i19 = v10.f27301a + iJ3;
                    while (iJ3 < i19) {
                        c10.d(Float.intBitsToFloat(W2.b(bArr, iJ3)));
                        iJ3 += 4;
                    }
                    if (iJ3 == i19) {
                        return iJ3;
                    }
                    throw zzko.f();
                }
                if (i14 == 5) {
                    C3 c11 = (C3) p10;
                    c11.d(Float.intBitsToFloat(W2.b(bArr, i10)));
                    int i20 = i10 + 4;
                    while (i20 < i11) {
                        int iJ4 = W2.j(bArr, i20, v10);
                        if (i12 != v10.f27301a) {
                            return i20;
                        }
                        c11.d(Float.intBitsToFloat(W2.b(bArr, iJ4)));
                        i20 = iJ4 + 4;
                    }
                    return i20;
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    C2666c4 c2666c4 = (C2666c4) p10;
                    int iJ5 = W2.j(bArr, i10, v10);
                    int i21 = v10.f27301a + iJ5;
                    while (iJ5 < i21) {
                        iJ5 = W2.m(bArr, iJ5, v10);
                        c2666c4.g(v10.f27302b);
                    }
                    if (iJ5 == i21) {
                        return iJ5;
                    }
                    throw zzko.f();
                }
                if (i14 == 0) {
                    C2666c4 c2666c5 = (C2666c4) p10;
                    int iM = W2.m(bArr, i10, v10);
                    c2666c5.g(v10.f27302b);
                    while (iM < i11) {
                        int iJ6 = W2.j(bArr, iM, v10);
                        if (i12 != v10.f27301a) {
                            return iM;
                        }
                        iM = W2.m(bArr, iJ6, v10);
                        c2666c5.g(v10.f27302b);
                    }
                    return iM;
                }
                return i10;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 == 2) {
                    return W2.f(bArr, i10, p10, v10);
                }
                if (i14 == 0) {
                    return W2.l(i12, bArr, i10, i11, p10, v10);
                }
                return i10;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    C2666c4 c2666c6 = (C2666c4) p10;
                    int iJ7 = W2.j(bArr, i10, v10);
                    int i22 = v10.f27301a + iJ7;
                    while (iJ7 < i22) {
                        c2666c6.g(W2.n(bArr, iJ7));
                        iJ7 += 8;
                    }
                    if (iJ7 == i22) {
                        return iJ7;
                    }
                    throw zzko.f();
                }
                if (i14 == 1) {
                    C2666c4 c2666c7 = (C2666c4) p10;
                    c2666c7.g(W2.n(bArr, i10));
                    int i23 = i10 + 8;
                    while (i23 < i11) {
                        int iJ8 = W2.j(bArr, i23, v10);
                        if (i12 != v10.f27301a) {
                            return i23;
                        }
                        c2666c7.g(W2.n(bArr, iJ8));
                        i23 = iJ8 + 8;
                    }
                    return i23;
                }
                return i10;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 == 2) {
                    K3 k10 = (K3) p10;
                    int iJ9 = W2.j(bArr, i10, v10);
                    int i24 = v10.f27301a + iJ9;
                    while (iJ9 < i24) {
                        k10.h(W2.b(bArr, iJ9));
                        iJ9 += 4;
                    }
                    if (iJ9 == i24) {
                        return iJ9;
                    }
                    throw zzko.f();
                }
                if (i14 == 5) {
                    K3 k11 = (K3) p10;
                    k11.h(W2.b(bArr, i10));
                    int i25 = i10 + 4;
                    while (i25 < i11) {
                        int iJ10 = W2.j(bArr, i25, v10);
                        if (i12 != v10.f27301a) {
                            return i25;
                        }
                        k11.h(W2.b(bArr, iJ10));
                        i25 = iJ10 + 4;
                    }
                    return i25;
                }
                return i10;
            case 25:
            case 42:
                if (i14 == 2) {
                    X2 x10 = (X2) p10;
                    int iJ11 = W2.j(bArr, i10, v10);
                    int i26 = v10.f27301a + iJ11;
                    while (iJ11 < i26) {
                        iJ11 = W2.m(bArr, iJ11, v10);
                        x10.d(v10.f27302b != 0);
                    }
                    if (iJ11 == i26) {
                        return iJ11;
                    }
                    throw zzko.f();
                }
                if (i14 == 0) {
                    X2 x11 = (X2) p10;
                    int iM2 = W2.m(bArr, i10, v10);
                    x11.d(v10.f27302b != 0);
                    while (iM2 < i11) {
                        int iJ12 = W2.j(bArr, iM2, v10);
                        if (i12 != v10.f27301a) {
                            return iM2;
                        }
                        iM2 = W2.m(bArr, iJ12, v10);
                        x11.d(v10.f27302b != 0);
                    }
                    return iM2;
                }
                return i10;
            case 26:
                if (i14 == 2) {
                    if ((j10 & 536870912) == 0) {
                        int iJ13 = W2.j(bArr, i10, v10);
                        int i27 = v10.f27301a;
                        if (i27 < 0) {
                            throw zzko.d();
                        }
                        if (i27 == 0) {
                            p10.add("");
                        } else {
                            p10.add(new String(bArr, iJ13, i27, Q3.f27249b));
                            iJ13 += i27;
                        }
                        while (iJ13 < i11) {
                            int iJ14 = W2.j(bArr, iJ13, v10);
                            if (i12 != v10.f27301a) {
                                return iJ13;
                            }
                            iJ13 = W2.j(bArr, iJ14, v10);
                            int i28 = v10.f27301a;
                            if (i28 < 0) {
                                throw zzko.d();
                            }
                            if (i28 == 0) {
                                p10.add("");
                            } else {
                                p10.add(new String(bArr, iJ13, i28, Q3.f27249b));
                                iJ13 += i28;
                            }
                        }
                        return iJ13;
                    }
                    int iJ15 = W2.j(bArr, i10, v10);
                    int i29 = v10.f27301a;
                    if (i29 < 0) {
                        throw zzko.d();
                    }
                    if (i29 == 0) {
                        p10.add("");
                    } else {
                        int i30 = iJ15 + i29;
                        if (!C2691f5.f(bArr, iJ15, i30)) {
                            throw zzko.c();
                        }
                        p10.add(new String(bArr, iJ15, i29, Q3.f27249b));
                        iJ15 = i30;
                    }
                    while (iJ15 < i11) {
                        int iJ16 = W2.j(bArr, iJ15, v10);
                        if (i12 != v10.f27301a) {
                            return iJ15;
                        }
                        iJ15 = W2.j(bArr, iJ16, v10);
                        int i31 = v10.f27301a;
                        if (i31 < 0) {
                            throw zzko.d();
                        }
                        if (i31 == 0) {
                            p10.add("");
                        } else {
                            int i32 = iJ15 + i31;
                            if (!C2691f5.f(bArr, iJ15, i32)) {
                                throw zzko.c();
                            }
                            p10.add(new String(bArr, iJ15, i31, Q3.f27249b));
                            iJ15 = i32;
                        }
                    }
                    return iJ15;
                }
                return i10;
            case 27:
                if (i14 == 2) {
                    return W2.e(n(i15), i12, bArr, i10, i11, p10, v10);
                }
                return i10;
            case 28:
                if (i14 == 2) {
                    int iJ17 = W2.j(bArr, i10, v10);
                    int i33 = v10.f27301a;
                    if (i33 < 0) {
                        throw zzko.d();
                    }
                    if (i33 > bArr.length - iJ17) {
                        throw zzko.f();
                    }
                    if (i33 == 0) {
                        p10.add(AbstractC2721j3.f27483b);
                    } else {
                        p10.add(AbstractC2721j3.t(bArr, iJ17, i33));
                        iJ17 += i33;
                    }
                    while (iJ17 < i11) {
                        int iJ18 = W2.j(bArr, iJ17, v10);
                        if (i12 != v10.f27301a) {
                            return iJ17;
                        }
                        iJ17 = W2.j(bArr, iJ18, v10);
                        int i34 = v10.f27301a;
                        if (i34 < 0) {
                            throw zzko.d();
                        }
                        if (i34 > bArr.length - iJ17) {
                            throw zzko.f();
                        }
                        if (i34 == 0) {
                            p10.add(AbstractC2721j3.f27483b);
                        } else {
                            p10.add(AbstractC2721j3.t(bArr, iJ17, i34));
                            iJ17 += i34;
                        }
                    }
                    return iJ17;
                }
                return i10;
            case 30:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        iL = W2.l(i12, bArr, i10, i11, p10, v10);
                    }
                    return i10;
                }
                iL = W2.f(bArr, i10, p10, v10);
                J3 j12 = (J3) obj;
                Q4 q10 = j12.zzc;
                if (q10 == Q4.c()) {
                    q10 = null;
                }
                Object objC = A4.c(i13, p10, m(i15), q10, this.f27587l);
                if (objC == null) {
                    return iL;
                }
                j12.zzc = (Q4) objC;
                return iL;
            case 33:
            case 47:
                if (i14 == 2) {
                    K3 k12 = (K3) p10;
                    int iJ19 = W2.j(bArr, i10, v10);
                    int i35 = v10.f27301a + iJ19;
                    while (iJ19 < i35) {
                        iJ19 = W2.j(bArr, iJ19, v10);
                        k12.h(C2752n3.a(v10.f27301a));
                    }
                    if (iJ19 == i35) {
                        return iJ19;
                    }
                    throw zzko.f();
                }
                if (i14 == 0) {
                    K3 k13 = (K3) p10;
                    int iJ20 = W2.j(bArr, i10, v10);
                    k13.h(C2752n3.a(v10.f27301a));
                    while (iJ20 < i11) {
                        int iJ21 = W2.j(bArr, iJ20, v10);
                        if (i12 != v10.f27301a) {
                            return iJ20;
                        }
                        iJ20 = W2.j(bArr, iJ21, v10);
                        k13.h(C2752n3.a(v10.f27301a));
                    }
                    return iJ20;
                }
                return i10;
            case 34:
            case 48:
                if (i14 == 2) {
                    C2666c4 c2666c8 = (C2666c4) p10;
                    int iJ22 = W2.j(bArr, i10, v10);
                    int i36 = v10.f27301a + iJ22;
                    while (iJ22 < i36) {
                        iJ22 = W2.m(bArr, iJ22, v10);
                        c2666c8.g(C2752n3.b(v10.f27302b));
                    }
                    if (iJ22 == i36) {
                        return iJ22;
                    }
                    throw zzko.f();
                }
                if (i14 == 0) {
                    C2666c4 c2666c9 = (C2666c4) p10;
                    int iM3 = W2.m(bArr, i10, v10);
                    c2666c9.g(C2752n3.b(v10.f27302b));
                    while (iM3 < i11) {
                        int iJ23 = W2.j(bArr, iM3, v10);
                        if (i12 != v10.f27301a) {
                            return iM3;
                        }
                        iM3 = W2.m(bArr, iJ23, v10);
                        c2666c9.g(C2752n3.b(v10.f27302b));
                    }
                    return iM3;
                }
                return i10;
            default:
                if (i14 == 3) {
                    InterfaceC2829y4 interfaceC2829y4N = n(i15);
                    int i37 = (i12 & (-8)) | 4;
                    int iC = W2.c(interfaceC2829y4N, bArr, i10, i11, i37, v10);
                    int i38 = i37;
                    V2 v11 = v10;
                    p10.add(v11.f27303c);
                    while (iC < i11) {
                        int iJ24 = W2.j(bArr, iC, v11);
                        if (i12 != v11.f27301a) {
                            return iC;
                        }
                        int i39 = i38;
                        V2 v12 = v11;
                        iC = W2.c(interfaceC2829y4N, bArr, iJ24, i11, i39, v12);
                        p10.add(v12.f27303c);
                        i38 = i39;
                        v11 = v12;
                    }
                    return iC;
                }
                return i10;
        }
    }

    private final int Q(int i10) {
        if (i10 < this.f27578c || i10 > this.f27579d) {
            return -1;
        }
        return T(i10, 0);
    }

    private final int R(int i10, int i11) {
        if (i10 < this.f27578c || i10 > this.f27579d) {
            return -1;
        }
        return T(i10, i11);
    }

    private final int S(int i10) {
        return this.f27576a[i10 + 2];
    }

    private final int T(int i10, int i11) {
        int length = (this.f27576a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.f27576a[i13];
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

    private static int j(int i10) {
        return (i10 >>> 20) & 255;
    }

    private final int k(int i10) {
        return this.f27576a[i10 + 1];
    }

    private static long l(Object obj, long j10) {
        return ((Long) Z4.k(obj, j10)).longValue();
    }

    private final M3 m(int i10) {
        int i11 = i10 / 3;
        return (M3) this.f27577b[i11 + i11 + 1];
    }

    private final InterfaceC2829y4 n(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        InterfaceC2829y4 interfaceC2829y4 = (InterfaceC2829y4) this.f27577b[i12];
        if (interfaceC2829y4 != null) {
            return interfaceC2829y4;
        }
        InterfaceC2829y4 interfaceC2829y4B = C2808v4.a().b((Class) this.f27577b[i12 + 1]);
        this.f27577b[i12] = interfaceC2829y4B;
        return interfaceC2829y4B;
    }

    private final Object o(int i10) {
        int i11 = i10 / 3;
        return this.f27577b[i11 + i11];
    }

    private static Field p(Class cls, String str) {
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

    private final void q(Object obj, Object obj2, int i10) {
        long jK = k(i10) & 1048575;
        if (x(obj2, i10)) {
            Object objK = Z4.k(obj, jK);
            Object objK2 = Z4.k(obj2, jK);
            if (objK != null && objK2 != null) {
                Z4.x(obj, jK, Q3.g(objK, objK2));
                s(obj, i10);
            } else if (objK2 != null) {
                Z4.x(obj, jK, objK2);
                s(obj, i10);
            }
        }
    }

    private final void r(Object obj, Object obj2, int i10) {
        int iK = k(i10);
        int i11 = this.f27576a[i10];
        long j10 = iK & 1048575;
        if (A(obj2, i11, i10)) {
            Object objK = A(obj, i11, i10) ? Z4.k(obj, j10) : null;
            Object objK2 = Z4.k(obj2, j10);
            if (objK != null && objK2 != null) {
                Z4.x(obj, j10, Q3.g(objK, objK2));
                t(obj, i11, i10);
            } else if (objK2 != null) {
                Z4.x(obj, j10, objK2);
                t(obj, i11, i10);
            }
        }
    }

    private final void s(Object obj, int i10) {
        int iS = S(i10);
        long j10 = 1048575 & iS;
        if (j10 == 1048575) {
            return;
        }
        Z4.v(obj, j10, (1 << (iS >>> 20)) | Z4.h(obj, j10));
    }

    private final void t(Object obj, int i10, int i11) {
        Z4.v(obj, S(i11) & 1048575, i10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final void u(Object obj, InterfaceC2715i5 interfaceC2715i5) throws IOException {
        int i10;
        boolean z10;
        if (this.f27581f) {
            this.f27588m.a(obj);
            throw null;
        }
        int length = this.f27576a.length;
        Unsafe unsafe = f27575q;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < length) {
            int iK = k(i13);
            int[] iArr = this.f27576a;
            int i15 = iArr[i13];
            int iJ = j(iK);
            if (iJ <= 17) {
                int i16 = iArr[i13 + 2];
                int i17 = i16 & i11;
                if (i17 != i12) {
                    i14 = unsafe.getInt(obj, i17);
                    i12 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            long j10 = iK & i11;
            switch (iJ) {
                case 0:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.g(i15, Z4.f(obj, j10));
                    }
                    break;
                case 1:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.o(i15, Z4.g(obj, j10));
                    }
                    break;
                case 2:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.c(i15, unsafe.getLong(obj, j10));
                    }
                    break;
                case 3:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.H(i15, unsafe.getLong(obj, j10));
                    }
                    break;
                case 4:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.f(i15, unsafe.getInt(obj, j10));
                    }
                    break;
                case 5:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.r(i15, unsafe.getLong(obj, j10));
                    }
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.k(i15, unsafe.getInt(obj, j10));
                    }
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.b(i15, Z4.B(obj, j10));
                    }
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if ((i14 & i10) != 0) {
                        C(i15, unsafe.getObject(obj, j10), interfaceC2715i5);
                    }
                    break;
                case 9:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.I(i15, unsafe.getObject(obj, j10), n(i13));
                    }
                    break;
                case 10:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.u(i15, (AbstractC2721j3) unsafe.getObject(obj, j10));
                    }
                    break;
                case 11:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.A(i15, unsafe.getInt(obj, j10));
                    }
                    break;
                case 12:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.m(i15, unsafe.getInt(obj, j10));
                    }
                    break;
                case 13:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.v(i15, unsafe.getInt(obj, j10));
                    }
                    break;
                case 14:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.C(i15, unsafe.getLong(obj, j10));
                    }
                    break;
                case 15:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.s(i15, unsafe.getInt(obj, j10));
                    }
                    break;
                case 16:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.z(i15, unsafe.getLong(obj, j10));
                    }
                    break;
                case 17:
                    if ((i14 & i10) != 0) {
                        interfaceC2715i5.w(i15, unsafe.getObject(obj, j10), n(i13));
                    }
                    break;
                case 18:
                    A4.j(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 19:
                    A4.n(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 20:
                    A4.q(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 21:
                    A4.y(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 22:
                    A4.p(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 23:
                    A4.m(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 24:
                    A4.l(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 25:
                    A4.h(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 26:
                    A4.w(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5);
                    break;
                case 27:
                    A4.r(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, n(i13));
                    break;
                case 28:
                    A4.i(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5);
                    break;
                case 29:
                    z10 = false;
                    A4.x(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 30:
                    z10 = false;
                    A4.k(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 31:
                    z10 = false;
                    A4.s(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 32:
                    z10 = false;
                    A4.t(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 33:
                    z10 = false;
                    A4.u(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 34:
                    z10 = false;
                    A4.v(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, false);
                    break;
                case 35:
                    A4.j(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 36:
                    A4.n(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 37:
                    A4.q(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 38:
                    A4.y(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 39:
                    A4.p(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 40:
                    A4.m(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 41:
                    A4.l(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 42:
                    A4.h(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 43:
                    A4.x(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 44:
                    A4.k(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 45:
                    A4.s(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 46:
                    A4.t(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 47:
                    A4.u(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 48:
                    A4.v(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, true);
                    break;
                case 49:
                    A4.o(this.f27576a[i13], (List) unsafe.getObject(obj, j10), interfaceC2715i5, n(i13));
                    break;
                case 50:
                    v(interfaceC2715i5, i15, unsafe.getObject(obj, j10), i13);
                    break;
                case 51:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.g(i15, H(obj, j10));
                    }
                    break;
                case 52:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.o(i15, I(obj, j10));
                    }
                    break;
                case 53:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.c(i15, l(obj, j10));
                    }
                    break;
                case 54:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.H(i15, l(obj, j10));
                    }
                    break;
                case 55:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.f(i15, L(obj, j10));
                    }
                    break;
                case 56:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.r(i15, l(obj, j10));
                    }
                    break;
                case 57:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.k(i15, L(obj, j10));
                    }
                    break;
                case 58:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.b(i15, B(obj, j10));
                    }
                    break;
                case 59:
                    if (A(obj, i15, i13)) {
                        C(i15, unsafe.getObject(obj, j10), interfaceC2715i5);
                    }
                    break;
                case 60:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.I(i15, unsafe.getObject(obj, j10), n(i13));
                    }
                    break;
                case 61:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.u(i15, (AbstractC2721j3) unsafe.getObject(obj, j10));
                    }
                    break;
                case 62:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.A(i15, L(obj, j10));
                    }
                    break;
                case 63:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.m(i15, L(obj, j10));
                    }
                    break;
                case 64:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.v(i15, L(obj, j10));
                    }
                    break;
                case 65:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.C(i15, l(obj, j10));
                    }
                    break;
                case 66:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.s(i15, L(obj, j10));
                    }
                    break;
                case 67:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.z(i15, l(obj, j10));
                    }
                    break;
                case 68:
                    if (A(obj, i15, i13)) {
                        interfaceC2715i5.w(i15, unsafe.getObject(obj, j10), n(i13));
                    }
                    break;
                default:
                    break;
            }
            i13 += 3;
            i11 = 1048575;
        }
        P4 p10 = this.f27587l;
        p10.i(p10.c(obj), interfaceC2715i5);
    }

    private final void v(InterfaceC2715i5 interfaceC2715i5, int i10, Object obj, int i11) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private final boolean w(Object obj, Object obj2, int i10) {
        return x(obj, i10) == x(obj2, i10);
    }

    private final boolean x(Object obj, int i10) {
        int iS = S(i10);
        long j10 = iS & 1048575;
        if (j10 != 1048575) {
            return (Z4.h(obj, j10) & (1 << (iS >>> 20))) != 0;
        }
        int iK = k(i10);
        long j11 = iK & 1048575;
        switch (j(iK)) {
            case 0:
                return Double.doubleToRawLongBits(Z4.f(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(Z4.g(obj, j11)) != 0;
            case 2:
                return Z4.i(obj, j11) != 0;
            case 3:
                return Z4.i(obj, j11) != 0;
            case 4:
                return Z4.h(obj, j11) != 0;
            case 5:
                return Z4.i(obj, j11) != 0;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return Z4.h(obj, j11) != 0;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return Z4.B(obj, j11);
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                Object objK = Z4.k(obj, j11);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof AbstractC2721j3) {
                    return !AbstractC2721j3.f27483b.equals(objK);
                }
                throw new IllegalArgumentException();
            case 9:
                return Z4.k(obj, j11) != null;
            case 10:
                return !AbstractC2721j3.f27483b.equals(Z4.k(obj, j11));
            case 11:
                return Z4.h(obj, j11) != 0;
            case 12:
                return Z4.h(obj, j11) != 0;
            case 13:
                return Z4.h(obj, j11) != 0;
            case 14:
                return Z4.i(obj, j11) != 0;
            case 15:
                return Z4.h(obj, j11) != 0;
            case 16:
                return Z4.i(obj, j11) != 0;
            case 17:
                return Z4.k(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean y(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return x(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    private static boolean z(Object obj, int i10, InterfaceC2829y4 interfaceC2829y4) {
        return interfaceC2829y4.g(Z4.k(obj, i10 & 1048575));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 13001. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int D(java.lang.Object r28, byte[] r29, int r30, int r31, int r32, com.google.android.gms.internal.measurement.V2 r33) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2774q4.D(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.V2):int");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final int a(Object obj) {
        int i10;
        int iC;
        int length = this.f27576a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iK = k(i12);
            int i13 = this.f27576a[i12];
            long j10 = 1048575 & iK;
            int iHashCode = 37;
            switch (j(iK)) {
                case 0:
                    i10 = i11 * 53;
                    iC = Q3.c(Double.doubleToLongBits(Z4.f(obj, j10)));
                    i11 = i10 + iC;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iC = Float.floatToIntBits(Z4.g(obj, j10));
                    i11 = i10 + iC;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iC = Q3.c(Z4.i(obj, j10));
                    i11 = i10 + iC;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iC = Q3.c(Z4.i(obj, j10));
                    i11 = i10 + iC;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iC = Z4.h(obj, j10);
                    i11 = i10 + iC;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iC = Q3.c(Z4.i(obj, j10));
                    i11 = i10 + iC;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    i10 = i11 * 53;
                    iC = Z4.h(obj, j10);
                    i11 = i10 + iC;
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    i10 = i11 * 53;
                    iC = Q3.a(Z4.B(obj, j10));
                    i11 = i10 + iC;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    i10 = i11 * 53;
                    iC = ((String) Z4.k(obj, j10)).hashCode();
                    i11 = i10 + iC;
                    break;
                case 9:
                    Object objK = Z4.k(obj, j10);
                    if (objK != null) {
                        iHashCode = objK.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iC = Z4.k(obj, j10).hashCode();
                    i11 = i10 + iC;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iC = Z4.h(obj, j10);
                    i11 = i10 + iC;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iC = Z4.h(obj, j10);
                    i11 = i10 + iC;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iC = Z4.h(obj, j10);
                    i11 = i10 + iC;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iC = Q3.c(Z4.i(obj, j10));
                    i11 = i10 + iC;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iC = Z4.h(obj, j10);
                    i11 = i10 + iC;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iC = Q3.c(Z4.i(obj, j10));
                    i11 = i10 + iC;
                    break;
                case 17:
                    Object objK2 = Z4.k(obj, j10);
                    if (objK2 != null) {
                        iHashCode = objK2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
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
                    i10 = i11 * 53;
                    iC = Z4.k(obj, j10).hashCode();
                    i11 = i10 + iC;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iC = Z4.k(obj, j10).hashCode();
                    i11 = i10 + iC;
                    break;
                case 51:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = Q3.c(Double.doubleToLongBits(H(obj, j10)));
                        i11 = i10 + iC;
                    }
                    break;
                case 52:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = Float.floatToIntBits(I(obj, j10));
                        i11 = i10 + iC;
                    }
                    break;
                case 53:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = Q3.c(l(obj, j10));
                        i11 = i10 + iC;
                    }
                    break;
                case 54:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = Q3.c(l(obj, j10));
                        i11 = i10 + iC;
                    }
                    break;
                case 55:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = L(obj, j10);
                        i11 = i10 + iC;
                    }
                    break;
                case 56:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = Q3.c(l(obj, j10));
                        i11 = i10 + iC;
                    }
                    break;
                case 57:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = L(obj, j10);
                        i11 = i10 + iC;
                    }
                    break;
                case 58:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = Q3.a(B(obj, j10));
                        i11 = i10 + iC;
                    }
                    break;
                case 59:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = ((String) Z4.k(obj, j10)).hashCode();
                        i11 = i10 + iC;
                    }
                    break;
                case 60:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = Z4.k(obj, j10).hashCode();
                        i11 = i10 + iC;
                    }
                    break;
                case 61:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = Z4.k(obj, j10).hashCode();
                        i11 = i10 + iC;
                    }
                    break;
                case 62:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = L(obj, j10);
                        i11 = i10 + iC;
                    }
                    break;
                case 63:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = L(obj, j10);
                        i11 = i10 + iC;
                    }
                    break;
                case 64:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = L(obj, j10);
                        i11 = i10 + iC;
                    }
                    break;
                case 65:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = Q3.c(l(obj, j10));
                        i11 = i10 + iC;
                    }
                    break;
                case 66:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = L(obj, j10);
                        i11 = i10 + iC;
                    }
                    break;
                case 67:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = Q3.c(l(obj, j10));
                        i11 = i10 + iC;
                    }
                    break;
                case 68:
                    if (A(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = Z4.k(obj, j10).hashCode();
                        i11 = i10 + iC;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f27587l.c(obj).hashCode();
        if (!this.f27581f) {
            return iHashCode2;
        }
        this.f27588m.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final void b(Object obj) {
        int i10;
        int i11 = this.f27584i;
        while (true) {
            i10 = this.f27585j;
            if (i11 >= i10) {
                break;
            }
            long jK = k(this.f27583h[i11]) & 1048575;
            Object objK = Z4.k(obj, jK);
            if (objK != null) {
                ((C2706h4) objK).e();
                Z4.x(obj, jK, objK);
            }
            i11++;
        }
        int length = this.f27583h.length;
        while (i10 < length) {
            this.f27586k.a(obj, this.f27583h[i10]);
            i10++;
        }
        this.f27587l.g(obj);
        if (this.f27581f) {
            this.f27588m.b(obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final int c(Object obj) {
        return this.f27582g ? K(obj) : J(obj);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final void d(Object obj, Object obj2) {
        obj2.getClass();
        for (int i10 = 0; i10 < this.f27576a.length; i10 += 3) {
            int iK = k(i10);
            long j10 = 1048575 & iK;
            int i11 = this.f27576a[i10];
            switch (j(iK)) {
                case 0:
                    if (x(obj2, i10)) {
                        Z4.t(obj, j10, Z4.f(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case 1:
                    if (x(obj2, i10)) {
                        Z4.u(obj, j10, Z4.g(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case 2:
                    if (x(obj2, i10)) {
                        Z4.w(obj, j10, Z4.i(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case 3:
                    if (x(obj2, i10)) {
                        Z4.w(obj, j10, Z4.i(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case 4:
                    if (x(obj2, i10)) {
                        Z4.v(obj, j10, Z4.h(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case 5:
                    if (x(obj2, i10)) {
                        Z4.w(obj, j10, Z4.i(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (x(obj2, i10)) {
                        Z4.v(obj, j10, Z4.h(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (x(obj2, i10)) {
                        Z4.r(obj, j10, Z4.B(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (x(obj2, i10)) {
                        Z4.x(obj, j10, Z4.k(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case 9:
                    q(obj, obj2, i10);
                    break;
                case 10:
                    if (x(obj2, i10)) {
                        Z4.x(obj, j10, Z4.k(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case 11:
                    if (x(obj2, i10)) {
                        Z4.v(obj, j10, Z4.h(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case 12:
                    if (x(obj2, i10)) {
                        Z4.v(obj, j10, Z4.h(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case 13:
                    if (x(obj2, i10)) {
                        Z4.v(obj, j10, Z4.h(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case 14:
                    if (x(obj2, i10)) {
                        Z4.w(obj, j10, Z4.i(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case 15:
                    if (x(obj2, i10)) {
                        Z4.v(obj, j10, Z4.h(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case 16:
                    if (x(obj2, i10)) {
                        Z4.w(obj, j10, Z4.i(obj2, j10));
                        s(obj, i10);
                    }
                    break;
                case 17:
                    q(obj, obj2, i10);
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
                    this.f27586k.b(obj, obj2, j10);
                    break;
                case 50:
                    A4.B(this.f27590o, obj, obj2, j10);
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
                    if (A(obj2, i11, i10)) {
                        Z4.x(obj, j10, Z4.k(obj2, j10));
                        t(obj, i11, i10);
                    }
                    break;
                case 60:
                    r(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (A(obj2, i11, i10)) {
                        Z4.x(obj, j10, Z4.k(obj2, j10));
                        t(obj, i11, i10);
                    }
                    break;
                case 68:
                    r(obj, obj2, i10);
                    break;
            }
        }
        A4.f(this.f27587l, obj, obj2);
        if (this.f27581f) {
            A4.e(this.f27588m, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final Object e() {
        return ((J3) this.f27580e).v(4, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final boolean f(Object obj, Object obj2) {
        boolean z10;
        int length = this.f27576a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iK = k(i10);
            long j10 = iK & 1048575;
            switch (j(iK)) {
                case 0:
                    if (!w(obj, obj2, i10) || Double.doubleToLongBits(Z4.f(obj, j10)) != Double.doubleToLongBits(Z4.f(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!w(obj, obj2, i10) || Float.floatToIntBits(Z4.g(obj, j10)) != Float.floatToIntBits(Z4.g(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!w(obj, obj2, i10) || Z4.i(obj, j10) != Z4.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!w(obj, obj2, i10) || Z4.i(obj, j10) != Z4.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!w(obj, obj2, i10) || Z4.h(obj, j10) != Z4.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!w(obj, obj2, i10) || Z4.i(obj, j10) != Z4.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (!w(obj, obj2, i10) || Z4.h(obj, j10) != Z4.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (!w(obj, obj2, i10) || Z4.B(obj, j10) != Z4.B(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (!w(obj, obj2, i10) || !A4.z(Z4.k(obj, j10), Z4.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!w(obj, obj2, i10) || !A4.z(Z4.k(obj, j10), Z4.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!w(obj, obj2, i10) || !A4.z(Z4.k(obj, j10), Z4.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!w(obj, obj2, i10) || Z4.h(obj, j10) != Z4.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!w(obj, obj2, i10) || Z4.h(obj, j10) != Z4.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!w(obj, obj2, i10) || Z4.h(obj, j10) != Z4.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!w(obj, obj2, i10) || Z4.i(obj, j10) != Z4.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!w(obj, obj2, i10) || Z4.h(obj, j10) != Z4.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!w(obj, obj2, i10) || Z4.i(obj, j10) != Z4.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!w(obj, obj2, i10) || !A4.z(Z4.k(obj, j10), Z4.k(obj2, j10))) {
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
                    z10 = A4.z(Z4.k(obj, j10), Z4.k(obj2, j10));
                    break;
                case 50:
                    z10 = A4.z(Z4.k(obj, j10), Z4.k(obj2, j10));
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
                    long jS = S(i10) & 1048575;
                    if (Z4.h(obj, jS) != Z4.h(obj2, jS) || !A4.z(Z4.k(obj, j10), Z4.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!z10) {
                return false;
            }
        }
        if (!this.f27587l.c(obj).equals(this.f27587l.c(obj2))) {
            return false;
        }
        if (!this.f27581f) {
            return true;
        }
        this.f27588m.a(obj);
        this.f27588m.a(obj2);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8 A[LOOP:1: B:45:0x00a7->B:50:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cc A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final boolean g(Object obj) {
        int i10;
        int i11;
        List list;
        InterfaceC2829y4 interfaceC2829y4N;
        int i12;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i15 < this.f27584i) {
            int i16 = this.f27583h[i15];
            int i17 = this.f27576a[i16];
            int iK = k(i16);
            int i18 = this.f27576a[i16 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i13) {
                if (i19 != 1048575) {
                    i14 = f27575q.getInt(obj, i19);
                }
                i11 = i14;
                i10 = i19;
            } else {
                int i21 = i14;
                i10 = i13;
                i11 = i21;
            }
            if ((268435456 & iK) != 0 && !y(obj, i16, i10, i11, i20)) {
                return false;
            }
            int iJ = j(iK);
            if (iJ == 9 || iJ == 17) {
                if (y(obj, i16, i10, i11, i20) && !z(obj, iK, n(i16))) {
                    return false;
                }
            } else if (iJ == 27) {
                list = (List) Z4.k(obj, iK & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    interfaceC2829y4N = n(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!interfaceC2829y4N.g(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iJ == 60 || iJ == 68) {
                if (A(obj, i17, i16) && !z(obj, iK, n(i16))) {
                    return false;
                }
            } else if (iJ == 49) {
                list = (List) Z4.k(obj, iK & 1048575);
                if (list.isEmpty()) {
                    interfaceC2829y4N = n(i16);
                    while (i12 < list.size()) {
                        if (!interfaceC2829y4N.g(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iJ == 50 && !((C2706h4) Z4.k(obj, iK & 1048575)).isEmpty()) {
                throw null;
            }
            i15++;
            i13 = i10;
            i14 = i11;
        }
        if (!this.f27581f) {
            return true;
        }
        this.f27588m.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final void h(Object obj, InterfaceC2715i5 interfaceC2715i5) throws IOException {
        if (!this.f27582g) {
            u(obj, interfaceC2715i5);
            return;
        }
        if (this.f27581f) {
            this.f27588m.a(obj);
            throw null;
        }
        int length = this.f27576a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iK = k(i10);
            int i11 = this.f27576a[i10];
            switch (j(iK)) {
                case 0:
                    if (x(obj, i10)) {
                        interfaceC2715i5.g(i11, Z4.f(obj, iK & 1048575));
                    }
                    break;
                case 1:
                    if (x(obj, i10)) {
                        interfaceC2715i5.o(i11, Z4.g(obj, iK & 1048575));
                    }
                    break;
                case 2:
                    if (x(obj, i10)) {
                        interfaceC2715i5.c(i11, Z4.i(obj, iK & 1048575));
                    }
                    break;
                case 3:
                    if (x(obj, i10)) {
                        interfaceC2715i5.H(i11, Z4.i(obj, iK & 1048575));
                    }
                    break;
                case 4:
                    if (x(obj, i10)) {
                        interfaceC2715i5.f(i11, Z4.h(obj, iK & 1048575));
                    }
                    break;
                case 5:
                    if (x(obj, i10)) {
                        interfaceC2715i5.r(i11, Z4.i(obj, iK & 1048575));
                    }
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (x(obj, i10)) {
                        interfaceC2715i5.k(i11, Z4.h(obj, iK & 1048575));
                    }
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (x(obj, i10)) {
                        interfaceC2715i5.b(i11, Z4.B(obj, iK & 1048575));
                    }
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (x(obj, i10)) {
                        C(i11, Z4.k(obj, iK & 1048575), interfaceC2715i5);
                    }
                    break;
                case 9:
                    if (x(obj, i10)) {
                        interfaceC2715i5.I(i11, Z4.k(obj, iK & 1048575), n(i10));
                    }
                    break;
                case 10:
                    if (x(obj, i10)) {
                        interfaceC2715i5.u(i11, (AbstractC2721j3) Z4.k(obj, iK & 1048575));
                    }
                    break;
                case 11:
                    if (x(obj, i10)) {
                        interfaceC2715i5.A(i11, Z4.h(obj, iK & 1048575));
                    }
                    break;
                case 12:
                    if (x(obj, i10)) {
                        interfaceC2715i5.m(i11, Z4.h(obj, iK & 1048575));
                    }
                    break;
                case 13:
                    if (x(obj, i10)) {
                        interfaceC2715i5.v(i11, Z4.h(obj, iK & 1048575));
                    }
                    break;
                case 14:
                    if (x(obj, i10)) {
                        interfaceC2715i5.C(i11, Z4.i(obj, iK & 1048575));
                    }
                    break;
                case 15:
                    if (x(obj, i10)) {
                        interfaceC2715i5.s(i11, Z4.h(obj, iK & 1048575));
                    }
                    break;
                case 16:
                    if (x(obj, i10)) {
                        interfaceC2715i5.z(i11, Z4.i(obj, iK & 1048575));
                    }
                    break;
                case 17:
                    if (x(obj, i10)) {
                        interfaceC2715i5.w(i11, Z4.k(obj, iK & 1048575), n(i10));
                    }
                    break;
                case 18:
                    A4.j(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 19:
                    A4.n(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 20:
                    A4.q(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 21:
                    A4.y(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 22:
                    A4.p(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 23:
                    A4.m(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 24:
                    A4.l(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 25:
                    A4.h(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 26:
                    A4.w(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5);
                    break;
                case 27:
                    A4.r(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, n(i10));
                    break;
                case 28:
                    A4.i(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5);
                    break;
                case 29:
                    A4.x(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 30:
                    A4.k(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 31:
                    A4.s(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 32:
                    A4.t(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 33:
                    A4.u(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 34:
                    A4.v(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, false);
                    break;
                case 35:
                    A4.j(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 36:
                    A4.n(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 37:
                    A4.q(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 38:
                    A4.y(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 39:
                    A4.p(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 40:
                    A4.m(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 41:
                    A4.l(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 42:
                    A4.h(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 43:
                    A4.x(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 44:
                    A4.k(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 45:
                    A4.s(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 46:
                    A4.t(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 47:
                    A4.u(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 48:
                    A4.v(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, true);
                    break;
                case 49:
                    A4.o(i11, (List) Z4.k(obj, iK & 1048575), interfaceC2715i5, n(i10));
                    break;
                case 50:
                    v(interfaceC2715i5, i11, Z4.k(obj, iK & 1048575), i10);
                    break;
                case 51:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.g(i11, H(obj, iK & 1048575));
                    }
                    break;
                case 52:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.o(i11, I(obj, iK & 1048575));
                    }
                    break;
                case 53:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.c(i11, l(obj, iK & 1048575));
                    }
                    break;
                case 54:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.H(i11, l(obj, iK & 1048575));
                    }
                    break;
                case 55:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.f(i11, L(obj, iK & 1048575));
                    }
                    break;
                case 56:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.r(i11, l(obj, iK & 1048575));
                    }
                    break;
                case 57:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.k(i11, L(obj, iK & 1048575));
                    }
                    break;
                case 58:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.b(i11, B(obj, iK & 1048575));
                    }
                    break;
                case 59:
                    if (A(obj, i11, i10)) {
                        C(i11, Z4.k(obj, iK & 1048575), interfaceC2715i5);
                    }
                    break;
                case 60:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.I(i11, Z4.k(obj, iK & 1048575), n(i10));
                    }
                    break;
                case 61:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.u(i11, (AbstractC2721j3) Z4.k(obj, iK & 1048575));
                    }
                    break;
                case 62:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.A(i11, L(obj, iK & 1048575));
                    }
                    break;
                case 63:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.m(i11, L(obj, iK & 1048575));
                    }
                    break;
                case 64:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.v(i11, L(obj, iK & 1048575));
                    }
                    break;
                case 65:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.C(i11, l(obj, iK & 1048575));
                    }
                    break;
                case 66:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.s(i11, L(obj, iK & 1048575));
                    }
                    break;
                case 67:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.z(i11, l(obj, iK & 1048575));
                    }
                    break;
                case 68:
                    if (A(obj, i11, i10)) {
                        interfaceC2715i5.w(i11, Z4.k(obj, iK & 1048575), n(i10));
                    }
                    break;
            }
        }
        P4 p10 = this.f27587l;
        p10.i(p10.c(obj), interfaceC2715i5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final void i(Object obj, byte[] bArr, int i10, int i11, V2 v10) throws IOException {
        if (this.f27582g) {
            O(obj, bArr, i10, i11, v10);
        } else {
            D(obj, bArr, i10, i11, 0, v10);
        }
    }
}
