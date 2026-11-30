package com.google.android.gms.internal.measurement;

import com.disney.wdpro.support.ftue.HalfStackAnimator;
import com.disney.wdpro.support.util.AnimUtils;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.flac.FlacConstants;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzjn<T> implements zzkc<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzla.zzc();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzjj zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final boolean zzk;
    private final int[] zzl;
    private final int zzm;
    private final int zzn;
    private final zzjr zzo;
    private final zzit zzp;
    private final zzku<?, ?> zzq;
    private final zzhq<?> zzr;
    private final zzjg zzs;

    private zzjn(int[] iArr, Object[] objArr, int i, int i2, zzjj zzjjVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzjr zzjrVar, zzit zzitVar, zzku<?, ?> zzkuVar, zzhq<?> zzhqVar, zzjg zzjgVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzjjVar instanceof zzib;
        this.zzj = z;
        this.zzh = zzhqVar != null && zzhqVar.zza(zzjjVar);
        this.zzk = false;
        this.zzl = iArr2;
        this.zzm = i3;
        this.zzn = i4;
        this.zzo = zzjrVar;
        this.zzp = zzitVar;
        this.zzq = zzkuVar;
        this.zzr = zzhqVar;
        this.zzg = zzjjVar;
        this.zzs = zzjgVar;
    }

    private static boolean zzf(int i) {
        return (i & 536870912) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0273  */
    /* JADX WARN: Code duplicated, block: B:126:0x0276  */
    /* JADX WARN: Code duplicated, block: B:129:0x0290  */
    /* JADX WARN: Code duplicated, block: B:130:0x0293  */
    /* JADX WARN: Code duplicated, block: B:178:0x037f  */
    static <T> zzjn<T> zza(Class<T> cls, zzjh zzjhVar, zzjr zzjrVar, zzit zzitVar, zzku<?, ?> zzkuVar, zzhq<?> zzhqVar, zzjg zzjgVar) {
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
        if (zzjhVar instanceof zzka) {
            zzka zzkaVar = (zzka) zzjhVar;
            int i26 = 0;
            boolean z = zzkaVar.zza() == zzib.zzf.zzi;
            String strZzd = zzkaVar.zzd();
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
            Object[] objArrZze = zzkaVar.zze();
            Class<?> cls2 = zzkaVar.zzc().getClass();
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
                zzka zzkaVar2 = zzkaVar;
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
                zzkaVar = zzkaVar2;
                length = i12;
                i28 = i15;
                iArr3 = iArr4;
                strZzd = strZzd;
            }
            return new zzjn<>(iArr3, objArr, iCharAt, iCharAt2, zzkaVar.zzc(), z, false, iArr, iCharAt4, i56, zzjrVar, zzitVar, zzkuVar, zzhqVar, zzjgVar);
        }
        ((zzkn) zzjhVar).zza();
        int i90 = zzib.zzf.zzi;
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
            throw new RuntimeException(new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(string).length()).append("Field ").append(str).append(" for ").append(name).append(" not found. Known fields are ").append(string).toString());
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    public final T zza() {
        return (T) this.zzo.zza(this.zzg);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01c1  */
    @Override // com.google.android.gms.internal.measurement.zzkc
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
                        if (!zzc(t, t2, i) || Double.doubleToLongBits(zzla.zze(t, j)) != Double.doubleToLongBits(zzla.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 1:
                        if (!zzc(t, t2, i) || Float.floatToIntBits(zzla.zzd(t, j)) != Float.floatToIntBits(zzla.zzd(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 2:
                        if (!zzc(t, t2, i) || zzla.zzb(t, j) != zzla.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 3:
                        if (!zzc(t, t2, i) || zzla.zzb(t, j) != zzla.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 4:
                        if (!zzc(t, t2, i) || zzla.zza(t, j) != zzla.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 5:
                        if (!zzc(t, t2, i) || zzla.zzb(t, j) != zzla.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 6:
                        if (!zzc(t, t2, i) || zzla.zza(t, j) != zzla.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 7:
                        if (!zzc(t, t2, i) || zzla.zzc(t, j) != zzla.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 8:
                        if (!zzc(t, t2, i) || !zzke.zza(zzla.zzf(t, j), zzla.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 9:
                        if (!zzc(t, t2, i) || !zzke.zza(zzla.zzf(t, j), zzla.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 10:
                        if (!zzc(t, t2, i) || !zzke.zza(zzla.zzf(t, j), zzla.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 11:
                        if (!zzc(t, t2, i) || zzla.zza(t, j) != zzla.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 12:
                        if (!zzc(t, t2, i) || zzla.zza(t, j) != zzla.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 13:
                        if (!zzc(t, t2, i) || zzla.zza(t, j) != zzla.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 14:
                        if (!zzc(t, t2, i) || zzla.zzb(t, j) != zzla.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 15:
                        if (!zzc(t, t2, i) || zzla.zza(t, j) != zzla.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 16:
                        if (!zzc(t, t2, i) || zzla.zzb(t, j) != zzla.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 17:
                        if (!zzc(t, t2, i) || !zzke.zza(zzla.zzf(t, j), zzla.zzf(t2, j))) {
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
                    case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    case 39:
                    case HalfStackAnimator.IMAGE_PADDING /* 40 */:
                    case 41:
                    case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                    case 43:
                    case 44:
                    case AnimUtils.DEGREE_45 /* 45 */:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zZza = zzke.zza(zzla.zzf(t, j), zzla.zzf(t2, j));
                        break;
                    case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                        zZza = zzke.zza(zzla.zzf(t, j), zzla.zzf(t2, j));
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
                    case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    case 68:
                        long jZze = zze(i) & 1048575;
                        if (zzla.zza(t, jZze) != zzla.zza(t2, jZze) || !zzke.zza(zzla.zzf(t, j), zzla.zzf(t2, j))) {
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

    @Override // com.google.android.gms.internal.measurement.zzkc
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
                    iZza = zzie.zza(Double.doubleToLongBits(zzla.zze(t, j)));
                    i2 = i + iZza;
                    break;
                case 1:
                    i = i2 * 53;
                    iZza = Float.floatToIntBits(zzla.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 2:
                    i = i2 * 53;
                    iZza = zzie.zza(zzla.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 3:
                    i = i2 * 53;
                    iZza = zzie.zza(zzla.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 4:
                    i = i2 * 53;
                    iZza = zzla.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 5:
                    i = i2 * 53;
                    iZza = zzie.zza(zzla.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 6:
                    i = i2 * 53;
                    iZza = zzla.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 7:
                    i = i2 * 53;
                    iZza = zzie.zza(zzla.zzc(t, j));
                    i2 = i + iZza;
                    break;
                case 8:
                    i = i2 * 53;
                    iZza = ((String) zzla.zzf(t, j)).hashCode();
                    i2 = i + iZza;
                    break;
                case 9:
                    Object objZzf = zzla.zzf(t, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZza = zzla.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 11:
                    i = i2 * 53;
                    iZza = zzla.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 12:
                    i = i2 * 53;
                    iZza = zzla.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 13:
                    i = i2 * 53;
                    iZza = zzla.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 14:
                    i = i2 * 53;
                    iZza = zzie.zza(zzla.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 15:
                    i = i2 * 53;
                    iZza = zzla.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 16:
                    i = i2 * 53;
                    iZza = zzie.zza(zzla.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 17:
                    Object objZzf2 = zzla.zzf(t, j);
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
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                case 39:
                case HalfStackAnimator.IMAGE_PADDING /* 40 */:
                case 41:
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                case 43:
                case 44:
                case AnimUtils.DEGREE_45 /* 45 */:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iZza = zzla.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    i = i2 * 53;
                    iZza = zzla.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 51:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzie.zza(Double.doubleToLongBits(zzb(t, j)));
                        i2 = i + iZza;
                    }
                    break;
                case 52:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = Float.floatToIntBits(zzc(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 53:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzie.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 54:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzie.zza(zze(t, j));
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
                        iZza = zzie.zza(zze(t, j));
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
                        iZza = zzie.zza(zzf(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 59:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = ((String) zzla.zzf(t, j)).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 60:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzla.zzf(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 61:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzla.zzf(t, j).hashCode();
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
                        iZza = zzie.zza(zze(t, j));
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
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzie.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 68:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzla.zzf(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzq.zzb(t).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzr.zza(t).hashCode() : iHashCode2;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    public final void zzb(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzd = zzd(i);
            long j = 1048575 & iZzd;
            int i2 = this.zzc[i];
            switch ((iZzd & 267386880) >>> 20) {
                case 0:
                    if (zza((Object) t2, i)) {
                        zzla.zza(t, j, zzla.zze(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 1:
                    if (zza((Object) t2, i)) {
                        zzla.zza((Object) t, j, zzla.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 2:
                    if (zza((Object) t2, i)) {
                        zzla.zza((Object) t, j, zzla.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 3:
                    if (zza((Object) t2, i)) {
                        zzla.zza((Object) t, j, zzla.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 4:
                    if (zza((Object) t2, i)) {
                        zzla.zza((Object) t, j, zzla.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 5:
                    if (zza((Object) t2, i)) {
                        zzla.zza((Object) t, j, zzla.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 6:
                    if (zza((Object) t2, i)) {
                        zzla.zza((Object) t, j, zzla.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 7:
                    if (zza((Object) t2, i)) {
                        zzla.zza(t, j, zzla.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 8:
                    if (zza((Object) t2, i)) {
                        zzla.zza(t, j, zzla.zzf(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zza((Object) t2, i)) {
                        zzla.zza(t, j, zzla.zzf(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 11:
                    if (zza((Object) t2, i)) {
                        zzla.zza((Object) t, j, zzla.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 12:
                    if (zza((Object) t2, i)) {
                        zzla.zza((Object) t, j, zzla.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 13:
                    if (zza((Object) t2, i)) {
                        zzla.zza((Object) t, j, zzla.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 14:
                    if (zza((Object) t2, i)) {
                        zzla.zza((Object) t, j, zzla.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 15:
                    if (zza((Object) t2, i)) {
                        zzla.zza((Object) t, j, zzla.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 16:
                    if (zza((Object) t2, i)) {
                        zzla.zza((Object) t, j, zzla.zzb(t2, j));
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
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                case 39:
                case HalfStackAnimator.IMAGE_PADDING /* 40 */:
                case 41:
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                case 43:
                case 44:
                case AnimUtils.DEGREE_45 /* 45 */:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzp.zza(t, t2, j);
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    zzke.zza(this.zzs, t, t2, j);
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
                    if (zza(t2, i2, i)) {
                        zzla.zza(t, j, zzla.zzf(t2, j));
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
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (zza(t2, i2, i)) {
                        zzla.zza(t, j, zzla.zzf(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzke.zza(this.zzq, t, t2);
        if (this.zzh) {
            zzke.zza(this.zzr, t, t2);
        }
    }

    private final void zza(T t, T t2, int i) {
        long jZzd = zzd(i) & 1048575;
        if (zza((Object) t2, i)) {
            Object objZzf = zzla.zzf(t, jZzd);
            Object objZzf2 = zzla.zzf(t2, jZzd);
            if (objZzf != null && objZzf2 != null) {
                zzla.zza(t, jZzd, zzie.zza(objZzf, objZzf2));
                zzb((Object) t, i);
            } else if (objZzf2 != null) {
                zzla.zza(t, jZzd, objZzf2);
                zzb((Object) t, i);
            }
        }
    }

    private final void zzb(T t, T t2, int i) {
        int iZzd = zzd(i);
        int i2 = this.zzc[i];
        long j = iZzd & 1048575;
        if (zza(t2, i2, i)) {
            Object objZzf = zzla.zzf(t, j);
            Object objZzf2 = zzla.zzf(t2, j);
            if (objZzf != null && objZzf2 != null) {
                zzla.zza(t, j, zzie.zza(objZzf, objZzf2));
                zzb(t, i2, i);
            } else if (objZzf2 != null) {
                zzla.zza(t, j, objZzf2);
                zzb(t, i2, i);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:420:0x090b A[PHI: r5
  0x090b: PHI (r5v4 int) = 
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
  (r5v13 int)
  (r5v1 int)
 binds: [B:255:0x0549, B:461:0x09b5, B:458:0x09ab, B:452:0x098f, B:449:0x097d, B:446:0x096e, B:443:0x0961, B:440:0x0954, B:436:0x0949, B:433:0x0940, B:430:0x0933, B:427:0x0926, B:424:0x0913, B:395:0x081e, B:389:0x0801, B:383:0x07e4, B:377:0x07c7, B:371:0x07a9, B:365:0x078b, B:359:0x076d, B:353:0x074f, B:347:0x0731, B:341:0x0713, B:335:0x06f5, B:329:0x06d7, B:323:0x06b9, B:317:0x069b, B:312:0x0667, B:309:0x065a, B:306:0x064a, B:303:0x063a, B:300:0x062a, B:297:0x061e, B:294:0x0611, B:291:0x0605, B:285:0x05e7, B:282:0x05d3, B:279:0x05c1, B:276:0x05b1, B:273:0x05a1, B:438:0x0950, B:270:0x0594, B:267:0x0588, B:264:0x0578, B:261:0x0568, B:419:0x090a, B:258:0x0552] A[DONT_GENERATE, DONT_INLINE]] */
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
    @Override // com.google.android.gms.internal.measurement.zzkc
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
                int i13 = (i10 < zzhw.DOUBLE_LIST_PACKED.zza() || i10 > zzhw.SINT64_LIST_PACKED.zza()) ? 0 : this.zzc[i8 + 2] & 1048575;
                switch (i10) {
                    case 0:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzb(i12, 0.0d);
                            i9 += iZzb2;
                        }
                        break;
                    case 1:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzb(i12, 0.0f);
                            i9 += iZzb2;
                        }
                        break;
                    case 2:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzd(i12, zzla.zzb(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 3:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zze(i12, zzla.zzb(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 4:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzf(i12, zzla.zza(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 5:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzg(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 6:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzi(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 7:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzb(i12, true);
                            i9 += iZzb2;
                        }
                        break;
                    case 8:
                        if (zza((Object) t, i8)) {
                            Object objZzf = zzla.zzf(t, j);
                            if (objZzf instanceof zzgt) {
                                iZzb2 = zzhi.zzc(i12, (zzgt) objZzf);
                            } else {
                                iZzb2 = zzhi.zzb(i12, (String) objZzf);
                            }
                            i9 += iZzb2;
                        }
                        break;
                    case 9:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzke.zza(i12, zzla.zzf(t, j), zza(i8));
                            i9 += iZzb2;
                        }
                        break;
                    case 10:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzc(i12, (zzgt) zzla.zzf(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 11:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzg(i12, zzla.zza(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 12:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzk(i12, zzla.zza(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 13:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzj(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 14:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzh(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 15:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzh(i12, zzla.zza(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 16:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzf(i12, zzla.zzb(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 17:
                        if (zza((Object) t, i8)) {
                            iZzb2 = zzhi.zzc(i12, (zzjj) zzla.zzf(t, j), zza(i8));
                            i9 += iZzb2;
                        }
                        break;
                    case 18:
                        iZzb2 = zzke.zzi(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 19:
                        iZzb2 = zzke.zzh(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 20:
                        iZzb2 = zzke.zza(i12, (List<Long>) zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 21:
                        iZzb2 = zzke.zzb(i12, (List<Long>) zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 22:
                        iZzb2 = zzke.zze(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 23:
                        iZzb2 = zzke.zzi(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 24:
                        iZzb2 = zzke.zzh(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 25:
                        iZzb2 = zzke.zzj(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 26:
                        iZzb2 = zzke.zza(i12, zza(t, j));
                        i9 += iZzb2;
                        break;
                    case 27:
                        iZzb2 = zzke.zza(i12, zza(t, j), zza(i8));
                        i9 += iZzb2;
                        break;
                    case 28:
                        iZzb2 = zzke.zzb(i12, zza(t, j));
                        i9 += iZzb2;
                        break;
                    case 29:
                        iZzb2 = zzke.zzf(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 30:
                        iZzb2 = zzke.zzd(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 31:
                        iZzb2 = zzke.zzh(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 32:
                        iZzb2 = zzke.zzi(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 33:
                        iZzb2 = zzke.zzg(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 34:
                        iZzb2 = zzke.zzc(i12, zza(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 35:
                        iZzi2 = zzke.zzi((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case 36:
                        iZzi2 = zzke.zzh((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case 37:
                        iZzi2 = zzke.zza((List<Long>) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                        iZzi2 = zzke.zzb((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case 39:
                        iZzi2 = zzke.zze((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case HalfStackAnimator.IMAGE_PADDING /* 40 */:
                        iZzi2 = zzke.zzi((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case 41:
                        iZzi2 = zzke.zzh((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                        iZzi2 = zzke.zzj((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case 43:
                        iZzi2 = zzke.zzf((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case 44:
                        iZzi2 = zzke.zzd((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case AnimUtils.DEGREE_45 /* 45 */:
                        iZzi2 = zzke.zzh((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case 46:
                        iZzi2 = zzke.zzi((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case 47:
                        iZzi2 = zzke.zzg((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case 48:
                        iZzi2 = zzke.zzc((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            if (this.zzk) {
                                unsafe.putInt(t, i13, iZzi2);
                            }
                            iZze2 = zzhi.zze(i12);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i9 += iZzb2;
                        }
                        break;
                    case 49:
                        iZzb2 = zzke.zzb(i12, (List<zzjj>) zza(t, j), zza(i8));
                        i9 += iZzb2;
                        break;
                    case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                        iZzb2 = this.zzs.zza(i12, zzla.zzf(t, j), zzb(i8));
                        i9 += iZzb2;
                        break;
                    case 51:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzb(i12, 0.0d);
                            i9 += iZzb2;
                        }
                        break;
                    case 52:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzb(i12, 0.0f);
                            i9 += iZzb2;
                        }
                        break;
                    case 53:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzd(i12, zze(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 54:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zze(i12, zze(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 55:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzf(i12, zzd(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 56:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzg(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 57:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzi(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 58:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzb(i12, true);
                            i9 += iZzb2;
                        }
                        break;
                    case 59:
                        if (zza(t, i12, i8)) {
                            Object objZzf2 = zzla.zzf(t, j);
                            if (objZzf2 instanceof zzgt) {
                                iZzb2 = zzhi.zzc(i12, (zzgt) objZzf2);
                            } else {
                                iZzb2 = zzhi.zzb(i12, (String) objZzf2);
                            }
                            i9 += iZzb2;
                        }
                        break;
                    case 60:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzke.zza(i12, zzla.zzf(t, j), zza(i8));
                            i9 += iZzb2;
                        }
                        break;
                    case 61:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzc(i12, (zzgt) zzla.zzf(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 62:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzg(i12, zzd(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 63:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzk(i12, zzd(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 64:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzj(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 65:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzh(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 66:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzh(i12, zzd(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzf(i12, zze(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 68:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzhi.zzc(i12, (zzjj) zzla.zzf(t, j), zza(i8));
                            i9 += iZzb2;
                        }
                        break;
                }
                i8 += 3;
                i5 = i11;
            }
            return i9 + zza((zzku) this.zzq, (Object) t);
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
                i = (!this.zzk || i19 < zzhw.DOUBLE_LIST_PACKED.zza() || i19 > zzhw.SINT64_LIST_PACKED.zza()) ? 0 : this.zzc[i15 + 2] & i18;
                i2 = 0;
            }
            long j2 = iZzd3 & i18;
            switch (i19) {
                case 0:
                    i3 = 0;
                    z = false;
                    if ((i16 & i2) != 0) {
                        iZzb3 += zzhi.zzb(i17, 0.0d);
                    }
                    break;
                case 1:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        z = false;
                        iZzb3 += zzhi.zzb(i17, 0.0f);
                    } else {
                        z = false;
                    }
                    break;
                case 2:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzhi.zzd(i17, unsafe2.getLong(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 3:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzhi.zze(i17, unsafe2.getLong(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 4:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzhi.zzf(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 5:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzhi.zzg(i17, 0L);
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 6:
                    if ((i16 & i2) != 0) {
                        i3 = 0;
                        iZzd = zzhi.zzi(i17, 0);
                        iZzb3 += iZzd;
                    } else {
                        i3 = 0;
                    }
                    z = false;
                    break;
                case 7:
                    if ((i16 & i2) != 0) {
                        iZzb = zzhi.zzb(i17, true);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 8:
                    if ((i16 & i2) != 0) {
                        Object object = unsafe2.getObject(t, j2);
                        if (object instanceof zzgt) {
                            iZzb = zzhi.zzc(i17, (zzgt) object);
                        } else {
                            iZzb = zzhi.zzb(i17, (String) object);
                        }
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 9:
                    if ((i16 & i2) != 0) {
                        iZzb = zzke.zza(i17, unsafe2.getObject(t, j2), zza(i15));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 10:
                    if ((i16 & i2) != 0) {
                        iZzb = zzhi.zzc(i17, (zzgt) unsafe2.getObject(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 11:
                    if ((i16 & i2) != 0) {
                        iZzb = zzhi.zzg(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 12:
                    if ((i16 & i2) != 0) {
                        iZzb = zzhi.zzk(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 13:
                    if ((i16 & i2) != 0) {
                        iZzj = zzhi.zzj(i17, 0);
                        iZzb3 += iZzj;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 14:
                    if ((i16 & i2) != 0) {
                        iZzb = zzhi.zzh(i17, 0L);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 15:
                    if ((i16 & i2) != 0) {
                        iZzb = zzhi.zzh(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 16:
                    if ((i16 & i2) != 0) {
                        iZzb = zzhi.zzf(i17, unsafe2.getLong(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 17:
                    if ((i16 & i2) != 0) {
                        iZzb = zzhi.zzc(i17, (zzjj) unsafe2.getObject(t, j2), zza(i15));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 18:
                    iZzb = zzke.zzi(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 19:
                    i4 = 0;
                    iZzh = zzke.zzh(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 20:
                    i4 = 0;
                    iZzh = zzke.zza(i17, (List<Long>) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 21:
                    i4 = 0;
                    iZzh = zzke.zzb(i17, (List<Long>) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 22:
                    i4 = 0;
                    iZzh = zzke.zze(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 23:
                    i4 = 0;
                    iZzh = zzke.zzi(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 24:
                    i4 = 0;
                    iZzh = zzke.zzh(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 25:
                    i4 = 0;
                    iZzh = zzke.zzj(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 26:
                    iZzb = zzke.zza(i17, (List<?>) unsafe2.getObject(t, j2));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 27:
                    iZzb = zzke.zza(i17, (List<?>) unsafe2.getObject(t, j2), zza(i15));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 28:
                    iZzb = zzke.zzb(i17, (List) unsafe2.getObject(t, j2));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 29:
                    iZzb = zzke.zzf(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 30:
                    i4 = 0;
                    iZzh = zzke.zzd(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 31:
                    i4 = 0;
                    iZzh = zzke.zzh(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 32:
                    i4 = 0;
                    iZzh = zzke.zzi(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 33:
                    i4 = 0;
                    iZzh = zzke.zzg(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 34:
                    i4 = 0;
                    iZzh = zzke.zzc(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzh;
                    i3 = i4;
                    z = false;
                    break;
                case 35:
                    iZzi = zzke.zzi((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 36:
                    iZzi = zzke.zzh((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 37:
                    iZzi = zzke.zza((List<Long>) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    iZzi = zzke.zzb((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 39:
                    iZzi = zzke.zze((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case HalfStackAnimator.IMAGE_PADDING /* 40 */:
                    iZzi = zzke.zzi((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 41:
                    iZzi = zzke.zzh((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                    iZzi = zzke.zzj((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 43:
                    iZzi = zzke.zzf((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 44:
                    iZzi = zzke.zzd((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case AnimUtils.DEGREE_45 /* 45 */:
                    iZzi = zzke.zzh((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 46:
                    iZzi = zzke.zzi((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 47:
                    iZzi = zzke.zzg((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 48:
                    iZzi = zzke.zzc((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        if (this.zzk) {
                            unsafe2.putInt(t, i, iZzi);
                        }
                        iZze = zzhi.zze(i17);
                        iZzg = zzhi.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 49:
                    iZzb = zzke.zzb(i17, (List<zzjj>) unsafe2.getObject(t, j2), zza(i15));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    iZzb = this.zzs.zza(i17, unsafe2.getObject(t, j2), zzb(i15));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 51:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhi.zzb(i17, 0.0d);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 52:
                    if (zza(t, i17, i15)) {
                        iZzj = zzhi.zzb(i17, 0.0f);
                        iZzb3 += iZzj;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 53:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhi.zzd(i17, zze(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 54:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhi.zze(i17, zze(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 55:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhi.zzf(i17, zzd(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 56:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhi.zzg(i17, 0L);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 57:
                    if (zza(t, i17, i15)) {
                        iZzj = zzhi.zzi(i17, 0);
                        iZzb3 += iZzj;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 58:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhi.zzb(i17, true);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 59:
                    if (zza(t, i17, i15)) {
                        Object object2 = unsafe2.getObject(t, j2);
                        if (object2 instanceof zzgt) {
                            iZzb = zzhi.zzc(i17, (zzgt) object2);
                        } else {
                            iZzb = zzhi.zzb(i17, (String) object2);
                        }
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 60:
                    if (zza(t, i17, i15)) {
                        iZzb = zzke.zza(i17, unsafe2.getObject(t, j2), zza(i15));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 61:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhi.zzc(i17, (zzgt) unsafe2.getObject(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 62:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhi.zzg(i17, zzd(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 63:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhi.zzk(i17, zzd(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 64:
                    if (zza(t, i17, i15)) {
                        iZzj = zzhi.zzj(i17, 0);
                        iZzb3 += iZzj;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 65:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhi.zzh(i17, 0L);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 66:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhi.zzh(i17, zzd(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhi.zzf(i17, zze(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 68:
                    if (zza(t, i17, i15)) {
                        iZzb = zzhi.zzc(i17, (zzjj) unsafe2.getObject(t, j2), zza(i15));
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
        int iZza2 = iZzb3 + zza((zzku) this.zzq, (Object) t);
        if (!this.zzh) {
            return iZza2;
        }
        zzhr<T> zzhrVarZza = this.zzr.zza(t);
        for (int i21 = iZza; i21 < zzhrVarZza.zza.zzc(); i21++) {
            Map.Entry entryZzb = zzhrVarZza.zza.zzb(i21);
            iZza += zzhr.zza((zzht<?>) entryZzb.getKey(), entryZzb.getValue());
        }
        for (Map.Entry entry : zzhrVarZza.zza.zzd()) {
            iZza += zzhr.zza((zzht<?>) entry.getKey(), entry.getValue());
        }
        return iZza2 + iZza;
    }

    private static <UT, UB> int zza(zzku<UT, UB> zzkuVar, T t) {
        return zzkuVar.zzf(zzkuVar.zzb(t));
    }

    private static List<?> zza(Object obj, long j) {
        return (List) zzla.zzf(obj, j);
    }

    /* JADX WARN: Code duplicated, block: B:178:0x054a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.measurement.zzkc
    public final void zza(T t, zzln zzlnVar) throws IOException {
        Iterator itZzd;
        Map.Entry<?, ?> entry;
        Iterator itZze;
        Map.Entry<?, ?> entry2;
        if (zzlnVar.zza() == zzib.zzf.zzk) {
            zza(this.zzq, t, zzlnVar);
            if (this.zzh) {
                zzhr<T> zzhrVarZza = this.zzr.zza(t);
                if (zzhrVarZza.zza.isEmpty()) {
                    itZze = null;
                    entry2 = null;
                } else {
                    itZze = zzhrVarZza.zze();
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
                    this.zzr.zza(zzlnVar, entry2);
                    entry2 = itZze.hasNext() ? (Map.Entry) itZze.next() : null;
                }
                switch ((iZzd & 267386880) >>> 20) {
                    case 0:
                        if (zza((Object) t, length)) {
                            zzlnVar.zza(i, zzla.zze(t, iZzd & 1048575));
                        }
                        break;
                    case 1:
                        if (zza((Object) t, length)) {
                            zzlnVar.zza(i, zzla.zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 2:
                        if (zza((Object) t, length)) {
                            zzlnVar.zza(i, zzla.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 3:
                        if (zza((Object) t, length)) {
                            zzlnVar.zzc(i, zzla.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 4:
                        if (zza((Object) t, length)) {
                            zzlnVar.zzc(i, zzla.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 5:
                        if (zza((Object) t, length)) {
                            zzlnVar.zzd(i, zzla.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 6:
                        if (zza((Object) t, length)) {
                            zzlnVar.zzd(i, zzla.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 7:
                        if (zza((Object) t, length)) {
                            zzlnVar.zza(i, zzla.zzc(t, iZzd & 1048575));
                        }
                        break;
                    case 8:
                        if (zza((Object) t, length)) {
                            zza(i, zzla.zzf(t, iZzd & 1048575), zzlnVar);
                        }
                        break;
                    case 9:
                        if (zza((Object) t, length)) {
                            zzlnVar.zza(i, zzla.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                    case 10:
                        if (zza((Object) t, length)) {
                            zzlnVar.zza(i, (zzgt) zzla.zzf(t, iZzd & 1048575));
                        }
                        break;
                    case 11:
                        if (zza((Object) t, length)) {
                            zzlnVar.zze(i, zzla.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 12:
                        if (zza((Object) t, length)) {
                            zzlnVar.zzb(i, zzla.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 13:
                        if (zza((Object) t, length)) {
                            zzlnVar.zza(i, zzla.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 14:
                        if (zza((Object) t, length)) {
                            zzlnVar.zzb(i, zzla.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 15:
                        if (zza((Object) t, length)) {
                            zzlnVar.zzf(i, zzla.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 16:
                        if (zza((Object) t, length)) {
                            zzlnVar.zze(i, zzla.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 17:
                        if (zza((Object) t, length)) {
                            zzlnVar.zzb(i, zzla.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                    case 18:
                        zzke.zza(this.zzc[length], (List<Double>) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 19:
                        zzke.zzb(this.zzc[length], (List<Float>) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 20:
                        zzke.zzc(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 21:
                        zzke.zzd(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 22:
                        zzke.zzh(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 23:
                        zzke.zzf(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 24:
                        zzke.zzk(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 25:
                        zzke.zzn(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 26:
                        zzke.zza(this.zzc[length], (List<String>) zzla.zzf(t, iZzd & 1048575), zzlnVar);
                        break;
                    case 27:
                        zzke.zza(this.zzc[length], (List<?>) zzla.zzf(t, iZzd & 1048575), zzlnVar, zza(length));
                        break;
                    case 28:
                        zzke.zzb(this.zzc[length], (List<zzgt>) zzla.zzf(t, iZzd & 1048575), zzlnVar);
                        break;
                    case 29:
                        zzke.zzi(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 30:
                        zzke.zzm(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 31:
                        zzke.zzl(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 32:
                        zzke.zzg(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 33:
                        zzke.zzj(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 34:
                        zzke.zze(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, false);
                        break;
                    case 35:
                        zzke.zza(this.zzc[length], (List<Double>) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case 36:
                        zzke.zzb(this.zzc[length], (List<Float>) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case 37:
                        zzke.zzc(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                        zzke.zzd(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case 39:
                        zzke.zzh(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case HalfStackAnimator.IMAGE_PADDING /* 40 */:
                        zzke.zzf(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case 41:
                        zzke.zzk(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                        zzke.zzn(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case 43:
                        zzke.zzi(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case 44:
                        zzke.zzm(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case AnimUtils.DEGREE_45 /* 45 */:
                        zzke.zzl(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case 46:
                        zzke.zzg(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case 47:
                        zzke.zzj(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case 48:
                        zzke.zze(this.zzc[length], (List) zzla.zzf(t, iZzd & 1048575), zzlnVar, true);
                        break;
                    case 49:
                        zzke.zzb(this.zzc[length], (List<?>) zzla.zzf(t, iZzd & 1048575), zzlnVar, zza(length));
                        break;
                    case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                        zza(zzlnVar, i, zzla.zzf(t, iZzd & 1048575), length);
                        break;
                    case 51:
                        if (zza(t, i, length)) {
                            zzlnVar.zza(i, zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 52:
                        if (zza(t, i, length)) {
                            zzlnVar.zza(i, zzc(t, iZzd & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i, length)) {
                            zzlnVar.zza(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i, length)) {
                            zzlnVar.zzc(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i, length)) {
                            zzlnVar.zzc(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i, length)) {
                            zzlnVar.zzd(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i, length)) {
                            zzlnVar.zzd(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i, length)) {
                            zzlnVar.zza(i, zzf(t, iZzd & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i, length)) {
                            zza(i, zzla.zzf(t, iZzd & 1048575), zzlnVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i, length)) {
                            zzlnVar.zza(i, zzla.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                    case 61:
                        if (zza(t, i, length)) {
                            zzlnVar.zza(i, (zzgt) zzla.zzf(t, iZzd & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i, length)) {
                            zzlnVar.zze(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i, length)) {
                            zzlnVar.zzb(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i, length)) {
                            zzlnVar.zza(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i, length)) {
                            zzlnVar.zzb(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i, length)) {
                            zzlnVar.zzf(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                        if (zza(t, i, length)) {
                            zzlnVar.zze(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i, length)) {
                            zzlnVar.zzb(i, zzla.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                this.zzr.zza(zzlnVar, entry2);
                entry2 = itZze.hasNext() ? (Map.Entry) itZze.next() : null;
            }
            return;
        }
        if (this.zzj) {
            if (this.zzh) {
                zzhr<T> zzhrVarZza2 = this.zzr.zza(t);
                if (zzhrVarZza2.zza.isEmpty()) {
                    itZzd = null;
                    entry = null;
                } else {
                    itZzd = zzhrVarZza2.zzd();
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
                    this.zzr.zza(zzlnVar, entry);
                    entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
                }
                switch ((iZzd2 & 267386880) >>> 20) {
                    case 0:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zza(i3, zzla.zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 1:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zza(i3, zzla.zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 2:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zza(i3, zzla.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 3:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zzc(i3, zzla.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 4:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zzc(i3, zzla.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 5:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zzd(i3, zzla.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 6:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zzd(i3, zzla.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 7:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zza(i3, zzla.zzc(t, iZzd2 & 1048575));
                        }
                        break;
                    case 8:
                        if (zza((Object) t, i2)) {
                            zza(i3, zzla.zzf(t, iZzd2 & 1048575), zzlnVar);
                        }
                        break;
                    case 9:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zza(i3, zzla.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                    case 10:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zza(i3, (zzgt) zzla.zzf(t, iZzd2 & 1048575));
                        }
                        break;
                    case 11:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zze(i3, zzla.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 12:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zzb(i3, zzla.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 13:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zza(i3, zzla.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 14:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zzb(i3, zzla.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 15:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zzf(i3, zzla.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 16:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zze(i3, zzla.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 17:
                        if (zza((Object) t, i2)) {
                            zzlnVar.zzb(i3, zzla.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                    case 18:
                        zzke.zza(this.zzc[i2], (List<Double>) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 19:
                        zzke.zzb(this.zzc[i2], (List<Float>) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 20:
                        zzke.zzc(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 21:
                        zzke.zzd(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 22:
                        zzke.zzh(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 23:
                        zzke.zzf(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 24:
                        zzke.zzk(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 25:
                        zzke.zzn(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 26:
                        zzke.zza(this.zzc[i2], (List<String>) zzla.zzf(t, iZzd2 & 1048575), zzlnVar);
                        break;
                    case 27:
                        zzke.zza(this.zzc[i2], (List<?>) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, zza(i2));
                        break;
                    case 28:
                        zzke.zzb(this.zzc[i2], (List<zzgt>) zzla.zzf(t, iZzd2 & 1048575), zzlnVar);
                        break;
                    case 29:
                        zzke.zzi(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 30:
                        zzke.zzm(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 31:
                        zzke.zzl(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 32:
                        zzke.zzg(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 33:
                        zzke.zzj(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 34:
                        zzke.zze(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, false);
                        break;
                    case 35:
                        zzke.zza(this.zzc[i2], (List<Double>) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case 36:
                        zzke.zzb(this.zzc[i2], (List<Float>) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case 37:
                        zzke.zzc(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                        zzke.zzd(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case 39:
                        zzke.zzh(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case HalfStackAnimator.IMAGE_PADDING /* 40 */:
                        zzke.zzf(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case 41:
                        zzke.zzk(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                        zzke.zzn(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case 43:
                        zzke.zzi(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case 44:
                        zzke.zzm(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case AnimUtils.DEGREE_45 /* 45 */:
                        zzke.zzl(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case 46:
                        zzke.zzg(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case 47:
                        zzke.zzj(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case 48:
                        zzke.zze(this.zzc[i2], (List) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, true);
                        break;
                    case 49:
                        zzke.zzb(this.zzc[i2], (List<?>) zzla.zzf(t, iZzd2 & 1048575), zzlnVar, zza(i2));
                        break;
                    case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                        zza(zzlnVar, i3, zzla.zzf(t, iZzd2 & 1048575), i2);
                        break;
                    case 51:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zza(i3, zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 52:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zza(i3, zzc(t, iZzd2 & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zza(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zzc(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zzc(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zzd(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zzd(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zza(i3, zzf(t, iZzd2 & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i3, i2)) {
                            zza(i3, zzla.zzf(t, iZzd2 & 1048575), zzlnVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zza(i3, zzla.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                    case 61:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zza(i3, (zzgt) zzla.zzf(t, iZzd2 & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zze(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zzb(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zza(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zzb(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zzf(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zze(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i3, i2)) {
                            zzlnVar.zzb(i3, zzla.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                }
            }
            while (entry != null) {
                this.zzr.zza(zzlnVar, entry);
                entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
            }
            zza(this.zzq, t, zzlnVar);
            return;
        }
        zzb((Object) t, zzlnVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    private final void zzb(T t, zzln zzlnVar) throws IOException {
        Iterator itZzd;
        Map.Entry<?, ?> entry;
        int i;
        if (this.zzh) {
            zzhr<T> zzhrVarZza = this.zzr.zza(t);
            if (zzhrVarZza.zza.isEmpty()) {
                itZzd = null;
                entry = null;
            } else {
                itZzd = zzhrVarZza.zzd();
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
                this.zzr.zza(zzlnVar, entry);
                entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
            }
            long j = iZzd & 1048575;
            switch (i6) {
                case 0:
                    if ((i3 & i) != 0) {
                        zzlnVar.zza(i5, zzla.zze(t, j));
                        continue;
                    }
                    break;
                case 1:
                    if ((i3 & i) != 0) {
                        zzlnVar.zza(i5, zzla.zzd(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 2:
                    if ((i3 & i) != 0) {
                        zzlnVar.zza(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    if ((i3 & i) != 0) {
                        zzlnVar.zzc(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if ((i3 & i) != 0) {
                        zzlnVar.zzc(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    if ((i3 & i) != 0) {
                        zzlnVar.zzd(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    if ((i3 & i) != 0) {
                        zzlnVar.zzd(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 7:
                    if ((i3 & i) != 0) {
                        zzlnVar.zza(i5, zzla.zzc(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    if ((i3 & i) != 0) {
                        zza(i5, unsafe.getObject(t, j), zzlnVar);
                    } else {
                        continue;
                    }
                    break;
                case 9:
                    if ((i3 & i) != 0) {
                        zzlnVar.zza(i5, unsafe.getObject(t, j), zza(i4));
                    } else {
                        continue;
                    }
                    break;
                case 10:
                    if ((i3 & i) != 0) {
                        zzlnVar.zza(i5, (zzgt) unsafe.getObject(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 11:
                    if ((i3 & i) != 0) {
                        zzlnVar.zze(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    if ((i3 & i) != 0) {
                        zzlnVar.zzb(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    if ((i3 & i) != 0) {
                        zzlnVar.zza(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    if ((i3 & i) != 0) {
                        zzlnVar.zzb(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 15:
                    if ((i3 & i) != 0) {
                        zzlnVar.zzf(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    if ((i3 & i) != 0) {
                        zzlnVar.zze(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    if ((i3 & i) != 0) {
                        zzlnVar.zzb(i5, unsafe.getObject(t, j), zza(i4));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    zzke.zza(this.zzc[i4], (List<Double>) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 19:
                    zzke.zzb(this.zzc[i4], (List<Float>) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 20:
                    zzke.zzc(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 21:
                    zzke.zzd(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 22:
                    zzke.zzh(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 23:
                    zzke.zzf(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 24:
                    zzke.zzk(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 25:
                    zzke.zzn(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 26:
                    zzke.zza(this.zzc[i4], (List<String>) unsafe.getObject(t, j), zzlnVar);
                    break;
                case 27:
                    zzke.zza(this.zzc[i4], (List<?>) unsafe.getObject(t, j), zzlnVar, zza(i4));
                    break;
                case 28:
                    zzke.zzb(this.zzc[i4], (List<zzgt>) unsafe.getObject(t, j), zzlnVar);
                    break;
                case 29:
                    zzke.zzi(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 30:
                    zzke.zzm(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 31:
                    zzke.zzl(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 32:
                    zzke.zzg(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 33:
                    zzke.zzj(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 34:
                    zzke.zze(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, false);
                    continue;
                    break;
                case 35:
                    zzke.zza(this.zzc[i4], (List<Double>) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case 36:
                    zzke.zzb(this.zzc[i4], (List<Float>) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case 37:
                    zzke.zzc(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    zzke.zzd(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case 39:
                    zzke.zzh(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case HalfStackAnimator.IMAGE_PADDING /* 40 */:
                    zzke.zzf(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case 41:
                    zzke.zzk(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                    zzke.zzn(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case 43:
                    zzke.zzi(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case 44:
                    zzke.zzm(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case AnimUtils.DEGREE_45 /* 45 */:
                    zzke.zzl(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case 46:
                    zzke.zzg(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case 47:
                    zzke.zzj(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case 48:
                    zzke.zze(this.zzc[i4], (List) unsafe.getObject(t, j), zzlnVar, true);
                    break;
                case 49:
                    zzke.zzb(this.zzc[i4], (List<?>) unsafe.getObject(t, j), zzlnVar, zza(i4));
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    zza(zzlnVar, i5, unsafe.getObject(t, j), i4);
                    break;
                case 51:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zza(i5, zzb(t, j));
                    }
                    break;
                case 52:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zza(i5, zzc(t, j));
                    }
                    break;
                case 53:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zza(i5, zze(t, j));
                    }
                    break;
                case 54:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zzc(i5, zze(t, j));
                    }
                    break;
                case 55:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zzc(i5, zzd(t, j));
                    }
                    break;
                case 56:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zzd(i5, zze(t, j));
                    }
                    break;
                case 57:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zzd(i5, zzd(t, j));
                    }
                    break;
                case 58:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zza(i5, zzf(t, j));
                    }
                    break;
                case 59:
                    if (zza(t, i5, i4)) {
                        zza(i5, unsafe.getObject(t, j), zzlnVar);
                    }
                    break;
                case 60:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zza(i5, unsafe.getObject(t, j), zza(i4));
                    }
                    break;
                case 61:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zza(i5, (zzgt) unsafe.getObject(t, j));
                    }
                    break;
                case 62:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zze(i5, zzd(t, j));
                    }
                    break;
                case 63:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zzb(i5, zzd(t, j));
                    }
                    break;
                case 64:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zza(i5, zzd(t, j));
                    }
                    break;
                case 65:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zzb(i5, zze(t, j));
                    }
                    break;
                case 66:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zzf(i5, zzd(t, j));
                    }
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zze(i5, zze(t, j));
                    }
                    break;
                case 68:
                    if (zza(t, i5, i4)) {
                        zzlnVar.zzb(i5, unsafe.getObject(t, j), zza(i4));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.zzr.zza(zzlnVar, entry);
            entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
        }
        zza(this.zzq, t, zzlnVar);
    }

    private final <K, V> void zza(zzln zzlnVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzlnVar.zza(i, this.zzs.zzb(zzb(i2)), this.zzs.zzc(obj));
        }
    }

    private static <UT, UB> void zza(zzku<UT, UB> zzkuVar, T t, zzln zzlnVar) throws IOException {
        zzkuVar.zza(zzkuVar.zzb(t), zzlnVar);
    }

    /* JADX WARN: Code duplicated, block: B:161:0x05cc A[LOOP:5: B:159:0x05c8->B:161:0x05cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:163:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:352:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.internal.measurement.zzkc
    public final void zza(T t, zzjz zzjzVar, zzho zzhoVar) throws IOException {
        int i;
        zzhoVar.getClass();
        zzku<?, ?> zzkuVar = this.zzq;
        zzhq<?> zzhqVar = this.zzr;
        zzhr zzhrVarZzb = null;
        Object objZza = null;
        while (true) {
            try {
                int iZza = zzjzVar.zza();
                int iZzg = zzg(iZza);
                if (iZzg >= 0) {
                    int iZzd = zzd(iZzg);
                    switch ((267386880 & iZzd) >>> 20) {
                        case 0:
                            zzla.zza(t, iZzd & 1048575, zzjzVar.zzd());
                            zzb((Object) t, iZzg);
                            continue;
                        case 1:
                            zzla.zza((Object) t, iZzd & 1048575, zzjzVar.zze());
                            zzb((Object) t, iZzg);
                            continue;
                        case 2:
                            zzla.zza((Object) t, iZzd & 1048575, zzjzVar.zzg());
                            zzb((Object) t, iZzg);
                            continue;
                        case 3:
                            zzla.zza((Object) t, iZzd & 1048575, zzjzVar.zzf());
                            zzb((Object) t, iZzg);
                            continue;
                        case 4:
                            zzla.zza((Object) t, iZzd & 1048575, zzjzVar.zzh());
                            zzb((Object) t, iZzg);
                            continue;
                        case 5:
                            zzla.zza((Object) t, iZzd & 1048575, zzjzVar.zzi());
                            zzb((Object) t, iZzg);
                            continue;
                        case 6:
                            zzla.zza((Object) t, iZzd & 1048575, zzjzVar.zzj());
                            zzb((Object) t, iZzg);
                            continue;
                        case 7:
                            zzla.zza(t, iZzd & 1048575, zzjzVar.zzk());
                            zzb((Object) t, iZzg);
                            continue;
                        case 8:
                            zza(t, iZzd, zzjzVar);
                            zzb((Object) t, iZzg);
                            continue;
                        case 9:
                            if (zza((Object) t, iZzg)) {
                                long j = iZzd & 1048575;
                                zzla.zza(t, j, zzie.zza(zzla.zzf(t, j), zzjzVar.zza(zza(iZzg), zzhoVar)));
                            } else {
                                zzla.zza(t, iZzd & 1048575, zzjzVar.zza(zza(iZzg), zzhoVar));
                                zzb((Object) t, iZzg);
                                continue;
                            }
                            break;
                        case 10:
                            zzla.zza(t, iZzd & 1048575, zzjzVar.zzn());
                            zzb((Object) t, iZzg);
                            continue;
                        case 11:
                            zzla.zza((Object) t, iZzd & 1048575, zzjzVar.zzo());
                            zzb((Object) t, iZzg);
                            continue;
                        case 12:
                            int iZzp = zzjzVar.zzp();
                            zzif zzifVarZzc = zzc(iZzg);
                            if (zzifVarZzc == null || zzifVarZzc.zza(iZzp)) {
                                zzla.zza((Object) t, iZzd & 1048575, iZzp);
                                zzb((Object) t, iZzg);
                                continue;
                            } else {
                                objZza = zzke.zza(iZza, iZzp, objZza, (zzku<UT, Object>) zzkuVar);
                            }
                            break;
                        case 13:
                            zzla.zza((Object) t, iZzd & 1048575, zzjzVar.zzq());
                            zzb((Object) t, iZzg);
                            continue;
                        case 14:
                            zzla.zza((Object) t, iZzd & 1048575, zzjzVar.zzr());
                            zzb((Object) t, iZzg);
                            continue;
                        case 15:
                            zzla.zza((Object) t, iZzd & 1048575, zzjzVar.zzs());
                            zzb((Object) t, iZzg);
                            continue;
                        case 16:
                            zzla.zza((Object) t, iZzd & 1048575, zzjzVar.zzt());
                            zzb((Object) t, iZzg);
                            continue;
                        case 17:
                            if (zza((Object) t, iZzg)) {
                                long j2 = iZzd & 1048575;
                                zzla.zza(t, j2, zzie.zza(zzla.zzf(t, j2), zzjzVar.zzb(zza(iZzg), zzhoVar)));
                            } else {
                                zzla.zza(t, iZzd & 1048575, zzjzVar.zzb(zza(iZzg), zzhoVar));
                                zzb((Object) t, iZzg);
                                continue;
                            }
                            break;
                        case 18:
                            zzjzVar.zza(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 19:
                            zzjzVar.zzb(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 20:
                            zzjzVar.zzd(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 21:
                            zzjzVar.zzc(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 22:
                            zzjzVar.zze(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 23:
                            zzjzVar.zzf(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 24:
                            zzjzVar.zzg(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 25:
                            zzjzVar.zzh(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 26:
                            if (zzf(iZzd)) {
                                zzjzVar.zzj(this.zzp.zza(t, iZzd & 1048575));
                            } else {
                                zzjzVar.zzi(this.zzp.zza(t, iZzd & 1048575));
                                continue;
                            }
                            break;
                        case 27:
                            zzjzVar.zza(this.zzp.zza(t, iZzd & 1048575), zza(iZzg), zzhoVar);
                            continue;
                        case 28:
                            zzjzVar.zzk(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 29:
                            zzjzVar.zzl(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 30:
                            List<Integer> listZza = this.zzp.zza(t, iZzd & 1048575);
                            zzjzVar.zzm(listZza);
                            objZza = zzke.zza(iZza, listZza, zzc(iZzg), objZza, zzkuVar);
                            continue;
                        case 31:
                            zzjzVar.zzn(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 32:
                            zzjzVar.zzo(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 33:
                            zzjzVar.zzp(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 34:
                            zzjzVar.zzq(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 35:
                            zzjzVar.zza(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 36:
                            zzjzVar.zzb(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 37:
                            zzjzVar.zzd(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                            zzjzVar.zzc(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 39:
                            zzjzVar.zze(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case HalfStackAnimator.IMAGE_PADDING /* 40 */:
                            zzjzVar.zzf(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 41:
                            zzjzVar.zzg(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                            zzjzVar.zzh(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 43:
                            zzjzVar.zzl(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 44:
                            List<Integer> listZza2 = this.zzp.zza(t, iZzd & 1048575);
                            zzjzVar.zzm(listZza2);
                            objZza = zzke.zza(iZza, listZza2, zzc(iZzg), objZza, zzkuVar);
                            continue;
                        case AnimUtils.DEGREE_45 /* 45 */:
                            zzjzVar.zzn(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 46:
                            zzjzVar.zzo(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 47:
                            zzjzVar.zzp(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 48:
                            zzjzVar.zzq(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 49:
                            zzjzVar.zzb(this.zzp.zza(t, iZzd & 1048575), zza(iZzg), zzhoVar);
                            continue;
                        case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                            Object objZzb = zzb(iZzg);
                            long jZzd = zzd(iZzg) & 1048575;
                            Object objZzf = zzla.zzf(t, jZzd);
                            if (objZzf == null) {
                                objZzf = this.zzs.zzf(objZzb);
                                zzla.zza(t, jZzd, objZzf);
                            } else if (this.zzs.zzd(objZzf)) {
                                Object objZzf2 = this.zzs.zzf(objZzb);
                                this.zzs.zza(objZzf2, objZzf);
                                zzla.zza(t, jZzd, objZzf2);
                                objZzf = objZzf2;
                            }
                            zzjzVar.zza(this.zzs.zza(objZzf), this.zzs.zzb(objZzb), zzhoVar);
                            continue;
                        case 51:
                            zzla.zza(t, iZzd & 1048575, Double.valueOf(zzjzVar.zzd()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 52:
                            zzla.zza(t, iZzd & 1048575, Float.valueOf(zzjzVar.zze()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 53:
                            zzla.zza(t, iZzd & 1048575, Long.valueOf(zzjzVar.zzg()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 54:
                            zzla.zza(t, iZzd & 1048575, Long.valueOf(zzjzVar.zzf()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 55:
                            zzla.zza(t, iZzd & 1048575, Integer.valueOf(zzjzVar.zzh()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 56:
                            zzla.zza(t, iZzd & 1048575, Long.valueOf(zzjzVar.zzi()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 57:
                            zzla.zza(t, iZzd & 1048575, Integer.valueOf(zzjzVar.zzj()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 58:
                            zzla.zza(t, iZzd & 1048575, Boolean.valueOf(zzjzVar.zzk()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 59:
                            zza(t, iZzd, zzjzVar);
                            zzb(t, iZza, iZzg);
                            continue;
                        case 60:
                            if (zza(t, iZza, iZzg)) {
                                long j3 = iZzd & 1048575;
                                zzla.zza(t, j3, zzie.zza(zzla.zzf(t, j3), zzjzVar.zza(zza(iZzg), zzhoVar)));
                            } else {
                                zzla.zza(t, iZzd & 1048575, zzjzVar.zza(zza(iZzg), zzhoVar));
                                zzb((Object) t, iZzg);
                            }
                            zzb(t, iZza, iZzg);
                            continue;
                        case 61:
                            zzla.zza(t, iZzd & 1048575, zzjzVar.zzn());
                            zzb(t, iZza, iZzg);
                            continue;
                        case 62:
                            zzla.zza(t, iZzd & 1048575, Integer.valueOf(zzjzVar.zzo()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 63:
                            int iZzp2 = zzjzVar.zzp();
                            zzif zzifVarZzc2 = zzc(iZzg);
                            if (zzifVarZzc2 == null || zzifVarZzc2.zza(iZzp2)) {
                                zzla.zza(t, iZzd & 1048575, Integer.valueOf(iZzp2));
                                zzb(t, iZza, iZzg);
                                continue;
                            } else {
                                objZza = zzke.zza(iZza, iZzp2, objZza, (zzku<UT, Object>) zzkuVar);
                            }
                            break;
                        case 64:
                            zzla.zza(t, iZzd & 1048575, Integer.valueOf(zzjzVar.zzq()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 65:
                            zzla.zza(t, iZzd & 1048575, Long.valueOf(zzjzVar.zzr()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 66:
                            zzla.zza(t, iZzd & 1048575, Integer.valueOf(zzjzVar.zzs()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                            zzla.zza(t, iZzd & 1048575, Long.valueOf(zzjzVar.zzt()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 68:
                            zzla.zza(t, iZzd & 1048575, zzjzVar.zzb(zza(iZzg), zzhoVar));
                            zzb(t, iZza, iZzg);
                            continue;
                        default:
                            if (objZza == null) {
                                try {
                                    objZza = zzkuVar.zza();
                                } catch (zzim unused) {
                                    zzkuVar.zza(zzjzVar);
                                    if (objZza == null) {
                                        objZza = zzkuVar.zzc(t);
                                    }
                                    if (!zzkuVar.zza((Object) objZza, zzjzVar)) {
                                        for (int i2 = this.zzm; i2 < this.zzn; i2++) {
                                            objZza = zza((Object) t, this.zzl[i2], objZza, (zzku<UT, Object>) zzkuVar);
                                        }
                                        if (objZza != null) {
                                            zzkuVar.zzb(t, (Object) objZza);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                break;
                            }
                            if (!zzkuVar.zza((Object) objZza, zzjzVar)) {
                                for (int i3 = this.zzm; i3 < this.zzn; i3++) {
                                    objZza = zza((Object) t, this.zzl[i3], objZza, (zzku<UT, Object>) zzkuVar);
                                }
                                if (objZza != null) {
                                    zzkuVar.zzb(t, (Object) objZza);
                                    return;
                                }
                                return;
                            }
                            break;
                            break;
                    }
                    for (i = this.zzm; i < this.zzn; i++) {
                        objZza = zza((Object) t, this.zzl[i], objZza, (zzku<UT, Object>) zzkuVar);
                    }
                    if (objZza != null) {
                        zzkuVar.zzb(t, (Object) objZza);
                        throw th;
                    }
                    throw th;
                }
                if (iZza == Integer.MAX_VALUE) {
                    for (int i4 = this.zzm; i4 < this.zzn; i4++) {
                        objZza = zza((Object) t, this.zzl[i4], objZza, (zzku<UT, Object>) zzkuVar);
                    }
                    if (objZza != null) {
                        zzkuVar.zzb(t, (Object) objZza);
                        return;
                    }
                    return;
                }
                Object objZza2 = !this.zzh ? null : zzhqVar.zza(zzhoVar, this.zzg, iZza);
                if (objZza2 != null) {
                    if (zzhrVarZzb == null) {
                        zzhrVarZzb = zzhqVar.zzb(t);
                    }
                    zzho zzhoVar2 = zzhoVar;
                    zzhr zzhrVar = zzhrVarZzb;
                    zzjz zzjzVar2 = zzjzVar;
                    objZza = zzhqVar.zza(zzjzVar2, objZza2, zzhoVar2, zzhrVar, objZza, zzkuVar);
                    zzjzVar = zzjzVar2;
                    zzhoVar = zzhoVar2;
                    zzhrVarZzb = zzhrVar;
                } else {
                    zzkuVar.zza(zzjzVar);
                    if (objZza == null) {
                        objZza = zzkuVar.zzc(t);
                    }
                    if (!zzkuVar.zza((Object) objZza, zzjzVar)) {
                        for (int i5 = this.zzm; i5 < this.zzn; i5++) {
                            objZza = zza((Object) t, this.zzl[i5], objZza, (zzku<UT, Object>) zzkuVar);
                        }
                        if (objZza != null) {
                            zzkuVar.zzb(t, (Object) objZza);
                            return;
                        }
                        return;
                    }
                }
            } catch (Throwable th) {
                while (i < this.zzn) {
                    objZza = zza((Object) t, this.zzl[i], objZza, (zzku<UT, Object>) zzkuVar);
                }
                if (objZza != null) {
                    zzkuVar.zzb(t, (Object) objZza);
                    throw th;
                }
                throw th;
            }
        }
    }

    private static zzkt zze(Object obj) {
        zzib zzibVar = (zzib) obj;
        zzkt zzktVar = zzibVar.zzb;
        if (zzktVar != zzkt.zza()) {
            return zzktVar;
        }
        zzkt zzktVarZzb = zzkt.zzb();
        zzibVar.zzb = zzktVarZzb;
        return zzktVarZzb;
    }

    private static int zza(byte[] bArr, int i, int i2, zzlh zzlhVar, Class<?> cls, zzgo zzgoVar) throws IOException {
        switch (zzjq.zza[zzlhVar.ordinal()]) {
            case 1:
                int iZzb = zzgp.zzb(bArr, i, zzgoVar);
                zzgoVar.zzc = Boolean.valueOf(zzgoVar.zzb != 0);
                return iZzb;
            case 2:
                return zzgp.zze(bArr, i, zzgoVar);
            case 3:
                zzgoVar.zzc = Double.valueOf(zzgp.zzc(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzgoVar.zzc = Integer.valueOf(zzgp.zza(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzgoVar.zzc = Long.valueOf(zzgp.zzb(bArr, i));
                return i + 8;
            case 8:
                zzgoVar.zzc = Float.valueOf(zzgp.zzd(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iZza = zzgp.zza(bArr, i, zzgoVar);
                zzgoVar.zzc = Integer.valueOf(zzgoVar.zza);
                return iZza;
            case 12:
            case 13:
                int iZzb2 = zzgp.zzb(bArr, i, zzgoVar);
                zzgoVar.zzc = Long.valueOf(zzgoVar.zzb);
                return iZzb2;
            case 14:
                return zzgp.zza(zzjy.zza().zza((Class) cls), bArr, i, i2, zzgoVar);
            case 15:
                int iZza2 = zzgp.zza(bArr, i, zzgoVar);
                zzgoVar.zzc = Integer.valueOf(zzhf.zze(zzgoVar.zza));
                return iZza2;
            case 16:
                int iZzb3 = zzgp.zzb(bArr, i, zzgoVar);
                zzgoVar.zzc = Long.valueOf(zzhf.zza(zzgoVar.zzb));
                return iZzb3;
            case 17:
                return zzgp.zzd(bArr, i, zzgoVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzgo zzgoVar) throws IOException {
        int i8;
        int i9;
        int iZza;
        Unsafe unsafe = zzb;
        zzik zzikVarZza = (zzik) unsafe.getObject(t, j2);
        if (!zzikVarZza.zza()) {
            int size = zzikVarZza.size();
            zzikVarZza = zzikVarZza.zza(size == 0 ? 10 : size << 1);
            unsafe.putObject(t, j2, zzikVarZza);
        }
        zzik zzikVar = zzikVarZza;
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzhn zzhnVar = (zzhn) zzikVar;
                    int iZza2 = zzgp.zza(bArr, i, zzgoVar);
                    int i10 = zzgoVar.zza + iZza2;
                    while (iZza2 < i10) {
                        zzhnVar.zza(zzgp.zzc(bArr, iZza2));
                        iZza2 += 8;
                    }
                    if (iZza2 == i10) {
                        return iZza2;
                    }
                    throw zzij.zza();
                }
                if (i5 != 1) {
                    return i;
                }
                zzhn zzhnVar2 = (zzhn) zzikVar;
                zzhnVar2.zza(zzgp.zzc(bArr, i));
                int i11 = i + 8;
                while (i11 < i2) {
                    int iZza3 = zzgp.zza(bArr, i11, zzgoVar);
                    if (i3 != zzgoVar.zza) {
                        return i11;
                    }
                    zzhnVar2.zza(zzgp.zzc(bArr, iZza3));
                    i11 = iZza3 + 8;
                }
                return i11;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzhx zzhxVar = (zzhx) zzikVar;
                    int iZza4 = zzgp.zza(bArr, i, zzgoVar);
                    int i12 = zzgoVar.zza + iZza4;
                    while (iZza4 < i12) {
                        zzhxVar.zza(zzgp.zzd(bArr, iZza4));
                        iZza4 += 4;
                    }
                    if (iZza4 == i12) {
                        return iZza4;
                    }
                    throw zzij.zza();
                }
                if (i5 != 5) {
                    return i;
                }
                zzhx zzhxVar2 = (zzhx) zzikVar;
                zzhxVar2.zza(zzgp.zzd(bArr, i));
                int i13 = i + 4;
                while (i13 < i2) {
                    int iZza5 = zzgp.zza(bArr, i13, zzgoVar);
                    if (i3 != zzgoVar.zza) {
                        return i13;
                    }
                    zzhxVar2.zza(zzgp.zzd(bArr, iZza5));
                    i13 = iZza5 + 4;
                }
                return i13;
            case 20:
            case 21:
            case 37:
            case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                if (i5 == 2) {
                    zzix zzixVar = (zzix) zzikVar;
                    int iZza6 = zzgp.zza(bArr, i, zzgoVar);
                    int i14 = zzgoVar.zza + iZza6;
                    while (iZza6 < i14) {
                        iZza6 = zzgp.zzb(bArr, iZza6, zzgoVar);
                        zzixVar.zza(zzgoVar.zzb);
                    }
                    if (iZza6 == i14) {
                        return iZza6;
                    }
                    throw zzij.zza();
                }
                if (i5 != 0) {
                    return i;
                }
                zzix zzixVar2 = (zzix) zzikVar;
                int iZzb = zzgp.zzb(bArr, i, zzgoVar);
                zzixVar2.zza(zzgoVar.zzb);
                while (iZzb < i2) {
                    int iZza7 = zzgp.zza(bArr, iZzb, zzgoVar);
                    if (i3 != zzgoVar.zza) {
                        return iZzb;
                    }
                    iZzb = zzgp.zzb(bArr, iZza7, zzgoVar);
                    zzixVar2.zza(zzgoVar.zzb);
                }
                return iZzb;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzgp.zza(bArr, i, (zzik<?>) zzikVar, zzgoVar);
                }
                return i5 == 0 ? zzgp.zza(i3, bArr, i, i2, (zzik<?>) zzikVar, zzgoVar) : i;
            case 23:
            case 32:
            case HalfStackAnimator.IMAGE_PADDING /* 40 */:
            case 46:
                if (i5 == 2) {
                    zzix zzixVar3 = (zzix) zzikVar;
                    int iZza8 = zzgp.zza(bArr, i, zzgoVar);
                    int i15 = zzgoVar.zza + iZza8;
                    while (iZza8 < i15) {
                        zzixVar3.zza(zzgp.zzb(bArr, iZza8));
                        iZza8 += 8;
                    }
                    if (iZza8 == i15) {
                        return iZza8;
                    }
                    throw zzij.zza();
                }
                if (i5 != 1) {
                    return i;
                }
                zzix zzixVar4 = (zzix) zzikVar;
                zzixVar4.zza(zzgp.zzb(bArr, i));
                int i16 = i + 8;
                while (i16 < i2) {
                    int iZza9 = zzgp.zza(bArr, i16, zzgoVar);
                    if (i3 != zzgoVar.zza) {
                        return i16;
                    }
                    zzixVar4.zza(zzgp.zzb(bArr, iZza9));
                    i16 = iZza9 + 8;
                }
                return i16;
            case 24:
            case 31:
            case 41:
            case AnimUtils.DEGREE_45 /* 45 */:
                if (i5 == 2) {
                    zzic zzicVar = (zzic) zzikVar;
                    int iZza10 = zzgp.zza(bArr, i, zzgoVar);
                    int i17 = zzgoVar.zza + iZza10;
                    while (iZza10 < i17) {
                        zzicVar.zzd(zzgp.zza(bArr, iZza10));
                        iZza10 += 4;
                    }
                    if (iZza10 == i17) {
                        return iZza10;
                    }
                    throw zzij.zza();
                }
                if (i5 != 5) {
                    return i;
                }
                zzic zzicVar2 = (zzic) zzikVar;
                zzicVar2.zzd(zzgp.zza(bArr, i));
                int i18 = i + 4;
                while (i18 < i2) {
                    int iZza11 = zzgp.zza(bArr, i18, zzgoVar);
                    if (i3 != zzgoVar.zza) {
                        return i18;
                    }
                    zzicVar2.zzd(zzgp.zza(bArr, iZza11));
                    i18 = iZza11 + 4;
                }
                return i18;
            case 25:
            case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                if (i5 == 2) {
                    zzgr zzgrVar = (zzgr) zzikVar;
                    int iZza12 = zzgp.zza(bArr, i, zzgoVar);
                    int i19 = zzgoVar.zza + iZza12;
                    while (iZza12 < i19) {
                        iZza12 = zzgp.zzb(bArr, iZza12, zzgoVar);
                        zzgrVar.zza(zzgoVar.zzb != 0);
                    }
                    if (iZza12 == i19) {
                        return iZza12;
                    }
                    throw zzij.zza();
                }
                if (i5 != 0) {
                    return i;
                }
                zzgr zzgrVar2 = (zzgr) zzikVar;
                int iZzb2 = zzgp.zzb(bArr, i, zzgoVar);
                zzgrVar2.zza(zzgoVar.zzb != 0);
                while (iZzb2 < i2) {
                    int iZza13 = zzgp.zza(bArr, iZzb2, zzgoVar);
                    if (i3 != zzgoVar.zza) {
                        return iZzb2;
                    }
                    iZzb2 = zzgp.zzb(bArr, iZza13, zzgoVar);
                    zzgrVar2.zza(zzgoVar.zzb != 0);
                }
                return iZzb2;
            case 26:
                if (i5 != 2) {
                    return i;
                }
                if ((j & 536870912) == 0) {
                    int iZza14 = zzgp.zza(bArr, i, zzgoVar);
                    int i20 = zzgoVar.zza;
                    if (i20 < 0) {
                        throw zzij.zzb();
                    }
                    if (i20 == 0) {
                        zzikVar.add("");
                    } else {
                        zzikVar.add(new String(bArr, iZza14, i20, zzie.zza));
                        iZza14 += i20;
                    }
                    while (iZza14 < i2) {
                        int iZza15 = zzgp.zza(bArr, iZza14, zzgoVar);
                        if (i3 != zzgoVar.zza) {
                            return iZza14;
                        }
                        iZza14 = zzgp.zza(bArr, iZza15, zzgoVar);
                        int i21 = zzgoVar.zza;
                        if (i21 < 0) {
                            throw zzij.zzb();
                        }
                        if (i21 == 0) {
                            zzikVar.add("");
                        } else {
                            zzikVar.add(new String(bArr, iZza14, i21, zzie.zza));
                            iZza14 += i21;
                        }
                    }
                    return iZza14;
                }
                int iZza16 = zzgp.zza(bArr, i, zzgoVar);
                int i22 = zzgoVar.zza;
                if (i22 < 0) {
                    throw zzij.zzb();
                }
                if (i22 == 0) {
                    zzikVar.add("");
                } else {
                    int i23 = iZza16 + i22;
                    if (!zzlc.zza(bArr, iZza16, i23)) {
                        throw zzij.zzh();
                    }
                    zzikVar.add(new String(bArr, iZza16, i22, zzie.zza));
                    iZza16 = i23;
                }
                while (iZza16 < i2) {
                    int iZza17 = zzgp.zza(bArr, iZza16, zzgoVar);
                    if (i3 != zzgoVar.zza) {
                        return iZza16;
                    }
                    iZza16 = zzgp.zza(bArr, iZza17, zzgoVar);
                    int i24 = zzgoVar.zza;
                    if (i24 < 0) {
                        throw zzij.zzb();
                    }
                    if (i24 == 0) {
                        zzikVar.add("");
                    } else {
                        int i25 = iZza16 + i24;
                        if (!zzlc.zza(bArr, iZza16, i25)) {
                            throw zzij.zzh();
                        }
                        zzikVar.add(new String(bArr, iZza16, i24, zzie.zza));
                        iZza16 = i25;
                    }
                }
                return iZza16;
            case 27:
                i8 = i;
                if (i5 == 2) {
                    return zzgp.zza(zza(i6), i3, bArr, i8, i2, zzikVar, zzgoVar);
                }
                return i8;
            case 28:
                i8 = i;
                if (i5 == 2) {
                    int iZza18 = zzgp.zza(bArr, i8, zzgoVar);
                    int i26 = zzgoVar.zza;
                    if (i26 < 0) {
                        throw zzij.zzb();
                    }
                    if (i26 > bArr.length - iZza18) {
                        throw zzij.zza();
                    }
                    if (i26 == 0) {
                        zzikVar.add(zzgt.zza);
                    } else {
                        zzikVar.add(zzgt.zza(bArr, iZza18, i26));
                        iZza18 += i26;
                    }
                    while (iZza18 < i2) {
                        int iZza19 = zzgp.zza(bArr, iZza18, zzgoVar);
                        if (i3 != zzgoVar.zza) {
                            return iZza18;
                        }
                        iZza18 = zzgp.zza(bArr, iZza19, zzgoVar);
                        int i27 = zzgoVar.zza;
                        if (i27 < 0) {
                            throw zzij.zzb();
                        }
                        if (i27 > bArr.length - iZza18) {
                            throw zzij.zza();
                        }
                        if (i27 == 0) {
                            zzikVar.add(zzgt.zza);
                        } else {
                            zzikVar.add(zzgt.zza(bArr, iZza18, i27));
                            iZza18 += i27;
                        }
                    }
                    return iZza18;
                }
                return i8;
            case 30:
            case 44:
                i9 = i;
                if (i5 != 2) {
                    if (i5 == 0) {
                        iZza = zzgp.zza(i3, bArr, i9, i2, (zzik<?>) zzikVar, zzgoVar);
                    }
                    return i9;
                }
                iZza = zzgp.zza(bArr, i9, (zzik<?>) zzikVar, zzgoVar);
                zzib zzibVar = (zzib) t;
                zzkt zzktVar = zzibVar.zzb;
                if (zzktVar == zzkt.zza()) {
                    zzktVar = null;
                }
                zzkt zzktVar2 = (zzkt) zzke.zza(i4, zzikVar, zzc(i6), zzktVar, this.zzq);
                if (zzktVar2 != null) {
                    zzibVar.zzb = zzktVar2;
                }
                return iZza;
            case 33:
            case 47:
                i9 = i;
                if (i5 == 2) {
                    zzic zzicVar3 = (zzic) zzikVar;
                    int iZza20 = zzgp.zza(bArr, i9, zzgoVar);
                    int i28 = zzgoVar.zza + iZza20;
                    while (iZza20 < i28) {
                        iZza20 = zzgp.zza(bArr, iZza20, zzgoVar);
                        zzicVar3.zzd(zzhf.zze(zzgoVar.zza));
                    }
                    if (iZza20 == i28) {
                        return iZza20;
                    }
                    throw zzij.zza();
                }
                if (i5 == 0) {
                    zzic zzicVar4 = (zzic) zzikVar;
                    int iZza21 = zzgp.zza(bArr, i9, zzgoVar);
                    zzicVar4.zzd(zzhf.zze(zzgoVar.zza));
                    while (iZza21 < i2) {
                        int iZza22 = zzgp.zza(bArr, iZza21, zzgoVar);
                        if (i3 != zzgoVar.zza) {
                            return iZza21;
                        }
                        iZza21 = zzgp.zza(bArr, iZza22, zzgoVar);
                        zzicVar4.zzd(zzhf.zze(zzgoVar.zza));
                    }
                    return iZza21;
                }
                return i9;
            case 34:
            case 48:
                i9 = i;
                if (i5 == 2) {
                    zzix zzixVar5 = (zzix) zzikVar;
                    int iZza23 = zzgp.zza(bArr, i9, zzgoVar);
                    int i29 = zzgoVar.zza + iZza23;
                    while (iZza23 < i29) {
                        iZza23 = zzgp.zzb(bArr, iZza23, zzgoVar);
                        zzixVar5.zza(zzhf.zza(zzgoVar.zzb));
                    }
                    if (iZza23 == i29) {
                        return iZza23;
                    }
                    throw zzij.zza();
                }
                if (i5 == 0) {
                    zzix zzixVar6 = (zzix) zzikVar;
                    int iZzb3 = zzgp.zzb(bArr, i9, zzgoVar);
                    zzixVar6.zza(zzhf.zza(zzgoVar.zzb));
                    while (iZzb3 < i2) {
                        int iZza24 = zzgp.zza(bArr, iZzb3, zzgoVar);
                        if (i3 != zzgoVar.zza) {
                            return iZzb3;
                        }
                        iZzb3 = zzgp.zzb(bArr, iZza24, zzgoVar);
                        zzixVar6.zza(zzhf.zza(zzgoVar.zzb));
                    }
                    return iZzb3;
                }
                return i9;
            case 49:
                if (i5 == 3) {
                    zzkc zzkcVarZza = zza(i6);
                    int i30 = (i3 & (-8)) | 4;
                    int iZza25 = zzgp.zza(zzkcVarZza, bArr, i, i2, i30, zzgoVar);
                    byte[] bArr2 = bArr;
                    int i31 = i2;
                    int i32 = i30;
                    zzgo zzgoVar2 = zzgoVar;
                    zzikVar.add(zzgoVar2.zzc);
                    while (iZza25 < i31) {
                        int iZza26 = zzgp.zza(bArr2, iZza25, zzgoVar2);
                        if (i3 != zzgoVar2.zza) {
                            return iZza25;
                        }
                        byte[] bArr3 = bArr2;
                        int i33 = i32;
                        int i34 = i31;
                        zzgo zzgoVar3 = zzgoVar2;
                        iZza25 = zzgp.zza(zzkcVarZza, bArr3, iZza26, i34, i33, zzgoVar3);
                        zzikVar.add(zzgoVar3.zzc);
                        i32 = i33;
                        bArr2 = bArr3;
                        i31 = i34;
                        zzgoVar2 = zzgoVar3;
                    }
                    return iZza25;
                }
            default:
                return i;
        }
    }

    private final <K, V> int zza(T t, byte[] bArr, int i, int i2, int i3, long j, zzgo zzgoVar) throws IOException {
        byte[] bArr2;
        zzgo zzgoVar2;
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
        zzje<?, ?> zzjeVarZzb = this.zzs.zzb(objZzb);
        Map<?, ?> mapZza = this.zzs.zza(object);
        int iZza = zzgp.zza(bArr, i, zzgoVar);
        int i5 = zzgoVar.zza;
        if (i5 < 0 || i5 > i2 - iZza) {
            throw zzij.zza();
        }
        int i6 = i5 + iZza;
        K k = zzjeVarZzb.zzb;
        V v = zzjeVarZzb.zzd;
        while (iZza < i6) {
            int iZza2 = iZza + 1;
            int i7 = bArr[iZza];
            if (i7 < 0) {
                iZza2 = zzgp.zza(i7, bArr, iZza2, zzgoVar);
                i7 = zzgoVar.zza;
            }
            int i8 = iZza2;
            int i9 = i7 >>> 3;
            int i10 = i7 & 7;
            if (i9 == 1) {
                bArr2 = bArr;
                int i11 = i2;
                zzgoVar2 = zzgoVar;
                if (i10 == zzjeVarZzb.zza.zzb()) {
                    i4 = i11;
                    iZza = zza(bArr2, i8, i4, zzjeVarZzb.zza, (Class<?>) null, zzgoVar2);
                    k = zzgoVar2.zzc;
                } else {
                    i4 = i11;
                }
                bArr = bArr2;
                i2 = i4;
                zzgoVar = zzgoVar2;
            } else if (i9 == 2 && i10 == zzjeVarZzb.zzc.zzb()) {
                byte[] bArr3 = bArr;
                int i12 = i2;
                zzgo zzgoVar3 = zzgoVar;
                iZza = zza(bArr3, i8, i12, zzjeVarZzb.zzc, zzjeVarZzb.zzd.getClass(), zzgoVar3);
                v = (V) zzgoVar3.zzc;
                i2 = i12;
                bArr = bArr3;
            } else {
                bArr2 = bArr;
                i4 = i2;
                zzgoVar2 = zzgoVar;
            }
            iZza = zzgp.zza(i7, bArr2, i8, i4, zzgoVar2);
            k = k;
            bArr = bArr2;
            i2 = i4;
            zzgoVar = zzgoVar2;
        }
        if (iZza != i6) {
            throw zzij.zzg();
        }
        mapZza.put(k, v);
        return i6;
    }

    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzgo zzgoVar) throws IOException {
        int i9;
        int i10;
        int iZzb;
        Object object;
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(t, j, Double.valueOf(zzgp.zzc(bArr, i)));
                iZzb = i9 + 8;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 52:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(t, j, Float.valueOf(zzgp.zzd(bArr, i)));
                iZzb = i10 + 4;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzgp.zzb(bArr, i, zzgoVar);
                unsafe.putObject(t, j, Long.valueOf(zzgoVar.zzb));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzgp.zza(bArr, i, zzgoVar);
                unsafe.putObject(t, j, Integer.valueOf(zzgoVar.zza));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(t, j, Long.valueOf(zzgp.zzb(bArr, i)));
                iZzb = i9 + 8;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 57:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(t, j, Integer.valueOf(zzgp.zza(bArr, i)));
                iZzb = i10 + 4;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzgp.zzb(bArr, i, zzgoVar);
                unsafe.putObject(t, j, Boolean.valueOf(zzgoVar.zzb != 0));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzgp.zza(bArr, i, zzgoVar);
                int i11 = zzgoVar.zza;
                if (i11 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !zzlc.zza(bArr, iZza, iZza + i11)) {
                        throw zzij.zzh();
                    }
                    unsafe.putObject(t, j, new String(bArr, iZza, i11, zzie.zza));
                    iZza += i11;
                }
                unsafe.putInt(t, j2, i4);
                return iZza;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iZza2 = zzgp.zza(zza(i8), bArr, i, i2, zzgoVar);
                object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, zzgoVar.zzc);
                } else {
                    unsafe.putObject(t, j, zzie.zza(object, zzgoVar.zzc));
                }
                unsafe.putInt(t, j2, i4);
                return iZza2;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                iZzb = zzgp.zze(bArr, i, zzgoVar);
                unsafe.putObject(t, j, zzgoVar.zzc);
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZza3 = zzgp.zza(bArr, i, zzgoVar);
                int i12 = zzgoVar.zza;
                zzif zzifVarZzc = zzc(i8);
                if (zzifVarZzc == null || zzifVarZzc.zza(i12)) {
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
                iZzb = zzgp.zza(bArr, i, zzgoVar);
                unsafe.putObject(t, j, Integer.valueOf(zzhf.zze(zzgoVar.zza)));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzgp.zzb(bArr, i, zzgoVar);
                unsafe.putObject(t, j, Long.valueOf(zzhf.zza(zzgoVar.zzb)));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 68:
                if (i5 == 3) {
                    iZzb = zzgp.zza(zza(i8), bArr, i, i2, (i3 & (-8)) | 4, zzgoVar);
                    object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzgoVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzie.zza(object, zzgoVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
            default:
                return i;
        }
    }

    private final zzkc zza(int i) {
        int i2 = (i / 3) << 1;
        zzkc zzkcVar = (zzkc) this.zzd[i2];
        if (zzkcVar != null) {
            return zzkcVar;
        }
        zzkc<T> zzkcVarZza = zzjy.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zzkcVarZza;
        return zzkcVarZza;
    }

    private final Object zzb(int i) {
        return this.zzd[(i / 3) << 1];
    }

    private final zzif zzc(int i) {
        return (zzif) this.zzd[((i / 3) << 1) + 1];
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12241. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int zza(T r27, byte[] r28, int r29, int r30, int r31, com.google.android.gms.internal.measurement.zzgo r32) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjn.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzgo):int");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0088. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzkc
    public final void zza(T t, byte[] bArr, int i, int i2, zzgo zzgoVar) throws IOException {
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
        zzgoVar = zzgoVar;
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
                    iZza = zzgp.zza(i18, bArr2, iZza, zzgoVar);
                    i18 = zzgoVar.zza;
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
                                    zzla.zza(t3, j, zzgp.zzc(bArr2, i19));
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
                                    zzla.zza((Object) t3, j, zzgp.zzd(bArr2, i19));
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
                                    int iZzb2 = zzgp.zzb(bArr2, i19, zzgoVar);
                                    Unsafe unsafe3 = unsafe2;
                                    T t4 = t3;
                                    unsafe3.putLong(t4, j, zzgoVar.zzb);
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
                                    int iZza2 = zzgp.zza(bArr2, i19, zzgoVar);
                                    unsafe2.putInt(t3, j, zzgoVar.zza);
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
                                    unsafe4.putLong(t5, j, zzgp.zzb(bArr2, i19));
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
                                    unsafe2.putInt(t3, j, zzgp.zza(bArr2, i19));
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
                                    iZzb = zzgp.zzb(bArr2, i19, zzgoVar);
                                    zzla.zza(t3, j, zzgoVar.zzb != 0);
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
                                        iZzb = zzgp.zzc(bArr2, i19, zzgoVar);
                                    } else {
                                        iZzb = zzgp.zzd(bArr2, i19, zzgoVar);
                                    }
                                    unsafe2.putObject(t3, j, zzgoVar.zzc);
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
                                    iZzb = zzgp.zza(this.zza(i11), bArr2, i19, i12, zzgoVar);
                                    Object object = unsafe2.getObject(t3, j);
                                    if (object == null) {
                                        unsafe2.putObject(t3, j, zzgoVar.zzc);
                                    } else {
                                        unsafe2.putObject(t3, j, zzie.zza(object, zzgoVar.zzc));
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
                                    iZzb = zzgp.zze(bArr2, i19, zzgoVar);
                                    unsafe2.putObject(t3, j, zzgoVar.zzc);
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
                                    iZzb = zzgp.zza(bArr2, i19, zzgoVar);
                                    unsafe2.putInt(t3, j, zzgoVar.zza);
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
                                    iZzb = zzgp.zza(bArr2, i19, zzgoVar);
                                    unsafe2.putInt(t3, j, zzhf.zze(zzgoVar.zza));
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
                                    int iZzb3 = zzgp.zzb(bArr2, i19, zzgoVar);
                                    Unsafe unsafe5 = unsafe2;
                                    T t6 = t3;
                                    i11 = i24;
                                    unsafe5.putLong(t6, j, zzhf.zza(zzgoVar.zzb));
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
                                int iZza3 = this.zza(t, bArr, i6, i2, i23 == true ? 1 : 0, i14, i20, i5, i21, i22, j, zzgoVar);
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
                                        int iZza4 = zza(t, bArr, i6, i2, i5, j, zzgoVar);
                                        if (iZza4 == i6) {
                                            i5 = i5;
                                            i19 = iZza4;
                                        } else {
                                            i5 = i5;
                                            this = this;
                                            t3 = t;
                                            bArr2 = bArr;
                                            zzgoVar = zzgoVar;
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
                                    int iZza5 = zza(t, bArr, i6, i2, i10 == true ? 1 : 0, i4, i20, i21, i22, j, i5, zzgoVar);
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
                            zzik zzikVarZza = (zzik) unsafe2.getObject(t3, j);
                            if (!zzikVarZza.zza()) {
                                int size = zzikVarZza.size();
                                zzikVarZza = zzikVarZza.zza(size == 0 ? 10 : size << 1);
                                unsafe2.putObject(t3, j, zzikVarZza);
                            }
                            int iZza6 = zzgp.zza(this.zza(i5), i23 == true ? 1 : 0, bArr2, i19, i2, zzikVarZza, zzgoVar);
                            bArr2 = bArr;
                            zzgoVar = zzgoVar;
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
                int iZza7 = zzgp.zza(i3 == true ? 1 : 0, bArr, i19, i2, zze(t2), zzgoVar);
                bArr2 = bArr;
                zzgoVar = zzgoVar;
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
                throw zzij.zzg();
            }
            return;
        }
        zza(t3, bArr, i, i12, 0, zzgoVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    public final void zzc(T t) {
        int i;
        int i2 = this.zzm;
        while (true) {
            i = this.zzn;
            if (i2 >= i) {
                break;
            }
            long jZzd = zzd(this.zzl[i2]) & 1048575;
            Object objZzf = zzla.zzf(t, jZzd);
            if (objZzf != null) {
                zzla.zza(t, jZzd, this.zzs.zze(objZzf));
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

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzku<UT, UB> zzkuVar) {
        zzif zzifVarZzc;
        int i2 = this.zzc[i];
        Object objZzf = zzla.zzf(obj, zzd(i) & 1048575);
        return (objZzf == null || (zzifVarZzc = zzc(i)) == null) ? ub : (UB) zza(i, i2, this.zzs.zza(objZzf), zzifVarZzc, ub, zzkuVar);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzif zzifVar, UB ub, zzku<UT, UB> zzkuVar) {
        zzje<?, ?> zzjeVarZzb = this.zzs.zzb(zzb(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzifVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzkuVar.zza();
                }
                zzhb zzhbVarZzc = zzgt.zzc(zzjb.zza(zzjeVarZzb, next.getKey(), next.getValue()));
                try {
                    zzjb.zza(zzhbVarZzc.zzb(), zzjeVarZzb, next.getKey(), next.getValue());
                    zzkuVar.zza(ub, i2, zzhbVarZzc.zza());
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
    /* JADX WARN: Type inference failed for: r15v21, types: [com.google.android.gms.internal.measurement.zzkc] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v7, types: [com.google.android.gms.internal.measurement.zzkc] */
    @Override // com.google.android.gms.internal.measurement.zzkc
    public final boolean zzd(T t) {
        int i;
        int i2;
        zzjn<T> zzjnVar;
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
                zzjnVar = this;
                t2 = t;
                if (!zzjnVar.zza(t2, i7, i, i2, i11)) {
                    return false;
                }
            } else {
                zzjnVar = this;
                t2 = t;
            }
            int i12 = (267386880 & iZzd) >>> 20;
            if (i12 == 9 || i12 == 17) {
                if (zzjnVar.zza(t2, i7, i, i2, i11) && !zza(t2, iZzd, zzjnVar.zza(i7))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) zzla.zzf(t2, iZzd & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Zza = zzjnVar.zza(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!Zza.zzd(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (i12 == 60 || i12 == 68) {
                if (zzjnVar.zza(t2, i8, i7) && !zza(t2, iZzd, zzjnVar.zza(i7))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) zzla.zzf(t2, iZzd & 1048575);
                if (list.isEmpty()) {
                    Zza = zzjnVar.zza(i7);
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
                Map<?, ?> mapZzc = zzjnVar.zzs.zzc(zzla.zzf(t2, iZzd & 1048575));
                if (mapZzc.isEmpty()) {
                    continue;
                } else if (zzjnVar.zzs.zzb(zzjnVar.zzb(i7)).zzc.zza() == zzlo.MESSAGE) {
                    ?? Zza2 = 0;
                    for (Object obj : mapZzc.values()) {
                        if (Zza2 == 0) {
                            Zza2 = Zza2;
                            Zza2 = zzjy.zza().zza((Class) obj.getClass());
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
            this = zzjnVar;
            t = t2;
            i4 = i;
            i6 = i2;
        }
        zzjn<T> zzjnVar2 = this;
        return !zzjnVar2.zzh || zzjnVar2.zzr.zza(t).zzf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzkc zzkcVar) {
        return zzkcVar.zzd(zzla.zzf(obj, i & 1048575));
    }

    private static void zza(int i, Object obj, zzln zzlnVar) throws IOException {
        if (obj instanceof String) {
            zzlnVar.zza(i, (String) obj);
        } else {
            zzlnVar.zza(i, (zzgt) obj);
        }
    }

    private final void zza(Object obj, int i, zzjz zzjzVar) throws IOException {
        if (zzf(i)) {
            zzla.zza(obj, i & 1048575, zzjzVar.zzm());
        } else if (this.zzi) {
            zzla.zza(obj, i & 1048575, zzjzVar.zzl());
        } else {
            zzla.zza(obj, i & 1048575, zzjzVar.zzn());
        }
    }

    private final int zzd(int i) {
        return this.zzc[i + 1];
    }

    private final int zze(int i) {
        return this.zzc[i + 2];
    }

    private static <T> double zzb(T t, long j) {
        return ((Double) zzla.zzf(t, j)).doubleValue();
    }

    private static <T> float zzc(T t, long j) {
        return ((Float) zzla.zzf(t, j)).floatValue();
    }

    private static <T> int zzd(T t, long j) {
        return ((Integer) zzla.zzf(t, j)).intValue();
    }

    private static <T> long zze(T t, long j) {
        return ((Long) zzla.zzf(t, j)).longValue();
    }

    private static <T> boolean zzf(T t, long j) {
        return ((Boolean) zzla.zzf(t, j)).booleanValue();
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
            return ((1 << (iZze >>> 20)) & zzla.zza(t, j)) != 0;
        }
        int iZzd = zzd(i);
        long j2 = iZzd & 1048575;
        switch ((iZzd & 267386880) >>> 20) {
            case 0:
                return zzla.zze(t, j2) != 0.0d;
            case 1:
                return zzla.zzd(t, j2) != 0.0f;
            case 2:
                return zzla.zzb(t, j2) != 0;
            case 3:
                return zzla.zzb(t, j2) != 0;
            case 4:
                return zzla.zza(t, j2) != 0;
            case 5:
                return zzla.zzb(t, j2) != 0;
            case 6:
                return zzla.zza(t, j2) != 0;
            case 7:
                return zzla.zzc(t, j2);
            case 8:
                Object objZzf = zzla.zzf(t, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzgt) {
                    return !zzgt.zza.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzla.zzf(t, j2) != null;
            case 10:
                return !zzgt.zza.equals(zzla.zzf(t, j2));
            case 11:
                return zzla.zza(t, j2) != 0;
            case 12:
                return zzla.zza(t, j2) != 0;
            case 13:
                return zzla.zza(t, j2) != 0;
            case 14:
                return zzla.zzb(t, j2) != 0;
            case 15:
                return zzla.zza(t, j2) != 0;
            case 16:
                return zzla.zzb(t, j2) != 0;
            case 17:
                return zzla.zzf(t, j2) != null;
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
        zzla.zza((Object) t, j, (1 << (iZze >>> 20)) | zzla.zza(t, j));
    }

    private final boolean zza(T t, int i, int i2) {
        return zzla.zza(t, (long) (zze(i2) & 1048575)) == i;
    }

    private final void zzb(T t, int i, int i2) {
        zzla.zza((Object) t, zze(i2) & 1048575, i);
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
