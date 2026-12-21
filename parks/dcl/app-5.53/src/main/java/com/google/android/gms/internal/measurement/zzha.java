package com.google.android.gms.internal.measurement;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzha<T> implements zzhp<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzin.zzc();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzgw zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final boolean zzk;
    private final int[] zzl;
    private final int zzm;
    private final int zzn;
    private final zzhe zzo;
    private final zzgg zzp;
    private final zzih<?, ?> zzq;
    private final zzfd<?> zzr;
    private final zzgt zzs;

    private zzha(int[] iArr, Object[] objArr, int i, int i2, zzgw zzgwVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzhe zzheVar, zzgg zzggVar, zzih<?, ?> zzihVar, zzfd<?> zzfdVar, zzgt zzgtVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzgwVar instanceof zzfo;
        this.zzj = z;
        this.zzh = zzfdVar != null && zzfdVar.zza(zzgwVar);
        this.zzk = false;
        this.zzl = iArr2;
        this.zzm = i3;
        this.zzn = i4;
        this.zzo = zzheVar;
        this.zzp = zzggVar;
        this.zzq = zzihVar;
        this.zzr = zzfdVar;
        this.zzg = zzgwVar;
        this.zzs = zzgtVar;
    }

    private static boolean zzf(int i) {
        return (i & 536870912) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0274  */
    /* JADX WARN: Code duplicated, block: B:127:0x0278  */
    /* JADX WARN: Code duplicated, block: B:130:0x0292  */
    /* JADX WARN: Code duplicated, block: B:131:0x0295  */
    /* JADX WARN: Code duplicated, block: B:179:0x0381  */
    static <T> zzha<T> zza(Class<T> cls, zzgu zzguVar, zzhe zzheVar, zzgg zzggVar, zzih<?, ?> zzihVar, zzfd<?> zzfdVar, zzgt zzgtVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        char cCharAt;
        int i5;
        char cCharAt2;
        int i6;
        char cCharAt3;
        int i7;
        char cCharAt4;
        int i8;
        char cCharAt5;
        int i9;
        char cCharAt6;
        int i10;
        char cCharAt7;
        int i11;
        char cCharAt8;
        int i12;
        int i13;
        int i14;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i15;
        int i16;
        int i17;
        Field fieldZza;
        char cCharAt9;
        int i18;
        int i19;
        Object obj;
        Field fieldZza2;
        int i20;
        Object obj2;
        Field fieldZza3;
        int i21;
        char cCharAt10;
        int i22;
        char cCharAt11;
        int i23;
        int i24;
        char cCharAt12;
        int i25;
        char cCharAt13;
        if (zzguVar instanceof zzhn) {
            zzhn zzhnVar = (zzhn) zzguVar;
            int i26 = 0;
            boolean z = zzhnVar.zza() == zzfo.zzf.zzi;
            String strZzd = zzhnVar.zzd();
            int length = strZzd.length();
            if (strZzd.charAt(0) >= 55296) {
                int i27 = 1;
                while (true) {
                    i = i27 + 1;
                    if (strZzd.charAt(i27) < 55296) {
                        break;
                    }
                    i27 = i;
                }
            } else {
                i = 1;
            }
            int i28 = i + 1;
            int iCharAt5 = strZzd.charAt(i);
            if (iCharAt5 >= 55296) {
                int i29 = iCharAt5 & 8191;
                int i30 = 13;
                while (true) {
                    i25 = i28 + 1;
                    cCharAt13 = strZzd.charAt(i28);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i29 |= (cCharAt13 & 8191) << i30;
                    i30 += 13;
                    i28 = i25;
                }
                iCharAt5 = i29 | (cCharAt13 << i30);
                i28 = i25;
            }
            if (iCharAt5 == 0) {
                iCharAt = 0;
                iCharAt2 = 0;
                iCharAt3 = 0;
                i2 = 0;
                iCharAt4 = 0;
                iArr = zza;
                i3 = 0;
            } else {
                int i31 = i28 + 1;
                int iCharAt6 = strZzd.charAt(i28);
                if (iCharAt6 >= 55296) {
                    int i32 = iCharAt6 & 8191;
                    int i33 = 13;
                    while (true) {
                        i11 = i31 + 1;
                        cCharAt8 = strZzd.charAt(i31);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i32 |= (cCharAt8 & 8191) << i33;
                        i33 += 13;
                        i31 = i11;
                    }
                    iCharAt6 = i32 | (cCharAt8 << i33);
                    i31 = i11;
                }
                int i34 = i31 + 1;
                int iCharAt7 = strZzd.charAt(i31);
                if (iCharAt7 >= 55296) {
                    int i35 = iCharAt7 & 8191;
                    int i36 = 13;
                    while (true) {
                        i10 = i34 + 1;
                        cCharAt7 = strZzd.charAt(i34);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i35 |= (cCharAt7 & 8191) << i36;
                        i36 += 13;
                        i34 = i10;
                    }
                    iCharAt7 = i35 | (cCharAt7 << i36);
                    i34 = i10;
                }
                int i37 = i34 + 1;
                iCharAt = strZzd.charAt(i34);
                if (iCharAt >= 55296) {
                    int i38 = iCharAt & 8191;
                    int i39 = 13;
                    while (true) {
                        i9 = i37 + 1;
                        cCharAt6 = strZzd.charAt(i37);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i38 |= (cCharAt6 & 8191) << i39;
                        i39 += 13;
                        i37 = i9;
                    }
                    iCharAt = i38 | (cCharAt6 << i39);
                    i37 = i9;
                }
                int i40 = i37 + 1;
                iCharAt2 = strZzd.charAt(i37);
                if (iCharAt2 >= 55296) {
                    int i41 = iCharAt2 & 8191;
                    int i42 = 13;
                    while (true) {
                        i8 = i40 + 1;
                        cCharAt5 = strZzd.charAt(i40);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i41 |= (cCharAt5 & 8191) << i42;
                        i42 += 13;
                        i40 = i8;
                    }
                    iCharAt2 = i41 | (cCharAt5 << i42);
                    i40 = i8;
                }
                int i43 = i40 + 1;
                iCharAt3 = strZzd.charAt(i40);
                if (iCharAt3 >= 55296) {
                    int i44 = iCharAt3 & 8191;
                    int i45 = 13;
                    while (true) {
                        i7 = i43 + 1;
                        cCharAt4 = strZzd.charAt(i43);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i44 |= (cCharAt4 & 8191) << i45;
                        i45 += 13;
                        i43 = i7;
                    }
                    iCharAt3 = i44 | (cCharAt4 << i45);
                    i43 = i7;
                }
                int i46 = i43 + 1;
                int iCharAt8 = strZzd.charAt(i43);
                if (iCharAt8 >= 55296) {
                    int i47 = iCharAt8 & 8191;
                    int i48 = 13;
                    while (true) {
                        i6 = i46 + 1;
                        cCharAt3 = strZzd.charAt(i46);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i47 |= (cCharAt3 & 8191) << i48;
                        i48 += 13;
                        i46 = i6;
                    }
                    iCharAt8 = i47 | (cCharAt3 << i48);
                    i46 = i6;
                }
                int i49 = i46 + 1;
                int iCharAt9 = strZzd.charAt(i46);
                if (iCharAt9 >= 55296) {
                    int i50 = iCharAt9 & 8191;
                    int i51 = 13;
                    while (true) {
                        i5 = i49 + 1;
                        cCharAt2 = strZzd.charAt(i49);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i50 |= (cCharAt2 & 8191) << i51;
                        i51 += 13;
                        i49 = i5;
                    }
                    iCharAt9 = i50 | (cCharAt2 << i51);
                    i49 = i5;
                }
                int i52 = i49 + 1;
                iCharAt4 = strZzd.charAt(i49);
                if (iCharAt4 >= 55296) {
                    int i53 = iCharAt4 & 8191;
                    int i54 = i52;
                    int i55 = 13;
                    while (true) {
                        i4 = i54 + 1;
                        cCharAt = strZzd.charAt(i54);
                        if (cCharAt < 55296) {
                            break;
                        }
                        i53 |= (cCharAt & 8191) << i55;
                        i55 += 13;
                        i54 = i4;
                    }
                    iCharAt4 = i53 | (cCharAt << i55);
                    i52 = i4;
                }
                int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
                i2 = (iCharAt6 << 1) + iCharAt7;
                i3 = iCharAt8;
                iArr = iArr2;
                i26 = iCharAt6;
                i28 = i52;
            }
            Unsafe unsafe = zzb;
            Object[] objArrZze = zzhnVar.zze();
            Class<?> cls2 = zzhnVar.zzc().getClass();
            int[] iArr3 = new int[iCharAt3 * 3];
            Object[] objArr = new Object[iCharAt3 << 1];
            int i56 = i3 + iCharAt4;
            int i57 = i56;
            int i58 = iCharAt4;
            int i59 = 0;
            int i60 = 0;
            while (i28 < length) {
                int i61 = i28 + 1;
                int iCharAt10 = strZzd.charAt(i28);
                zzhn zzhnVar2 = zzhnVar;
                if (iCharAt10 >= 55296) {
                    int i62 = iCharAt10 & 8191;
                    int i63 = i61;
                    int i64 = 13;
                    while (true) {
                        i24 = i63 + 1;
                        cCharAt12 = strZzd.charAt(i63);
                        i12 = length;
                        if (cCharAt12 < 55296) {
                            break;
                        }
                        i62 |= (cCharAt12 & 8191) << i64;
                        i64 += 13;
                        i63 = i24;
                        length = i12;
                    }
                    iCharAt10 = i62 | (cCharAt12 << i64);
                    i13 = i24;
                } else {
                    i12 = length;
                    i13 = i61;
                }
                int i65 = i13 + 1;
                int iCharAt11 = strZzd.charAt(i13);
                if (iCharAt11 >= 55296) {
                    int i66 = iCharAt11 & 8191;
                    int i67 = i65;
                    int i68 = 13;
                    while (true) {
                        i22 = i67 + 1;
                        cCharAt11 = strZzd.charAt(i67);
                        i23 = i66;
                        if (cCharAt11 < 55296) {
                            break;
                        }
                        i66 = i23 | ((cCharAt11 & 8191) << i68);
                        i68 += 13;
                        i67 = i22;
                    }
                    iCharAt11 = i23 | (cCharAt11 << i68);
                    i14 = i22;
                } else {
                    i14 = i65;
                }
                int i69 = i26;
                int i70 = iCharAt11 & 255;
                int i71 = iCharAt10;
                if ((iCharAt11 & 1024) != 0) {
                    iArr[i59] = i60;
                    i59++;
                }
                int[] iArr4 = iArr3;
                if (i70 >= 51) {
                    int i72 = i14 + 1;
                    int iCharAt12 = strZzd.charAt(i14);
                    char c = 55296;
                    if (iCharAt12 >= 55296) {
                        int i73 = iCharAt12 & 8191;
                        int i74 = 13;
                        while (true) {
                            i21 = i72 + 1;
                            cCharAt10 = strZzd.charAt(i72);
                            if (cCharAt10 < c) {
                                break;
                            }
                            i73 |= (cCharAt10 & 8191) << i74;
                            i74 += 13;
                            i72 = i21;
                            c = 55296;
                        }
                        iCharAt12 = i73 | (cCharAt10 << i74);
                        i72 = i21;
                    }
                    int i75 = i70 - 51;
                    int i76 = iCharAt12;
                    if (i75 == 9 || i75 == 17) {
                        i18 = i2 + 1;
                        objArr[((i60 / 3) << 1) + 1] = objArrZze[i2];
                    } else {
                        if (i75 == 12 && !z) {
                            i18 = i2 + 1;
                            objArr[((i60 / 3) << 1) + 1] = objArrZze[i2];
                        }
                        i19 = i76 << 1;
                        obj = objArrZze[i19];
                        if (obj instanceof Field) {
                            fieldZza2 = (Field) obj;
                        } else {
                            fieldZza2 = zza(cls2, (String) obj);
                            objArrZze[i19] = fieldZza2;
                        }
                        int i77 = i72;
                        int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza2);
                        i20 = i19 + 1;
                        obj2 = objArrZze[i20];
                        if (obj2 instanceof Field) {
                            fieldZza3 = (Field) obj2;
                        } else {
                            fieldZza3 = zza(cls2, (String) obj2);
                            objArrZze[i20] = fieldZza3;
                        }
                        strZzd = strZzd;
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                        i17 = iObjectFieldOffset3;
                        i16 = 0;
                        i15 = i77;
                    }
                    i2 = i18;
                    i19 = i76 << 1;
                    obj = objArrZze[i19];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZze[i19] = fieldZza2;
                    }
                    int i78 = i72;
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZza2);
                    i20 = i19 + 1;
                    obj2 = objArrZze[i20];
                    if (obj2 instanceof Field) {
                        fieldZza3 = (Field) obj2;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj2);
                        objArrZze[i20] = fieldZza3;
                    }
                    strZzd = strZzd;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                    i17 = iObjectFieldOffset4;
                    i16 = 0;
                    i15 = i78;
                } else {
                    int i79 = i2 + 1;
                    Field fieldZza4 = zza(cls2, (String) objArrZze[i2]);
                    if (i70 == 9 || i70 == 17) {
                        objArr[((i60 / 3) << 1) + 1] = fieldZza4.getType();
                    } else {
                        if (i70 == 27 || i70 == 49) {
                            i2 += 2;
                            objArr[((i60 / 3) << 1) + 1] = objArrZze[i79];
                        } else if (i70 == 12 || i70 == 30 || i70 == 44) {
                            if (!z) {
                                i2 += 2;
                                objArr[((i60 / 3) << 1) + 1] = objArrZze[i79];
                            }
                        } else if (i70 == 50) {
                            int i80 = i58 + 1;
                            iArr[i58] = i60;
                            int i81 = (i60 / 3) << 1;
                            int i82 = i2 + 2;
                            objArr[i81] = objArrZze[i79];
                            if ((iCharAt11 & 2048) != 0) {
                                objArr[i81 + 1] = objArrZze[i82];
                                i2 += 3;
                            } else {
                                i2 = i82;
                            }
                            i58 = i80;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                        if ((iCharAt11 & 4096) == 4096 || i70 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i15 = i14;
                            i16 = 0;
                        } else {
                            int i83 = i14 + 1;
                            int iCharAt13 = strZzd.charAt(i14);
                            if (iCharAt13 >= 55296) {
                                int i84 = iCharAt13 & 8191;
                                int i85 = 13;
                                while (true) {
                                    i15 = i83 + 1;
                                    cCharAt9 = strZzd.charAt(i83);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i84 |= (cCharAt9 & 8191) << i85;
                                    i85 += 13;
                                    i83 = i15;
                                }
                                iCharAt13 = i84 | (cCharAt9 << i85);
                            } else {
                                i15 = i83;
                            }
                            int i86 = (i69 << 1) + (iCharAt13 / 32);
                            Object obj3 = objArrZze[i86];
                            if (obj3 instanceof Field) {
                                fieldZza = (Field) obj3;
                            } else {
                                fieldZza = zza(cls2, (String) obj3);
                                objArrZze[i86] = fieldZza;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                            i16 = iCharAt13 % 32;
                        }
                        if (i70 >= 18 && i70 <= 49) {
                            iArr[i57] = iObjectFieldOffset;
                            i57++;
                        }
                        i17 = iObjectFieldOffset;
                    }
                    i2 = i79;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                    if ((iCharAt11 & 4096) == 4096) {
                        iObjectFieldOffset2 = 1048575;
                        i15 = i14;
                        i16 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i15 = i14;
                        i16 = 0;
                    }
                    if (i70 >= 18) {
                        iArr[i57] = iObjectFieldOffset;
                        i57++;
                    }
                    i17 = iObjectFieldOffset;
                }
                int i87 = i60 + 1;
                iArr4[i60] = i71;
                int i88 = i60 + 2;
                int i89 = iObjectFieldOffset2;
                iArr4[i87] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i70 << 20) | i17;
                i60 += 3;
                iArr4[i88] = (i16 << 20) | i89;
                i26 = i69;
                zzhnVar = zzhnVar2;
                length = i12;
                i28 = i15;
                iArr3 = iArr4;
                strZzd = strZzd;
            }
            return new zzha<>(iArr3, objArr, iCharAt, iCharAt2, zzhnVar.zzc(), z, false, iArr, iCharAt4, i56, zzheVar, zzggVar, zzihVar, zzfdVar, zzgtVar);
        }
        ((zzia) zzguVar).zza();
        int i90 = zzfo.zzf.zza;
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

    @Override // com.google.android.gms.internal.measurement.zzhp
    public final T zza() {
        return (T) this.zzo.zza(this.zzg);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.measurement.zzhp
    public final boolean zza(T t, T t2) {
        int length = this.zzc.length;
        int i = 0;
        while (true) {
            boolean zZza = true;
            if (i < length) {
                int iZzd = zzd(i);
                long j = iZzd & 1048575;
                switch ((iZzd & 267386880) >>> 20) {
                    case 0:
                        if (!zzc(t, t2, i) || Double.doubleToLongBits(zzin.zze(t, j)) != Double.doubleToLongBits(zzin.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 1:
                        if (!zzc(t, t2, i) || Float.floatToIntBits(zzin.zzd(t, j)) != Float.floatToIntBits(zzin.zzd(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 2:
                        if (!zzc(t, t2, i) || zzin.zzb(t, j) != zzin.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 3:
                        if (!zzc(t, t2, i) || zzin.zzb(t, j) != zzin.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 4:
                        if (!zzc(t, t2, i) || zzin.zza(t, j) != zzin.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 5:
                        if (!zzc(t, t2, i) || zzin.zzb(t, j) != zzin.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 6:
                        if (!zzc(t, t2, i) || zzin.zza(t, j) != zzin.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 7:
                        if (!zzc(t, t2, i) || zzin.zzc(t, j) != zzin.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 8:
                        if (!zzc(t, t2, i) || !zzhr.zza(zzin.zzf(t, j), zzin.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 9:
                        if (!zzc(t, t2, i) || !zzhr.zza(zzin.zzf(t, j), zzin.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 10:
                        if (!zzc(t, t2, i) || !zzhr.zza(zzin.zzf(t, j), zzin.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 11:
                        if (!zzc(t, t2, i) || zzin.zza(t, j) != zzin.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 12:
                        if (!zzc(t, t2, i) || zzin.zza(t, j) != zzin.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 13:
                        if (!zzc(t, t2, i) || zzin.zza(t, j) != zzin.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 14:
                        if (!zzc(t, t2, i) || zzin.zzb(t, j) != zzin.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 15:
                        if (!zzc(t, t2, i) || zzin.zza(t, j) != zzin.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 16:
                        if (!zzc(t, t2, i) || zzin.zzb(t, j) != zzin.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 17:
                        if (!zzc(t, t2, i) || !zzhr.zza(zzin.zzf(t, j), zzin.zzf(t2, j))) {
                            zZza = false;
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
                        zZza = zzhr.zza(zzin.zzf(t, j), zzin.zzf(t2, j));
                        break;
                    case 50:
                        zZza = zzhr.zza(zzin.zzf(t, j), zzin.zzf(t2, j));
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
                        long jZze = zze(i) & 1048575;
                        if (zzin.zza(t, jZze) != zzin.zza(t2, jZze) || !zzhr.zza(zzin.zzf(t, j), zzin.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                }
                if (!zZza) {
                    return false;
                }
                i += 3;
            } else {
                if (!this.zzq.zzb(t).equals(this.zzq.zzb(t2))) {
                    return false;
                }
                if (this.zzh) {
                    return this.zzr.zza(t).equals(this.zzr.zza(t2));
                }
                return true;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzhp
    public final int zza(T t) {
        int i;
        int iZza;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzd = zzd(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzd;
            int iHashCode = 37;
            switch ((iZzd & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iZza = zzfr.zza(Double.doubleToLongBits(zzin.zze(t, j)));
                    i2 = i + iZza;
                    break;
                case 1:
                    i = i2 * 53;
                    iZza = Float.floatToIntBits(zzin.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 2:
                    i = i2 * 53;
                    iZza = zzfr.zza(zzin.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 3:
                    i = i2 * 53;
                    iZza = zzfr.zza(zzin.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 4:
                    i = i2 * 53;
                    iZza = zzin.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 5:
                    i = i2 * 53;
                    iZza = zzfr.zza(zzin.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 6:
                    i = i2 * 53;
                    iZza = zzin.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 7:
                    i = i2 * 53;
                    iZza = zzfr.zza(zzin.zzc(t, j));
                    i2 = i + iZza;
                    break;
                case 8:
                    i = i2 * 53;
                    iZza = ((String) zzin.zzf(t, j)).hashCode();
                    i2 = i + iZza;
                    break;
                case 9:
                    Object objZzf = zzin.zzf(t, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZza = zzin.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 11:
                    i = i2 * 53;
                    iZza = zzin.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 12:
                    i = i2 * 53;
                    iZza = zzin.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 13:
                    i = i2 * 53;
                    iZza = zzin.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 14:
                    i = i2 * 53;
                    iZza = zzfr.zza(zzin.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 15:
                    i = i2 * 53;
                    iZza = zzin.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 16:
                    i = i2 * 53;
                    iZza = zzfr.zza(zzin.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 17:
                    Object objZzf2 = zzin.zzf(t, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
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
                    iZza = zzin.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 50:
                    i = i2 * 53;
                    iZza = zzin.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case DelegateType.OCI_CARD /* 51 */:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzfr.zza(Double.doubleToLongBits(zzb(t, j)));
                        i2 = i + iZza;
                    }
                    break;
                case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = Float.floatToIntBits(zzc(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 53:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzfr.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 54:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzfr.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 55:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 56:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzfr.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 57:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 58:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzfr.zza(zzf(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 59:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = ((String) zzin.zzf(t, j)).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 60:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzin.zzf(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 61:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzin.zzf(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 62:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 63:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 64:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 65:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzfr.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 66:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 67:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzfr.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 68:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzin.zzf(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzq.zzb(t).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzr.zza(t).hashCode() : iHashCode2;
    }

    @Override // com.google.android.gms.internal.measurement.zzhp
    public final void zzb(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzd = zzd(i);
            long j = 1048575 & iZzd;
            int i2 = this.zzc[i];
            switch ((iZzd & 267386880) >>> 20) {
                case 0:
                    if (zza((Object) t2, i)) {
                        zzin.zza(t, j, zzin.zze(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 1:
                    if (zza((Object) t2, i)) {
                        zzin.zza((Object) t, j, zzin.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 2:
                    if (zza((Object) t2, i)) {
                        zzin.zza((Object) t, j, zzin.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 3:
                    if (zza((Object) t2, i)) {
                        zzin.zza((Object) t, j, zzin.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 4:
                    if (zza((Object) t2, i)) {
                        zzin.zza((Object) t, j, zzin.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 5:
                    if (zza((Object) t2, i)) {
                        zzin.zza((Object) t, j, zzin.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 6:
                    if (zza((Object) t2, i)) {
                        zzin.zza((Object) t, j, zzin.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 7:
                    if (zza((Object) t2, i)) {
                        zzin.zza(t, j, zzin.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 8:
                    if (zza((Object) t2, i)) {
                        zzin.zza(t, j, zzin.zzf(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zza((Object) t2, i)) {
                        zzin.zza(t, j, zzin.zzf(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 11:
                    if (zza((Object) t2, i)) {
                        zzin.zza((Object) t, j, zzin.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 12:
                    if (zza((Object) t2, i)) {
                        zzin.zza((Object) t, j, zzin.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 13:
                    if (zza((Object) t2, i)) {
                        zzin.zza((Object) t, j, zzin.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 14:
                    if (zza((Object) t2, i)) {
                        zzin.zza((Object) t, j, zzin.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 15:
                    if (zza((Object) t2, i)) {
                        zzin.zza((Object) t, j, zzin.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 16:
                    if (zza((Object) t2, i)) {
                        zzin.zza((Object) t, j, zzin.zzb(t2, j));
                        zzb((Object) t, i);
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
                    this.zzp.zza(t, t2, j);
                    break;
                case 50:
                    zzhr.zza(this.zzs, t, t2, j);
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
                        zzin.zza(t, j, zzin.zzf(t2, j));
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
                        zzin.zza(t, j, zzin.zzf(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzhr.zza(this.zzq, t, t2);
        if (this.zzh) {
            zzhr.zza(this.zzr, t, t2);
        }
    }

    private final void zza(T t, T t2, int i) {
        long jZzd = zzd(i) & 1048575;
        if (zza((Object) t2, i)) {
            Object objZzf = zzin.zzf(t, jZzd);
            Object objZzf2 = zzin.zzf(t2, jZzd);
            if (objZzf != null && objZzf2 != null) {
                zzin.zza(t, jZzd, zzfr.zza(objZzf, objZzf2));
                zzb((Object) t, i);
            } else if (objZzf2 != null) {
                zzin.zza(t, jZzd, objZzf2);
                zzb((Object) t, i);
            }
        }
    }

    private final void zzb(T t, T t2, int i) {
        int iZzd = zzd(i);
        int i2 = this.zzc[i];
        long j = iZzd & 1048575;
        if (zza(t2, i2, i)) {
            Object objZzf = zzin.zzf(t, j);
            Object objZzf2 = zzin.zzf(t2, j);
            if (objZzf != null && objZzf2 != null) {
                zzin.zza(t, j, zzfr.zza(objZzf, objZzf2));
                zzb(t, i2, i);
            } else if (objZzf2 != null) {
                zzin.zza(t, j, objZzf2);
                zzb(t, i2, i);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:261:0x056d A[PHI: r4
  0x056d: PHI (r4v4 int) = 
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v12 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v1 int)
  (r4v13 int)
  (r4v1 int)
 binds: [B:255:0x0554, B:461:0x09c0, B:458:0x09b6, B:452:0x099a, B:449:0x0988, B:446:0x0978, B:443:0x096a, B:440:0x095c, B:437:0x0951, B:434:0x0947, B:431:0x0939, B:428:0x092b, B:425:0x0917, B:401:0x0826, B:395:0x0808, B:389:0x07ea, B:383:0x07cc, B:377:0x07ae, B:371:0x0790, B:365:0x0772, B:359:0x0754, B:353:0x0736, B:347:0x0719, B:341:0x06fc, B:335:0x06df, B:329:0x06c2, B:322:0x06a2, B:317:0x066e, B:314:0x0661, B:311:0x0651, B:308:0x0641, B:305:0x0631, B:302:0x0625, B:299:0x0619, B:296:0x060d, B:290:0x05ef, B:287:0x05dc, B:284:0x05cb, B:281:0x05bc, B:278:0x05ad, B:276:0x05a7, B:274:0x05a0, B:271:0x0595, B:268:0x0586, B:265:0x0577, B:260:0x056c, B:258:0x055c] A[DONT_GENERATE, DONT_INLINE]] */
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
    @Override // com.google.android.gms.internal.measurement.zzhp
    public final int zzb(T t) {
        int i;
        int i2;
        int i3;
        boolean z;
        int iZzd;
        int iZzb;
        int iZzj;
        int i4;
        int iZzh;
        int iZzi;
        int iZze;
        int iZzg;
        int iZzb2;
        int iZzi2;
        int iZze2;
        int iZzg2;
        int i5 = 267386880;
        int i6 = 1048575;
        int i7 = 0;
        if (this.zzj) {
            Unsafe unsafe = zzb;
            int i8 = 0;
            int i9 = 0;
            while (i8 < this.zzc.length) {
                int iZzd2 = zzd(i8);
                int i10 = (iZzd2 & i5) >>> 20;
                int i11 = i5;
                int i12 = this.zzc[i8];
                long j = iZzd2 & 1048575;
                int i13 = (i10 < zzfj.zza.zza() || i10 > zzfj.zzb.zza()) ? 0 : this.zzc[i8 + 2] & 1048575;
                switch (i10) {
                    case 0:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzb(i12, FolioConstants.AMOUNT_ZERO);
                            i9 += iZzb2;
                        }
                        break;
                    case 1:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzb(i12, 0.0f);
                            i9 += iZzb2;
                        }
                        break;
                    case 2:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzd(i12, zzin.zzb(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 3:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zze(i12, zzin.zzb(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 4:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzf(i12, zzin.zza(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 5:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzg(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 6:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzi(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 7:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzb(i12, true);
                            i9 += iZzb2;
                        }
                        break;
                    case 8:
                        if (zza((Object) t, i8)) {
                            Object objZzf = zzin.zzf(t, j);
                            if (objZzf instanceof zzeg) {
                                iZzb2 = zzev.zzc(i12, (zzeg) objZzf);
                            } else {
                                iZzb2 = zzev.zzb(i12, (String) objZzf);
                            }
                            i9 += iZzb2;
                        }
                        break;
                    case 9:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhr.zza(i12, zzin.zzf(t, j), zza(i8));
                            i9 += iZzb2;
                        }
                        break;
                    case 10:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzc(i12, (zzeg) zzin.zzf(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 11:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzg(i12, zzin.zza(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 12:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzk(i12, zzin.zza(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 13:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzj(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 14:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzh(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 15:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzh(i12, zzin.zza(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 16:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzf(i12, zzin.zzb(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 17:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzev.zzc(i12, (zzgw) zzin.zzf(t, j), zza(i8));
                            i9 += iZzb2;
                        }
                        break;
                    case 18:
                        iZzb2 = zzhr.zzi(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 19:
                        iZzb2 = zzhr.zzh(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 20:
                        iZzb2 = zzhr.zza(i12, (List<Long>) zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 21:
                        iZzb2 = zzhr.zzb(i12, (List<Long>) zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 22:
                        iZzb2 = zzhr.zze(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 23:
                        iZzb2 = zzhr.zzi(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 24:
                        iZzb2 = zzhr.zzh(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                        iZzb2 = zzhr.zzj(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                        iZzb2 = zzhr.zza(i12, zza(t, j));
                        i9 += iZzb2;
                        break;
                    case DelegateType.BOOK_ACTIVITIES /* 27 */:
                        iZzb2 = zzhr.zza(i12, zza(t, j), zza(i8));
                        i9 += iZzb2;
                        break;
                    case DelegateType.HELP_PRIVACY /* 28 */:
                        iZzb2 = zzhr.zzb(i12, zza(t, j));
                        i9 += iZzb2;
                        break;
                    case DelegateType.LOTTIE_VIEW /* 29 */:
                        iZzb2 = zzhr.zzf(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case DelegateType.HEADER_OPTIONS /* 30 */:
                        iZzb2 = zzhr.zzd(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                        iZzb2 = zzhr.zzh(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                        iZzb2 = zzhr.zzi(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case DelegateType.NO_RESERVATION /* 33 */:
                        iZzb2 = zzhr.zzg(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                        iZzb2 = zzhr.zzc(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case DelegateType.DISNEY_PLUS /* 35 */:
                        iZzi2 = zzhr.zzi((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                        iZzi2 = zzhr.zzh((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.HEALTH_FORM /* 37 */:
                        iZzi2 = zzhr.zza((List<Long>) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                        iZzi2 = zzhr.zzb((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                        iZzi2 = zzhr.zze((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case 40:
                        iZzi2 = zzhr.zzi((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                        iZzi2 = zzhr.zzh((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                        iZzi2 = zzhr.zzj((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                        iZzi2 = zzhr.zzf((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                        iZzi2 = zzhr.zzd((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                        iZzi2 = zzhr.zzh((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                        iZzi2 = zzhr.zzi((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                        iZzi2 = zzhr.zzg((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                        iZzi2 = zzhr.zzc((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzev.zze(i12);
                            iZzg2 = zzev.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                        iZzb2 = zzhr.zzb(i12, (List<zzgw>) zza(t, j), zza(i8));
                        i9 += iZzb2;
                        break;
                    case 50:
                        iZzb2 = this.zzs.zza(i12, zzin.zzf(t, j), zzb(i8));
                        i9 += iZzb2;
                        break;
                    case DelegateType.OCI_CARD /* 51 */:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzb(i12, FolioConstants.AMOUNT_ZERO);
                            i9 += iZzb2;
                        }
                        break;
                    case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzb(i12, 0.0f);
                            i9 += iZzb2;
                        }
                        break;
                    case 53:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzd(i12, zze(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 54:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zze(i12, zze(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 55:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzf(i12, zzd(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 56:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzg(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 57:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzi(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 58:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzb(i12, true);
                            i9 += iZzb2;
                        }
                        break;
                    case 59:
                        if (zza(t, i12, i8)) {
                            Object objZzf2 = zzin.zzf(t, j);
                            if (objZzf2 instanceof zzeg) {
                                iZzb2 = zzev.zzc(i12, (zzeg) objZzf2);
                            } else {
                                iZzb2 = zzev.zzb(i12, (String) objZzf2);
                            }
                            i9 += iZzb2;
                        }
                        break;
                    case 60:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhr.zza(i12, zzin.zzf(t, j), zza(i8));
                            i9 += iZzb2;
                        }
                        break;
                    case 61:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzc(i12, (zzeg) zzin.zzf(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 62:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzg(i12, zzd(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 63:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzk(i12, zzd(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 64:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzj(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 65:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzh(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 66:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzh(i12, zzd(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 67:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzf(i12, zze(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 68:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzev.zzc(i12, (zzgw) zzin.zzf(t, j), zza(i8));
                            i9 += iZzb2;
                        }
                        break;
                }
                i8 += 3;
                i5 = i11;
            }
            return i9 + zza((zzih) this.zzq, (Object) t);
        }
        Unsafe unsafe2 = zzb;
        int i14 = 1048575;
        int i15 = 0;
        int iZzb3 = 0;
        int i16 = 0;
        while (i15 < this.zzc.length) {
            int iZzd3 = zzd(i15);
            int[] iArr = this.zzc;
            int i17 = iArr[i15];
            int i18 = i6;
            int i19 = (iZzd3 & 267386880) >>> 20;
            if (i19 <= 17) {
                i = iArr[i15 + 2];
                int i20 = i & i18;
                i2 = 1 << (i >>> 20);
                if (i20 != i14) {
                    i16 = unsafe2.getInt(t, i20);
                    i14 = i20;
                }
            } else {
                i = (!this.zzk || i19 < zzfj.zza.zza() || i19 > zzfj.zzb.zza()) ? 0 : this.zzc[i15 + 2] & i18;
                i2 = 0;
            }
            long j2 = iZzd3 & i18;
            switch (i19) {
                case 0:
                    i3 = 0;
                    z = false;
                    if ((i16 & i2) != 0) {
                        iZzb3 += zzev.zzb(i17, FolioConstants.AMOUNT_ZERO);
                    }
                    break;
                case 1:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        z = false;
                        iZzb3 += zzev.zzb(i17, 0.0f);
                    } else {
                        z = false;
                    }
                    break;
                case 2:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzev.zzd(i17, unsafe2.getLong(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 3:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzev.zze(i17, unsafe2.getLong(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 4:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzev.zzf(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 5:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzev.zzg(i17, 0L);
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 6:
                    if ((i16 & i2) != 0) {
                        i3 = 0;
                        iZzd = zzev.zzi(i17, 0);
                        iZzb3 += iZzd;
                    } else {
                        i3 = 0;
                    }
                    z = false;
                    break;
                case 7:
                    if ((i16 & i2) != 0) {
                        iZzb = zzev.zzb(i17, true);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 8:
                    if ((i16 & i2) != 0) {
                        Object object = unsafe2.getObject(t, j2);
                        if (object instanceof zzeg) {
                            iZzb = zzev.zzc(i17, (zzeg) object);
                        } else {
                            iZzb = zzev.zzb(i17, (String) object);
                        }
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 9:
                    if ((i16 & i2) != 0) {
                        iZzb = zzhr.zza(i17, unsafe2.getObject(t, j2), zza(i15));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 10:
                    if ((i16 & i2) != 0) {
                        iZzb = zzev.zzc(i17, (zzeg) unsafe2.getObject(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 11:
                    if ((i16 & i2) != 0) {
                        iZzb = zzev.zzg(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 12:
                    if ((i16 & i2) != 0) {
                        iZzb = zzev.zzk(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 13:
                    if ((i16 & i2) != 0) {
                        iZzj = zzev.zzj(i17, 0);
                        iZzb3 += iZzj;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 14:
                    if ((i16 & i2) != 0) {
                        iZzb = zzev.zzh(i17, 0L);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 15:
                    if ((i16 & i2) != 0) {
                        iZzb = zzev.zzh(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 16:
                    if ((i16 & i2) != 0) {
                        iZzb = zzev.zzf(i17, unsafe2.getLong(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 17:
                    if ((i16 & i2) != 0) {
                        iZzb = zzev.zzc(i17, (zzgw) unsafe2.getObject(t, j2), zza(i15));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 18:
                    iZzb = zzhr.zzi(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 19:
                    i4 = 0;
                    iZzh = zzhr.zzh(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 20:
                    i4 = 0;
                    iZzh = zzhr.zza(i17, (List<Long>) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 21:
                    i4 = 0;
                    iZzh = zzhr.zzb(i17, (List<Long>) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 22:
                    i4 = 0;
                    iZzh = zzhr.zze(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 23:
                    i4 = 0;
                    iZzh = zzhr.zzi(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 24:
                    i4 = 0;
                    iZzh = zzhr.zzh(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                    i4 = 0;
                    iZzh = zzhr.zzj(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                    iZzb = zzhr.zza(i17, (List<?>) unsafe2.getObject(t, j2));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.BOOK_ACTIVITIES /* 27 */:
                    iZzb = zzhr.zza(i17, (List<?>) unsafe2.getObject(t, j2), zza(i15));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.HELP_PRIVACY /* 28 */:
                    iZzb = zzhr.zzb(i17, (List) unsafe2.getObject(t, j2));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.LOTTIE_VIEW /* 29 */:
                    iZzb = zzhr.zzf(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.HEADER_OPTIONS /* 30 */:
                    i4 = 0;
                    iZzh = zzhr.zzd(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                    i4 = 0;
                    iZzh = zzhr.zzh(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                    i4 = 0;
                    iZzh = zzhr.zzi(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.NO_RESERVATION /* 33 */:
                    i4 = 0;
                    iZzh = zzhr.zzg(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                    i4 = 0;
                    iZzh = zzhr.zzc(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case DelegateType.DISNEY_PLUS /* 35 */:
                    iZzi = zzhr.zzi((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                    iZzi = zzhr.zzh((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.HEALTH_FORM /* 37 */:
                    iZzi = zzhr.zza((List<Long>) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                    iZzi = zzhr.zzb((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                    iZzi = zzhr.zze((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 40:
                    iZzi = zzhr.zzi((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                    iZzi = zzhr.zzh((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                    iZzi = zzhr.zzj((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                    iZzi = zzhr.zzf((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                    iZzi = zzhr.zzd((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                    iZzi = zzhr.zzh((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                    iZzi = zzhr.zzi((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                    iZzi = zzhr.zzg((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                    iZzi = zzhr.zzc((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzev.zze(i17);
                        iZzg = zzev.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                    iZzb = zzhr.zzb(i17, (List<zzgw>) unsafe2.getObject(t, j2), zza(i15));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 50:
                    iZzb = this.zzs.zza(i17, unsafe2.getObject(t, j2), zzb(i15));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.OCI_CARD /* 51 */:
                    if (zza(t, i17, i15)) {
                        iZzb = zzev.zzb(i17, FolioConstants.AMOUNT_ZERO);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                    if (zza(t, i17, i15)) {
                        iZzj = zzev.zzb(i17, 0.0f);
                        iZzb3 += iZzj;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 53:
                    if (zza(t, i17, i15)) {
                        iZzb = zzev.zzd(i17, zze(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 54:
                    if (zza(t, i17, i15)) {
                        iZzb = zzev.zze(i17, zze(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 55:
                    if (zza(t, i17, i15)) {
                        iZzb = zzev.zzf(i17, zzd(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 56:
                    if (zza(t, i17, i15)) {
                        iZzb = zzev.zzg(i17, 0L);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 57:
                    if (zza(t, i17, i15)) {
                        iZzj = zzev.zzi(i17, 0);
                        iZzb3 += iZzj;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 58:
                    if (zza(t, i17, i15)) {
                        iZzb = zzev.zzb(i17, true);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 59:
                    if (zza(t, i17, i15)) {
                        Object object2 = unsafe2.getObject(t, j2);
                        if (object2 instanceof zzeg) {
                            iZzb = zzev.zzc(i17, (zzeg) object2);
                        } else {
                            iZzb = zzev.zzb(i17, (String) object2);
                        }
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 60:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhr.zza(i17, unsafe2.getObject(t, j2), zza(i15));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 61:
                    if (zza(t, i17, i15)) {
                        iZzb = zzev.zzc(i17, (zzeg) unsafe2.getObject(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 62:
                    if (zza(t, i17, i15)) {
                        iZzb = zzev.zzg(i17, zzd(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 63:
                    if (zza(t, i17, i15)) {
                        iZzb = zzev.zzk(i17, zzd(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 64:
                    if (zza(t, i17, i15)) {
                        iZzj = zzev.zzj(i17, 0);
                        iZzb3 += iZzj;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 65:
                    if (zza(t, i17, i15)) {
                        iZzb = zzev.zzh(i17, 0L);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 66:
                    if (zza(t, i17, i15)) {
                        iZzb = zzev.zzh(i17, zzd(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 67:
                    if (zza(t, i17, i15)) {
                        iZzb = zzev.zzf(i17, zze(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 68:
                    if (zza(t, i17, i15)) {
                        iZzb = zzev.zzc(i17, (zzgw) unsafe2.getObject(t, j2), zza(i15));
                        iZzb3 += iZzb;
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
        int iZza = i7;
        int iZza2 = iZzb3 + zza((zzih) this.zzq, (Object) t);
        if (!this.zzh) {
            return iZza2;
        }
        zzfe<T> zzfeVarZza = this.zzr.zza(t);
        for (int i21 = iZza; i21 < zzfeVarZza.zza.zzc(); i21++) {
            Map.Entry entryZzb = zzfeVarZza.zza.zzb(i21);
            iZza += zzfe.zza((zzfg<?>) entryZzb.getKey(), entryZzb.getValue());
        }
        for (Map.Entry entry : zzfeVarZza.zza.zzd()) {
            iZza += zzfe.zza((zzfg<?>) entry.getKey(), entry.getValue());
        }
        return iZza2 + iZza;
    }

    private static <UT, UB> int zza(zzih<UT, UB> zzihVar, T t) {
        return zzihVar.zzf(zzihVar.zzb(t));
    }

    private static List<?> zza(Object obj, long j) {
        return (List) zzin.zzf(obj, j);
    }

    /* JADX WARN: Code duplicated, block: B:178:0x054a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.measurement.zzhp
    public final void zza(T t, zzja zzjaVar) throws IOException {
        Iterator itZzd;
        Map.Entry<?, ?> entry;
        Iterator itZze;
        Map.Entry<?, ?> entry2;
        if (zzjaVar.zza() == zzfo.zzf.zzk) {
            zza(this.zzq, t, zzjaVar);
            if (this.zzh) {
                zzfe<T> zzfeVarZza = this.zzr.zza(t);
                if (zzfeVarZza.zza.isEmpty()) {
                    itZze = null;
                    entry2 = null;
                } else {
                    itZze = zzfeVarZza.zze();
                    entry2 = (Map.Entry) itZze.next();
                }
            } else {
                itZze = null;
                entry2 = null;
            }
            for (int length = this.zzc.length - 3; length >= 0; length -= 3) {
                int iZzd = zzd(length);
                int i = this.zzc[length];
                while (entry2 != null && this.zzr.zza(entry2) > i) {
                    this.zzr.zza(zzjaVar, entry2);
                    entry2 = itZze.hasNext() ? (Map.Entry) itZze.next() : null;
                }
                switch ((iZzd & 267386880) >>> 20) {
                    case 0:
                        if (zza((Object) t, length)) {
                            zzjaVar.zza(i, zzin.zze(t, iZzd & 1048575));
                        }
                        break;
                    case 1:
                        if (zza((Object) t, length)) {
                            zzjaVar.zza(i, zzin.zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 2:
                        if (zza((Object) t, length)) {
                            zzjaVar.zza(i, zzin.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 3:
                        if (zza((Object) t, length)) {
                            zzjaVar.zzc(i, zzin.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 4:
                        if (zza((Object) t, length)) {
                            zzjaVar.zzc(i, zzin.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 5:
                        if (zza((Object) t, length)) {
                            zzjaVar.zzd(i, zzin.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 6:
                        if (zza((Object) t, length)) {
                            zzjaVar.zzd(i, zzin.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 7:
                        if (zza((Object) t, length)) {
                            zzjaVar.zza(i, zzin.zzc(t, iZzd & 1048575));
                        }
                        break;
                    case 8:
                        if (zza((Object) t, length)) {
                            zza(i, zzin.zzf(t, iZzd & 1048575), zzjaVar);
                        }
                        break;
                    case 9:
                        if (zza((Object) t, length)) {
                            zzjaVar.zza(i, zzin.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                    case 10:
                        if (zza((Object) t, length)) {
                            zzjaVar.zza(i, (zzeg) zzin.zzf(t, iZzd & 1048575));
                        }
                        break;
                    case 11:
                        if (zza((Object) t, length)) {
                            zzjaVar.zze(i, zzin.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 12:
                        if (zza((Object) t, length)) {
                            zzjaVar.zzb(i, zzin.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 13:
                        if (zza((Object) t, length)) {
                            zzjaVar.zza(i, zzin.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 14:
                        if (zza((Object) t, length)) {
                            zzjaVar.zzb(i, zzin.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 15:
                        if (zza((Object) t, length)) {
                            zzjaVar.zzf(i, zzin.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 16:
                        if (zza((Object) t, length)) {
                            zzjaVar.zze(i, zzin.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 17:
                        if (zza((Object) t, length)) {
                            zzjaVar.zzb(i, zzin.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                    case 18:
                        zzhr.zza(this.zzc[length], (List<Double>) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case 19:
                        zzhr.zzb(this.zzc[length], (List<Float>) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case 20:
                        zzhr.zzc(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case 21:
                        zzhr.zzd(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case 22:
                        zzhr.zzh(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case 23:
                        zzhr.zzf(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case 24:
                        zzhr.zzk(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                        zzhr.zzn(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                        zzhr.zza(this.zzc[length], (List<String>) zzin.zzf(t, iZzd & 1048575), zzjaVar);
                        break;
                    case DelegateType.BOOK_ACTIVITIES /* 27 */:
                        zzhr.zza(this.zzc[length], (List<?>) zzin.zzf(t, iZzd & 1048575), zzjaVar, zza(length));
                        break;
                    case DelegateType.HELP_PRIVACY /* 28 */:
                        zzhr.zzb(this.zzc[length], (List<zzeg>) zzin.zzf(t, iZzd & 1048575), zzjaVar);
                        break;
                    case DelegateType.LOTTIE_VIEW /* 29 */:
                        zzhr.zzi(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.HEADER_OPTIONS /* 30 */:
                        zzhr.zzm(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                        zzhr.zzl(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                        zzhr.zzg(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.NO_RESERVATION /* 33 */:
                        zzhr.zzj(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                        zzhr.zze(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.DISNEY_PLUS /* 35 */:
                        zzhr.zza(this.zzc[length], (List<Double>) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                        zzhr.zzb(this.zzc[length], (List<Float>) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.HEALTH_FORM /* 37 */:
                        zzhr.zzc(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                        zzhr.zzd(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                        zzhr.zzh(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case 40:
                        zzhr.zzf(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                        zzhr.zzk(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                        zzhr.zzn(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                        zzhr.zzi(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                        zzhr.zzm(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                        zzhr.zzl(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                        zzhr.zzg(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                        zzhr.zzj(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                        zzhr.zze(this.zzc[length], (List) zzin.zzf(t, iZzd & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                        zzhr.zzb(this.zzc[length], (List<?>) zzin.zzf(t, iZzd & 1048575), zzjaVar, zza(length));
                        break;
                    case 50:
                        zza(zzjaVar, i, zzin.zzf(t, iZzd & 1048575), length);
                        break;
                    case DelegateType.OCI_CARD /* 51 */:
                        if (zza(t, i, length)) {
                            zzjaVar.zza(i, zzb(t, iZzd & 1048575));
                        }
                        break;
                    case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                        if (zza(t, i, length)) {
                            zzjaVar.zza(i, zzc(t, iZzd & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i, length)) {
                            zzjaVar.zza(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i, length)) {
                            zzjaVar.zzc(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i, length)) {
                            zzjaVar.zzc(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i, length)) {
                            zzjaVar.zzd(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i, length)) {
                            zzjaVar.zzd(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i, length)) {
                            zzjaVar.zza(i, zzf(t, iZzd & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i, length)) {
                            zza(i, zzin.zzf(t, iZzd & 1048575), zzjaVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i, length)) {
                            zzjaVar.zza(i, zzin.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                    case 61:
                        if (zza(t, i, length)) {
                            zzjaVar.zza(i, (zzeg) zzin.zzf(t, iZzd & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i, length)) {
                            zzjaVar.zze(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i, length)) {
                            zzjaVar.zzb(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i, length)) {
                            zzjaVar.zza(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i, length)) {
                            zzjaVar.zzb(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i, length)) {
                            zzjaVar.zzf(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 67:
                        if (zza(t, i, length)) {
                            zzjaVar.zze(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i, length)) {
                            zzjaVar.zzb(i, zzin.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                this.zzr.zza(zzjaVar, entry2);
                entry2 = itZze.hasNext() ? (Map.Entry) itZze.next() : null;
            }
            return;
        }
        if (this.zzj) {
            if (this.zzh) {
                zzfe<T> zzfeVarZza2 = this.zzr.zza(t);
                if (zzfeVarZza2.zza.isEmpty()) {
                    itZzd = null;
                    entry = null;
                } else {
                    itZzd = zzfeVarZza2.zzd();
                    entry = (Map.Entry) itZzd.next();
                }
            } else {
                itZzd = null;
                entry = null;
            }
            int length2 = this.zzc.length;
            for (int i2 = 0; i2 < length2; i2 += 3) {
                int iZzd2 = zzd(i2);
                int i3 = this.zzc[i2];
                while (entry != null && this.zzr.zza(entry) <= i3) {
                    this.zzr.zza(zzjaVar, entry);
                    entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
                }
                switch ((iZzd2 & 267386880) >>> 20) {
                    case 0:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zza(i3, zzin.zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 1:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zza(i3, zzin.zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 2:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zza(i3, zzin.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 3:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zzc(i3, zzin.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 4:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zzc(i3, zzin.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 5:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zzd(i3, zzin.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 6:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zzd(i3, zzin.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 7:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zza(i3, zzin.zzc(t, iZzd2 & 1048575));
                        }
                        break;
                    case 8:
                        if (zza((Object) t, i2)) {
                            zza(i3, zzin.zzf(t, iZzd2 & 1048575), zzjaVar);
                        }
                        break;
                    case 9:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zza(i3, zzin.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                    case 10:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zza(i3, (zzeg) zzin.zzf(t, iZzd2 & 1048575));
                        }
                        break;
                    case 11:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zze(i3, zzin.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 12:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zzb(i3, zzin.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 13:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zza(i3, zzin.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 14:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zzb(i3, zzin.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 15:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zzf(i3, zzin.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 16:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zze(i3, zzin.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 17:
                        if (zza((Object) t, i2)) {
                            zzjaVar.zzb(i3, zzin.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                    case 18:
                        zzhr.zza(this.zzc[i2], (List<Double>) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case 19:
                        zzhr.zzb(this.zzc[i2], (List<Float>) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case 20:
                        zzhr.zzc(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case 21:
                        zzhr.zzd(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case 22:
                        zzhr.zzh(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case 23:
                        zzhr.zzf(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case 24:
                        zzhr.zzk(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                        zzhr.zzn(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                        zzhr.zza(this.zzc[i2], (List<String>) zzin.zzf(t, iZzd2 & 1048575), zzjaVar);
                        break;
                    case DelegateType.BOOK_ACTIVITIES /* 27 */:
                        zzhr.zza(this.zzc[i2], (List<?>) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, zza(i2));
                        break;
                    case DelegateType.HELP_PRIVACY /* 28 */:
                        zzhr.zzb(this.zzc[i2], (List<zzeg>) zzin.zzf(t, iZzd2 & 1048575), zzjaVar);
                        break;
                    case DelegateType.LOTTIE_VIEW /* 29 */:
                        zzhr.zzi(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.HEADER_OPTIONS /* 30 */:
                        zzhr.zzm(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                        zzhr.zzl(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                        zzhr.zzg(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.NO_RESERVATION /* 33 */:
                        zzhr.zzj(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                        zzhr.zze(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, false);
                        break;
                    case DelegateType.DISNEY_PLUS /* 35 */:
                        zzhr.zza(this.zzc[i2], (List<Double>) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                        zzhr.zzb(this.zzc[i2], (List<Float>) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.HEALTH_FORM /* 37 */:
                        zzhr.zzc(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                        zzhr.zzd(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                        zzhr.zzh(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case 40:
                        zzhr.zzf(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                        zzhr.zzk(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                        zzhr.zzn(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                        zzhr.zzi(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                        zzhr.zzm(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                        zzhr.zzl(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                        zzhr.zzg(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                        zzhr.zzj(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                        zzhr.zze(this.zzc[i2], (List) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, true);
                        break;
                    case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                        zzhr.zzb(this.zzc[i2], (List<?>) zzin.zzf(t, iZzd2 & 1048575), zzjaVar, zza(i2));
                        break;
                    case 50:
                        zza(zzjaVar, i3, zzin.zzf(t, iZzd2 & 1048575), i2);
                        break;
                    case DelegateType.OCI_CARD /* 51 */:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zza(i3, zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zza(i3, zzc(t, iZzd2 & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zza(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zzc(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zzc(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zzd(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zzd(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zza(i3, zzf(t, iZzd2 & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i3, i2)) {
                            zza(i3, zzin.zzf(t, iZzd2 & 1048575), zzjaVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zza(i3, zzin.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                    case 61:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zza(i3, (zzeg) zzin.zzf(t, iZzd2 & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zze(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zzb(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zza(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zzb(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zzf(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 67:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zze(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i3, i2)) {
                            zzjaVar.zzb(i3, zzin.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                }
            }
            while (entry != null) {
                this.zzr.zza(zzjaVar, entry);
                entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
            }
            zza(this.zzq, t, zzjaVar);
            return;
        }
        zzb((Object) t, zzjaVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    private final void zzb(T t, zzja zzjaVar) throws IOException {
        Iterator itZzd;
        Map.Entry<?, ?> entry;
        int i;
        if (this.zzh) {
            zzfe<T> zzfeVarZza = this.zzr.zza(t);
            if (zzfeVarZza.zza.isEmpty()) {
                itZzd = null;
                entry = null;
            } else {
                itZzd = zzfeVarZza.zzd();
                entry = (Map.Entry) itZzd.next();
            }
        } else {
            itZzd = null;
            entry = null;
        }
        int length = this.zzc.length;
        Unsafe unsafe = zzb;
        int i2 = 1048575;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iZzd = zzd(i4);
            int[] iArr = this.zzc;
            int i5 = iArr[i4];
            int i6 = (iZzd & 267386880) >>> 20;
            if (this.zzj || i6 > 17) {
                i = 0;
            } else {
                int i7 = iArr[i4 + 2];
                int i8 = i7 & 1048575;
                if (i8 != i2) {
                    i3 = unsafe.getInt(t, i8);
                    i2 = i8;
                }
                i = 1 << (i7 >>> 20);
            }
            while (entry != null && this.zzr.zza(entry) <= i5) {
                this.zzr.zza(zzjaVar, entry);
                entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
            }
            long j = iZzd & 1048575;
            switch (i6) {
                case 0:
                    if ((i3 & i) != 0) {
                        zzjaVar.zza(i5, zzin.zze(t, j));
                        continue;
                    }
                    break;
                case 1:
                    if ((i3 & i) != 0) {
                        zzjaVar.zza(i5, zzin.zzd(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 2:
                    if ((i3 & i) != 0) {
                        zzjaVar.zza(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    if ((i3 & i) != 0) {
                        zzjaVar.zzc(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if ((i3 & i) != 0) {
                        zzjaVar.zzc(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    if ((i3 & i) != 0) {
                        zzjaVar.zzd(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    if ((i3 & i) != 0) {
                        zzjaVar.zzd(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 7:
                    if ((i3 & i) != 0) {
                        zzjaVar.zza(i5, zzin.zzc(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    if ((i3 & i) != 0) {
                        zza(i5, unsafe.getObject(t, j), zzjaVar);
                    } else {
                        continue;
                    }
                    break;
                case 9:
                    if ((i3 & i) != 0) {
                        zzjaVar.zza(i5, unsafe.getObject(t, j), zza(i4));
                    } else {
                        continue;
                    }
                    break;
                case 10:
                    if ((i3 & i) != 0) {
                        zzjaVar.zza(i5, (zzeg) unsafe.getObject(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 11:
                    if ((i3 & i) != 0) {
                        zzjaVar.zze(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    if ((i3 & i) != 0) {
                        zzjaVar.zzb(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    if ((i3 & i) != 0) {
                        zzjaVar.zza(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    if ((i3 & i) != 0) {
                        zzjaVar.zzb(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 15:
                    if ((i3 & i) != 0) {
                        zzjaVar.zzf(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    if ((i3 & i) != 0) {
                        zzjaVar.zze(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    if ((i3 & i) != 0) {
                        zzjaVar.zzb(i5, unsafe.getObject(t, j), zza(i4));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    zzhr.zza(this.zzc[i4], (List<Double>) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case 19:
                    zzhr.zzb(this.zzc[i4], (List<Float>) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case 20:
                    zzhr.zzc(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case 21:
                    zzhr.zzd(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case 22:
                    zzhr.zzh(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case 23:
                    zzhr.zzf(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case 24:
                    zzhr.zzk(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                    zzhr.zzn(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                    zzhr.zza(this.zzc[i4], (List<String>) unsafe.getObject(t, j), zzjaVar);
                    break;
                case DelegateType.BOOK_ACTIVITIES /* 27 */:
                    zzhr.zza(this.zzc[i4], (List<?>) unsafe.getObject(t, j), zzjaVar, zza(i4));
                    break;
                case DelegateType.HELP_PRIVACY /* 28 */:
                    zzhr.zzb(this.zzc[i4], (List<zzeg>) unsafe.getObject(t, j), zzjaVar);
                    break;
                case DelegateType.LOTTIE_VIEW /* 29 */:
                    zzhr.zzi(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case DelegateType.HEADER_OPTIONS /* 30 */:
                    zzhr.zzm(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                    zzhr.zzl(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                    zzhr.zzg(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case DelegateType.NO_RESERVATION /* 33 */:
                    zzhr.zzj(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                    zzhr.zze(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, false);
                    continue;
                    break;
                case DelegateType.DISNEY_PLUS /* 35 */:
                    zzhr.zza(this.zzc[i4], (List<Double>) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                    zzhr.zzb(this.zzc[i4], (List<Float>) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case DelegateType.HEALTH_FORM /* 37 */:
                    zzhr.zzc(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                    zzhr.zzd(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                    zzhr.zzh(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case 40:
                    zzhr.zzf(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                    zzhr.zzk(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                    zzhr.zzn(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                    zzhr.zzi(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                    zzhr.zzm(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                    zzhr.zzl(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                    zzhr.zzg(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                    zzhr.zzj(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                    zzhr.zze(this.zzc[i4], (List) unsafe.getObject(t, j), zzjaVar, true);
                    break;
                case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                    zzhr.zzb(this.zzc[i4], (List<?>) unsafe.getObject(t, j), zzjaVar, zza(i4));
                    break;
                case 50:
                    zza(zzjaVar, i5, unsafe.getObject(t, j), i4);
                    break;
                case DelegateType.OCI_CARD /* 51 */:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zza(i5, zzb(t, j));
                    }
                    break;
                case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zza(i5, zzc(t, j));
                    }
                    break;
                case 53:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zza(i5, zze(t, j));
                    }
                    break;
                case 54:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zzc(i5, zze(t, j));
                    }
                    break;
                case 55:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zzc(i5, zzd(t, j));
                    }
                    break;
                case 56:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zzd(i5, zze(t, j));
                    }
                    break;
                case 57:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zzd(i5, zzd(t, j));
                    }
                    break;
                case 58:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zza(i5, zzf(t, j));
                    }
                    break;
                case 59:
                    if (zza(t, i5, i4)) {
                        zza(i5, unsafe.getObject(t, j), zzjaVar);
                    }
                    break;
                case 60:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zza(i5, unsafe.getObject(t, j), zza(i4));
                    }
                    break;
                case 61:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zza(i5, (zzeg) unsafe.getObject(t, j));
                    }
                    break;
                case 62:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zze(i5, zzd(t, j));
                    }
                    break;
                case 63:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zzb(i5, zzd(t, j));
                    }
                    break;
                case 64:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zza(i5, zzd(t, j));
                    }
                    break;
                case 65:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zzb(i5, zze(t, j));
                    }
                    break;
                case 66:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zzf(i5, zzd(t, j));
                    }
                    break;
                case 67:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zze(i5, zze(t, j));
                    }
                    break;
                case 68:
                    if (zza(t, i5, i4)) {
                        zzjaVar.zzb(i5, unsafe.getObject(t, j), zza(i4));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.zzr.zza(zzjaVar, entry);
            entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
        }
        zza(this.zzq, t, zzjaVar);
    }

    private final <K, V> void zza(zzja zzjaVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzjaVar.zza(i, this.zzs.zzb(zzb(i2)), this.zzs.zzc(obj));
        }
    }

    private static <UT, UB> void zza(zzih<UT, UB> zzihVar, T t, zzja zzjaVar) throws IOException {
        zzihVar.zza(zzihVar.zzb(t), zzjaVar);
    }

    /* JADX WARN: Code duplicated, block: B:165:0x05d0 A[LOOP:5: B:163:0x05cc->B:165:0x05d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:167:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:356:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.internal.measurement.zzhp
    public final void zza(T t, zzhm zzhmVar, zzfb zzfbVar) throws IOException {
        int i;
        zzfbVar.getClass();
        zzih<?, ?> zzihVar = this.zzq;
        zzfd<?> zzfdVar = this.zzr;
        zzfe zzfeVarZzb = null;
        Object objZza = null;
        while (true) {
            try {
                int iZza = zzhmVar.zza();
                int iZzg = zzg(iZza);
                if (iZzg >= 0) {
                    int iZzd = zzd(iZzg);
                    switch ((267386880 & iZzd) >>> 20) {
                        case 0:
                            zzin.zza(t, iZzd & 1048575, zzhmVar.zzd());
                            zzb((Object) t, iZzg);
                            continue;
                        case 1:
                            zzin.zza((Object) t, iZzd & 1048575, zzhmVar.zze());
                            zzb((Object) t, iZzg);
                            continue;
                        case 2:
                            zzin.zza((Object) t, iZzd & 1048575, zzhmVar.zzg());
                            zzb((Object) t, iZzg);
                            continue;
                        case 3:
                            zzin.zza((Object) t, iZzd & 1048575, zzhmVar.zzf());
                            zzb((Object) t, iZzg);
                            continue;
                        case 4:
                            zzin.zza((Object) t, iZzd & 1048575, zzhmVar.zzh());
                            zzb((Object) t, iZzg);
                            continue;
                        case 5:
                            zzin.zza((Object) t, iZzd & 1048575, zzhmVar.zzi());
                            zzb((Object) t, iZzg);
                            continue;
                        case 6:
                            zzin.zza((Object) t, iZzd & 1048575, zzhmVar.zzj());
                            zzb((Object) t, iZzg);
                            continue;
                        case 7:
                            zzin.zza(t, iZzd & 1048575, zzhmVar.zzk());
                            zzb((Object) t, iZzg);
                            continue;
                        case 8:
                            zza(t, iZzd, zzhmVar);
                            zzb((Object) t, iZzg);
                            continue;
                        case 9:
                            if (zza((Object) t, iZzg)) {
                                long j = iZzd & 1048575;
                                zzin.zza(t, j, zzfr.zza(zzin.zzf(t, j), zzhmVar.zza(zza(iZzg), zzfbVar)));
                            } else {
                                zzin.zza(t, iZzd & 1048575, zzhmVar.zza(zza(iZzg), zzfbVar));
                                zzb((Object) t, iZzg);
                                continue;
                            }
                            break;
                        case 10:
                            zzin.zza(t, iZzd & 1048575, zzhmVar.zzn());
                            zzb((Object) t, iZzg);
                            continue;
                        case 11:
                            zzin.zza((Object) t, iZzd & 1048575, zzhmVar.zzo());
                            zzb((Object) t, iZzg);
                            continue;
                        case 12:
                            int iZzp = zzhmVar.zzp();
                            zzfs zzfsVarZzc = zzc(iZzg);
                            if (zzfsVarZzc == null || zzfsVarZzc.zza(iZzp)) {
                                zzin.zza((Object) t, iZzd & 1048575, iZzp);
                                zzb((Object) t, iZzg);
                                continue;
                            } else {
                                objZza = zzhr.zza(iZza, iZzp, objZza, (zzih<UT, Object>) zzihVar);
                            }
                            break;
                        case 13:
                            zzin.zza((Object) t, iZzd & 1048575, zzhmVar.zzq());
                            zzb((Object) t, iZzg);
                            continue;
                        case 14:
                            zzin.zza((Object) t, iZzd & 1048575, zzhmVar.zzr());
                            zzb((Object) t, iZzg);
                            continue;
                        case 15:
                            zzin.zza((Object) t, iZzd & 1048575, zzhmVar.zzs());
                            zzb((Object) t, iZzg);
                            continue;
                        case 16:
                            zzin.zza((Object) t, iZzd & 1048575, zzhmVar.zzt());
                            zzb((Object) t, iZzg);
                            continue;
                        case 17:
                            if (zza((Object) t, iZzg)) {
                                long j2 = iZzd & 1048575;
                                zzin.zza(t, j2, zzfr.zza(zzin.zzf(t, j2), zzhmVar.zzb(zza(iZzg), zzfbVar)));
                            } else {
                                zzin.zza(t, iZzd & 1048575, zzhmVar.zzb(zza(iZzg), zzfbVar));
                                zzb((Object) t, iZzg);
                                continue;
                            }
                            break;
                        case 18:
                            zzhmVar.zza(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 19:
                            zzhmVar.zzb(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 20:
                            zzhmVar.zzd(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 21:
                            zzhmVar.zzc(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 22:
                            zzhmVar.zze(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 23:
                            zzhmVar.zzf(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 24:
                            zzhmVar.zzg(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
                            zzhmVar.zzh(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                            if (zzf(iZzd)) {
                                zzhmVar.zzj(this.zzp.zza(t, iZzd & 1048575));
                            } else {
                                zzhmVar.zzi(this.zzp.zza(t, iZzd & 1048575));
                                continue;
                            }
                            break;
                        case DelegateType.BOOK_ACTIVITIES /* 27 */:
                            zzhmVar.zza(this.zzp.zza(t, iZzd & 1048575), zza(iZzg), zzfbVar);
                            continue;
                        case DelegateType.HELP_PRIVACY /* 28 */:
                            zzhmVar.zzk(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.LOTTIE_VIEW /* 29 */:
                            zzhmVar.zzl(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.HEADER_OPTIONS /* 30 */:
                            List<Integer> listZza = this.zzp.zza(t, iZzd & 1048575);
                            zzhmVar.zzm(listZza);
                            objZza = zzhr.zza(iZza, listZza, zzc(iZzg), objZza, zzihVar);
                            continue;
                        case DelegateType.CONNECT_TO_NETWORK /* 31 */:
                            zzhmVar.zzn(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.KEEP_UP_TO_DATE /* 32 */:
                            zzhmVar.zzo(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.NO_RESERVATION /* 33 */:
                            zzhmVar.zzp(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
                            zzhmVar.zzq(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.DISNEY_PLUS /* 35 */:
                            zzhmVar.zza(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                            zzhmVar.zzb(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.HEALTH_FORM /* 37 */:
                            zzhmVar.zzd(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                            zzhmVar.zzc(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
                            zzhmVar.zze(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 40:
                            zzhmVar.zzf(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
                            zzhmVar.zzg(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                            zzhmVar.zzh(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                            zzhmVar.zzl(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                            List<Integer> listZza2 = this.zzp.zza(t, iZzd & 1048575);
                            zzhmVar.zzm(listZza2);
                            objZza = zzhr.zza(iZza, listZza2, zzc(iZzg), objZza, zzihVar);
                            continue;
                        case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                            zzhmVar.zzn(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                            zzhmVar.zzo(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                            zzhmVar.zzp(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                            zzhmVar.zzq(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                            zzhmVar.zzb(this.zzp.zza(t, iZzd & 1048575), zza(iZzg), zzfbVar);
                            continue;
                        case 50:
                            Object objZzb = zzb(iZzg);
                            long jZzd = zzd(iZzg) & 1048575;
                            Object objZzf = zzin.zzf(t, jZzd);
                            if (objZzf == null) {
                                objZzf = this.zzs.zzf(objZzb);
                                zzin.zza(t, jZzd, objZzf);
                            } else if (this.zzs.zzd(objZzf)) {
                                Object objZzf2 = this.zzs.zzf(objZzb);
                                this.zzs.zza(objZzf2, objZzf);
                                zzin.zza(t, jZzd, objZzf2);
                                objZzf = objZzf2;
                            }
                            zzhmVar.zza(this.zzs.zza(objZzf), this.zzs.zzb(objZzb), zzfbVar);
                            continue;
                        case DelegateType.OCI_CARD /* 51 */:
                            zzin.zza(t, iZzd & 1048575, Double.valueOf(zzhmVar.zzd()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                            zzin.zza(t, iZzd & 1048575, Float.valueOf(zzhmVar.zze()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 53:
                            zzin.zza(t, iZzd & 1048575, Long.valueOf(zzhmVar.zzg()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 54:
                            zzin.zza(t, iZzd & 1048575, Long.valueOf(zzhmVar.zzf()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 55:
                            zzin.zza(t, iZzd & 1048575, Integer.valueOf(zzhmVar.zzh()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 56:
                            zzin.zza(t, iZzd & 1048575, Long.valueOf(zzhmVar.zzi()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 57:
                            zzin.zza(t, iZzd & 1048575, Integer.valueOf(zzhmVar.zzj()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 58:
                            zzin.zza(t, iZzd & 1048575, Boolean.valueOf(zzhmVar.zzk()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 59:
                            zza(t, iZzd, zzhmVar);
                            zzb(t, iZza, iZzg);
                            continue;
                        case 60:
                            if (zza(t, iZza, iZzg)) {
                                long j3 = iZzd & 1048575;
                                zzin.zza(t, j3, zzfr.zza(zzin.zzf(t, j3), zzhmVar.zza(zza(iZzg), zzfbVar)));
                            } else {
                                zzin.zza(t, iZzd & 1048575, zzhmVar.zza(zza(iZzg), zzfbVar));
                                zzb((Object) t, iZzg);
                            }
                            zzb(t, iZza, iZzg);
                            continue;
                        case 61:
                            zzin.zza(t, iZzd & 1048575, zzhmVar.zzn());
                            zzb(t, iZza, iZzg);
                            continue;
                        case 62:
                            zzin.zza(t, iZzd & 1048575, Integer.valueOf(zzhmVar.zzo()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 63:
                            int iZzp2 = zzhmVar.zzp();
                            zzfs zzfsVarZzc2 = zzc(iZzg);
                            if (zzfsVarZzc2 == null || zzfsVarZzc2.zza(iZzp2)) {
                                zzin.zza(t, iZzd & 1048575, Integer.valueOf(iZzp2));
                                zzb(t, iZza, iZzg);
                                continue;
                            } else {
                                objZza = zzhr.zza(iZza, iZzp2, objZza, (zzih<UT, Object>) zzihVar);
                            }
                            break;
                        case 64:
                            zzin.zza(t, iZzd & 1048575, Integer.valueOf(zzhmVar.zzq()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 65:
                            zzin.zza(t, iZzd & 1048575, Long.valueOf(zzhmVar.zzr()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 66:
                            zzin.zza(t, iZzd & 1048575, Integer.valueOf(zzhmVar.zzs()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 67:
                            zzin.zza(t, iZzd & 1048575, Long.valueOf(zzhmVar.zzt()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 68:
                            zzin.zza(t, iZzd & 1048575, zzhmVar.zzb(zza(iZzg), zzfbVar));
                            zzb(t, iZza, iZzg);
                            continue;
                        default:
                            if (objZza == null) {
                                try {
                                    objZza = zzihVar.zza();
                                } catch (zzfz unused) {
                                    zzihVar.zza(zzhmVar);
                                    if (objZza == null) {
                                        objZza = zzihVar.zzc(t);
                                    }
                                    if (!zzihVar.zza((Object) objZza, zzhmVar)) {
                                        for (int i2 = this.zzm; i2 < this.zzn; i2++) {
                                            objZza = zza((Object) t, this.zzl[i2], objZza, (zzih<UT, Object>) zzihVar);
                                        }
                                        if (objZza != null) {
                                            zzihVar.zzb(t, (Object) objZza);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                break;
                            }
                            if (!zzihVar.zza((Object) objZza, zzhmVar)) {
                                for (int i3 = this.zzm; i3 < this.zzn; i3++) {
                                    objZza = zza((Object) t, this.zzl[i3], objZza, (zzih<UT, Object>) zzihVar);
                                }
                                if (objZza != null) {
                                    zzihVar.zzb(t, (Object) objZza);
                                    return;
                                }
                                return;
                            }
                            break;
                            break;
                    }
                    for (i = this.zzm; i < this.zzn; i++) {
                        objZza = zza((Object) t, this.zzl[i], objZza, (zzih<UT, Object>) zzihVar);
                    }
                    if (objZza != null) {
                        zzihVar.zzb(t, (Object) objZza);
                        throw th;
                    }
                    throw th;
                }
                if (iZza == Integer.MAX_VALUE) {
                    for (int i4 = this.zzm; i4 < this.zzn; i4++) {
                        objZza = zza((Object) t, this.zzl[i4], objZza, (zzih<UT, Object>) zzihVar);
                    }
                    if (objZza != null) {
                        zzihVar.zzb(t, (Object) objZza);
                        return;
                    }
                    return;
                }
                Object objZza2 = !this.zzh ? null : zzfdVar.zza(zzfbVar, this.zzg, iZza);
                if (objZza2 != null) {
                    if (zzfeVarZzb == null) {
                        zzfeVarZzb = zzfdVar.zzb(t);
                    }
                    zzfb zzfbVar2 = zzfbVar;
                    zzfe zzfeVar = zzfeVarZzb;
                    zzhm zzhmVar2 = zzhmVar;
                    objZza = zzfdVar.zza(zzhmVar2, objZza2, zzfbVar2, zzfeVar, objZza, zzihVar);
                    zzhmVar = zzhmVar2;
                    zzfbVar = zzfbVar2;
                    zzfeVarZzb = zzfeVar;
                } else {
                    zzihVar.zza(zzhmVar);
                    if (objZza == null) {
                        objZza = zzihVar.zzc(t);
                    }
                    if (!zzihVar.zza((Object) objZza, zzhmVar)) {
                        for (int i5 = this.zzm; i5 < this.zzn; i5++) {
                            objZza = zza((Object) t, this.zzl[i5], objZza, (zzih<UT, Object>) zzihVar);
                        }
                        if (objZza != null) {
                            zzihVar.zzb(t, (Object) objZza);
                            return;
                        }
                        return;
                    }
                }
            } catch (Throwable th) {
                while (i < this.zzn) {
                    objZza = zza((Object) t, this.zzl[i], objZza, (zzih<UT, Object>) zzihVar);
                }
                if (objZza != null) {
                    zzihVar.zzb(t, (Object) objZza);
                    throw th;
                }
                throw th;
            }
        }
    }

    private static zzig zze(Object obj) {
        zzfo zzfoVar = (zzfo) obj;
        zzig zzigVar = zzfoVar.zzb;
        if (zzigVar != zzig.zza()) {
            return zzigVar;
        }
        zzig zzigVarZzb = zzig.zzb();
        zzfoVar.zzb = zzigVarZzb;
        return zzigVarZzb;
    }

    private static int zza(byte[] bArr, int i, int i2, zziu zziuVar, Class<?> cls, zzeb zzebVar) throws IOException {
        switch (zzhd.zza[zziuVar.ordinal()]) {
            case 1:
                int iZzb = zzec.zzb(bArr, i, zzebVar);
                zzebVar.zzc = Boolean.valueOf(zzebVar.zzb != 0);
                return iZzb;
            case 2:
                return zzec.zze(bArr, i, zzebVar);
            case 3:
                zzebVar.zzc = Double.valueOf(zzec.zzc(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzebVar.zzc = Integer.valueOf(zzec.zza(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzebVar.zzc = Long.valueOf(zzec.zzb(bArr, i));
                return i + 8;
            case 8:
                zzebVar.zzc = Float.valueOf(zzec.zzd(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iZza = zzec.zza(bArr, i, zzebVar);
                zzebVar.zzc = Integer.valueOf(zzebVar.zza);
                return iZza;
            case 12:
            case 13:
                int iZzb2 = zzec.zzb(bArr, i, zzebVar);
                zzebVar.zzc = Long.valueOf(zzebVar.zzb);
                return iZzb2;
            case 14:
                return zzec.zza(zzhl.zza().zza((Class) cls), bArr, i, i2, zzebVar);
            case 15:
                int iZza2 = zzec.zza(bArr, i, zzebVar);
                zzebVar.zzc = Integer.valueOf(zzes.zze(zzebVar.zza));
                return iZza2;
            case 16:
                int iZzb3 = zzec.zzb(bArr, i, zzebVar);
                zzebVar.zzc = Long.valueOf(zzes.zza(zzebVar.zzb));
                return iZzb3;
            case 17:
                return zzec.zzd(bArr, i, zzebVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzeb zzebVar) throws IOException {
        int i8;
        int i9;
        int iZza;
        Unsafe unsafe = zzb;
        zzfx zzfxVarZza = (zzfx) unsafe.getObject(t, j2);
        if (!zzfxVarZza.zza()) {
            int size = zzfxVarZza.size();
            zzfxVarZza = zzfxVarZza.zza(size == 0 ? 10 : size << 1);
            unsafe.putObject(t, j2, zzfxVarZza);
        }
        zzfx zzfxVar = zzfxVarZza;
        switch (i7) {
            case 18:
            case DelegateType.DISNEY_PLUS /* 35 */:
                if (i5 == 2) {
                    zzfa zzfaVar = (zzfa) zzfxVar;
                    int iZza2 = zzec.zza(bArr, i, zzebVar);
                    int i10 = zzebVar.zza + iZza2;
                    while (iZza2 < i10) {
                        zzfaVar.zza(zzec.zzc(bArr, iZza2));
                        iZza2 += 8;
                    }
                    if (iZza2 == i10) {
                        return iZza2;
                    }
                    throw zzfw.zza();
                }
                if (i5 != 1) {
                    return i;
                }
                zzfa zzfaVar2 = (zzfa) zzfxVar;
                zzfaVar2.zza(zzec.zzc(bArr, i));
                int i11 = i + 8;
                while (i11 < i2) {
                    int iZza3 = zzec.zza(bArr, i11, zzebVar);
                    if (i3 != zzebVar.zza) {
                        return i11;
                    }
                    zzfaVar2.zza(zzec.zzc(bArr, iZza3));
                    i11 = iZza3 + 8;
                }
                return i11;
            case 19:
            case DelegateType.KNOW_BEFORE_YOU_GO /* 36 */:
                if (i5 == 2) {
                    zzfk zzfkVar = (zzfk) zzfxVar;
                    int iZza4 = zzec.zza(bArr, i, zzebVar);
                    int i12 = zzebVar.zza + iZza4;
                    while (iZza4 < i12) {
                        zzfkVar.zza(zzec.zzd(bArr, iZza4));
                        iZza4 += 4;
                    }
                    if (iZza4 == i12) {
                        return iZza4;
                    }
                    throw zzfw.zza();
                }
                if (i5 != 5) {
                    return i;
                }
                zzfk zzfkVar2 = (zzfk) zzfxVar;
                zzfkVar2.zza(zzec.zzd(bArr, i));
                int i13 = i + 4;
                while (i13 < i2) {
                    int iZza5 = zzec.zza(bArr, i13, zzebVar);
                    if (i3 != zzebVar.zza) {
                        return i13;
                    }
                    zzfkVar2.zza(zzec.zzd(bArr, iZza5));
                    i13 = iZza5 + 4;
                }
                return i13;
            case 20:
            case 21:
            case DelegateType.HEALTH_FORM /* 37 */:
            case DelegateType.MAGIC_BAND_PLUS /* 38 */:
                if (i5 == 2) {
                    zzgk zzgkVar = (zzgk) zzfxVar;
                    int iZza6 = zzec.zza(bArr, i, zzebVar);
                    int i14 = zzebVar.zza + iZza6;
                    while (iZza6 < i14) {
                        iZza6 = zzec.zzb(bArr, iZza6, zzebVar);
                        zzgkVar.zza(zzebVar.zzb);
                    }
                    if (iZza6 == i14) {
                        return iZza6;
                    }
                    throw zzfw.zza();
                }
                if (i5 != 0) {
                    return i;
                }
                zzgk zzgkVar2 = (zzgk) zzfxVar;
                int iZzb = zzec.zzb(bArr, i, zzebVar);
                zzgkVar2.zza(zzebVar.zzb);
                while (iZzb < i2) {
                    int iZza7 = zzec.zza(bArr, iZzb, zzebVar);
                    if (i3 != zzebVar.zza) {
                        return iZzb;
                    }
                    iZzb = zzec.zzb(bArr, iZza7, zzebVar);
                    zzgkVar2.zza(zzebVar.zzb);
                }
                return iZzb;
            case 22:
            case DelegateType.LOTTIE_VIEW /* 29 */:
            case DelegateType.MAGIC_BAND_PURCHASED /* 39 */:
            case DelegateType.UP_COMING_CRUISES_ADD_RESERVATION /* 43 */:
                if (i5 == 2) {
                    return zzec.zza(bArr, i, (zzfx<?>) zzfxVar, zzebVar);
                }
                return i5 == 0 ? zzec.zza(i3, bArr, i, i2, (zzfx<?>) zzfxVar, zzebVar) : i;
            case 23:
            case DelegateType.KEEP_UP_TO_DATE /* 32 */:
            case 40:
            case DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL /* 46 */:
                if (i5 == 2) {
                    zzgk zzgkVar3 = (zzgk) zzfxVar;
                    int iZza8 = zzec.zza(bArr, i, zzebVar);
                    int i15 = zzebVar.zza + iZza8;
                    while (iZza8 < i15) {
                        zzgkVar3.zza(zzec.zzb(bArr, iZza8));
                        iZza8 += 8;
                    }
                    if (iZza8 == i15) {
                        return iZza8;
                    }
                    throw zzfw.zza();
                }
                if (i5 != 1) {
                    return i;
                }
                zzgk zzgkVar4 = (zzgk) zzfxVar;
                zzgkVar4.zza(zzec.zzb(bArr, i));
                int i16 = i + 8;
                while (i16 < i2) {
                    int iZza9 = zzec.zza(bArr, i16, zzebVar);
                    if (i3 != zzebVar.zza) {
                        return i16;
                    }
                    zzgkVar4.zza(zzec.zzb(bArr, iZza9));
                    i16 = iZza9 + 8;
                }
                return i16;
            case 24:
            case DelegateType.CONNECT_TO_NETWORK /* 31 */:
            case DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD /* 41 */:
            case DelegateType.UPCOMING_VOYAGE_HEADER /* 45 */:
                if (i5 == 2) {
                    zzfp zzfpVar = (zzfp) zzfxVar;
                    int iZza10 = zzec.zza(bArr, i, zzebVar);
                    int i17 = zzebVar.zza + iZza10;
                    while (iZza10 < i17) {
                        zzfpVar.zzd(zzec.zza(bArr, iZza10));
                        iZza10 += 4;
                    }
                    if (iZza10 == i17) {
                        return iZza10;
                    }
                    throw zzfw.zza();
                }
                if (i5 != 5) {
                    return i;
                }
                zzfp zzfpVar2 = (zzfp) zzfxVar;
                zzfpVar2.zzd(zzec.zza(bArr, i));
                int i18 = i + 4;
                while (i18 < i2) {
                    int iZza11 = zzec.zza(bArr, i18, zzebVar);
                    if (i3 != zzebVar.zza) {
                        return i18;
                    }
                    zzfpVar2.zzd(zzec.zza(bArr, iZza11));
                    i18 = iZza11 + 4;
                }
                return i18;
            case DelegateType.MY_PLAN_DAY_ITEM /* 25 */:
            case DelegateType.RESERVATION_IMAGE_FOOTER /* 42 */:
                if (i5 == 2) {
                    zzee zzeeVar = (zzee) zzfxVar;
                    int iZza12 = zzec.zza(bArr, i, zzebVar);
                    int i19 = zzebVar.zza + iZza12;
                    while (iZza12 < i19) {
                        iZza12 = zzec.zzb(bArr, iZza12, zzebVar);
                        zzeeVar.zza(zzebVar.zzb != 0);
                    }
                    if (iZza12 == i19) {
                        return iZza12;
                    }
                    throw zzfw.zza();
                }
                if (i5 != 0) {
                    return i;
                }
                zzee zzeeVar2 = (zzee) zzfxVar;
                int iZzb2 = zzec.zzb(bArr, i, zzebVar);
                zzeeVar2.zza(zzebVar.zzb != 0);
                while (iZzb2 < i2) {
                    int iZza13 = zzec.zza(bArr, iZzb2, zzebVar);
                    if (i3 != zzebVar.zza) {
                        return iZzb2;
                    }
                    iZzb2 = zzec.zzb(bArr, iZza13, zzebVar);
                    zzeeVar2.zza(zzebVar.zzb != 0);
                }
                return iZzb2;
            case DelegateType.MY_PLAN_IMAGE_ITEM /* 26 */:
                if (i5 != 2) {
                    return i;
                }
                if ((j & 536870912) == 0) {
                    int iZza14 = zzec.zza(bArr, i, zzebVar);
                    int i20 = zzebVar.zza;
                    if (i20 < 0) {
                        throw zzfw.zzb();
                    }
                    if (i20 == 0) {
                        zzfxVar.add("");
                    } else {
                        zzfxVar.add(new String(bArr, iZza14, i20, zzfr.zza));
                        iZza14 += i20;
                    }
                    while (iZza14 < i2) {
                        int iZza15 = zzec.zza(bArr, iZza14, zzebVar);
                        if (i3 != zzebVar.zza) {
                            return iZza14;
                        }
                        iZza14 = zzec.zza(bArr, iZza15, zzebVar);
                        int i21 = zzebVar.zza;
                        if (i21 < 0) {
                            throw zzfw.zzb();
                        }
                        if (i21 == 0) {
                            zzfxVar.add("");
                        } else {
                            zzfxVar.add(new String(bArr, iZza14, i21, zzfr.zza));
                            iZza14 += i21;
                        }
                    }
                    return iZza14;
                }
                int iZza16 = zzec.zza(bArr, i, zzebVar);
                int i22 = zzebVar.zza;
                if (i22 < 0) {
                    throw zzfw.zzb();
                }
                if (i22 == 0) {
                    zzfxVar.add("");
                } else {
                    int i23 = iZza16 + i22;
                    if (!zzip.zza(bArr, iZza16, i23)) {
                        throw zzfw.zzh();
                    }
                    zzfxVar.add(new String(bArr, iZza16, i22, zzfr.zza));
                    iZza16 = i23;
                }
                while (iZza16 < i2) {
                    int iZza17 = zzec.zza(bArr, iZza16, zzebVar);
                    if (i3 != zzebVar.zza) {
                        return iZza16;
                    }
                    iZza16 = zzec.zza(bArr, iZza17, zzebVar);
                    int i24 = zzebVar.zza;
                    if (i24 < 0) {
                        throw zzfw.zzb();
                    }
                    if (i24 == 0) {
                        zzfxVar.add("");
                    } else {
                        int i25 = iZza16 + i24;
                        if (!zzip.zza(bArr, iZza16, i25)) {
                            throw zzfw.zzh();
                        }
                        zzfxVar.add(new String(bArr, iZza16, i24, zzfr.zza));
                        iZza16 = i25;
                    }
                }
                return iZza16;
            case DelegateType.BOOK_ACTIVITIES /* 27 */:
                i8 = i;
                if (i5 == 2) {
                    return zzec.zza(zza(i6), i3, bArr, i8, i2, zzfxVar, zzebVar);
                }
                return i8;
            case DelegateType.HELP_PRIVACY /* 28 */:
                i8 = i;
                if (i5 == 2) {
                    int iZza18 = zzec.zza(bArr, i8, zzebVar);
                    int i26 = zzebVar.zza;
                    if (i26 < 0) {
                        throw zzfw.zzb();
                    }
                    if (i26 > bArr.length - iZza18) {
                        throw zzfw.zza();
                    }
                    if (i26 == 0) {
                        zzfxVar.add(zzeg.zza);
                    } else {
                        zzfxVar.add(zzeg.zza(bArr, iZza18, i26));
                        iZza18 += i26;
                    }
                    while (iZza18 < i2) {
                        int iZza19 = zzec.zza(bArr, iZza18, zzebVar);
                        if (i3 != zzebVar.zza) {
                            return iZza18;
                        }
                        iZza18 = zzec.zza(bArr, iZza19, zzebVar);
                        int i27 = zzebVar.zza;
                        if (i27 < 0) {
                            throw zzfw.zzb();
                        }
                        if (i27 > bArr.length - iZza18) {
                            throw zzfw.zza();
                        }
                        if (i27 == 0) {
                            zzfxVar.add(zzeg.zza);
                        } else {
                            zzfxVar.add(zzeg.zza(bArr, iZza18, i27));
                            iZza18 += i27;
                        }
                    }
                    return iZza18;
                }
                return i8;
            case DelegateType.HEADER_OPTIONS /* 30 */:
            case DelegateType.PROHIBITED_ITEMS_CARD /* 44 */:
                i9 = i;
                if (i5 != 2) {
                    if (i5 == 0) {
                        iZza = zzec.zza(i3, bArr, i9, i2, (zzfx<?>) zzfxVar, zzebVar);
                    }
                    return i9;
                }
                iZza = zzec.zza(bArr, i9, (zzfx<?>) zzfxVar, zzebVar);
                zzfo zzfoVar = (zzfo) t;
                zzig zzigVar = zzfoVar.zzb;
                if (zzigVar == zzig.zza()) {
                    zzigVar = null;
                }
                zzig zzigVar2 = (zzig) zzhr.zza(i4, zzfxVar, zzc(i6), zzigVar, this.zzq);
                if (zzigVar2 != null) {
                    zzfoVar.zzb = zzigVar2;
                }
                return iZza;
            case DelegateType.NO_RESERVATION /* 33 */:
            case DelegateType.PAST_CRUISES_TITLE /* 47 */:
                i9 = i;
                if (i5 == 2) {
                    zzfp zzfpVar3 = (zzfp) zzfxVar;
                    int iZza20 = zzec.zza(bArr, i9, zzebVar);
                    int i28 = zzebVar.zza + iZza20;
                    while (iZza20 < i28) {
                        iZza20 = zzec.zza(bArr, iZza20, zzebVar);
                        zzfpVar3.zzd(zzes.zze(zzebVar.zza));
                    }
                    if (iZza20 == i28) {
                        return iZza20;
                    }
                    throw zzfw.zza();
                }
                if (i5 == 0) {
                    zzfp zzfpVar4 = (zzfp) zzfxVar;
                    int iZza21 = zzec.zza(bArr, i9, zzebVar);
                    zzfpVar4.zzd(zzes.zze(zzebVar.zza));
                    while (iZza21 < i2) {
                        int iZza22 = zzec.zza(bArr, iZza21, zzebVar);
                        if (i3 != zzebVar.zza) {
                            return iZza21;
                        }
                        iZza21 = zzec.zza(bArr, iZza22, zzebVar);
                        zzfpVar4.zzd(zzes.zze(zzebVar.zza));
                    }
                    return iZza21;
                }
                return i9;
            case DelegateType.SMALL_CARD_CAROUSEL /* 34 */:
            case DelegateType.PAST_VOYAGE_STATEROOM_DETAIL /* 48 */:
                i9 = i;
                if (i5 == 2) {
                    zzgk zzgkVar5 = (zzgk) zzfxVar;
                    int iZza23 = zzec.zza(bArr, i9, zzebVar);
                    int i29 = zzebVar.zza + iZza23;
                    while (iZza23 < i29) {
                        iZza23 = zzec.zzb(bArr, iZza23, zzebVar);
                        zzgkVar5.zza(zzes.zza(zzebVar.zzb));
                    }
                    if (iZza23 == i29) {
                        return iZza23;
                    }
                    throw zzfw.zza();
                }
                if (i5 == 0) {
                    zzgk zzgkVar6 = (zzgk) zzfxVar;
                    int iZzb3 = zzec.zzb(bArr, i9, zzebVar);
                    zzgkVar6.zza(zzes.zza(zzebVar.zzb));
                    while (iZzb3 < i2) {
                        int iZza24 = zzec.zza(bArr, iZzb3, zzebVar);
                        if (i3 != zzebVar.zza) {
                            return iZzb3;
                        }
                        iZzb3 = zzec.zzb(bArr, iZza24, zzebVar);
                        zzgkVar6.zza(zzes.zza(zzebVar.zzb));
                    }
                    return iZzb3;
                }
                return i9;
            case DelegateType.PAST_VOYAGE_HEADER /* 49 */:
                if (i5 == 3) {
                    zzhp zzhpVarZza = zza(i6);
                    int i30 = (i3 & (-8)) | 4;
                    int iZza25 = zzec.zza(zzhpVarZza, bArr, i, i2, i30, zzebVar);
                    byte[] bArr2 = bArr;
                    int i31 = i2;
                    int i32 = i30;
                    zzeb zzebVar2 = zzebVar;
                    zzfxVar.add(zzebVar2.zzc);
                    while (iZza25 < i31) {
                        int iZza26 = zzec.zza(bArr2, iZza25, zzebVar2);
                        if (i3 != zzebVar2.zza) {
                            return iZza25;
                        }
                        byte[] bArr3 = bArr2;
                        int i33 = i32;
                        int i34 = i31;
                        zzeb zzebVar3 = zzebVar2;
                        iZza25 = zzec.zza(zzhpVarZza, bArr3, iZza26, i34, i33, zzebVar3);
                        zzfxVar.add(zzebVar3.zzc);
                        i32 = i33;
                        bArr2 = bArr3;
                        i31 = i34;
                        zzebVar2 = zzebVar3;
                    }
                    return iZza25;
                }
            default:
                return i;
        }
    }

    private final <K, V> int zza(T t, byte[] bArr, int i, int i2, int i3, long j, zzeb zzebVar) throws IOException {
        byte[] bArr2;
        zzeb zzebVar2;
        int i4;
        Unsafe unsafe = zzb;
        Object objZzb = zzb(i3);
        Object object = unsafe.getObject(t, j);
        if (this.zzs.zzd(object)) {
            Object objZzf = this.zzs.zzf(objZzb);
            this.zzs.zza(objZzf, object);
            unsafe.putObject(t, j, objZzf);
            object = objZzf;
        }
        zzgr<?, ?> zzgrVarZzb = this.zzs.zzb(objZzb);
        Map<?, ?> mapZza = this.zzs.zza(object);
        int iZza = zzec.zza(bArr, i, zzebVar);
        int i5 = zzebVar.zza;
        if (i5 < 0 || i5 > i2 - iZza) {
            throw zzfw.zza();
        }
        int i6 = i5 + iZza;
        K k = zzgrVarZzb.zzb;
        V v = zzgrVarZzb.zzd;
        while (iZza < i6) {
            int iZza2 = iZza + 1;
            int i7 = bArr[iZza];
            if (i7 < 0) {
                iZza2 = zzec.zza(i7, bArr, iZza2, zzebVar);
                i7 = zzebVar.zza;
            }
            int i8 = iZza2;
            int i9 = i7 >>> 3;
            int i10 = i7 & 7;
            if (i9 == 1) {
                bArr2 = bArr;
                int i11 = i2;
                zzebVar2 = zzebVar;
                if (i10 == zzgrVarZzb.zza.zzb()) {
                    i4 = i11;
                    iZza = zza(bArr2, i8, i4, zzgrVarZzb.zza, (Class<?>) null, zzebVar2);
                    k = zzebVar2.zzc;
                } else {
                    i4 = i11;
                }
                bArr = bArr2;
                i2 = i4;
                zzebVar = zzebVar2;
            } else if (i9 == 2 && i10 == zzgrVarZzb.zzc.zzb()) {
                byte[] bArr3 = bArr;
                int i12 = i2;
                zzeb zzebVar3 = zzebVar;
                iZza = zza(bArr3, i8, i12, zzgrVarZzb.zzc, zzgrVarZzb.zzd.getClass(), zzebVar3);
                v = (V) zzebVar3.zzc;
                i2 = i12;
                bArr = bArr3;
            } else {
                bArr2 = bArr;
                i4 = i2;
                zzebVar2 = zzebVar;
            }
            iZza = zzec.zza(i7, bArr2, i8, i4, zzebVar2);
            k = k;
            bArr = bArr2;
            i2 = i4;
            zzebVar = zzebVar2;
        }
        if (iZza != i6) {
            throw zzfw.zzg();
        }
        mapZza.put(k, v);
        return i6;
    }

    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzeb zzebVar) throws IOException {
        int i9;
        int i10;
        int iZzb;
        Object object;
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case DelegateType.OCI_CARD /* 51 */:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(t, j, Double.valueOf(zzec.zzc(bArr, i)));
                iZzb = i9 + 8;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case DelegateType.PORT_ARRIVAL_CARD /* 52 */:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(t, j, Float.valueOf(zzec.zzd(bArr, i)));
                iZzb = i10 + 4;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzec.zzb(bArr, i, zzebVar);
                unsafe.putObject(t, j, Long.valueOf(zzebVar.zzb));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzec.zza(bArr, i, zzebVar);
                unsafe.putObject(t, j, Integer.valueOf(zzebVar.zza));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(t, j, Long.valueOf(zzec.zzb(bArr, i)));
                iZzb = i9 + 8;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 57:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(t, j, Integer.valueOf(zzec.zza(bArr, i)));
                iZzb = i10 + 4;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzec.zzb(bArr, i, zzebVar);
                unsafe.putObject(t, j, Boolean.valueOf(zzebVar.zzb != 0));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzec.zza(bArr, i, zzebVar);
                int i11 = zzebVar.zza;
                if (i11 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !zzip.zza(bArr, iZza, iZza + i11)) {
                        throw zzfw.zzh();
                    }
                    unsafe.putObject(t, j, new String(bArr, iZza, i11, zzfr.zza));
                    iZza += i11;
                }
                unsafe.putInt(t, j2, i4);
                return iZza;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iZza2 = zzec.zza(zza(i8), bArr, i, i2, zzebVar);
                object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, zzebVar.zzc);
                } else {
                    unsafe.putObject(t, j, zzfr.zza(object, zzebVar.zzc));
                }
                unsafe.putInt(t, j2, i4);
                return iZza2;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                iZzb = zzec.zze(bArr, i, zzebVar);
                unsafe.putObject(t, j, zzebVar.zzc);
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZza3 = zzec.zza(bArr, i, zzebVar);
                int i12 = zzebVar.zza;
                zzfs zzfsVarZzc = zzc(i8);
                if (zzfsVarZzc == null || zzfsVarZzc.zza(i12)) {
                    unsafe.putObject(t, j, Integer.valueOf(i12));
                    iZzb = iZza3;
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                zze(t).zza(i3, Long.valueOf(i12));
                return iZza3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzec.zza(bArr, i, zzebVar);
                unsafe.putObject(t, j, Integer.valueOf(zzes.zze(zzebVar.zza)));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzec.zzb(bArr, i, zzebVar);
                unsafe.putObject(t, j, Long.valueOf(zzes.zza(zzebVar.zzb)));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 68:
                if (i5 == 3) {
                    iZzb = zzec.zza(zza(i8), bArr, i, i2, (i3 & (-8)) | 4, zzebVar);
                    object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzebVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzfr.zza(object, zzebVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
            default:
                return i;
        }
    }

    private final zzhp zza(int i) {
        int i2 = (i / 3) << 1;
        zzhp zzhpVar = (zzhp) this.zzd[i2];
        if (zzhpVar != null) {
            return zzhpVar;
        }
        zzhp<T> zzhpVarZza = zzhl.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zzhpVarZza;
        return zzhpVarZza;
    }

    private final Object zzb(int i) {
        return this.zzd[(i / 3) << 1];
    }

    private final zzfs zzc(int i) {
        return (zzfs) this.zzd[((i / 3) << 1) + 1];
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12221. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int zza(T r27, byte[] r28, int r29, int r30, int r31, com.google.android.gms.internal.measurement.zzeb r32) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzha.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzeb):int");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0087. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzhp
    public final void zza(T t, byte[] bArr, int i, int i2, zzeb zzebVar) throws IOException {
        int iZzg;
        T t2;
        Unsafe unsafe;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        this = this;
        T t3 = t;
        byte[] bArr2 = bArr;
        int i12 = i2;
        zzebVar = zzebVar;
        if (this.zzj) {
            Unsafe unsafe2 = zzb;
            int i13 = -1;
            int iZzb = i;
            int i14 = -1;
            int i15 = 0;
            int i16 = 0;
            int i17 = 1048575;
            while (iZzb < i12) {
                int iZza = iZzb + 1;
                int i18 = bArr2[iZzb];
                if (i18 < 0) {
                    iZza = zzec.zza(i18, bArr2, iZza, zzebVar);
                    i18 = zzebVar.zza;
                }
                int i19 = iZza;
                i14 = i18 >>> 3;
                int i20 = i18 & 7;
                if (i14 > i14) {
                    iZzg = this.zza(i14, i15 / 3);
                } else {
                    iZzg = this.zzg(i14);
                }
                if (iZzg == i13) {
                    t2 = t3;
                    unsafe = unsafe2;
                    i3 = i18;
                    i4 = i14;
                    i5 = 0;
                } else {
                    int[] iArr = this.zzc;
                    int i21 = iArr[iZzg + 1];
                    int i22 = (i21 & 267386880) >>> 20;
                    int i23 = i18;
                    int i24 = iZzg;
                    long j = i21 & 1048575;
                    if (i22 <= 17) {
                        int i25 = iArr[i24 + 2];
                        int i26 = 1 << (i25 >>> 20);
                        int i27 = i25 & 1048575;
                        int i28 = 1048575;
                        if (i27 != i17) {
                            if (i17 != 1048575) {
                                unsafe2.putInt(t3, i17, i16);
                                i28 = 1048575;
                            }
                            if (i27 != i28) {
                                i16 = unsafe2.getInt(t3, i27);
                            }
                            i17 = i27;
                        }
                        switch (i22) {
                            case 0:
                                i28 = i28;
                                if (i20 != 1) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    zzin.zza(t3, j, zzec.zzc(bArr2, i19));
                                    iZzb = i19 + 8;
                                    i16 |= i26;
                                    i12 = i2;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 1:
                                i28 = i28;
                                if (i20 != 5) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    zzin.zza((Object) t3, j, zzec.zzd(bArr2, i19));
                                    iZzb = i19 + 4;
                                    i16 |= i26;
                                    i12 = i2;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 2:
                            case 3:
                                i28 = i28;
                                if (i20 != 0) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    int iZzb2 = zzec.zzb(bArr2, i19, zzebVar);
                                    Unsafe unsafe3 = unsafe2;
                                    T t4 = t3;
                                    unsafe3.putLong(t4, j, zzebVar.zzb);
                                    unsafe2 = unsafe3;
                                    t3 = t4;
                                    i16 |= i26;
                                    iZzb = iZzb2;
                                    i14 = i14;
                                    i15 = i24;
                                    i13 = -1;
                                    i12 = i2;
                                }
                                break;
                            case 4:
                            case 11:
                                i28 = i28;
                                if (i20 != 0) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    int iZza2 = zzec.zza(bArr2, i19, zzebVar);
                                    unsafe2.putInt(t3, j, zzebVar.zza);
                                    i16 |= i26;
                                    i12 = i2;
                                    iZzb = iZza2;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 5:
                            case 14:
                                i28 = i28;
                                if (i20 != 1) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    Unsafe unsafe4 = unsafe2;
                                    T t5 = t3;
                                    unsafe4.putLong(t5, j, zzec.zzb(bArr2, i19));
                                    unsafe2 = unsafe4;
                                    t3 = t5;
                                    iZzb = i19 + 8;
                                    i16 |= i26;
                                    i12 = i2;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 6:
                            case 13:
                                i28 = i28;
                                if (i20 != 5) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    unsafe2.putInt(t3, j, zzec.zza(bArr2, i19));
                                    iZzb = i19 + 4;
                                    i16 |= i26;
                                    i12 = i2;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 7:
                                i28 = i28;
                                if (i20 != 0) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    iZzb = zzec.zzb(bArr2, i19, zzebVar);
                                    zzin.zza(t3, j, zzebVar.zzb != 0);
                                    i16 |= i26;
                                    i12 = i2;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 8:
                                i28 = i28;
                                if (i20 != 2) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    if ((536870912 & i21) == 0) {
                                        iZzb = zzec.zzc(bArr2, i19, zzebVar);
                                    } else {
                                        iZzb = zzec.zzd(bArr2, i19, zzebVar);
                                    }
                                    unsafe2.putObject(t3, j, zzebVar.zzc);
                                    i16 |= i26;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 9:
                                i11 = i24;
                                if (i20 != 2) {
                                    i24 = i11;
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    iZzb = zzec.zza(this.zza(i11), bArr2, i19, i12, zzebVar);
                                    Object object = unsafe2.getObject(t3, j);
                                    if (object == null) {
                                        unsafe2.putObject(t3, j, zzebVar.zzc);
                                    } else {
                                        unsafe2.putObject(t3, j, zzfr.zza(object, zzebVar.zzc));
                                    }
                                    i16 |= i26;
                                    i15 = i11;
                                    i13 = -1;
                                }
                                break;
                            case 10:
                                i11 = i24;
                                if (i20 != 2) {
                                    i24 = i11;
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    iZzb = zzec.zze(bArr2, i19, zzebVar);
                                    unsafe2.putObject(t3, j, zzebVar.zzc);
                                    i16 |= i26;
                                    i15 = i11;
                                    i13 = -1;
                                }
                                break;
                            case 12:
                                i11 = i24;
                                if (i20 != 0) {
                                    i24 = i11;
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    iZzb = zzec.zza(bArr2, i19, zzebVar);
                                    unsafe2.putInt(t3, j, zzebVar.zza);
                                    i16 |= i26;
                                    i15 = i11;
                                    i13 = -1;
                                }
                                break;
                            case 15:
                                i11 = i24;
                                if (i20 != 0) {
                                    i24 = i11;
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    iZzb = zzec.zza(bArr2, i19, zzebVar);
                                    unsafe2.putInt(t3, j, zzes.zze(zzebVar.zza));
                                    i16 |= i26;
                                    i15 = i11;
                                    i13 = -1;
                                }
                                break;
                            case 16:
                                if (i20 != 0) {
                                    i28 = i28;
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    int iZzb3 = zzec.zzb(bArr2, i19, zzebVar);
                                    Unsafe unsafe5 = unsafe2;
                                    T t6 = t3;
                                    i11 = i24;
                                    unsafe5.putLong(t6, j, zzes.zza(zzebVar.zzb));
                                    unsafe2 = unsafe5;
                                    t3 = t6;
                                    i16 |= i26;
                                    iZzb = iZzb3;
                                    i15 = i11;
                                    i13 = -1;
                                }
                                break;
                            default:
                                i28 = i28;
                                t2 = t3;
                                unsafe = unsafe2;
                                i4 = i14;
                                i5 = i24;
                                i3 = i23 == true ? 1 : 0;
                                break;
                        }
                    } else {
                        i5 = i24;
                        if (i22 != 27) {
                            i6 = i19;
                            Unsafe unsafe6 = unsafe2;
                            if (i22 <= 49) {
                                int i29 = i17;
                                i7 = i16;
                                unsafe = unsafe6;
                                int iZza3 = this.zza(t, bArr, i6, i2, i23 == true ? 1 : 0, i14, i20, i5, i21, i22, j, zzebVar);
                                if (iZza3 == i6) {
                                    i19 = iZza3;
                                    i4 = i14;
                                    i3 = i23 == true ? 1 : 0;
                                    i16 = i7;
                                    t2 = t;
                                    i17 = i29;
                                } else {
                                    t3 = t;
                                    i17 = i29;
                                    iZzb = iZza3;
                                    i15 = i5;
                                    i14 = i14;
                                    i16 = i7;
                                    unsafe2 = unsafe;
                                    i13 = -1;
                                    bArr2 = bArr;
                                    i12 = i2;
                                }
                            } else {
                                i7 = i16;
                                unsafe = unsafe6;
                                i8 = i14;
                                i9 = i17;
                                i10 = i23 == true ? 1 : 0;
                                if (i22 == 50) {
                                    if (i20 == 2) {
                                        int iZza4 = zza(t, bArr, i6, i2, i5, j, zzebVar);
                                        if (iZza4 == i6) {
                                            i5 = i5;
                                            i19 = iZza4;
                                        } else {
                                            i5 = i5;
                                            this = this;
                                            t3 = t;
                                            bArr2 = bArr;
                                            zzebVar = zzebVar;
                                            iZzb = iZza4;
                                            i15 = i5;
                                            i14 = i8;
                                            i17 = i9;
                                            i16 = i7;
                                            unsafe2 = unsafe;
                                            i13 = -1;
                                            i12 = i2;
                                        }
                                    } else {
                                        i5 = i5;
                                        i19 = i6;
                                    }
                                    i4 = i8;
                                    i3 = i10;
                                    i17 = i9;
                                    i16 = i7;
                                    t2 = t;
                                } else {
                                    i4 = i8;
                                    int iZza5 = zza(t, bArr, i6, i2, i10 == true ? 1 : 0, i4, i20, i21, i22, j, i5, zzebVar);
                                    t2 = t;
                                    i3 = i10 == true ? 1 : 0;
                                    if (iZza5 == i6) {
                                        i5 = i5;
                                        i19 = iZza5;
                                        i17 = i9;
                                        i16 = i7;
                                    } else {
                                        i5 = i5;
                                        i14 = i4;
                                        iZzb = iZza5;
                                        i15 = i5;
                                        t3 = t2;
                                        i17 = i9;
                                        i16 = i7;
                                        unsafe2 = unsafe;
                                        i13 = -1;
                                        bArr2 = bArr;
                                        i12 = i2;
                                    }
                                }
                            }
                        } else if (i20 == 2) {
                            zzfx zzfxVarZza = (zzfx) unsafe2.getObject(t3, j);
                            if (!zzfxVarZza.zza()) {
                                int size = zzfxVarZza.size();
                                zzfxVarZza = zzfxVarZza.zza(size == 0 ? 10 : size << 1);
                                unsafe2.putObject(t3, j, zzfxVarZza);
                            }
                            int iZza6 = zzec.zza(this.zza(i5), i23 == true ? 1 : 0, bArr2, i19, i2, zzfxVarZza, zzebVar);
                            bArr2 = bArr;
                            zzebVar = zzebVar;
                            iZzb = iZza6;
                            i15 = i5;
                            unsafe2 = unsafe2;
                            i14 = i14;
                            i13 = -1;
                            t3 = t;
                            i12 = i2;
                        } else {
                            i6 = i19;
                            i7 = i16;
                            unsafe = unsafe2;
                            i8 = i14;
                            i9 = i17;
                            i10 = i23 == true ? 1 : 0;
                            i19 = i6;
                            i4 = i8;
                            i3 = i10;
                            i17 = i9;
                            i16 = i7;
                            t2 = t;
                        }
                    }
                }
                int iZza7 = zzec.zza(i3 == true ? 1 : 0, bArr, i19, i2, zze(t2), zzebVar);
                bArr2 = bArr;
                zzebVar = zzebVar;
                i14 = i4;
                i15 = i5;
                t3 = t2;
                unsafe2 = unsafe;
                i13 = -1;
                i12 = i2;
                iZzb = iZza7;
                this = this;
            }
            T t7 = t3;
            Unsafe unsafe7 = unsafe2;
            int i30 = i12;
            int i31 = i17;
            int i32 = i16;
            if (i31 != 1048575) {
                unsafe7.putInt(t7, i31, i32);
            }
            if (iZzb != i30) {
                throw zzfw.zzg();
            }
            return;
        }
        zza(t3, bArr, i, i12, 0, zzebVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzhp
    public final void zzc(T t) {
        int i;
        int i2 = this.zzm;
        while (true) {
            i = this.zzn;
            if (i2 >= i) {
                break;
            }
            long jZzd = zzd(this.zzl[i2]) & 1048575;
            Object objZzf = zzin.zzf(t, jZzd);
            if (objZzf != null) {
                zzin.zza(t, jZzd, this.zzs.zze(objZzf));
            }
            i2++;
        }
        int length = this.zzl.length;
        while (i < length) {
            this.zzp.zzb(t, this.zzl[i]);
            i++;
        }
        this.zzq.zzd(t);
        if (this.zzh) {
            this.zzr.zzc(t);
        }
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzih<UT, UB> zzihVar) {
        zzfs zzfsVarZzc;
        int i2 = this.zzc[i];
        Object objZzf = zzin.zzf(obj, zzd(i) & 1048575);
        return (objZzf == null || (zzfsVarZzc = zzc(i)) == null) ? ub : (UB) zza(i, i2, this.zzs.zza(objZzf), zzfsVarZzc, ub, zzihVar);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzfs zzfsVar, UB ub, zzih<UT, UB> zzihVar) {
        zzgr<?, ?> zzgrVarZzb = this.zzs.zzb(zzb(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzfsVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzihVar.zza();
                }
                zzeo zzeoVarZzc = zzeg.zzc(zzgo.zza(zzgrVarZzb, next.getKey(), next.getValue()));
                try {
                    zzgo.zza(zzeoVarZzc.zzb(), zzgrVarZzb, next.getKey(), next.getValue());
                    zzihVar.zza(ub, i2, zzeoVarZzc.zza());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec A[LOOP:2: B:53:0x00db->B:58:0x00ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21, types: [com.google.android.gms.internal.measurement.zzhp] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v7, types: [com.google.android.gms.internal.measurement.zzhp] */
    @Override // com.google.android.gms.internal.measurement.zzhp
    public final boolean zzd(T t) {
        int i;
        int i2;
        zzha<T> zzhaVar;
        T t2;
        List list;
        ?? Zza;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < this.zzm) {
            int i7 = this.zzl[i5];
            int i8 = this.zzc[i7];
            int iZzd = this.zzd(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i6 = zzb.getInt(t, i10);
                }
                i2 = i6;
                i = i10;
            } else {
                i = i4;
                i2 = i6;
            }
            if ((268435456 & iZzd) != 0) {
                zzhaVar = this;
                t2 = t;
                if (!zzhaVar.zza(t2, i7, i, i2, i11)) {
                    return false;
                }
            } else {
                zzhaVar = this;
                t2 = t;
            }
            int i12 = (267386880 & iZzd) >>> 20;
            if (i12 == 9 || i12 == 17) {
                if (zzhaVar.zza(t2, i7, i, i2, i11) && !zza(t2, iZzd, zzhaVar.zza(i7))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) zzin.zzf(t2, iZzd & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Zza = zzhaVar.zza(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!Zza.zzd(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (i12 == 60 || i12 == 68) {
                if (zzhaVar.zza(t2, i8, i7) && !zza(t2, iZzd, zzhaVar.zza(i7))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) zzin.zzf(t2, iZzd & 1048575);
                if (list.isEmpty()) {
                    Zza = zzhaVar.zza(i7);
                    while (i3 < list.size()) {
                        if (!Zza.zzd(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i12 != 50) {
                continue;
            } else {
                Map<?, ?> mapZzc = zzhaVar.zzs.zzc(zzin.zzf(t2, iZzd & 1048575));
                if (mapZzc.isEmpty()) {
                    continue;
                } else if (zzhaVar.zzs.zzb(zzhaVar.zzb(i7)).zzc.zza() == zzjb.MESSAGE) {
                    ?? Zza2 = 0;
                    for (Object obj : mapZzc.values()) {
                        if (Zza2 == 0) {
                            Zza2 = Zza2;
                            Zza2 = zzhl.zza().zza((Class) obj.getClass());
                        }
                        Zza2 = Zza2;
                        if (!Zza2.zzd(obj)) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            }
            i5++;
            this = zzhaVar;
            t = t2;
            i4 = i;
            i6 = i2;
        }
        zzha<T> zzhaVar2 = this;
        return !zzhaVar2.zzh || zzhaVar2.zzr.zza(t).zzf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzhp zzhpVar) {
        return zzhpVar.zzd(zzin.zzf(obj, i & 1048575));
    }

    private static void zza(int i, Object obj, zzja zzjaVar) throws IOException {
        if (obj instanceof String) {
            zzjaVar.zza(i, (String) obj);
        } else {
            zzjaVar.zza(i, (zzeg) obj);
        }
    }

    private final void zza(Object obj, int i, zzhm zzhmVar) throws IOException {
        if (zzf(i)) {
            zzin.zza(obj, i & 1048575, zzhmVar.zzm());
        } else if (this.zzi) {
            zzin.zza(obj, i & 1048575, zzhmVar.zzl());
        } else {
            zzin.zza(obj, i & 1048575, zzhmVar.zzn());
        }
    }

    private final int zzd(int i) {
        return this.zzc[i + 1];
    }

    private final int zze(int i) {
        return this.zzc[i + 2];
    }

    private static <T> double zzb(T t, long j) {
        return ((Double) zzin.zzf(t, j)).doubleValue();
    }

    private static <T> float zzc(T t, long j) {
        return ((Float) zzin.zzf(t, j)).floatValue();
    }

    private static <T> int zzd(T t, long j) {
        return ((Integer) zzin.zzf(t, j)).intValue();
    }

    private static <T> long zze(T t, long j) {
        return ((Long) zzin.zzf(t, j)).longValue();
    }

    private static <T> boolean zzf(T t, long j) {
        return ((Boolean) zzin.zzf(t, j)).booleanValue();
    }

    private final boolean zzc(T t, T t2, int i) {
        return zza((Object) t, i) == zza((Object) t2, i);
    }

    private final boolean zza(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zza((Object) t, i);
        }
        return (i3 & i4) != 0;
    }

    private final boolean zza(T t, int i) {
        int iZze = zze(i);
        long j = iZze & 1048575;
        if (j != 1048575) {
            return ((1 << (iZze >>> 20)) & zzin.zza(t, j)) != 0;
        }
        int iZzd = zzd(i);
        long j2 = iZzd & 1048575;
        switch ((iZzd & 267386880) >>> 20) {
            case 0:
                return zzin.zze(t, j2) != FolioConstants.AMOUNT_ZERO;
            case 1:
                return zzin.zzd(t, j2) != 0.0f;
            case 2:
                return zzin.zzb(t, j2) != 0;
            case 3:
                return zzin.zzb(t, j2) != 0;
            case 4:
                return zzin.zza(t, j2) != 0;
            case 5:
                return zzin.zzb(t, j2) != 0;
            case 6:
                return zzin.zza(t, j2) != 0;
            case 7:
                return zzin.zzc(t, j2);
            case 8:
                Object objZzf = zzin.zzf(t, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzeg) {
                    return !zzeg.zza.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzin.zzf(t, j2) != null;
            case 10:
                return !zzeg.zza.equals(zzin.zzf(t, j2));
            case 11:
                return zzin.zza(t, j2) != 0;
            case 12:
                return zzin.zza(t, j2) != 0;
            case 13:
                return zzin.zza(t, j2) != 0;
            case 14:
                return zzin.zzb(t, j2) != 0;
            case 15:
                return zzin.zza(t, j2) != 0;
            case 16:
                return zzin.zzb(t, j2) != 0;
            case 17:
                return zzin.zzf(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzb(T t, int i) {
        int iZze = zze(i);
        long j = 1048575 & iZze;
        if (j == 1048575) {
            return;
        }
        zzin.zza((Object) t, j, (1 << (iZze >>> 20)) | zzin.zza(t, j));
    }

    private final boolean zza(T t, int i, int i2) {
        return zzin.zza(t, (long) (zze(i2) & 1048575)) == i;
    }

    private final void zzb(T t, int i, int i2) {
        zzin.zza((Object) t, zze(i2) & 1048575, i);
    }

    private final int zzg(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzb(i, 0);
    }

    private final int zza(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzb(i, i2);
    }

    private final int zzb(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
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
}
