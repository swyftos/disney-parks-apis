package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.io.ConstantsKt;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m06 implements f32 {
    public static final int[] o = new int[0];
    public static final Unsafe p = ca2.d();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final t40 e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final mc2 k;
    public final g80 l;
    public final c43 m;
    public final p90 n;

    public m06(int[] iArr, Object[] objArr, int i, int i2, t40 t40Var, boolean z, int[] iArr2, int i3, int i4, mc2 mc2Var, g80 g80Var, c43 c43Var, yo0 yo0Var, p90 p90Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = t40Var instanceof sm1;
        this.g = z;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.k = mc2Var;
        this.l = g80Var;
        this.m = c43Var;
        this.e = t40Var;
        this.n = p90Var;
    }

    public static long F(Object obj, long j) {
        return ((Long) ca2.c.s(obj, j)).longValue();
    }

    public static boolean S(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof sm1) {
            return ((sm1) obj).o();
        }
        return true;
    }

    public static long U(int i) {
        return i & 1048575;
    }

    public static int W(int i) {
        return (i & 267386880) >>> 20;
    }

    public static int j(Object obj, long j) {
        return ((Integer) ca2.c.s(obj, j)).intValue();
    }

    public static int o(byte[] bArr, int i, int i2, a85 a85Var, Class cls, b60 b60Var) throws hr1 {
        switch (gq5.a[a85Var.ordinal()]) {
            case 1:
                int iY = zf0.y(bArr, i, b60Var);
                b60Var.c = Boolean.valueOf(b60Var.b != 0);
                return iY;
            case 2:
                return zf0.i(bArr, i, b60Var);
            case 3:
                b60Var.c = Double.valueOf(Double.longBitsToDouble(zf0.s(bArr, i)));
                return i + 8;
            case 4:
            case 5:
                b60Var.c = Integer.valueOf(zf0.m(bArr, i));
                return i + 4;
            case 6:
            case 7:
                b60Var.c = Long.valueOf(zf0.s(bArr, i));
                return i + 8;
            case 8:
                b60Var.c = Float.valueOf(Float.intBitsToFloat(zf0.m(bArr, i)));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iV = zf0.v(bArr, i, b60Var);
                b60Var.c = Integer.valueOf(b60Var.a);
                return iV;
            case 12:
            case 13:
                int iY2 = zf0.y(bArr, i, b60Var);
                b60Var.c = Long.valueOf(b60Var.b);
                return iY2;
            case 14:
                f32 f32VarA = xo.c.a(cls);
                sm1 sm1VarA = f32VarA.a();
                int iH = zf0.h(sm1VarA, f32VarA, bArr, i, i2, b60Var);
                f32VarA.b(sm1VarA);
                b60Var.c = sm1VarA;
                return iH;
            case 15:
                int iV2 = zf0.v(bArr, i, b60Var);
                b60Var.c = Integer.valueOf(jr3.d(b60Var.a));
                return iV2;
            case 16:
                int iY3 = zf0.y(bArr, i, b60Var);
                b60Var.c = Long.valueOf(jr3.b(b60Var.b));
                return iY3;
            case 17:
                return zf0.q(bArr, i, b60Var);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0255  */
    /* JADX WARN: Code duplicated, block: B:124:0x0259  */
    /* JADX WARN: Code duplicated, block: B:127:0x0273  */
    /* JADX WARN: Code duplicated, block: B:128:0x0276  */
    /* JADX WARN: Code duplicated, block: B:176:0x0365  */
    public static m06 p(xy5 xy5Var, mc2 mc2Var, g80 g80Var, c43 c43Var, yo0 yo0Var, p90 p90Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i2;
        int iCharAt5;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        char cCharAt;
        int i6;
        char cCharAt2;
        int i7;
        char cCharAt3;
        int i8;
        char cCharAt4;
        int i9;
        char cCharAt5;
        int i10;
        char cCharAt6;
        int i11;
        char cCharAt7;
        int i12;
        char cCharAt8;
        int i13;
        int i14;
        int i15;
        int iObjectFieldOffset;
        int i16;
        int iObjectFieldOffset2;
        int i17;
        Field fieldR;
        char cCharAt9;
        int i18;
        int i19;
        Object obj;
        Field fieldR2;
        int i20;
        Object obj2;
        Field fieldR3;
        int i21;
        char cCharAt10;
        int i22;
        char cCharAt11;
        int i23;
        char cCharAt12;
        int i24;
        char cCharAt13;
        boolean z = xy5Var.d() == me.PROTO3;
        String strC = xy5Var.c();
        int length = strC.length();
        char c = 55296;
        if (strC.charAt(0) >= 55296) {
            int i25 = 1;
            while (true) {
                i = i25 + 1;
                if (strC.charAt(i25) < 55296) {
                    break;
                }
                i25 = i;
            }
        } else {
            i = 1;
        }
        int i26 = i + 1;
        int iCharAt6 = strC.charAt(i);
        if (iCharAt6 >= 55296) {
            int i27 = iCharAt6 & 8191;
            int i28 = 13;
            while (true) {
                i24 = i26 + 1;
                cCharAt13 = strC.charAt(i26);
                if (cCharAt13 < 55296) {
                    break;
                }
                i27 |= (cCharAt13 & 8191) << i28;
                i28 += 13;
                i26 = i24;
            }
            iCharAt6 = i27 | (cCharAt13 << i28);
            i26 = i24;
        }
        if (iCharAt6 == 0) {
            iCharAt2 = 0;
            iCharAt3 = 0;
            iCharAt4 = 0;
            iCharAt5 = 0;
            i3 = 0;
            i2 = i26;
            iArr = o;
            iCharAt = 0;
            i4 = 0;
        } else {
            int i29 = i26 + 1;
            iCharAt = strC.charAt(i26);
            if (iCharAt >= 55296) {
                int i30 = iCharAt & 8191;
                int i31 = 13;
                while (true) {
                    i12 = i29 + 1;
                    cCharAt8 = strC.charAt(i29);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i30 |= (cCharAt8 & 8191) << i31;
                    i31 += 13;
                    i29 = i12;
                }
                iCharAt = i30 | (cCharAt8 << i31);
                i29 = i12;
            }
            int i32 = i29 + 1;
            int iCharAt7 = strC.charAt(i29);
            if (iCharAt7 >= 55296) {
                int i33 = iCharAt7 & 8191;
                int i34 = 13;
                while (true) {
                    i11 = i32 + 1;
                    cCharAt7 = strC.charAt(i32);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i33 |= (cCharAt7 & 8191) << i34;
                    i34 += 13;
                    i32 = i11;
                }
                iCharAt7 = i33 | (cCharAt7 << i34);
                i32 = i11;
            }
            int i35 = i32 + 1;
            iCharAt2 = strC.charAt(i32);
            if (iCharAt2 >= 55296) {
                int i36 = iCharAt2 & 8191;
                int i37 = 13;
                while (true) {
                    i10 = i35 + 1;
                    cCharAt6 = strC.charAt(i35);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt6 & 8191) << i37;
                    i37 += 13;
                    i35 = i10;
                }
                iCharAt2 = i36 | (cCharAt6 << i37);
                i35 = i10;
            }
            int i38 = i35 + 1;
            iCharAt3 = strC.charAt(i35);
            if (iCharAt3 >= 55296) {
                int i39 = iCharAt3 & 8191;
                int i40 = 13;
                while (true) {
                    i9 = i38 + 1;
                    cCharAt5 = strC.charAt(i38);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt5 & 8191) << i40;
                    i40 += 13;
                    i38 = i9;
                }
                iCharAt3 = i39 | (cCharAt5 << i40);
                i38 = i9;
            }
            int i41 = i38 + 1;
            int iCharAt8 = strC.charAt(i38);
            if (iCharAt8 >= 55296) {
                int i42 = iCharAt8 & 8191;
                int i43 = 13;
                while (true) {
                    i8 = i41 + 1;
                    cCharAt4 = strC.charAt(i41);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt4 & 8191) << i43;
                    i43 += 13;
                    i41 = i8;
                }
                iCharAt8 = i42 | (cCharAt4 << i43);
                i41 = i8;
            }
            int i44 = i41 + 1;
            iCharAt4 = strC.charAt(i41);
            if (iCharAt4 >= 55296) {
                int i45 = iCharAt4 & 8191;
                int i46 = 13;
                while (true) {
                    i7 = i44 + 1;
                    cCharAt3 = strC.charAt(i44);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt3 & 8191) << i46;
                    i46 += 13;
                    i44 = i7;
                }
                iCharAt4 = i45 | (cCharAt3 << i46);
                i44 = i7;
            }
            int i47 = i44 + 1;
            int iCharAt9 = strC.charAt(i44);
            if (iCharAt9 >= 55296) {
                int i48 = iCharAt9 & 8191;
                int i49 = 13;
                while (true) {
                    i6 = i47 + 1;
                    cCharAt2 = strC.charAt(i47);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt2 & 8191) << i49;
                    i49 += 13;
                    i47 = i6;
                }
                iCharAt9 = i48 | (cCharAt2 << i49);
                i47 = i6;
            }
            i2 = i47 + 1;
            iCharAt5 = strC.charAt(i47);
            if (iCharAt5 >= 55296) {
                int i50 = iCharAt5 & 8191;
                int i51 = 13;
                while (true) {
                    i5 = i2 + 1;
                    cCharAt = strC.charAt(i2);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i50 |= (cCharAt & 8191) << i51;
                    i51 += 13;
                    i2 = i5;
                }
                iCharAt5 = i50 | (cCharAt << i51);
                i2 = i5;
            }
            i3 = (iCharAt * 2) + iCharAt7;
            i4 = iCharAt8;
            iArr = new int[iCharAt5 + iCharAt4 + iCharAt9];
        }
        Unsafe unsafe = p;
        Object[] objArrB = xy5Var.b();
        Class<?> cls = xy5Var.a().getClass();
        int[] iArr2 = new int[i4 * 3];
        Object[] objArr = new Object[i4 * 2];
        int i52 = iCharAt4 + iCharAt5;
        int i53 = i52;
        int i54 = iCharAt5;
        int i55 = 0;
        int i56 = 0;
        while (i2 < length) {
            int i57 = i2 + 1;
            int iCharAt10 = strC.charAt(i2);
            if (iCharAt10 >= c) {
                int i58 = iCharAt10 & 8191;
                int i59 = i57;
                int i60 = 13;
                while (true) {
                    i23 = i59 + 1;
                    cCharAt12 = strC.charAt(i59);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i58 |= (cCharAt12 & 8191) << i60;
                    i60 += 13;
                    i59 = i23;
                }
                iCharAt10 = i58 | (cCharAt12 << i60);
                i13 = i23;
            } else {
                i13 = i57;
            }
            int i61 = i13 + 1;
            int iCharAt11 = strC.charAt(i13);
            if (iCharAt11 >= c) {
                int i62 = iCharAt11 & 8191;
                int i63 = i61;
                int i64 = 13;
                while (true) {
                    i22 = i63 + 1;
                    cCharAt11 = strC.charAt(i63);
                    i14 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt11 & 8191) << i64;
                    i64 += 13;
                    i63 = i22;
                    length = i14;
                }
                iCharAt11 = i62 | (cCharAt11 << i64);
                i15 = i22;
            } else {
                i14 = length;
                i15 = i61;
            }
            int i65 = iCharAt11 & 255;
            int[] iArr3 = iArr2;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i55] = i56;
                i55++;
            }
            int i66 = iCharAt;
            if (i65 >= 51) {
                int i67 = i15 + 1;
                int iCharAt12 = strC.charAt(i15);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i68 = iCharAt12 & 8191;
                    int i69 = 13;
                    while (true) {
                        i21 = i67 + 1;
                        cCharAt10 = strC.charAt(i67);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i68 |= (cCharAt10 & 8191) << i69;
                        i69 += 13;
                        i67 = i21;
                        c2 = 55296;
                    }
                    iCharAt12 = i68 | (cCharAt10 << i69);
                    i67 = i21;
                }
                int i70 = i65 - 51;
                int i71 = iCharAt12;
                if (i70 == 9 || i70 == 17) {
                    i18 = i3 + 1;
                    objArr[((i56 / 3) * 2) + 1] = objArrB[i3];
                } else {
                    if (i70 == 12 && !z) {
                        i18 = i3 + 1;
                        objArr[((i56 / 3) * 2) + 1] = objArrB[i3];
                    }
                    i19 = i71 * 2;
                    obj = objArrB[i19];
                    if (obj instanceof Field) {
                        fieldR2 = (Field) obj;
                    } else {
                        fieldR2 = r(cls, (String) obj);
                        objArrB[i19] = fieldR2;
                    }
                    int i72 = i67;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldR2);
                    i20 = i19 + 1;
                    obj2 = objArrB[i20];
                    if (obj2 instanceof Field) {
                        fieldR3 = (Field) obj2;
                    } else {
                        fieldR3 = r(cls, (String) obj2);
                        objArrB[i20] = fieldR3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldR3);
                    i16 = i72;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i17 = 0;
                }
                i3 = i18;
                i19 = i71 * 2;
                obj = objArrB[i19];
                if (obj instanceof Field) {
                    fieldR2 = (Field) obj;
                } else {
                    fieldR2 = r(cls, (String) obj);
                    objArrB[i19] = fieldR2;
                }
                int i73 = i67;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldR2);
                i20 = i19 + 1;
                obj2 = objArrB[i20];
                if (obj2 instanceof Field) {
                    fieldR3 = (Field) obj2;
                } else {
                    fieldR3 = r(cls, (String) obj2);
                    objArrB[i20] = fieldR3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldR3);
                i16 = i73;
                iObjectFieldOffset = iObjectFieldOffset4;
                i17 = 0;
            } else {
                int i74 = i3 + 1;
                Field fieldR4 = r(cls, (String) objArrB[i3]);
                if (i65 == 9 || i65 == 17) {
                    objArr[((i56 / 3) * 2) + 1] = fieldR4.getType();
                } else {
                    if (i65 == 27 || i65 == 49) {
                        i3 += 2;
                        objArr[((i56 / 3) * 2) + 1] = objArrB[i74];
                    } else if (i65 == 12 || i65 == 30 || i65 == 44) {
                        if (!z) {
                            i3 += 2;
                            objArr[((i56 / 3) * 2) + 1] = objArrB[i74];
                        }
                    } else if (i65 == 50) {
                        int i75 = i54 + 1;
                        iArr[i54] = i56;
                        int i76 = (i56 / 3) * 2;
                        int i77 = i3 + 2;
                        objArr[i76] = objArrB[i74];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr[i76 + 1] = objArrB[i77];
                            i3 += 3;
                        } else {
                            i3 = i77;
                        }
                        i54 = i75;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldR4);
                    if ((iCharAt11 & ConstantsKt.DEFAULT_BLOCK_SIZE) == 4096 || i65 > 17) {
                        i16 = i15;
                        iObjectFieldOffset2 = 1048575;
                        i17 = 0;
                    } else {
                        int i78 = i15 + 1;
                        int iCharAt13 = strC.charAt(i15);
                        if (iCharAt13 >= 55296) {
                            int i79 = iCharAt13 & 8191;
                            int i80 = 13;
                            while (true) {
                                i16 = i78 + 1;
                                cCharAt9 = strC.charAt(i78);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i79 |= (cCharAt9 & 8191) << i80;
                                i80 += 13;
                                i78 = i16;
                            }
                            iCharAt13 = i79 | (cCharAt9 << i80);
                        } else {
                            i16 = i78;
                        }
                        int i81 = (iCharAt13 / 32) + (i66 * 2);
                        Object obj3 = objArrB[i81];
                        if (obj3 instanceof Field) {
                            fieldR = (Field) obj3;
                        } else {
                            fieldR = r(cls, (String) obj3);
                            objArrB[i81] = fieldR;
                        }
                        int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldR);
                        i17 = iCharAt13 % 32;
                        iObjectFieldOffset2 = iObjectFieldOffset5;
                    }
                    if (i65 >= 18 && i65 <= 49) {
                        iArr[i53] = iObjectFieldOffset;
                        i53++;
                    }
                }
                i3 = i74;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldR4);
                if ((iCharAt11 & ConstantsKt.DEFAULT_BLOCK_SIZE) == 4096) {
                    i16 = i15;
                    iObjectFieldOffset2 = 1048575;
                    i17 = 0;
                } else {
                    i16 = i15;
                    iObjectFieldOffset2 = 1048575;
                    i17 = 0;
                }
                if (i65 >= 18) {
                    iArr[i53] = iObjectFieldOffset;
                    i53++;
                }
            }
            int i82 = i56 + 1;
            iArr3[i56] = iCharAt10;
            int i83 = i56 + 2;
            String str = strC;
            iArr3[i82] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0 ? 268435456 : 0) | (i65 << 20) | iObjectFieldOffset;
            i56 += 3;
            iArr3[i83] = (i17 << 20) | iObjectFieldOffset2;
            iArr2 = iArr3;
            strC = str;
            length = i14;
            i2 = i16;
            iCharAt = i66;
            c = 55296;
        }
        return new m06(iArr2, objArr, iCharAt2, iCharAt3, xy5Var.a(), z, iArr, iCharAt5, i52, mc2Var, g80Var, c43Var, yo0Var, p90Var);
    }

    public static Field r(Class cls, String str) {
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

    public static List s(sm1 sm1Var, long j) {
        return (List) ca2.c.s(sm1Var, j);
    }

    public static void u(int i, Object obj, h hVar) {
        if (obj instanceof String) {
            hVar.a.v(i, (String) obj);
        } else {
            hVar.a.u(i, (cy3) obj);
        }
    }

    public final void A(Object obj, int i, Object obj2, lj ljVar, qc4 qc4Var) throws dh1 {
        long j = this.a[i + 1] & 1048575;
        zz1 zz1Var = ca2.c;
        Object objS = zz1Var.s(obj, j);
        if (objS == null) {
            this.n.getClass();
            wo woVar = wo.b;
            objS = woVar.isEmpty() ? new wo() : new wo(woVar);
            zz1Var.c(j, obj, objS);
        } else {
            this.n.getClass();
            if (p90.f(objS)) {
                this.n.getClass();
                wo woVar2 = wo.b;
                wo woVar3 = woVar2.isEmpty() ? new wo() : new wo(woVar2);
                this.n.getClass();
                p90.c(woVar3, objS);
                zz1Var.c(j, obj, woVar3);
                objS = woVar3;
            }
        }
        this.n.getClass();
        wo woVar4 = (wo) objS;
        this.n.getClass();
        w76 w76Var = ((m4) obj2).a;
        qc4Var.h(2);
        int iH = qc4Var.a.h(qc4Var.a.y());
        Object objB = w76Var.b;
        Object objB2 = w76Var.d;
        while (true) {
            try {
                int iA = qc4Var.a();
                if (iA == Integer.MAX_VALUE || qc4Var.a.e()) {
                    break;
                }
                if (iA == 1) {
                    objB = qc4Var.b(w76Var.a, null, null);
                } else if (iA != 2) {
                    try {
                        if (!qc4Var.k()) {
                            throw new hr1("Unable to parse map entry.");
                        }
                    } catch (dh1 unused) {
                        if (!qc4Var.k()) {
                            throw new hr1("Unable to parse map entry.");
                        }
                    }
                } else {
                    objB2 = qc4Var.b(w76Var.c, w76Var.d.getClass(), ljVar);
                }
            } catch (Throwable th) {
                qc4Var.a.f(iH);
                throw th;
            }
        }
        woVar4.put(objB, objB2);
        qc4Var.a.f(iH);
    }

    public final void B(Object obj, long j, qc4 qc4Var, f32 f32Var, lj ljVar) throws dh1 {
        int iX;
        List listC = this.l.c(obj, j);
        int i = qc4Var.b;
        if ((i & 7) != 3) {
            int i2 = hr1.b;
            throw new dh1();
        }
        do {
            sm1 sm1VarA = f32Var.a();
            qc4Var.e(sm1VarA, f32Var, ljVar);
            f32Var.b(sm1VarA);
            listC.add(sm1VarA);
            if (qc4Var.a.e() || qc4Var.d != 0) {
                return;
            } else {
                iX = qc4Var.a.x();
            }
        } while (iX == i);
        qc4Var.d = iX;
    }

    public final boolean C(int i, int i2, Object obj) {
        return ca2.c.q(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    public final boolean D(int i, Object obj) {
        int[] iArr = this.a;
        int i2 = iArr[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return ((1 << (i2 >>> 20)) & ca2.c.q(obj, j)) != 0;
        }
        int i3 = iArr[i + 1];
        long j2 = i3 & 1048575;
        switch ((i3 & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(ca2.c.o(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(ca2.c.p(obj, j2)) != 0;
            case 2:
                return ca2.c.r(obj, j2) != 0;
            case 3:
                return ca2.c.r(obj, j2) != 0;
            case 4:
                return ca2.c.q(obj, j2) != 0;
            case 5:
                return ca2.c.r(obj, j2) != 0;
            case 6:
                return ca2.c.q(obj, j2) != 0;
            case 7:
                return ca2.c.k(obj, j2);
            case 8:
                Object objS = ca2.c.s(obj, j2);
                if (objS instanceof String) {
                    return !((String) objS).isEmpty();
                }
                if (objS instanceof cy3) {
                    return !cy3.b.equals(objS);
                }
                throw new IllegalArgumentException();
            case 9:
                return ca2.c.s(obj, j2) != null;
            case 10:
                return !cy3.b.equals(ca2.c.s(obj, j2));
            case 11:
                return ca2.c.q(obj, j2) != 0;
            case 12:
                return ca2.c.q(obj, j2) != 0;
            case 13:
                return ca2.c.q(obj, j2) != 0;
            case 14:
                return ca2.c.r(obj, j2) != 0;
            case 15:
                return ca2.c.q(obj, j2) != 0;
            case 16:
                return ca2.c.r(obj, j2) != 0;
            case 17:
                return ca2.c.s(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean E(sm1 sm1Var, Object obj, int i) {
        return D(i, sm1Var) == D(i, obj);
    }

    public final Object G(int i) {
        return this.b[(i / 3) * 2];
    }

    public final Object H(int i, int i2, Object obj) {
        f32 f32VarO = O(i2);
        if (!C(i, i2, obj)) {
            return f32VarO.a();
        }
        Object object = p.getObject(obj, this.a[i2 + 1] & 1048575);
        if (S(object)) {
            return object;
        }
        sm1 sm1VarA = f32VarO.a();
        if (object != null) {
            f32VarO.a(sm1VarA, object);
        }
        return sm1VarA;
    }

    public final Object I(int i, Object obj) {
        f32 f32VarO = O(i);
        long j = this.a[i + 1] & 1048575;
        if (!D(i, obj)) {
            return f32VarO.a();
        }
        Object object = p.getObject(obj, j);
        if (S(object)) {
            return object;
        }
        sm1 sm1VarA = f32VarO.a();
        if (object != null) {
            f32VarO.a(sm1VarA, object);
        }
        return sm1VarA;
    }

    public final void J(int i, Object obj, Object obj2) {
        if (D(i, obj2)) {
            long j = this.a[i + 1] & 1048575;
            Unsafe unsafe = p;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2);
            }
            f32 f32VarO = O(i);
            if (!D(i, obj)) {
                if (S(object)) {
                    sm1 sm1VarA = f32VarO.a();
                    f32VarO.a(sm1VarA, object);
                    unsafe.putObject(obj, j, sm1VarA);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                Q(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!S(object2)) {
                sm1 sm1VarA2 = f32VarO.a();
                f32VarO.a(sm1VarA2, object2);
                unsafe.putObject(obj, j, sm1VarA2);
                object2 = sm1VarA2;
            }
            f32VarO.a(object2, object);
        }
    }

    public final void K(Object obj, int i, qc4 qc4Var) throws dh1 {
        if ((536870912 & i) != 0) {
            qc4Var.g(this.l.c(obj, i & 1048575), true);
        } else {
            qc4Var.g(this.l.c(obj, i & 1048575), false);
        }
    }

    public final void L(Object obj, h hVar) {
        int i;
        int length = this.a.length;
        Unsafe unsafe = p;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int[] iArr = this.a;
            int i6 = iArr[i4 + 1];
            int i7 = iArr[i4];
            int i8 = (267386880 & i6) >>> 20;
            if (i8 <= 17) {
                int i9 = iArr[i4 + 2];
                int i10 = i9 & i2;
                if (i10 != i3) {
                    i5 = unsafe.getInt(obj, i10);
                    i3 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            long j = i6 & i2;
            switch (i8) {
                case 0:
                    if ((i & i5) != 0) {
                        hVar.a(i7, ca2.c.o(obj, j));
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 1:
                    if ((i & i5) != 0) {
                        hVar.b(i7, ca2.c.p(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 2:
                    if ((i & i5) != 0) {
                        hVar.i(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 3:
                    if ((i & i5) != 0) {
                        hVar.p(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 4:
                    if ((i & i5) != 0) {
                        hVar.k(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 5:
                    if ((i & i5) != 0) {
                        hVar.d(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 6:
                    if ((i & i5) != 0) {
                        hVar.h(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 7:
                    if ((i & i5) != 0) {
                        hVar.g(i7, ca2.c.k(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 8:
                    if ((i & i5) != 0) {
                        u(i7, unsafe.getObject(obj, j), hVar);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 9:
                    if ((i & i5) != 0) {
                        hVar.j(i7, unsafe.getObject(obj, j), O(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 10:
                    if ((i & i5) != 0) {
                        hVar.e(i7, (cy3) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 11:
                    if ((i & i5) != 0) {
                        hVar.q(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 12:
                    if ((i & i5) != 0) {
                        hVar.c(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 13:
                    if ((i & i5) != 0) {
                        hVar.m(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 14:
                    if ((i & i5) != 0) {
                        hVar.l(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 15:
                    if ((i & i5) != 0) {
                        hVar.o(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 16:
                    if ((i & i5) != 0) {
                        hVar.n(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 17:
                    if ((i & i5) != 0) {
                        hVar.f(i7, unsafe.getObject(obj, j), O(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 18:
                    uc2.q(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 19:
                    uc2.C(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 20:
                    uc2.I(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 21:
                    uc2.U(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 22:
                    uc2.F(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 23:
                    uc2.z(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 24:
                    uc2.w(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 25:
                    uc2.i(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 26:
                    uc2.o(this.a[i4], (List) unsafe.getObject(obj, j), hVar);
                    break;
                case 27:
                    uc2.p(this.a[i4], (List) unsafe.getObject(obj, j), hVar, O(i4));
                    break;
                case 28:
                    uc2.g(this.a[i4], (List) unsafe.getObject(obj, j), hVar);
                    break;
                case 29:
                    uc2.T(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 30:
                    uc2.t(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 31:
                    uc2.L(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 32:
                    uc2.O(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 33:
                    uc2.Q(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 34:
                    uc2.S(this.a[i4], (List) unsafe.getObject(obj, j), hVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 35:
                    uc2.q(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case 36:
                    uc2.C(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                    uc2.I(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case 38:
                    uc2.U(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                    uc2.F(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                    uc2.z(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                    uc2.w(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                    uc2.i(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                    uc2.T(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                    uc2.t(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                    uc2.L(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                    uc2.O(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                    uc2.Q(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                    uc2.S(this.a[i4], (List) unsafe.getObject(obj, j), hVar, true);
                    break;
                case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                    uc2.h(this.a[i4], (List) unsafe.getObject(obj, j), hVar, O(i4));
                    break;
                case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                    v(hVar, i7, unsafe.getObject(obj, j), i4);
                    break;
                case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                    if (C(i7, i4, obj)) {
                        hVar.a(i7, ((Double) ca2.c.s(obj, j)).doubleValue());
                    }
                    break;
                case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                    if (C(i7, i4, obj)) {
                        hVar.b(i7, ((Float) ca2.c.s(obj, j)).floatValue());
                    }
                    break;
                case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
                    if (C(i7, i4, obj)) {
                        hVar.i(i7, F(obj, j));
                    }
                    break;
                case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                    if (C(i7, i4, obj)) {
                        hVar.p(i7, F(obj, j));
                    }
                    break;
                case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
                    if (C(i7, i4, obj)) {
                        hVar.k(i7, j(obj, j));
                    }
                    break;
                case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                    if (C(i7, i4, obj)) {
                        hVar.d(i7, F(obj, j));
                    }
                    break;
                case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
                    if (C(i7, i4, obj)) {
                        hVar.h(i7, j(obj, j));
                    }
                    break;
                case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                    if (C(i7, i4, obj)) {
                        hVar.g(i7, ((Boolean) ca2.c.s(obj, j)).booleanValue());
                    }
                    break;
                case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                    if (C(i7, i4, obj)) {
                        u(i7, unsafe.getObject(obj, j), hVar);
                    }
                    break;
                case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                    if (C(i7, i4, obj)) {
                        hVar.j(i7, unsafe.getObject(obj, j), O(i4));
                    }
                    break;
                case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                    if (C(i7, i4, obj)) {
                        hVar.e(i7, (cy3) unsafe.getObject(obj, j));
                    }
                    break;
                case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                    if (C(i7, i4, obj)) {
                        hVar.q(i7, j(obj, j));
                    }
                    break;
                case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
                    if (C(i7, i4, obj)) {
                        hVar.c(i7, j(obj, j));
                    }
                    break;
                case 64:
                    if (C(i7, i4, obj)) {
                        hVar.m(i7, j(obj, j));
                    }
                    break;
                case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                    if (C(i7, i4, obj)) {
                        hVar.l(i7, F(obj, j));
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                    if (C(i7, i4, obj)) {
                        hVar.o(i7, j(obj, j));
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                    if (C(i7, i4, obj)) {
                        hVar.n(i7, F(obj, j));
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
                    if (C(i7, i4, obj)) {
                        hVar.f(i7, unsafe.getObject(obj, j), O(i4));
                    }
                    break;
            }
            i4 += 3;
            i2 = 1048575;
        }
        this.m.getClass();
        ((sm1) obj).unknownFields.e(hVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    public final void M(Object obj, byte[] bArr, int i, int i2, b60 b60Var) throws hr1 {
        int i3;
        Unsafe unsafe;
        int i4;
        int i5;
        Object obj2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iK;
        int i13;
        a91 a91Var;
        int i14;
        int i15;
        int i16;
        int i17;
        int iY;
        Object obj3;
        int i18;
        Unsafe unsafe2;
        Object obj4;
        Unsafe unsafe3;
        this = this;
        Object obj5 = obj;
        bArr = bArr;
        int i19 = i2;
        b60Var = b60Var;
        if (!S(obj5)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj5);
        }
        Unsafe unsafe4 = p;
        int i20 = -1;
        int i21 = 0;
        int iC = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        while (iC < i19) {
            int iE = iC + 1;
            int i26 = bArr[iC];
            if (i26 < 0) {
                iE = zf0.e(i26, bArr, iE, b60Var);
                i26 = b60Var.a;
            }
            int i27 = i26 >>> 3;
            int i28 = i26 & 7;
            if (i27 > i22) {
                int i29 = i23 / 3;
                if (i27 < this.c || i27 > this.d) {
                    i3 = i20;
                } else {
                    i3 = this.i(i27, i29);
                }
            } else if (i27 < this.c || i27 > this.d) {
                i3 = i20;
            } else {
                i3 = this.i(i27, i21);
            }
            if (i3 == i20) {
                unsafe = unsafe4;
                i4 = i26;
                i5 = iE;
                obj2 = obj5;
                i6 = i27;
                i7 = i21;
            } else {
                int[] iArr = this.a;
                int i30 = iArr[i3 + 1];
                int i31 = (i30 & 267386880) >>> 20;
                int i32 = i26;
                int i33 = i3;
                long j = i30 & 1048575;
                if (i31 <= 17) {
                    int i34 = iArr[i33 + 2];
                    int i35 = 1 << (i34 >>> 20);
                    int i36 = i34 & 1048575;
                    int i37 = 1048575;
                    if (i36 != i25) {
                        if (i25 != 1048575) {
                            unsafe4.putInt(obj5, i25, i24);
                            i37 = 1048575;
                        }
                        if (i36 != i37) {
                            i24 = unsafe4.getInt(obj5, i36);
                        }
                        i25 = i36;
                    }
                    switch (i31) {
                        case 0:
                            i15 = i37;
                            byte[] bArr2 = bArr;
                            i16 = i33;
                            i17 = iE;
                            if (i28 == 1) {
                                ca2.f(obj5, j, zf0.a(bArr2, i17));
                                iY = i17 + 8;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i24 |= i35;
                                iC = iY;
                                i6 = i27;
                                i23 = i16;
                                i8 = i2;
                                i19 = i8;
                                obj5 = obj2;
                                i22 = i6;
                                unsafe4 = unsafe;
                                i20 = -1;
                                i21 = 0;
                            }
                            i25 = i25;
                            i4 = i32 == true ? 1 : 0;
                            obj2 = obj5;
                            unsafe = unsafe4;
                            i25 = i25;
                            i5 = i17;
                            i6 = i27;
                            i7 = i16;
                            break;
                        case 1:
                            i15 = i37;
                            byte[] bArr3 = bArr;
                            i16 = i33;
                            i17 = iE;
                            if (i28 == 5) {
                                ca2.g(obj5, j, zf0.t(bArr3, i17));
                                iY = i17 + 4;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i24 |= i35;
                                iC = iY;
                                i6 = i27;
                                i23 = i16;
                                i8 = i2;
                                i19 = i8;
                                obj5 = obj2;
                                i22 = i6;
                                unsafe4 = unsafe;
                                i20 = -1;
                                i21 = 0;
                            }
                            i25 = i25;
                            i4 = i32 == true ? 1 : 0;
                            obj2 = obj5;
                            unsafe = unsafe4;
                            i25 = i25;
                            i5 = i17;
                            i6 = i27;
                            i7 = i16;
                            break;
                        case 2:
                        case 3:
                            i15 = i37;
                            byte[] bArr4 = bArr;
                            i16 = i33;
                            i17 = iE;
                            if (i28 == 0) {
                                iY = zf0.y(bArr4, i17, b60Var);
                                Unsafe unsafe5 = unsafe4;
                                Object obj6 = obj5;
                                unsafe5.putLong(obj6, j, b60Var.b);
                                unsafe4 = unsafe5;
                                obj5 = obj6;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i24 |= i35;
                                iC = iY;
                                i6 = i27;
                                i23 = i16;
                                i8 = i2;
                                i19 = i8;
                                obj5 = obj2;
                                i22 = i6;
                                unsafe4 = unsafe;
                                i20 = -1;
                                i21 = 0;
                            }
                            i25 = i25;
                            i4 = i32 == true ? 1 : 0;
                            obj2 = obj5;
                            unsafe = unsafe4;
                            i25 = i25;
                            i5 = i17;
                            i6 = i27;
                            i7 = i16;
                            break;
                        case 4:
                        case 11:
                            i15 = i37;
                            byte[] bArr5 = bArr;
                            i16 = i33;
                            i17 = iE;
                            if (i28 == 0) {
                                iY = zf0.v(bArr5, i17, b60Var);
                                unsafe4.putInt(obj5, j, b60Var.a);
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i24 |= i35;
                                iC = iY;
                                i6 = i27;
                                i23 = i16;
                                i8 = i2;
                                i19 = i8;
                                obj5 = obj2;
                                i22 = i6;
                                unsafe4 = unsafe;
                                i20 = -1;
                                i21 = 0;
                            }
                            i25 = i25;
                            i4 = i32 == true ? 1 : 0;
                            obj2 = obj5;
                            unsafe = unsafe4;
                            i25 = i25;
                            i5 = i17;
                            i6 = i27;
                            i7 = i16;
                            break;
                        case 5:
                        case 14:
                            int i38 = iE;
                            Object obj7 = obj5;
                            i15 = i37;
                            byte[] bArr6 = bArr;
                            i16 = i33;
                            Unsafe unsafe6 = unsafe4;
                            if (i28 != 1) {
                                unsafe4 = unsafe6;
                                i17 = i38;
                                obj5 = obj7;
                                i25 = i25;
                                i4 = i32 == true ? 1 : 0;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i5 = i17;
                                i6 = i27;
                                i7 = i16;
                            } else {
                                unsafe6.putLong(obj, j, zf0.s(bArr6, i38));
                                unsafe4 = unsafe6;
                                obj5 = obj;
                                iY = i38 + 8;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i24 |= i35;
                                iC = iY;
                                i6 = i27;
                                i23 = i16;
                                i8 = i2;
                                i19 = i8;
                                obj5 = obj2;
                                i22 = i6;
                                unsafe4 = unsafe;
                                i20 = -1;
                                i21 = 0;
                            }
                            break;
                        case 6:
                        case 13:
                            int i39 = iE;
                            obj3 = obj5;
                            i18 = i39;
                            i15 = i37;
                            byte[] bArr7 = bArr;
                            i16 = i33;
                            unsafe2 = unsafe4;
                            if (i28 == 5) {
                                unsafe2.putInt(obj3, j, zf0.m(bArr7, i18));
                                iY = i18 + 4;
                                obj5 = obj3;
                                unsafe4 = unsafe2;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i24 |= i35;
                                iC = iY;
                                i6 = i27;
                                i23 = i16;
                                i8 = i2;
                                i19 = i8;
                                obj5 = obj2;
                                i22 = i6;
                                unsafe4 = unsafe;
                                i20 = -1;
                                i21 = 0;
                            }
                            unsafe4 = unsafe2;
                            i25 = i25;
                            i17 = i18;
                            obj5 = obj3;
                            i4 = i32 == true ? 1 : 0;
                            obj2 = obj5;
                            unsafe = unsafe4;
                            i25 = i25;
                            i5 = i17;
                            i6 = i27;
                            i7 = i16;
                            break;
                        case 7:
                            int i40 = iE;
                            obj3 = obj5;
                            i18 = i40;
                            i15 = i37;
                            byte[] bArr8 = bArr;
                            i16 = i33;
                            unsafe2 = unsafe4;
                            if (i28 == 0) {
                                iY = zf0.y(bArr8, i18, b60Var);
                                ca2.j(obj3, j, b60Var.b != 0);
                                obj5 = obj3;
                                unsafe4 = unsafe2;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i24 |= i35;
                                iC = iY;
                                i6 = i27;
                                i23 = i16;
                                i8 = i2;
                                i19 = i8;
                                obj5 = obj2;
                                i22 = i6;
                                unsafe4 = unsafe;
                                i20 = -1;
                                i21 = 0;
                            }
                            unsafe4 = unsafe2;
                            i25 = i25;
                            i17 = i18;
                            obj5 = obj3;
                            i4 = i32 == true ? 1 : 0;
                            obj2 = obj5;
                            unsafe = unsafe4;
                            i25 = i25;
                            i5 = i17;
                            i6 = i27;
                            i7 = i16;
                            break;
                        case 8:
                            int i41 = iE;
                            obj3 = obj5;
                            i18 = i41;
                            i15 = i37;
                            byte[] bArr9 = bArr;
                            i16 = i33;
                            unsafe2 = unsafe4;
                            if (i28 == 2) {
                                iY = (536870912 & i30) == 0 ? zf0.n(bArr9, i18, b60Var) : zf0.q(bArr9, i18, b60Var);
                                unsafe2.putObject(obj3, j, b60Var.c);
                                obj5 = obj3;
                                unsafe4 = unsafe2;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i24 |= i35;
                                iC = iY;
                                i6 = i27;
                                i23 = i16;
                                i8 = i2;
                                i19 = i8;
                                obj5 = obj2;
                                i22 = i6;
                                unsafe4 = unsafe;
                                i20 = -1;
                                i21 = 0;
                            }
                            unsafe4 = unsafe2;
                            i25 = i25;
                            i17 = i18;
                            obj5 = obj3;
                            i4 = i32 == true ? 1 : 0;
                            obj2 = obj5;
                            unsafe = unsafe4;
                            i25 = i25;
                            i5 = i17;
                            i6 = i27;
                            i7 = i16;
                            break;
                        case 9:
                            obj4 = obj5;
                            Unsafe unsafe7 = unsafe4;
                            i15 = i37;
                            i16 = i33;
                            if (i28 != 2) {
                                unsafe4 = unsafe7;
                                obj5 = obj4;
                                i17 = iE;
                                i4 = i32 == true ? 1 : 0;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i5 = i17;
                                i6 = i27;
                                i7 = i16;
                            } else {
                                Object objI = this.I(i16, obj4);
                                byte[] bArr10 = bArr;
                                int iH = zf0.h(objI, this.O(i16), bArr10, iE, i19, b60Var);
                                this.V(i16, obj4, objI);
                                i24 |= i35;
                                iC = iH;
                                unsafe4 = unsafe7;
                                bArr = bArr10;
                                i22 = i27;
                                obj5 = obj4;
                                i23 = i16;
                                i20 = -1;
                                i21 = 0;
                                i19 = i2;
                            }
                            break;
                        case 10:
                            obj4 = obj5;
                            unsafe3 = unsafe4;
                            i15 = i37;
                            i16 = i33;
                            if (i28 == 2) {
                                iY = zf0.i(bArr, iE, b60Var);
                                unsafe3.putObject(obj4, j, b60Var.c);
                                unsafe4 = unsafe3;
                                obj5 = obj4;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i24 |= i35;
                                iC = iY;
                                i6 = i27;
                                i23 = i16;
                                i8 = i2;
                                i19 = i8;
                                obj5 = obj2;
                                i22 = i6;
                                unsafe4 = unsafe;
                                i20 = -1;
                                i21 = 0;
                            }
                            unsafe4 = unsafe3;
                            obj5 = obj4;
                            i17 = iE;
                            i4 = i32 == true ? 1 : 0;
                            obj2 = obj5;
                            unsafe = unsafe4;
                            i25 = i25;
                            i5 = i17;
                            i6 = i27;
                            i7 = i16;
                            break;
                        case 12:
                            obj4 = obj5;
                            unsafe3 = unsafe4;
                            i15 = i37;
                            i16 = i33;
                            if (i28 == 0) {
                                iY = zf0.v(bArr, iE, b60Var);
                                unsafe3.putInt(obj4, j, b60Var.a);
                                unsafe4 = unsafe3;
                                obj5 = obj4;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i24 |= i35;
                                iC = iY;
                                i6 = i27;
                                i23 = i16;
                                i8 = i2;
                                i19 = i8;
                                obj5 = obj2;
                                i22 = i6;
                                unsafe4 = unsafe;
                                i20 = -1;
                                i21 = 0;
                            }
                            unsafe4 = unsafe3;
                            obj5 = obj4;
                            i17 = iE;
                            i4 = i32 == true ? 1 : 0;
                            obj2 = obj5;
                            unsafe = unsafe4;
                            i25 = i25;
                            i5 = i17;
                            i6 = i27;
                            i7 = i16;
                            break;
                        case 15:
                            obj4 = obj5;
                            unsafe3 = unsafe4;
                            i15 = i37;
                            i16 = i33;
                            if (i28 == 0) {
                                iY = zf0.v(bArr, iE, b60Var);
                                unsafe3.putInt(obj4, j, jr3.d(b60Var.a));
                                unsafe4 = unsafe3;
                                obj5 = obj4;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i24 |= i35;
                                iC = iY;
                                i6 = i27;
                                i23 = i16;
                                i8 = i2;
                                i19 = i8;
                                obj5 = obj2;
                                i22 = i6;
                                unsafe4 = unsafe;
                                i20 = -1;
                                i21 = 0;
                            }
                            unsafe4 = unsafe3;
                            obj5 = obj4;
                            i17 = iE;
                            i4 = i32 == true ? 1 : 0;
                            obj2 = obj5;
                            unsafe = unsafe4;
                            i25 = i25;
                            i5 = i17;
                            i6 = i27;
                            i7 = i16;
                            break;
                        case 16:
                            if (i28 != 0) {
                                i15 = i37;
                                i16 = i33;
                                i17 = iE;
                                i4 = i32 == true ? 1 : 0;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i5 = i17;
                                i6 = i27;
                                i7 = i16;
                            } else {
                                iY = zf0.y(bArr, iE, b60Var);
                                Unsafe unsafe8 = unsafe4;
                                Object obj8 = obj5;
                                i15 = i37;
                                i16 = i33;
                                unsafe8.putLong(obj8, j, jr3.b(b60Var.b));
                                unsafe4 = unsafe8;
                                obj5 = obj8;
                                obj2 = obj5;
                                unsafe = unsafe4;
                                i25 = i25;
                                i24 |= i35;
                                iC = iY;
                                i6 = i27;
                                i23 = i16;
                                i8 = i2;
                                i19 = i8;
                                obj5 = obj2;
                                i22 = i6;
                                unsafe4 = unsafe;
                                i20 = -1;
                                i21 = 0;
                            }
                            break;
                        default:
                            i15 = i37;
                            i16 = i33;
                            i17 = iE;
                            i4 = i32 == true ? 1 : 0;
                            obj2 = obj5;
                            unsafe = unsafe4;
                            i25 = i25;
                            i5 = i17;
                            i6 = i27;
                            i7 = i16;
                            break;
                    }
                } else {
                    byte[] bArr11 = bArr;
                    int i42 = iE;
                    if (i31 == 27) {
                        if (i28 == 2) {
                            a91 a91Var2 = (a91) ((b75) unsafe4.getObject(obj5, j));
                            if (!a91Var2.d()) {
                                int size = a91Var2.size();
                                if (size == 0) {
                                    a91Var = a91Var2;
                                    i14 = 10;
                                } else {
                                    a91Var = a91Var2;
                                    i14 = size * 2;
                                }
                                b75 b75VarC = a91Var2.c(i14);
                                unsafe4.putObject(obj5, j, b75VarC);
                                a91Var = b75VarC;
                            }
                            a91Var = a91Var2;
                            int iL = zf0.l(this.O(i33), i32 == true ? 1 : 0, bArr11, i42, i2, a91Var, b60Var);
                            obj2 = obj;
                            i8 = i2;
                            iC = iL;
                            i6 = i27;
                            i23 = i33;
                            unsafe = unsafe4;
                        } else {
                            i11 = i32 == true ? 1 : 0;
                            unsafe = unsafe4;
                            i10 = i25;
                            i6 = i27;
                            i7 = i33;
                            i9 = i42;
                        }
                        i19 = i8;
                        obj5 = obj2;
                        i22 = i6;
                        unsafe4 = unsafe;
                        i20 = -1;
                        i21 = 0;
                    } else {
                        Unsafe unsafe9 = unsafe4;
                        i9 = i42;
                        if (i31 <= 49) {
                            i10 = i25;
                            i6 = i27;
                            unsafe = unsafe9;
                            int iL2 = this.l(obj, bArr, i9, i2, i32 == true ? 1 : 0, i28, i33, i30, i31, j, b60Var);
                            i7 = i33;
                            i12 = i24;
                            if (iL2 != i9) {
                                iC = iL2;
                                obj2 = obj;
                                i19 = i2;
                                obj5 = obj2;
                                i23 = i7;
                                i25 = i10;
                                i22 = i6;
                                unsafe4 = unsafe;
                                i24 = i12;
                            } else {
                                iK = iL2;
                                i13 = i32 == true ? 1 : 0;
                                obj2 = obj;
                                i4 = i13;
                                i5 = iK;
                                i25 = i10;
                                i24 = i12;
                            }
                        } else {
                            i10 = i25;
                            i6 = i27;
                            i7 = i33;
                            i11 = i32 == true ? 1 : 0;
                            unsafe = unsafe9;
                            if (i31 != 50) {
                                i12 = i24;
                                iK = k(obj, bArr, i9, i2, i11 == true ? 1 : 0, i6, i28, i30, i31, j, i7, b60Var);
                                i13 = i11 == true ? 1 : 0;
                                obj2 = obj;
                                if (iK != i9) {
                                    iC = iK;
                                    i19 = i2;
                                    obj5 = obj2;
                                    i23 = i7;
                                    i25 = i10;
                                    i22 = i6;
                                    unsafe4 = unsafe;
                                    i24 = i12;
                                }
                                i4 = i13;
                                i5 = iK;
                                i25 = i10;
                                i24 = i12;
                            } else if (i28 == 2) {
                                int iM = m(obj, bArr, i9, i2, i7, j, b60Var);
                                if (iM != i9) {
                                    iC = iM;
                                    i12 = i24;
                                    obj2 = obj;
                                    i19 = i2;
                                    obj5 = obj2;
                                    i23 = i7;
                                    i25 = i10;
                                    i22 = i6;
                                    unsafe4 = unsafe;
                                    i24 = i12;
                                } else {
                                    iK = iM;
                                    i13 = i11 == true ? 1 : 0;
                                    i12 = i24;
                                    obj2 = obj;
                                    i4 = i13;
                                    i5 = iK;
                                    i25 = i10;
                                    i24 = i12;
                                }
                            }
                        }
                        i20 = -1;
                        i21 = 0;
                    }
                    obj2 = obj;
                    i5 = i9;
                    i4 = i11;
                    i25 = i10;
                }
            }
            sm1 sm1Var = (sm1) obj2;
            du2 du2VarF = sm1Var.unknownFields;
            if (du2VarF == du2.f) {
                du2VarF = du2.f();
                sm1Var.unknownFields = du2VarF;
            }
            i8 = i2;
            iC = zf0.c(i4 == true ? 1 : 0, bArr, i5, i2, du2VarF, b60Var);
            i23 = i7;
            i19 = i8;
            obj5 = obj2;
            i22 = i6;
            unsafe4 = unsafe;
            i20 = -1;
            i21 = 0;
        }
        Object obj9 = obj5;
        Unsafe unsafe10 = unsafe4;
        int i43 = i19;
        int i44 = i25;
        int i45 = i24;
        if (i44 != 1048575) {
            unsafe10.putInt(obj9, i44, i45);
        }
        if (iC != i43) {
            throw hr1.b();
        }
    }

    public final int N(sm1 sm1Var) {
        int i;
        int iP;
        int iV;
        int iP2;
        Unsafe unsafe = p;
        int i2 = 0;
        int iA = 0;
        int i3 = 0;
        int i4 = 1048575;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                this.m.getClass();
                return sm1Var.unknownFields.a() + iA;
            }
            int i5 = iArr[i2 + 1];
            int i6 = iArr[i2];
            int i7 = (267386880 & i5) >>> 20;
            if (i7 <= 17) {
                int i8 = iArr[i2 + 2];
                int i9 = i8 & 1048575;
                i = 1 << (i8 >>> 20);
                if (i9 != i4) {
                    i3 = unsafe.getInt(sm1Var, i9);
                    i4 = i9;
                }
            } else {
                i = 0;
            }
            long j = i5 & 1048575;
            switch (i7) {
                case 0:
                    if ((i & i3) != 0) {
                        iP = l26.p(i6);
                        iA = iP + iA;
                    }
                    break;
                case 1:
                    if ((i & i3) != 0) {
                        iP = l26.J(i6);
                        iA = iP + iA;
                    }
                    break;
                case 2:
                    if ((i & i3) != 0) {
                        iP = l26.d(i6, unsafe.getLong(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case 3:
                    if ((i & i3) != 0) {
                        iP = l26.A(i6, unsafe.getLong(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case 4:
                    if ((i & i3) != 0) {
                        iP = l26.q(i6, unsafe.getInt(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case 5:
                    if ((i & i3) != 0) {
                        iP = l26.G(i6);
                        iA = iP + iA;
                    }
                    break;
                case 6:
                    if ((i & i3) != 0) {
                        iP = l26.C(i6);
                        iA = iP + iA;
                    }
                    break;
                case 7:
                    if ((i & i3) != 0) {
                        iP = l26.b(i6);
                        iA = iP + iA;
                    }
                    break;
                case 8:
                    if ((i & i3) != 0) {
                        Object object = unsafe.getObject(sm1Var, j);
                        iP = object instanceof cy3 ? l26.f(i6, (cy3) object) : l26.g(i6, (String) object);
                        iA = iP + iA;
                    }
                    break;
                case 9:
                    if ((i & i3) != 0) {
                        iP = uc2.a(i6, unsafe.getObject(sm1Var, j), O(i2));
                        iA = iP + iA;
                    }
                    break;
                case 10:
                    if ((i & i3) != 0) {
                        iP = l26.f(i6, (cy3) unsafe.getObject(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case 11:
                    if ((i & i3) != 0) {
                        iP = l26.D(i6, unsafe.getInt(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case 12:
                    if ((i & i3) != 0) {
                        iP = l26.c(i6, unsafe.getInt(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case 13:
                    if ((i & i3) != 0) {
                        iP = l26.L(i6);
                        iA = iP + iA;
                    }
                    break;
                case 14:
                    if ((i & i3) != 0) {
                        iP = l26.N(i6);
                        iA = iP + iA;
                    }
                    break;
                case 15:
                    if ((i & i3) != 0) {
                        iP = l26.z(i6, unsafe.getInt(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case 16:
                    if ((i & i3) != 0) {
                        iP = l26.r(i6, unsafe.getLong(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case 17:
                    if ((i & i3) != 0) {
                        iP = l26.e(i6, (t40) unsafe.getObject(sm1Var, j), O(i2));
                        iA = iP + iA;
                    }
                    break;
                case 18:
                    iP = uc2.x(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 19:
                    iP = uc2.u(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 20:
                    iP = uc2.D(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 21:
                    iP = uc2.R(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 22:
                    iP = uc2.A(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 23:
                    iP = uc2.x(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 24:
                    iP = uc2.u(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 25:
                    iP = uc2.b(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 26:
                    iP = uc2.M(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 27:
                    iP = uc2.m(i6, (List) unsafe.getObject(sm1Var, j), O(i2));
                    iA = iP + iA;
                    break;
                case 28:
                    iP = uc2.l(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 29:
                    iP = uc2.P(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 30:
                    iP = uc2.r(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 31:
                    iP = uc2.u(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 32:
                    iP = uc2.x(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 33:
                    iP = uc2.G(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 34:
                    iP = uc2.J(i6, (List) unsafe.getObject(sm1Var, j));
                    iA = iP + iA;
                    break;
                case 35:
                    iV = uc2.v((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case 36:
                    iV = uc2.s((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                    iV = uc2.B((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case 38:
                    iV = uc2.N((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                    iV = uc2.y((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                    iV = uc2.v((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                    iV = uc2.s((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                    iV = uc2.d((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                    iV = uc2.K((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                    iV = uc2.n((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                    iV = uc2.s((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                    iV = uc2.v((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                    iV = uc2.E((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                    iV = uc2.H((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i6);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                    iP = uc2.c(i6, (List) unsafe.getObject(sm1Var, j), O(i2));
                    iA = iP + iA;
                    break;
                case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                    p90 p90Var = this.n;
                    Object object2 = unsafe.getObject(sm1Var, j);
                    Object objG = G(i2);
                    p90Var.getClass();
                    iP = p90.a(i6, object2, objG);
                    iA = iP + iA;
                    break;
                case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.p(i6);
                        iA = iP + iA;
                    }
                    break;
                case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.J(i6);
                        iA = iP + iA;
                    }
                    break;
                case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.d(i6, F(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.A(i6, F(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.q(i6, j(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.G(i6);
                        iA = iP + iA;
                    }
                    break;
                case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.C(i6);
                        iA = iP + iA;
                    }
                    break;
                case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.b(i6);
                        iA = iP + iA;
                    }
                    break;
                case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                    if (C(i6, i2, sm1Var)) {
                        Object object3 = unsafe.getObject(sm1Var, j);
                        iP = object3 instanceof cy3 ? l26.f(i6, (cy3) object3) : l26.g(i6, (String) object3);
                        iA = iP + iA;
                    }
                    break;
                case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = uc2.a(i6, unsafe.getObject(sm1Var, j), O(i2));
                        iA = iP + iA;
                    }
                    break;
                case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.f(i6, (cy3) unsafe.getObject(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.D(i6, j(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.c(i6, j(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case 64:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.L(i6);
                        iA = iP + iA;
                    }
                    break;
                case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.N(i6);
                        iA = iP + iA;
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.z(i6, j(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.r(i6, F(sm1Var, j));
                        iA = iP + iA;
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
                    if (C(i6, i2, sm1Var)) {
                        iP = l26.e(i6, (t40) unsafe.getObject(sm1Var, j), O(i2));
                        iA = iP + iA;
                    }
                    break;
            }
            i2 += 3;
        }
    }

    public final f32 O(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        f32 f32Var = (f32) objArr[i2];
        if (f32Var != null) {
            return f32Var;
        }
        f32 f32VarA = xo.c.a((Class) objArr[i2 + 1]);
        this.b[i2] = f32VarA;
        return f32VarA;
    }

    public final void P(int i, int i2, Object obj) {
        ca2.c.g(obj, this.a[i2 + 2] & 1048575, i);
    }

    public final void Q(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        zz1 zz1Var = ca2.c;
        zz1Var.g(obj, j, (1 << (i2 >>> 20)) | zz1Var.q(obj, j));
    }

    public final void R(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (C(i2, i, obj2)) {
            long j = this.a[i + 1] & 1048575;
            Unsafe unsafe = p;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2);
            }
            f32 f32VarO = O(i);
            if (!C(i2, i, obj)) {
                if (S(object)) {
                    sm1 sm1VarA = f32VarO.a();
                    f32VarO.a(sm1VarA, object);
                    unsafe.putObject(obj, j, sm1VarA);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                P(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!S(object2)) {
                sm1 sm1VarA2 = f32VarO.a();
                f32VarO.a(sm1VarA2, object2);
                unsafe.putObject(obj, j, sm1VarA2);
                object2 = sm1VarA2;
            }
            f32VarO.a(object2, object);
        }
    }

    public final int T(sm1 sm1Var) {
        int iP;
        int iV;
        int iP2;
        Unsafe unsafe = p;
        int i = 0;
        int iA = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.m.getClass();
                return sm1Var.unknownFields.a() + iA;
            }
            int i2 = iArr[i + 1];
            int i3 = (267386880 & i2) >>> 20;
            int i4 = iArr[i];
            long j = i2 & 1048575;
            if (i3 >= mp0.DOUBLE_LIST_PACKED.a() && i3 <= mp0.SINT64_LIST_PACKED.a()) {
                int i5 = this.a[i + 2];
            }
            switch (i3) {
                case 0:
                    if (D(i, sm1Var)) {
                        iP = l26.p(i4);
                        iA += iP;
                    }
                    break;
                case 1:
                    if (D(i, sm1Var)) {
                        iP = l26.J(i4);
                        iA += iP;
                    }
                    break;
                case 2:
                    if (D(i, sm1Var)) {
                        iP = l26.d(i4, ca2.n(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case 3:
                    if (D(i, sm1Var)) {
                        iP = l26.A(i4, ca2.n(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case 4:
                    if (D(i, sm1Var)) {
                        iP = l26.q(i4, ca2.b(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case 5:
                    if (D(i, sm1Var)) {
                        iP = l26.G(i4);
                        iA += iP;
                    }
                    break;
                case 6:
                    if (D(i, sm1Var)) {
                        iP = l26.C(i4);
                        iA += iP;
                    }
                    break;
                case 7:
                    if (D(i, sm1Var)) {
                        iP = l26.b(i4);
                        iA += iP;
                    }
                    break;
                case 8:
                    if (D(i, sm1Var)) {
                        Object objP = ca2.p(sm1Var, j);
                        iP = objP instanceof cy3 ? l26.f(i4, (cy3) objP) : l26.g(i4, (String) objP);
                        iA += iP;
                    }
                    break;
                case 9:
                    if (D(i, sm1Var)) {
                        iP = uc2.a(i4, ca2.p(sm1Var, j), O(i));
                        iA += iP;
                    }
                    break;
                case 10:
                    if (D(i, sm1Var)) {
                        iP = l26.f(i4, (cy3) ca2.p(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case 11:
                    if (D(i, sm1Var)) {
                        iP = l26.D(i4, ca2.b(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case 12:
                    if (D(i, sm1Var)) {
                        iP = l26.c(i4, ca2.b(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case 13:
                    if (D(i, sm1Var)) {
                        iP = l26.L(i4);
                        iA += iP;
                    }
                    break;
                case 14:
                    if (D(i, sm1Var)) {
                        iP = l26.N(i4);
                        iA += iP;
                    }
                    break;
                case 15:
                    if (D(i, sm1Var)) {
                        iP = l26.z(i4, ca2.b(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case 16:
                    if (D(i, sm1Var)) {
                        iP = l26.r(i4, ca2.n(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case 17:
                    if (D(i, sm1Var)) {
                        iP = l26.e(i4, (t40) ca2.p(sm1Var, j), O(i));
                        iA += iP;
                    }
                    break;
                case 18:
                    iP = uc2.x(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 19:
                    iP = uc2.u(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 20:
                    iP = uc2.D(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 21:
                    iP = uc2.R(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 22:
                    iP = uc2.A(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 23:
                    iP = uc2.x(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 24:
                    iP = uc2.u(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 25:
                    iP = uc2.b(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 26:
                    iP = uc2.M(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 27:
                    iP = uc2.m(i4, s(sm1Var, j), O(i));
                    iA += iP;
                    break;
                case 28:
                    iP = uc2.l(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 29:
                    iP = uc2.P(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 30:
                    iP = uc2.r(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 31:
                    iP = uc2.u(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 32:
                    iP = uc2.x(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 33:
                    iP = uc2.G(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 34:
                    iP = uc2.J(i4, s(sm1Var, j));
                    iA += iP;
                    break;
                case 35:
                    iV = uc2.v((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case 36:
                    iV = uc2.s((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                    iV = uc2.B((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case 38:
                    iV = uc2.N((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                    iV = uc2.y((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                    iV = uc2.v((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                    iV = uc2.s((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                    iV = uc2.d((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                    iV = uc2.K((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                    iV = uc2.n((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                    iV = uc2.s((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                    iV = uc2.v((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                    iV = uc2.E((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                    iV = uc2.H((List) unsafe.getObject(sm1Var, j));
                    if (iV > 0) {
                        iP2 = l26.P(i4);
                        iA = lz.a(iV, iP2, iV, iA);
                    }
                    break;
                case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                    iP = uc2.c(i4, s(sm1Var, j), O(i));
                    iA += iP;
                    break;
                case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                    p90 p90Var = this.n;
                    Object objP2 = ca2.p(sm1Var, j);
                    Object objG = G(i);
                    p90Var.getClass();
                    iP = p90.a(i4, objP2, objG);
                    iA += iP;
                    break;
                case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.p(i4);
                        iA += iP;
                    }
                    break;
                case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.J(i4);
                        iA += iP;
                    }
                    break;
                case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.d(i4, F(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.A(i4, F(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.q(i4, j(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.G(i4);
                        iA += iP;
                    }
                    break;
                case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.C(i4);
                        iA += iP;
                    }
                    break;
                case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.b(i4);
                        iA += iP;
                    }
                    break;
                case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                    if (C(i4, i, sm1Var)) {
                        Object objP3 = ca2.p(sm1Var, j);
                        iP = objP3 instanceof cy3 ? l26.f(i4, (cy3) objP3) : l26.g(i4, (String) objP3);
                        iA += iP;
                    }
                    break;
                case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                    if (C(i4, i, sm1Var)) {
                        iP = uc2.a(i4, ca2.p(sm1Var, j), O(i));
                        iA += iP;
                    }
                    break;
                case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.f(i4, (cy3) ca2.p(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.D(i4, j(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.c(i4, j(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case 64:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.L(i4);
                        iA += iP;
                    }
                    break;
                case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.N(i4);
                        iA += iP;
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.z(i4, j(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.r(i4, F(sm1Var, j));
                        iA += iP;
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
                    if (C(i4, i, sm1Var)) {
                        iP = l26.e(i4, (t40) ca2.p(sm1Var, j), O(i));
                        iA += iP;
                    }
                    break;
            }
            i += 3;
        }
    }

    public final void V(int i, Object obj, Object obj2) {
        p.putObject(obj, this.a[i + 1] & 1048575, obj2);
        Q(i, obj);
    }

    public final int X(int i) {
        return this.a[i + 1];
    }

    @Override // com.snap.camerakit.internal.f32
    public final sm1 a() {
        mc2 mc2Var = this.k;
        t40 t40Var = this.e;
        mc2Var.getClass();
        return ((sm1) t40Var).r();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063 A[SYNTHETIC] */
    @Override // com.snap.camerakit.internal.f32
    public final void b(Object obj) {
        if (S(obj)) {
            if (obj instanceof sm1) {
                sm1 sm1Var = (sm1) obj;
                sm1Var.m();
                sm1Var.l();
                sm1Var.q();
            }
            int length = this.a.length;
            for (int i = 0; i < length; i += 3) {
                int i2 = this.a[i + 1];
                long j = 1048575 & i2;
                int i3 = (i2 & 267386880) >>> 20;
                if (i3 != 9) {
                    switch (i3) {
                        case 17:
                            if (D(i, obj)) {
                                O(i).b(p.getObject(obj, j));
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
                        case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                        case 38:
                        case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                        case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                        case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                        case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                        case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                        case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                        case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                        case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                        case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                        case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                        case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                            this.l.b(obj, j);
                            break;
                        case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                            Unsafe unsafe = p;
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                this.n.getClass();
                                unsafe.putObject(obj, j, p90.g(object));
                            }
                            break;
                    }
                } else if (D(i, obj)) {
                    O(i).b(p.getObject(obj, j));
                }
            }
            this.m.getClass();
            c43.d(obj);
        }
    }

    @Override // com.snap.camerakit.internal.f32
    public final void c(Object obj, h hVar) {
        hVar.getClass();
        if (o30.ASCENDING == o30.DESCENDING) {
            this.m.getClass();
            ((sm1) obj).unknownFields.e(hVar);
            for (int length = this.a.length - 3; length >= 0; length -= 3) {
                int[] iArr = this.a;
                int i = iArr[length + 1];
                int i2 = iArr[length];
                switch ((i & 267386880) >>> 20) {
                    case 0:
                        if (D(length, obj)) {
                            hVar.a(i2, ca2.c.o(obj, i & 1048575));
                        }
                        break;
                    case 1:
                        if (D(length, obj)) {
                            hVar.b(i2, ca2.c.p(obj, i & 1048575));
                        }
                        break;
                    case 2:
                        if (D(length, obj)) {
                            hVar.a.I(i2, ca2.c.r(obj, i & 1048575));
                        }
                        break;
                    case 3:
                        if (D(length, obj)) {
                            hVar.a.I(i2, ca2.c.r(obj, i & 1048575));
                        }
                        break;
                    case 4:
                        if (D(length, obj)) {
                            hVar.a.K(i2, ca2.c.q(obj, i & 1048575));
                        }
                        break;
                    case 5:
                        if (D(length, obj)) {
                            hVar.a.E(i2, ca2.c.r(obj, i & 1048575));
                        }
                        break;
                    case 6:
                        if (D(length, obj)) {
                            hVar.a.H(i2, ca2.c.q(obj, i & 1048575));
                        }
                        break;
                    case 7:
                        if (D(length, obj)) {
                            hVar.a.l(i2, ca2.c.k(obj, i & 1048575));
                        }
                        break;
                    case 8:
                        if (D(length, obj)) {
                            u(i2, ca2.c.s(obj, i & 1048575), hVar);
                        }
                        break;
                    case 9:
                        if (D(length, obj)) {
                            hVar.a.t(i2, (t40) ca2.c.s(obj, i & 1048575), O(length));
                        }
                        break;
                    case 10:
                        if (D(length, obj)) {
                            hVar.a.u(i2, (cy3) ca2.c.s(obj, i & 1048575));
                        }
                        break;
                    case 11:
                        if (D(length, obj)) {
                            hVar.a.O(i2, ca2.c.q(obj, i & 1048575));
                        }
                        break;
                    case 12:
                        if (D(length, obj)) {
                            hVar.a.K(i2, ca2.c.q(obj, i & 1048575));
                        }
                        break;
                    case 13:
                        if (D(length, obj)) {
                            hVar.a.H(i2, ca2.c.q(obj, i & 1048575));
                        }
                        break;
                    case 14:
                        if (D(length, obj)) {
                            hVar.a.E(i2, ca2.c.r(obj, i & 1048575));
                        }
                        break;
                    case 15:
                        if (D(length, obj)) {
                            hVar.o(i2, ca2.c.q(obj, i & 1048575));
                        }
                        break;
                    case 16:
                        if (D(length, obj)) {
                            hVar.n(i2, ca2.c.r(obj, i & 1048575));
                        }
                        break;
                    case 17:
                        if (D(length, obj)) {
                            hVar.f(i2, ca2.c.s(obj, i & 1048575), O(length));
                        }
                        break;
                    case 18:
                        uc2.q(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 19:
                        uc2.C(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 20:
                        uc2.I(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 21:
                        uc2.U(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 22:
                        uc2.F(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 23:
                        uc2.z(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 24:
                        uc2.w(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 25:
                        uc2.i(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 26:
                        uc2.o(i2, (List) ca2.c.s(obj, i & 1048575), hVar);
                        break;
                    case 27:
                        uc2.p(i2, (List) ca2.c.s(obj, i & 1048575), hVar, O(length));
                        break;
                    case 28:
                        uc2.g(i2, (List) ca2.c.s(obj, i & 1048575), hVar);
                        break;
                    case 29:
                        uc2.T(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 30:
                        uc2.t(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 31:
                        uc2.L(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 32:
                        uc2.O(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 33:
                        uc2.Q(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 34:
                        uc2.S(i2, (List) ca2.c.s(obj, i & 1048575), hVar, false);
                        break;
                    case 35:
                        uc2.q(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case 36:
                        uc2.C(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                        uc2.I(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case 38:
                        uc2.U(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                        uc2.F(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                        uc2.z(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                        uc2.w(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                        uc2.i(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                        uc2.T(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                        uc2.t(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                        uc2.L(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                        uc2.O(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                        uc2.Q(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                        uc2.S(i2, (List) ca2.c.s(obj, i & 1048575), hVar, true);
                        break;
                    case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                        uc2.h(i2, (List) ca2.c.s(obj, i & 1048575), hVar, O(length));
                        break;
                    case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                        v(hVar, i2, ca2.c.s(obj, i & 1048575), length);
                        break;
                    case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                        if (C(i2, length, obj)) {
                            hVar.a(i2, ((Double) ca2.c.s(obj, i & 1048575)).doubleValue());
                        }
                        break;
                    case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                        if (C(i2, length, obj)) {
                            hVar.b(i2, ((Float) ca2.c.s(obj, i & 1048575)).floatValue());
                        }
                        break;
                    case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
                        if (C(i2, length, obj)) {
                            hVar.a.I(i2, F(obj, i & 1048575));
                        }
                        break;
                    case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                        if (C(i2, length, obj)) {
                            hVar.a.I(i2, F(obj, i & 1048575));
                        }
                        break;
                    case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
                        if (C(i2, length, obj)) {
                            hVar.a.K(i2, j(obj, i & 1048575));
                        }
                        break;
                    case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                        if (C(i2, length, obj)) {
                            hVar.a.E(i2, F(obj, i & 1048575));
                        }
                        break;
                    case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
                        if (C(i2, length, obj)) {
                            hVar.a.H(i2, j(obj, i & 1048575));
                        }
                        break;
                    case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                        if (C(i2, length, obj)) {
                            hVar.a.l(i2, ((Boolean) ca2.c.s(obj, i & 1048575)).booleanValue());
                        }
                        break;
                    case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                        if (C(i2, length, obj)) {
                            u(i2, ca2.c.s(obj, i & 1048575), hVar);
                        }
                        break;
                    case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                        if (C(i2, length, obj)) {
                            hVar.a.t(i2, (t40) ca2.c.s(obj, i & 1048575), O(length));
                        }
                        break;
                    case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                        if (C(i2, length, obj)) {
                            hVar.a.u(i2, (cy3) ca2.c.s(obj, i & 1048575));
                        }
                        break;
                    case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                        if (C(i2, length, obj)) {
                            hVar.a.O(i2, j(obj, i & 1048575));
                        }
                        break;
                    case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
                        if (C(i2, length, obj)) {
                            hVar.a.K(i2, j(obj, i & 1048575));
                        }
                        break;
                    case 64:
                        if (C(i2, length, obj)) {
                            hVar.a.H(i2, j(obj, i & 1048575));
                        }
                        break;
                    case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                        if (C(i2, length, obj)) {
                            hVar.a.E(i2, F(obj, i & 1048575));
                        }
                        break;
                    case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                        if (C(i2, length, obj)) {
                            hVar.o(i2, j(obj, i & 1048575));
                        }
                        break;
                    case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                        if (C(i2, length, obj)) {
                            hVar.n(i2, F(obj, i & 1048575));
                        }
                        break;
                    case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
                        if (C(i2, length, obj)) {
                            hVar.f(i2, ca2.c.s(obj, i & 1048575), O(length));
                        }
                        break;
                }
            }
            return;
        }
        if (!this.g) {
            L(obj, hVar);
            return;
        }
        int length2 = this.a.length;
        for (int i3 = 0; i3 < length2; i3 += 3) {
            int[] iArr2 = this.a;
            int i4 = iArr2[i3 + 1];
            int i5 = iArr2[i3];
            switch ((i4 & 267386880) >>> 20) {
                case 0:
                    if (D(i3, obj)) {
                        hVar.a(i5, ca2.c.o(obj, i4 & 1048575));
                    }
                    break;
                case 1:
                    if (D(i3, obj)) {
                        hVar.b(i5, ca2.c.p(obj, i4 & 1048575));
                    }
                    break;
                case 2:
                    if (D(i3, obj)) {
                        hVar.a.I(i5, ca2.c.r(obj, i4 & 1048575));
                    }
                    break;
                case 3:
                    if (D(i3, obj)) {
                        hVar.a.I(i5, ca2.c.r(obj, i4 & 1048575));
                    }
                    break;
                case 4:
                    if (D(i3, obj)) {
                        hVar.a.K(i5, ca2.c.q(obj, i4 & 1048575));
                    }
                    break;
                case 5:
                    if (D(i3, obj)) {
                        hVar.a.E(i5, ca2.c.r(obj, i4 & 1048575));
                    }
                    break;
                case 6:
                    if (D(i3, obj)) {
                        hVar.a.H(i5, ca2.c.q(obj, i4 & 1048575));
                    }
                    break;
                case 7:
                    if (D(i3, obj)) {
                        hVar.a.l(i5, ca2.c.k(obj, i4 & 1048575));
                    }
                    break;
                case 8:
                    if (D(i3, obj)) {
                        u(i5, ca2.c.s(obj, i4 & 1048575), hVar);
                    }
                    break;
                case 9:
                    if (D(i3, obj)) {
                        hVar.a.t(i5, (t40) ca2.c.s(obj, i4 & 1048575), O(i3));
                    }
                    break;
                case 10:
                    if (D(i3, obj)) {
                        hVar.a.u(i5, (cy3) ca2.c.s(obj, i4 & 1048575));
                    }
                    break;
                case 11:
                    if (D(i3, obj)) {
                        hVar.a.O(i5, ca2.c.q(obj, i4 & 1048575));
                    }
                    break;
                case 12:
                    if (D(i3, obj)) {
                        hVar.a.K(i5, ca2.c.q(obj, i4 & 1048575));
                    }
                    break;
                case 13:
                    if (D(i3, obj)) {
                        hVar.a.H(i5, ca2.c.q(obj, i4 & 1048575));
                    }
                    break;
                case 14:
                    if (D(i3, obj)) {
                        hVar.a.E(i5, ca2.c.r(obj, i4 & 1048575));
                    }
                    break;
                case 15:
                    if (D(i3, obj)) {
                        hVar.o(i5, ca2.c.q(obj, i4 & 1048575));
                    }
                    break;
                case 16:
                    if (D(i3, obj)) {
                        hVar.n(i5, ca2.c.r(obj, i4 & 1048575));
                    }
                    break;
                case 17:
                    if (D(i3, obj)) {
                        hVar.f(i5, ca2.c.s(obj, i4 & 1048575), O(i3));
                    }
                    break;
                case 18:
                    uc2.q(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 19:
                    uc2.C(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 20:
                    uc2.I(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 21:
                    uc2.U(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 22:
                    uc2.F(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 23:
                    uc2.z(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 24:
                    uc2.w(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 25:
                    uc2.i(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 26:
                    uc2.o(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar);
                    break;
                case 27:
                    uc2.p(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, O(i3));
                    break;
                case 28:
                    uc2.g(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar);
                    break;
                case 29:
                    uc2.T(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 30:
                    uc2.t(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 31:
                    uc2.L(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 32:
                    uc2.O(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 33:
                    uc2.Q(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 34:
                    uc2.S(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, false);
                    break;
                case 35:
                    uc2.q(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case 36:
                    uc2.C(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                    uc2.I(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case 38:
                    uc2.U(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                    uc2.F(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                    uc2.z(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                    uc2.w(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                    uc2.i(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                    uc2.T(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                    uc2.t(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                    uc2.L(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                    uc2.O(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                    uc2.Q(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                    uc2.S(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, true);
                    break;
                case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                    uc2.h(i5, (List) ca2.c.s(obj, i4 & 1048575), hVar, O(i3));
                    break;
                case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                    v(hVar, i5, ca2.c.s(obj, i4 & 1048575), i3);
                    break;
                case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                    if (C(i5, i3, obj)) {
                        hVar.a(i5, ((Double) ca2.c.s(obj, i4 & 1048575)).doubleValue());
                    }
                    break;
                case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                    if (C(i5, i3, obj)) {
                        hVar.b(i5, ((Float) ca2.c.s(obj, i4 & 1048575)).floatValue());
                    }
                    break;
                case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
                    if (C(i5, i3, obj)) {
                        hVar.a.I(i5, F(obj, i4 & 1048575));
                    }
                    break;
                case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                    if (C(i5, i3, obj)) {
                        hVar.a.I(i5, F(obj, i4 & 1048575));
                    }
                    break;
                case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
                    if (C(i5, i3, obj)) {
                        hVar.a.K(i5, j(obj, i4 & 1048575));
                    }
                    break;
                case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                    if (C(i5, i3, obj)) {
                        hVar.a.E(i5, F(obj, i4 & 1048575));
                    }
                    break;
                case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
                    if (C(i5, i3, obj)) {
                        hVar.a.H(i5, j(obj, i4 & 1048575));
                    }
                    break;
                case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                    if (C(i5, i3, obj)) {
                        hVar.a.l(i5, ((Boolean) ca2.c.s(obj, i4 & 1048575)).booleanValue());
                    }
                    break;
                case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                    if (C(i5, i3, obj)) {
                        u(i5, ca2.c.s(obj, i4 & 1048575), hVar);
                    }
                    break;
                case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                    if (C(i5, i3, obj)) {
                        hVar.a.t(i5, (t40) ca2.c.s(obj, i4 & 1048575), O(i3));
                    }
                    break;
                case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                    if (C(i5, i3, obj)) {
                        hVar.a.u(i5, (cy3) ca2.c.s(obj, i4 & 1048575));
                    }
                    break;
                case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                    if (C(i5, i3, obj)) {
                        hVar.a.O(i5, j(obj, i4 & 1048575));
                    }
                    break;
                case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
                    if (C(i5, i3, obj)) {
                        hVar.a.K(i5, j(obj, i4 & 1048575));
                    }
                    break;
                case 64:
                    if (C(i5, i3, obj)) {
                        hVar.a.H(i5, j(obj, i4 & 1048575));
                    }
                    break;
                case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                    if (C(i5, i3, obj)) {
                        hVar.a.E(i5, F(obj, i4 & 1048575));
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                    if (C(i5, i3, obj)) {
                        hVar.o(i5, j(obj, i4 & 1048575));
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                    if (C(i5, i3, obj)) {
                        hVar.n(i5, F(obj, i4 & 1048575));
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
                    if (C(i5, i3, obj)) {
                        hVar.f(i5, ca2.c.s(obj, i4 & 1048575), O(i3));
                    }
                    break;
            }
        }
        this.m.getClass();
        ((sm1) obj).unknownFields.e(hVar);
    }

    @Override // com.snap.camerakit.internal.f32
    public final void d(Object obj, qc4 qc4Var, lj ljVar) throws Throwable {
        ljVar.getClass();
        if (S(obj)) {
            w(this.m, obj, qc4Var, ljVar);
        } else {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01ef  */
    @Override // com.snap.camerakit.internal.f32
    public final boolean e(sm1 sm1Var, Object obj) {
        int length = this.a.length;
        int i = 0;
        while (true) {
            boolean zK = true;
            if (i >= length) {
                this.m.getClass();
                du2 du2Var = sm1Var.unknownFields;
                this.m.getClass();
                return du2Var.equals(((sm1) obj).unknownFields);
            }
            int[] iArr = this.a;
            int i2 = iArr[i + 1];
            long j = i2 & 1048575;
            switch ((i2 & 267386880) >>> 20) {
                case 0:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var = ca2.c;
                        if (Double.doubleToLongBits(zz1Var.o(sm1Var, j)) != Double.doubleToLongBits(zz1Var.o(obj, j))) {
                            zK = false;
                        }
                    }
                    break;
                case 1:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var2 = ca2.c;
                        if (Float.floatToIntBits(zz1Var2.p(sm1Var, j)) != Float.floatToIntBits(zz1Var2.p(obj, j))) {
                            zK = false;
                        }
                    }
                    break;
                case 2:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var3 = ca2.c;
                        if (zz1Var3.r(sm1Var, j) != zz1Var3.r(obj, j)) {
                            zK = false;
                        }
                    }
                    break;
                case 3:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var4 = ca2.c;
                        if (zz1Var4.r(sm1Var, j) != zz1Var4.r(obj, j)) {
                            zK = false;
                        }
                    }
                    break;
                case 4:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var5 = ca2.c;
                        if (zz1Var5.q(sm1Var, j) != zz1Var5.q(obj, j)) {
                            zK = false;
                        }
                    }
                    break;
                case 5:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var6 = ca2.c;
                        if (zz1Var6.r(sm1Var, j) != zz1Var6.r(obj, j)) {
                            zK = false;
                        }
                    }
                    break;
                case 6:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var7 = ca2.c;
                        if (zz1Var7.q(sm1Var, j) != zz1Var7.q(obj, j)) {
                            zK = false;
                        }
                    }
                    break;
                case 7:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var8 = ca2.c;
                        if (zz1Var8.k(sm1Var, j) != zz1Var8.k(obj, j)) {
                            zK = false;
                        }
                    }
                    break;
                case 8:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var9 = ca2.c;
                        if (!uc2.k(zz1Var9.s(sm1Var, j), zz1Var9.s(obj, j))) {
                            zK = false;
                        }
                    }
                    break;
                case 9:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var10 = ca2.c;
                        if (!uc2.k(zz1Var10.s(sm1Var, j), zz1Var10.s(obj, j))) {
                            zK = false;
                        }
                    }
                    break;
                case 10:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var11 = ca2.c;
                        if (!uc2.k(zz1Var11.s(sm1Var, j), zz1Var11.s(obj, j))) {
                            zK = false;
                        }
                    }
                    break;
                case 11:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var12 = ca2.c;
                        if (zz1Var12.q(sm1Var, j) != zz1Var12.q(obj, j)) {
                            zK = false;
                        }
                    }
                    break;
                case 12:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var13 = ca2.c;
                        if (zz1Var13.q(sm1Var, j) != zz1Var13.q(obj, j)) {
                            zK = false;
                        }
                    }
                    break;
                case 13:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var14 = ca2.c;
                        if (zz1Var14.q(sm1Var, j) != zz1Var14.q(obj, j)) {
                            zK = false;
                        }
                    }
                    break;
                case 14:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var15 = ca2.c;
                        if (zz1Var15.r(sm1Var, j) != zz1Var15.r(obj, j)) {
                            zK = false;
                        }
                    }
                    break;
                case 15:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var16 = ca2.c;
                        if (zz1Var16.q(sm1Var, j) != zz1Var16.q(obj, j)) {
                            zK = false;
                        }
                    }
                    break;
                case 16:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var17 = ca2.c;
                        if (zz1Var17.r(sm1Var, j) != zz1Var17.r(obj, j)) {
                            zK = false;
                        }
                    }
                    break;
                case 17:
                    if (!E(sm1Var, obj, i)) {
                        zK = false;
                    } else {
                        zz1 zz1Var18 = ca2.c;
                        if (!uc2.k(zz1Var18.s(sm1Var, j), zz1Var18.s(obj, j))) {
                            zK = false;
                        }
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
                case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                case 38:
                case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                    zz1 zz1Var19 = ca2.c;
                    zK = uc2.k(zz1Var19.s(sm1Var, j), zz1Var19.s(obj, j));
                    break;
                case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                    zz1 zz1Var20 = ca2.c;
                    zK = uc2.k(zz1Var20.s(sm1Var, j), zz1Var20.s(obj, j));
                    break;
                case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
                case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
                case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
                case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
                case 64:
                case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
                    long j2 = iArr[i + 2] & 1048575;
                    zz1 zz1Var21 = ca2.c;
                    if (zz1Var21.q(sm1Var, j2) != zz1Var21.q(obj, j2) || !uc2.k(zz1Var21.s(sm1Var, j), zz1Var21.s(obj, j))) {
                        zK = false;
                    }
                    break;
            }
            if (!zK) {
                return false;
            }
            i += 3;
        }
    }

    @Override // com.snap.camerakit.internal.f32
    public final int f(sm1 sm1Var) {
        return this.g ? T(sm1Var) : N(sm1Var);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00e6 A[PHI: r2
  0x00e6: PHI (r2v30 int) = (r2v10 int), (r2v31 int) binds: [B:82:0x020c, B:40:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.snap.camerakit.internal.f32
    public final int g(sm1 sm1Var) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4;
        int length = this.a.length;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6 += 3) {
            int[] iArr = this.a;
            int i7 = iArr[i6 + 1];
            int i8 = iArr[i6];
            long j = 1048575 & i7;
            int iHashCode = 37;
            int i9 = 1237;
            switch ((i7 & 267386880) >>> 20) {
                case 0:
                    i = i5 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(ca2.c.o(sm1Var, j));
                    Charset charset = bh5.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    i5 = i4;
                    break;
                case 1:
                    i2 = i5 * 53;
                    iFloatToIntBits = Float.floatToIntBits(ca2.c.p(sm1Var, j));
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 2:
                    i = i5 * 53;
                    jDoubleToLongBits = ca2.c.r(sm1Var, j);
                    Charset charset2 = bh5.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    i5 = i4;
                    break;
                case 3:
                    i = i5 * 53;
                    jDoubleToLongBits = ca2.c.r(sm1Var, j);
                    Charset charset3 = bh5.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    i5 = i4;
                    break;
                case 4:
                    i2 = i5 * 53;
                    iFloatToIntBits = ca2.c.q(sm1Var, j);
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 5:
                    i = i5 * 53;
                    jDoubleToLongBits = ca2.c.r(sm1Var, j);
                    Charset charset4 = bh5.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    i5 = i4;
                    break;
                case 6:
                    i2 = i5 * 53;
                    iFloatToIntBits = ca2.c.q(sm1Var, j);
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 7:
                    i3 = i5 * 53;
                    boolean zK = ca2.c.k(sm1Var, j);
                    Charset charset5 = bh5.a;
                    if (zK) {
                        i9 = 1231;
                    }
                    i4 = i9 + i3;
                    i5 = i4;
                    break;
                case 8:
                    i2 = i5 * 53;
                    iFloatToIntBits = ((String) ca2.c.s(sm1Var, j)).hashCode();
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 9:
                    Object objS = ca2.c.s(sm1Var, j);
                    if (objS != null) {
                        iHashCode = objS.hashCode();
                    }
                    iFloatToIntBits = i5 * 53;
                    i2 = iHashCode;
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 10:
                    i2 = i5 * 53;
                    iFloatToIntBits = ca2.c.s(sm1Var, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 11:
                    i2 = i5 * 53;
                    iFloatToIntBits = ca2.c.q(sm1Var, j);
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 12:
                    i2 = i5 * 53;
                    iFloatToIntBits = ca2.c.q(sm1Var, j);
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 13:
                    i2 = i5 * 53;
                    iFloatToIntBits = ca2.c.q(sm1Var, j);
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 14:
                    i = i5 * 53;
                    jDoubleToLongBits = ca2.c.r(sm1Var, j);
                    Charset charset6 = bh5.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    i5 = i4;
                    break;
                case 15:
                    i2 = i5 * 53;
                    iFloatToIntBits = ca2.c.q(sm1Var, j);
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 16:
                    i = i5 * 53;
                    jDoubleToLongBits = ca2.c.r(sm1Var, j);
                    Charset charset7 = bh5.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    i5 = i4;
                    break;
                case 17:
                    Object objS2 = ca2.c.s(sm1Var, j);
                    if (objS2 != null) {
                        iHashCode = objS2.hashCode();
                    }
                    iFloatToIntBits = i5 * 53;
                    i2 = iHashCode;
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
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
                case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                case 38:
                case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                    i2 = i5 * 53;
                    iFloatToIntBits = ca2.c.s(sm1Var, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                    i2 = i5 * 53;
                    iFloatToIntBits = ca2.c.s(sm1Var, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                    if (C(i8, i6, sm1Var)) {
                        i = i5 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) ca2.c.s(sm1Var, j)).doubleValue());
                        Charset charset8 = bh5.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        i5 = i4;
                    }
                    break;
                case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                    if (C(i8, i6, sm1Var)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) ca2.c.s(sm1Var, j)).floatValue());
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                    }
                    break;
                case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
                    if (C(i8, i6, sm1Var)) {
                        i = i5 * 53;
                        jDoubleToLongBits = F(sm1Var, j);
                        Charset charset9 = bh5.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        i5 = i4;
                    }
                    break;
                case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                    if (C(i8, i6, sm1Var)) {
                        i = i5 * 53;
                        jDoubleToLongBits = F(sm1Var, j);
                        Charset charset10 = bh5.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        i5 = i4;
                    }
                    break;
                case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
                    if (C(i8, i6, sm1Var)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = j(sm1Var, j);
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                    }
                    break;
                case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                    if (C(i8, i6, sm1Var)) {
                        i = i5 * 53;
                        jDoubleToLongBits = F(sm1Var, j);
                        Charset charset11 = bh5.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        i5 = i4;
                    }
                    break;
                case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
                    if (C(i8, i6, sm1Var)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = j(sm1Var, j);
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                    }
                    break;
                case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                    if (C(i8, i6, sm1Var)) {
                        i3 = i5 * 53;
                        boolean zBooleanValue = ((Boolean) ca2.c.s(sm1Var, j)).booleanValue();
                        Charset charset12 = bh5.a;
                        if (zBooleanValue) {
                            i9 = 1231;
                        }
                        i4 = i9 + i3;
                        i5 = i4;
                    }
                    break;
                case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                    if (C(i8, i6, sm1Var)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = ((String) ca2.c.s(sm1Var, j)).hashCode();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                    }
                    break;
                case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                    if (C(i8, i6, sm1Var)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = ca2.c.s(sm1Var, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                    }
                    break;
                case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                    if (C(i8, i6, sm1Var)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = ca2.c.s(sm1Var, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                    }
                    break;
                case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                    if (C(i8, i6, sm1Var)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = j(sm1Var, j);
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                    }
                    break;
                case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
                    if (C(i8, i6, sm1Var)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = j(sm1Var, j);
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                    }
                    break;
                case 64:
                    if (C(i8, i6, sm1Var)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = j(sm1Var, j);
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                    }
                    break;
                case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                    if (C(i8, i6, sm1Var)) {
                        i = i5 * 53;
                        jDoubleToLongBits = F(sm1Var, j);
                        Charset charset13 = bh5.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        i5 = i4;
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                    if (C(i8, i6, sm1Var)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = j(sm1Var, j);
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                    if (C(i8, i6, sm1Var)) {
                        i = i5 * 53;
                        jDoubleToLongBits = F(sm1Var, j);
                        Charset charset14 = bh5.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        i5 = i4;
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
                    if (C(i8, i6, sm1Var)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = ca2.c.s(sm1Var, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                    }
                    break;
            }
        }
        this.m.getClass();
        return sm1Var.unknownFields.hashCode() + (i5 * 53);
    }

    @Override // com.snap.camerakit.internal.f32
    public final void h(Object obj, byte[] bArr, int i, int i2, b60 b60Var) throws hr1 {
        if (this.g) {
            M(obj, bArr, i, i2, b60Var);
        } else {
            n(obj, bArr, i, i2, 0, b60Var);
        }
    }

    public final int i(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.a[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final int k(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, b60 b60Var) throws hr1 {
        int i9;
        Unsafe unsafe = p;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(zf0.a(bArr, i)));
                int i10 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(zf0.t(bArr, i)));
                int i11 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
            case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                if (i5 != 0) {
                    return i;
                }
                int iY = zf0.y(bArr, i, b60Var);
                unsafe.putObject(obj, j, Long.valueOf(b60Var.b));
                unsafe.putInt(obj, j2, i4);
                return iY;
            case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
            case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                int iV = zf0.v(bArr, i, b60Var);
                unsafe.putObject(obj, j, Integer.valueOf(b60Var.a));
                unsafe.putInt(obj, j2, i4);
                return iV;
            case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
            case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(zf0.s(bArr, i)));
                int i12 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(zf0.m(bArr, i)));
                int i13 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i13;
            case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                if (i5 != 0) {
                    return i;
                }
                int iY2 = zf0.y(bArr, i, b60Var);
                unsafe.putObject(obj, j, Boolean.valueOf(b60Var.b != 0));
                unsafe.putInt(obj, j2, i4);
                return iY2;
            case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                if (i5 != 2) {
                    return i;
                }
                int iV2 = zf0.v(bArr, i, b60Var);
                int i14 = b60Var.a;
                if (i14 == 0) {
                    unsafe.putObject(obj, j, Utils.Str.EMPTY_STRING);
                } else {
                    if ((i6 & 536870912) != 0 && !pk2.d(bArr, iV2, iV2 + i14)) {
                        throw hr1.a();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iV2, i14, bh5.a));
                    iV2 += i14;
                }
                unsafe.putInt(obj, j2, i4);
                return iV2;
            case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                i9 = i;
                if (i5 == 2) {
                    Object objH = H(i4, i8, obj);
                    int iH = zf0.h(objH, O(i8), bArr, i9, i2, b60Var);
                    x(obj, i4, i8, objH);
                    return iH;
                }
                return i9;
            case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                i9 = i;
                if (i5 == 2) {
                    int i15 = zf0.i(bArr, i9, b60Var);
                    unsafe.putObject(obj, j, b60Var.c);
                    unsafe.putInt(obj, j2, i4);
                    return i15;
                }
                return i9;
            case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
                i9 = i;
                if (i5 == 0) {
                    int iV3 = zf0.v(bArr, i9, b60Var);
                    int i16 = b60Var.a;
                    t(i8);
                    unsafe.putObject(obj, j, Integer.valueOf(i16));
                    unsafe.putInt(obj, j2, i4);
                    return iV3;
                }
                return i9;
            case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                i9 = i;
                if (i5 == 0) {
                    int iV4 = zf0.v(bArr, i9, b60Var);
                    unsafe.putObject(obj, j, Integer.valueOf(jr3.d(b60Var.a)));
                    unsafe.putInt(obj, j2, i4);
                    return iV4;
                }
                return i9;
            case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                i9 = i;
                if (i5 == 0) {
                    int iY3 = zf0.y(bArr, i9, b60Var);
                    unsafe.putObject(obj, j, Long.valueOf(jr3.b(b60Var.b)));
                    unsafe.putInt(obj, j2, i4);
                    return iY3;
                }
                return i9;
            case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
                if (i5 == 3) {
                    Object objH2 = H(i4, i8, obj);
                    int iG = zf0.g(objH2, O(i8), bArr, i, i2, (i3 & (-8)) | 4, b60Var);
                    x(obj, i4, i8, objH2);
                    return iG;
                }
            default:
                return i;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int l(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, long j, int i6, long j2, b60 b60Var) throws hr1 {
        int iJ;
        Unsafe unsafe = p;
        a91 a91Var = (a91) ((b75) unsafe.getObject(obj, j2));
        boolean zD = a91Var.d();
        a91 a91Var2 = a91Var;
        if (!zD) {
            int size = a91Var.size();
            b75 b75VarC = a91Var.c(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j2, b75VarC);
            a91Var2 = b75VarC;
        }
        a91 a91Var3 = a91Var2;
        switch (i6) {
            case 18:
            case 35:
                if (i4 == 2) {
                    return zf0.o(bArr, i, a91Var3, b60Var);
                }
                if (i4 == 1) {
                    return zf0.p(i3, bArr, i, i2, a91Var3, b60Var);
                }
                return i;
            case 19:
            case 36:
                if (i4 == 2) {
                    return zf0.z(bArr, i, a91Var3, b60Var);
                }
                if (i4 == 5) {
                    return zf0.A(i3, bArr, i, i2, a91Var3, b60Var);
                }
                return i;
            case 20:
            case 21:
            case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
            case 38:
                if (i4 == 2) {
                    return zf0.H(bArr, i, a91Var3, b60Var);
                }
                if (i4 == 0) {
                    return zf0.K(i3, bArr, i, i2, a91Var3, b60Var);
                }
                return i;
            case 22:
            case 29:
            case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
            case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                if (i4 == 2) {
                    return zf0.F(bArr, i, a91Var3, b60Var);
                }
                if (i4 == 0) {
                    return zf0.J(i3, bArr, i, i2, a91Var3, b60Var);
                }
                return i;
            case 23:
            case 32:
            case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
            case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                if (i4 == 2) {
                    return zf0.w(bArr, i, a91Var3, b60Var);
                }
                if (i4 == 1) {
                    return zf0.x(i3, bArr, i, i2, a91Var3, b60Var);
                }
                return i;
            case 24:
            case 31:
            case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
            case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                if (i4 == 2) {
                    return zf0.r(bArr, i, a91Var3, b60Var);
                }
                if (i4 == 5) {
                    return zf0.u(i3, bArr, i, i2, a91Var3, b60Var);
                }
                return i;
            case 25:
            case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                if (i4 == 2) {
                    return zf0.j(bArr, i, a91Var3, b60Var);
                }
                if (i4 == 0) {
                    return zf0.d(i3, bArr, i, i2, a91Var3, b60Var);
                }
                return i;
            case 26:
                if (i4 == 2) {
                    return (j & 536870912) == 0 ? zf0.G(i3, bArr, i, i2, a91Var3, b60Var) : zf0.I(i3, bArr, i, i2, a91Var3, b60Var);
                }
                return i;
            case 27:
                if (i4 == 2) {
                    return zf0.l(O(i5), i3, bArr, i, i2, a91Var3, b60Var);
                }
                return i;
            case 28:
                if (i4 == 2) {
                    return zf0.k(i3, bArr, i, i2, a91Var3, b60Var);
                }
                return i;
            case 30:
            case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                if (i4 != 2) {
                    if (i4 == 0) {
                        iJ = zf0.J(i3, bArr, i, i2, a91Var3, b60Var);
                    }
                    return i;
                }
                iJ = zf0.F(bArr, i, a91Var3, b60Var);
                t(i5);
                Class cls = uc2.a;
                return iJ;
            case 33:
            case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                if (i4 == 2) {
                    return zf0.B(bArr, i, a91Var3, b60Var);
                }
                if (i4 == 0) {
                    return zf0.C(i3, bArr, i, i2, a91Var3, b60Var);
                }
                return i;
            case 34:
            case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                if (i4 == 2) {
                    return zf0.D(bArr, i, a91Var3, b60Var);
                }
                if (i4 == 0) {
                    return zf0.E(i3, bArr, i, i2, a91Var3, b60Var);
                }
                return i;
            case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                if (i4 == 3) {
                    return zf0.f(O(i5), i3, bArr, i, i2, a91Var3, b60Var);
                }
                return i;
            default:
                return i;
        }
    }

    public final int m(Object obj, byte[] bArr, int i, int i2, int i3, long j, b60 b60Var) throws hr1 {
        byte[] bArr2;
        b60 b60Var2;
        int i4;
        Unsafe unsafe = p;
        Object objG = G(i3);
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (p90.f(object)) {
            this.n.getClass();
            wo woVarB = p90.b();
            this.n.getClass();
            p90.c(woVarB, object);
            unsafe.putObject(obj, j, woVarB);
            object = woVarB;
        }
        this.n.getClass();
        w76 w76VarD = p90.d(objG);
        this.n.getClass();
        wo woVarE = p90.e(object);
        int iV = zf0.v(bArr, i, b60Var);
        int i5 = b60Var.a;
        if (i5 < 0 || i5 > i2 - iV) {
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i6 = i5 + iV;
        Object obj2 = w76VarD.b;
        Object obj3 = w76VarD.d;
        while (iV < i6) {
            int iE = iV + 1;
            int i7 = bArr[iV];
            if (i7 < 0) {
                iE = zf0.e(i7, bArr, iE, b60Var);
                i7 = b60Var.a;
            }
            int i8 = iE;
            int i9 = i7 >>> 3;
            int i10 = i7 & 7;
            if (i9 == 1) {
                bArr2 = bArr;
                int i11 = i2;
                b60Var2 = b60Var;
                if (i10 == w76VarD.a.b()) {
                    i4 = i11;
                    iV = o(bArr2, i8, i4, w76VarD.a, null, b60Var2);
                    obj2 = b60Var2.c;
                } else {
                    i4 = i11;
                }
                bArr = bArr2;
                i2 = i4;
                b60Var = b60Var2;
            } else if (i9 == 2 && i10 == w76VarD.c.b()) {
                byte[] bArr3 = bArr;
                int i12 = i2;
                b60 b60Var3 = b60Var;
                iV = o(bArr3, i8, i12, w76VarD.c, w76VarD.d.getClass(), b60Var3);
                obj3 = b60Var3.c;
                i2 = i12;
                bArr = bArr3;
            } else {
                bArr2 = bArr;
                i4 = i2;
                b60Var2 = b60Var;
            }
            iV = zf0.b(i7, bArr2, i8, i4, b60Var2);
            bArr = bArr2;
            i2 = i4;
            b60Var = b60Var2;
        }
        if (iV != i6) {
            throw new hr1("Failed to parse the message.");
        }
        woVarE.put(obj2, obj3);
        return i6;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11261. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int n(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, com.snap.camerakit.internal.b60 r32) {
        /*
            Method dump skipped, instruction units count: 1126
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snap.camerakit.internal.m06.n(java.lang.Object, byte[], int, int, int, com.snap.camerakit.internal.b60):int");
    }

    public final Object q(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (ca2.c.s(obj, iArr[i + 1] & 1048575) == null) {
            return obj2;
        }
        t(i);
        return obj2;
    }

    public final void t(int i) {
        if (this.b[((i / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0159  */
    /* JADX WARN: Code duplicated, block: B:54:0x016a  */
    /* JADX WARN: Code duplicated, block: B:56:0x016e  */
    /* JADX WARN: Code duplicated, block: B:57:0x017a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0186  */
    /* JADX WARN: Code duplicated, block: B:59:0x0196  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x01af  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:70:0x01db  */
    /* JADX WARN: Code duplicated, block: B:72:0x01df  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:76:0x0204  */
    /* JADX WARN: Code duplicated, block: B:77:0x020b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0211  */
    /* JADX WARN: Code duplicated, block: B:79:0x0217  */
    /* JADX WARN: Code duplicated, block: B:81:0x021f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0224  */
    /* JADX WARN: Code duplicated, block: B:83:0x0227  */
    /* JADX WARN: Code duplicated, block: B:84:0x0232  */
    /* JADX WARN: Code duplicated, block: B:85:0x023d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0244  */
    /* JADX WARN: Code duplicated, block: B:91:0x0164 A[SYNTHETIC] */
    public final void v(h hVar, int i, Object obj, int i2) {
        int iH;
        int iA;
        int iQ;
        int i3;
        a85 a85Var;
        int iP;
        int iH2;
        int iIntValue;
        int iA2;
        int iQ2;
        if (obj != null) {
            p90 p90Var = this.n;
            Object objG = G(i2);
            p90Var.getClass();
            w76 w76Var = ((m4) objG).a;
            this.n.getClass();
            hVar.a.getClass();
            for (Map.Entry entry : ((wo) obj).entrySet()) {
                hVar.a.M(i, 2);
                l26 l26Var = hVar.a;
                Object key = entry.getKey();
                Object value = entry.getValue();
                a85 a85Var2 = w76Var.a;
                int i4 = pu.c;
                int iP2 = l26.P(1);
                a85 a85Var3 = a85.GROUP;
                if (a85Var2 == a85Var3) {
                    iP2 *= 2;
                }
                int[] iArr = zj.b;
                switch (iArr[a85Var2.ordinal()]) {
                    case 1:
                        ((Double) key).getClass();
                        iH = 8;
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var2 = hVar.a;
                                Object key2 = entry.getKey();
                                Object value2 = entry.getValue();
                                pu.b(l26Var2, w76Var.a, 1, key2);
                                pu.b(l26Var2, w76Var.c, 2, value2);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var3 = hVar.a;
                                Object key3 = entry.getKey();
                                Object value3 = entry.getValue();
                                pu.b(l26Var3, w76Var.a, 1, key3);
                                pu.b(l26Var3, w76Var.c, 2, value3);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var4 = hVar.a;
                                Object key4 = entry.getKey();
                                Object value4 = entry.getValue();
                                pu.b(l26Var4, w76Var.a, 1, key4);
                                pu.b(l26Var4, w76Var.c, 2, value4);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var5 = hVar.a;
                                Object key5 = entry.getKey();
                                Object value5 = entry.getValue();
                                pu.b(l26Var5, w76Var.a, 1, key5);
                                pu.b(l26Var5, w76Var.c, 2, value5);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var6 = hVar.a;
                                Object key6 = entry.getKey();
                                Object value6 = entry.getValue();
                                pu.b(l26Var6, w76Var.a, 1, key6);
                                pu.b(l26Var6, w76Var.c, 2, value6);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var7 = hVar.a;
                                Object key7 = entry.getKey();
                                Object value7 = entry.getValue();
                                pu.b(l26Var7, w76Var.a, 1, key7);
                                pu.b(l26Var7, w76Var.c, 2, value7);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var8 = hVar.a;
                                Object key8 = entry.getKey();
                                Object value8 = entry.getValue();
                                pu.b(l26Var8, w76Var.a, 1, key8);
                                pu.b(l26Var8, w76Var.c, 2, value8);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var9 = hVar.a;
                                Object key9 = entry.getKey();
                                Object value9 = entry.getValue();
                                pu.b(l26Var9, w76Var.a, 1, key9);
                                pu.b(l26Var9, w76Var.c, 2, value9);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var10 = hVar.a;
                                Object key10 = entry.getKey();
                                Object value10 = entry.getValue();
                                pu.b(l26Var10, w76Var.a, 1, key10);
                                pu.b(l26Var10, w76Var.c, 2, value10);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11 = hVar.a;
                                Object key11 = entry.getKey();
                                Object value11 = entry.getValue();
                                pu.b(l26Var11, w76Var.a, 1, key11);
                                pu.b(l26Var11, w76Var.c, 2, value11);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var12 = hVar.a;
                                Object key12 = entry.getKey();
                                Object value12 = entry.getValue();
                                pu.b(l26Var12, w76Var.a, 1, key12);
                                pu.b(l26Var12, w76Var.c, 2, value12);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var13 = hVar.a;
                                Object key13 = entry.getKey();
                                Object value13 = entry.getValue();
                                pu.b(l26Var13, w76Var.a, 1, key13);
                                pu.b(l26Var13, w76Var.c, 2, value13);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var14 = hVar.a;
                                Object key14 = entry.getKey();
                                Object value14 = entry.getValue();
                                pu.b(l26Var14, w76Var.a, 1, key14);
                                pu.b(l26Var14, w76Var.c, 2, value14);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var15 = hVar.a;
                                Object key15 = entry.getKey();
                                Object value15 = entry.getValue();
                                pu.b(l26Var15, w76Var.a, 1, key15);
                                pu.b(l26Var15, w76Var.c, 2, value15);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var16 = hVar.a;
                                Object key16 = entry.getKey();
                                Object value16 = entry.getValue();
                                pu.b(l26Var16, w76Var.a, 1, key16);
                                pu.b(l26Var16, w76Var.c, 2, value16);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var17 = hVar.a;
                                Object key17 = entry.getKey();
                                Object value17 = entry.getValue();
                                pu.b(l26Var17, w76Var.a, 1, key17);
                                pu.b(l26Var17, w76Var.c, 2, value17);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var18 = hVar.a;
                                Object key18 = entry.getKey();
                                Object value18 = entry.getValue();
                                pu.b(l26Var18, w76Var.a, 1, key18);
                                pu.b(l26Var18, w76Var.c, 2, value18);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var19 = hVar.a;
                                Object key19 = entry.getKey();
                                Object value19 = entry.getValue();
                                pu.b(l26Var19, w76Var.a, 1, key19);
                                pu.b(l26Var19, w76Var.c, 2, value19);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 2:
                        ((Float) key).getClass();
                        iH = 4;
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var110 = hVar.a;
                                Object key110 = entry.getKey();
                                Object value110 = entry.getValue();
                                pu.b(l26Var110, w76Var.a, 1, key110);
                                pu.b(l26Var110, w76Var.c, 2, value110);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111 = hVar.a;
                                Object key111 = entry.getKey();
                                Object value111 = entry.getValue();
                                pu.b(l26Var111, w76Var.a, 1, key111);
                                pu.b(l26Var111, w76Var.c, 2, value111);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var112 = hVar.a;
                                Object key112 = entry.getKey();
                                Object value112 = entry.getValue();
                                pu.b(l26Var112, w76Var.a, 1, key112);
                                pu.b(l26Var112, w76Var.c, 2, value112);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var113 = hVar.a;
                                Object key113 = entry.getKey();
                                Object value113 = entry.getValue();
                                pu.b(l26Var113, w76Var.a, 1, key113);
                                pu.b(l26Var113, w76Var.c, 2, value113);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var114 = hVar.a;
                                Object key114 = entry.getKey();
                                Object value114 = entry.getValue();
                                pu.b(l26Var114, w76Var.a, 1, key114);
                                pu.b(l26Var114, w76Var.c, 2, value114);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var115 = hVar.a;
                                Object key115 = entry.getKey();
                                Object value115 = entry.getValue();
                                pu.b(l26Var115, w76Var.a, 1, key115);
                                pu.b(l26Var115, w76Var.c, 2, value115);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var116 = hVar.a;
                                Object key116 = entry.getKey();
                                Object value116 = entry.getValue();
                                pu.b(l26Var116, w76Var.a, 1, key116);
                                pu.b(l26Var116, w76Var.c, 2, value116);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var117 = hVar.a;
                                Object key117 = entry.getKey();
                                Object value117 = entry.getValue();
                                pu.b(l26Var117, w76Var.a, 1, key117);
                                pu.b(l26Var117, w76Var.c, 2, value117);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var118 = hVar.a;
                                Object key118 = entry.getKey();
                                Object value118 = entry.getValue();
                                pu.b(l26Var118, w76Var.a, 1, key118);
                                pu.b(l26Var118, w76Var.c, 2, value118);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var119 = hVar.a;
                                Object key119 = entry.getKey();
                                Object value119 = entry.getValue();
                                pu.b(l26Var119, w76Var.a, 1, key119);
                                pu.b(l26Var119, w76Var.c, 2, value119);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1110 = hVar.a;
                                Object key1110 = entry.getKey();
                                Object value1110 = entry.getValue();
                                pu.b(l26Var1110, w76Var.a, 1, key1110);
                                pu.b(l26Var1110, w76Var.c, 2, value1110);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111 = hVar.a;
                                Object key1111 = entry.getKey();
                                Object value1111 = entry.getValue();
                                pu.b(l26Var1111, w76Var.a, 1, key1111);
                                pu.b(l26Var1111, w76Var.c, 2, value1111);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1112 = hVar.a;
                                Object key1112 = entry.getKey();
                                Object value1112 = entry.getValue();
                                pu.b(l26Var1112, w76Var.a, 1, key1112);
                                pu.b(l26Var1112, w76Var.c, 2, value1112);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1113 = hVar.a;
                                Object key1113 = entry.getKey();
                                Object value1113 = entry.getValue();
                                pu.b(l26Var1113, w76Var.a, 1, key1113);
                                pu.b(l26Var1113, w76Var.c, 2, value1113);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1114 = hVar.a;
                                Object key1114 = entry.getKey();
                                Object value1114 = entry.getValue();
                                pu.b(l26Var1114, w76Var.a, 1, key1114);
                                pu.b(l26Var1114, w76Var.c, 2, value1114);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1115 = hVar.a;
                                Object key1115 = entry.getKey();
                                Object value1115 = entry.getValue();
                                pu.b(l26Var1115, w76Var.a, 1, key1115);
                                pu.b(l26Var1115, w76Var.c, 2, value1115);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1116 = hVar.a;
                                Object key1116 = entry.getKey();
                                Object value1116 = entry.getValue();
                                pu.b(l26Var1116, w76Var.a, 1, key1116);
                                pu.b(l26Var1116, w76Var.c, 2, value1116);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1117 = hVar.a;
                                Object key1117 = entry.getKey();
                                Object value1117 = entry.getValue();
                                pu.b(l26Var1117, w76Var.a, 1, key1117);
                                pu.b(l26Var1117, w76Var.c, 2, value1117);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 3:
                        iH = l26.h(((Long) key).longValue());
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1118 = hVar.a;
                                Object key1118 = entry.getKey();
                                Object value1118 = entry.getValue();
                                pu.b(l26Var1118, w76Var.a, 1, key1118);
                                pu.b(l26Var1118, w76Var.c, 2, value1118);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1119 = hVar.a;
                                Object key1119 = entry.getKey();
                                Object value1119 = entry.getValue();
                                pu.b(l26Var1119, w76Var.a, 1, key1119);
                                pu.b(l26Var1119, w76Var.c, 2, value1119);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11110 = hVar.a;
                                Object key11110 = entry.getKey();
                                Object value11110 = entry.getValue();
                                pu.b(l26Var11110, w76Var.a, 1, key11110);
                                pu.b(l26Var11110, w76Var.c, 2, value11110);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111 = hVar.a;
                                Object key11111 = entry.getKey();
                                Object value11111 = entry.getValue();
                                pu.b(l26Var11111, w76Var.a, 1, key11111);
                                pu.b(l26Var11111, w76Var.c, 2, value11111);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11112 = hVar.a;
                                Object key11112 = entry.getKey();
                                Object value11112 = entry.getValue();
                                pu.b(l26Var11112, w76Var.a, 1, key11112);
                                pu.b(l26Var11112, w76Var.c, 2, value11112);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11113 = hVar.a;
                                Object key11113 = entry.getKey();
                                Object value11113 = entry.getValue();
                                pu.b(l26Var11113, w76Var.a, 1, key11113);
                                pu.b(l26Var11113, w76Var.c, 2, value11113);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11114 = hVar.a;
                                Object key11114 = entry.getKey();
                                Object value11114 = entry.getValue();
                                pu.b(l26Var11114, w76Var.a, 1, key11114);
                                pu.b(l26Var11114, w76Var.c, 2, value11114);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11115 = hVar.a;
                                Object key11115 = entry.getKey();
                                Object value11115 = entry.getValue();
                                pu.b(l26Var11115, w76Var.a, 1, key11115);
                                pu.b(l26Var11115, w76Var.c, 2, value11115);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11116 = hVar.a;
                                Object key11116 = entry.getKey();
                                Object value11116 = entry.getValue();
                                pu.b(l26Var11116, w76Var.a, 1, key11116);
                                pu.b(l26Var11116, w76Var.c, 2, value11116);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11117 = hVar.a;
                                Object key11117 = entry.getKey();
                                Object value11117 = entry.getValue();
                                pu.b(l26Var11117, w76Var.a, 1, key11117);
                                pu.b(l26Var11117, w76Var.c, 2, value11117);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11118 = hVar.a;
                                Object key11118 = entry.getKey();
                                Object value11118 = entry.getValue();
                                pu.b(l26Var11118, w76Var.a, 1, key11118);
                                pu.b(l26Var11118, w76Var.c, 2, value11118);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11119 = hVar.a;
                                Object key11119 = entry.getKey();
                                Object value11119 = entry.getValue();
                                pu.b(l26Var11119, w76Var.a, 1, key11119);
                                pu.b(l26Var11119, w76Var.c, 2, value11119);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111110 = hVar.a;
                                Object key111110 = entry.getKey();
                                Object value111110 = entry.getValue();
                                pu.b(l26Var111110, w76Var.a, 1, key111110);
                                pu.b(l26Var111110, w76Var.c, 2, value111110);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111 = hVar.a;
                                Object key111111 = entry.getKey();
                                Object value111111 = entry.getValue();
                                pu.b(l26Var111111, w76Var.a, 1, key111111);
                                pu.b(l26Var111111, w76Var.c, 2, value111111);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111112 = hVar.a;
                                Object key111112 = entry.getKey();
                                Object value111112 = entry.getValue();
                                pu.b(l26Var111112, w76Var.a, 1, key111112);
                                pu.b(l26Var111112, w76Var.c, 2, value111112);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111113 = hVar.a;
                                Object key111113 = entry.getKey();
                                Object value111113 = entry.getValue();
                                pu.b(l26Var111113, w76Var.a, 1, key111113);
                                pu.b(l26Var111113, w76Var.c, 2, value111113);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111114 = hVar.a;
                                Object key111114 = entry.getKey();
                                Object value111114 = entry.getValue();
                                pu.b(l26Var111114, w76Var.a, 1, key111114);
                                pu.b(l26Var111114, w76Var.c, 2, value111114);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111115 = hVar.a;
                                Object key111115 = entry.getKey();
                                Object value111115 = entry.getValue();
                                pu.b(l26Var111115, w76Var.a, 1, key111115);
                                pu.b(l26Var111115, w76Var.c, 2, value111115);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 4:
                        iH = l26.h(((Long) key).longValue());
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111116 = hVar.a;
                                Object key111116 = entry.getKey();
                                Object value111116 = entry.getValue();
                                pu.b(l26Var111116, w76Var.a, 1, key111116);
                                pu.b(l26Var111116, w76Var.c, 2, value111116);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111117 = hVar.a;
                                Object key111117 = entry.getKey();
                                Object value111117 = entry.getValue();
                                pu.b(l26Var111117, w76Var.a, 1, key111117);
                                pu.b(l26Var111117, w76Var.c, 2, value111117);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111118 = hVar.a;
                                Object key111118 = entry.getKey();
                                Object value111118 = entry.getValue();
                                pu.b(l26Var111118, w76Var.a, 1, key111118);
                                pu.b(l26Var111118, w76Var.c, 2, value111118);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111119 = hVar.a;
                                Object key111119 = entry.getKey();
                                Object value111119 = entry.getValue();
                                pu.b(l26Var111119, w76Var.a, 1, key111119);
                                pu.b(l26Var111119, w76Var.c, 2, value111119);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111110 = hVar.a;
                                Object key1111110 = entry.getKey();
                                Object value1111110 = entry.getValue();
                                pu.b(l26Var1111110, w76Var.a, 1, key1111110);
                                pu.b(l26Var1111110, w76Var.c, 2, value1111110);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111 = hVar.a;
                                Object key1111111 = entry.getKey();
                                Object value1111111 = entry.getValue();
                                pu.b(l26Var1111111, w76Var.a, 1, key1111111);
                                pu.b(l26Var1111111, w76Var.c, 2, value1111111);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111112 = hVar.a;
                                Object key1111112 = entry.getKey();
                                Object value1111112 = entry.getValue();
                                pu.b(l26Var1111112, w76Var.a, 1, key1111112);
                                pu.b(l26Var1111112, w76Var.c, 2, value1111112);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111113 = hVar.a;
                                Object key1111113 = entry.getKey();
                                Object value1111113 = entry.getValue();
                                pu.b(l26Var1111113, w76Var.a, 1, key1111113);
                                pu.b(l26Var1111113, w76Var.c, 2, value1111113);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111114 = hVar.a;
                                Object key1111114 = entry.getKey();
                                Object value1111114 = entry.getValue();
                                pu.b(l26Var1111114, w76Var.a, 1, key1111114);
                                pu.b(l26Var1111114, w76Var.c, 2, value1111114);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111115 = hVar.a;
                                Object key1111115 = entry.getKey();
                                Object value1111115 = entry.getValue();
                                pu.b(l26Var1111115, w76Var.a, 1, key1111115);
                                pu.b(l26Var1111115, w76Var.c, 2, value1111115);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111116 = hVar.a;
                                Object key1111116 = entry.getKey();
                                Object value1111116 = entry.getValue();
                                pu.b(l26Var1111116, w76Var.a, 1, key1111116);
                                pu.b(l26Var1111116, w76Var.c, 2, value1111116);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111117 = hVar.a;
                                Object key1111117 = entry.getKey();
                                Object value1111117 = entry.getValue();
                                pu.b(l26Var1111117, w76Var.a, 1, key1111117);
                                pu.b(l26Var1111117, w76Var.c, 2, value1111117);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111118 = hVar.a;
                                Object key1111118 = entry.getKey();
                                Object value1111118 = entry.getValue();
                                pu.b(l26Var1111118, w76Var.a, 1, key1111118);
                                pu.b(l26Var1111118, w76Var.c, 2, value1111118);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111119 = hVar.a;
                                Object key1111119 = entry.getKey();
                                Object value1111119 = entry.getValue();
                                pu.b(l26Var1111119, w76Var.a, 1, key1111119);
                                pu.b(l26Var1111119, w76Var.c, 2, value1111119);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111110 = hVar.a;
                                Object key11111110 = entry.getKey();
                                Object value11111110 = entry.getValue();
                                pu.b(l26Var11111110, w76Var.a, 1, key11111110);
                                pu.b(l26Var11111110, w76Var.c, 2, value11111110);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111 = hVar.a;
                                Object key11111111 = entry.getKey();
                                Object value11111111 = entry.getValue();
                                pu.b(l26Var11111111, w76Var.a, 1, key11111111);
                                pu.b(l26Var11111111, w76Var.c, 2, value11111111);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111112 = hVar.a;
                                Object key11111112 = entry.getKey();
                                Object value11111112 = entry.getValue();
                                pu.b(l26Var11111112, w76Var.a, 1, key11111112);
                                pu.b(l26Var11111112, w76Var.c, 2, value11111112);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111113 = hVar.a;
                                Object key11111113 = entry.getKey();
                                Object value11111113 = entry.getValue();
                                pu.b(l26Var11111113, w76Var.a, 1, key11111113);
                                pu.b(l26Var11111113, w76Var.c, 2, value11111113);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 5:
                        int iIntValue2 = ((Integer) key).intValue();
                        iH = iIntValue2 >= 0 ? l26.Q(iIntValue2) : 10;
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111114 = hVar.a;
                                Object key11111114 = entry.getKey();
                                Object value11111114 = entry.getValue();
                                pu.b(l26Var11111114, w76Var.a, 1, key11111114);
                                pu.b(l26Var11111114, w76Var.c, 2, value11111114);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111115 = hVar.a;
                                Object key11111115 = entry.getKey();
                                Object value11111115 = entry.getValue();
                                pu.b(l26Var11111115, w76Var.a, 1, key11111115);
                                pu.b(l26Var11111115, w76Var.c, 2, value11111115);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111116 = hVar.a;
                                Object key11111116 = entry.getKey();
                                Object value11111116 = entry.getValue();
                                pu.b(l26Var11111116, w76Var.a, 1, key11111116);
                                pu.b(l26Var11111116, w76Var.c, 2, value11111116);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111117 = hVar.a;
                                Object key11111117 = entry.getKey();
                                Object value11111117 = entry.getValue();
                                pu.b(l26Var11111117, w76Var.a, 1, key11111117);
                                pu.b(l26Var11111117, w76Var.c, 2, value11111117);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111118 = hVar.a;
                                Object key11111118 = entry.getKey();
                                Object value11111118 = entry.getValue();
                                pu.b(l26Var11111118, w76Var.a, 1, key11111118);
                                pu.b(l26Var11111118, w76Var.c, 2, value11111118);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111119 = hVar.a;
                                Object key11111119 = entry.getKey();
                                Object value11111119 = entry.getValue();
                                pu.b(l26Var11111119, w76Var.a, 1, key11111119);
                                pu.b(l26Var11111119, w76Var.c, 2, value11111119);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111110 = hVar.a;
                                Object key111111110 = entry.getKey();
                                Object value111111110 = entry.getValue();
                                pu.b(l26Var111111110, w76Var.a, 1, key111111110);
                                pu.b(l26Var111111110, w76Var.c, 2, value111111110);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111 = hVar.a;
                                Object key111111111 = entry.getKey();
                                Object value111111111 = entry.getValue();
                                pu.b(l26Var111111111, w76Var.a, 1, key111111111);
                                pu.b(l26Var111111111, w76Var.c, 2, value111111111);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111112 = hVar.a;
                                Object key111111112 = entry.getKey();
                                Object value111111112 = entry.getValue();
                                pu.b(l26Var111111112, w76Var.a, 1, key111111112);
                                pu.b(l26Var111111112, w76Var.c, 2, value111111112);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111113 = hVar.a;
                                Object key111111113 = entry.getKey();
                                Object value111111113 = entry.getValue();
                                pu.b(l26Var111111113, w76Var.a, 1, key111111113);
                                pu.b(l26Var111111113, w76Var.c, 2, value111111113);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111114 = hVar.a;
                                Object key111111114 = entry.getKey();
                                Object value111111114 = entry.getValue();
                                pu.b(l26Var111111114, w76Var.a, 1, key111111114);
                                pu.b(l26Var111111114, w76Var.c, 2, value111111114);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111115 = hVar.a;
                                Object key111111115 = entry.getKey();
                                Object value111111115 = entry.getValue();
                                pu.b(l26Var111111115, w76Var.a, 1, key111111115);
                                pu.b(l26Var111111115, w76Var.c, 2, value111111115);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111116 = hVar.a;
                                Object key111111116 = entry.getKey();
                                Object value111111116 = entry.getValue();
                                pu.b(l26Var111111116, w76Var.a, 1, key111111116);
                                pu.b(l26Var111111116, w76Var.c, 2, value111111116);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111117 = hVar.a;
                                Object key111111117 = entry.getKey();
                                Object value111111117 = entry.getValue();
                                pu.b(l26Var111111117, w76Var.a, 1, key111111117);
                                pu.b(l26Var111111117, w76Var.c, 2, value111111117);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111118 = hVar.a;
                                Object key111111118 = entry.getKey();
                                Object value111111118 = entry.getValue();
                                pu.b(l26Var111111118, w76Var.a, 1, key111111118);
                                pu.b(l26Var111111118, w76Var.c, 2, value111111118);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111119 = hVar.a;
                                Object key111111119 = entry.getKey();
                                Object value111111119 = entry.getValue();
                                pu.b(l26Var111111119, w76Var.a, 1, key111111119);
                                pu.b(l26Var111111119, w76Var.c, 2, value111111119);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111110 = hVar.a;
                                Object key1111111110 = entry.getKey();
                                Object value1111111110 = entry.getValue();
                                pu.b(l26Var1111111110, w76Var.a, 1, key1111111110);
                                pu.b(l26Var1111111110, w76Var.c, 2, value1111111110);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111 = hVar.a;
                                Object key1111111111 = entry.getKey();
                                Object value1111111111 = entry.getValue();
                                pu.b(l26Var1111111111, w76Var.a, 1, key1111111111);
                                pu.b(l26Var1111111111, w76Var.c, 2, value1111111111);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 6:
                        ((Long) key).getClass();
                        iH = 8;
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111112 = hVar.a;
                                Object key1111111112 = entry.getKey();
                                Object value1111111112 = entry.getValue();
                                pu.b(l26Var1111111112, w76Var.a, 1, key1111111112);
                                pu.b(l26Var1111111112, w76Var.c, 2, value1111111112);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111113 = hVar.a;
                                Object key1111111113 = entry.getKey();
                                Object value1111111113 = entry.getValue();
                                pu.b(l26Var1111111113, w76Var.a, 1, key1111111113);
                                pu.b(l26Var1111111113, w76Var.c, 2, value1111111113);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111114 = hVar.a;
                                Object key1111111114 = entry.getKey();
                                Object value1111111114 = entry.getValue();
                                pu.b(l26Var1111111114, w76Var.a, 1, key1111111114);
                                pu.b(l26Var1111111114, w76Var.c, 2, value1111111114);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111115 = hVar.a;
                                Object key1111111115 = entry.getKey();
                                Object value1111111115 = entry.getValue();
                                pu.b(l26Var1111111115, w76Var.a, 1, key1111111115);
                                pu.b(l26Var1111111115, w76Var.c, 2, value1111111115);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111116 = hVar.a;
                                Object key1111111116 = entry.getKey();
                                Object value1111111116 = entry.getValue();
                                pu.b(l26Var1111111116, w76Var.a, 1, key1111111116);
                                pu.b(l26Var1111111116, w76Var.c, 2, value1111111116);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111117 = hVar.a;
                                Object key1111111117 = entry.getKey();
                                Object value1111111117 = entry.getValue();
                                pu.b(l26Var1111111117, w76Var.a, 1, key1111111117);
                                pu.b(l26Var1111111117, w76Var.c, 2, value1111111117);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111118 = hVar.a;
                                Object key1111111118 = entry.getKey();
                                Object value1111111118 = entry.getValue();
                                pu.b(l26Var1111111118, w76Var.a, 1, key1111111118);
                                pu.b(l26Var1111111118, w76Var.c, 2, value1111111118);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111119 = hVar.a;
                                Object key1111111119 = entry.getKey();
                                Object value1111111119 = entry.getValue();
                                pu.b(l26Var1111111119, w76Var.a, 1, key1111111119);
                                pu.b(l26Var1111111119, w76Var.c, 2, value1111111119);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111110 = hVar.a;
                                Object key11111111110 = entry.getKey();
                                Object value11111111110 = entry.getValue();
                                pu.b(l26Var11111111110, w76Var.a, 1, key11111111110);
                                pu.b(l26Var11111111110, w76Var.c, 2, value11111111110);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111 = hVar.a;
                                Object key11111111111 = entry.getKey();
                                Object value11111111111 = entry.getValue();
                                pu.b(l26Var11111111111, w76Var.a, 1, key11111111111);
                                pu.b(l26Var11111111111, w76Var.c, 2, value11111111111);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111112 = hVar.a;
                                Object key11111111112 = entry.getKey();
                                Object value11111111112 = entry.getValue();
                                pu.b(l26Var11111111112, w76Var.a, 1, key11111111112);
                                pu.b(l26Var11111111112, w76Var.c, 2, value11111111112);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111113 = hVar.a;
                                Object key11111111113 = entry.getKey();
                                Object value11111111113 = entry.getValue();
                                pu.b(l26Var11111111113, w76Var.a, 1, key11111111113);
                                pu.b(l26Var11111111113, w76Var.c, 2, value11111111113);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111114 = hVar.a;
                                Object key11111111114 = entry.getKey();
                                Object value11111111114 = entry.getValue();
                                pu.b(l26Var11111111114, w76Var.a, 1, key11111111114);
                                pu.b(l26Var11111111114, w76Var.c, 2, value11111111114);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111115 = hVar.a;
                                Object key11111111115 = entry.getKey();
                                Object value11111111115 = entry.getValue();
                                pu.b(l26Var11111111115, w76Var.a, 1, key11111111115);
                                pu.b(l26Var11111111115, w76Var.c, 2, value11111111115);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111116 = hVar.a;
                                Object key11111111116 = entry.getKey();
                                Object value11111111116 = entry.getValue();
                                pu.b(l26Var11111111116, w76Var.a, 1, key11111111116);
                                pu.b(l26Var11111111116, w76Var.c, 2, value11111111116);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111117 = hVar.a;
                                Object key11111111117 = entry.getKey();
                                Object value11111111117 = entry.getValue();
                                pu.b(l26Var11111111117, w76Var.a, 1, key11111111117);
                                pu.b(l26Var11111111117, w76Var.c, 2, value11111111117);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111118 = hVar.a;
                                Object key11111111118 = entry.getKey();
                                Object value11111111118 = entry.getValue();
                                pu.b(l26Var11111111118, w76Var.a, 1, key11111111118);
                                pu.b(l26Var11111111118, w76Var.c, 2, value11111111118);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111119 = hVar.a;
                                Object key11111111119 = entry.getKey();
                                Object value11111111119 = entry.getValue();
                                pu.b(l26Var11111111119, w76Var.a, 1, key11111111119);
                                pu.b(l26Var11111111119, w76Var.c, 2, value11111111119);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 7:
                        ((Integer) key).getClass();
                        iH = 4;
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111110 = hVar.a;
                                Object key111111111110 = entry.getKey();
                                Object value111111111110 = entry.getValue();
                                pu.b(l26Var111111111110, w76Var.a, 1, key111111111110);
                                pu.b(l26Var111111111110, w76Var.c, 2, value111111111110);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111 = hVar.a;
                                Object key111111111111 = entry.getKey();
                                Object value111111111111 = entry.getValue();
                                pu.b(l26Var111111111111, w76Var.a, 1, key111111111111);
                                pu.b(l26Var111111111111, w76Var.c, 2, value111111111111);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111112 = hVar.a;
                                Object key111111111112 = entry.getKey();
                                Object value111111111112 = entry.getValue();
                                pu.b(l26Var111111111112, w76Var.a, 1, key111111111112);
                                pu.b(l26Var111111111112, w76Var.c, 2, value111111111112);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111113 = hVar.a;
                                Object key111111111113 = entry.getKey();
                                Object value111111111113 = entry.getValue();
                                pu.b(l26Var111111111113, w76Var.a, 1, key111111111113);
                                pu.b(l26Var111111111113, w76Var.c, 2, value111111111113);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111114 = hVar.a;
                                Object key111111111114 = entry.getKey();
                                Object value111111111114 = entry.getValue();
                                pu.b(l26Var111111111114, w76Var.a, 1, key111111111114);
                                pu.b(l26Var111111111114, w76Var.c, 2, value111111111114);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111115 = hVar.a;
                                Object key111111111115 = entry.getKey();
                                Object value111111111115 = entry.getValue();
                                pu.b(l26Var111111111115, w76Var.a, 1, key111111111115);
                                pu.b(l26Var111111111115, w76Var.c, 2, value111111111115);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111116 = hVar.a;
                                Object key111111111116 = entry.getKey();
                                Object value111111111116 = entry.getValue();
                                pu.b(l26Var111111111116, w76Var.a, 1, key111111111116);
                                pu.b(l26Var111111111116, w76Var.c, 2, value111111111116);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111117 = hVar.a;
                                Object key111111111117 = entry.getKey();
                                Object value111111111117 = entry.getValue();
                                pu.b(l26Var111111111117, w76Var.a, 1, key111111111117);
                                pu.b(l26Var111111111117, w76Var.c, 2, value111111111117);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111118 = hVar.a;
                                Object key111111111118 = entry.getKey();
                                Object value111111111118 = entry.getValue();
                                pu.b(l26Var111111111118, w76Var.a, 1, key111111111118);
                                pu.b(l26Var111111111118, w76Var.c, 2, value111111111118);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111119 = hVar.a;
                                Object key111111111119 = entry.getKey();
                                Object value111111111119 = entry.getValue();
                                pu.b(l26Var111111111119, w76Var.a, 1, key111111111119);
                                pu.b(l26Var111111111119, w76Var.c, 2, value111111111119);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111110 = hVar.a;
                                Object key1111111111110 = entry.getKey();
                                Object value1111111111110 = entry.getValue();
                                pu.b(l26Var1111111111110, w76Var.a, 1, key1111111111110);
                                pu.b(l26Var1111111111110, w76Var.c, 2, value1111111111110);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111 = hVar.a;
                                Object key1111111111111 = entry.getKey();
                                Object value1111111111111 = entry.getValue();
                                pu.b(l26Var1111111111111, w76Var.a, 1, key1111111111111);
                                pu.b(l26Var1111111111111, w76Var.c, 2, value1111111111111);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111112 = hVar.a;
                                Object key1111111111112 = entry.getKey();
                                Object value1111111111112 = entry.getValue();
                                pu.b(l26Var1111111111112, w76Var.a, 1, key1111111111112);
                                pu.b(l26Var1111111111112, w76Var.c, 2, value1111111111112);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111113 = hVar.a;
                                Object key1111111111113 = entry.getKey();
                                Object value1111111111113 = entry.getValue();
                                pu.b(l26Var1111111111113, w76Var.a, 1, key1111111111113);
                                pu.b(l26Var1111111111113, w76Var.c, 2, value1111111111113);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111114 = hVar.a;
                                Object key1111111111114 = entry.getKey();
                                Object value1111111111114 = entry.getValue();
                                pu.b(l26Var1111111111114, w76Var.a, 1, key1111111111114);
                                pu.b(l26Var1111111111114, w76Var.c, 2, value1111111111114);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111115 = hVar.a;
                                Object key1111111111115 = entry.getKey();
                                Object value1111111111115 = entry.getValue();
                                pu.b(l26Var1111111111115, w76Var.a, 1, key1111111111115);
                                pu.b(l26Var1111111111115, w76Var.c, 2, value1111111111115);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111116 = hVar.a;
                                Object key1111111111116 = entry.getKey();
                                Object value1111111111116 = entry.getValue();
                                pu.b(l26Var1111111111116, w76Var.a, 1, key1111111111116);
                                pu.b(l26Var1111111111116, w76Var.c, 2, value1111111111116);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111117 = hVar.a;
                                Object key1111111111117 = entry.getKey();
                                Object value1111111111117 = entry.getValue();
                                pu.b(l26Var1111111111117, w76Var.a, 1, key1111111111117);
                                pu.b(l26Var1111111111117, w76Var.c, 2, value1111111111117);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 8:
                        ((Boolean) key).getClass();
                        iH = 1;
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111118 = hVar.a;
                                Object key1111111111118 = entry.getKey();
                                Object value1111111111118 = entry.getValue();
                                pu.b(l26Var1111111111118, w76Var.a, 1, key1111111111118);
                                pu.b(l26Var1111111111118, w76Var.c, 2, value1111111111118);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111119 = hVar.a;
                                Object key1111111111119 = entry.getKey();
                                Object value1111111111119 = entry.getValue();
                                pu.b(l26Var1111111111119, w76Var.a, 1, key1111111111119);
                                pu.b(l26Var1111111111119, w76Var.c, 2, value1111111111119);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111110 = hVar.a;
                                Object key11111111111110 = entry.getKey();
                                Object value11111111111110 = entry.getValue();
                                pu.b(l26Var11111111111110, w76Var.a, 1, key11111111111110);
                                pu.b(l26Var11111111111110, w76Var.c, 2, value11111111111110);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111 = hVar.a;
                                Object key11111111111111 = entry.getKey();
                                Object value11111111111111 = entry.getValue();
                                pu.b(l26Var11111111111111, w76Var.a, 1, key11111111111111);
                                pu.b(l26Var11111111111111, w76Var.c, 2, value11111111111111);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111112 = hVar.a;
                                Object key11111111111112 = entry.getKey();
                                Object value11111111111112 = entry.getValue();
                                pu.b(l26Var11111111111112, w76Var.a, 1, key11111111111112);
                                pu.b(l26Var11111111111112, w76Var.c, 2, value11111111111112);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111113 = hVar.a;
                                Object key11111111111113 = entry.getKey();
                                Object value11111111111113 = entry.getValue();
                                pu.b(l26Var11111111111113, w76Var.a, 1, key11111111111113);
                                pu.b(l26Var11111111111113, w76Var.c, 2, value11111111111113);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111114 = hVar.a;
                                Object key11111111111114 = entry.getKey();
                                Object value11111111111114 = entry.getValue();
                                pu.b(l26Var11111111111114, w76Var.a, 1, key11111111111114);
                                pu.b(l26Var11111111111114, w76Var.c, 2, value11111111111114);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111115 = hVar.a;
                                Object key11111111111115 = entry.getKey();
                                Object value11111111111115 = entry.getValue();
                                pu.b(l26Var11111111111115, w76Var.a, 1, key11111111111115);
                                pu.b(l26Var11111111111115, w76Var.c, 2, value11111111111115);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111116 = hVar.a;
                                Object key11111111111116 = entry.getKey();
                                Object value11111111111116 = entry.getValue();
                                pu.b(l26Var11111111111116, w76Var.a, 1, key11111111111116);
                                pu.b(l26Var11111111111116, w76Var.c, 2, value11111111111116);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111117 = hVar.a;
                                Object key11111111111117 = entry.getKey();
                                Object value11111111111117 = entry.getValue();
                                pu.b(l26Var11111111111117, w76Var.a, 1, key11111111111117);
                                pu.b(l26Var11111111111117, w76Var.c, 2, value11111111111117);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111118 = hVar.a;
                                Object key11111111111118 = entry.getKey();
                                Object value11111111111118 = entry.getValue();
                                pu.b(l26Var11111111111118, w76Var.a, 1, key11111111111118);
                                pu.b(l26Var11111111111118, w76Var.c, 2, value11111111111118);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111119 = hVar.a;
                                Object key11111111111119 = entry.getKey();
                                Object value11111111111119 = entry.getValue();
                                pu.b(l26Var11111111111119, w76Var.a, 1, key11111111111119);
                                pu.b(l26Var11111111111119, w76Var.c, 2, value11111111111119);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111110 = hVar.a;
                                Object key111111111111110 = entry.getKey();
                                Object value111111111111110 = entry.getValue();
                                pu.b(l26Var111111111111110, w76Var.a, 1, key111111111111110);
                                pu.b(l26Var111111111111110, w76Var.c, 2, value111111111111110);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111 = hVar.a;
                                Object key111111111111111 = entry.getKey();
                                Object value111111111111111 = entry.getValue();
                                pu.b(l26Var111111111111111, w76Var.a, 1, key111111111111111);
                                pu.b(l26Var111111111111111, w76Var.c, 2, value111111111111111);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111112 = hVar.a;
                                Object key111111111111112 = entry.getKey();
                                Object value111111111111112 = entry.getValue();
                                pu.b(l26Var111111111111112, w76Var.a, 1, key111111111111112);
                                pu.b(l26Var111111111111112, w76Var.c, 2, value111111111111112);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111113 = hVar.a;
                                Object key111111111111113 = entry.getKey();
                                Object value111111111111113 = entry.getValue();
                                pu.b(l26Var111111111111113, w76Var.a, 1, key111111111111113);
                                pu.b(l26Var111111111111113, w76Var.c, 2, value111111111111113);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111114 = hVar.a;
                                Object key111111111111114 = entry.getKey();
                                Object value111111111111114 = entry.getValue();
                                pu.b(l26Var111111111111114, w76Var.a, 1, key111111111111114);
                                pu.b(l26Var111111111111114, w76Var.c, 2, value111111111111114);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111115 = hVar.a;
                                Object key111111111111115 = entry.getKey();
                                Object value111111111111115 = entry.getValue();
                                pu.b(l26Var111111111111115, w76Var.a, 1, key111111111111115);
                                pu.b(l26Var111111111111115, w76Var.c, 2, value111111111111115);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 9:
                        iH = ((sm1) ((t40) key)).a(null);
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111116 = hVar.a;
                                Object key111111111111116 = entry.getKey();
                                Object value111111111111116 = entry.getValue();
                                pu.b(l26Var111111111111116, w76Var.a, 1, key111111111111116);
                                pu.b(l26Var111111111111116, w76Var.c, 2, value111111111111116);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111117 = hVar.a;
                                Object key111111111111117 = entry.getKey();
                                Object value111111111111117 = entry.getValue();
                                pu.b(l26Var111111111111117, w76Var.a, 1, key111111111111117);
                                pu.b(l26Var111111111111117, w76Var.c, 2, value111111111111117);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111118 = hVar.a;
                                Object key111111111111118 = entry.getKey();
                                Object value111111111111118 = entry.getValue();
                                pu.b(l26Var111111111111118, w76Var.a, 1, key111111111111118);
                                pu.b(l26Var111111111111118, w76Var.c, 2, value111111111111118);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111119 = hVar.a;
                                Object key111111111111119 = entry.getKey();
                                Object value111111111111119 = entry.getValue();
                                pu.b(l26Var111111111111119, w76Var.a, 1, key111111111111119);
                                pu.b(l26Var111111111111119, w76Var.c, 2, value111111111111119);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111110 = hVar.a;
                                Object key1111111111111110 = entry.getKey();
                                Object value1111111111111110 = entry.getValue();
                                pu.b(l26Var1111111111111110, w76Var.a, 1, key1111111111111110);
                                pu.b(l26Var1111111111111110, w76Var.c, 2, value1111111111111110);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111 = hVar.a;
                                Object key1111111111111111 = entry.getKey();
                                Object value1111111111111111 = entry.getValue();
                                pu.b(l26Var1111111111111111, w76Var.a, 1, key1111111111111111);
                                pu.b(l26Var1111111111111111, w76Var.c, 2, value1111111111111111);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111112 = hVar.a;
                                Object key1111111111111112 = entry.getKey();
                                Object value1111111111111112 = entry.getValue();
                                pu.b(l26Var1111111111111112, w76Var.a, 1, key1111111111111112);
                                pu.b(l26Var1111111111111112, w76Var.c, 2, value1111111111111112);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111113 = hVar.a;
                                Object key1111111111111113 = entry.getKey();
                                Object value1111111111111113 = entry.getValue();
                                pu.b(l26Var1111111111111113, w76Var.a, 1, key1111111111111113);
                                pu.b(l26Var1111111111111113, w76Var.c, 2, value1111111111111113);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111114 = hVar.a;
                                Object key1111111111111114 = entry.getKey();
                                Object value1111111111111114 = entry.getValue();
                                pu.b(l26Var1111111111111114, w76Var.a, 1, key1111111111111114);
                                pu.b(l26Var1111111111111114, w76Var.c, 2, value1111111111111114);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111115 = hVar.a;
                                Object key1111111111111115 = entry.getKey();
                                Object value1111111111111115 = entry.getValue();
                                pu.b(l26Var1111111111111115, w76Var.a, 1, key1111111111111115);
                                pu.b(l26Var1111111111111115, w76Var.c, 2, value1111111111111115);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111116 = hVar.a;
                                Object key1111111111111116 = entry.getKey();
                                Object value1111111111111116 = entry.getValue();
                                pu.b(l26Var1111111111111116, w76Var.a, 1, key1111111111111116);
                                pu.b(l26Var1111111111111116, w76Var.c, 2, value1111111111111116);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111117 = hVar.a;
                                Object key1111111111111117 = entry.getKey();
                                Object value1111111111111117 = entry.getValue();
                                pu.b(l26Var1111111111111117, w76Var.a, 1, key1111111111111117);
                                pu.b(l26Var1111111111111117, w76Var.c, 2, value1111111111111117);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111118 = hVar.a;
                                Object key1111111111111118 = entry.getKey();
                                Object value1111111111111118 = entry.getValue();
                                pu.b(l26Var1111111111111118, w76Var.a, 1, key1111111111111118);
                                pu.b(l26Var1111111111111118, w76Var.c, 2, value1111111111111118);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111119 = hVar.a;
                                Object key1111111111111119 = entry.getKey();
                                Object value1111111111111119 = entry.getValue();
                                pu.b(l26Var1111111111111119, w76Var.a, 1, key1111111111111119);
                                pu.b(l26Var1111111111111119, w76Var.c, 2, value1111111111111119);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111110 = hVar.a;
                                Object key11111111111111110 = entry.getKey();
                                Object value11111111111111110 = entry.getValue();
                                pu.b(l26Var11111111111111110, w76Var.a, 1, key11111111111111110);
                                pu.b(l26Var11111111111111110, w76Var.c, 2, value11111111111111110);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111 = hVar.a;
                                Object key11111111111111111 = entry.getKey();
                                Object value11111111111111111 = entry.getValue();
                                pu.b(l26Var11111111111111111, w76Var.a, 1, key11111111111111111);
                                pu.b(l26Var11111111111111111, w76Var.c, 2, value11111111111111111);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111112 = hVar.a;
                                Object key11111111111111112 = entry.getKey();
                                Object value11111111111111112 = entry.getValue();
                                pu.b(l26Var11111111111111112, w76Var.a, 1, key11111111111111112);
                                pu.b(l26Var11111111111111112, w76Var.c, 2, value11111111111111112);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111113 = hVar.a;
                                Object key11111111111111113 = entry.getKey();
                                Object value11111111111111113 = entry.getValue();
                                pu.b(l26Var11111111111111113, w76Var.a, 1, key11111111111111113);
                                pu.b(l26Var11111111111111113, w76Var.c, 2, value11111111111111113);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 10:
                        iA = ((sm1) ((t40) key)).a(null);
                        iQ = l26.Q(iA);
                        iH = iA + iQ;
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111114 = hVar.a;
                                Object key11111111111111114 = entry.getKey();
                                Object value11111111111111114 = entry.getValue();
                                pu.b(l26Var11111111111111114, w76Var.a, 1, key11111111111111114);
                                pu.b(l26Var11111111111111114, w76Var.c, 2, value11111111111111114);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111115 = hVar.a;
                                Object key11111111111111115 = entry.getKey();
                                Object value11111111111111115 = entry.getValue();
                                pu.b(l26Var11111111111111115, w76Var.a, 1, key11111111111111115);
                                pu.b(l26Var11111111111111115, w76Var.c, 2, value11111111111111115);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111116 = hVar.a;
                                Object key11111111111111116 = entry.getKey();
                                Object value11111111111111116 = entry.getValue();
                                pu.b(l26Var11111111111111116, w76Var.a, 1, key11111111111111116);
                                pu.b(l26Var11111111111111116, w76Var.c, 2, value11111111111111116);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111117 = hVar.a;
                                Object key11111111111111117 = entry.getKey();
                                Object value11111111111111117 = entry.getValue();
                                pu.b(l26Var11111111111111117, w76Var.a, 1, key11111111111111117);
                                pu.b(l26Var11111111111111117, w76Var.c, 2, value11111111111111117);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111118 = hVar.a;
                                Object key11111111111111118 = entry.getKey();
                                Object value11111111111111118 = entry.getValue();
                                pu.b(l26Var11111111111111118, w76Var.a, 1, key11111111111111118);
                                pu.b(l26Var11111111111111118, w76Var.c, 2, value11111111111111118);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111119 = hVar.a;
                                Object key11111111111111119 = entry.getKey();
                                Object value11111111111111119 = entry.getValue();
                                pu.b(l26Var11111111111111119, w76Var.a, 1, key11111111111111119);
                                pu.b(l26Var11111111111111119, w76Var.c, 2, value11111111111111119);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111110 = hVar.a;
                                Object key111111111111111110 = entry.getKey();
                                Object value111111111111111110 = entry.getValue();
                                pu.b(l26Var111111111111111110, w76Var.a, 1, key111111111111111110);
                                pu.b(l26Var111111111111111110, w76Var.c, 2, value111111111111111110);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111 = hVar.a;
                                Object key111111111111111111 = entry.getKey();
                                Object value111111111111111111 = entry.getValue();
                                pu.b(l26Var111111111111111111, w76Var.a, 1, key111111111111111111);
                                pu.b(l26Var111111111111111111, w76Var.c, 2, value111111111111111111);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111112 = hVar.a;
                                Object key111111111111111112 = entry.getKey();
                                Object value111111111111111112 = entry.getValue();
                                pu.b(l26Var111111111111111112, w76Var.a, 1, key111111111111111112);
                                pu.b(l26Var111111111111111112, w76Var.c, 2, value111111111111111112);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111113 = hVar.a;
                                Object key111111111111111113 = entry.getKey();
                                Object value111111111111111113 = entry.getValue();
                                pu.b(l26Var111111111111111113, w76Var.a, 1, key111111111111111113);
                                pu.b(l26Var111111111111111113, w76Var.c, 2, value111111111111111113);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111114 = hVar.a;
                                Object key111111111111111114 = entry.getKey();
                                Object value111111111111111114 = entry.getValue();
                                pu.b(l26Var111111111111111114, w76Var.a, 1, key111111111111111114);
                                pu.b(l26Var111111111111111114, w76Var.c, 2, value111111111111111114);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111115 = hVar.a;
                                Object key111111111111111115 = entry.getKey();
                                Object value111111111111111115 = entry.getValue();
                                pu.b(l26Var111111111111111115, w76Var.a, 1, key111111111111111115);
                                pu.b(l26Var111111111111111115, w76Var.c, 2, value111111111111111115);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111116 = hVar.a;
                                Object key111111111111111116 = entry.getKey();
                                Object value111111111111111116 = entry.getValue();
                                pu.b(l26Var111111111111111116, w76Var.a, 1, key111111111111111116);
                                pu.b(l26Var111111111111111116, w76Var.c, 2, value111111111111111116);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111117 = hVar.a;
                                Object key111111111111111117 = entry.getKey();
                                Object value111111111111111117 = entry.getValue();
                                pu.b(l26Var111111111111111117, w76Var.a, 1, key111111111111111117);
                                pu.b(l26Var111111111111111117, w76Var.c, 2, value111111111111111117);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111118 = hVar.a;
                                Object key111111111111111118 = entry.getKey();
                                Object value111111111111111118 = entry.getValue();
                                pu.b(l26Var111111111111111118, w76Var.a, 1, key111111111111111118);
                                pu.b(l26Var111111111111111118, w76Var.c, 2, value111111111111111118);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111119 = hVar.a;
                                Object key111111111111111119 = entry.getKey();
                                Object value111111111111111119 = entry.getValue();
                                pu.b(l26Var111111111111111119, w76Var.a, 1, key111111111111111119);
                                pu.b(l26Var111111111111111119, w76Var.c, 2, value111111111111111119);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111110 = hVar.a;
                                Object key1111111111111111110 = entry.getKey();
                                Object value1111111111111111110 = entry.getValue();
                                pu.b(l26Var1111111111111111110, w76Var.a, 1, key1111111111111111110);
                                pu.b(l26Var1111111111111111110, w76Var.c, 2, value1111111111111111110);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111 = hVar.a;
                                Object key1111111111111111111 = entry.getKey();
                                Object value1111111111111111111 = entry.getValue();
                                pu.b(l26Var1111111111111111111, w76Var.a, 1, key1111111111111111111);
                                pu.b(l26Var1111111111111111111, w76Var.c, 2, value1111111111111111111);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 11:
                        iH = key instanceof cy3 ? l26.i((cy3) key) : l26.j((String) key);
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111112 = hVar.a;
                                Object key1111111111111111112 = entry.getKey();
                                Object value1111111111111111112 = entry.getValue();
                                pu.b(l26Var1111111111111111112, w76Var.a, 1, key1111111111111111112);
                                pu.b(l26Var1111111111111111112, w76Var.c, 2, value1111111111111111112);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111113 = hVar.a;
                                Object key1111111111111111113 = entry.getKey();
                                Object value1111111111111111113 = entry.getValue();
                                pu.b(l26Var1111111111111111113, w76Var.a, 1, key1111111111111111113);
                                pu.b(l26Var1111111111111111113, w76Var.c, 2, value1111111111111111113);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111114 = hVar.a;
                                Object key1111111111111111114 = entry.getKey();
                                Object value1111111111111111114 = entry.getValue();
                                pu.b(l26Var1111111111111111114, w76Var.a, 1, key1111111111111111114);
                                pu.b(l26Var1111111111111111114, w76Var.c, 2, value1111111111111111114);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111115 = hVar.a;
                                Object key1111111111111111115 = entry.getKey();
                                Object value1111111111111111115 = entry.getValue();
                                pu.b(l26Var1111111111111111115, w76Var.a, 1, key1111111111111111115);
                                pu.b(l26Var1111111111111111115, w76Var.c, 2, value1111111111111111115);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111116 = hVar.a;
                                Object key1111111111111111116 = entry.getKey();
                                Object value1111111111111111116 = entry.getValue();
                                pu.b(l26Var1111111111111111116, w76Var.a, 1, key1111111111111111116);
                                pu.b(l26Var1111111111111111116, w76Var.c, 2, value1111111111111111116);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111117 = hVar.a;
                                Object key1111111111111111117 = entry.getKey();
                                Object value1111111111111111117 = entry.getValue();
                                pu.b(l26Var1111111111111111117, w76Var.a, 1, key1111111111111111117);
                                pu.b(l26Var1111111111111111117, w76Var.c, 2, value1111111111111111117);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111118 = hVar.a;
                                Object key1111111111111111118 = entry.getKey();
                                Object value1111111111111111118 = entry.getValue();
                                pu.b(l26Var1111111111111111118, w76Var.a, 1, key1111111111111111118);
                                pu.b(l26Var1111111111111111118, w76Var.c, 2, value1111111111111111118);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111119 = hVar.a;
                                Object key1111111111111111119 = entry.getKey();
                                Object value1111111111111111119 = entry.getValue();
                                pu.b(l26Var1111111111111111119, w76Var.a, 1, key1111111111111111119);
                                pu.b(l26Var1111111111111111119, w76Var.c, 2, value1111111111111111119);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111110 = hVar.a;
                                Object key11111111111111111110 = entry.getKey();
                                Object value11111111111111111110 = entry.getValue();
                                pu.b(l26Var11111111111111111110, w76Var.a, 1, key11111111111111111110);
                                pu.b(l26Var11111111111111111110, w76Var.c, 2, value11111111111111111110);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111 = hVar.a;
                                Object key11111111111111111111 = entry.getKey();
                                Object value11111111111111111111 = entry.getValue();
                                pu.b(l26Var11111111111111111111, w76Var.a, 1, key11111111111111111111);
                                pu.b(l26Var11111111111111111111, w76Var.c, 2, value11111111111111111111);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111112 = hVar.a;
                                Object key11111111111111111112 = entry.getKey();
                                Object value11111111111111111112 = entry.getValue();
                                pu.b(l26Var11111111111111111112, w76Var.a, 1, key11111111111111111112);
                                pu.b(l26Var11111111111111111112, w76Var.c, 2, value11111111111111111112);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111113 = hVar.a;
                                Object key11111111111111111113 = entry.getKey();
                                Object value11111111111111111113 = entry.getValue();
                                pu.b(l26Var11111111111111111113, w76Var.a, 1, key11111111111111111113);
                                pu.b(l26Var11111111111111111113, w76Var.c, 2, value11111111111111111113);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111114 = hVar.a;
                                Object key11111111111111111114 = entry.getKey();
                                Object value11111111111111111114 = entry.getValue();
                                pu.b(l26Var11111111111111111114, w76Var.a, 1, key11111111111111111114);
                                pu.b(l26Var11111111111111111114, w76Var.c, 2, value11111111111111111114);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111115 = hVar.a;
                                Object key11111111111111111115 = entry.getKey();
                                Object value11111111111111111115 = entry.getValue();
                                pu.b(l26Var11111111111111111115, w76Var.a, 1, key11111111111111111115);
                                pu.b(l26Var11111111111111111115, w76Var.c, 2, value11111111111111111115);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111116 = hVar.a;
                                Object key11111111111111111116 = entry.getKey();
                                Object value11111111111111111116 = entry.getValue();
                                pu.b(l26Var11111111111111111116, w76Var.a, 1, key11111111111111111116);
                                pu.b(l26Var11111111111111111116, w76Var.c, 2, value11111111111111111116);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111117 = hVar.a;
                                Object key11111111111111111117 = entry.getKey();
                                Object value11111111111111111117 = entry.getValue();
                                pu.b(l26Var11111111111111111117, w76Var.a, 1, key11111111111111111117);
                                pu.b(l26Var11111111111111111117, w76Var.c, 2, value11111111111111111117);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111118 = hVar.a;
                                Object key11111111111111111118 = entry.getKey();
                                Object value11111111111111111118 = entry.getValue();
                                pu.b(l26Var11111111111111111118, w76Var.a, 1, key11111111111111111118);
                                pu.b(l26Var11111111111111111118, w76Var.c, 2, value11111111111111111118);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111119 = hVar.a;
                                Object key11111111111111111119 = entry.getKey();
                                Object value11111111111111111119 = entry.getValue();
                                pu.b(l26Var11111111111111111119, w76Var.a, 1, key11111111111111111119);
                                pu.b(l26Var11111111111111111119, w76Var.c, 2, value11111111111111111119);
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
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111110 = hVar.a;
                                Object key111111111111111111110 = entry.getKey();
                                Object value111111111111111111110 = entry.getValue();
                                pu.b(l26Var111111111111111111110, w76Var.a, 1, key111111111111111111110);
                                pu.b(l26Var111111111111111111110, w76Var.c, 2, value111111111111111111110);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111 = hVar.a;
                                Object key111111111111111111111 = entry.getKey();
                                Object value111111111111111111111 = entry.getValue();
                                pu.b(l26Var111111111111111111111, w76Var.a, 1, key111111111111111111111);
                                pu.b(l26Var111111111111111111111, w76Var.c, 2, value111111111111111111111);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111112 = hVar.a;
                                Object key111111111111111111112 = entry.getKey();
                                Object value111111111111111111112 = entry.getValue();
                                pu.b(l26Var111111111111111111112, w76Var.a, 1, key111111111111111111112);
                                pu.b(l26Var111111111111111111112, w76Var.c, 2, value111111111111111111112);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111113 = hVar.a;
                                Object key111111111111111111113 = entry.getKey();
                                Object value111111111111111111113 = entry.getValue();
                                pu.b(l26Var111111111111111111113, w76Var.a, 1, key111111111111111111113);
                                pu.b(l26Var111111111111111111113, w76Var.c, 2, value111111111111111111113);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111114 = hVar.a;
                                Object key111111111111111111114 = entry.getKey();
                                Object value111111111111111111114 = entry.getValue();
                                pu.b(l26Var111111111111111111114, w76Var.a, 1, key111111111111111111114);
                                pu.b(l26Var111111111111111111114, w76Var.c, 2, value111111111111111111114);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111115 = hVar.a;
                                Object key111111111111111111115 = entry.getKey();
                                Object value111111111111111111115 = entry.getValue();
                                pu.b(l26Var111111111111111111115, w76Var.a, 1, key111111111111111111115);
                                pu.b(l26Var111111111111111111115, w76Var.c, 2, value111111111111111111115);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111116 = hVar.a;
                                Object key111111111111111111116 = entry.getKey();
                                Object value111111111111111111116 = entry.getValue();
                                pu.b(l26Var111111111111111111116, w76Var.a, 1, key111111111111111111116);
                                pu.b(l26Var111111111111111111116, w76Var.c, 2, value111111111111111111116);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111117 = hVar.a;
                                Object key111111111111111111117 = entry.getKey();
                                Object value111111111111111111117 = entry.getValue();
                                pu.b(l26Var111111111111111111117, w76Var.a, 1, key111111111111111111117);
                                pu.b(l26Var111111111111111111117, w76Var.c, 2, value111111111111111111117);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111118 = hVar.a;
                                Object key111111111111111111118 = entry.getKey();
                                Object value111111111111111111118 = entry.getValue();
                                pu.b(l26Var111111111111111111118, w76Var.a, 1, key111111111111111111118);
                                pu.b(l26Var111111111111111111118, w76Var.c, 2, value111111111111111111118);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111119 = hVar.a;
                                Object key111111111111111111119 = entry.getKey();
                                Object value111111111111111111119 = entry.getValue();
                                pu.b(l26Var111111111111111111119, w76Var.a, 1, key111111111111111111119);
                                pu.b(l26Var111111111111111111119, w76Var.c, 2, value111111111111111111119);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111110 = hVar.a;
                                Object key1111111111111111111110 = entry.getKey();
                                Object value1111111111111111111110 = entry.getValue();
                                pu.b(l26Var1111111111111111111110, w76Var.a, 1, key1111111111111111111110);
                                pu.b(l26Var1111111111111111111110, w76Var.c, 2, value1111111111111111111110);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111 = hVar.a;
                                Object key1111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111 = entry.getValue();
                                pu.b(l26Var1111111111111111111111, w76Var.a, 1, key1111111111111111111111);
                                pu.b(l26Var1111111111111111111111, w76Var.c, 2, value1111111111111111111111);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111112 = hVar.a;
                                Object key1111111111111111111112 = entry.getKey();
                                Object value1111111111111111111112 = entry.getValue();
                                pu.b(l26Var1111111111111111111112, w76Var.a, 1, key1111111111111111111112);
                                pu.b(l26Var1111111111111111111112, w76Var.c, 2, value1111111111111111111112);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111113 = hVar.a;
                                Object key1111111111111111111113 = entry.getKey();
                                Object value1111111111111111111113 = entry.getValue();
                                pu.b(l26Var1111111111111111111113, w76Var.a, 1, key1111111111111111111113);
                                pu.b(l26Var1111111111111111111113, w76Var.c, 2, value1111111111111111111113);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111114 = hVar.a;
                                Object key1111111111111111111114 = entry.getKey();
                                Object value1111111111111111111114 = entry.getValue();
                                pu.b(l26Var1111111111111111111114, w76Var.a, 1, key1111111111111111111114);
                                pu.b(l26Var1111111111111111111114, w76Var.c, 2, value1111111111111111111114);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111115 = hVar.a;
                                Object key1111111111111111111115 = entry.getKey();
                                Object value1111111111111111111115 = entry.getValue();
                                pu.b(l26Var1111111111111111111115, w76Var.a, 1, key1111111111111111111115);
                                pu.b(l26Var1111111111111111111115, w76Var.c, 2, value1111111111111111111115);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111116 = hVar.a;
                                Object key1111111111111111111116 = entry.getKey();
                                Object value1111111111111111111116 = entry.getValue();
                                pu.b(l26Var1111111111111111111116, w76Var.a, 1, key1111111111111111111116);
                                pu.b(l26Var1111111111111111111116, w76Var.c, 2, value1111111111111111111116);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111117 = hVar.a;
                                Object key1111111111111111111117 = entry.getKey();
                                Object value1111111111111111111117 = entry.getValue();
                                pu.b(l26Var1111111111111111111117, w76Var.a, 1, key1111111111111111111117);
                                pu.b(l26Var1111111111111111111117, w76Var.c, 2, value1111111111111111111117);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 13:
                        iH = l26.Q(((Integer) key).intValue());
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111118 = hVar.a;
                                Object key1111111111111111111118 = entry.getKey();
                                Object value1111111111111111111118 = entry.getValue();
                                pu.b(l26Var1111111111111111111118, w76Var.a, 1, key1111111111111111111118);
                                pu.b(l26Var1111111111111111111118, w76Var.c, 2, value1111111111111111111118);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111119 = hVar.a;
                                Object key1111111111111111111119 = entry.getKey();
                                Object value1111111111111111111119 = entry.getValue();
                                pu.b(l26Var1111111111111111111119, w76Var.a, 1, key1111111111111111111119);
                                pu.b(l26Var1111111111111111111119, w76Var.c, 2, value1111111111111111111119);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111110 = hVar.a;
                                Object key11111111111111111111110 = entry.getKey();
                                Object value11111111111111111111110 = entry.getValue();
                                pu.b(l26Var11111111111111111111110, w76Var.a, 1, key11111111111111111111110);
                                pu.b(l26Var11111111111111111111110, w76Var.c, 2, value11111111111111111111110);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111 = hVar.a;
                                Object key11111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111 = entry.getValue();
                                pu.b(l26Var11111111111111111111111, w76Var.a, 1, key11111111111111111111111);
                                pu.b(l26Var11111111111111111111111, w76Var.c, 2, value11111111111111111111111);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111112 = hVar.a;
                                Object key11111111111111111111112 = entry.getKey();
                                Object value11111111111111111111112 = entry.getValue();
                                pu.b(l26Var11111111111111111111112, w76Var.a, 1, key11111111111111111111112);
                                pu.b(l26Var11111111111111111111112, w76Var.c, 2, value11111111111111111111112);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111113 = hVar.a;
                                Object key11111111111111111111113 = entry.getKey();
                                Object value11111111111111111111113 = entry.getValue();
                                pu.b(l26Var11111111111111111111113, w76Var.a, 1, key11111111111111111111113);
                                pu.b(l26Var11111111111111111111113, w76Var.c, 2, value11111111111111111111113);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111114 = hVar.a;
                                Object key11111111111111111111114 = entry.getKey();
                                Object value11111111111111111111114 = entry.getValue();
                                pu.b(l26Var11111111111111111111114, w76Var.a, 1, key11111111111111111111114);
                                pu.b(l26Var11111111111111111111114, w76Var.c, 2, value11111111111111111111114);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111115 = hVar.a;
                                Object key11111111111111111111115 = entry.getKey();
                                Object value11111111111111111111115 = entry.getValue();
                                pu.b(l26Var11111111111111111111115, w76Var.a, 1, key11111111111111111111115);
                                pu.b(l26Var11111111111111111111115, w76Var.c, 2, value11111111111111111111115);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111116 = hVar.a;
                                Object key11111111111111111111116 = entry.getKey();
                                Object value11111111111111111111116 = entry.getValue();
                                pu.b(l26Var11111111111111111111116, w76Var.a, 1, key11111111111111111111116);
                                pu.b(l26Var11111111111111111111116, w76Var.c, 2, value11111111111111111111116);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111117 = hVar.a;
                                Object key11111111111111111111117 = entry.getKey();
                                Object value11111111111111111111117 = entry.getValue();
                                pu.b(l26Var11111111111111111111117, w76Var.a, 1, key11111111111111111111117);
                                pu.b(l26Var11111111111111111111117, w76Var.c, 2, value11111111111111111111117);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111118 = hVar.a;
                                Object key11111111111111111111118 = entry.getKey();
                                Object value11111111111111111111118 = entry.getValue();
                                pu.b(l26Var11111111111111111111118, w76Var.a, 1, key11111111111111111111118);
                                pu.b(l26Var11111111111111111111118, w76Var.c, 2, value11111111111111111111118);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111119 = hVar.a;
                                Object key11111111111111111111119 = entry.getKey();
                                Object value11111111111111111111119 = entry.getValue();
                                pu.b(l26Var11111111111111111111119, w76Var.a, 1, key11111111111111111111119);
                                pu.b(l26Var11111111111111111111119, w76Var.c, 2, value11111111111111111111119);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111110 = hVar.a;
                                Object key111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111110 = entry.getValue();
                                pu.b(l26Var111111111111111111111110, w76Var.a, 1, key111111111111111111111110);
                                pu.b(l26Var111111111111111111111110, w76Var.c, 2, value111111111111111111111110);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111 = hVar.a;
                                Object key111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111 = entry.getValue();
                                pu.b(l26Var111111111111111111111111, w76Var.a, 1, key111111111111111111111111);
                                pu.b(l26Var111111111111111111111111, w76Var.c, 2, value111111111111111111111111);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111112 = hVar.a;
                                Object key111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111112 = entry.getValue();
                                pu.b(l26Var111111111111111111111112, w76Var.a, 1, key111111111111111111111112);
                                pu.b(l26Var111111111111111111111112, w76Var.c, 2, value111111111111111111111112);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111113 = hVar.a;
                                Object key111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111113 = entry.getValue();
                                pu.b(l26Var111111111111111111111113, w76Var.a, 1, key111111111111111111111113);
                                pu.b(l26Var111111111111111111111113, w76Var.c, 2, value111111111111111111111113);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111114 = hVar.a;
                                Object key111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111114 = entry.getValue();
                                pu.b(l26Var111111111111111111111114, w76Var.a, 1, key111111111111111111111114);
                                pu.b(l26Var111111111111111111111114, w76Var.c, 2, value111111111111111111111114);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111115 = hVar.a;
                                Object key111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111115 = entry.getValue();
                                pu.b(l26Var111111111111111111111115, w76Var.a, 1, key111111111111111111111115);
                                pu.b(l26Var111111111111111111111115, w76Var.c, 2, value111111111111111111111115);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 14:
                        ((Integer) key).getClass();
                        iH = 4;
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111116 = hVar.a;
                                Object key111111111111111111111116 = entry.getKey();
                                Object value111111111111111111111116 = entry.getValue();
                                pu.b(l26Var111111111111111111111116, w76Var.a, 1, key111111111111111111111116);
                                pu.b(l26Var111111111111111111111116, w76Var.c, 2, value111111111111111111111116);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111117 = hVar.a;
                                Object key111111111111111111111117 = entry.getKey();
                                Object value111111111111111111111117 = entry.getValue();
                                pu.b(l26Var111111111111111111111117, w76Var.a, 1, key111111111111111111111117);
                                pu.b(l26Var111111111111111111111117, w76Var.c, 2, value111111111111111111111117);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111118 = hVar.a;
                                Object key111111111111111111111118 = entry.getKey();
                                Object value111111111111111111111118 = entry.getValue();
                                pu.b(l26Var111111111111111111111118, w76Var.a, 1, key111111111111111111111118);
                                pu.b(l26Var111111111111111111111118, w76Var.c, 2, value111111111111111111111118);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111119 = hVar.a;
                                Object key111111111111111111111119 = entry.getKey();
                                Object value111111111111111111111119 = entry.getValue();
                                pu.b(l26Var111111111111111111111119, w76Var.a, 1, key111111111111111111111119);
                                pu.b(l26Var111111111111111111111119, w76Var.c, 2, value111111111111111111111119);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111110 = hVar.a;
                                Object key1111111111111111111111110 = entry.getKey();
                                Object value1111111111111111111111110 = entry.getValue();
                                pu.b(l26Var1111111111111111111111110, w76Var.a, 1, key1111111111111111111111110);
                                pu.b(l26Var1111111111111111111111110, w76Var.c, 2, value1111111111111111111111110);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111 = hVar.a;
                                Object key1111111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111111 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111, w76Var.a, 1, key1111111111111111111111111);
                                pu.b(l26Var1111111111111111111111111, w76Var.c, 2, value1111111111111111111111111);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111112 = hVar.a;
                                Object key1111111111111111111111112 = entry.getKey();
                                Object value1111111111111111111111112 = entry.getValue();
                                pu.b(l26Var1111111111111111111111112, w76Var.a, 1, key1111111111111111111111112);
                                pu.b(l26Var1111111111111111111111112, w76Var.c, 2, value1111111111111111111111112);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111113 = hVar.a;
                                Object key1111111111111111111111113 = entry.getKey();
                                Object value1111111111111111111111113 = entry.getValue();
                                pu.b(l26Var1111111111111111111111113, w76Var.a, 1, key1111111111111111111111113);
                                pu.b(l26Var1111111111111111111111113, w76Var.c, 2, value1111111111111111111111113);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111114 = hVar.a;
                                Object key1111111111111111111111114 = entry.getKey();
                                Object value1111111111111111111111114 = entry.getValue();
                                pu.b(l26Var1111111111111111111111114, w76Var.a, 1, key1111111111111111111111114);
                                pu.b(l26Var1111111111111111111111114, w76Var.c, 2, value1111111111111111111111114);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111115 = hVar.a;
                                Object key1111111111111111111111115 = entry.getKey();
                                Object value1111111111111111111111115 = entry.getValue();
                                pu.b(l26Var1111111111111111111111115, w76Var.a, 1, key1111111111111111111111115);
                                pu.b(l26Var1111111111111111111111115, w76Var.c, 2, value1111111111111111111111115);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111116 = hVar.a;
                                Object key1111111111111111111111116 = entry.getKey();
                                Object value1111111111111111111111116 = entry.getValue();
                                pu.b(l26Var1111111111111111111111116, w76Var.a, 1, key1111111111111111111111116);
                                pu.b(l26Var1111111111111111111111116, w76Var.c, 2, value1111111111111111111111116);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111117 = hVar.a;
                                Object key1111111111111111111111117 = entry.getKey();
                                Object value1111111111111111111111117 = entry.getValue();
                                pu.b(l26Var1111111111111111111111117, w76Var.a, 1, key1111111111111111111111117);
                                pu.b(l26Var1111111111111111111111117, w76Var.c, 2, value1111111111111111111111117);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111118 = hVar.a;
                                Object key1111111111111111111111118 = entry.getKey();
                                Object value1111111111111111111111118 = entry.getValue();
                                pu.b(l26Var1111111111111111111111118, w76Var.a, 1, key1111111111111111111111118);
                                pu.b(l26Var1111111111111111111111118, w76Var.c, 2, value1111111111111111111111118);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111119 = hVar.a;
                                Object key1111111111111111111111119 = entry.getKey();
                                Object value1111111111111111111111119 = entry.getValue();
                                pu.b(l26Var1111111111111111111111119, w76Var.a, 1, key1111111111111111111111119);
                                pu.b(l26Var1111111111111111111111119, w76Var.c, 2, value1111111111111111111111119);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111110 = hVar.a;
                                Object key11111111111111111111111110 = entry.getKey();
                                Object value11111111111111111111111110 = entry.getValue();
                                pu.b(l26Var11111111111111111111111110, w76Var.a, 1, key11111111111111111111111110);
                                pu.b(l26Var11111111111111111111111110, w76Var.c, 2, value11111111111111111111111110);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111 = hVar.a;
                                Object key11111111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111111 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111, w76Var.a, 1, key11111111111111111111111111);
                                pu.b(l26Var11111111111111111111111111, w76Var.c, 2, value11111111111111111111111111);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111112 = hVar.a;
                                Object key11111111111111111111111112 = entry.getKey();
                                Object value11111111111111111111111112 = entry.getValue();
                                pu.b(l26Var11111111111111111111111112, w76Var.a, 1, key11111111111111111111111112);
                                pu.b(l26Var11111111111111111111111112, w76Var.c, 2, value11111111111111111111111112);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111113 = hVar.a;
                                Object key11111111111111111111111113 = entry.getKey();
                                Object value11111111111111111111111113 = entry.getValue();
                                pu.b(l26Var11111111111111111111111113, w76Var.a, 1, key11111111111111111111111113);
                                pu.b(l26Var11111111111111111111111113, w76Var.c, 2, value11111111111111111111111113);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 15:
                        ((Long) key).getClass();
                        iH = 8;
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111114 = hVar.a;
                                Object key11111111111111111111111114 = entry.getKey();
                                Object value11111111111111111111111114 = entry.getValue();
                                pu.b(l26Var11111111111111111111111114, w76Var.a, 1, key11111111111111111111111114);
                                pu.b(l26Var11111111111111111111111114, w76Var.c, 2, value11111111111111111111111114);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111115 = hVar.a;
                                Object key11111111111111111111111115 = entry.getKey();
                                Object value11111111111111111111111115 = entry.getValue();
                                pu.b(l26Var11111111111111111111111115, w76Var.a, 1, key11111111111111111111111115);
                                pu.b(l26Var11111111111111111111111115, w76Var.c, 2, value11111111111111111111111115);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111116 = hVar.a;
                                Object key11111111111111111111111116 = entry.getKey();
                                Object value11111111111111111111111116 = entry.getValue();
                                pu.b(l26Var11111111111111111111111116, w76Var.a, 1, key11111111111111111111111116);
                                pu.b(l26Var11111111111111111111111116, w76Var.c, 2, value11111111111111111111111116);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111117 = hVar.a;
                                Object key11111111111111111111111117 = entry.getKey();
                                Object value11111111111111111111111117 = entry.getValue();
                                pu.b(l26Var11111111111111111111111117, w76Var.a, 1, key11111111111111111111111117);
                                pu.b(l26Var11111111111111111111111117, w76Var.c, 2, value11111111111111111111111117);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111118 = hVar.a;
                                Object key11111111111111111111111118 = entry.getKey();
                                Object value11111111111111111111111118 = entry.getValue();
                                pu.b(l26Var11111111111111111111111118, w76Var.a, 1, key11111111111111111111111118);
                                pu.b(l26Var11111111111111111111111118, w76Var.c, 2, value11111111111111111111111118);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111119 = hVar.a;
                                Object key11111111111111111111111119 = entry.getKey();
                                Object value11111111111111111111111119 = entry.getValue();
                                pu.b(l26Var11111111111111111111111119, w76Var.a, 1, key11111111111111111111111119);
                                pu.b(l26Var11111111111111111111111119, w76Var.c, 2, value11111111111111111111111119);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111110 = hVar.a;
                                Object key111111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111111110 = entry.getValue();
                                pu.b(l26Var111111111111111111111111110, w76Var.a, 1, key111111111111111111111111110);
                                pu.b(l26Var111111111111111111111111110, w76Var.c, 2, value111111111111111111111111110);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111 = hVar.a;
                                Object key111111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111111 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111, w76Var.a, 1, key111111111111111111111111111);
                                pu.b(l26Var111111111111111111111111111, w76Var.c, 2, value111111111111111111111111111);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111112 = hVar.a;
                                Object key111111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111111112 = entry.getValue();
                                pu.b(l26Var111111111111111111111111112, w76Var.a, 1, key111111111111111111111111112);
                                pu.b(l26Var111111111111111111111111112, w76Var.c, 2, value111111111111111111111111112);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111113 = hVar.a;
                                Object key111111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111111113 = entry.getValue();
                                pu.b(l26Var111111111111111111111111113, w76Var.a, 1, key111111111111111111111111113);
                                pu.b(l26Var111111111111111111111111113, w76Var.c, 2, value111111111111111111111111113);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111114 = hVar.a;
                                Object key111111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111111114 = entry.getValue();
                                pu.b(l26Var111111111111111111111111114, w76Var.a, 1, key111111111111111111111111114);
                                pu.b(l26Var111111111111111111111111114, w76Var.c, 2, value111111111111111111111111114);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111115 = hVar.a;
                                Object key111111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111111115 = entry.getValue();
                                pu.b(l26Var111111111111111111111111115, w76Var.a, 1, key111111111111111111111111115);
                                pu.b(l26Var111111111111111111111111115, w76Var.c, 2, value111111111111111111111111115);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111116 = hVar.a;
                                Object key111111111111111111111111116 = entry.getKey();
                                Object value111111111111111111111111116 = entry.getValue();
                                pu.b(l26Var111111111111111111111111116, w76Var.a, 1, key111111111111111111111111116);
                                pu.b(l26Var111111111111111111111111116, w76Var.c, 2, value111111111111111111111111116);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111117 = hVar.a;
                                Object key111111111111111111111111117 = entry.getKey();
                                Object value111111111111111111111111117 = entry.getValue();
                                pu.b(l26Var111111111111111111111111117, w76Var.a, 1, key111111111111111111111111117);
                                pu.b(l26Var111111111111111111111111117, w76Var.c, 2, value111111111111111111111111117);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111118 = hVar.a;
                                Object key111111111111111111111111118 = entry.getKey();
                                Object value111111111111111111111111118 = entry.getValue();
                                pu.b(l26Var111111111111111111111111118, w76Var.a, 1, key111111111111111111111111118);
                                pu.b(l26Var111111111111111111111111118, w76Var.c, 2, value111111111111111111111111118);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111119 = hVar.a;
                                Object key111111111111111111111111119 = entry.getKey();
                                Object value111111111111111111111111119 = entry.getValue();
                                pu.b(l26Var111111111111111111111111119, w76Var.a, 1, key111111111111111111111111119);
                                pu.b(l26Var111111111111111111111111119, w76Var.c, 2, value111111111111111111111111119);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111110 = hVar.a;
                                Object key1111111111111111111111111110 = entry.getKey();
                                Object value1111111111111111111111111110 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111110, w76Var.a, 1, key1111111111111111111111111110);
                                pu.b(l26Var1111111111111111111111111110, w76Var.c, 2, value1111111111111111111111111110);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111111 = hVar.a;
                                Object key1111111111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111111111 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111111, w76Var.a, 1, key1111111111111111111111111111);
                                pu.b(l26Var1111111111111111111111111111, w76Var.c, 2, value1111111111111111111111111111);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 16:
                        iH = l26.Q(l26.R(((Integer) key).intValue()));
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111112 = hVar.a;
                                Object key1111111111111111111111111112 = entry.getKey();
                                Object value1111111111111111111111111112 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111112, w76Var.a, 1, key1111111111111111111111111112);
                                pu.b(l26Var1111111111111111111111111112, w76Var.c, 2, value1111111111111111111111111112);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111113 = hVar.a;
                                Object key1111111111111111111111111113 = entry.getKey();
                                Object value1111111111111111111111111113 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111113, w76Var.a, 1, key1111111111111111111111111113);
                                pu.b(l26Var1111111111111111111111111113, w76Var.c, 2, value1111111111111111111111111113);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111114 = hVar.a;
                                Object key1111111111111111111111111114 = entry.getKey();
                                Object value1111111111111111111111111114 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111114, w76Var.a, 1, key1111111111111111111111111114);
                                pu.b(l26Var1111111111111111111111111114, w76Var.c, 2, value1111111111111111111111111114);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111115 = hVar.a;
                                Object key1111111111111111111111111115 = entry.getKey();
                                Object value1111111111111111111111111115 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111115, w76Var.a, 1, key1111111111111111111111111115);
                                pu.b(l26Var1111111111111111111111111115, w76Var.c, 2, value1111111111111111111111111115);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111116 = hVar.a;
                                Object key1111111111111111111111111116 = entry.getKey();
                                Object value1111111111111111111111111116 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111116, w76Var.a, 1, key1111111111111111111111111116);
                                pu.b(l26Var1111111111111111111111111116, w76Var.c, 2, value1111111111111111111111111116);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111117 = hVar.a;
                                Object key1111111111111111111111111117 = entry.getKey();
                                Object value1111111111111111111111111117 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111117, w76Var.a, 1, key1111111111111111111111111117);
                                pu.b(l26Var1111111111111111111111111117, w76Var.c, 2, value1111111111111111111111111117);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111118 = hVar.a;
                                Object key1111111111111111111111111118 = entry.getKey();
                                Object value1111111111111111111111111118 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111118, w76Var.a, 1, key1111111111111111111111111118);
                                pu.b(l26Var1111111111111111111111111118, w76Var.c, 2, value1111111111111111111111111118);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111119 = hVar.a;
                                Object key1111111111111111111111111119 = entry.getKey();
                                Object value1111111111111111111111111119 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111119, w76Var.a, 1, key1111111111111111111111111119);
                                pu.b(l26Var1111111111111111111111111119, w76Var.c, 2, value1111111111111111111111111119);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111110 = hVar.a;
                                Object key11111111111111111111111111110 = entry.getKey();
                                Object value11111111111111111111111111110 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111110, w76Var.a, 1, key11111111111111111111111111110);
                                pu.b(l26Var11111111111111111111111111110, w76Var.c, 2, value11111111111111111111111111110);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111111 = hVar.a;
                                Object key11111111111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111111111 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111111, w76Var.a, 1, key11111111111111111111111111111);
                                pu.b(l26Var11111111111111111111111111111, w76Var.c, 2, value11111111111111111111111111111);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111112 = hVar.a;
                                Object key11111111111111111111111111112 = entry.getKey();
                                Object value11111111111111111111111111112 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111112, w76Var.a, 1, key11111111111111111111111111112);
                                pu.b(l26Var11111111111111111111111111112, w76Var.c, 2, value11111111111111111111111111112);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111113 = hVar.a;
                                Object key11111111111111111111111111113 = entry.getKey();
                                Object value11111111111111111111111111113 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111113, w76Var.a, 1, key11111111111111111111111111113);
                                pu.b(l26Var11111111111111111111111111113, w76Var.c, 2, value11111111111111111111111111113);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111114 = hVar.a;
                                Object key11111111111111111111111111114 = entry.getKey();
                                Object value11111111111111111111111111114 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111114, w76Var.a, 1, key11111111111111111111111111114);
                                pu.b(l26Var11111111111111111111111111114, w76Var.c, 2, value11111111111111111111111111114);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111115 = hVar.a;
                                Object key11111111111111111111111111115 = entry.getKey();
                                Object value11111111111111111111111111115 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111115, w76Var.a, 1, key11111111111111111111111111115);
                                pu.b(l26Var11111111111111111111111111115, w76Var.c, 2, value11111111111111111111111111115);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111116 = hVar.a;
                                Object key11111111111111111111111111116 = entry.getKey();
                                Object value11111111111111111111111111116 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111116, w76Var.a, 1, key11111111111111111111111111116);
                                pu.b(l26Var11111111111111111111111111116, w76Var.c, 2, value11111111111111111111111111116);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111117 = hVar.a;
                                Object key11111111111111111111111111117 = entry.getKey();
                                Object value11111111111111111111111111117 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111117, w76Var.a, 1, key11111111111111111111111111117);
                                pu.b(l26Var11111111111111111111111111117, w76Var.c, 2, value11111111111111111111111111117);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111118 = hVar.a;
                                Object key11111111111111111111111111118 = entry.getKey();
                                Object value11111111111111111111111111118 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111118, w76Var.a, 1, key11111111111111111111111111118);
                                pu.b(l26Var11111111111111111111111111118, w76Var.c, 2, value11111111111111111111111111118);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111119 = hVar.a;
                                Object key11111111111111111111111111119 = entry.getKey();
                                Object value11111111111111111111111111119 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111119, w76Var.a, 1, key11111111111111111111111111119);
                                pu.b(l26Var11111111111111111111111111119, w76Var.c, 2, value11111111111111111111111111119);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 17:
                        iH = l26.h(l26.s(((Long) key).longValue()));
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111110 = hVar.a;
                                Object key111111111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111111111110 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111110, w76Var.a, 1, key111111111111111111111111111110);
                                pu.b(l26Var111111111111111111111111111110, w76Var.c, 2, value111111111111111111111111111110);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111111 = hVar.a;
                                Object key111111111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111111111 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111111, w76Var.a, 1, key111111111111111111111111111111);
                                pu.b(l26Var111111111111111111111111111111, w76Var.c, 2, value111111111111111111111111111111);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111112 = hVar.a;
                                Object key111111111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111111111112 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111112, w76Var.a, 1, key111111111111111111111111111112);
                                pu.b(l26Var111111111111111111111111111112, w76Var.c, 2, value111111111111111111111111111112);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111113 = hVar.a;
                                Object key111111111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111111111113 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111113, w76Var.a, 1, key111111111111111111111111111113);
                                pu.b(l26Var111111111111111111111111111113, w76Var.c, 2, value111111111111111111111111111113);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111114 = hVar.a;
                                Object key111111111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111111111114 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111114, w76Var.a, 1, key111111111111111111111111111114);
                                pu.b(l26Var111111111111111111111111111114, w76Var.c, 2, value111111111111111111111111111114);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111115 = hVar.a;
                                Object key111111111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111111111115 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111115, w76Var.a, 1, key111111111111111111111111111115);
                                pu.b(l26Var111111111111111111111111111115, w76Var.c, 2, value111111111111111111111111111115);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111116 = hVar.a;
                                Object key111111111111111111111111111116 = entry.getKey();
                                Object value111111111111111111111111111116 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111116, w76Var.a, 1, key111111111111111111111111111116);
                                pu.b(l26Var111111111111111111111111111116, w76Var.c, 2, value111111111111111111111111111116);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111117 = hVar.a;
                                Object key111111111111111111111111111117 = entry.getKey();
                                Object value111111111111111111111111111117 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111117, w76Var.a, 1, key111111111111111111111111111117);
                                pu.b(l26Var111111111111111111111111111117, w76Var.c, 2, value111111111111111111111111111117);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111118 = hVar.a;
                                Object key111111111111111111111111111118 = entry.getKey();
                                Object value111111111111111111111111111118 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111118, w76Var.a, 1, key111111111111111111111111111118);
                                pu.b(l26Var111111111111111111111111111118, w76Var.c, 2, value111111111111111111111111111118);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111119 = hVar.a;
                                Object key111111111111111111111111111119 = entry.getKey();
                                Object value111111111111111111111111111119 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111119, w76Var.a, 1, key111111111111111111111111111119);
                                pu.b(l26Var111111111111111111111111111119, w76Var.c, 2, value111111111111111111111111111119);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111111110 = hVar.a;
                                Object key1111111111111111111111111111110 = entry.getKey();
                                Object value1111111111111111111111111111110 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111111110, w76Var.a, 1, key1111111111111111111111111111110);
                                pu.b(l26Var1111111111111111111111111111110, w76Var.c, 2, value1111111111111111111111111111110);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111111111 = hVar.a;
                                Object key1111111111111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111111111111 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111111111, w76Var.a, 1, key1111111111111111111111111111111);
                                pu.b(l26Var1111111111111111111111111111111, w76Var.c, 2, value1111111111111111111111111111111);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111111112 = hVar.a;
                                Object key1111111111111111111111111111112 = entry.getKey();
                                Object value1111111111111111111111111111112 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111111112, w76Var.a, 1, key1111111111111111111111111111112);
                                pu.b(l26Var1111111111111111111111111111112, w76Var.c, 2, value1111111111111111111111111111112);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111111113 = hVar.a;
                                Object key1111111111111111111111111111113 = entry.getKey();
                                Object value1111111111111111111111111111113 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111111113, w76Var.a, 1, key1111111111111111111111111111113);
                                pu.b(l26Var1111111111111111111111111111113, w76Var.c, 2, value1111111111111111111111111111113);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111111114 = hVar.a;
                                Object key1111111111111111111111111111114 = entry.getKey();
                                Object value1111111111111111111111111111114 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111111114, w76Var.a, 1, key1111111111111111111111111111114);
                                pu.b(l26Var1111111111111111111111111111114, w76Var.c, 2, value1111111111111111111111111111114);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111111115 = hVar.a;
                                Object key1111111111111111111111111111115 = entry.getKey();
                                Object value1111111111111111111111111111115 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111111115, w76Var.a, 1, key1111111111111111111111111111115);
                                pu.b(l26Var1111111111111111111111111111115, w76Var.c, 2, value1111111111111111111111111111115);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111111116 = hVar.a;
                                Object key1111111111111111111111111111116 = entry.getKey();
                                Object value1111111111111111111111111111116 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111111116, w76Var.a, 1, key1111111111111111111111111111116);
                                pu.b(l26Var1111111111111111111111111111116, w76Var.c, 2, value1111111111111111111111111111116);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111111117 = hVar.a;
                                Object key1111111111111111111111111111117 = entry.getKey();
                                Object value1111111111111111111111111111117 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111111117, w76Var.a, 1, key1111111111111111111111111111117);
                                pu.b(l26Var1111111111111111111111111111117, w76Var.c, 2, value1111111111111111111111111111117);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 18:
                        iH = key instanceof yp3 ? l26.y(((yp3) key).a()) : l26.y(((Integer) key).intValue());
                        i3 = iH + iP2;
                        a85Var = w76Var.c;
                        iP = l26.P(2);
                        if (a85Var == a85Var3) {
                            iP *= 2;
                        }
                        switch (iArr[a85Var.ordinal()]) {
                            case 1:
                                ((Double) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111111118 = hVar.a;
                                Object key1111111111111111111111111111118 = entry.getKey();
                                Object value1111111111111111111111111111118 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111111118, w76Var.a, 1, key1111111111111111111111111111118);
                                pu.b(l26Var1111111111111111111111111111118, w76Var.c, 2, value1111111111111111111111111111118);
                                break;
                            case 2:
                                ((Float) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var1111111111111111111111111111119 = hVar.a;
                                Object key1111111111111111111111111111119 = entry.getKey();
                                Object value1111111111111111111111111111119 = entry.getValue();
                                pu.b(l26Var1111111111111111111111111111119, w76Var.a, 1, key1111111111111111111111111111119);
                                pu.b(l26Var1111111111111111111111111111119, w76Var.c, 2, value1111111111111111111111111111119);
                                break;
                            case 3:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111111110 = hVar.a;
                                Object key11111111111111111111111111111110 = entry.getKey();
                                Object value11111111111111111111111111111110 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111111110, w76Var.a, 1, key11111111111111111111111111111110);
                                pu.b(l26Var11111111111111111111111111111110, w76Var.c, 2, value11111111111111111111111111111110);
                                break;
                            case 4:
                                iH2 = l26.h(((Long) value).longValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111111111 = hVar.a;
                                Object key11111111111111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111111111111 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111111111, w76Var.a, 1, key11111111111111111111111111111111);
                                pu.b(l26Var11111111111111111111111111111111, w76Var.c, 2, value11111111111111111111111111111111);
                                break;
                            case 5:
                                iIntValue = ((Integer) value).intValue();
                                if (iIntValue >= 0) {
                                    iH2 = l26.Q(iIntValue);
                                } else {
                                    iH2 = 10;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111111112 = hVar.a;
                                Object key11111111111111111111111111111112 = entry.getKey();
                                Object value11111111111111111111111111111112 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111111112, w76Var.a, 1, key11111111111111111111111111111112);
                                pu.b(l26Var11111111111111111111111111111112, w76Var.c, 2, value11111111111111111111111111111112);
                                break;
                            case 6:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111111113 = hVar.a;
                                Object key11111111111111111111111111111113 = entry.getKey();
                                Object value11111111111111111111111111111113 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111111113, w76Var.a, 1, key11111111111111111111111111111113);
                                pu.b(l26Var11111111111111111111111111111113, w76Var.c, 2, value11111111111111111111111111111113);
                                break;
                            case 7:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111111114 = hVar.a;
                                Object key11111111111111111111111111111114 = entry.getKey();
                                Object value11111111111111111111111111111114 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111111114, w76Var.a, 1, key11111111111111111111111111111114);
                                pu.b(l26Var11111111111111111111111111111114, w76Var.c, 2, value11111111111111111111111111111114);
                                break;
                            case 8:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111111115 = hVar.a;
                                Object key11111111111111111111111111111115 = entry.getKey();
                                Object value11111111111111111111111111111115 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111111115, w76Var.a, 1, key11111111111111111111111111111115);
                                pu.b(l26Var11111111111111111111111111111115, w76Var.c, 2, value11111111111111111111111111111115);
                                break;
                            case 9:
                                iH2 = ((sm1) ((t40) value)).a(null);
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111111116 = hVar.a;
                                Object key11111111111111111111111111111116 = entry.getKey();
                                Object value11111111111111111111111111111116 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111111116, w76Var.a, 1, key11111111111111111111111111111116);
                                pu.b(l26Var11111111111111111111111111111116, w76Var.c, 2, value11111111111111111111111111111116);
                                break;
                            case 10:
                                iA2 = ((sm1) ((t40) value)).a(null);
                                iQ2 = l26.Q(iA2);
                                iH2 = iQ2 + iA2;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111111117 = hVar.a;
                                Object key11111111111111111111111111111117 = entry.getKey();
                                Object value11111111111111111111111111111117 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111111117, w76Var.a, 1, key11111111111111111111111111111117);
                                pu.b(l26Var11111111111111111111111111111117, w76Var.c, 2, value11111111111111111111111111111117);
                                break;
                            case 11:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iH2 = l26.j((String) value);
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111111118 = hVar.a;
                                Object key11111111111111111111111111111118 = entry.getKey();
                                Object value11111111111111111111111111111118 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111111118, w76Var.a, 1, key11111111111111111111111111111118);
                                pu.b(l26Var11111111111111111111111111111118, w76Var.c, 2, value11111111111111111111111111111118);
                                break;
                            case 12:
                                if (value instanceof cy3) {
                                    iH2 = l26.i((cy3) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iQ2 = l26.Q(iA2);
                                    iH2 = iQ2 + iA2;
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var11111111111111111111111111111119 = hVar.a;
                                Object key11111111111111111111111111111119 = entry.getKey();
                                Object value11111111111111111111111111111119 = entry.getValue();
                                pu.b(l26Var11111111111111111111111111111119, w76Var.a, 1, key11111111111111111111111111111119);
                                pu.b(l26Var11111111111111111111111111111119, w76Var.c, 2, value11111111111111111111111111111119);
                                break;
                            case 13:
                                iH2 = l26.Q(((Integer) value).intValue());
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111111110 = hVar.a;
                                Object key111111111111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111111111111110 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111111110, w76Var.a, 1, key111111111111111111111111111111110);
                                pu.b(l26Var111111111111111111111111111111110, w76Var.c, 2, value111111111111111111111111111111110);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111111111 = hVar.a;
                                Object key111111111111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111111111111 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111111111, w76Var.a, 1, key111111111111111111111111111111111);
                                pu.b(l26Var111111111111111111111111111111111, w76Var.c, 2, value111111111111111111111111111111111);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111111112 = hVar.a;
                                Object key111111111111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111111111111112 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111111112, w76Var.a, 1, key111111111111111111111111111111112);
                                pu.b(l26Var111111111111111111111111111111112, w76Var.c, 2, value111111111111111111111111111111112);
                                break;
                            case 16:
                                iH2 = l26.Q(l26.R(((Integer) value).intValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111111113 = hVar.a;
                                Object key111111111111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111111111111113 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111111113, w76Var.a, 1, key111111111111111111111111111111113);
                                pu.b(l26Var111111111111111111111111111111113, w76Var.c, 2, value111111111111111111111111111111113);
                                break;
                            case 17:
                                iH2 = l26.h(l26.s(((Long) value).longValue()));
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111111114 = hVar.a;
                                Object key111111111111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111111111111114 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111111114, w76Var.a, 1, key111111111111111111111111111111114);
                                pu.b(l26Var111111111111111111111111111111114, w76Var.c, 2, value111111111111111111111111111111114);
                                break;
                            case 18:
                                if (value instanceof yp3) {
                                    iH2 = l26.y(((yp3) value).a());
                                } else {
                                    iH2 = l26.y(((Integer) value).intValue());
                                }
                                l26Var.U(iH2 + iP + i3);
                                l26 l26Var111111111111111111111111111111115 = hVar.a;
                                Object key111111111111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111111111111115 = entry.getValue();
                                pu.b(l26Var111111111111111111111111111111115, w76Var.a, 1, key111111111111111111111111111111115);
                                pu.b(l26Var111111111111111111111111111111115, w76Var.c, 2, value111111111111111111111111111111115);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:147:0x069c A[Catch: all -> 0x0412, TryCatch #1 {all -> 0x0412, blocks: (B:145:0x0697, B:147:0x069c, B:148:0x06a1, B:115:0x040d, B:118:0x0415, B:119:0x0429, B:120:0x043d, B:121:0x0451, B:122:0x0465, B:123:0x0479, B:124:0x048d, B:125:0x04a1, B:126:0x04b5, B:127:0x04cc, B:128:0x04e9, B:129:0x0504, B:130:0x0521, B:131:0x053c, B:132:0x055a, B:133:0x0575, B:134:0x0590, B:135:0x05aa, B:136:0x05b8, B:137:0x05d3, B:138:0x05ee, B:139:0x060b, B:140:0x0626, B:141:0x0642, B:142:0x065e, B:143:0x0678), top: B:167:0x0697 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x06ad A[LOOP:2: B:151:0x06a9->B:153:0x06ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:155:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:160:0x06c4 A[LOOP:1: B:158:0x06c0->B:160:0x06c4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:162:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:258:0x06a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:? A[RETURN, SYNTHETIC] */
    public final void w(c43 c43Var, Object obj, qc4 qc4Var, lj ljVar) throws Throwable {
        Object obj2;
        int i;
        lj ljVar2;
        int i2;
        Object objF;
        m06 m06Var = this;
        Object obj3 = obj;
        qc4 qc4Var2 = qc4Var;
        lj ljVar3 = ljVar;
        Object objQ = null;
        while (true) {
            try {
                int iA = qc4Var2.a();
                int i3 = (iA < m06Var.c || iA > m06Var.d) ? -1 : m06Var.i(iA, 0);
                if (i3 >= 0) {
                    int iX = m06Var.X(i3);
                    try {
                        switch (W(iX)) {
                            case 0:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU = U(iX);
                                qc4Var2.h(1);
                                ca2.f(obj2, jU, qc4Var2.a.j());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 1:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU2 = U(iX);
                                qc4Var2.h(5);
                                ca2.g(obj2, jU2, qc4Var2.a.o());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 2:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU3 = U(iX);
                                qc4Var2.h(0);
                                ca2.c.h(obj2, jU3, qc4Var2.a.q());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 3:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU4 = U(iX);
                                qc4Var2.h(0);
                                ca2.c.h(obj2, jU4, qc4Var2.a.z());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 4:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU5 = U(iX);
                                qc4Var2.h(0);
                                ca2.h(obj2, jU5, qc4Var2.a.p());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 5:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU6 = U(iX);
                                qc4Var2.h(1);
                                ca2.c.h(obj2, jU6, qc4Var2.a.n());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 6:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU7 = U(iX);
                                qc4Var2.h(5);
                                ca2.h(obj2, jU7, qc4Var2.a.m());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 7:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU8 = U(iX);
                                qc4Var2.h(0);
                                ca2.j(obj2, jU8, qc4Var2.a.g());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 8:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                m06Var.y(obj2, iX, qc4Var2);
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 9:
                                m06Var = m06Var;
                                obj2 = obj3;
                                int i4 = i3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                t40 t40Var = (t40) m06Var.I(i4, obj2);
                                f32 f32VarO = m06Var.O(i4);
                                qc4Var2.h(2);
                                qc4Var2.i(t40Var, f32VarO, ljVar2);
                                m06Var.V(i4, obj2, t40Var);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 10:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU9 = U(iX);
                                qc4Var2.h(2);
                                ca2.i(obj2, jU9, qc4Var2.a.i());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 11:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU10 = U(iX);
                                qc4Var2.h(0);
                                ca2.h(obj2, jU10, qc4Var2.a.y());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 12:
                                int i5 = i3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2.h(0);
                                int iL = qc4Var2.a.l();
                                m06Var.t(i5);
                                ca2.h(obj2, U(iX), iL);
                                m06Var.Q(i5, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 13:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU11 = U(iX);
                                qc4Var2.h(5);
                                ca2.h(obj2, jU11, qc4Var2.a.r());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 14:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU12 = U(iX);
                                qc4Var2.h(1);
                                ca2.c.h(obj2, jU12, qc4Var2.a.s());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 15:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU13 = U(iX);
                                qc4Var2.h(0);
                                ca2.h(obj2, jU13, qc4Var2.a.t());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 16:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                long jU14 = U(iX);
                                qc4Var2.h(0);
                                ca2.c.h(obj2, jU14, qc4Var2.a.u());
                                m06Var.Q(i3, obj2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 17:
                                m06Var = m06Var;
                                obj2 = obj3;
                                int i6 = i3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                t40 t40Var2 = (t40) m06Var.I(i6, obj2);
                                qc4Var2.d(t40Var2, m06Var.O(i6), ljVar2);
                                m06Var.V(i6, obj2, t40Var2);
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 18:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2.m(m06Var.l.c(obj2, U(iX)));
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 19:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2.r(m06Var.l.c(obj2, U(iX)));
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 20:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2.t(m06Var.l.c(obj2, U(iX)));
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 21:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2.z(m06Var.l.c(obj2, U(iX)));
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 22:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2.s(m06Var.l.c(obj2, U(iX)));
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 23:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2.q(m06Var.l.c(obj2, U(iX)));
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 24:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2.p(m06Var.l.c(obj2, U(iX)));
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 25:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2.f(m06Var.l.c(obj2, U(iX)));
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 26:
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                m06Var = m06Var;
                                obj2 = obj3;
                                try {
                                    m06Var.K(obj2, iX, qc4Var2);
                                    break;
                                } catch (dh1 unused) {
                                    try {
                                        c43Var.getClass();
                                        if (objQ == null) {
                                            objQ = c43.a(obj2);
                                        }
                                        if (!c43.c(objQ, qc4Var2)) {
                                            for (i2 = m06Var.i; i2 < m06Var.j; i2++) {
                                                objQ = m06Var.q(m06Var.h[i2], obj2, objQ);
                                            }
                                            if (objQ != null) {
                                                c43.b(obj2, objQ);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        for (i = m06Var.i; i < m06Var.j; i++) {
                                            objQ = m06Var.q(m06Var.h[i], obj2, objQ);
                                        }
                                        if (objQ != null) {
                                            c43Var.getClass();
                                            c43.b(obj2, objQ);
                                        }
                                        throw th;
                                    }
                                }
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 27:
                                try {
                                    try {
                                        m06Var.z(obj3, iX, qc4Var2, m06Var.O(i3), ljVar);
                                        m06Var = m06Var;
                                        obj2 = obj3;
                                        qc4Var2 = qc4Var2;
                                        ljVar2 = ljVar;
                                    } catch (dh1 unused2) {
                                        ljVar2 = ljVar;
                                        obj2 = obj3;
                                        c43Var.getClass();
                                        if (objQ == null) {
                                            objQ = c43.a(obj2);
                                        }
                                        if (!c43.c(objQ, qc4Var2)) {
                                            while (i2 < m06Var.j) {
                                                objQ = m06Var.q(m06Var.h[i2], obj2, objQ);
                                            }
                                            if (objQ != null) {
                                                c43.b(obj2, objQ);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                } catch (dh1 unused3) {
                                    ljVar2 = ljVar;
                                }
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 28:
                                qc4Var2.j(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 29:
                                qc4Var2.y(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 30:
                                int i7 = i3;
                                List listC = m06Var.l.c(obj3, U(iX));
                                qc4Var2.o(listC);
                                m06Var.t(i7);
                                objF = uc2.f(obj3, iA, listC, objQ, c43Var);
                                objQ = objF;
                                ljVar3 = ljVar;
                                break;
                            case 31:
                                qc4Var2.u(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 32:
                                qc4Var2.v(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 33:
                                qc4Var2.w(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 34:
                                qc4Var2.x(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 35:
                                qc4Var2.m(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 36:
                                qc4Var2.r(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                                qc4Var2.t(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 38:
                                qc4Var2.z(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                                qc4Var2.s(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                                qc4Var2.q(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                                qc4Var2.p(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                                qc4Var2.f(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                                qc4Var2.y(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                                int i8 = i3;
                                List listC2 = m06Var.l.c(obj3, U(iX));
                                qc4Var2.o(listC2);
                                m06Var.t(i8);
                                objF = uc2.f(obj3, iA, listC2, objQ, c43Var);
                                objQ = objF;
                                ljVar3 = ljVar;
                                break;
                            case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                                qc4Var2.u(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                                qc4Var2.v(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                                qc4Var2.w(m06Var.l.c(obj3, U(iX)));
                                ljVar2 = ljVar;
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                                try {
                                    qc4Var2.x(m06Var.l.c(obj3, U(iX)));
                                    ljVar2 = ljVar;
                                    m06Var = m06Var;
                                    obj2 = obj3;
                                    qc4Var2 = qc4Var2;
                                } catch (dh1 unused4) {
                                    ljVar2 = ljVar;
                                    m06Var = m06Var;
                                    obj2 = obj3;
                                    qc4Var2 = qc4Var2;
                                    c43Var.getClass();
                                    if (objQ == null) {
                                        objQ = c43.a(obj2);
                                    }
                                    if (!c43.c(objQ, qc4Var2)) {
                                        while (i2 < m06Var.j) {
                                            objQ = m06Var.q(m06Var.h[i2], obj2, objQ);
                                        }
                                        if (objQ != null) {
                                            c43.b(obj2, objQ);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                                try {
                                    obj3 = obj;
                                    try {
                                        m06Var.B(obj3, U(iX), qc4Var, m06Var.O(i3), ljVar);
                                        qc4Var2 = qc4Var;
                                        ljVar2 = ljVar;
                                        m06Var = m06Var;
                                        obj2 = obj3;
                                        qc4Var2 = qc4Var2;
                                    } catch (dh1 unused5) {
                                        ljVar2 = ljVar;
                                        m06Var = m06Var;
                                        obj2 = obj3;
                                        qc4Var2 = qc4Var;
                                        c43Var.getClass();
                                        if (objQ == null) {
                                            objQ = c43.a(obj2);
                                        }
                                        if (!c43.c(objQ, qc4Var2)) {
                                            while (i2 < m06Var.j) {
                                                objQ = m06Var.q(m06Var.h[i2], obj2, objQ);
                                            }
                                            if (objQ != null) {
                                                c43.b(obj2, objQ);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    obj3 = obj2;
                                    m06Var = m06Var;
                                    qc4Var2 = qc4Var2;
                                    ljVar3 = ljVar2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    obj3 = obj;
                                    m06Var = m06Var;
                                    obj2 = obj3;
                                    while (i < m06Var.j) {
                                        objQ = m06Var.q(m06Var.h[i], obj2, objQ);
                                    }
                                    if (objQ != null) {
                                        c43Var.getClass();
                                        c43.b(obj2, objQ);
                                    }
                                    throw th;
                                }
                                break;
                            case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                                try {
                                    try {
                                        m06Var.A(obj3, i3, m06Var.G(i3), ljVar3, qc4Var);
                                        qc4Var2 = qc4Var;
                                        ljVar2 = ljVar;
                                        m06Var = m06Var;
                                        obj2 = obj;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        m06Var = m06Var;
                                        obj2 = obj;
                                        while (i < m06Var.j) {
                                            objQ = m06Var.q(m06Var.h[i], obj2, objQ);
                                        }
                                        if (objQ != null) {
                                            c43Var.getClass();
                                            c43.b(obj2, objQ);
                                        }
                                        throw th;
                                    }
                                } catch (dh1 unused6) {
                                    qc4Var2 = qc4Var;
                                    ljVar2 = ljVar;
                                    m06Var = m06Var;
                                    obj2 = obj;
                                    c43Var.getClass();
                                    if (objQ == null) {
                                        objQ = c43.a(obj2);
                                    }
                                    if (!c43.c(objQ, qc4Var2)) {
                                        while (i2 < m06Var.j) {
                                            objQ = m06Var.q(m06Var.h[i2], obj2, objQ);
                                        }
                                        if (objQ != null) {
                                            c43.b(obj2, objQ);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                                long jU15 = U(iX);
                                qc4Var2.h(1);
                                ca2.i(obj3, jU15, Double.valueOf(qc4Var2.a.j()));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                                long jU16 = U(iX);
                                qc4Var2.h(5);
                                ca2.i(obj3, jU16, Float.valueOf(qc4Var2.a.o()));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
                                long jU17 = U(iX);
                                qc4Var2.h(0);
                                ca2.i(obj3, jU17, Long.valueOf(qc4Var2.a.q()));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                                long jU18 = U(iX);
                                qc4Var2.h(0);
                                ca2.i(obj3, jU18, Long.valueOf(qc4Var2.a.z()));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
                                long jU19 = U(iX);
                                qc4Var2.h(0);
                                ca2.i(obj3, jU19, Integer.valueOf(qc4Var2.a.p()));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                                long jU20 = U(iX);
                                qc4Var2.h(1);
                                ca2.i(obj3, jU20, Long.valueOf(qc4Var2.a.n()));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
                                long jU21 = U(iX);
                                qc4Var2.h(5);
                                ca2.i(obj3, jU21, Integer.valueOf(qc4Var2.a.m()));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                                long jU22 = U(iX);
                                qc4Var2.h(0);
                                ca2.i(obj3, jU22, Boolean.valueOf(qc4Var2.a.g()));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                                m06Var.y(obj3, iX, qc4Var2);
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                                t40 t40Var3 = (t40) m06Var.H(iA, i3, obj3);
                                f32 f32VarO2 = m06Var.O(i3);
                                qc4Var2.h(2);
                                qc4Var2.i(t40Var3, f32VarO2, ljVar3);
                                m06Var.x(obj3, iA, i3, t40Var3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                                long jU23 = U(iX);
                                qc4Var2.h(2);
                                ca2.i(obj3, jU23, qc4Var2.a.i());
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                                long jU24 = U(iX);
                                qc4Var2.h(0);
                                ca2.i(obj3, jU24, Integer.valueOf(qc4Var2.a.y()));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
                                qc4Var2.h(0);
                                int iL2 = qc4Var2.a.l();
                                m06Var.t(i3);
                                ca2.i(obj3, U(iX), Integer.valueOf(iL2));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case 64:
                                long jU25 = U(iX);
                                qc4Var2.h(5);
                                ca2.i(obj3, jU25, Integer.valueOf(qc4Var2.a.r()));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                                long jU26 = U(iX);
                                qc4Var2.h(1);
                                ca2.i(obj3, jU26, Long.valueOf(qc4Var2.a.s()));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                                long jU27 = U(iX);
                                qc4Var2.h(0);
                                ca2.i(obj3, jU27, Integer.valueOf(qc4Var2.a.t()));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                                long jU28 = U(iX);
                                qc4Var2.h(0);
                                ca2.i(obj3, jU28, Long.valueOf(qc4Var2.a.u()));
                                m06Var.P(iA, i3, obj3);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
                                t40 t40Var4 = (t40) m06Var.H(iA, i3, obj3);
                                qc4Var2.d(t40Var4, m06Var.O(i3), ljVar3);
                                m06Var.x(obj3, iA, i3, t40Var4);
                                m06Var = m06Var;
                                obj2 = obj3;
                                qc4Var2 = qc4Var2;
                                ljVar2 = ljVar3;
                                obj3 = obj2;
                                m06Var = m06Var;
                                qc4Var2 = qc4Var2;
                                ljVar3 = ljVar2;
                                break;
                            default:
                                if (objQ == null) {
                                    c43Var.getClass();
                                    objQ = c43.a(obj3);
                                }
                                c43Var.getClass();
                                if (!c43.c(objQ, qc4Var2)) {
                                    for (int i9 = m06Var.i; i9 < m06Var.j; i9++) {
                                        objQ = m06Var.q(m06Var.h[i9], obj3, objQ);
                                    }
                                    if (objQ != null) {
                                        c43.b(obj3, objQ);
                                        return;
                                    }
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (dh1 unused7) {
                        m06Var = m06Var;
                        obj2 = obj3;
                        qc4Var2 = qc4Var2;
                        ljVar2 = ljVar3;
                    }
                } else {
                    if (iA == Integer.MAX_VALUE) {
                        for (int i10 = m06Var.i; i10 < m06Var.j; i10++) {
                            objQ = m06Var.q(m06Var.h[i10], obj3, objQ);
                        }
                        if (objQ != null) {
                            c43Var.getClass();
                            c43.b(obj3, objQ);
                            return;
                        }
                        return;
                    }
                    c43Var.getClass();
                    if (objQ == null) {
                        objQ = c43.a(obj3);
                    }
                    if (!c43.c(objQ, qc4Var2)) {
                        for (int i11 = m06Var.i; i11 < m06Var.j; i11++) {
                            objQ = m06Var.q(m06Var.h[i11], obj3, objQ);
                        }
                        if (objQ != null) {
                            c43.b(obj3, objQ);
                            return;
                        }
                        return;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public final void x(Object obj, int i, int i2, Object obj2) {
        p.putObject(obj, this.a[i2 + 1] & 1048575, obj2);
        P(i, i2, obj);
    }

    public final void y(Object obj, int i, qc4 qc4Var) throws dh1 {
        if ((536870912 & i) != 0) {
            qc4Var.h(2);
            ca2.c.c(i & 1048575, obj, qc4Var.a.w());
            return;
        }
        if (this.f) {
            qc4Var.h(2);
            ca2.c.c(i & 1048575, obj, qc4Var.a.v());
            return;
        }
        qc4Var.h(2);
        ca2.c.c(i & 1048575, obj, qc4Var.a.i());
    }

    public final void z(Object obj, int i, qc4 qc4Var, f32 f32Var, lj ljVar) throws hr1 {
        int iX;
        List listC = this.l.c(obj, i & 1048575);
        int i2 = qc4Var.b;
        if ((i2 & 7) != 2) {
            int i3 = hr1.b;
            throw new dh1();
        }
        do {
            sm1 sm1VarA = f32Var.a();
            qc4Var.i(sm1VarA, f32Var, ljVar);
            f32Var.b(sm1VarA);
            listC.add(sm1VarA);
            if (qc4Var.a.e() || qc4Var.d != 0) {
                return;
            } else {
                iX = qc4Var.a.x();
            }
        } while (iX == i2);
        qc4Var.d = iX;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:64:0x0100 A[LOOP:2: B:59:0x00ef->B:64:0x0100, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0125 A[SYNTHETIC] */
    @Override // com.snap.camerakit.internal.f32
    public final boolean a(Object obj) {
        List list;
        f32 f32VarO;
        int i;
        boolean zD;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean zD2 = true;
            if (i3 >= this.i) {
                return true;
            }
            int i5 = this.h[i3];
            int[] iArr = this.a;
            int i6 = iArr[i5];
            int i7 = iArr[i5 + 1];
            int i8 = iArr[i5 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i2) {
                if (i9 != 1048575) {
                    i4 = p.getInt(obj, i9);
                }
                i2 = i9;
            }
            if ((268435456 & i7) != 0) {
                if (i2 == 1048575) {
                    zD = D(i5, obj);
                } else {
                    zD = (i4 & i10) != 0;
                }
                if (!zD) {
                    return false;
                }
            }
            int i11 = (267386880 & i7) >>> 20;
            if (i11 == 9 || i11 == 17) {
                if (i2 == 1048575) {
                    zD2 = D(i5, obj);
                } else if ((i10 & i4) == 0) {
                    zD2 = false;
                }
                if (zD2) {
                    if (!O(i5).a(ca2.c.s(obj, i7 & 1048575))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (i11 == 27) {
                list = (List) ca2.c.s(obj, i7 & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    f32VarO = O(i5);
                    for (i = 0; i < list.size(); i++) {
                        if (!f32VarO.a(list.get(i))) {
                            return false;
                        }
                    }
                }
            } else if (i11 == 60 || i11 == 68) {
                if (C(i6, i5, obj)) {
                    if (!O(i5).a(ca2.c.s(obj, i7 & 1048575))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (i11 == 49) {
                list = (List) ca2.c.s(obj, i7 & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    f32VarO = O(i5);
                    while (i < list.size()) {
                        if (!f32VarO.a(list.get(i))) {
                            return false;
                        }
                    }
                }
            } else if (i11 != 50) {
                continue;
            } else {
                p90 p90Var = this.n;
                Object objS = ca2.c.s(obj, i7 & 1048575);
                p90Var.getClass();
                wo woVar = (wo) objS;
                if (woVar.isEmpty()) {
                    continue;
                } else {
                    Object objG = G(i5);
                    this.n.getClass();
                    if (((m4) objG).a.c.a() != ai5.MESSAGE) {
                        continue;
                    } else {
                        f32 f32VarA = null;
                        for (Object obj2 : woVar.values()) {
                            if (f32VarA == null) {
                                f32VarA = xo.c.a(obj2.getClass());
                            }
                            if (!f32VarA.a(obj2)) {
                                return false;
                            }
                        }
                    }
                }
            }
            i3++;
        }
    }

    @Override // com.snap.camerakit.internal.f32
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (S(obj)) {
            obj2.getClass();
            int i = 0;
            while (true) {
                int[] iArr = this.a;
                if (i < iArr.length) {
                    int i2 = iArr[i + 1];
                    long j = 1048575 & i2;
                    int i3 = iArr[i];
                    switch ((i2 & 267386880) >>> 20) {
                        case 0:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var = ca2.c;
                                zz1Var.e(obj3, j, zz1Var.o(obj2, j));
                                Q(i, obj3);
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 1:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var2 = ca2.c;
                                zz1Var2.f(obj3, j, zz1Var2.p(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 2:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var3 = ca2.c;
                                zz1Var3.h(obj3, j, zz1Var3.r(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 3:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var4 = ca2.c;
                                zz1Var4.h(obj3, j, zz1Var4.r(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 4:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var5 = ca2.c;
                                zz1Var5.g(obj3, j, zz1Var5.q(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 5:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var6 = ca2.c;
                                zz1Var6.h(obj3, j, zz1Var6.r(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 6:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var7 = ca2.c;
                                zz1Var7.g(obj3, j, zz1Var7.q(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 7:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var8 = ca2.c;
                                zz1Var8.i(obj3, j, zz1Var8.k(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 8:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var9 = ca2.c;
                                zz1Var9.c(j, obj3, zz1Var9.s(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 9:
                            obj3 = obj;
                            J(i, obj3, obj2);
                            continue;
                            i += 3;
                            obj = obj3;
                            break;
                        case 10:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var10 = ca2.c;
                                zz1Var10.c(j, obj3, zz1Var10.s(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 11:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var11 = ca2.c;
                                zz1Var11.g(obj3, j, zz1Var11.q(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 12:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var12 = ca2.c;
                                zz1Var12.g(obj3, j, zz1Var12.q(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 13:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var13 = ca2.c;
                                zz1Var13.g(obj3, j, zz1Var13.q(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 14:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var14 = ca2.c;
                                zz1Var14.h(obj3, j, zz1Var14.r(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 15:
                            obj3 = obj;
                            if (D(i, obj2)) {
                                zz1 zz1Var15 = ca2.c;
                                zz1Var15.g(obj3, j, zz1Var15.q(obj2, j));
                                Q(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 16:
                            if (D(i, obj2)) {
                                zz1 zz1Var16 = ca2.c;
                                obj3 = obj;
                                zz1Var16.h(obj3, j, zz1Var16.r(obj2, j));
                                Q(i, obj3);
                            }
                            i += 3;
                            obj = obj3;
                            break;
                        case 17:
                            J(i, obj, obj2);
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
                        case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                        case 38:
                        case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                        case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                        case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                        case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                        case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                        case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                        case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                        case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                        case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                        case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                        case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                            this.l.a(j, obj, obj2);
                            break;
                        case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                            p90 p90Var = this.n;
                            Class cls = uc2.a;
                            zz1 zz1Var17 = ca2.c;
                            Object objS = zz1Var17.s(obj, j);
                            Object objS2 = zz1Var17.s(obj2, j);
                            p90Var.getClass();
                            zz1Var17.c(j, obj, p90.c(objS, objS2));
                            break;
                        case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                        case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                        case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
                        case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                        case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
                        case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                        case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
                        case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                        case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                            if (C(i3, i, obj2)) {
                                zz1 zz1Var18 = ca2.c;
                                zz1Var18.c(j, obj, zz1Var18.s(obj2, j));
                                P(i3, i, obj);
                            }
                            break;
                        case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                            R(i, obj, obj2);
                            break;
                        case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                        case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                        case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
                        case 64:
                        case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                        case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                        case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                            if (C(i3, i, obj2)) {
                                zz1 zz1Var19 = ca2.c;
                                zz1Var19.c(j, obj, zz1Var19.s(obj2, j));
                                P(i3, i, obj);
                            }
                            break;
                        case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
                            R(i, obj, obj2);
                            break;
                    }
                    obj3 = obj;
                    i += 3;
                    obj = obj3;
                } else {
                    uc2.j(this.m, obj, obj2);
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
    }
}
