package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0985q4<T> implements InterfaceC1040y4<T> {
    private static final int[] p = new int[0];
    private static final Unsafe q = Z4.l();
    private final int[] a;
    private final Object[] b;
    private final int c;
    private final int d;
    private final InterfaceC0964n4 e;
    private final boolean f;
    private final boolean g;
    private final int[] h;
    private final int i;
    private final int j;
    private final AbstractC0861a4 k;
    private final P4 l;
    private final AbstractC1025w3 m;
    private final C0998s4 n;
    private final C0925i4 o;

    private C0985q4(int[] iArr, Object[] objArr, int i, int i2, InterfaceC0964n4 interfaceC0964n4, boolean z, boolean z2, int[] iArr2, int i3, int i4, C0998s4 c0998s4, AbstractC0861a4 abstractC0861a4, P4 p4, AbstractC1025w3 abstractC1025w3, C0925i4 c0925i4, byte[] bArr) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = z;
        boolean z3 = false;
        if (abstractC1025w3 != null && abstractC1025w3.c(interfaceC0964n4)) {
            z3 = true;
        }
        this.f = z3;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.n = c0998s4;
        this.k = abstractC0861a4;
        this.l = p4;
        this.m = abstractC1025w3;
        this.e = interfaceC0964n4;
        this.o = c0925i4;
    }

    private final boolean A(Object obj, int i, int i2) {
        return Z4.h(obj, (long) (S(i2) & 1048575)) == i;
    }

    private static boolean B(Object obj, long j) {
        return ((Boolean) Z4.k(obj, j)).booleanValue();
    }

    private static final void C(int i, Object obj, InterfaceC0926i5 interfaceC0926i5) throws IOException {
        if (obj instanceof String) {
            interfaceC0926i5.t(i, (String) obj);
        } else {
            interfaceC0926i5.u(i, (AbstractC0932j3) obj);
        }
    }

    static Q4 E(Object obj) {
        J3 j3 = (J3) obj;
        Q4 q4 = j3.zzc;
        if (q4 != Q4.c()) {
            return q4;
        }
        Q4 q4E = Q4.e();
        j3.zzc = q4E;
        return q4E;
    }

    static C0985q4 F(Class cls, InterfaceC0941k4 interfaceC0941k4, C0998s4 c0998s4, AbstractC0861a4 abstractC0861a4, P4 p4, AbstractC1025w3 abstractC1025w3, C0925i4 c0925i4) {
        if (interfaceC0941k4 instanceof C1033x4) {
            return G((C1033x4) interfaceC0941k4, c0998s4, abstractC0861a4, p4, abstractC1025w3, c0925i4);
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0263  */
    /* JADX WARN: Code duplicated, block: B:128:0x027b  */
    /* JADX WARN: Code duplicated, block: B:129:0x027e  */
    /* JADX WARN: Code duplicated, block: B:177:0x0375  */
    /* JADX WARN: Code duplicated, block: B:184:0x038c  */
    static C0985q4 G(C1033x4 c1033x4, C0998s4 c0998s4, AbstractC0861a4 abstractC0861a4, P4 p4, AbstractC1025w3 abstractC1025w3, C0925i4 c0925i4) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i9;
        char cCharAt;
        int i10;
        char cCharAt2;
        int i11;
        char cCharAt3;
        int i12;
        char cCharAt4;
        int i13;
        char cCharAt5;
        int i14;
        char cCharAt6;
        int i15;
        char cCharAt7;
        int i16;
        char cCharAt8;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int i20;
        int i21;
        int i22;
        Field fieldP;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldP2;
        int i26;
        Object obj2;
        Field fieldP3;
        int i27;
        char cCharAt10;
        int i28;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        boolean z = c1033x4.c() == 2;
        String strA = c1033x4.a();
        int length = strA.length();
        char c = 55296;
        if (strA.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if (strA.charAt(i32) < 55296) {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int iCharAt5 = strA.charAt(i);
        if (iCharAt5 >= 55296) {
            int i34 = iCharAt5 & 8191;
            int i35 = 13;
            while (true) {
                i31 = i33 + 1;
                cCharAt13 = strA.charAt(i33);
                if (cCharAt13 < 55296) {
                    break;
                }
                i34 |= (cCharAt13 & 8191) << i35;
                i35 += 13;
                i33 = i31;
            }
            iCharAt5 = i34 | (cCharAt13 << i35);
            i33 = i31;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i3 = 0;
            iCharAt4 = 0;
            i2 = 0;
            iArr = p;
            i4 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt6 = strA.charAt(i33);
            if (iCharAt6 >= 55296) {
                int i37 = iCharAt6 & 8191;
                int i38 = 13;
                while (true) {
                    i16 = i36 + 1;
                    cCharAt8 = strA.charAt(i36);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt8 & 8191) << i38;
                    i38 += 13;
                    i36 = i16;
                }
                iCharAt6 = i37 | (cCharAt8 << i38);
                i36 = i16;
            }
            int i39 = i36 + 1;
            int iCharAt7 = strA.charAt(i36);
            if (iCharAt7 >= 55296) {
                int i40 = iCharAt7 & 8191;
                int i41 = 13;
                while (true) {
                    i15 = i39 + 1;
                    cCharAt7 = strA.charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i15;
                }
                iCharAt7 = i40 | (cCharAt7 << i41);
                i39 = i15;
            }
            int i42 = i39 + 1;
            iCharAt = strA.charAt(i39);
            if (iCharAt >= 55296) {
                int i43 = iCharAt & 8191;
                int i44 = 13;
                while (true) {
                    i14 = i42 + 1;
                    cCharAt6 = strA.charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i14;
                }
                iCharAt = i43 | (cCharAt6 << i44);
                i42 = i14;
            }
            int i45 = i42 + 1;
            iCharAt2 = strA.charAt(i42);
            if (iCharAt2 >= 55296) {
                int i46 = iCharAt2 & 8191;
                int i47 = 13;
                while (true) {
                    i13 = i45 + 1;
                    cCharAt5 = strA.charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i13;
                }
                iCharAt2 = i46 | (cCharAt5 << i47);
                i45 = i13;
            }
            int i48 = i45 + 1;
            iCharAt3 = strA.charAt(i45);
            if (iCharAt3 >= 55296) {
                int i49 = iCharAt3 & 8191;
                int i50 = 13;
                while (true) {
                    i12 = i48 + 1;
                    cCharAt4 = strA.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i12;
                }
                iCharAt3 = i49 | (cCharAt4 << i50);
                i48 = i12;
            }
            int i51 = i48 + 1;
            int iCharAt8 = strA.charAt(i48);
            if (iCharAt8 >= 55296) {
                int i52 = iCharAt8 & 8191;
                int i53 = 13;
                while (true) {
                    i11 = i51 + 1;
                    cCharAt3 = strA.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i11;
                }
                iCharAt8 = i52 | (cCharAt3 << i53);
                i51 = i11;
            }
            int i54 = i51 + 1;
            int iCharAt9 = strA.charAt(i51);
            if (iCharAt9 >= 55296) {
                int i55 = iCharAt9 & 8191;
                int i56 = 13;
                while (true) {
                    i10 = i54 + 1;
                    cCharAt2 = strA.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i10;
                }
                iCharAt9 = i55 | (cCharAt2 << i56);
                i54 = i10;
            }
            int i57 = i54 + 1;
            iCharAt4 = strA.charAt(i54);
            if (iCharAt4 >= 55296) {
                int i58 = iCharAt4 & 8191;
                int i59 = 13;
                while (true) {
                    i9 = i57 + 1;
                    cCharAt = strA.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i9;
                }
                iCharAt4 = i58 | (cCharAt << i59);
                i57 = i9;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i2 = iCharAt6 + iCharAt6 + iCharAt7;
            i3 = iCharAt8;
            iArr = iArr2;
            i4 = iCharAt6;
            i33 = i57;
        }
        Unsafe unsafe = q;
        Object[] objArrB = c1033x4.b();
        Class<?> cls = c1033x4.zza().getClass();
        int[] iArr3 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 + iCharAt3];
        int i60 = i3 + iCharAt4;
        int i61 = i60;
        int i62 = iCharAt4;
        int i63 = 0;
        int i64 = 0;
        while (i33 < length) {
            int i65 = i33 + 1;
            int iCharAt10 = strA.charAt(i33);
            if (iCharAt10 >= c) {
                int i66 = iCharAt10 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i30 = i67 + 1;
                    cCharAt12 = strA.charAt(i67);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i66 |= (cCharAt12 & 8191) << i68;
                    i68 += 13;
                    i67 = i30;
                }
                iCharAt10 = i66 | (cCharAt12 << i68);
                i17 = i30;
            } else {
                i17 = i65;
            }
            int i69 = i17 + 1;
            int iCharAt11 = strA.charAt(i17);
            if (iCharAt11 >= c) {
                int i70 = iCharAt11 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i29 = i71 + 1;
                    cCharAt11 = strA.charAt(i71);
                    i18 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i70 |= (cCharAt11 & 8191) << i72;
                    i72 += 13;
                    i71 = i29;
                    length = i18;
                }
                iCharAt11 = i70 | (cCharAt11 << i72);
                i19 = i29;
            } else {
                i18 = length;
                i19 = i69;
            }
            int i73 = iCharAt11 & 255;
            int[] iArr4 = iArr3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i64] = i63;
                i64++;
            }
            if (i73 >= 51) {
                int i74 = i19 + 1;
                int iCharAt12 = strA.charAt(i19);
                if (iCharAt12 >= 55296) {
                    int i75 = iCharAt12 & 8191;
                    int i76 = i74;
                    int i77 = 13;
                    while (true) {
                        i27 = i76 + 1;
                        cCharAt10 = strA.charAt(i76);
                        i28 = i75;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i75 = i28 | ((cCharAt10 & 8191) << i77);
                        i77 += 13;
                        i76 = i27;
                    }
                    iCharAt12 = i28 | (cCharAt10 << i77);
                    i23 = i27;
                } else {
                    i23 = i74;
                }
                int i78 = iCharAt12;
                int i79 = i73 - 51;
                int i80 = i23;
                if (i79 == 9 || i79 == 17) {
                    int i81 = i63 / 3;
                    i24 = i2 + 1;
                    objArr[i81 + i81 + 1] = objArrB[i2];
                } else {
                    if (i79 == 12 && !z) {
                        int i82 = i63 / 3;
                        i24 = i2 + 1;
                        objArr[i82 + i82 + 1] = objArrB[i2];
                    }
                    i25 = i78 + i78;
                    obj = objArrB[i25];
                    if (obj instanceof Field) {
                        fieldP2 = (Field) obj;
                    } else {
                        fieldP2 = p(cls, (String) obj);
                        objArrB[i25] = fieldP2;
                    }
                    int iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP2);
                    i26 = i25 + 1;
                    obj2 = objArrB[i26];
                    if (obj2 instanceof Field) {
                        fieldP3 = (Field) obj2;
                    } else {
                        fieldP3 = p(cls, (String) obj2);
                        objArrB[i26] = fieldP3;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP3);
                    i21 = iObjectFieldOffset2;
                    strA = strA;
                    i33 = i80;
                    i20 = 0;
                }
                i2 = i24;
                i25 = i78 + i78;
                obj = objArrB[i25];
                if (obj instanceof Field) {
                    fieldP2 = (Field) obj;
                } else {
                    fieldP2 = p(cls, (String) obj);
                    objArrB[i25] = fieldP2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldP2);
                i26 = i25 + 1;
                obj2 = objArrB[i26];
                if (obj2 instanceof Field) {
                    fieldP3 = (Field) obj2;
                } else {
                    fieldP3 = p(cls, (String) obj2);
                    objArrB[i26] = fieldP3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP3);
                i21 = iObjectFieldOffset3;
                strA = strA;
                i33 = i80;
                i20 = 0;
            } else {
                int i83 = i2 + 1;
                Field fieldP4 = p(cls, (String) objArrB[i2]);
                if (i73 == 9 || i73 == 17) {
                    int i84 = i63 / 3;
                    objArr[i84 + i84 + 1] = fieldP4.getType();
                } else {
                    if (i73 == 27 || i73 == 49) {
                        int i85 = i63 / 3;
                        i2 += 2;
                        objArr[i85 + i85 + 1] = objArrB[i83];
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        if (!z) {
                            int i86 = i63 / 3;
                            i2 += 2;
                            objArr[i86 + i86 + 1] = objArrB[i83];
                        }
                    } else if (i73 == 50) {
                        int i87 = i62 + 1;
                        iArr[i62] = i63;
                        int i88 = i63 / 3;
                        int i89 = i88 + i88;
                        int i90 = i2 + 2;
                        objArr[i89] = objArrB[i83];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr[i89 + 1] = objArrB[i90];
                            i2 += 3;
                        } else {
                            i2 = i90;
                        }
                        i62 = i87;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldP4);
                    iObjectFieldOffset = 1048575;
                    if ((iCharAt11 & 4096) == 4096 || i73 > 17) {
                        i33 = i19;
                        i20 = 0;
                    } else {
                        int i91 = i19 + 1;
                        int iCharAt13 = strA.charAt(i19);
                        if (iCharAt13 >= 55296) {
                            int i92 = iCharAt13 & 8191;
                            int i93 = 13;
                            while (true) {
                                i22 = i91 + 1;
                                cCharAt9 = strA.charAt(i91);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i92 |= (cCharAt9 & 8191) << i93;
                                i93 += 13;
                                i91 = i22;
                            }
                            iCharAt13 = i92 | (cCharAt9 << i93);
                        } else {
                            i22 = i91;
                        }
                        int i94 = i4 + i4 + (iCharAt13 / 32);
                        Object obj3 = objArrB[i94];
                        if (obj3 instanceof Field) {
                            fieldP = (Field) obj3;
                        } else {
                            fieldP = p(cls, (String) obj3);
                            objArrB[i94] = fieldP;
                        }
                        i20 = iCharAt13 % 32;
                        int i95 = i22;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP);
                        i33 = i95;
                    }
                    if (i73 < 18 && i73 <= 49) {
                        iArr[i61] = iObjectFieldOffset4;
                        i61++;
                    }
                    i21 = iObjectFieldOffset4;
                }
                i2 = i83;
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldP4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 4096) {
                    i33 = i19;
                    i20 = 0;
                } else {
                    i33 = i19;
                    i20 = 0;
                }
                if (i73 < 18) {
                }
                i21 = iObjectFieldOffset5;
            }
            int i96 = i63 + 1;
            iArr4[i63] = iCharAt10;
            int i97 = i63 + 2;
            int i98 = i20;
            iArr4[i96] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i73 << 20) | i21;
            i63 += 3;
            iArr4[i97] = (i98 << 20) | iObjectFieldOffset;
            iArr3 = iArr4;
            length = i18;
            strA = strA;
            c = 55296;
        }
        return new C0985q4(iArr3, objArr, iCharAt, iCharAt2, c1033x4.zza(), z, false, iArr, iCharAt4, i60, c0998s4, abstractC0861a4, p4, abstractC1025w3, c0925i4, null);
    }

    private static double H(Object obj, long j) {
        return ((Double) Z4.k(obj, j)).doubleValue();
    }

    private static float I(Object obj, long j) {
        return ((Float) Z4.k(obj, j)).floatValue();
    }

    private final int J(Object obj) {
        int i;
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
        int i2;
        Unsafe unsafe = q;
        int i3 = 0;
        int i4 = 0;
        int i9 = 1048575;
        for (int i10 = 0; i10 < this.a.length; i10 += 3) {
            int iK = k(i10);
            int[] iArr = this.a;
            int i11 = iArr[i10];
            int iJ = j(iK);
            if (iJ <= 17) {
                int i12 = iArr[i10 + 2];
                int i13 = i12 & 1048575;
                i = 1 << (i12 >>> 20);
                if (i13 != i9) {
                    i4 = unsafe.getInt(obj, i13);
                    i9 = i13;
                }
            } else {
                i = 0;
            }
            long j = iK & 1048575;
            switch (iJ) {
                case 0:
                    if ((i4 & i) != 0) {
                        iA = AbstractC0984q3.a(i11 << 3);
                        iQ = iA + 8;
                        i3 += iQ;
                    }
                    break;
                case 1:
                    if ((i4 & i) != 0) {
                        iA2 = AbstractC0984q3.a(i11 << 3);
                        iQ = iA2 + 4;
                        i3 += iQ;
                    }
                    break;
                case 2:
                    if ((i4 & i) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        iA3 = AbstractC0984q3.a(i11 << 3);
                        iB = AbstractC0984q3.b(j2);
                        i3 += iA3 + iB;
                    }
                    break;
                case 3:
                    if ((i4 & i) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        iA3 = AbstractC0984q3.a(i11 << 3);
                        iB = AbstractC0984q3.b(j3);
                        i3 += iA3 + iB;
                    }
                    break;
                case 4:
                    if ((i4 & i) != 0) {
                        int i14 = unsafe.getInt(obj, j);
                        iA4 = AbstractC0984q3.a(i11 << 3);
                        iZ = AbstractC0984q3.z(i14);
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 5:
                    if ((i4 & i) != 0) {
                        iA = AbstractC0984q3.a(i11 << 3);
                        iQ = iA + 8;
                        i3 += iQ;
                    }
                    break;
                case 6:
                    if ((i4 & i) != 0) {
                        iA2 = AbstractC0984q3.a(i11 << 3);
                        iQ = iA2 + 4;
                        i3 += iQ;
                    }
                    break;
                case 7:
                    if ((i4 & i) != 0) {
                        iA5 = AbstractC0984q3.a(i11 << 3);
                        iQ = iA5 + 1;
                        i3 += iQ;
                    }
                    break;
                case 8:
                    if ((i4 & i) != 0) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof AbstractC0932j3) {
                            iA6 = AbstractC0984q3.a(i11 << 3);
                            iG = ((AbstractC0932j3) object).g();
                            iA7 = AbstractC0984q3.a(iG);
                            i2 = iA6 + iA7 + iG;
                            i3 += i2;
                        } else {
                            iA4 = AbstractC0984q3.a(i11 << 3);
                            iZ = AbstractC0984q3.C((String) object);
                            i2 = iA4 + iZ;
                            i3 += i2;
                        }
                    }
                    break;
                case 9:
                    if ((i4 & i) != 0) {
                        iQ = A4.Q(i11, unsafe.getObject(obj, j), n(i10));
                        i3 += iQ;
                    }
                    break;
                case 10:
                    if ((i4 & i) != 0) {
                        AbstractC0932j3 abstractC0932j3 = (AbstractC0932j3) unsafe.getObject(obj, j);
                        iA6 = AbstractC0984q3.a(i11 << 3);
                        iG = abstractC0932j3.g();
                        iA7 = AbstractC0984q3.a(iG);
                        i2 = iA6 + iA7 + iG;
                        i3 += i2;
                    }
                    break;
                case 11:
                    if ((i4 & i) != 0) {
                        int i15 = unsafe.getInt(obj, j);
                        iA4 = AbstractC0984q3.a(i11 << 3);
                        iZ = AbstractC0984q3.a(i15);
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 12:
                    if ((i4 & i) != 0) {
                        int i16 = unsafe.getInt(obj, j);
                        iA4 = AbstractC0984q3.a(i11 << 3);
                        iZ = AbstractC0984q3.z(i16);
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 13:
                    if ((i4 & i) != 0) {
                        iA2 = AbstractC0984q3.a(i11 << 3);
                        iQ = iA2 + 4;
                        i3 += iQ;
                    }
                    break;
                case 14:
                    if ((i4 & i) != 0) {
                        iA = AbstractC0984q3.a(i11 << 3);
                        iQ = iA + 8;
                        i3 += iQ;
                    }
                    break;
                case 15:
                    if ((i4 & i) != 0) {
                        int i17 = unsafe.getInt(obj, j);
                        iA4 = AbstractC0984q3.a(i11 << 3);
                        iZ = AbstractC0984q3.a((i17 >> 31) ^ (i17 + i17));
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 16:
                    if ((i & i4) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        iA4 = AbstractC0984q3.a(i11 << 3);
                        iZ = AbstractC0984q3.b((j4 >> 63) ^ (j4 + j4));
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 17:
                    if ((i4 & i) != 0) {
                        iQ = AbstractC0984q3.y(i11, (InterfaceC0964n4) unsafe.getObject(obj, j), n(i10));
                        i3 += iQ;
                    }
                    break;
                case 18:
                    iQ = A4.J(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 19:
                    iQ = A4.H(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 20:
                    iQ = A4.O(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 21:
                    iQ = A4.Z(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 22:
                    iQ = A4.M(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 23:
                    iQ = A4.J(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 24:
                    iQ = A4.H(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 25:
                    iQ = A4.A(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 26:
                    iQ = A4.W(i11, (List) unsafe.getObject(obj, j));
                    i3 += iQ;
                    break;
                case 27:
                    iQ = A4.R(i11, (List) unsafe.getObject(obj, j), n(i10));
                    i3 += iQ;
                    break;
                case 28:
                    iQ = A4.E(i11, (List) unsafe.getObject(obj, j));
                    i3 += iQ;
                    break;
                case 29:
                    iQ = A4.X(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 30:
                    iQ = A4.F(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 31:
                    iQ = A4.H(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 32:
                    iQ = A4.J(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 33:
                    iQ = A4.S(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 34:
                    iQ = A4.U(i11, (List) unsafe.getObject(obj, j), false);
                    i3 += iQ;
                    break;
                case 35:
                    iZ = A4.K((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 36:
                    iZ = A4.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 37:
                    iZ = A4.P((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 38:
                    iZ = A4.a0((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 39:
                    iZ = A4.N((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 40:
                    iZ = A4.K((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 41:
                    iZ = A4.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 42:
                    iZ = A4.D((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 43:
                    iZ = A4.Y((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 44:
                    iZ = A4.G((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 45:
                    iZ = A4.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 46:
                    iZ = A4.K((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 47:
                    iZ = A4.T((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 48:
                    iZ = A4.V((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i11);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 49:
                    iQ = A4.L(i11, (List) unsafe.getObject(obj, j), n(i10));
                    i3 += iQ;
                    break;
                case 50:
                    C0925i4.a(i11, unsafe.getObject(obj, j), o(i10));
                    break;
                case 51:
                    if (A(obj, i11, i10)) {
                        iA = AbstractC0984q3.a(i11 << 3);
                        iQ = iA + 8;
                        i3 += iQ;
                    }
                    break;
                case 52:
                    if (A(obj, i11, i10)) {
                        iA2 = AbstractC0984q3.a(i11 << 3);
                        iQ = iA2 + 4;
                        i3 += iQ;
                    }
                    break;
                case 53:
                    if (A(obj, i11, i10)) {
                        long jL = l(obj, j);
                        iA3 = AbstractC0984q3.a(i11 << 3);
                        iB = AbstractC0984q3.b(jL);
                        i3 += iA3 + iB;
                    }
                    break;
                case 54:
                    if (A(obj, i11, i10)) {
                        long jL2 = l(obj, j);
                        iA3 = AbstractC0984q3.a(i11 << 3);
                        iB = AbstractC0984q3.b(jL2);
                        i3 += iA3 + iB;
                    }
                    break;
                case 55:
                    if (A(obj, i11, i10)) {
                        int iL = L(obj, j);
                        iA4 = AbstractC0984q3.a(i11 << 3);
                        iZ = AbstractC0984q3.z(iL);
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 56:
                    if (A(obj, i11, i10)) {
                        iA = AbstractC0984q3.a(i11 << 3);
                        iQ = iA + 8;
                        i3 += iQ;
                    }
                    break;
                case 57:
                    if (A(obj, i11, i10)) {
                        iA2 = AbstractC0984q3.a(i11 << 3);
                        iQ = iA2 + 4;
                        i3 += iQ;
                    }
                    break;
                case 58:
                    if (A(obj, i11, i10)) {
                        iA5 = AbstractC0984q3.a(i11 << 3);
                        iQ = iA5 + 1;
                        i3 += iQ;
                    }
                    break;
                case 59:
                    if (A(obj, i11, i10)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof AbstractC0932j3) {
                            iA6 = AbstractC0984q3.a(i11 << 3);
                            iG = ((AbstractC0932j3) object2).g();
                            iA7 = AbstractC0984q3.a(iG);
                            i2 = iA6 + iA7 + iG;
                            i3 += i2;
                        } else {
                            iA4 = AbstractC0984q3.a(i11 << 3);
                            iZ = AbstractC0984q3.C((String) object2);
                            i2 = iA4 + iZ;
                            i3 += i2;
                        }
                    }
                    break;
                case 60:
                    if (A(obj, i11, i10)) {
                        iQ = A4.Q(i11, unsafe.getObject(obj, j), n(i10));
                        i3 += iQ;
                    }
                    break;
                case 61:
                    if (A(obj, i11, i10)) {
                        AbstractC0932j3 abstractC0932j4 = (AbstractC0932j3) unsafe.getObject(obj, j);
                        iA6 = AbstractC0984q3.a(i11 << 3);
                        iG = abstractC0932j4.g();
                        iA7 = AbstractC0984q3.a(iG);
                        i2 = iA6 + iA7 + iG;
                        i3 += i2;
                    }
                    break;
                case 62:
                    if (A(obj, i11, i10)) {
                        int iL2 = L(obj, j);
                        iA4 = AbstractC0984q3.a(i11 << 3);
                        iZ = AbstractC0984q3.a(iL2);
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 63:
                    if (A(obj, i11, i10)) {
                        int iL3 = L(obj, j);
                        iA4 = AbstractC0984q3.a(i11 << 3);
                        iZ = AbstractC0984q3.z(iL3);
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 64:
                    if (A(obj, i11, i10)) {
                        iA2 = AbstractC0984q3.a(i11 << 3);
                        iQ = iA2 + 4;
                        i3 += iQ;
                    }
                    break;
                case 65:
                    if (A(obj, i11, i10)) {
                        iA = AbstractC0984q3.a(i11 << 3);
                        iQ = iA + 8;
                        i3 += iQ;
                    }
                    break;
                case 66:
                    if (A(obj, i11, i10)) {
                        int iL4 = L(obj, j);
                        iA4 = AbstractC0984q3.a(i11 << 3);
                        iZ = AbstractC0984q3.a((iL4 >> 31) ^ (iL4 + iL4));
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 67:
                    if (A(obj, i11, i10)) {
                        long jL3 = l(obj, j);
                        iA4 = AbstractC0984q3.a(i11 << 3);
                        iZ = AbstractC0984q3.b((jL3 >> 63) ^ (jL3 + jL3));
                        i2 = iA4 + iZ;
                        i3 += i2;
                    }
                    break;
                case 68:
                    if (A(obj, i11, i10)) {
                        iQ = AbstractC0984q3.y(i11, (InterfaceC0964n4) unsafe.getObject(obj, j), n(i10));
                        i3 += iQ;
                    }
                    break;
            }
        }
        P4 p4 = this.l;
        int iA9 = i3 + p4.a(p4.c(obj));
        if (!this.f) {
            return iA9;
        }
        this.m.a(obj);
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
        int i;
        Unsafe unsafe = q;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.length; i3 += 3) {
            int iK = k(i3);
            int iJ = j(iK);
            int i4 = this.a[i3];
            long j = iK & 1048575;
            if (iJ >= B3.X.zza() && iJ <= B3.s0.zza()) {
                int i9 = this.a[i3 + 2];
            }
            switch (iJ) {
                case 0:
                    if (x(obj, i3)) {
                        iA = AbstractC0984q3.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 1:
                    if (x(obj, i3)) {
                        iA2 = AbstractC0984q3.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 2:
                    if (x(obj, i3)) {
                        long jI = Z4.i(obj, j);
                        iA3 = AbstractC0984q3.a(i4 << 3);
                        iB = AbstractC0984q3.b(jI);
                        i2 += iA3 + iB;
                    }
                    break;
                case 3:
                    if (x(obj, i3)) {
                        long jI2 = Z4.i(obj, j);
                        iA3 = AbstractC0984q3.a(i4 << 3);
                        iB = AbstractC0984q3.b(jI2);
                        i2 += iA3 + iB;
                    }
                    break;
                case 4:
                    if (x(obj, i3)) {
                        int iH = Z4.h(obj, j);
                        iA4 = AbstractC0984q3.a(i4 << 3);
                        iZ = AbstractC0984q3.z(iH);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 5:
                    if (x(obj, i3)) {
                        iA = AbstractC0984q3.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 6:
                    if (x(obj, i3)) {
                        iA2 = AbstractC0984q3.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 7:
                    if (x(obj, i3)) {
                        iA5 = AbstractC0984q3.a(i4 << 3);
                        iQ = iA5 + 1;
                        i2 += iQ;
                    }
                    break;
                case 8:
                    if (x(obj, i3)) {
                        Object objK = Z4.k(obj, j);
                        if (objK instanceof AbstractC0932j3) {
                            iA6 = AbstractC0984q3.a(i4 << 3);
                            iG = ((AbstractC0932j3) objK).g();
                            iA7 = AbstractC0984q3.a(iG);
                            i = iA6 + iA7 + iG;
                            i2 += i;
                        } else {
                            iA4 = AbstractC0984q3.a(i4 << 3);
                            iZ = AbstractC0984q3.C((String) objK);
                            i = iA4 + iZ;
                            i2 += i;
                        }
                    }
                    break;
                case 9:
                    if (x(obj, i3)) {
                        iQ = A4.Q(i4, Z4.k(obj, j), n(i3));
                        i2 += iQ;
                    }
                    break;
                case 10:
                    if (x(obj, i3)) {
                        AbstractC0932j3 abstractC0932j3 = (AbstractC0932j3) Z4.k(obj, j);
                        iA6 = AbstractC0984q3.a(i4 << 3);
                        iG = abstractC0932j3.g();
                        iA7 = AbstractC0984q3.a(iG);
                        i = iA6 + iA7 + iG;
                        i2 += i;
                    }
                    break;
                case 11:
                    if (x(obj, i3)) {
                        int iH2 = Z4.h(obj, j);
                        iA4 = AbstractC0984q3.a(i4 << 3);
                        iZ = AbstractC0984q3.a(iH2);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 12:
                    if (x(obj, i3)) {
                        int iH3 = Z4.h(obj, j);
                        iA4 = AbstractC0984q3.a(i4 << 3);
                        iZ = AbstractC0984q3.z(iH3);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 13:
                    if (x(obj, i3)) {
                        iA2 = AbstractC0984q3.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 14:
                    if (x(obj, i3)) {
                        iA = AbstractC0984q3.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 15:
                    if (x(obj, i3)) {
                        int iH4 = Z4.h(obj, j);
                        iA4 = AbstractC0984q3.a(i4 << 3);
                        iZ = AbstractC0984q3.a((iH4 >> 31) ^ (iH4 + iH4));
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 16:
                    if (x(obj, i3)) {
                        long jI3 = Z4.i(obj, j);
                        iA4 = AbstractC0984q3.a(i4 << 3);
                        iZ = AbstractC0984q3.b((jI3 >> 63) ^ (jI3 + jI3));
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 17:
                    if (x(obj, i3)) {
                        iQ = AbstractC0984q3.y(i4, (InterfaceC0964n4) Z4.k(obj, j), n(i3));
                        i2 += iQ;
                    }
                    break;
                case 18:
                    iQ = A4.J(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 19:
                    iQ = A4.H(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 20:
                    iQ = A4.O(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 21:
                    iQ = A4.Z(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 22:
                    iQ = A4.M(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 23:
                    iQ = A4.J(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 24:
                    iQ = A4.H(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 25:
                    iQ = A4.A(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 26:
                    iQ = A4.W(i4, (List) Z4.k(obj, j));
                    i2 += iQ;
                    break;
                case 27:
                    iQ = A4.R(i4, (List) Z4.k(obj, j), n(i3));
                    i2 += iQ;
                    break;
                case 28:
                    iQ = A4.E(i4, (List) Z4.k(obj, j));
                    i2 += iQ;
                    break;
                case 29:
                    iQ = A4.X(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 30:
                    iQ = A4.F(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 31:
                    iQ = A4.H(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 32:
                    iQ = A4.J(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 33:
                    iQ = A4.S(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 34:
                    iQ = A4.U(i4, (List) Z4.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 35:
                    iZ = A4.K((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 36:
                    iZ = A4.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 37:
                    iZ = A4.P((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 38:
                    iZ = A4.a0((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 39:
                    iZ = A4.N((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 40:
                    iZ = A4.K((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 41:
                    iZ = A4.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 42:
                    iZ = A4.D((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 43:
                    iZ = A4.Y((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 44:
                    iZ = A4.G((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 45:
                    iZ = A4.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 46:
                    iZ = A4.K((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 47:
                    iZ = A4.T((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 48:
                    iZ = A4.V((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = AbstractC0984q3.D(i4);
                        iA8 = AbstractC0984q3.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 49:
                    iQ = A4.L(i4, (List) Z4.k(obj, j), n(i3));
                    i2 += iQ;
                    break;
                case 50:
                    C0925i4.a(i4, Z4.k(obj, j), o(i3));
                    break;
                case 51:
                    if (A(obj, i4, i3)) {
                        iA = AbstractC0984q3.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 52:
                    if (A(obj, i4, i3)) {
                        iA2 = AbstractC0984q3.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 53:
                    if (A(obj, i4, i3)) {
                        long jL = l(obj, j);
                        iA3 = AbstractC0984q3.a(i4 << 3);
                        iB = AbstractC0984q3.b(jL);
                        i2 += iA3 + iB;
                    }
                    break;
                case 54:
                    if (A(obj, i4, i3)) {
                        long jL2 = l(obj, j);
                        iA3 = AbstractC0984q3.a(i4 << 3);
                        iB = AbstractC0984q3.b(jL2);
                        i2 += iA3 + iB;
                    }
                    break;
                case 55:
                    if (A(obj, i4, i3)) {
                        int iL = L(obj, j);
                        iA4 = AbstractC0984q3.a(i4 << 3);
                        iZ = AbstractC0984q3.z(iL);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 56:
                    if (A(obj, i4, i3)) {
                        iA = AbstractC0984q3.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 57:
                    if (A(obj, i4, i3)) {
                        iA2 = AbstractC0984q3.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 58:
                    if (A(obj, i4, i3)) {
                        iA5 = AbstractC0984q3.a(i4 << 3);
                        iQ = iA5 + 1;
                        i2 += iQ;
                    }
                    break;
                case 59:
                    if (A(obj, i4, i3)) {
                        Object objK2 = Z4.k(obj, j);
                        if (objK2 instanceof AbstractC0932j3) {
                            iA6 = AbstractC0984q3.a(i4 << 3);
                            iG = ((AbstractC0932j3) objK2).g();
                            iA7 = AbstractC0984q3.a(iG);
                            i = iA6 + iA7 + iG;
                            i2 += i;
                        } else {
                            iA4 = AbstractC0984q3.a(i4 << 3);
                            iZ = AbstractC0984q3.C((String) objK2);
                            i = iA4 + iZ;
                            i2 += i;
                        }
                    }
                    break;
                case 60:
                    if (A(obj, i4, i3)) {
                        iQ = A4.Q(i4, Z4.k(obj, j), n(i3));
                        i2 += iQ;
                    }
                    break;
                case 61:
                    if (A(obj, i4, i3)) {
                        AbstractC0932j3 abstractC0932j4 = (AbstractC0932j3) Z4.k(obj, j);
                        iA6 = AbstractC0984q3.a(i4 << 3);
                        iG = abstractC0932j4.g();
                        iA7 = AbstractC0984q3.a(iG);
                        i = iA6 + iA7 + iG;
                        i2 += i;
                    }
                    break;
                case 62:
                    if (A(obj, i4, i3)) {
                        int iL2 = L(obj, j);
                        iA4 = AbstractC0984q3.a(i4 << 3);
                        iZ = AbstractC0984q3.a(iL2);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 63:
                    if (A(obj, i4, i3)) {
                        int iL3 = L(obj, j);
                        iA4 = AbstractC0984q3.a(i4 << 3);
                        iZ = AbstractC0984q3.z(iL3);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 64:
                    if (A(obj, i4, i3)) {
                        iA2 = AbstractC0984q3.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 65:
                    if (A(obj, i4, i3)) {
                        iA = AbstractC0984q3.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 66:
                    if (A(obj, i4, i3)) {
                        int iL4 = L(obj, j);
                        iA4 = AbstractC0984q3.a(i4 << 3);
                        iZ = AbstractC0984q3.a((iL4 >> 31) ^ (iL4 + iL4));
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 67:
                    if (A(obj, i4, i3)) {
                        long jL3 = l(obj, j);
                        iA4 = AbstractC0984q3.a(i4 << 3);
                        iZ = AbstractC0984q3.b((jL3 >> 63) ^ (jL3 + jL3));
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 68:
                    if (A(obj, i4, i3)) {
                        iQ = AbstractC0984q3.y(i4, (InterfaceC0964n4) Z4.k(obj, j), n(i3));
                        i2 += iQ;
                    }
                    break;
            }
        }
        P4 p4 = this.l;
        return i2 + p4.a(p4.c(obj));
    }

    private static int L(Object obj, long j) {
        return ((Integer) Z4.k(obj, j)).intValue();
    }

    private final int M(Object obj, byte[] bArr, int i, int i2, int i3, long j, V2 v2) throws IOException {
        Unsafe unsafe = q;
        Object objO = o(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((C0917h4) object).g()) {
            C0917h4 c0917h4D = C0917h4.b().d();
            C0925i4.b(c0917h4D, object);
            unsafe.putObject(obj, j, c0917h4D);
        }
        throw null;
    }

    private final int N(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i9, int i10, int i11, long j, int i12, V2 v2) throws IOException {
        Object object;
        Unsafe unsafe = q;
        long j2 = this.a[i12 + 2] & 1048575;
        switch (i11) {
            case 51:
                if (i9 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(W2.n(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 52:
                if (i9 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(W2.b(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i9 != 0) {
                    return i;
                }
                int iM = W2.m(bArr, i, v2);
                unsafe.putObject(obj, j, Long.valueOf(v2.b));
                unsafe.putInt(obj, j2, i4);
                return iM;
            case 55:
            case 62:
                if (i9 != 0) {
                    return i;
                }
                int iJ = W2.j(bArr, i, v2);
                unsafe.putObject(obj, j, Integer.valueOf(v2.a));
                unsafe.putInt(obj, j2, i4);
                return iJ;
            case 56:
            case 65:
                if (i9 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(W2.n(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 57:
            case 64:
                if (i9 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(W2.b(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 58:
                if (i9 != 0) {
                    return i;
                }
                int iM2 = W2.m(bArr, i, v2);
                unsafe.putObject(obj, j, Boolean.valueOf(v2.b != 0));
                unsafe.putInt(obj, j2, i4);
                return iM2;
            case 59:
                if (i9 != 2) {
                    return i;
                }
                int iJ2 = W2.j(bArr, i, v2);
                int i13 = v2.a;
                if (i13 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i10 & 536870912) != 0 && !C0902f5.f(bArr, iJ2, iJ2 + i13)) {
                        throw zzko.c();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iJ2, i13, Q3.b));
                    iJ2 += i13;
                }
                unsafe.putInt(obj, j2, i4);
                return iJ2;
            case 60:
                if (i9 != 2) {
                    return i;
                }
                int iD = W2.d(n(i12), bArr, i, i2, v2);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                if (object == null) {
                    unsafe.putObject(obj, j, v2.c);
                } else {
                    unsafe.putObject(obj, j, Q3.g(object, v2.c));
                }
                unsafe.putInt(obj, j2, i4);
                return iD;
            case 61:
                if (i9 != 2) {
                    return i;
                }
                int iA = W2.a(bArr, i, v2);
                unsafe.putObject(obj, j, v2.c);
                unsafe.putInt(obj, j2, i4);
                return iA;
            case 63:
                if (i9 != 0) {
                    return i;
                }
                int iJ3 = W2.j(bArr, i, v2);
                int i14 = v2.a;
                M3 m3M = m(i12);
                if (m3M != null && !m3M.l(i14)) {
                    E(obj).h(i3, Long.valueOf(i14));
                    return iJ3;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i14));
                unsafe.putInt(obj, j2, i4);
                return iJ3;
            case 66:
                if (i9 != 0) {
                    return i;
                }
                int iJ4 = W2.j(bArr, i, v2);
                unsafe.putObject(obj, j, Integer.valueOf(C0963n3.a(v2.a)));
                unsafe.putInt(obj, j2, i4);
                return iJ4;
            case 67:
                if (i9 != 0) {
                    return i;
                }
                int iM3 = W2.m(bArr, i, v2);
                unsafe.putObject(obj, j, Long.valueOf(C0963n3.b(v2.b)));
                unsafe.putInt(obj, j2, i4);
                return iM3;
            case 68:
                if (i9 == 3) {
                    int iC = W2.c(n(i12), bArr, i, i2, (i3 & (-8)) | 4, v2);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j, v2.c);
                    } else {
                        unsafe.putObject(obj, j, Q3.g(object, v2.c));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return iC;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x0080. Please report as an issue. */
    private final int O(Object obj, byte[] bArr, int i, int i2, V2 v2) throws IOException {
        Unsafe unsafe;
        int i3;
        int i4;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        this = this;
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i17 = i2;
        v2 = v2;
        Unsafe unsafe2 = q;
        int i18 = -1;
        int iM = i;
        int i19 = -1;
        int i20 = 0;
        int i21 = 0;
        int i22 = 1048575;
        while (iM < i17) {
            int iK = iM + 1;
            int i23 = bArr2[iM];
            if (i23 < 0) {
                iK = W2.k(i23, bArr2, iK, v2);
                i23 = v2.a;
            }
            int i24 = iK;
            int i25 = i23 >>> 3;
            int i26 = i23 & 7;
            int iR = i25 > i19 ? this.R(i25, i20 / 3) : this.Q(i25);
            if (iR == i18) {
                unsafe = unsafe2;
                i3 = i23;
                i4 = i18;
                i9 = i25;
                i10 = 0;
                obj = obj2;
            } else {
                int[] iArr = this.a;
                int i27 = iArr[iR + 1];
                int iJ = j(i27);
                int i28 = i23;
                int i29 = iR;
                long j = i27 & 1048575;
                if (iJ <= 17) {
                    int i30 = iArr[i29 + 2];
                    int i31 = 1 << (i30 >>> 20);
                    int i32 = i30 & 1048575;
                    if (i32 != i22) {
                        int i33 = 1048575;
                        if (i22 != 1048575) {
                            unsafe2.putInt(obj2, i22, i21);
                            i33 = 1048575;
                        }
                        if (i32 != i33) {
                            i21 = unsafe2.getInt(obj2, i32);
                        }
                        i22 = i32;
                    }
                    switch (iJ) {
                        case 0:
                            i16 = i29;
                            if (i26 != 1) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i9 = i25;
                                i10 = i16;
                                i4 = -1;
                                i3 = i28 == true ? 1 : 0;
                            } else {
                                Z4.t(obj2, j, Double.longBitsToDouble(W2.n(bArr2, i24)));
                                iM = i24 + 8;
                                i21 |= i31;
                                i17 = i2;
                                i19 = i25;
                                i20 = i16;
                                i18 = -1;
                            }
                            break;
                        case 1:
                            i16 = i29;
                            if (i26 != 5) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i9 = i25;
                                i10 = i16;
                                i4 = -1;
                                i3 = i28 == true ? 1 : 0;
                            } else {
                                Z4.u(obj2, j, Float.intBitsToFloat(W2.b(bArr2, i24)));
                                iM = i24 + 4;
                                i21 |= i31;
                                i17 = i2;
                                i19 = i25;
                                i20 = i16;
                                i18 = -1;
                            }
                            break;
                        case 2:
                        case 3:
                            i16 = i29;
                            if (i26 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i9 = i25;
                                i10 = i16;
                                i4 = -1;
                                i3 = i28 == true ? 1 : 0;
                            } else {
                                int iM2 = W2.m(bArr2, i24, v2);
                                Unsafe unsafe3 = unsafe2;
                                Object obj3 = obj2;
                                unsafe3.putLong(obj3, j, v2.b);
                                unsafe2 = unsafe3;
                                obj2 = obj3;
                                i21 |= i31;
                                iM = iM2;
                                i19 = i25;
                                i20 = i16;
                                i18 = -1;
                                i17 = i2;
                            }
                            break;
                        case 4:
                        case 11:
                            i16 = i29;
                            if (i26 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i9 = i25;
                                i10 = i16;
                                i4 = -1;
                                i3 = i28 == true ? 1 : 0;
                            } else {
                                int iJ2 = W2.j(bArr2, i24, v2);
                                unsafe2.putInt(obj2, j, v2.a);
                                i21 |= i31;
                                i17 = i2;
                                iM = iJ2;
                                i19 = i25;
                                i20 = i16;
                                i18 = -1;
                            }
                            break;
                        case 5:
                        case 14:
                            i16 = i29;
                            if (i26 != 1) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i9 = i25;
                                i10 = i16;
                                i4 = -1;
                                i3 = i28 == true ? 1 : 0;
                            } else {
                                Unsafe unsafe4 = unsafe2;
                                Object obj4 = obj2;
                                unsafe4.putLong(obj4, j, W2.n(bArr2, i24));
                                unsafe2 = unsafe4;
                                obj2 = obj4;
                                iM = i24 + 8;
                                i21 |= i31;
                                i17 = i2;
                                i19 = i25;
                                i20 = i16;
                                i18 = -1;
                            }
                            break;
                        case 6:
                        case 13:
                            i16 = i29;
                            if (i26 != 5) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i9 = i25;
                                i10 = i16;
                                i4 = -1;
                                i3 = i28 == true ? 1 : 0;
                            } else {
                                unsafe2.putInt(obj2, j, W2.b(bArr2, i24));
                                iM = i24 + 4;
                                i21 |= i31;
                                i17 = i2;
                                i19 = i25;
                                i20 = i16;
                                i18 = -1;
                            }
                            break;
                        case 7:
                            i16 = i29;
                            if (i26 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i9 = i25;
                                i10 = i16;
                                i4 = -1;
                                i3 = i28 == true ? 1 : 0;
                            } else {
                                iM = W2.m(bArr2, i24, v2);
                                Z4.r(obj2, j, v2.b != 0);
                                i21 |= i31;
                                i17 = i2;
                                i19 = i25;
                                i20 = i16;
                                i18 = -1;
                            }
                            break;
                        case 8:
                            i16 = i29;
                            if (i26 != 2) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i9 = i25;
                                i10 = i16;
                                i4 = -1;
                                i3 = i28 == true ? 1 : 0;
                            } else {
                                iM = (536870912 & i27) == 0 ? W2.g(bArr2, i24, v2) : W2.h(bArr2, i24, v2);
                                unsafe2.putObject(obj2, j, v2.c);
                                i21 |= i31;
                                i19 = i25;
                                i20 = i16;
                                i18 = -1;
                            }
                            break;
                        case 9:
                            i16 = i29;
                            if (i26 != 2) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i9 = i25;
                                i10 = i16;
                                i4 = -1;
                                i3 = i28 == true ? 1 : 0;
                            } else {
                                iM = W2.d(this.n(i16), bArr2, i24, i17, v2);
                                Object object = unsafe2.getObject(obj2, j);
                                if (object == null) {
                                    unsafe2.putObject(obj2, j, v2.c);
                                } else {
                                    unsafe2.putObject(obj2, j, Q3.g(object, v2.c));
                                }
                                i21 |= i31;
                                i19 = i25;
                                i20 = i16;
                                i18 = -1;
                            }
                            break;
                        case 10:
                            i16 = i29;
                            if (i26 != 2) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i9 = i25;
                                i10 = i16;
                                i4 = -1;
                                i3 = i28 == true ? 1 : 0;
                            } else {
                                iM = W2.a(bArr2, i24, v2);
                                unsafe2.putObject(obj2, j, v2.c);
                                i21 |= i31;
                                i19 = i25;
                                i20 = i16;
                                i18 = -1;
                            }
                            break;
                        case 12:
                            i16 = i29;
                            if (i26 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i9 = i25;
                                i10 = i16;
                                i4 = -1;
                                i3 = i28 == true ? 1 : 0;
                            } else {
                                iM = W2.j(bArr2, i24, v2);
                                unsafe2.putInt(obj2, j, v2.a);
                                i21 |= i31;
                                i19 = i25;
                                i20 = i16;
                                i18 = -1;
                            }
                            break;
                        case 15:
                            i16 = i29;
                            if (i26 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i9 = i25;
                                i10 = i16;
                                i4 = -1;
                                i3 = i28 == true ? 1 : 0;
                            } else {
                                iM = W2.j(bArr2, i24, v2);
                                unsafe2.putInt(obj2, j, C0963n3.a(v2.a));
                                i21 |= i31;
                                i19 = i25;
                                i20 = i16;
                                i18 = -1;
                            }
                            break;
                        case 16:
                            if (i26 != 0) {
                                i16 = i29;
                                obj = obj2;
                                unsafe = unsafe2;
                                i9 = i25;
                                i10 = i16;
                                i4 = -1;
                                i3 = i28 == true ? 1 : 0;
                            } else {
                                int iM3 = W2.m(bArr2, i24, v2);
                                Unsafe unsafe5 = unsafe2;
                                Object obj5 = obj2;
                                i16 = i29;
                                unsafe5.putLong(obj5, j, C0963n3.b(v2.b));
                                unsafe2 = unsafe5;
                                obj2 = obj5;
                                i21 |= i31;
                                iM = iM3;
                                i19 = i25;
                                i20 = i16;
                                i18 = -1;
                            }
                            break;
                        default:
                            i16 = i29;
                            obj = obj2;
                            unsafe = unsafe2;
                            i9 = i25;
                            i10 = i16;
                            i4 = -1;
                            i3 = i28 == true ? 1 : 0;
                            break;
                    }
                } else {
                    i10 = i29;
                    if (iJ != 27) {
                        i11 = i24;
                        Unsafe unsafe6 = unsafe2;
                        if (iJ <= 49) {
                            i12 = i21;
                            unsafe = unsafe6;
                            i4 = -1;
                            i14 = i22;
                            int iP = this.P(obj, bArr, i11, i2, i28 == true ? 1 : 0, i25, i26, i10, i27, iJ, j, v2);
                            i13 = i28 == true ? 1 : 0;
                            i15 = i25;
                            if (iP != i11) {
                                obj2 = obj;
                                iM = iP;
                                i20 = i10;
                                i19 = i15;
                                i22 = i14;
                                i18 = i4;
                                i21 = i12;
                                unsafe2 = unsafe;
                                bArr2 = bArr;
                                i17 = i2;
                            } else {
                                i24 = iP;
                                i9 = i15;
                                i3 = i13;
                            }
                        } else {
                            i12 = i21;
                            unsafe = unsafe6;
                            i4 = -1;
                            i13 = i28 == true ? 1 : 0;
                            i14 = i22;
                            i15 = i25;
                            if (iJ == 50) {
                                if (i26 == 2) {
                                    int iM4 = M(obj, bArr, i11, i2, i10, j, v2);
                                    if (iM4 != i11) {
                                        i10 = i10;
                                        this = this;
                                        obj2 = obj;
                                        bArr2 = bArr;
                                        v2 = v2;
                                        iM = iM4;
                                        i20 = i10;
                                        i19 = i15;
                                        i22 = i14;
                                        i18 = -1;
                                        i21 = i12;
                                        unsafe2 = unsafe;
                                        i17 = i2;
                                    } else {
                                        i10 = i10;
                                        i24 = iM4;
                                    }
                                } else {
                                    i10 = i10;
                                    i24 = i11;
                                }
                                i9 = i15;
                                i3 = i13;
                            } else {
                                i9 = i15;
                                int iN = N(obj, bArr, i11, i2, i13 == true ? 1 : 0, i9, i26, i27, iJ, j, i10, v2);
                                obj = obj;
                                i3 = i13 == true ? 1 : 0;
                                if (iN != i11) {
                                    i10 = i10;
                                    i19 = i9;
                                    iM = iN;
                                    i20 = i10;
                                    obj2 = obj;
                                    i22 = i14;
                                    i18 = i4;
                                    i21 = i12;
                                    unsafe2 = unsafe;
                                    bArr2 = bArr;
                                    i17 = i2;
                                } else {
                                    i10 = i10;
                                    i24 = iN;
                                }
                            }
                        }
                    } else if (i26 == 2) {
                        P3 p3F = (P3) unsafe2.getObject(obj2, j);
                        if (!p3F.c()) {
                            int size = p3F.size();
                            p3F = p3F.f(size == 0 ? 10 : size + size);
                            unsafe2.putObject(obj2, j, p3F);
                        }
                        int iE = W2.e(this.n(i10), i28 == true ? 1 : 0, bArr2, i24, i2, p3F, v2);
                        bArr2 = bArr;
                        v2 = v2;
                        iM = iE;
                        i20 = i10;
                        unsafe2 = unsafe2;
                        i19 = i25;
                        i18 = -1;
                        obj2 = obj;
                        i17 = i2;
                    } else {
                        i11 = i24;
                        i14 = i22;
                        i12 = i21;
                        unsafe = unsafe2;
                        i15 = i25;
                        i4 = -1;
                        i13 = i28 == true ? 1 : 0;
                        i24 = i11;
                        i9 = i15;
                        i3 = i13;
                    }
                    i22 = i14;
                    i21 = i12;
                }
            }
            int i34 = W2.i(i3 == true ? 1 : 0, bArr, i24, i2, E(obj), v2);
            bArr2 = bArr;
            v2 = v2;
            i19 = i9;
            i20 = i10;
            obj2 = obj;
            i18 = i4;
            unsafe2 = unsafe;
            i17 = i2;
            iM = i34;
            this = this;
        }
        Object obj6 = obj2;
        Unsafe unsafe7 = unsafe2;
        int i35 = i17;
        int i36 = i22;
        int i37 = i21;
        if (i36 != 1048575) {
            unsafe7.putInt(obj6, i36, i37);
        }
        if (iM == i35) {
            return iM;
        }
        throw zzko.e();
    }

    private final int P(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i9, int i10, long j, int i11, long j2, V2 v2) throws IOException {
        int iL;
        Unsafe unsafe = q;
        P3 p3F = (P3) unsafe.getObject(obj, j2);
        if (!p3F.c()) {
            int size = p3F.size();
            p3F = p3F.f(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j2, p3F);
        }
        P3 p3 = p3F;
        switch (i11) {
            case 18:
            case 35:
                if (i9 == 2) {
                    C0997s3 c0997s3 = (C0997s3) p3;
                    int iJ = W2.j(bArr, i, v2);
                    int i12 = v2.a + iJ;
                    while (iJ < i12) {
                        c0997s3.d(Double.longBitsToDouble(W2.n(bArr, iJ)));
                        iJ += 8;
                    }
                    if (iJ == i12) {
                        return iJ;
                    }
                    throw zzko.f();
                }
                if (i9 == 1) {
                    C0997s3 c0997s4 = (C0997s3) p3;
                    c0997s4.d(Double.longBitsToDouble(W2.n(bArr, i)));
                    int i13 = i + 8;
                    while (i13 < i2) {
                        int iJ2 = W2.j(bArr, i13, v2);
                        if (i3 != v2.a) {
                            return i13;
                        }
                        c0997s4.d(Double.longBitsToDouble(W2.n(bArr, iJ2)));
                        i13 = iJ2 + 8;
                    }
                    return i13;
                }
                return i;
            case 19:
            case 36:
                if (i9 == 2) {
                    C3 c3 = (C3) p3;
                    int iJ3 = W2.j(bArr, i, v2);
                    int i14 = v2.a + iJ3;
                    while (iJ3 < i14) {
                        c3.d(Float.intBitsToFloat(W2.b(bArr, iJ3)));
                        iJ3 += 4;
                    }
                    if (iJ3 == i14) {
                        return iJ3;
                    }
                    throw zzko.f();
                }
                if (i9 == 5) {
                    C3 c4 = (C3) p3;
                    c4.d(Float.intBitsToFloat(W2.b(bArr, i)));
                    int i15 = i + 4;
                    while (i15 < i2) {
                        int iJ4 = W2.j(bArr, i15, v2);
                        if (i3 != v2.a) {
                            return i15;
                        }
                        c4.d(Float.intBitsToFloat(W2.b(bArr, iJ4)));
                        i15 = iJ4 + 4;
                    }
                    return i15;
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i9 == 2) {
                    C0877c4 c0877c4 = (C0877c4) p3;
                    int iJ5 = W2.j(bArr, i, v2);
                    int i16 = v2.a + iJ5;
                    while (iJ5 < i16) {
                        iJ5 = W2.m(bArr, iJ5, v2);
                        c0877c4.g(v2.b);
                    }
                    if (iJ5 == i16) {
                        return iJ5;
                    }
                    throw zzko.f();
                }
                if (i9 == 0) {
                    C0877c4 c0877c5 = (C0877c4) p3;
                    int iM = W2.m(bArr, i, v2);
                    c0877c5.g(v2.b);
                    while (iM < i2) {
                        int iJ6 = W2.j(bArr, iM, v2);
                        if (i3 != v2.a) {
                            return iM;
                        }
                        iM = W2.m(bArr, iJ6, v2);
                        c0877c5.g(v2.b);
                    }
                    return iM;
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i9 == 2) {
                    return W2.f(bArr, i, p3, v2);
                }
                if (i9 == 0) {
                    return W2.l(i3, bArr, i, i2, p3, v2);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i9 == 2) {
                    C0877c4 c0877c6 = (C0877c4) p3;
                    int iJ7 = W2.j(bArr, i, v2);
                    int i17 = v2.a + iJ7;
                    while (iJ7 < i17) {
                        c0877c6.g(W2.n(bArr, iJ7));
                        iJ7 += 8;
                    }
                    if (iJ7 == i17) {
                        return iJ7;
                    }
                    throw zzko.f();
                }
                if (i9 == 1) {
                    C0877c4 c0877c7 = (C0877c4) p3;
                    c0877c7.g(W2.n(bArr, i));
                    int i18 = i + 8;
                    while (i18 < i2) {
                        int iJ8 = W2.j(bArr, i18, v2);
                        if (i3 != v2.a) {
                            return i18;
                        }
                        c0877c7.g(W2.n(bArr, iJ8));
                        i18 = iJ8 + 8;
                    }
                    return i18;
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i9 == 2) {
                    K3 k3 = (K3) p3;
                    int iJ9 = W2.j(bArr, i, v2);
                    int i19 = v2.a + iJ9;
                    while (iJ9 < i19) {
                        k3.h(W2.b(bArr, iJ9));
                        iJ9 += 4;
                    }
                    if (iJ9 == i19) {
                        return iJ9;
                    }
                    throw zzko.f();
                }
                if (i9 == 5) {
                    K3 k4 = (K3) p3;
                    k4.h(W2.b(bArr, i));
                    int i20 = i + 4;
                    while (i20 < i2) {
                        int iJ10 = W2.j(bArr, i20, v2);
                        if (i3 != v2.a) {
                            return i20;
                        }
                        k4.h(W2.b(bArr, iJ10));
                        i20 = iJ10 + 4;
                    }
                    return i20;
                }
                return i;
            case 25:
            case 42:
                if (i9 == 2) {
                    X2 x2 = (X2) p3;
                    int iJ11 = W2.j(bArr, i, v2);
                    int i21 = v2.a + iJ11;
                    while (iJ11 < i21) {
                        iJ11 = W2.m(bArr, iJ11, v2);
                        x2.d(v2.b != 0);
                    }
                    if (iJ11 == i21) {
                        return iJ11;
                    }
                    throw zzko.f();
                }
                if (i9 == 0) {
                    X2 x3 = (X2) p3;
                    int iM2 = W2.m(bArr, i, v2);
                    x3.d(v2.b != 0);
                    while (iM2 < i2) {
                        int iJ12 = W2.j(bArr, iM2, v2);
                        if (i3 != v2.a) {
                            return iM2;
                        }
                        iM2 = W2.m(bArr, iJ12, v2);
                        x3.d(v2.b != 0);
                    }
                    return iM2;
                }
                return i;
            case 26:
                if (i9 == 2) {
                    if ((j & 536870912) == 0) {
                        int iJ13 = W2.j(bArr, i, v2);
                        int i22 = v2.a;
                        if (i22 < 0) {
                            throw zzko.d();
                        }
                        if (i22 == 0) {
                            p3.add("");
                        } else {
                            p3.add(new String(bArr, iJ13, i22, Q3.b));
                            iJ13 += i22;
                        }
                        while (iJ13 < i2) {
                            int iJ14 = W2.j(bArr, iJ13, v2);
                            if (i3 != v2.a) {
                                return iJ13;
                            }
                            iJ13 = W2.j(bArr, iJ14, v2);
                            int i23 = v2.a;
                            if (i23 < 0) {
                                throw zzko.d();
                            }
                            if (i23 == 0) {
                                p3.add("");
                            } else {
                                p3.add(new String(bArr, iJ13, i23, Q3.b));
                                iJ13 += i23;
                            }
                        }
                        return iJ13;
                    }
                    int iJ15 = W2.j(bArr, i, v2);
                    int i24 = v2.a;
                    if (i24 < 0) {
                        throw zzko.d();
                    }
                    if (i24 == 0) {
                        p3.add("");
                    } else {
                        int i25 = iJ15 + i24;
                        if (!C0902f5.f(bArr, iJ15, i25)) {
                            throw zzko.c();
                        }
                        p3.add(new String(bArr, iJ15, i24, Q3.b));
                        iJ15 = i25;
                    }
                    while (iJ15 < i2) {
                        int iJ16 = W2.j(bArr, iJ15, v2);
                        if (i3 != v2.a) {
                            return iJ15;
                        }
                        iJ15 = W2.j(bArr, iJ16, v2);
                        int i26 = v2.a;
                        if (i26 < 0) {
                            throw zzko.d();
                        }
                        if (i26 == 0) {
                            p3.add("");
                        } else {
                            int i27 = iJ15 + i26;
                            if (!C0902f5.f(bArr, iJ15, i27)) {
                                throw zzko.c();
                            }
                            p3.add(new String(bArr, iJ15, i26, Q3.b));
                            iJ15 = i27;
                        }
                    }
                    return iJ15;
                }
                return i;
            case 27:
                if (i9 == 2) {
                    return W2.e(n(i10), i3, bArr, i, i2, p3, v2);
                }
                return i;
            case 28:
                if (i9 == 2) {
                    int iJ17 = W2.j(bArr, i, v2);
                    int i28 = v2.a;
                    if (i28 < 0) {
                        throw zzko.d();
                    }
                    if (i28 > bArr.length - iJ17) {
                        throw zzko.f();
                    }
                    if (i28 == 0) {
                        p3.add(AbstractC0932j3.b);
                    } else {
                        p3.add(AbstractC0932j3.t(bArr, iJ17, i28));
                        iJ17 += i28;
                    }
                    while (iJ17 < i2) {
                        int iJ18 = W2.j(bArr, iJ17, v2);
                        if (i3 != v2.a) {
                            return iJ17;
                        }
                        iJ17 = W2.j(bArr, iJ18, v2);
                        int i29 = v2.a;
                        if (i29 < 0) {
                            throw zzko.d();
                        }
                        if (i29 > bArr.length - iJ17) {
                            throw zzko.f();
                        }
                        if (i29 == 0) {
                            p3.add(AbstractC0932j3.b);
                        } else {
                            p3.add(AbstractC0932j3.t(bArr, iJ17, i29));
                            iJ17 += i29;
                        }
                    }
                    return iJ17;
                }
                return i;
            case 30:
            case 44:
                if (i9 != 2) {
                    if (i9 == 0) {
                        iL = W2.l(i3, bArr, i, i2, p3, v2);
                    }
                    return i;
                }
                iL = W2.f(bArr, i, p3, v2);
                J3 j3 = (J3) obj;
                Q4 q4 = j3.zzc;
                if (q4 == Q4.c()) {
                    q4 = null;
                }
                Object objC = A4.c(i4, p3, m(i10), q4, this.l);
                if (objC == null) {
                    return iL;
                }
                j3.zzc = (Q4) objC;
                return iL;
            case 33:
            case 47:
                if (i9 == 2) {
                    K3 k9 = (K3) p3;
                    int iJ19 = W2.j(bArr, i, v2);
                    int i30 = v2.a + iJ19;
                    while (iJ19 < i30) {
                        iJ19 = W2.j(bArr, iJ19, v2);
                        k9.h(C0963n3.a(v2.a));
                    }
                    if (iJ19 == i30) {
                        return iJ19;
                    }
                    throw zzko.f();
                }
                if (i9 == 0) {
                    K3 k10 = (K3) p3;
                    int iJ20 = W2.j(bArr, i, v2);
                    k10.h(C0963n3.a(v2.a));
                    while (iJ20 < i2) {
                        int iJ21 = W2.j(bArr, iJ20, v2);
                        if (i3 != v2.a) {
                            return iJ20;
                        }
                        iJ20 = W2.j(bArr, iJ21, v2);
                        k10.h(C0963n3.a(v2.a));
                    }
                    return iJ20;
                }
                return i;
            case 34:
            case 48:
                if (i9 == 2) {
                    C0877c4 c0877c8 = (C0877c4) p3;
                    int iJ22 = W2.j(bArr, i, v2);
                    int i31 = v2.a + iJ22;
                    while (iJ22 < i31) {
                        iJ22 = W2.m(bArr, iJ22, v2);
                        c0877c8.g(C0963n3.b(v2.b));
                    }
                    if (iJ22 == i31) {
                        return iJ22;
                    }
                    throw zzko.f();
                }
                if (i9 == 0) {
                    C0877c4 c0877c9 = (C0877c4) p3;
                    int iM3 = W2.m(bArr, i, v2);
                    c0877c9.g(C0963n3.b(v2.b));
                    while (iM3 < i2) {
                        int iJ23 = W2.j(bArr, iM3, v2);
                        if (i3 != v2.a) {
                            return iM3;
                        }
                        iM3 = W2.m(bArr, iJ23, v2);
                        c0877c9.g(C0963n3.b(v2.b));
                    }
                    return iM3;
                }
                return i;
            default:
                if (i9 == 3) {
                    InterfaceC1040y4 interfaceC1040y4N = n(i10);
                    int i32 = (i3 & (-8)) | 4;
                    int iC = W2.c(interfaceC1040y4N, bArr, i, i2, i32, v2);
                    int i33 = i32;
                    V2 v3 = v2;
                    p3.add(v3.c);
                    while (iC < i2) {
                        int iJ24 = W2.j(bArr, iC, v3);
                        if (i3 != v3.a) {
                            return iC;
                        }
                        int i34 = i33;
                        V2 v9 = v3;
                        iC = W2.c(interfaceC1040y4N, bArr, iJ24, i2, i34, v9);
                        p3.add(v9.c);
                        i33 = i34;
                        v3 = v9;
                    }
                    return iC;
                }
                return i;
        }
    }

    private final int Q(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return T(i, 0);
    }

    private final int R(int i, int i2) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return T(i, i2);
    }

    private final int S(int i) {
        return this.a[i + 2];
    }

    private final int T(int i, int i2) {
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

    private static int j(int i) {
        return (i >>> 20) & 255;
    }

    private final int k(int i) {
        return this.a[i + 1];
    }

    private static long l(Object obj, long j) {
        return ((Long) Z4.k(obj, j)).longValue();
    }

    private final M3 m(int i) {
        int i2 = i / 3;
        return (M3) this.b[i2 + i2 + 1];
    }

    private final InterfaceC1040y4 n(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        InterfaceC1040y4 interfaceC1040y4 = (InterfaceC1040y4) this.b[i3];
        if (interfaceC1040y4 != null) {
            return interfaceC1040y4;
        }
        InterfaceC1040y4 interfaceC1040y4B = C1019v4.a().b((Class) this.b[i3 + 1]);
        this.b[i3] = interfaceC1040y4B;
        return interfaceC1040y4B;
    }

    private final Object o(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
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

    private final void q(Object obj, Object obj2, int i) {
        long jK = k(i) & 1048575;
        if (x(obj2, i)) {
            Object objK = Z4.k(obj, jK);
            Object objK2 = Z4.k(obj2, jK);
            if (objK != null && objK2 != null) {
                Z4.x(obj, jK, Q3.g(objK, objK2));
                s(obj, i);
            } else if (objK2 != null) {
                Z4.x(obj, jK, objK2);
                s(obj, i);
            }
        }
    }

    private final void r(Object obj, Object obj2, int i) {
        int iK = k(i);
        int i2 = this.a[i];
        long j = iK & 1048575;
        if (A(obj2, i2, i)) {
            Object objK = A(obj, i2, i) ? Z4.k(obj, j) : null;
            Object objK2 = Z4.k(obj2, j);
            if (objK != null && objK2 != null) {
                Z4.x(obj, j, Q3.g(objK, objK2));
                t(obj, i2, i);
            } else if (objK2 != null) {
                Z4.x(obj, j, objK2);
                t(obj, i2, i);
            }
        }
    }

    private final void s(Object obj, int i) {
        int iS = S(i);
        long j = 1048575 & iS;
        if (j == 1048575) {
            return;
        }
        Z4.v(obj, j, (1 << (iS >>> 20)) | Z4.h(obj, j));
    }

    private final void t(Object obj, int i, int i2) {
        Z4.v(obj, S(i2) & 1048575, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final void u(Object obj, InterfaceC0926i5 interfaceC0926i5) throws IOException {
        int i;
        boolean z;
        if (this.f) {
            this.m.a(obj);
            throw null;
        }
        int length = this.a.length;
        Unsafe unsafe = q;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i9 = 0;
        while (i4 < length) {
            int iK = k(i4);
            int[] iArr = this.a;
            int i10 = iArr[i4];
            int iJ = j(iK);
            if (iJ <= 17) {
                int i11 = iArr[i4 + 2];
                int i12 = i11 & i2;
                if (i12 != i3) {
                    i9 = unsafe.getInt(obj, i12);
                    i3 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            long j = iK & i2;
            switch (iJ) {
                case 0:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.g(i10, Z4.f(obj, j));
                    }
                    break;
                case 1:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.o(i10, Z4.g(obj, j));
                    }
                    break;
                case 2:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.c(i10, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.H(i10, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.f(i10, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.r(i10, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.k(i10, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.b(i10, Z4.B(obj, j));
                    }
                    break;
                case 8:
                    if ((i9 & i) != 0) {
                        C(i10, unsafe.getObject(obj, j), interfaceC0926i5);
                    }
                    break;
                case 9:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.I(i10, unsafe.getObject(obj, j), n(i4));
                    }
                    break;
                case 10:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.u(i10, (AbstractC0932j3) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.A(i10, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.m(i10, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.v(i10, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.C(i10, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.s(i10, unsafe.getInt(obj, j));
                    }
                    break;
                case 16:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.z(i10, unsafe.getLong(obj, j));
                    }
                    break;
                case 17:
                    if ((i9 & i) != 0) {
                        interfaceC0926i5.w(i10, unsafe.getObject(obj, j), n(i4));
                    }
                    break;
                case 18:
                    A4.j(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 19:
                    A4.n(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 20:
                    A4.q(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 21:
                    A4.y(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 22:
                    A4.p(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 23:
                    A4.m(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 24:
                    A4.l(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 25:
                    A4.h(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 26:
                    A4.w(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5);
                    break;
                case 27:
                    A4.r(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, n(i4));
                    break;
                case 28:
                    A4.i(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5);
                    break;
                case 29:
                    z = false;
                    A4.x(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 30:
                    z = false;
                    A4.k(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 31:
                    z = false;
                    A4.s(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 32:
                    z = false;
                    A4.t(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 33:
                    z = false;
                    A4.u(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 34:
                    z = false;
                    A4.v(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, false);
                    break;
                case 35:
                    A4.j(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 36:
                    A4.n(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 37:
                    A4.q(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 38:
                    A4.y(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 39:
                    A4.p(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 40:
                    A4.m(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 41:
                    A4.l(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 42:
                    A4.h(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 43:
                    A4.x(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 44:
                    A4.k(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 45:
                    A4.s(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 46:
                    A4.t(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 47:
                    A4.u(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 48:
                    A4.v(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, true);
                    break;
                case 49:
                    A4.o(this.a[i4], (List) unsafe.getObject(obj, j), interfaceC0926i5, n(i4));
                    break;
                case 50:
                    v(interfaceC0926i5, i10, unsafe.getObject(obj, j), i4);
                    break;
                case 51:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.g(i10, H(obj, j));
                    }
                    break;
                case 52:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.o(i10, I(obj, j));
                    }
                    break;
                case 53:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.c(i10, l(obj, j));
                    }
                    break;
                case 54:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.H(i10, l(obj, j));
                    }
                    break;
                case 55:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.f(i10, L(obj, j));
                    }
                    break;
                case 56:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.r(i10, l(obj, j));
                    }
                    break;
                case 57:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.k(i10, L(obj, j));
                    }
                    break;
                case 58:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.b(i10, B(obj, j));
                    }
                    break;
                case 59:
                    if (A(obj, i10, i4)) {
                        C(i10, unsafe.getObject(obj, j), interfaceC0926i5);
                    }
                    break;
                case 60:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.I(i10, unsafe.getObject(obj, j), n(i4));
                    }
                    break;
                case 61:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.u(i10, (AbstractC0932j3) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.A(i10, L(obj, j));
                    }
                    break;
                case 63:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.m(i10, L(obj, j));
                    }
                    break;
                case 64:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.v(i10, L(obj, j));
                    }
                    break;
                case 65:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.C(i10, l(obj, j));
                    }
                    break;
                case 66:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.s(i10, L(obj, j));
                    }
                    break;
                case 67:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.z(i10, l(obj, j));
                    }
                    break;
                case 68:
                    if (A(obj, i10, i4)) {
                        interfaceC0926i5.w(i10, unsafe.getObject(obj, j), n(i4));
                    }
                    break;
                default:
                    break;
            }
            i4 += 3;
            i2 = 1048575;
        }
        P4 p4 = this.l;
        p4.i(p4.c(obj), interfaceC0926i5);
    }

    private final void v(InterfaceC0926i5 interfaceC0926i5, int i, Object obj, int i2) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private final boolean w(Object obj, Object obj2, int i) {
        return x(obj, i) == x(obj2, i);
    }

    private final boolean x(Object obj, int i) {
        int iS = S(i);
        long j = iS & 1048575;
        if (j != 1048575) {
            return (Z4.h(obj, j) & (1 << (iS >>> 20))) != 0;
        }
        int iK = k(i);
        long j2 = iK & 1048575;
        switch (j(iK)) {
            case 0:
                return Double.doubleToRawLongBits(Z4.f(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(Z4.g(obj, j2)) != 0;
            case 2:
                return Z4.i(obj, j2) != 0;
            case 3:
                return Z4.i(obj, j2) != 0;
            case 4:
                return Z4.h(obj, j2) != 0;
            case 5:
                return Z4.i(obj, j2) != 0;
            case 6:
                return Z4.h(obj, j2) != 0;
            case 7:
                return Z4.B(obj, j2);
            case 8:
                Object objK = Z4.k(obj, j2);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof AbstractC0932j3) {
                    return !AbstractC0932j3.b.equals(objK);
                }
                throw new IllegalArgumentException();
            case 9:
                return Z4.k(obj, j2) != null;
            case 10:
                return !AbstractC0932j3.b.equals(Z4.k(obj, j2));
            case 11:
                return Z4.h(obj, j2) != 0;
            case 12:
                return Z4.h(obj, j2) != 0;
            case 13:
                return Z4.h(obj, j2) != 0;
            case 14:
                return Z4.i(obj, j2) != 0;
            case 15:
                return Z4.h(obj, j2) != 0;
            case 16:
                return Z4.i(obj, j2) != 0;
            case 17:
                return Z4.k(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean y(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return x(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean z(Object obj, int i, InterfaceC1040y4 interfaceC1040y4) {
        return interfaceC1040y4.g(Z4.k(obj, i & 1048575));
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0985q4.D(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.V2):int");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final int a(Object obj) {
        int i;
        int iC;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iK = k(i3);
            int i4 = this.a[i3];
            long j = 1048575 & iK;
            int iHashCode = 37;
            switch (j(iK)) {
                case 0:
                    i = i2 * 53;
                    iC = Q3.c(Double.doubleToLongBits(Z4.f(obj, j)));
                    i2 = i + iC;
                    break;
                case 1:
                    i = i2 * 53;
                    iC = Float.floatToIntBits(Z4.g(obj, j));
                    i2 = i + iC;
                    break;
                case 2:
                    i = i2 * 53;
                    iC = Q3.c(Z4.i(obj, j));
                    i2 = i + iC;
                    break;
                case 3:
                    i = i2 * 53;
                    iC = Q3.c(Z4.i(obj, j));
                    i2 = i + iC;
                    break;
                case 4:
                    i = i2 * 53;
                    iC = Z4.h(obj, j);
                    i2 = i + iC;
                    break;
                case 5:
                    i = i2 * 53;
                    iC = Q3.c(Z4.i(obj, j));
                    i2 = i + iC;
                    break;
                case 6:
                    i = i2 * 53;
                    iC = Z4.h(obj, j);
                    i2 = i + iC;
                    break;
                case 7:
                    i = i2 * 53;
                    iC = Q3.a(Z4.B(obj, j));
                    i2 = i + iC;
                    break;
                case 8:
                    i = i2 * 53;
                    iC = ((String) Z4.k(obj, j)).hashCode();
                    i2 = i + iC;
                    break;
                case 9:
                    Object objK = Z4.k(obj, j);
                    if (objK != null) {
                        iHashCode = objK.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iC = Z4.k(obj, j).hashCode();
                    i2 = i + iC;
                    break;
                case 11:
                    i = i2 * 53;
                    iC = Z4.h(obj, j);
                    i2 = i + iC;
                    break;
                case 12:
                    i = i2 * 53;
                    iC = Z4.h(obj, j);
                    i2 = i + iC;
                    break;
                case 13:
                    i = i2 * 53;
                    iC = Z4.h(obj, j);
                    i2 = i + iC;
                    break;
                case 14:
                    i = i2 * 53;
                    iC = Q3.c(Z4.i(obj, j));
                    i2 = i + iC;
                    break;
                case 15:
                    i = i2 * 53;
                    iC = Z4.h(obj, j);
                    i2 = i + iC;
                    break;
                case 16:
                    i = i2 * 53;
                    iC = Q3.c(Z4.i(obj, j));
                    i2 = i + iC;
                    break;
                case 17:
                    Object objK2 = Z4.k(obj, j);
                    if (objK2 != null) {
                        iHashCode = objK2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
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
                    i = i2 * 53;
                    iC = Z4.k(obj, j).hashCode();
                    i2 = i + iC;
                    break;
                case 50:
                    i = i2 * 53;
                    iC = Z4.k(obj, j).hashCode();
                    i2 = i + iC;
                    break;
                case 51:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Q3.c(Double.doubleToLongBits(H(obj, j)));
                        i2 = i + iC;
                    }
                    break;
                case 52:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Float.floatToIntBits(I(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 53:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Q3.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 54:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Q3.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 55:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 56:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Q3.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 57:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 58:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Q3.a(B(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 59:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = ((String) Z4.k(obj, j)).hashCode();
                        i2 = i + iC;
                    }
                    break;
                case 60:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Z4.k(obj, j).hashCode();
                        i2 = i + iC;
                    }
                    break;
                case 61:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Z4.k(obj, j).hashCode();
                        i2 = i + iC;
                    }
                    break;
                case 62:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 63:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 64:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 65:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Q3.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 66:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 67:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Q3.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 68:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Z4.k(obj, j).hashCode();
                        i2 = i + iC;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.l.c(obj).hashCode();
        if (!this.f) {
            return iHashCode2;
        }
        this.m.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final void b(Object obj) {
        int i;
        int i2 = this.i;
        while (true) {
            i = this.j;
            if (i2 >= i) {
                break;
            }
            long jK = k(this.h[i2]) & 1048575;
            Object objK = Z4.k(obj, jK);
            if (objK != null) {
                ((C0917h4) objK).e();
                Z4.x(obj, jK, objK);
            }
            i2++;
        }
        int length = this.h.length;
        while (i < length) {
            this.k.a(obj, this.h[i]);
            i++;
        }
        this.l.g(obj);
        if (this.f) {
            this.m.b(obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final int c(Object obj) {
        return this.g ? K(obj) : J(obj);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final void d(Object obj, Object obj2) {
        obj2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            int iK = k(i);
            long j = 1048575 & iK;
            int i2 = this.a[i];
            switch (j(iK)) {
                case 0:
                    if (x(obj2, i)) {
                        Z4.t(obj, j, Z4.f(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 1:
                    if (x(obj2, i)) {
                        Z4.u(obj, j, Z4.g(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 2:
                    if (x(obj2, i)) {
                        Z4.w(obj, j, Z4.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 3:
                    if (x(obj2, i)) {
                        Z4.w(obj, j, Z4.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 4:
                    if (x(obj2, i)) {
                        Z4.v(obj, j, Z4.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 5:
                    if (x(obj2, i)) {
                        Z4.w(obj, j, Z4.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 6:
                    if (x(obj2, i)) {
                        Z4.v(obj, j, Z4.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 7:
                    if (x(obj2, i)) {
                        Z4.r(obj, j, Z4.B(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 8:
                    if (x(obj2, i)) {
                        Z4.x(obj, j, Z4.k(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 9:
                    q(obj, obj2, i);
                    break;
                case 10:
                    if (x(obj2, i)) {
                        Z4.x(obj, j, Z4.k(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 11:
                    if (x(obj2, i)) {
                        Z4.v(obj, j, Z4.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 12:
                    if (x(obj2, i)) {
                        Z4.v(obj, j, Z4.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 13:
                    if (x(obj2, i)) {
                        Z4.v(obj, j, Z4.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 14:
                    if (x(obj2, i)) {
                        Z4.w(obj, j, Z4.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 15:
                    if (x(obj2, i)) {
                        Z4.v(obj, j, Z4.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 16:
                    if (x(obj2, i)) {
                        Z4.w(obj, j, Z4.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 17:
                    q(obj, obj2, i);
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
                    this.k.b(obj, obj2, j);
                    break;
                case 50:
                    A4.B(this.o, obj, obj2, j);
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
                    if (A(obj2, i2, i)) {
                        Z4.x(obj, j, Z4.k(obj2, j));
                        t(obj, i2, i);
                    }
                    break;
                case 60:
                    r(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (A(obj2, i2, i)) {
                        Z4.x(obj, j, Z4.k(obj2, j));
                        t(obj, i2, i);
                    }
                    break;
                case 68:
                    r(obj, obj2, i);
                    break;
            }
        }
        A4.f(this.l, obj, obj2);
        if (this.f) {
            A4.e(this.m, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final Object e() {
        return ((J3) this.e).v(4, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final boolean f(Object obj, Object obj2) {
        boolean z;
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int iK = k(i);
            long j = iK & 1048575;
            switch (j(iK)) {
                case 0:
                    if (!w(obj, obj2, i) || Double.doubleToLongBits(Z4.f(obj, j)) != Double.doubleToLongBits(Z4.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!w(obj, obj2, i) || Float.floatToIntBits(Z4.g(obj, j)) != Float.floatToIntBits(Z4.g(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!w(obj, obj2, i) || Z4.i(obj, j) != Z4.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!w(obj, obj2, i) || Z4.i(obj, j) != Z4.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!w(obj, obj2, i) || Z4.h(obj, j) != Z4.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!w(obj, obj2, i) || Z4.i(obj, j) != Z4.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!w(obj, obj2, i) || Z4.h(obj, j) != Z4.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!w(obj, obj2, i) || Z4.B(obj, j) != Z4.B(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!w(obj, obj2, i) || !A4.z(Z4.k(obj, j), Z4.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!w(obj, obj2, i) || !A4.z(Z4.k(obj, j), Z4.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!w(obj, obj2, i) || !A4.z(Z4.k(obj, j), Z4.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!w(obj, obj2, i) || Z4.h(obj, j) != Z4.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!w(obj, obj2, i) || Z4.h(obj, j) != Z4.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!w(obj, obj2, i) || Z4.h(obj, j) != Z4.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!w(obj, obj2, i) || Z4.i(obj, j) != Z4.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!w(obj, obj2, i) || Z4.h(obj, j) != Z4.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!w(obj, obj2, i) || Z4.i(obj, j) != Z4.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!w(obj, obj2, i) || !A4.z(Z4.k(obj, j), Z4.k(obj2, j))) {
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
                    z = A4.z(Z4.k(obj, j), Z4.k(obj2, j));
                    break;
                case 50:
                    z = A4.z(Z4.k(obj, j), Z4.k(obj2, j));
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
                    long jS = S(i) & 1048575;
                    if (Z4.h(obj, jS) != Z4.h(obj2, jS) || !A4.z(Z4.k(obj, j), Z4.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!z) {
                return false;
            }
        }
        if (!this.l.c(obj).equals(this.l.c(obj2))) {
            return false;
        }
        if (!this.f) {
            return true;
        }
        this.m.a(obj);
        this.m.a(obj2);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8 A[LOOP:1: B:45:0x00a7->B:50:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cc A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final boolean g(Object obj) {
        int i;
        int i2;
        List list;
        InterfaceC1040y4 interfaceC1040y4N;
        int i3;
        int i4 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (i10 < this.i) {
            int i11 = this.h[i10];
            int i12 = this.a[i11];
            int iK = k(i11);
            int i13 = this.a[i11 + 2];
            int i14 = i13 & 1048575;
            int i15 = 1 << (i13 >>> 20);
            if (i14 != i4) {
                if (i14 != 1048575) {
                    i9 = q.getInt(obj, i14);
                }
                i2 = i9;
                i = i14;
            } else {
                int i16 = i9;
                i = i4;
                i2 = i16;
            }
            if ((268435456 & iK) != 0 && !y(obj, i11, i, i2, i15)) {
                return false;
            }
            int iJ = j(iK);
            if (iJ == 9 || iJ == 17) {
                if (y(obj, i11, i, i2, i15) && !z(obj, iK, n(i11))) {
                    return false;
                }
            } else if (iJ == 27) {
                list = (List) Z4.k(obj, iK & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    interfaceC1040y4N = n(i11);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!interfaceC1040y4N.g(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iJ == 60 || iJ == 68) {
                if (A(obj, i12, i11) && !z(obj, iK, n(i11))) {
                    return false;
                }
            } else if (iJ == 49) {
                list = (List) Z4.k(obj, iK & 1048575);
                if (list.isEmpty()) {
                    interfaceC1040y4N = n(i11);
                    while (i3 < list.size()) {
                        if (!interfaceC1040y4N.g(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iJ == 50 && !((C0917h4) Z4.k(obj, iK & 1048575)).isEmpty()) {
                throw null;
            }
            i10++;
            i4 = i;
            i9 = i2;
        }
        if (!this.f) {
            return true;
        }
        this.m.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final void h(Object obj, InterfaceC0926i5 interfaceC0926i5) throws IOException {
        if (!this.g) {
            u(obj, interfaceC0926i5);
            return;
        }
        if (this.f) {
            this.m.a(obj);
            throw null;
        }
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int iK = k(i);
            int i2 = this.a[i];
            switch (j(iK)) {
                case 0:
                    if (x(obj, i)) {
                        interfaceC0926i5.g(i2, Z4.f(obj, iK & 1048575));
                    }
                    break;
                case 1:
                    if (x(obj, i)) {
                        interfaceC0926i5.o(i2, Z4.g(obj, iK & 1048575));
                    }
                    break;
                case 2:
                    if (x(obj, i)) {
                        interfaceC0926i5.c(i2, Z4.i(obj, iK & 1048575));
                    }
                    break;
                case 3:
                    if (x(obj, i)) {
                        interfaceC0926i5.H(i2, Z4.i(obj, iK & 1048575));
                    }
                    break;
                case 4:
                    if (x(obj, i)) {
                        interfaceC0926i5.f(i2, Z4.h(obj, iK & 1048575));
                    }
                    break;
                case 5:
                    if (x(obj, i)) {
                        interfaceC0926i5.r(i2, Z4.i(obj, iK & 1048575));
                    }
                    break;
                case 6:
                    if (x(obj, i)) {
                        interfaceC0926i5.k(i2, Z4.h(obj, iK & 1048575));
                    }
                    break;
                case 7:
                    if (x(obj, i)) {
                        interfaceC0926i5.b(i2, Z4.B(obj, iK & 1048575));
                    }
                    break;
                case 8:
                    if (x(obj, i)) {
                        C(i2, Z4.k(obj, iK & 1048575), interfaceC0926i5);
                    }
                    break;
                case 9:
                    if (x(obj, i)) {
                        interfaceC0926i5.I(i2, Z4.k(obj, iK & 1048575), n(i));
                    }
                    break;
                case 10:
                    if (x(obj, i)) {
                        interfaceC0926i5.u(i2, (AbstractC0932j3) Z4.k(obj, iK & 1048575));
                    }
                    break;
                case 11:
                    if (x(obj, i)) {
                        interfaceC0926i5.A(i2, Z4.h(obj, iK & 1048575));
                    }
                    break;
                case 12:
                    if (x(obj, i)) {
                        interfaceC0926i5.m(i2, Z4.h(obj, iK & 1048575));
                    }
                    break;
                case 13:
                    if (x(obj, i)) {
                        interfaceC0926i5.v(i2, Z4.h(obj, iK & 1048575));
                    }
                    break;
                case 14:
                    if (x(obj, i)) {
                        interfaceC0926i5.C(i2, Z4.i(obj, iK & 1048575));
                    }
                    break;
                case 15:
                    if (x(obj, i)) {
                        interfaceC0926i5.s(i2, Z4.h(obj, iK & 1048575));
                    }
                    break;
                case 16:
                    if (x(obj, i)) {
                        interfaceC0926i5.z(i2, Z4.i(obj, iK & 1048575));
                    }
                    break;
                case 17:
                    if (x(obj, i)) {
                        interfaceC0926i5.w(i2, Z4.k(obj, iK & 1048575), n(i));
                    }
                    break;
                case 18:
                    A4.j(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 19:
                    A4.n(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 20:
                    A4.q(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 21:
                    A4.y(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 22:
                    A4.p(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 23:
                    A4.m(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 24:
                    A4.l(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 25:
                    A4.h(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 26:
                    A4.w(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5);
                    break;
                case 27:
                    A4.r(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, n(i));
                    break;
                case 28:
                    A4.i(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5);
                    break;
                case 29:
                    A4.x(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 30:
                    A4.k(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 31:
                    A4.s(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 32:
                    A4.t(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 33:
                    A4.u(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 34:
                    A4.v(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, false);
                    break;
                case 35:
                    A4.j(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 36:
                    A4.n(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 37:
                    A4.q(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 38:
                    A4.y(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 39:
                    A4.p(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 40:
                    A4.m(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 41:
                    A4.l(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 42:
                    A4.h(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 43:
                    A4.x(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 44:
                    A4.k(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 45:
                    A4.s(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 46:
                    A4.t(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 47:
                    A4.u(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 48:
                    A4.v(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, true);
                    break;
                case 49:
                    A4.o(i2, (List) Z4.k(obj, iK & 1048575), interfaceC0926i5, n(i));
                    break;
                case 50:
                    v(interfaceC0926i5, i2, Z4.k(obj, iK & 1048575), i);
                    break;
                case 51:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.g(i2, H(obj, iK & 1048575));
                    }
                    break;
                case 52:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.o(i2, I(obj, iK & 1048575));
                    }
                    break;
                case 53:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.c(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 54:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.H(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 55:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.f(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 56:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.r(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 57:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.k(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 58:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.b(i2, B(obj, iK & 1048575));
                    }
                    break;
                case 59:
                    if (A(obj, i2, i)) {
                        C(i2, Z4.k(obj, iK & 1048575), interfaceC0926i5);
                    }
                    break;
                case 60:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.I(i2, Z4.k(obj, iK & 1048575), n(i));
                    }
                    break;
                case 61:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.u(i2, (AbstractC0932j3) Z4.k(obj, iK & 1048575));
                    }
                    break;
                case 62:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.A(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 63:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.m(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 64:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.v(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 65:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.C(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 66:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.s(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 67:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.z(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 68:
                    if (A(obj, i2, i)) {
                        interfaceC0926i5.w(i2, Z4.k(obj, iK & 1048575), n(i));
                    }
                    break;
            }
        }
        P4 p4 = this.l;
        p4.i(p4.c(obj), interfaceC0926i5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final void i(Object obj, byte[] bArr, int i, int i2, V2 v2) throws IOException {
        if (this.g) {
            O(obj, bArr, i, i2, v2);
        } else {
            D(obj, bArr, i, i2, 0, v2);
        }
    }
}
