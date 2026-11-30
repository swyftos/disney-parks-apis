package com.google.android.gms.internal.vision;

import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.flac.FlacConstants;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.PinConfig;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes30.dex */
final class zzko<T> implements zzlc<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzma.zzc();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzkk zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final boolean zzk;
    private final int[] zzl;
    private final int zzm;
    private final int zzn;
    private final zzks zzo;
    private final zzju zzp;
    private final zzlu<?, ?> zzq;
    private final zziq<?> zzr;
    private final zzkh zzs;

    private zzko(int[] iArr, Object[] objArr, int i, int i2, zzkk zzkkVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzks zzksVar, zzju zzjuVar, zzlu<?, ?> zzluVar, zziq<?> zziqVar, zzkh zzkhVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzkkVar instanceof zzjb;
        this.zzj = z;
        this.zzh = zziqVar != null && zziqVar.zza(zzkkVar);
        this.zzk = false;
        this.zzl = iArr2;
        this.zzm = i3;
        this.zzn = i4;
        this.zzo = zzksVar;
        this.zzp = zzjuVar;
        this.zzq = zzluVar;
        this.zzr = zziqVar;
        this.zzg = zzkkVar;
        this.zzs = zzkhVar;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0274  */
    /* JADX WARN: Code duplicated, block: B:127:0x0278  */
    /* JADX WARN: Code duplicated, block: B:130:0x0292  */
    /* JADX WARN: Code duplicated, block: B:131:0x0295  */
    /* JADX WARN: Code duplicated, block: B:179:0x0381  */
    static <T> zzko<T> zza(Class<T> cls, zzki zzkiVar, zzks zzksVar, zzju zzjuVar, zzlu<?, ?> zzluVar, zziq<?> zziqVar, zzkh zzkhVar) {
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
        if (!(zzkiVar instanceof zzla)) {
            ((zzlr) zzkiVar).zza();
            int i26 = zzkz.zza;
            throw new NoSuchMethodError();
        }
        zzla zzlaVar = (zzla) zzkiVar;
        int i27 = 0;
        boolean z = zzlaVar.zza() == zzkz.zzb;
        String strZzd = zzlaVar.zzd();
        int length = strZzd.length();
        if (strZzd.charAt(0) >= 55296) {
            int i28 = 1;
            while (true) {
                i = i28 + 1;
                if (strZzd.charAt(i28) < 55296) {
                    break;
                }
                i28 = i;
            }
        } else {
            i = 1;
        }
        int i29 = i + 1;
        int iCharAt5 = strZzd.charAt(i);
        if (iCharAt5 >= 55296) {
            int i30 = iCharAt5 & 8191;
            int i31 = 13;
            while (true) {
                i25 = i29 + 1;
                cCharAt13 = strZzd.charAt(i29);
                if (cCharAt13 < 55296) {
                    break;
                }
                i30 |= (cCharAt13 & 8191) << i31;
                i31 += 13;
                i29 = i25;
            }
            iCharAt5 = i30 | (cCharAt13 << i31);
            i29 = i25;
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
            int i32 = i29 + 1;
            int iCharAt6 = strZzd.charAt(i29);
            if (iCharAt6 >= 55296) {
                int i33 = iCharAt6 & 8191;
                int i34 = 13;
                while (true) {
                    i11 = i32 + 1;
                    cCharAt8 = strZzd.charAt(i32);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i33 |= (cCharAt8 & 8191) << i34;
                    i34 += 13;
                    i32 = i11;
                }
                iCharAt6 = i33 | (cCharAt8 << i34);
                i32 = i11;
            }
            int i35 = i32 + 1;
            int iCharAt7 = strZzd.charAt(i32);
            if (iCharAt7 >= 55296) {
                int i36 = iCharAt7 & 8191;
                int i37 = 13;
                while (true) {
                    i10 = i35 + 1;
                    cCharAt7 = strZzd.charAt(i35);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt7 & 8191) << i37;
                    i37 += 13;
                    i35 = i10;
                }
                iCharAt7 = i36 | (cCharAt7 << i37);
                i35 = i10;
            }
            int i38 = i35 + 1;
            iCharAt = strZzd.charAt(i35);
            if (iCharAt >= 55296) {
                int i39 = iCharAt & 8191;
                int i40 = 13;
                while (true) {
                    i9 = i38 + 1;
                    cCharAt6 = strZzd.charAt(i38);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt6 & 8191) << i40;
                    i40 += 13;
                    i38 = i9;
                }
                iCharAt = i39 | (cCharAt6 << i40);
                i38 = i9;
            }
            int i41 = i38 + 1;
            iCharAt2 = strZzd.charAt(i38);
            if (iCharAt2 >= 55296) {
                int i42 = iCharAt2 & 8191;
                int i43 = 13;
                while (true) {
                    i8 = i41 + 1;
                    cCharAt5 = strZzd.charAt(i41);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt5 & 8191) << i43;
                    i43 += 13;
                    i41 = i8;
                }
                iCharAt2 = i42 | (cCharAt5 << i43);
                i41 = i8;
            }
            int i44 = i41 + 1;
            iCharAt3 = strZzd.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i7 = i44 + 1;
                    cCharAt4 = strZzd.charAt(i44);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt4 & 8191) << i46;
                    i46 += 13;
                    i44 = i7;
                }
                iCharAt3 = i45 | (cCharAt4 << i46);
                i44 = i7;
            }
            int i47 = i44 + 1;
            int iCharAt8 = strZzd.charAt(i44);
            if (iCharAt8 >= 55296) {
                int i48 = iCharAt8 & 8191;
                int i49 = 13;
                while (true) {
                    i6 = i47 + 1;
                    cCharAt3 = strZzd.charAt(i47);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt3 & 8191) << i49;
                    i49 += 13;
                    i47 = i6;
                }
                iCharAt8 = i48 | (cCharAt3 << i49);
                i47 = i6;
            }
            int i50 = i47 + 1;
            int iCharAt9 = strZzd.charAt(i47);
            if (iCharAt9 >= 55296) {
                int i51 = iCharAt9 & 8191;
                int i52 = 13;
                while (true) {
                    i5 = i50 + 1;
                    cCharAt2 = strZzd.charAt(i50);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt2 & 8191) << i52;
                    i52 += 13;
                    i50 = i5;
                }
                iCharAt9 = i51 | (cCharAt2 << i52);
                i50 = i5;
            }
            int i53 = i50 + 1;
            iCharAt4 = strZzd.charAt(i50);
            if (iCharAt4 >= 55296) {
                int i54 = iCharAt4 & 8191;
                int i55 = i53;
                int i56 = 13;
                while (true) {
                    i4 = i55 + 1;
                    cCharAt = strZzd.charAt(i55);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i54 |= (cCharAt & 8191) << i56;
                    i56 += 13;
                    i55 = i4;
                }
                iCharAt4 = i54 | (cCharAt << i56);
                i53 = i4;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i2 = (iCharAt6 << 1) + iCharAt7;
            i3 = iCharAt8;
            iArr = iArr2;
            i27 = iCharAt6;
            i29 = i53;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzlaVar.zze();
        Class<?> cls2 = zzlaVar.zzc().getClass();
        int[] iArr3 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 << 1];
        int i57 = i3 + iCharAt4;
        int i58 = i57;
        int i59 = iCharAt4;
        int i60 = 0;
        int i61 = 0;
        while (i29 < length) {
            int i62 = i29 + 1;
            int iCharAt10 = strZzd.charAt(i29);
            zzla zzlaVar2 = zzlaVar;
            if (iCharAt10 >= 55296) {
                int i63 = iCharAt10 & 8191;
                int i64 = i62;
                int i65 = 13;
                while (true) {
                    i24 = i64 + 1;
                    cCharAt12 = strZzd.charAt(i64);
                    i12 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt12 & 8191) << i65;
                    i65 += 13;
                    i64 = i24;
                    length = i12;
                }
                iCharAt10 = i63 | (cCharAt12 << i65);
                i13 = i24;
            } else {
                i12 = length;
                i13 = i62;
            }
            int i66 = i13 + 1;
            int iCharAt11 = strZzd.charAt(i13);
            if (iCharAt11 >= 55296) {
                int i67 = iCharAt11 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i22 = i68 + 1;
                    cCharAt11 = strZzd.charAt(i68);
                    i23 = i67;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i67 = i23 | ((cCharAt11 & 8191) << i69);
                    i69 += 13;
                    i68 = i22;
                }
                iCharAt11 = i23 | (cCharAt11 << i69);
                i14 = i22;
            } else {
                i14 = i66;
            }
            int i70 = i27;
            int i71 = iCharAt11 & 255;
            int i72 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i60] = i61;
                i60++;
            }
            int[] iArr4 = iArr3;
            if (i71 >= 51) {
                int i73 = i14 + 1;
                int iCharAt12 = strZzd.charAt(i14);
                char c = 55296;
                if (iCharAt12 >= 55296) {
                    int i74 = iCharAt12 & 8191;
                    int i75 = 13;
                    while (true) {
                        i21 = i73 + 1;
                        cCharAt10 = strZzd.charAt(i73);
                        if (cCharAt10 < c) {
                            break;
                        }
                        i74 |= (cCharAt10 & 8191) << i75;
                        i75 += 13;
                        i73 = i21;
                        c = 55296;
                    }
                    iCharAt12 = i74 | (cCharAt10 << i75);
                    i73 = i21;
                }
                int i76 = i71 - 51;
                int i77 = iCharAt12;
                if (i76 == 9 || i76 == 17) {
                    i18 = i2 + 1;
                    objArr[((i61 / 3) << 1) + 1] = objArrZze[i2];
                } else {
                    if (i76 == 12 && !z) {
                        i18 = i2 + 1;
                        objArr[((i61 / 3) << 1) + 1] = objArrZze[i2];
                    }
                    i19 = i77 << 1;
                    obj = objArrZze[i19];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZze[i19] = fieldZza2;
                    }
                    int i78 = i73;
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
                    i15 = i78;
                }
                i2 = i18;
                i19 = i77 << 1;
                obj = objArrZze[i19];
                if (obj instanceof Field) {
                    fieldZza2 = (Field) obj;
                } else {
                    fieldZza2 = zza(cls2, (String) obj);
                    objArrZze[i19] = fieldZza2;
                }
                int i79 = i73;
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
                i15 = i79;
            } else {
                int i80 = i2 + 1;
                Field fieldZza4 = zza(cls2, (String) objArrZze[i2]);
                if (i71 == 9 || i71 == 17) {
                    objArr[((i61 / 3) << 1) + 1] = fieldZza4.getType();
                } else {
                    if (i71 == 27 || i71 == 49) {
                        i2 += 2;
                        objArr[((i61 / 3) << 1) + 1] = objArrZze[i80];
                    } else if (i71 == 12 || i71 == 30 || i71 == 44) {
                        if (!z) {
                            i2 += 2;
                            objArr[((i61 / 3) << 1) + 1] = objArrZze[i80];
                        }
                    } else if (i71 == 50) {
                        int i81 = i59 + 1;
                        iArr[i59] = i61;
                        int i82 = (i61 / 3) << 1;
                        int i83 = i2 + 2;
                        objArr[i82] = objArrZze[i80];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr[i82 + 1] = objArrZze[i83];
                            i2 += 3;
                        } else {
                            i2 = i83;
                        }
                        i59 = i81;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                    if ((iCharAt11 & 4096) == 4096 || i71 > 17) {
                        iObjectFieldOffset2 = 1048575;
                        i15 = i14;
                        i16 = 0;
                    } else {
                        int i84 = i14 + 1;
                        int iCharAt13 = strZzd.charAt(i14);
                        if (iCharAt13 >= 55296) {
                            int i85 = iCharAt13 & 8191;
                            int i86 = 13;
                            while (true) {
                                i15 = i84 + 1;
                                cCharAt9 = strZzd.charAt(i84);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i85 |= (cCharAt9 & 8191) << i86;
                                i86 += 13;
                                i84 = i15;
                            }
                            iCharAt13 = i85 | (cCharAt9 << i86);
                        } else {
                            i15 = i84;
                        }
                        int i87 = (i70 << 1) + (iCharAt13 / 32);
                        Object obj3 = objArrZze[i87];
                        if (obj3 instanceof Field) {
                            fieldZza = (Field) obj3;
                        } else {
                            fieldZza = zza(cls2, (String) obj3);
                            objArrZze[i87] = fieldZza;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                        i16 = iCharAt13 % 32;
                    }
                    if (i71 >= 18 && i71 <= 49) {
                        iArr[i58] = iObjectFieldOffset;
                        i58++;
                    }
                    i17 = iObjectFieldOffset;
                }
                i2 = i80;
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
                if (i71 >= 18) {
                    iArr[i58] = iObjectFieldOffset;
                    i58++;
                }
                i17 = iObjectFieldOffset;
            }
            int i88 = i61 + 1;
            iArr4[i61] = i72;
            int i89 = i61 + 2;
            int i90 = iObjectFieldOffset2;
            iArr4[i88] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i71 << 20) | i17;
            i61 += 3;
            iArr4[i89] = (i16 << 20) | i90;
            i27 = i70;
            zzlaVar = zzlaVar2;
            length = i12;
            i29 = i15;
            iArr3 = iArr4;
            strZzd = strZzd;
        }
        return new zzko<>(iArr3, objArr, iCharAt, iCharAt2, zzlaVar.zzc(), z, false, iArr, iCharAt4, i57, zzksVar, zzjuVar, zzluVar, zziqVar, zzkhVar);
    }

    private final zzjg zzc(int i) {
        return (zzjg) this.zzd[((i / 3) << 1) + 1];
    }

    private static zzlx zze(Object obj) {
        zzjb zzjbVar = (zzjb) obj;
        zzlx zzlxVar = zzjbVar.zzb;
        if (zzlxVar != zzlx.zza()) {
            return zzlxVar;
        }
        zzlx zzlxVarZzb = zzlx.zzb();
        zzjbVar.zzb = zzlxVarZzb;
        return zzlxVarZzb;
    }

    private static boolean zzf(int i) {
        return (i & 536870912) != 0;
    }

    private final int zzg(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzb(i, 0);
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final void zzb(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzd = zzd(i);
            long j = 1048575 & iZzd;
            int i2 = this.zzc[i];
            switch ((iZzd & 267386880) >>> 20) {
                case 0:
                    if (zza((Object) t2, i)) {
                        zzma.zza(t, j, zzma.zze(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 1:
                    if (zza((Object) t2, i)) {
                        zzma.zza((Object) t, j, zzma.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 2:
                    if (zza((Object) t2, i)) {
                        zzma.zza((Object) t, j, zzma.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 3:
                    if (zza((Object) t2, i)) {
                        zzma.zza((Object) t, j, zzma.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 4:
                    if (zza((Object) t2, i)) {
                        zzma.zza((Object) t, j, zzma.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 5:
                    if (zza((Object) t2, i)) {
                        zzma.zza((Object) t, j, zzma.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 6:
                    if (zza((Object) t2, i)) {
                        zzma.zza((Object) t, j, zzma.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 7:
                    if (zza((Object) t2, i)) {
                        zzma.zza(t, j, zzma.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 8:
                    if (zza((Object) t2, i)) {
                        zzma.zza(t, j, zzma.zzf(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zza((Object) t2, i)) {
                        zzma.zza(t, j, zzma.zzf(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 11:
                    if (zza((Object) t2, i)) {
                        zzma.zza((Object) t, j, zzma.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 12:
                    if (zza((Object) t2, i)) {
                        zzma.zza((Object) t, j, zzma.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 13:
                    if (zza((Object) t2, i)) {
                        zzma.zza((Object) t, j, zzma.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 14:
                    if (zza((Object) t2, i)) {
                        zzma.zza((Object) t, j, zzma.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 15:
                    if (zza((Object) t2, i)) {
                        zzma.zza((Object) t, j, zzma.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 16:
                    if (zza((Object) t2, i)) {
                        zzma.zza((Object) t, j, zzma.zzb(t2, j));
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
                case Player.COMMAND_SET_DEVICE_VOLUME /* 25 */:
                case 26:
                case 27:
                case Player.COMMAND_GET_TEXT /* 28 */:
                case 29:
                case Player.COMMAND_GET_TRACK_INFOS /* 30 */:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                case 39:
                case 40:
                case 41:
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzp.zza(t, t2, j);
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    zzle.zza(this.zzs, t, t2, j);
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
                        zzma.zza(t, j, zzma.zzf(t2, j));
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
                        zzma.zza(t, j, zzma.zzf(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzle.zza(this.zzq, t, t2);
        if (this.zzh) {
            zzle.zza(this.zzr, t, t2);
        }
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
    /* JADX WARN: Type inference failed for: r15v21, types: [com.google.android.gms.internal.vision.zzlc] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v7, types: [com.google.android.gms.internal.vision.zzlc] */
    @Override // com.google.android.gms.internal.vision.zzlc
    public final boolean zzd(T t) {
        int i;
        int i2;
        zzko<T> zzkoVar;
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
                zzkoVar = this;
                t2 = t;
                if (!zzkoVar.zza(t2, i7, i, i2, i11)) {
                    return false;
                }
            } else {
                zzkoVar = this;
                t2 = t;
            }
            int i12 = (267386880 & iZzd) >>> 20;
            if (i12 == 9 || i12 == 17) {
                if (zzkoVar.zza(t2, i7, i, i2, i11) && !zza(t2, iZzd, zzkoVar.zza(i7))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) zzma.zzf(t2, iZzd & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Zza = zzkoVar.zza(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!Zza.zzd(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (i12 == 60 || i12 == 68) {
                if (zzkoVar.zza(t2, i8, i7) && !zza(t2, iZzd, zzkoVar.zza(i7))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) zzma.zzf(t2, iZzd & 1048575);
                if (list.isEmpty()) {
                    Zza = zzkoVar.zza(i7);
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
                Map<?, ?> mapZzc = zzkoVar.zzs.zzc(zzma.zzf(t2, iZzd & 1048575));
                if (mapZzc.isEmpty()) {
                    continue;
                } else if (zzkoVar.zzs.zzb(zzkoVar.zzb(i7)).zzc.zza() == zzmo.MESSAGE) {
                    ?? Zza2 = 0;
                    for (Object obj : mapZzc.values()) {
                        if (Zza2 == 0) {
                            Zza2 = Zza2;
                            Zza2 = zzky.zza().zza((Class) obj.getClass());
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
            this = zzkoVar;
            t = t2;
            i4 = i;
            i6 = i2;
        }
        zzko<T> zzkoVar2 = this;
        return !zzkoVar2.zzh || zzkoVar2.zzr.zza(t).zzf();
    }

    private static <T> boolean zzf(T t, long j) {
        return ((Boolean) zzma.zzf(t, j)).booleanValue();
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final void zzc(T t) {
        int i;
        int i2 = this.zzm;
        while (true) {
            i = this.zzn;
            if (i2 >= i) {
                break;
            }
            long jZzd = zzd(this.zzl[i2]) & 1048575;
            Object objZzf = zzma.zzf(t, jZzd);
            if (objZzf != null) {
                zzma.zza(t, jZzd, this.zzs.zze(objZzf));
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

    private final int zze(int i) {
        return this.zzc[i + 2];
    }

    private static <T> long zze(T t, long j) {
        return ((Long) zzma.zzf(t, j)).longValue();
    }

    private static <T> float zzc(T t, long j) {
        return ((Float) zzma.zzf(t, j)).floatValue();
    }

    private final boolean zzc(T t, T t2, int i) {
        return zza((Object) t, i) == zza((Object) t2, i);
    }

    private final int zzd(int i) {
        return this.zzc[i + 1];
    }

    private static <T> int zzd(T t, long j) {
        return ((Integer) zzma.zzf(t, j)).intValue();
    }

    private final void zzb(T t, T t2, int i) {
        int iZzd = zzd(i);
        int i2 = this.zzc[i];
        long j = iZzd & 1048575;
        if (zza(t2, i2, i)) {
            Object objZzf = zza(t, i2, i) ? zzma.zzf(t, j) : null;
            Object objZzf2 = zzma.zzf(t2, j);
            if (objZzf != null && objZzf2 != null) {
                zzma.zza(t, j, zzjf.zza(objZzf, objZzf2));
                zzb(t, i2, i);
            } else if (objZzf2 != null) {
                zzma.zza(t, j, objZzf2);
                zzb(t, i2, i);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:210:0x04d9 A[PHI: r4
  0x04d9: PHI (r4v4 int) = 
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
  (r4v11 int)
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
 binds: [B:204:0x04c0, B:368:0x08ae, B:365:0x08a5, B:359:0x088a, B:356:0x0879, B:353:0x086a, B:350:0x085d, B:347:0x0850, B:344:0x0846, B:341:0x083d, B:338:0x0830, B:335:0x0823, B:332:0x0810, B:311:0x072a, B:308:0x0714, B:305:0x06fe, B:302:0x06e8, B:299:0x06d2, B:296:0x06bc, B:293:0x06a6, B:290:0x0690, B:287:0x067b, B:284:0x0666, B:281:0x0651, B:278:0x063c, B:275:0x0627, B:271:0x060f, B:266:0x05da, B:267:0x05dc, B:263:0x05cd, B:260:0x05bd, B:257:0x05ad, B:254:0x059d, B:251:0x0591, B:248:0x0585, B:245:0x0579, B:239:0x055b, B:236:0x0548, B:233:0x0537, B:230:0x0528, B:227:0x0519, B:225:0x0513, B:223:0x050c, B:220:0x0501, B:217:0x04f2, B:214:0x04e3, B:209:0x04d8, B:207:0x04c8] A[DONT_GENERATE, DONT_INLINE]] */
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
    @Override // com.google.android.gms.internal.vision.zzlc
    public final int zzb(T t) {
        int i;
        int i2;
        boolean z;
        int iZzd;
        int iZzb;
        int iZzj;
        int iZzi;
        int iZze;
        int iZzg;
        int iZzb2;
        int iZzi2;
        int iZze2;
        int iZzg2;
        int i3 = 267386880;
        int i4 = 1048575;
        int i5 = 0;
        if (this.zzj) {
            Unsafe unsafe = zzb;
            int i6 = 0;
            int i7 = 0;
            while (i6 < this.zzc.length) {
                int iZzd2 = zzd(i6);
                int i8 = (iZzd2 & i3) >>> 20;
                int i9 = i3;
                int i10 = this.zzc[i6];
                long j = iZzd2 & 1048575;
                if (i8 >= zziv.zza.zza() && i8 <= zziv.zzb.zza()) {
                    int i11 = this.zzc[i6 + 2];
                }
                switch (i8) {
                    case 0:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzb(i10, 0.0d);
                            i7 += iZzb2;
                        }
                        break;
                    case 1:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzb(i10, BitmapDescriptorFactory.HUE_RED);
                            i7 += iZzb2;
                        }
                        break;
                    case 2:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzd(i10, zzma.zzb(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 3:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zze(i10, zzma.zzb(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 4:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzf(i10, zzma.zza(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 5:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzg(i10, 0L);
                            i7 += iZzb2;
                        }
                        break;
                    case 6:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzi(i10, 0);
                            i7 += iZzb2;
                        }
                        break;
                    case 7:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzb(i10, true);
                            i7 += iZzb2;
                        }
                        break;
                    case 8:
                        if (zza((Object) t, i6)) {
                            Object objZzf = zzma.zzf(t, j);
                            if (objZzf instanceof zzht) {
                                iZzb2 = zzii.zzc(i10, (zzht) objZzf);
                            } else {
                                iZzb2 = zzii.zzb(i10, (String) objZzf);
                            }
                            i7 += iZzb2;
                        }
                        break;
                    case 9:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzle.zza(i10, zzma.zzf(t, j), zza(i6));
                            i7 += iZzb2;
                        }
                        break;
                    case 10:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzc(i10, (zzht) zzma.zzf(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 11:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzg(i10, zzma.zza(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 12:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzk(i10, zzma.zza(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 13:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzj(i10, 0);
                            i7 += iZzb2;
                        }
                        break;
                    case 14:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzh(i10, 0L);
                            i7 += iZzb2;
                        }
                        break;
                    case 15:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzh(i10, zzma.zza(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 16:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzf(i10, zzma.zzb(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 17:
                        if (zza((Object) t, i6)) {
                            iZzb2 = zzii.zzc(i10, (zzkk) zzma.zzf(t, j), zza(i6));
                            i7 += iZzb2;
                        }
                        break;
                    case 18:
                        iZzb2 = zzle.zzi(i10, zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case 19:
                        iZzb2 = zzle.zzh(i10, zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case 20:
                        iZzb2 = zzle.zza(i10, (List<Long>) zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case 21:
                        iZzb2 = zzle.zzb(i10, (List<Long>) zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case 22:
                        iZzb2 = zzle.zze(i10, zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case 23:
                        iZzb2 = zzle.zzi(i10, zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case 24:
                        iZzb2 = zzle.zzh(i10, zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case Player.COMMAND_SET_DEVICE_VOLUME /* 25 */:
                        iZzb2 = zzle.zzj(i10, zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case 26:
                        iZzb2 = zzle.zza(i10, zza(t, j));
                        i7 += iZzb2;
                        break;
                    case 27:
                        iZzb2 = zzle.zza(i10, zza(t, j), zza(i6));
                        i7 += iZzb2;
                        break;
                    case Player.COMMAND_GET_TEXT /* 28 */:
                        iZzb2 = zzle.zzb(i10, zza(t, j));
                        i7 += iZzb2;
                        break;
                    case 29:
                        iZzb2 = zzle.zzf(i10, zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case Player.COMMAND_GET_TRACK_INFOS /* 30 */:
                        iZzb2 = zzle.zzd(i10, zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case 31:
                        iZzb2 = zzle.zzh(i10, zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case 32:
                        iZzb2 = zzle.zzi(i10, zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case 33:
                        iZzb2 = zzle.zzg(i10, zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case 34:
                        iZzb2 = zzle.zzc(i10, zza(t, j), false);
                        i7 += iZzb2;
                        break;
                    case 35:
                        iZzi2 = zzle.zzi((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                        iZzi2 = zzle.zzh((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                        iZzi2 = zzle.zza((List<Long>) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                        iZzi2 = zzle.zzb((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case 39:
                        iZzi2 = zzle.zze((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case 40:
                        iZzi2 = zzle.zzi((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case 41:
                        iZzi2 = zzle.zzh((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                        iZzi2 = zzle.zzj((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case 43:
                        iZzi2 = zzle.zzf((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case 44:
                        iZzi2 = zzle.zzd((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case 45:
                        iZzi2 = zzle.zzh((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case 46:
                        iZzi2 = zzle.zzi((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case 47:
                        iZzi2 = zzle.zzg((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case 48:
                        iZzi2 = zzle.zzc((List) unsafe.getObject(t, j));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i7 += iZzb2;
                        }
                        break;
                    case 49:
                        iZzb2 = zzle.zzb(i10, (List<zzkk>) zza(t, j), zza(i6));
                        i7 += iZzb2;
                        break;
                    case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                        iZzb2 = this.zzs.zza(i10, zzma.zzf(t, j), zzb(i6));
                        i7 += iZzb2;
                        break;
                    case 51:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzb(i10, 0.0d);
                            i7 += iZzb2;
                        }
                        break;
                    case 52:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzb(i10, BitmapDescriptorFactory.HUE_RED);
                            i7 += iZzb2;
                        }
                        break;
                    case 53:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzd(i10, zze(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 54:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zze(i10, zze(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 55:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzf(i10, zzd(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 56:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzg(i10, 0L);
                            i7 += iZzb2;
                        }
                        break;
                    case 57:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzi(i10, 0);
                            i7 += iZzb2;
                        }
                        break;
                    case 58:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzb(i10, true);
                            i7 += iZzb2;
                        }
                        break;
                    case 59:
                        if (zza(t, i10, i6)) {
                            Object objZzf2 = zzma.zzf(t, j);
                            if (objZzf2 instanceof zzht) {
                                iZzb2 = zzii.zzc(i10, (zzht) objZzf2);
                            } else {
                                iZzb2 = zzii.zzb(i10, (String) objZzf2);
                            }
                            i7 += iZzb2;
                        }
                        break;
                    case 60:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzle.zza(i10, zzma.zzf(t, j), zza(i6));
                            i7 += iZzb2;
                        }
                        break;
                    case 61:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzc(i10, (zzht) zzma.zzf(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 62:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzg(i10, zzd(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 63:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzk(i10, zzd(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 64:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzj(i10, 0);
                            i7 += iZzb2;
                        }
                        break;
                    case 65:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzh(i10, 0L);
                            i7 += iZzb2;
                        }
                        break;
                    case 66:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzh(i10, zzd(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 67:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzf(i10, zze(t, j));
                            i7 += iZzb2;
                        }
                        break;
                    case 68:
                        if (zza(t, i10, i6)) {
                            iZzb2 = zzii.zzc(i10, (zzkk) zzma.zzf(t, j), zza(i6));
                            i7 += iZzb2;
                        }
                        break;
                }
                i6 += 3;
                i3 = i9;
            }
            return i7 + zza((zzlu) this.zzq, (Object) t);
        }
        Unsafe unsafe2 = zzb;
        int i12 = 1048575;
        int i13 = 0;
        int iZzb3 = 0;
        int i14 = 0;
        while (i13 < this.zzc.length) {
            int iZzd3 = zzd(i13);
            int[] iArr = this.zzc;
            int i15 = iArr[i13];
            int i16 = i4;
            int i17 = (iZzd3 & 267386880) >>> 20;
            if (i17 <= 17) {
                int i18 = iArr[i13 + 2];
                int i19 = i18 & i16;
                i = 1 << (i18 >>> 20);
                if (i19 != i12) {
                    i14 = unsafe2.getInt(t, i19);
                    i12 = i19;
                }
            } else {
                i = 0;
            }
            long j2 = iZzd3 & i16;
            switch (i17) {
                case 0:
                    i2 = 0;
                    z = false;
                    if ((i & i14) != 0) {
                        iZzb3 += zzii.zzb(i15, 0.0d);
                    }
                    break;
                case 1:
                    i2 = 0;
                    if ((i & i14) != 0) {
                        z = false;
                        iZzb3 += zzii.zzb(i15, BitmapDescriptorFactory.HUE_RED);
                    } else {
                        z = false;
                    }
                    break;
                case 2:
                    i2 = 0;
                    if ((i & i14) != 0) {
                        iZzd = zzii.zzd(i15, unsafe2.getLong(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 3:
                    i2 = 0;
                    if ((i & i14) != 0) {
                        iZzd = zzii.zze(i15, unsafe2.getLong(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 4:
                    i2 = 0;
                    if ((i & i14) != 0) {
                        iZzd = zzii.zzf(i15, unsafe2.getInt(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 5:
                    i2 = 0;
                    if ((i & i14) != 0) {
                        iZzd = zzii.zzg(i15, 0L);
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 6:
                    if ((i & i14) != 0) {
                        i2 = 0;
                        iZzd = zzii.zzi(i15, 0);
                        iZzb3 += iZzd;
                    } else {
                        i2 = 0;
                    }
                    z = false;
                    break;
                case 7:
                    if ((i & i14) != 0) {
                        iZzb = zzii.zzb(i15, true);
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 8:
                    if ((i & i14) != 0) {
                        Object object = unsafe2.getObject(t, j2);
                        if (object instanceof zzht) {
                            iZzb = zzii.zzc(i15, (zzht) object);
                        } else {
                            iZzb = zzii.zzb(i15, (String) object);
                        }
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 9:
                    if ((i & i14) != 0) {
                        iZzb = zzle.zza(i15, unsafe2.getObject(t, j2), zza(i13));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 10:
                    if ((i & i14) != 0) {
                        iZzb = zzii.zzc(i15, (zzht) unsafe2.getObject(t, j2));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 11:
                    if ((i & i14) != 0) {
                        iZzb = zzii.zzg(i15, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 12:
                    if ((i & i14) != 0) {
                        iZzb = zzii.zzk(i15, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 13:
                    if ((i & i14) != 0) {
                        iZzj = zzii.zzj(i15, 0);
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 14:
                    if ((i & i14) != 0) {
                        iZzb = zzii.zzh(i15, 0L);
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 15:
                    if ((i & i14) != 0) {
                        iZzb = zzii.zzh(i15, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 16:
                    if ((i & i14) != 0) {
                        iZzb = zzii.zzf(i15, unsafe2.getLong(t, j2));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 17:
                    if ((i & i14) != 0) {
                        iZzb = zzii.zzc(i15, (zzkk) unsafe2.getObject(t, j2), zza(i13));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 18:
                    iZzb = zzle.zzi(i15, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzb;
                    i2 = 0;
                    z = false;
                    break;
                case 19:
                    i2 = 0;
                    iZzd = zzle.zzh(i15, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzd;
                    z = false;
                    break;
                case 20:
                    i2 = 0;
                    iZzd = zzle.zza(i15, (List<Long>) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzd;
                    z = false;
                    break;
                case 21:
                    i2 = 0;
                    iZzd = zzle.zzb(i15, (List<Long>) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzd;
                    z = false;
                    break;
                case 22:
                    i2 = 0;
                    iZzd = zzle.zze(i15, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzd;
                    z = false;
                    break;
                case 23:
                    i2 = 0;
                    iZzd = zzle.zzi(i15, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzd;
                    z = false;
                    break;
                case 24:
                    i2 = 0;
                    iZzd = zzle.zzh(i15, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzd;
                    z = false;
                    break;
                case Player.COMMAND_SET_DEVICE_VOLUME /* 25 */:
                    i2 = 0;
                    iZzd = zzle.zzj(i15, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzd;
                    z = false;
                    break;
                case 26:
                    iZzb = zzle.zza(i15, (List<?>) unsafe2.getObject(t, j2));
                    iZzb3 += iZzb;
                    i2 = 0;
                    z = false;
                    break;
                case 27:
                    iZzb = zzle.zza(i15, (List<?>) unsafe2.getObject(t, j2), zza(i13));
                    iZzb3 += iZzb;
                    i2 = 0;
                    z = false;
                    break;
                case Player.COMMAND_GET_TEXT /* 28 */:
                    iZzb = zzle.zzb(i15, (List) unsafe2.getObject(t, j2));
                    iZzb3 += iZzb;
                    i2 = 0;
                    z = false;
                    break;
                case 29:
                    iZzb = zzle.zzf(i15, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzb;
                    i2 = 0;
                    z = false;
                    break;
                case Player.COMMAND_GET_TRACK_INFOS /* 30 */:
                    i2 = 0;
                    iZzd = zzle.zzd(i15, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzd;
                    z = false;
                    break;
                case 31:
                    i2 = 0;
                    iZzd = zzle.zzh(i15, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzd;
                    z = false;
                    break;
                case 32:
                    i2 = 0;
                    iZzd = zzle.zzi(i15, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzd;
                    z = false;
                    break;
                case 33:
                    i2 = 0;
                    iZzd = zzle.zzg(i15, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzd;
                    z = false;
                    break;
                case 34:
                    i2 = 0;
                    iZzd = zzle.zzc(i15, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzd;
                    z = false;
                    break;
                case 35:
                    iZzi = zzle.zzi((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                    iZzi = zzle.zzh((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    iZzi = zzle.zza((List<Long>) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    iZzi = zzle.zzb((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 39:
                    iZzi = zzle.zze((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 40:
                    iZzi = zzle.zzi((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 41:
                    iZzi = zzle.zzh((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                    iZzi = zzle.zzj((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 43:
                    iZzi = zzle.zzf((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 44:
                    iZzi = zzle.zzd((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 45:
                    iZzi = zzle.zzh((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 46:
                    iZzi = zzle.zzi((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 47:
                    iZzi = zzle.zzg((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 48:
                    iZzi = zzle.zzc((List) unsafe2.getObject(t, j2));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 49:
                    iZzb = zzle.zzb(i15, (List<zzkk>) unsafe2.getObject(t, j2), zza(i13));
                    iZzb3 += iZzb;
                    i2 = 0;
                    z = false;
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    iZzb = this.zzs.zza(i15, unsafe2.getObject(t, j2), zzb(i13));
                    iZzb3 += iZzb;
                    i2 = 0;
                    z = false;
                    break;
                case 51:
                    if (zza(t, i15, i13)) {
                        iZzb3 += zzii.zzb(i15, 0.0d);
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 52:
                    if (zza(t, i15, i13)) {
                        iZzj = zzii.zzb(i15, BitmapDescriptorFactory.HUE_RED);
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 53:
                    if (zza(t, i15, i13)) {
                        iZzb = zzii.zzd(i15, zze(t, j2));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 54:
                    if (zza(t, i15, i13)) {
                        iZzb = zzii.zze(i15, zze(t, j2));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 55:
                    if (zza(t, i15, i13)) {
                        iZzb = zzii.zzf(i15, zzd(t, j2));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 56:
                    if (zza(t, i15, i13)) {
                        iZzb = zzii.zzg(i15, 0L);
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 57:
                    if (zza(t, i15, i13)) {
                        iZzj = zzii.zzi(i15, 0);
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 58:
                    if (zza(t, i15, i13)) {
                        iZzb = zzii.zzb(i15, true);
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 59:
                    if (zza(t, i15, i13)) {
                        Object object2 = unsafe2.getObject(t, j2);
                        if (object2 instanceof zzht) {
                            iZzb = zzii.zzc(i15, (zzht) object2);
                        } else {
                            iZzb = zzii.zzb(i15, (String) object2);
                        }
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 60:
                    if (zza(t, i15, i13)) {
                        iZzb = zzle.zza(i15, unsafe2.getObject(t, j2), zza(i13));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 61:
                    if (zza(t, i15, i13)) {
                        iZzb = zzii.zzc(i15, (zzht) unsafe2.getObject(t, j2));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 62:
                    if (zza(t, i15, i13)) {
                        iZzb = zzii.zzg(i15, zzd(t, j2));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 63:
                    if (zza(t, i15, i13)) {
                        iZzb = zzii.zzk(i15, zzd(t, j2));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 64:
                    if (zza(t, i15, i13)) {
                        iZzj = zzii.zzj(i15, 0);
                        iZzb3 += iZzj;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 65:
                    if (zza(t, i15, i13)) {
                        iZzb = zzii.zzh(i15, 0L);
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 66:
                    if (zza(t, i15, i13)) {
                        iZzb = zzii.zzh(i15, zzd(t, j2));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 67:
                    if (zza(t, i15, i13)) {
                        iZzb = zzii.zzf(i15, zze(t, j2));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                case 68:
                    if (zza(t, i15, i13)) {
                        iZzb = zzii.zzc(i15, (zzkk) unsafe2.getObject(t, j2), zza(i13));
                        iZzb3 += iZzb;
                    }
                    i2 = 0;
                    z = false;
                    break;
                default:
                    i2 = 0;
                    z = false;
                    break;
            }
            i13 += 3;
            i5 = i2;
            i4 = i16;
        }
        int iZzc = i5;
        int iZza = iZzb3 + zza((zzlu) this.zzq, (Object) t);
        if (!this.zzh) {
            return iZza;
        }
        zziu<T> zziuVarZza = this.zzr.zza(t);
        for (int i20 = iZzc; i20 < zziuVarZza.zza.zzc(); i20++) {
            Map.Entry entryZzb = zziuVarZza.zza.zzb(i20);
            iZzc += zziu.zzc((zziw) entryZzb.getKey(), entryZzb.getValue());
        }
        for (Map.Entry entry : zziuVarZza.zza.zzd()) {
            iZzc += zziu.zzc((zziw) entry.getKey(), entry.getValue());
        }
        return iZza + iZzc;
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

    @Override // com.google.android.gms.internal.vision.zzlc
    public final T zza() {
        return (T) this.zzo.zza(this.zzg);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.vision.zzlc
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
                        if (!zzc(t, t2, i) || Double.doubleToLongBits(zzma.zze(t, j)) != Double.doubleToLongBits(zzma.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 1:
                        if (!zzc(t, t2, i) || Float.floatToIntBits(zzma.zzd(t, j)) != Float.floatToIntBits(zzma.zzd(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 2:
                        if (!zzc(t, t2, i) || zzma.zzb(t, j) != zzma.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 3:
                        if (!zzc(t, t2, i) || zzma.zzb(t, j) != zzma.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 4:
                        if (!zzc(t, t2, i) || zzma.zza(t, j) != zzma.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 5:
                        if (!zzc(t, t2, i) || zzma.zzb(t, j) != zzma.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 6:
                        if (!zzc(t, t2, i) || zzma.zza(t, j) != zzma.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 7:
                        if (!zzc(t, t2, i) || zzma.zzc(t, j) != zzma.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 8:
                        if (!zzc(t, t2, i) || !zzle.zza(zzma.zzf(t, j), zzma.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 9:
                        if (!zzc(t, t2, i) || !zzle.zza(zzma.zzf(t, j), zzma.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 10:
                        if (!zzc(t, t2, i) || !zzle.zza(zzma.zzf(t, j), zzma.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 11:
                        if (!zzc(t, t2, i) || zzma.zza(t, j) != zzma.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 12:
                        if (!zzc(t, t2, i) || zzma.zza(t, j) != zzma.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 13:
                        if (!zzc(t, t2, i) || zzma.zza(t, j) != zzma.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 14:
                        if (!zzc(t, t2, i) || zzma.zzb(t, j) != zzma.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 15:
                        if (!zzc(t, t2, i) || zzma.zza(t, j) != zzma.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 16:
                        if (!zzc(t, t2, i) || zzma.zzb(t, j) != zzma.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 17:
                        if (!zzc(t, t2, i) || !zzle.zza(zzma.zzf(t, j), zzma.zzf(t2, j))) {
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
                    case Player.COMMAND_SET_DEVICE_VOLUME /* 25 */:
                    case 26:
                    case 27:
                    case Player.COMMAND_GET_TEXT /* 28 */:
                    case 29:
                    case Player.COMMAND_GET_TRACK_INFOS /* 30 */:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                    case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    case 39:
                    case 40:
                    case 41:
                    case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zZza = zzle.zza(zzma.zzf(t, j), zzma.zzf(t2, j));
                        break;
                    case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                        zZza = zzle.zza(zzma.zzf(t, j), zzma.zzf(t2, j));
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
                        long jZze = zze(i) & 1048575;
                        if (zzma.zza(t, jZze) != zzma.zza(t2, jZze) || !zzle.zza(zzma.zzf(t, j), zzma.zzf(t2, j))) {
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

    @Override // com.google.android.gms.internal.vision.zzlc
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
                    iZza = zzjf.zza(Double.doubleToLongBits(zzma.zze(t, j)));
                    i2 = i + iZza;
                    break;
                case 1:
                    i = i2 * 53;
                    iZza = Float.floatToIntBits(zzma.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 2:
                    i = i2 * 53;
                    iZza = zzjf.zza(zzma.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 3:
                    i = i2 * 53;
                    iZza = zzjf.zza(zzma.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 4:
                    i = i2 * 53;
                    iZza = zzma.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 5:
                    i = i2 * 53;
                    iZza = zzjf.zza(zzma.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 6:
                    i = i2 * 53;
                    iZza = zzma.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 7:
                    i = i2 * 53;
                    iZza = zzjf.zza(zzma.zzc(t, j));
                    i2 = i + iZza;
                    break;
                case 8:
                    i = i2 * 53;
                    iZza = ((String) zzma.zzf(t, j)).hashCode();
                    i2 = i + iZza;
                    break;
                case 9:
                    Object objZzf = zzma.zzf(t, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZza = zzma.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 11:
                    i = i2 * 53;
                    iZza = zzma.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 12:
                    i = i2 * 53;
                    iZza = zzma.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 13:
                    i = i2 * 53;
                    iZza = zzma.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 14:
                    i = i2 * 53;
                    iZza = zzjf.zza(zzma.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 15:
                    i = i2 * 53;
                    iZza = zzma.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 16:
                    i = i2 * 53;
                    iZza = zzjf.zza(zzma.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 17:
                    Object objZzf2 = zzma.zzf(t, j);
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
                case Player.COMMAND_SET_DEVICE_VOLUME /* 25 */:
                case 26:
                case 27:
                case Player.COMMAND_GET_TEXT /* 28 */:
                case 29:
                case Player.COMMAND_GET_TRACK_INFOS /* 30 */:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                case 39:
                case 40:
                case 41:
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iZza = zzma.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    i = i2 * 53;
                    iZza = zzma.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 51:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjf.zza(Double.doubleToLongBits(zzb(t, j)));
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
                        iZza = zzjf.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 54:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjf.zza(zze(t, j));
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
                        iZza = zzjf.zza(zze(t, j));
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
                        iZza = zzjf.zza(zzf(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 59:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = ((String) zzma.zzf(t, j)).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 60:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzma.zzf(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 61:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzma.zzf(t, j).hashCode();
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
                        iZza = zzjf.zza(zze(t, j));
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
                        iZza = zzjf.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 68:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzma.zzf(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzq.zzb(t).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzr.zza(t).hashCode() : iHashCode2;
    }

    private final void zza(T t, T t2, int i) {
        long jZzd = zzd(i) & 1048575;
        if (zza((Object) t2, i)) {
            Object objZzf = zzma.zzf(t, jZzd);
            Object objZzf2 = zzma.zzf(t2, jZzd);
            if (objZzf != null && objZzf2 != null) {
                zzma.zza(t, jZzd, zzjf.zza(objZzf, objZzf2));
                zzb((Object) t, i);
            } else if (objZzf2 != null) {
                zzma.zza(t, jZzd, objZzf2);
                zzb((Object) t, i);
            }
        }
    }

    private static <UT, UB> int zza(zzlu<UT, UB> zzluVar, T t) {
        return zzluVar.zzf(zzluVar.zzb(t));
    }

    private static List<?> zza(Object obj, long j) {
        return (List) zzma.zzf(obj, j);
    }

    /* JADX WARN: Code duplicated, block: B:178:0x054a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.vision.zzlc
    public final void zza(T t, zzmr zzmrVar) throws IOException {
        Iterator itZzd;
        Map.Entry<?, ?> entry;
        Iterator itZze;
        Map.Entry<?, ?> entry2;
        if (zzmrVar.zza() == zzmq.zzb) {
            zza(this.zzq, t, zzmrVar);
            if (this.zzh) {
                zziu<T> zziuVarZza = this.zzr.zza(t);
                if (zziuVarZza.zza.isEmpty()) {
                    itZze = null;
                    entry2 = null;
                } else {
                    itZze = zziuVarZza.zze();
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
                    this.zzr.zza(zzmrVar, entry2);
                    entry2 = itZze.hasNext() ? (Map.Entry) itZze.next() : null;
                }
                switch ((iZzd & 267386880) >>> 20) {
                    case 0:
                        if (zza((Object) t, length)) {
                            zzmrVar.zza(i, zzma.zze(t, iZzd & 1048575));
                        }
                        break;
                    case 1:
                        if (zza((Object) t, length)) {
                            zzmrVar.zza(i, zzma.zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 2:
                        if (zza((Object) t, length)) {
                            zzmrVar.zza(i, zzma.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 3:
                        if (zza((Object) t, length)) {
                            zzmrVar.zzc(i, zzma.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 4:
                        if (zza((Object) t, length)) {
                            zzmrVar.zzc(i, zzma.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 5:
                        if (zza((Object) t, length)) {
                            zzmrVar.zzd(i, zzma.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 6:
                        if (zza((Object) t, length)) {
                            zzmrVar.zzd(i, zzma.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 7:
                        if (zza((Object) t, length)) {
                            zzmrVar.zza(i, zzma.zzc(t, iZzd & 1048575));
                        }
                        break;
                    case 8:
                        if (zza((Object) t, length)) {
                            zza(i, zzma.zzf(t, iZzd & 1048575), zzmrVar);
                        }
                        break;
                    case 9:
                        if (zza((Object) t, length)) {
                            zzmrVar.zza(i, zzma.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                    case 10:
                        if (zza((Object) t, length)) {
                            zzmrVar.zza(i, (zzht) zzma.zzf(t, iZzd & 1048575));
                        }
                        break;
                    case 11:
                        if (zza((Object) t, length)) {
                            zzmrVar.zze(i, zzma.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 12:
                        if (zza((Object) t, length)) {
                            zzmrVar.zzb(i, zzma.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 13:
                        if (zza((Object) t, length)) {
                            zzmrVar.zza(i, zzma.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 14:
                        if (zza((Object) t, length)) {
                            zzmrVar.zzb(i, zzma.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 15:
                        if (zza((Object) t, length)) {
                            zzmrVar.zzf(i, zzma.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 16:
                        if (zza((Object) t, length)) {
                            zzmrVar.zze(i, zzma.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 17:
                        if (zza((Object) t, length)) {
                            zzmrVar.zzb(i, zzma.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                    case 18:
                        zzle.zza(this.zzc[length], (List<Double>) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case 19:
                        zzle.zzb(this.zzc[length], (List<Float>) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case 20:
                        zzle.zzc(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case 21:
                        zzle.zzd(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case 22:
                        zzle.zzh(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case 23:
                        zzle.zzf(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case 24:
                        zzle.zzk(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case Player.COMMAND_SET_DEVICE_VOLUME /* 25 */:
                        zzle.zzn(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case 26:
                        zzle.zza(this.zzc[length], (List<String>) zzma.zzf(t, iZzd & 1048575), zzmrVar);
                        break;
                    case 27:
                        zzle.zza(this.zzc[length], (List<?>) zzma.zzf(t, iZzd & 1048575), zzmrVar, zza(length));
                        break;
                    case Player.COMMAND_GET_TEXT /* 28 */:
                        zzle.zzb(this.zzc[length], (List<zzht>) zzma.zzf(t, iZzd & 1048575), zzmrVar);
                        break;
                    case 29:
                        zzle.zzi(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case Player.COMMAND_GET_TRACK_INFOS /* 30 */:
                        zzle.zzm(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case 31:
                        zzle.zzl(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case 32:
                        zzle.zzg(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case 33:
                        zzle.zzj(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case 34:
                        zzle.zze(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, false);
                        break;
                    case 35:
                        zzle.zza(this.zzc[length], (List<Double>) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                        zzle.zzb(this.zzc[length], (List<Float>) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                        zzle.zzc(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                        zzle.zzd(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case 39:
                        zzle.zzh(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case 40:
                        zzle.zzf(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case 41:
                        zzle.zzk(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                        zzle.zzn(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case 43:
                        zzle.zzi(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case 44:
                        zzle.zzm(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case 45:
                        zzle.zzl(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case 46:
                        zzle.zzg(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case 47:
                        zzle.zzj(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case 48:
                        zzle.zze(this.zzc[length], (List) zzma.zzf(t, iZzd & 1048575), zzmrVar, true);
                        break;
                    case 49:
                        zzle.zzb(this.zzc[length], (List<?>) zzma.zzf(t, iZzd & 1048575), zzmrVar, zza(length));
                        break;
                    case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                        zza(zzmrVar, i, zzma.zzf(t, iZzd & 1048575), length);
                        break;
                    case 51:
                        if (zza(t, i, length)) {
                            zzmrVar.zza(i, zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 52:
                        if (zza(t, i, length)) {
                            zzmrVar.zza(i, zzc(t, iZzd & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i, length)) {
                            zzmrVar.zza(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i, length)) {
                            zzmrVar.zzc(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i, length)) {
                            zzmrVar.zzc(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i, length)) {
                            zzmrVar.zzd(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i, length)) {
                            zzmrVar.zzd(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i, length)) {
                            zzmrVar.zza(i, zzf(t, iZzd & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i, length)) {
                            zza(i, zzma.zzf(t, iZzd & 1048575), zzmrVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i, length)) {
                            zzmrVar.zza(i, zzma.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                    case 61:
                        if (zza(t, i, length)) {
                            zzmrVar.zza(i, (zzht) zzma.zzf(t, iZzd & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i, length)) {
                            zzmrVar.zze(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i, length)) {
                            zzmrVar.zzb(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i, length)) {
                            zzmrVar.zza(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i, length)) {
                            zzmrVar.zzb(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i, length)) {
                            zzmrVar.zzf(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 67:
                        if (zza(t, i, length)) {
                            zzmrVar.zze(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i, length)) {
                            zzmrVar.zzb(i, zzma.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                this.zzr.zza(zzmrVar, entry2);
                entry2 = itZze.hasNext() ? (Map.Entry) itZze.next() : null;
            }
            return;
        }
        if (this.zzj) {
            if (this.zzh) {
                zziu<T> zziuVarZza2 = this.zzr.zza(t);
                if (zziuVarZza2.zza.isEmpty()) {
                    itZzd = null;
                    entry = null;
                } else {
                    itZzd = zziuVarZza2.zzd();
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
                    this.zzr.zza(zzmrVar, entry);
                    entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
                }
                switch ((iZzd2 & 267386880) >>> 20) {
                    case 0:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zza(i3, zzma.zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 1:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zza(i3, zzma.zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 2:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zza(i3, zzma.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 3:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zzc(i3, zzma.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 4:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zzc(i3, zzma.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 5:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zzd(i3, zzma.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 6:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zzd(i3, zzma.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 7:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zza(i3, zzma.zzc(t, iZzd2 & 1048575));
                        }
                        break;
                    case 8:
                        if (zza((Object) t, i2)) {
                            zza(i3, zzma.zzf(t, iZzd2 & 1048575), zzmrVar);
                        }
                        break;
                    case 9:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zza(i3, zzma.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                    case 10:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zza(i3, (zzht) zzma.zzf(t, iZzd2 & 1048575));
                        }
                        break;
                    case 11:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zze(i3, zzma.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 12:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zzb(i3, zzma.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 13:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zza(i3, zzma.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 14:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zzb(i3, zzma.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 15:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zzf(i3, zzma.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 16:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zze(i3, zzma.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 17:
                        if (zza((Object) t, i2)) {
                            zzmrVar.zzb(i3, zzma.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                    case 18:
                        zzle.zza(this.zzc[i2], (List<Double>) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case 19:
                        zzle.zzb(this.zzc[i2], (List<Float>) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case 20:
                        zzle.zzc(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case 21:
                        zzle.zzd(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case 22:
                        zzle.zzh(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case 23:
                        zzle.zzf(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case 24:
                        zzle.zzk(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case Player.COMMAND_SET_DEVICE_VOLUME /* 25 */:
                        zzle.zzn(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case 26:
                        zzle.zza(this.zzc[i2], (List<String>) zzma.zzf(t, iZzd2 & 1048575), zzmrVar);
                        break;
                    case 27:
                        zzle.zza(this.zzc[i2], (List<?>) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, zza(i2));
                        break;
                    case Player.COMMAND_GET_TEXT /* 28 */:
                        zzle.zzb(this.zzc[i2], (List<zzht>) zzma.zzf(t, iZzd2 & 1048575), zzmrVar);
                        break;
                    case 29:
                        zzle.zzi(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case Player.COMMAND_GET_TRACK_INFOS /* 30 */:
                        zzle.zzm(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case 31:
                        zzle.zzl(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case 32:
                        zzle.zzg(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case 33:
                        zzle.zzj(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case 34:
                        zzle.zze(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, false);
                        break;
                    case 35:
                        zzle.zza(this.zzc[i2], (List<Double>) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                        zzle.zzb(this.zzc[i2], (List<Float>) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                        zzle.zzc(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                        zzle.zzd(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case 39:
                        zzle.zzh(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case 40:
                        zzle.zzf(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case 41:
                        zzle.zzk(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                        zzle.zzn(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case 43:
                        zzle.zzi(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case 44:
                        zzle.zzm(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case 45:
                        zzle.zzl(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case 46:
                        zzle.zzg(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case 47:
                        zzle.zzj(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case 48:
                        zzle.zze(this.zzc[i2], (List) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, true);
                        break;
                    case 49:
                        zzle.zzb(this.zzc[i2], (List<?>) zzma.zzf(t, iZzd2 & 1048575), zzmrVar, zza(i2));
                        break;
                    case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                        zza(zzmrVar, i3, zzma.zzf(t, iZzd2 & 1048575), i2);
                        break;
                    case 51:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zza(i3, zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 52:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zza(i3, zzc(t, iZzd2 & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zza(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zzc(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zzc(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zzd(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zzd(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zza(i3, zzf(t, iZzd2 & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i3, i2)) {
                            zza(i3, zzma.zzf(t, iZzd2 & 1048575), zzmrVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zza(i3, zzma.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                    case 61:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zza(i3, (zzht) zzma.zzf(t, iZzd2 & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zze(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zzb(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zza(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zzb(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zzf(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 67:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zze(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i3, i2)) {
                            zzmrVar.zzb(i3, zzma.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                }
            }
            while (entry != null) {
                this.zzr.zza(zzmrVar, entry);
                entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
            }
            zza(this.zzq, t, zzmrVar);
            return;
        }
        zzb((Object) t, zzmrVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    private final void zzb(T t, zzmr zzmrVar) throws IOException {
        Iterator itZzd;
        Map.Entry<?, ?> entry;
        int i;
        if (this.zzh) {
            zziu<T> zziuVarZza = this.zzr.zza(t);
            if (zziuVarZza.zza.isEmpty()) {
                itZzd = null;
                entry = null;
            } else {
                itZzd = zziuVarZza.zzd();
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
            if (i6 <= 17) {
                int i7 = iArr[i4 + 2];
                int i8 = i7 & 1048575;
                if (i8 != i2) {
                    i3 = unsafe.getInt(t, i8);
                    i2 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            while (entry != null && this.zzr.zza(entry) <= i5) {
                this.zzr.zza(zzmrVar, entry);
                entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
            }
            long j = iZzd & 1048575;
            switch (i6) {
                case 0:
                    if ((i3 & i) != 0) {
                        zzmrVar.zza(i5, zzma.zze(t, j));
                        continue;
                    }
                    break;
                case 1:
                    if ((i3 & i) != 0) {
                        zzmrVar.zza(i5, zzma.zzd(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 2:
                    if ((i3 & i) != 0) {
                        zzmrVar.zza(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    if ((i3 & i) != 0) {
                        zzmrVar.zzc(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if ((i3 & i) != 0) {
                        zzmrVar.zzc(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    if ((i3 & i) != 0) {
                        zzmrVar.zzd(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    if ((i3 & i) != 0) {
                        zzmrVar.zzd(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 7:
                    if ((i3 & i) != 0) {
                        zzmrVar.zza(i5, zzma.zzc(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    if ((i3 & i) != 0) {
                        zza(i5, unsafe.getObject(t, j), zzmrVar);
                    } else {
                        continue;
                    }
                    break;
                case 9:
                    if ((i3 & i) != 0) {
                        zzmrVar.zza(i5, unsafe.getObject(t, j), zza(i4));
                    } else {
                        continue;
                    }
                    break;
                case 10:
                    if ((i3 & i) != 0) {
                        zzmrVar.zza(i5, (zzht) unsafe.getObject(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 11:
                    if ((i3 & i) != 0) {
                        zzmrVar.zze(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    if ((i3 & i) != 0) {
                        zzmrVar.zzb(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    if ((i3 & i) != 0) {
                        zzmrVar.zza(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    if ((i3 & i) != 0) {
                        zzmrVar.zzb(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 15:
                    if ((i3 & i) != 0) {
                        zzmrVar.zzf(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    if ((i3 & i) != 0) {
                        zzmrVar.zze(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    if ((i3 & i) != 0) {
                        zzmrVar.zzb(i5, unsafe.getObject(t, j), zza(i4));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    zzle.zza(this.zzc[i4], (List<Double>) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case 19:
                    zzle.zzb(this.zzc[i4], (List<Float>) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case 20:
                    zzle.zzc(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case 21:
                    zzle.zzd(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case 22:
                    zzle.zzh(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case 23:
                    zzle.zzf(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case 24:
                    zzle.zzk(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case Player.COMMAND_SET_DEVICE_VOLUME /* 25 */:
                    zzle.zzn(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case 26:
                    zzle.zza(this.zzc[i4], (List<String>) unsafe.getObject(t, j), zzmrVar);
                    break;
                case 27:
                    zzle.zza(this.zzc[i4], (List<?>) unsafe.getObject(t, j), zzmrVar, zza(i4));
                    break;
                case Player.COMMAND_GET_TEXT /* 28 */:
                    zzle.zzb(this.zzc[i4], (List<zzht>) unsafe.getObject(t, j), zzmrVar);
                    break;
                case 29:
                    zzle.zzi(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case Player.COMMAND_GET_TRACK_INFOS /* 30 */:
                    zzle.zzm(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case 31:
                    zzle.zzl(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case 32:
                    zzle.zzg(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case 33:
                    zzle.zzj(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case 34:
                    zzle.zze(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, false);
                    continue;
                    break;
                case 35:
                    zzle.zza(this.zzc[i4], (List<Double>) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                    zzle.zzb(this.zzc[i4], (List<Float>) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    zzle.zzc(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    zzle.zzd(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case 39:
                    zzle.zzh(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case 40:
                    zzle.zzf(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case 41:
                    zzle.zzk(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                    zzle.zzn(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case 43:
                    zzle.zzi(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case 44:
                    zzle.zzm(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case 45:
                    zzle.zzl(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case 46:
                    zzle.zzg(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case 47:
                    zzle.zzj(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case 48:
                    zzle.zze(this.zzc[i4], (List) unsafe.getObject(t, j), zzmrVar, true);
                    break;
                case 49:
                    zzle.zzb(this.zzc[i4], (List<?>) unsafe.getObject(t, j), zzmrVar, zza(i4));
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    zza(zzmrVar, i5, unsafe.getObject(t, j), i4);
                    break;
                case 51:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zza(i5, zzb(t, j));
                    }
                    break;
                case 52:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zza(i5, zzc(t, j));
                    }
                    break;
                case 53:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zza(i5, zze(t, j));
                    }
                    break;
                case 54:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zzc(i5, zze(t, j));
                    }
                    break;
                case 55:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zzc(i5, zzd(t, j));
                    }
                    break;
                case 56:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zzd(i5, zze(t, j));
                    }
                    break;
                case 57:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zzd(i5, zzd(t, j));
                    }
                    break;
                case 58:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zza(i5, zzf(t, j));
                    }
                    break;
                case 59:
                    if (zza(t, i5, i4)) {
                        zza(i5, unsafe.getObject(t, j), zzmrVar);
                    }
                    break;
                case 60:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zza(i5, unsafe.getObject(t, j), zza(i4));
                    }
                    break;
                case 61:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zza(i5, (zzht) unsafe.getObject(t, j));
                    }
                    break;
                case 62:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zze(i5, zzd(t, j));
                    }
                    break;
                case 63:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zzb(i5, zzd(t, j));
                    }
                    break;
                case 64:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zza(i5, zzd(t, j));
                    }
                    break;
                case 65:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zzb(i5, zze(t, j));
                    }
                    break;
                case 66:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zzf(i5, zzd(t, j));
                    }
                    break;
                case 67:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zze(i5, zze(t, j));
                    }
                    break;
                case 68:
                    if (zza(t, i5, i4)) {
                        zzmrVar.zzb(i5, unsafe.getObject(t, j), zza(i4));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.zzr.zza(zzmrVar, entry);
            entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
        }
        zza(this.zzq, t, zzmrVar);
    }

    private final Object zzb(int i) {
        return this.zzd[(i / 3) << 1];
    }

    private static <T> double zzb(T t, long j) {
        return ((Double) zzma.zzf(t, j)).doubleValue();
    }

    private final void zzb(T t, int i) {
        int iZze = zze(i);
        long j = 1048575 & iZze;
        if (j == 1048575) {
            return;
        }
        zzma.zza((Object) t, j, (1 << (iZze >>> 20)) | zzma.zza(t, j));
    }

    private final void zzb(T t, int i, int i2) {
        zzma.zza((Object) t, zze(i2) & 1048575, i);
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

    private final <K, V> void zza(zzmr zzmrVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzmrVar.zza(i, this.zzs.zzb(zzb(i2)), this.zzs.zzc(obj));
        }
    }

    private static <UT, UB> void zza(zzlu<UT, UB> zzluVar, T t, zzmr zzmrVar) throws IOException {
        zzluVar.zza(zzluVar.zzb(t), zzmrVar);
    }

    /* JADX WARN: Code duplicated, block: B:165:0x05d0 A[LOOP:5: B:163:0x05cc->B:165:0x05d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:167:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:356:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.internal.vision.zzlc
    public final void zza(T t, zzld zzldVar, zzio zzioVar) throws IOException {
        int i;
        zzioVar.getClass();
        zzlu<?, ?> zzluVar = this.zzq;
        zziq<?> zziqVar = this.zzr;
        zziu zziuVarZzb = null;
        Object objZza = null;
        while (true) {
            try {
                int iZza = zzldVar.zza();
                int iZzg = zzg(iZza);
                if (iZzg >= 0) {
                    int iZzd = zzd(iZzg);
                    switch ((267386880 & iZzd) >>> 20) {
                        case 0:
                            zzma.zza(t, iZzd & 1048575, zzldVar.zzd());
                            zzb((Object) t, iZzg);
                            continue;
                        case 1:
                            zzma.zza((Object) t, iZzd & 1048575, zzldVar.zze());
                            zzb((Object) t, iZzg);
                            continue;
                        case 2:
                            zzma.zza((Object) t, iZzd & 1048575, zzldVar.zzg());
                            zzb((Object) t, iZzg);
                            continue;
                        case 3:
                            zzma.zza((Object) t, iZzd & 1048575, zzldVar.zzf());
                            zzb((Object) t, iZzg);
                            continue;
                        case 4:
                            zzma.zza((Object) t, iZzd & 1048575, zzldVar.zzh());
                            zzb((Object) t, iZzg);
                            continue;
                        case 5:
                            zzma.zza((Object) t, iZzd & 1048575, zzldVar.zzi());
                            zzb((Object) t, iZzg);
                            continue;
                        case 6:
                            zzma.zza((Object) t, iZzd & 1048575, zzldVar.zzj());
                            zzb((Object) t, iZzg);
                            continue;
                        case 7:
                            zzma.zza(t, iZzd & 1048575, zzldVar.zzk());
                            zzb((Object) t, iZzg);
                            continue;
                        case 8:
                            zza(t, iZzd, zzldVar);
                            zzb((Object) t, iZzg);
                            continue;
                        case 9:
                            if (zza((Object) t, iZzg)) {
                                long j = iZzd & 1048575;
                                zzma.zza(t, j, zzjf.zza(zzma.zzf(t, j), zzldVar.zza(zza(iZzg), zzioVar)));
                            } else {
                                zzma.zza(t, iZzd & 1048575, zzldVar.zza(zza(iZzg), zzioVar));
                                zzb((Object) t, iZzg);
                                continue;
                            }
                            break;
                        case 10:
                            zzma.zza(t, iZzd & 1048575, zzldVar.zzn());
                            zzb((Object) t, iZzg);
                            continue;
                        case 11:
                            zzma.zza((Object) t, iZzd & 1048575, zzldVar.zzo());
                            zzb((Object) t, iZzg);
                            continue;
                        case 12:
                            int iZzp = zzldVar.zzp();
                            zzjg zzjgVarZzc = zzc(iZzg);
                            if (zzjgVarZzc != null && !zzjgVarZzc.zza(iZzp)) {
                                objZza = zzle.zza(iZza, iZzp, objZza, (zzlu<UT, Object>) zzluVar);
                            } else {
                                zzma.zza((Object) t, iZzd & 1048575, iZzp);
                                zzb((Object) t, iZzg);
                                continue;
                            }
                            break;
                        case 13:
                            zzma.zza((Object) t, iZzd & 1048575, zzldVar.zzq());
                            zzb((Object) t, iZzg);
                            continue;
                        case 14:
                            zzma.zza((Object) t, iZzd & 1048575, zzldVar.zzr());
                            zzb((Object) t, iZzg);
                            continue;
                        case 15:
                            zzma.zza((Object) t, iZzd & 1048575, zzldVar.zzs());
                            zzb((Object) t, iZzg);
                            continue;
                        case 16:
                            zzma.zza((Object) t, iZzd & 1048575, zzldVar.zzt());
                            zzb((Object) t, iZzg);
                            continue;
                        case 17:
                            if (zza((Object) t, iZzg)) {
                                long j2 = iZzd & 1048575;
                                zzma.zza(t, j2, zzjf.zza(zzma.zzf(t, j2), zzldVar.zzb(zza(iZzg), zzioVar)));
                            } else {
                                zzma.zza(t, iZzd & 1048575, zzldVar.zzb(zza(iZzg), zzioVar));
                                zzb((Object) t, iZzg);
                                continue;
                            }
                            break;
                        case 18:
                            zzldVar.zza(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 19:
                            zzldVar.zzb(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 20:
                            zzldVar.zzd(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 21:
                            zzldVar.zzc(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 22:
                            zzldVar.zze(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 23:
                            zzldVar.zzf(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 24:
                            zzldVar.zzg(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case Player.COMMAND_SET_DEVICE_VOLUME /* 25 */:
                            zzldVar.zzh(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 26:
                            if (zzf(iZzd)) {
                                zzldVar.zzj(this.zzp.zza(t, iZzd & 1048575));
                            } else {
                                zzldVar.zzi(this.zzp.zza(t, iZzd & 1048575));
                                continue;
                            }
                            break;
                        case 27:
                            zzldVar.zza(this.zzp.zza(t, iZzd & 1048575), zza(iZzg), zzioVar);
                            continue;
                        case Player.COMMAND_GET_TEXT /* 28 */:
                            zzldVar.zzk(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 29:
                            zzldVar.zzl(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case Player.COMMAND_GET_TRACK_INFOS /* 30 */:
                            List<Integer> listZza = this.zzp.zza(t, iZzd & 1048575);
                            zzldVar.zzm(listZza);
                            objZza = zzle.zza(iZza, listZza, zzc(iZzg), objZza, zzluVar);
                            continue;
                        case 31:
                            zzldVar.zzn(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 32:
                            zzldVar.zzo(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 33:
                            zzldVar.zzp(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 34:
                            zzldVar.zzq(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 35:
                            zzldVar.zza(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                            zzldVar.zzb(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                            zzldVar.zzd(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                            zzldVar.zzc(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 39:
                            zzldVar.zze(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 40:
                            zzldVar.zzf(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 41:
                            zzldVar.zzg(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                            zzldVar.zzh(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 43:
                            zzldVar.zzl(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 44:
                            List<Integer> listZza2 = this.zzp.zza(t, iZzd & 1048575);
                            zzldVar.zzm(listZza2);
                            objZza = zzle.zza(iZza, listZza2, zzc(iZzg), objZza, zzluVar);
                            continue;
                        case 45:
                            zzldVar.zzn(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 46:
                            zzldVar.zzo(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 47:
                            zzldVar.zzp(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 48:
                            zzldVar.zzq(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 49:
                            zzldVar.zzb(this.zzp.zza(t, iZzd & 1048575), zza(iZzg), zzioVar);
                            continue;
                        case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                            Object objZzb = zzb(iZzg);
                            long jZzd = zzd(iZzg) & 1048575;
                            Object objZzf = zzma.zzf(t, jZzd);
                            if (objZzf == null) {
                                objZzf = this.zzs.zzf(objZzb);
                                zzma.zza(t, jZzd, objZzf);
                            } else if (this.zzs.zzd(objZzf)) {
                                Object objZzf2 = this.zzs.zzf(objZzb);
                                this.zzs.zza(objZzf2, objZzf);
                                zzma.zza(t, jZzd, objZzf2);
                                objZzf = objZzf2;
                            }
                            zzldVar.zza(this.zzs.zza(objZzf), this.zzs.zzb(objZzb), zzioVar);
                            continue;
                        case 51:
                            zzma.zza(t, iZzd & 1048575, Double.valueOf(zzldVar.zzd()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 52:
                            zzma.zza(t, iZzd & 1048575, Float.valueOf(zzldVar.zze()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 53:
                            zzma.zza(t, iZzd & 1048575, Long.valueOf(zzldVar.zzg()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 54:
                            zzma.zza(t, iZzd & 1048575, Long.valueOf(zzldVar.zzf()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 55:
                            zzma.zza(t, iZzd & 1048575, Integer.valueOf(zzldVar.zzh()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 56:
                            zzma.zza(t, iZzd & 1048575, Long.valueOf(zzldVar.zzi()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 57:
                            zzma.zza(t, iZzd & 1048575, Integer.valueOf(zzldVar.zzj()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 58:
                            zzma.zza(t, iZzd & 1048575, Boolean.valueOf(zzldVar.zzk()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 59:
                            zza(t, iZzd, zzldVar);
                            zzb(t, iZza, iZzg);
                            continue;
                        case 60:
                            if (zza(t, iZza, iZzg)) {
                                long j3 = iZzd & 1048575;
                                zzma.zza(t, j3, zzjf.zza(zzma.zzf(t, j3), zzldVar.zza(zza(iZzg), zzioVar)));
                            } else {
                                zzma.zza(t, iZzd & 1048575, zzldVar.zza(zza(iZzg), zzioVar));
                                zzb((Object) t, iZzg);
                            }
                            zzb(t, iZza, iZzg);
                            continue;
                        case 61:
                            zzma.zza(t, iZzd & 1048575, zzldVar.zzn());
                            zzb(t, iZza, iZzg);
                            continue;
                        case 62:
                            zzma.zza(t, iZzd & 1048575, Integer.valueOf(zzldVar.zzo()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 63:
                            int iZzp2 = zzldVar.zzp();
                            zzjg zzjgVarZzc2 = zzc(iZzg);
                            if (zzjgVarZzc2 != null && !zzjgVarZzc2.zza(iZzp2)) {
                                objZza = zzle.zza(iZza, iZzp2, objZza, (zzlu<UT, Object>) zzluVar);
                            } else {
                                zzma.zza(t, iZzd & 1048575, Integer.valueOf(iZzp2));
                                zzb(t, iZza, iZzg);
                                continue;
                            }
                            break;
                        case 64:
                            zzma.zza(t, iZzd & 1048575, Integer.valueOf(zzldVar.zzq()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 65:
                            zzma.zza(t, iZzd & 1048575, Long.valueOf(zzldVar.zzr()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 66:
                            zzma.zza(t, iZzd & 1048575, Integer.valueOf(zzldVar.zzs()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 67:
                            zzma.zza(t, iZzd & 1048575, Long.valueOf(zzldVar.zzt()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 68:
                            zzma.zza(t, iZzd & 1048575, zzldVar.zzb(zza(iZzg), zzioVar));
                            zzb(t, iZza, iZzg);
                            continue;
                        default:
                            if (objZza == null) {
                                try {
                                    objZza = zzluVar.zza();
                                } catch (zzjn unused) {
                                    zzluVar.zza(zzldVar);
                                    if (objZza == null) {
                                        objZza = zzluVar.zzc(t);
                                    }
                                    if (!zzluVar.zza((Object) objZza, zzldVar)) {
                                        for (int i2 = this.zzm; i2 < this.zzn; i2++) {
                                            objZza = zza((Object) t, this.zzl[i2], objZza, (zzlu<UT, Object>) zzluVar);
                                        }
                                        if (objZza != null) {
                                            zzluVar.zzb(t, (Object) objZza);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                break;
                            }
                            if (!zzluVar.zza((Object) objZza, zzldVar)) {
                                for (int i3 = this.zzm; i3 < this.zzn; i3++) {
                                    objZza = zza((Object) t, this.zzl[i3], objZza, (zzlu<UT, Object>) zzluVar);
                                }
                                if (objZza != null) {
                                    zzluVar.zzb(t, (Object) objZza);
                                    return;
                                }
                                return;
                            }
                            break;
                            break;
                    }
                    for (i = this.zzm; i < this.zzn; i++) {
                        objZza = zza((Object) t, this.zzl[i], objZza, (zzlu<UT, Object>) zzluVar);
                    }
                    if (objZza != null) {
                        zzluVar.zzb(t, (Object) objZza);
                        throw th;
                    }
                    throw th;
                }
                if (iZza == Integer.MAX_VALUE) {
                    for (int i4 = this.zzm; i4 < this.zzn; i4++) {
                        objZza = zza((Object) t, this.zzl[i4], objZza, (zzlu<UT, Object>) zzluVar);
                    }
                    if (objZza != null) {
                        zzluVar.zzb(t, (Object) objZza);
                        return;
                    }
                    return;
                }
                Object objZza2 = !this.zzh ? null : zziqVar.zza(zzioVar, this.zzg, iZza);
                if (objZza2 != null) {
                    if (zziuVarZzb == null) {
                        zziuVarZzb = zziqVar.zzb(t);
                    }
                    zzio zzioVar2 = zzioVar;
                    zziu zziuVar = zziuVarZzb;
                    zzld zzldVar2 = zzldVar;
                    objZza = zziqVar.zza(zzldVar2, objZza2, zzioVar2, zziuVar, objZza, zzluVar);
                    zzldVar = zzldVar2;
                    zzioVar = zzioVar2;
                    zziuVarZzb = zziuVar;
                } else {
                    zzluVar.zza(zzldVar);
                    if (objZza == null) {
                        objZza = zzluVar.zzc(t);
                    }
                    if (!zzluVar.zza((Object) objZza, zzldVar)) {
                        for (int i5 = this.zzm; i5 < this.zzn; i5++) {
                            objZza = zza((Object) t, this.zzl[i5], objZza, (zzlu<UT, Object>) zzluVar);
                        }
                        if (objZza != null) {
                            zzluVar.zzb(t, (Object) objZza);
                            return;
                        }
                        return;
                    }
                }
            } catch (Throwable th) {
                while (i < this.zzn) {
                    objZza = zza((Object) t, this.zzl[i], objZza, (zzlu<UT, Object>) zzluVar);
                }
                if (objZza != null) {
                    zzluVar.zzb(t, (Object) objZza);
                    throw th;
                }
                throw th;
            }
        }
    }

    private static int zza(byte[] bArr, int i, int i2, zzml zzmlVar, Class<?> cls, zzhn zzhnVar) throws IOException {
        switch (zzkr.zza[zzmlVar.ordinal()]) {
            case 1:
                int iZzb = zzhl.zzb(bArr, i, zzhnVar);
                zzhnVar.zzc = Boolean.valueOf(zzhnVar.zzb != 0);
                return iZzb;
            case 2:
                return zzhl.zze(bArr, i, zzhnVar);
            case 3:
                zzhnVar.zzc = Double.valueOf(zzhl.zzc(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzhnVar.zzc = Integer.valueOf(zzhl.zza(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzhnVar.zzc = Long.valueOf(zzhl.zzb(bArr, i));
                return i + 8;
            case 8:
                zzhnVar.zzc = Float.valueOf(zzhl.zzd(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iZza = zzhl.zza(bArr, i, zzhnVar);
                zzhnVar.zzc = Integer.valueOf(zzhnVar.zza);
                return iZza;
            case 12:
            case 13:
                int iZzb2 = zzhl.zzb(bArr, i, zzhnVar);
                zzhnVar.zzc = Long.valueOf(zzhnVar.zzb);
                return iZzb2;
            case 14:
                return zzhl.zza(zzky.zza().zza((Class) cls), bArr, i, i2, zzhnVar);
            case 15:
                int iZza2 = zzhl.zza(bArr, i, zzhnVar);
                zzhnVar.zzc = Integer.valueOf(zzif.zze(zzhnVar.zza));
                return iZza2;
            case 16:
                int iZzb3 = zzhl.zzb(bArr, i, zzhnVar);
                zzhnVar.zzc = Long.valueOf(zzif.zza(zzhnVar.zzb));
                return iZzb3;
            case 17:
                return zzhl.zzd(bArr, i, zzhnVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzhn zzhnVar) throws IOException {
        int i8;
        int i9;
        int iZza;
        Unsafe unsafe = zzb;
        zzjl zzjlVarZza = (zzjl) unsafe.getObject(t, j2);
        if (!zzjlVarZza.zza()) {
            int size = zzjlVarZza.size();
            zzjlVarZza = zzjlVarZza.zza(size == 0 ? 10 : size << 1);
            unsafe.putObject(t, j2, zzjlVarZza);
        }
        zzjl zzjlVar = zzjlVarZza;
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzin zzinVar = (zzin) zzjlVar;
                    int iZza2 = zzhl.zza(bArr, i, zzhnVar);
                    int i10 = zzhnVar.zza + iZza2;
                    while (iZza2 < i10) {
                        zzinVar.zza(zzhl.zzc(bArr, iZza2));
                        iZza2 += 8;
                    }
                    if (iZza2 == i10) {
                        return iZza2;
                    }
                    throw zzjk.zza();
                }
                if (i5 != 1) {
                    return i;
                }
                zzin zzinVar2 = (zzin) zzjlVar;
                zzinVar2.zza(zzhl.zzc(bArr, i));
                int i11 = i + 8;
                while (i11 < i2) {
                    int iZza3 = zzhl.zza(bArr, i11, zzhnVar);
                    if (i3 != zzhnVar.zza) {
                        return i11;
                    }
                    zzinVar2.zza(zzhl.zzc(bArr, iZza3));
                    i11 = iZza3 + 8;
                }
                return i11;
            case 19:
            case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                if (i5 == 2) {
                    zzja zzjaVar = (zzja) zzjlVar;
                    int iZza4 = zzhl.zza(bArr, i, zzhnVar);
                    int i12 = zzhnVar.zza + iZza4;
                    while (iZza4 < i12) {
                        zzjaVar.zza(zzhl.zzd(bArr, iZza4));
                        iZza4 += 4;
                    }
                    if (iZza4 == i12) {
                        return iZza4;
                    }
                    throw zzjk.zza();
                }
                if (i5 != 5) {
                    return i;
                }
                zzja zzjaVar2 = (zzja) zzjlVar;
                zzjaVar2.zza(zzhl.zzd(bArr, i));
                int i13 = i + 4;
                while (i13 < i2) {
                    int iZza5 = zzhl.zza(bArr, i13, zzhnVar);
                    if (i3 != zzhnVar.zza) {
                        return i13;
                    }
                    zzjaVar2.zza(zzhl.zzd(bArr, iZza5));
                    i13 = iZza5 + 4;
                }
                return i13;
            case 20:
            case 21:
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
            case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                if (i5 == 2) {
                    zzjy zzjyVar = (zzjy) zzjlVar;
                    int iZza6 = zzhl.zza(bArr, i, zzhnVar);
                    int i14 = zzhnVar.zza + iZza6;
                    while (iZza6 < i14) {
                        iZza6 = zzhl.zzb(bArr, iZza6, zzhnVar);
                        zzjyVar.zza(zzhnVar.zzb);
                    }
                    if (iZza6 == i14) {
                        return iZza6;
                    }
                    throw zzjk.zza();
                }
                if (i5 != 0) {
                    return i;
                }
                zzjy zzjyVar2 = (zzjy) zzjlVar;
                int iZzb = zzhl.zzb(bArr, i, zzhnVar);
                zzjyVar2.zza(zzhnVar.zzb);
                while (iZzb < i2) {
                    int iZza7 = zzhl.zza(bArr, iZzb, zzhnVar);
                    if (i3 != zzhnVar.zza) {
                        return iZzb;
                    }
                    iZzb = zzhl.zzb(bArr, iZza7, zzhnVar);
                    zzjyVar2.zza(zzhnVar.zzb);
                }
                return iZzb;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzhl.zza(bArr, i, (zzjl<?>) zzjlVar, zzhnVar);
                }
                return i5 == 0 ? zzhl.zza(i3, bArr, i, i2, (zzjl<?>) zzjlVar, zzhnVar) : i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzjy zzjyVar3 = (zzjy) zzjlVar;
                    int iZza8 = zzhl.zza(bArr, i, zzhnVar);
                    int i15 = zzhnVar.zza + iZza8;
                    while (iZza8 < i15) {
                        zzjyVar3.zza(zzhl.zzb(bArr, iZza8));
                        iZza8 += 8;
                    }
                    if (iZza8 == i15) {
                        return iZza8;
                    }
                    throw zzjk.zza();
                }
                if (i5 != 1) {
                    return i;
                }
                zzjy zzjyVar4 = (zzjy) zzjlVar;
                zzjyVar4.zza(zzhl.zzb(bArr, i));
                int i16 = i + 8;
                while (i16 < i2) {
                    int iZza9 = zzhl.zza(bArr, i16, zzhnVar);
                    if (i3 != zzhnVar.zza) {
                        return i16;
                    }
                    zzjyVar4.zza(zzhl.zzb(bArr, iZza9));
                    i16 = iZza9 + 8;
                }
                return i16;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzjd zzjdVar = (zzjd) zzjlVar;
                    int iZza10 = zzhl.zza(bArr, i, zzhnVar);
                    int i17 = zzhnVar.zza + iZza10;
                    while (iZza10 < i17) {
                        zzjdVar.zzc(zzhl.zza(bArr, iZza10));
                        iZza10 += 4;
                    }
                    if (iZza10 == i17) {
                        return iZza10;
                    }
                    throw zzjk.zza();
                }
                if (i5 != 5) {
                    return i;
                }
                zzjd zzjdVar2 = (zzjd) zzjlVar;
                zzjdVar2.zzc(zzhl.zza(bArr, i));
                int i18 = i + 4;
                while (i18 < i2) {
                    int iZza11 = zzhl.zza(bArr, i18, zzhnVar);
                    if (i3 != zzhnVar.zza) {
                        return i18;
                    }
                    zzjdVar2.zzc(zzhl.zza(bArr, iZza11));
                    i18 = iZza11 + 4;
                }
                return i18;
            case Player.COMMAND_SET_DEVICE_VOLUME /* 25 */:
            case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                if (i5 == 2) {
                    zzhr zzhrVar = (zzhr) zzjlVar;
                    int iZza12 = zzhl.zza(bArr, i, zzhnVar);
                    int i19 = zzhnVar.zza + iZza12;
                    while (iZza12 < i19) {
                        iZza12 = zzhl.zzb(bArr, iZza12, zzhnVar);
                        zzhrVar.zza(zzhnVar.zzb != 0);
                    }
                    if (iZza12 == i19) {
                        return iZza12;
                    }
                    throw zzjk.zza();
                }
                if (i5 != 0) {
                    return i;
                }
                zzhr zzhrVar2 = (zzhr) zzjlVar;
                int iZzb2 = zzhl.zzb(bArr, i, zzhnVar);
                zzhrVar2.zza(zzhnVar.zzb != 0);
                while (iZzb2 < i2) {
                    int iZza13 = zzhl.zza(bArr, iZzb2, zzhnVar);
                    if (i3 != zzhnVar.zza) {
                        return iZzb2;
                    }
                    iZzb2 = zzhl.zzb(bArr, iZza13, zzhnVar);
                    zzhrVar2.zza(zzhnVar.zzb != 0);
                }
                return iZzb2;
            case 26:
                if (i5 != 2) {
                    return i;
                }
                if ((j & 536870912) == 0) {
                    int iZza14 = zzhl.zza(bArr, i, zzhnVar);
                    int i20 = zzhnVar.zza;
                    if (i20 < 0) {
                        throw zzjk.zzb();
                    }
                    if (i20 == 0) {
                        zzjlVar.add("");
                    } else {
                        zzjlVar.add(new String(bArr, iZza14, i20, zzjf.zza));
                        iZza14 += i20;
                    }
                    while (iZza14 < i2) {
                        int iZza15 = zzhl.zza(bArr, iZza14, zzhnVar);
                        if (i3 != zzhnVar.zza) {
                            return iZza14;
                        }
                        iZza14 = zzhl.zza(bArr, iZza15, zzhnVar);
                        int i21 = zzhnVar.zza;
                        if (i21 < 0) {
                            throw zzjk.zzb();
                        }
                        if (i21 == 0) {
                            zzjlVar.add("");
                        } else {
                            zzjlVar.add(new String(bArr, iZza14, i21, zzjf.zza));
                            iZza14 += i21;
                        }
                    }
                    return iZza14;
                }
                int iZza16 = zzhl.zza(bArr, i, zzhnVar);
                int i22 = zzhnVar.zza;
                if (i22 < 0) {
                    throw zzjk.zzb();
                }
                if (i22 == 0) {
                    zzjlVar.add("");
                } else {
                    int i23 = iZza16 + i22;
                    if (zzmd.zza(bArr, iZza16, i23)) {
                        zzjlVar.add(new String(bArr, iZza16, i22, zzjf.zza));
                        iZza16 = i23;
                    } else {
                        throw zzjk.zzh();
                    }
                }
                while (iZza16 < i2) {
                    int iZza17 = zzhl.zza(bArr, iZza16, zzhnVar);
                    if (i3 != zzhnVar.zza) {
                        return iZza16;
                    }
                    iZza16 = zzhl.zza(bArr, iZza17, zzhnVar);
                    int i24 = zzhnVar.zza;
                    if (i24 < 0) {
                        throw zzjk.zzb();
                    }
                    if (i24 == 0) {
                        zzjlVar.add("");
                    } else {
                        int i25 = iZza16 + i24;
                        if (zzmd.zza(bArr, iZza16, i25)) {
                            zzjlVar.add(new String(bArr, iZza16, i24, zzjf.zza));
                            iZza16 = i25;
                        } else {
                            throw zzjk.zzh();
                        }
                    }
                }
                return iZza16;
            case 27:
                i8 = i;
                if (i5 == 2) {
                    return zzhl.zza(zza(i6), i3, bArr, i8, i2, zzjlVar, zzhnVar);
                }
                return i8;
            case Player.COMMAND_GET_TEXT /* 28 */:
                i8 = i;
                if (i5 == 2) {
                    int iZza18 = zzhl.zza(bArr, i8, zzhnVar);
                    int i26 = zzhnVar.zza;
                    if (i26 >= 0) {
                        if (i26 > bArr.length - iZza18) {
                            throw zzjk.zza();
                        }
                        if (i26 == 0) {
                            zzjlVar.add(zzht.zza);
                        } else {
                            zzjlVar.add(zzht.zza(bArr, iZza18, i26));
                            iZza18 += i26;
                        }
                        while (iZza18 < i2) {
                            int iZza19 = zzhl.zza(bArr, iZza18, zzhnVar);
                            if (i3 != zzhnVar.zza) {
                                return iZza18;
                            }
                            iZza18 = zzhl.zza(bArr, iZza19, zzhnVar);
                            int i27 = zzhnVar.zza;
                            if (i27 >= 0) {
                                if (i27 > bArr.length - iZza18) {
                                    throw zzjk.zza();
                                }
                                if (i27 == 0) {
                                    zzjlVar.add(zzht.zza);
                                } else {
                                    zzjlVar.add(zzht.zza(bArr, iZza18, i27));
                                    iZza18 += i27;
                                }
                            } else {
                                throw zzjk.zzb();
                            }
                        }
                        return iZza18;
                    }
                    throw zzjk.zzb();
                }
                return i8;
            case Player.COMMAND_GET_TRACK_INFOS /* 30 */:
            case 44:
                i9 = i;
                if (i5 != 2) {
                    if (i5 == 0) {
                        iZza = zzhl.zza(i3, bArr, i9, i2, (zzjl<?>) zzjlVar, zzhnVar);
                    }
                    return i9;
                }
                iZza = zzhl.zza(bArr, i9, (zzjl<?>) zzjlVar, zzhnVar);
                zzjb zzjbVar = (zzjb) t;
                zzlx zzlxVar = zzjbVar.zzb;
                if (zzlxVar == zzlx.zza()) {
                    zzlxVar = null;
                }
                zzlx zzlxVar2 = (zzlx) zzle.zza(i4, zzjlVar, zzc(i6), zzlxVar, this.zzq);
                if (zzlxVar2 != null) {
                    zzjbVar.zzb = zzlxVar2;
                }
                return iZza;
            case 33:
            case 47:
                i9 = i;
                if (i5 == 2) {
                    zzjd zzjdVar3 = (zzjd) zzjlVar;
                    int iZza20 = zzhl.zza(bArr, i9, zzhnVar);
                    int i28 = zzhnVar.zza + iZza20;
                    while (iZza20 < i28) {
                        iZza20 = zzhl.zza(bArr, iZza20, zzhnVar);
                        zzjdVar3.zzc(zzif.zze(zzhnVar.zza));
                    }
                    if (iZza20 == i28) {
                        return iZza20;
                    }
                    throw zzjk.zza();
                }
                if (i5 == 0) {
                    zzjd zzjdVar4 = (zzjd) zzjlVar;
                    int iZza21 = zzhl.zza(bArr, i9, zzhnVar);
                    zzjdVar4.zzc(zzif.zze(zzhnVar.zza));
                    while (iZza21 < i2) {
                        int iZza22 = zzhl.zza(bArr, iZza21, zzhnVar);
                        if (i3 != zzhnVar.zza) {
                            return iZza21;
                        }
                        iZza21 = zzhl.zza(bArr, iZza22, zzhnVar);
                        zzjdVar4.zzc(zzif.zze(zzhnVar.zza));
                    }
                    return iZza21;
                }
                return i9;
            case 34:
            case 48:
                i9 = i;
                if (i5 == 2) {
                    zzjy zzjyVar5 = (zzjy) zzjlVar;
                    int iZza23 = zzhl.zza(bArr, i9, zzhnVar);
                    int i29 = zzhnVar.zza + iZza23;
                    while (iZza23 < i29) {
                        iZza23 = zzhl.zzb(bArr, iZza23, zzhnVar);
                        zzjyVar5.zza(zzif.zza(zzhnVar.zzb));
                    }
                    if (iZza23 == i29) {
                        return iZza23;
                    }
                    throw zzjk.zza();
                }
                if (i5 == 0) {
                    zzjy zzjyVar6 = (zzjy) zzjlVar;
                    int iZzb3 = zzhl.zzb(bArr, i9, zzhnVar);
                    zzjyVar6.zza(zzif.zza(zzhnVar.zzb));
                    while (iZzb3 < i2) {
                        int iZza24 = zzhl.zza(bArr, iZzb3, zzhnVar);
                        if (i3 != zzhnVar.zza) {
                            return iZzb3;
                        }
                        iZzb3 = zzhl.zzb(bArr, iZza24, zzhnVar);
                        zzjyVar6.zza(zzif.zza(zzhnVar.zzb));
                    }
                    return iZzb3;
                }
                return i9;
            case 49:
                if (i5 == 3) {
                    zzlc zzlcVarZza = zza(i6);
                    int i30 = (i3 & (-8)) | 4;
                    int iZza25 = zzhl.zza(zzlcVarZza, bArr, i, i2, i30, zzhnVar);
                    byte[] bArr2 = bArr;
                    int i31 = i2;
                    int i32 = i30;
                    zzhn zzhnVar2 = zzhnVar;
                    zzjlVar.add(zzhnVar2.zzc);
                    while (iZza25 < i31) {
                        int iZza26 = zzhl.zza(bArr2, iZza25, zzhnVar2);
                        if (i3 != zzhnVar2.zza) {
                            return iZza25;
                        }
                        byte[] bArr3 = bArr2;
                        int i33 = i32;
                        int i34 = i31;
                        zzhn zzhnVar3 = zzhnVar2;
                        iZza25 = zzhl.zza(zzlcVarZza, bArr3, iZza26, i34, i33, zzhnVar3);
                        zzjlVar.add(zzhnVar3.zzc);
                        i32 = i33;
                        bArr2 = bArr3;
                        i31 = i34;
                        zzhnVar2 = zzhnVar3;
                    }
                    return iZza25;
                }
            default:
                return i;
        }
    }

    private final <K, V> int zza(T t, byte[] bArr, int i, int i2, int i3, long j, zzhn zzhnVar) throws IOException {
        byte[] bArr2;
        zzhn zzhnVar2;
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
        zzkf<?, ?> zzkfVarZzb = this.zzs.zzb(objZzb);
        Map<?, ?> mapZza = this.zzs.zza(object);
        int iZza = zzhl.zza(bArr, i, zzhnVar);
        int i5 = zzhnVar.zza;
        if (i5 >= 0 && i5 <= i2 - iZza) {
            int i6 = i5 + iZza;
            K k = zzkfVarZzb.zzb;
            V v = zzkfVarZzb.zzd;
            while (iZza < i6) {
                int iZza2 = iZza + 1;
                int i7 = bArr[iZza];
                if (i7 < 0) {
                    iZza2 = zzhl.zza(i7, bArr, iZza2, zzhnVar);
                    i7 = zzhnVar.zza;
                }
                int i8 = iZza2;
                int i9 = i7 >>> 3;
                int i10 = i7 & 7;
                if (i9 != 1) {
                    if (i9 == 2 && i10 == zzkfVarZzb.zzc.zzb()) {
                        byte[] bArr3 = bArr;
                        int i11 = i2;
                        zzhn zzhnVar3 = zzhnVar;
                        iZza = zza(bArr3, i8, i11, zzkfVarZzb.zzc, zzkfVarZzb.zzd.getClass(), zzhnVar3);
                        v = (V) zzhnVar3.zzc;
                        i2 = i11;
                        bArr = bArr3;
                    } else {
                        bArr2 = bArr;
                        i4 = i2;
                        zzhnVar2 = zzhnVar;
                    }
                } else {
                    bArr2 = bArr;
                    int i12 = i2;
                    zzhnVar2 = zzhnVar;
                    if (i10 == zzkfVarZzb.zza.zzb()) {
                        i4 = i12;
                        iZza = zza(bArr2, i8, i4, zzkfVarZzb.zza, (Class<?>) null, zzhnVar2);
                        k = zzhnVar2.zzc;
                    } else {
                        i4 = i12;
                    }
                    bArr = bArr2;
                    i2 = i4;
                    zzhnVar = zzhnVar2;
                }
                iZza = zzhl.zza(i7, bArr2, i8, i4, zzhnVar2);
                k = k;
                bArr = bArr2;
                i2 = i4;
                zzhnVar = zzhnVar2;
            }
            if (iZza == i6) {
                mapZza.put(k, v);
                return i6;
            }
            throw zzjk.zzg();
        }
        throw zzjk.zza();
    }

    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzhn zzhnVar) throws IOException {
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
                unsafe.putObject(t, j, Double.valueOf(zzhl.zzc(bArr, i)));
                iZzb = i9 + 8;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 52:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(t, j, Float.valueOf(zzhl.zzd(bArr, i)));
                iZzb = i10 + 4;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzhl.zzb(bArr, i, zzhnVar);
                unsafe.putObject(t, j, Long.valueOf(zzhnVar.zzb));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzhl.zza(bArr, i, zzhnVar);
                unsafe.putObject(t, j, Integer.valueOf(zzhnVar.zza));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(t, j, Long.valueOf(zzhl.zzb(bArr, i)));
                iZzb = i9 + 8;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 57:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(t, j, Integer.valueOf(zzhl.zza(bArr, i)));
                iZzb = i10 + 4;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzhl.zzb(bArr, i, zzhnVar);
                unsafe.putObject(t, j, Boolean.valueOf(zzhnVar.zzb != 0));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzhl.zza(bArr, i, zzhnVar);
                int i11 = zzhnVar.zza;
                if (i11 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !zzmd.zza(bArr, iZza, iZza + i11)) {
                        throw zzjk.zzh();
                    }
                    unsafe.putObject(t, j, new String(bArr, iZza, i11, zzjf.zza));
                    iZza += i11;
                }
                unsafe.putInt(t, j2, i4);
                return iZza;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iZza2 = zzhl.zza(zza(i8), bArr, i, i2, zzhnVar);
                object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, zzhnVar.zzc);
                } else {
                    unsafe.putObject(t, j, zzjf.zza(object, zzhnVar.zzc));
                }
                unsafe.putInt(t, j2, i4);
                return iZza2;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                iZzb = zzhl.zze(bArr, i, zzhnVar);
                unsafe.putObject(t, j, zzhnVar.zzc);
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZza3 = zzhl.zza(bArr, i, zzhnVar);
                int i12 = zzhnVar.zza;
                zzjg zzjgVarZzc = zzc(i8);
                if (zzjgVarZzc != null && !zzjgVarZzc.zza(i12)) {
                    zze(t).zza(i3, Long.valueOf(i12));
                    return iZza3;
                }
                unsafe.putObject(t, j, Integer.valueOf(i12));
                iZzb = iZza3;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzhl.zza(bArr, i, zzhnVar);
                unsafe.putObject(t, j, Integer.valueOf(zzif.zze(zzhnVar.zza)));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzhl.zzb(bArr, i, zzhnVar);
                unsafe.putObject(t, j, Long.valueOf(zzif.zza(zzhnVar.zzb)));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 68:
                if (i5 == 3) {
                    iZzb = zzhl.zza(zza(i8), bArr, i, i2, (i3 & (-8)) | 4, zzhnVar);
                    object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzhnVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzjf.zza(object, zzhnVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
            default:
                return i;
        }
    }

    private final zzlc zza(int i) {
        int i2 = (i / 3) << 1;
        zzlc zzlcVar = (zzlc) this.zzd[i2];
        if (zzlcVar != null) {
            return zzlcVar;
        }
        zzlc<T> zzlcVarZza = zzky.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zzlcVarZza;
        return zzlcVarZza;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 16621. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int zza(T r30, byte[] r31, int r32, int r33, int r34, com.google.android.gms.internal.vision.zzhn r35) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzko.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.vision.zzhn):int");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0087. Please report as an issue. */
    @Override // com.google.android.gms.internal.vision.zzlc
    public final void zza(T t, byte[] bArr, int i, int i2, zzhn zzhnVar) throws IOException {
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
        zzhnVar = zzhnVar;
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
                    iZza = zzhl.zza(i18, bArr2, iZza, zzhnVar);
                    i18 = zzhnVar.zza;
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
                                    zzma.zza(t3, j, zzhl.zzc(bArr2, i19));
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
                                    zzma.zza((Object) t3, j, zzhl.zzd(bArr2, i19));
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
                                    int iZzb2 = zzhl.zzb(bArr2, i19, zzhnVar);
                                    Unsafe unsafe3 = unsafe2;
                                    T t4 = t3;
                                    unsafe3.putLong(t4, j, zzhnVar.zzb);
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
                                    int iZza2 = zzhl.zza(bArr2, i19, zzhnVar);
                                    unsafe2.putInt(t3, j, zzhnVar.zza);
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
                                    unsafe4.putLong(t5, j, zzhl.zzb(bArr2, i19));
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
                                    unsafe2.putInt(t3, j, zzhl.zza(bArr2, i19));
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
                                    iZzb = zzhl.zzb(bArr2, i19, zzhnVar);
                                    zzma.zza(t3, j, zzhnVar.zzb != 0);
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
                                        iZzb = zzhl.zzc(bArr2, i19, zzhnVar);
                                    } else {
                                        iZzb = zzhl.zzd(bArr2, i19, zzhnVar);
                                    }
                                    unsafe2.putObject(t3, j, zzhnVar.zzc);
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
                                    iZzb = zzhl.zza(this.zza(i11), bArr2, i19, i12, zzhnVar);
                                    Object object = unsafe2.getObject(t3, j);
                                    if (object == null) {
                                        unsafe2.putObject(t3, j, zzhnVar.zzc);
                                    } else {
                                        unsafe2.putObject(t3, j, zzjf.zza(object, zzhnVar.zzc));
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
                                    iZzb = zzhl.zze(bArr2, i19, zzhnVar);
                                    unsafe2.putObject(t3, j, zzhnVar.zzc);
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
                                    iZzb = zzhl.zza(bArr2, i19, zzhnVar);
                                    unsafe2.putInt(t3, j, zzhnVar.zza);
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
                                    iZzb = zzhl.zza(bArr2, i19, zzhnVar);
                                    unsafe2.putInt(t3, j, zzif.zze(zzhnVar.zza));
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
                                    int iZzb3 = zzhl.zzb(bArr2, i19, zzhnVar);
                                    Unsafe unsafe5 = unsafe2;
                                    T t6 = t3;
                                    i11 = i24;
                                    unsafe5.putLong(t6, j, zzif.zza(zzhnVar.zzb));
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
                                int iZza3 = this.zza(t, bArr, i6, i2, i23 == true ? 1 : 0, i14, i20, i5, i21, i22, j, zzhnVar);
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
                                        int iZza4 = zza(t, bArr, i6, i2, i5, j, zzhnVar);
                                        if (iZza4 == i6) {
                                            i5 = i5;
                                            i19 = iZza4;
                                        } else {
                                            i5 = i5;
                                            this = this;
                                            t3 = t;
                                            bArr2 = bArr;
                                            zzhnVar = zzhnVar;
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
                                    int iZza5 = zza(t, bArr, i6, i2, i10 == true ? 1 : 0, i4, i20, i21, i22, j, i5, zzhnVar);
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
                            zzjl zzjlVarZza = (zzjl) unsafe2.getObject(t3, j);
                            if (!zzjlVarZza.zza()) {
                                int size = zzjlVarZza.size();
                                zzjlVarZza = zzjlVarZza.zza(size == 0 ? 10 : size << 1);
                                unsafe2.putObject(t3, j, zzjlVarZza);
                            }
                            int iZza6 = zzhl.zza(this.zza(i5), i23 == true ? 1 : 0, bArr2, i19, i2, zzjlVarZza, zzhnVar);
                            bArr2 = bArr;
                            zzhnVar = zzhnVar;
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
                int iZza7 = zzhl.zza(i3 == true ? 1 : 0, bArr, i19, i2, zze(t2), zzhnVar);
                bArr2 = bArr;
                zzhnVar = zzhnVar;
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
                throw zzjk.zzg();
            }
            return;
        }
        zza(t3, bArr, i, i12, 0, zzhnVar);
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzlu<UT, UB> zzluVar) {
        zzjg zzjgVarZzc;
        int i2 = this.zzc[i];
        Object objZzf = zzma.zzf(obj, zzd(i) & 1048575);
        return (objZzf == null || (zzjgVarZzc = zzc(i)) == null) ? ub : (UB) zza(i, i2, this.zzs.zza(objZzf), zzjgVarZzc, ub, zzluVar);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzjg zzjgVar, UB ub, zzlu<UT, UB> zzluVar) {
        zzkf<?, ?> zzkfVarZzb = this.zzs.zzb(zzb(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzjgVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzluVar.zza();
                }
                zzib zzibVarZzc = zzht.zzc(zzkc.zza(zzkfVarZzb, next.getKey(), next.getValue()));
                try {
                    zzkc.zza(zzibVarZzc.zzb(), zzkfVarZzb, next.getKey(), next.getValue());
                    zzluVar.zza(ub, i2, zzibVarZzc.zza());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzlc zzlcVar) {
        return zzlcVar.zzd(zzma.zzf(obj, i & 1048575));
    }

    private static void zza(int i, Object obj, zzmr zzmrVar) throws IOException {
        if (obj instanceof String) {
            zzmrVar.zza(i, (String) obj);
        } else {
            zzmrVar.zza(i, (zzht) obj);
        }
    }

    private final void zza(Object obj, int i, zzld zzldVar) throws IOException {
        if (zzf(i)) {
            zzma.zza(obj, i & 1048575, zzldVar.zzm());
        } else if (this.zzi) {
            zzma.zza(obj, i & 1048575, zzldVar.zzl());
        } else {
            zzma.zza(obj, i & 1048575, zzldVar.zzn());
        }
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
            return ((1 << (iZze >>> 20)) & zzma.zza(t, j)) != 0;
        }
        int iZzd = zzd(i);
        long j2 = iZzd & 1048575;
        switch ((iZzd & 267386880) >>> 20) {
            case 0:
                return zzma.zze(t, j2) != 0.0d;
            case 1:
                return zzma.zzd(t, j2) != BitmapDescriptorFactory.HUE_RED;
            case 2:
                return zzma.zzb(t, j2) != 0;
            case 3:
                return zzma.zzb(t, j2) != 0;
            case 4:
                return zzma.zza(t, j2) != 0;
            case 5:
                return zzma.zzb(t, j2) != 0;
            case 6:
                return zzma.zza(t, j2) != 0;
            case 7:
                return zzma.zzc(t, j2);
            case 8:
                Object objZzf = zzma.zzf(t, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzht) {
                    return !zzht.zza.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzma.zzf(t, j2) != null;
            case 10:
                return !zzht.zza.equals(zzma.zzf(t, j2));
            case 11:
                return zzma.zza(t, j2) != 0;
            case 12:
                return zzma.zza(t, j2) != 0;
            case 13:
                return zzma.zza(t, j2) != 0;
            case 14:
                return zzma.zzb(t, j2) != 0;
            case 15:
                return zzma.zza(t, j2) != 0;
            case 16:
                return zzma.zzb(t, j2) != 0;
            case 17:
                return zzma.zzf(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(T t, int i, int i2) {
        return zzma.zza(t, (long) (zze(i2) & 1048575)) == i;
    }

    private final int zza(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzb(i, i2);
    }
}
