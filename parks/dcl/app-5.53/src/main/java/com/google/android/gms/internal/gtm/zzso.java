package com.google.android.gms.internal.gtm;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzso<T> implements zzsz<T> {
    private static final int[] zzbcw = new int[0];
    private static final Unsafe zzbcx = zztx.zzro();
    private final int[] zzbcy;
    private final Object[] zzbcz;
    private final int zzbda;
    private final int zzbdb;
    private final zzsk zzbdc;
    private final boolean zzbdd;
    private final boolean zzbde;
    private final boolean zzbdf;
    private final boolean zzbdg;
    private final int[] zzbdh;
    private final int zzbdi;
    private final int zzbdj;
    private final zzsr zzbdk;
    private final zzru zzbdl;
    private final zztr<?, ?> zzbdm;
    private final zzqq<?> zzbdn;
    private final zzsf zzbdo;

    private zzso(int[] iArr, Object[] objArr, int i, int i2, zzsk zzskVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzsr zzsrVar, zzru zzruVar, zztr<?, ?> zztrVar, zzqq<?> zzqqVar, zzsf zzsfVar) {
        this.zzbcy = iArr;
        this.zzbcz = objArr;
        this.zzbda = i;
        this.zzbdb = i2;
        this.zzbde = zzskVar instanceof zzrc;
        this.zzbdf = z;
        this.zzbdd = zzqqVar != null && zzqqVar.zze(zzskVar);
        this.zzbdg = false;
        this.zzbdh = iArr2;
        this.zzbdi = i3;
        this.zzbdj = i4;
        this.zzbdk = zzsrVar;
        this.zzbdl = zzruVar;
        this.zzbdm = zztrVar;
        this.zzbdn = zzqqVar;
        this.zzbdc = zzskVar;
        this.zzbdo = zzsfVar;
    }

    private static boolean zzbt(int i) {
        return (i & 536870912) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0371  */
    /* JADX WARN: Code duplicated, block: B:171:0x0375  */
    /* JADX WARN: Code duplicated, block: B:173:0x0380  */
    /* JADX WARN: Code duplicated, block: B:176:0x038c A[LOOP:6: B:174:0x0384->B:176:0x038c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:179:0x039c  */
    /* JADX WARN: Code duplicated, block: B:182:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:183:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:185:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:187:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:191:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:195:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:217:0x0396 A[EDGE_INSN: B:217:0x0396->B:177:0x0396 BREAK  A[LOOP:6: B:174:0x0384->B:176:0x038c], SYNTHETIC] */
    static <T> zzso<T> zza(Class<T> cls, zzsi zzsiVar, zzsr zzsrVar, zzru zzruVar, zztr<?, ?> zztrVar, zzqq<?> zzqqVar, zzsf zzsfVar) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iObjectFieldOffset;
        int i21;
        int iObjectFieldOffset2;
        int i22;
        int i23;
        int i24;
        int iCharAt2;
        int i25;
        Object obj;
        Field fieldZza;
        int i26;
        int i27;
        char cCharAt9;
        int i28;
        Field fieldZza2;
        Field fieldZza3;
        int i29;
        int i30;
        char cCharAt10;
        int i31;
        char cCharAt11;
        int i32;
        int i33;
        char cCharAt12;
        int i34;
        char cCharAt13;
        char cCharAt14;
        if (zzsiVar instanceof zzsx) {
            zzsx zzsxVar = (zzsx) zzsiVar;
            int i35 = 0;
            boolean z = zzsxVar.zzql() == zzrc.zze.zzbba;
            String strZzqt = zzsxVar.zzqt();
            int length = strZzqt.length();
            int iCharAt3 = strZzqt.charAt(0);
            if (iCharAt3 >= 55296) {
                int i36 = iCharAt3 & 8191;
                int i37 = 1;
                int i38 = 13;
                while (true) {
                    i = i37 + 1;
                    cCharAt14 = strZzqt.charAt(i37);
                    if (cCharAt14 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt14 & 8191) << i38;
                    i38 += 13;
                    i37 = i;
                }
                iCharAt3 = i36 | (cCharAt14 << i38);
            } else {
                i = 1;
            }
            int i39 = i + 1;
            int iCharAt4 = strZzqt.charAt(i);
            if (iCharAt4 >= 55296) {
                int i40 = iCharAt4 & 8191;
                int i41 = 13;
                while (true) {
                    i34 = i39 + 1;
                    cCharAt13 = strZzqt.charAt(i39);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt13 & 8191) << i41;
                    i41 += 13;
                    i39 = i34;
                }
                iCharAt4 = i40 | (cCharAt13 << i41);
                i39 = i34;
            }
            if (iCharAt4 == 0) {
                i4 = 0;
                iCharAt = 0;
                i6 = 0;
                i7 = 0;
                i3 = 0;
                iArr = zzbcw;
                i5 = 0;
            } else {
                int i42 = i39 + 1;
                int iCharAt5 = strZzqt.charAt(i39);
                if (iCharAt5 >= 55296) {
                    int i43 = iCharAt5 & 8191;
                    int i44 = 13;
                    while (true) {
                        i15 = i42 + 1;
                        cCharAt8 = strZzqt.charAt(i42);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i43 |= (cCharAt8 & 8191) << i44;
                        i44 += 13;
                        i42 = i15;
                    }
                    iCharAt5 = i43 | (cCharAt8 << i44);
                    i42 = i15;
                }
                int i45 = i42 + 1;
                int iCharAt6 = strZzqt.charAt(i42);
                if (iCharAt6 >= 55296) {
                    int i46 = iCharAt6 & 8191;
                    int i47 = 13;
                    while (true) {
                        i14 = i45 + 1;
                        cCharAt7 = strZzqt.charAt(i45);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i46 |= (cCharAt7 & 8191) << i47;
                        i47 += 13;
                        i45 = i14;
                    }
                    iCharAt6 = i46 | (cCharAt7 << i47);
                    i45 = i14;
                }
                int i48 = i45 + 1;
                iCharAt = strZzqt.charAt(i45);
                if (iCharAt >= 55296) {
                    int i49 = iCharAt & 8191;
                    int i50 = 13;
                    while (true) {
                        i13 = i48 + 1;
                        cCharAt6 = strZzqt.charAt(i48);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i49 |= (cCharAt6 & 8191) << i50;
                        i50 += 13;
                        i48 = i13;
                    }
                    iCharAt = i49 | (cCharAt6 << i50);
                    i48 = i13;
                }
                int i51 = i48 + 1;
                int iCharAt7 = strZzqt.charAt(i48);
                if (iCharAt7 >= 55296) {
                    int i52 = iCharAt7 & 8191;
                    int i53 = 13;
                    while (true) {
                        i12 = i51 + 1;
                        cCharAt5 = strZzqt.charAt(i51);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i52 |= (cCharAt5 & 8191) << i53;
                        i53 += 13;
                        i51 = i12;
                    }
                    iCharAt7 = i52 | (cCharAt5 << i53);
                    i51 = i12;
                }
                int i54 = i51 + 1;
                int iCharAt8 = strZzqt.charAt(i51);
                if (iCharAt8 >= 55296) {
                    int i55 = iCharAt8 & 8191;
                    int i56 = 13;
                    while (true) {
                        i11 = i54 + 1;
                        cCharAt4 = strZzqt.charAt(i54);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i55 |= (cCharAt4 & 8191) << i56;
                        i56 += 13;
                        i54 = i11;
                    }
                    iCharAt8 = i55 | (cCharAt4 << i56);
                    i54 = i11;
                }
                int i57 = i54 + 1;
                int iCharAt9 = strZzqt.charAt(i54);
                if (iCharAt9 >= 55296) {
                    int i58 = iCharAt9 & 8191;
                    int i59 = 13;
                    while (true) {
                        i10 = i57 + 1;
                        cCharAt3 = strZzqt.charAt(i57);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i58 |= (cCharAt3 & 8191) << i59;
                        i59 += 13;
                        i57 = i10;
                    }
                    iCharAt9 = i58 | (cCharAt3 << i59);
                    i57 = i10;
                }
                int i60 = i57 + 1;
                int iCharAt10 = strZzqt.charAt(i57);
                if (iCharAt10 >= 55296) {
                    int i61 = iCharAt10 & 8191;
                    int i62 = i60;
                    int i63 = 13;
                    while (true) {
                        i9 = i62 + 1;
                        cCharAt2 = strZzqt.charAt(i62);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i61 |= (cCharAt2 & 8191) << i63;
                        i63 += 13;
                        i62 = i9;
                    }
                    iCharAt10 = i61 | (cCharAt2 << i63);
                    i2 = i9;
                } else {
                    i2 = i60;
                }
                int i64 = i2 + 1;
                int iCharAt11 = strZzqt.charAt(i2);
                if (iCharAt11 >= 55296) {
                    int i65 = iCharAt11 & 8191;
                    int i66 = i64;
                    int i67 = 13;
                    while (true) {
                        i8 = i66 + 1;
                        cCharAt = strZzqt.charAt(i66);
                        if (cCharAt < 55296) {
                            break;
                        }
                        i65 |= (cCharAt & 8191) << i67;
                        i67 += 13;
                        i66 = i8;
                    }
                    iCharAt11 = i65 | (cCharAt << i67);
                    i64 = i8;
                }
                int[] iArr2 = new int[iCharAt11 + iCharAt9 + iCharAt10];
                i3 = (iCharAt5 << 1) + iCharAt6;
                int i68 = iCharAt8;
                iArr = iArr2;
                i4 = i68;
                i5 = iCharAt7;
                i6 = iCharAt9;
                i7 = iCharAt11;
                i35 = iCharAt5;
                i39 = i64;
            }
            int i69 = 1;
            Unsafe unsafe = zzbcx;
            Object[] objArrZzqu = zzsxVar.zzqu();
            Class<?> cls2 = zzsxVar.zzqn().getClass();
            int[] iArr3 = new int[i4 * 3];
            Object[] objArr = new Object[i4 << 1];
            int i70 = i6 + i7;
            int i71 = i70;
            int i72 = i7;
            int i73 = 0;
            int i74 = 0;
            while (i39 < length) {
                int i75 = i39 + 1;
                int iCharAt12 = strZzqt.charAt(i39);
                int[] iArr4 = iArr3;
                if (iCharAt12 >= 55296) {
                    int i76 = iCharAt12 & 8191;
                    int i77 = i75;
                    int i78 = 13;
                    while (true) {
                        i33 = i77 + 1;
                        cCharAt12 = strZzqt.charAt(i77);
                        i16 = length;
                        if (cCharAt12 < 55296) {
                            break;
                        }
                        i76 |= (cCharAt12 & 8191) << i78;
                        i78 += 13;
                        i77 = i33;
                        length = i16;
                    }
                    iCharAt12 = i76 | (cCharAt12 << i78);
                    i17 = i33;
                } else {
                    i16 = length;
                    i17 = i75;
                }
                int i79 = i17 + 1;
                int iCharAt13 = strZzqt.charAt(i17);
                if (iCharAt13 >= 55296) {
                    int i80 = iCharAt13 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i31 = i81 + 1;
                        cCharAt11 = strZzqt.charAt(i81);
                        i32 = i80;
                        if (cCharAt11 < 55296) {
                            break;
                        }
                        i80 = i32 | ((cCharAt11 & 8191) << i82);
                        i82 += 13;
                        i81 = i31;
                    }
                    iCharAt13 = i32 | (cCharAt11 << i82);
                    i18 = i31;
                } else {
                    i18 = i79;
                }
                int i83 = i35;
                int i84 = iCharAt13 & 255;
                int i85 = iCharAt3;
                if ((iCharAt13 & 1024) != 0) {
                    iArr[i73] = i74;
                    i73++;
                }
                Object[] objArr2 = objArr;
                if (i84 >= 51) {
                    int i86 = i18 + 1;
                    int iCharAt14 = strZzqt.charAt(i18);
                    char c = 55296;
                    if (iCharAt14 >= 55296) {
                        int i87 = iCharAt14 & 8191;
                        int i88 = 13;
                        while (true) {
                            i30 = i86 + 1;
                            cCharAt10 = strZzqt.charAt(i86);
                            if (cCharAt10 < c) {
                                break;
                            }
                            i87 |= (cCharAt10 & 8191) << i88;
                            i88 += 13;
                            i86 = i30;
                            c = 55296;
                        }
                        iCharAt14 = i87 | (cCharAt10 << i88);
                        i86 = i30;
                    }
                    int i89 = i84 - 51;
                    int i90 = iCharAt14;
                    if (i89 == 9 || i89 == 17) {
                        objArr2[((i74 / 3) << 1) + 1] = objArrZzqu[i3];
                        i3++;
                    } else if (i89 == 12 && (i85 & 1) == (i29 = i69)) {
                        objArr2[((i74 / 3) << i29) + i29] = objArrZzqu[i3];
                        i3++;
                    }
                    int i91 = i90 << 1;
                    Object obj2 = objArrZzqu[i91];
                    if (obj2 instanceof Field) {
                        fieldZza2 = (Field) obj2;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj2);
                        objArrZzqu[i91] = fieldZza2;
                    }
                    int i92 = i86;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza2);
                    int i93 = i91 + 1;
                    Object obj3 = objArrZzqu[i93];
                    if (obj3 instanceof Field) {
                        fieldZza3 = (Field) obj3;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj3);
                        objArrZzqu[i93] = fieldZza3;
                    }
                    i19 = iCharAt12;
                    i39 = i92;
                    strZzqt = strZzqt;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                    i20 = i3;
                    i23 = iObjectFieldOffset3;
                    i22 = 0;
                    i69 = 1;
                    i5 = i5;
                } else {
                    int i94 = i3 + 1;
                    Field fieldZza4 = zza(cls2, (String) objArrZzqu[i3]);
                    if (i84 == 9 || i84 == 17) {
                        i19 = iCharAt12;
                        objArr2[((i74 / 3) << 1) + 1] = fieldZza4.getType();
                    } else {
                        if (i84 == 27 || i84 == 49) {
                            i19 = iCharAt12;
                            i28 = i3 + 2;
                            objArr2[((i74 / 3) << 1) + 1] = objArrZzqu[i94];
                        } else if (i84 == 12 || i84 == 30 || i84 == 44) {
                            i19 = iCharAt12;
                            if ((i85 & 1) == 1) {
                                i28 = i3 + 2;
                                objArr2[((i74 / 3) << 1) + 1] = objArrZzqu[i94];
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                            if ((i85 & 1) == 1) {
                                if (i84 <= 17) {
                                    i24 = i18 + 1;
                                    iCharAt2 = strZzqt.charAt(i18);
                                    if (iCharAt2 >= 55296) {
                                        i26 = iCharAt2 & 8191;
                                        i27 = 13;
                                        while (true) {
                                            i21 = i24 + 1;
                                            cCharAt9 = strZzqt.charAt(i24);
                                            if (cCharAt9 >= 55296) {
                                                break;
                                            }
                                            i26 |= (cCharAt9 & 8191) << i27;
                                            i27 += 13;
                                            i24 = i21;
                                        }
                                        iCharAt2 = i26 | (cCharAt9 << i27);
                                    } else {
                                        i21 = i24;
                                    }
                                    i69 = 1;
                                    i25 = (i83 << 1) + (iCharAt2 / 32);
                                    obj = objArrZzqu[i25];
                                    if (obj instanceof Field) {
                                        fieldZza = (Field) obj;
                                    } else {
                                        fieldZza = zza(cls2, (String) obj);
                                        objArrZzqu[i25] = fieldZza;
                                    }
                                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                                    i22 = iCharAt2 % 32;
                                } else {
                                    i69 = 1;
                                }
                                if (i84 >= 18 || i84 > 49) {
                                    i23 = iObjectFieldOffset;
                                } else {
                                    iArr[i71] = iObjectFieldOffset;
                                    i23 = iObjectFieldOffset;
                                    i71++;
                                }
                                i39 = i21;
                            } else {
                                i69 = 1;
                            }
                            i21 = i18;
                            iObjectFieldOffset2 = 0;
                            i22 = 0;
                            if (i84 >= 18) {
                                i23 = iObjectFieldOffset;
                            } else {
                                i23 = iObjectFieldOffset;
                            }
                            i39 = i21;
                        } else {
                            if (i84 == 50) {
                                int i95 = i72 + 1;
                                iArr[i72] = i74;
                                int i96 = (i74 / 3) << 1;
                                int i97 = i3 + 2;
                                objArr2[i96] = objArrZzqu[i94];
                                if ((iCharAt13 & 2048) != 0) {
                                    i20 = i3 + 3;
                                    objArr2[i96 + 1] = objArrZzqu[i97];
                                    i19 = iCharAt12;
                                    i72 = i95;
                                } else {
                                    i20 = i97;
                                    i72 = i95;
                                    i19 = iCharAt12;
                                }
                            } else {
                                i19 = iCharAt12;
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                            if ((i85 & 1) == 1) {
                                if (i84 <= 17) {
                                    i24 = i18 + 1;
                                    iCharAt2 = strZzqt.charAt(i18);
                                    if (iCharAt2 >= 55296) {
                                        i26 = iCharAt2 & 8191;
                                        i27 = 13;
                                        while (true) {
                                            i21 = i24 + 1;
                                            cCharAt9 = strZzqt.charAt(i24);
                                            if (cCharAt9 >= 55296) {
                                                break;
                                                break;
                                            }
                                            i26 |= (cCharAt9 & 8191) << i27;
                                            i27 += 13;
                                            i24 = i21;
                                        }
                                        iCharAt2 = i26 | (cCharAt9 << i27);
                                    } else {
                                        i21 = i24;
                                    }
                                    i69 = 1;
                                    i25 = (i83 << 1) + (iCharAt2 / 32);
                                    obj = objArrZzqu[i25];
                                    if (obj instanceof Field) {
                                        fieldZza = (Field) obj;
                                    } else {
                                        fieldZza = zza(cls2, (String) obj);
                                        objArrZzqu[i25] = fieldZza;
                                    }
                                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                                    i22 = iCharAt2 % 32;
                                } else {
                                    i69 = 1;
                                }
                                if (i84 >= 18) {
                                    i23 = iObjectFieldOffset;
                                } else {
                                    i23 = iObjectFieldOffset;
                                }
                                i39 = i21;
                            } else {
                                i69 = 1;
                            }
                            i21 = i18;
                            iObjectFieldOffset2 = 0;
                            i22 = 0;
                            if (i84 >= 18) {
                                i23 = iObjectFieldOffset;
                            } else {
                                i23 = iObjectFieldOffset;
                            }
                            i39 = i21;
                        }
                        i20 = i28;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                        if ((i85 & 1) == 1) {
                            if (i84 <= 17) {
                                i24 = i18 + 1;
                                iCharAt2 = strZzqt.charAt(i18);
                                if (iCharAt2 >= 55296) {
                                    i26 = iCharAt2 & 8191;
                                    i27 = 13;
                                    while (true) {
                                        i21 = i24 + 1;
                                        cCharAt9 = strZzqt.charAt(i24);
                                        if (cCharAt9 >= 55296) {
                                            break;
                                            break;
                                        }
                                        i26 |= (cCharAt9 & 8191) << i27;
                                        i27 += 13;
                                        i24 = i21;
                                    }
                                    iCharAt2 = i26 | (cCharAt9 << i27);
                                } else {
                                    i21 = i24;
                                }
                                i69 = 1;
                                i25 = (i83 << 1) + (iCharAt2 / 32);
                                obj = objArrZzqu[i25];
                                if (obj instanceof Field) {
                                    fieldZza = (Field) obj;
                                } else {
                                    fieldZza = zza(cls2, (String) obj);
                                    objArrZzqu[i25] = fieldZza;
                                }
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                                i22 = iCharAt2 % 32;
                            } else {
                                i69 = 1;
                            }
                            if (i84 >= 18) {
                                i23 = iObjectFieldOffset;
                            } else {
                                i23 = iObjectFieldOffset;
                            }
                            i39 = i21;
                        } else {
                            i69 = 1;
                        }
                        i21 = i18;
                        iObjectFieldOffset2 = 0;
                        i22 = 0;
                        if (i84 >= 18) {
                            i23 = iObjectFieldOffset;
                        } else {
                            i23 = iObjectFieldOffset;
                        }
                        i39 = i21;
                    }
                    i20 = i94;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                    if ((i85 & 1) == 1) {
                        if (i84 <= 17) {
                            i24 = i18 + 1;
                            iCharAt2 = strZzqt.charAt(i18);
                            if (iCharAt2 >= 55296) {
                                i26 = iCharAt2 & 8191;
                                i27 = 13;
                                while (true) {
                                    i21 = i24 + 1;
                                    cCharAt9 = strZzqt.charAt(i24);
                                    if (cCharAt9 >= 55296) {
                                        break;
                                        break;
                                    }
                                    i26 |= (cCharAt9 & 8191) << i27;
                                    i27 += 13;
                                    i24 = i21;
                                }
                                iCharAt2 = i26 | (cCharAt9 << i27);
                            } else {
                                i21 = i24;
                            }
                            i69 = 1;
                            i25 = (i83 << 1) + (iCharAt2 / 32);
                            obj = objArrZzqu[i25];
                            if (obj instanceof Field) {
                                fieldZza = (Field) obj;
                            } else {
                                fieldZza = zza(cls2, (String) obj);
                                objArrZzqu[i25] = fieldZza;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                            i22 = iCharAt2 % 32;
                        } else {
                            i69 = 1;
                        }
                        if (i84 >= 18) {
                            i23 = iObjectFieldOffset;
                        } else {
                            i23 = iObjectFieldOffset;
                        }
                        i39 = i21;
                    } else {
                        i69 = 1;
                    }
                    i21 = i18;
                    iObjectFieldOffset2 = 0;
                    i22 = 0;
                    if (i84 >= 18) {
                        i23 = iObjectFieldOffset;
                    } else {
                        i23 = iObjectFieldOffset;
                    }
                    i39 = i21;
                }
                int i98 = i74 + 1;
                iArr4[i74] = i19;
                int i99 = i74 + 2;
                int i100 = iObjectFieldOffset2;
                iArr4[i98] = ((iCharAt13 & 256) != 0 ? 268435456 : 0) | ((iCharAt13 & 512) != 0 ? 536870912 : 0) | (i84 << 20) | i23;
                i74 += 3;
                iArr4[i99] = (i22 << 20) | i100;
                i5 = i5;
                i35 = i83;
                iArr3 = iArr4;
                iCharAt3 = i85;
                length = i16;
                strZzqt = strZzqt;
                i3 = i20;
                objArr = objArr2;
            }
            return new zzso<>(iArr3, objArr, iCharAt, i5, zzsxVar.zzqn(), z, false, iArr, i7, i70, zzsrVar, zzruVar, zztrVar, zzqqVar, zzsfVar);
        }
        ((zztm) zzsiVar).zzql();
        int i101 = zzrc.zze.zzbar;
        throw new NoSuchMethodError();
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString());
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzsz
    public final T newInstance() {
        return (T) this.zzbdk.newInstance(this.zzbdc);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.gtm.zzsz
    public final boolean equals(T t, T t2) {
        int length = this.zzbcy.length;
        int i = 0;
        while (true) {
            boolean zZze = true;
            if (i < length) {
                int iZzbr = zzbr(i);
                long j = iZzbr & 1048575;
                switch ((iZzbr & 267386880) >>> 20) {
                    case 0:
                        if (!zzc(t, t2, i) || Double.doubleToLongBits(zztx.zzo(t, j)) != Double.doubleToLongBits(zztx.zzo(t2, j))) {
                            zZze = false;
                        }
                        break;
                    case 1:
                        if (!zzc(t, t2, i) || Float.floatToIntBits(zztx.zzn(t, j)) != Float.floatToIntBits(zztx.zzn(t2, j))) {
                            zZze = false;
                        }
                        break;
                    case 2:
                        if (!zzc(t, t2, i) || zztx.zzl(t, j) != zztx.zzl(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 3:
                        if (!zzc(t, t2, i) || zztx.zzl(t, j) != zztx.zzl(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 4:
                        if (!zzc(t, t2, i) || zztx.zzk(t, j) != zztx.zzk(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 5:
                        if (!zzc(t, t2, i) || zztx.zzl(t, j) != zztx.zzl(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 6:
                        if (!zzc(t, t2, i) || zztx.zzk(t, j) != zztx.zzk(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 7:
                        if (!zzc(t, t2, i) || zztx.zzm(t, j) != zztx.zzm(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 8:
                        if (!zzc(t, t2, i) || !zztb.zze(zztx.zzp(t, j), zztx.zzp(t2, j))) {
                            zZze = false;
                        }
                        break;
                    case 9:
                        if (!zzc(t, t2, i) || !zztb.zze(zztx.zzp(t, j), zztx.zzp(t2, j))) {
                            zZze = false;
                        }
                        break;
                    case 10:
                        if (!zzc(t, t2, i) || !zztb.zze(zztx.zzp(t, j), zztx.zzp(t2, j))) {
                            zZze = false;
                        }
                        break;
                    case 11:
                        if (!zzc(t, t2, i) || zztx.zzk(t, j) != zztx.zzk(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 12:
                        if (!zzc(t, t2, i) || zztx.zzk(t, j) != zztx.zzk(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 13:
                        if (!zzc(t, t2, i) || zztx.zzk(t, j) != zztx.zzk(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 14:
                        if (!zzc(t, t2, i) || zztx.zzl(t, j) != zztx.zzl(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 15:
                        if (!zzc(t, t2, i) || zztx.zzk(t, j) != zztx.zzk(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 16:
                        if (!zzc(t, t2, i) || zztx.zzl(t, j) != zztx.zzl(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 17:
                        if (!zzc(t, t2, i) || !zztb.zze(zztx.zzp(t, j), zztx.zzp(t2, j))) {
                            zZze = false;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                    case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                    case DelegateType.BOOK_ACTIVITIES /* 27 */:
                    case DelegateType.HELP_PRIVACY /* 28 */:
                    case DelegateType.LOTTIE_VIEW /* 29 */:
                    case DelegateType.HEADER_OPTIONS /* 30 */:
                    case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                    case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                    case DelegateType.NO_RESERVATION /* 33 */:
                    case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                    case DelegateType.DISNEY_PLUS /* 35 */:
                    case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                    case DelegateType.HEALTH_FORM /* 37 */:
                    case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                    case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                    case 40:
                    case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                    case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                    case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                    case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                    case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                    case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                    case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                    case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                    case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                        zZze = zztb.zze(zztx.zzp(t, j), zztx.zzp(t2, j));
                        break;
                    case 50:
                        zZze = zztb.zze(zztx.zzp(t, j), zztx.zzp(t2, j));
                        break;
                    case DelegateType.OCI_CARD /* 51 */:
                    case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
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
                        long jZzbs = zzbs(i) & 1048575;
                        if (zztx.zzk(t, jZzbs) != zztx.zzk(t2, jZzbs) || !zztb.zze(zztx.zzp(t, j), zztx.zzp(t2, j))) {
                            zZze = false;
                        }
                        break;
                }
                if (!zZze) {
                    return false;
                }
                i += 3;
            } else {
                if (!this.zzbdm.zzag(t).equals(this.zzbdm.zzag(t2))) {
                    return false;
                }
                if (this.zzbdd) {
                    return this.zzbdn.zzr(t).equals(this.zzbdn.zzr(t2));
                }
                return true;
            }
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzsz
    public final int hashCode(T t) {
        int i;
        int iZzz;
        int length = this.zzbcy.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzbr = zzbr(i3);
            int i4 = this.zzbcy[i3];
            long j = 1048575 & iZzbr;
            int iHashCode = 37;
            switch ((iZzbr & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iZzz = zzre.zzz(Double.doubleToLongBits(zztx.zzo(t, j)));
                    i2 = i + iZzz;
                    break;
                case 1:
                    i = i2 * 53;
                    iZzz = Float.floatToIntBits(zztx.zzn(t, j));
                    i2 = i + iZzz;
                    break;
                case 2:
                    i = i2 * 53;
                    iZzz = zzre.zzz(zztx.zzl(t, j));
                    i2 = i + iZzz;
                    break;
                case 3:
                    i = i2 * 53;
                    iZzz = zzre.zzz(zztx.zzl(t, j));
                    i2 = i + iZzz;
                    break;
                case 4:
                    i = i2 * 53;
                    iZzz = zztx.zzk(t, j);
                    i2 = i + iZzz;
                    break;
                case 5:
                    i = i2 * 53;
                    iZzz = zzre.zzz(zztx.zzl(t, j));
                    i2 = i + iZzz;
                    break;
                case 6:
                    i = i2 * 53;
                    iZzz = zztx.zzk(t, j);
                    i2 = i + iZzz;
                    break;
                case 7:
                    i = i2 * 53;
                    iZzz = zzre.zzk(zztx.zzm(t, j));
                    i2 = i + iZzz;
                    break;
                case 8:
                    i = i2 * 53;
                    iZzz = ((String) zztx.zzp(t, j)).hashCode();
                    i2 = i + iZzz;
                    break;
                case 9:
                    Object objZzp = zztx.zzp(t, j);
                    if (objZzp != null) {
                        iHashCode = objZzp.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZzz = zztx.zzp(t, j).hashCode();
                    i2 = i + iZzz;
                    break;
                case 11:
                    i = i2 * 53;
                    iZzz = zztx.zzk(t, j);
                    i2 = i + iZzz;
                    break;
                case 12:
                    i = i2 * 53;
                    iZzz = zztx.zzk(t, j);
                    i2 = i + iZzz;
                    break;
                case 13:
                    i = i2 * 53;
                    iZzz = zztx.zzk(t, j);
                    i2 = i + iZzz;
                    break;
                case 14:
                    i = i2 * 53;
                    iZzz = zzre.zzz(zztx.zzl(t, j));
                    i2 = i + iZzz;
                    break;
                case 15:
                    i = i2 * 53;
                    iZzz = zztx.zzk(t, j);
                    i2 = i + iZzz;
                    break;
                case 16:
                    i = i2 * 53;
                    iZzz = zzre.zzz(zztx.zzl(t, j));
                    i2 = i + iZzz;
                    break;
                case 17:
                    Object objZzp2 = zztx.zzp(t, j);
                    if (objZzp2 != null) {
                        iHashCode = objZzp2.hashCode();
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
                case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                case DelegateType.BOOK_ACTIVITIES /* 27 */:
                case DelegateType.HELP_PRIVACY /* 28 */:
                case DelegateType.LOTTIE_VIEW /* 29 */:
                case DelegateType.HEADER_OPTIONS /* 30 */:
                case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                case DelegateType.NO_RESERVATION /* 33 */:
                case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                case DelegateType.DISNEY_PLUS /* 35 */:
                case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                case DelegateType.HEALTH_FORM /* 37 */:
                case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                case 40:
                case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                    i = i2 * 53;
                    iZzz = zztx.zzp(t, j).hashCode();
                    i2 = i + iZzz;
                    break;
                case 50:
                    i = i2 * 53;
                    iZzz = zztx.zzp(t, j).hashCode();
                    i2 = i + iZzz;
                    break;
                case DelegateType.OCI_CARD /* 51 */:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zzre.zzz(Double.doubleToLongBits(zzf(t, j)));
                        i2 = i + iZzz;
                    }
                    break;
                case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = Float.floatToIntBits(zzg(t, j));
                        i2 = i + iZzz;
                    }
                    break;
                case 53:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zzre.zzz(zzi(t, j));
                        i2 = i + iZzz;
                    }
                    break;
                case 54:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zzre.zzz(zzi(t, j));
                        i2 = i + iZzz;
                    }
                    break;
                case 55:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zzh(t, j);
                        i2 = i + iZzz;
                    }
                    break;
                case 56:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zzre.zzz(zzi(t, j));
                        i2 = i + iZzz;
                    }
                    break;
                case 57:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zzh(t, j);
                        i2 = i + iZzz;
                    }
                    break;
                case 58:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zzre.zzk(zzj(t, j));
                        i2 = i + iZzz;
                    }
                    break;
                case 59:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = ((String) zztx.zzp(t, j)).hashCode();
                        i2 = i + iZzz;
                    }
                    break;
                case 60:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zztx.zzp(t, j).hashCode();
                        i2 = i + iZzz;
                    }
                    break;
                case 61:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zztx.zzp(t, j).hashCode();
                        i2 = i + iZzz;
                    }
                    break;
                case 62:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zzh(t, j);
                        i2 = i + iZzz;
                    }
                    break;
                case 63:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zzh(t, j);
                        i2 = i + iZzz;
                    }
                    break;
                case 64:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zzh(t, j);
                        i2 = i + iZzz;
                    }
                    break;
                case 65:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zzre.zzz(zzi(t, j));
                        i2 = i + iZzz;
                    }
                    break;
                case 66:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zzh(t, j);
                        i2 = i + iZzz;
                    }
                    break;
                case 67:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zzre.zzz(zzi(t, j));
                        i2 = i + iZzz;
                    }
                    break;
                case 68:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzz = zztx.zzp(t, j).hashCode();
                        i2 = i + iZzz;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzbdm.zzag(t).hashCode();
        return this.zzbdd ? (iHashCode2 * 53) + this.zzbdn.zzr(t).hashCode() : iHashCode2;
    }

    @Override // com.google.android.gms.internal.gtm.zzsz
    public final void zzd(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.zzbcy.length; i += 3) {
            int iZzbr = zzbr(i);
            long j = 1048575 & iZzbr;
            int i2 = this.zzbcy[i];
            switch ((iZzbr & 267386880) >>> 20) {
                case 0:
                    if (zzb(t2, i)) {
                        zztx.zza(t, j, zztx.zzo(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 1:
                    if (zzb(t2, i)) {
                        zztx.zza((Object) t, j, zztx.zzn(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 2:
                    if (zzb(t2, i)) {
                        zztx.zza((Object) t, j, zztx.zzl(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 3:
                    if (zzb(t2, i)) {
                        zztx.zza((Object) t, j, zztx.zzl(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 4:
                    if (zzb(t2, i)) {
                        zztx.zzb(t, j, zztx.zzk(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 5:
                    if (zzb(t2, i)) {
                        zztx.zza((Object) t, j, zztx.zzl(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 6:
                    if (zzb(t2, i)) {
                        zztx.zzb(t, j, zztx.zzk(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 7:
                    if (zzb(t2, i)) {
                        zztx.zza(t, j, zztx.zzm(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 8:
                    if (zzb(t2, i)) {
                        zztx.zza(t, j, zztx.zzp(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zzb(t2, i)) {
                        zztx.zza(t, j, zztx.zzp(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 11:
                    if (zzb(t2, i)) {
                        zztx.zzb(t, j, zztx.zzk(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 12:
                    if (zzb(t2, i)) {
                        zztx.zzb(t, j, zztx.zzk(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 13:
                    if (zzb(t2, i)) {
                        zztx.zzb(t, j, zztx.zzk(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 14:
                    if (zzb(t2, i)) {
                        zztx.zza((Object) t, j, zztx.zzl(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 15:
                    if (zzb(t2, i)) {
                        zztx.zzb(t, j, zztx.zzk(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 16:
                    if (zzb(t2, i)) {
                        zztx.zza((Object) t, j, zztx.zzl(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 17:
                    zza(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                case DelegateType.BOOK_ACTIVITIES /* 27 */:
                case DelegateType.HELP_PRIVACY /* 28 */:
                case DelegateType.LOTTIE_VIEW /* 29 */:
                case DelegateType.HEADER_OPTIONS /* 30 */:
                case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                case DelegateType.NO_RESERVATION /* 33 */:
                case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                case DelegateType.DISNEY_PLUS /* 35 */:
                case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                case DelegateType.HEALTH_FORM /* 37 */:
                case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                case 40:
                case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                    this.zzbdl.zza(t, t2, j);
                    break;
                case 50:
                    zztb.zza(this.zzbdo, t, t2, j);
                    break;
                case DelegateType.OCI_CARD /* 51 */:
                case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zza(t2, i2, i)) {
                        zztx.zza(t, j, zztx.zzp(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 60:
                    zzb(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zza(t2, i2, i)) {
                        zztx.zza(t, j, zztx.zzp(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        if (this.zzbdf) {
            return;
        }
        zztb.zza(this.zzbdm, t, t2);
        if (this.zzbdd) {
            zztb.zza(this.zzbdn, t, t2);
        }
    }

    private final void zza(T t, T t2, int i) {
        long jZzbr = zzbr(i) & 1048575;
        if (zzb(t2, i)) {
            Object objZzp = zztx.zzp(t, jZzbr);
            Object objZzp2 = zztx.zzp(t2, jZzbr);
            if (objZzp != null && objZzp2 != null) {
                zztx.zza(t, jZzbr, zzre.zzb(objZzp, objZzp2));
                zzc(t, i);
            } else if (objZzp2 != null) {
                zztx.zza(t, jZzbr, objZzp2);
                zzc(t, i);
            }
        }
    }

    private final void zzb(T t, T t2, int i) {
        int iZzbr = zzbr(i);
        int i2 = this.zzbcy[i];
        long j = iZzbr & 1048575;
        if (zza(t2, i2, i)) {
            Object objZzp = zztx.zzp(t, j);
            Object objZzp2 = zztx.zzp(t2, j);
            if (objZzp != null && objZzp2 != null) {
                zztx.zza(t, j, zzre.zzb(objZzp, objZzp2));
                zzb(t, i2, i);
            } else if (objZzp2 != null) {
                zztx.zza(t, j, objZzp2);
                zzb(t, i2, i);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:261:0x056d A[PHI: r5
  0x056d: PHI (r5v4 int) = 
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v12 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v13 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v14 int)
  (r5v1 int)
 binds: [B:255:0x0554, B:461:0x09c1, B:458:0x09b7, B:452:0x099b, B:449:0x0989, B:446:0x0979, B:443:0x096b, B:440:0x095d, B:437:0x0952, B:434:0x0948, B:431:0x093a, B:428:0x092c, B:425:0x0918, B:401:0x0827, B:395:0x0809, B:389:0x07eb, B:383:0x07cd, B:377:0x07af, B:371:0x0791, B:365:0x0773, B:359:0x0755, B:353:0x0737, B:347:0x071a, B:341:0x06fd, B:335:0x06e0, B:329:0x06c3, B:322:0x06a3, B:317:0x066e, B:318:0x0670, B:314:0x0661, B:311:0x0651, B:308:0x0641, B:305:0x0631, B:302:0x0625, B:299:0x0619, B:296:0x060d, B:290:0x05ef, B:287:0x05dc, B:284:0x05cb, B:281:0x05bc, B:278:0x05ad, B:276:0x05a7, B:274:0x05a0, B:271:0x0595, B:268:0x0586, B:265:0x0577, B:260:0x056c, B:258:0x055c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.gtm.zzsz
    public final int zzad(T t) {
        int i;
        int i2;
        int i3;
        boolean z;
        int iZzd;
        int iZzc;
        int iZzm;
        int i4;
        int iZzv;
        int iZzae;
        int iZzbb;
        int iZzbd;
        int iZzb;
        int iZzae2;
        int iZzbb2;
        int iZzbd2;
        int i5 = 267386880;
        int i6 = 1048575;
        int i7 = 0;
        if (this.zzbdf) {
            Unsafe unsafe = zzbcx;
            int i8 = 0;
            int i9 = 0;
            while (i8 < this.zzbcy.length) {
                int iZzbr = zzbr(i8);
                int i10 = (iZzbr & i5) >>> 20;
                int i11 = i5;
                int i12 = this.zzbcy[i8];
                long j = iZzbr & 1048575;
                int i13 = (i10 < zzqw.zzazb.id() || i10 > zzqw.zzazo.id()) ? 0 : this.zzbcy[i8 + 2] & 1048575;
                switch (i10) {
                    case 0:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzb(i12, FolioConstants.AMOUNT_ZERO);
                            i9 += iZzb;
                        }
                        break;
                    case 1:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzb(i12, 0.0f);
                            i9 += iZzb;
                        }
                        break;
                    case 2:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzd(i12, zztx.zzl(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 3:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zze(i12, zztx.zzl(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 4:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzi(i12, zztx.zzk(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 5:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzg(i12, 0L);
                            i9 += iZzb;
                        }
                        break;
                    case 6:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzl(i12, 0);
                            i9 += iZzb;
                        }
                        break;
                    case 7:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzc(i12, true);
                            i9 += iZzb;
                        }
                        break;
                    case 8:
                        if (zzb(t, i8)) {
                            Object objZzp = zztx.zzp(t, j);
                            if (objZzp instanceof zzps) {
                                iZzb = zzqj.zzc(i12, (zzps) objZzp);
                            } else {
                                iZzb = zzqj.zzb(i12, (String) objZzp);
                            }
                            i9 += iZzb;
                        }
                        break;
                    case 9:
                        if (zzb(t, i8)) {
                            iZzb = zztb.zzc(i12, zztx.zzp(t, j), zzbo(i8));
                            i9 += iZzb;
                        }
                        break;
                    case 10:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzc(i12, (zzps) zztx.zzp(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 11:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzj(i12, zztx.zzk(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 12:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzn(i12, zztx.zzk(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 13:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzm(i12, 0);
                            i9 += iZzb;
                        }
                        break;
                    case 14:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzh(i12, 0L);
                            i9 += iZzb;
                        }
                        break;
                    case 15:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzk(i12, zztx.zzk(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 16:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzf(i12, zztx.zzl(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 17:
                        if (zzb(t, i8)) {
                            iZzb = zzqj.zzc(i12, (zzsk) zztx.zzp(t, j), zzbo(i8));
                            i9 += iZzb;
                        }
                        break;
                    case 18:
                        iZzb = zztb.zzw(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case 19:
                        iZzb = zztb.zzv(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case 20:
                        iZzb = zztb.zzo(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case 21:
                        iZzb = zztb.zzp(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case 22:
                        iZzb = zztb.zzs(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case 23:
                        iZzb = zztb.zzw(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case 24:
                        iZzb = zztb.zzv(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                        iZzb = zztb.zzx(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                        iZzb = zztb.zzc(i12, zze(t, j));
                        i9 += iZzb;
                        break;
                    case DelegateType.BOOK_ACTIVITIES /* 27 */:
                        iZzb = zztb.zzc(i12, (List<?>) zze(t, j), zzbo(i8));
                        i9 += iZzb;
                        break;
                    case DelegateType.HELP_PRIVACY /* 28 */:
                        iZzb = zztb.zzd(i12, zze(t, j));
                        i9 += iZzb;
                        break;
                    case DelegateType.LOTTIE_VIEW /* 29 */:
                        iZzb = zztb.zzt(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case DelegateType.HEADER_OPTIONS /* 30 */:
                        iZzb = zztb.zzr(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                        iZzb = zztb.zzv(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                        iZzb = zztb.zzw(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case DelegateType.NO_RESERVATION /* 33 */:
                        iZzb = zztb.zzu(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                        iZzb = zztb.zzq(i12, zze(t, j), false);
                        i9 += iZzb;
                        break;
                    case DelegateType.DISNEY_PLUS /* 35 */:
                        iZzae2 = zztb.zzae((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                        iZzae2 = zztb.zzad((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.HEALTH_FORM /* 37 */:
                        iZzae2 = zztb.zzw((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                        iZzae2 = zztb.zzx((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                        iZzae2 = zztb.zzaa((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case 40:
                        iZzae2 = zztb.zzae((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                        iZzae2 = zztb.zzad((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                        iZzae2 = zztb.zzaf((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                        iZzae2 = zztb.zzab((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                        iZzae2 = zztb.zzz((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                        iZzae2 = zztb.zzad((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                        iZzae2 = zztb.zzae((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                        iZzae2 = zztb.zzac((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                        iZzae2 = zztb.zzy((List) unsafe.getObject(t, j));
                        if (iZzae2 > 0) {
                            if (this.zzbdg) {
                                unsafe.putInt(t, i13, iZzae2);
                            }
                            iZzbb2 = zzqj.zzbb(i12);
                            iZzbd2 = zzqj.zzbd(iZzae2);
                            iZzb = iZzbb2 + iZzbd2 + iZzae2;
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                        iZzb = zztb.zzd(i12, zze(t, j), zzbo(i8));
                        i9 += iZzb;
                        break;
                    case 50:
                        iZzb = this.zzbdo.zzb(i12, zztx.zzp(t, j), zzbp(i8));
                        i9 += iZzb;
                        break;
                    case DelegateType.OCI_CARD /* 51 */:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzb(i12, FolioConstants.AMOUNT_ZERO);
                            i9 += iZzb;
                        }
                        break;
                    case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzb(i12, 0.0f);
                            i9 += iZzb;
                        }
                        break;
                    case 53:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzd(i12, zzi(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 54:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zze(i12, zzi(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 55:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzi(i12, zzh(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 56:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzg(i12, 0L);
                            i9 += iZzb;
                        }
                        break;
                    case 57:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzl(i12, 0);
                            i9 += iZzb;
                        }
                        break;
                    case 58:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzc(i12, true);
                            i9 += iZzb;
                        }
                        break;
                    case 59:
                        if (zza(t, i12, i8)) {
                            Object objZzp2 = zztx.zzp(t, j);
                            if (objZzp2 instanceof zzps) {
                                iZzb = zzqj.zzc(i12, (zzps) objZzp2);
                            } else {
                                iZzb = zzqj.zzb(i12, (String) objZzp2);
                            }
                            i9 += iZzb;
                        }
                        break;
                    case 60:
                        if (zza(t, i12, i8)) {
                            iZzb = zztb.zzc(i12, zztx.zzp(t, j), zzbo(i8));
                            i9 += iZzb;
                        }
                        break;
                    case 61:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzc(i12, (zzps) zztx.zzp(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 62:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzj(i12, zzh(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 63:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzn(i12, zzh(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 64:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzm(i12, 0);
                            i9 += iZzb;
                        }
                        break;
                    case 65:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzh(i12, 0L);
                            i9 += iZzb;
                        }
                        break;
                    case 66:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzk(i12, zzh(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 67:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzf(i12, zzi(t, j));
                            i9 += iZzb;
                        }
                        break;
                    case 68:
                        if (zza(t, i12, i8)) {
                            iZzb = zzqj.zzc(i12, (zzsk) zztx.zzp(t, j), zzbo(i8));
                            i9 += iZzb;
                        }
                        break;
                }
                i8 += 3;
                i5 = i11;
            }
            return i9 + zza(this.zzbdm, t);
        }
        Unsafe unsafe2 = zzbcx;
        int i14 = -1;
        int i15 = 0;
        int iZzb2 = 0;
        int i16 = 0;
        while (i15 < this.zzbcy.length) {
            int iZzbr2 = zzbr(i15);
            int[] iArr = this.zzbcy;
            int i17 = iArr[i15];
            int i18 = i6;
            int i19 = (iZzbr2 & 267386880) >>> 20;
            if (i19 <= 17) {
                i = iArr[i15 + 2];
                int i20 = i & i18;
                i2 = 1 << (i >>> 20);
                if (i20 != i14) {
                    i16 = unsafe2.getInt(t, i20);
                    i14 = i20;
                }
            } else {
                i = (!this.zzbdg || i19 < zzqw.zzazb.id() || i19 > zzqw.zzazo.id()) ? 0 : this.zzbcy[i15 + 2] & i18;
                i2 = 0;
            }
            long j2 = iZzbr2 & i18;
            switch (i19) {
                case 0:
                    i3 = 0;
                    z = false;
                    if ((i16 & i2) != 0) {
                        iZzb2 += zzqj.zzb(i17, FolioConstants.AMOUNT_ZERO);
                    }
                    break;
                case 1:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        z = false;
                        iZzb2 += zzqj.zzb(i17, 0.0f);
                    } else {
                        z = false;
                    }
                    break;
                case 2:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzqj.zzd(i17, unsafe2.getLong(t, j2));
                        iZzb2 += iZzd;
                    }
                    z = false;
                    break;
                case 3:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzqj.zze(i17, unsafe2.getLong(t, j2));
                        iZzb2 += iZzd;
                    }
                    z = false;
                    break;
                case 4:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzqj.zzi(i17, unsafe2.getInt(t, j2));
                        iZzb2 += iZzd;
                    }
                    z = false;
                    break;
                case 5:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzqj.zzg(i17, 0L);
                        iZzb2 += iZzd;
                    }
                    z = false;
                    break;
                case 6:
                    if ((i16 & i2) != 0) {
                        i3 = 0;
                        iZzd = zzqj.zzl(i17, 0);
                        iZzb2 += iZzd;
                    } else {
                        i3 = 0;
                    }
                    z = false;
                    break;
                case 7:
                    if ((i16 & i2) != 0) {
                        iZzc = zzqj.zzc(i17, true);
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 8:
                    if ((i16 & i2) != 0) {
                        Object object = unsafe2.getObject(t, j2);
                        if (object instanceof zzps) {
                            iZzc = zzqj.zzc(i17, (zzps) object);
                        } else {
                            iZzc = zzqj.zzb(i17, (String) object);
                        }
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 9:
                    if ((i16 & i2) != 0) {
                        iZzc = zztb.zzc(i17, unsafe2.getObject(t, j2), zzbo(i15));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 10:
                    if ((i16 & i2) != 0) {
                        iZzc = zzqj.zzc(i17, (zzps) unsafe2.getObject(t, j2));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 11:
                    if ((i16 & i2) != 0) {
                        iZzc = zzqj.zzj(i17, unsafe2.getInt(t, j2));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 12:
                    if ((i16 & i2) != 0) {
                        iZzc = zzqj.zzn(i17, unsafe2.getInt(t, j2));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 13:
                    if ((i16 & i2) != 0) {
                        iZzm = zzqj.zzm(i17, 0);
                        iZzb2 += iZzm;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 14:
                    if ((i16 & i2) != 0) {
                        iZzc = zzqj.zzh(i17, 0L);
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 15:
                    if ((i16 & i2) != 0) {
                        iZzc = zzqj.zzk(i17, unsafe2.getInt(t, j2));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 16:
                    if ((i16 & i2) != 0) {
                        iZzc = zzqj.zzf(i17, unsafe2.getLong(t, j2));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 17:
                    if ((i16 & i2) != 0) {
                        iZzc = zzqj.zzc(i17, (zzsk) unsafe2.getObject(t, j2), zzbo(i15));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 18:
                    iZzc = zztb.zzw(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzc;
                    i3 = 0;
                    z = false;
                    break;
                case 19:
                    i4 = 0;
                    iZzv = zztb.zzv(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 20:
                    i4 = 0;
                    iZzv = zztb.zzo(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 21:
                    i4 = 0;
                    iZzv = zztb.zzp(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 22:
                    i4 = 0;
                    iZzv = zztb.zzs(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 23:
                    i4 = 0;
                    iZzv = zztb.zzw(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 24:
                    i4 = 0;
                    iZzv = zztb.zzv(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                    i4 = 0;
                    iZzv = zztb.zzx(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                    iZzc = zztb.zzc(i17, (List) unsafe2.getObject(t, j2));
                    iZzb2 += iZzc;
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.BOOK_ACTIVITIES /* 27 */:
                    iZzc = zztb.zzc(i17, (List<?>) unsafe2.getObject(t, j2), zzbo(i15));
                    iZzb2 += iZzc;
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.HELP_PRIVACY /* 28 */:
                    iZzc = zztb.zzd(i17, (List) unsafe2.getObject(t, j2));
                    iZzb2 += iZzc;
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.LOTTIE_VIEW /* 29 */:
                    iZzc = zztb.zzt(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzc;
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.HEADER_OPTIONS /* 30 */:
                    i4 = 0;
                    iZzv = zztb.zzr(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                    i4 = 0;
                    iZzv = zztb.zzv(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                    i4 = 0;
                    iZzv = zztb.zzw(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.NO_RESERVATION /* 33 */:
                    i4 = 0;
                    iZzv = zztb.zzu(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                    i4 = 0;
                    iZzv = zztb.zzq(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb2 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.DISNEY_PLUS /* 35 */:
                    iZzae = zztb.zzae((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                    iZzae = zztb.zzad((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.HEALTH_FORM /* 37 */:
                    iZzae = zztb.zzw((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                    iZzae = zztb.zzx((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                    iZzae = zztb.zzaa((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 40:
                    iZzae = zztb.zzae((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                    iZzae = zztb.zzad((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                    iZzae = zztb.zzaf((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                    iZzae = zztb.zzab((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                    iZzae = zztb.zzz((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                    iZzae = zztb.zzad((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                    iZzae = zztb.zzae((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                    iZzae = zztb.zzac((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                    iZzae = zztb.zzy((List) unsafe2.getObject(t, j2));
                    if (iZzae > 0) {
                        if (this.zzbdg) {
                            unsafe2.putInt(t, i, iZzae);
                        }
                        iZzbb = zzqj.zzbb(i17);
                        iZzbd = zzqj.zzbd(iZzae);
                        iZzc = iZzbb + iZzbd + iZzae;
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                    iZzc = zztb.zzd(i17, (List) unsafe2.getObject(t, j2), zzbo(i15));
                    iZzb2 += iZzc;
                    i3 = 0;
                    z = false;
                    break;
                case 50:
                    iZzc = this.zzbdo.zzb(i17, unsafe2.getObject(t, j2), zzbp(i15));
                    iZzb2 += iZzc;
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.OCI_CARD /* 51 */:
                    if (zza(t, i17, i15)) {
                        iZzb2 += zzqj.zzb(i17, FolioConstants.AMOUNT_ZERO);
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                    if (zza(t, i17, i15)) {
                        iZzm = zzqj.zzb(i17, 0.0f);
                        iZzb2 += iZzm;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 53:
                    if (zza(t, i17, i15)) {
                        iZzc = zzqj.zzd(i17, zzi(t, j2));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 54:
                    if (zza(t, i17, i15)) {
                        iZzc = zzqj.zze(i17, zzi(t, j2));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 55:
                    if (zza(t, i17, i15)) {
                        iZzc = zzqj.zzi(i17, zzh(t, j2));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 56:
                    if (zza(t, i17, i15)) {
                        iZzc = zzqj.zzg(i17, 0L);
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 57:
                    if (zza(t, i17, i15)) {
                        iZzm = zzqj.zzl(i17, 0);
                        iZzb2 += iZzm;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 58:
                    if (zza(t, i17, i15)) {
                        iZzc = zzqj.zzc(i17, true);
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 59:
                    if (zza(t, i17, i15)) {
                        Object object2 = unsafe2.getObject(t, j2);
                        if (object2 instanceof zzps) {
                            iZzc = zzqj.zzc(i17, (zzps) object2);
                        } else {
                            iZzc = zzqj.zzb(i17, (String) object2);
                        }
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 60:
                    if (zza(t, i17, i15)) {
                        iZzc = zztb.zzc(i17, unsafe2.getObject(t, j2), zzbo(i15));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 61:
                    if (zza(t, i17, i15)) {
                        iZzc = zzqj.zzc(i17, (zzps) unsafe2.getObject(t, j2));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 62:
                    if (zza(t, i17, i15)) {
                        iZzc = zzqj.zzj(i17, zzh(t, j2));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 63:
                    if (zza(t, i17, i15)) {
                        iZzc = zzqj.zzn(i17, zzh(t, j2));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 64:
                    if (zza(t, i17, i15)) {
                        iZzm = zzqj.zzm(i17, 0);
                        iZzb2 += iZzm;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 65:
                    if (zza(t, i17, i15)) {
                        iZzc = zzqj.zzh(i17, 0L);
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 66:
                    if (zza(t, i17, i15)) {
                        iZzc = zzqj.zzk(i17, zzh(t, j2));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 67:
                    if (zza(t, i17, i15)) {
                        iZzc = zzqj.zzf(i17, zzi(t, j2));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 68:
                    if (zza(t, i17, i15)) {
                        iZzc = zzqj.zzc(i17, (zzsk) unsafe2.getObject(t, j2), zzbo(i15));
                        iZzb2 += iZzc;
                    }
                    i3 = 0;
                    z = false;
                    break;
                default:
                    i3 = 0;
                    z = false;
                    break;
            }
            i15 += 3;
            i7 = i3;
            i6 = i18;
        }
        int iZzb3 = i7;
        int iZza = iZzb2 + zza(this.zzbdm, t);
        if (!this.zzbdd) {
            return iZza;
        }
        zzqt<T> zzqtVarZzr = this.zzbdn.zzr(t);
        for (int i21 = iZzb3; i21 < zzqtVarZzr.zzaxo.zzra(); i21++) {
            Map.Entry entryZzbv = zzqtVarZzr.zzaxo.zzbv(i21);
            iZzb3 += zzqt.zzb((zzqv<?>) entryZzbv.getKey(), entryZzbv.getValue());
        }
        for (Map.Entry entry : zzqtVarZzr.zzaxo.zzrb()) {
            iZzb3 += zzqt.zzb((zzqv<?>) entry.getKey(), entry.getValue());
        }
        return iZza + iZzb3;
    }

    private static <UT, UB> int zza(zztr<UT, UB> zztrVar, T t) {
        return zztrVar.zzad(zztrVar.zzag(t));
    }

    private static <E> List<E> zze(Object obj, long j) {
        return (List) zztx.zzp(obj, j);
    }

    /* JADX WARN: Code duplicated, block: B:178:0x054a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.gtm.zzsz
    public final void zza(T t, zzum zzumVar) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        Iterator itDescendingIterator;
        Map.Entry<?, ?> entry2;
        if (zzumVar.zzol() == zzrc.zze.zzbbd) {
            zza(this.zzbdm, t, zzumVar);
            if (this.zzbdd) {
                zzqt<T> zzqtVarZzr = this.zzbdn.zzr(t);
                if (zzqtVarZzr.zzaxo.isEmpty()) {
                    itDescendingIterator = null;
                    entry2 = null;
                } else {
                    itDescendingIterator = zzqtVarZzr.descendingIterator();
                    entry2 = (Map.Entry) itDescendingIterator.next();
                }
            } else {
                itDescendingIterator = null;
                entry2 = null;
            }
            for (int length = this.zzbcy.length - 3; length >= 0; length -= 3) {
                int iZzbr = zzbr(length);
                int i = this.zzbcy[length];
                while (entry2 != null && this.zzbdn.zzb(entry2) > i) {
                    this.zzbdn.zza(zzumVar, entry2);
                    entry2 = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
                }
                switch ((iZzbr & 267386880) >>> 20) {
                    case 0:
                        if (zzb(t, length)) {
                            zzumVar.zza(i, zztx.zzo(t, iZzbr & 1048575));
                        }
                        break;
                    case 1:
                        if (zzb(t, length)) {
                            zzumVar.zza(i, zztx.zzn(t, iZzbr & 1048575));
                        }
                        break;
                    case 2:
                        if (zzb(t, length)) {
                            zzumVar.zzi(i, zztx.zzl(t, iZzbr & 1048575));
                        }
                        break;
                    case 3:
                        if (zzb(t, length)) {
                            zzumVar.zza(i, zztx.zzl(t, iZzbr & 1048575));
                        }
                        break;
                    case 4:
                        if (zzb(t, length)) {
                            zzumVar.zze(i, zztx.zzk(t, iZzbr & 1048575));
                        }
                        break;
                    case 5:
                        if (zzb(t, length)) {
                            zzumVar.zzc(i, zztx.zzl(t, iZzbr & 1048575));
                        }
                        break;
                    case 6:
                        if (zzb(t, length)) {
                            zzumVar.zzh(i, zztx.zzk(t, iZzbr & 1048575));
                        }
                        break;
                    case 7:
                        if (zzb(t, length)) {
                            zzumVar.zzb(i, zztx.zzm(t, iZzbr & 1048575));
                        }
                        break;
                    case 8:
                        if (zzb(t, length)) {
                            zza(i, zztx.zzp(t, iZzbr & 1048575), zzumVar);
                        }
                        break;
                    case 9:
                        if (zzb(t, length)) {
                            zzumVar.zza(i, zztx.zzp(t, iZzbr & 1048575), zzbo(length));
                        }
                        break;
                    case 10:
                        if (zzb(t, length)) {
                            zzumVar.zza(i, (zzps) zztx.zzp(t, iZzbr & 1048575));
                        }
                        break;
                    case 11:
                        if (zzb(t, length)) {
                            zzumVar.zzf(i, zztx.zzk(t, iZzbr & 1048575));
                        }
                        break;
                    case 12:
                        if (zzb(t, length)) {
                            zzumVar.zzp(i, zztx.zzk(t, iZzbr & 1048575));
                        }
                        break;
                    case 13:
                        if (zzb(t, length)) {
                            zzumVar.zzo(i, zztx.zzk(t, iZzbr & 1048575));
                        }
                        break;
                    case 14:
                        if (zzb(t, length)) {
                            zzumVar.zzj(i, zztx.zzl(t, iZzbr & 1048575));
                        }
                        break;
                    case 15:
                        if (zzb(t, length)) {
                            zzumVar.zzg(i, zztx.zzk(t, iZzbr & 1048575));
                        }
                        break;
                    case 16:
                        if (zzb(t, length)) {
                            zzumVar.zzb(i, zztx.zzl(t, iZzbr & 1048575));
                        }
                        break;
                    case 17:
                        if (zzb(t, length)) {
                            zzumVar.zzb(i, zztx.zzp(t, iZzbr & 1048575), zzbo(length));
                        }
                        break;
                    case 18:
                        zztb.zza(this.zzbcy[length], (List<Double>) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case 19:
                        zztb.zzb(this.zzbcy[length], (List<Float>) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case 20:
                        zztb.zzc(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case 21:
                        zztb.zzd(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case 22:
                        zztb.zzh(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case 23:
                        zztb.zzf(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case 24:
                        zztb.zzk(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                        zztb.zzn(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                        zztb.zza(this.zzbcy[length], (List<String>) zztx.zzp(t, iZzbr & 1048575), zzumVar);
                        break;
                    case DelegateType.BOOK_ACTIVITIES /* 27 */:
                        zztb.zza(this.zzbcy[length], (List<?>) zztx.zzp(t, iZzbr & 1048575), zzumVar, zzbo(length));
                        break;
                    case DelegateType.HELP_PRIVACY /* 28 */:
                        zztb.zzb(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar);
                        break;
                    case DelegateType.LOTTIE_VIEW /* 29 */:
                        zztb.zzi(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case DelegateType.HEADER_OPTIONS /* 30 */:
                        zztb.zzm(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                        zztb.zzl(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                        zztb.zzg(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case DelegateType.NO_RESERVATION /* 33 */:
                        zztb.zzj(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                        zztb.zze(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, false);
                        break;
                    case DelegateType.DISNEY_PLUS /* 35 */:
                        zztb.zza(this.zzbcy[length], (List<Double>) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                        zztb.zzb(this.zzbcy[length], (List<Float>) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case DelegateType.HEALTH_FORM /* 37 */:
                        zztb.zzc(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                        zztb.zzd(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                        zztb.zzh(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case 40:
                        zztb.zzf(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                        zztb.zzk(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                        zztb.zzn(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                        zztb.zzi(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                        zztb.zzm(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                        zztb.zzl(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                        zztb.zzg(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                        zztb.zzj(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                        zztb.zze(this.zzbcy[length], (List) zztx.zzp(t, iZzbr & 1048575), zzumVar, true);
                        break;
                    case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                        zztb.zzb(this.zzbcy[length], (List<?>) zztx.zzp(t, iZzbr & 1048575), zzumVar, zzbo(length));
                        break;
                    case 50:
                        zza(zzumVar, i, zztx.zzp(t, iZzbr & 1048575), length);
                        break;
                    case DelegateType.OCI_CARD /* 51 */:
                        if (zza(t, i, length)) {
                            zzumVar.zza(i, zzf(t, iZzbr & 1048575));
                        }
                        break;
                    case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                        if (zza(t, i, length)) {
                            zzumVar.zza(i, zzg(t, iZzbr & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i, length)) {
                            zzumVar.zzi(i, zzi(t, iZzbr & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i, length)) {
                            zzumVar.zza(i, zzi(t, iZzbr & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i, length)) {
                            zzumVar.zze(i, zzh(t, iZzbr & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i, length)) {
                            zzumVar.zzc(i, zzi(t, iZzbr & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i, length)) {
                            zzumVar.zzh(i, zzh(t, iZzbr & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i, length)) {
                            zzumVar.zzb(i, zzj(t, iZzbr & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i, length)) {
                            zza(i, zztx.zzp(t, iZzbr & 1048575), zzumVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i, length)) {
                            zzumVar.zza(i, zztx.zzp(t, iZzbr & 1048575), zzbo(length));
                        }
                        break;
                    case 61:
                        if (zza(t, i, length)) {
                            zzumVar.zza(i, (zzps) zztx.zzp(t, iZzbr & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i, length)) {
                            zzumVar.zzf(i, zzh(t, iZzbr & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i, length)) {
                            zzumVar.zzp(i, zzh(t, iZzbr & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i, length)) {
                            zzumVar.zzo(i, zzh(t, iZzbr & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i, length)) {
                            zzumVar.zzj(i, zzi(t, iZzbr & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i, length)) {
                            zzumVar.zzg(i, zzh(t, iZzbr & 1048575));
                        }
                        break;
                    case 67:
                        if (zza(t, i, length)) {
                            zzumVar.zzb(i, zzi(t, iZzbr & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i, length)) {
                            zzumVar.zzb(i, zztx.zzp(t, iZzbr & 1048575), zzbo(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                this.zzbdn.zza(zzumVar, entry2);
                entry2 = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
            }
            return;
        }
        if (this.zzbdf) {
            if (this.zzbdd) {
                zzqt<T> zzqtVarZzr2 = this.zzbdn.zzr(t);
                if (zzqtVarZzr2.zzaxo.isEmpty()) {
                    it = null;
                    entry = null;
                } else {
                    it = zzqtVarZzr2.iterator();
                    entry = (Map.Entry) it.next();
                }
            } else {
                it = null;
                entry = null;
            }
            int length2 = this.zzbcy.length;
            for (int i2 = 0; i2 < length2; i2 += 3) {
                int iZzbr2 = zzbr(i2);
                int i3 = this.zzbcy[i2];
                while (entry != null && this.zzbdn.zzb(entry) <= i3) {
                    this.zzbdn.zza(zzumVar, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                switch ((iZzbr2 & 267386880) >>> 20) {
                    case 0:
                        if (zzb(t, i2)) {
                            zzumVar.zza(i3, zztx.zzo(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 1:
                        if (zzb(t, i2)) {
                            zzumVar.zza(i3, zztx.zzn(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 2:
                        if (zzb(t, i2)) {
                            zzumVar.zzi(i3, zztx.zzl(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 3:
                        if (zzb(t, i2)) {
                            zzumVar.zza(i3, zztx.zzl(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 4:
                        if (zzb(t, i2)) {
                            zzumVar.zze(i3, zztx.zzk(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 5:
                        if (zzb(t, i2)) {
                            zzumVar.zzc(i3, zztx.zzl(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 6:
                        if (zzb(t, i2)) {
                            zzumVar.zzh(i3, zztx.zzk(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 7:
                        if (zzb(t, i2)) {
                            zzumVar.zzb(i3, zztx.zzm(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 8:
                        if (zzb(t, i2)) {
                            zza(i3, zztx.zzp(t, iZzbr2 & 1048575), zzumVar);
                        }
                        break;
                    case 9:
                        if (zzb(t, i2)) {
                            zzumVar.zza(i3, zztx.zzp(t, iZzbr2 & 1048575), zzbo(i2));
                        }
                        break;
                    case 10:
                        if (zzb(t, i2)) {
                            zzumVar.zza(i3, (zzps) zztx.zzp(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 11:
                        if (zzb(t, i2)) {
                            zzumVar.zzf(i3, zztx.zzk(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 12:
                        if (zzb(t, i2)) {
                            zzumVar.zzp(i3, zztx.zzk(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 13:
                        if (zzb(t, i2)) {
                            zzumVar.zzo(i3, zztx.zzk(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 14:
                        if (zzb(t, i2)) {
                            zzumVar.zzj(i3, zztx.zzl(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 15:
                        if (zzb(t, i2)) {
                            zzumVar.zzg(i3, zztx.zzk(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 16:
                        if (zzb(t, i2)) {
                            zzumVar.zzb(i3, zztx.zzl(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 17:
                        if (zzb(t, i2)) {
                            zzumVar.zzb(i3, zztx.zzp(t, iZzbr2 & 1048575), zzbo(i2));
                        }
                        break;
                    case 18:
                        zztb.zza(this.zzbcy[i2], (List<Double>) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case 19:
                        zztb.zzb(this.zzbcy[i2], (List<Float>) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case 20:
                        zztb.zzc(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case 21:
                        zztb.zzd(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case 22:
                        zztb.zzh(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case 23:
                        zztb.zzf(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case 24:
                        zztb.zzk(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                        zztb.zzn(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                        zztb.zza(this.zzbcy[i2], (List<String>) zztx.zzp(t, iZzbr2 & 1048575), zzumVar);
                        break;
                    case DelegateType.BOOK_ACTIVITIES /* 27 */:
                        zztb.zza(this.zzbcy[i2], (List<?>) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, zzbo(i2));
                        break;
                    case DelegateType.HELP_PRIVACY /* 28 */:
                        zztb.zzb(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar);
                        break;
                    case DelegateType.LOTTIE_VIEW /* 29 */:
                        zztb.zzi(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case DelegateType.HEADER_OPTIONS /* 30 */:
                        zztb.zzm(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                        zztb.zzl(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                        zztb.zzg(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case DelegateType.NO_RESERVATION /* 33 */:
                        zztb.zzj(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                        zztb.zze(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, false);
                        break;
                    case DelegateType.DISNEY_PLUS /* 35 */:
                        zztb.zza(this.zzbcy[i2], (List<Double>) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                        zztb.zzb(this.zzbcy[i2], (List<Float>) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case DelegateType.HEALTH_FORM /* 37 */:
                        zztb.zzc(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                        zztb.zzd(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                        zztb.zzh(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case 40:
                        zztb.zzf(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                        zztb.zzk(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                        zztb.zzn(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                        zztb.zzi(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                        zztb.zzm(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                        zztb.zzl(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                        zztb.zzg(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                        zztb.zzj(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                        zztb.zze(this.zzbcy[i2], (List) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, true);
                        break;
                    case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                        zztb.zzb(this.zzbcy[i2], (List<?>) zztx.zzp(t, iZzbr2 & 1048575), zzumVar, zzbo(i2));
                        break;
                    case 50:
                        zza(zzumVar, i3, zztx.zzp(t, iZzbr2 & 1048575), i2);
                        break;
                    case DelegateType.OCI_CARD /* 51 */:
                        if (zza(t, i3, i2)) {
                            zzumVar.zza(i3, zzf(t, iZzbr2 & 1048575));
                        }
                        break;
                    case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                        if (zza(t, i3, i2)) {
                            zzumVar.zza(i3, zzg(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i3, i2)) {
                            zzumVar.zzi(i3, zzi(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i3, i2)) {
                            zzumVar.zza(i3, zzi(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i3, i2)) {
                            zzumVar.zze(i3, zzh(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i3, i2)) {
                            zzumVar.zzc(i3, zzi(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i3, i2)) {
                            zzumVar.zzh(i3, zzh(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i3, i2)) {
                            zzumVar.zzb(i3, zzj(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i3, i2)) {
                            zza(i3, zztx.zzp(t, iZzbr2 & 1048575), zzumVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i3, i2)) {
                            zzumVar.zza(i3, zztx.zzp(t, iZzbr2 & 1048575), zzbo(i2));
                        }
                        break;
                    case 61:
                        if (zza(t, i3, i2)) {
                            zzumVar.zza(i3, (zzps) zztx.zzp(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i3, i2)) {
                            zzumVar.zzf(i3, zzh(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i3, i2)) {
                            zzumVar.zzp(i3, zzh(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i3, i2)) {
                            zzumVar.zzo(i3, zzh(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i3, i2)) {
                            zzumVar.zzj(i3, zzi(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i3, i2)) {
                            zzumVar.zzg(i3, zzh(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 67:
                        if (zza(t, i3, i2)) {
                            zzumVar.zzb(i3, zzi(t, iZzbr2 & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i3, i2)) {
                            zzumVar.zzb(i3, zztx.zzp(t, iZzbr2 & 1048575), zzbo(i2));
                        }
                        break;
                }
            }
            while (entry != null) {
                this.zzbdn.zza(zzumVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            zza(this.zzbdm, t, zzumVar);
            return;
        }
        zzb(t, zzumVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    private final void zzb(T t, zzum zzumVar) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        boolean z;
        int i;
        boolean z2;
        if (this.zzbdd) {
            zzqt<T> zzqtVarZzr = this.zzbdn.zzr(t);
            if (zzqtVarZzr.zzaxo.isEmpty()) {
                it = null;
                entry = null;
            } else {
                it = zzqtVarZzr.iterator();
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        int length = this.zzbcy.length;
        Unsafe unsafe = zzbcx;
        int i2 = -1;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iZzbr = zzbr(i4);
            int[] iArr = this.zzbcy;
            int i5 = iArr[i4];
            int i6 = (267386880 & iZzbr) >>> 20;
            if (this.zzbdf || i6 > 17) {
                z = true;
                i = 0;
            } else {
                int i7 = iArr[i4 + 2];
                int i8 = i7 & 1048575;
                z = true;
                if (i8 != i2) {
                    i3 = unsafe.getInt(t, i8);
                    i2 = i8;
                }
                i = 1 << (i7 >>> 20);
            }
            while (entry != null && this.zzbdn.zzb(entry) <= i5) {
                this.zzbdn.zza(zzumVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iZzbr & 1048575;
            switch (i6) {
                case 0:
                    if ((i & i3) != 0) {
                        zzumVar.zza(i5, zztx.zzo(t, j));
                    }
                    break;
                case 1:
                    if ((i & i3) != 0) {
                        zzumVar.zza(i5, zztx.zzn(t, j));
                    }
                    break;
                case 2:
                    if ((i & i3) != 0) {
                        zzumVar.zzi(i5, unsafe.getLong(t, j));
                    }
                    break;
                case 3:
                    if ((i & i3) != 0) {
                        zzumVar.zza(i5, unsafe.getLong(t, j));
                    }
                    break;
                case 4:
                    if ((i & i3) != 0) {
                        zzumVar.zze(i5, unsafe.getInt(t, j));
                    }
                    break;
                case 5:
                    if ((i & i3) != 0) {
                        zzumVar.zzc(i5, unsafe.getLong(t, j));
                    }
                    break;
                case 6:
                    if ((i & i3) != 0) {
                        zzumVar.zzh(i5, unsafe.getInt(t, j));
                    }
                    break;
                case 7:
                    if ((i & i3) != 0) {
                        zzumVar.zzb(i5, zztx.zzm(t, j));
                    }
                    break;
                case 8:
                    if ((i & i3) != 0) {
                        zza(i5, unsafe.getObject(t, j), zzumVar);
                    }
                    break;
                case 9:
                    if ((i & i3) != 0) {
                        zzumVar.zza(i5, unsafe.getObject(t, j), zzbo(i4));
                    }
                    break;
                case 10:
                    if ((i & i3) != 0) {
                        zzumVar.zza(i5, (zzps) unsafe.getObject(t, j));
                    }
                    break;
                case 11:
                    if ((i & i3) != 0) {
                        zzumVar.zzf(i5, unsafe.getInt(t, j));
                    }
                    break;
                case 12:
                    if ((i & i3) != 0) {
                        zzumVar.zzp(i5, unsafe.getInt(t, j));
                    }
                    break;
                case 13:
                    if ((i & i3) != 0) {
                        zzumVar.zzo(i5, unsafe.getInt(t, j));
                    }
                    break;
                case 14:
                    if ((i & i3) != 0) {
                        zzumVar.zzj(i5, unsafe.getLong(t, j));
                    }
                    break;
                case 15:
                    if ((i & i3) != 0) {
                        zzumVar.zzg(i5, unsafe.getInt(t, j));
                    }
                    break;
                case 16:
                    if ((i & i3) != 0) {
                        zzumVar.zzb(i5, unsafe.getLong(t, j));
                    }
                    break;
                case 17:
                    if ((i & i3) != 0) {
                        zzumVar.zzb(i5, unsafe.getObject(t, j), zzbo(i4));
                    }
                    break;
                case 18:
                    zztb.zza(this.zzbcy[i4], (List<Double>) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case 19:
                    zztb.zzb(this.zzbcy[i4], (List<Float>) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case 20:
                    zztb.zzc(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case 21:
                    zztb.zzd(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case 22:
                    zztb.zzh(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case 23:
                    zztb.zzf(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case 24:
                    zztb.zzk(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                    zztb.zzn(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                    zztb.zza(this.zzbcy[i4], (List<String>) unsafe.getObject(t, j), zzumVar);
                    break;
                case DelegateType.BOOK_ACTIVITIES /* 27 */:
                    zztb.zza(this.zzbcy[i4], (List<?>) unsafe.getObject(t, j), zzumVar, zzbo(i4));
                    break;
                case DelegateType.HELP_PRIVACY /* 28 */:
                    zztb.zzb(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar);
                    break;
                case DelegateType.LOTTIE_VIEW /* 29 */:
                    z2 = false;
                    zztb.zzi(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case DelegateType.HEADER_OPTIONS /* 30 */:
                    z2 = false;
                    zztb.zzm(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                    z2 = false;
                    zztb.zzl(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                    z2 = false;
                    zztb.zzg(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case DelegateType.NO_RESERVATION /* 33 */:
                    z2 = false;
                    zztb.zzj(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                    z2 = false;
                    zztb.zze(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, false);
                    break;
                case DelegateType.DISNEY_PLUS /* 35 */:
                    zztb.zza(this.zzbcy[i4], (List<Double>) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                    zztb.zzb(this.zzbcy[i4], (List<Float>) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case DelegateType.HEALTH_FORM /* 37 */:
                    zztb.zzc(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                    zztb.zzd(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                    zztb.zzh(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case 40:
                    zztb.zzf(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                    zztb.zzk(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                    zztb.zzn(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                    zztb.zzi(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                    zztb.zzm(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                    zztb.zzl(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                    zztb.zzg(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                    zztb.zzj(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                    zztb.zze(this.zzbcy[i4], (List) unsafe.getObject(t, j), zzumVar, z);
                    break;
                case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                    zztb.zzb(this.zzbcy[i4], (List<?>) unsafe.getObject(t, j), zzumVar, zzbo(i4));
                    break;
                case 50:
                    zza(zzumVar, i5, unsafe.getObject(t, j), i4);
                    break;
                case DelegateType.OCI_CARD /* 51 */:
                    if (zza(t, i5, i4)) {
                        zzumVar.zza(i5, zzf(t, j));
                    }
                    break;
                case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                    if (zza(t, i5, i4)) {
                        zzumVar.zza(i5, zzg(t, j));
                    }
                    break;
                case 53:
                    if (zza(t, i5, i4)) {
                        zzumVar.zzi(i5, zzi(t, j));
                    }
                    break;
                case 54:
                    if (zza(t, i5, i4)) {
                        zzumVar.zza(i5, zzi(t, j));
                    }
                    break;
                case 55:
                    if (zza(t, i5, i4)) {
                        zzumVar.zze(i5, zzh(t, j));
                    }
                    break;
                case 56:
                    if (zza(t, i5, i4)) {
                        zzumVar.zzc(i5, zzi(t, j));
                    }
                    break;
                case 57:
                    if (zza(t, i5, i4)) {
                        zzumVar.zzh(i5, zzh(t, j));
                    }
                    break;
                case 58:
                    if (zza(t, i5, i4)) {
                        zzumVar.zzb(i5, zzj(t, j));
                    }
                    break;
                case 59:
                    if (zza(t, i5, i4)) {
                        zza(i5, unsafe.getObject(t, j), zzumVar);
                    }
                    break;
                case 60:
                    if (zza(t, i5, i4)) {
                        zzumVar.zza(i5, unsafe.getObject(t, j), zzbo(i4));
                    }
                    break;
                case 61:
                    if (zza(t, i5, i4)) {
                        zzumVar.zza(i5, (zzps) unsafe.getObject(t, j));
                    }
                    break;
                case 62:
                    if (zza(t, i5, i4)) {
                        zzumVar.zzf(i5, zzh(t, j));
                    }
                    break;
                case 63:
                    if (zza(t, i5, i4)) {
                        zzumVar.zzp(i5, zzh(t, j));
                    }
                    break;
                case 64:
                    if (zza(t, i5, i4)) {
                        zzumVar.zzo(i5, zzh(t, j));
                    }
                    break;
                case 65:
                    if (zza(t, i5, i4)) {
                        zzumVar.zzj(i5, zzi(t, j));
                    }
                    break;
                case 66:
                    if (zza(t, i5, i4)) {
                        zzumVar.zzg(i5, zzh(t, j));
                    }
                    break;
                case 67:
                    if (zza(t, i5, i4)) {
                        zzumVar.zzb(i5, zzi(t, j));
                    }
                    break;
                case 68:
                    if (zza(t, i5, i4)) {
                        zzumVar.zzb(i5, unsafe.getObject(t, j), zzbo(i4));
                    }
                    break;
                default:
                    break;
            }
        }
        while (entry != null) {
            this.zzbdn.zza(zzumVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        zza(this.zzbdm, t, zzumVar);
    }

    private final <K, V> void zza(zzum zzumVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzumVar.zza(i, this.zzbdo.zzac(zzbp(i2)), this.zzbdo.zzy(obj));
        }
    }

    private static <UT, UB> void zza(zztr<UT, UB> zztrVar, T t, zzum zzumVar) throws IOException {
        zztrVar.zza(zztrVar.zzag(t), zzumVar);
    }

    /* JADX WARN: Code duplicated, block: B:177:0x05c3 A[LOOP:6: B:175:0x05bf->B:177:0x05c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:179:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:286:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.internal.gtm.zzsz
    public final void zza(T t, zzsy zzsyVar, zzqp zzqpVar) throws IOException {
        int i;
        zzqp zzqpVar2;
        zzqpVar.getClass();
        zztr zztrVar = this.zzbdm;
        zzqq<?> zzqqVar = this.zzbdn;
        zzqt zzqtVarZzs = null;
        Object objZza = null;
        while (true) {
            try {
                int iZzog = zzsyVar.zzog();
                int i2 = -1;
                if (iZzog >= this.zzbda && iZzog <= this.zzbdb) {
                    int length = (this.zzbcy.length / 3) - 1;
                    int i3 = 0;
                    while (i3 <= length) {
                        int i4 = (length + i3) >>> 1;
                        int i5 = i4 * 3;
                        int i6 = this.zzbcy[i5];
                        if (iZzog == i6) {
                            i2 = i5;
                        } else if (iZzog < i6) {
                            length = i4 - 1;
                        } else {
                            i3 = i4 + 1;
                        }
                    }
                }
                if (i2 >= 0) {
                    zzqpVar2 = zzqpVar;
                    int iZzbr = zzbr(i2);
                    switch ((267386880 & iZzbr) >>> 20) {
                        case 0:
                            zztx.zza(t, iZzbr & 1048575, zzsyVar.readDouble());
                            zzc(t, i2);
                            continue;
                        case 1:
                            zztx.zza((Object) t, iZzbr & 1048575, zzsyVar.readFloat());
                            zzc(t, i2);
                            continue;
                        case 2:
                            zztx.zza((Object) t, iZzbr & 1048575, zzsyVar.zznk());
                            zzc(t, i2);
                            continue;
                        case 3:
                            zztx.zza((Object) t, iZzbr & 1048575, zzsyVar.zznj());
                            zzc(t, i2);
                            continue;
                        case 4:
                            zztx.zzb(t, iZzbr & 1048575, zzsyVar.zznl());
                            zzc(t, i2);
                            continue;
                        case 5:
                            zztx.zza((Object) t, iZzbr & 1048575, zzsyVar.zznm());
                            zzc(t, i2);
                            continue;
                        case 6:
                            zztx.zzb(t, iZzbr & 1048575, zzsyVar.zznn());
                            zzc(t, i2);
                            continue;
                        case 7:
                            zztx.zza(t, iZzbr & 1048575, zzsyVar.zzno());
                            zzc(t, i2);
                            continue;
                        case 8:
                            zza(t, iZzbr, zzsyVar);
                            zzc(t, i2);
                            continue;
                        case 9:
                            if (zzb(t, i2)) {
                                long j = iZzbr & 1048575;
                                zztx.zza(t, j, zzre.zzb(zztx.zzp(t, j), zzsyVar.zza(zzbo(i2), zzqpVar2)));
                                continue;
                            } else {
                                zztx.zza(t, iZzbr & 1048575, zzsyVar.zza(zzbo(i2), zzqpVar2));
                                zzc(t, i2);
                            }
                            break;
                        case 10:
                            zztx.zza(t, iZzbr & 1048575, zzsyVar.zznq());
                            zzc(t, i2);
                            continue;
                        case 11:
                            zztx.zzb(t, iZzbr & 1048575, zzsyVar.zznr());
                            zzc(t, i2);
                            continue;
                        case 12:
                            int iZzns = zzsyVar.zzns();
                            zzrh zzrhVarZzbq = zzbq(i2);
                            if (zzrhVarZzbq == null || zzrhVarZzbq.zzb(iZzns)) {
                                zztx.zzb(t, iZzbr & 1048575, iZzns);
                                zzc(t, i2);
                            } else {
                                objZza = zztb.zza(iZzog, iZzns, objZza, (zztr<UT, Object>) zztrVar);
                                continue;
                            }
                            break;
                        case 13:
                            zztx.zzb(t, iZzbr & 1048575, zzsyVar.zznt());
                            zzc(t, i2);
                            continue;
                        case 14:
                            zztx.zza((Object) t, iZzbr & 1048575, zzsyVar.zznu());
                            zzc(t, i2);
                            continue;
                        case 15:
                            zztx.zzb(t, iZzbr & 1048575, zzsyVar.zznv());
                            zzc(t, i2);
                            continue;
                        case 16:
                            zztx.zza((Object) t, iZzbr & 1048575, zzsyVar.zznw());
                            zzc(t, i2);
                            continue;
                        case 17:
                            if (zzb(t, i2)) {
                                long j2 = iZzbr & 1048575;
                                zztx.zza(t, j2, zzre.zzb(zztx.zzp(t, j2), zzsyVar.zzb(zzbo(i2), zzqpVar2)));
                                continue;
                            } else {
                                zztx.zza(t, iZzbr & 1048575, zzsyVar.zzb(zzbo(i2), zzqpVar2));
                                zzc(t, i2);
                            }
                            break;
                        case 18:
                            zzsyVar.zzg(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case 19:
                            zzsyVar.zzh(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case 20:
                            zzsyVar.zzj(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case 21:
                            zzsyVar.zzi(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case 22:
                            zzsyVar.zzk(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case 23:
                            zzsyVar.zzl(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case 24:
                            zzsyVar.zzm(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                            zzsyVar.zzn(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                            if (zzbt(iZzbr)) {
                                zzsyVar.zzo(this.zzbdl.zza(t, iZzbr & 1048575));
                                continue;
                            } else {
                                zzsyVar.readStringList(this.zzbdl.zza(t, iZzbr & 1048575));
                            }
                            break;
                        case DelegateType.BOOK_ACTIVITIES /* 27 */:
                            zzsyVar.zza(this.zzbdl.zza(t, iZzbr & 1048575), zzbo(i2), zzqpVar2);
                            continue;
                        case DelegateType.HELP_PRIVACY /* 28 */:
                            zzsyVar.zzp(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.LOTTIE_VIEW /* 29 */:
                            zzsyVar.zzq(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.HEADER_OPTIONS /* 30 */:
                            List<Integer> listZza = this.zzbdl.zza(t, iZzbr & 1048575);
                            zzsyVar.zzr(listZza);
                            objZza = zztb.zza(iZzog, listZza, zzbq(i2), objZza, zztrVar);
                            continue;
                        case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                            zzsyVar.zzs(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                            zzsyVar.zzt(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.NO_RESERVATION /* 33 */:
                            zzsyVar.zzu(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                            zzsyVar.zzv(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.DISNEY_PLUS /* 35 */:
                            zzsyVar.zzg(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                            zzsyVar.zzh(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.HEALTH_FORM /* 37 */:
                            zzsyVar.zzj(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                            zzsyVar.zzi(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                            zzsyVar.zzk(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case 40:
                            zzsyVar.zzl(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                            zzsyVar.zzm(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                            zzsyVar.zzn(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                            zzsyVar.zzq(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                            List<Integer> listZza2 = this.zzbdl.zza(t, iZzbr & 1048575);
                            zzsyVar.zzr(listZza2);
                            objZza = zztb.zza(iZzog, listZza2, zzbq(i2), objZza, zztrVar);
                            continue;
                        case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                            zzsyVar.zzs(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                            zzsyVar.zzt(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                            zzsyVar.zzu(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                            zzsyVar.zzv(this.zzbdl.zza(t, iZzbr & 1048575));
                            continue;
                        case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                            zzsyVar.zzb(this.zzbdl.zza(t, iZzbr & 1048575), zzbo(i2), zzqpVar2);
                            continue;
                        case 50:
                            Object objZzbp = zzbp(i2);
                            long jZzbr = zzbr(i2) & 1048575;
                            Object objZzp = zztx.zzp(t, jZzbr);
                            if (objZzp == null) {
                                objZzp = this.zzbdo.zzab(objZzbp);
                                zztx.zza(t, jZzbr, objZzp);
                            } else if (this.zzbdo.zzz(objZzp)) {
                                Object objZzab = this.zzbdo.zzab(objZzbp);
                                this.zzbdo.zzc(objZzab, objZzp);
                                zztx.zza(t, jZzbr, objZzab);
                                objZzp = objZzab;
                            }
                            zzsyVar.zza(this.zzbdo.zzx(objZzp), this.zzbdo.zzac(objZzbp), zzqpVar2);
                            continue;
                        case DelegateType.OCI_CARD /* 51 */:
                            zztx.zza(t, iZzbr & 1048575, Double.valueOf(zzsyVar.readDouble()));
                            zzb(t, iZzog, i2);
                            continue;
                        case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                            zztx.zza(t, iZzbr & 1048575, Float.valueOf(zzsyVar.readFloat()));
                            zzb(t, iZzog, i2);
                            continue;
                        case 53:
                            zztx.zza(t, iZzbr & 1048575, Long.valueOf(zzsyVar.zznk()));
                            zzb(t, iZzog, i2);
                            continue;
                        case 54:
                            zztx.zza(t, iZzbr & 1048575, Long.valueOf(zzsyVar.zznj()));
                            zzb(t, iZzog, i2);
                            continue;
                        case 55:
                            zztx.zza(t, iZzbr & 1048575, Integer.valueOf(zzsyVar.zznl()));
                            zzb(t, iZzog, i2);
                            continue;
                        case 56:
                            zztx.zza(t, iZzbr & 1048575, Long.valueOf(zzsyVar.zznm()));
                            zzb(t, iZzog, i2);
                            continue;
                        case 57:
                            zztx.zza(t, iZzbr & 1048575, Integer.valueOf(zzsyVar.zznn()));
                            zzb(t, iZzog, i2);
                            continue;
                        case 58:
                            zztx.zza(t, iZzbr & 1048575, Boolean.valueOf(zzsyVar.zzno()));
                            zzb(t, iZzog, i2);
                            continue;
                        case 59:
                            zza(t, iZzbr, zzsyVar);
                            zzb(t, iZzog, i2);
                            continue;
                        case 60:
                            if (zza(t, iZzog, i2)) {
                                long j3 = iZzbr & 1048575;
                                zztx.zza(t, j3, zzre.zzb(zztx.zzp(t, j3), zzsyVar.zza(zzbo(i2), zzqpVar2)));
                            } else {
                                zztx.zza(t, iZzbr & 1048575, zzsyVar.zza(zzbo(i2), zzqpVar2));
                                zzc(t, i2);
                            }
                            zzb(t, iZzog, i2);
                            continue;
                        case 61:
                            zztx.zza(t, iZzbr & 1048575, zzsyVar.zznq());
                            zzb(t, iZzog, i2);
                            continue;
                        case 62:
                            zztx.zza(t, iZzbr & 1048575, Integer.valueOf(zzsyVar.zznr()));
                            zzb(t, iZzog, i2);
                            continue;
                        case 63:
                            int iZzns2 = zzsyVar.zzns();
                            zzrh zzrhVarZzbq2 = zzbq(i2);
                            if (zzrhVarZzbq2 == null || zzrhVarZzbq2.zzb(iZzns2)) {
                                zztx.zza(t, iZzbr & 1048575, Integer.valueOf(iZzns2));
                                zzb(t, iZzog, i2);
                            } else {
                                objZza = zztb.zza(iZzog, iZzns2, objZza, (zztr<UT, Object>) zztrVar);
                                continue;
                            }
                            break;
                        case 64:
                            zztx.zza(t, iZzbr & 1048575, Integer.valueOf(zzsyVar.zznt()));
                            zzb(t, iZzog, i2);
                            continue;
                        case 65:
                            zztx.zza(t, iZzbr & 1048575, Long.valueOf(zzsyVar.zznu()));
                            zzb(t, iZzog, i2);
                            continue;
                        case 66:
                            zztx.zza(t, iZzbr & 1048575, Integer.valueOf(zzsyVar.zznv()));
                            zzb(t, iZzog, i2);
                            continue;
                        case 67:
                            zztx.zza(t, iZzbr & 1048575, Long.valueOf(zzsyVar.zznw()));
                            zzb(t, iZzog, i2);
                            continue;
                        case 68:
                            zztx.zza(t, iZzbr & 1048575, zzsyVar.zzb(zzbo(i2), zzqpVar2));
                            zzb(t, iZzog, i2);
                            continue;
                        default:
                            if (objZza == null) {
                                try {
                                    objZza = zztrVar.zzri();
                                } catch (zzrl unused) {
                                    zztrVar.zza(zzsyVar);
                                    if (objZza == null) {
                                        objZza = zztrVar.zzah(t);
                                    }
                                    if (!zztrVar.zza((Object) objZza, zzsyVar)) {
                                        for (int i7 = this.zzbdi; i7 < this.zzbdj; i7++) {
                                            objZza = zza(t, this.zzbdh[i7], objZza, (zztr<UT, Object>) zztrVar);
                                        }
                                        if (objZza != null) {
                                            zztrVar.zzg(t, (Object) objZza);
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                            if (!zztrVar.zza((Object) objZza, zzsyVar)) {
                                for (int i8 = this.zzbdi; i8 < this.zzbdj; i8++) {
                                    objZza = zza(t, this.zzbdh[i8], objZza, (zztr<UT, Object>) zztrVar);
                                }
                                if (objZza != null) {
                                    zztrVar.zzg(t, (Object) objZza);
                                    return;
                                }
                                return;
                            }
                            break;
                            break;
                    }
                    for (i = this.zzbdi; i < this.zzbdj; i++) {
                        objZza = zza(t, this.zzbdh[i], objZza, (zztr<UT, Object>) zztrVar);
                    }
                    if (objZza != null) {
                        throw th;
                    }
                    zztrVar.zzg(t, (Object) objZza);
                    throw th;
                }
                if (iZzog == Integer.MAX_VALUE) {
                    for (int i9 = this.zzbdi; i9 < this.zzbdj; i9++) {
                        objZza = zza(t, this.zzbdh[i9], objZza, (zztr<UT, Object>) zztrVar);
                    }
                    if (objZza != null) {
                        zztrVar.zzg(t, (Object) objZza);
                        return;
                    }
                    return;
                }
                Object objZza2 = !this.zzbdd ? null : zzqqVar.zza(zzqpVar, this.zzbdc, iZzog);
                if (objZza2 != null) {
                    if (zzqtVarZzs == null) {
                        zzqtVarZzs = zzqqVar.zzs(t);
                    }
                    zzqpVar2 = zzqpVar;
                    zzqt zzqtVar = zzqtVarZzs;
                    zzsy zzsyVar2 = zzsyVar;
                    objZza = zzqqVar.zza(zzsyVar2, objZza2, zzqpVar2, zzqtVar, objZza, zztrVar);
                    zzsyVar = zzsyVar2;
                    zzqtVarZzs = zzqtVar;
                } else {
                    zzqpVar2 = zzqpVar;
                    zztrVar.zza(zzsyVar);
                    if (objZza == null) {
                        objZza = zztrVar.zzah(t);
                    }
                    if (!zztrVar.zza((Object) objZza, zzsyVar)) {
                        for (int i10 = this.zzbdi; i10 < this.zzbdj; i10++) {
                            objZza = zza(t, this.zzbdh[i10], objZza, (zztr<UT, Object>) zztrVar);
                        }
                        if (objZza != null) {
                            zztrVar.zzg(t, (Object) objZza);
                            return;
                        }
                        return;
                    }
                }
                zzqpVar = zzqpVar2;
                zzqtVarZzs = zzqtVarZzs;
            } catch (Throwable th) {
                while (i < this.zzbdj) {
                    objZza = zza(t, this.zzbdh[i], objZza, (zztr<UT, Object>) zztrVar);
                }
                if (objZza != null) {
                    throw th;
                }
                zztrVar.zzg(t, (Object) objZza);
                throw th;
            }
        }
    }

    private final zzsz zzbo(int i) {
        int i2 = (i / 3) << 1;
        zzsz zzszVar = (zzsz) this.zzbcz[i2];
        if (zzszVar != null) {
            return zzszVar;
        }
        zzsz<T> zzszVarZzi = zzsw.zzqs().zzi((Class) this.zzbcz[i2 + 1]);
        this.zzbcz[i2] = zzszVarZzi;
        return zzszVarZzi;
    }

    private final Object zzbp(int i) {
        return this.zzbcz[(i / 3) << 1];
    }

    private final zzrh zzbq(int i) {
        return (zzrh) this.zzbcz[((i / 3) << 1) + 1];
    }

    @Override // com.google.android.gms.internal.gtm.zzsz
    public final void zzt(T t) {
        int i;
        int i2 = this.zzbdi;
        while (true) {
            i = this.zzbdj;
            if (i2 >= i) {
                break;
            }
            long jZzbr = zzbr(this.zzbdh[i2]) & 1048575;
            Object objZzp = zztx.zzp(t, jZzbr);
            if (objZzp != null) {
                zztx.zza(t, jZzbr, this.zzbdo.zzaa(objZzp));
            }
            i2++;
        }
        int length = this.zzbdh.length;
        while (i < length) {
            this.zzbdl.zzb(t, this.zzbdh[i]);
            i++;
        }
        this.zzbdm.zzt(t);
        if (this.zzbdd) {
            this.zzbdn.zzt(t);
        }
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zztr<UT, UB> zztrVar) {
        zzrh zzrhVarZzbq;
        int i2 = this.zzbcy[i];
        Object objZzp = zztx.zzp(obj, zzbr(i) & 1048575);
        return (objZzp == null || (zzrhVarZzbq = zzbq(i)) == null) ? ub : (UB) zza(i, i2, this.zzbdo.zzx(objZzp), zzrhVarZzbq, ub, zztrVar);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzrh zzrhVar, UB ub, zztr<UT, UB> zztrVar) {
        zzsd<?, ?> zzsdVarZzac = this.zzbdo.zzac(zzbp(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzrhVar.zzb(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zztrVar.zzri();
                }
                zzqa zzqaVarZzam = zzps.zzam(zzsc.zza(zzsdVarZzac, next.getKey(), next.getValue()));
                try {
                    zzsc.zza(zzqaVarZzam.zznh(), zzsdVarZzac, next.getKey(), next.getValue());
                    zztrVar.zza(ub, i2, zzqaVarZzam.zzng());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7 A[LOOP:2: B:52:0x00d6->B:57:0x00e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.android.gms.internal.gtm.zzsz] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [com.google.android.gms.internal.gtm.zzsz] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    @Override // com.google.android.gms.internal.gtm.zzsz
    public final boolean zzae(T t) {
        int i;
        List list;
        ?? Zzbo;
        int i2;
        int i3 = -1;
        int i4 = 0;
        for (int i5 = 0; i5 < this.zzbdi; i5++) {
            int i6 = this.zzbdh[i5];
            int i7 = this.zzbcy[i6];
            int iZzbr = zzbr(i6);
            if (this.zzbdf) {
                i = 0;
            } else {
                int i8 = this.zzbcy[i6 + 2];
                int i9 = i8 & 1048575;
                i = 1 << (i8 >>> 20);
                if (i9 != i3) {
                    i4 = zzbcx.getInt(t, i9);
                    i3 = i9;
                }
            }
            if ((268435456 & iZzbr) != 0 && !zza(t, i6, i4, i)) {
                return false;
            }
            int i10 = (267386880 & iZzbr) >>> 20;
            if (i10 == 9 || i10 == 17) {
                if (zza(t, i6, i4, i) && !zza(t, iZzbr, zzbo(i6))) {
                    return false;
                }
            } else if (i10 == 27) {
                list = (List) zztx.zzp(t, iZzbr & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Zzbo = zzbo(i6);
                    for (i2 = 0; i2 < list.size(); i2++) {
                        if (!Zzbo.zzae(list.get(i2))) {
                            return false;
                        }
                    }
                }
            } else if (i10 == 60 || i10 == 68) {
                if (zza(t, i7, i6) && !zza(t, iZzbr, zzbo(i6))) {
                    return false;
                }
            } else if (i10 == 49) {
                list = (List) zztx.zzp(t, iZzbr & 1048575);
                if (list.isEmpty()) {
                    Zzbo = zzbo(i6);
                    while (i2 < list.size()) {
                        if (!Zzbo.zzae(list.get(i2))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i10 != 50) {
                continue;
            } else {
                Map<?, ?> mapZzy = this.zzbdo.zzy(zztx.zzp(t, iZzbr & 1048575));
                if (mapZzy.isEmpty()) {
                    continue;
                } else if (this.zzbdo.zzac(zzbp(i6)).zzbcr.zzrs() == zzul.MESSAGE) {
                    ?? Zzi = 0;
                    for (Object obj : mapZzy.values()) {
                        if (Zzi == 0) {
                            Zzi = Zzi;
                            Zzi = zzsw.zzqs().zzi(obj.getClass());
                        }
                        Zzi = Zzi;
                        if (!Zzi.zzae(obj)) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return !this.zzbdd || this.zzbdn.zzr(t).isInitialized();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzsz zzszVar) {
        return zzszVar.zzae(zztx.zzp(obj, i & 1048575));
    }

    private static void zza(int i, Object obj, zzum zzumVar) throws IOException {
        if (obj instanceof String) {
            zzumVar.zza(i, (String) obj);
        } else {
            zzumVar.zza(i, (zzps) obj);
        }
    }

    private final void zza(Object obj, int i, zzsy zzsyVar) throws IOException {
        if (zzbt(i)) {
            zztx.zza(obj, i & 1048575, zzsyVar.zznp());
        } else if (this.zzbde) {
            zztx.zza(obj, i & 1048575, zzsyVar.readString());
        } else {
            zztx.zza(obj, i & 1048575, zzsyVar.zznq());
        }
    }

    private final int zzbr(int i) {
        return this.zzbcy[i + 1];
    }

    private final int zzbs(int i) {
        return this.zzbcy[i + 2];
    }

    private static <T> double zzf(T t, long j) {
        return ((Double) zztx.zzp(t, j)).doubleValue();
    }

    private static <T> float zzg(T t, long j) {
        return ((Float) zztx.zzp(t, j)).floatValue();
    }

    private static <T> int zzh(T t, long j) {
        return ((Integer) zztx.zzp(t, j)).intValue();
    }

    private static <T> long zzi(T t, long j) {
        return ((Long) zztx.zzp(t, j)).longValue();
    }

    private static <T> boolean zzj(T t, long j) {
        return ((Boolean) zztx.zzp(t, j)).booleanValue();
    }

    private final boolean zzc(T t, T t2, int i) {
        return zzb(t, i) == zzb(t2, i);
    }

    private final boolean zza(T t, int i, int i2, int i3) {
        if (this.zzbdf) {
            return zzb(t, i);
        }
        return (i2 & i3) != 0;
    }

    private final boolean zzb(T t, int i) {
        if (this.zzbdf) {
            int iZzbr = zzbr(i);
            long j = iZzbr & 1048575;
            switch ((iZzbr & 267386880) >>> 20) {
                case 0:
                    return zztx.zzo(t, j) != FolioConstants.AMOUNT_ZERO;
                case 1:
                    return zztx.zzn(t, j) != 0.0f;
                case 2:
                    return zztx.zzl(t, j) != 0;
                case 3:
                    return zztx.zzl(t, j) != 0;
                case 4:
                    return zztx.zzk(t, j) != 0;
                case 5:
                    return zztx.zzl(t, j) != 0;
                case 6:
                    return zztx.zzk(t, j) != 0;
                case 7:
                    return zztx.zzm(t, j);
                case 8:
                    Object objZzp = zztx.zzp(t, j);
                    if (objZzp instanceof String) {
                        return !((String) objZzp).isEmpty();
                    }
                    if (objZzp instanceof zzps) {
                        return !zzps.zzavx.equals(objZzp);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return zztx.zzp(t, j) != null;
                case 10:
                    return !zzps.zzavx.equals(zztx.zzp(t, j));
                case 11:
                    return zztx.zzk(t, j) != 0;
                case 12:
                    return zztx.zzk(t, j) != 0;
                case 13:
                    return zztx.zzk(t, j) != 0;
                case 14:
                    return zztx.zzl(t, j) != 0;
                case 15:
                    return zztx.zzk(t, j) != 0;
                case 16:
                    return zztx.zzl(t, j) != 0;
                case 17:
                    return zztx.zzp(t, j) != null;
                default:
                    throw new IllegalArgumentException();
            }
        }
        int iZzbs = zzbs(i);
        return (zztx.zzk(t, (long) (iZzbs & 1048575)) & (1 << (iZzbs >>> 20))) != 0;
    }

    private final void zzc(T t, int i) {
        if (this.zzbdf) {
            return;
        }
        int iZzbs = zzbs(i);
        long j = iZzbs & 1048575;
        zztx.zzb(t, j, zztx.zzk(t, j) | (1 << (iZzbs >>> 20)));
    }

    private final boolean zza(T t, int i, int i2) {
        return zztx.zzk(t, (long) (zzbs(i2) & 1048575)) == i;
    }

    private final void zzb(T t, int i, int i2) {
        zztx.zzb(t, zzbs(i2) & 1048575, i);
    }
}
